package com.bp.bpstore.common.util;

import com.bp.bpstore.domain.inquiry.dto.InquiryResponseDto;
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

    @Value("${spring.mail.username}")
    private String from;

    @Async
    public void sendEmail(EmailRequestDto emailRequestDto) throws MessagingException {
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true, "UTF-8");

        String content = setContext(emailRequestDto.getFileName(), emailRequestDto.getData());

        log.info("📩 이메일 전송 대상 (to): {}", this.to);
        log.info("📤 이메일 발신자 (from): {}", this.from);

        // 수신자 설정
        mimeMessageHelper.setTo(this.to);

        // 발신자 설정
        mimeMessageHelper.setFrom(this.from);

        mimeMessageHelper.setSubject(emailRequestDto.getSubject());

        mimeMessageHelper.setText(content, true);

        // 메일 전송
        javaMailSender.send(mimeMessage);
    }

    // 📌 Thymeleaf 템플릿 적용 메서드
    private String setContext(String fileName, InquiryResponseDto inquiry) {
        Context context = new Context();
        context.setVariable("inquiry", inquiry);
        return templateEngine.process(fileName.replace(".html", ""), context);
    }
}
