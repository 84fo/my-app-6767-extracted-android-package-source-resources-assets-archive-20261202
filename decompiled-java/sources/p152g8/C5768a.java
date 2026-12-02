package p152g8;

import android.util.Log;

/* JADX INFO: renamed from: g8.a */
/* JADX INFO: loaded from: classes.dex */
public final class C5768a {
    /* JADX INFO: renamed from: a */
    public static void m25949a(String str, String str2, Object obj) {
        String strM25952d = m25952d(str);
        if (Log.isLoggable(strM25952d, 3)) {
            Log.d(strM25952d, String.format(str2, obj));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m25950b(String str, String str2, Object... objArr) {
        String strM25952d = m25952d(str);
        if (Log.isLoggable(strM25952d, 3)) {
            Log.d(strM25952d, String.format(str2, objArr));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m25951c(String str, String str2, Throwable th2) {
        String strM25952d = m25952d(str);
        if (Log.isLoggable(strM25952d, 6)) {
            Log.e(strM25952d, str2, th2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m25952d(String str) {
        return "TRuntime." + str;
    }

    /* JADX INFO: renamed from: e */
    public static void m25953e(String str, String str2, Object obj) {
        String strM25952d = m25952d(str);
        if (Log.isLoggable(strM25952d, 4)) {
            Log.i(strM25952d, String.format(str2, obj));
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m25954f(String str, String str2, Object obj) {
        String strM25952d = m25952d(str);
        if (Log.isLoggable(strM25952d, 5)) {
            Log.w(strM25952d, String.format(str2, obj));
        }
    }
}
