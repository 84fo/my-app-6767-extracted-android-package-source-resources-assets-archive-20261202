package p297n0;

import java.util.Collection;
import p144g0.AbstractC5576w2;
import p144g0.InterfaceC5529l;
import p144g0.InterfaceC5533m;
import p144g0.InterfaceC5561t;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: n0.p0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8525p0 extends InterfaceC5529l, AbstractC5576w2.c {

    /* JADX INFO: renamed from: n0.p0$a */
    public enum a {
        RELEASED(false),
        RELEASING(true),
        CLOSED(false),
        PENDING_OPEN(false),
        CLOSING(true),
        OPENING(true),
        OPEN(true),
        CONFIGURED(true);


        /* JADX INFO: renamed from: a */
        public final boolean f32592a;

        a(boolean z10) {
            this.f32592a = z10;
        }

        /* JADX INFO: renamed from: b */
        public boolean m35083b() {
            return this.f32592a;
        }
    }

    /* JADX INFO: renamed from: a */
    InterfaceFutureC10017x<Void> mo6144a();

    /* JADX INFO: renamed from: b */
    InterfaceC8443a3<a> mo6145b();

    @Override // p144g0.InterfaceC5529l
    /* JADX INFO: renamed from: c */
    default InterfaceC5533m mo18610c() {
        return mo6146e();
    }

    @Override // p144g0.InterfaceC5529l
    /* JADX INFO: renamed from: d */
    default InterfaceC5561t mo18611d() {
        return mo6150k();
    }

    /* JADX INFO: renamed from: e */
    InterfaceC8505l0 mo6146e();

    /* JADX INFO: renamed from: f */
    default InterfaceC8482h0 mo34796f() {
        return C8500k0.m34945a();
    }

    /* JADX INFO: renamed from: h */
    default void mo34797h(boolean z10) {
    }

    /* JADX INFO: renamed from: i */
    void mo6148i(Collection<AbstractC5576w2> collection);

    /* JADX INFO: renamed from: j */
    void mo6149j(Collection<AbstractC5576w2> collection);

    /* JADX INFO: renamed from: k */
    InterfaceC8520o0 mo6150k();

    /* JADX INFO: renamed from: l */
    default boolean mo34798l() {
        return mo18611d().mo25311i() == 0;
    }

    /* JADX INFO: renamed from: o */
    default void mo34799o(InterfaceC8482h0 interfaceC8482h0) {
    }

    /* JADX INFO: renamed from: p */
    default void mo35081p() {
    }

    /* JADX INFO: renamed from: q */
    default boolean mo6153q() {
        return true;
    }

    /* JADX INFO: renamed from: r */
    default void mo34800r(boolean z10) {
    }
}
