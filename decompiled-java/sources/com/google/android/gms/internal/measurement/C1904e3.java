package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p329o9.C9177s;
import p617z9.BinderC13763b;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1904e3 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f8425e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f8426f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C2289z3 f8427g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1904e3(C2289z3 c2289z3, boolean z10, int i10, String str, Object obj, Object obj2, Object obj3) {
        super(c2289z3, false);
        this.f8425e = str;
        this.f8426f = obj;
        Objects.requireNonNull(c2289z3);
        this.f8427g = c2289z3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        ((InterfaceC2197u1) C9177s.m37507l(this.f8427g.m11483m())).logHealthData(5, this.f8425e, BinderC13763b.m52296u2(this.f8426f), BinderC13763b.m52296u2(null), BinderC13763b.m52296u2(null));
    }
}
