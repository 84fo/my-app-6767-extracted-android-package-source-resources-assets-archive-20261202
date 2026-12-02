package p354p1;

import java.util.Objects;
import p353p0.C9844z;
import p404r0.C10577n;
import p446t.InterfaceC11160a;
import p549x2.C12774c;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: p1.n */
/* JADX INFO: loaded from: classes.dex */
public class C9871n<T> {

    /* JADX INFO: renamed from: a */
    public C12774c<C13018c.a<Void>, T> f37136a;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m39446a(C9871n c9871n, Object obj, C13018c.a aVar) {
        C12774c<C13018c.a<Void>, T> c12774c = c9871n.f37136a;
        if (c12774c != null) {
            C13018c.a<Void> aVar2 = c12774c.f46429a;
            Objects.requireNonNull(aVar2);
            aVar2.m49681d();
        }
        c9871n.f37136a = new C12774c<>(aVar, obj);
        return "PendingValue " + obj;
    }

    /* JADX INFO: renamed from: b */
    public void m39447b(InterfaceC11160a<T, InterfaceFutureC10017x<Void>> interfaceC11160a) {
        C9844z.m39373b();
        C12774c<C13018c.a<Void>, T> c12774c = this.f37136a;
        if (c12774c != null) {
            InterfaceFutureC10017x<Void> interfaceFutureC10017xApply = interfaceC11160a.apply(c12774c.f46430b);
            C13018c.a<Void> aVar = this.f37136a.f46429a;
            Objects.requireNonNull(aVar);
            C10577n.m41849t(interfaceFutureC10017xApply, aVar);
            this.f37136a = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public InterfaceFutureC10017x<Void> m39448c(final T t8) {
        C9844z.m39373b();
        return C13018c.m49677a(new C13018c.c() { // from class: p1.m
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C9871n.m39446a(this.f37133a, t8, aVar);
            }
        });
    }
}
