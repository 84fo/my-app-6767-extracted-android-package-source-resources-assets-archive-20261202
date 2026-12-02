package p131ff;

import gf.C5927a;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import p458te.C11338k;
import p530we.C12572b;
import re.C10695j;
import re.InterfaceC10677a;
import se.C10966q;
import ye.C13236s0;

/* JADX INFO: renamed from: ff.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5191c implements InterfaceC10677a {

    /* JADX INFO: renamed from: c */
    public static final C12572b.b f20563c = C12572b.b.f45921b;

    /* JADX INFO: renamed from: a */
    public final SecretKey f20564a;

    /* JADX INFO: renamed from: b */
    public final byte[] f20565b;

    public C5191c(byte[] bArr, C5927a c5927a) throws GeneralSecurityException {
        if (!f20563c.mo48126a()) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f20564a = C11338k.m44374c(bArr);
        this.f20565b = c5927a.m26155d();
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC10677a m24140c(C10966q c10966q) throws GeneralSecurityException {
        if (c10966q.m43209e().m43245c() != 12) {
            throw new GeneralSecurityException("Expected IV Size 12, got " + c10966q.m43209e().m43245c());
        }
        if (c10966q.m43209e().m43247e() == 16) {
            return new C5191c(c10966q.m43207c().m26161d(C10695j.m42114a()), c10966q.m43208d());
        }
        throw new GeneralSecurityException("Expected tag Size 16, got " + c10966q.m43209e().m43247e());
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: a */
    public byte[] mo24131a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("plaintext is null");
        }
        byte[] bArrM24207a = C5209u.m24207a(12);
        AlgorithmParameterSpec algorithmParameterSpecM44372a = C11338k.m44372a(bArrM24207a);
        Cipher cipherM44375d = C11338k.m44375d();
        cipherM44375d.init(1, this.f20564a, algorithmParameterSpecM44372a);
        if (bArr2 != null && bArr2.length != 0) {
            cipherM44375d.updateAAD(bArr2);
        }
        int outputSize = cipherM44375d.getOutputSize(bArr.length);
        byte[] bArr3 = this.f20565b;
        if (outputSize > 2147483635 - bArr3.length) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + 12 + outputSize);
        System.arraycopy(bArrM24207a, 0, bArrCopyOf, this.f20565b.length, 12);
        if (cipherM44375d.doFinal(bArr, 0, bArr.length, bArrCopyOf, this.f20565b.length + 12) == outputSize) {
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
        byte[] bArr3 = this.f20565b;
        if (length < bArr3.length + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!C13236s0.m50630e(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        AlgorithmParameterSpec algorithmParameterSpecM44373b = C11338k.m44373b(bArr, this.f20565b.length, 12);
        Cipher cipherM44375d = C11338k.m44375d();
        cipherM44375d.init(2, this.f20564a, algorithmParameterSpecM44373b);
        if (bArr2 != null && bArr2.length != 0) {
            cipherM44375d.updateAAD(bArr2);
        }
        byte[] bArr4 = this.f20565b;
        return cipherM44375d.doFinal(bArr, bArr4.length + 12, (bArr.length - bArr4.length) - 12);
    }
}
