package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n */
/* JADX INFO: loaded from: classes.dex */
public class C2069n implements InterfaceC2123q, InterfaceC2051m {

    /* JADX INFO: renamed from: a */
    public final Map f8669a = new HashMap();

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: a */
    public final InterfaceC2123q mo10508a() {
        C2069n c2069n = new C2069n();
        for (Map.Entry entry : this.f8669a.entrySet()) {
            if (entry.getValue() instanceof InterfaceC2051m) {
                c2069n.f8669a.put((String) entry.getKey(), (InterfaceC2123q) entry.getValue());
            } else {
                c2069n.f8669a.put((String) entry.getKey(), ((InterfaceC2123q) entry.getValue()).mo10508a());
            }
        }
        return c2069n;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2051m
    /* JADX INFO: renamed from: c */
    public final InterfaceC2123q mo10509c(String str) {
        Map map = this.f8669a;
        return map.containsKey(str) ? (InterfaceC2123q) map.get(str) : InterfaceC2123q.f8819Co;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2051m
    /* JADX INFO: renamed from: d */
    public final void mo10510d(String str, InterfaceC2123q interfaceC2123q) {
        if (interfaceC2123q == null) {
            this.f8669a.remove(str);
        } else {
            this.f8669a.put(str, interfaceC2123q);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: e */
    public InterfaceC2123q mo10304e(String str, C2272y4 c2272y4, List list) {
        return "toString".equals(str) ? new C2195u(toString()) : InterfaceC2051m.m10990b(this, new C2195u(str), c2272y4, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2069n) {
            return this.f8669a.equals(((C2069n) obj).f8669a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2051m
    /* JADX INFO: renamed from: g */
    public final boolean mo10511g(String str) {
        return this.f8669a.containsKey(str);
    }

    /* JADX INFO: renamed from: h */
    public final List m11007h() {
        return new ArrayList(this.f8669a.keySet());
    }

    public final int hashCode() {
        return this.f8669a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        Map map = this.f8669a;
        if (!map.isEmpty()) {
            for (String str : map.keySet()) {
                sb2.append(String.format("%s: %s,", str, map.get(str)));
            }
            sb2.deleteCharAt(sb2.lastIndexOf(","));
        }
        sb2.append("}");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final String zzc() {
        return "[object Object]";
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Double zzd() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Boolean zze() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Iterator zzf() {
        return InterfaceC2051m.m10991f(this.f8669a);
    }
}
