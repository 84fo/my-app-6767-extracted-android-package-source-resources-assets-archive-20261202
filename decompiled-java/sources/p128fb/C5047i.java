package p128fb;

/* JADX INFO: renamed from: fb.i */
/* JADX INFO: loaded from: classes.dex */
public final class C5047i {

    /* JADX INFO: renamed from: a */
    public static final Object f20265a = new Object();

    /* JADX INFO: renamed from: b */
    public static volatile C5041h f20266b = null;

    /* JADX INFO: renamed from: c */
    public static volatile boolean f20267c = false;

    /* JADX INFO: renamed from: d */
    public static volatile C5041h f20268d;

    /* JADX INFO: renamed from: a */
    public static void m23949a() {
        f20267c = true;
    }

    /* JADX INFO: renamed from: b */
    public static void m23950b() {
        if (f20268d == null) {
            f20268d = new C5041h(null);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m23951c() {
        if (f20266b == null) {
            f20266b = new C5041h(null);
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m23952d() {
        synchronized (f20265a) {
        }
        return false;
    }
}
