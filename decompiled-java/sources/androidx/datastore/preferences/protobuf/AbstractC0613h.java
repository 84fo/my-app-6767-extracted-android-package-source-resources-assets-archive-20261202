package androidx.datastore.preferences.protobuf;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0613h {

    /* JADX INFO: renamed from: f */
    public static volatile int f2553f = 100;

    /* JADX INFO: renamed from: a */
    public int f2554a;

    /* JADX INFO: renamed from: b */
    public int f2555b;

    /* JADX INFO: renamed from: c */
    public int f2556c;

    /* JADX INFO: renamed from: d */
    public C0616i f2557d;

    /* JADX INFO: renamed from: e */
    public boolean f2558e;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h$b */
    public static final class b extends AbstractC0613h {

        /* JADX INFO: renamed from: g */
        public final byte[] f2559g;

        /* JADX INFO: renamed from: h */
        public final boolean f2560h;

        /* JADX INFO: renamed from: i */
        public int f2561i;

        /* JADX INFO: renamed from: j */
        public int f2562j;

        /* JADX INFO: renamed from: k */
        public int f2563k;

        /* JADX INFO: renamed from: l */
        public int f2564l;

        /* JADX INFO: renamed from: m */
        public int f2565m;

        /* JADX INFO: renamed from: n */
        public boolean f2566n;

        /* JADX INFO: renamed from: o */
        public int f2567o;

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: A */
        public String mo2723A() throws C0593a0 {
            int iM2753L = m2753L();
            if (iM2753L > 0) {
                int i10 = this.f2561i;
                int i11 = this.f2563k;
                if (iM2753L <= i10 - i11) {
                    String str = new String(this.f2559g, i11, iM2753L, C0662z.f2845b);
                    this.f2563k += iM2753L;
                    return str;
                }
            }
            if (iM2753L == 0) {
                return BuildConfig.FLAVOR;
            }
            if (iM2753L < 0) {
                throw C0593a0.m2583g();
            }
            throw C0593a0.m2587m();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: B */
        public String mo2724B() throws C0593a0 {
            int iM2753L = m2753L();
            if (iM2753L > 0) {
                int i10 = this.f2561i;
                int i11 = this.f2563k;
                if (iM2753L <= i10 - i11) {
                    String strM3271a = C0645r1.m3271a(this.f2559g, i11, iM2753L);
                    this.f2563k += iM2753L;
                    return strM3271a;
                }
            }
            if (iM2753L == 0) {
                return BuildConfig.FLAVOR;
            }
            if (iM2753L <= 0) {
                throw C0593a0.m2583g();
            }
            throw C0593a0.m2587m();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: C */
        public int mo2725C() throws C0593a0 {
            if (mo2733f()) {
                this.f2565m = 0;
                return 0;
            }
            int iM2753L = m2753L();
            this.f2565m = iM2753L;
            if (C0648s1.m3297a(iM2753L) != 0) {
                return this.f2565m;
            }
            throw C0593a0.m2579c();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: D */
        public int mo2726D() {
            return m2753L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: E */
        public long mo2727E() {
            return m2754M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: F */
        public boolean mo2728F(int i10) throws C0593a0 {
            int iM3298b = C0648s1.m3298b(i10);
            if (iM3298b == 0) {
                m2758Q();
                return true;
            }
            if (iM3298b == 1) {
                m2757P(8);
                return true;
            }
            if (iM3298b == 2) {
                m2757P(m2753L());
                return true;
            }
            if (iM3298b == 3) {
                m2729G();
                mo2730a(C0648s1.m3299c(C0648s1.m3297a(i10), 4));
                return true;
            }
            if (iM3298b == 4) {
                return false;
            }
            if (iM3298b != 5) {
                throw C0593a0.m2581e();
            }
            m2757P(4);
            return true;
        }

        /* JADX INFO: renamed from: H */
        public byte m2749H() throws C0593a0 {
            int i10 = this.f2563k;
            if (i10 == this.f2561i) {
                throw C0593a0.m2587m();
            }
            byte[] bArr = this.f2559g;
            this.f2563k = i10 + 1;
            return bArr[i10];
        }

        /* JADX INFO: renamed from: I */
        public byte[] m2750I(int i10) throws C0593a0 {
            if (i10 > 0) {
                int i11 = this.f2561i;
                int i12 = this.f2563k;
                if (i10 <= i11 - i12) {
                    int i13 = i10 + i12;
                    this.f2563k = i13;
                    return Arrays.copyOfRange(this.f2559g, i12, i13);
                }
            }
            if (i10 > 0) {
                throw C0593a0.m2587m();
            }
            if (i10 == 0) {
                return C0662z.f2847d;
            }
            throw C0593a0.m2583g();
        }

        /* JADX INFO: renamed from: J */
        public int m2751J() throws C0593a0 {
            int i10 = this.f2563k;
            if (this.f2561i - i10 < 4) {
                throw C0593a0.m2587m();
            }
            byte[] bArr = this.f2559g;
            this.f2563k = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        /* JADX INFO: renamed from: K */
        public long m2752K() throws C0593a0 {
            int i10 = this.f2563k;
            if (this.f2561i - i10 < 8) {
                throw C0593a0.m2587m();
            }
            byte[] bArr = this.f2559g;
            this.f2563k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        /* JADX INFO: renamed from: L */
        public int m2753L() {
            int i10;
            int i11 = this.f2563k;
            int i12 = this.f2561i;
            if (i12 != i11) {
                byte[] bArr = this.f2559g;
                int i13 = i11 + 1;
                byte b = bArr[i11];
                if (b >= 0) {
                    this.f2563k = i13;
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
                    this.f2563k = i14;
                    return i10;
                }
            }
            return (int) m2755N();
        }

        /* JADX INFO: renamed from: M */
        public long m2754M() {
            long j10;
            long j11;
            long j12;
            int i10 = this.f2563k;
            int i11 = this.f2561i;
            if (i11 != i10) {
                byte[] bArr = this.f2559g;
                int i12 = i10 + 1;
                byte b = bArr[i10];
                if (b >= 0) {
                    this.f2563k = i12;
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
                    this.f2563k = i13;
                    return j10;
                }
            }
            return m2755N();
        }

        /* JADX INFO: renamed from: N */
        public long m2755N() throws C0593a0 {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bM2749H = m2749H();
                j10 |= ((long) (bM2749H & 127)) << i10;
                if ((bM2749H & 128) == 0) {
                    return j10;
                }
            }
            throw C0593a0.m2582f();
        }

        /* JADX INFO: renamed from: O */
        public final void m2756O() {
            int i10 = this.f2561i + this.f2562j;
            this.f2561i = i10;
            int i11 = i10 - this.f2564l;
            int i12 = this.f2567o;
            if (i11 <= i12) {
                this.f2562j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f2562j = i13;
            this.f2561i = i10 - i13;
        }

        /* JADX INFO: renamed from: P */
        public void m2757P(int i10) throws C0593a0 {
            if (i10 >= 0) {
                int i11 = this.f2561i;
                int i12 = this.f2563k;
                if (i10 <= i11 - i12) {
                    this.f2563k = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw C0593a0.m2587m();
            }
            throw C0593a0.m2583g();
        }

        /* JADX INFO: renamed from: Q */
        public final void m2758Q() throws C0593a0 {
            if (this.f2561i - this.f2563k >= 10) {
                m2759R();
            } else {
                m2760S();
            }
        }

        /* JADX INFO: renamed from: R */
        public final void m2759R() throws C0593a0 {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f2559g;
                int i11 = this.f2563k;
                this.f2563k = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw C0593a0.m2582f();
        }

        /* JADX INFO: renamed from: S */
        public final void m2760S() throws C0593a0 {
            for (int i10 = 0; i10 < 10; i10++) {
                if (m2749H() >= 0) {
                    return;
                }
            }
            throw C0593a0.m2582f();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: a */
        public void mo2730a(int i10) throws C0593a0 {
            if (this.f2565m != i10) {
                throw C0593a0.m2578b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: e */
        public int mo2732e() {
            return this.f2563k - this.f2564l;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: f */
        public boolean mo2733f() {
            return this.f2563k == this.f2561i;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: l */
        public void mo2734l(int i10) {
            this.f2567o = i10;
            m2756O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: m */
        public int mo2735m(int i10) throws C0593a0 {
            if (i10 < 0) {
                throw C0593a0.m2583g();
            }
            int iMo2732e = i10 + mo2732e();
            if (iMo2732e < 0) {
                throw C0593a0.m2584h();
            }
            int i11 = this.f2567o;
            if (iMo2732e > i11) {
                throw C0593a0.m2587m();
            }
            this.f2567o = iMo2732e;
            m2756O();
            return i11;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: n */
        public boolean mo2736n() {
            return m2754M() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: o */
        public AbstractC0610g mo2737o() {
            int iM2753L = m2753L();
            if (iM2753L > 0) {
                int i10 = this.f2561i;
                int i11 = this.f2563k;
                if (iM2753L <= i10 - i11) {
                    AbstractC0610g abstractC0610gM2678B = (this.f2560h && this.f2566n) ? AbstractC0610g.m2678B(this.f2559g, i11, iM2753L) : AbstractC0610g.m2683f(this.f2559g, i11, iM2753L);
                    this.f2563k += iM2753L;
                    return abstractC0610gM2678B;
                }
            }
            return iM2753L == 0 ? AbstractC0610g.f2541b : AbstractC0610g.m2677A(m2750I(iM2753L));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: p */
        public double mo2738p() {
            return Double.longBitsToDouble(m2752K());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: q */
        public int mo2739q() {
            return m2753L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: r */
        public int mo2740r() {
            return m2751J();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: s */
        public long mo2741s() {
            return m2752K();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: t */
        public float mo2742t() {
            return Float.intBitsToFloat(m2751J());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: u */
        public int mo2743u() {
            return m2753L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: v */
        public long mo2744v() {
            return m2754M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: w */
        public int mo2745w() {
            return m2751J();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: x */
        public long mo2746x() {
            return m2752K();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: y */
        public int mo2747y() {
            return AbstractC0613h.m2716c(m2753L());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: z */
        public long mo2748z() {
            return AbstractC0613h.m2717d(m2754M());
        }

        public b(byte[] bArr, int i10, int i11, boolean z10) {
            super();
            this.f2567o = Integer.MAX_VALUE;
            this.f2559g = bArr;
            this.f2561i = i11 + i10;
            this.f2563k = i10;
            this.f2564l = i10;
            this.f2560h = z10;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h$c */
    public static final class c extends AbstractC0613h {

        /* JADX INFO: renamed from: g */
        public final InputStream f2568g;

        /* JADX INFO: renamed from: h */
        public final byte[] f2569h;

        /* JADX INFO: renamed from: i */
        public int f2570i;

        /* JADX INFO: renamed from: j */
        public int f2571j;

        /* JADX INFO: renamed from: k */
        public int f2572k;

        /* JADX INFO: renamed from: l */
        public int f2573l;

        /* JADX INFO: renamed from: m */
        public int f2574m;

        /* JADX INFO: renamed from: n */
        public int f2575n;

        /* JADX INFO: renamed from: H */
        public static int m2761H(InputStream inputStream) throws C0593a0 {
            try {
                return inputStream.available();
            } catch (C0593a0 e10) {
                e10.m2589j();
                throw e10;
            }
        }

        /* JADX INFO: renamed from: I */
        public static int m2762I(InputStream inputStream, byte[] bArr, int i10, int i11) throws C0593a0 {
            try {
                return inputStream.read(bArr, i10, i11);
            } catch (C0593a0 e10) {
                e10.m2589j();
                throw e10;
            }
        }

        /* JADX INFO: renamed from: T */
        private void m2763T() {
            int i10 = this.f2570i + this.f2571j;
            this.f2570i = i10;
            int i11 = this.f2574m + i10;
            int i12 = this.f2575n;
            if (i11 <= i12) {
                this.f2571j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f2571j = i13;
            this.f2570i = i10 - i13;
        }

        /* JADX INFO: renamed from: V */
        public static long m2764V(InputStream inputStream, long j10) throws C0593a0 {
            try {
                return inputStream.skip(j10);
            } catch (C0593a0 e10) {
                e10.m2589j();
                throw e10;
            }
        }

        /* JADX INFO: renamed from: Y */
        private void m2765Y() throws C0593a0 {
            if (this.f2570i - this.f2572k >= 10) {
                m2766Z();
            } else {
                m2767a0();
            }
        }

        /* JADX INFO: renamed from: Z */
        private void m2766Z() throws C0593a0 {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f2569h;
                int i11 = this.f2572k;
                this.f2572k = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw C0593a0.m2582f();
        }

        /* JADX INFO: renamed from: a0 */
        private void m2767a0() throws C0593a0 {
            for (int i10 = 0; i10 < 10; i10++) {
                if (m2769K() >= 0) {
                    return;
                }
            }
            throw C0593a0.m2582f();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: A */
        public String mo2723A() throws C0593a0 {
            int iM2775Q = m2775Q();
            if (iM2775Q > 0) {
                int i10 = this.f2570i;
                int i11 = this.f2572k;
                if (iM2775Q <= i10 - i11) {
                    String str = new String(this.f2569h, i11, iM2775Q, C0662z.f2845b);
                    this.f2572k += iM2775Q;
                    return str;
                }
            }
            if (iM2775Q == 0) {
                return BuildConfig.FLAVOR;
            }
            if (iM2775Q < 0) {
                throw C0593a0.m2583g();
            }
            if (iM2775Q > this.f2570i) {
                return new String(m2770L(iM2775Q, false), C0662z.f2845b);
            }
            m2778U(iM2775Q);
            String str2 = new String(this.f2569h, this.f2572k, iM2775Q, C0662z.f2845b);
            this.f2572k += iM2775Q;
            return str2;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: B */
        public String mo2724B() throws IOException {
            byte[] bArrM2770L;
            int iM2775Q = m2775Q();
            int i10 = this.f2572k;
            int i11 = this.f2570i;
            if (iM2775Q <= i11 - i10 && iM2775Q > 0) {
                bArrM2770L = this.f2569h;
                this.f2572k = i10 + iM2775Q;
            } else {
                if (iM2775Q == 0) {
                    return BuildConfig.FLAVOR;
                }
                if (iM2775Q < 0) {
                    throw C0593a0.m2583g();
                }
                i10 = 0;
                if (iM2775Q <= i11) {
                    m2778U(iM2775Q);
                    bArrM2770L = this.f2569h;
                    this.f2572k = iM2775Q;
                } else {
                    bArrM2770L = m2770L(iM2775Q, false);
                }
            }
            return C0645r1.m3271a(bArrM2770L, i10, iM2775Q);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: C */
        public int mo2725C() throws C0593a0 {
            if (mo2733f()) {
                this.f2573l = 0;
                return 0;
            }
            int iM2775Q = m2775Q();
            this.f2573l = iM2775Q;
            if (C0648s1.m3297a(iM2775Q) != 0) {
                return this.f2573l;
            }
            throw C0593a0.m2579c();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: D */
        public int mo2726D() {
            return m2775Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: E */
        public long mo2727E() {
            return m2776R();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: F */
        public boolean mo2728F(int i10) throws C0593a0 {
            int iM3298b = C0648s1.m3298b(i10);
            if (iM3298b == 0) {
                m2765Y();
                return true;
            }
            if (iM3298b == 1) {
                m2779W(8);
                return true;
            }
            if (iM3298b == 2) {
                m2779W(m2775Q());
                return true;
            }
            if (iM3298b == 3) {
                m2729G();
                mo2730a(C0648s1.m3299c(C0648s1.m3297a(i10), 4));
                return true;
            }
            if (iM3298b == 4) {
                return false;
            }
            if (iM3298b != 5) {
                throw C0593a0.m2581e();
            }
            m2779W(4);
            return true;
        }

        /* JADX INFO: renamed from: J */
        public final AbstractC0610g m2768J(int i10) throws IOException {
            byte[] bArrM2771M = m2771M(i10);
            if (bArrM2771M != null) {
                return AbstractC0610g.m2682e(bArrM2771M);
            }
            int i11 = this.f2572k;
            int i12 = this.f2570i;
            int length = i12 - i11;
            this.f2574m += i12;
            this.f2572k = 0;
            this.f2570i = 0;
            List<byte[]> listM2772N = m2772N(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f2569h, i11, bArr, 0, length);
            for (byte[] bArr2 : listM2772N) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return AbstractC0610g.m2677A(bArr);
        }

        /* JADX INFO: renamed from: K */
        public byte m2769K() throws C0593a0 {
            if (this.f2572k == this.f2570i) {
                m2778U(1);
            }
            byte[] bArr = this.f2569h;
            int i10 = this.f2572k;
            this.f2572k = i10 + 1;
            return bArr[i10];
        }

        /* JADX INFO: renamed from: L */
        public final byte[] m2770L(int i10, boolean z10) throws IOException {
            byte[] bArrM2771M = m2771M(i10);
            if (bArrM2771M != null) {
                return z10 ? (byte[]) bArrM2771M.clone() : bArrM2771M;
            }
            int i11 = this.f2572k;
            int i12 = this.f2570i;
            int length = i12 - i11;
            this.f2574m += i12;
            this.f2572k = 0;
            this.f2570i = 0;
            List<byte[]> listM2772N = m2772N(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f2569h, i11, bArr, 0, length);
            for (byte[] bArr2 : listM2772N) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: M */
        public final byte[] m2771M(int i10) throws C0593a0 {
            if (i10 == 0) {
                return C0662z.f2847d;
            }
            if (i10 < 0) {
                throw C0593a0.m2583g();
            }
            int i11 = this.f2574m;
            int i12 = this.f2572k;
            int i13 = i11 + i12 + i10;
            if (i13 - this.f2556c > 0) {
                throw C0593a0.m2586l();
            }
            int i14 = this.f2575n;
            if (i13 > i14) {
                m2779W((i14 - i11) - i12);
                throw C0593a0.m2587m();
            }
            int i15 = this.f2570i - i12;
            int i16 = i10 - i15;
            if (i16 >= 4096 && i16 > m2761H(this.f2568g)) {
                return null;
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f2569h, this.f2572k, bArr, 0, i15);
            this.f2574m += this.f2570i;
            this.f2572k = 0;
            this.f2570i = 0;
            while (i15 < i10) {
                int iM2762I = m2762I(this.f2568g, bArr, i15, i10 - i15);
                if (iM2762I == -1) {
                    throw C0593a0.m2587m();
                }
                this.f2574m += iM2762I;
                i15 += iM2762I;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: N */
        public final List<byte[]> m2772N(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, Barcode.FORMAT_AZTEC);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.f2568g.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw C0593a0.m2587m();
                    }
                    this.f2574m += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: O */
        public int m2773O() throws C0593a0 {
            int i10 = this.f2572k;
            if (this.f2570i - i10 < 4) {
                m2778U(4);
                i10 = this.f2572k;
            }
            byte[] bArr = this.f2569h;
            this.f2572k = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        /* JADX INFO: renamed from: P */
        public long m2774P() throws C0593a0 {
            int i10 = this.f2572k;
            if (this.f2570i - i10 < 8) {
                m2778U(8);
                i10 = this.f2572k;
            }
            byte[] bArr = this.f2569h;
            this.f2572k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        /* JADX INFO: renamed from: Q */
        public int m2775Q() {
            int i10;
            int i11 = this.f2572k;
            int i12 = this.f2570i;
            if (i12 != i11) {
                byte[] bArr = this.f2569h;
                int i13 = i11 + 1;
                byte b = bArr[i11];
                if (b >= 0) {
                    this.f2572k = i13;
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
                    this.f2572k = i14;
                    return i10;
                }
            }
            return (int) m2777S();
        }

        /* JADX INFO: renamed from: R */
        public long m2776R() {
            long j10;
            long j11;
            long j12;
            int i10 = this.f2572k;
            int i11 = this.f2570i;
            if (i11 != i10) {
                byte[] bArr = this.f2569h;
                int i12 = i10 + 1;
                byte b = bArr[i10];
                if (b >= 0) {
                    this.f2572k = i12;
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
                    this.f2572k = i13;
                    return j10;
                }
            }
            return m2777S();
        }

        /* JADX INFO: renamed from: S */
        public long m2777S() throws C0593a0 {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bM2769K = m2769K();
                j10 |= ((long) (bM2769K & 127)) << i10;
                if ((bM2769K & 128) == 0) {
                    return j10;
                }
            }
            throw C0593a0.m2582f();
        }

        /* JADX INFO: renamed from: U */
        public final void m2778U(int i10) throws C0593a0 {
            if (m2781b0(i10)) {
                return;
            }
            if (i10 <= (this.f2556c - this.f2574m) - this.f2572k) {
                throw C0593a0.m2587m();
            }
            throw C0593a0.m2586l();
        }

        /* JADX INFO: renamed from: W */
        public void m2779W(int i10) throws C0593a0 {
            int i11 = this.f2570i;
            int i12 = this.f2572k;
            if (i10 > i11 - i12 || i10 < 0) {
                m2780X(i10);
            } else {
                this.f2572k = i12 + i10;
            }
        }

        /* JADX INFO: renamed from: X */
        public final void m2780X(int i10) throws C0593a0 {
            if (i10 < 0) {
                throw C0593a0.m2583g();
            }
            int i11 = this.f2574m;
            int i12 = this.f2572k;
            int i13 = i11 + i12 + i10;
            int i14 = this.f2575n;
            if (i13 > i14) {
                m2779W((i14 - i11) - i12);
                throw C0593a0.m2587m();
            }
            this.f2574m = i11 + i12;
            int i15 = this.f2570i - i12;
            this.f2570i = 0;
            this.f2572k = 0;
            while (i15 < i10) {
                try {
                    long j10 = i10 - i15;
                    long jM2764V = m2764V(this.f2568g, j10);
                    if (jM2764V < 0 || jM2764V > j10) {
                        throw new IllegalStateException(this.f2568g.getClass() + "#skip returned invalid result: " + jM2764V + "\nThe InputStream implementation is buggy.");
                    }
                    if (jM2764V == 0) {
                        break;
                    } else {
                        i15 += (int) jM2764V;
                    }
                } catch (Throwable th2) {
                    this.f2574m += i15;
                    m2763T();
                    throw th2;
                }
            }
            this.f2574m += i15;
            m2763T();
            if (i15 >= i10) {
                return;
            }
            int i16 = this.f2570i;
            int i17 = i16 - this.f2572k;
            this.f2572k = i16;
            m2778U(1);
            while (true) {
                int i18 = i10 - i17;
                int i19 = this.f2570i;
                if (i18 <= i19) {
                    this.f2572k = i18;
                    return;
                } else {
                    i17 += i19;
                    this.f2572k = i19;
                    m2778U(1);
                }
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: a */
        public void mo2730a(int i10) throws C0593a0 {
            if (this.f2573l != i10) {
                throw C0593a0.m2578b();
            }
        }

        /* JADX INFO: renamed from: b0 */
        public final boolean m2781b0(int i10) throws C0593a0 {
            int i11 = this.f2572k;
            int i12 = i11 + i10;
            int i13 = this.f2570i;
            if (i12 <= i13) {
                throw new IllegalStateException("refillBuffer() called when " + i10 + " bytes were already available in buffer");
            }
            int i14 = this.f2556c;
            int i15 = this.f2574m;
            if (i10 > (i14 - i15) - i11 || i15 + i11 + i10 > this.f2575n) {
                return false;
            }
            if (i11 > 0) {
                if (i13 > i11) {
                    byte[] bArr = this.f2569h;
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f2574m += i11;
                this.f2570i -= i11;
                this.f2572k = 0;
            }
            InputStream inputStream = this.f2568g;
            byte[] bArr2 = this.f2569h;
            int i16 = this.f2570i;
            int iM2762I = m2762I(inputStream, bArr2, i16, Math.min(bArr2.length - i16, (this.f2556c - this.f2574m) - i16));
            if (iM2762I == 0 || iM2762I < -1 || iM2762I > this.f2569h.length) {
                throw new IllegalStateException(this.f2568g.getClass() + "#read(byte[]) returned invalid result: " + iM2762I + "\nThe InputStream implementation is buggy.");
            }
            if (iM2762I <= 0) {
                return false;
            }
            this.f2570i += iM2762I;
            m2763T();
            if (this.f2570i >= i10) {
                return true;
            }
            return m2781b0(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: e */
        public int mo2732e() {
            return this.f2574m + this.f2572k;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: f */
        public boolean mo2733f() {
            return this.f2572k == this.f2570i && !m2781b0(1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: l */
        public void mo2734l(int i10) {
            this.f2575n = i10;
            m2763T();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: m */
        public int mo2735m(int i10) throws C0593a0 {
            if (i10 < 0) {
                throw C0593a0.m2583g();
            }
            int i11 = i10 + this.f2574m + this.f2572k;
            if (i11 < 0) {
                throw C0593a0.m2584h();
            }
            int i12 = this.f2575n;
            if (i11 > i12) {
                throw C0593a0.m2587m();
            }
            this.f2575n = i11;
            m2763T();
            return i12;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: n */
        public boolean mo2736n() {
            return m2776R() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: o */
        public AbstractC0610g mo2737o() throws C0593a0 {
            int iM2775Q = m2775Q();
            int i10 = this.f2570i;
            int i11 = this.f2572k;
            if (iM2775Q <= i10 - i11 && iM2775Q > 0) {
                AbstractC0610g abstractC0610gM2683f = AbstractC0610g.m2683f(this.f2569h, i11, iM2775Q);
                this.f2572k += iM2775Q;
                return abstractC0610gM2683f;
            }
            if (iM2775Q == 0) {
                return AbstractC0610g.f2541b;
            }
            if (iM2775Q >= 0) {
                return m2768J(iM2775Q);
            }
            throw C0593a0.m2583g();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: p */
        public double mo2738p() {
            return Double.longBitsToDouble(m2774P());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: q */
        public int mo2739q() {
            return m2775Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: r */
        public int mo2740r() {
            return m2773O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: s */
        public long mo2741s() {
            return m2774P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: t */
        public float mo2742t() {
            return Float.intBitsToFloat(m2773O());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: u */
        public int mo2743u() {
            return m2775Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: v */
        public long mo2744v() {
            return m2776R();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: w */
        public int mo2745w() {
            return m2773O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: x */
        public long mo2746x() {
            return m2774P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: y */
        public int mo2747y() {
            return AbstractC0613h.m2716c(m2775Q());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0613h
        /* JADX INFO: renamed from: z */
        public long mo2748z() {
            return AbstractC0613h.m2717d(m2776R());
        }

        public c(InputStream inputStream, int i10) {
            super();
            this.f2575n = Integer.MAX_VALUE;
            C0662z.m3476b(inputStream, "input");
            this.f2568g = inputStream;
            this.f2569h = new byte[i10];
            this.f2570i = 0;
            this.f2572k = 0;
            this.f2574m = 0;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m2716c(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    /* JADX INFO: renamed from: d */
    public static long m2717d(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC0613h m2718g(InputStream inputStream) {
        return m2719h(inputStream, Barcode.FORMAT_AZTEC);
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC0613h m2719h(InputStream inputStream, int i10) {
        if (i10 > 0) {
            return inputStream == null ? m2720i(C0662z.f2847d) : new c(inputStream, i10);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC0613h m2720i(byte[] bArr) {
        return m2721j(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC0613h m2721j(byte[] bArr, int i10, int i11) {
        return m2722k(bArr, i10, i11, false);
    }

    /* JADX INFO: renamed from: k */
    public static AbstractC0613h m2722k(byte[] bArr, int i10, int i11, boolean z10) {
        b bVar = new b(bArr, i10, i11, z10);
        try {
            bVar.mo2735m(i11);
            return bVar;
        } catch (C0593a0 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: A */
    public abstract String mo2723A();

    /* JADX INFO: renamed from: B */
    public abstract String mo2724B();

    /* JADX INFO: renamed from: C */
    public abstract int mo2725C();

    /* JADX INFO: renamed from: D */
    public abstract int mo2726D();

    /* JADX INFO: renamed from: E */
    public abstract long mo2727E();

    /* JADX INFO: renamed from: F */
    public abstract boolean mo2728F(int i10);

    /* JADX INFO: renamed from: G */
    public void m2729G() throws C0593a0 {
        boolean zMo2728F;
        do {
            int iMo2725C = mo2725C();
            if (iMo2725C == 0) {
                return;
            }
            m2731b();
            this.f2554a++;
            zMo2728F = mo2728F(iMo2725C);
            this.f2554a--;
        } while (zMo2728F);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo2730a(int i10);

    /* JADX INFO: renamed from: b */
    public void m2731b() throws C0593a0 {
        if (this.f2554a >= this.f2555b) {
            throw C0593a0.m2585i();
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract int mo2732e();

    /* JADX INFO: renamed from: f */
    public abstract boolean mo2733f();

    /* JADX INFO: renamed from: l */
    public abstract void mo2734l(int i10);

    /* JADX INFO: renamed from: m */
    public abstract int mo2735m(int i10);

    /* JADX INFO: renamed from: n */
    public abstract boolean mo2736n();

    /* JADX INFO: renamed from: o */
    public abstract AbstractC0610g mo2737o();

    /* JADX INFO: renamed from: p */
    public abstract double mo2738p();

    /* JADX INFO: renamed from: q */
    public abstract int mo2739q();

    /* JADX INFO: renamed from: r */
    public abstract int mo2740r();

    /* JADX INFO: renamed from: s */
    public abstract long mo2741s();

    /* JADX INFO: renamed from: t */
    public abstract float mo2742t();

    /* JADX INFO: renamed from: u */
    public abstract int mo2743u();

    /* JADX INFO: renamed from: v */
    public abstract long mo2744v();

    /* JADX INFO: renamed from: w */
    public abstract int mo2745w();

    /* JADX INFO: renamed from: x */
    public abstract long mo2746x();

    /* JADX INFO: renamed from: y */
    public abstract int mo2747y();

    /* JADX INFO: renamed from: z */
    public abstract long mo2748z();

    public AbstractC0613h() {
        this.f2555b = f2553f;
        this.f2556c = Integer.MAX_VALUE;
        this.f2558e = false;
    }
}
