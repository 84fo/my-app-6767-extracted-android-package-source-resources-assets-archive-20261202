package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1938g implements InterfaceC2123q {

    /* JADX INFO: renamed from: a */
    public final boolean f8456a;

    public C1938g(Boolean bool) {
        this.f8456a = bool == null ? false : bool.booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: a */
    public final InterfaceC2123q mo10508a() {
        return new C1938g(Boolean.valueOf(this.f8456a));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: e */
    public final InterfaceC2123q mo10304e(String str, C2272y4 c2272y4, List list) {
        if ("toString".equals(str)) {
            return new C2195u(Boolean.toString(this.f8456a));
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", Boolean.toString(this.f8456a), str));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1938g) && this.f8456a == ((C1938g) obj).f8456a;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f8456a).hashCode();
    }

    public final String toString() {
        return String.valueOf(this.f8456a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final String zzc() {
        return Boolean.toString(this.f8456a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Double zzd() {
        return Double.valueOf(true != this.f8456a ? 0.0d : 1.0d);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Boolean zze() {
        return Boolean.valueOf(this.f8456a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Iterator zzf() {
        return null;
    }
}
