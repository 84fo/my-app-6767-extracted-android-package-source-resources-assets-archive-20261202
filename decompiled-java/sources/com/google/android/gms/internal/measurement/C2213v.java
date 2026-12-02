package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v */
/* JADX INFO: loaded from: classes.dex */
public final class C2213v implements InterfaceC2123q {
    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: a */
    public final InterfaceC2123q mo10508a() {
        return InterfaceC2123q.f8819Co;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: e */
    public final InterfaceC2123q mo10304e(String str, C2272y4 c2272y4, List list) {
        throw new IllegalStateException(String.format("Undefined has no function %s", str));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof C2213v;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final String zzc() {
        return "undefined";
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Double zzd() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Boolean zze() {
        return Boolean.FALSE;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Iterator zzf() {
        return null;
    }
}
