package p485up;

import com.withpersona.sdk2.inquiry.internal.network.C3267f;
import java.util.Set;
import p313nn.InterfaceC8784b0;
import p313nn.InterfaceC8788d0;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: up.u */
/* JADX INFO: loaded from: classes3.dex */
public final class C11866u implements InterfaceC12697d<InterfaceC8788d0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Set<InterfaceC8784b0<?>>> f43499a;

    public C11866u(InterfaceC12702i<Set<InterfaceC8784b0<?>>> interfaceC12702i) {
        this.f43499a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C11866u m45936a(InterfaceC12702i<Set<InterfaceC8784b0<?>>> interfaceC12702i) {
        return new C11866u(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC8788d0 m45937c(Set<InterfaceC8784b0<?>> set) {
        return (InterfaceC8788d0) C12701h.m48415e(C3267f.m17452p(set));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC8788d0 get() {
        return m45937c(this.f43499a.get());
    }
}
