package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.eb */
/* JADX INFO: loaded from: classes.dex */
public final class C1912eb extends AbstractC2013k {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC1952gd f8433c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1912eb(C1932fc c1932fc, String str, InterfaceC1952gd interfaceC1952gd) {
        super("getValue");
        this.f8433c = interfaceC1952gd;
        Objects.requireNonNull(c1932fc);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2013k
    /* JADX INFO: renamed from: h */
    public final InterfaceC2123q mo10119h(C2272y4 c2272y4, List list) {
        C2291z5.m11497a("getValue", 2, list);
        InterfaceC2123q interfaceC2123qM11440a = c2272y4.m11440a((InterfaceC2123q) list.get(0));
        InterfaceC2123q interfaceC2123qM11440a2 = c2272y4.m11440a((InterfaceC2123q) list.get(1));
        String strMo10631a = this.f8433c.mo10631a(interfaceC2123qM11440a.zzc());
        return strMo10631a != null ? new C2195u(strMo10631a) : interfaceC2123qM11440a2;
    }
}
