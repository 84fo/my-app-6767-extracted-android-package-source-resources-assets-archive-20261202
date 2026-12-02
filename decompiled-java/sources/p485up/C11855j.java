package p485up;

import com.withpersona.sdk2.inquiry.internal.network.C3267f;
import p445sw.C11158y;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: up.j */
/* JADX INFO: loaded from: classes3.dex */
public final class C11855j implements InterfaceC12697d<InterfaceC11868w> {

    /* JADX INFO: renamed from: a */
    public final C3267f f43483a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11158y> f43484b;

    public C11855j(C3267f c3267f, InterfaceC12702i<C11158y> interfaceC12702i) {
        this.f43483a = c3267f;
        this.f43484b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C11855j m45903a(C3267f c3267f, InterfaceC12702i<C11158y> interfaceC12702i) {
        return new C11855j(c3267f, interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC11868w m45904c(C3267f c3267f, C11158y c11158y) {
        return (InterfaceC11868w) C12701h.m48415e(c3267f.m17457e(c11158y));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC11868w get() {
        return m45904c(this.f43483a, this.f43484b.get());
    }
}
