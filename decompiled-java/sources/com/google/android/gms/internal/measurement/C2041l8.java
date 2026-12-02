package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l8 */
/* JADX INFO: loaded from: classes.dex */
public final class C2041l8 extends ContentObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2078n8 f8556a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2041l8(C2078n8 c2078n8, Handler handler) {
        super(null);
        Objects.requireNonNull(c2078n8);
        this.f8556a = c2078n8;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        this.f8556a.m11011b().set(true);
    }
}
