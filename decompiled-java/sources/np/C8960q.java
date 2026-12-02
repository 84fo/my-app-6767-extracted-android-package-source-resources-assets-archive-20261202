package np;

import android.content.Context;
import p265l6.InterfaceC7468s;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: np.q */
/* JADX INFO: loaded from: classes3.dex */
public final class C8960q implements InterfaceC12697d<InterfaceC7468s> {

    /* JADX INFO: renamed from: a */
    public final C8954n f34188a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<Context> f34189b;

    public C8960q(C8954n c8954n, InterfaceC12702i<Context> interfaceC12702i) {
        this.f34188a = c8954n;
        this.f34189b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C8960q m36692a(C8954n c8954n, InterfaceC12702i<Context> interfaceC12702i) {
        return new C8960q(c8954n, interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC7468s m36693c(C8954n c8954n, Context context) {
        return (InterfaceC7468s) C12701h.m48415e(c8954n.m36674c(context));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC7468s get() {
        return m36693c(this.f34188a, this.f34189b.get());
    }
}
