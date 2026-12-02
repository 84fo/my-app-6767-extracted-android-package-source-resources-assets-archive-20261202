package p353p0;

import com.github.luben.zstd.BuildConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: p0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C9826h {

    /* JADX INFO: renamed from: e */
    public static final Charset f36983e = StandardCharsets.US_ASCII;

    /* JADX INFO: renamed from: f */
    public static final String[] f36984f = {BuildConfig.FLAVOR, "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: g */
    public static final int[] f36985g = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* JADX INFO: renamed from: h */
    public static final byte[] f36986h = {65, 83, 67, 73, 73, 0, 0, 0};

    /* JADX INFO: renamed from: a */
    public final int f36987a;

    /* JADX INFO: renamed from: b */
    public final int f36988b;

    /* JADX INFO: renamed from: c */
    public final long f36989c;

    /* JADX INFO: renamed from: d */
    public final byte[] f36990d;

    public C9826h(int i10, int i11, byte[] bArr) {
        this(i10, i11, -1L, bArr);
    }

    /* JADX INFO: renamed from: a */
    public static C9826h m39316a(String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new C9826h(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
        }
        byte[] bytes = str.getBytes(f36983e);
        return new C9826h(1, bytes.length, bytes);
    }

    /* JADX INFO: renamed from: b */
    public static C9826h m39317b(double[] dArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f36985g[12] * dArr.length]);
        byteBufferWrap.order(byteOrder);
        for (double d10 : dArr) {
            byteBufferWrap.putDouble(d10);
        }
        return new C9826h(12, dArr.length, byteBufferWrap.array());
    }

    /* JADX INFO: renamed from: c */
    public static C9826h m39318c(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f36985g[9] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i10 : iArr) {
            byteBufferWrap.putInt(i10);
        }
        return new C9826h(9, iArr.length, byteBufferWrap.array());
    }

    /* JADX INFO: renamed from: d */
    public static C9826h m39319d(C9832n[] c9832nArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f36985g[10] * c9832nArr.length]);
        byteBufferWrap.order(byteOrder);
        for (C9832n c9832n : c9832nArr) {
            byteBufferWrap.putInt((int) c9832n.m39354b());
            byteBufferWrap.putInt((int) c9832n.m39353a());
        }
        return new C9826h(10, c9832nArr.length, byteBufferWrap.array());
    }

    /* JADX INFO: renamed from: e */
    public static C9826h m39320e(String str) {
        byte[] bytes = (str + (char) 0).getBytes(f36983e);
        return new C9826h(2, bytes.length, bytes);
    }

    /* JADX INFO: renamed from: f */
    public static C9826h m39321f(long j10, ByteOrder byteOrder) {
        return m39322g(new long[]{j10}, byteOrder);
    }

    /* JADX INFO: renamed from: g */
    public static C9826h m39322g(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f36985g[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j10 : jArr) {
            byteBufferWrap.putInt((int) j10);
        }
        return new C9826h(4, jArr.length, byteBufferWrap.array());
    }

    /* JADX INFO: renamed from: h */
    public static C9826h m39323h(C9832n[] c9832nArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f36985g[5] * c9832nArr.length]);
        byteBufferWrap.order(byteOrder);
        for (C9832n c9832n : c9832nArr) {
            byteBufferWrap.putInt((int) c9832n.m39354b());
            byteBufferWrap.putInt((int) c9832n.m39353a());
        }
        return new C9826h(5, c9832nArr.length, byteBufferWrap.array());
    }

    /* JADX INFO: renamed from: i */
    public static C9826h m39324i(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f36985g[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i10 : iArr) {
            byteBufferWrap.putShort((short) i10);
        }
        return new C9826h(3, iArr.length, byteBufferWrap.array());
    }

    /* JADX INFO: renamed from: j */
    public int m39325j() {
        return f36985g[this.f36987a] * this.f36988b;
    }

    public String toString() {
        return "(" + f36984f[this.f36987a] + ", data length:" + this.f36990d.length + ")";
    }

    public C9826h(int i10, int i11, long j10, byte[] bArr) {
        this.f36987a = i10;
        this.f36988b = i11;
        this.f36989c = j10;
        this.f36990d = bArr;
    }
}
