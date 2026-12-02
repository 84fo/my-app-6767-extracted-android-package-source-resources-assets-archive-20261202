package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n2 */
/* JADX INFO: loaded from: classes.dex */
public final class C2072n2 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f8739e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f8740f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Bundle f8741g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C2289z3 f8742h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2072n2(C2289z3 c2289z3, String str, String str2, Bundle bundle) {
        super(c2289z3, true);
        this.f8739e = str;
        this.f8740f = str2;
        this.f8741g = bundle;
        Objects.requireNonNull(c2289z3);
        this.f8742h = c2289z3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        ((InterfaceC2197u1) C9177s.m37507l(this.f8742h.m11483m())).clearConditionalUserProperty(this.f8739e, this.f8740f, this.f8741g);
    }
}
