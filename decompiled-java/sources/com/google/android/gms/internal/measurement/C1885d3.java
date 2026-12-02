package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1885d3 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f8411e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f8412f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f8413g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ BinderC2143r1 f8414h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C2289z3 f8415i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1885d3(C2289z3 c2289z3, String str, String str2, boolean z10, BinderC2143r1 binderC2143r1) {
        super(c2289z3, true);
        this.f8411e = str;
        this.f8412f = str2;
        this.f8413g = z10;
        this.f8414h = binderC2143r1;
        Objects.requireNonNull(c2289z3);
        this.f8415i = c2289z3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        ((InterfaceC2197u1) C9177s.m37507l(this.f8415i.m11483m())).getUserProperties(this.f8411e, this.f8412f, this.f8413g, this.f8414h);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: b */
    public final void mo9953b() {
        this.f8414h.mo11129l(null);
    }
}
