package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.jc */
/* JADX INFO: loaded from: classes.dex */
public final class C2007jc implements InterfaceC1914ed {

    /* JADX INFO: renamed from: b */
    public static final InterfaceC2136qc f8523b = new C1970hc();

    /* JADX INFO: renamed from: a */
    public final InterfaceC2136qc f8524a;

    public C2007jc() {
        C1931fb c1931fbM10542c = C1931fb.m10542c();
        C1838ad c1838ad = C1838ad.f8266c;
        C1989ic c1989ic = new C1989ic(c1931fbM10542c, f8523b);
        Charset charset = C2207ub.f8933a;
        this.f8524a = c1989ic;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1914ed
    /* JADX INFO: renamed from: a */
    public final InterfaceC1895dd mo10507a(Class cls) {
        AbstractC2119pd abstractC2119pd = C1933fd.f8449a;
        if (!AbstractC2025kb.class.isAssignableFrom(cls)) {
            C1838ad c1838ad = C1838ad.f8266c;
        }
        InterfaceC2118pc interfaceC2118pcMo10544b = this.f8524a.mo10544b(cls);
        if (interfaceC2118pcMo10544b.zza()) {
            C1838ad c1838ad2 = C1838ad.f8266c;
            return C2244wc.m11381g(C1933fd.m10550a(), C2278ya.m11449a(), interfaceC2118pcMo10544b.zzb());
        }
        C1838ad c1838ad3 = C1838ad.f8266c;
        return C2226vc.m11310y(cls, interfaceC2118pcMo10544b, C2280yc.m11451a(), C1913ec.m10506a(), C1933fd.m10550a(), interfaceC2118pcMo10544b.zzc() + (-1) != 1 ? C2278ya.m11449a() : null, C2100oc.m11061a());
    }
}
