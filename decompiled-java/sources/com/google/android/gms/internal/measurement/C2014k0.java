package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2014k0 extends AbstractC2249x {
    public C2014k0() {
        this.f8990a.add(EnumC2070n0.ADD);
        this.f8990a.add(EnumC2070n0.DIVIDE);
        this.f8990a.add(EnumC2070n0.MODULUS);
        this.f8990a.add(EnumC2070n0.MULTIPLY);
        this.f8990a.add(EnumC2070n0.NEGATE);
        this.f8990a.add(EnumC2070n0.POST_DECREMENT);
        this.f8990a.add(EnumC2070n0.POST_INCREMENT);
        this.f8990a.add(EnumC2070n0.PRE_DECREMENT);
        this.f8990a.add(EnumC2070n0.PRE_INCREMENT);
        this.f8990a.add(EnumC2070n0.SUBTRACT);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2249x
    /* JADX INFO: renamed from: a */
    public final InterfaceC2123q mo9951a(String str, C2272y4 c2272y4, List list) {
        EnumC2070n0 enumC2070n0 = EnumC2070n0.ADD;
        int iOrdinal = C2291z5.m11501e(str).ordinal();
        if (iOrdinal == 0) {
            C2291z5.m11497a(EnumC2070n0.ADD.name(), 2, list);
            InterfaceC2123q interfaceC2123qM11440a = c2272y4.m11440a((InterfaceC2123q) list.get(0));
            InterfaceC2123q interfaceC2123qM11440a2 = c2272y4.m11440a((InterfaceC2123q) list.get(1));
            if (!(interfaceC2123qM11440a instanceof InterfaceC2051m) && !(interfaceC2123qM11440a instanceof C2195u) && !(interfaceC2123qM11440a2 instanceof InterfaceC2051m) && !(interfaceC2123qM11440a2 instanceof C2195u)) {
                return new C1994j(Double.valueOf(interfaceC2123qM11440a.zzd().doubleValue() + interfaceC2123qM11440a2.zzd().doubleValue()));
            }
            return new C2195u(String.valueOf(interfaceC2123qM11440a.zzc()).concat(String.valueOf(interfaceC2123qM11440a2.zzc())));
        }
        if (iOrdinal == 21) {
            C2291z5.m11497a(EnumC2070n0.DIVIDE.name(), 2, list);
            return new C1994j(Double.valueOf(c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzd().doubleValue() / c2272y4.m11440a((InterfaceC2123q) list.get(1)).zzd().doubleValue()));
        }
        if (iOrdinal == 59) {
            C2291z5.m11497a(EnumC2070n0.SUBTRACT.name(), 2, list);
            return new C1994j(Double.valueOf(c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzd().doubleValue() + new C1994j(Double.valueOf(-c2272y4.m11440a((InterfaceC2123q) list.get(1)).zzd().doubleValue())).zzd().doubleValue()));
        }
        if (iOrdinal == 52 || iOrdinal == 53) {
            C2291z5.m11497a(str, 2, list);
            InterfaceC2123q interfaceC2123qM11440a3 = c2272y4.m11440a((InterfaceC2123q) list.get(0));
            c2272y4.m11440a((InterfaceC2123q) list.get(1));
            return interfaceC2123qM11440a3;
        }
        if (iOrdinal == 55 || iOrdinal == 56) {
            C2291z5.m11497a(str, 1, list);
            return c2272y4.m11440a((InterfaceC2123q) list.get(0));
        }
        switch (iOrdinal) {
            case 44:
                C2291z5.m11497a(EnumC2070n0.MODULUS.name(), 2, list);
                return new C1994j(Double.valueOf(c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzd().doubleValue() % c2272y4.m11440a((InterfaceC2123q) list.get(1)).zzd().doubleValue()));
            case 45:
                C2291z5.m11497a(EnumC2070n0.MULTIPLY.name(), 2, list);
                return new C1994j(Double.valueOf(c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzd().doubleValue() * c2272y4.m11440a((InterfaceC2123q) list.get(1)).zzd().doubleValue()));
            case 46:
                C2291z5.m11497a(EnumC2070n0.NEGATE.name(), 1, list);
                return new C1994j(Double.valueOf(-c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzd().doubleValue()));
            default:
                return super.m11423b(str);
        }
    }
}
