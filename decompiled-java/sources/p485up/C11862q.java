package p485up;

import com.withpersona.sdk2.inquiry.internal.network.C3267f;
import p396qq.InterfaceC10352a;
import p445sw.C11158y;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: up.q */
/* JADX INFO: loaded from: classes3.dex */
public final class C11862q implements InterfaceC12697d<InterfaceC10352a> {

    /* JADX INFO: renamed from: a */
    public final C3267f f43492a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11158y> f43493b;

    public C11862q(C3267f c3267f, InterfaceC12702i<C11158y> interfaceC12702i) {
        this.f43492a = c3267f;
        this.f43493b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C11862q m45924a(C3267f c3267f, InterfaceC12702i<C11158y> interfaceC12702i) {
        return new C11862q(c3267f, interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC10352a m45925c(C3267f c3267f, C11158y c11158y) {
        return (InterfaceC10352a) C12701h.m48415e(c3267f.m17460l(c11158y));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC10352a get() {
        return m45925c(this.f43492a, this.f43493b.get());
    }
}
