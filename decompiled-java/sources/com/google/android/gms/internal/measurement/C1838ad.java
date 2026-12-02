package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ad */
/* JADX INFO: loaded from: classes.dex */
public final class C1838ad {

    /* JADX INFO: renamed from: c */
    public static final C1838ad f8266c = new C1838ad();

    /* JADX INFO: renamed from: b */
    public final ConcurrentMap f8268b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final InterfaceC1914ed f8267a = new C2007jc();

    /* JADX INFO: renamed from: a */
    public static C1838ad m10034a() {
        return f8266c;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC1895dd m10035b(Class cls) {
        C2207ub.m11251a(cls, "messageType");
        ConcurrentMap concurrentMap = this.f8268b;
        InterfaceC1895dd interfaceC1895ddMo10507a = (InterfaceC1895dd) concurrentMap.get(cls);
        if (interfaceC1895ddMo10507a == null) {
            interfaceC1895ddMo10507a = this.f8267a.mo10507a(cls);
            C2207ub.m11251a(cls, "messageType");
            InterfaceC1895dd interfaceC1895dd = (InterfaceC1895dd) concurrentMap.putIfAbsent(cls, interfaceC1895ddMo10507a);
            if (interfaceC1895dd != null) {
                return interfaceC1895dd;
            }
        }
        return interfaceC1895ddMo10507a;
    }
}
