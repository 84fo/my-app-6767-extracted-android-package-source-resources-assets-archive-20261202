package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1942g3 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Bundle f8463e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ BinderC2143r1 f8464f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C2289z3 f8465g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1942g3(C2289z3 c2289z3, Bundle bundle, BinderC2143r1 binderC2143r1) {
        super(c2289z3, true);
        this.f8463e = bundle;
        this.f8464f = binderC2143r1;
        Objects.requireNonNull(c2289z3);
        this.f8465g = c2289z3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        ((InterfaceC2197u1) C9177s.m37507l(this.f8465g.m11483m())).performAction(this.f8463e, this.f8464f, this.f8743a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: b */
    public final void mo9953b() {
        this.f8464f.mo11129l(null);
    }
}
