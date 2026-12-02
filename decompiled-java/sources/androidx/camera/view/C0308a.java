package androidx.camera.view;

import androidx.camera.view.C0308a;
import androidx.p637lifecycle.C0685d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p144g0.C5555r1;
import p144g0.InterfaceC5561t;
import p297n0.AbstractC8549u;
import p297n0.InterfaceC8443a3;
import p297n0.InterfaceC8464e0;
import p297n0.InterfaceC8520o0;
import p297n0.InterfaceC8525p0;
import p372q0.C10212c;
import p404r0.C10567d;
import p404r0.C10577n;
import p404r0.InterfaceC10564a;
import p404r0.InterfaceC10566c;
import p446t.InterfaceC11160a;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: androidx.camera.view.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0308a implements InterfaceC8443a3.a<InterfaceC8525p0.a> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8520o0 f1563a;

    /* JADX INFO: renamed from: b */
    public final C0685d0<PreviewView.EnumC0307e> f1564b;

    /* JADX INFO: renamed from: c */
    public PreviewView.EnumC0307e f1565c;

    /* JADX INFO: renamed from: d */
    public final AbstractC0310c f1566d;

    /* JADX INFO: renamed from: e */
    public InterfaceFutureC10017x<Void> f1567e;

    /* JADX INFO: renamed from: f */
    public boolean f1568f = false;

    /* JADX INFO: renamed from: androidx.camera.view.a$a */
    public class a implements InterfaceC10566c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f1569a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC5561t f1570b;

        public a(List list, InterfaceC5561t interfaceC5561t) {
            this.f1569a = list;
            this.f1570b = interfaceC5561t;
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            C0308a.this.f1567e = null;
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            C0308a.this.f1567e = null;
            if (this.f1569a.isEmpty()) {
                return;
            }
            Iterator it = this.f1569a.iterator();
            while (it.hasNext()) {
                ((InterfaceC8520o0) this.f1570b).mo34771v((AbstractC8549u) it.next());
            }
            this.f1569a.clear();
        }
    }

    /* JADX INFO: renamed from: androidx.camera.view.a$b */
    public class b extends AbstractC8549u {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C13018c.a f1572a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC5561t f1573b;

        public b(C13018c.a aVar, InterfaceC5561t interfaceC5561t) {
            this.f1572a = aVar;
            this.f1573b = interfaceC5561t;
        }

        @Override // p297n0.AbstractC8549u
        /* JADX INFO: renamed from: b */
        public void mo1467b(int i10, InterfaceC8464e0 interfaceC8464e0) {
            this.f1572a.m49680c(null);
            ((InterfaceC8520o0) this.f1573b).mo34771v(this);
        }
    }

    public C0308a(InterfaceC8520o0 interfaceC8520o0, C0685d0<PreviewView.EnumC0307e> c0685d0, AbstractC0310c abstractC0310c) {
        this.f1563a = interfaceC8520o0;
        this.f1564b = c0685d0;
        this.f1566d = abstractC0310c;
        synchronized (this) {
            this.f1565c = c0685d0.mo3592f();
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m1610b(C0308a c0308a, InterfaceC5561t interfaceC5561t, List list, C13018c.a aVar) {
        c0308a.getClass();
        b bVar = c0308a.new b(aVar, interfaceC5561t);
        list.add(bVar);
        ((InterfaceC8520o0) interfaceC5561t).mo34758f(C10212c.m40915b(), bVar);
        return "waitForCaptureResult";
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Void m1612d(C0308a c0308a, Void r10) {
        c0308a.getClass();
        c0308a.m1618i(PreviewView.EnumC0307e.STREAMING);
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m1614e() {
        InterfaceFutureC10017x<Void> interfaceFutureC10017x = this.f1567e;
        if (interfaceFutureC10017x != null) {
            interfaceFutureC10017x.cancel(false);
            this.f1567e = null;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m1615f() {
        m1614e();
    }

    @Override // p297n0.InterfaceC8443a3.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo1613a(InterfaceC8525p0.a aVar) {
        if (aVar == InterfaceC8525p0.a.CLOSING || aVar == InterfaceC8525p0.a.CLOSED || aVar == InterfaceC8525p0.a.RELEASING || aVar == InterfaceC8525p0.a.RELEASED) {
            m1618i(PreviewView.EnumC0307e.IDLE);
            if (this.f1568f) {
                this.f1568f = false;
                m1614e();
                return;
            }
            return;
        }
        if ((aVar == InterfaceC8525p0.a.OPENING || aVar == InterfaceC8525p0.a.OPEN || aVar == InterfaceC8525p0.a.PENDING_OPEN) && !this.f1568f) {
            m1617h(this.f1563a);
            this.f1568f = true;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m1617h(InterfaceC5561t interfaceC5561t) {
        m1618i(PreviewView.EnumC0307e.IDLE);
        ArrayList arrayList = new ArrayList();
        C10567d c10567dM41828f = C10567d.m41825c(m1619j(interfaceC5561t, arrayList)).m41829g(new InterfaceC10564a() { // from class: p1.o
            @Override // p404r0.InterfaceC10564a
            public final InterfaceFutureC10017x apply(Object obj) {
                return this.f37139a.f1566d.mo1648i();
            }
        }, C10212c.m40915b()).m41828f(new InterfaceC11160a() { // from class: p1.p
            @Override // p446t.InterfaceC11160a
            public final Object apply(Object obj) {
                return C0308a.m1612d(this.f37144a, (Void) obj);
            }
        }, C10212c.m40915b());
        this.f1567e = c10567dM41828f;
        C10577n.m41839j(c10567dM41828f, new a(arrayList, interfaceC5561t), C10212c.m40915b());
    }

    /* JADX INFO: renamed from: i */
    public void m1618i(PreviewView.EnumC0307e enumC0307e) {
        synchronized (this) {
            try {
                if (this.f1565c.equals(enumC0307e)) {
                    return;
                }
                this.f1565c = enumC0307e;
                C5555r1.m25289a("StreamStateObserver", "Update Preview stream state to " + enumC0307e);
                this.f1564b.mo3599m(enumC0307e);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceFutureC10017x<Void> m1619j(final InterfaceC5561t interfaceC5561t, final List<AbstractC8549u> list) {
        return C13018c.m49677a(new C13018c.c() { // from class: p1.q
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C0308a.m1610b(this.f37146a, interfaceC5561t, list, aVar);
            }
        });
    }

    @Override // p297n0.InterfaceC8443a3.a
    public void onError(Throwable th2) {
        m1615f();
        m1618i(PreviewView.EnumC0307e.IDLE);
    }
}
