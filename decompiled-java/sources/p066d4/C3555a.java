package p066d4;

import android.content.res.AssetManager;
import android.location.Location;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import backtraceio.library.anr.BacktraceANRSettings;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: renamed from: d4.a */
/* JADX INFO: loaded from: classes.dex */
public class C3555a {

    /* JADX INFO: renamed from: V */
    public static final SimpleDateFormat f15364V;

    /* JADX INFO: renamed from: W */
    public static final SimpleDateFormat f15365W;

    /* JADX INFO: renamed from: a0 */
    public static final e[] f15369a0;

    /* JADX INFO: renamed from: b0 */
    public static final e[] f15370b0;

    /* JADX INFO: renamed from: c0 */
    public static final e[] f15371c0;

    /* JADX INFO: renamed from: d0 */
    public static final e[] f15372d0;

    /* JADX INFO: renamed from: e0 */
    public static final e[] f15373e0;

    /* JADX INFO: renamed from: f0 */
    public static final e f15374f0;

    /* JADX INFO: renamed from: g0 */
    public static final e[] f15375g0;

    /* JADX INFO: renamed from: h0 */
    public static final e[] f15376h0;

    /* JADX INFO: renamed from: i0 */
    public static final e[] f15377i0;

    /* JADX INFO: renamed from: j0 */
    public static final e[] f15378j0;

    /* JADX INFO: renamed from: k0 */
    public static final e[][] f15379k0;

    /* JADX INFO: renamed from: l0 */
    public static final e[] f15380l0;

    /* JADX INFO: renamed from: m0 */
    public static final HashMap<Integer, e>[] f15381m0;

    /* JADX INFO: renamed from: n0 */
    public static final HashMap<String, e>[] f15382n0;

    /* JADX INFO: renamed from: o0 */
    public static final Set<String> f15383o0;

    /* JADX INFO: renamed from: p0 */
    public static final HashMap<Integer, Integer> f15384p0;

    /* JADX INFO: renamed from: q0 */
    public static final Charset f15385q0;

    /* JADX INFO: renamed from: r0 */
    public static final byte[] f15386r0;

    /* JADX INFO: renamed from: s0 */
    public static final byte[] f15387s0;

    /* JADX INFO: renamed from: t0 */
    public static final Pattern f15388t0;

    /* JADX INFO: renamed from: u0 */
    public static final Pattern f15389u0;

    /* JADX INFO: renamed from: v0 */
    public static final Pattern f15390v0;

    /* JADX INFO: renamed from: w0 */
    public static final Pattern f15392w0;

    /* JADX INFO: renamed from: a */
    public String f15396a;

    /* JADX INFO: renamed from: b */
    public FileDescriptor f15397b;

    /* JADX INFO: renamed from: c */
    public AssetManager.AssetInputStream f15398c;

    /* JADX INFO: renamed from: d */
    public int f15399d;

    /* JADX INFO: renamed from: e */
    public boolean f15400e;

    /* JADX INFO: renamed from: f */
    public final HashMap<String, d>[] f15401f;

    /* JADX INFO: renamed from: g */
    public Set<Integer> f15402g;

    /* JADX INFO: renamed from: h */
    public ByteOrder f15403h;

    /* JADX INFO: renamed from: i */
    public boolean f15404i;

    /* JADX INFO: renamed from: j */
    public boolean f15405j;

    /* JADX INFO: renamed from: k */
    public boolean f15406k;

    /* JADX INFO: renamed from: l */
    public int f15407l;

    /* JADX INFO: renamed from: m */
    public int f15408m;

    /* JADX INFO: renamed from: n */
    public byte[] f15409n;

    /* JADX INFO: renamed from: o */
    public int f15410o;

    /* JADX INFO: renamed from: p */
    public int f15411p;

    /* JADX INFO: renamed from: q */
    public int f15412q;

    /* JADX INFO: renamed from: r */
    public int f15413r;

    /* JADX INFO: renamed from: s */
    public int f15414s;

    /* JADX INFO: renamed from: t */
    public boolean f15415t;

    /* JADX INFO: renamed from: u */
    public d f15416u;

    /* JADX INFO: renamed from: v */
    public boolean f15417v;

    /* JADX INFO: renamed from: w */
    public static final boolean f15391w = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: x */
    public static final List<Integer> f15393x = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: y */
    public static final List<Integer> f15394y = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: z */
    public static final int[] f15395z = {8, 8, 8};

    /* JADX INFO: renamed from: A */
    public static final int[] f15343A = {4};

    /* JADX INFO: renamed from: B */
    public static final int[] f15344B = {8};

    /* JADX INFO: renamed from: C */
    public static final byte[] f15345C = {-1, -40, -1};

    /* JADX INFO: renamed from: D */
    public static final byte[] f15346D = {102, 116, 121, 112};

    /* JADX INFO: renamed from: E */
    public static final byte[] f15347E = {109, 105, 102, 49};

    /* JADX INFO: renamed from: F */
    public static final byte[] f15348F = {104, 101, 105, 99};

    /* JADX INFO: renamed from: G */
    public static final byte[] f15349G = {97, 118, 105, 102};

    /* JADX INFO: renamed from: H */
    public static final byte[] f15350H = {97, 118, 105, 115};

    /* JADX INFO: renamed from: I */
    public static final byte[] f15351I = {79, 76, 89, 77, 80, 0};

