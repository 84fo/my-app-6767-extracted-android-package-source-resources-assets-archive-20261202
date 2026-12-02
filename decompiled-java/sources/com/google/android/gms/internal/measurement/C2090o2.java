package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o2 */
/* JADX INFO: loaded from: classes.dex */
public final class C2090o2 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f8766e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f8767f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ BinderC2143r1 f8768g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C2289z3 f8769h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2090o2(C2289z3 c2289z3, String str, String str2, BinderC2143r1 binderC2143r1) {
        super(c2289z3, true);
        this.f8766e = str;
        this.f8767f = str2;
        this.f8768g = binderC2143r1;
        Objects.requireNonNull(c2289z3);
        this.f8769h = c2289z3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        ((InterfaceC2197u1) C9177s.m37507l(this.f8769h.m11483m())).getConditionalUserProperties(this.f8766e, this.f8767f, this.f8768g);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: b */
    public final void mo9953b() {
        this.f8768g.mo11129l(null);
    }
}
