package p485up;

import com.withpersona.sdk2.inquiry.internal.network.C3267f;
import p366po.InterfaceC10092c;
import p445sw.C11158y;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: up.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C11851f implements InterfaceC12697d<InterfaceC10092c> {

    /* JADX INFO: renamed from: a */
    public final C3267f f43475a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11158y> f43476b;

    public C11851f(C3267f c3267f, InterfaceC12702i<C11158y> interfaceC12702i) {
        this.f43475a = c3267f;
        this.f43476b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C11851f m45891a(C3267f c3267f, InterfaceC12702i<C11158y> interfaceC12702i) {
        return new C11851f(c3267f, interfaceC12702i);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC10092c m45892b(C3267f c3267f, C11158y c11158y) {
        return (InterfaceC10092c) C12701h.m48415e(c3267f.m17453a(c11158y));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC10092c get() {
        return m45892b(this.f43475a, this.f43476b.get());
    }
}
