package p317nv;

import com.github.luben.zstd.BuildConfig;
import java.io.EOFException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4722e;
import p545wv.C12710b;
import p545wv.C12712d;
import p638kotlin.Metadata;
import p638kotlin.collections.C7212l;
import p638kotlin.collections.C7214m;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;
import p638kotlin.text.C7318x;
import p638kotlin.text.Regex;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: nv.l */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a7\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0015\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0017\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0017\u0010\u0012\u001a\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u001a\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001b\u0010\u0019\"\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u001d¨\u0006\u001f"}, m29992d2 = {BuildConfig.FLAVOR, BuildConfig.FLAVOR, "a", "(Ljava/lang/String;)Z", "d", "c", "input", BuildConfig.FLAVOR, "pos", "limit", BuildConfig.FLAVOR, "f", "(Ljava/lang/String;II)[B", "address", "addressOffset", "e", "(Ljava/lang/String;II[BI)Z", "i", "([B)Ljava/lang/String;", "b", "([B)[B", "j", "([B)Z", "h", "k", "(Ljava/lang/String;)Ljava/lang/String;", "host", "g", "Lkotlin/text/Regex;", "Lkotlin/text/Regex;", "VERIFY_AS_IP_ADDRESS", "okhttp"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9054l {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final Regex f34468a = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    /* JADX INFO: renamed from: a */
    public static final boolean m36973a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return f34468a.m30443f(str);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final byte[] m36974b(@NotNull byte[] address) {
        Intrinsics.checkNotNullParameter(address, "address");
        return m36982j(address) ? C7214m.m30184d0(address, C7285d.m30422q(12, 16)) : address;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m36975c(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (Intrinsics.m30304f(cCharAt, 31) <= 0 || Intrinsics.m30304f(cCharAt, 127) >= 0 || StringsKt.m30506m0(" #%/:?@[\\]", cCharAt, 0, false, 6, null) != -1) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m36976d(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length();
        if (1 <= length && length < 254) {
            int i10 = 0;
            while (true) {
                String str2 = str;
                int iM0 = StringsKt.m30506m0(str2, '.', i10, false, 4, null);
                int length2 = iM0 == -1 ? str2.length() - i10 : iM0 - i10;
                if (1 <= length2 && length2 < 64) {
                    if (iM0 == -1 || iM0 == str2.length() - 1) {
                        break;
                    }
                    i10 = iM0 + 1;
                    str = str2;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m36977e(@NotNull String input, int i10, int i11, @NotNull byte[] address, int i12) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(address, "address");
        int i13 = i12;
        while (i10 < i11) {
            if (i13 == address.length) {
                return false;
            }
            if (i13 != i12) {
                if (input.charAt(i10) != '.') {
                    return false;
                }
                i10++;
            }
            int i14 = i10;
            int i15 = 0;
            while (i14 < i11) {
                char cCharAt = input.charAt(i14);
                if (Intrinsics.m30304f(cCharAt, 48) < 0 || Intrinsics.m30304f(cCharAt, 57) > 0) {
                    break;
                }
                if ((i15 == 0 && i10 != i14) || (i15 = ((i15 * 10) + cCharAt) - 48) > 255) {
                    return false;
                }
                i14++;
            }
            if (i14 - i10 == 0) {
                return false;
            }
            address[i13] = (byte) i15;
            i13++;
            i10 = i14;
        }
        return i13 == i12 + 4;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0075 A[LOOP:1: B:30:0x0069->B:33:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x007b A[EDGE_INSN: B:53:0x007b->B:34:0x007b BREAK  A[LOOP:1: B:30:0x0069->B:33:0x0075], SYNTHETIC] */
    @Nullable
    /* JADX INFO: renamed from: f */
    public static final byte[] m36978f(@NotNull String input, int i10, int i11) {
        int i12;
        int i13;
        int iM37018z;
        input = input;
        Intrinsics.checkNotNullParameter(input, "input");
        byte[] bArr = new byte[16];
        int i14 = i10;
        int i15 = 0;
        int i16 = -1;
        int i17 = -1;
        while (i14 < i11) {
            if (i15 == 16) {
                return null;
            }
            int i18 = i14 + 2;
            if (i18 <= i11 && C7318x.m30636S(input, "::", i14, false, 4, null)) {
                if (i16 != -1) {
                    return null;
                }
                i15 += 2;
                if (i18 == i11) {
                    i16 = i15;
                    break;
                }
                i16 = i15;
                i17 = i18;
                i12 = 0;
                i14 = i17;
                while (i14 < i11) {
                    iM37018z = C9056n.m37018z(input.charAt(i14));
                    if (iM37018z != -1) {
                        break;
                        break;
                    }
                    i12 = (i12 << 4) + iM37018z;
                    i14++;
                }
                i13 = i14 - i17;
                if (i13 != 0) {
                }
                return null;
            }
            if (i15 != 0) {
                if (!C7318x.m30636S(input, ":", i14, false, 4, null)) {
                    if (!C7318x.m30636S(input, ".", i14, false, 4, null) || !m36977e(input, i17, i11, bArr, i15 - 2)) {
                        return null;
                    }
                    i15 += 2;
                    break;
                }
                i14++;
            }
            i17 = i14;
            i12 = 0;
            i14 = i17;
            while (i14 < i11) {
                iM37018z = C9056n.m37018z(input.charAt(i14));
                if (iM37018z != -1) {
                    break;
                }
                i12 = (i12 << 4) + iM37018z;
                i14++;
            }
            i13 = i14 - i17;
            if (i13 != 0 || i13 > 4) {
                return null;
            }
            int i19 = i15 + 1;
            bArr[i15] = (byte) ((i12 >>> 8) & 255);
            i15 += 2;
            bArr[i19] = (byte) (i12 & 255);
        }
        if (i15 != 16) {
            if (i16 == -1) {
                return null;
            }
            C7212l.m30134f(bArr, bArr, 16 - (i15 - i16), i16, i15);
            C7212l.m30143o(bArr, (byte) 0, i16, (16 - i15) + i16);
        }
        return bArr;
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public static final String m36979g(@NotNull String host) throws EOFException {
        Intrinsics.checkNotNullParameter(host, "host");
        C4722e c4722eMo22363D0 = new C4722e().mo22363D0(host);
        C4722e c4722e = new C4722e();
        while (!c4722eMo22363D0.mo22391c2()) {
            if (!C12710b.m48426a().m48425c(c4722eMo22363D0.mo22365E2(), c4722e)) {
                return null;
            }
        }
        c4722eMo22363D0.mo22363D0(C9055m.m36984a(c4722e.mo22381V2()));
        C12712d c12712d = C12712d.f46268a;
        String strM48430c = c12712d.m48430c(c4722eMo22363D0.mo22381V2());
        if (strM48430c != null && Intrinsics.m30301c(strM48430c, C9055m.m36984a(strM48430c))) {
            return c12712d.m48432e(strM48430c);
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public static final String m36980h(@NotNull byte[] address) {
        Intrinsics.checkNotNullParameter(address, "address");
        if (address.length == 4) {
            return new C4722e().mo22360A1(C9056n.m36994b(address[0], 255)).writeByte(46).mo22360A1(C9056n.m36994b(address[1], 255)).writeByte(46).mo22360A1(C9056n.m36994b(address[2], 255)).writeByte(46).mo22360A1(C9056n.m36994b(address[3], 255)).mo22381V2();
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public static final String m36981i(@NotNull byte[] address) {
        Intrinsics.checkNotNullParameter(address, "address");
        int i10 = -1;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < address.length) {
            int i14 = i12;
            while (i14 < 16 && address[i14] == 0 && address[i14 + 1] == 0) {
                i14 += 2;
            }
            int i15 = i14 - i12;
            if (i15 > i13 && i15 >= 4) {
                i10 = i12;
                i13 = i15;
            }
            i12 = i14 + 2;
        }
        C4722e c4722e = new C4722e();
        while (i11 < address.length) {
            if (i11 == i10) {
                c4722e.writeByte(58);
                i11 += i13;
                if (i11 == 16) {
                    c4722e.writeByte(58);
                }
            } else {
                if (i11 > 0) {
                    c4722e.writeByte(58);
                }
                c4722e.mo22368H2((C9056n.m36994b(address[i11], 255) << 8) | C9056n.m36994b(address[i11 + 1], 255));
                i11 += 2;
            }
        }
        return c4722e.mo22381V2();
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m36982j(byte[] bArr) {
        if (bArr.length != 16) {
            return false;
        }
        for (int i10 = 0; i10 < 10; i10++) {
            if (bArr[i10] != 0) {
                return false;
            }
        }
        return bArr[10] == -1 && bArr[11] == -1;
    }

    @Nullable
    /* JADX INFO: renamed from: k */
    public static final String m36983k(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (!StringsKt.m30482a0(str, ":", false, 2, null)) {
            String strM36979g = m36979g(str);
            if (strM36979g == null || strM36979g.length() == 0 || m36975c(strM36979g) || m36976d(strM36979g)) {
                return null;
            }
            return strM36979g;
        }
        byte[] bArrM36978f = (C7318x.m30637T(str, "[", false, 2, null) && C7318x.m30621D(str, "]", false, 2, null)) ? m36978f(str, 1, str.length() - 1) : m36978f(str, 0, str.length());
        if (bArrM36978f == null) {
            return null;
        }
        byte[] bArrM36974b = m36974b(bArrM36978f);
        if (bArrM36974b.length == 16) {
            return m36981i(bArrM36974b);
        }
        if (bArrM36974b.length == 4) {
            return m36980h(bArrM36974b);
        }
        throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
    }
}
