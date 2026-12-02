package p131ff;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p530we.C12572b;

/* JADX INFO: renamed from: ff.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5187a implements InterfaceC5205q {

    /* JADX INFO: renamed from: d */
    public static final C12572b.b f20545d = C12572b.b.f45921b;

    /* JADX INFO: renamed from: e */
    public static final ThreadLocal<Cipher> f20546e = new a();

    /* JADX INFO: renamed from: a */
    public final SecretKeySpec f20547a;

    /* JADX INFO: renamed from: b */
    public final int f20548b;

    /* JADX INFO: renamed from: c */
    public final int f20549c;

    /* JADX INFO: renamed from: ff.a$a */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return C5201m.f20626b.m24185a("AES/CTR/NoPadding");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public C5187a(byte[] bArr, int i10) throws GeneralSecurityException {
        if (!f20545d.mo48126a()) {
            throw new GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
        }
        C5188a0.m24123a(bArr.length);
        this.f20547a = new SecretKeySpec(bArr, "AES");
        int blockSize = f20546e.get().getBlockSize();
        this.f20549c = blockSize;
        if (i10 < 12 || i10 > blockSize) {
            throw new GeneralSecurityException("invalid IV size");
        }
        this.f20548b = i10;
    }

    @Override // p131ff.InterfaceC5205q
    /* JADX INFO: renamed from: a */
    public byte[] mo24119a(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.f20548b;
        if (length > Integer.MAX_VALUE - i10) {
            throw new GeneralSecurityException("plaintext length can not exceed " + (Integer.MAX_VALUE - this.f20548b));
        }
        byte[] bArr2 = new byte[bArr.length + i10];
        byte[] bArrM24207a = C5209u.m24207a(i10);
        System.arraycopy(bArrM24207a, 0, bArr2, 0, this.f20548b);
        m24121c(bArr, 0, bArr.length, bArr2, this.f20548b, bArrM24207a, true);
        return bArr2;
    }

    @Override // p131ff.InterfaceC5205q
    /* JADX INFO: renamed from: b */
    public byte[] mo24120b(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.f20548b;
        if (length < i10) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        int length2 = bArr.length;
        int i11 = this.f20548b;
        byte[] bArr3 = new byte[length2 - i11];
        m24121c(bArr, i11, bArr.length - i11, bArr3, 0, bArr2, false);
        return bArr3;
    }

    /* JADX INFO: renamed from: c */
    public final void m24121c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, byte[] bArr3, boolean z10) throws GeneralSecurityException {
        Cipher cipher = f20546e.get();
        byte[] bArr4 = new byte[this.f20549c];
        System.arraycopy(bArr3, 0, bArr4, 0, this.f20548b);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        if (z10) {
            cipher.init(1, this.f20547a, ivParameterSpec);
        } else {
            cipher.init(2, this.f20547a, ivParameterSpec);
        }
        if (cipher.doFinal(bArr, i10, i11, bArr2, i12) != i11) {
            throw new GeneralSecurityException("stored output's length does not match input's length");
        }
    }
}
