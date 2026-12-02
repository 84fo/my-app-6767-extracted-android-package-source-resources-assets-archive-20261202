package p118f1;

import p144g0.C5572v2;
import p144g0.InterfaceC5561t;
import p297n0.C8526p1;
import p297n0.EnumC8444a4;
import p297n0.InterfaceC8443a3;

/* JADX INFO: renamed from: f1.a2 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4773a2 {

    /* JADX INFO: renamed from: f1.a2$a */
    public enum a {
        ACTIVE_STREAMING,
        ACTIVE_NON_STREAMING,
        INACTIVE
    }

    /* JADX INFO: renamed from: a */
    void mo22636a(C5572v2 c5572v2);

    /* JADX INFO: renamed from: b */
    default void mo22637b(C5572v2 c5572v2, EnumC8444a4 enumC8444a4, boolean z10) {
        mo22636a(c5572v2);
    }

    /* JADX INFO: renamed from: c */
    default InterfaceC8443a3<AbstractC4827s> mo22638c() {
        return C8526p1.m35085f(null);
    }

    /* JADX INFO: renamed from: d */
    default void mo22639d(a aVar) {
    }

    /* JADX INFO: renamed from: e */
    default InterfaceC8443a3<AbstractC4793g1> mo22640e() {
        return AbstractC4793g1.f19195c;
    }

    /* JADX INFO: renamed from: f */
    default InterfaceC4796h1 mo22641f(InterfaceC5561t interfaceC5561t, int i10) {
        return InterfaceC4796h1.f19201a;
    }

    /* JADX INFO: renamed from: g */
    default InterfaceC8443a3<Boolean> mo22642g() {
        return C8526p1.m35085f(Boolean.FALSE);
    }
}
