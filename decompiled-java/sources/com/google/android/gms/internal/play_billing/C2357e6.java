package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e6 */
/* JADX INFO: loaded from: classes.dex */
public final class C2357e6 {

    /* JADX INFO: renamed from: c */
    public static final C2357e6 f9129c = new C2357e6();

    /* JADX INFO: renamed from: b */
    public final ConcurrentMap f9131b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final C2466o5 f9130a = new C2466o5();

    /* JADX INFO: renamed from: a */
    public static C2357e6 m11756a() {
        return f9129c;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC2390h6 m11757b(Class cls) {
        Object obj = this.f9131b.get(cls);
        return obj == null ? m11758c(cls) : (InterfaceC2390h6) obj;
    }

    /* JADX INFO: renamed from: c */
    public final <T> InterfaceC2390h6<T> m11758c(Class<T> cls) {
        ConcurrentMap concurrentMap = this.f9131b;
        InterfaceC2390h6<T> interfaceC2390h6M12013a = this.f9130a.m12013a(cls);
        InterfaceC2390h6<T> interfaceC2390h6 = (InterfaceC2390h6) concurrentMap.putIfAbsent(cls, interfaceC2390h6M12013a);
        return interfaceC2390h6 != null ? interfaceC2390h6 : interfaceC2390h6M12013a;
    }
}
