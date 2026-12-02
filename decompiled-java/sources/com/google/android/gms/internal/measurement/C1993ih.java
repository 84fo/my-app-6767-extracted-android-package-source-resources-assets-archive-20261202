package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ih */
/* JADX INFO: loaded from: classes.dex */
public final class C1993ih extends AbstractC2013k {

    /* JADX INFO: renamed from: c */
    public final C1852b8 f8509c;

    /* JADX INFO: renamed from: d */
    public final Map f8510d;

    public C1993ih(C1852b8 c1852b8) {
        super("require");
        this.f8510d = new HashMap();
        this.f8509c = c1852b8;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2013k
    /* JADX INFO: renamed from: h */
    public final InterfaceC2123q mo10119h(C2272y4 c2272y4, List list) {
        InterfaceC2123q interfaceC2123q;
        C2291z5.m11497a("require", 1, list);
        String strZzc = c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzc();
        Map map = this.f8510d;
        if (map.containsKey(strZzc)) {
            return (InterfaceC2123q) map.get(strZzc);
        }
        Map map2 = this.f8509c.f8299a;
        if (map2.containsKey(strZzc)) {
            try {
                interfaceC2123q = (InterfaceC2123q) ((Callable) map2.get(strZzc)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(strZzc)));
            }
        } else {
            interfaceC2123q = InterfaceC2123q.f8819Co;
        }
        if (interfaceC2123q instanceof AbstractC2013k) {
            this.f8510d.put(strZzc, (AbstractC2013k) interfaceC2123q);
        }
        return interfaceC2123q;
    }
}
