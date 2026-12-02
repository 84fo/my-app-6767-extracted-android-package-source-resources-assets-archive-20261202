package p101eb;

/* JADX INFO: renamed from: eb.s */
/* JADX INFO: loaded from: classes.dex */
public final class C4176s {
    /* JADX INFO: renamed from: a */
    public static void m20570a(boolean z10) {
        if (!z10) {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m20571b(int i10, int i11, String str) {
        String strM20575a;
        if (i10 >= 0 && i10 < i11) {
            return i10;
        }
        if (i10 < 0) {
            strM20575a = C4177t.m20575a("%s (%s) must not be negative", "index", Integer.valueOf(i10));
        } else {
            if (i11 < 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 15);
                sb2.append("negative size: ");
                sb2.append(i11);
                throw new IllegalArgumentException(sb2.toString());
            }
            strM20575a = C4177t.m20575a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IndexOutOfBoundsException(strM20575a);
    }

    /* JADX INFO: renamed from: c */
    public static int m20572c(int i10, int i11, String str) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(m20574e(i10, i11, "index"));
        }
        return i10;
    }

    /* JADX INFO: renamed from: d */
    public static void m20573d(int i10, int i11, int i12) {
        String strM20574e;
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            if (i10 < 0 || i10 > i12) {
                strM20574e = m20574e(i10, i12, "start index");
            } else {
                strM20574e = (i11 < 0 || i11 > i12) ? m20574e(i11, i12, "end index") : C4177t.m20575a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strM20574e);
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m20574e(int i10, int i11, String str) {
        if (i10 < 0) {
            return C4177t.m20575a("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return C4177t.m20575a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 15);
        sb2.append("negative size: ");
        sb2.append(i11);
        throw new IllegalArgumentException(sb2.toString());
    }
}
