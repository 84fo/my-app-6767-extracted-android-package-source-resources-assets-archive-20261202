package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q3 */
/* JADX INFO: loaded from: classes.dex */
public final class C2127q3 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Bundle f8830e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Activity f8831f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C2271y3 f8832g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2127q3(C2271y3 c2271y3, Bundle bundle, Activity activity) {
        super(c2271y3.f9021a, true);
        this.f8830e = bundle;
        this.f8831f = activity;
        Objects.requireNonNull(c2271y3);
        this.f8832g = c2271y3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        Bundle bundle;
        Bundle bundle2 = this.f8830e;
        if (bundle2 != null) {
            bundle = new Bundle();
            if (bundle2.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = bundle2.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        InterfaceC2197u1 interfaceC2197u1 = (InterfaceC2197u1) C9177s.m37507l(this.f8832g.f9021a.m11483m());
        Activity activity = this.f8831f;
        interfaceC2197u1.onActivityCreatedByScionActivityInfo(C1997j2.m10681a(activity), bundle, this.f8744b);
    }
}
