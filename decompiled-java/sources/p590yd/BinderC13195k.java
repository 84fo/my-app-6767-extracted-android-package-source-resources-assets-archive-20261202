package p590yd;

import android.os.Bundle;
import p457tb.C11292k;
import p619zd.AbstractBinderC13807g;
import p619zd.C13809i;
import p619zd.C13820t;

/* JADX INFO: renamed from: yd.k */
/* JADX INFO: loaded from: classes2.dex */
public class BinderC13195k extends AbstractBinderC13807g {

    /* JADX INFO: renamed from: a */
    public final C13809i f48358a;

    /* JADX INFO: renamed from: b */
    public final C11292k f48359b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C13197m f48360c;

    public BinderC13195k(C13197m c13197m, C13809i c13809i, C11292k c11292k) {
        this.f48360c = c13197m;
        this.f48358a = c13809i;
        this.f48359b = c11292k;
    }

    @Override // p619zd.InterfaceC13808h
    /* JADX INFO: renamed from: l */
    public void mo50392l(Bundle bundle) {
        C13820t c13820t = this.f48360c.f48362a;
        if (c13820t != null) {
            c13820t.m52353u(this.f48359b);
        }
        this.f48358a.m52329c("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
