package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p329o9.C9177s;
import p617z9.BinderC13763b;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l2 */
/* JADX INFO: loaded from: classes.dex */
public final class C2035l2 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f8549e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f8550f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f8551g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ boolean f8552h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C2289z3 f8553i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2035l2(C2289z3 c2289z3, String str, String str2, Object obj, boolean z10) {
        super(c2289z3, true);
        this.f8549e = str;
        this.f8550f = str2;
        this.f8551g = obj;
        this.f8552h = z10;
        Objects.requireNonNull(c2289z3);
        this.f8553i = c2289z3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        ((InterfaceC2197u1) C9177s.m37507l(this.f8553i.m11483m())).setUserProperty(this.f8549e, this.f8550f, BinderC13763b.m52296u2(this.f8551g), this.f8552h, this.f8743a);
    }
}
