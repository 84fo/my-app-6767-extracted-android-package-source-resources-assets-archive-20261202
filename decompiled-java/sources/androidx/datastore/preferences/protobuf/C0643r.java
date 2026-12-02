package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.r */
/* JADX INFO: loaded from: classes.dex */
public final class C0643r {

    /* JADX INFO: renamed from: a */
    public static final AbstractC0637p<?> f2682a = new C0640q();

    /* JADX INFO: renamed from: b */
    public static final AbstractC0637p<?> f2683b = m3263c();

    /* JADX INFO: renamed from: a */
    public static AbstractC0637p<?> m3261a() {
        AbstractC0637p<?> abstractC0637p = f2683b;
        if (abstractC0637p != null) {
            return abstractC0637p;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC0637p<?> m3262b() {
        return f2682a;
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC0637p<?> m3263c() {
        if (C0600c1.f2524d) {
            return null;
        }
        try {
            return (AbstractC0637p) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
