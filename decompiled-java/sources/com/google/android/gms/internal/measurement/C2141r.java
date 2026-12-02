package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r */
/* JADX INFO: loaded from: classes.dex */
public final class C2141r implements InterfaceC2123q {

    /* JADX INFO: renamed from: a */
    public final String f8848a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f8849b;

    public C2141r(String str, List list) {
        this.f8848a = str;
        ArrayList arrayList = new ArrayList();
        this.f8849b = arrayList;
        arrayList.addAll(list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: a */
    public final InterfaceC2123q mo10508a() {
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final String m11125b() {
        return this.f8848a;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m11126c() {
        return this.f8849b;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: e */
    public final InterfaceC2123q mo10304e(String str, C2272y4 c2272y4, List list) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2141r)) {
            return false;
        }
        C2141r c2141r = (C2141r) obj;
        String str = this.f8848a;
        if (str == null ? c2141r.f8848a == null : str.equals(c2141r.f8848a)) {
            return this.f8849b.equals(c2141r.f8849b);
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f8848a;
        return ((str != null ? str.hashCode() : 0) * 31) + this.f8849b.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final String zzc() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Double zzd() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Boolean zze() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Iterator zzf() {
        return null;
    }
}
