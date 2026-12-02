package p021b1;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p282m0.InterfaceC7764m;
import p297n0.C8454c2;
import p297n0.C8506l1;
import p297n0.InterfaceC8505l0;
import p372q0.C10212c;
import p404r0.C10567d;
import p404r0.C10577n;
import p404r0.InterfaceC10564a;
import p549x2.C12778g;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: b1.p */
/* JADX INFO: loaded from: classes.dex */
public class C1099p extends C8454c2 {

    /* JADX INFO: renamed from: c */
    public final C1090g.a f4554c;

    public C1099p(InterfaceC8505l0 interfaceC8505l0, C1090g.a aVar) {
        super(interfaceC8505l0);
        this.f4554c = aVar;
    }

    @Override // p297n0.C8454c2, p297n0.InterfaceC8505l0
    /* JADX INFO: renamed from: f */
    public InterfaceFutureC10017x<List<Void>> mo6197f(final List<C8506l1> list, int i10, int i11) {
        C12778g.m48582b(list.size() == 1, "Only support one capture config.");
        final InterfaceFutureC10017x<InterfaceC7764m> interfaceFutureC10017xMo34732m = mo34732m(i10, 1);
        return C10577n.m41840k(Collections.singletonList(C10567d.m41825c(interfaceFutureC10017xMo34732m).m41829g(new InterfaceC10564a() { // from class: b1.m
            @Override // p404r0.InterfaceC10564a
            public final InterfaceFutureC10017x apply(Object obj) {
                return ((InterfaceC7764m) interfaceFutureC10017xMo34732m.get()).mo32015a();
            }
        }, C10212c.m40915b()).m41829g(new InterfaceC10564a() { // from class: b1.n
            @Override // p404r0.InterfaceC10564a
            public final InterfaceFutureC10017x apply(Object obj) {
                C1099p c1099p = this.f4551a;
                List list2 = list;
                return c1099p.f4554c.mo6097a(c1099p.m6198s((C8506l1) list2.get(0)), c1099p.m6199t((C8506l1) list2.get(0)));
            }
        }, C10212c.m40915b()).m41829g(new InterfaceC10564a() { // from class: b1.o
            @Override // p404r0.InterfaceC10564a
            public final InterfaceFutureC10017x apply(Object obj) {
                return ((InterfaceC7764m) interfaceFutureC10017xMo34732m.get()).mo32016b();
            }
        }, C10212c.m40915b())));
    }

    /* JADX INFO: renamed from: s */
    public final int m6198s(C8506l1 c8506l1) {
        Integer num = (Integer) c8506l1.m34958g().mo34744h(C8506l1.f32506j, 100);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    /* JADX INFO: renamed from: t */
    public final int m6199t(C8506l1 c8506l1) {
        Integer num = (Integer) c8506l1.m34958g().mo34744h(C8506l1.f32505i, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }
}
