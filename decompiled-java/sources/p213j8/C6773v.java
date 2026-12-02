package p213j8;

import java.util.Iterator;
import java.util.concurrent.Executor;
import p044c8.AbstractC1509o;
import p241k8.InterfaceC6995d;
import p267l8.InterfaceC7479b;

/* JADX INFO: renamed from: j8.v */
/* JADX INFO: loaded from: classes.dex */
public class C6773v {

    /* JADX INFO: renamed from: a */
    public final Executor f26169a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6995d f26170b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC6775x f26171c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC7479b f26172d;

    public C6773v(Executor executor, InterfaceC6995d interfaceC6995d, InterfaceC6775x interfaceC6775x, InterfaceC7479b interfaceC7479b) {
        this.f26169a = executor;
        this.f26170b = interfaceC6995d;
        this.f26171c = interfaceC6775x;
        this.f26172d = interfaceC7479b;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m28710a(C6773v c6773v) {
        Iterator<AbstractC1509o> it = c6773v.f26170b.mo29431j0().iterator();
        while (it.hasNext()) {
            c6773v.f26171c.mo28679b(it.next(), 1);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public void m28712c() {
        this.f26169a.execute(new Runnable() { // from class: j8.t
            @Override // java.lang.Runnable
            public final void run() {
                C6773v c6773v = this.f26167a;
                c6773v.f26172d.mo29493b(new InterfaceC7479b.a() { // from class: j8.u
                    @Override // p267l8.InterfaceC7479b.a
                    /* JADX INFO: renamed from: j */
                    public final Object mo27594j() {
                        return C6773v.m28710a(c6773v);
                    }
                });
            }
        });
    }
}
