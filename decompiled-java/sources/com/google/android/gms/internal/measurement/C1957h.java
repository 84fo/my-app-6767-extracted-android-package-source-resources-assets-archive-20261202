package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1957h implements InterfaceC2123q {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2123q f8477a;

    /* JADX INFO: renamed from: b */
    public final String f8478b;

    public C1957h(String str) {
        this.f8477a = InterfaceC2123q.f8819Co;
        this.f8478b = str;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: a */
    public final InterfaceC2123q mo10508a() {
        return new C1957h(this.f8478b, this.f8477a.mo10508a());
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC2123q m10634b() {
        return this.f8477a;
    }

    /* JADX INFO: renamed from: c */
    public final String m10635c() {
        return this.f8478b;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: e */
    public final InterfaceC2123q mo10304e(String str, C2272y4 c2272y4, List list) {
        throw new IllegalStateException("Control does not have functions");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1957h)) {
            return false;
        }
        C1957h c1957h = (C1957h) obj;
        return this.f8478b.equals(c1957h.f8478b) && this.f8477a.equals(c1957h.f8477a);
    }

    public final int hashCode() {
        return (this.f8478b.hashCode() * 31) + this.f8477a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final String zzc() {
        throw new IllegalStateException("Control is not a String");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Double zzd() {
        throw new IllegalStateException("Control is not a double");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Boolean zze() {
        throw new IllegalStateException("Control is not a boolean");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Iterator zzf() {
        return null;
    }

    public C1957h(String str, InterfaceC2123q interfaceC2123q) {
        this.f8477a = interfaceC2123q;
        this.f8478b = str;
    }
}
