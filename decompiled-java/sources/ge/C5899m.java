package ge;

/* JADX INFO: renamed from: ge.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C5899m {
    /* JADX INFO: renamed from: a */
    public static int m26120a(int i10, int i11, String str) {
        String strM26124a;
        if (i10 >= 0 && i10 < i11) {
            return i10;
        }
        if (i10 < 0) {
            strM26124a = C5901n.m26124a("%s (%s) must not be negative", "index", Integer.valueOf(i10));
        } else {
            if (i11 < 0) {
                throw new IllegalArgumentException("negative size: " + i11);
            }
            strM26124a = C5901n.m26124a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IndexOutOfBoundsException(strM26124a);
    }

    /* JADX INFO: renamed from: b */
    public static int m26121b(int i10, int i11, String str) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(m26123d(i10, i11, "index"));
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static void m26122c(int i10, int i11, int i12) {
        String strM26123d;
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            if (i10 < 0 || i10 > i12) {
                strM26123d = m26123d(i10, i12, "start index");
            } else {
                strM26123d = (i11 < 0 || i11 > i12) ? m26123d(i11, i12, "end index") : C5901n.m26124a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strM26123d);
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m26123d(int i10, int i11, String str) {
        if (i10 < 0) {
            return C5901n.m26124a("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return C5901n.m26124a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException("negative size: " + i11);
    }
}
