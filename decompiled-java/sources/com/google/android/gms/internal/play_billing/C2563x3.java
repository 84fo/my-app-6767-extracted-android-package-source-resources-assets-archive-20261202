package com.google.android.gms.internal.play_billing;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.x3 */
/* JADX INFO: loaded from: classes.dex */
public final class C2563x3 extends AbstractC2311a4 {

    /* JADX INFO: renamed from: c */
    public final byte[] f9583c;

    /* JADX INFO: renamed from: d */
    public final int f9584d;

    /* JADX INFO: renamed from: e */
    public int f9585e;

    public C2563x3(byte[] bArr, int i10, int i11) {
        super(null);
        int length = bArr.length;
        if (((length - i11) | i11) < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i11)));
        }
        this.f9583c = bArr;
        this.f9585e = 0;
        this.f9584d = i11;
    }

    /* JADX INFO: renamed from: A */
    public final void m12201A(String str) throws C2574y3 {
        int i10 = this.f9585e;
        try {
            int iM11552v = AbstractC2311a4.m11552v(str.length() * 3);
            int iM11552v2 = AbstractC2311a4.m11552v(str.length());
            if (iM11552v2 != iM11552v) {
                int i11 = C2358e7.f9132a;
                mo11570r(C2336c7.m11721b(str));
                byte[] bArr = this.f9583c;
                int i12 = this.f9585e;
                this.f9585e = C2358e7.m11759a(str, bArr, i12, bArr.length - i12);
                return;
            }
            int i13 = i10 + iM11552v2;
            this.f9585e = i13;
            byte[] bArr2 = this.f9583c;
            int iM11759a = C2358e7.m11759a(str, bArr2, i13, bArr2.length - i13);
            this.f9585e = i10;
            mo11570r((iM11759a - i10) - iM11552v2);
            this.f9585e = iM11759a;
        } catch (IndexOutOfBoundsException e10) {
            throw new C2574y3(e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2311a4
    /* JADX INFO: renamed from: c */
    public final int mo11555c() {
        return this.f9584d - this.f9585e;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2311a4
    /* JADX INFO: renamed from: d */
    public final void mo11556d(byte b) throws C2574y3 {
        int i10 = this.f9585e;
        try {
            int i11 = i10 + 1;
            try {
                this.f9583c[i10] = b;
                this.f9585e = i11;
            } catch (IndexOutOfBoundsException e10) {
                e = e10;
                i10 = i11;
                throw new C2574y3(i10, this.f9584d, 1, e);
            }
        } catch (IndexOutOfBoundsException e11) {
            e = e11;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2311a4
    /* JADX INFO: renamed from: e */
    public final void mo11557e(int i10, boolean z10) throws C2574y3 {
        mo11570r(i10 << 3);
        mo11556d(z10 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2311a4
    /* JADX INFO: renamed from: f */
    public final void mo11558f(int i10, AbstractC2508s3 abstractC2508s3) throws C2574y3 {
        mo11570r((i10 << 3) | 2);
        m12203y(abstractC2508s3);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2311a4
    /* JADX INFO: renamed from: g */
    public final void mo11559g(int i10, int i11) throws C2574y3 {
        mo11570r((i10 << 3) | 5);
        mo11560h(i11);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2311a4
    /* JADX INFO: renamed from: h */
    public final void mo11560h(int i10) throws C2574y3 {
        int i11 = this.f9585e;
        try {
            byte[] bArr = this.f9583c;
            bArr[i11] = (byte) i10;
            bArr[i11 + 1] = (byte) (i10 >> 8);
            bArr[i11 + 2] = (byte) (i10 >> 16);
            bArr[i11 + 3] = (byte) (i10 >> 24);
            this.f9585e = i11 + 4;
        } catch (IndexOutOfBoundsException e10) {
            throw new C2574y3(i11, this.f9584d, 4, e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2311a4
    /* JADX INFO: renamed from: i */
    public final void mo11561i(int i10, long j10) throws C2574y3 {
        mo11570r((i10 << 3) | 1);
        mo11562j(j10);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2311a4
    /* JADX INFO: renamed from: j */
    public final void mo11562j(long j10) throws C2574y3 {
        int i10 = this.f9585e;
        try {
            byte[] bArr = this.f9583c;
            bArr[i10] = (byte) j10;
            bArr[i10 + 1] = (byte) (j10 >> 8);
            bArr[i10 + 2] = (byte) (j10 >> 16);
            bArr[i10 + 3] = (byte) (j10 >> 24);
            bArr[i10 + 4] = (byte) (j10 >> 32);
            bArr[i10 + 5] = (byte) (j10 >> 40);
            bArr[i10 + 6] = (byte) (j10 >> 48);
            bArr[i10 + 7] = (byte) (j10 >> 56);
            this.f9585e = i10 + 8;
        } catch (IndexOutOfBoundsException e10) {
            throw new C2574y3(i10, this.f9584d, 8, e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2311a4
    /* JADX INFO: renamed from: k */
    public final void mo11563k(int i10, int i11) throws C2574y3 {
        mo11570r(i10 << 3);
        mo11564l(i11);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2311a4
    /* JADX INFO: renamed from: l */
    public final void mo11564l(int i10) throws C2574y3 {
        if (i10 >= 0) {
            mo11570r(i10);
        } else {
            mo11572t(i10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2311a4
    /* JADX INFO: renamed from: m */
    public final void mo11565m(int i10, InterfaceC2565x5 interfaceC2565x5) throws C2574y3 {
        mo11570r(11);
        mo11569q(2, i10);
        mo11570r(26);
        m12204z(interfaceC2565x5);
        mo11570r(12);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2311a4
    /* JADX INFO: renamed from: n */
    public final void mo11566n(int i10, AbstractC2508s3 abstractC2508s3) throws C2574y3 {
        mo11570r(11);
        mo11569q(2, i10);
        mo11558f(3, abstractC2508s3);
        mo11570r(12);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2311a4
    /* JADX INFO: renamed from: o */
    public final void mo11567o(int i10, String str) throws C2574y3 {
        mo11570r((i10 << 3) | 2);
        m12201A(str);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2311a4
    /* JADX INFO: renamed from: p */
    public final void mo11568p(int i10, int i11) throws C2574y3 {
        mo11570r((i10 << 3) | i11);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2311a4
    /* JADX INFO: renamed from: q */
    public final void mo11569q(int i10, int i11) throws C2574y3 {
        mo11570r(i10 << 3);
        mo11570r(i11);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2311a4
    /* JADX INFO: renamed from: r */
    public final void mo11570r(int i10) throws C2574y3 {
        int i11;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i12 = this.f9585e;
        while ((i10 & (-128)) != 0) {
            try {
                i11 = i12 + 1;
                try {
                    this.f9583c[i12] = (byte) (i10 | Barcode.FORMAT_ITF);
                    i10 >>>= 7;
                    i12 = i11;
                } catch (IndexOutOfBoundsException e10) {
                    indexOutOfBoundsException = e10;
                    i12 = i11;
                    throw new C2574y3(i12, this.f9584d, 1, indexOutOfBoundsException);
                }
            } catch (IndexOutOfBoundsException e11) {
                indexOutOfBoundsException = e11;
                throw new C2574y3(i12, this.f9584d, 1, indexOutOfBoundsException);
            }
        }
        i11 = i12 + 1;
        this.f9583c[i12] = (byte) i10;
        this.f9585e = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2311a4
    /* JADX INFO: renamed from: s */
    public final void mo11571s(int i10, long j10) throws C2574y3 {
        mo11570r(i10 << 3);
        mo11572t(j10);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2311a4
    /* JADX INFO: renamed from: t */
    public final void mo11572t(long j10) throws C2574y3 {
        int i10;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i11 = this.f9585e;
        if (!AbstractC2311a4.f9069b || this.f9584d - i11 < 10) {
            int i12 = i11;
            while ((j10 & (-128)) != 0) {
                try {
                    int i13 = i12 + 1;
                    try {
                        this.f9583c[i12] = (byte) (((int) j10) | Barcode.FORMAT_ITF);
                        j10 >>>= 7;
                        i12 = i13;
                    } catch (IndexOutOfBoundsException e10) {
                        indexOutOfBoundsException = e10;
                        i12 = i13;
                        throw new C2574y3(i12, this.f9584d, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e11) {
                    indexOutOfBoundsException = e11;
                }
            }
            i10 = i12 + 1;
            try {
                this.f9583c[i12] = (byte) j10;
            } catch (IndexOutOfBoundsException e12) {
                indexOutOfBoundsException = e12;
                i12 = i10;
                throw new C2574y3(i12, this.f9584d, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j10 & (-128)) != 0) {
                C2314a7.m11633r(this.f9583c, i11, (byte) (((int) j10) | Barcode.FORMAT_ITF));
                j10 >>>= 7;
                i11++;
            }
            i10 = i11 + 1;
            C2314a7.m11633r(this.f9583c, i11, (byte) j10);
        }
        this.f9585e = i10;
    }

    /* JADX INFO: renamed from: x */
    public final void m12202x(byte[] bArr, int i10, int i11) throws C2574y3 {
        try {
            System.arraycopy(bArr, i10, this.f9583c, this.f9585e, i11);
            this.f9585e += i11;
        } catch (IndexOutOfBoundsException e10) {
            throw new C2574y3(this.f9585e, this.f9584d, i11, e10);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m12203y(AbstractC2508s3 abstractC2508s3) throws C2574y3 {
        mo11570r(abstractC2508s3.mo11966d());
        abstractC2508s3.mo11969g(this);
    }

    /* JADX INFO: renamed from: z */
    public final void m12204z(InterfaceC2565x5 interfaceC2565x5) throws C2574y3 {
        mo11570r(interfaceC2565x5.zzn());
        interfaceC2565x5.mo12128a(this);
    }
}
