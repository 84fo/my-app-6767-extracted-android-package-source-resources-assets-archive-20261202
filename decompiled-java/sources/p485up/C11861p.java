package p485up;

import com.withpersona.sdk2.inquiry.internal.network.C3267f;
import p445sw.C11158y;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: up.p */
/* JADX INFO: loaded from: classes3.dex */
public final class C11861p implements InterfaceC12697d<InterfaceC11870y> {

    /* JADX INFO: renamed from: a */
    public final C3267f f43490a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11158y> f43491b;

    public C11861p(C3267f c3267f, InterfaceC12702i<C11158y> interfaceC12702i) {
        this.f43490a = c3267f;
        this.f43491b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C11861p m45921a(C3267f c3267f, InterfaceC12702i<C11158y> interfaceC12702i) {
        return new C11861p(c3267f, interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC11870y m45922c(C3267f c3267f, C11158y c11158y) {
        return (InterfaceC11870y) C12701h.m48415e(c3267f.m17459k(c11158y));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC11870y get() {
        return m45922c(this.f43490a, this.f43491b.get());
    }
}
