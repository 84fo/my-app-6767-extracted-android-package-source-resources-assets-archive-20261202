package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r2 */
/* JADX INFO: loaded from: classes.dex */
public final class C2144r2 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Bundle f8852e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C2289z3 f8853f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2144r2(C2289z3 c2289z3, Bundle bundle) {
        super(c2289z3, true);
        this.f8852e = bundle;
        Objects.requireNonNull(c2289z3);
        this.f8853f = c2289z3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        ((InterfaceC2197u1) C9177s.m37507l(this.f8853f.m11483m())).setConsentThirdParty(this.f8852e, this.f8743a);
    }
}
