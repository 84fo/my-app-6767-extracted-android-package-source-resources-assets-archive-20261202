package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0661y0 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC0657w0 f2842a = m3474c();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC0657w0 f2843b = new C0659x0();

    /* JADX INFO: renamed from: a */
    public static InterfaceC0657w0 m3472a() {
        return f2842a;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC0657w0 m3473b() {
        return f2843b;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC0657w0 m3474c() {
        if (C0600c1.f2524d) {
            return null;
        }
        try {
            return (InterfaceC0657w0) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
