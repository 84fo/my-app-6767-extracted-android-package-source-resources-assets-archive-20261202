package p458te;

import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import p530we.C12572b;

/* JADX INFO: renamed from: te.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11323c0 {

    /* JADX INFO: renamed from: b */
    public static final C12572b.b f41709b = C12572b.b.f45921b;

    /* JADX INFO: renamed from: a */
    public final SecretKey f41710a;

    public C11323c0(byte[] bArr) throws GeneralSecurityException {
        if (!f41709b.mo48126a()) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f41710a = C11338k.m44374c(bArr);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m44329a(byte[] bArr, byte[] bArr2, int i10, byte[] bArr3) throws GeneralSecurityException {
        if (bArr.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        if (bArr2.length < i10 + 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecM44372a = C11338k.m44372a(bArr);
        Cipher cipherM44375d = C11338k.m44375d();
        cipherM44375d.init(2, this.f41710a, algorithmParameterSpecM44372a);
        if (bArr3 != null && bArr3.length != 0) {
            cipherM44375d.updateAAD(bArr3);
        }
        return cipherM44375d.doFinal(bArr2, i10, bArr2.length - i10);
    }

    /* JADX INFO: renamed from: b */
    public byte[] m44330b(byte[] bArr, byte[] bArr2, int i10, byte[] bArr3) throws GeneralSecurityException {
        if (bArr.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        AlgorithmParameterSpec algorithmParameterSpecM44372a = C11338k.m44372a(bArr);
        Cipher cipherM44375d = C11338k.m44375d();
        cipherM44375d.init(1, this.f41710a, algorithmParameterSpecM44372a);
        if (bArr3 != null && bArr3.length != 0) {
            cipherM44375d.updateAAD(bArr3);
        }
        int outputSize = cipherM44375d.getOutputSize(bArr2.length);
        if (outputSize > Integer.MAX_VALUE - i10) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr4 = new byte[i10 + outputSize];
        if (cipherM44375d.doFinal(bArr2, 0, bArr2.length, bArr4, i10) == outputSize) {
            return bArr4;
        }
        throw new GeneralSecurityException("not enough data written");
    }
}
