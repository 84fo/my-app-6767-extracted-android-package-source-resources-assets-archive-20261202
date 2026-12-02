package p509vo;

import java.util.Set;
import p313nn.InterfaceC8784b0;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;
import p569xo.C12911z;

/* JADX INFO: renamed from: vo.c0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C12154c0 implements InterfaceC12697d<Set<InterfaceC8784b0<?>>> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C12911z> f44318a;

    public C12154c0(InterfaceC12702i<C12911z> interfaceC12702i) {
        this.f44318a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C12154c0 m46910a(InterfaceC12702i<C12911z> interfaceC12702i) {
        return new C12154c0(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static Set<InterfaceC8784b0<?>> m46911c(C12911z c12911z) {
        return (Set) C12701h.m48415e(C12144a0.m46837b(c12911z));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Set<InterfaceC8784b0<?>> get() {
        return m46911c(this.f44318a.get());
    }
}
