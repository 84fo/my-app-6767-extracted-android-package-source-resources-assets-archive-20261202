package p527wa;

import com.google.android.gms.common.api.Status;
import p291m9.InterfaceC7924g;
import p457tb.C11292k;

/* JADX INFO: renamed from: wa.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC12540j0 extends InterfaceC7924g.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11292k f45881a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12544l0 f45882b;

    public BinderC12540j0(C12544l0 c12544l0, C11292k c11292k) {
        this.f45882b = c12544l0;
        this.f45881a = c11292k;
    }

    @Override // p291m9.InterfaceC7924g
    /* JADX INFO: renamed from: j1 */
    public final void mo32481j1(Status status) {
        if (this.f45881a.m44266e(null)) {
            if (status.m9749F3()) {
                this.f45882b.f45890d.f45892b.m44264c(null);
            } else {
                this.f45882b.f45890d.f45892b.m44263b(C12527d.m48094a(status, "Indexing error, please try again."));
            }
        }
    }
}
