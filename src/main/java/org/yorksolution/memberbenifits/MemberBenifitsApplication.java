package org.yorksolution.memberbenifits;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MemberBenifitsApplication {

    public static void main(String[] args) {
        System.out.println("Google Client ID: " + System.getenv("GOOGLE_CLIENT_ID"));
        System.out.println("Google Client Secret: " + System.getenv("GOOGLE_CLIENT_SECRET"));
        SpringApplication.run(MemberBenifitsApplication.class, args);
    }

}
