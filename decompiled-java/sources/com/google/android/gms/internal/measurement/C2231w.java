package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w */
/* JADX INFO: loaded from: classes.dex */
public final class C2231w extends AbstractC2249x {
    public C2231w() {
        this.f8990a.add(EnumC2070n0.BITWISE_AND);
        this.f8990a.add(EnumC2070n0.BITWISE_LEFT_SHIFT);
        this.f8990a.add(EnumC2070n0.BITWISE_NOT);
        this.f8990a.add(EnumC2070n0.BITWISE_OR);
        this.f8990a.add(EnumC2070n0.BITWISE_RIGHT_SHIFT);
        this.f8990a.add(EnumC2070n0.BITWISE_UNSIGNED_RIGHT_SHIFT);
        this.f8990a.add(EnumC2070n0.BITWISE_XOR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2249x
    /* JADX INFO: renamed from: a */
    public final InterfaceC2123q mo9951a(String str, C2272y4 c2272y4, List list) {
        EnumC2070n0 enumC2070n0 = EnumC2070n0.ADD;
        switch (C2291z5.m11501e(str).ordinal()) {
            case 4:
                C2291z5.m11497a(EnumC2070n0.BITWISE_AND.name(), 2, list);
                return new C1994j(Double.valueOf(C2291z5.m11503g(c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzd().doubleValue()) & C2291z5.m11503g(c2272y4.m11440a((InterfaceC2123q) list.get(1)).zzd().doubleValue())));
            case 5:
                C2291z5.m11497a(EnumC2070n0.BITWISE_LEFT_SHIFT.name(), 2, list);
                return new C1994j(Double.valueOf(C2291z5.m11503g(c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzd().doubleValue()) << ((int) (C2291z5.m11504h(c2272y4.m11440a((InterfaceC2123q) list.get(1)).zzd().doubleValue()) & 31))));
            case 6:
                C2291z5.m11497a(EnumC2070n0.BITWISE_NOT.name(), 1, list);
                return new C1994j(Double.valueOf(~C2291z5.m11503g(c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzd().doubleValue())));
            case 7:
                C2291z5.m11497a(EnumC2070n0.BITWISE_OR.name(), 2, list);
                return new C1994j(Double.valueOf(C2291z5.m11503g(c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzd().doubleValue()) | C2291z5.m11503g(c2272y4.m11440a((InterfaceC2123q) list.get(1)).zzd().doubleValue())));
            case 8:
                C2291z5.m11497a(EnumC2070n0.BITWISE_RIGHT_SHIFT.name(), 2, list);
                return new C1994j(Double.valueOf(C2291z5.m11503g(c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzd().doubleValue()) >> ((int) (C2291z5.m11504h(c2272y4.m11440a((InterfaceC2123q) list.get(1)).zzd().doubleValue()) & 31))));
            case 9:
                C2291z5.m11497a(EnumC2070n0.BITWISE_UNSIGNED_RIGHT_SHIFT.name(), 2, list);
                return new C1994j(Double.valueOf(C2291z5.m11504h(c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzd().doubleValue()) >>> ((int) (C2291z5.m11504h(c2272y4.m11440a((InterfaceC2123q) list.get(1)).zzd().doubleValue()) & 31))));
            case 10:
                C2291z5.m11497a(EnumC2070n0.BITWISE_XOR.name(), 2, list);
                return new C1994j(Double.valueOf(C2291z5.m11503g(c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzd().doubleValue()) ^ C2291z5.m11503g(c2272y4.m11440a((InterfaceC2123q) list.get(1)).zzd().doubleValue())));
            default:
                return super.m11423b(str);
        }
    }
}
