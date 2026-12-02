package com.google.android.gms.internal.measurement;

import android.app.Activity;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v3 */
/* JADX INFO: loaded from: classes.dex */
public final class C2217v3 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Activity f8938e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ BinderC2143r1 f8939f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C2271y3 f8940g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2217v3(C2271y3 c2271y3, Activity activity, BinderC2143r1 binderC2143r1) {
        super(c2271y3.f9021a, true);
        this.f8938e = activity;
        this.f8939f = binderC2143r1;
        Objects.requireNonNull(c2271y3);
        this.f8940g = c2271y3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        ((InterfaceC2197u1) C9177s.m37507l(this.f8940g.f9021a.m11483m())).onActivitySaveInstanceStateByScionActivityInfo(C1997j2.m10681a(this.f8938e), this.f8939f, this.f8744b);
    }
}
