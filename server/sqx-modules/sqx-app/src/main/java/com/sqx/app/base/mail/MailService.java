package com.sqx.app.base.mail;

import com.sqx.common.mail.utils.EmailUtil;
import com.sqx.domain.db.service.ISysConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @author chengming
 * @since 2025/4/29
 * 邮件发送服务
 */
@Component
public class MailService {

    @Autowired
    private ISysConfigService iSysConfigService;

    /**
     * 发送文本邮件
     * @param to 收件方
     * @param subject 主题
     * @param content 邮件内容
     */
    public void sendTextMail(String to, String subject, String content) {
        String host = iSysConfigService.getConfigValue(MailCodeConstant.MAIL_HOST);
        String port = iSysConfigService.getConfigValue(MailCodeConstant.MAIL_PORT);
        String fromUser = iSysConfigService.getConfigValue(MailCodeConstant.MAIL_SEND_MAIL);
        String password = iSysConfigService.getConfigValue(MailCodeConstant.MAIL_AUTH_CODE);

        EmailUtil.sendTextEmail(host, port, fromUser, password, to, subject, content);
    }
}
