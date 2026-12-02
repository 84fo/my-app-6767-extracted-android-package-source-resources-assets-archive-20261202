package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0631n {

    /* JADX INFO: renamed from: a */
    public static final Class<?> f2642a = m3127c();

    /* JADX INFO: renamed from: a */
    public static C0634o m3125a() {
        C0634o c0634oM3126b = m3126b("getEmptyRegistry");
        return c0634oM3126b != null ? c0634oM3126b : C0634o.f2645c;
    }

    /* JADX INFO: renamed from: b */
    public static final C0634o m3126b(String str) {
        Class<?> cls = f2642a;
        if (cls == null) {
            return null;
        }
        try {
            return (C0634o) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Class<?> m3127c() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
