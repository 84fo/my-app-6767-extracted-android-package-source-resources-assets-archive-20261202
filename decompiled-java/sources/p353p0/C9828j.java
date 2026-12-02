package p353p0;

import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.Map;
import p549x2.C12778g;

/* JADX INFO: renamed from: p0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C9828j extends FilterOutputStream {

    /* JADX INFO: renamed from: g */
    public static final byte[] f37017g = "Exif\u0000\u0000".getBytes(C9826h.f36983e);

    /* JADX INFO: renamed from: a */
    public final C9827i f37018a;

    /* JADX INFO: renamed from: b */
    public final byte[] f37019b;

    /* JADX INFO: renamed from: c */
    public final ByteBuffer f37020c;

    /* JADX INFO: renamed from: d */
    public int f37021d;

    /* JADX INFO: renamed from: e */
    public int f37022e;

    /* JADX INFO: renamed from: f */
    public int f37023f;

    /* JADX INFO: renamed from: p0.j$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m39351a(short s8) {
            return (s8 < -64 || s8 > -49 || s8 == -60 || s8 == -56 || s8 == -52) ? false : true;
        }
    }

    public C9828j(OutputStream outputStream, C9827i c9827i) {
        super(new BufferedOutputStream(outputStream, 65536));
        this.f37019b = new byte[1];
        this.f37020c = ByteBuffer.allocate(4);
        this.f37021d = 0;
        this.f37018a = c9827i;
    }

    /* JADX INFO: renamed from: a */
    public final int m39349a(int i10, byte[] bArr, int i11, int i12) {
        int iMin = Math.min(i12, i10 - this.f37020c.position());
        this.f37020c.put(bArr, i11, iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: b */
    public final void m39350b(C9820b c9820b) throws IOException {
        C9829k[][] c9829kArr = C9827i.f36997i;
        int[] iArr = new int[c9829kArr.length];
        int[] iArr2 = new int[c9829kArr.length];
        for (C9829k c9829k : C9827i.f36995g) {
            for (int i10 = 0; i10 < C9827i.f36997i.length; i10++) {
                this.f37018a.m39329d(i10).remove(c9829k.f37025b);
            }
        }
        if (!this.f37018a.m39329d(1).isEmpty()) {
            this.f37018a.m39329d(0).put(C9827i.f36995g[1].f37025b, C9826h.m39321f(0L, this.f37018a.m39330e()));
        }
        if (!this.f37018a.m39329d(2).isEmpty()) {
            this.f37018a.m39329d(0).put(C9827i.f36995g[2].f37025b, C9826h.m39321f(0L, this.f37018a.m39330e()));
        }
        if (!this.f37018a.m39329d(3).isEmpty()) {
            this.f37018a.m39329d(1).put(C9827i.f36995g[3].f37025b, C9826h.m39321f(0L, this.f37018a.m39330e()));
        }
        for (int i11 = 0; i11 < C9827i.f36997i.length; i11++) {
            Iterator<Map.Entry<String, C9826h>> it = this.f37018a.m39329d(i11).entrySet().iterator();
            int i12 = 0;
            while (it.hasNext()) {
                int iM39325j = it.next().getValue().m39325j();
                if (iM39325j > 4) {
                    i12 += iM39325j;
                }
            }
            iArr2[i11] = iArr2[i11] + i12;
        }
        int size = 8;
        for (int i13 = 0; i13 < C9827i.f36997i.length; i13++) {
            if (!this.f37018a.m39329d(i13).isEmpty()) {
                iArr[i13] = size;
                size += (this.f37018a.m39329d(i13).size() * 12) + 6 + iArr2[i13];
            }
        }
        int i14 = size + 8;
        if (!this.f37018a.m39329d(1).isEmpty()) {
            this.f37018a.m39329d(0).put(C9827i.f36995g[1].f37025b, C9826h.m39321f(iArr[1], this.f37018a.m39330e()));
        }
        if (!this.f37018a.m39329d(2).isEmpty()) {
            this.f37018a.m39329d(0).put(C9827i.f36995g[2].f37025b, C9826h.m39321f(iArr[2], this.f37018a.m39330e()));
        }
        if (!this.f37018a.m39329d(3).isEmpty()) {
            this.f37018a.m39329d(1).put(C9827i.f36995g[3].f37025b, C9826h.m39321f(iArr[3], this.f37018a.m39330e()));
        }
        c9820b.m39266f(i14);
        c9820b.write(f37017g);
        c9820b.m39264d(this.f37018a.m39330e() == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        c9820b.m39261a(this.f37018a.m39330e());
        c9820b.m39266f(42);
        c9820b.m39265e(8L);
        for (int i15 = 0; i15 < C9827i.f36997i.length; i15++) {
            if (!this.f37018a.m39329d(i15).isEmpty()) {
                c9820b.m39266f(this.f37018a.m39329d(i15).size());
                int size2 = iArr[i15] + 2 + (this.f37018a.m39329d(i15).size() * 12) + 4;
                for (Map.Entry<String, C9826h> entry : this.f37018a.m39329d(i15).entrySet()) {
                    int i16 = ((C9829k) C12778g.m48588h(C9827i.b.f37006f.get(i15).get(entry.getKey()), "Tag not supported: " + entry.getKey() + ". Tag needs to be ported from ExifInterface to ExifData.")).f37024a;
                    C9826h value = entry.getValue();
                    int iM39325j2 = value.m39325j();
                    c9820b.m39266f(i16);
                    c9820b.m39266f(value.f36987a);
                    c9820b.m39263c(value.f36988b);
                    if (iM39325j2 > 4) {
                        c9820b.m39265e(size2);
                        size2 += iM39325j2;
                    } else {
                        c9820b.write(value.f36990d);
                        if (iM39325j2 < 4) {
                            while (iM39325j2 < 4) {
                                c9820b.m39262b(0);
                                iM39325j2++;
                            }
                        }
                    }
                }
                c9820b.m39265e(0L);
                Iterator<Map.Entry<String, C9826h>> it2 = this.f37018a.m39329d(i15).entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = it2.next().getValue().f36990d;
                    if (bArr.length > 4) {
                        c9820b.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        c9820b.m39261a(ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        while (true) {
            int i12 = this.f37022e;
            if ((i12 <= 0 && this.f37023f <= 0 && this.f37021d == 2) || i11 <= 0) {
                break;
            }
            if (i12 > 0) {
                int iMin = Math.min(i11, i12);
                i11 -= iMin;
                this.f37022e -= iMin;
                i10 += iMin;
            }
            int i13 = this.f37023f;
            if (i13 > 0) {
                int iMin2 = Math.min(i11, i13);
                ((FilterOutputStream) this).out.write(bArr, i10, iMin2);
                i11 -= iMin2;
                this.f37023f -= iMin2;
                i10 += iMin2;
            }
            if (i11 == 0) {
                return;
            }
            int i14 = this.f37021d;
            if (i14 == 0) {
                int iM39349a = m39349a(2, bArr, i10, i11);
                i10 += iM39349a;
                i11 -= iM39349a;
                if (this.f37020c.position() < 2) {
                    return;
                }
                this.f37020c.rewind();
                if (this.f37020c.getShort() != -40) {
                    throw new IOException("Not a valid jpeg image, cannot write exif");
                }
                ((FilterOutputStream) this).out.write(this.f37020c.array(), 0, 2);
                this.f37021d = 1;
                this.f37020c.rewind();
                C9820b c9820b = new C9820b(((FilterOutputStream) this).out, ByteOrder.BIG_ENDIAN);
                c9820b.m39264d((short) -31);
                m39350b(c9820b);
            } else if (i14 != 1) {
                continue;
            } else {
                int iM39349a2 = m39349a(4, bArr, i10, i11);
                i10 += iM39349a2;
                i11 -= iM39349a2;
                if (this.f37020c.position() == 2 && this.f37020c.getShort() == -39) {
                    ((FilterOutputStream) this).out.write(this.f37020c.array(), 0, 2);
                    this.f37020c.rewind();
                }
                if (this.f37020c.position() < 4) {
                    return;
                }
                this.f37020c.rewind();
                short s8 = this.f37020c.getShort();
                if (s8 == -31) {
                    this.f37022e = (this.f37020c.getShort() & 65535) - 2;
                    this.f37021d = 2;
                } else if (a.m39351a(s8)) {
                    ((FilterOutputStream) this).out.write(this.f37020c.array(), 0, 4);
                    this.f37021d = 2;
                } else {
                    ((FilterOutputStream) this).out.write(this.f37020c.array(), 0, 4);
                    this.f37023f = (this.f37020c.getShort() & 65535) - 2;
                }
                this.f37020c.rewind();
            }
        }
        if (i11 > 0) {
            ((FilterOutputStream) this).out.write(bArr, i10, i11);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i10) throws IOException {
        byte[] bArr = this.f37019b;
        bArr[0] = (byte) (i10 & 255);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }
}
