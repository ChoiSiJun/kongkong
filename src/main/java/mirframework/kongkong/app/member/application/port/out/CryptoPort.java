package mirframework.kongkong.app.member.application.port.out;

public interface CryptoPort {

    /** 패스워드 해싱 */
    public String hashedPassword(String plainPassword);

    /** 해쉬 패스워드와 매칭 */
    public boolean matchesHashedPassword(String plainPassword, String hashedPassword);
}
