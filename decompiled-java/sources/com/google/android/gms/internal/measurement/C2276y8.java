package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y8 */
/* JADX INFO: loaded from: classes.dex */
public final class C2276y8 extends ContentObserver {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2276y8(C1834a9 c1834a9, Handler handler) {
        super(null);
        Objects.requireNonNull(c1834a9);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        AbstractC2115p9.m11076c();
    }
}
