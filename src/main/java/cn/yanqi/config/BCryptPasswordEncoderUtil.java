package cn.yanqi.config;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class BCryptPasswordEncoderUtil {

    public static void main(String[] args) {

        //第一次加密都不一样，通常情况下是无法逆向解密的
        String encode = new BCryptPasswordEncoder().encode("520");
        //$2a$10$NzV2MSEu8UhpWxpjfhdssuZnqiRONaYvQpXk9DZScxymvmP/anE06
        //$2a$10$O0NisRbS4MtRGrAT.GFfg.4/hoTYPcjgTUUmDr54YjFwsvFrZ./VC
        //$2a$10$H094HTjbojXrmo6ZJReKce/M70pYcd4Y/v5fNEmaTyTkpCn.WlOiq
        System.out.println(encode);

        // 可以使用 new BCryptPasswordEncoder().matches()
        // 方法来验证用户输入的密码是否与存储在数据库中的已加密密码匹配
        boolean matches = new BCryptPasswordEncoder().matches("520", encode);
        System.out.println(matches);
    }

}