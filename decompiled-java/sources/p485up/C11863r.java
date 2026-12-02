package p485up;

import com.withpersona.sdk2.inquiry.internal.network.C3267f;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: up.r */
/* JADX INFO: loaded from: classes3.dex */
public final class C11863r implements InterfaceC12697d<String> {

    /* JADX INFO: renamed from: a */
    public final C3267f f43494a;

    public C11863r(C3267f c3267f) {
        this.f43494a = c3267f;
    }

    /* JADX INFO: renamed from: a */
    public static C11863r m45927a(C3267f c3267f) {
        return new C11863r(c3267f);
    }

    /* JADX INFO: renamed from: c */
    public static String m45928c(C3267f c3267f) {
        return (String) C12701h.m48415e(c3267f.getServerEndpoint());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return m45928c(this.f43494a);
    }
}
