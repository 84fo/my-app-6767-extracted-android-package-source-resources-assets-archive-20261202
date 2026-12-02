package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0601d {

    /* JADX INFO: renamed from: a */
    public static boolean f2527a;

    /* JADX INFO: renamed from: b */
    public static final Class<?> f2528b = m2607a("libcore.io.Memory");

    /* JADX INFO: renamed from: c */
    public static final boolean f2529c;

    static {
        f2529c = (f2527a || m2607a("org.robolectric.Robolectric") == null) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static <T> Class<T> m2607a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Class<?> m2608b() {
        return f2528b;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2609c() {
        if (f2527a) {
            return true;
        }
        return (f2528b == null || f2529c) ? false : true;
    }
}
