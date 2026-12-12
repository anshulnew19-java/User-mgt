package in.ashokit.service;

import org.springframework.stereotype.Repository;

@Repository
public interface EmailService {

    public boolean sendEmail(String to, String subject, String body);
}
