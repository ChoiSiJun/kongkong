package mirframework.kongkong.app.member.application.port.in.command;

public record UserUpdateCommand(
        Long id,
        String name,
        String email,
        String phone,
        String personalPhone,
        String position,
        String department,
        String note
) {
}
