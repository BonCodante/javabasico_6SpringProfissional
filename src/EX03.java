import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class EX03 {
    public static void main(String[] args) {
        PasswordEncoder encoder = new BCryptPasswordEncoder();

        String senhaPura = "minhaSenha123";
        String hashGerado = encoder.encode(senhaPura);

        System.out.println("Hash BCrypt: " + hashGerado);
        System.out.println("Senha correta bate? " + encoder.matches("minhaSenha123", hashGerado));
        System.out.println("Senha errada bate? " + encoder.matches("senhaErrada", hashGerado));
    }
}