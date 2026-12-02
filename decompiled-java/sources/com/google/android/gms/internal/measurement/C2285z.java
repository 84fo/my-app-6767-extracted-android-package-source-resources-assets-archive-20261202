package com.google.android.gms.internal.measurement;

import com.appsflyer.share.attribution.RequestError;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z */
/* JADX INFO: loaded from: classes.dex */
public final class C2285z extends AbstractC2249x {
    public C2285z() {
        this.f8990a.add(EnumC2070n0.EQUALS);
        this.f8990a.add(EnumC2070n0.GREATER_THAN);
        this.f8990a.add(EnumC2070n0.GREATER_THAN_EQUALS);
        this.f8990a.add(EnumC2070n0.IDENTITY_EQUALS);
        this.f8990a.add(EnumC2070n0.IDENTITY_NOT_EQUALS);
        this.f8990a.add(EnumC2070n0.LESS_THAN);
        this.f8990a.add(EnumC2070n0.LESS_THAN_EQUALS);
        this.f8990a.add(EnumC2070n0.NOT_EQUALS);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m11455c(InterfaceC2123q interfaceC2123q, InterfaceC2123q interfaceC2123q2) {
        if (interfaceC2123q instanceof InterfaceC2051m) {
            interfaceC2123q = new C2195u(interfaceC2123q.zzc());
        }
        if (interfaceC2123q2 instanceof InterfaceC2051m) {
            interfaceC2123q2 = new C2195u(interfaceC2123q2.zzc());
        }
        if ((interfaceC2123q instanceof C2195u) && (interfaceC2123q2 instanceof C2195u)) {
            return interfaceC2123q.zzc().compareTo(interfaceC2123q2.zzc()) < 0;
        }
        double dDoubleValue = interfaceC2123q.zzd().doubleValue();
        double dDoubleValue2 = interfaceC2123q2.zzd().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || ((dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m11456d(InterfaceC2123q interfaceC2123q, InterfaceC2123q interfaceC2123q2) {
        if (interfaceC2123q.getClass().equals(interfaceC2123q2.getClass())) {
            if ((interfaceC2123q instanceof C2213v) || (interfaceC2123q instanceof C2087o)) {
                return true;
            }
            if (interfaceC2123q instanceof C1994j) {
                return (Double.isNaN(interfaceC2123q.zzd().doubleValue()) || Double.isNaN(interfaceC2123q2.zzd().doubleValue()) || interfaceC2123q.zzd().doubleValue() != interfaceC2123q2.zzd().doubleValue()) ? false : true;
            }
            if (interfaceC2123q instanceof C2195u) {
                return interfaceC2123q.zzc().equals(interfaceC2123q2.zzc());
            }
            if (interfaceC2123q instanceof C1938g) {
                return interfaceC2123q.zze().equals(interfaceC2123q2.zze());
            }
            return interfaceC2123q == interfaceC2123q2;
        }
        if (((interfaceC2123q instanceof C2213v) || (interfaceC2123q instanceof C2087o)) && ((interfaceC2123q2 instanceof C2213v) || (interfaceC2123q2 instanceof C2087o))) {
            return true;
        }
        boolean z10 = interfaceC2123q instanceof C1994j;
        if (z10 && (interfaceC2123q2 instanceof C2195u)) {
            return m11456d(interfaceC2123q, new C1994j(interfaceC2123q2.zzd()));
        }
        boolean z11 = interfaceC2123q instanceof C2195u;
        if ((!z11 || !(interfaceC2123q2 instanceof C1994j)) && !(interfaceC2123q instanceof C1938g)) {
            if (interfaceC2123q2 instanceof C1938g) {
                return m11456d(interfaceC2123q, new C1994j(interfaceC2123q2.zzd()));
            }
            if ((z11 || z10) && (interfaceC2123q2 instanceof InterfaceC2051m)) {
                return m11456d(interfaceC2123q, new C2195u(interfaceC2123q2.zzc()));
            }
            if ((interfaceC2123q instanceof InterfaceC2051m) && ((interfaceC2123q2 instanceof C2195u) || (interfaceC2123q2 instanceof C1994j))) {
                return m11456d(new C2195u(interfaceC2123q.zzc()), interfaceC2123q2);
            }
            return false;
        }
        return m11456d(new C1994j(interfaceC2123q.zzd()), interfaceC2123q2);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m11457e(InterfaceC2123q interfaceC2123q, InterfaceC2123q interfaceC2123q2) {
        if (interfaceC2123q instanceof InterfaceC2051m) {
            interfaceC2123q = new C2195u(interfaceC2123q.zzc());
        }
        if (interfaceC2123q2 instanceof InterfaceC2051m) {
            interfaceC2123q2 = new C2195u(interfaceC2123q2.zzc());
        }
        return (((interfaceC2123q instanceof C2195u) && (interfaceC2123q2 instanceof C2195u)) || !(Double.isNaN(interfaceC2123q.zzd().doubleValue()) || Double.isNaN(interfaceC2123q2.zzd().doubleValue()))) && !m11455c(interfaceC2123q2, interfaceC2123q);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2249x
    /* JADX INFO: renamed from: a */
    public final InterfaceC2123q mo9951a(String str, C2272y4 c2272y4, List list) {
        boolean zM11456d;
        boolean zM11456d2;
        C2291z5.m11497a(C2291z5.m11501e(str).name(), 2, list);
        InterfaceC2123q interfaceC2123qM11440a = c2272y4.m11440a((InterfaceC2123q) list.get(0));
        InterfaceC2123q interfaceC2123qM11440a2 = c2272y4.m11440a((InterfaceC2123q) list.get(1));
        int iOrdinal = C2291z5.m11501e(str).ordinal();
        if (iOrdinal != 23) {
            if (iOrdinal == 48) {
                zM11456d2 = m11456d(interfaceC2123qM11440a, interfaceC2123qM11440a2);
            } else if (iOrdinal == 42) {
                zM11456d = m11455c(interfaceC2123qM11440a, interfaceC2123qM11440a2);
            } else if (iOrdinal != 43) {
                switch (iOrdinal) {
                    case 37:
                        zM11456d = m11455c(interfaceC2123qM11440a2, interfaceC2123qM11440a);
                        break;
                    case 38:
                        zM11456d = m11457e(interfaceC2123qM11440a2, interfaceC2123qM11440a);
                        break;
                    case 39:
                        zM11456d = C2291z5.m11502f(interfaceC2123qM11440a, interfaceC2123qM11440a2);
                        break;
                    case RequestError.NETWORK_FAILURE /* 40 */:
                        zM11456d2 = C2291z5.m11502f(interfaceC2123qM11440a, interfaceC2123qM11440a2);
                        break;
                    default:
                        return super.m11423b(str);
                }
            } else {
                zM11456d = m11457e(interfaceC2123qM11440a, interfaceC2123qM11440a2);
            }
            zM11456d = !zM11456d2;
        } else {
            zM11456d = m11456d(interfaceC2123qM11440a, interfaceC2123qM11440a2);
        }
        return zM11456d ? InterfaceC2123q.f8824Ho : InterfaceC2123q.f8825Jo;
    }
}
