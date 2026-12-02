package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y2 */
/* JADX INFO: loaded from: classes.dex */
public final class C2270y2 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ BinderC2143r1 f9019e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C2289z3 f9020f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2270y2(C2289z3 c2289z3, BinderC2143r1 binderC2143r1) {
        super(c2289z3, true);
        this.f9019e = binderC2143r1;
        Objects.requireNonNull(c2289z3);
        this.f9020f = c2289z3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        ((InterfaceC2197u1) C9177s.m37507l(this.f9020f.m11483m())).getCachedAppInstanceId(this.f9019e);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: b */
    public final void mo9953b() {
        this.f9019e.mo11129l(null);
    }
}
