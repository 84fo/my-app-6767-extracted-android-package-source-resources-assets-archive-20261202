package p458te;

import bf.InterfaceC1227a;
import gf.C5927a;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import p131ff.C5206r;
import p131ff.C5209u;
import re.C10695j;
import re.InterfaceC10677a;
import se.C10950k1;
import ye.C13236s0;

/* JADX INFO: renamed from: te.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11341l0 implements InterfaceC10677a {

    /* JADX INFO: renamed from: a */
    public final byte[] f41733a;

    /* JADX INFO: renamed from: b */
    public final int f41734b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1227a f41735c;

    public C11341l0(byte[] bArr, C5927a c5927a, int i10) {
        this.f41735c = new C5206r(bArr);
        this.f41733a = c5927a.m26155d();
        this.f41734b = i10;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC10677a m44383c(C10950k1 c10950k1) throws GeneralSecurityException {
        if (c10950k1.m43156f().m43189c() < 8 || c10950k1.m43156f().m43189c() > 12) {
            throw new GeneralSecurityException("invalid salt size");
        }
        return new C11341l0(c10950k1.m43154c().m26161d(C10695j.m42114a()), c10950k1.m43155d(), c10950k1.m43156f().m43189c());
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: a */
    public byte[] mo24131a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("plaintext is null");
        }
        byte[] bArrM24207a = C5209u.m24207a(this.f41734b + 12);
        byte[] bArrCopyOf = Arrays.copyOf(bArrM24207a, this.f41734b);
        int i10 = this.f41734b;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrM24207a, i10, i10 + 12);
        byte[] bArrM44330b = new C11323c0(m44384d(bArrCopyOf)).m44330b(bArrCopyOfRange, bArr, this.f41733a.length + this.f41734b + bArrCopyOfRange.length, bArr2);
        byte[] bArr3 = this.f41733a;
        System.arraycopy(bArr3, 0, bArrM44330b, 0, bArr3.length);
        System.arraycopy(bArrM24207a, 0, bArrM44330b, this.f41733a.length, bArrM24207a.length);
        return bArrM44330b;
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: b */
    public byte[] mo24132b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("ciphertext is null");
        }
        int length = bArr.length;
        byte[] bArr3 = this.f41733a;
        if (length < bArr3.length + this.f41734b + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!C13236s0.m50630e(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        int length2 = this.f41733a.length + this.f41734b;
        int i10 = length2 + 12;
        return new C11323c0(m44384d(Arrays.copyOfRange(bArr, this.f41733a.length, length2))).m44329a(Arrays.copyOfRange(bArr, length2, i10), bArr, i10, bArr2);
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m44384d(byte[] bArr) throws GeneralSecurityException {
        byte[] bArr2 = {0, 1, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] bArr3 = {0, 2, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        if (bArr.length > 12 || bArr.length < 8) {
            throw new GeneralSecurityException("invalid salt size");
        }
        System.arraycopy(bArr, 0, bArr2, 4, bArr.length);
        System.arraycopy(bArr, 0, bArr3, 4, bArr.length);
        byte[] bArr4 = new byte[32];
        System.arraycopy(this.f41735c.mo6664a(bArr2, 16), 0, bArr4, 0, 16);
        System.arraycopy(this.f41735c.mo6664a(bArr3, 16), 0, bArr4, 16, 16);
        return bArr4;
    }
}
