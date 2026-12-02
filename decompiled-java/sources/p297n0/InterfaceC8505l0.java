package p297n0;

import java.util.Collections;
import java.util.List;
import p144g0.C5507f1;
import p144g0.C5534m0;
import p144g0.C5538n0;
import p144g0.InterfaceC5533m;
import p282m0.InterfaceC7764m;
import p404r0.C10577n;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: n0.l0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8505l0 extends InterfaceC5533m {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC8505l0 f32502a = new b();

    /* JADX INFO: renamed from: n0.l0$a */
    public class a implements InterfaceC7764m {
        public a() {
        }

        @Override // p282m0.InterfaceC7764m
        /* JADX INFO: renamed from: a */
        public InterfaceFutureC10017x<Void> mo32015a() {
            return C10577n.m41845p(null);
        }

        @Override // p282m0.InterfaceC7764m
        /* JADX INFO: renamed from: b */
        public InterfaceFutureC10017x<Void> mo32016b() {
            return C10577n.m41845p(null);
        }
    }

    /* JADX INFO: renamed from: n0.l0$b */
    public class b implements InterfaceC8505l0 {
        @Override // p144g0.InterfaceC5533m
        /* JADX INFO: renamed from: a */
        public InterfaceFutureC10017x<Void> mo25252a(boolean z10) {
            return C10577n.m41845p(null);
        }

        @Override // p297n0.InterfaceC8505l0
        /* JADX INFO: renamed from: b */
        public void mo34724b(C8523o3.b bVar) {
        }

        @Override // p297n0.InterfaceC8505l0
        /* JADX INFO: renamed from: c */
        public void mo34725c() {
        }

        @Override // p144g0.InterfaceC5533m
        /* JADX INFO: renamed from: e */
        public InterfaceFutureC10017x<Void> mo25253e(float f10) {
            return C10577n.m41845p(null);
        }

        @Override // p297n0.InterfaceC8505l0
        /* JADX INFO: renamed from: f */
        public InterfaceFutureC10017x<List<Void>> mo6197f(List<C8506l1> list, int i10, int i11) {
            return C10577n.m41845p(Collections.EMPTY_LIST);
        }

        @Override // p144g0.InterfaceC5533m
        /* JADX INFO: renamed from: g */
        public InterfaceFutureC10017x<Void> mo25254g(float f10) {
            return C10577n.m41845p(null);
        }

        @Override // p297n0.InterfaceC8505l0
        /* JADX INFO: renamed from: i */
        public void mo34728i(int i10) {
        }

        @Override // p297n0.InterfaceC8505l0
        /* JADX INFO: renamed from: j */
        public InterfaceC8516n1 mo34729j() {
            return null;
        }

        @Override // p297n0.InterfaceC8505l0
        /* JADX INFO: renamed from: l */
        public void mo34731l(InterfaceC8516n1 interfaceC8516n1) {
        }

        @Override // p297n0.InterfaceC8505l0
        /* JADX INFO: renamed from: n */
        public void mo34733n() {
        }

        @Override // p144g0.InterfaceC5533m
        /* JADX INFO: renamed from: o */
        public InterfaceFutureC10017x<C5538n0> mo25255o(C5534m0 c5534m0) {
            return C10577n.m41845p(C5538n0.m25276b());
        }
    }

    /* JADX INFO: renamed from: n0.l0$c */
    public static final class c extends Exception {

        /* JADX INFO: renamed from: a */
        public C8559w f32504a;

        public c(C8559w c8559w) {
            this.f32504a = c8559w;
        }
    }

    /* JADX INFO: renamed from: n0.l0$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo34950a();

        /* JADX INFO: renamed from: b */
        void mo34951b(List<C8506l1> list);
    }

    /* JADX INFO: renamed from: b */
    void mo34724b(C8523o3.b bVar);

    /* JADX INFO: renamed from: c */
    void mo34725c();

    /* JADX INFO: renamed from: d */
    default void mo34726d() {
    }

    /* JADX INFO: renamed from: f */
    InterfaceFutureC10017x<List<Void>> mo6197f(List<C8506l1> list, int i10, int i11);

    /* JADX INFO: renamed from: h */
    default void mo34727h(C5507f1.j jVar) {
    }

    /* JADX INFO: renamed from: i */
    void mo34728i(int i10);

    /* JADX INFO: renamed from: j */
    InterfaceC8516n1 mo34729j();

    /* JADX INFO: renamed from: k */
    default void mo34730k() {
    }

    /* JADX INFO: renamed from: l */
    void mo34731l(InterfaceC8516n1 interfaceC8516n1);

    /* JADX INFO: renamed from: m */
    default InterfaceFutureC10017x<InterfaceC7764m> mo34732m(int i10, int i11) {
        return C10577n.m41845p(new a());
    }

    /* JADX INFO: renamed from: n */
    void mo34733n();
}
