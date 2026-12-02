package np;

import com.withpersona.sdk2.inquiry.internal.C3273p;
import com.withpersona.sdk2.inquiry.internal.network.C3266e;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: np.j0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8947j0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C3266e> f34149a;

    public C8947j0(InterfaceC12702i<C3266e> interfaceC12702i) {
        this.f34149a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C8947j0 m36653a(InterfaceC12702i<C3266e> interfaceC12702i) {
        return new C8947j0(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C3273p m36654c(String str, C3266e c3266e) {
        return new C3273p(str, c3266e);
    }

    /* JADX INFO: renamed from: b */
    public C3273p m36655b(String str) {
        return m36654c(str, this.f34149a.get());
    }
}
