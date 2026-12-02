package p559xe;

import android.security.keystore.KeyGenParameterSpec;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import re.InterfaceC10677a;

/* JADX INFO: renamed from: xe.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C12835b {

    /* JADX INFO: renamed from: xe.b$a */
    public static final class a implements InterfaceC10677a {

        /* JADX INFO: renamed from: a */
        public final SecretKey f47081a;

        public a(String str, KeyStore keyStore) throws InvalidKeyException {
            SecretKey secretKey = (SecretKey) keyStore.getKey(str, null);
            this.f47081a = secretKey;
            if (secretKey != null) {
                return;
            }
            throw new InvalidKeyException("Keystore cannot load the key with ID: " + str);
        }

        @Override // re.InterfaceC10677a
        /* JADX INFO: renamed from: a */
        public byte[] mo24131a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length > 2147483619) {
                throw new GeneralSecurityException("plaintext too long");
            }
            byte[] bArr3 = new byte[bArr.length + 28];
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, this.f47081a);
            cipher.updateAAD(bArr2);
            cipher.doFinal(bArr, 0, bArr.length, bArr3, 12);
            byte[] iv2 = cipher.getIV();
            if (iv2.length != 12) {
                throw new GeneralSecurityException("IV has unexpected length");
            }
            System.arraycopy(iv2, 0, bArr3, 0, 12);
            return bArr3;
        }

        @Override // re.InterfaceC10677a
        /* JADX INFO: renamed from: b */
        public byte[] mo24132b(byte[] bArr, byte[] bArr2) throws BadPaddingException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
            if (bArr.length < 28) {
                throw new BadPaddingException("ciphertext too short");
            }
            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(Barcode.FORMAT_ITF, bArr, 0, 12);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, this.f47081a, gCMParameterSpec);
            cipher.updateAAD(bArr2);
            return cipher.doFinal(bArr, 12, bArr.length - 12);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m49147a(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        m49148b(new KeyGenParameterSpec.Builder(str, 3).setKeySize(Barcode.FORMAT_QR_CODE).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
    }

    /* JADX INFO: renamed from: b */
    public static void m49148b(KeyGenParameterSpec keyGenParameterSpec) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(keyGenParameterSpec);
        keyGenerator.generateKey();
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC10677a m49149c(String str) {
        return new a(str, m49150d());
    }

    /* JADX INFO: renamed from: d */
    public static KeyStore m49150d() throws GeneralSecurityException {
        if (!m49152f()) {
            throw new IllegalStateException("Need Android Keystore on Android M or newer");
        }
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return keyStore;
        } catch (IOException e10) {
            throw new GeneralSecurityException(e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m49151e(String str) {
        return m49150d().containsAlias(str);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m49152f() {
        return true;
    }
}
