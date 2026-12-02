package ke;

import java.util.Arrays;
import je.C6862j;

/* JADX INFO: renamed from: ke.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C7130k {
    /* JADX INFO: renamed from: a */
    public static Object m29758a(int i10) {
        if (i10 >= 2 && i10 <= 1073741824 && Integer.highestOneBit(i10) == i10) {
            if (i10 <= 256) {
                return new byte[i10];
            }
            return i10 <= 65536 ? new short[i10] : new int[i10];
        }
        StringBuilder sb2 = new StringBuilder(52);
        sb2.append("must be power of 2 between 2^1 and 2^30: ");
        sb2.append(i10);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: b */
    public static int m29759b(int i10, int i11) {
        return i10 & (~i11);
    }

    /* JADX INFO: renamed from: c */
    public static int m29760c(int i10, int i11) {
        return i10 & i11;
    }

    /* JADX INFO: renamed from: d */
    public static int m29761d(int i10, int i11, int i12) {
        return (i10 & (~i12)) | (i11 & i12);
    }

    /* JADX INFO: renamed from: e */
    public static int m29762e(int i10) {
        return (i10 < 32 ? 4 : 2) * (i10 + 1);
    }

    /* JADX INFO: renamed from: f */
    public static int m29763f(Object obj, Object obj2, int i10, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iM29791c = C7140p.m29791c(obj);
        int i11 = iM29791c & i10;
        int iM29765h = m29765h(obj3, i11);
        if (iM29765h == 0) {
            return -1;
        }
        int iM29759b = m29759b(iM29791c, i10);
        int i12 = -1;
        while (true) {
            int i13 = iM29765h - 1;
            int i14 = iArr[i13];
            if (m29759b(i14, i10) == iM29759b && C6862j.m28848a(obj, objArr[i13]) && (objArr2 == null || C6862j.m28848a(obj2, objArr2[i13]))) {
                int iM29760c = m29760c(i14, i10);
                if (i12 == -1) {
                    m29766i(obj3, i11, iM29760c);
                    return i13;
                }
                iArr[i12] = m29761d(iArr[i12], iM29760c, i10);
                return i13;
            }
            int iM29760c2 = m29760c(i14, i10);
            if (iM29760c2 == 0) {
                return -1;
            }
            i12 = i13;
            iM29765h = iM29760c2;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m29764g(Object obj) {
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m29765h(Object obj, int i10) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i10] & 255;
        }
        return obj instanceof short[] ? ((short[]) obj)[i10] & 65535 : ((int[]) obj)[i10];
    }

    /* JADX INFO: renamed from: i */
    public static void m29766i(Object obj, int i10, int i11) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i10] = (byte) i11;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i10] = (short) i11;
        } else {
            ((int[]) obj)[i10] = i11;
        }
    }

    /* JADX INFO: renamed from: j */
    public static int m29767j(int i10) {
        return Math.max(4, C7140p.m29789a(i10 + 1, 1.0d));
    }
}
