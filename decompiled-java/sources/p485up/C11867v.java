package p485up;

import com.withpersona.sdk2.inquiry.internal.network.C3267f;
import p228js.InterfaceC6916a;
import p445sw.C11158y;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: up.v */
/* JADX INFO: loaded from: classes3.dex */
public final class C11867v implements InterfaceC12697d<InterfaceC6916a> {

    /* JADX INFO: renamed from: a */
    public final C3267f f43500a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11158y> f43501b;

    public C11867v(C3267f c3267f, InterfaceC12702i<C11158y> interfaceC12702i) {
        this.f43500a = c3267f;
        this.f43501b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C11867v m45939a(C3267f c3267f, InterfaceC12702i<C11158y> interfaceC12702i) {
        return new C11867v(c3267f, interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC6916a m45940c(C3267f c3267f, C11158y c11158y) {
        return (InterfaceC6916a) C12701h.m48415e(c3267f.m17464q(c11158y));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC6916a get() {
        return m45940c(this.f43500a, this.f43501b.get());
    }
}
