package com.google.crypto.tink.shaded.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.c1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2772c1 {

    /* JADX INFO: renamed from: c */
    public static final C2772c1 f10894c = new C2772c1();

    /* JADX INFO: renamed from: d */
    public static boolean f10895d = false;

    /* JADX INFO: renamed from: b */
    public final ConcurrentMap<Class<?>, InterfaceC2784g1<?>> f10897b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final InterfaceC2787h1 f10896a = new C2795k0();

    /* JADX INFO: renamed from: a */
    public static C2772c1 m13769a() {
        return f10894c;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC2784g1<?> m13770b(Class<?> cls, InterfaceC2784g1<?> interfaceC2784g1) {
        C2765a0.m13737b(cls, "messageType");
        C2765a0.m13737b(interfaceC2784g1, "schema");
        return this.f10897b.putIfAbsent(cls, interfaceC2784g1);
    }

    /* JADX INFO: renamed from: c */
    public <T> InterfaceC2784g1<T> m13771c(Class<T> cls) {
        C2765a0.m13737b(cls, "messageType");
        InterfaceC2784g1<T> interfaceC2784g1Mo13937a = (InterfaceC2784g1) this.f10897b.get(cls);
        if (interfaceC2784g1Mo13937a == null) {
            interfaceC2784g1Mo13937a = this.f10896a.mo13937a(cls);
            InterfaceC2784g1<T> interfaceC2784g1 = (InterfaceC2784g1<T>) m13770b(cls, interfaceC2784g1Mo13937a);
            if (interfaceC2784g1 != null) {
                return interfaceC2784g1;
            }
        }
        return interfaceC2784g1Mo13937a;
    }

    /* JADX INFO: renamed from: d */
    public <T> InterfaceC2784g1<T> m13772d(T t8) {
        return m13771c(t8.getClass());
    }
}
