package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.fh */
/* JADX INFO: loaded from: classes.dex */
public final class C1937fh extends AbstractC2013k {

    /* JADX INFO: renamed from: c */
    public final InterfaceC2030kg f8455c;

    public C1937fh(InterfaceC2030kg interfaceC2030kg) {
        super("internal.logger");
        this.f8455c = interfaceC2030kg;
        this.f8531b.put("log", new C1918eh(this, false, true));
        this.f8531b.put("silent", new C1972he(this, "silent"));
        ((AbstractC2013k) this.f8531b.get("silent")).mo10510d("log", new C1918eh(this, true, true));
        this.f8531b.put("unmonitored", new C2010jf(this, "unmonitored"));
        ((AbstractC2013k) this.f8531b.get("unmonitored")).mo10510d("log", new C1918eh(this, false, false));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2013k
    /* JADX INFO: renamed from: h */
    public final InterfaceC2123q mo10119h(C2272y4 c2272y4, List list) {
        return InterfaceC2123q.f8819Co;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC2030kg m10580j() {
        return this.f8455c;
    }
}
