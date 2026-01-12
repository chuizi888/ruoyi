package com.ruoyi.web.controller.system;

import com.ruoyi.common.constant.CacheConstants;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.WxUser;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.information.service.IWxUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;
import java.util.concurrent.TimeUnit;

/**
 * @author myy on 2025/6/19
 */

/*
 * 短信验证服务接口
 */

@RestController
public class SMSCodeController {


    private final RedisCache redisCache;
    @Autowired
    private IWxUserService wxUserService;

    public SMSCodeController(RedisCache redisCache) {
        this.redisCache = redisCache;
    }

    @GetMapping("/sendCode")
    public AjaxResult sendCode(@RequestParam String phone){

        if(!phone.matches(Constants.PHONE_REGEX)){
            return AjaxResult.error("手机号格式不正确");
        }
        String code = generateCode();

        redisCache.setCacheObject(CacheConstants.SMS_CODE_PRE + phone,code,2, TimeUnit.MINUTES);
        return AjaxResult.success();
    }

    @GetMapping("/sendCodeNew")
    public AjaxResult sendCodeNew(String phone){

        if(!phone.matches(Constants.PHONE_REGEX)){
            return AjaxResult.error("手机号格式不正确");
        }

        String codeInRedis = redisCache.getCacheObject(CacheConstants.SMS_CODE_PRE + phone);
        String redisValue = null;
        String code = null;
        if(StringUtils.isEmpty(codeInRedis)){
            code = generateCode();
            redisValue = code + ","+System.currentTimeMillis();
        }
        else {
            code = codeInRedis.split(",")[0];
            Long lastSendTime = Long.parseLong(codeInRedis.split(",")[1]);
            if(System.currentTimeMillis() - lastSendTime < 60*1000){
                return AjaxResult.error("非法请求");
            }
            redisValue = code + ","+System.currentTimeMillis();
        }
        redisCache.setCacheObject(CacheConstants.SMS_CODE_PRE + phone,redisValue,2, TimeUnit.MINUTES);
        return AjaxResult.success();
    }

    private String generateCode() {
        String code = "";
        Random random = new Random();
        for (int i = 0; i < 6; i++) {
            code += random.nextInt(10);
        }
        return code;
    }

    @GetMapping("/bindPhone")
    public AjaxResult bindPhone(String phone ,String code){
        String cacheCode = redisCache.getCacheObject(CacheConstants.SMS_CODE_PRE + phone);
        cacheCode = cacheCode.split(",")[0];
        if(StringUtils.isEmpty(cacheCode)||!cacheCode.equals(code)){
            return AjaxResult.error("验证码错误！");
        }
        Long userId = SecurityUtils.getLoginUser().getUserId();
        WxUser wxUser = wxUserService.updatePhoneById(userId,phone);

        return AjaxResult.success().put("userInfo",wxUser);
    }

}
