package p115ew;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p142fw.C5452b;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;

/* JADX INFO: renamed from: ew.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000J\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u001a'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\r\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a7\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0010\u0010\u0014\u001a\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u0019\u001a\u00020\u0016*\u00020\nH\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001d\u001a\u00020\n*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\nH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001b\u0010 \u001a\u00020\n*\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\nH\u0000¢\u0006\u0004\b \u0010!\"\u001a\u0010&\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010#\u001a\u0004\b$\u0010%\"\u001a\u0010*\u001a\u00020\n8\u0000X\u0080D¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, m29992d2 = {BuildConfig.FLAVOR, "size", "offset", "byteCount", BuildConfig.FLAVOR, "b", "(JJJ)V", BuildConfig.FLAVOR, "h", "(S)S", BuildConfig.FLAVOR, "f", "(I)I", "g", "(J)J", BuildConfig.FLAVOR, "a", "aOffset", "bOffset", BuildConfig.FLAVOR, "([BI[BII)Z", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "i", "(B)Ljava/lang/String;", "j", "(I)Ljava/lang/String;", "Lew/h;", "position", "d", "(Lew/h;I)I", "sizeParam", "e", "([BI)I", "Lew/e$a;", "Lew/e$a;", "getDEFAULT__new_UnsafeCursor", "()Lew/e$a;", "DEFAULT__new_UnsafeCursor", "I", "c", "()I", "DEFAULT__ByteString_size", "okio"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4716b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C4722e.a f18981a = new C4722e.a();

    /* JADX INFO: renamed from: b */
    public static final int f18982b = -1234567890;

    /* JADX INFO: renamed from: a */
    public static final boolean m22296a(@NotNull byte[] a10, int i10, @NotNull byte[] b, int i11, int i12) {
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        for (int i13 = 0; i13 < i12; i13++) {
            if (a10[i13 + i10] != b[i13 + i11]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final void m22297b(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            throw new ArrayIndexOutOfBoundsException("size=" + j10 + " offset=" + j11 + " byteCount=" + j12);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final int m22298c() {
        return f18982b;
    }

    /* JADX INFO: renamed from: d */
    public static final int m22299d(@NotNull C4728h c4728h, int i10) {
        Intrinsics.checkNotNullParameter(c4728h, "<this>");
        return i10 == f18982b ? c4728h.m22450I() : i10;
    }

    /* JADX INFO: renamed from: e */
    public static final int m22300e(@NotNull byte[] bArr, int i10) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return i10 == f18982b ? bArr.length : i10;
    }

    /* JADX INFO: renamed from: f */
    public static final int m22301f(int i10) {
        return ((i10 & 255) << 24) | (((-16777216) & i10) >>> 24) | ((16711680 & i10) >>> 8) | ((65280 & i10) << 8);
    }

    /* JADX INFO: renamed from: g */
    public static final long m22302g(long j10) {
        return ((j10 & 255) << 56) | (((-72057594037927936L) & j10) >>> 56) | ((71776119061217280L & j10) >>> 40) | ((280375465082880L & j10) >>> 24) | ((1095216660480L & j10) >>> 8) | ((4278190080L & j10) << 8) | ((16711680 & j10) << 24) | ((65280 & j10) << 40);
    }

    /* JADX INFO: renamed from: h */
    public static final short m22303h(short s8) {
        return (short) (((s8 & 255) << 8) | ((65280 & s8) >>> 8));
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public static final String m22304i(byte b) {
        return C7318x.m30638v(new char[]{C5452b.m24863d()[(b >> 4) & 15], C5452b.m24863d()[b & 15]});
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public static final String m22305j(int i10) {
        if (i10 == 0) {
            return "0";
        }
        int i11 = 0;
        char[] cArr = {C5452b.m24863d()[(i10 >> 28) & 15], C5452b.m24863d()[(i10 >> 24) & 15], C5452b.m24863d()[(i10 >> 20) & 15], C5452b.m24863d()[(i10 >> 16) & 15], C5452b.m24863d()[(i10 >> 12) & 15], C5452b.m24863d()[(i10 >> 8) & 15], C5452b.m24863d()[(i10 >> 4) & 15], C5452b.m24863d()[i10 & 15]};
        while (i11 < 8 && cArr[i11] == '0') {
            i11++;
        }
        return C7318x.m30639w(cArr, i11, 8);
    }
}
