package p485up;

import com.withpersona.sdk2.inquiry.governmentid.network.InterfaceC3224b;
import com.withpersona.sdk2.inquiry.internal.network.C3267f;
import p445sw.C11158y;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: up.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C11854i implements InterfaceC12697d<InterfaceC3224b> {

    /* JADX INFO: renamed from: a */
    public final C3267f f43481a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11158y> f43482b;

    public C11854i(C3267f c3267f, InterfaceC12702i<C11158y> interfaceC12702i) {
        this.f43481a = c3267f;
        this.f43482b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C11854i m45900a(C3267f c3267f, InterfaceC12702i<C11158y> interfaceC12702i) {
        return new C11854i(c3267f, interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC3224b m45901c(C3267f c3267f, C11158y c11158y) {
        return (InterfaceC3224b) C12701h.m48415e(c3267f.m17456d(c11158y));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC3224b get() {
        return m45901c(this.f43481a, this.f43482b.get());
    }
}
