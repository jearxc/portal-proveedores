package pe.edu.idat.portalproveedores.service;

import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import java.security.SecureRandom;
import java.util.Base64;

@Service
public class CryptoService {

    private static final String ALGORITHM =
            "AES/GCM/NoPadding";

    private static final int TAG_LENGTH = 128;

    private static final byte[] KEY = {
            1,2,3,4,5,6,7,8,
            9,10,11,12,13,14,15,16,
            17,18,19,20,21,22,23,24,
            25,26,27,28,29,30,31,32
    };

    private SecretKey getKey() {

        return new javax.crypto.spec.SecretKeySpec(
                KEY,
                "AES"
        );

    }

    public String encrypt(String data){

        try{

            byte[] iv = new byte[12];

            SecureRandom random =
                    new SecureRandom();

            random.nextBytes(iv);

            Cipher cipher =
                    Cipher.getInstance(
                            ALGORITHM
                    );

            GCMParameterSpec spec =
                    new GCMParameterSpec(
                            TAG_LENGTH,
                            iv
                    );

            cipher.init(
                    Cipher.ENCRYPT_MODE,
                    getKey(),
                    spec
            );

            byte[] encrypted =
                    cipher.doFinal(
                            data.getBytes()
                    );

            byte[] combined =
                    new byte[
                            iv.length
                                    + encrypted.length
                            ];

            System.arraycopy(
                    iv,
                    0,
                    combined,
                    0,
                    iv.length
            );

            System.arraycopy(
                    encrypted,
                    0,
                    combined,
                    iv.length,
                    encrypted.length
            );

            return Base64
                    .getEncoder()
                    .encodeToString(
                            combined
                    );

        }catch(Exception e){

            throw new RuntimeException(
                    "Error al cifrar"
            );

        }

    }

    public String decrypt(
            String encryptedData){

        try{

            byte[] decoded =
                    Base64
                            .getDecoder()
                            .decode(
                                    encryptedData
                            );

            byte[] iv =
                    new byte[12];

            byte[] encrypted =
                    new byte[
                            decoded.length - 12
                            ];

            System.arraycopy(
                    decoded,
                    0,
                    iv,
                    0,
                    12
            );

            System.arraycopy(
                    decoded,
                    12,
                    encrypted,
                    0,
                    encrypted.length
            );

            Cipher cipher =
                    Cipher.getInstance(
                            ALGORITHM
                    );

            GCMParameterSpec spec =
                    new GCMParameterSpec(
                            TAG_LENGTH,
                            iv
                    );

            cipher.init(
                    Cipher.DECRYPT_MODE,
                    getKey(),
                    spec
            );

            byte[] decrypted =
                    cipher.doFinal(
                            encrypted
                    );

            return new String(
                    decrypted
            );

        }catch(Exception e){

            throw new RuntimeException(
                    "Error al descifrar"
            );

        }

    }

}