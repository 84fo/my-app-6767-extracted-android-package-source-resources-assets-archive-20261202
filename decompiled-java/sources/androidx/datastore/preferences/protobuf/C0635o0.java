package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0635o0 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC0629m0 f2649a = m3154c();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC0629m0 f2650b = new C0632n0();

    /* JADX INFO: renamed from: a */
    public static InterfaceC0629m0 m3152a() {
        return f2649a;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC0629m0 m3153b() {
        return f2650b;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC0629m0 m3154c() {
        if (C0600c1.f2524d) {
            return null;
        }
        try {
            return (InterfaceC0629m0) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
