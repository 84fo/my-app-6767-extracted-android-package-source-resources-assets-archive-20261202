package p144g0;

import android.util.Log;

/* JADX INFO: renamed from: g0.r1 */
/* JADX INFO: loaded from: classes.dex */
public final class C5555r1 {

    /* JADX INFO: renamed from: a */
    public static int f21719a = 3;

    /* JADX INFO: renamed from: a */
    public static void m25289a(String str, String str2) {
        String strM25299k = m25299k(str);
        if (m25295g(strM25299k, 3)) {
            Log.d(strM25299k, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m25290b(String str, String str2, Throwable th2) {
        String strM25299k = m25299k(str);
        if (m25295g(strM25299k, 3)) {
            Log.d(strM25299k, str2, th2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m25291c(String str, String str2) {
        String strM25299k = m25299k(str);
        if (m25295g(strM25299k, 6)) {
            Log.e(strM25299k, str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m25292d(String str, String str2, Throwable th2) {
        String strM25299k = m25299k(str);
        if (m25295g(strM25299k, 6)) {
            Log.e(strM25299k, str2, th2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m25293e(String str, String str2) {
        String strM25299k = m25299k(str);
        if (m25295g(strM25299k, 4)) {
            Log.i(strM25299k, str2);
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m25294f(String str) {
        return m25295g(m25299k(str), 3);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m25295g(String str, int i10) {
        return f21719a <= i10 || Log.isLoggable(str, i10);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m25296h(String str) {
        return m25295g(m25299k(str), 2);
    }

    /* JADX INFO: renamed from: i */
    public static void m25297i() {
        f21719a = 3;
    }

    /* JADX INFO: renamed from: j */
    public static void m25298j(int i10) {
        f21719a = i10;
    }

    /* JADX INFO: renamed from: k */
    public static String m25299k(String str) {
        return str;
    }

    /* JADX INFO: renamed from: l */
    public static void m25300l(String str, String str2) {
        String strM25299k = m25299k(str);
        if (m25295g(strM25299k, 5)) {
            Log.w(strM25299k, str2);
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m25301m(String str, String str2, Throwable th2) {
        String strM25299k = m25299k(str);
        if (m25295g(strM25299k, 5)) {
            Log.w(strM25299k, str2, th2);
        }
    }
}