    /* JADX INFO: renamed from: J */
    public static final byte[] f15352J = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* JADX INFO: renamed from: K */
    public static final byte[] f15353K = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* JADX INFO: renamed from: L */
    public static final byte[] f15354L = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);

    /* JADX INFO: renamed from: M */
    public static final byte[] f15355M = {82, 73, 70, 70};

    /* JADX INFO: renamed from: N */
    public static final byte[] f15356N = {87, 69, 66, 80};

    /* JADX INFO: renamed from: O */
    public static final byte[] f15357O = {69, 88, 73, 70};

    /* JADX INFO: renamed from: P */
    public static final byte[] f15358P = {-99, 1, 42};

    /* JADX INFO: renamed from: Q */
    public static final byte[] f15359Q = "VP8X".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: R */
    public static final byte[] f15360R = "VP8L".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: S */
    public static final byte[] f15361S = "VP8 ".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: T */
    public static final byte[] f15362T = "ANIM".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: U */
    public static final byte[] f15363U = "ANMF".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: X */
    public static final String[] f15366X = {BuildConfig.FLAVOR, "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: Y */
    public static final int[] f15367Y = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* JADX INFO: renamed from: Z */
    public static final byte[] f15368Z = {65, 83, 67, 73, 73, 0, 0, 0};

    /* JADX INFO: renamed from: d4.a$a */
    public class a extends MediaDataSource {

        /* JADX INFO: renamed from: a */
        public long f15418a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ g f15419b;

        public a(g gVar) {
            this.f15419b = gVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // android.media.MediaDataSource
        public long getSize() {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j10, byte[] bArr, int i10, int i11) {
            if (i11 == 0) {
                return 0;
            }
            if (j10 < 0) {
                return -1;
            }
            try {
                long j11 = this.f15418a;
                if (j11 != j10) {
                    if (j11 >= 0 && j10 >= j11 + ((long) this.f15419b.available())) {
                        return -1;
                    }
                    this.f15419b.m18980g(j10);
                    this.f15418a = j10;
                }
                if (i11 > this.f15419b.available()) {
                    i11 = this.f15419b.available();
                }
                int i12 = this.f15419b.read(bArr, i10, i11);
                if (i12 >= 0) {
                    this.f15418a += (long) i12;
                    return i12;
                }
            } catch (IOException unused) {
            }
            this.f15418a = -1L;
            return -1;
        }
    }

    /* JADX INFO: renamed from: d4.a$c */
    public static class c extends FilterOutputStream {

        /* JADX INFO: renamed from: a */
        public final DataOutputStream f15426a;

        /* JADX INFO: renamed from: b */
        public ByteOrder f15427b;

        public c(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.f15426a = new DataOutputStream(outputStream);
            this.f15427b = byteOrder;
        }

        /* JADX INFO: renamed from: a */
        public void m18955a(ByteOrder byteOrder) {
            this.f15427b = byteOrder;
        }

        /* JADX INFO: renamed from: b */
        public void m18956b(int i10) throws IOException {
            this.f15426a.write(i10);
        }

        /* JADX INFO: renamed from: c */
        public void m18957c(int i10) throws IOException {
            ByteOrder byteOrder = this.f15427b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f15426a.write(i10 & 255);
                this.f15426a.write((i10 >>> 8) & 255);
                this.f15426a.write((i10 >>> 16) & 255);
                this.f15426a.write((i10 >>> 24) & 255);
                return;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.f15426a.write((i10 >>> 24) & 255);
                this.f15426a.write((i10 >>> 16) & 255);
                this.f15426a.write((i10 >>> 8) & 255);
                this.f15426a.write(i10 & 255);
            }
        }

        /* JADX INFO: renamed from: d */
        public void m18958d(short s8) throws IOException {
            ByteOrder byteOrder = this.f15427b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f15426a.write(s8 & 255);
                this.f15426a.write((s8 >>> 8) & 255);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.f15426a.write((s8 >>> 8) & 255);
                this.f15426a.write(s8 & 255);
            }
        }

        /* JADX INFO: renamed from: e */
        public void m18959e(long j10) throws IOException {
            if (j10 > 4294967295L) {
                throw new IllegalArgumentException("val is larger than the maximum value of a 32-bit unsigned integer");
            }
            m18957c((int) j10);
        }

        /* JADX INFO: renamed from: f */
        public void m18960f(int i10) throws IOException {
            if (i10 > 65535) {
                throw new IllegalArgumentException("val is larger than the maximum value of a 16-bit unsigned integer");
            }
            m18958d((short) i10);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f15426a.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f15426a.write(bArr, i10, i11);
        }
    }

    /* JADX INFO: renamed from: d4.a$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public final int f15428a;

        /* JADX INFO: renamed from: b */
        public final int f15429b;

        /* JADX INFO: renamed from: c */
        public final long f15430c;

        /* JADX INFO: renamed from: d */
        public final byte[] f15431d;

        public d(int i10, int i11, byte[] bArr) {
            this(i10, i11, -1L, bArr);
        }

        /* JADX INFO: renamed from: a */
        public static d m18961a(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new d(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(C3555a.f15385q0);
            return new d(1, bytes.length, bytes);
        }

        /* JADX INFO: renamed from: b */
        public static d m18962b(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C3555a.f15367Y[12] * dArr.length]);
            byteBufferWrap.order(byteOrder);
            for (double d10 : dArr) {
                byteBufferWrap.putDouble(d10);
            }
            return new d(12, dArr.length, byteBufferWrap.array());
        }

        /* JADX INFO: renamed from: c */
        public static d m18963c(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C3555a.f15367Y[9] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i10 : iArr) {
                byteBufferWrap.putInt(i10);
            }
            return new d(9, iArr.length, byteBufferWrap.array());
        }

        /* JADX INFO: renamed from: d */
        public static d m18964d(f[] fVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C3555a.f15367Y[10] * fVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (f fVar : fVarArr) {
                byteBufferWrap.putInt((int) fVar.f15436a);
                byteBufferWrap.putInt((int) fVar.f15437b);
            }
            return new d(10, fVarArr.length, byteBufferWrap.array());
        }

        /* JADX INFO: renamed from: e */
        public static d m18965e(String str) {
            byte[] bytes = (str + (char) 0).getBytes(C3555a.f15385q0);
            return new d(2, bytes.length, bytes);
        }

        /* JADX INFO: renamed from: f */
        public static d m18966f(long j10, ByteOrder byteOrder) {
            return m18967g(new long[]{j10}, byteOrder);
        }

        /* JADX INFO: renamed from: g */
        public static d m18967g(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C3555a.f15367Y[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j10 : jArr) {
                byteBufferWrap.putInt((int) j10);
            }
            return new d(4, jArr.length, byteBufferWrap.array());
        }

        /* JADX INFO: renamed from: h */
        public static d m18968h(f fVar, ByteOrder byteOrder) {
            return m18969i(new f[]{fVar}, byteOrder);
        }

        /* JADX INFO: renamed from: i */
        public static d m18969i(f[] fVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C3555a.f15367Y[5] * fVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (f fVar : fVarArr) {
                byteBufferWrap.putInt((int) fVar.f15436a);
                byteBufferWrap.putInt((int) fVar.f15437b);
            }
            return new d(5, fVarArr.length, byteBufferWrap.array());
        }

        /* JADX INFO: renamed from: j */
        public static d m18970j(int i10, ByteOrder byteOrder) {
            return m18971k(new int[]{i10}, byteOrder);
        }

        /* JADX INFO: renamed from: k */
        public static d m18971k(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C3555a.f15367Y[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i10 : iArr) {
                byteBufferWrap.putShort((short) i10);
            }
            return new d(3, iArr.length, byteBufferWrap.array());
        }

        /* JADX INFO: renamed from: l */
        public double m18972l(ByteOrder byteOrder) throws Throwable {
            Object objM18975o = m18975o(byteOrder);
            if (objM18975o == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objM18975o instanceof String) {
                return Double.parseDouble((String) objM18975o);
            }
            if (objM18975o instanceof long[]) {
                long[] jArr = (long[]) objM18975o;
                if (jArr.length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objM18975o instanceof int[]) {
                int[] iArr = (int[]) objM18975o;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objM18975o instanceof double[]) {
                double[] dArr = (double[]) objM18975o;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objM18975o instanceof f[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            f[] fVarArr = (f[]) objM18975o;
            if (fVarArr.length == 1) {
                return fVarArr[0].m18979a();
            }
            throw new NumberFormatException("There are more than one component");
        }

        /* JADX INFO: renamed from: m */
        public int m18973m(ByteOrder byteOrder) throws Throwable {
            Object objM18975o = m18975o(byteOrder);
            if (objM18975o == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objM18975o instanceof String) {
                return Integer.parseInt((String) objM18975o);
            }
            if (objM18975o instanceof long[]) {
                long[] jArr = (long[]) objM18975o;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objM18975o instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objM18975o;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        /* JADX INFO: renamed from: n */
        public String m18974n(ByteOrder byteOrder) throws Throwable {
            Object objM18975o = m18975o(byteOrder);
            if (objM18975o == null) {
                return null;
            }
            if (objM18975o instanceof String) {
                return (String) objM18975o;
            }
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            if (objM18975o instanceof long[]) {
                long[] jArr = (long[]) objM18975o;
                while (i10 < jArr.length) {
                    sb2.append(jArr[i10]);
                    i10++;
                    if (i10 != jArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objM18975o instanceof int[]) {
                int[] iArr = (int[]) objM18975o;
                while (i10 < iArr.length) {
                    sb2.append(iArr[i10]);
                    i10++;
                    if (i10 != iArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objM18975o instanceof double[]) {
                double[] dArr = (double[]) objM18975o;
                while (i10 < dArr.length) {
                    sb2.append(dArr[i10]);
                    i10++;
                    if (i10 != dArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (!(objM18975o instanceof f[])) {
                return null;
            }
            f[] fVarArr = (f[]) objM18975o;
            while (i10 < fVarArr.length) {
                sb2.append(fVarArr[i10].f15436a);
                sb2.append('/');
                sb2.append(fVarArr[i10].f15437b);
                i10++;
                if (i10 != fVarArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }

        /* JADX WARN: Code duplicated, block: B:108:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:124:? A[SYNTHETIC] */
        /* JADX WARN: Not initialized variable reg: 4, insn: 0x0032: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:18:0x0031 */
        /* JADX INFO: renamed from: o */
        public Object m18975o(ByteOrder byteOrder) throws Throwable {
            Throwable th2;
            IOException iOException;
            b bVar;
            InputStream inputStream;
            byte b;
            byte b10;
            Object str;
            InputStream inputStream2 = null;
            try {
                try {
                    bVar = new b(this.f15431d);
                    try {
                        bVar.m18953e(byteOrder);
                        int length = 0;
                        switch (this.f15428a) {
                            case 1:
                            case 6:
                                byte[] bArr = this.f15431d;
                                if (bArr.length == 1 && (b = bArr[0]) >= 0 && b <= 1) {
                                    str = new String(new char[]{(char) (b + 48)});
                                    break;
                                } else {
                                    String str2 = new String(bArr, C3555a.f15385q0);
                                    try {
                                        bVar.close();
                                        return str2;
                                    } catch (IOException e10) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                        return str2;
                                    }
                                }
                                break;
                            case 2:
                            case 7:
                                if (this.f15429b >= C3555a.f15368Z.length) {
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 >= C3555a.f15368Z.length) {
                                            length = C3555a.f15368Z.length;
                                        } else if (this.f15431d[i10] == C3555a.f15368Z[i10]) {
                                            i10++;
                                        }
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder();
                                while (length < this.f15429b && (b10 = this.f15431d[length]) != 0) {
                                    if (b10 >= 32) {
                                        sb2.append((char) b10);
                                    } else {
                                        sb2.append('?');
                                    }
                                    length++;
                                }
                                str = sb2.toString();
                                break;
                            case 3:
                                int[] iArr = new int[this.f15429b];
                                while (true) {
                                    str = iArr;
                                    if (length < this.f15429b) {
                                        iArr[length] = bVar.readUnsignedShort();
                                        length++;
                                    }
                                }
                                break;
                            case 4:
                                long[] jArr = new long[this.f15429b];
                                while (true) {
                                    str = jArr;
                                    if (length < this.f15429b) {
                                        jArr[length] = bVar.m18952d();
                                        length++;
                                    }
                                }
                                break;
                            case 5:
                                f[] fVarArr = new f[this.f15429b];
                                while (true) {
                                    str = fVarArr;
                                    if (length < this.f15429b) {
                                        fVarArr[length] = new f(bVar.m18952d(), bVar.m18952d(), null);
                                        length++;
                                    }
                                }
                                break;
                            case 8:
                                int[] iArr2 = new int[this.f15429b];
                                while (true) {
                                    str = iArr2;
                                    if (length < this.f15429b) {
                                        iArr2[length] = bVar.readShort();
                                        length++;
                                    }
                                }
                                break;
                            case 9:
                                int[] iArr3 = new int[this.f15429b];
                                while (true) {
                                    str = iArr3;
                                    if (length < this.f15429b) {
                                        iArr3[length] = bVar.readInt();
                                        length++;
                                    }
                                }
                                break;
                            case 10:
                                f[] fVarArr2 = new f[this.f15429b];
                                while (true) {
                                    str = fVarArr2;
                                    if (length < this.f15429b) {
                                        fVarArr2[length] = new f(bVar.readInt(), bVar.readInt(), null);
                                        length++;
                                    }
                                }
                                break;
                            case 11:
                                double[] dArr = new double[this.f15429b];
                                while (true) {
                                    str = dArr;
                                    if (length < this.f15429b) {
                                        dArr[length] = bVar.readFloat();
                                        length++;
                                    }
                                }
                                break;
                            case 12:
                                double[] dArr2 = new double[this.f15429b];
                                while (true) {
                                    str = dArr2;
                                    if (length < this.f15429b) {
                                        dArr2[length] = bVar.readDouble();
                                        length++;
                                    }
                                }
                                break;
                            default:
                                try {
                                    bVar.close();
                                    return null;
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                    return null;
                                }
                        }
                        try {
                            bVar.close();
                            return str;
                        } catch (IOException e12) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                            return str;
                        }
                    } catch (IOException e13) {
                        iOException = e13;
                        Log.w("ExifInterface", "IOException occurred during reading a value", iOException);
                        if (bVar != null) {
                            try {
                                bVar.close();
                            } catch (IOException e14) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e14);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        throw th2;
                    }
                    try {
                        inputStream2.close();
                        throw th2;
                    } catch (IOException e15) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e15);
                        throw th2;
                    }
                }
            } catch (IOException e16) {
                iOException = e16;
                bVar = null;
            } catch (Throwable th4) {
                th2 = th4;
                if (inputStream2 != null) {
                    throw th2;
                }
                inputStream2.close();
                throw th2;
            }
        }

        /* JADX INFO: renamed from: p */
        public int m18976p() {
            return C3555a.f15367Y[this.f15428a] * this.f15429b;
        }

        public String toString() {
            return "(" + C3555a.f15366X[this.f15428a] + ", data length:" + this.f15431d.length + ")";
        }

        public d(int i10, int i11, long j10, byte[] bArr) {
            this.f15428a = i10;
            this.f15429b = i11;
            this.f15430c = j10;
            this.f15431d = bArr;
        }
    }

    /* JADX INFO: renamed from: d4.a$f */
    public static class f {

        /* JADX INFO: renamed from: a */
        public final long f15436a;

        /* JADX INFO: renamed from: b */
        public final long f15437b;

        public /* synthetic */ f(long j10, long j11, a aVar) {
            this(j10, j11);
        }

        /* JADX INFO: renamed from: b */
        public static f m18978b(double d10) {
            long j10;
            long j11;
            long j12 = 1;
            if (d10 >= 9.223372036854776E18d || d10 <= -9.223372036854776E18d) {
                return new f(d10 > 0.0d ? Long.MAX_VALUE : Long.MIN_VALUE, 1L);
            }
            double dAbs = Math.abs(d10);
            long j13 = 0;
            long j14 = 1;
            double d11 = dAbs;
            long j15 = 0;
            while (true) {
                double d12 = d11 % 1.0d;
                long j16 = (long) (d11 - d12);
                j10 = j15 + (j16 * j12);
                j11 = (j16 * j13) + j14;
                d11 = 1.0d / d12;
                long j17 = j12;
                if (Math.abs(dAbs - (j10 / j11)) <= 1.0E-8d * dAbs) {
                    break;
                }
                j14 = j13;
                j12 = j10;
                j15 = j17;
                j13 = j11;
            }
            if (d10 < 0.0d) {
                j10 = -j10;
            }
            return new f(j10, j11);
        }

        /* JADX INFO: renamed from: a */
        public double m18979a() {
            return this.f15436a / this.f15437b;
        }

        public String toString() {
            return this.f15436a + "/" + this.f15437b;
        }

        public f(long j10, long j11) {
            if (j11 == 0) {
                this.f15436a = 0L;
                this.f15437b = 1L;
            } else {
                this.f15436a = j10;
                this.f15437b = j11;
            }
        }
    }

    static {
        e[] eVarArr = {new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e("ImageWidth", Barcode.FORMAT_QR_CODE, 3, 4), new e("ImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e("StripOffsets", 273, 3, 4), new e("Orientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("SensorTopBorder", 4, 4), new e("SensorLeftBorder", 5, 4), new e("SensorBottomBorder", 6, 4), new e("SensorRightBorder", 7, 4), new e("ISO", 23, 3), new e("JpgFromRaw", 46, 7), new e("Xmp", 700, 1)};
        f15369a0 = eVarArr;
        e[] eVarArr2 = {new e("ExposureTime", 33434, 5), new e("FNumber", 33437, 5), new e("ExposureProgram", 34850, 3), new e("SpectralSensitivity", 34852, 2), new e("PhotographicSensitivity", 34855, 3), new e("OECF", 34856, 7), new e("SensitivityType", 34864, 3), new e("StandardOutputSensitivity", 34865, 4), new e("RecommendedExposureIndex", 34866, 4), new e("ISOSpeed", 34867, 4), new e("ISOSpeedLatitudeyyy", 34868, 4), new e("ISOSpeedLatitudezzz", 34869, 4), new e("ExifVersion", 36864, 2), new e("DateTimeOriginal", 36867, 2), new e("DateTimeDigitized", 36868, 2), new e("OffsetTime", 36880, 2), new e("OffsetTimeOriginal", 36881, 2), new e("OffsetTimeDigitized", 36882, 2), new e("ComponentsConfiguration", 37121, 7), new e("CompressedBitsPerPixel", 37122, 5), new e("ShutterSpeedValue", 37377, 10), new e("ApertureValue", 37378, 5), new e("BrightnessValue", 37379, 10), new e("ExposureBiasValue", 37380, 10), new e("MaxApertureValue", 37381, 5), new e("SubjectDistance", 37382, 5), new e("MeteringMode", 37383, 3), new e("LightSource", 37384, 3), new e("Flash", 37385, 3), new e("FocalLength", 37386, 5), new e("SubjectArea", 37396, 3), new e("MakerNote", 37500, 7), new e("UserComment", 37510, 7), new e("SubSecTime", 37520, 2), new e("SubSecTimeOriginal", 37521, 2), new e("SubSecTimeDigitized", 37522, 2), new e("FlashpixVersion", 40960, 7), new e("ColorSpace", 40961, 3), new e("PixelXDimension", 40962, 3, 4), new e("PixelYDimension", 40963, 3, 4), new e("RelatedSoundFile", 40964, 2), new e("InteroperabilityIFDPointer", 40965, 4), new e("FlashEnergy", 41483, 5), new e("SpatialFrequencyResponse", 41484, 7), new e("FocalPlaneXResolution", 41486, 5), new e("FocalPlaneYResolution", 41487, 5), new e("FocalPlaneResolutionUnit", 41488, 3), new e("SubjectLocation", 41492, 3), new e("ExposureIndex", 41493, 5), new e("SensingMethod", 41495, 3), new e("FileSource", 41728, 7), new e("SceneType", 41729, 7), new e("CFAPattern", 41730, 7), new e("CustomRendered", 41985, 3), new e("ExposureMode", 41986, 3), new e("WhiteBalance", 41987, 3), new e("DigitalZoomRatio", 41988, 5), new e("FocalLengthIn35mmFilm", 41989, 3), new e("SceneCaptureType", 41990, 3), new e("GainControl", 41991, 3), new e("Contrast", 41992, 3), new e("Saturation", 41993, 3), new e("Sharpness", 41994, 3), new e("DeviceSettingDescription", 41995, 7), new e("SubjectDistanceRange", 41996, 3), new e("ImageUniqueID", 42016, 2), new e("CameraOwnerName", 42032, 2), new e("BodySerialNumber", 42033, 2), new e("LensSpecification", 42034, 5), new e("LensMake", 42035, 2), new e("LensModel", 42036, 2), new e("Gamma", 42240, 5), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        f15370b0 = eVarArr2;
        e[] eVarArr3 = {new e("GPSVersionID", 0, 1), new e("GPSLatitudeRef", 1, 2), new e("GPSLatitude", 2, 5, 10), new e("GPSLongitudeRef", 3, 2), new e("GPSLongitude", 4, 5, 10), new e("GPSAltitudeRef", 5, 1), new e("GPSAltitude", 6, 5), new e("GPSTimeStamp", 7, 5), new e("GPSSatellites", 8, 2), new e("GPSStatus", 9, 2), new e("GPSMeasureMode", 10, 2), new e("GPSDOP", 11, 5), new e("GPSSpeedRef", 12, 2), new e("GPSSpeed", 13, 5), new e("GPSTrackRef", 14, 2), new e("GPSTrack", 15, 5), new e("GPSImgDirectionRef", 16, 2), new e("GPSImgDirection", 17, 5), new e("GPSMapDatum", 18, 2), new e("GPSDestLatitudeRef", 19, 2), new e("GPSDestLatitude", 20, 5), new e("GPSDestLongitudeRef", 21, 2), new e("GPSDestLongitude", 22, 5), new e("GPSDestBearingRef", 23, 2), new e("GPSDestBearing", 24, 5), new e("GPSDestDistanceRef", 25, 2), new e("GPSDestDistance", 26, 5), new e("GPSProcessingMethod", 27, 7), new e("GPSAreaInformation", 28, 7), new e("GPSDateStamp", 29, 2), new e("GPSDifferential", 30, 3), new e("GPSHPositioningError", 31, 5)};
        f15371c0 = eVarArr3;
        e[] eVarArr4 = {new e("InteroperabilityIndex", 1, 2)};
        f15372d0 = eVarArr4;
        e[] eVarArr5 = {new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e("ThumbnailImageWidth", Barcode.FORMAT_QR_CODE, 3, 4), new e("ThumbnailImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e("StripOffsets", 273, 3, 4), new e("ThumbnailOrientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        f15373e0 = eVarArr5;
        f15374f0 = new e("StripOffsets", 273, 3);
        e[] eVarArr6 = {new e("ThumbnailImage", Barcode.FORMAT_QR_CODE, 7), new e("CameraSettingsIFDPointer", 8224, 4), new e("ImageProcessingIFDPointer", 8256, 4)};
        f15375g0 = eVarArr6;
        e[] eVarArr7 = {new e("PreviewImageStart", 257, 4), new e("PreviewImageLength", 258, 4)};
        f15376h0 = eVarArr7;
        e[] eVarArr8 = {new e("AspectFrame", 4371, 3)};
        f15377i0 = eVarArr8;
        e[] eVarArr9 = {new e("ColorSpace", 55, 3)};
        f15378j0 = eVarArr9;
        e[][] eVarArr10 = {eVarArr, eVarArr2, eVarArr3, eVarArr4, eVarArr5, eVarArr, eVarArr6, eVarArr7, eVarArr8, eVarArr9};
        f15379k0 = eVarArr10;
        f15380l0 = new e[]{new e("SubIFDPointer", 330, 4), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("InteroperabilityIFDPointer", 40965, 4), new e("CameraSettingsIFDPointer", 8224, 1), new e("ImageProcessingIFDPointer", 8256, 1)};
        f15381m0 = new HashMap[eVarArr10.length];
        f15382n0 = new HashMap[eVarArr10.length];
        f15383o0 = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        f15384p0 = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        f15385q0 = charsetForName;
        f15386r0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f15387s0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        f15364V = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        f15365W = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i10 = 0;
        while (true) {
            e[][] eVarArr11 = f15379k0;
            if (i10 >= eVarArr11.length) {
                HashMap<Integer, Integer> map = f15384p0;
                e[] eVarArr12 = f15380l0;
                map.put(Integer.valueOf(eVarArr12[0].f15432a), 5);
                map.put(Integer.valueOf(eVarArr12[1].f15432a), 1);
                map.put(Integer.valueOf(eVarArr12[2].f15432a), 2);
                map.put(Integer.valueOf(eVarArr12[3].f15432a), 3);
                map.put(Integer.valueOf(eVarArr12[4].f15432a), 7);
                map.put(Integer.valueOf(eVarArr12[5].f15432a), 8);
                f15388t0 = Pattern.compile(".*[1-9].*");
                f15389u0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f15390v0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f15392w0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f15381m0[i10] = new HashMap<>();
            f15382n0[i10] = new HashMap<>();
            for (e eVar : eVarArr11[i10]) {
                f15381m0[i10].put(Integer.valueOf(eVar.f15432a), eVar);
                f15382n0[i10].put(eVar.f15433b, eVar);
            }
            i10++;
        }
    }

    public C3555a(String str) throws Throwable {
        e[][] eVarArr = f15379k0;
        this.f15401f = new HashMap[eVarArr.length];
        this.f15402g = new HashSet(eVarArr.length);
        this.f15403h = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        m18894G(str);
    }

    /* JADX INFO: renamed from: C */
    public static int m18878C(int i10) {
        if (i10 != 4) {
            return (i10 == 9 || i10 == 15 || i10 == 12 || i10 == 13) ? 2 : 1;
        }
        return 3;
    }

    /* JADX INFO: renamed from: D */
    public static Pair<Integer, Integer> m18879D(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair<Integer, Integer> pairM18879D = m18879D(strArrSplit[0]);
            if (((Integer) pairM18879D.first).intValue() == 2) {
                return pairM18879D;
            }
            for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                Pair<Integer, Integer> pairM18879D2 = m18879D(strArrSplit[i10]);
                int iIntValue = (((Integer) pairM18879D2.first).equals(pairM18879D.first) || ((Integer) pairM18879D2.second).equals(pairM18879D.first)) ? ((Integer) pairM18879D.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairM18879D.second).intValue() == -1 || !(((Integer) pairM18879D2.first).equals(pairM18879D.second) || ((Integer) pairM18879D2.second).equals(pairM18879D.second))) ? -1 : ((Integer) pairM18879D.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (iIntValue == -1) {
                    pairM18879D = new Pair<>(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairM18879D = new Pair<>(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairM18879D;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j10 = Long.parseLong(str);
                    if (j10 < 0 || j10 > 65535) {
                        return j10 < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1);
                    }
                    return new Pair<>(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair<>(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair<>(12, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j11 = (long) Double.parseDouble(strArrSplit2[0]);
                long j12 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j11 >= 0 && j12 >= 0) {
                    if (j11 <= 2147483647L && j12 <= 2147483647L) {
                        return new Pair<>(10, 5);
                    }
                    return new Pair<>(5, -1);
                }
                return new Pair<>(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair<>(2, -1);
    }

    /* JADX INFO: renamed from: J */
    public static boolean m18880J(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f15345C;
            if (i10 >= bArr2.length) {
                return true;
            }
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: O */
    public static boolean m18881O(FileDescriptor fileDescriptor) {
        try {
            Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            if (!f15391w) {
                return false;
            }
            Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
            return false;
        }
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m18882Q(int i10) {
        return i10 == 4 || i10 == 13 || i10 == 14;
    }

    /* JADX INFO: renamed from: g */
    public static double m18887g(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d10 = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d11 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d12 = d10 + (d11 / 60.0d) + ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d);
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d12;
            }
            return -d12;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public static boolean m18888l0(int i10) {
        return (i10 == 4 || i10 == 9 || i10 == 13 || i10 == 14) ? false : true;
    }

    /* JADX INFO: renamed from: n0 */
    public static void m18889n0(CRC32 crc32, int i10) {
        crc32.update(i10 >>> 24);
        crc32.update(i10 >>> 16);
        crc32.update(i10 >>> 8);
        crc32.update(i10);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX INFO: renamed from: A */
    public byte[] m18890A() throws Throwable {
        FileDescriptor fileDescriptor;
        InputStream fileInputStream;
        Exception e10;
        InputStream inputStream = null;
        if (!this.f15404i) {
            return null;
        }
        byte[] bArr = this.f15409n;
        if (bArr != null) {
            return bArr;
        }
        try {
            fileInputStream = this.f15398c;
            if (fileInputStream != null) {
                try {
                    if (!fileInputStream.markSupported()) {
                        Log.d("ExifInterface", "Cannot read thumbnail from inputstream without mark/reset support");
                        C3556b.m18982b(fileInputStream);
                        return null;
                    }
                    fileInputStream.reset();
                    fileDescriptor = null;
                } catch (Exception e11) {
                    e10 = e11;
                    fileDescriptor = null;
                    Log.d("ExifInterface", "Encountered exception while getting thumbnail", e10);
                    C3556b.m18982b(fileInputStream);
                    if (fileDescriptor != null) {
                        C3556b.m18981a(fileDescriptor);
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    fileDescriptor = null;
                    inputStream = fileInputStream;
                    C3556b.m18982b(inputStream);
                    if (fileDescriptor != null) {
                        C3556b.m18981a(fileDescriptor);
                    }
                    throw th;
                }
            } else if (this.f15396a != null) {
                fileInputStream = new FileInputStream(this.f15396a);
                fileDescriptor = null;
            } else {
                FileDescriptor fileDescriptorDup = Os.dup(this.f15397b);
                try {
                    Os.lseek(fileDescriptorDup, 0L, OsConstants.SEEK_SET);
                    fileDescriptor = fileDescriptorDup;
                    fileInputStream = new FileInputStream(fileDescriptorDup);
                } catch (Exception e12) {
                    e10 = e12;
                    fileDescriptor = fileDescriptorDup;
                    fileInputStream = null;
                    Log.d("ExifInterface", "Encountered exception while getting thumbnail", e10);
                    C3556b.m18982b(fileInputStream);
                    if (fileDescriptor != null) {
                        C3556b.m18981a(fileDescriptor);
                    }
                    return null;
                } catch (Throwable th3) {
                    th = th3;
                    fileDescriptor = fileDescriptorDup;
                    C3556b.m18982b(inputStream);
                    if (fileDescriptor != null) {
                        C3556b.m18981a(fileDescriptor);
                    }
                    throw th;
                }
            }
            try {
                try {
                    b bVar = new b(fileInputStream);
                    bVar.m18954f(this.f15407l + this.f15411p);
                    byte[] bArr2 = new byte[this.f15408m];
                    bVar.readFully(bArr2);
                    this.f15409n = bArr2;
                    C3556b.m18982b(fileInputStream);
                    if (fileDescriptor != null) {
                        C3556b.m18981a(fileDescriptor);
                    }
                    return bArr2;
                } catch (Exception e13) {
                    e10 = e13;
                    Log.d("ExifInterface", "Encountered exception while getting thumbnail", e10);
                    C3556b.m18982b(fileInputStream);
                    if (fileDescriptor != null) {
                        C3556b.m18981a(fileDescriptor);
                    }
                    return null;
                }
            } catch (Throwable th4) {
                th = th4;
                inputStream = fileInputStream;
                C3556b.m18982b(inputStream);
                if (fileDescriptor != null) {
                    C3556b.m18981a(fileDescriptor);
                }
                throw th;
            }
        } catch (Exception e14) {
            fileInputStream = null;
            e10 = e14;
            fileDescriptor = null;
        } catch (Throwable th5) {
            th = th5;
            fileDescriptor = null;
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m18891B(b bVar) throws Throwable {
        if (f15391w) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.m18953e(ByteOrder.LITTLE_ENDIAN);
        bVar.m18954f(f15355M.length);
        int i10 = bVar.readInt() + 8;
        byte[] bArr = f15356N;
        bVar.m18954f(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i11 = bVar.readInt();
                int i12 = length + 8;
                if (Arrays.equals(f15357O, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i11];
                    bVar.readFully(bArrCopyOfRange);
                    byte[] bArr3 = f15386r0;
                    if (C3556b.m18986f(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i11);
                    }
                    this.f15411p = i12;
                    m18908X(bArrCopyOfRange, 0);
                    m18927k0(new b(bArrCopyOfRange));
                    return;
                }
                if (i11 % 2 == 1) {
                    i11++;
                }
                length = i12 + i11;
                if (length == i10) {
                    return;
                }
                if (length > i10) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.m18954f(i11);
            } catch (EOFException e10) {
                throw new IOException("Encountered corrupt WebP file.", e10);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m18892E(b bVar, HashMap<String, d> map) throws Throwable {
        d dVar = map.get("JPEGInterchangeFormat");
        d dVar2 = map.get("JPEGInterchangeFormatLength");
        if (dVar == null || dVar2 == null) {
            return;
        }
        int iM18973m = dVar.m18973m(this.f15403h);
        int iM18973m2 = dVar2.m18973m(this.f15403h);
        if (this.f15399d == 7) {
            iM18973m += this.f15412q;
        }
        if (iM18973m > 0 && iM18973m2 > 0) {
            this.f15404i = true;
            if (this.f15396a == null && this.f15398c == null && this.f15397b == null) {
                byte[] bArr = new byte[iM18973m2];
                bVar.m18954f(iM18973m);
                bVar.readFully(bArr);
                this.f15409n = bArr;
            }
            this.f15407l = iM18973m;
            this.f15408m = iM18973m2;
        }
        if (f15391w) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iM18973m + ", length: " + iM18973m2);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m18893F(b bVar, HashMap<String, d> map) throws IOException {
        int i10;
        d dVar = map.get("StripOffsets");
        d dVar2 = map.get("StripByteCounts");
        if (dVar == null || dVar2 == null) {
            return;
        }
        long[] jArrM18983c = C3556b.m18983c(dVar.m18975o(this.f15403h));
        long[] jArrM18983c2 = C3556b.m18983c(dVar2.m18975o(this.f15403h));
        if (jArrM18983c == null || jArrM18983c.length == 0) {
            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
            return;
        }
        if (jArrM18983c2 == null || jArrM18983c2.length == 0) {
            Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
            return;
        }
        if (jArrM18983c.length != jArrM18983c2.length) {
            Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
            return;
        }
        long j10 = 0;
        for (long j11 : jArrM18983c2) {
            j10 += j11;
        }
        int i11 = (int) j10;
        byte[] bArr = new byte[i11];
        int i12 = 1;
        this.f15406k = true;
        this.f15405j = true;
        this.f15404i = true;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < jArrM18983c.length) {
            int i16 = (int) jArrM18983c[i13];
            int i17 = (int) jArrM18983c2[i13];
            if (i13 < jArrM18983c.length - i12) {
                i10 = i13;
                if (i16 + i17 != jArrM18983c[i10 + 1]) {
                    this.f15406k = false;
                }
            } else {
                i10 = i13;
            }
            int i18 = i16 - i14;
            if (i18 < 0) {
                Log.d("ExifInterface", "Invalid strip offset value");
                return;
            }
            try {
                bVar.m18954f(i18);
                int i19 = i14 + i18;
                byte[] bArr2 = new byte[i17];
                try {
                    bVar.readFully(bArr2);
                    i14 = i19 + i17;
                    System.arraycopy(bArr2, 0, bArr, i15, i17);
                    i15 += i17;
                    i13 = i10 + 1;
                    i12 = 1;
                } catch (EOFException unused) {
                    Log.d("ExifInterface", "Failed to read " + i17 + " bytes.");
                    return;
                }
            } catch (EOFException unused2) {
                Log.d("ExifInterface", "Failed to skip " + i18 + " bytes.");
                return;
            }
        }
        this.f15409n = bArr;
        if (this.f15406k) {
            this.f15407l = (int) jArrM18983c[0];
            this.f15408m = i11;
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m18894G(String str) throws Throwable {
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream = null;
        this.f15398c = null;
        this.f15396a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                if (m18881O(fileInputStream2.getFD())) {
                    this.f15397b = fileInputStream2.getFD();
                } else {
                    this.f15397b = null;
                }
                m18904T(fileInputStream2);
                C3556b.m18982b(fileInputStream2);
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
                C3556b.m18982b(fileInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: H */
    public boolean m18895H() {
        int iM18929m = m18929m("Orientation", 1);
        return iM18929m == 2 || iM18929m == 7 || iM18929m == 4 || iM18929m == 5;
    }

    /* JADX INFO: renamed from: I */
    public final int m18896I(byte[] bArr) throws Throwable {
        long j10;
        b bVar = null;
        try {
            try {
                b bVar2 = new b(bArr);
                try {
                    long length = bVar2.readInt();
                    byte[] bArr2 = new byte[4];
                    bVar2.readFully(bArr2);
                    if (!Arrays.equals(bArr2, f15346D)) {
                        bVar2.close();
                        return 0;
                    }
                    if (length == 1) {
                        length = bVar2.readLong();
                        j10 = 16;
                        if (length < 16) {
                            bVar2.close();
                            return 0;
                        }
                    } else {
                        j10 = 8;
                    }
                    if (length > bArr.length) {
                        length = bArr.length;
                    }
                    long j11 = length - j10;
                    if (j11 < 8) {
                        bVar2.close();
                        return 0;
                    }
                    byte[] bArr3 = new byte[4];
                    boolean z10 = false;
                    boolean z11 = false;
                    boolean z12 = false;
                    for (long j12 = 0; j12 < j11 / 4; j12++) {
                        try {
                            bVar2.readFully(bArr3);
                            if (j12 != 1) {
                                if (Arrays.equals(bArr3, f15347E)) {
                                    z10 = true;
                                } else if (Arrays.equals(bArr3, f15348F)) {
                                    z11 = true;
                                } else if (Arrays.equals(bArr3, f15349G) || Arrays.equals(bArr3, f15350H)) {
                                    z12 = true;
                                }
                                if (!z10) {
                                    continue;
                                } else {
                                    if (z11) {
                                        bVar2.close();
                                        return 12;
                                    }
                                    if (z12) {
                                        bVar2.close();
                                        return 15;
                                    }
                                }
                            }
                        } catch (EOFException unused) {
                            bVar2.close();
                            return 0;
                        }
                    }
                    bVar2.close();
                } catch (Exception e10) {
                    e = e10;
                    bVar = bVar2;
                    if (f15391w) {
                        Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                    }
                    if (bVar != null) {
                        bVar.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bVar = bVar2;
                    if (bVar != null) {
                        bVar.close();
                    }
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
            }
            return 0;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: K */
    public final boolean m18897K(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderM18907W = m18907W(bVar2);
                this.f15403h = byteOrderM18907W;
                bVar2.m18953e(byteOrderM18907W);
                short s8 = bVar2.readShort();
                boolean z10 = s8 == 20306 || s8 == 21330;
                bVar2.close();
                return z10;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: L */
    public final boolean m18898L(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f15353K;
            if (i10 >= bArr2.length) {
                return true;
            }
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: M */
    public final boolean m18899M(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i10 = 0; i10 < bytes.length; i10++) {
            if (bArr[i10] != bytes[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m18900N(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderM18907W = m18907W(bVar2);
                this.f15403h = byteOrderM18907W;
                bVar2.m18953e(byteOrderM18907W);
                boolean z10 = bVar2.readShort() == 85;
                bVar2.close();
                return z10;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: P */
    public final boolean m18901P(HashMap<String, d> map) {
        d dVar;
        int iM18973m;
        d dVar2 = map.get("BitsPerSample");
        if (dVar2 != null) {
            int[] iArr = (int[]) dVar2.m18975o(this.f15403h);
            int[] iArr2 = f15395z;
            if (Arrays.equals(iArr2, iArr)) {
                return true;
            }
            if (this.f15399d == 3 && (dVar = map.get("PhotometricInterpretation")) != null && (((iM18973m = dVar.m18973m(this.f15403h)) == 1 && Arrays.equals(iArr, f15344B)) || (iM18973m == 6 && Arrays.equals(iArr, iArr2)))) {
                return true;
            }
        }
        if (!f15391w) {
            return false;
        }
        Log.d("ExifInterface", "Unsupported data type value");
        return false;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m18902R(HashMap<String, d> map) {
        d dVar = map.get("ImageLength");
        d dVar2 = map.get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            return false;
        }
        return dVar.m18973m(this.f15403h) <= 512 && dVar2.m18973m(this.f15403h) <= 512;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m18903S(byte[] bArr) {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f15355M;
            if (i10 >= bArr2.length) {
                int i11 = 0;
                while (true) {
                    byte[] bArr3 = f15356N;
                    if (i11 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[f15355M.length + i11 + 4] != bArr3[i11]) {
                        return false;
                    }
                    i11++;
                }
            } else {
                if (bArr[i10] != bArr2[i10]) {
                    return false;
                }
                i10++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00af A[Catch: all -> 0x0013, TRY_LEAVE, TryCatch #2 {all -> 0x0013, blocks: (B:3:0x0002, B:5:0x0007, B:12:0x001c, B:14:0x0020, B:15:0x002e, B:17:0x0036, B:19:0x003f, B:38:0x0071, B:25:0x0050, B:32:0x005e, B:35:0x0066, B:36:0x006a, B:37:0x006e, B:39:0x007b, B:41:0x0085, B:44:0x008d, B:47:0x0095, B:50:0x009d, B:55:0x00ab, B:57:0x00af), top: B:66:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: T */
    public final void m18904T(InputStream inputStream) {
        boolean z10;
        for (int i10 = 0; i10 < f15379k0.length; i10++) {
            try {
                try {
                    this.f15401f[i10] = new HashMap<>();
                } catch (Throwable th2) {
                    m18915e();
                    if (f15391w) {
                        m18906V();
                    }
                    throw th2;
                }
            } catch (IOException e10) {
                e = e10;
                z10 = f15391w;
                if (z10) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                m18915e();
                if (z10) {
                    m18906V();
                    return;
                }
                return;
            } catch (UnsupportedOperationException e11) {
                e = e11;
                z10 = f15391w;
                if (z10) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                m18915e();
                if (z10) {
                    m18906V();
                    return;
                }
                return;
            }
        }
        if (!this.f15400e) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, BacktraceANRSettings.DEFAULT_ANR_TIMEOUT);
            this.f15399d = m18938r(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        if (m18888l0(this.f15399d)) {
            g gVar = new g(inputStream);
            if (!this.f15400e) {
                int i11 = this.f15399d;
                if (i11 == 12 || i11 == 15) {
                    m18932o(gVar, i11);
                } else if (i11 == 7) {
                    m18940s(gVar);
                } else if (i11 == 10) {
                    m18946x(gVar);
                } else {
                    m18944v(gVar);
                }
            } else if (!m18947y(gVar)) {
                m18915e();
                if (f15391w) {
                    m18906V();
                    return;
                }
                return;
            }
            gVar.m18980g(this.f15411p);
            m18927k0(gVar);
        } else {
            b bVar = new b(inputStream);
            int i12 = this.f15399d;
            if (i12 == 4) {
                m18934p(bVar, 0, 0);
            } else if (i12 == 13) {
                m18942t(bVar);
            } else if (i12 == 9) {
                m18943u(bVar);
            } else if (i12 == 14) {
                m18891B(bVar);
            }
        }
        m18915e();
        if (f15391w) {
            m18906V();
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m18905U(b bVar) throws IOException {
        ByteOrder byteOrderM18907W = m18907W(bVar);
        this.f15403h = byteOrderM18907W;
        bVar.m18953e(byteOrderM18907W);
        int unsignedShort = bVar.readUnsignedShort();
        int i10 = this.f15399d;
        if (i10 != 7 && i10 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i11 = bVar.readInt();
        if (i11 < 8) {
            throw new IOException("Invalid first Ifd offset: " + i11);
        }
        int i12 = i11 - 8;
        if (i12 > 0) {
            bVar.m18954f(i12);
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m18906V() {
        for (int i10 = 0; i10 < this.f15401f.length; i10++) {
            Log.d("ExifInterface", "The size of tag group[" + i10 + "]: " + this.f15401f[i10].size());
            for (Map.Entry<String, d> entry : this.f15401f[i10].entrySet()) {
                d value = entry.getValue();
                Log.d("ExifInterface", "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.m18974n(this.f15403h) + "'");
            }
        }
    }

    /* JADX INFO: renamed from: W */
    public final ByteOrder m18907W(b bVar) throws IOException {
        short s8 = bVar.readShort();
        if (s8 == 18761) {
            if (f15391w) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s8 == 19789) {
            if (f15391w) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s8));
    }

    /* JADX INFO: renamed from: X */
    public final void m18908X(byte[] bArr, int i10) throws IOException {
        g gVar = new g(bArr);
        m18905U(gVar);
        m18909Y(gVar, i10);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0287  */
    /* JADX WARN: Code duplicated, block: B:102:0x029e  */
    /* JADX WARN: Code duplicated, block: B:105:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:107:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:110:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:112:0x0307  */
    /* JADX WARN: Code duplicated, block: B:121:0x0333  */
    /* JADX WARN: Code duplicated, block: B:148:0x0336 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0133  */
    /* JADX WARN: Code duplicated, block: B:47:0x0138  */
    /* JADX WARN: Code duplicated, block: B:49:0x013e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0144  */
    /* JADX WARN: Code duplicated, block: B:54:0x015d  */
    /* JADX WARN: Code duplicated, block: B:56:0x016b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0170  */
    /* JADX WARN: Code duplicated, block: B:60:0x0173  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:74:0x01fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:77:0x0202  */
    /* JADX WARN: Code duplicated, block: B:82:0x020f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0214  */
    /* JADX WARN: Code duplicated, block: B:84:0x0219  */
    /* JADX WARN: Code duplicated, block: B:86:0x0220  */
    /* JADX WARN: Code duplicated, block: B:89:0x023a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0285 A[DONT_INVERT] */
    /* JADX WARN: Instruction removed from duplicated block: B:100:0x0287, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:102:0x029e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x0144, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x01d5, please report this as an issue */
    /* JADX INFO: renamed from: Y */
    public final void m18909Y(g gVar, int i10) throws IOException {
        int i11;
        e eVar;
        long j10;
        boolean z10;
        boolean z11;
        e eVar2;
        Integer num;
        e eVar3;
        long j11;
        int unsignedShort;
        long jM18952d;
        String str;
        int i12;
        this.f15402g.add(Integer.valueOf(gVar.m18950b()));
        short s8 = gVar.readShort();
        if (f15391w) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s8));
        }
        if (s8 <= 0) {
            return;
        }
        short s10 = 0;
        while (s10 < s8) {
            int unsignedShort2 = gVar.readUnsignedShort();
            int unsignedShort3 = gVar.readUnsignedShort();
            int i13 = gVar.readInt();
            long jM18950b = ((long) gVar.m18950b()) + 4;
            e eVar4 = f15381m0[i10].get(Integer.valueOf(unsignedShort2));
            boolean z12 = f15391w;
            if (z12) {
                i11 = 4;
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i10), Integer.valueOf(unsignedShort2), eVar4 != null ? eVar4.f15433b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i13)));
            } else {
                i11 = 4;
            }
            if (eVar4 != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = f15367Y;
                    if (unsignedShort3 < iArr.length) {
                        if (eVar4.m18977a(unsignedShort3)) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = eVar4.f15434c;
                            }
                            eVar = eVar4;
                            j10 = ((long) i13) * ((long) iArr[unsignedShort3]);
                            if (j10 < 0 || j10 > 2147483647L) {
                                if (z12) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i13);
                                }
                                z10 = false;
                            } else {
                                z10 = true;
                            }
                        } else if (z12) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + f15366X[unsignedShort3] + ") is unexpected for tag: " + eVar4.f15433b);
                        }
                    }
                    if (z10) {
                        if (j10 > 4) {
                            i12 = gVar.readInt();
                            if (z12) {
                                Log.d("ExifInterface", "seek to data offset: " + i12);
                            }
                            if (this.f15399d == 7) {
                                z11 = z12;
                                eVar2 = eVar;
                                if ("MakerNote".equals(eVar2.f15433b)) {
                                    this.f15412q = i12;
                                } else if (i10 != 6 && "ThumbnailImage".equals(eVar2.f15433b)) {
                                    this.f15413r = i12;
                                    this.f15414s = i13;
                                    d dVarM18970j = d.m18970j(6, this.f15403h);
                                    d dVarM18966f = d.m18966f(this.f15413r, this.f15403h);
                                    d dVarM18966f2 = d.m18966f(this.f15414s, this.f15403h);
                                    this.f15401f[i11].put("Compression", dVarM18970j);
                                    this.f15401f[i11].put("JPEGInterchangeFormat", dVarM18966f);
                                    this.f15401f[i11].put("JPEGInterchangeFormatLength", dVarM18966f2);
                                }
                            } else {
                                z11 = z12;
                                eVar2 = eVar;
                            }
                            gVar.m18980g(i12);
                        } else {
                            z11 = z12;
                            jM18950b = jM18950b;
                            eVar2 = eVar;
                        }
                        num = f15384p0.get(Integer.valueOf(unsignedShort2));
                        if (z11) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j10);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == i11) {
                                    jM18952d = gVar.m18952d();
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = gVar.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = gVar.readInt();
                                } else {
                                    jM18952d = -1;
                                }
                                if (z11) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM18952d), eVar2.f15433b));
                                }
                                if (jM18952d > 0 || (gVar.m18949a() != -1 && jM18952d >= gVar.m18949a())) {
                                    if (z11) {
                                        str = "Skip jump into the IFD since its offset is invalid: " + jM18952d;
                                        if (gVar.m18949a() != -1) {
                                            str = str + " (total length: " + gVar.m18949a() + ")";
                                        }
                                        Log.d("ExifInterface", str);
                                    }
                                } else if (!this.f15402g.contains(Integer.valueOf((int) jM18952d))) {
                                    gVar.m18980g(jM18952d);
                                    m18909Y(gVar, num.intValue());
                                } else if (z11) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jM18952d + ")");
                                }
                                gVar.m18980g(jM18950b);
                            } else {
                                unsignedShort = gVar.readUnsignedShort();
                            }
                            jM18952d = unsignedShort;
                            if (z11) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM18952d), eVar2.f15433b));
                            }
                            if (jM18952d > 0) {
                                if (z11) {
                                    str = "Skip jump into the IFD since its offset is invalid: " + jM18952d;
                                    if (gVar.m18949a() != -1) {
                                        str = str + " (total length: " + gVar.m18949a() + ")";
                                    }
                                    Log.d("ExifInterface", str);
                                }
                            } else if (z11) {
                                str = "Skip jump into the IFD since its offset is invalid: " + jM18952d;
                                if (gVar.m18949a() != -1) {
                                    str = str + " (total length: " + gVar.m18949a() + ")";
                                }
                                Log.d("ExifInterface", str);
                            }
                            gVar.m18980g(jM18950b);
                        } else {
                            int iM18950b = gVar.m18950b() + this.f15411p;
                            byte[] bArr = new byte[(int) j10];
                            gVar.readFully(bArr);
                            long j12 = iM18950b;
                            eVar3 = eVar2;
                            j11 = jM18950b;
                            d dVar = new d(unsignedShort3, i13, j12, bArr);
                            this.f15401f[i10].put(eVar3.f15433b, dVar);
                            if ("DNGVersion".equals(eVar3.f15433b)) {
                                this.f15399d = 3;
                            }
                            if (((!"Make".equals(eVar3.f15433b) || "Model".equals(eVar3.f15433b)) && dVar.m18974n(this.f15403h).contains("PENTAX")) || ("Compression".equals(eVar3.f15433b) && dVar.m18973m(this.f15403h) == 65535)) {
                                this.f15399d = 8;
                            }
                            if (gVar.m18950b() != j11) {
                                gVar.m18980g(j11);
                            }
                        }
                    } else {
                        gVar.m18980g(jM18950b);
                    }
                    s10 = (short) (s10 + 1);
                    s8 = s8;
                }
                eVar = eVar4;
                if (z12) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                j10 = 0;
                z10 = false;
                if (z10) {
                    gVar.m18980g(jM18950b);
                } else {
                    if (j10 > 4) {
                        i12 = gVar.readInt();
                        if (z12) {
                            Log.d("ExifInterface", "seek to data offset: " + i12);
                        }
                        if (this.f15399d == 7) {
                            z11 = z12;
                            eVar2 = eVar;
                            if ("MakerNote".equals(eVar2.f15433b)) {
                                this.f15412q = i12;
                            } else if (i10 != 6) {
                            }
                        } else {
                            z11 = z12;
                            eVar2 = eVar;
                        }
                        gVar.m18980g(i12);
                    } else {
                        z11 = z12;
                        jM18950b = jM18950b;
                        eVar2 = eVar;
                    }
                    num = f15384p0.get(Integer.valueOf(unsignedShort2));
                    if (z11) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j10);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == i11) {
                                jM18952d = gVar.m18952d();
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = gVar.readInt();
                            } else {
                                unsignedShort = gVar.readShort();
                            }
                            if (z11) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM18952d), eVar2.f15433b));
                            }
                            if (jM18952d > 0) {
                                if (z11) {
                                    str = "Skip jump into the IFD since its offset is invalid: " + jM18952d;
                                    if (gVar.m18949a() != -1) {
                                        str = str + " (total length: " + gVar.m18949a() + ")";
                                    }
                                    Log.d("ExifInterface", str);
                                }
                            } else if (z11) {
                                str = "Skip jump into the IFD since its offset is invalid: " + jM18952d;
                                if (gVar.m18949a() != -1) {
                                    str = str + " (total length: " + gVar.m18949a() + ")";
                                }
                                Log.d("ExifInterface", str);
                            }
                            gVar.m18980g(jM18950b);
                        } else {
                            unsignedShort = gVar.readUnsignedShort();
                        }
                        jM18952d = unsignedShort;
                        if (z11) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM18952d), eVar2.f15433b));
                        }
                        if (jM18952d > 0) {
                            if (z11) {
                                str = "Skip jump into the IFD since its offset is invalid: " + jM18952d;
                                if (gVar.m18949a() != -1) {
                                    str = str + " (total length: " + gVar.m18949a() + ")";
                                }
                                Log.d("ExifInterface", str);
                            }
                        } else if (z11) {
                            str = "Skip jump into the IFD since its offset is invalid: " + jM18952d;
                            if (gVar.m18949a() != -1) {
                                str = str + " (total length: " + gVar.m18949a() + ")";
                            }
                            Log.d("ExifInterface", str);
                        }
                        gVar.m18980g(jM18950b);
                    } else {
                        int iM18950b2 = gVar.m18950b() + this.f15411p;
                        byte[] bArr2 = new byte[(int) j10];
                        gVar.readFully(bArr2);
                        long j13 = iM18950b2;
                        eVar3 = eVar2;
                        j11 = jM18950b;
                        d dVar2 = new d(unsignedShort3, i13, j13, bArr2);
                        this.f15401f[i10].put(eVar3.f15433b, dVar2);
                        if ("DNGVersion".equals(eVar3.f15433b)) {
                            this.f15399d = 3;
                        }
                        if (!"Make".equals(eVar3.f15433b)) {
                        }
                        this.f15399d = 8;
                        if (gVar.m18950b() != j11) {
                            gVar.m18980g(j11);
                        }
                    }
                }
                s10 = (short) (s10 + 1);
                s8 = s8;
            } else if (z12) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            eVar = eVar4;
            j10 = 0;
            z10 = false;
            if (z10) {
                gVar.m18980g(jM18950b);
            } else {
                if (j10 > 4) {
                    i12 = gVar.readInt();
                    if (z12) {
                        Log.d("ExifInterface", "seek to data offset: " + i12);
                    }
                    if (this.f15399d == 7) {
                        z11 = z12;
                        eVar2 = eVar;
                        if ("MakerNote".equals(eVar2.f15433b)) {
                            this.f15412q = i12;
                        } else if (i10 != 6) {
                        }
                    } else {
                        z11 = z12;
                        eVar2 = eVar;
                    }
                    gVar.m18980g(i12);
                } else {
                    z11 = z12;
                    jM18950b = jM18950b;
                    eVar2 = eVar;
                }
                num = f15384p0.get(Integer.valueOf(unsignedShort2));
                if (z11) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j10);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == i11) {
                            jM18952d = gVar.m18952d();
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = gVar.readInt();
                        } else {
                            unsignedShort = gVar.readShort();
                        }
                        if (z11) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM18952d), eVar2.f15433b));
                        }
                        if (jM18952d > 0) {
                            if (z11) {
                                str = "Skip jump into the IFD since its offset is invalid: " + jM18952d;
                                if (gVar.m18949a() != -1) {
                                    str = str + " (total length: " + gVar.m18949a() + ")";
                                }
                                Log.d("ExifInterface", str);
                            }
                        } else if (z11) {
                            str = "Skip jump into the IFD since its offset is invalid: " + jM18952d;
                            if (gVar.m18949a() != -1) {
                                str = str + " (total length: " + gVar.m18949a() + ")";
                            }
                            Log.d("ExifInterface", str);
                        }
                        gVar.m18980g(jM18950b);
                    } else {
                        unsignedShort = gVar.readUnsignedShort();
                    }
                    jM18952d = unsignedShort;
                    if (z11) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM18952d), eVar2.f15433b));
                    }
                    if (jM18952d > 0) {
                        if (z11) {
                            str = "Skip jump into the IFD since its offset is invalid: " + jM18952d;
                            if (gVar.m18949a() != -1) {
                                str = str + " (total length: " + gVar.m18949a() + ")";
                            }
                            Log.d("ExifInterface", str);
                        }
                    } else if (z11) {
                        str = "Skip jump into the IFD since its offset is invalid: " + jM18952d;
                        if (gVar.m18949a() != -1) {
                            str = str + " (total length: " + gVar.m18949a() + ")";
                        }
                        Log.d("ExifInterface", str);
                    }
                    gVar.m18980g(jM18950b);
                } else {
                    int iM18950b3 = gVar.m18950b() + this.f15411p;
                    byte[] bArr3 = new byte[(int) j10];
                    gVar.readFully(bArr3);
                    long j14 = iM18950b3;
                    eVar3 = eVar2;
                    j11 = jM18950b;
                    d dVar3 = new d(unsignedShort3, i13, j14, bArr3);
                    this.f15401f[i10].put(eVar3.f15433b, dVar3);
                    if ("DNGVersion".equals(eVar3.f15433b)) {
                        this.f15399d = 3;
                    }
                    if (!"Make".equals(eVar3.f15433b)) {
                    }
                    this.f15399d = 8;
                    if (gVar.m18950b() != j11) {
                        gVar.m18980g(j11);
                    }
                }
            }
            s10 = (short) (s10 + 1);
            s8 = s8;
        }
        int i14 = gVar.readInt();
        boolean z13 = f15391w;
        if (z13) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i14)));
        }
        long j15 = i14;
        if (j15 <= 0) {
            if (z13) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i14);
                return;
            }
            return;
        }
        if (this.f15402g.contains(Integer.valueOf(i14))) {
            if (z13) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i14);
                return;
            }
            return;
        }
        gVar.m18980g(j15);
        if (this.f15401f[4].isEmpty()) {
            m18909Y(gVar, 4);
        } else if (this.f15401f[5].isEmpty()) {
            m18909Y(gVar, 5);
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m18910Z(String str) {
        for (int i10 = 0; i10 < f15379k0.length; i10++) {
            this.f15401f[i10].remove(str);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m18911a0(int i10, String str, String str2) {
        if (this.f15401f[i10].isEmpty() || this.f15401f[i10].get(str) == null) {
            return;
        }
        HashMap<String, d> map = this.f15401f[i10];
        map.put(str2, map.get(str));
        this.f15401f[i10].remove(str);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m18912b0(g gVar, int i10) throws Throwable {
        d dVar = this.f15401f[i10].get("ImageLength");
        d dVar2 = this.f15401f[i10].get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            d dVar3 = this.f15401f[i10].get("JPEGInterchangeFormat");
            d dVar4 = this.f15401f[i10].get("JPEGInterchangeFormatLength");
            if (dVar3 == null || dVar4 == null) {
                return;
            }
            int iM18973m = dVar3.m18973m(this.f15403h);
            int iM18973m2 = dVar3.m18973m(this.f15403h);
            gVar.m18980g(iM18973m);
            byte[] bArr = new byte[iM18973m2];
            gVar.readFully(bArr);
            m18934p(new b(bArr), iM18973m, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x00f1 A[Catch: all -> 0x00fa, Exception -> 0x00fd, TryCatch #17 {Exception -> 0x00fd, all -> 0x00fa, blocks: (B:68:0x00ed, B:70:0x00f1, B:77:0x010e, B:76:0x00ff), top: B:125:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:76:0x00ff A[Catch: all -> 0x00fa, Exception -> 0x00fd, TryCatch #17 {Exception -> 0x00fd, all -> 0x00fa, blocks: (B:68:0x00ed, B:70:0x00f1, B:77:0x010e, B:76:0x00ff), top: B:125:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0152  */
    /* JADX INFO: renamed from: c0 */
    public void m18913c0() throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream2;
        Exception exc;
        FileOutputStream fileOutputStream3;
        InputStream fileInputStream2;
        Exception e10;
        FileOutputStream fileOutputStream4;
        if (!m18882Q(this.f15399d)) {
            throw new IOException("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
        }
        if (this.f15397b == null && this.f15396a == null) {
            throw new IOException("ExifInterface does not support saving attributes for the current input.");
        }
        if (this.f15404i && this.f15405j && !this.f15406k) {
            throw new IOException("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
        }
        this.f15415t = true;
        this.f15409n = m18948z();
        InputStream inputStream = null;
        try {
            File fileCreateTempFile = File.createTempFile("temp", "tmp");
            if (this.f15396a != null) {
                fileInputStream = new FileInputStream(this.f15396a);
            } else {
                Os.lseek(this.f15397b, 0L, OsConstants.SEEK_SET);
                fileInputStream = new FileInputStream(this.f15397b);
            }
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    C3556b.m18984d(fileInputStream, fileOutputStream);
                    C3556b.m18982b(fileInputStream);
                    C3556b.m18982b(fileOutputStream);
                    try {
                        try {
                            try {
                                FileInputStream fileInputStream3 = new FileInputStream(fileCreateTempFile);
                                try {
                                    if (this.f15396a != null) {
                                        fileOutputStream3 = new FileOutputStream(this.f15396a);
                                    } else {
                                        Os.lseek(this.f15397b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream3 = new FileOutputStream(this.f15397b);
                                    }
                                    try {
                                        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream3);
                                        try {
                                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream3);
                                            try {
                                                int i10 = this.f15399d;
                                                if (i10 == 4) {
                                                    m18914d0(bufferedInputStream, bufferedOutputStream);
                                                } else if (i10 == 13) {
                                                    m18916e0(bufferedInputStream, bufferedOutputStream);
                                                } else if (i10 == 14) {
                                                    m18918f0(bufferedInputStream, bufferedOutputStream);
                                                }
                                                C3556b.m18982b(bufferedInputStream);
                                                C3556b.m18982b(bufferedOutputStream);
                                                fileCreateTempFile.delete();
                                                this.f15409n = null;
                                            } catch (Exception e11) {
                                                exc = e11;
                                                inputStream = fileInputStream3;
                                                try {
                                                    fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                                    try {
                                                        if (this.f15396a != null) {
                                                            fileOutputStream4 = new FileOutputStream(this.f15396a);
                                                        } else {
                                                            Os.lseek(this.f15397b, 0L, OsConstants.SEEK_SET);
                                                            fileOutputStream4 = new FileOutputStream(this.f15397b);
                                                        }
                                                        fileOutputStream3 = fileOutputStream4;
                                                        C3556b.m18984d(fileInputStream2, fileOutputStream3);
                                                        C3556b.m18982b(fileInputStream2);
                                                        C3556b.m18982b(fileOutputStream3);
                                                        throw new IOException("Failed to save new file", exc);
                                                    } catch (Exception e12) {
                                                        e10 = e12;
                                                        try {
                                                            throw new IOException("Failed to save new file. Original file is stored in " + fileCreateTempFile.getAbsolutePath(), e10);
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            inputStream = fileInputStream2;
                                                            C3556b.m18982b(inputStream);
                                                            C3556b.m18982b(fileOutputStream3);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        inputStream = fileInputStream2;
                                                        C3556b.m18982b(inputStream);
                                                        C3556b.m18982b(fileOutputStream3);
                                                        throw th;
                                                    }
                                                } catch (Exception e13) {
                                                    fileInputStream2 = inputStream;
                                                    e10 = e13;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    C3556b.m18982b(inputStream);
                                                    C3556b.m18982b(fileOutputStream3);
                                                    throw th;
                                                }
                                            }
                                        } catch (Exception e14) {
                                            inputStream = fileInputStream3;
                                            exc = e14;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            inputStream = bufferedInputStream;
                                            C3556b.m18982b(inputStream);
                                            C3556b.m18982b(0);
                                            if (0 == 0) {
                                                fileCreateTempFile.delete();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e15) {
                                        inputStream = fileInputStream3;
                                        exc = e15;
                                    }
                                } catch (Exception e16) {
                                    e = e16;
                                    fileOutputStream2 = null;
                                    inputStream = fileInputStream3;
                                    exc = e;
                                    fileOutputStream3 = fileOutputStream2;
                                    fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                    if (this.f15396a != null) {
                                        fileOutputStream4 = new FileOutputStream(this.f15396a);
                                    } else {
                                        Os.lseek(this.f15397b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream4 = new FileOutputStream(this.f15397b);
                                    }
                                    fileOutputStream3 = fileOutputStream4;
                                    C3556b.m18984d(fileInputStream2, fileOutputStream3);
                                    C3556b.m18982b(fileInputStream2);
                                    C3556b.m18982b(fileOutputStream3);
                                    throw new IOException("Failed to save new file", exc);
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                C3556b.m18982b(inputStream);
                                C3556b.m18982b(0);
                                if (0 == 0) {
                                    fileCreateTempFile.delete();
                                }
                                throw th;
                            }
                        } catch (Exception e17) {
                            e = e17;
                            fileOutputStream2 = null;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } catch (Exception e18) {
                    e = e18;
                    inputStream = fileInputStream;
                    try {
                        throw new IOException("Failed to copy original file to temp file", e);
                    } catch (Throwable th8) {
                        th = th8;
                        C3556b.m18982b(inputStream);
                        C3556b.m18982b(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    inputStream = fileInputStream;
                    C3556b.m18982b(inputStream);
                    C3556b.m18982b(fileOutputStream);
                    throw th;
                }
            } catch (Exception e19) {
                e = e19;
                fileOutputStream = null;
            } catch (Throwable th10) {
                th = th10;
                fileOutputStream = null;
            }
        } catch (Exception e20) {
            e = e20;
            fileOutputStream = null;
        } catch (Throwable th11) {
            th = th11;
            fileOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m18914d0(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr;
        if (f15391w) {
            Log.d("ExifInterface", "saveJpegAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        b bVar = new b(inputStream);
        c cVar = new c(outputStream, ByteOrder.BIG_ENDIAN);
        if (bVar.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        cVar.m18956b(-1);
        if (bVar.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        cVar.m18956b(-40);
        cVar.m18956b(-1);
        cVar.m18956b(-31);
        this.f15411p = m18937q0(cVar);
        if (this.f15416u != null) {
            cVar.write(-1);
            cVar.m18956b(-31);
            byte[] bArr2 = f15387s0;
            cVar.m18960f(bArr2.length + 2 + this.f15416u.f15431d.length);
            cVar.write(bArr2);
            cVar.write(this.f15416u.f15431d);
            this.f15417v = true;
        }
        byte[] bArr3 = new byte[Barcode.FORMAT_AZTEC];
        while (bVar.readByte() == -1) {
            byte b10 = bVar.readByte();
            if (b10 == -39 || b10 == -38) {
                cVar.m18956b(-1);
                cVar.m18956b(b10);
                C3556b.m18984d(bVar, cVar);
                return;
            }
            if (b10 != -31) {
                cVar.m18956b(-1);
                cVar.m18956b(b10);
                int unsignedShort = bVar.readUnsignedShort();
                cVar.m18960f(unsignedShort);
                int i10 = unsignedShort - 2;
                if (i10 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i10 > 0) {
                    int i11 = bVar.read(bArr3, 0, Math.min(i10, Barcode.FORMAT_AZTEC));
                    if (i11 < 0) {
                        break;
                    }
                    cVar.write(bArr3, 0, i11);
                    i10 -= i11;
                }
            } else {
                int unsignedShort2 = bVar.readUnsignedShort();
                int length = unsignedShort2 - 2;
                if (length < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr4 = f15387s0;
                if (length >= bArr4.length) {
                    bArr = new byte[bArr4.length];
                } else {
                    byte[] bArr5 = f15386r0;
                    bArr = length >= bArr5.length ? new byte[bArr5.length] : null;
                }
                if (bArr != null) {
                    bVar.readFully(bArr);
                    if (C3556b.m18986f(bArr, f15386r0) || C3556b.m18986f(bArr, bArr4)) {
                        bVar.m18954f(length - bArr.length);
                    }
                }
                cVar.m18956b(-1);
                cVar.m18956b(b10);
                cVar.m18960f(unsignedShort2);
                if (bArr != null) {
                    length -= bArr.length;
                    cVar.write(bArr);
                }
                while (length > 0) {
                    int i12 = bVar.read(bArr3, 0, Math.min(length, Barcode.FORMAT_AZTEC));
                    if (i12 < 0) {
                        break;
                    }
                    cVar.write(bArr3, 0, i12);
                    length -= i12;
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    /* JADX INFO: renamed from: e */
    public final void m18915e() {
        String strM18926k = m18926k("DateTimeOriginal");
        if (strM18926k != null && m18926k("DateTime") == null) {
            this.f15401f[0].put("DateTime", d.m18965e(strM18926k));
        }
        if (m18926k("ImageWidth") == null) {
            this.f15401f[0].put("ImageWidth", d.m18966f(0L, this.f15403h));
        }
        if (m18926k("ImageLength") == null) {
            this.f15401f[0].put("ImageLength", d.m18966f(0L, this.f15403h));
        }
        if (m18926k("Orientation") == null) {
            this.f15401f[0].put("Orientation", d.m18966f(0L, this.f15403h));
        }
        if (m18926k("LightSource") == null) {
            this.f15401f[1].put("LightSource", d.m18966f(0L, this.f15403h));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0046 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:19:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x007f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x0090  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x005a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x008b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0044 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0078 -> B:10:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0044
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: e0 */
    public final void m18916e0(java.io.InputStream r9, java.io.OutputStream r10) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p066d4.C3555a.m18916e0(java.io.InputStream, java.io.OutputStream):void");
    }

    /* JADX INFO: renamed from: f */
    public final String m18917f(double d10) {
        long j10 = (long) d10;
        double d11 = d10 - j10;
        long j11 = (long) (d11 * 60.0d);
        return j10 + "/1," + j11 + "/1," + Math.round((d11 - (j11 / 60.0d)) * 3600.0d * 1.0E7d) + "/10000000";
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0213 A[Catch: all -> 0x007e, Exception -> 0x0082, TryCatch #5 {Exception -> 0x0082, all -> 0x007e, blocks: (B:7:0x004f, B:9:0x005b, B:11:0x006f, B:12:0x0071, B:80:0x01f7, B:82:0x0213, B:83:0x021c, B:19:0x0086, B:21:0x0095, B:23:0x009d, B:25:0x00a1, B:28:0x00b1, B:30:0x00bc, B:31:0x00c1, B:32:0x00c3, B:36:0x00d1, B:37:0x00d6, B:38:0x00da, B:39:0x00e6, B:41:0x00ee, B:45:0x00fc, B:47:0x0104, B:50:0x010b, B:52:0x011a, B:54:0x012a, B:69:0x0186, B:71:0x0192, B:72:0x0199, B:74:0x01d3, B:79:0x01f0, B:76:0x01e1, B:78:0x01e9, B:55:0x013e, B:56:0x0145, B:57:0x0146, B:59:0x0150, B:61:0x0156, B:65:0x016f, B:66:0x0177, B:67:0x017e), top: B:97:0x004f }] */
    /* JADX INFO: renamed from: f0 */
    public final void m18918f0(InputStream inputStream, OutputStream outputStream) throws Throwable {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int iM18937q0;
        boolean z10;
        if (f15391w) {
            Log.d("ExifInterface", "saveWebpAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        b bVar = new b(inputStream, byteOrder);
        c cVar = new c(outputStream, byteOrder);
        byte[] bArr = f15355M;
        C3556b.m18985e(bVar, cVar, bArr.length);
        int i15 = bVar.readInt();
        byte[] bArr2 = f15356N;
        bVar.m18954f(bArr2.length);
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    c cVar2 = new c(byteArrayOutputStream2, byteOrder);
                    int i16 = this.f15411p;
                    if (i16 == 0) {
                        byte[] bArr3 = new byte[4];
                        bVar.readFully(bArr3);
                        byte[] bArr4 = f15359Q;
                        boolean z11 = true;
                        if (Arrays.equals(bArr3, bArr4)) {
                            int i17 = bVar.readInt();
                            byte[] bArr5 = new byte[i17 % 2 == 1 ? i17 + 1 : i17];
                            bVar.readFully(bArr5);
                            byte b10 = (byte) (bArr5[0] | 8);
                            bArr5[0] = b10;
                            boolean z12 = ((b10 >> 1) & 1) == 1;
                            cVar2.write(bArr4);
                            cVar2.m18957c(i17);
                            cVar2.write(bArr5);
                            if (z12) {
                                m18920h(bVar, cVar2, f15362T, null);
                                while (true) {
                                    byte[] bArr6 = new byte[4];
                                    try {
                                        bVar.readFully(bArr6);
                                        z10 = !Arrays.equals(bArr6, f15363U);
                                    } catch (EOFException unused) {
                                        z10 = true;
                                    }
                                    if (z10) {
                                        break;
                                    } else {
                                        m18922i(bVar, cVar2, bArr6);
                                    }
                                }
                                iM18937q0 = m18937q0(cVar2);
                            } else {
                                m18920h(bVar, cVar2, f15361S, f15360R);
                                iM18937q0 = m18937q0(cVar2);
                            }
                        } else {
                            byte[] bArr7 = f15361S;
                            if (Arrays.equals(bArr3, bArr7) || Arrays.equals(bArr3, f15360R)) {
                                int i18 = bVar.readInt();
                                int i19 = i18 % 2 == 1 ? i18 + 1 : i18;
                                byte[] bArr8 = new byte[3];
                                if (Arrays.equals(bArr3, bArr7)) {
                                    bVar.readFully(bArr8);
                                    byte[] bArr9 = new byte[3];
                                    bVar.readFully(bArr9);
                                    if (!Arrays.equals(f15358P, bArr9)) {
                                        throw new IOException("Error checking VP8 signature");
                                    }
                                    i13 = bVar.readInt();
                                    i10 = -1;
                                    i12 = (i13 >> 16) & 16383;
                                    i11 = i19 - 10;
                                    i14 = i13 & 16383;
                                    z11 = false;
                                } else {
                                    i10 = -1;
                                    if (!Arrays.equals(bArr3, f15360R)) {
                                        i11 = i19;
                                        i12 = 0;
                                        i13 = 0;
                                        z11 = false;
                                        i14 = 0;
                                    } else {
                                        if (bVar.readByte() != 47) {
                                            throw new IOException("Error checking VP8L signature");
                                        }
                                        i13 = bVar.readInt();
                                        int i20 = (i13 & 16383) + 1;
                                        int i21 = ((i13 & 268419072) >>> 14) + 1;
                                        if ((i13 & 268435456) == 0) {
                                            z11 = false;
                                        }
                                        i11 = i19 - 5;
                                        i14 = i20;
                                        i12 = i21;
                                    }
                                }
                                cVar2.write(bArr4);
                                cVar2.m18957c(10);
                                byte[] bArr10 = new byte[10];
                                if (z11) {
                                    bArr10[0] = (byte) (bArr10[0] | 16);
                                }
                                bArr10[0] = (byte) (bArr10[0] | 8);
                                int i22 = i14 - 1;
                                int i23 = i12 - 1;
                                bArr10[4] = (byte) i22;
                                bArr10[5] = (byte) (i22 >> 8);
                                bArr10[6] = (byte) (i22 >> 16);
                                bArr10[7] = (byte) i23;
                                bArr10[8] = (byte) (i23 >> 8);
                                bArr10[9] = (byte) (i23 >> 16);
                                cVar2.write(bArr10);
                                cVar2.write(bArr3);
                                cVar2.m18957c(i18);
                                if (Arrays.equals(bArr3, bArr7)) {
                                    cVar2.write(bArr8);
                                    cVar2.write(f15358P);
                                    cVar2.m18957c(i13);
                                } else if (Arrays.equals(bArr3, f15360R)) {
                                    cVar2.write(47);
                                    cVar2.m18957c(i13);
                                }
                                C3556b.m18985e(bVar, cVar2, i11);
                                iM18937q0 = m18937q0(cVar2);
                            } else {
                                iM18937q0 = -1;
                                i10 = -1;
                            }
                        }
                        C3556b.m18985e(bVar, cVar2, (i15 + 8) - bVar.m18950b());
                        int size = byteArrayOutputStream2.size();
                        byte[] bArr11 = f15356N;
                        cVar.m18957c(size + bArr11.length);
                        cVar.write(bArr11);
                        if (iM18937q0 != i10) {
                            this.f15411p = cVar.f15426a.size() + iM18937q0;
                        }
                        byteArrayOutputStream2.writeTo(cVar);
                        C3556b.m18984d(bVar, cVar);
                        C3556b.m18982b(byteArrayOutputStream2);
                    }
                    C3556b.m18985e(bVar, cVar2, (i16 - ((bArr.length + 4) + bArr2.length)) - 8);
                    bVar.m18954f(4);
                    int i24 = bVar.readInt();
                    if (i24 % 2 != 0) {
                        i24++;
                    }
                    bVar.m18954f(i24);
                    iM18937q0 = m18937q0(cVar2);
                    i10 = -1;
                    C3556b.m18985e(bVar, cVar2, (i15 + 8) - bVar.m18950b());
                    int size2 = byteArrayOutputStream2.size();
                    byte[] bArr12 = f15356N;
                    cVar.m18957c(size2 + bArr12.length);
                    cVar.write(bArr12);
                    if (iM18937q0 != i10) {
                        this.f15411p = cVar.f15426a.size() + iM18937q0;
                    }
                    byteArrayOutputStream2.writeTo(cVar);
                    C3556b.m18984d(bVar, cVar);
                    C3556b.m18982b(byteArrayOutputStream2);
                } catch (Exception e10) {
                    e = e10;
                    throw new IOException("Failed to save WebP file", e);
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    C3556b.m18982b(byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX INFO: renamed from: g0 */
    public void m18919g0(double d10) {
        String str = d10 >= 0.0d ? "0" : "1";
        m18921h0("GPSAltitude", f.m18978b(Math.abs(d10)).toString());
        m18921h0("GPSAltitudeRef", str);
    }

    /* JADX INFO: renamed from: h */
    public final void m18920h(b bVar, c cVar, byte[] bArr, byte[] bArr2) throws IOException {
        while (true) {
            byte[] bArr3 = new byte[4];
            bVar.readFully(bArr3);
            m18922i(bVar, cVar, bArr3);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: h0 */
    public void m18921h0(String str, String str2) {
        e eVar;
        int i10;
        String str3;
        int i11;
        int i12;
        String str4 = str;
        String strReplaceAll = str2;
        if (str4 == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str4)) {
            if (f15391w) {
                Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str4 = "PhotographicSensitivity";
        }
        int i13 = 2;
        String str5 = "/";
        int i14 = 1;
        if (strReplaceAll != null) {
            if (f15383o0.contains(str4) && !strReplaceAll.contains("/")) {
                try {
                    strReplaceAll = f.m18978b(Double.parseDouble(strReplaceAll)).toString();
                } catch (NumberFormatException unused) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
            } else if (str4.equals("GPSTimeStamp")) {
                Matcher matcher = f15389u0.matcher(strReplaceAll);
                if (!matcher.find()) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else if ("DateTime".equals(str4) || "DateTimeOriginal".equals(str4) || "DateTimeDigitized".equals(str4)) {
                boolean zFind = f15390v0.matcher(strReplaceAll).find();
                boolean zFind2 = f15392w0.matcher(strReplaceAll).find();
                if (strReplaceAll.length() != 19 || (!zFind && !zFind2)) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
                if (zFind2) {
                    strReplaceAll = strReplaceAll.replaceAll("-", ":");
                }
            }
        }
        int i15 = 0;
        if ("Xmp".equals(str4)) {
            boolean z10 = this.f15401f[0].containsKey("Xmp") || this.f15401f[5].containsKey("Xmp");
            int iM18878C = m18878C(this.f15399d);
            if ((iM18878C == 2 && (this.f15416u != null || !z10)) || (iM18878C == 3 && !z10)) {
                this.f15416u = strReplaceAll != null ? d.m18961a(strReplaceAll) : null;
                return;
            }
        }
        int i16 = 0;
        while (i16 < f15379k0.length) {
            if ((i16 != 4 || this.f15404i) && (eVar = f15382n0[i16].get(str4)) != null) {
                if (strReplaceAll != null) {
                    Pair<Integer, Integer> pairM18879D = m18879D(strReplaceAll);
                    if (eVar.f15434c == ((Integer) pairM18879D.first).intValue() || eVar.f15434c == ((Integer) pairM18879D.second).intValue()) {
                        i10 = eVar.f15434c;
                    } else {
                        int i17 = eVar.f15435d;
                        if (i17 == -1 || !(i17 == ((Integer) pairM18879D.first).intValue() || eVar.f15435d == ((Integer) pairM18879D.second).intValue())) {
                            int i18 = eVar.f15434c;
                            if (i18 == i14 || i18 == 7 || i18 == i13) {
                                i10 = i18;
                            } else if (f15391w) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("Given tag (");
                                sb2.append(str4);
                                sb2.append(") value didn't match with one of expected formats: ");
                                String[] strArr = f15366X;
                                sb2.append(strArr[eVar.f15434c]);
                                int i19 = eVar.f15435d;
                                String str6 = BuildConfig.FLAVOR;
                                sb2.append(i19 == -1 ? BuildConfig.FLAVOR : ", " + strArr[eVar.f15435d]);
                                sb2.append(" (guess: ");
                                sb2.append(strArr[((Integer) pairM18879D.first).intValue()]);
                                if (((Integer) pairM18879D.second).intValue() != -1) {
                                    str6 = ", " + strArr[((Integer) pairM18879D.second).intValue()];
                                }
                                sb2.append(str6);
                                sb2.append(")");
                                Log.d("ExifInterface", sb2.toString());
                            }
                        } else {
                            i10 = eVar.f15435d;
                        }
                    }
                    switch (i10) {
                        case 1:
                            str3 = str5;
                            i11 = i14;
                            i12 = i15;
                            this.f15401f[i16].put(str4, d.m18961a(strReplaceAll));
                            break;
                        case 2:
                        case 7:
                            str3 = str5;
                            i11 = i14;
                            i12 = i15;
                            this.f15401f[i16].put(str4, d.m18965e(strReplaceAll));
                            break;
                        case 3:
                            str3 = str5;
                            i11 = i14;
                            i12 = i15;
                            String[] strArrSplit = strReplaceAll.split(",", -1);
                            int[] iArr = new int[strArrSplit.length];
                            for (int i20 = i12; i20 < strArrSplit.length; i20++) {
                                iArr[i20] = Integer.parseInt(strArrSplit[i20]);
                            }
                            this.f15401f[i16].put(str4, d.m18971k(iArr, this.f15403h));
                            break;
                        case 4:
                            str3 = str5;
                            i11 = i14;
                            i12 = i15;
                            String[] strArrSplit2 = strReplaceAll.split(",", -1);
                            long[] jArr = new long[strArrSplit2.length];
                            for (int i21 = i12; i21 < strArrSplit2.length; i21++) {
                                jArr[i21] = Long.parseLong(strArrSplit2[i21]);
                            }
                            this.f15401f[i16].put(str4, d.m18967g(jArr, this.f15403h));
                            break;
                        case 5:
                            i11 = i14;
                            i12 = i15;
                            String[] strArrSplit3 = strReplaceAll.split(",", -1);
                            f[] fVarArr = new f[strArrSplit3.length];
                            int i22 = i12;
                            while (i22 < strArrSplit3.length) {
                                String[] strArrSplit4 = strArrSplit3[i22].split(str5, -1);
                                fVarArr[i22] = new f((long) Double.parseDouble(strArrSplit4[i12]), (long) Double.parseDouble(strArrSplit4[i11]), null);
                                i22++;
                                str5 = str5;
                            }
                            str3 = str5;
                            this.f15401f[i16].put(str4, d.m18969i(fVarArr, this.f15403h));
                            break;
                        case 6:
                        case 8:
                        case 11:
                        default:
                            if (f15391w) {
                                Log.d("ExifInterface", "Data format isn't one of expected formats: " + i10);
                            }
                            break;
                        case 9:
                            i11 = i14;
                            i12 = i15;
                            String[] strArrSplit5 = strReplaceAll.split(",", -1);
                            int[] iArr2 = new int[strArrSplit5.length];
                            for (int i23 = i12; i23 < strArrSplit5.length; i23++) {
                                iArr2[i23] = Integer.parseInt(strArrSplit5[i23]);
                            }
                            this.f15401f[i16].put(str4, d.m18963c(iArr2, this.f15403h));
                            str3 = str5;
                            break;
                        case 10:
                            String[] strArrSplit6 = strReplaceAll.split(",", -1);
                            f[] fVarArr2 = new f[strArrSplit6.length];
                            int i24 = i15;
                            while (i24 < strArrSplit6.length) {
                                String[] strArrSplit7 = strArrSplit6[i24].split(str5, -1);
                                int i25 = i14;
                                int i26 = i24;
                                fVarArr2[i26] = new f((long) Double.parseDouble(strArrSplit7[i15]), (long) Double.parseDouble(strArrSplit7[i25]), null);
                                i24 = i26 + 1;
                                i14 = i25;
                                strArrSplit6 = strArrSplit6;
                                i15 = i15;
                            }
                            i11 = i14;
                            i12 = i15;
                            this.f15401f[i16].put(str4, d.m18964d(fVarArr2, this.f15403h));
                            str3 = str5;
                            break;
                        case 12:
                            String[] strArrSplit8 = strReplaceAll.split(",", -1);
                            double[] dArr = new double[strArrSplit8.length];
                            for (int i27 = i15; i27 < strArrSplit8.length; i27++) {
                                dArr[i27] = Double.parseDouble(strArrSplit8[i27]);
                            }
                            this.f15401f[i16].put(str4, d.m18962b(dArr, this.f15403h));
                            break;
                    }
                } else {
                    this.f15401f[i16].remove(str4);
                }
                str3 = str5;
                i11 = i14;
                i12 = i15;
            } else {
                str3 = str5;
                i11 = i14;
                i12 = i15;
            }
            i16++;
            i14 = i11;
            i15 = i12;
            str5 = str3;
            i13 = 2;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m18922i(b bVar, c cVar, byte[] bArr) throws IOException {
        int i10 = bVar.readInt();
        cVar.write(bArr);
        cVar.m18957c(i10);
        if (i10 % 2 == 1) {
            i10++;
        }
        C3556b.m18985e(bVar, cVar, i10);
    }

    /* JADX INFO: renamed from: i0 */
    public void m18923i0(Location location) {
        if (location == null) {
            return;
        }
        m18921h0("GPSProcessingMethod", location.getProvider());
        m18925j0(location.getLatitude(), location.getLongitude());
        m18919g0(location.getAltitude());
        m18921h0("GPSSpeedRef", "K");
        m18921h0("GPSSpeed", f.m18978b((location.getSpeed() * TimeUnit.HOURS.toSeconds(1L)) / 1000.0f).toString());
        String[] strArrSplit = f15364V.format(new Date(location.getTime())).split("\\s+", -1);
        m18921h0("GPSDateStamp", strArrSplit[0]);
        m18921h0("GPSTimeStamp", strArrSplit[1]);
    }

    /* JADX INFO: renamed from: j */
    public double m18924j(double d10) {
        double dM18928l = m18928l("GPSAltitude", -1.0d);
        int iM18929m = m18929m("GPSAltitudeRef", -1);
        if (dM18928l < 0.0d || iM18929m < 0) {
            return d10;
        }
        return dM18928l * ((double) (iM18929m != 1 ? 1 : -1));
    }

    /* JADX INFO: renamed from: j0 */
    public void m18925j0(double d10, double d11) {
        if (d10 < -90.0d || d10 > 90.0d || Double.isNaN(d10)) {
            throw new IllegalArgumentException("Latitude value " + d10 + " is not valid.");
        }
        if (d11 < -180.0d || d11 > 180.0d || Double.isNaN(d11)) {
            throw new IllegalArgumentException("Longitude value " + d11 + " is not valid.");
        }
        m18921h0("GPSLatitudeRef", d10 >= 0.0d ? "N" : "S");
        m18921h0("GPSLatitude", m18917f(Math.abs(d10)));
        m18921h0("GPSLongitudeRef", d11 >= 0.0d ? "E" : "W");
        m18921h0("GPSLongitude", m18917f(Math.abs(d11)));
    }

    /* JADX INFO: renamed from: k */
    public String m18926k(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarM18931n = m18931n(str);
        if (dVarM18931n == null) {
            return null;
        }
        if (!str.equals("GPSTimeStamp")) {
            if (!f15383o0.contains(str)) {
                return dVarM18931n.m18974n(this.f15403h);
            }
            try {
                return Double.toString(dVarM18931n.m18972l(this.f15403h));
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        int i10 = dVarM18931n.f15428a;
        if (i10 != 5 && i10 != 10) {
            Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + dVarM18931n.f15428a);
            return null;
        }
        f[] fVarArr = (f[]) dVarM18931n.m18975o(this.f15403h);
        if (fVarArr == null || fVarArr.length != 3) {
            Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(fVarArr));
            return null;
        }
        f fVar = fVarArr[0];
        Integer numValueOf = Integer.valueOf((int) (fVar.f15436a / fVar.f15437b));
        f fVar2 = fVarArr[1];
        Integer numValueOf2 = Integer.valueOf((int) (fVar2.f15436a / fVar2.f15437b));
        f fVar3 = fVarArr[2];
        return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (fVar3.f15436a / fVar3.f15437b)));
    }

    /* JADX INFO: renamed from: k0 */
    public final void m18927k0(b bVar) throws Throwable {
        HashMap<String, d> map = this.f15401f[4];
        d dVar = map.get("Compression");
        if (dVar == null) {
            this.f15410o = 6;
            m18892E(bVar, map);
            return;
        }
        int iM18973m = dVar.m18973m(this.f15403h);
        this.f15410o = iM18973m;
        if (iM18973m != 1) {
            if (iM18973m == 6) {
                m18892E(bVar, map);
                return;
            } else if (iM18973m != 7) {
                return;
            }
        }
        if (m18901P(map)) {
            m18893F(bVar, map);
        }
    }

    /* JADX INFO: renamed from: l */
    public double m18928l(String str, double d10) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarM18931n = m18931n(str);
        if (dVarM18931n != null) {
            try {
                return dVarM18931n.m18972l(this.f15403h);
            } catch (NumberFormatException unused) {
            }
        }
        return d10;
    }

    /* JADX INFO: renamed from: m */
    public int m18929m(String str, int i10) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarM18931n = m18931n(str);
        if (dVarM18931n != null) {
            try {
                return dVarM18931n.m18973m(this.f15403h);
            } catch (NumberFormatException unused) {
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: m0 */
    public final void m18930m0(int i10, int i11) throws Throwable {
        if (this.f15401f[i10].isEmpty() || this.f15401f[i11].isEmpty()) {
            if (f15391w) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        d dVar = this.f15401f[i10].get("ImageLength");
        d dVar2 = this.f15401f[i10].get("ImageWidth");
        d dVar3 = this.f15401f[i11].get("ImageLength");
        d dVar4 = this.f15401f[i11].get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            if (f15391w) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (dVar3 == null || dVar4 == null) {
            if (f15391w) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iM18973m = dVar.m18973m(this.f15403h);
        int iM18973m2 = dVar2.m18973m(this.f15403h);
        int iM18973m3 = dVar3.m18973m(this.f15403h);
        int iM18973m4 = dVar4.m18973m(this.f15403h);
        if (iM18973m >= iM18973m3 || iM18973m2 >= iM18973m4) {
            return;
        }
        HashMap<String, d>[] mapArr = this.f15401f;
        HashMap<String, d> map = mapArr[i10];
        mapArr[i10] = mapArr[i11];
        mapArr[i11] = map;
    }

    /* JADX INFO: renamed from: n */
    public final d m18931n(String str) {
        d dVar;
        d dVar2;
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (f15391w) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && m18878C(this.f15399d) == 2 && (dVar2 = this.f15416u) != null) {
            return dVar2;
        }
        for (int i10 = 0; i10 < f15379k0.length; i10++) {
            d dVar3 = this.f15401f[i10].get(str);
            if (dVar3 != null) {
                return dVar3;
            }
        }
        if (!"Xmp".equals(str) || (dVar = this.f15416u) == null) {
            return null;
        }
        return dVar;
    }

    /* JADX INFO: renamed from: o */
    public final void m18932o(g gVar, int i10) {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i11;
        int i12 = Build.VERSION.SDK_INT;
        if (i12 < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIC files is supported from SDK 28 and above");
        }
        if (i10 == 15 && i12 < 31) {
            throw new UnsupportedOperationException("Reading EXIF from AVIF files is supported from SDK 31 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                C3556b.a.m18987a(mediaMetadataRetriever, new a(gVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.f15401f[0].put("ImageWidth", d.m18970j(Integer.parseInt(strExtractMetadata), this.f15403h));
                }
                if (strExtractMetadata3 != null) {
                    this.f15401f[0].put("ImageLength", d.m18970j(Integer.parseInt(strExtractMetadata3), this.f15403h));
                }
                if (strExtractMetadata2 != null) {
                    int i13 = Integer.parseInt(strExtractMetadata2);
                    if (i13 == 90) {
                        i11 = 6;
                    } else if (i13 != 180) {
                        i11 = i13 != 270 ? 1 : 8;
                    } else {
                        i11 = 3;
                    }
                    this.f15401f[0].put("Orientation", d.m18970j(i11, this.f15403h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i14 = Integer.parseInt(strExtractMetadata4);
                    int i15 = Integer.parseInt(strExtractMetadata5);
                    if (i15 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    gVar.m18980g(i14);
                    byte[] bArr = new byte[6];
                    gVar.readFully(bArr);
                    int i16 = i14 + 6;
                    int i17 = i15 - 6;
                    if (!Arrays.equals(bArr, f15386r0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i17];
                    gVar.readFully(bArr2);
                    this.f15411p = i16;
                    m18908X(bArr2, 0);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i18 = Integer.parseInt(strExtractMetadata8);
                    int i19 = Integer.parseInt(strExtractMetadata9);
                    long j10 = i18;
                    gVar.m18980g(j10);
                    byte[] bArr3 = new byte[i19];
                    gVar.readFully(bArr3);
                    this.f15416u = new d(1, i19, j10, bArr3);
                    this.f15417v = true;
                }
                if (f15391w) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata3 + ", rotation " + strExtractMetadata2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (Throwable th2) {
                try {
                    mediaMetadataRetriever.release();
                    throw th2;
                } catch (IOException unused2) {
                    throw th2;
                }
            }
        } catch (RuntimeException e10) {
            throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e10);
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m18933o0(g gVar, int i10) throws Throwable {
        d dVarM18970j;
        d dVarM18970j2;
        d dVar = this.f15401f[i10].get("DefaultCropSize");
        d dVar2 = this.f15401f[i10].get("SensorTopBorder");
        d dVar3 = this.f15401f[i10].get("SensorLeftBorder");
        d dVar4 = this.f15401f[i10].get("SensorBottomBorder");
        d dVar5 = this.f15401f[i10].get("SensorRightBorder");
        if (dVar == null) {
            if (dVar2 == null || dVar3 == null || dVar4 == null || dVar5 == null) {
                m18912b0(gVar, i10);
                return;
            }
            int iM18973m = dVar2.m18973m(this.f15403h);
            int iM18973m2 = dVar4.m18973m(this.f15403h);
            int iM18973m3 = dVar5.m18973m(this.f15403h);
            int iM18973m4 = dVar3.m18973m(this.f15403h);
            if (iM18973m2 <= iM18973m || iM18973m3 <= iM18973m4) {
                return;
            }
            d dVarM18970j3 = d.m18970j(iM18973m2 - iM18973m, this.f15403h);
            d dVarM18970j4 = d.m18970j(iM18973m3 - iM18973m4, this.f15403h);
            this.f15401f[i10].put("ImageLength", dVarM18970j3);
            this.f15401f[i10].put("ImageWidth", dVarM18970j4);
            return;
        }
        if (dVar.f15428a == 5) {
            f[] fVarArr = (f[]) dVar.m18975o(this.f15403h);
            if (fVarArr == null || fVarArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(fVarArr));
                return;
            }
            dVarM18970j = d.m18968h(fVarArr[0], this.f15403h);
            dVarM18970j2 = d.m18968h(fVarArr[1], this.f15403h);
        } else {
            int[] iArr = (int[]) dVar.m18975o(this.f15403h);
            if (iArr == null || iArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                return;
            }
            dVarM18970j = d.m18970j(iArr[0], this.f15403h);
            dVarM18970j2 = d.m18970j(iArr[1], this.f15403h);
        }
        this.f15401f[i10].put("ImageWidth", dVarM18970j);
        this.f15401f[i10].put("ImageLength", dVarM18970j2);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b5 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x00be  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00da  */
    /* JADX WARN: Code duplicated, block: B:55:0x0159 A[LOOP:0: B:10:0x0037->B:55:0x0159, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x015f A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x00a7. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00aa. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x00ad. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /* JADX INFO: renamed from: p */
    public final void m18934p(p066d4.C3555a.b r21, int r22, int r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p066d4.C3555a.m18934p(d4.a$b, int, int):void");
    }

    /* JADX INFO: renamed from: p0 */
    public final void m18935p0() throws Throwable {
        m18930m0(0, 5);
        m18930m0(0, 4);
        m18930m0(5, 4);
        d dVar = this.f15401f[1].get("PixelXDimension");
        d dVar2 = this.f15401f[1].get("PixelYDimension");
        if (dVar != null && dVar2 != null) {
            this.f15401f[0].put("ImageWidth", dVar);
            this.f15401f[0].put("ImageLength", dVar2);
        }
        if (this.f15401f[4].isEmpty() && m18902R(this.f15401f[5])) {
            HashMap<String, d>[] mapArr = this.f15401f;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        if (!m18902R(this.f15401f[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        m18911a0(0, "ThumbnailOrientation", "Orientation");
        m18911a0(0, "ThumbnailImageLength", "ImageLength");
        m18911a0(0, "ThumbnailImageWidth", "ImageWidth");
        m18911a0(5, "ThumbnailOrientation", "Orientation");
        m18911a0(5, "ThumbnailImageLength", "ImageLength");
        m18911a0(5, "ThumbnailImageWidth", "ImageWidth");
        m18911a0(4, "Orientation", "ThumbnailOrientation");
        m18911a0(4, "ImageLength", "ThumbnailImageLength");
        m18911a0(4, "ImageWidth", "ThumbnailImageWidth");
    }

    /* JADX INFO: renamed from: q */
    public double[] m18936q() {
        String strM18926k = m18926k("GPSLatitude");
        String strM18926k2 = m18926k("GPSLatitudeRef");
        String strM18926k3 = m18926k("GPSLongitude");
        String strM18926k4 = m18926k("GPSLongitudeRef");
        if (strM18926k == null || strM18926k2 == null || strM18926k3 == null || strM18926k4 == null) {
            return null;
        }
        try {
            return new double[]{m18887g(strM18926k, strM18926k2), m18887g(strM18926k3, strM18926k4)};
        } catch (IllegalArgumentException unused) {
            Log.w("ExifInterface", "Latitude/longitude values are not parsable. " + String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", strM18926k, strM18926k2, strM18926k3, strM18926k4));
            return null;
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final int m18937q0(c cVar) throws IOException {
        long j10;
        e[][] eVarArr = f15379k0;
        int[] iArr = new int[eVarArr.length];
        int[] iArr2 = new int[eVarArr.length];
        for (e eVar : f15380l0) {
            m18910Z(eVar.f15433b);
        }
        if (this.f15404i) {
            if (this.f15405j) {
                m18910Z("StripOffsets");
                m18910Z("StripByteCounts");
            } else {
                m18910Z("JPEGInterchangeFormat");
                m18910Z("JPEGInterchangeFormatLength");
            }
        }
        for (int i10 = 0; i10 < f15379k0.length; i10++) {
            Iterator<Map.Entry<String, d>> it = this.f15401f[i10].entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue() == null) {
                    it.remove();
                }
            }
        }
        long j11 = 0;
        if (!this.f15401f[1].isEmpty()) {
            this.f15401f[0].put(f15380l0[1].f15433b, d.m18966f(0L, this.f15403h));
        }
        if (!this.f15401f[2].isEmpty()) {
            this.f15401f[0].put(f15380l0[2].f15433b, d.m18966f(0L, this.f15403h));
        }
        if (!this.f15401f[3].isEmpty()) {
            this.f15401f[1].put(f15380l0[3].f15433b, d.m18966f(0L, this.f15403h));
        }
        if (this.f15404i) {
            if (this.f15405j) {
                this.f15401f[4].put("StripOffsets", d.m18970j(0, this.f15403h));
                this.f15401f[4].put("StripByteCounts", d.m18970j(this.f15408m, this.f15403h));
            } else {
                this.f15401f[4].put("JPEGInterchangeFormat", d.m18966f(0L, this.f15403h));
                this.f15401f[4].put("JPEGInterchangeFormatLength", d.m18966f(this.f15408m, this.f15403h));
            }
        }
        for (int i11 = 0; i11 < f15379k0.length; i11++) {
            Iterator<Map.Entry<String, d>> it2 = this.f15401f[i11].entrySet().iterator();
            int i12 = 0;
            while (it2.hasNext()) {
                int iM18976p = it2.next().getValue().m18976p();
                if (iM18976p > 4) {
                    i12 += iM18976p;
                }
            }
            iArr2[i11] = iArr2[i11] + i12;
        }
        int size = 8;
        for (int i13 = 0; i13 < f15379k0.length; i13++) {
            if (!this.f15401f[i13].isEmpty()) {
                iArr[i13] = size;
                size += (this.f15401f[i13].size() * 12) + 6 + iArr2[i13];
            }
        }
        if (this.f15404i) {
            if (this.f15405j) {
                this.f15401f[4].put("StripOffsets", d.m18970j(size, this.f15403h));
            } else {
                this.f15401f[4].put("JPEGInterchangeFormat", d.m18966f(size, this.f15403h));
            }
            this.f15407l = size;
            size += this.f15408m;
        }
        if (this.f15399d == 4) {
            size += 8;
        }
        if (f15391w) {
            for (int i14 = 0; i14 < f15379k0.length; i14++) {
                Log.d("ExifInterface", String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i14), Integer.valueOf(iArr[i14]), Integer.valueOf(this.f15401f[i14].size()), Integer.valueOf(iArr2[i14]), Integer.valueOf(size)));
            }
        }
        if (!this.f15401f[1].isEmpty()) {
            this.f15401f[0].put(f15380l0[1].f15433b, d.m18966f(iArr[1], this.f15403h));
        }
        if (!this.f15401f[r13].isEmpty()) {
            this.f15401f[0].put(f15380l0[r13].f15433b, d.m18966f(iArr[2], this.f15403h));
        }
        if (!this.f15401f[r14].isEmpty()) {
            this.f15401f[1].put(f15380l0[r14].f15433b, d.m18966f(iArr[3], this.f15403h));
        }
        int i15 = this.f15399d;
        if (i15 == 4) {
            if (size > 65535) {
                throw new IllegalStateException("Size of exif data (" + size + " bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)");
            }
            cVar.m18960f(size);
            cVar.write(f15386r0);
        } else if (i15 == 13) {
            cVar.m18957c(size);
            cVar.m18957c(1700284774);
        } else if (i15 == 14) {
            cVar.write(f15357O);
            cVar.m18957c(size);
        }
        int size2 = cVar.f15426a.size();
        cVar.m18958d(this.f15403h == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        cVar.m18955a(this.f15403h);
        cVar.m18960f(42);
        cVar.m18959e(8L);
        int i16 = 0;
        while (i16 < f15379k0.length) {
            if (this.f15401f[i16].isEmpty()) {
                j10 = j11;
            } else {
                cVar.m18960f(this.f15401f[i16].size());
                int size3 = iArr[i16] + 2 + (this.f15401f[i16].size() * 12) + 4;
                for (Map.Entry<String, d> entry : this.f15401f[i16].entrySet()) {
                    int i17 = f15382n0[i16].get(entry.getKey()).f15432a;
                    d value = entry.getValue();
                    int iM18976p2 = value.m18976p();
                    cVar.m18960f(i17);
                    cVar.m18960f(value.f15428a);
                    cVar.m18957c(value.f15429b);
                    if (iM18976p2 > 4) {
                        cVar.m18959e(size3);
                        size3 += iM18976p2;
                    } else {
                        cVar.write(value.f15431d);
                        if (iM18976p2 < 4) {
                            while (iM18976p2 < 4) {
                                cVar.m18956b(0);
                                iM18976p2++;
                            }
                        }
                    }
                }
                if (i16 != 0 || this.f15401f[4].isEmpty()) {
                    j10 = 0;
                    cVar.m18959e(0L);
                } else {
                    cVar.m18959e(iArr[4]);
                    j10 = 0;
                }
                Iterator<Map.Entry<String, d>> it3 = this.f15401f[i16].entrySet().iterator();
                while (it3.hasNext()) {
                    byte[] bArr = it3.next().getValue().f15431d;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
            }
            i16++;
            j11 = j10;
        }
        if (this.f15404i) {
            cVar.write(m18890A());
        }
        if (this.f15399d == 14 && size % 2 == 1) {
            cVar.m18956b(0);
        }
        cVar.m18955a(ByteOrder.BIG_ENDIAN);
        return size2;
    }

    /* JADX INFO: renamed from: r */
    public final int m18938r(BufferedInputStream bufferedInputStream) throws Throwable {
        bufferedInputStream.mark(BacktraceANRSettings.DEFAULT_ANR_TIMEOUT);
        byte[] bArr = new byte[BacktraceANRSettings.DEFAULT_ANR_TIMEOUT];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (m18880J(bArr)) {
            return 4;
        }
        if (m18899M(bArr)) {
            return 9;
        }
        int iM18896I = m18896I(bArr);
        if (iM18896I != 0) {
            return iM18896I;
        }
        if (m18897K(bArr)) {
            return 7;
        }
        if (m18900N(bArr)) {
            return 10;
        }
        if (m18898L(bArr)) {
            return 13;
        }
        return m18903S(bArr) ? 14 : 0;
    }

    /* JADX INFO: renamed from: r0 */
    public final void m18939r0(c cVar) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f15411p = cVar.f15426a.size() + m18937q0(new c(byteArrayOutputStream, ByteOrder.BIG_ENDIAN));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        cVar.write(byteArray);
        CRC32 crc32 = new CRC32();
        crc32.update(byteArray, 4, byteArray.length - 4);
        cVar.m18957c((int) crc32.getValue());
    }

    /* JADX INFO: renamed from: s */
    public final void m18940s(g gVar) throws Throwable {
        int i10;
        int i11;
        m18944v(gVar);
        d dVar = this.f15401f[1].get("MakerNote");
        if (dVar != null) {
            g gVar2 = new g(dVar.f15431d);
            gVar2.m18953e(this.f15403h);
            byte[] bArr = f15351I;
            byte[] bArr2 = new byte[bArr.length];
            gVar2.readFully(bArr2);
            gVar2.m18980g(0L);
            byte[] bArr3 = f15352J;
            byte[] bArr4 = new byte[bArr3.length];
            gVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                gVar2.m18980g(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                gVar2.m18980g(12L);
            }
            m18909Y(gVar2, 6);
            d dVar2 = this.f15401f[7].get("PreviewImageStart");
            d dVar3 = this.f15401f[7].get("PreviewImageLength");
            if (dVar2 != null && dVar3 != null) {
                this.f15401f[5].put("JPEGInterchangeFormat", dVar2);
                this.f15401f[5].put("JPEGInterchangeFormatLength", dVar3);
            }
            d dVar4 = this.f15401f[8].get("AspectFrame");
            if (dVar4 != null) {
                int[] iArr = (int[]) dVar4.m18975o(this.f15403h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i12 = iArr[2];
                int i13 = iArr[0];
                if (i12 <= i13 || (i10 = iArr[3]) <= (i11 = iArr[1])) {
                    return;
                }
                int i14 = (i12 - i13) + 1;
                int i15 = (i10 - i11) + 1;
                if (i14 < i15) {
                    int i16 = i14 + i15;
                    i15 = i16 - i15;
                    i14 = i16 - i15;
                }
                d dVarM18970j = d.m18970j(i14, this.f15403h);
                d dVarM18970j2 = d.m18970j(i15, this.f15403h);
                this.f15401f[0].put("ImageWidth", dVarM18970j);
                this.f15401f[0].put("ImageLength", dVarM18970j2);
            }
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final void m18941s0(c cVar) throws IOException {
        cVar.m18957c(this.f15416u.f15431d.length + 22);
        CRC32 crc32 = new CRC32();
        cVar.m18957c(1767135348);
        m18889n0(crc32, 1767135348);
        byte[] bArr = f15354L;
        cVar.write(bArr);
        crc32.update(bArr);
        cVar.write(this.f15416u.f15431d);
        crc32.update(this.f15416u.f15431d);
        cVar.m18957c((int) crc32.getValue());
        this.f15417v = true;
    }

    /* JADX INFO: renamed from: t */
    public final void m18942t(b bVar) throws Throwable {
        if (f15391w) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.m18953e(ByteOrder.BIG_ENDIAN);
        int iM18950b = bVar.m18950b();
        bVar.m18954f(f15353K.length);
        boolean z10 = false;
        boolean z11 = false;
        while (true) {
            if (z10 && z11) {
                break;
            }
            try {
                int i10 = bVar.readInt();
                int i11 = bVar.readInt();
                int iM18950b2 = bVar.m18950b() + i10 + 4;
                if (bVar.m18950b() - iM18950b == 16 && i11 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i11 == 1229278788) {
                    break;
                }
                if (i11 == 1700284774 && !z10) {
                    this.f15411p = bVar.m18950b() - iM18950b;
                    byte[] bArr = new byte[i10];
                    bVar.readFully(bArr);
                    int i12 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    m18889n0(crc32, i11);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != i12) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i12 + ", calculated CRC value: " + crc32.getValue());
                    }
                    m18908X(bArr, 0);
                    m18935p0();
                    m18927k0(new b(bArr));
                    z10 = true;
                } else if (i11 == 1767135348 && !z11) {
                    byte[] bArr2 = f15354L;
                    if (i10 >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        bVar.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int iM18950b3 = bVar.m18950b() - iM18950b;
                            int i13 = i10 - length;
                            byte[] bArr4 = new byte[i13];
                            bVar.readFully(bArr4);
                            this.f15416u = new d(1, i13, iM18950b3, bArr4);
                            z11 = true;
                        }
                    }
                }
                bVar.m18954f(iM18950b2 - bVar.m18950b());
            } catch (EOFException e10) {
                throw new IOException("Encountered corrupt PNG file.", e10);
            }
        }
        this.f15417v = z11;
    }

    /* JADX INFO: renamed from: u */
    public final void m18943u(b bVar) throws Throwable {
        boolean z10 = f15391w;
        if (z10) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.m18954f(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.readFully(bArr);
        bVar.readFully(bArr2);
        bVar.readFully(bArr3);
        int i10 = ByteBuffer.wrap(bArr).getInt();
        int i11 = ByteBuffer.wrap(bArr2).getInt();
        int i12 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i11];
        bVar.m18954f(i10 - bVar.m18950b());
        bVar.readFully(bArr4);
        m18934p(new b(bArr4), i10, 5);
        bVar.m18954f(i12 - bVar.m18950b());
        bVar.m18953e(ByteOrder.BIG_ENDIAN);
        int i13 = bVar.readInt();
        if (z10) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i13);
        }
        for (int i14 = 0; i14 < i13; i14++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == f15374f0.f15432a) {
                short s8 = bVar.readShort();
                short s10 = bVar.readShort();
                d dVarM18970j = d.m18970j(s8, this.f15403h);
                d dVarM18970j2 = d.m18970j(s10, this.f15403h);
                this.f15401f[0].put("ImageLength", dVarM18970j);
                this.f15401f[0].put("ImageWidth", dVarM18970j2);
                if (f15391w) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s8) + ", width: " + ((int) s10));
                    return;
                }
                return;
            }
            bVar.m18954f(unsignedShort2);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m18944v(g gVar) throws Throwable {
        d dVar;
        m18905U(gVar);
        m18909Y(gVar, 0);
        m18933o0(gVar, 0);
        m18933o0(gVar, 5);
        m18933o0(gVar, 4);
        m18935p0();
        if (this.f15399d != 8 || (dVar = this.f15401f[1].get("MakerNote")) == null) {
            return;
        }
        g gVar2 = new g(dVar.f15431d);
        gVar2.m18953e(this.f15403h);
        gVar2.m18954f(6);
        m18909Y(gVar2, 9);
        d dVar2 = this.f15401f[9].get("ColorSpace");
        if (dVar2 != null) {
            this.f15401f[1].put("ColorSpace", dVar2);
        }
    }

    /* JADX INFO: renamed from: w */
    public int m18945w() {
        switch (m18929m("Orientation", 1)) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return 270;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m18946x(g gVar) throws Throwable {
        if (f15391w) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + gVar);
        }
        m18944v(gVar);
        d dVar = this.f15401f[0].get("JpgFromRaw");
        if (dVar != null) {
            m18934p(new b(dVar.f15431d), (int) dVar.f15430c, 5);
        }
        d dVar2 = this.f15401f[0].get("ISO");
        d dVar3 = this.f15401f[1].get("PhotographicSensitivity");
        if (dVar2 == null || dVar3 != null) {
            return;
        }
        this.f15401f[1].put("PhotographicSensitivity", dVar2);
    }

    /* JADX INFO: renamed from: y */
    public final boolean m18947y(g gVar) throws IOException {
        byte[] bArr = f15386r0;
        byte[] bArr2 = new byte[bArr.length];
        gVar.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] bArrM18951c = gVar.m18951c();
        this.f15411p = bArr.length;
        m18908X(bArrM18951c, 0);
        return true;
    }

    /* JADX INFO: renamed from: z */
    public byte[] m18948z() {
        int i10 = this.f15410o;
        if (i10 == 6 || i10 == 7) {
            return m18890A();
        }
        return null;
    }

    /* JADX INFO: renamed from: d4.a$b */
    public static class b extends InputStream implements DataInput {

        /* JADX INFO: renamed from: a */
        public final DataInputStream f15421a;

        /* JADX INFO: renamed from: b */
        public int f15422b;

        /* JADX INFO: renamed from: c */
        public ByteOrder f15423c;

        /* JADX INFO: renamed from: d */
        public byte[] f15424d;

        /* JADX INFO: renamed from: e */
        public int f15425e;

        public b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
            this.f15425e = bArr.length;
        }

        /* JADX INFO: renamed from: a */
        public int m18949a() {
            return this.f15425e;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f15421a.available();
        }

        /* JADX INFO: renamed from: b */
        public int m18950b() {
            return this.f15422b;
        }

        /* JADX INFO: renamed from: c */
        public byte[] m18951c() throws IOException {
            byte[] bArrCopyOf = new byte[Barcode.FORMAT_UPC_E];
            int i10 = 0;
            while (true) {
                if (i10 == bArrCopyOf.length) {
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
                }
                int i11 = this.f15421a.read(bArrCopyOf, i10, bArrCopyOf.length - i10);
                if (i11 == -1) {
                    return Arrays.copyOf(bArrCopyOf, i10);
                }
                i10 += i11;
                this.f15422b += i11;
            }
        }

        /* JADX INFO: renamed from: d */
        public long m18952d() {
            return ((long) readInt()) & 4294967295L;
        }

        /* JADX INFO: renamed from: e */
        public void m18953e(ByteOrder byteOrder) {
            this.f15423c = byteOrder;
        }

        /* JADX INFO: renamed from: f */
        public void m18954f(int i10) throws IOException {
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i10 - i11;
                int iSkip = (int) this.f15421a.skip(i12);
                if (iSkip <= 0) {
                    if (this.f15424d == null) {
                        this.f15424d = new byte[8192];
                    }
                    iSkip = this.f15421a.read(this.f15424d, 0, Math.min(8192, i12));
                    if (iSkip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i10 + " bytes.");
                    }
                }
                i11 += iSkip;
            }
            this.f15422b += i11;
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public int read() {
            this.f15422b++;
            return this.f15421a.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.f15422b++;
            return this.f15421a.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.f15422b++;
            int i10 = this.f15421a.read();
            if (i10 >= 0) {
                return (byte) i10;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.f15422b += 2;
            return this.f15421a.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i10, int i11) throws IOException {
            this.f15422b += i11;
            this.f15421a.readFully(bArr, i10, i11);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.f15422b += 4;
            int i10 = this.f15421a.read();
            int i11 = this.f15421a.read();
            int i12 = this.f15421a.read();
            int i13 = this.f15421a.read();
            if ((i10 | i11 | i12 | i13) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f15423c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i13 << 24) + (i12 << 16) + (i11 << 8) + i10;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i10 << 24) + (i11 << 16) + (i12 << 8) + i13;
            }
            throw new IOException("Invalid byte order: " + this.f15423c);
        }

        @Override // java.io.DataInput
        public String readLine() {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.f15422b += 8;
            int i10 = this.f15421a.read();
            int i11 = this.f15421a.read();
            int i12 = this.f15421a.read();
            int i13 = this.f15421a.read();
            int i14 = this.f15421a.read();
            int i15 = this.f15421a.read();
            int i16 = this.f15421a.read();
            int i17 = this.f15421a.read();
            if ((i10 | i11 | i12 | i13 | i14 | i15 | i16 | i17) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f15423c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (((long) i17) << 56) + (((long) i16) << 48) + (((long) i15) << 40) + (((long) i14) << 32) + (((long) i13) << 24) + (((long) i12) << 16) + (((long) i11) << 8) + ((long) i10);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (((long) i10) << 56) + (((long) i11) << 48) + (((long) i12) << 40) + (((long) i13) << 32) + (((long) i14) << 24) + (((long) i15) << 16) + (((long) i16) << 8) + ((long) i17);
            }
            throw new IOException("Invalid byte order: " + this.f15423c);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.f15422b += 2;
            int i10 = this.f15421a.read();
            int i11 = this.f15421a.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f15423c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (short) ((i11 << 8) + i10);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (short) ((i10 << 8) + i11);
            }
            throw new IOException("Invalid byte order: " + this.f15423c);
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.f15422b += 2;
            return this.f15421a.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.f15422b++;
            return this.f15421a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.f15422b += 2;
            int i10 = this.f15421a.read();
            int i11 = this.f15421a.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f15423c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i11 << 8) + i10;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i10 << 8) + i11;
            }
            throw new IOException("Invalid byte order: " + this.f15423c);
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public int skipBytes(int i10) {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        public b(InputStream inputStream) {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f15421a.read(bArr, i10, i11);
            this.f15422b += i12;
            return i12;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.f15422b += bArr.length;
            this.f15421a.readFully(bArr);
        }

        public b(InputStream inputStream, ByteOrder byteOrder) {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f15421a = dataInputStream;
            dataInputStream.mark(0);
            this.f15422b = 0;
            this.f15423c = byteOrder;
            this.f15425e = inputStream instanceof b ? ((b) inputStream).m18949a() : -1;
        }
    }

    /* JADX INFO: renamed from: d4.a$g */
    public static class g extends b {
        public g(byte[] bArr) {
            super(bArr);
            this.f15421a.mark(Integer.MAX_VALUE);
        }

        /* JADX INFO: renamed from: g */
        public void m18980g(long j10) throws IOException {
            int i10 = this.f15422b;
            if (i10 > j10) {
                this.f15422b = 0;
                this.f15421a.reset();
            } else {
                j10 -= (long) i10;
            }
            m18954f((int) j10);
        }

        public g(InputStream inputStream) {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f15421a.mark(Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    /* JADX INFO: renamed from: d4.a$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public final int f15432a;

        /* JADX INFO: renamed from: b */
        public final String f15433b;

        /* JADX INFO: renamed from: c */
        public final int f15434c;

        /* JADX INFO: renamed from: d */
        public final int f15435d;

        public e(String str, int i10, int i11) {
            this.f15433b = str;
            this.f15432a = i10;
            this.f15434c = i11;
            this.f15435d = -1;
        }

        /* JADX INFO: renamed from: a */
        public boolean m18977a(int i10) {
            int i11;
            int i12 = this.f15434c;
            if (i12 == 7 || i10 == 7 || i12 == i10 || (i11 = this.f15435d) == i10) {
                return true;
            }
            if ((i12 == 4 || i11 == 4) && i10 == 3) {
                return true;
            }
            if ((i12 == 9 || i11 == 9) && i10 == 8) {
                return true;
            }
            return (i12 == 12 || i11 == 12) && i10 == 11;
        }

        public e(String str, int i10, int i11, int i12) {
            this.f15433b = str;
            this.f15432a = i10;
            this.f15434c = i11;
            this.f15435d = i12;
        }
    }

    public C3555a(InputStream inputStream) {
        this(inputStream, 0);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    public C3555a(InputStream inputStream, int i10) {
        e[][] eVarArr = f15379k0;
        this.f15401f = new HashMap[eVarArr.length];
        this.f15402g = new HashSet(eVarArr.length);
        this.f15403h = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.f15396a = null;
            boolean z10 = i10 == 1;
            this.f15400e = z10;
            if (z10) {
                this.f15398c = null;
                this.f15397b = null;
            } else if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f15398c = (AssetManager.AssetInputStream) inputStream;
                this.f15397b = null;
            } else if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                if (m18881O(fileInputStream.getFD())) {
                    this.f15398c = null;
                    this.f15397b = fileInputStream.getFD();
                } else {
                    this.f15398c = null;
                    this.f15397b = null;
                }
            } else {
                this.f15398c = null;
                this.f15397b = null;
            }
            m18904T(inputStream);
            return;
        }
        throw new NullPointerException("inputStream cannot be null");
    }
}
