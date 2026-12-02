package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1872c9 extends AbstractC2013k {

    /* JADX INFO: renamed from: c */
    public final C1862c f8393c;

    public C1872c9(C1862c c1862c) {
        super("internal.eventLogger");
        this.f8393c = c1862c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2013k
    /* JADX INFO: renamed from: h */
    public final InterfaceC2123q mo10119h(C2272y4 c2272y4, List list) {
        C2291z5.m11497a(this.f8530a, 3, list);
        String strZzc = c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzc();
        long jM11505i = (long) C2291z5.m11505i(c2272y4.m11440a((InterfaceC2123q) list.get(1)).zzd().doubleValue());
        InterfaceC2123q interfaceC2123qM11440a = c2272y4.m11440a((InterfaceC2123q) list.get(2));
        this.f8393c.m10086e(strZzc, jM11505i, interfaceC2123qM11440a instanceof C2069n ? C2291z5.m11507k((C2069n) interfaceC2123qM11440a) : new HashMap());
        return InterfaceC2123q.f8819Co;
    }
}
