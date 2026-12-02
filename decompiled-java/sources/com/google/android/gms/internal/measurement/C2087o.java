package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o */
/* JADX INFO: loaded from: classes.dex */
public final class C2087o implements InterfaceC2123q {
    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: a */
    public final InterfaceC2123q mo10508a() {
        return InterfaceC2123q.f8820Do;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: e */
    public final InterfaceC2123q mo10304e(String str, C2272y4 c2272y4, List list) {
        throw new IllegalStateException(String.format("null has no function %s", str));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof C2087o;
    }

    public final int hashCode() {
        return 1;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final String zzc() {
        return "null";
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Double zzd() {
        return Double.valueOf(0.0d);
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
