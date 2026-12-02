package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w */
/* JADX INFO: loaded from: classes.dex */
public class C0656w implements InterfaceC0641q0 {

    /* JADX INFO: renamed from: a */
    public static final C0656w f2821a = new C0656w();

    /* JADX INFO: renamed from: c */
    public static C0656w m3409c() {
        return f2821a;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0641q0
    /* JADX INFO: renamed from: a */
    public InterfaceC0638p0 mo2987a(Class<?> cls) {
        if (!AbstractC0658x.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (InterfaceC0638p0) AbstractC0658x.m3412B(cls.asSubclass(AbstractC0658x.class)).m3431q();
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0641q0
    /* JADX INFO: renamed from: b */
    public boolean mo2988b(Class<?> cls) {
        return AbstractC0658x.class.isAssignableFrom(cls);
    }
}
