package com.google.android.gms.internal.measurement;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.oa */
/* JADX INFO: loaded from: classes.dex */
public final class C2098oa extends AbstractC2134qa {

    /* JADX INFO: renamed from: d */
    public final byte[] f8788d;

    /* JADX INFO: renamed from: e */
    public final int f8789e;

    /* JADX INFO: renamed from: f */
    public int f8790f;

    public C2098oa(byte[] bArr, int i10, int i11) {
        super(null);
        int length = bArr.length;
        if (((length - i11) | i11) < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i11)));
        }
        this.f8788d = bArr;
        this.f8790f = 0;
        this.f8789e = i11;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: A */
    public final void mo11036A(int i10) throws C2116pa {
        int i11 = this.f8790f;
        try {
            byte[] bArr = this.f8788d;
            bArr[i11] = (byte) i10;
            bArr[i11 + 1] = (byte) (i10 >> 8);
            bArr[i11 + 2] = (byte) (i10 >> 16);
            bArr[i11 + 3] = (byte) (i10 >> 24);
            this.f8790f = i11 + 4;
        } catch (IndexOutOfBoundsException e10) {
            throw new C2116pa(i11, this.f8789e, 4, e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: B */
    public final void mo11037B(long j10) throws C2116pa {
        int i10;
        IndexOutOfBoundsException indexOutOfBoundsException;
        boolean z10 = AbstractC2134qa.f8836c;
        int i11 = this.f8790f;
        if (!z10 || this.f8789e - i11 < 10) {
            while ((j10 & (-128)) != 0) {
                try {
                    int i12 = i11 + 1;
                    try {
                        this.f8788d[i11] = (byte) (((int) j10) | Barcode.FORMAT_ITF);
                        j10 >>>= 7;
                        i11 = i12;
                    } catch (IndexOutOfBoundsException e10) {
                        indexOutOfBoundsException = e10;
                        i11 = i12;
                        throw new C2116pa(i11, this.f8789e, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e11) {
                    indexOutOfBoundsException = e11;
                }
            }
            i10 = i11 + 1;
            try {
                this.f8788d[i11] = (byte) j10;
            } catch (IndexOutOfBoundsException e12) {
                indexOutOfBoundsException = e12;
                i11 = i10;
                throw new C2116pa(i11, this.f8789e, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j10 & (-128)) != 0) {
                C2245wd.m11407u(this.f8788d, i11, (byte) (((int) j10) | Barcode.FORMAT_ITF));
                j10 >>>= 7;
                i11++;
            }
            i10 = i11 + 1;
            C2245wd.m11407u(this.f8788d, i11, (byte) j10);
        }
        this.f8790f = i10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: C */
    public final void mo11038C(long j10) throws C2116pa {
        int i10 = this.f8790f;
        try {
            byte[] bArr = this.f8788d;
            bArr[i10] = (byte) j10;
            bArr[i10 + 1] = (byte) (j10 >> 8);
            bArr[i10 + 2] = (byte) (j10 >> 16);
            bArr[i10 + 3] = (byte) (j10 >> 24);
            bArr[i10 + 4] = (byte) (j10 >> 32);
            bArr[i10 + 5] = (byte) (j10 >> 40);
            bArr[i10 + 6] = (byte) (j10 >> 48);
            bArr[i10 + 7] = (byte) (j10 >> 56);
            this.f8790f = i10 + 8;
        } catch (IndexOutOfBoundsException e10) {
            throw new C2116pa(i10, this.f8789e, 8, e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: D */
    public final void mo11039D(byte[] bArr, int i10, int i11) {
        m11042H(bArr, 0, i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: E */
    public final void mo11040E(String str) throws C2116pa {
        int i10 = this.f8790f;
        try {
            int iM11098G = AbstractC2134qa.m11098G(str.length() * 3);
            int iM11098G2 = AbstractC2134qa.m11098G(str.length());
            if (iM11098G2 != iM11098G) {
                mo11060z(C2299zd.m11524b(str));
                byte[] bArr = this.f8788d;
                int i11 = this.f8790f;
                this.f8790f = C2299zd.m11525c(str, bArr, i11, this.f8789e - i11);
                return;
            }
            int i12 = i10 + iM11098G2;
            this.f8790f = i12;
            int iM11525c = C2299zd.m11525c(str, this.f8788d, i12, this.f8789e - i12);
            this.f8790f = i10;
            mo11060z((iM11525c - i10) - iM11098G2);
            this.f8790f = iM11525c;
        } catch (C2281yd e10) {
            this.f8790f = i10;
            m11106f(str, e10);
        } catch (IndexOutOfBoundsException e11) {
            throw new C2116pa(e11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: F */
    public final int mo11041F() {
        return this.f8789e - this.f8790f;
    }

    /* JADX INFO: renamed from: H */
    public final void m11042H(byte[] bArr, int i10, int i11) {
        try {
            System.arraycopy(bArr, 0, this.f8788d, this.f8790f, i11);
            this.f8790f += i11;
        } catch (IndexOutOfBoundsException e10) {
            throw new C2116pa(this.f8790f, this.f8789e, i11, e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: i */
    public final void mo11043i(int i10, int i11) throws C2116pa {
        mo11060z((i10 << 3) | i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: j */
    public final void mo11044j(int i10, int i11) throws C2116pa {
        mo11060z(i10 << 3);
        mo11059y(i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: k */
    public final void mo11045k(int i10, int i11) throws C2116pa {
        mo11060z(i10 << 3);
        mo11060z(i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: l */
    public final void mo11046l(int i10, int i11) throws C2116pa {
        mo11060z((i10 << 3) | 5);
        mo11036A(i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: m */
    public final void mo11047m(int i10, long j10) throws C2116pa {
        mo11060z(i10 << 3);
        mo11037B(j10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: n */
    public final void mo11048n(int i10, long j10) throws C2116pa {
        mo11060z((i10 << 3) | 1);
        mo11038C(j10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: o */
    public final void mo11049o(int i10, boolean z10) throws C2116pa {
        mo11060z(i10 << 3);
        mo11058x(z10 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: p */
    public final void mo11050p(int i10, String str) throws C2116pa {
        mo11060z((i10 << 3) | 2);
        mo11040E(str);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: q */
    public final void mo11051q(int i10, AbstractC2043la abstractC2043la) throws C2116pa {
        mo11060z((i10 << 3) | 2);
        mo11052r(abstractC2043la);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: r */
    public final void mo11052r(AbstractC2043la abstractC2043la) throws C2116pa {
        mo11060z(abstractC2043la.mo10609d());
        abstractC2043la.mo10763f(this);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: s */
    public final void mo11053s(byte[] bArr, int i10, int i11) throws C2116pa {
        mo11060z(i11);
        m11042H(bArr, 0, i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: t */
    public final void mo11054t(int i10, InterfaceC2172sc interfaceC2172sc, InterfaceC1895dd interfaceC1895dd) throws C2116pa {
        mo11060z((i10 << 3) | 2);
        mo11060z(((AbstractC2223v9) interfaceC2172sc).mo10779g(interfaceC1895dd));
        interfaceC1895dd.mo10311e(interfaceC2172sc, this.f8837a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: u */
    public final void mo11055u(int i10, InterfaceC2172sc interfaceC2172sc) throws C2116pa {
        mo11060z(11);
        mo11045k(2, i10);
        mo11060z(26);
        mo11057w(interfaceC2172sc);
        mo11060z(12);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: v */
    public final void mo11056v(int i10, AbstractC2043la abstractC2043la) throws C2116pa {
        mo11060z(11);
        mo11045k(2, i10);
        mo11051q(3, abstractC2043la);
        mo11060z(12);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: w */
    public final void mo11057w(InterfaceC2172sc interfaceC2172sc) throws C2116pa {
        mo11060z(interfaceC2172sc.mo10776a());
        interfaceC2172sc.mo10777c(this);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: x */
    public final void mo11058x(byte b) throws C2116pa {
        int i10 = this.f8790f;
        try {
            int i11 = i10 + 1;
            try {
                this.f8788d[i10] = b;
                this.f8790f = i11;
            } catch (IndexOutOfBoundsException e10) {
                e = e10;
                i10 = i11;
                throw new C2116pa(i10, this.f8789e, 1, e);
            }
        } catch (IndexOutOfBoundsException e11) {
            e = e11;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: y */
    public final void mo11059y(int i10) throws C2116pa {
        if (i10 >= 0) {
            mo11060z(i10);
        } else {
            mo11037B(i10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134qa
    /* JADX INFO: renamed from: z */
    public final void mo11060z(int i10) throws C2116pa {
        int i11;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i12 = this.f8790f;
        while ((i10 & (-128)) != 0) {
            try {
                i11 = i12 + 1;
                try {
                    this.f8788d[i12] = (byte) (i10 | Barcode.FORMAT_ITF);
                    i10 >>>= 7;
                    i12 = i11;
                } catch (IndexOutOfBoundsException e10) {
                    indexOutOfBoundsException = e10;
                    i12 = i11;
                    throw new C2116pa(i12, this.f8789e, 1, indexOutOfBoundsException);
                }
            } catch (IndexOutOfBoundsException e11) {
                indexOutOfBoundsException = e11;
                throw new C2116pa(i12, this.f8789e, 1, indexOutOfBoundsException);
            }
        }
        i11 = i12 + 1;
        this.f8788d[i12] = (byte) i10;
        this.f8790f = i11;
    }
}
