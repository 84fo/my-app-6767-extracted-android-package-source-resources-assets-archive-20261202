package com.google.crypto.tink.shaded.protobuf;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2788i {

    /* JADX INFO: renamed from: f */
    public static volatile int f10937f = 100;

    /* JADX INFO: renamed from: a */
    public int f10938a;

    /* JADX INFO: renamed from: b */
    public int f10939b;

    /* JADX INFO: renamed from: c */
    public int f10940c;

    /* JADX INFO: renamed from: d */
    public C2791j f10941d;

    /* JADX INFO: renamed from: e */
    public boolean f10942e;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i$b */
    public static final class b extends AbstractC2788i {

        /* JADX INFO: renamed from: g */
        public final byte[] f10943g;

        /* JADX INFO: renamed from: h */
        public final boolean f10944h;

        /* JADX INFO: renamed from: i */
        public int f10945i;

        /* JADX INFO: renamed from: j */
        public int f10946j;

        /* JADX INFO: renamed from: k */
        public int f10947k;

        /* JADX INFO: renamed from: l */
        public int f10948l;

        /* JADX INFO: renamed from: m */
        public int f10949m;

        /* JADX INFO: renamed from: n */
        public boolean f10950n;

        /* JADX INFO: renamed from: o */
        public int f10951o;

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: A */
        public String mo13945A() throws C2768b0 {
            int iM13975L = m13975L();
            if (iM13975L > 0) {
                int i10 = this.f10945i;
                int i11 = this.f10947k;
                if (iM13975L <= i10 - i11) {
                    String str = new String(this.f10943g, i11, iM13975L, C2765a0.f10867b);
                    this.f10947k += iM13975L;
                    return str;
                }
            }
            if (iM13975L == 0) {
                return BuildConfig.FLAVOR;
            }
            if (iM13975L < 0) {
                throw C2768b0.m13759g();
            }
            throw C2768b0.m13763m();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: B */
        public String mo13946B() throws C2768b0 {
            int iM13975L = m13975L();
            if (iM13975L > 0) {
                int i10 = this.f10945i;
                int i11 = this.f10947k;
                if (iM13975L <= i10 - i11) {
                    String strM14493e = C2817r1.m14493e(this.f10943g, i11, iM13975L);
                    this.f10947k += iM13975L;
                    return strM14493e;
                }
            }
            if (iM13975L == 0) {
                return BuildConfig.FLAVOR;
            }
            if (iM13975L <= 0) {
                throw C2768b0.m13759g();
            }
            throw C2768b0.m13763m();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: C */
        public int mo13947C() throws C2768b0 {
            if (mo13955f()) {
                this.f10949m = 0;
                return 0;
            }
            int iM13975L = m13975L();
            this.f10949m = iM13975L;
            if (C2820s1.m14536a(iM13975L) != 0) {
                return this.f10949m;
            }
            throw C2768b0.m13755c();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: D */
        public int mo13948D() {
            return m13975L();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: E */
        public long mo13949E() {
            return m13976M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: F */
        public boolean mo13950F(int i10) throws C2768b0 {
            int iM14537b = C2820s1.m14537b(i10);
            if (iM14537b == 0) {
                m13980Q();
                return true;
            }
            if (iM14537b == 1) {
                m13979P(8);
                return true;
            }
            if (iM14537b == 2) {
                m13979P(m13975L());
                return true;
            }
            if (iM14537b == 3) {
                m13951G();
                mo13952a(C2820s1.m14538c(C2820s1.m14536a(i10), 4));
                return true;
            }
            if (iM14537b == 4) {
                return false;
            }
            if (iM14537b != 5) {
                throw C2768b0.m13757e();
            }
            m13979P(4);
            return true;
        }

        /* JADX INFO: renamed from: H */
        public byte m13971H() throws C2768b0 {
            int i10 = this.f10947k;
            if (i10 == this.f10945i) {
                throw C2768b0.m13763m();
            }
            byte[] bArr = this.f10943g;
            this.f10947k = i10 + 1;
            return bArr[i10];
        }

        /* JADX INFO: renamed from: I */
        public byte[] m13972I(int i10) throws C2768b0 {
            if (i10 > 0) {
                int i11 = this.f10945i;
                int i12 = this.f10947k;
                if (i10 <= i11 - i12) {
                    int i13 = i10 + i12;
                    this.f10947k = i13;
                    return Arrays.copyOfRange(this.f10943g, i12, i13);
                }
            }
            if (i10 > 0) {
                throw C2768b0.m13763m();
            }
            if (i10 == 0) {
                return C2765a0.f10869d;
            }
            throw C2768b0.m13759g();
        }

        /* JADX INFO: renamed from: J */
        public int m13973J() throws C2768b0 {
            int i10 = this.f10947k;
            if (this.f10945i - i10 < 4) {
                throw C2768b0.m13763m();
            }
            byte[] bArr = this.f10943g;
            this.f10947k = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        /* JADX INFO: renamed from: K */
        public long m13974K() throws C2768b0 {
            int i10 = this.f10947k;
            if (this.f10945i - i10 < 8) {
                throw C2768b0.m13763m();
            }
            byte[] bArr = this.f10943g;
            this.f10947k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        /* JADX INFO: renamed from: L */
        public int m13975L() {
            int i10;
            int i11 = this.f10947k;
            int i12 = this.f10945i;
            if (i12 != i11) {
                byte[] bArr = this.f10943g;
                int i13 = i11 + 1;
                byte b = bArr[i11];
                if (b >= 0) {
                    this.f10947k = i13;
                    return b;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b;
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b10 = bArr[i18];
                                int i20 = (i19 ^ (b10 << 28)) ^ 266354560;
                                if (b10 < 0) {
                                    i18 = i11 + 6;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 7;
                                        if (bArr[i18] < 0) {
                                            i18 = i11 + 8;
                                            if (bArr[i16] < 0) {
                                                i16 = i11 + 9;
                                                if (bArr[i18] < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i16] >= 0) {
                                                        i14 = i21;
                                                        i10 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i20;
                                }
                                i10 = i20;
                            }
                            i14 = i18;
                        }
                        i14 = i16;
                    }
                    this.f10947k = i14;
                    return i10;
                }
            }
            return (int) m13977N();
        }

        /* JADX INFO: renamed from: M */
        public long m13976M() {
            long j10;
            long j11;
            long j12;
            int i10 = this.f10947k;
            int i11 = this.f10945i;
            if (i11 != i10) {
                byte[] bArr = this.f10943g;
                int i12 = i10 + 1;
                byte b = bArr[i10];
                if (b >= 0) {
                    this.f10947k = i12;
                    return b;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b;
                    if (i14 < 0) {
                        j10 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                long j13 = (-2080896) ^ i18;
                                i13 = i17;
                                j10 = j13;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    int i19 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i19]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i19 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i19]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i20;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j10 = j16 ^ j11;
                                    i13 = i19;
                                }
                                j10 = j15 ^ j12;
                            }
                        }
                    }
                    this.f10947k = i13;
                    return j10;
                }
            }
            return m13977N();
        }

        /* JADX INFO: renamed from: N */
        public long m13977N() throws C2768b0 {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bM13971H = m13971H();
                j10 |= ((long) (bM13971H & 127)) << i10;
                if ((bM13971H & 128) == 0) {
                    return j10;
                }
            }
            throw C2768b0.m13758f();
        }

        /* JADX INFO: renamed from: O */
        public final void m13978O() {
            int i10 = this.f10945i + this.f10946j;
            this.f10945i = i10;
            int i11 = i10 - this.f10948l;
            int i12 = this.f10951o;
            if (i11 <= i12) {
                this.f10946j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f10946j = i13;
            this.f10945i = i10 - i13;
        }

        /* JADX INFO: renamed from: P */
        public void m13979P(int i10) throws C2768b0 {
            if (i10 >= 0) {
                int i11 = this.f10945i;
                int i12 = this.f10947k;
                if (i10 <= i11 - i12) {
                    this.f10947k = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw C2768b0.m13763m();
            }
            throw C2768b0.m13759g();
        }

        /* JADX INFO: renamed from: Q */
        public final void m13980Q() throws C2768b0 {
            if (this.f10945i - this.f10947k >= 10) {
                m13981R();
            } else {
                m13982S();
            }
        }

        /* JADX INFO: renamed from: R */
        public final void m13981R() throws C2768b0 {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f10943g;
                int i11 = this.f10947k;
                this.f10947k = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw C2768b0.m13758f();
        }

        /* JADX INFO: renamed from: S */
        public final void m13982S() throws C2768b0 {
            for (int i10 = 0; i10 < 10; i10++) {
                if (m13971H() >= 0) {
                    return;
                }
            }
            throw C2768b0.m13758f();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: a */
        public void mo13952a(int i10) throws C2768b0 {
            if (this.f10949m != i10) {
                throw C2768b0.m13754b();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: e */
        public int mo13954e() {
            return this.f10947k - this.f10948l;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: f */
        public boolean mo13955f() {
            return this.f10947k == this.f10945i;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: l */
        public void mo13956l(int i10) {
            this.f10951o = i10;
            m13978O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: m */
        public int mo13957m(int i10) throws C2768b0 {
            if (i10 < 0) {
                throw C2768b0.m13759g();
            }
            int iMo13954e = i10 + mo13954e();
            if (iMo13954e < 0) {
                throw C2768b0.m13760h();
            }
            int i11 = this.f10951o;
            if (iMo13954e > i11) {
                throw C2768b0.m13763m();
            }
            this.f10951o = iMo13954e;
            m13978O();
            return i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: n */
        public boolean mo13958n() {
            return m13976M() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: o */
        public AbstractC2785h mo13959o() {
            int iM13975L = m13975L();
            if (iM13975L > 0) {
                int i10 = this.f10945i;
                int i11 = this.f10947k;
                if (iM13975L <= i10 - i11) {
                    AbstractC2785h abstractC2785hM13908B = (this.f10944h && this.f10950n) ? AbstractC2785h.m13908B(this.f10943g, i11, iM13975L) : AbstractC2785h.m13913f(this.f10943g, i11, iM13975L);
                    this.f10947k += iM13975L;
                    return abstractC2785hM13908B;
                }
            }
            return iM13975L == 0 ? AbstractC2785h.f10925b : AbstractC2785h.m13907A(m13972I(iM13975L));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: p */
        public double mo13960p() {
            return Double.longBitsToDouble(m13974K());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: q */
        public int mo13961q() {
            return m13975L();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: r */
        public int mo13962r() {
            return m13973J();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: s */
        public long mo13963s() {
            return m13974K();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: t */
        public float mo13964t() {
            return Float.intBitsToFloat(m13973J());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: u */
        public int mo13965u() {
            return m13975L();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: v */
        public long mo13966v() {
            return m13976M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: w */
        public int mo13967w() {
            return m13973J();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: x */
        public long mo13968x() {
            return m13974K();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: y */
        public int mo13969y() {
            return AbstractC2788i.m13938c(m13975L());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: z */
        public long mo13970z() {
            return AbstractC2788i.m13939d(m13976M());
        }

        public b(byte[] bArr, int i10, int i11, boolean z10) {
            super();
            this.f10951o = Integer.MAX_VALUE;
            this.f10943g = bArr;
            this.f10945i = i11 + i10;
            this.f10947k = i10;
            this.f10948l = i10;
            this.f10944h = z10;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i$c */
    public static final class c extends AbstractC2788i {

        /* JADX INFO: renamed from: g */
        public final InputStream f10952g;

        /* JADX INFO: renamed from: h */
        public final byte[] f10953h;

        /* JADX INFO: renamed from: i */
        public int f10954i;

        /* JADX INFO: renamed from: j */
        public int f10955j;

        /* JADX INFO: renamed from: k */
        public int f10956k;

        /* JADX INFO: renamed from: l */
        public int f10957l;

        /* JADX INFO: renamed from: m */
        public int f10958m;

        /* JADX INFO: renamed from: n */
        public int f10959n;

        /* JADX INFO: renamed from: H */
        public static int m13983H(InputStream inputStream) throws C2768b0 {
            try {
                return inputStream.available();
            } catch (C2768b0 e10) {
                e10.m13765j();
                throw e10;
            }
        }

        /* JADX INFO: renamed from: I */
        public static int m13984I(InputStream inputStream, byte[] bArr, int i10, int i11) throws C2768b0 {
            try {
                return inputStream.read(bArr, i10, i11);
            } catch (C2768b0 e10) {
                e10.m13765j();
                throw e10;
            }
        }

        /* JADX INFO: renamed from: T */
        private void m13985T() {
            int i10 = this.f10954i + this.f10955j;
            this.f10954i = i10;
            int i11 = this.f10958m + i10;
            int i12 = this.f10959n;
            if (i11 <= i12) {
                this.f10955j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f10955j = i13;
            this.f10954i = i10 - i13;
        }

        /* JADX INFO: renamed from: V */
        public static long m13986V(InputStream inputStream, long j10) throws C2768b0 {
            try {
                return inputStream.skip(j10);
            } catch (C2768b0 e10) {
                e10.m13765j();
                throw e10;
            }
        }

        /* JADX INFO: renamed from: Y */
        private void m13987Y() throws C2768b0 {
            if (this.f10954i - this.f10956k >= 10) {
                m13988Z();
            } else {
                m13989a0();
            }
        }

        /* JADX INFO: renamed from: Z */
        private void m13988Z() throws C2768b0 {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f10953h;
                int i11 = this.f10956k;
                this.f10956k = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw C2768b0.m13758f();
        }

        /* JADX INFO: renamed from: a0 */
        private void m13989a0() throws C2768b0 {
            for (int i10 = 0; i10 < 10; i10++) {
                if (m13991K() >= 0) {
                    return;
                }
            }
            throw C2768b0.m13758f();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: A */
        public String mo13945A() throws C2768b0 {
            int iM13997Q = m13997Q();
            if (iM13997Q > 0) {
                int i10 = this.f10954i;
                int i11 = this.f10956k;
                if (iM13997Q <= i10 - i11) {
                    String str = new String(this.f10953h, i11, iM13997Q, C2765a0.f10867b);
                    this.f10956k += iM13997Q;
                    return str;
                }
            }
            if (iM13997Q == 0) {
                return BuildConfig.FLAVOR;
            }
            if (iM13997Q < 0) {
                throw C2768b0.m13759g();
            }
            if (iM13997Q > this.f10954i) {
                return new String(m13992L(iM13997Q, false), C2765a0.f10867b);
            }
            m14000U(iM13997Q);
            String str2 = new String(this.f10953h, this.f10956k, iM13997Q, C2765a0.f10867b);
            this.f10956k += iM13997Q;
            return str2;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: B */
        public String mo13946B() throws IOException {
            byte[] bArrM13992L;
            int iM13997Q = m13997Q();
            int i10 = this.f10956k;
            int i11 = this.f10954i;
            if (iM13997Q <= i11 - i10 && iM13997Q > 0) {
                bArrM13992L = this.f10953h;
                this.f10956k = i10 + iM13997Q;
            } else {
                if (iM13997Q == 0) {
                    return BuildConfig.FLAVOR;
                }
                if (iM13997Q < 0) {
                    throw C2768b0.m13759g();
                }
                i10 = 0;
                if (iM13997Q <= i11) {
                    m14000U(iM13997Q);
                    bArrM13992L = this.f10953h;
                    this.f10956k = iM13997Q;
                } else {
                    bArrM13992L = m13992L(iM13997Q, false);
                }
            }
            return C2817r1.m14493e(bArrM13992L, i10, iM13997Q);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: C */
        public int mo13947C() throws C2768b0 {
            if (mo13955f()) {
                this.f10957l = 0;
                return 0;
            }
            int iM13997Q = m13997Q();
            this.f10957l = iM13997Q;
            if (C2820s1.m14536a(iM13997Q) != 0) {
                return this.f10957l;
            }
            throw C2768b0.m13755c();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: D */
        public int mo13948D() {
            return m13997Q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: E */
        public long mo13949E() {
            return m13998R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: F */
        public boolean mo13950F(int i10) throws C2768b0 {
            int iM14537b = C2820s1.m14537b(i10);
            if (iM14537b == 0) {
                m13987Y();
                return true;
            }
            if (iM14537b == 1) {
                m14001W(8);
                return true;
            }
            if (iM14537b == 2) {
                m14001W(m13997Q());
                return true;
            }
            if (iM14537b == 3) {
                m13951G();
                mo13952a(C2820s1.m14538c(C2820s1.m14536a(i10), 4));
                return true;
            }
            if (iM14537b == 4) {
                return false;
            }
            if (iM14537b != 5) {
                throw C2768b0.m13757e();
            }
            m14001W(4);
            return true;
        }

        /* JADX INFO: renamed from: J */
        public final AbstractC2785h m13990J(int i10) throws IOException {
            byte[] bArrM13993M = m13993M(i10);
            if (bArrM13993M != null) {
                return AbstractC2785h.m13912e(bArrM13993M);
            }
            int i11 = this.f10956k;
            int i12 = this.f10954i;
            int length = i12 - i11;
            this.f10958m += i12;
            this.f10956k = 0;
            this.f10954i = 0;
            List<byte[]> listM13994N = m13994N(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f10953h, i11, bArr, 0, length);
            for (byte[] bArr2 : listM13994N) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return AbstractC2785h.m13907A(bArr);
        }

        /* JADX INFO: renamed from: K */
        public byte m13991K() throws C2768b0 {
            if (this.f10956k == this.f10954i) {
                m14000U(1);
            }
            byte[] bArr = this.f10953h;
            int i10 = this.f10956k;
            this.f10956k = i10 + 1;
            return bArr[i10];
        }

        /* JADX INFO: renamed from: L */
        public final byte[] m13992L(int i10, boolean z10) throws IOException {
            byte[] bArrM13993M = m13993M(i10);
            if (bArrM13993M != null) {
                return z10 ? (byte[]) bArrM13993M.clone() : bArrM13993M;
            }
            int i11 = this.f10956k;
            int i12 = this.f10954i;
            int length = i12 - i11;
            this.f10958m += i12;
            this.f10956k = 0;
            this.f10954i = 0;
            List<byte[]> listM13994N = m13994N(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f10953h, i11, bArr, 0, length);
            for (byte[] bArr2 : listM13994N) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: M */
        public final byte[] m13993M(int i10) throws C2768b0 {
            if (i10 == 0) {
                return C2765a0.f10869d;
            }
            if (i10 < 0) {
                throw C2768b0.m13759g();
            }
            int i11 = this.f10958m;
            int i12 = this.f10956k;
            int i13 = i11 + i12 + i10;
            if (i13 - this.f10940c > 0) {
                throw C2768b0.m13762l();
            }
            int i14 = this.f10959n;
            if (i13 > i14) {
                m14001W((i14 - i11) - i12);
                throw C2768b0.m13763m();
            }
            int i15 = this.f10954i - i12;
            int i16 = i10 - i15;
            if (i16 >= 4096 && i16 > m13983H(this.f10952g)) {
                return null;
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f10953h, this.f10956k, bArr, 0, i15);
            this.f10958m += this.f10954i;
            this.f10956k = 0;
            this.f10954i = 0;
            while (i15 < i10) {
                int iM13984I = m13984I(this.f10952g, bArr, i15, i10 - i15);
                if (iM13984I == -1) {
                    throw C2768b0.m13763m();
                }
                this.f10958m += iM13984I;
                i15 += iM13984I;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: N */
        public final List<byte[]> m13994N(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, Barcode.FORMAT_AZTEC);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.f10952g.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw C2768b0.m13763m();
                    }
                    this.f10958m += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: O */
        public int m13995O() throws C2768b0 {
            int i10 = this.f10956k;
            if (this.f10954i - i10 < 4) {
                m14000U(4);
                i10 = this.f10956k;
            }
            byte[] bArr = this.f10953h;
            this.f10956k = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        /* JADX INFO: renamed from: P */
        public long m13996P() throws C2768b0 {
            int i10 = this.f10956k;
            if (this.f10954i - i10 < 8) {
                m14000U(8);
                i10 = this.f10956k;
            }
            byte[] bArr = this.f10953h;
            this.f10956k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        /* JADX INFO: renamed from: Q */
        public int m13997Q() {
            int i10;
            int i11 = this.f10956k;
            int i12 = this.f10954i;
            if (i12 != i11) {
                byte[] bArr = this.f10953h;
                int i13 = i11 + 1;
                byte b = bArr[i11];
                if (b >= 0) {
                    this.f10956k = i13;
                    return b;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b;
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b10 = bArr[i18];
                                int i20 = (i19 ^ (b10 << 28)) ^ 266354560;
                                if (b10 < 0) {
                                    i18 = i11 + 6;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 7;
                                        if (bArr[i18] < 0) {
                                            i18 = i11 + 8;
                                            if (bArr[i16] < 0) {
                                                i16 = i11 + 9;
                                                if (bArr[i18] < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i16] >= 0) {
                                                        i14 = i21;
                                                        i10 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i20;
                                }
                                i10 = i20;
                            }
                            i14 = i18;
                        }
                        i14 = i16;
                    }
                    this.f10956k = i14;
                    return i10;
                }
            }
            return (int) m13999S();
        }

        /* JADX INFO: renamed from: R */
        public long m13998R() {
            long j10;
            long j11;
            long j12;
            int i10 = this.f10956k;
            int i11 = this.f10954i;
            if (i11 != i10) {
                byte[] bArr = this.f10953h;
                int i12 = i10 + 1;
                byte b = bArr[i10];
                if (b >= 0) {
                    this.f10956k = i12;
                    return b;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b;
                    if (i14 < 0) {
                        j10 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                long j13 = (-2080896) ^ i18;
                                i13 = i17;
                                j10 = j13;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    int i19 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i19]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i19 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i19]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i20;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j10 = j16 ^ j11;
                                    i13 = i19;
                                }
                                j10 = j15 ^ j12;
                            }
                        }
                    }
                    this.f10956k = i13;
                    return j10;
                }
            }
            return m13999S();
        }

        /* JADX INFO: renamed from: S */
        public long m13999S() throws C2768b0 {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bM13991K = m13991K();
                j10 |= ((long) (bM13991K & 127)) << i10;
                if ((bM13991K & 128) == 0) {
                    return j10;
                }
            }
            throw C2768b0.m13758f();
        }

        /* JADX INFO: renamed from: U */
        public final void m14000U(int i10) throws C2768b0 {
            if (m14003b0(i10)) {
                return;
            }
            if (i10 <= (this.f10940c - this.f10958m) - this.f10956k) {
                throw C2768b0.m13763m();
            }
            throw C2768b0.m13762l();
        }

        /* JADX INFO: renamed from: W */
        public void m14001W(int i10) throws C2768b0 {
            int i11 = this.f10954i;
            int i12 = this.f10956k;
            if (i10 > i11 - i12 || i10 < 0) {
                m14002X(i10);
            } else {
                this.f10956k = i12 + i10;
            }
        }

        /* JADX INFO: renamed from: X */
        public final void m14002X(int i10) throws C2768b0 {
            if (i10 < 0) {
                throw C2768b0.m13759g();
            }
            int i11 = this.f10958m;
            int i12 = this.f10956k;
            int i13 = i11 + i12 + i10;
            int i14 = this.f10959n;
            if (i13 > i14) {
                m14001W((i14 - i11) - i12);
                throw C2768b0.m13763m();
            }
            this.f10958m = i11 + i12;
            int i15 = this.f10954i - i12;
            this.f10954i = 0;
            this.f10956k = 0;
            while (i15 < i10) {
                try {
                    long j10 = i10 - i15;
                    long jM13986V = m13986V(this.f10952g, j10);
                    if (jM13986V < 0 || jM13986V > j10) {
                        throw new IllegalStateException(this.f10952g.getClass() + "#skip returned invalid result: " + jM13986V + "\nThe InputStream implementation is buggy.");
                    }
                    if (jM13986V == 0) {
                        break;
                    } else {
                        i15 += (int) jM13986V;
                    }
                } catch (Throwable th2) {
                    this.f10958m += i15;
                    m13985T();
                    throw th2;
                }
            }
            this.f10958m += i15;
            m13985T();
            if (i15 >= i10) {
                return;
            }
            int i16 = this.f10954i;
            int i17 = i16 - this.f10956k;
            this.f10956k = i16;
            m14000U(1);
            while (true) {
                int i18 = i10 - i17;
                int i19 = this.f10954i;
                if (i18 <= i19) {
                    this.f10956k = i18;
                    return;
                } else {
                    i17 += i19;
                    this.f10956k = i19;
                    m14000U(1);
                }
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: a */
        public void mo13952a(int i10) throws C2768b0 {
            if (this.f10957l != i10) {
                throw C2768b0.m13754b();
            }
        }

        /* JADX INFO: renamed from: b0 */
        public final boolean m14003b0(int i10) throws C2768b0 {
            int i11 = this.f10956k;
            int i12 = i11 + i10;
            int i13 = this.f10954i;
            if (i12 <= i13) {
                throw new IllegalStateException("refillBuffer() called when " + i10 + " bytes were already available in buffer");
            }
            int i14 = this.f10940c;
            int i15 = this.f10958m;
            if (i10 > (i14 - i15) - i11 || i15 + i11 + i10 > this.f10959n) {
                return false;
            }
            if (i11 > 0) {
                if (i13 > i11) {
                    byte[] bArr = this.f10953h;
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f10958m += i11;
                this.f10954i -= i11;
                this.f10956k = 0;
            }
            InputStream inputStream = this.f10952g;
            byte[] bArr2 = this.f10953h;
            int i16 = this.f10954i;
            int iM13984I = m13984I(inputStream, bArr2, i16, Math.min(bArr2.length - i16, (this.f10940c - this.f10958m) - i16));
            if (iM13984I == 0 || iM13984I < -1 || iM13984I > this.f10953h.length) {
                throw new IllegalStateException(this.f10952g.getClass() + "#read(byte[]) returned invalid result: " + iM13984I + "\nThe InputStream implementation is buggy.");
            }
            if (iM13984I <= 0) {
                return false;
            }
            this.f10954i += iM13984I;
            m13985T();
            if (this.f10954i >= i10) {
                return true;
            }
            return m14003b0(i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: e */
        public int mo13954e() {
            return this.f10958m + this.f10956k;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: f */
        public boolean mo13955f() {
            return this.f10956k == this.f10954i && !m14003b0(1);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: l */
        public void mo13956l(int i10) {
            this.f10959n = i10;
            m13985T();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: m */
        public int mo13957m(int i10) throws C2768b0 {
            if (i10 < 0) {
                throw C2768b0.m13759g();
            }
            int i11 = i10 + this.f10958m + this.f10956k;
            if (i11 < 0) {
                throw C2768b0.m13760h();
            }
            int i12 = this.f10959n;
            if (i11 > i12) {
                throw C2768b0.m13763m();
            }
            this.f10959n = i11;
            m13985T();
            return i12;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: n */
        public boolean mo13958n() {
            return m13998R() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: o */
        public AbstractC2785h mo13959o() throws C2768b0 {
            int iM13997Q = m13997Q();
            int i10 = this.f10954i;
            int i11 = this.f10956k;
            if (iM13997Q <= i10 - i11 && iM13997Q > 0) {
                AbstractC2785h abstractC2785hM13913f = AbstractC2785h.m13913f(this.f10953h, i11, iM13997Q);
                this.f10956k += iM13997Q;
                return abstractC2785hM13913f;
            }
            if (iM13997Q == 0) {
                return AbstractC2785h.f10925b;
            }
            if (iM13997Q >= 0) {
                return m13990J(iM13997Q);
            }
            throw C2768b0.m13759g();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: p */
        public double mo13960p() {
            return Double.longBitsToDouble(m13996P());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: q */
        public int mo13961q() {
            return m13997Q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: r */
        public int mo13962r() {
            return m13995O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: s */
        public long mo13963s() {
            return m13996P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: t */
        public float mo13964t() {
            return Float.intBitsToFloat(m13995O());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: u */
        public int mo13965u() {
            return m13997Q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: v */
        public long mo13966v() {
            return m13998R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: w */
        public int mo13967w() {
            return m13995O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: x */
        public long mo13968x() {
            return m13996P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: y */
        public int mo13969y() {
            return AbstractC2788i.m13938c(m13997Q());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2788i
        /* JADX INFO: renamed from: z */
        public long mo13970z() {
            return AbstractC2788i.m13939d(m13998R());
        }

        public c(InputStream inputStream, int i10) {
            super();
            this.f10959n = Integer.MAX_VALUE;
            C2765a0.m13737b(inputStream, "input");
            this.f10952g = inputStream;
            this.f10953h = new byte[i10];
            this.f10954i = 0;
            this.f10956k = 0;
            this.f10958m = 0;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m13938c(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    /* JADX INFO: renamed from: d */
    public static long m13939d(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC2788i m13940g(InputStream inputStream) {
        return m13941h(inputStream, Barcode.FORMAT_AZTEC);
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC2788i m13941h(InputStream inputStream, int i10) {
        if (i10 > 0) {
            return inputStream == null ? m13942i(C2765a0.f10869d) : new c(inputStream, i10);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC2788i m13942i(byte[] bArr) {
        return m13943j(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC2788i m13943j(byte[] bArr, int i10, int i11) {
        return m13944k(bArr, i10, i11, false);
    }

    /* JADX INFO: renamed from: k */
    public static AbstractC2788i m13944k(byte[] bArr, int i10, int i11, boolean z10) {
        b bVar = new b(bArr, i10, i11, z10);
        try {
            bVar.mo13957m(i11);
            return bVar;
        } catch (C2768b0 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: A */
    public abstract String mo13945A();

    /* JADX INFO: renamed from: B */
    public abstract String mo13946B();

    /* JADX INFO: renamed from: C */
    public abstract int mo13947C();

    /* JADX INFO: renamed from: D */
    public abstract int mo13948D();

    /* JADX INFO: renamed from: E */
    public abstract long mo13949E();

    /* JADX INFO: renamed from: F */
    public abstract boolean mo13950F(int i10);

    /* JADX INFO: renamed from: G */
    public void m13951G() throws C2768b0 {
        boolean zMo13950F;
        do {
            int iMo13947C = mo13947C();
            if (iMo13947C == 0) {
                return;
            }
            m13953b();
            this.f10938a++;
            zMo13950F = mo13950F(iMo13947C);
            this.f10938a--;
        } while (zMo13950F);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo13952a(int i10);

    /* JADX INFO: renamed from: b */
    public void m13953b() throws C2768b0 {
        if (this.f10938a >= this.f10939b) {
            throw C2768b0.m13761i();
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract int mo13954e();

    /* JADX INFO: renamed from: f */
    public abstract boolean mo13955f();

    /* JADX INFO: renamed from: l */
    public abstract void mo13956l(int i10);

    /* JADX INFO: renamed from: m */
    public abstract int mo13957m(int i10);

    /* JADX INFO: renamed from: n */
    public abstract boolean mo13958n();

    /* JADX INFO: renamed from: o */
    public abstract AbstractC2785h mo13959o();

    /* JADX INFO: renamed from: p */
    public abstract double mo13960p();

    /* JADX INFO: renamed from: q */
    public abstract int mo13961q();

    /* JADX INFO: renamed from: r */
    public abstract int mo13962r();

    /* JADX INFO: renamed from: s */
    public abstract long mo13963s();

    /* JADX INFO: renamed from: t */
    public abstract float mo13964t();

    /* JADX INFO: renamed from: u */
    public abstract int mo13965u();

    /* JADX INFO: renamed from: v */
    public abstract long mo13966v();

    /* JADX INFO: renamed from: w */
    public abstract int mo13967w();

    /* JADX INFO: renamed from: x */
    public abstract long mo13968x();

    /* JADX INFO: renamed from: y */
    public abstract int mo13969y();

    /* JADX INFO: renamed from: z */
    public abstract long mo13970z();

    public AbstractC2788i() {
        this.f10939b = f10937f;
        this.f10940c = Integer.MAX_VALUE;
        this.f10942e = false;
    }
}
