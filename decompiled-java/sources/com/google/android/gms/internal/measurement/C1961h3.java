package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1961h3 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f8486e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ BinderC2143r1 f8487f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C2289z3 f8488g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1961h3(C2289z3 c2289z3, String str, BinderC2143r1 binderC2143r1) {
        super(c2289z3, true);
        this.f8486e = str;
        this.f8487f = binderC2143r1;
        Objects.requireNonNull(c2289z3);
        this.f8488g = c2289z3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        ((InterfaceC2197u1) C9177s.m37507l(this.f8488g.m11483m())).getMaxUserProperties(this.f8486e, this.f8487f);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: b */
    public final void mo9953b() {
        this.f8487f.mo11129l(null);
    }
}
