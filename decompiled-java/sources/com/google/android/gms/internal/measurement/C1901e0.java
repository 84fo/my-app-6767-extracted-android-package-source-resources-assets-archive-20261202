package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1901e0 extends AbstractC2249x {
    public C1901e0() {
        this.f8990a.add(EnumC2070n0.AND);
        this.f8990a.add(EnumC2070n0.NOT);
        this.f8990a.add(EnumC2070n0.OR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2249x
    /* JADX INFO: renamed from: a */
    public final InterfaceC2123q mo9951a(String str, C2272y4 c2272y4, List list) {
        EnumC2070n0 enumC2070n0 = EnumC2070n0.ADD;
        int iOrdinal = C2291z5.m11501e(str).ordinal();
        if (iOrdinal == 1) {
            C2291z5.m11497a(EnumC2070n0.AND.name(), 2, list);
            InterfaceC2123q interfaceC2123qM11440a = c2272y4.m11440a((InterfaceC2123q) list.get(0));
            return interfaceC2123qM11440a.zze().booleanValue() ? c2272y4.m11440a((InterfaceC2123q) list.get(1)) : interfaceC2123qM11440a;
        }
        if (iOrdinal == 47) {
            C2291z5.m11497a(EnumC2070n0.NOT.name(), 1, list);
            return new C1938g(Boolean.valueOf(!c2272y4.m11440a((InterfaceC2123q) list.get(0)).zze().booleanValue()));
        }
        if (iOrdinal != 50) {
            return super.m11423b(str);
        }
        C2291z5.m11497a(EnumC2070n0.OR.name(), 2, list);
        InterfaceC2123q interfaceC2123qM11440a2 = c2272y4.m11440a((InterfaceC2123q) list.get(0));
        return !interfaceC2123qM11440a2.zze().booleanValue() ? c2272y4.m11440a((InterfaceC2123q) list.get(1)) : interfaceC2123qM11440a2;
    }
}
