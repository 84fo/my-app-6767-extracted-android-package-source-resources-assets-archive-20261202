package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p2 */
/* JADX INFO: loaded from: classes.dex */
public final class C2108p2 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1997j2 f8798e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f8799f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f8800g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C2289z3 f8801h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2108p2(C2289z3 c2289z3, C1997j2 c1997j2, String str, String str2) {
        super(c2289z3, true);
        this.f8798e = c1997j2;
        this.f8799f = str;
        this.f8800g = str2;
        Objects.requireNonNull(c2289z3);
        this.f8801h = c2289z3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        ((InterfaceC2197u1) C9177s.m37507l(this.f8801h.m11483m())).setCurrentScreenByScionActivityInfo(this.f8798e, this.f8799f, this.f8800g, this.f8743a);
    }
}
