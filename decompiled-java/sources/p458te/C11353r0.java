package p458te;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p131ff.C5209u;
import p530we.C12572b;
import re.C10695j;
import re.InterfaceC10677a;
import se.C10965p1;
import ye.C13236s0;

/* JADX INFO: renamed from: te.r0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11353r0 implements InterfaceC10677a {

    /* JADX INFO: renamed from: c */
    public static final C12572b.b f41748c = C12572b.b.f45920a;

    /* JADX INFO: renamed from: a */
    public final byte[] f41749a;

    /* JADX INFO: renamed from: b */
    public final byte[] f41750b;

    public C11353r0(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!f41748c.mo48126a()) {
            throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
        if (!m44412e()) {
            throw new GeneralSecurityException("JCE does not support algorithm: ChaCha20-Poly1305");
        }
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f41749a = bArr;
        this.f41750b = bArr2;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC10677a m44410c(C10965p1 c10965p1) {
        return new C11353r0(c10965p1.m43203c().m26161d(C10695j.m42114a()), c10965p1.m43204d().m26155d());
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m44411d(byte[] bArr) {
        byte[] bArr2 = new byte[12];
        System.arraycopy(bArr, 16, bArr2, 4, 8);
        return bArr2;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m44412e() {
        return C11360v.m44427e() != null;
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: a */
    public byte[] mo24131a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("plaintext is null");
        }
        byte[] bArrM24207a = C5209u.m24207a(24);
        SecretKeySpec secretKeySpec = new SecretKeySpec(C11321b0.m44321a(this.f41749a, bArrM24207a), "ChaCha20");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(m44411d(bArrM24207a));
        Cipher cipherM44427e = C11360v.m44427e();
        cipherM44427e.init(1, secretKeySpec, ivParameterSpec);
        if (bArr2 != null && bArr2.length != 0) {
            cipherM44427e.updateAAD(bArr2);
        }
        int outputSize = cipherM44427e.getOutputSize(bArr.length);
        byte[] bArr3 = this.f41750b;
        if (outputSize > 2147483623 - bArr3.length) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + 24 + outputSize);
        System.arraycopy(bArrM24207a, 0, bArrCopyOf, this.f41750b.length, 24);
        if (cipherM44427e.doFinal(bArr, 0, bArr.length, bArrCopyOf, this.f41750b.length + 24) == outputSize) {
            return bArrCopyOf;
        }
        throw new GeneralSecurityException("not enough data written");
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: b */
    public byte[] mo24132b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("ciphertext is null");
        }
        int length = bArr.length;
        byte[] bArr3 = this.f41750b;
        if (length < bArr3.length + 40) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!C13236s0.m50630e(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArr4 = new byte[24];
        System.arraycopy(bArr, this.f41750b.length, bArr4, 0, 24);
        SecretKeySpec secretKeySpec = new SecretKeySpec(C11321b0.m44321a(this.f41749a, bArr4), "ChaCha20");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(m44411d(bArr4));
        Cipher cipherM44427e = C11360v.m44427e();
        cipherM44427e.init(2, secretKeySpec, ivParameterSpec);
        if (bArr2 != null && bArr2.length != 0) {
            cipherM44427e.updateAAD(bArr2);
        }
        byte[] bArr5 = this.f41750b;
        return cipherM44427e.doFinal(bArr, bArr5.length + 24, (bArr.length - bArr5.length) - 24);
    }
}
