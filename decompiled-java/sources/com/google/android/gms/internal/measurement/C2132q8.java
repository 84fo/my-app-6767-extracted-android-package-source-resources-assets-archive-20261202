package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q8 */
/* JADX INFO: loaded from: classes.dex */
public final class C2132q8 extends ContentObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2186t8 f8833a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2132q8(C2186t8 c2186t8, Handler handler) {
        super(null);
        Objects.requireNonNull(c2186t8);
        this.f8833a = c2186t8;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        this.f8833a.m11213e();
    }
}
