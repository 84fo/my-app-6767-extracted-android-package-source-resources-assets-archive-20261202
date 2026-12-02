package com.google.android.gms.internal.measurement;

import com.appsflyer.sdk_base.referrer.Payload;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.hh */
/* JADX INFO: loaded from: classes.dex */
public final class C1975hh extends AbstractC2013k {

    /* JADX INFO: renamed from: c */
    public final C2050lh f8493c;

    public C1975hh(C2050lh c2050lh) {
        super("internal.registerCallback");
        this.f8493c = c2050lh;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2013k
    /* JADX INFO: renamed from: h */
    public final InterfaceC2123q mo10119h(C2272y4 c2272y4, List list) {
        C2291z5.m11497a(this.f8530a, 3, list);
        String strZzc = c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzc();
        InterfaceC2123q interfaceC2123qM11440a = c2272y4.m11440a((InterfaceC2123q) list.get(1));
        if (!(interfaceC2123qM11440a instanceof C2105p)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        InterfaceC2123q interfaceC2123qM11440a2 = c2272y4.m11440a((InterfaceC2123q) list.get(2));
        if (!(interfaceC2123qM11440a2 instanceof C2069n)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        C2069n c2069n = (C2069n) interfaceC2123qM11440a2;
        if (!c2069n.mo10511g(Payload.TYPE)) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        this.f8493c.m10988a(strZzc, c2069n.mo10511g("priority") ? C2291z5.m11503g(c2069n.mo10509c("priority").zzd().doubleValue()) : 1000, (C2105p) interfaceC2123qM11440a, c2069n.mo10509c(Payload.TYPE).zzc());
        return InterfaceC2123q.f8819Co;
    }
}
