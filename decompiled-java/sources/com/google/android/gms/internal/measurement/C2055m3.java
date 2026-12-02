package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m3 */
/* JADX INFO: loaded from: classes.dex */
public final class C2055m3 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Long f8577e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f8578f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f8579g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Bundle f8580h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ boolean f8581i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f8582j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C2289z3 f8583k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2055m3(C2289z3 c2289z3, Long l10, String str, String str2, Bundle bundle, boolean z10, boolean z11) {
        super(c2289z3, true);
        this.f8577e = l10;
        this.f8578f = str;
        this.f8579g = str2;
        this.f8580h = bundle;
        this.f8581i = z10;
        this.f8582j = z11;
        Objects.requireNonNull(c2289z3);
        this.f8583k = c2289z3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        Long l10 = this.f8577e;
        ((InterfaceC2197u1) C9177s.m37507l(this.f8583k.m11483m())).logEvent(this.f8578f, this.f8579g, this.f8580h, this.f8581i, this.f8582j, l10 == null ? this.f8743a : l10.longValue());
    }
}
