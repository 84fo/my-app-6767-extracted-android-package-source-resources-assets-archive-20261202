package p142fw;

import com.github.luben.zstd.BuildConfig;
import java.io.EOFException;
import org.jetbrains.annotations.NotNull;
import p115ew.C4716b;
import p115ew.C4722e;
import p115ew.C4727g0;
import p115ew.C4728h;
import p115ew.C4745p0;
import p115ew.C4755z;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: fw.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0016\n\u0002\b\u0003\u001a7\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0014\u001a\u00020\u0002*\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001aA\u0010\u001d\u001a\u00020\f*\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u001c\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\"\u001a\u0010#\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010%¨\u0006'"}, m29992d2 = {"Lew/g0;", "segment", BuildConfig.FLAVOR, "segmentPos", BuildConfig.FLAVOR, "bytes", "bytesOffset", "bytesLimit", BuildConfig.FLAVOR, "f", "(Lew/g0;I[BII)Z", "Lew/e;", BuildConfig.FLAVOR, "newline", BuildConfig.FLAVOR, "g", "(Lew/e;J)Ljava/lang/String;", "Lew/z;", "options", "selectTruncated", "h", "(Lew/e;Lew/z;Z)I", "v", "d", "(J)I", "Lew/h;", "fromIndex", "toIndex", "byteCount", "b", "(Lew/e;Lew/h;JJII)J", "a", "[B", "e", "()[B", "HEX_DIGIT_BYTES", BuildConfig.FLAVOR, "[J", "DigitCountToLargestValue", "okio"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5451a {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final byte[] f21361a = C4745p0.m22543a("0123456789abcdef");

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final long[] f21362b = {-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};

    /* JADX INFO: renamed from: b */
    public static final long m24852b(@NotNull C4722e c4722e, @NotNull C4728h bytes, long j10, long j11, int i10, int i11) {
        C4727g0 c4727g0;
        int i12;
        long j12 = j10;
        long size = j11;
        Intrinsics.checkNotNullParameter(c4722e, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        long j13 = i11;
        C4716b.m22297b(bytes.m22450I(), i10, j13);
        if (i11 <= 0) {
            throw new IllegalArgumentException("byteCount == 0");
        }
        long size2 = 0;
        if (j12 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j12).toString());
        }
        if (j12 > size) {
            throw new IllegalArgumentException(("fromIndex > toIndex: " + j12 + " > " + size).toString());
        }
        if (size > c4722e.getSize()) {
            size = c4722e.getSize();
        }
        long j14 = -1;
        if (j12 == size || (c4727g0 = c4722e.head) == null) {
            return -1L;
        }
        if (c4722e.getSize() - j12 >= j12) {
            while (true) {
                long j15 = ((long) (c4727g0.limit - c4727g0.pos)) + size2;
                if (j15 > j12) {
                    break;
                }
                c4727g0 = c4727g0.next;
                Intrinsics.checkNotNull(c4727g0);
                size2 = j15;
            }
            byte[] bArrMo22470w = bytes.mo22470w();
            byte b = bArrMo22470w[i10];
            long jMin = Math.min(size, (c4722e.getSize() - j13) + 1);
            while (size2 < jMin) {
                byte[] bArr = c4727g0.data;
                int iMin = (int) Math.min(c4727g0.limit, (((long) c4727g0.pos) + jMin) - size2);
                i12 = (int) ((((long) c4727g0.pos) + j12) - size2);
                while (i12 < iMin) {
                    if (bArr[i12] != b || !m24856f(c4727g0, i12 + 1, bArrMo22470w, i10 + 1, i11)) {
                        i12++;
                    }
                }
                size2 += (long) (c4727g0.limit - c4727g0.pos);
                c4727g0 = c4727g0.next;
                Intrinsics.checkNotNull(c4727g0);
                j12 = size2;
            }
            return -1L;
        }
        size2 = c4722e.getSize();
        while (size2 > j12) {
            c4727g0 = c4727g0.prev;
            Intrinsics.checkNotNull(c4727g0);
            size2 -= (long) (c4727g0.limit - c4727g0.pos);
            j14 = j14;
        }
        long j16 = j14;
        byte[] bArrMo22470w2 = bytes.mo22470w();
        byte b10 = bArrMo22470w2[i10];
        long jMin2 = Math.min(size, (c4722e.getSize() - j13) + 1);
        while (size2 < jMin2) {
            byte[] bArr2 = c4727g0.data;
            int iMin2 = (int) Math.min(c4727g0.limit, (((long) c4727g0.pos) + jMin2) - size2);
            i12 = (int) ((((long) c4727g0.pos) + j12) - size2);
            while (i12 < iMin2) {
                if (bArr2[i12] != b10 || !m24856f(c4727g0, i12 + 1, bArrMo22470w2, i10 + 1, i11)) {
                    i12++;
                }
            }
            size2 += (long) (c4727g0.limit - c4727g0.pos);
            c4727g0 = c4727g0.next;
            Intrinsics.checkNotNull(c4727g0);
            j12 = size2;
        }
        return j16;
        return ((long) (i12 - c4727g0.pos)) + size2;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ long m24853c(C4722e c4722e, C4728h c4728h, long j10, long j11, int i10, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            j11 = Long.MAX_VALUE;
        }
        return m24852b(c4722e, c4728h, j10, j11, (i12 & 8) != 0 ? 0 : i10, (i12 & 16) != 0 ? c4728h.m22450I() : i11);
    }

    /* JADX INFO: renamed from: d */
    public static final int m24854d(long j10) {
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j10)) * 10) >>> 5;
        return iNumberOfLeadingZeros + (j10 > f21362b[iNumberOfLeadingZeros] ? 1 : 0);
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final byte[] m24855e() {
        return f21361a;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m24856f(@NotNull C4727g0 segment, int i10, @NotNull byte[] bytes, int i11, int i12) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int i13 = segment.limit;
        byte[] bArr = segment.data;
        while (i11 < i12) {
            if (i10 == i13) {
                segment = segment.next;
                Intrinsics.checkNotNull(segment);
                byte[] bArr2 = segment.data;
                bArr = bArr2;
                i10 = segment.pos;
                i13 = segment.limit;
            }
            if (bArr[i10] != bytes[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static final String m24857g(@NotNull C4722e c4722e, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(c4722e, "<this>");
        if (j10 > 0) {
            long j11 = j10 - 1;
            if (c4722e.m22409o(j11) == 13) {
                String strMo22367G1 = c4722e.mo22367G1(j11);
                c4722e.skip(2L);
                return strMo22367G1;
            }
        }
        String strMo22367G2 = c4722e.mo22367G1(j10);
        c4722e.skip(1L);
        return strMo22367G2;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a5 A[LOOP:0: B:8:0x0026->B:46:0x00a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4 A[SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    public static final int m24858h(@NotNull C4722e c4722e, @NotNull C4755z options, boolean z10) {
        int i10;
        int i11;
        C4727g0 c4727g0;
        int i12;
        int i13;
        Intrinsics.checkNotNullParameter(c4722e, "<this>");
        Intrinsics.checkNotNullParameter(options, "options");
        C4727g0 c4727g1 = c4722e.head;
        if (c4727g1 == null) {
            return z10 ? -2 : -1;
        }
        byte[] bArr = c4727g1.data;
        int i14 = c4727g1.pos;
        int i15 = c4727g1.limit;
        int[] iArrM22579g = options.getTrie();
        C4727g0 c4727g2 = c4727g1;
        int i16 = -1;
        int i17 = 0;
        loop0: while (true) {
            int i18 = i17 + 1;
            int i19 = iArrM22579g[i17];
            int i20 = i17 + 2;
            int i21 = iArrM22579g[i18];
            if (i21 != -1) {
                i16 = i21;
            }
            if (c4727g2 == null) {
                break;
            }
            if (i19 >= 0) {
                i10 = i14 + 1;
                int i22 = bArr[i14] & 255;
                int i23 = i20 + i19;
                while (i20 != i23) {
                    if (i22 == iArrM22579g[i20]) {
                        i11 = iArrM22579g[i20 + i19];
                        if (i10 == i15) {
                            c4727g2 = c4727g2.next;
                            Intrinsics.checkNotNull(c4727g2);
                            i10 = c4727g2.pos;
                            bArr = c4727g2.data;
                            i15 = c4727g2.limit;
                            if (c4727g2 == c4727g1) {
                                c4727g2 = null;
                            }
                        }
                        if (i11 >= 0) {
                            return i11;
                        }
                        i17 = -i11;
                        i14 = i10;
                    } else {
                        i20++;
                    }
                }
                return i16;
            }
            int i24 = i20 + (i19 * (-1));
            while (true) {
                int i25 = i14 + 1;
                int i26 = i20 + 1;
                if ((bArr[i14] & 255) == iArrM22579g[i20]) {
                    boolean z11 = i26 == i24;
                    if (i25 == i15) {
                        Intrinsics.checkNotNull(c4727g2);
                        C4727g0 c4727g3 = c4727g2.next;
                        Intrinsics.checkNotNull(c4727g3);
                        i13 = c4727g3.pos;
                        byte[] bArr2 = c4727g3.data;
                        i12 = c4727g3.limit;
                        if (c4727g3 != c4727g1) {
                            c4727g0 = c4727g3;
                            bArr = bArr2;
                        } else {
                            if (!z11) {
                                break loop0;
                            }
                            bArr = bArr2;
                            c4727g0 = null;
                        }
                    } else {
                        c4727g0 = c4727g2;
                        i12 = i15;
                        i13 = i25;
                    }
                    if (z11) {
                        i11 = iArrM22579g[i26];
                        i10 = i13;
                        i15 = i12;
                        c4727g2 = c4727g0;
                        break;
                    }
                    i14 = i13;
                    i15 = i12;
                    c4727g2 = c4727g0;
                    i20 = i26;
                }
                return i16;
            }
            if (i11 >= 0) {
                return i11;
            }
            i17 = -i11;
            i14 = i10;
        }
        if (z10) {
            return -2;
        }
        return i16;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ int m24859i(C4722e c4722e, C4755z c4755z, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m24858h(c4722e, c4755z, z10);
    }
}
