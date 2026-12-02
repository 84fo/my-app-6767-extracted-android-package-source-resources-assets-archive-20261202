package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1998j3 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ BinderC2091o3 f8516e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C2289z3 f8517f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1998j3(C2289z3 c2289z3, BinderC2091o3 binderC2091o3) {
        super(c2289z3, true);
        this.f8516e = binderC2091o3;
        Objects.requireNonNull(c2289z3);
        this.f8517f = c2289z3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        ((InterfaceC2197u1) C9177s.m37507l(this.f8517f.m11483m())).setEventInterceptor(this.f8516e);
    }
}
