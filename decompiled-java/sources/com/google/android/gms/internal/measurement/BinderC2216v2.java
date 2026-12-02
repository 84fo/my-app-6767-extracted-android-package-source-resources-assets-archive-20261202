package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v2 */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC2216v2 extends AbstractBinderC2287z1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Runnable f8937a;

    public BinderC2216v2(C2234w2 c2234w2, Runnable runnable) {
        this.f8937a = runnable;
        Objects.requireNonNull(c2234w2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1827a2
    public final void zze() {
        this.f8937a.run();
    }
}
