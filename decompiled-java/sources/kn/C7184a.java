package kn;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: kn.a */
/* JADX INFO: loaded from: classes2.dex */
public class C7184a {

    /* JADX INFO: renamed from: g */
    public static final Logger f28028g = Logger.getLogger(C7184a.class.getName());

    /* JADX INFO: renamed from: h */
    public static final byte[] f28029h = new byte[Barcode.FORMAT_AZTEC];

    /* JADX INFO: renamed from: a */
    public final RandomAccessFile f28030a;

    /* JADX INFO: renamed from: b */
    public int f28031b;

    /* JADX INFO: renamed from: c */
    public int f28032c;

    /* JADX INFO: renamed from: d */
    public b f28033d;

    /* JADX INFO: renamed from: e */
    public b f28034e;

    /* JADX INFO: renamed from: f */
    public final byte[] f28035f = new byte[16];

    /* JADX INFO: renamed from: kn.a$a */
    public class a implements d {

        /* JADX INFO: renamed from: a */
        public boolean f28036a = true;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ StringBuilder f28037b;

        public a(StringBuilder sb2) {
            this.f28037b = sb2;
        }

        @Override // kn.C7184a.d
        /* JADX INFO: renamed from: a */
        public void mo29983a(InputStream inputStream, int i10) {
            if (this.f28036a) {
                this.f28036a = false;
            } else {
                this.f28037b.append(", ");
            }
            this.f28037b.append(i10);
        }
    }

    /* JADX INFO: renamed from: kn.a$b */
    public static class b {

        /* JADX INFO: renamed from: c */
        public static final b f28039c = new b(0, 0);

        /* JADX INFO: renamed from: a */
        public final int f28040a;

        /* JADX INFO: renamed from: b */
        public final int f28041b;

        public b(int i10, int i11) {
            this.f28040a = i10;
            this.f28041b = i11;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.f28040a + ", length = " + this.f28041b + "]";
        }
    }

    /* JADX INFO: renamed from: kn.a$c */
    public final class c extends InputStream {

        /* JADX INFO: renamed from: a */
        public int f28042a;

        /* JADX INFO: renamed from: b */
        public int f28043b;

        public /* synthetic */ c(C7184a c7184a, b bVar, a aVar) {
            this(bVar);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            C7184a.m29961k(bArr, "buffer");
            if ((i10 | i11) < 0 || i11 > bArr.length - i10) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i12 = this.f28043b;
            if (i12 <= 0) {
                return -1;
            }
            if (i11 > i12) {
                i11 = i12;
            }
            C7184a.this.m29977s(this.f28042a, bArr, i10, i11);
            this.f28042a = C7184a.this.m29981w(this.f28042a + i11);
            this.f28043b -= i11;
            return i11;
        }

