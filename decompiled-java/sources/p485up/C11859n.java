package p485up;

import com.withpersona.sdk2.inquiry.internal.network.C3267f;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: up.n */
/* JADX INFO: loaded from: classes3.dex */
public final class C11859n implements InterfaceC12697d<Boolean> {

    /* JADX INFO: renamed from: a */
    public final C3267f f43488a;

    public C11859n(C3267f c3267f) {
        this.f43488a = c3267f;
    }

    /* JADX INFO: renamed from: a */
    public static C11859n m45915a(C3267f c3267f) {
        return new C11859n(c3267f);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m45916c(C3267f c3267f) {
        return c3267f.getRedactAppIdentifyingInformation();
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean get() {
        return Boolean.valueOf(m45916c(this.f43488a));
    }
}
