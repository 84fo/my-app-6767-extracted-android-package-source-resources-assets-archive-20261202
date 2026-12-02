package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.c1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0600c1 {

    /* JADX INFO: renamed from: c */
    public static final C0600c1 f2523c = new C0600c1();

    /* JADX INFO: renamed from: d */
    public static boolean f2524d = false;

    /* JADX INFO: renamed from: b */
    public final ConcurrentMap<Class<?>, InterfaceC0612g1<?>> f2526b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final InterfaceC0615h1 f2525a = new C0620j0();

    /* JADX INFO: renamed from: a */
    public static C0600c1 m2603a() {
        return f2523c;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC0612g1<?> m2604b(Class<?> cls, InterfaceC0612g1<?> interfaceC0612g1) {
        C0662z.m3476b(cls, "messageType");
        C0662z.m3476b(interfaceC0612g1, "schema");
        return this.f2526b.putIfAbsent(cls, interfaceC0612g1);
    }

    /* JADX INFO: renamed from: c */
    public <T> InterfaceC0612g1<T> m2605c(Class<T> cls) {
        C0662z.m3476b(cls, "messageType");
        InterfaceC0612g1<T> interfaceC0612g1Mo2785a = (InterfaceC0612g1) this.f2526b.get(cls);
        if (interfaceC0612g1Mo2785a == null) {
            interfaceC0612g1Mo2785a = this.f2525a.mo2785a(cls);
            InterfaceC0612g1<T> interfaceC0612g1 = (InterfaceC0612g1<T>) m2604b(cls, interfaceC0612g1Mo2785a);
            if (interfaceC0612g1 != null) {
                return interfaceC0612g1;
            }
        }
        return interfaceC0612g1Mo2785a;
    }

    /* JADX INFO: renamed from: d */
    public <T> InterfaceC0612g1<T> m2606d(T t8) {
        return m2605c(t8.getClass());
    }
}
