package gb;

import p329o9.C9153k;

/* JADX INFO: renamed from: gb.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5852t0 {

    /* JADX INFO: renamed from: a */
    public static final C9153k f22926a = new C9153k("Games");

    /* JADX INFO: renamed from: a */
    public static void m26052a(String str, String str2) {
        f22926a.m37458b(m26059h(str), str2);
    }

    /* JADX INFO: renamed from: b */
    public static void m26053b(String str, String str2, Throwable th2) {
        f22926a.m37459c(m26059h("GamesApiManager"), "Authentication task failed", th2);
    }

    /* JADX INFO: renamed from: c */
    public static void m26054c(String str, String str2) {
        f22926a.m37463g(m26059h(str), str2);
    }

    /* JADX INFO: renamed from: d */
    public static void m26055d(String str, String str2) {
        f22926a.m37464h(m26059h(str), str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m26056e(String str, String str2, Throwable th2) {
        f22926a.m37465i(m26059h(str), str2, th2);
    }

    /* JADX INFO: renamed from: f */
    public static void m26057f(String str, String str2) {
        f22926a.m37460d(m26059h(str), str2);
    }

    /* JADX INFO: renamed from: g */
    public static void m26058g(String str, String str2, Throwable th2) {
        f22926a.m37461e(m26059h(str), str2, th2);
    }

    /* JADX INFO: renamed from: h */
    public static String m26059h(String str) {
        return String.format("%s[%s]", "PlayGamesServices", str);
    }
}
