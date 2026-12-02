package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0614h0 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC0608f0 f2576a = m2784c();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC0608f0 f2577b = new C0611g0();

    /* JADX INFO: renamed from: a */
    public static InterfaceC0608f0 m2782a() {
        return f2576a;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC0608f0 m2783b() {
        return f2577b;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC0608f0 m2784c() {
        if (C0600c1.f2524d) {
            return null;
        }
        try {
            return (InterfaceC0608f0) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