        public c(b bVar) {
            this.f28042a = C7184a.this.m29981w(bVar.f28040a + 4);
            this.f28043b = bVar.f28041b;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.f28043b == 0) {
                return -1;
            }
            C7184a.this.f28030a.seek(this.f28042a);
            int i10 = C7184a.this.f28030a.read();
            this.f28042a = C7184a.this.m29981w(this.f28042a + 1);
            this.f28043b--;
            return i10;
        }
    }

    /* JADX INFO: renamed from: kn.a$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo29983a(InputStream inputStream, int i10);
    }

    public C7184a(File file) throws IOException {
        if (!file.exists()) {
            m29960i(file);
        }
        this.f28030a = m29962l(file);
        m29973n();
    }

    /* JADX INFO: renamed from: i */
    public static void m29960i(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile randomAccessFileM29962l = m29962l(file2);
        try {
            randomAccessFileM29962l.setLength(4096L);
            randomAccessFileM29962l.seek(0L);
            byte[] bArr = new byte[16];
            m29965z(bArr, Barcode.FORMAT_AZTEC, 0, 0, 0);
            randomAccessFileM29962l.write(bArr);
            randomAccessFileM29962l.close();
            if (!file2.renameTo(file)) {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th2) {
            randomAccessFileM29962l.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: k */
    public static <T> T m29961k(T t8, String str) {
        if (t8 != null) {
            return t8;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: l */
    public static RandomAccessFile m29962l(File file) {
        return new RandomAccessFile(file, "rwd");
    }

    /* JADX INFO: renamed from: o */
    public static int m29963o(byte[] bArr, int i10) {
        return ((bArr[i10] & 255) << 24) + ((bArr[i10 + 1] & 255) << 16) + ((bArr[i10 + 2] & 255) << 8) + (bArr[i10 + 3] & 255);
    }

    /* JADX INFO: renamed from: y */
    public static void m29964y(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) (i11 >> 24);
        bArr[i10 + 1] = (byte) (i11 >> 16);
        bArr[i10 + 2] = (byte) (i11 >> 8);
        bArr[i10 + 3] = (byte) i11;
    }

    /* JADX INFO: renamed from: z */
    public static void m29965z(byte[] bArr, int... iArr) {
        int i10 = 0;
        for (int i11 : iArr) {
            m29964y(bArr, i10, i11);
            i10 += 4;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m29966d(byte[] bArr) {
        m29967e(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m29967e(byte[] bArr, int i10, int i11) {
        int iM29981w;
        try {
            m29961k(bArr, "buffer");
            if ((i10 | i11) < 0 || i11 > bArr.length - i10) {
                throw new IndexOutOfBoundsException();
            }
            m29969g(i11);
            boolean zM29971j = m29971j();
            if (zM29971j) {
                iM29981w = 16;
            } else {
                b bVar = this.f28034e;
                iM29981w = m29981w(bVar.f28040a + 4 + bVar.f28041b);
            }
            b bVar2 = new b(iM29981w, i11);
            m29964y(this.f28035f, 0, i11);
            m29978t(bVar2.f28040a, this.f28035f, 0, 4);
            m29978t(bVar2.f28040a + 4, bArr, i10, i11);
            m29982x(this.f28031b, this.f28032c + 1, zM29971j ? bVar2.f28040a : this.f28033d.f28040a, bVar2.f28040a);
            this.f28034e = bVar2;
            this.f28032c++;
            if (zM29971j) {
                this.f28033d = bVar2;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m29968f() {
        try {
            this.f28030a.seek(0L);
            this.f28030a.write(f28029h);
            m29982x(Barcode.FORMAT_AZTEC, 0, 0, 0);
            this.f28032c = 0;
            b bVar = b.f28039c;
            this.f28033d = bVar;
            this.f28034e = bVar;
            if (this.f28031b > 4096) {
                m29979u(Barcode.FORMAT_AZTEC);
            }
            this.f28031b = Barcode.FORMAT_AZTEC;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m29969g(int i10) throws IOException {
        int i11 = i10 + 4;
        int iM29974p = m29974p();
        if (iM29974p >= i11) {
            return;
        }
        int i12 = this.f28031b;
        do {
            iM29974p += i12;
            i12 <<= 1;
        } while (iM29974p < i11);
        m29979u(i12);
        b bVar = this.f28034e;
        int iM29981w = m29981w(bVar.f28040a + 4 + bVar.f28041b);
        if (iM29981w <= this.f28033d.f28040a) {
            FileChannel channel = this.f28030a.getChannel();
            channel.position(this.f28031b);
            int i13 = iM29981w - 16;
            long j10 = i13;
            if (channel.transferTo(16L, j10, channel) != j10) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
            m29976r(16, i13);
        }
        int i14 = this.f28034e.f28040a;
        int i15 = this.f28033d.f28040a;
        if (i14 < i15) {
            int i16 = (this.f28031b + i14) - 16;
            m29982x(i12, this.f28032c, i15, i16);
            this.f28034e = new b(i16, this.f28034e.f28041b);
        } else {
            m29982x(i12, this.f28032c, i15, i14);
        }
        this.f28031b = i12;
    }

    /* JADX INFO: renamed from: h */
    public synchronized void m29970h(d dVar) {
        int iM29981w = this.f28033d.f28040a;
        for (int i10 = 0; i10 < this.f28032c; i10++) {
            b bVarM29972m = m29972m(iM29981w);
            dVar.mo29983a(new c(this, bVarM29972m, null), bVarM29972m.f28041b);
            iM29981w = m29981w(bVarM29972m.f28040a + 4 + bVarM29972m.f28041b);
        }
    }

    /* JADX INFO: renamed from: j */
    public synchronized boolean m29971j() {
        return this.f28032c == 0;
    }

    /* JADX INFO: renamed from: m */
    public final b m29972m(int i10) throws IOException {
        if (i10 == 0) {
            return b.f28039c;
        }
        m29977s(i10, this.f28035f, 0, 4);
        return new b(i10, m29963o(this.f28035f, 0));
    }

    /* JADX INFO: renamed from: n */
    public final void m29973n() throws IOException {
        this.f28030a.seek(0L);
        this.f28030a.readFully(this.f28035f);
        int iM29963o = m29963o(this.f28035f, 0);
        this.f28031b = iM29963o;
        if (iM29963o > this.f28030a.length()) {
            throw new IOException("File is truncated. Expected length: " + this.f28031b + ", Actual length: " + this.f28030a.length());
        }
        if (this.f28031b == 0) {
            throw new IOException("File is corrupt; length stored in header is 0.");
        }
        this.f28032c = m29963o(this.f28035f, 4);
        int iM29963o2 = m29963o(this.f28035f, 8);
        int iM29963o3 = m29963o(this.f28035f, 12);
        this.f28033d = m29972m(iM29963o2);
        this.f28034e = m29972m(iM29963o3);
    }

    /* JADX INFO: renamed from: p */
    public final int m29974p() {
        return this.f28031b - m29980v();
    }

    /* JADX INFO: renamed from: q */
    public synchronized void m29975q() {
        try {
            if (m29971j()) {
                throw new NoSuchElementException();
            }
            if (this.f28032c == 1) {
                m29968f();
            } else {
                b bVar = this.f28033d;
                int i10 = bVar.f28041b + 4;
                m29976r(bVar.f28040a, i10);
                int iM29981w = m29981w(this.f28033d.f28040a + i10);
                m29977s(iM29981w, this.f28035f, 0, 4);
                int iM29963o = m29963o(this.f28035f, 0);
                m29982x(this.f28031b, this.f28032c - 1, iM29981w, this.f28034e.f28040a);
                this.f28032c--;
                this.f28033d = new b(iM29981w, iM29963o);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m29976r(int i10, int i11) throws IOException {
        while (i11 > 0) {
            byte[] bArr = f28029h;
            int iMin = Math.min(i11, bArr.length);
            m29978t(i10, bArr, 0, iMin);
            i11 -= iMin;
            i10 += iMin;
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m29977s(int i10, byte[] bArr, int i11, int i12) throws IOException {
        int iM29981w = m29981w(i10);
        int i13 = iM29981w + i12;
        int i14 = this.f28031b;
        if (i13 <= i14) {
            this.f28030a.seek(iM29981w);
            this.f28030a.readFully(bArr, i11, i12);
            return;
        }
        int i15 = i14 - iM29981w;
        this.f28030a.seek(iM29981w);
        this.f28030a.readFully(bArr, i11, i15);
        this.f28030a.seek(16L);
        this.f28030a.readFully(bArr, i11 + i15, i12 - i15);
    }

    /* JADX INFO: renamed from: t */
    public final void m29978t(int i10, byte[] bArr, int i11, int i12) throws IOException {
        int iM29981w = m29981w(i10);
        int i13 = iM29981w + i12;
        int i14 = this.f28031b;
        if (i13 <= i14) {
            this.f28030a.seek(iM29981w);
            this.f28030a.write(bArr, i11, i12);
            return;
        }
        int i15 = i14 - iM29981w;
        this.f28030a.seek(iM29981w);
        this.f28030a.write(bArr, i11, i15);
        this.f28030a.seek(16L);
        this.f28030a.write(bArr, i11 + i15, i12 - i15);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append('[');
        sb2.append("fileLength=");
        sb2.append(this.f28031b);
        sb2.append(", size=");
        sb2.append(this.f28032c);
        sb2.append(", first=");
        sb2.append(this.f28033d);
        sb2.append(", last=");
        sb2.append(this.f28034e);
        sb2.append(", element lengths=[");
        try {
            m29970h(new a(sb2));
        } catch (IOException e10) {
            f28028g.log(Level.WARNING, "read error", (Throwable) e10);
        }
        sb2.append("]]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m29979u(int i10) throws IOException {
        this.f28030a.setLength(i10);
        this.f28030a.getChannel().force(true);
    }

    /* JADX INFO: renamed from: v */
    public final int m29980v() {
        if (this.f28032c == 0) {
            return 16;
        }
        b bVar = this.f28034e;
        int i10 = bVar.f28040a;
        int i11 = this.f28033d.f28040a;
        return i10 >= i11 ? (i10 - i11) + 4 + bVar.f28041b + 16 : (((i10 + 4) + bVar.f28041b) + this.f28031b) - i11;
    }

    /* JADX INFO: renamed from: w */
    public final int m29981w(int i10) {
        int i11 = this.f28031b;
        return i10 < i11 ? i10 : (i10 + 16) - i11;
    }

    /* JADX INFO: renamed from: x */
    public final void m29982x(int i10, int i11, int i12, int i13) throws IOException {
        m29965z(this.f28035f, i10, i11, i12, i13);
        this.f28030a.seek(0L);
        this.f28030a.write(this.f28035f);
    }
}
