package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0632n0 implements InterfaceC0629m0 {
    /* JADX INFO: renamed from: i */
    public static <K, V> int m3128i(int i10, Object obj, Object obj2) {
        C0626l0 c0626l0 = (C0626l0) obj;
        C0623k0 c0623k0 = (C0623k0) obj2;
        int iM3095a = 0;
        if (c0626l0.isEmpty()) {
            return 0;
        }
        for (Map.Entry<K, V> entry : c0626l0.entrySet()) {
            iM3095a += c0623k0.m3095a(i10, entry.getKey(), entry.getValue());
        }
        return iM3095a;
    }

    /* JADX INFO: renamed from: j */
    public static <K, V> C0626l0<K, V> m3129j(Object obj, Object obj2) {
        C0626l0<K, V> c0626l0M3111r = (C0626l0) obj;
        C0626l0<K, V> c0626l0 = (C0626l0) obj2;
        if (!c0626l0.isEmpty()) {
            if (!c0626l0M3111r.m3108l()) {
                c0626l0M3111r = c0626l0M3111r.m3111r();
            }
            c0626l0M3111r.m3110p(c0626l0);
        }
        return c0626l0M3111r;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0629m0
    /* JADX INFO: renamed from: a */
    public Object mo3116a(Object obj, Object obj2) {
        return m3129j(obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0629m0
    /* JADX INFO: renamed from: b */
    public C0623k0.a<?, ?> mo3117b(Object obj) {
        return ((C0623k0) obj).m3096c();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0629m0
    /* JADX INFO: renamed from: c */
    public Map<?, ?> mo3118c(Object obj) {
        return (C0626l0) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0629m0
    /* JADX INFO: renamed from: d */
    public Object mo3119d(Object obj) {
        return C0626l0.m3104e().m3111r();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0629m0
    /* JADX INFO: renamed from: e */
    public Map<?, ?> mo3120e(Object obj) {
        return (C0626l0) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0629m0
    /* JADX INFO: renamed from: f */
    public Object mo3121f(Object obj) {
        ((C0626l0) obj).m3109o();
        return obj;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0629m0
    /* JADX INFO: renamed from: g */
    public int mo3122g(int i10, Object obj, Object obj2) {
        return m3128i(i10, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0629m0
    /* JADX INFO: renamed from: h */
    public boolean mo3123h(Object obj) {
        return !((C0626l0) obj).m3108l();
    }
}
