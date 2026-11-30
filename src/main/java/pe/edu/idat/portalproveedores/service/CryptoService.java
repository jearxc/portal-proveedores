package pe.edu.idat.portalproveedores.service;

import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

@Service
public class CryptoService {

    private static final String CLAVE =
            "1234567890123456";

    public String encrypt(
            String texto) {

        try {

            SecretKeySpec key =
                    new SecretKeySpec(
                            CLAVE.getBytes(),
                            "AES"
                    );

            Cipher cipher =
                    Cipher.getInstance(
                            "AES"
                    );

            cipher.init(
                    Cipher.ENCRYPT_MODE,
                    key
            );

            byte[] cifrado =
                    cipher.doFinal(
                            texto.getBytes()
                    );

            return Base64.getEncoder()
                    .encodeToString(
                            cifrado
                    );

        } catch (Exception e) {

            throw new RuntimeException(
                    "Error al cifrar"
            );

        }

    }

    public String decrypt(
            String textoCifrado) {

        try {

            SecretKeySpec key =
                    new SecretKeySpec(
                            CLAVE.getBytes(),
                            "AES"
                    );

            Cipher cipher =
                    Cipher.getInstance(
                            "AES"
                    );

            cipher.init(
                    Cipher.DECRYPT_MODE,
                    key
            );

            byte[] descifrado =
                    cipher.doFinal(
                            Base64.getDecoder()
                                    .decode(
                                            textoCifrado
                                    )
                    );

            return new String(
                    descifrado
            );

        } catch (Exception e) {

            throw new RuntimeException(
                    "Error al descifrar"
            );

        }

    }

}