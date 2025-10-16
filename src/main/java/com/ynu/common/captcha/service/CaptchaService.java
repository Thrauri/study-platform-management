package com.ynu.common.captcha.service;

import com.ynu.common.captcha.dto.CaptchaRO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
@EnableScheduling
public class CaptchaService {

    // 验证码字符集, 去掉了一些容易混淆的字符, 如 0, O, 1, I
    private static final String CAPTCHA_CHARACTERS = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
    private static final String CAPTCHA_DIGITS = "0123456789";
    private static final Random random = new Random();

    // 验证码存储
//    private final Map<UUID, CaptchaData> captchaMap = new HashMap<>();
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    // 生成随机验证码字符串
    private static String generateText(int length, boolean isDigits) {
        var characters = isDigits? CAPTCHA_DIGITS : CAPTCHA_CHARACTERS;
        StringBuilder captcha = new StringBuilder();
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());
            char character = characters.charAt(index);
            captcha.append(character);
        }
        return captcha.toString();
    }

    // 生成
    public CaptchaData createCaptchaData(int length, boolean isDigits) {
        var captchaData = new CaptchaData(
                UUID.randomUUID(),
                generateText(length, isDigits),
                LocalDateTime.now()
        );
//        captchaMap.put(captchaData.getId(), captchaData);
//        return captchaData;
        // 将验证码信息存入 Redis，设置过期时间为 5 分钟
        String key = "captcha:" + captchaData.getId();
        redisTemplate.opsForValue().set(key, captchaData.getCode(), 5, TimeUnit.MINUTES);

        return captchaData;
    }

    // 验证
    public boolean validateCaptcha(CaptchaRO ro) {
//        CaptchaData captchaData = captchaMap.get(ro.id);
        String key = "captcha:" + ro.id;
        String storedCaptcha = (String) redisTemplate.opsForValue().get(key);
//        if (captchaData == null) {
//            return false;
//        }
        if (storedCaptcha == null) {
            return false; // 验证码已过期或不存在
        }
//        // 验证码只能使用一次
//        captchaMap.remove(ro.id);
//        return captchaData.getCode().equalsIgnoreCase(ro.value); //忽略大小写
        // 验证码只能使用一次
        redisTemplate.delete(key);

        return storedCaptcha.equalsIgnoreCase(ro.value); // 忽略大小写
    }

    // 定时清理过期验证码，每隔 5 分钟清理一次
//    @Scheduled(fixedRate = 5 * 60 * 1000)
//    private void cleanExpiredCaptcha() {
//        captchaMap.entrySet().removeIf(
//            entry -> entry.getValue().getGenerateTime().plusMinutes(5).isBefore(LocalDateTime.now())
//        );
//    }
}

