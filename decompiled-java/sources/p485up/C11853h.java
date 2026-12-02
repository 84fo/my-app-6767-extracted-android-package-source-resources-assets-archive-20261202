package p485up;

import com.withpersona.sdk2.inquiry.internal.network.C3267f;
import p445sw.C11158y;
import p484uo.InterfaceC11842b;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: up.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C11853h implements InterfaceC12697d<InterfaceC11842b> {

    /* JADX INFO: renamed from: a */
    public final C3267f f43479a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11158y> f43480b;

    public C11853h(C3267f c3267f, InterfaceC12702i<C11158y> interfaceC12702i) {
        this.f43479a = c3267f;
        this.f43480b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C11853h m45897a(C3267f c3267f, InterfaceC12702i<C11158y> interfaceC12702i) {
        return new C11853h(c3267f, interfaceC12702i);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC11842b m45898b(C3267f c3267f, C11158y c11158y) {
        return (InterfaceC11842b) C12701h.m48415e(c3267f.m17455c(c11158y));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC11842b get() {
        return m45898b(this.f43479a, this.f43480b.get());
    }
}
