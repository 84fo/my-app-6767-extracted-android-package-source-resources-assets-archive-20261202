package p128fb;

/* JADX INFO: renamed from: fb.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5078n0 {
    /* JADX INFO: renamed from: a */
    public static int m23996a(int i10, int i11, String str) {
        String strM24006a;
        if (i10 >= 0 && i10 < i11) {
            return i10;
        }
        if (i10 < 0) {
            strM24006a = C5090p0.m24006a("%s (%s) must not be negative", "index", Integer.valueOf(i10));
        } else {
            if (i11 < 0) {
                throw new IllegalArgumentException("negative size: " + i11);
            }
            strM24006a = C5090p0.m24006a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IndexOutOfBoundsException(strM24006a);
    }

    /* JADX INFO: renamed from: b */
    public static int m23997b(int i10, int i11, String str) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(m24002g(i10, i11, "index"));
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static void m23998c(boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m23999d(boolean z10, String str, char c10) {
        if (!z10) {
            throw new IllegalArgumentException(C5090p0.m24006a(str, Character.valueOf(c10)));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m24000e(int i10, int i11, int i12) {
        String strM24002g;
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            if (i10 < 0 || i10 > i12) {
                strM24002g = m24002g(i10, i12, "start index");
            } else {
                strM24002g = (i11 < 0 || i11 > i12) ? m24002g(i11, i12, "end index") : C5090p0.m24006a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strM24002g);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m24001f(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalStateException((String) obj);
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m24002g(int i10, int i11, String str) {
        if (i10 < 0) {
            return C5090p0.m24006a("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return C5090p0.m24006a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException("negative size: " + i11);
    }
}
