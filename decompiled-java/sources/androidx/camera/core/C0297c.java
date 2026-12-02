package androidx.camera.core;

import androidx.camera.core.C0297c;
import androidx.camera.core.InterfaceC0298d;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import p144g0.AbstractC5578x0;
import p297n0.InterfaceC8496j2;
import p372q0.C10212c;
import p404r0.C10577n;
import p404r0.InterfaceC10566c;

/* JADX INFO: renamed from: androidx.camera.core.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0297c extends AbstractC5578x0 {

    /* JADX INFO: renamed from: v */
    public final Executor f1479v;

    /* JADX INFO: renamed from: w */
    public final Object f1480w = new Object();

    /* JADX INFO: renamed from: x */
    public InterfaceC0298d f1481x;

    /* JADX INFO: renamed from: y */
    public b f1482y;

    /* JADX INFO: renamed from: androidx.camera.core.c$a */
    public class a implements InterfaceC10566c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ b f1483a;

        public a(b bVar) {
            this.f1483a = bVar;
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            this.f1483a.close();
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.c$b */
    public static class b extends AbstractC0296b {

        /* JADX INFO: renamed from: d */
        public final WeakReference<C0297c> f1485d;

        public b(InterfaceC0298d interfaceC0298d, C0297c c0297c) {
            super(interfaceC0298d);
            this.f1485d = new WeakReference<>(c0297c);
            m1441a(new AbstractC0296b.a() { // from class: g0.z0
                @Override // androidx.camera.core.AbstractC0296b.a
                /* JADX INFO: renamed from: a */
                public final void mo1443a(InterfaceC0298d interfaceC0298d2) {
                    C0297c.b.m1449c(this.f21883a, interfaceC0298d2);
                }
            });
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m1449c(b bVar, InterfaceC0298d interfaceC0298d) {
            final C0297c c0297c = bVar.f1485d.get();
            if (c0297c != null) {
                c0297c.f1479v.execute(new Runnable() { // from class: g0.a1
                    @Override // java.lang.Runnable
                    public final void run() {
                        c0297c.m1447w();
                    }
                });
            }
        }
    }

    public C0297c(Executor executor) {
        this.f1479v = executor;
    }

    @Override // p144g0.AbstractC5578x0
    /* JADX INFO: renamed from: d */
    public InterfaceC0298d mo1444d(InterfaceC8496j2 interfaceC8496j2) {
        return interfaceC8496j2.mo1454b();
    }

    @Override // p144g0.AbstractC5578x0
    /* JADX INFO: renamed from: f */
    public void mo1445f() {
        synchronized (this.f1480w) {
            try {
                InterfaceC0298d interfaceC0298d = this.f1481x;
                if (interfaceC0298d != null) {
                    interfaceC0298d.close();
                    this.f1481x = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p144g0.AbstractC5578x0
    /* JADX INFO: renamed from: l */
    public void mo1446l(InterfaceC0298d interfaceC0298d) {
        synchronized (this.f1480w) {
            try {
                if (!this.f21857u) {
                    interfaceC0298d.close();
                    return;
                }
                if (this.f1482y == null) {
                    b bVar = new b(interfaceC0298d, this);
                    this.f1482y = bVar;
                    C10577n.m41839j(m25455e(bVar), new a(bVar), C10212c.m40915b());
                } else {
                    if (interfaceC0298d.mo1438L2().getTimestamp() <= this.f1482y.mo1438L2().getTimestamp()) {
                        interfaceC0298d.close();
                    } else {
                        InterfaceC0298d interfaceC0298d2 = this.f1481x;
                        if (interfaceC0298d2 != null) {
                            interfaceC0298d2.close();
                        }
                        this.f1481x = interfaceC0298d;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public void m1447w() {
        synchronized (this.f1480w) {
            try {
                this.f1482y = null;
                InterfaceC0298d interfaceC0298d = this.f1481x;
                if (interfaceC0298d != null) {
                    this.f1481x = null;
                    mo1446l(interfaceC0298d);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
