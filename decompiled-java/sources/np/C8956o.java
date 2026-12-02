package np;

import android.app.Application;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: np.o */
/* JADX INFO: loaded from: classes3.dex */
public final class C8956o implements InterfaceC12697d<Application> {

    /* JADX INFO: renamed from: a */
    public final C8954n f34185a;

    public C8956o(C8954n c8954n) {
        this.f34185a = c8954n;
    }

    /* JADX INFO: renamed from: a */
    public static Application m36679a(C8954n c8954n) {
        return (Application) C12701h.m48415e(c8954n.m36672a());
    }

    /* JADX INFO: renamed from: b */
    public static C8956o m36680b(C8954n c8954n) {
        return new C8956o(c8954n);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Application get() {
        return m36679a(this.f34185a);
    }
}
