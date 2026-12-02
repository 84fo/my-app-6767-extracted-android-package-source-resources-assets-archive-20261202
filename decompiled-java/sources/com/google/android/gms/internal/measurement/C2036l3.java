package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l3 */
/* JADX INFO: loaded from: classes.dex */
public final class C2036l3 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ BinderC2109p3 f8554e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C2289z3 f8555f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2036l3(C2289z3 c2289z3, BinderC2109p3 binderC2109p3) {
        super(c2289z3, true);
        this.f8554e = binderC2109p3;
        Objects.requireNonNull(c2289z3);
        this.f8555f = c2289z3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        ((InterfaceC2197u1) C9177s.m37507l(this.f8555f.m11483m())).unregisterOnMeasurementEventListener(this.f8554e);
    }
}
