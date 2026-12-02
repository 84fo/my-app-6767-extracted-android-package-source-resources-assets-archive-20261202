package com.google.android.gms.internal.measurement;

import android.app.Activity;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r3 */
/* JADX INFO: loaded from: classes.dex */
public final class C2145r3 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Activity f8854e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C2271y3 f8855f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2145r3(C2271y3 c2271y3, Activity activity) {
        super(c2271y3.f9021a, true);
        this.f8854e = activity;
        Objects.requireNonNull(c2271y3);
        this.f8855f = c2271y3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        ((InterfaceC2197u1) C9177s.m37507l(this.f8855f.f9021a.m11483m())).onActivityStartedByScionActivityInfo(C1997j2.m10681a(this.f8854e), this.f8744b);
    }
}
