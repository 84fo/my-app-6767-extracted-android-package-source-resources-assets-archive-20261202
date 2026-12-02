package androidx.datastore.preferences.protobuf;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0619j extends AbstractC0607f {

    /* JADX INFO: renamed from: c */
    public static final Logger f2589c = Logger.getLogger(AbstractC0619j.class.getName());

    /* JADX INFO: renamed from: d */
    public static final boolean f2590d = C0642q1.m3200B();

    /* JADX INFO: renamed from: a */
    public C0622k f2591a;

    /* JADX INFO: renamed from: b */
    public boolean f2592b;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j$b */
    public static abstract class b extends AbstractC0619j {

        /* JADX INFO: renamed from: e */
        public final byte[] f2593e;

        /* JADX INFO: renamed from: f */
        public final int f2594f;

        /* JADX INFO: renamed from: g */
        public int f2595g;

        /* JADX INFO: renamed from: h */
        public int f2596h;

        public b(int i10) {
            super();
            if (i10 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i10, 20)];
            this.f2593e = bArr;
            this.f2594f = bArr.length;
        }

        /* JADX INFO: renamed from: a1 */
        public final void m2968a1(byte b) {
            byte[] bArr = this.f2593e;
            int i10 = this.f2595g;
            this.f2595g = i10 + 1;
            bArr[i10] = b;
            this.f2596h++;
        }

        /* JADX INFO: renamed from: b1 */
        public final void m2969b1(int i10) {
            byte[] bArr = this.f2593e;
            int i11 = this.f2595g;
            int i12 = i11 + 1;
            this.f2595g = i12;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i11 + 2;
            this.f2595g = i13;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i11 + 3;
            this.f2595g = i14;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.f2595g = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
            this.f2596h += 4;
        }

        /* JADX INFO: renamed from: c1 */
        public final void m2970c1(long j10) {
            byte[] bArr = this.f2593e;
            int i10 = this.f2595g;
            int i11 = i10 + 1;
            this.f2595g = i11;
            bArr[i10] = (byte) (j10 & 255);
            int i12 = i10 + 2;
            this.f2595g = i12;
            bArr[i11] = (byte) ((j10 >> 8) & 255);
            int i13 = i10 + 3;
            this.f2595g = i13;
            bArr[i12] = (byte) ((j10 >> 16) & 255);
            int i14 = i10 + 4;
            this.f2595g = i14;
            bArr[i13] = (byte) (255 & (j10 >> 24));
            int i15 = i10 + 5;
            this.f2595g = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i10 + 6;
            this.f2595g = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i10 + 7;
            this.f2595g = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.f2595g = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            this.f2596h += 8;
        }

        /* JADX INFO: renamed from: d1 */
        public final void m2971d1(int i10) {
            if (i10 >= 0) {
                m2973f1(i10);
            } else {
                m2974g1(i10);
            }
        }

        /* JADX INFO: renamed from: e1 */
        public final void m2972e1(int i10, int i11) {
            m2973f1(C0648s1.m3299c(i10, i11));
        }

        /* JADX INFO: renamed from: f1 */
        public final void m2973f1(int i10) {
            if (!AbstractC0619j.f2590d) {
                while ((i10 & (-128)) != 0) {
                    byte[] bArr = this.f2593e;
                    int i11 = this.f2595g;
                    this.f2595g = i11 + 1;
                    bArr[i11] = (byte) ((i10 | Barcode.FORMAT_ITF) & 255);
                    this.f2596h++;
                    i10 >>>= 7;
                }
                byte[] bArr2 = this.f2593e;
                int i12 = this.f2595g;
                this.f2595g = i12 + 1;
                bArr2[i12] = (byte) i10;
                this.f2596h++;
                return;
            }
            long j10 = this.f2595g;
            while ((i10 & (-128)) != 0) {
                byte[] bArr3 = this.f2593e;
                int i13 = this.f2595g;
                this.f2595g = i13 + 1;
                C0642q1.m3206H(bArr3, i13, (byte) ((i10 | Barcode.FORMAT_ITF) & 255));
                i10 >>>= 7;
            }
            byte[] bArr4 = this.f2593e;
            int i14 = this.f2595g;
            this.f2595g = i14 + 1;
            C0642q1.m3206H(bArr4, i14, (byte) i10);
            this.f2596h += (int) (((long) this.f2595g) - j10);
        }

        /* JADX INFO: renamed from: g1 */
        public final void m2974g1(long j10) {
            if (!AbstractC0619j.f2590d) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.f2593e;
                    int i10 = this.f2595g;
                    this.f2595g = i10 + 1;
                    bArr[i10] = (byte) ((((int) j10) | Barcode.FORMAT_ITF) & 255);
                    this.f2596h++;
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.f2593e;
                int i11 = this.f2595g;
                this.f2595g = i11 + 1;
                bArr2[i11] = (byte) j10;
                this.f2596h++;
                return;
            }
            long j11 = this.f2595g;
            while ((j10 & (-128)) != 0) {
                byte[] bArr3 = this.f2593e;
                int i12 = this.f2595g;
                this.f2595g = i12 + 1;
                C0642q1.m3206H(bArr3, i12, (byte) ((((int) j10) | Barcode.FORMAT_ITF) & 255));
                j10 >>>= 7;
            }
            byte[] bArr4 = this.f2593e;
            int i13 = this.f2595g;
            this.f2595g = i13 + 1;
            C0642q1.m3206H(bArr4, i13, (byte) j10);
            this.f2596h += (int) (((long) this.f2595g) - j11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: h0 */
        public final int mo2949h0() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j$c */
    public static class c extends AbstractC0619j {

        /* JADX INFO: renamed from: e */
        public final byte[] f2597e;

        /* JADX INFO: renamed from: f */
        public final int f2598f;

        /* JADX INFO: renamed from: g */
        public final int f2599g;

        /* JADX INFO: renamed from: h */
        public int f2600h;

        public c(byte[] bArr, int i10, int i11) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i12 = i10 + i11;
            if ((i10 | i11 | (bArr.length - i12)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            this.f2597e = bArr;
            this.f2598f = i10;
            this.f2600h = i10;
            this.f2599g = i12;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: D0 */
        public final void mo2922D0(int i10, int i11) throws d {
            mo2940V0(i10, 0);
            mo2923E0(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: E0 */
        public final void mo2923E0(int i10) throws d {
            if (i10 >= 0) {
                mo2942X0(i10);
            } else {
                mo2944Z0(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: H0 */
        public final void mo2926H0(int i10, InterfaceC0644r0 interfaceC0644r0, InterfaceC0612g1 interfaceC0612g1) throws d {
            mo2940V0(i10, 2);
            mo2942X0(((AbstractC0592a) interfaceC0644r0).mo2567j(interfaceC0612g1));
            interfaceC0612g1.mo2715i(interfaceC0644r0, this.f2591a);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: I0 */
        public final void mo2927I0(InterfaceC0644r0 interfaceC0644r0) throws d {
            mo2942X0(interfaceC0644r0.mo3265c());
            interfaceC0644r0.mo3268k(this);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: J0 */
        public final void mo2928J0(int i10, InterfaceC0644r0 interfaceC0644r0) throws d {
            mo2940V0(1, 3);
            mo2941W0(2, i10);
            m2976b1(3, interfaceC0644r0);
            mo2940V0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: K0 */
        public final void mo2929K0(int i10, AbstractC0610g abstractC0610g) throws d {
            mo2940V0(1, 3);
            mo2941W0(2, i10);
            mo2955n0(3, abstractC0610g);
            mo2940V0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: T0 */
        public final void mo2938T0(int i10, String str) throws d {
            mo2940V0(i10, 2);
            mo2939U0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: U0 */
        public final void mo2939U0(String str) throws d {
            int i10 = this.f2600h;
            try {
                int iM2887W = AbstractC0619j.m2887W(str.length() * 3);
                int iM2887W2 = AbstractC0619j.m2887W(str.length());
                if (iM2887W2 != iM2887W) {
                    mo2942X0(C0645r1.m3273c(str));
                    this.f2600h = C0645r1.m3272b(str, this.f2597e, this.f2600h, mo2949h0());
                    return;
                }
                int i11 = i10 + iM2887W2;
                this.f2600h = i11;
                int iM3272b = C0645r1.m3272b(str, this.f2597e, i11, mo2949h0());
                this.f2600h = i10;
                mo2942X0((iM3272b - i10) - iM2887W2);
                this.f2600h = iM3272b;
            } catch (C0645r1.d e10) {
                this.f2600h = i10;
                m2947c0(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new d(e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: V0 */
        public final void mo2940V0(int i10, int i11) throws d {
            mo2942X0(C0648s1.m3299c(i10, i11));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: W0 */
        public final void mo2941W0(int i10, int i11) throws d {
            mo2940V0(i10, 0);
            mo2942X0(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: X0 */
        public final void mo2942X0(int i10) throws d {
            while ((i10 & (-128)) != 0) {
                try {
                    byte[] bArr = this.f2597e;
                    int i11 = this.f2600h;
                    this.f2600h = i11 + 1;
                    bArr[i11] = (byte) ((i10 | Barcode.FORMAT_ITF) & 255);
                    i10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f2600h), Integer.valueOf(this.f2599g), 1), e10);
                }
            }
            byte[] bArr2 = this.f2597e;
            int i12 = this.f2600h;
            this.f2600h = i12 + 1;
            bArr2[i12] = (byte) i10;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: Y0 */
        public final void mo2943Y0(int i10, long j10) throws d {
            mo2940V0(i10, 0);
            mo2944Z0(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: Z0 */
        public final void mo2944Z0(long j10) throws d {
            if (AbstractC0619j.f2590d && mo2949h0() >= 10) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.f2597e;
                    int i10 = this.f2600h;
                    this.f2600h = i10 + 1;
                    C0642q1.m3206H(bArr, i10, (byte) ((((int) j10) | Barcode.FORMAT_ITF) & 255));
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.f2597e;
                int i11 = this.f2600h;
                this.f2600h = i11 + 1;
                C0642q1.m3206H(bArr2, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f2597e;
                    int i12 = this.f2600h;
                    this.f2600h = i12 + 1;
                    bArr3[i12] = (byte) ((((int) j10) | Barcode.FORMAT_ITF) & 255);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f2600h), Integer.valueOf(this.f2599g), 1), e10);
                }
            }
            byte[] bArr4 = this.f2597e;
            int i13 = this.f2600h;
            this.f2600h = i13 + 1;
            bArr4[i13] = (byte) j10;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j, androidx.datastore.preferences.protobuf.AbstractC0607f
        /* JADX INFO: renamed from: a */
        public final void mo2631a(byte[] bArr, int i10, int i11) throws d {
            m2975a1(bArr, i10, i11);
        }

        /* JADX INFO: renamed from: a1 */
        public final void m2975a1(byte[] bArr, int i10, int i11) throws d {
            try {
                System.arraycopy(bArr, i10, this.f2597e, this.f2600h, i11);
                this.f2600h += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f2600h), Integer.valueOf(this.f2599g), Integer.valueOf(i11)), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: b0 */
        public void mo2945b0() {
        }

        /* JADX INFO: renamed from: b1 */
        public final void m2976b1(int i10, InterfaceC0644r0 interfaceC0644r0) throws d {
            mo2940V0(i10, 2);
            mo2927I0(interfaceC0644r0);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: h0 */
        public final int mo2949h0() {
            return this.f2599g - this.f2600h;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: i0 */
        public final void mo2950i0(byte b) throws d {
            try {
                byte[] bArr = this.f2597e;
                int i10 = this.f2600h;
                this.f2600h = i10 + 1;
                bArr[i10] = b;
            } catch (IndexOutOfBoundsException e10) {
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f2600h), Integer.valueOf(this.f2599g), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: j0 */
        public final void mo2951j0(int i10, boolean z10) throws d {
            mo2940V0(i10, 0);
            mo2950i0(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: m0 */
        public final void mo2954m0(byte[] bArr, int i10, int i11) throws d {
            mo2942X0(i11);
            m2975a1(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: n0 */
        public final void mo2955n0(int i10, AbstractC0610g abstractC0610g) throws d {
            mo2940V0(i10, 2);
            mo2956o0(abstractC0610g);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: o0 */
        public final void mo2956o0(AbstractC0610g abstractC0610g) throws d {
            mo2942X0(abstractC0610g.size());
            abstractC0610g.mo2687C(this);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: t0 */
        public final void mo2961t0(int i10, int i11) throws d {
            mo2940V0(i10, 5);
            mo2962u0(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: u0 */
        public final void mo2962u0(int i10) throws d {
            try {
                byte[] bArr = this.f2597e;
                int i11 = this.f2600h;
                int i12 = i11 + 1;
                this.f2600h = i12;
                bArr[i11] = (byte) (i10 & 255);
                int i13 = i11 + 2;
                this.f2600h = i13;
                bArr[i12] = (byte) ((i10 >> 8) & 255);
                int i14 = i11 + 3;
                this.f2600h = i14;
                bArr[i13] = (byte) ((i10 >> 16) & 255);
                this.f2600h = i11 + 4;
                bArr[i14] = (byte) ((i10 >> 24) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f2600h), Integer.valueOf(this.f2599g), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: v0 */
        public final void mo2963v0(int i10, long j10) throws d {
            mo2940V0(i10, 1);
            mo2964w0(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: w0 */
        public final void mo2964w0(long j10) throws d {
            try {
                byte[] bArr = this.f2597e;
                int i10 = this.f2600h;
                int i11 = i10 + 1;
                this.f2600h = i11;
                bArr[i10] = (byte) (((int) j10) & 255);
                int i12 = i10 + 2;
                this.f2600h = i12;
                bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
                int i13 = i10 + 3;
                this.f2600h = i13;
                bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
                int i14 = i10 + 4;
                this.f2600h = i14;
                bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
                int i15 = i10 + 5;
                this.f2600h = i15;
                bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
                int i16 = i10 + 6;
                this.f2600h = i16;
                bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
                int i17 = i10 + 7;
                this.f2600h = i17;
                bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
                this.f2600h = i10 + 8;
                bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f2600h), Integer.valueOf(this.f2599g), 1), e10);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j$d */
    public static class d extends IOException {
        public d(Throwable th2) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th2);
        }

        public d(String str, Throwable th2) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th2);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j$e */
    public static final class e extends b {

        /* JADX INFO: renamed from: i */
        public final OutputStream f2601i;

        public e(OutputStream outputStream, int i10) {
            super(i10);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f2601i = outputStream;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: D0 */
        public void mo2922D0(int i10, int i11) throws IOException {
            m2978i1(20);
            m2972e1(i10, 0);
            m2971d1(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: E0 */
        public void mo2923E0(int i10) throws IOException {
            if (i10 >= 0) {
                mo2942X0(i10);
            } else {
                mo2944Z0(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: H0 */
        public void mo2926H0(int i10, InterfaceC0644r0 interfaceC0644r0, InterfaceC0612g1 interfaceC0612g1) throws IOException {
            mo2940V0(i10, 2);
            m2981l1(interfaceC0644r0, interfaceC0612g1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: I0 */
        public void mo2927I0(InterfaceC0644r0 interfaceC0644r0) throws IOException {
            mo2942X0(interfaceC0644r0.mo3265c());
            interfaceC0644r0.mo3268k(this);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: J0 */
        public void mo2928J0(int i10, InterfaceC0644r0 interfaceC0644r0) throws IOException {
            mo2940V0(1, 3);
            mo2941W0(2, i10);
            m2980k1(3, interfaceC0644r0);
            mo2940V0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: K0 */
        public void mo2929K0(int i10, AbstractC0610g abstractC0610g) throws IOException {
            mo2940V0(1, 3);
            mo2941W0(2, i10);
            mo2955n0(3, abstractC0610g);
            mo2940V0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: T0 */
        public void mo2938T0(int i10, String str) throws IOException {
            mo2940V0(i10, 2);
            mo2939U0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: U0 */
        public void mo2939U0(String str) throws IOException {
            int iM3273c;
            try {
                int length = str.length() * 3;
                int iM2887W = AbstractC0619j.m2887W(length);
                int i10 = iM2887W + length;
                int i11 = this.f2594f;
                if (i10 > i11) {
                    byte[] bArr = new byte[length];
                    int iM3272b = C0645r1.m3272b(str, bArr, 0, length);
                    mo2942X0(iM3272b);
                    mo2631a(bArr, 0, iM3272b);
                    return;
                }
                if (i10 > i11 - this.f2595g) {
                    m2977h1();
                }
                int iM2887W2 = AbstractC0619j.m2887W(str.length());
                int i12 = this.f2595g;
                try {
                    if (iM2887W2 == iM2887W) {
                        int i13 = i12 + iM2887W2;
                        this.f2595g = i13;
                        int iM3272b2 = C0645r1.m3272b(str, this.f2593e, i13, this.f2594f - i13);
                        this.f2595g = i12;
                        iM3273c = (iM3272b2 - i12) - iM2887W2;
                        m2973f1(iM3273c);
                        this.f2595g = iM3272b2;
                    } else {
                        iM3273c = C0645r1.m3273c(str);
                        m2973f1(iM3273c);
                        this.f2595g = C0645r1.m3272b(str, this.f2593e, this.f2595g, iM3273c);
                    }
                    this.f2596h += iM3273c;
                } catch (C0645r1.d e10) {
                    this.f2596h -= this.f2595g - i12;
                    this.f2595g = i12;
                    throw e10;
                } catch (ArrayIndexOutOfBoundsException e11) {
                    throw new d(e11);
                }
            } catch (C0645r1.d e12) {
                m2947c0(str, e12);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: V0 */
        public void mo2940V0(int i10, int i11) throws IOException {
            mo2942X0(C0648s1.m3299c(i10, i11));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: W0 */
        public void mo2941W0(int i10, int i11) throws IOException {
            m2978i1(20);
            m2972e1(i10, 0);
            m2973f1(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: X0 */
        public void mo2942X0(int i10) throws IOException {
            m2978i1(5);
            m2973f1(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: Y0 */
        public void mo2943Y0(int i10, long j10) throws IOException {
            m2978i1(20);
            m2972e1(i10, 0);
            m2974g1(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: Z0 */
        public void mo2944Z0(long j10) throws IOException {
            m2978i1(10);
            m2974g1(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j, androidx.datastore.preferences.protobuf.AbstractC0607f
        /* JADX INFO: renamed from: a */
        public void mo2631a(byte[] bArr, int i10, int i11) throws IOException {
            m2979j1(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: b0 */
        public void mo2945b0() throws IOException {
            if (this.f2595g > 0) {
                m2977h1();
            }
        }

        /* JADX INFO: renamed from: h1 */
        public final void m2977h1() throws IOException {
            this.f2601i.write(this.f2593e, 0, this.f2595g);
            this.f2595g = 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: i0 */
        public void mo2950i0(byte b) throws IOException {
            if (this.f2595g == this.f2594f) {
                m2977h1();
            }
            m2968a1(b);
        }

        /* JADX INFO: renamed from: i1 */
        public final void m2978i1(int i10) throws IOException {
            if (this.f2594f - this.f2595g < i10) {
                m2977h1();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: j0 */
        public void mo2951j0(int i10, boolean z10) throws IOException {
            m2978i1(11);
            m2972e1(i10, 0);
            m2968a1(z10 ? (byte) 1 : (byte) 0);
        }

        /* JADX INFO: renamed from: j1 */
        public void m2979j1(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f2594f;
            int i13 = this.f2595g;
            if (i12 - i13 >= i11) {
                System.arraycopy(bArr, i10, this.f2593e, i13, i11);
                this.f2595g += i11;
                this.f2596h += i11;
                return;
            }
            int i14 = i12 - i13;
            System.arraycopy(bArr, i10, this.f2593e, i13, i14);
            int i15 = i10 + i14;
            int i16 = i11 - i14;
            this.f2595g = this.f2594f;
            this.f2596h += i14;
            m2977h1();
            if (i16 <= this.f2594f) {
                System.arraycopy(bArr, i15, this.f2593e, 0, i16);
                this.f2595g = i16;
            } else {
                this.f2601i.write(bArr, i15, i16);
            }
            this.f2596h += i16;
        }

        /* JADX INFO: renamed from: k1 */
        public void m2980k1(int i10, InterfaceC0644r0 interfaceC0644r0) throws IOException {
            mo2940V0(i10, 2);
            mo2927I0(interfaceC0644r0);
        }

        /* JADX INFO: renamed from: l1 */
        public void m2981l1(InterfaceC0644r0 interfaceC0644r0, InterfaceC0612g1 interfaceC0612g1) throws IOException {
            mo2942X0(((AbstractC0592a) interfaceC0644r0).mo2567j(interfaceC0612g1));
            interfaceC0612g1.mo2715i(interfaceC0644r0, this.f2591a);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: m0 */
        public void mo2954m0(byte[] bArr, int i10, int i11) throws IOException {
            mo2942X0(i11);
            m2979j1(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: n0 */
        public void mo2955n0(int i10, AbstractC0610g abstractC0610g) throws IOException {
            mo2940V0(i10, 2);
            mo2956o0(abstractC0610g);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: o0 */
        public void mo2956o0(AbstractC0610g abstractC0610g) throws IOException {
            mo2942X0(abstractC0610g.size());
            abstractC0610g.mo2687C(this);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: t0 */
        public void mo2961t0(int i10, int i11) throws IOException {
            m2978i1(14);
            m2972e1(i10, 5);
            m2969b1(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: u0 */
        public void mo2962u0(int i10) throws IOException {
            m2978i1(4);
            m2969b1(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: v0 */
        public void mo2963v0(int i10, long j10) throws IOException {
            m2978i1(18);
            m2972e1(i10, 1);
            m2970c1(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0619j
        /* JADX INFO: renamed from: w0 */
        public void mo2964w0(long j10) throws IOException {
            m2978i1(8);
            m2970c1(j10);
        }
    }

    /* JADX INFO: renamed from: A */
    public static int m2865A(int i10, C0602d0 c0602d0) {
        return m2885U(i10) + m2866B(c0602d0);
    }

    /* JADX INFO: renamed from: B */
    public static int m2866B(C0602d0 c0602d0) {
        return m2867C(c0602d0.m2611b());
    }

    /* JADX INFO: renamed from: C */
    public static int m2867C(int i10) {
        return m2887W(i10) + i10;
    }

    /* JADX INFO: renamed from: D */
    public static int m2868D(int i10, InterfaceC0644r0 interfaceC0644r0) {
        return (m2885U(1) * 2) + m2886V(2, i10) + m2869E(3, interfaceC0644r0);
    }

    /* JADX INFO: renamed from: E */
    public static int m2869E(int i10, InterfaceC0644r0 interfaceC0644r0) {
        return m2885U(i10) + m2871G(interfaceC0644r0);
    }

    /* JADX INFO: renamed from: F */
    public static int m2870F(int i10, InterfaceC0644r0 interfaceC0644r0, InterfaceC0612g1 interfaceC0612g1) {
        return m2885U(i10) + m2872H(interfaceC0644r0, interfaceC0612g1);
    }

    /* JADX INFO: renamed from: G */
    public static int m2871G(InterfaceC0644r0 interfaceC0644r0) {
        return m2867C(interfaceC0644r0.mo3265c());
    }

    /* JADX INFO: renamed from: H */
    public static int m2872H(InterfaceC0644r0 interfaceC0644r0, InterfaceC0612g1 interfaceC0612g1) {
        return m2867C(((AbstractC0592a) interfaceC0644r0).mo2567j(interfaceC0612g1));
    }

    /* JADX INFO: renamed from: I */
    public static int m2873I(int i10) {
        return i10 > 4096 ? Barcode.FORMAT_AZTEC : i10;
    }

    /* JADX INFO: renamed from: J */
    public static int m2874J(int i10, AbstractC0610g abstractC0610g) {
        return (m2885U(1) * 2) + m2886V(2, i10) + m2898g(3, abstractC0610g);
    }

    /* JADX INFO: renamed from: K */
    public static int m2875K(int i10, int i11) {
        return m2885U(i10) + m2876L(i11);
    }

    /* JADX INFO: renamed from: L */
    public static int m2876L(int i10) {
        return 4;
    }

    /* JADX INFO: renamed from: M */
    public static int m2877M(int i10, long j10) {
        return m2885U(i10) + m2878N(j10);
    }

    /* JADX INFO: renamed from: N */
    public static int m2878N(long j10) {
        return 8;
    }

    /* JADX INFO: renamed from: O */
    public static int m2879O(int i10, int i11) {
        return m2885U(i10) + m2880P(i11);
    }

    /* JADX INFO: renamed from: P */
    public static int m2880P(int i10) {
        return m2887W(m2890Z(i10));
    }

    /* JADX INFO: renamed from: Q */
    public static int m2881Q(int i10, long j10) {
        return m2885U(i10) + m2882R(j10);
    }

    /* JADX INFO: renamed from: R */
    public static int m2882R(long j10) {
        return m2889Y(m2891a0(j10));
    }

    /* JADX INFO: renamed from: S */
    public static int m2883S(int i10, String str) {
        return m2885U(i10) + m2884T(str);
    }

    /* JADX INFO: renamed from: T */
    public static int m2884T(String str) {
        int length;
        try {
            length = C0645r1.m3273c(str);
        } catch (C0645r1.d unused) {
            length = str.getBytes(C0662z.f2845b).length;
        }
        return m2867C(length);
    }

    /* JADX INFO: renamed from: U */
    public static int m2885U(int i10) {
        return m2887W(C0648s1.m3299c(i10, 0));
    }

    /* JADX INFO: renamed from: V */
    public static int m2886V(int i10, int i11) {
        return m2885U(i10) + m2887W(i11);
    }

    /* JADX INFO: renamed from: W */
    public static int m2887W(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: X */
    public static int m2888X(int i10, long j10) {
        return m2885U(i10) + m2889Y(j10);
    }

    /* JADX INFO: renamed from: Y */
    public static int m2889Y(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: Z */
    public static int m2890Z(int i10) {
        return (i10 >> 31) ^ (i10 << 1);
    }

    /* JADX INFO: renamed from: a0 */
    public static long m2891a0(long j10) {
        return (j10 >> 63) ^ (j10 << 1);
    }

    /* JADX INFO: renamed from: d */
    public static int m2893d(int i10, boolean z10) {
        return m2885U(i10) + m2894e(z10);
    }

    /* JADX INFO: renamed from: e */
    public static int m2894e(boolean z10) {
        return 1;
    }

    /* JADX INFO: renamed from: e0 */
    public static AbstractC0619j m2895e0(OutputStream outputStream, int i10) {
        return new e(outputStream, i10);
    }

    /* JADX INFO: renamed from: f */
    public static int m2896f(byte[] bArr) {
        return m2867C(bArr.length);
    }

    /* JADX INFO: renamed from: f0 */
    public static AbstractC0619j m2897f0(byte[] bArr) {
        return m2899g0(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: g */
    public static int m2898g(int i10, AbstractC0610g abstractC0610g) {
        return m2885U(i10) + m2900h(abstractC0610g);
    }

    /* JADX INFO: renamed from: g0 */
    public static AbstractC0619j m2899g0(byte[] bArr, int i10, int i11) {
        return new c(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: h */
    public static int m2900h(AbstractC0610g abstractC0610g) {
        return m2867C(abstractC0610g.size());
    }

    /* JADX INFO: renamed from: i */
    public static int m2901i(int i10, double d10) {
        return m2885U(i10) + m2902j(d10);
    }

    /* JADX INFO: renamed from: j */
    public static int m2902j(double d10) {
        return 8;
    }

    /* JADX INFO: renamed from: k */
    public static int m2903k(int i10, int i11) {
        return m2885U(i10) + m2904l(i11);
    }

    /* JADX INFO: renamed from: l */
    public static int m2904l(int i10) {
        return m2915w(i10);
    }

    /* JADX INFO: renamed from: m */
    public static int m2905m(int i10, int i11) {
        return m2885U(i10) + m2906n(i11);
    }

    /* JADX INFO: renamed from: n */
    public static int m2906n(int i10) {
        return 4;
    }

    /* JADX INFO: renamed from: o */
    public static int m2907o(int i10, long j10) {
        return m2885U(i10) + m2908p(j10);
    }

    /* JADX INFO: renamed from: p */
    public static int m2908p(long j10) {
        return 8;
    }

    /* JADX INFO: renamed from: q */
    public static int m2909q(int i10, float f10) {
        return m2885U(i10) + m2910r(f10);
    }

    /* JADX INFO: renamed from: r */
    public static int m2910r(float f10) {
        return 4;
    }

    @Deprecated
    /* JADX INFO: renamed from: s */
    public static int m2911s(int i10, InterfaceC0644r0 interfaceC0644r0, InterfaceC0612g1 interfaceC0612g1) {
        return (m2885U(i10) * 2) + m2913u(interfaceC0644r0, interfaceC0612g1);
    }

    @Deprecated
    /* JADX INFO: renamed from: t */
    public static int m2912t(InterfaceC0644r0 interfaceC0644r0) {
        return interfaceC0644r0.mo3265c();
    }

    @Deprecated
    /* JADX INFO: renamed from: u */
    public static int m2913u(InterfaceC0644r0 interfaceC0644r0, InterfaceC0612g1 interfaceC0612g1) {
        return ((AbstractC0592a) interfaceC0644r0).mo2567j(interfaceC0612g1);
    }

    /* JADX INFO: renamed from: v */
    public static int m2914v(int i10, int i11) {
        return m2885U(i10) + m2915w(i11);
    }

    /* JADX INFO: renamed from: w */
    public static int m2915w(int i10) {
        return m2889Y(i10);
    }

    /* JADX INFO: renamed from: x */
    public static int m2916x(int i10, long j10) {
        return m2885U(i10) + m2917y(j10);
    }

    /* JADX INFO: renamed from: y */
    public static int m2917y(long j10) {
        return m2889Y(j10);
    }

    /* JADX INFO: renamed from: z */
    public static int m2918z(int i10, C0602d0 c0602d0) {
        return (m2885U(1) * 2) + m2886V(2, i10) + m2865A(3, c0602d0);
    }

    @Deprecated
    /* JADX INFO: renamed from: A0 */
    public final void m2919A0(int i10, InterfaceC0644r0 interfaceC0644r0, InterfaceC0612g1 interfaceC0612g1) {
        mo2940V0(i10, 3);
        m2921C0(interfaceC0644r0, interfaceC0612g1);
        mo2940V0(i10, 4);
    }

    @Deprecated
    /* JADX INFO: renamed from: B0 */
    public final void m2920B0(InterfaceC0644r0 interfaceC0644r0) {
        interfaceC0644r0.mo3268k(this);
    }

    @Deprecated
    /* JADX INFO: renamed from: C0 */
    public final void m2921C0(InterfaceC0644r0 interfaceC0644r0, InterfaceC0612g1 interfaceC0612g1) {
        interfaceC0612g1.mo2715i(interfaceC0644r0, this.f2591a);
    }

    /* JADX INFO: renamed from: D0 */
    public abstract void mo2922D0(int i10, int i11);

    /* JADX INFO: renamed from: E0 */
    public abstract void mo2923E0(int i10);

    /* JADX INFO: renamed from: F0 */
    public final void m2924F0(int i10, long j10) {
        mo2943Y0(i10, j10);
    }

    /* JADX INFO: renamed from: G0 */
    public final void m2925G0(long j10) {
        mo2944Z0(j10);
    }

    /* JADX INFO: renamed from: H0 */
    public abstract void mo2926H0(int i10, InterfaceC0644r0 interfaceC0644r0, InterfaceC0612g1 interfaceC0612g1);

    /* JADX INFO: renamed from: I0 */
    public abstract void mo2927I0(InterfaceC0644r0 interfaceC0644r0);

    /* JADX INFO: renamed from: J0 */
    public abstract void mo2928J0(int i10, InterfaceC0644r0 interfaceC0644r0);

    /* JADX INFO: renamed from: K0 */
    public abstract void mo2929K0(int i10, AbstractC0610g abstractC0610g);

    /* JADX INFO: renamed from: L0 */
    public final void m2930L0(int i10, int i11) {
        mo2961t0(i10, i11);
    }

    /* JADX INFO: renamed from: M0 */
    public final void m2931M0(int i10) {
        mo2962u0(i10);
    }

    /* JADX INFO: renamed from: N0 */
    public final void m2932N0(int i10, long j10) {
        mo2963v0(i10, j10);
    }

    /* JADX INFO: renamed from: O0 */
    public final void m2933O0(long j10) {
        mo2964w0(j10);
    }

    /* JADX INFO: renamed from: P0 */
    public final void m2934P0(int i10, int i11) {
        mo2941W0(i10, m2890Z(i11));
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m2935Q0(int i10) {
        mo2942X0(m2890Z(i10));
    }

    /* JADX INFO: renamed from: R0 */
    public final void m2936R0(int i10, long j10) {
        mo2943Y0(i10, m2891a0(j10));
    }

    /* JADX INFO: renamed from: S0 */
    public final void m2937S0(long j10) {
        mo2944Z0(m2891a0(j10));
    }

    /* JADX INFO: renamed from: T0 */
    public abstract void mo2938T0(int i10, String str);

    /* JADX INFO: renamed from: U0 */
    public abstract void mo2939U0(String str);

    /* JADX INFO: renamed from: V0 */
    public abstract void mo2940V0(int i10, int i11);

    /* JADX INFO: renamed from: W0 */
    public abstract void mo2941W0(int i10, int i11);

    /* JADX INFO: renamed from: X0 */
    public abstract void mo2942X0(int i10);

    /* JADX INFO: renamed from: Y0 */
    public abstract void mo2943Y0(int i10, long j10);

    /* JADX INFO: renamed from: Z0 */
    public abstract void mo2944Z0(long j10);

    @Override // androidx.datastore.preferences.protobuf.AbstractC0607f
    /* JADX INFO: renamed from: a */
    public abstract void mo2631a(byte[] bArr, int i10, int i11);

    /* JADX INFO: renamed from: b0 */
    public abstract void mo2945b0();

    /* JADX INFO: renamed from: c */
    public final void m2946c() {
        if (mo2949h0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m2947c0(String str, C0645r1.d dVar) throws d {
        f2589c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(C0662z.f2845b);
        try {
            mo2942X0(bytes.length);
            mo2631a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e10) {
            throw new d(e10);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m2948d0() {
        return this.f2592b;
    }

    /* JADX INFO: renamed from: h0 */
    public abstract int mo2949h0();

    /* JADX INFO: renamed from: i0 */
    public abstract void mo2950i0(byte b10);

    /* JADX INFO: renamed from: j0 */
    public abstract void mo2951j0(int i10, boolean z10);

    /* JADX INFO: renamed from: k0 */
    public final void m2952k0(boolean z10) {
        mo2950i0(z10 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: l0 */
    public final void m2953l0(byte[] bArr) {
        mo2954m0(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: m0 */
    public abstract void mo2954m0(byte[] bArr, int i10, int i11);

    /* JADX INFO: renamed from: n0 */
    public abstract void mo2955n0(int i10, AbstractC0610g abstractC0610g);

    /* JADX INFO: renamed from: o0 */
    public abstract void mo2956o0(AbstractC0610g abstractC0610g);

    /* JADX INFO: renamed from: p0 */
    public final void m2957p0(int i10, double d10) {
        mo2963v0(i10, Double.doubleToRawLongBits(d10));
    }

    /* JADX INFO: renamed from: q0 */
    public final void m2958q0(double d10) {
        mo2964w0(Double.doubleToRawLongBits(d10));
    }

    /* JADX INFO: renamed from: r0 */
    public final void m2959r0(int i10, int i11) {
        mo2922D0(i10, i11);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m2960s0(int i10) {
        mo2923E0(i10);
    }

    /* JADX INFO: renamed from: t0 */
    public abstract void mo2961t0(int i10, int i11);

    /* JADX INFO: renamed from: u0 */
    public abstract void mo2962u0(int i10);

    /* JADX INFO: renamed from: v0 */
    public abstract void mo2963v0(int i10, long j10);

    /* JADX INFO: renamed from: w0 */
    public abstract void mo2964w0(long j10);

    /* JADX INFO: renamed from: x0 */
    public final void m2965x0(int i10, float f10) {
        mo2961t0(i10, Float.floatToRawIntBits(f10));
    }

    /* JADX INFO: renamed from: y0 */
    public final void m2966y0(float f10) {
        mo2962u0(Float.floatToRawIntBits(f10));
    }

    @Deprecated
    /* JADX INFO: renamed from: z0 */
    public final void m2967z0(int i10, InterfaceC0644r0 interfaceC0644r0) {
        mo2940V0(i10, 3);
        m2920B0(interfaceC0644r0);
        mo2940V0(i10, 4);
    }

    public AbstractC0619j() {
    }
}
