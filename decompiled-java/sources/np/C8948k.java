package np;

import com.withpersona.sdk2.inquiry.internal.C3237f;
import com.withpersona.sdk2.inquiry.internal.network.C3266e;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: np.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C8948k {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C3266e> f34150a;

    public C8948k(InterfaceC12702i<C3266e> interfaceC12702i) {
        this.f34150a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C8948k m36656a(InterfaceC12702i<C3266e> interfaceC12702i) {
        return new C8948k(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C3237f m36657c(String str, C3266e c3266e) {
        return new C3237f(str, c3266e);
    }

    /* JADX INFO: renamed from: b */
    public C3237f m36658b(String str) {
        return m36657c(str, this.f34150a.get());
    }
}
