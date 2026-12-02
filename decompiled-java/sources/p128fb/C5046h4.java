package p128fb;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: fb.h4 */
/* JADX INFO: loaded from: classes.dex */
public final class C5046h4 implements Closeable {

    /* JADX INFO: renamed from: a */
    public final InputStream f20261a;

    /* JADX INFO: renamed from: b */
    public C5040g4 f20262b;

    /* JADX INFO: renamed from: c */
    public final byte[] f20263c = new byte[8];

    /* JADX INFO: renamed from: d */
    public final C5052i4 f20264d = C5052i4.m23953a();

    public C5046h4(InputStream inputStream) {
        this.f20261a = inputStream;
    }

    /* JADX INFO: renamed from: a */
    public final long m23937a() throws IOException {
        m23946m((byte) -128);
        m23945k();
        long jM23944h = m23944h();
        if (jM23944h < 0) {
            throw new UnsupportedOperationException(String.format("the maximum supported array length is %s", Long.MAX_VALUE));
        }
        if (jM23944h > 0) {
            this.f20264d.m23959g(jM23944h);
        }
        return jM23944h;
    }

    /* JADX INFO: renamed from: b */
    public final long m23938b() throws IOException {
        boolean z10;
        m23940d();
        if (this.f20262b.m23923b() == 0) {
            z10 = true;
        } else {
            if (this.f20262b.m23923b() != 32) {
                throw new IllegalStateException(String.format("expected major type 0 or 1 but found %s", Integer.valueOf(this.f20262b.m23924c())));
            }
            z10 = false;
        }
        long jM23944h = m23944h();
        if (jM23944h >= 0) {
            return z10 ? jM23944h : ~jM23944h;
        }
        throw new UnsupportedOperationException(String.format("the maximum supported unsigned/negative integer is %s", Long.MAX_VALUE));
    }

    /* JADX INFO: renamed from: c */
    public final long m23939c() throws IOException {
        m23946m((byte) -96);
        m23945k();
        long jM23944h = m23944h();
        if (jM23944h < 0 || jM23944h > 4611686018427387903L) {
            throw new UnsupportedOperationException("the maximum supported map length is 4611686018427387903L");
        }
        if (jM23944h > 0) {
            this.f20264d.m23959g(jM23944h + jM23944h);
        }
        return jM23944h;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f20261a.close();
        this.f20264d.m23954b();
    }

    /* JADX INFO: renamed from: d */
    public final C5040g4 m23940d() throws IOException {
        if (this.f20262b == null) {
            int i10 = this.f20261a.read();
            if (i10 == -1) {
                this.f20264d.m23954b();
                return null;
            }
            C5040g4 c5040g4 = new C5040g4(i10);
            this.f20262b = c5040g4;
            byte bM23923b = c5040g4.m23923b();
            if (bM23923b == -128 || bM23923b == -96 || bM23923b == -64) {
                this.f20264d.m23956d();
                this.f20264d.m23958f();
            } else {
                if (bM23923b != -32) {
                    if (bM23923b != 0 && bM23923b != 32) {
                        if (bM23923b == 64) {
                            this.f20264d.m23957e(-1L);
                        } else {
                            if (bM23923b != 96) {
                                throw new IllegalStateException(String.format("invalid major type: %s", Integer.valueOf(this.f20262b.m23924c())));
                            }
                            this.f20264d.m23957e(-2L);
                        }
                    }
                    this.f20264d.m23958f();
                } else if (this.f20262b.m23922a() == 31) {
                    this.f20264d.m23955c();
                }
                this.f20264d.m23956d();
                this.f20264d.m23958f();
            }
        }
        return this.f20262b;
    }

