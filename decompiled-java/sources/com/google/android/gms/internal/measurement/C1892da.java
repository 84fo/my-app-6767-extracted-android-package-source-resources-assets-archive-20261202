package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.da */
/* JADX INFO: loaded from: classes.dex */
public final class C1892da extends C2069n {

    /* JADX INFO: renamed from: b */
    public final C1862c f8418b;

    public C1892da(C1862c c1862c) {
        this.f8418b = c1862c;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.measurement.C2069n, com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: e */
    public final InterfaceC2123q mo10304e(String str, C2272y4 c2272y4, List list) {
        switch (str.hashCode()) {
            case 21624207:
                if (str.equals("getEventName")) {
                    C2291z5.m11497a("getEventName", 0, list);
                    return new C2195u(this.f8418b.m10084c().m10042b());
                }
                break;
            case 45521504:
                if (str.equals("getTimestamp")) {
                    C2291z5.m11497a("getTimestamp", 0, list);
                    return new C1994j(Double.valueOf(this.f8418b.m10084c().m10041a()));
                }
                break;
            case 146575578:
                if (str.equals("getParamValue")) {
                    C2291z5.m11497a("getParamValue", 1, list);
                    return C1832a7.m9996a(this.f8418b.m10084c().m10045e(c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzc()));
                }
                break;
            case 700587132:
                if (str.equals("getParams")) {
                    C2291z5.m11497a("getParams", 0, list);
                    Map mapM10046f = this.f8418b.m10084c().m10046f();
                    C2069n c2069n = new C2069n();
                    for (String str2 : mapM10046f.keySet()) {
                        c2069n.mo10510d(str2, C1832a7.m9996a(mapM10046f.get(str2)));
                    }
                    return c2069n;
                }
                break;
            case 920706790:
                if (str.equals("setParamValue")) {
                    C2291z5.m11497a("setParamValue", 2, list);
                    String strZzc = c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzc();
                    InterfaceC2123q interfaceC2123qM11440a = c2272y4.m11440a((InterfaceC2123q) list.get(1));
                    this.f8418b.m10084c().m10044d(strZzc, C2291z5.m11506j(interfaceC2123qM11440a));
                    return interfaceC2123qM11440a;
                }
                break;
            case 1570616835:
                if (str.equals("setEventName")) {
                    C2291z5.m11497a("setEventName", 1, list);
                    InterfaceC2123q interfaceC2123qM11440a2 = c2272y4.m11440a((InterfaceC2123q) list.get(0));
                    if (InterfaceC2123q.f8819Co.equals(interfaceC2123qM11440a2) || InterfaceC2123q.f8820Do.equals(interfaceC2123qM11440a2)) {
                        throw new IllegalArgumentException("Illegal event name");
                    }
                    this.f8418b.m10084c().m10043c(interfaceC2123qM11440a2.zzc());
                    return new C2195u(interfaceC2123qM11440a2.zzc());
                }
                break;
        }
        return super.mo10304e(str, c2272y4, list);
    }
}
