package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1920f0 implements InterfaceC1958h0 {

    /* JADX INFO: renamed from: a */
    public final C2272y4 f8444a;

    /* JADX INFO: renamed from: b */
    public final String f8445b;

    public C1920f0(C2272y4 c2272y4, String str) {
        this.f8444a = c2272y4;
        this.f8445b = str;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1958h0
    /* JADX INFO: renamed from: a */
    public final C2272y4 mo10523a(InterfaceC2123q interfaceC2123q) {
        C2272y4 c2272y4M11442c = this.f8444a.m11442c();
        c2272y4M11442c.m11446g(this.f8445b, interfaceC2123q);
        return c2272y4M11442c;
    }
}
