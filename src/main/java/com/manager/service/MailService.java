@Service
public class MailService {
    @Autowired
    private JavaMailSender mailSender;

    public void sendSimple(String to, String subject, String text) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(to);
        msg.setSubject(subject);
        msg.setText(text);
        mailSender.send(msg);
    }

    // Eğer ek dosya (attachment) göndermek isterseniz MimeMessageHelper kullanın
    public void sendWithAttachment(String to, String subject, String text, File attachment) throws MessagingException {
        MimeMessage mime = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mime, true);
        helper.setTo(to);
        helper.setSubject(subject);
        helper.setText(text);
        helper.addAttachment(attachment.getName(), attachment);
        mailSender.send(mime);
    }
}