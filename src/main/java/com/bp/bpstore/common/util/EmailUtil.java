package com.bp.bpstore.common.util;

import com.bp.bpstore.domain.inquiry.dto.email.EmailRequestDto;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Slf4j //자동으로 log 객체 생성
@Component
@RequiredArgsConstructor
public class EmailUtil {
    private final JavaMailSender javaMailSender;
    private final TemplateEngine templateEngine;

    @Value("${mail.to}")
    private String to;

    @Async
    public void sendEmail(EmailRequestDto emailRequestDto) throws MessagingException {
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true, "UTF-8");

        String content = setContext(emailRequestDto.getFileName());

        log.info("📩 이메일 전송 대상 (to): {}", this.to);
        log.info("📤 이메일 발신자 (from): {}", emailRequestDto.getFrom());

        // 수신자 설정 (고정값 사용)
        mimeMessageHelper.setTo(this.to);

        // 발신자 설정 (Dto에서 받아온 값 사용)
        if (emailRequestDto.getFrom() == null || emailRequestDto.getFrom().isEmpty()) {
            throw new IllegalArgumentException("발신자 이메일이 설정되지 않았습니다.");
        }
        mimeMessageHelper.setFrom(emailRequestDto.getFrom());

        mimeMessageHelper.setSubject(emailRequestDto.getSubject());

        mimeMessageHelper.setText(content, true);

        // 메일 전송
        javaMailSender.send(mimeMessage);
    }

    // 📌 Thymeleaf 템플릿 적용 메서드
    private String setContext(String fileName) {
        Context context = new Context();
        return templateEngine.process(fileName.replace(".html", ""), context);
    }
}