    /* JADX INFO: renamed from: e */
    public final String m23941e() throws IOException {
        m23946m((byte) 96);
        return new String(m23948o(), StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m23942f() throws IOException {
        m23946m((byte) -32);
        if (this.f20262b.m23922a() > 24) {
            throw new IllegalStateException("expected simple value");
        }
        int iM23944h = (int) m23944h();
        if (iM23944h == 20) {
            return false;
        }
        if (iM23944h == 21) {
            return true;
        }
        throw new IllegalStateException(String.format("expected FALSE or TRUE", new Object[0]));
    }

    /* JADX INFO: renamed from: g */
    public final byte[] m23943g() throws IOException {
        m23946m((byte) 64);
        return m23948o();
    }

    /* JADX INFO: renamed from: h */
    public final long m23944h() throws IOException {
        if (this.f20262b.m23922a() < 24) {
            long jM23922a = this.f20262b.m23922a();
            this.f20262b = null;
            return jM23922a;
        }
        if (this.f20262b.m23922a() == 24) {
            int i10 = this.f20261a.read();
            if (i10 == -1) {
                throw new EOFException();
            }
            this.f20262b = null;
            return ((long) i10) & 255;
        }
        if (this.f20262b.m23922a() == 25) {
            m23947n(this.f20263c, 2);
            byte[] bArr = this.f20263c;
            return ((((long) bArr[0]) & 255) << 8) | (((long) bArr[1]) & 255);
        }
        if (this.f20262b.m23922a() == 26) {
            m23947n(this.f20263c, 4);
            byte[] bArr2 = this.f20263c;
            long j10 = bArr2[0];
            long j11 = bArr2[1];
            return (((long) bArr2[3]) & 255) | ((j11 & 255) << 16) | ((j10 & 255) << 24) | ((bArr2[2] & 255) << 8);
        }
        if (this.f20262b.m23922a() != 27) {
            throw new IOException(String.format("invalid additional information %s for major type %s", Byte.valueOf(this.f20262b.m23922a()), Integer.valueOf(this.f20262b.m23924c())));
        }
        m23947n(this.f20263c, 8);
        byte[] bArr3 = this.f20263c;
        long j12 = bArr3[0];
        long j13 = bArr3[1];
        long j14 = bArr3[2];
        long j15 = bArr3[3];
        return (((long) bArr3[7]) & 255) | ((j14 & 255) << 40) | ((j12 & 255) << 56) | ((j13 & 255) << 48) | ((j15 & 255) << 32) | ((bArr3[4] & 255) << 24) | ((bArr3[5] & 255) << 16) | ((bArr3[6] & 255) << 8);
    }

    /* JADX INFO: renamed from: k */
    public final void m23945k() throws IOException {
        m23940d();
        if (this.f20262b.m23922a() == 31) {
            throw new IllegalStateException(String.format("expected definite length but found %s", Byte.valueOf(this.f20262b.m23922a())));
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m23946m(byte b) throws IOException {
        m23940d();
        if (this.f20262b.m23923b() != b) {
            throw new IllegalStateException(String.format("expected major type %s but found %s", Integer.valueOf((b >> 5) & 7), Integer.valueOf(this.f20262b.m23924c())));
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m23947n(byte[] bArr, int i10) throws IOException {
        int i11 = 0;
        while (i11 != i10) {
            int i12 = this.f20261a.read(bArr, i11, i10 - i11);
            if (i12 == -1) {
                throw new EOFException();
            }
            i11 += i12;
        }
        this.f20262b = null;
    }

    /* JADX INFO: renamed from: o */
    public final byte[] m23948o() throws IOException {
        m23945k();
        long jM23944h = m23944h();
        if (jM23944h < 0 || jM23944h > 2147483647L) {
            throw new UnsupportedOperationException(String.format("the maximum supported byte/text string length is %s bytes", Integer.MAX_VALUE));
        }
        if (this.f20261a.available() < jM23944h) {
            throw new EOFException();
        }
        int i10 = (int) jM23944h;
        byte[] bArr = new byte[i10];
        m23947n(bArr, i10);
        return bArr;
    }
}
