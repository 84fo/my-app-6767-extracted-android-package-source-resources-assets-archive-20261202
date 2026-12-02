package p485up;

import com.withpersona.sdk2.inquiry.internal.network.C3267f;
import com.withpersona.sdk2.inquiry.network.upload.UploadService;
import p445sw.C11158y;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: up.t */
/* JADX INFO: loaded from: classes3.dex */
public final class C11865t implements InterfaceC12697d<UploadService> {

    /* JADX INFO: renamed from: a */
    public final C3267f f43497a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11158y> f43498b;

    public C11865t(C3267f c3267f, InterfaceC12702i<C11158y> interfaceC12702i) {
        this.f43497a = c3267f;
        this.f43498b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C11865t m45933a(C3267f c3267f, InterfaceC12702i<C11158y> interfaceC12702i) {
        return new C11865t(c3267f, interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static UploadService m45934c(C3267f c3267f, C11158y c11158y) {
        return (UploadService) C12701h.m48415e(c3267f.m17463o(c11158y));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UploadService get() {
        return m45934c(this.f43497a, this.f43498b.get());
    }
}
