package p131ff;

import af.C0167f;
import bf.InterfaceC1227a;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import p530we.C12572b;

/* JADX INFO: renamed from: ff.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C5206r implements InterfaceC1227a {

    /* JADX INFO: renamed from: d */
    public static final C12572b.b f20643d = C12572b.b.f45920a;

    /* JADX INFO: renamed from: e */
    public static final ThreadLocal<Cipher> f20644e = new a();

    /* JADX INFO: renamed from: a */
    public final SecretKey f20645a;

    /* JADX INFO: renamed from: b */
    public byte[] f20646b;

    /* JADX INFO: renamed from: c */
    public byte[] f20647c;

    /* JADX INFO: renamed from: ff.r$a */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return C5201m.f20626b.m24185a("AES/ECB/NoPadding");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public C5206r(byte[] bArr) throws GeneralSecurityException {
        C5188a0.m24123a(bArr.length);
        this.f20645a = new SecretKeySpec(bArr, "AES");
        m24200c();
    }

    /* JADX INFO: renamed from: b */
    public static int m24197b(int i10) {
        if (i10 == 0) {
            return 1;
        }
        return ((i10 - 1) / 16) + 1;
    }

    /* JADX INFO: renamed from: d */
    public static Cipher m24198d() throws GeneralSecurityException {
        if (f20643d.mo48126a()) {
            return f20644e.get();
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    /* JADX INFO: renamed from: e */
    public static void m24199e(byte[] bArr, byte[] bArr2, int i10, byte[] bArr3) {
        for (int i11 = 0; i11 < 16; i11++) {
            bArr3[i11] = (byte) (bArr[i11] ^ bArr2[i11 + i10]);
        }
    }

    @Override // bf.InterfaceC1227a
    /* JADX INFO: renamed from: a */
    public byte[] mo6664a(byte[] bArr, int i10) throws GeneralSecurityException {
        if (i10 > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        Cipher cipherM24198d = m24198d();
        cipherM24198d.init(1, this.f20645a);
        int iM24197b = m24197b(bArr.length);
        byte[] bArrM24150d = iM24197b * 16 == bArr.length ? C5193e.m24150d(bArr, (iM24197b - 1) * 16, this.f20646b, 0, 16) : C5193e.m24151e(C0167f.m489a(Arrays.copyOfRange(bArr, (iM24197b - 1) * 16, bArr.length)), this.f20647c);
        byte[] bArr2 = new byte[16];
        byte[] bArr3 = new byte[16];
        for (int i11 = 0; i11 < iM24197b - 1; i11++) {
            m24199e(bArr2, bArr, i11 * 16, bArr3);
            if (cipherM24198d.doFinal(bArr3, 0, 16, bArr2) != 16) {
                throw new IllegalStateException("Cipher didn't write full block");
            }
        }
        m24199e(bArr2, bArrM24150d, 0, bArr3);
        if (cipherM24198d.doFinal(bArr3, 0, 16, bArr2) == 16) {
            return 16 == i10 ? bArr2 : Arrays.copyOf(bArr2, i10);
        }
        throw new IllegalStateException("Cipher didn't write full block");
    }

    /* JADX INFO: renamed from: c */
    public final void m24200c() throws GeneralSecurityException {
        Cipher cipherM24198d = m24198d();
        cipherM24198d.init(1, this.f20645a);
        byte[] bArrM490b = C0167f.m490b(cipherM24198d.doFinal(new byte[16]));
        this.f20646b = bArrM490b;
        this.f20647c = C0167f.m490b(bArrM490b);
    }
}
