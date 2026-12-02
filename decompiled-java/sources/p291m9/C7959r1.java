package p291m9;

import android.app.Dialog;

/* JADX INFO: renamed from: m9.r1 */
/* JADX INFO: loaded from: classes.dex */
public final class C7959r1 extends AbstractC7952p0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Dialog f30002a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RunnableC7962s1 f30003b;

    public C7959r1(RunnableC7962s1 runnableC7962s1, Dialog dialog) {
        this.f30003b = runnableC7962s1;
        this.f30002a = dialog;
    }

    @Override // p291m9.AbstractC7952p0
    /* JADX INFO: renamed from: a */
    public final void mo32576a() {
        this.f30003b.f30007b.m32590o();
        if (this.f30002a.isShowing()) {
            this.f30002a.dismiss();
        }
    }
}
