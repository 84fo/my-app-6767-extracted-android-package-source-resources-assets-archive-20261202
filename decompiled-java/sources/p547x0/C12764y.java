package p547x0;

import java.util.Objects;
import java.util.concurrent.Executor;
import p144g0.AbstractC5537n;
import p144g0.C5515h1;
import p144g0.InterfaceC5531l1;
import p549x2.C12778g;
import p549x2.InterfaceC12772a;
import p579y1.C13018c;

/* JADX INFO: renamed from: x0.y */
/* JADX INFO: loaded from: classes.dex */
public class C12764y {

    /* JADX INFO: renamed from: a */
    public final Executor f46406a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC5531l1 f46407b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12772a<Throwable> f46408c;

    public C12764y(AbstractC5537n abstractC5537n) {
        C12778g.m48581a(abstractC5537n.m25273g() == 4);
        this.f46406a = abstractC5537n.m25269c();
        InterfaceC5531l1 interfaceC5531l1M25270d = abstractC5537n.m25270d();
        Objects.requireNonNull(interfaceC5531l1M25270d);
        this.f46407b = interfaceC5531l1M25270d;
        this.f46408c = abstractC5537n.m25268b();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m48530a(final C12764y c12764y, final InterfaceC5531l1.a aVar, final C13018c.a aVar2) {
        c12764y.f46406a.execute(new Runnable() { // from class: x0.x
            @Override // java.lang.Runnable
            public final void run() {
                C12764y c12764y2 = this.f46401a;
                aVar2.m49680c(c12764y2.f46407b.m25250a(aVar));
            }
        });
        return "InternalImageProcessor#process " + aVar.hashCode();
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC5531l1.b m48532c(final InterfaceC5531l1.a aVar) throws C5515h1 {
        try {
            return (InterfaceC5531l1.b) C13018c.m49677a(new C13018c.c() { // from class: x0.w
                @Override // p579y1.C13018c.c
                /* JADX INFO: renamed from: a */
                public final Object mo18588a(C13018c.a aVar2) {
                    return C12764y.m48530a(this.f46397a, aVar, aVar2);
                }
            }).get();
        } catch (Exception e10) {
            e = e10;
            if (e.getCause() != null) {
                e = e.getCause();
            }
            throw new C5515h1(0, "Failed to invoke ImageProcessor.", e);
        }
    }
}
