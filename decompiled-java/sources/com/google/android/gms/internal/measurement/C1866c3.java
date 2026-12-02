package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1866c3 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ BinderC2143r1 f8390e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C2289z3 f8391f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1866c3(C2289z3 c2289z3, BinderC2143r1 binderC2143r1) {
        super(c2289z3, true);
        this.f8390e = binderC2143r1;
        Objects.requireNonNull(c2289z3);
        this.f8391f = c2289z3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        ((InterfaceC2197u1) C9177s.m37507l(this.f8391f.m11483m())).getCurrentScreenClass(this.f8390e);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: b */
    public final void mo9953b() {
        this.f8390e.mo11129l(null);
    }
}
