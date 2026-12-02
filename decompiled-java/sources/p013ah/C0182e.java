package p013ah;

import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import p531wg.C12582a;
import p622zg.C13853c;
import p622zg.EnumC13851a;
import vg.C12105c;

/* JADX INFO: renamed from: ah.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C0182e {

    /* JADX INFO: renamed from: a */
    public static final int[][] f535a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: b */
    public static final int[][] f536b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: c */
    public static final int[][] f537c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, MlKitException.MODEL_HASH_MISMATCH, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, MlKitException.MODEL_HASH_MISMATCH, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, MlKitException.MODEL_HASH_MISMATCH, 126, 150}, new int[]{6, 24, 50, 76, MlKitException.MODEL_HASH_MISMATCH, Barcode.FORMAT_ITF, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};

    /* JADX INFO: renamed from: d */
    public static final int[][] f538d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* JADX INFO: renamed from: a */
    public static void m545a(C12582a c12582a, EnumC13851a enumC13851a, C13853c c13853c, int i10, C0179b c0179b) throws C12105c {
        m547c(c0179b);
        m548d(c13853c, c0179b);
        m556l(enumC13851a, i10, c0179b);
        m563s(c13853c, c0179b);
        m550f(c12582a, i10, c0179b);
    }

    /* JADX INFO: renamed from: b */
    public static int m546b(int i10, int i11) {
        if (i11 == 0) {
            throw new IllegalArgumentException("0 polynomial");
        }
        int iM558n = m558n(i11);
        int iM558n2 = i10 << (iM558n - 1);
        while (m558n(iM558n2) >= iM558n) {
            iM558n2 ^= i11 << (m558n(iM558n2) - iM558n);
        }
        return iM558n2;
    }

    /* JADX INFO: renamed from: c */
    public static void m547c(C0179b c0179b) {
        c0179b.m508a((byte) -1);
    }

    /* JADX INFO: renamed from: d */
    public static void m548d(C13853c c13853c, C0179b c0179b) throws C12105c {
        m554j(c0179b);
        m549e(c0179b);
        m562r(c13853c, c0179b);
        m555k(c0179b);
    }

    /* JADX INFO: renamed from: e */
    public static void m549e(C0179b c0179b) throws C12105c {
        if (c0179b.m509b(8, c0179b.m511d() - 8) == 0) {
            throw new C12105c();
        }
        c0179b.m513f(8, c0179b.m511d() - 8, 1);
    }

    /* JADX INFO: renamed from: f */
    public static void m550f(C12582a c12582a, int i10, C0179b c0179b) throws C12105c {
        boolean zM48164i;
        int iM512e = c0179b.m512e() - 1;
        int iM511d = c0179b.m511d() - 1;
        int i11 = 0;
        int i12 = -1;
        while (iM512e > 0) {
            if (iM512e == 6) {
                iM512e--;
            }
            while (iM511d >= 0 && iM511d < c0179b.m511d()) {
                for (int i13 = 0; i13 < 2; i13++) {
                    int i14 = iM512e - i13;
                    if (m559o(c0179b.m509b(i14, iM511d))) {
                        if (i11 < c12582a.m48165k()) {
                            zM48164i = c12582a.m48164i(i11);
                            i11++;
                        } else {
                            zM48164i = false;
                        }
                        if (i10 != -1 && C0181d.m542f(i10, i14, iM511d)) {
                            zM48164i = !zM48164i;
                        }
                        c0179b.m514g(i14, iM511d, zM48164i);
                    }
                }
                iM511d += i12;
            }
            i12 = -i12;
            iM511d += i12;
            iM512e -= 2;
        }
        if (i11 == c12582a.m48165k()) {
            return;
        }
        throw new C12105c("Not all bits consumed: " + i11 + '/' + c12582a.m48165k());
    }

    /* JADX INFO: renamed from: g */
    public static void m551g(int i10, int i11, C0179b c0179b) throws C12105c {
        for (int i12 = 0; i12 < 8; i12++) {
            int i13 = i10 + i12;
            if (!m559o(c0179b.m509b(i13, i11))) {
                throw new C12105c();
            }
            c0179b.m513f(i13, i11, 0);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m552h(int i10, int i11, C0179b c0179b) {
        for (int i12 = 0; i12 < 5; i12++) {
            int[] iArr = f536b[i12];
            for (int i13 = 0; i13 < 5; i13++) {
                c0179b.m513f(i10 + i13, i11 + i12, iArr[i13]);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m553i(int i10, int i11, C0179b c0179b) {
        for (int i12 = 0; i12 < 7; i12++) {
            int[] iArr = f535a[i12];
            for (int i13 = 0; i13 < 7; i13++) {
                c0179b.m513f(i10 + i13, i11 + i12, iArr[i13]);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m554j(C0179b c0179b) throws C12105c {
        int length = f535a[0].length;
        m553i(0, 0, c0179b);
        m553i(c0179b.m512e() - length, 0, c0179b);
        m553i(0, c0179b.m512e() - length, c0179b);
        m551g(0, 7, c0179b);
        m551g(c0179b.m512e() - 8, 7, c0179b);
        m551g(0, c0179b.m512e() - 8, c0179b);
        m557m(7, 0, c0179b);
        m557m(c0179b.m511d() - 8, 0, c0179b);
        m557m(7, c0179b.m511d() - 7, c0179b);
    }

    /* JADX INFO: renamed from: k */
    public static void m555k(C0179b c0179b) {
        int i10 = 8;
        while (i10 < c0179b.m512e() - 8) {
            int i11 = i10 + 1;
            int i12 = i11 % 2;
            if (m559o(c0179b.m509b(i10, 6))) {
                c0179b.m513f(i10, 6, i12);
            }
            if (m559o(c0179b.m509b(6, i10))) {
                c0179b.m513f(6, i10, i12);
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m556l(EnumC13851a enumC13851a, int i10, C0179b c0179b) throws C12105c {
        int iM511d;
        C12582a c12582a = new C12582a();
        m560p(enumC13851a, i10, c12582a);
        for (int i11 = 0; i11 < c12582a.m48165k(); i11++) {
            boolean zM48164i = c12582a.m48164i((c12582a.m48165k() - 1) - i11);
            int[] iArr = f538d[i11];
            c0179b.m514g(iArr[0], iArr[1], zM48164i);
            int iM512e = 8;
            if (i11 < 8) {
                iM511d = 8;
                iM512e = (c0179b.m512e() - i11) - 1;
            } else {
                iM511d = (c0179b.m511d() - 7) + (i11 - 8);
            }
            c0179b.m514g(iM512e, iM511d, zM48164i);
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m557m(int i10, int i11, C0179b c0179b) throws C12105c {
        for (int i12 = 0; i12 < 7; i12++) {
            int i13 = i11 + i12;
            if (!m559o(c0179b.m509b(i10, i13))) {
                throw new C12105c();
            }
            c0179b.m513f(i10, i13, 0);
        }
    }

    /* JADX INFO: renamed from: n */
    public static int m558n(int i10) {
        return 32 - Integer.numberOfLeadingZeros(i10);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m559o(int i10) {
        return i10 == -1;
    }

    /* JADX INFO: renamed from: p */
    public static void m560p(EnumC13851a enumC13851a, int i10, C12582a c12582a) throws C12105c {
        if (!C0184g.m598b(i10)) {
            throw new C12105c("Invalid mask pattern");
        }
        int iM52426a = (enumC13851a.m52426a() << 3) | i10;
        c12582a.m48161c(iM52426a, 5);
        c12582a.m48161c(m546b(iM52426a, 1335), 10);
        C12582a c12582a2 = new C12582a();
        c12582a2.m48161c(21522, 15);
        c12582a.m48168q(c12582a2);
        if (c12582a.m48165k() == 15) {
            return;
        }
        throw new C12105c("should not happen but we got: " + c12582a.m48165k());
    }

    /* JADX INFO: renamed from: q */
    public static void m561q(C13853c c13853c, C12582a c12582a) throws C12105c {
        c12582a.m48161c(c13853c.m52434f(), 6);
        c12582a.m48161c(m546b(c13853c.m52434f(), 7973), 12);
        if (c12582a.m48165k() == 18) {
            return;
        }
        throw new C12105c("should not happen but we got: " + c12582a.m48165k());
    }

    /* JADX INFO: renamed from: r */
    public static void m562r(C13853c c13853c, C0179b c0179b) {
        if (c13853c.m52434f() < 2) {
            return;
        }
        int[] iArr = f537c[c13853c.m52434f() - 1];
        for (int i10 : iArr) {
            if (i10 >= 0) {
                for (int i11 : iArr) {
                    if (i11 >= 0 && m559o(c0179b.m509b(i11, i10))) {
                        m552h(i11 - 2, i10 - 2, c0179b);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m563s(C13853c c13853c, C0179b c0179b) throws C12105c {
        if (c13853c.m52434f() < 7) {
            return;
        }
        C12582a c12582a = new C12582a();
        m561q(c13853c, c12582a);
        int i10 = 17;
        for (int i11 = 0; i11 < 6; i11++) {
            for (int i12 = 0; i12 < 3; i12++) {
                boolean zM48164i = c12582a.m48164i(i10);
                i10--;
                c0179b.m514g(i11, (c0179b.m511d() - 11) + i12, zM48164i);
                c0179b.m514g((c0179b.m511d() - 11) + i12, i11, zM48164i);
            }
        }
    }
}
