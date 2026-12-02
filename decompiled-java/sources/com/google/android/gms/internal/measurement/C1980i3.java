package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1980i3 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f8496e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C2289z3 f8497f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1980i3(C2289z3 c2289z3, boolean z10) {
        super(c2289z3, true);
        this.f8496e = z10;
        Objects.requireNonNull(c2289z3);
        this.f8497f = c2289z3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        ((InterfaceC2197u1) C9177s.m37507l(this.f8497f.m11483m())).setDataCollectionEnabled(this.f8496e);
    }
}
