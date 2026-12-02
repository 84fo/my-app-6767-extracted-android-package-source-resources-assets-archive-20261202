package com.google.android.gms.internal.measurement;

import android.app.Activity;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w3 */
/* JADX INFO: loaded from: classes.dex */
public final class C2235w3 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Activity f8972e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C2271y3 f8973f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2235w3(C2271y3 c2271y3, Activity activity) {
        super(c2271y3.f9021a, true);
        this.f8972e = activity;
        Objects.requireNonNull(c2271y3);
        this.f8973f = c2271y3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        ((InterfaceC2197u1) C9177s.m37507l(this.f8973f.f9021a.m11483m())).onActivityDestroyedByScionActivityInfo(C1997j2.m10681a(this.f8972e), this.f8744b);
    }
}
