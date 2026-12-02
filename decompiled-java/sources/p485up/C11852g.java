package p485up;

import com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeService;
import com.withpersona.sdk2.inquiry.internal.network.C3267f;
import p445sw.C11158y;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: up.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C11852g implements InterfaceC12697d<FallbackModeService> {

    /* JADX INFO: renamed from: a */
    public final C3267f f43477a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11158y> f43478b;

    public C11852g(C3267f c3267f, InterfaceC12702i<C11158y> interfaceC12702i) {
        this.f43477a = c3267f;
        this.f43478b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C11852g m45894a(C3267f c3267f, InterfaceC12702i<C11158y> interfaceC12702i) {
        return new C11852g(c3267f, interfaceC12702i);
    }

    /* JADX INFO: renamed from: b */
    public static FallbackModeService m45895b(C3267f c3267f, C11158y c11158y) {
        return (FallbackModeService) C12701h.m48415e(c3267f.m17454b(c11158y));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public FallbackModeService get() {
        return m45895b(this.f43477a, this.f43478b.get());
    }
}
