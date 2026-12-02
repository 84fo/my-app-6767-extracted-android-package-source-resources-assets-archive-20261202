package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y */
/* JADX INFO: loaded from: classes.dex */
public final class C2267y {

    /* JADX INFO: renamed from: a */
    public final Map f9016a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final C2033l0 f9017b = new C2033l0();

    public C2267y() {
        m11437a(new C2231w());
        m11437a(new C2285z());
        m11437a(new C1825a0());
        m11437a(new C1901e0());
        m11437a(new C1995j0());
        m11437a(new C2014k0());
        m11437a(new C2052m0());
    }

    /* JADX INFO: renamed from: a */
    public final void m11437a(AbstractC2249x abstractC2249x) {
        Iterator it = abstractC2249x.f8990a.iterator();
        while (it.hasNext()) {
            this.f9016a.put(((EnumC2070n0) it.next()).m11009b().toString(), abstractC2249x);
        }
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC2123q m11438b(C2272y4 c2272y4, InterfaceC2123q interfaceC2123q) {
        C2291z5.m11508l(c2272y4);
        if (!(interfaceC2123q instanceof C2141r)) {
            return interfaceC2123q;
        }
        C2141r c2141r = (C2141r) interfaceC2123q;
        ArrayList arrayListM11126c = c2141r.m11126c();
        String strM11125b = c2141r.m11125b();
        Map map = this.f9016a;
        return (map.containsKey(strM11125b) ? (AbstractC2249x) map.get(strM11125b) : this.f9017b).mo9951a(strM11125b, c2272y4, arrayListM11126c);
    }
}
