package p590yd;

import android.app.PendingIntent;
import android.os.Bundle;
import p457tb.C11292k;
import p619zd.C13809i;

/* JADX INFO: renamed from: yd.l */
/* JADX INFO: loaded from: classes2.dex */
public final class BinderC13196l extends BinderC13195k {
    public BinderC13196l(C13197m c13197m, C11292k c11292k, String str) {
        super(c13197m, new C13809i("OnRequestInstallCallback"), c11292k);
    }

    @Override // p590yd.BinderC13195k, p619zd.InterfaceC13808h
    /* JADX INFO: renamed from: l */
    public final void mo50392l(Bundle bundle) {
        super.mo50392l(bundle);
        this.f48359b.m44266e(new C13189e((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
