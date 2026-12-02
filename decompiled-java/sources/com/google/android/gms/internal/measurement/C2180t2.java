package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t2 */
/* JADX INFO: loaded from: classes.dex */
public final class C2180t2 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f8901e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C2289z3 f8902f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2180t2(C2289z3 c2289z3, String str) {
        super(c2289z3, true);
        this.f8901e = str;
        Objects.requireNonNull(c2289z3);
        this.f8902f = c2289z3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        ((InterfaceC2197u1) C9177s.m37507l(this.f8902f.m11483m())).beginAdUnitExposure(this.f8901e, this.f8744b);
    }
}
