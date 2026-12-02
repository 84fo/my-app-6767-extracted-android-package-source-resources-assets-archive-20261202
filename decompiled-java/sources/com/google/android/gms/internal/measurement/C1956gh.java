package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.gh */
/* JADX INFO: loaded from: classes.dex */
public final class C1956gh extends AbstractC2013k {

    /* JADX INFO: renamed from: c */
    public final Callable f8476c;

    public C1956gh(String str, Callable callable) {
        super("internal.appMetadata");
        this.f8476c = callable;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2013k
    /* JADX INFO: renamed from: h */
    public final InterfaceC2123q mo10119h(C2272y4 c2272y4, List list) {
        try {
            return C1832a7.m9996a(this.f8476c.call());
        } catch (Exception unused) {
            return InterfaceC2123q.f8819Co;
        }
    }
}
