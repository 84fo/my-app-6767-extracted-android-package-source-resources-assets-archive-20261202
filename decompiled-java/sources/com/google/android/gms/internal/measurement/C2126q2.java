package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q2 */
/* JADX INFO: loaded from: classes.dex */
public final class C2126q2 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Boolean f8828e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C2289z3 f8829f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2126q2(C2289z3 c2289z3, Boolean bool) {
        super(c2289z3, true);
        this.f8828e = bool;
        Objects.requireNonNull(c2289z3);
        this.f8829f = c2289z3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        ((InterfaceC2197u1) C9177s.m37507l(this.f8829f.m11483m())).setMeasurementEnabled(this.f8828e.booleanValue(), this.f8743a);
    }
}
