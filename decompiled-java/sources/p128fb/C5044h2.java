package p128fb;

import java.io.Serializable;

/* JADX INFO: renamed from: fb.h2 */
/* JADX INFO: loaded from: classes.dex */
public final class C5044h2 extends AbstractC5050i2 implements Serializable {

    /* JADX INFO: renamed from: b */
    public final byte[] f20260b;

    public C5044h2(byte[] bArr) {
        bArr.getClass();
        this.f20260b = bArr;
    }

    @Override // p128fb.AbstractC5050i2
    /* JADX INFO: renamed from: a */
    public final int mo23932a() {
        byte[] bArr = this.f20260b;
        int length = bArr.length;
        if (length < 4) {
            throw new IllegalStateException(C5090p0.m24006a("HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", Integer.valueOf(length)));
        }
        int i10 = bArr[0] & 255;
        int i11 = bArr[1] & 255;
        int i12 = bArr[2] & 255;
        return ((bArr[3] & 255) << 24) | i10 | (i11 << 8) | (i12 << 16);
    }

    @Override // p128fb.AbstractC5050i2
    /* JADX INFO: renamed from: b */
    public final int mo23933b() {
        return this.f20260b.length * 8;
    }

    @Override // p128fb.AbstractC5050i2
    /* JADX INFO: renamed from: c */
    public final boolean mo23934c(AbstractC5050i2 abstractC5050i2) {
        if (this.f20260b.length != abstractC5050i2.mo23936e().length) {
            return false;
        }
        boolean z10 = true;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f20260b;
            if (i10 >= bArr.length) {
                return z10;
            }
            z10 &= bArr[i10] == abstractC5050i2.mo23936e()[i10];
            i10++;
        }
    }

    @Override // p128fb.AbstractC5050i2
    /* JADX INFO: renamed from: d */
    public final byte[] mo23935d() {
        return (byte[]) this.f20260b.clone();
    }

    @Override // p128fb.AbstractC5050i2
    /* JADX INFO: renamed from: e */
    public final byte[] mo23936e() {
        return this.f20260b;
    }
}
