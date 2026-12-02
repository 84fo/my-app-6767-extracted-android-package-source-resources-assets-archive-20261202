package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t9 */
/* JADX INFO: loaded from: classes.dex */
public final class C2525t9 {

    /* JADX INFO: renamed from: a */
    public Object f9561a;

    /* JADX INFO: renamed from: b */
    public C2569x9 f9562b;

    /* JADX INFO: renamed from: c */
    public C2591z9 f9563c = C2591z9.m12242j();

    /* JADX INFO: renamed from: d */
    public boolean f9564d;

    /* JADX INFO: renamed from: a */
    public final void m12141a() {
        this.f9561a = null;
        this.f9562b = null;
        this.f9563c.mo12109e(null);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12142b(Object obj) {
        this.f9564d = true;
        C2569x9 c2569x9 = this.f9562b;
        boolean z10 = c2569x9 != null && c2569x9.m12223c(obj);
        if (z10) {
            this.f9561a = null;
            this.f9562b = null;
            this.f9563c = null;
        }
        return z10;
    }

    public final void finalize() {
        C2591z9 c2591z9;
        C2569x9 c2569x9 = this.f9562b;
        if (c2569x9 != null && !c2569x9.isDone()) {
            c2569x9.m12224d(new C2536u9("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.f9561a))));
        }
        if (this.f9564d || (c2591z9 = this.f9563c) == null) {
            return;
        }
        c2591z9.mo12109e(null);
    }
}
