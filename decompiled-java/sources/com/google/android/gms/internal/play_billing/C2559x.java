package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.x */
/* JADX INFO: loaded from: classes.dex */
public final class C2559x {
    /* JADX INFO: renamed from: a */
    public static int m12194a(int i10, int i11, String str) {
        String strM11545b;
        if (i10 >= 0 && i10 < i11) {
            return i10;
        }
        if (i10 < 0) {
            strM11545b = C2307a0.m11545b("%s (%s) must not be negative", "index", Integer.valueOf(i10));
        } else {
            if (i11 < 0) {
                throw new IllegalArgumentException("negative size: " + i11);
            }
            strM11545b = C2307a0.m11545b("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IndexOutOfBoundsException(strM11545b);
    }

    /* JADX INFO: renamed from: b */
    public static int m12195b(int i10, int i11, String str) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(m12199f(i10, i11, "index"));
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static Object m12196c(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException((String) obj2);
    }

    /* JADX INFO: renamed from: d */
    public static void m12197d(int i10, int i11, int i12) {
        String strM12199f;
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            if (i10 < 0 || i10 > i12) {
                strM12199f = m12199f(i10, i12, "start index");
            } else {
                strM12199f = (i11 < 0 || i11 > i12) ? m12199f(i11, i12, "end index") : C2307a0.m11545b("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strM12199f);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m12198e(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalStateException((String) obj);
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m12199f(int i10, int i11, String str) {
        if (i10 < 0) {
            return C2307a0.m11545b("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return C2307a0.m11545b("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException("negative size: " + i11);
    }
}
