package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1844b0 implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC2013k f8295a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2272y4 f8296b;

    public C1844b0(AbstractC2013k abstractC2013k, C2272y4 c2272y4) {
        this.f8295a = abstractC2013k;
        this.f8296b = c2272y4;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        InterfaceC2123q interfaceC2123q = (InterfaceC2123q) obj;
        InterfaceC2123q interfaceC2123q2 = (InterfaceC2123q) obj2;
        if (interfaceC2123q instanceof C2213v) {
            return !(interfaceC2123q2 instanceof C2213v) ? 1 : 0;
        }
        if (interfaceC2123q2 instanceof C2213v) {
            return -1;
        }
        AbstractC2013k abstractC2013k = this.f8295a;
        return abstractC2013k == null ? interfaceC2123q.zzc().compareTo(interfaceC2123q2.zzc()) : (int) C2291z5.m11505i(abstractC2013k.mo10119h(this.f8296b, Arrays.asList(interfaceC2123q, interfaceC2123q2)).zzd().doubleValue());
    }
}
