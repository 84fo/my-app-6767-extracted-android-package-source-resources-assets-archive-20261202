package p192i8;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import p044c8.AbstractC1503i;
import p044c8.AbstractC1509o;
import p044c8.C1514t;
import p070d8.InterfaceC3591e;
import p070d8.InterfaceC3599m;
import p213j8.InterfaceC6775x;
import p241k8.InterfaceC6995d;
import p267l8.InterfaceC7479b;
import p615z7.InterfaceC13752j;

/* JADX INFO: renamed from: i8.c */
/* JADX INFO: loaded from: classes.dex */
public class C6451c implements InterfaceC6453e {

    /* JADX INFO: renamed from: f */
    public static final Logger f25034f = Logger.getLogger(C1514t.class.getName());

    /* JADX INFO: renamed from: a */
    public final InterfaceC6775x f25035a;

    /* JADX INFO: renamed from: b */
    public final Executor f25036b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC3591e f25037c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC6995d f25038d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC7479b f25039e;

    public C6451c(Executor executor, InterfaceC3591e interfaceC3591e, InterfaceC6775x interfaceC6775x, InterfaceC6995d interfaceC6995d, InterfaceC7479b interfaceC7479b) {
        this.f25036b = executor;
        this.f25037c = interfaceC3591e;
        this.f25035a = interfaceC6775x;
        this.f25038d = interfaceC6995d;
        this.f25039e = interfaceC7479b;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m27595b(C6451c c6451c, AbstractC1509o abstractC1509o, AbstractC1503i abstractC1503i) {
        c6451c.f25038d.mo29430S1(abstractC1509o, abstractC1503i);
        c6451c.f25035a.mo28679b(abstractC1509o, 1);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m27596c(final C6451c c6451c, final AbstractC1509o abstractC1509o, InterfaceC13752j interfaceC13752j, AbstractC1503i abstractC1503i) {
        c6451c.getClass();
        try {
            InterfaceC3599m interfaceC3599mMo19084a = c6451c.f25037c.mo19084a(abstractC1509o.mo8186b());
            if (interfaceC3599mMo19084a == null) {
                String str = String.format("Transport backend '%s' is not registered", abstractC1509o.mo8186b());
                f25034f.warning(str);
                interfaceC13752j.mo8223a(new IllegalArgumentException(str));
            } else {
                final AbstractC1503i abstractC1503iMo330b = interfaceC3599mMo19084a.mo330b(abstractC1503i);
                c6451c.f25039e.mo29493b(new InterfaceC7479b.a() { // from class: i8.b
                    @Override // p267l8.InterfaceC7479b.a
                    /* JADX INFO: renamed from: j */
                    public final Object mo27594j() {
                        return C6451c.m27595b(this.f25031a, abstractC1509o, abstractC1503iMo330b);
                    }
                });
                interfaceC13752j.mo8223a(null);
            }
        } catch (Exception e10) {
            f25034f.warning("Error scheduling event " + e10.getMessage());
            interfaceC13752j.mo8223a(e10);
        }
    }

    @Override // p192i8.InterfaceC6453e
    /* JADX INFO: renamed from: a */
    public void mo27597a(final AbstractC1509o abstractC1509o, final AbstractC1503i abstractC1503i, final InterfaceC13752j interfaceC13752j) {
        this.f25036b.execute(new Runnable() { // from class: i8.a
            @Override // java.lang.Runnable
            public final void run() {
                C6451c.m27596c(this.f25027a, abstractC1509o, interfaceC13752j, abstractC1503i);
            }
        });
    }
}
