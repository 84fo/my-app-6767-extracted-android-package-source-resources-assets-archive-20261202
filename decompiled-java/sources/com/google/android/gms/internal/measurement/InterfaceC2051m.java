package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2051m {
    /* JADX INFO: renamed from: b */
    static InterfaceC2123q m10990b(InterfaceC2051m interfaceC2051m, InterfaceC2123q interfaceC2123q, C2272y4 c2272y4, List list) {
        if (interfaceC2051m.mo10511g(interfaceC2123q.zzc())) {
            InterfaceC2123q interfaceC2123qMo10509c = interfaceC2051m.mo10509c(interfaceC2123q.zzc());
            if (interfaceC2123qMo10509c instanceof AbstractC2013k) {
                return ((AbstractC2013k) interfaceC2123qMo10509c).mo10119h(c2272y4, list);
            }
            throw new IllegalArgumentException(String.format("%s is not a function", interfaceC2123q.zzc()));
        }
        if (!"hasOwnProperty".equals(interfaceC2123q.zzc())) {
            throw new IllegalArgumentException(String.format("Object has no function %s", interfaceC2123q.zzc()));
        }
        C2291z5.m11497a("hasOwnProperty", 1, list);
        return interfaceC2051m.mo10511g(c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzc()) ? InterfaceC2123q.f8824Ho : InterfaceC2123q.f8825Jo;
    }

    /* JADX INFO: renamed from: f */
    static Iterator m10991f(Map map) {
        return new C2032l(map.keySet().iterator());
    }

    /* JADX INFO: renamed from: c */
    InterfaceC2123q mo10509c(String str);

    /* JADX INFO: renamed from: d */
    void mo10510d(String str, InterfaceC2123q interfaceC2123q);

    /* JADX INFO: renamed from: g */
    boolean mo10511g(String str);
}
