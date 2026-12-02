package p562xh;

import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import p340ok.C9721q;

/* JADX INFO: renamed from: xh.a */
/* JADX INFO: loaded from: classes2.dex */
public class C12846a {

    /* JADX INFO: renamed from: xh.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final String f47110a;

        /* JADX INFO: renamed from: b */
        public final String f47111b;

        public a(String str, String str2) {
            this.f47110a = str;
            this.f47111b = str2;
        }

        /* JADX INFO: renamed from: a */
        public String m49182a() {
            return this.f47111b;
        }

        /* JADX INFO: renamed from: b */
        public String m49183b() {
            return this.f47110a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m49178a(String str, String str2) {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            try {
                KeyStore.SecretKeyEntry secretKeyEntry = (KeyStore.SecretKeyEntry) keyStore.getEntry("encryption_alias", null);
                if (secretKeyEntry == null) {
                    C9721q.m38942b("Encryption", "No key entry found");
                    return null;
                }
                SecretKey secretKey = secretKeyEntry.getSecretKey();
                byte[] bArrDecode = Base64.decode(str2, 0);
                if (bArrDecode == null) {
                    C9721q.m38942b("Encryption", "Error getting encryption IV.");
                    return null;
                }
                try {
                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    cipher.init(2, secretKey, new GCMParameterSpec(Barcode.FORMAT_ITF, bArrDecode));
                    return new String(cipher.doFinal(Base64.decode(str, 0)), StandardCharsets.UTF_8);
                } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e10) {
                    C9721q.m38942b("Encryption", e10.getMessage());
                    return null;
                }
            } catch (UnsupportedOperationException | KeyStoreException | NoSuchAlgorithmException | UnrecoverableEntryException e11) {
                C9721q.m38942b("Encryption", e11.getMessage());
                return null;
            }
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e12) {
            C9721q.m38942b("Encryption", e12.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static a m49179b(String str) {
        SecretKey secretKeyM49181d = m49181d();
        if (secretKeyM49181d == null) {
            C9721q.m38942b("Encryption", "Error getting secret key");
            return null;
        }
        Cipher cipherM49180c = m49180c(secretKeyM49181d);
        if (cipherM49180c == null) {
            C9721q.m38942b("Encryption", "Error getting encrypt cipher.");
            return null;
        }
        try {
            return new a(new String(Base64.encode(cipherM49180c.getIV(), 0)), new String(Base64.encode(cipherM49180c.doFinal(str.getBytes(StandardCharsets.UTF_8)), 0)));
        } catch (BadPaddingException | IllegalBlockSizeException e10) {
            C9721q.m38942b("Encryption", e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Cipher m49180c(SecretKey secretKey) {
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, secretKey);
            return cipher;
        } catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e10) {
            C9721q.m38942b("Encryption", e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static SecretKey m49181d() {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            try {
                keyGenerator.init(new KeyGenParameterSpec.Builder("encryption_alias", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
                return keyGenerator.generateKey();
            } catch (InvalidAlgorithmParameterException e10) {
                C9721q.m38942b("Encryption", e10.getLocalizedMessage());
                return null;
            }
        } catch (NoSuchAlgorithmException | NoSuchProviderException e11) {
            C9721q.m38942b("Encryption", e11.getMessage());
            return null;
        }
    }
}
