package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x3 */
/* JADX INFO: loaded from: classes.dex */
public final class C2253x3 {

    /* JADX INFO: renamed from: a */
    public final C2267y f8996a;

    /* JADX INFO: renamed from: b */
    public final C2272y4 f8997b;

    /* JADX INFO: renamed from: c */
    public final C2272y4 f8998c;

    /* JADX INFO: renamed from: d */
    public final C1852b8 f8999d;

    public C2253x3() {
        C2267y c2267y = new C2267y();
        this.f8996a = c2267y;
        C2272y4 c2272y4 = new C2272y4(null, c2267y);
        this.f8998c = c2272y4;
        this.f8997b = c2272y4.m11442c();
        C1852b8 c1852b8 = new C1852b8();
        this.f8999d = c1852b8;
        c2272y4.m11444e("require", new C1993ih(c1852b8));
        c1852b8.m10063a("internal.platform", new Callable() { // from class: com.google.android.gms.internal.measurement.b3
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new C2031kh();
            }
        });
        c2272y4.m11444e("runtime.counter", new C1994j(Double.valueOf(0.0d)));
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC2123q m11424a(C2272y4 c2272y4, C1947g8... c1947g8Arr) {
        InterfaceC2123q interfaceC2123qM9997b = InterfaceC2123q.f8819Co;
        for (C1947g8 c1947g8 : c1947g8Arr) {
            interfaceC2123qM9997b = C1832a7.m9997b(c1947g8);
            C2291z5.m11508l(this.f8998c);
            if ((interfaceC2123qM9997b instanceof C2141r) || (interfaceC2123qM9997b instanceof C2105p)) {
                interfaceC2123qM9997b = this.f8996a.m11438b(c2272y4, interfaceC2123qM9997b);
            }
        }
        return interfaceC2123qM9997b;
    }
}
