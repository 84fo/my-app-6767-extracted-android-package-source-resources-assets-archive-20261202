package p485up;

import com.withpersona.sdk2.inquiry.internal.network.C3267f;
import gs.InterfaceC5999c;
import p445sw.C11158y;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: up.s */
/* JADX INFO: loaded from: classes3.dex */
public final class C11864s implements InterfaceC12697d<InterfaceC5999c> {

    /* JADX INFO: renamed from: a */
    public final C3267f f43495a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11158y> f43496b;

    public C11864s(C3267f c3267f, InterfaceC12702i<C11158y> interfaceC12702i) {
        this.f43495a = c3267f;
        this.f43496b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C11864s m45930a(C3267f c3267f, InterfaceC12702i<C11158y> interfaceC12702i) {
        return new C11864s(c3267f, interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC5999c m45931c(C3267f c3267f, C11158y c11158y) {
        return (InterfaceC5999c) C12701h.m48415e(c3267f.m17462n(c11158y));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC5999c get() {
        return m45931c(this.f43495a, this.f43496b.get());
    }
}
