package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2013k implements InterfaceC2123q, InterfaceC2051m {

    /* JADX INFO: renamed from: a */
    public final String f8530a;

    /* JADX INFO: renamed from: b */
    public final Map f8531b = new HashMap();

    public AbstractC2013k(String str) {
        this.f8530a = str;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: a */
    public InterfaceC2123q mo10508a() {
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2051m
    /* JADX INFO: renamed from: c */
    public final InterfaceC2123q mo10509c(String str) {
        Map map = this.f8531b;
        return map.containsKey(str) ? (InterfaceC2123q) map.get(str) : InterfaceC2123q.f8819Co;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2051m
    /* JADX INFO: renamed from: d */
    public final void mo10510d(String str, InterfaceC2123q interfaceC2123q) {
        if (interfaceC2123q == null) {
            this.f8531b.remove(str);
        } else {
            this.f8531b.put(str, interfaceC2123q);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: e */
    public final InterfaceC2123q mo10304e(String str, C2272y4 c2272y4, List list) {
        return "toString".equals(str) ? new C2195u(this.f8530a) : InterfaceC2051m.m10990b(this, new C2195u(str), c2272y4, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC2013k)) {
            return false;
        }
        AbstractC2013k abstractC2013k = (AbstractC2013k) obj;
        String str = this.f8530a;
        if (str != null) {
            return str.equals(abstractC2013k.f8530a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2051m
    /* JADX INFO: renamed from: g */
    public final boolean mo10511g(String str) {
        return this.f8531b.containsKey(str);
    }

    /* JADX INFO: renamed from: h */
    public abstract InterfaceC2123q mo10119h(C2272y4 c2272y4, List list);

    public final int hashCode() {
        String str = this.f8530a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public final String m10730i() {
        return this.f8530a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final String zzc() {
        return this.f8530a;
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
        return InterfaceC2051m.m10991f(this.f8531b);
    }
}
