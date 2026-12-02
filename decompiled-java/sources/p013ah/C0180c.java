package p013ah;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Map;
import p531wg.C12582a;
import p531wg.C12586e;
import p531wg.EnumC12584c;
import p561xg.C12843a;
import p561xg.C12845c;
import p622zg.C13853c;
import p622zg.EnumC13851a;
import p622zg.EnumC13852b;
import vg.C12105c;
import vg.EnumC12104b;

/* JADX INFO: renamed from: ah.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C0180c {

    /* JADX INFO: renamed from: a */
    public static final int[] f532a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b */
    public static final Charset f533b = StandardCharsets.ISO_8859_1;

    /* JADX INFO: renamed from: ah.c$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f534a;

        static {
            int[] iArr = new int[EnumC13852b.values().length];
            f534a = iArr;
            try {
                iArr[EnumC13852b.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f534a[EnumC13852b.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f534a[EnumC13852b.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f534a[EnumC13852b.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m515a(String str, C12582a c12582a, Charset charset) {
        for (byte b : str.getBytes(charset)) {
            c12582a.m48161c(b, 8);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m516b(CharSequence charSequence, C12582a c12582a) throws C12105c {
        int length = charSequence.length();
        int i10 = 0;
        while (i10 < length) {
            int iM530p = m530p(charSequence.charAt(i10));
            if (iM530p == -1) {
                throw new C12105c();
            }
            int i11 = i10 + 1;
            if (i11 < length) {
                int iM530p2 = m530p(charSequence.charAt(i11));
                if (iM530p2 == -1) {
                    throw new C12105c();
                }
                c12582a.m48161c((iM530p * 45) + iM530p2, 11);
                i10 += 2;
            } else {
                c12582a.m48161c(iM530p, 6);
                i10 = i11;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m517c(String str, EnumC13852b enumC13852b, C12582a c12582a, Charset charset) {
        int i10 = a.f534a[enumC13852b.ordinal()];
        if (i10 == 1) {
            m522h(str, c12582a);
            return;
        }
        if (i10 == 2) {
            m516b(str, c12582a);
            return;
        }
        if (i10 == 3) {
            m515a(str, c12582a, charset);
        } else {
            if (i10 == 4) {
                m519e(str, c12582a);
                return;
            }
            throw new C12105c("Invalid mode: " + enumC13852b);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m518d(EnumC12584c enumC12584c, C12582a c12582a) {
        c12582a.m48161c(EnumC13852b.ECI.m52427a(), 4);
        c12582a.m48161c(enumC12584c.m48176c(), 8);
    }

    /* JADX INFO: renamed from: e */
    public static void m519e(String str, C12582a c12582a) throws C12105c {
        int i10;
        Charset charset = C12586e.f45996b;
        if (charset == null) {
            throw new C12105c("SJIS Charset not supported on this platform");
        }
        byte[] bytes = str.getBytes(charset);
        if (bytes.length % 2 != 0) {
            throw new C12105c("Kanji byte size not even");
        }
        int length = bytes.length - 1;
        for (int i11 = 0; i11 < length; i11 += 2) {
            int i12 = ((bytes[i11] & 255) << 8) | (bytes[i11 + 1] & 255);
            int i13 = 33088;
            if (i12 >= 33088 && i12 <= 40956) {
                i10 = i12 - i13;
            } else if (i12 < 57408 || i12 > 60351) {
                i10 = -1;
            } else {
                i13 = 49472;
                i10 = i12 - i13;
            }
            if (i10 == -1) {
                throw new C12105c("Invalid byte sequence");
            }
            c12582a.m48161c(((i10 >> 8) * 192) + (i10 & 255), 13);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m520f(int i10, C13853c c13853c, EnumC13852b enumC13852b, C12582a c12582a) throws C12105c {
        int iM52428b = enumC13852b.m52428b(c13853c);
        int i11 = 1 << iM52428b;
        if (i10 < i11) {
            c12582a.m48161c(i10, iM52428b);
            return;
        }
        throw new C12105c(i10 + " is bigger than " + (i11 - 1));
    }

    /* JADX INFO: renamed from: g */
    public static void m521g(EnumC13852b enumC13852b, C12582a c12582a) {
        c12582a.m48161c(enumC13852b.m52427a(), 4);
    }

    /* JADX INFO: renamed from: h */
    public static void m522h(CharSequence charSequence, C12582a c12582a) {
        int length = charSequence.length();
        int i10 = 0;
        while (i10 < length) {
            int iCharAt = charSequence.charAt(i10) - '0';
            int i11 = i10 + 2;
            if (i11 < length) {
                c12582a.m48161c((iCharAt * 100) + ((charSequence.charAt(i10 + 1) - '0') * 10) + (charSequence.charAt(i11) - '0'), 10);
                i10 += 3;
            } else {
                i10++;
                if (i10 < length) {
                    c12582a.m48161c((iCharAt * 10) + (charSequence.charAt(i10) - '0'), 7);
                    i10 = i11;
                } else {
                    c12582a.m48161c(iCharAt, 4);
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m523i(EnumC13852b enumC13852b, C12582a c12582a, C12582a c12582a2, C13853c c13853c) {
        return c12582a.m48165k() + enumC13852b.m52428b(c13853c) + c12582a2.m48165k();
    }

    /* JADX INFO: renamed from: j */
    public static int m524j(C0179b c0179b) {
        return C0181d.m537a(c0179b) + C0181d.m539c(c0179b) + C0181d.m540d(c0179b) + C0181d.m541e(c0179b);
    }

    /* JADX INFO: renamed from: k */
    public static int m525k(C12582a c12582a, EnumC13851a enumC13851a, C13853c c13853c, C0179b c0179b) throws C12105c {
        int i10 = Integer.MAX_VALUE;
        int i11 = -1;
        for (int i12 = 0; i12 < 8; i12++) {
            C0182e.m545a(c12582a, enumC13851a, c13853c, i12, c0179b);
            int iM524j = m524j(c0179b);
            if (iM524j < i10) {
                i11 = i12;
                i10 = iM524j;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: l */
    public static EnumC13852b m526l(String str, Charset charset) {
        Charset charset2 = C12586e.f45996b;
        if (charset2 != null && charset2.equals(charset) && m533s(str)) {
            return EnumC13852b.KANJI;
        }
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z11 = true;
            } else {
                if (m530p(cCharAt) == -1) {
                    return EnumC13852b.BYTE;
                }
                z10 = true;
            }
        }
        if (z10) {
            return EnumC13852b.ALPHANUMERIC;
        }
        return z11 ? EnumC13852b.NUMERIC : EnumC13852b.BYTE;
    }

    /* JADX INFO: renamed from: m */
    public static C13853c m527m(int i10, EnumC13851a enumC13851a) throws C12105c {
        for (int i11 = 1; i11 <= 40; i11++) {
            C13853c c13853cM52430e = C13853c.m52430e(i11);
            if (m536v(i10, c13853cM52430e, enumC13851a)) {
                return c13853cM52430e;
            }
        }
        throw new C12105c("Data too big");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:59:0x013d  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    /* JADX INFO: renamed from: n */
    public static C0184g m528n(String str, EnumC13851a enumC13851a, Map<EnumC12104b, ?> map) throws C12105c {
        boolean z10;
        boolean z11;
        C13853c c13853cM534t;
        EnumC13852b enumC13852b;
        C13853c c13853cM590e;
        C12582a c12582a;
        EnumC12584c enumC12584cM48174a;
        int iM525k;
        boolean z12 = false;
        if (map != null) {
            EnumC12104b enumC12104b = EnumC12104b.GS1_FORMAT;
            if (map.containsKey(enumC12104b) && Boolean.parseBoolean(map.get(enumC12104b).toString())) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (map != null) {
            EnumC12104b enumC12104b2 = EnumC12104b.QR_COMPACT;
            if (map.containsKey(enumC12104b2) && Boolean.parseBoolean(map.get(enumC12104b2).toString())) {
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            z11 = false;
        }
        Charset charsetForName = f533b;
        if (map != null && map.containsKey(EnumC12104b.CHARACTER_SET)) {
            z12 = true;
        }
        if (z12) {
            try {
                charsetForName = Charset.forName(map.get(EnumC12104b.CHARACTER_SET).toString());
            } catch (UnsupportedCharsetException unused) {
            }
        }
        if (z11) {
            enumC13852b = EnumC13852b.BYTE;
            if (charsetForName.equals(f533b)) {
                charsetForName = null;
            }
            C0183f.c cVarM568h = C0183f.m568h(str, null, charsetForName, z10, enumC13851a);
            c12582a = new C12582a();
            cVarM568h.m587b(c12582a);
            c13853cM590e = cVarM568h.m590e();
        } else {
            EnumC13852b enumC13852bM526l = m526l(str, charsetForName);
            C12582a c12582a2 = new C12582a();
            EnumC13852b enumC13852b2 = EnumC13852b.BYTE;
            if (enumC13852bM526l == enumC13852b2 && z12 && (enumC12584cM48174a = EnumC12584c.m48174a(charsetForName)) != null) {
                m518d(enumC12584cM48174a, c12582a2);
            }
            if (z10) {
                m521g(EnumC13852b.FNC1_FIRST_POSITION, c12582a2);
            }
            m521g(enumC13852bM526l, c12582a2);
            C12582a c12582a3 = new C12582a();
            m517c(str, enumC13852bM526l, c12582a3, charsetForName);
            if (map != null) {
                EnumC12104b enumC12104b3 = EnumC12104b.QR_VERSION;
                if (map.containsKey(enumC12104b3)) {
                    c13853cM534t = C13853c.m52430e(Integer.parseInt(map.get(enumC12104b3).toString()));
                    if (!m536v(m523i(enumC13852bM526l, c12582a2, c12582a3, c13853cM534t), c13853cM534t, enumC13851a)) {
                        throw new C12105c("Data too big for requested version");
                    }
                } else {
                    c13853cM534t = m534t(enumC13851a, enumC13852bM526l, c12582a2, c12582a3);
                }
            } else {
                c13853cM534t = m534t(enumC13851a, enumC13852bM526l, c12582a2, c12582a3);
            }
            C12582a c12582a4 = new C12582a();
            c12582a4.m48160b(c12582a2);
            m520f(enumC13852bM526l == enumC13852b2 ? c12582a3.m48166l() : str.length(), c13853cM534t, enumC13852bM526l, c12582a4);
            c12582a4.m48160b(c12582a3);
            enumC13852b = enumC13852bM526l;
            c13853cM590e = c13853cM534t;
            c12582a = c12582a4;
        }
        C13853c.b bVarM52432c = c13853cM590e.m52432c(enumC13851a);
        int iM52433d = c13853cM590e.m52433d() - bVarM52432c.m52440d();
        m535u(iM52433d, c12582a);
        C12582a c12582aM532r = m532r(c12582a, c13853cM590e.m52433d(), iM52433d, bVarM52432c.m52439c());
        C0184g c0184g = new C0184g();
        c0184g.m600c(enumC13851a);
        c0184g.m603f(enumC13852b);
        c0184g.m604g(c13853cM590e);
        int iM52431b = c13853cM590e.m52431b();
        C0179b c0179b = new C0179b(iM52431b, iM52431b);
        if (map != null) {
            EnumC12104b enumC12104b4 = EnumC12104b.QR_MASK_PATTERN;
            if (map.containsKey(enumC12104b4)) {
                iM525k = Integer.parseInt(map.get(enumC12104b4).toString());
                if (!C0184g.m598b(iM525k)) {
                    iM525k = -1;
                }
            } else {
                iM525k = -1;
            }
        } else {
            iM525k = -1;
        }
        if (iM525k == -1) {
            iM525k = m525k(c12582aM532r, enumC13851a, c13853cM590e, c0179b);
        }
        c0184g.m601d(iM525k);
        C0182e.m545a(c12582aM532r, enumC13851a, c13853cM590e, iM525k, c0179b);
        c0184g.m602e(c0179b);
        return c0184g;
    }

    /* JADX INFO: renamed from: o */
    public static byte[] m529o(byte[] bArr, int i10) {
        int length = bArr.length;
        int[] iArr = new int[length + i10];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = bArr[i11] & 255;
        }
        new C12845c(C12843a.f47095l).m49177b(iArr, i10);
        byte[] bArr2 = new byte[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            bArr2[i12] = (byte) iArr[length + i12];
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: p */
    public static int m530p(int i10) {
        int[] iArr = f532a;
        if (i10 < iArr.length) {
            return iArr[i10];
        }
        return -1;
    }

    /* JADX INFO: renamed from: q */
    public static void m531q(int i10, int i11, int i12, int i13, int[] iArr, int[] iArr2) throws C12105c {
        if (i13 >= i12) {
            throw new C12105c("Block ID too large");
        }
        int i14 = i10 % i12;
        int i15 = i12 - i14;
        int i16 = i10 / i12;
        int i17 = i16 + 1;
        int i18 = i11 / i12;
        int i19 = i18 + 1;
        int i20 = i16 - i18;
        int i21 = i17 - i19;
        if (i20 != i21) {
            throw new C12105c("EC bytes mismatch");
        }
        if (i12 != i15 + i14) {
            throw new C12105c("RS blocks mismatch");
        }
        if (i10 != ((i18 + i20) * i15) + ((i19 + i21) * i14)) {
            throw new C12105c("Total bytes mismatch");
        }
        if (i13 < i15) {
            iArr[0] = i18;
            iArr2[0] = i20;
        } else {
            iArr[0] = i19;
            iArr2[0] = i21;
        }
    }

    /* JADX INFO: renamed from: r */
    public static C12582a m532r(C12582a c12582a, int i10, int i11, int i12) throws C12105c {
        if (c12582a.m48166l() != i11) {
            throw new C12105c("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i12);
        int i13 = 0;
        int i14 = 0;
        int iMax = 0;
        int iMax2 = 0;
        while (i13 < i12) {
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            int i15 = i10;
            int i16 = i11;
            int i17 = i12;
            m531q(i15, i16, i17, i13, iArr, iArr2);
            int i18 = iArr[0];
            byte[] bArr = new byte[i18];
            c12582a.m48167p(i14 * 8, bArr, 0, i18);
            byte[] bArrM529o = m529o(bArr, iArr2[0]);
            arrayList.add(new C0178a(bArr, bArrM529o));
            iMax = Math.max(iMax, i18);
            iMax2 = Math.max(iMax2, bArrM529o.length);
            i14 += iArr[0];
            i13++;
            i10 = i15;
            i11 = i16;
            i12 = i17;
        }
        int i19 = i10;
        if (i11 != i14) {
            throw new C12105c("Data bytes does not match offset");
        }
        C12582a c12582a2 = new C12582a();
        for (int i20 = 0; i20 < iMax; i20++) {
            int size = arrayList.size();
            int i21 = 0;
            while (i21 < size) {
                Object obj = arrayList.get(i21);
                i21++;
                byte[] bArrM506a = ((C0178a) obj).m506a();
                if (i20 < bArrM506a.length) {
                    c12582a2.m48161c(bArrM506a[i20], 8);
                }
            }
        }
        for (int i22 = 0; i22 < iMax2; i22++) {
            int size2 = arrayList.size();
            int i23 = 0;
            while (i23 < size2) {
                Object obj2 = arrayList.get(i23);
                i23++;
                byte[] bArrM507b = ((C0178a) obj2).m507b();
                if (i22 < bArrM507b.length) {
                    c12582a2.m48161c(bArrM507b[i22], 8);
                }
            }
        }
        if (i19 == c12582a2.m48166l()) {
            return c12582a2;
        }
        throw new C12105c("Interleaving error: " + i19 + " and " + c12582a2.m48166l() + " differ.");
    }

    /* JADX INFO: renamed from: s */
    public static boolean m533s(String str) {
        byte[] bytes = str.getBytes(C12586e.f45996b);
        int length = bytes.length;
        if (length % 2 != 0) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10 += 2) {
            int i11 = bytes[i10] & 255;
            if ((i11 < 129 || i11 > 159) && (i11 < 224 || i11 > 235)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public static C13853c m534t(EnumC13851a enumC13851a, EnumC13852b enumC13852b, C12582a c12582a, C12582a c12582a2) {
        return m527m(m523i(enumC13852b, c12582a, c12582a2, m527m(m523i(enumC13852b, c12582a, c12582a2, C13853c.m52430e(1)), enumC13851a)), enumC13851a);
    }

    /* JADX INFO: renamed from: u */
    public static void m535u(int i10, C12582a c12582a) throws C12105c {
        int i11 = i10 * 8;
        if (c12582a.m48165k() > i11) {
            throw new C12105c("data bits cannot fit in the QR Code" + c12582a.m48165k() + " > " + i11);
        }
        for (int i12 = 0; i12 < 4 && c12582a.m48165k() < i11; i12++) {
            c12582a.m48159a(false);
        }
        int iM48165k = c12582a.m48165k() & 7;
        if (iM48165k > 0) {
            while (iM48165k < 8) {
                c12582a.m48159a(false);
                iM48165k++;
            }
        }
        int iM48166l = i10 - c12582a.m48166l();
        for (int i13 = 0; i13 < iM48166l; i13++) {
            c12582a.m48161c((i13 & 1) == 0 ? 236 : 17, 8);
        }
        if (c12582a.m48165k() != i11) {
            throw new C12105c("Bits size does not equal capacity");
        }
    }

    /* JADX INFO: renamed from: v */
    public static boolean m536v(int i10, C13853c c13853c, EnumC13851a enumC13851a) {
        return c13853c.m52433d() - c13853c.m52432c(enumC13851a).m52440d() >= (i10 + 7) / 8;
    }
}
