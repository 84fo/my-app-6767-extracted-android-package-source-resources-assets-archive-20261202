package np;

import android.content.Context;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: np.p */
/* JADX INFO: loaded from: classes3.dex */
public final class C8958p implements InterfaceC12697d<Context> {

    /* JADX INFO: renamed from: a */
    public final C8954n f34186a;

    public C8958p(C8954n c8954n) {
        this.f34186a = c8954n;
    }

    /* JADX INFO: renamed from: a */
    public static Context m36686a(C8954n c8954n) {
        return (Context) C12701h.m48415e(c8954n.m36673b());
    }

    /* JADX INFO: renamed from: b */
    public static C8958p m36687b(C8954n c8954n) {
        return new C8958p(c8954n);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Context get() {
        return m36686a(this.f34186a);
    }
}
