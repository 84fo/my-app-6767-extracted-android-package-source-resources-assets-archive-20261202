package p518w0;

import androidx.camera.core.InterfaceC0298d;
import p144g0.InterfaceC5519i1;
import p297n0.C8470f0;
import p297n0.EnumC8440a0;
import p297n0.EnumC8452c0;
import p297n0.EnumC8569y;
import p297n0.InterfaceC8464e0;

/* JADX INFO: renamed from: w0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C12395f extends C12390a<InterfaceC0298d> {
    public C12395f(int i10, InterfaceC12392c.a<InterfaceC0298d> aVar) {
        super(i10, aVar);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p518w0.C12390a, p518w0.InterfaceC12392c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo47831b(InterfaceC0298d interfaceC0298d) {
        if (m47855d(interfaceC0298d.mo1438L2())) {
            super.mo47831b(interfaceC0298d);
        } else {
            this.f45570d.mo47848a((T) interfaceC0298d);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m47855d(InterfaceC5519i1 interfaceC5519i1) {
        InterfaceC8464e0 interfaceC8464e0M34801a = C8470f0.m34801a(interfaceC5519i1);
        if (interfaceC8464e0M34801a == null) {
            return false;
        }
        return (interfaceC8464e0M34801a.mo6190g() == EnumC8440a0.LOCKED_FOCUSED || interfaceC8464e0M34801a.mo6190g() == EnumC8440a0.PASSIVE_FOCUSED) && interfaceC8464e0M34801a.mo6193j() == EnumC8569y.CONVERGED && interfaceC8464e0M34801a.mo6191h() == EnumC8452c0.CONVERGED;
    }
}
