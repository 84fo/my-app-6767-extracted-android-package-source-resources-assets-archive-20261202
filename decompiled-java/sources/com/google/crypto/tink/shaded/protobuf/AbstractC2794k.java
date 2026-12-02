package com.google.crypto.tink.shaded.protobuf;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2794k extends AbstractC2782g {

    /* JADX INFO: renamed from: c */
    public static final Logger f10990c = Logger.getLogger(AbstractC2794k.class.getName());

    /* JADX INFO: renamed from: d */
    public static final boolean f10991d = C2814q1.m14427E();

    /* JADX INFO: renamed from: a */
    public C2797l f10992a;

    /* JADX INFO: renamed from: b */
    public boolean f10993b;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k$b */
    public static abstract class b extends AbstractC2794k {

        /* JADX INFO: renamed from: e */
        public final byte[] f10994e;

        /* JADX INFO: renamed from: f */
        public final int f10995f;

        /* JADX INFO: renamed from: g */
        public int f10996g;

        /* JADX INFO: renamed from: h */
        public int f10997h;

        public b(int i10) {
            super();
            if (i10 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i10, 20)];
            this.f10994e = bArr;
            this.f10995f = bArr.length;
        }

        /* JADX INFO: renamed from: T0 */
        public final void m14208T0(byte b) {
            byte[] bArr = this.f10994e;
            int i10 = this.f10996g;
            this.f10996g = i10 + 1;
            bArr[i10] = b;
            this.f10997h++;
        }

        /* JADX INFO: renamed from: U0 */
        public final void m14209U0(int i10) {
            byte[] bArr = this.f10994e;
            int i11 = this.f10996g;
            int i12 = i11 + 1;
            this.f10996g = i12;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i11 + 2;
            this.f10996g = i13;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i11 + 3;
            this.f10996g = i14;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.f10996g = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
            this.f10997h += 4;
        }

        /* JADX INFO: renamed from: V0 */
        public final void m14210V0(long j10) {
            byte[] bArr = this.f10994e;
            int i10 = this.f10996g;
            int i11 = i10 + 1;
            this.f10996g = i11;
            bArr[i10] = (byte) (j10 & 255);
            int i12 = i10 + 2;
            this.f10996g = i12;
            bArr[i11] = (byte) ((j10 >> 8) & 255);
            int i13 = i10 + 3;
            this.f10996g = i13;
            bArr[i12] = (byte) ((j10 >> 16) & 255);
            int i14 = i10 + 4;
            this.f10996g = i14;
            bArr[i13] = (byte) (255 & (j10 >> 24));
            int i15 = i10 + 5;
            this.f10996g = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i10 + 6;
            this.f10996g = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i10 + 7;
            this.f10996g = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.f10996g = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            this.f10997h += 8;
        }

        /* JADX INFO: renamed from: W0 */
        public final void m14211W0(int i10) {
            if (i10 >= 0) {
                m14213Y0(i10);
            } else {
                m14214Z0(i10);
            }
        }

        /* JADX INFO: renamed from: X0 */
        public final void m14212X0(int i10, int i11) {
            m14213Y0(C2820s1.m14538c(i10, i11));
        }

        /* JADX INFO: renamed from: Y0 */
        public final void m14213Y0(int i10) {
            if (!AbstractC2794k.f10991d) {
                while ((i10 & (-128)) != 0) {
                    byte[] bArr = this.f10994e;
                    int i11 = this.f10996g;
                    this.f10996g = i11 + 1;
                    bArr[i11] = (byte) ((i10 | Barcode.FORMAT_ITF) & 255);
                    this.f10997h++;
                    i10 >>>= 7;
                }
                byte[] bArr2 = this.f10994e;
                int i12 = this.f10996g;
                this.f10996g = i12 + 1;
                bArr2[i12] = (byte) i10;
                this.f10997h++;
                return;
            }
            long j10 = this.f10996g;
            while ((i10 & (-128)) != 0) {
                byte[] bArr3 = this.f10994e;
                int i13 = this.f10996g;
                this.f10996g = i13 + 1;
                C2814q1.m14433K(bArr3, i13, (byte) ((i10 | Barcode.FORMAT_ITF) & 255));
                i10 >>>= 7;
            }
            byte[] bArr4 = this.f10994e;
            int i14 = this.f10996g;
            this.f10996g = i14 + 1;
            C2814q1.m14433K(bArr4, i14, (byte) i10);
            this.f10997h += (int) (((long) this.f10996g) - j10);
        }

        /* JADX INFO: renamed from: Z0 */
        public final void m14214Z0(long j10) {
            if (!AbstractC2794k.f10991d) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.f10994e;
                    int i10 = this.f10996g;
                    this.f10996g = i10 + 1;
                    bArr[i10] = (byte) ((((int) j10) | Barcode.FORMAT_ITF) & 255);
                    this.f10997h++;
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.f10994e;
                int i11 = this.f10996g;
                this.f10996g = i11 + 1;
                bArr2[i11] = (byte) j10;
                this.f10997h++;
                return;
            }
            long j11 = this.f10996g;
            while ((j10 & (-128)) != 0) {
                byte[] bArr3 = this.f10994e;
                int i12 = this.f10996g;
                this.f10996g = i12 + 1;
                C2814q1.m14433K(bArr3, i12, (byte) ((((int) j10) | Barcode.FORMAT_ITF) & 255));
                j10 >>>= 7;
            }
            byte[] bArr4 = this.f10994e;
            int i13 = this.f10996g;
            this.f10996g = i13 + 1;
            C2814q1.m14433K(bArr4, i13, (byte) j10);
            this.f10997h += (int) (((long) this.f10996g) - j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: h0 */
        public final int mo14189h0() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k$c */
    public static class c extends AbstractC2794k {

        /* JADX INFO: renamed from: e */
        public final byte[] f10998e;

        /* JADX INFO: renamed from: f */
        public final int f10999f;

        /* JADX INFO: renamed from: g */
        public final int f11000g;

        /* JADX INFO: renamed from: h */
        public int f11001h;

        public c(byte[] bArr, int i10, int i11) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i12 = i10 + i11;
            if ((i10 | i11 | (bArr.length - i12)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            this.f10998e = bArr;
            this.f10999f = i10;
            this.f11001h = i10;
            this.f11000g = i12;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: C0 */
        public final void mo14168C0(int i10, InterfaceC2819s0 interfaceC2819s0, InterfaceC2784g1 interfaceC2784g1) throws d {
            mo14180O0(i10, 2);
            mo14182Q0(((AbstractC2764a) interfaceC2819s0).mo13728h(interfaceC2784g1));
            interfaceC2784g1.mo13906j(interfaceC2819s0, this.f10992a);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: D0 */
        public final void mo14169D0(int i10, InterfaceC2819s0 interfaceC2819s0) throws d {
            mo14180O0(1, 3);
            mo14181P0(2, i10);
            m14217V0(3, interfaceC2819s0);
            mo14180O0(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: E0 */
        public final void mo14170E0(int i10, AbstractC2785h abstractC2785h) throws d {
            mo14180O0(1, 3);
            mo14181P0(2, i10);
            mo14193l0(3, abstractC2785h);
            mo14180O0(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: N0 */
        public final void mo14179N0(int i10, String str) throws d {
            mo14180O0(i10, 2);
            m14219X0(str);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: O0 */
        public final void mo14180O0(int i10, int i11) throws d {
            mo14182Q0(C2820s1.m14538c(i10, i11));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: P0 */
        public final void mo14181P0(int i10, int i11) throws d {
            mo14180O0(i10, 0);
            mo14182Q0(i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: Q0 */
        public final void mo14182Q0(int i10) throws d {
            while ((i10 & (-128)) != 0) {
                try {
                    byte[] bArr = this.f10998e;
                    int i11 = this.f11001h;
                    this.f11001h = i11 + 1;
                    bArr[i11] = (byte) ((i10 | Barcode.FORMAT_ITF) & 255);
                    i10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f11001h), Integer.valueOf(this.f11000g), 1), e10);
                }
            }
            byte[] bArr2 = this.f10998e;
            int i12 = this.f11001h;
            this.f11001h = i12 + 1;
            bArr2[i12] = (byte) i10;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: R0 */
        public final void mo14183R0(int i10, long j10) throws d {
            mo14180O0(i10, 0);
            mo14184S0(j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: S0 */
        public final void mo14184S0(long j10) throws d {
            if (AbstractC2794k.f10991d && mo14189h0() >= 10) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.f10998e;
                    int i10 = this.f11001h;
                    this.f11001h = i10 + 1;
                    C2814q1.m14433K(bArr, i10, (byte) ((((int) j10) | Barcode.FORMAT_ITF) & 255));
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.f10998e;
                int i11 = this.f11001h;
                this.f11001h = i11 + 1;
                C2814q1.m14433K(bArr2, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f10998e;
                    int i12 = this.f11001h;
                    this.f11001h = i12 + 1;
                    bArr3[i12] = (byte) ((((int) j10) | Barcode.FORMAT_ITF) & 255);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f11001h), Integer.valueOf(this.f11000g), 1), e10);
                }
            }
            byte[] bArr4 = this.f10998e;
            int i13 = this.f11001h;
            this.f11001h = i13 + 1;
            bArr4[i13] = (byte) j10;
        }

        /* JADX INFO: renamed from: T0 */
        public final void m14215T0(byte[] bArr, int i10, int i11) throws d {
            try {
                System.arraycopy(bArr, i10, this.f10998e, this.f11001h, i11);
                this.f11001h += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f11001h), Integer.valueOf(this.f11000g), Integer.valueOf(i11)), e10);
            }
        }

        /* JADX INFO: renamed from: U0 */
        public final void m14216U0(AbstractC2785h abstractC2785h) throws d {
            mo14182Q0(abstractC2785h.size());
            abstractC2785h.mo13917C(this);
        }

        /* JADX INFO: renamed from: V0 */
        public final void m14217V0(int i10, InterfaceC2819s0 interfaceC2819s0) throws d {
            mo14180O0(i10, 2);
            m14218W0(interfaceC2819s0);
        }

        /* JADX INFO: renamed from: W0 */
        public final void m14218W0(InterfaceC2819s0 interfaceC2819s0) throws d {
            mo14182Q0(interfaceC2819s0.mo14533c());
            interfaceC2819s0.mo14535k(this);
        }

        /* JADX INFO: renamed from: X0 */
        public final void m14219X0(String str) throws d {
            int i10 = this.f11001h;
            try {
                int iM14134W = AbstractC2794k.m14134W(str.length() * 3);
                int iM14134W2 = AbstractC2794k.m14134W(str.length());
                if (iM14134W2 != iM14134W) {
                    mo14182Q0(C2817r1.m14495g(str));
                    this.f11001h = C2817r1.m14494f(str, this.f10998e, this.f11001h, mo14189h0());
                    return;
                }
                int i11 = i10 + iM14134W2;
                this.f11001h = i11;
                int iM14494f = C2817r1.m14494f(str, this.f10998e, i11, mo14189h0());
                this.f11001h = i10;
                mo14182Q0((iM14494f - i10) - iM14134W2);
                this.f11001h = iM14494f;
            } catch (C2817r1.d e10) {
                this.f11001h = i10;
                m14187c0(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new d(e11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k, com.google.crypto.tink.shaded.protobuf.AbstractC2782g
        /* JADX INFO: renamed from: a */
        public final void mo13893a(byte[] bArr, int i10, int i11) throws d {
            m14215T0(bArr, i10, i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: b0 */
        public void mo14185b0() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: h0 */
        public final int mo14189h0() {
            return this.f11000g - this.f11001h;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: i0 */
        public final void mo14190i0(byte b) throws d {
            try {
                byte[] bArr = this.f10998e;
                int i10 = this.f11001h;
                this.f11001h = i10 + 1;
                bArr[i10] = b;
            } catch (IndexOutOfBoundsException e10) {
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f11001h), Integer.valueOf(this.f11000g), 1), e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: j0 */
        public final void mo14191j0(int i10, boolean z10) throws d {
            mo14180O0(i10, 0);
            mo14190i0(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: l0 */
        public final void mo14193l0(int i10, AbstractC2785h abstractC2785h) throws d {
            mo14180O0(i10, 2);
            m14216U0(abstractC2785h);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: q0 */
        public final void mo14198q0(int i10, int i11) throws d {
            mo14180O0(i10, 5);
            mo14199r0(i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: r0 */
        public final void mo14199r0(int i10) throws d {
            try {
                byte[] bArr = this.f10998e;
                int i11 = this.f11001h;
                int i12 = i11 + 1;
                this.f11001h = i12;
                bArr[i11] = (byte) (i10 & 255);
                int i13 = i11 + 2;
                this.f11001h = i13;
                bArr[i12] = (byte) ((i10 >> 8) & 255);
                int i14 = i11 + 3;
                this.f11001h = i14;
                bArr[i13] = (byte) ((i10 >> 16) & 255);
                this.f11001h = i11 + 4;
                bArr[i14] = (byte) ((i10 >> 24) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f11001h), Integer.valueOf(this.f11000g), 1), e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: s0 */
        public final void mo14200s0(int i10, long j10) throws d {
            mo14180O0(i10, 1);
            mo14201t0(j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: t0 */
        public final void mo14201t0(long j10) throws d {
            try {
                byte[] bArr = this.f10998e;
                int i10 = this.f11001h;
                int i11 = i10 + 1;
                this.f11001h = i11;
                bArr[i10] = (byte) (((int) j10) & 255);
                int i12 = i10 + 2;
                this.f11001h = i12;
                bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
                int i13 = i10 + 3;
                this.f11001h = i13;
                bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
                int i14 = i10 + 4;
                this.f11001h = i14;
                bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
                int i15 = i10 + 5;
                this.f11001h = i15;
                bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
                int i16 = i10 + 6;
                this.f11001h = i16;
                bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
                int i17 = i10 + 7;
                this.f11001h = i17;
                bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
                this.f11001h = i10 + 8;
                bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new d(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f11001h), Integer.valueOf(this.f11000g), 1), e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: y0 */
        public final void mo14206y0(int i10, int i11) throws d {
            mo14180O0(i10, 0);
            mo14207z0(i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: z0 */
        public final void mo14207z0(int i10) throws d {
            if (i10 >= 0) {
                mo14182Q0(i10);
            } else {
                mo14184S0(i10);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k$d */
    public static class d extends IOException {
        public d(Throwable th2) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th2);
        }

        public d(String str, Throwable th2) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th2);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k$e */
    public static final class e extends b {

        /* JADX INFO: renamed from: i */
        public final OutputStream f11002i;

        public e(OutputStream outputStream, int i10) {
            super(i10);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f11002i = outputStream;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: C0 */
        public void mo14168C0(int i10, InterfaceC2819s0 interfaceC2819s0, InterfaceC2784g1 interfaceC2784g1) throws IOException {
            mo14180O0(i10, 2);
            m14226g1(interfaceC2819s0, interfaceC2784g1);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: D0 */
        public void mo14169D0(int i10, InterfaceC2819s0 interfaceC2819s0) throws IOException {
            mo14180O0(1, 3);
            mo14181P0(2, i10);
            m14224e1(3, interfaceC2819s0);
            mo14180O0(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: E0 */
        public void mo14170E0(int i10, AbstractC2785h abstractC2785h) throws IOException {
            mo14180O0(1, 3);
            mo14181P0(2, i10);
            mo14193l0(3, abstractC2785h);
            mo14180O0(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: N0 */
        public void mo14179N0(int i10, String str) throws IOException {
            mo14180O0(i10, 2);
            m14227h1(str);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: O0 */
        public void mo14180O0(int i10, int i11) throws IOException {
            mo14182Q0(C2820s1.m14538c(i10, i11));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: P0 */
        public void mo14181P0(int i10, int i11) throws IOException {
            m14221b1(20);
            m14212X0(i10, 0);
            m14213Y0(i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: Q0 */
        public void mo14182Q0(int i10) throws IOException {
            m14221b1(5);
            m14213Y0(i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: R0 */
        public void mo14183R0(int i10, long j10) throws IOException {
            m14221b1(20);
            m14212X0(i10, 0);
            m14214Z0(j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: S0 */
        public void mo14184S0(long j10) throws IOException {
            m14221b1(10);
            m14214Z0(j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k, com.google.crypto.tink.shaded.protobuf.AbstractC2782g
        /* JADX INFO: renamed from: a */
        public void mo13893a(byte[] bArr, int i10, int i11) throws IOException {
            m14222c1(bArr, i10, i11);
        }

        /* JADX INFO: renamed from: a1 */
        public final void m14220a1() throws IOException {
            this.f11002i.write(this.f10994e, 0, this.f10996g);
            this.f10996g = 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: b0 */
        public void mo14185b0() throws IOException {
            if (this.f10996g > 0) {
                m14220a1();
            }
        }

        /* JADX INFO: renamed from: b1 */
        public final void m14221b1(int i10) throws IOException {
            if (this.f10995f - this.f10996g < i10) {
                m14220a1();
            }
        }

        /* JADX INFO: renamed from: c1 */
        public void m14222c1(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f10995f;
            int i13 = this.f10996g;
            if (i12 - i13 >= i11) {
                System.arraycopy(bArr, i10, this.f10994e, i13, i11);
                this.f10996g += i11;
                this.f10997h += i11;
                return;
            }
            int i14 = i12 - i13;
            System.arraycopy(bArr, i10, this.f10994e, i13, i14);
            int i15 = i10 + i14;
            int i16 = i11 - i14;
            this.f10996g = this.f10995f;
            this.f10997h += i14;
            m14220a1();
            if (i16 <= this.f10995f) {
                System.arraycopy(bArr, i15, this.f10994e, 0, i16);
                this.f10996g = i16;
            } else {
                this.f11002i.write(bArr, i15, i16);
            }
            this.f10997h += i16;
        }

        /* JADX INFO: renamed from: d1 */
        public void m14223d1(AbstractC2785h abstractC2785h) throws IOException {
            mo14182Q0(abstractC2785h.size());
            abstractC2785h.mo13917C(this);
        }

        /* JADX INFO: renamed from: e1 */
        public void m14224e1(int i10, InterfaceC2819s0 interfaceC2819s0) throws IOException {
            mo14180O0(i10, 2);
            m14225f1(interfaceC2819s0);
        }

        /* JADX INFO: renamed from: f1 */
        public void m14225f1(InterfaceC2819s0 interfaceC2819s0) throws IOException {
            mo14182Q0(interfaceC2819s0.mo14533c());
            interfaceC2819s0.mo14535k(this);
        }

        /* JADX INFO: renamed from: g1 */
        public void m14226g1(InterfaceC2819s0 interfaceC2819s0, InterfaceC2784g1 interfaceC2784g1) throws IOException {
            mo14182Q0(((AbstractC2764a) interfaceC2819s0).mo13728h(interfaceC2784g1));
            interfaceC2784g1.mo13906j(interfaceC2819s0, this.f10992a);
        }

        /* JADX INFO: renamed from: h1 */
        public void m14227h1(String str) throws IOException {
            int iM14495g;
            try {
                int length = str.length() * 3;
                int iM14134W = AbstractC2794k.m14134W(length);
                int i10 = iM14134W + length;
                int i11 = this.f10995f;
                if (i10 > i11) {
                    byte[] bArr = new byte[length];
                    int iM14494f = C2817r1.m14494f(str, bArr, 0, length);
                    mo14182Q0(iM14494f);
                    mo13893a(bArr, 0, iM14494f);
                    return;
                }
                if (i10 > i11 - this.f10996g) {
                    m14220a1();
                }
                int iM14134W2 = AbstractC2794k.m14134W(str.length());
                int i12 = this.f10996g;
                try {
                    if (iM14134W2 == iM14134W) {
                        int i13 = i12 + iM14134W2;
                        this.f10996g = i13;
                        int iM14494f2 = C2817r1.m14494f(str, this.f10994e, i13, this.f10995f - i13);
                        this.f10996g = i12;
                        iM14495g = (iM14494f2 - i12) - iM14134W2;
                        m14213Y0(iM14495g);
                        this.f10996g = iM14494f2;
                    } else {
                        iM14495g = C2817r1.m14495g(str);
                        m14213Y0(iM14495g);
                        this.f10996g = C2817r1.m14494f(str, this.f10994e, this.f10996g, iM14495g);
                    }
                    this.f10997h += iM14495g;
                } catch (C2817r1.d e10) {
                    this.f10997h -= this.f10996g - i12;
                    this.f10996g = i12;
                    throw e10;
                } catch (ArrayIndexOutOfBoundsException e11) {
                    throw new d(e11);
                }
            } catch (C2817r1.d e12) {
                m14187c0(str, e12);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: i0 */
        public void mo14190i0(byte b) throws IOException {
            if (this.f10996g == this.f10995f) {
                m14220a1();
            }
            m14208T0(b);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: j0 */
        public void mo14191j0(int i10, boolean z10) throws IOException {
            m14221b1(11);
            m14212X0(i10, 0);
            m14208T0(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: l0 */
        public void mo14193l0(int i10, AbstractC2785h abstractC2785h) throws IOException {
            mo14180O0(i10, 2);
            m14223d1(abstractC2785h);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: q0 */
        public void mo14198q0(int i10, int i11) throws IOException {
            m14221b1(14);
            m14212X0(i10, 5);
            m14209U0(i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: r0 */
        public void mo14199r0(int i10) throws IOException {
            m14221b1(4);
            m14209U0(i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: s0 */
        public void mo14200s0(int i10, long j10) throws IOException {
            m14221b1(18);
            m14212X0(i10, 1);
            m14210V0(j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: t0 */
        public void mo14201t0(long j10) throws IOException {
            m14221b1(8);
            m14210V0(j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: y0 */
        public void mo14206y0(int i10, int i11) throws IOException {
            m14221b1(20);
            m14212X0(i10, 0);
            m14211W0(i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2794k
        /* JADX INFO: renamed from: z0 */
        public void mo14207z0(int i10) throws IOException {
            if (i10 >= 0) {
                mo14182Q0(i10);
            } else {
                mo14184S0(i10);
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public static int m14112A(int i10, C2777e0 c2777e0) {
        return m14132U(i10) + m14113B(c2777e0);
    }

    /* JADX INFO: renamed from: B */
    public static int m14113B(C2777e0 c2777e0) {
        return m14114C(c2777e0.m13828b());
    }

    /* JADX INFO: renamed from: C */
    public static int m14114C(int i10) {
        return m14134W(i10) + i10;
    }

    /* JADX INFO: renamed from: D */
    public static int m14115D(int i10, InterfaceC2819s0 interfaceC2819s0) {
        return (m14132U(1) * 2) + m14133V(2, i10) + m14116E(3, interfaceC2819s0);
    }

    /* JADX INFO: renamed from: E */
    public static int m14116E(int i10, InterfaceC2819s0 interfaceC2819s0) {
        return m14132U(i10) + m14118G(interfaceC2819s0);
    }

    /* JADX INFO: renamed from: F */
    public static int m14117F(int i10, InterfaceC2819s0 interfaceC2819s0, InterfaceC2784g1 interfaceC2784g1) {
        return m14132U(i10) + m14119H(interfaceC2819s0, interfaceC2784g1);
    }

    /* JADX INFO: renamed from: G */
    public static int m14118G(InterfaceC2819s0 interfaceC2819s0) {
        return m14114C(interfaceC2819s0.mo14533c());
    }

    /* JADX INFO: renamed from: H */
    public static int m14119H(InterfaceC2819s0 interfaceC2819s0, InterfaceC2784g1 interfaceC2784g1) {
        return m14114C(((AbstractC2764a) interfaceC2819s0).mo13728h(interfaceC2784g1));
    }

    /* JADX INFO: renamed from: I */
    public static int m14120I(int i10) {
        return i10 > 4096 ? Barcode.FORMAT_AZTEC : i10;
    }

    /* JADX INFO: renamed from: J */
    public static int m14121J(int i10, AbstractC2785h abstractC2785h) {
        return (m14132U(1) * 2) + m14133V(2, i10) + m14145g(3, abstractC2785h);
    }

    /* JADX INFO: renamed from: K */
    public static int m14122K(int i10, int i11) {
        return m14132U(i10) + m14123L(i11);
    }

    /* JADX INFO: renamed from: L */
    public static int m14123L(int i10) {
        return 4;
    }

    /* JADX INFO: renamed from: M */
    public static int m14124M(int i10, long j10) {
        return m14132U(i10) + m14125N(j10);
    }

    /* JADX INFO: renamed from: N */
    public static int m14125N(long j10) {
        return 8;
    }

    /* JADX INFO: renamed from: O */
    public static int m14126O(int i10, int i11) {
        return m14132U(i10) + m14127P(i11);
    }

    /* JADX INFO: renamed from: P */
    public static int m14127P(int i10) {
        return m14134W(m14137Z(i10));
    }

    /* JADX INFO: renamed from: Q */
    public static int m14128Q(int i10, long j10) {
        return m14132U(i10) + m14129R(j10);
    }

    /* JADX INFO: renamed from: R */
    public static int m14129R(long j10) {
        return m14136Y(m14138a0(j10));
    }

    /* JADX INFO: renamed from: S */
    public static int m14130S(int i10, String str) {
        return m14132U(i10) + m14131T(str);
    }

    /* JADX INFO: renamed from: T */
    public static int m14131T(String str) {
        int length;
        try {
            length = C2817r1.m14495g(str);
        } catch (C2817r1.d unused) {
            length = str.getBytes(C2765a0.f10867b).length;
        }
        return m14114C(length);
    }

    /* JADX INFO: renamed from: U */
    public static int m14132U(int i10) {
        return m14134W(C2820s1.m14538c(i10, 0));
    }

    /* JADX INFO: renamed from: V */
    public static int m14133V(int i10, int i11) {
        return m14132U(i10) + m14134W(i11);
    }

    /* JADX INFO: renamed from: W */
    public static int m14134W(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: X */
    public static int m14135X(int i10, long j10) {
        return m14132U(i10) + m14136Y(j10);
    }

    /* JADX INFO: renamed from: Y */
    public static int m14136Y(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: Z */
    public static int m14137Z(int i10) {
        return (i10 >> 31) ^ (i10 << 1);
    }

    /* JADX INFO: renamed from: a0 */
    public static long m14138a0(long j10) {
        return (j10 >> 63) ^ (j10 << 1);
    }

    /* JADX INFO: renamed from: d */
    public static int m14140d(int i10, boolean z10) {
        return m14132U(i10) + m14141e(z10);
    }

    /* JADX INFO: renamed from: e */
    public static int m14141e(boolean z10) {
        return 1;
    }

    /* JADX INFO: renamed from: e0 */
    public static AbstractC2794k m14142e0(OutputStream outputStream, int i10) {
        return new e(outputStream, i10);
    }

    /* JADX INFO: renamed from: f */
    public static int m14143f(byte[] bArr) {
        return m14114C(bArr.length);
    }

    /* JADX INFO: renamed from: f0 */
    public static AbstractC2794k m14144f0(byte[] bArr) {
        return m14146g0(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: g */
    public static int m14145g(int i10, AbstractC2785h abstractC2785h) {
        return m14132U(i10) + m14147h(abstractC2785h);
    }

    /* JADX INFO: renamed from: g0 */
    public static AbstractC2794k m14146g0(byte[] bArr, int i10, int i11) {
        return new c(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: h */
    public static int m14147h(AbstractC2785h abstractC2785h) {
        return m14114C(abstractC2785h.size());
    }

    /* JADX INFO: renamed from: i */
    public static int m14148i(int i10, double d10) {
        return m14132U(i10) + m14149j(d10);
    }

    /* JADX INFO: renamed from: j */
    public static int m14149j(double d10) {
        return 8;
    }

    /* JADX INFO: renamed from: k */
    public static int m14150k(int i10, int i11) {
        return m14132U(i10) + m14151l(i11);
    }

    /* JADX INFO: renamed from: l */
    public static int m14151l(int i10) {
        return m14162w(i10);
    }

    /* JADX INFO: renamed from: m */
    public static int m14152m(int i10, int i11) {
        return m14132U(i10) + m14153n(i11);
    }

    /* JADX INFO: renamed from: n */
    public static int m14153n(int i10) {
        return 4;
    }

    /* JADX INFO: renamed from: o */
    public static int m14154o(int i10, long j10) {
        return m14132U(i10) + m14155p(j10);
    }

    /* JADX INFO: renamed from: p */
    public static int m14155p(long j10) {
        return 8;
    }

    /* JADX INFO: renamed from: q */
    public static int m14156q(int i10, float f10) {
        return m14132U(i10) + m14157r(f10);
    }

    /* JADX INFO: renamed from: r */
    public static int m14157r(float f10) {
        return 4;
    }

    @Deprecated
    /* JADX INFO: renamed from: s */
    public static int m14158s(int i10, InterfaceC2819s0 interfaceC2819s0, InterfaceC2784g1 interfaceC2784g1) {
        return (m14132U(i10) * 2) + m14160u(interfaceC2819s0, interfaceC2784g1);
    }

    @Deprecated
    /* JADX INFO: renamed from: t */
    public static int m14159t(InterfaceC2819s0 interfaceC2819s0) {
        return interfaceC2819s0.mo14533c();
    }

    @Deprecated
    /* JADX INFO: renamed from: u */
    public static int m14160u(InterfaceC2819s0 interfaceC2819s0, InterfaceC2784g1 interfaceC2784g1) {
        return ((AbstractC2764a) interfaceC2819s0).mo13728h(interfaceC2784g1);
    }

    /* JADX INFO: renamed from: v */
    public static int m14161v(int i10, int i11) {
        return m14132U(i10) + m14162w(i11);
    }

    /* JADX INFO: renamed from: w */
    public static int m14162w(int i10) {
        return m14136Y(i10);
    }

    /* JADX INFO: renamed from: x */
    public static int m14163x(int i10, long j10) {
        return m14132U(i10) + m14164y(j10);
    }

    /* JADX INFO: renamed from: y */
    public static int m14164y(long j10) {
        return m14136Y(j10);
    }

    /* JADX INFO: renamed from: z */
    public static int m14165z(int i10, C2777e0 c2777e0) {
        return (m14132U(1) * 2) + m14133V(2, i10) + m14112A(3, c2777e0);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m14166A0(int i10, long j10) {
        mo14183R0(i10, j10);
    }

    /* JADX INFO: renamed from: B0 */
    public final void m14167B0(long j10) {
        mo14184S0(j10);
    }

    /* JADX INFO: renamed from: C0 */
    public abstract void mo14168C0(int i10, InterfaceC2819s0 interfaceC2819s0, InterfaceC2784g1 interfaceC2784g1);

    /* JADX INFO: renamed from: D0 */
    public abstract void mo14169D0(int i10, InterfaceC2819s0 interfaceC2819s0);

    /* JADX INFO: renamed from: E0 */
    public abstract void mo14170E0(int i10, AbstractC2785h abstractC2785h);

    /* JADX INFO: renamed from: F0 */
    public final void m14171F0(int i10, int i11) {
        mo14198q0(i10, i11);
    }

    /* JADX INFO: renamed from: G0 */
    public final void m14172G0(int i10) {
        mo14199r0(i10);
    }

    /* JADX INFO: renamed from: H0 */
    public final void m14173H0(int i10, long j10) {
        mo14200s0(i10, j10);
    }

    /* JADX INFO: renamed from: I0 */
    public final void m14174I0(long j10) {
        mo14201t0(j10);
    }

    /* JADX INFO: renamed from: J0 */
    public final void m14175J0(int i10, int i11) {
        mo14181P0(i10, m14137Z(i11));
    }

    /* JADX INFO: renamed from: K0 */
    public final void m14176K0(int i10) {
        mo14182Q0(m14137Z(i10));
    }

    /* JADX INFO: renamed from: L0 */
    public final void m14177L0(int i10, long j10) {
        mo14183R0(i10, m14138a0(j10));
    }

    /* JADX INFO: renamed from: M0 */
    public final void m14178M0(long j10) {
        mo14184S0(m14138a0(j10));
    }

    /* JADX INFO: renamed from: N0 */
    public abstract void mo14179N0(int i10, String str);

    /* JADX INFO: renamed from: O0 */
    public abstract void mo14180O0(int i10, int i11);

    /* JADX INFO: renamed from: P0 */
    public abstract void mo14181P0(int i10, int i11);

    /* JADX INFO: renamed from: Q0 */
    public abstract void mo14182Q0(int i10);

    /* JADX INFO: renamed from: R0 */
    public abstract void mo14183R0(int i10, long j10);

    /* JADX INFO: renamed from: S0 */
    public abstract void mo14184S0(long j10);

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2782g
    /* JADX INFO: renamed from: a */
    public abstract void mo13893a(byte[] bArr, int i10, int i11);

    /* JADX INFO: renamed from: b0 */
    public abstract void mo14185b0();

    /* JADX INFO: renamed from: c */
    public final void m14186c() {
        if (mo14189h0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m14187c0(String str, C2817r1.d dVar) throws d {
        f10990c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(C2765a0.f10867b);
        try {
            mo14182Q0(bytes.length);
            mo13893a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e10) {
            throw new d(e10);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m14188d0() {
        return this.f10993b;
    }

    /* JADX INFO: renamed from: h0 */
    public abstract int mo14189h0();

    /* JADX INFO: renamed from: i0 */
    public abstract void mo14190i0(byte b10);

    /* JADX INFO: renamed from: j0 */
    public abstract void mo14191j0(int i10, boolean z10);

    /* JADX INFO: renamed from: k0 */
    public final void m14192k0(boolean z10) {
        mo14190i0(z10 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: l0 */
    public abstract void mo14193l0(int i10, AbstractC2785h abstractC2785h);

    /* JADX INFO: renamed from: m0 */
    public final void m14194m0(int i10, double d10) {
        mo14200s0(i10, Double.doubleToRawLongBits(d10));
    }

    /* JADX INFO: renamed from: n0 */
    public final void m14195n0(double d10) {
        mo14201t0(Double.doubleToRawLongBits(d10));
    }

    /* JADX INFO: renamed from: o0 */
    public final void m14196o0(int i10, int i11) {
        mo14206y0(i10, i11);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m14197p0(int i10) {
        mo14207z0(i10);
    }

    /* JADX INFO: renamed from: q0 */
    public abstract void mo14198q0(int i10, int i11);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo14199r0(int i10);

    /* JADX INFO: renamed from: s0 */
    public abstract void mo14200s0(int i10, long j10);

    /* JADX INFO: renamed from: t0 */
    public abstract void mo14201t0(long j10);

    /* JADX INFO: renamed from: u0 */
    public final void m14202u0(int i10, float f10) {
        mo14198q0(i10, Float.floatToRawIntBits(f10));
    }

    /* JADX INFO: renamed from: v0 */
    public final void m14203v0(float f10) {
        mo14199r0(Float.floatToRawIntBits(f10));
    }

    @Deprecated
    /* JADX INFO: renamed from: w0 */
    public final void m14204w0(int i10, InterfaceC2819s0 interfaceC2819s0, InterfaceC2784g1 interfaceC2784g1) {
        mo14180O0(i10, 3);
        m14205x0(interfaceC2819s0, interfaceC2784g1);
        mo14180O0(i10, 4);
    }

    @Deprecated
    /* JADX INFO: renamed from: x0 */
    public final void m14205x0(InterfaceC2819s0 interfaceC2819s0, InterfaceC2784g1 interfaceC2784g1) {
        interfaceC2784g1.mo13906j(interfaceC2819s0, this.f10992a);
    }

    /* JADX INFO: renamed from: y0 */
    public abstract void mo14206y0(int i10, int i11);

    /* JADX INFO: renamed from: z0 */
    public abstract void mo14207z0(int i10);

    public AbstractC2794k() {
    }
}
