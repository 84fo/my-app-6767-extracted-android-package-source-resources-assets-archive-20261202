package p297n0;

import android.view.Surface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeoutException;
import p404r0.C10577n;
import p404r0.InterfaceC10566c;
import p549x2.C12778g;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: n0.x1 */
/* JADX INFO: loaded from: classes.dex */
public final class C8566x1 {

    /* JADX INFO: renamed from: n0.x1$a */
    public class a implements InterfaceC10566c<List<Surface>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f32765a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C13018c.a f32766b;

        public a(boolean z10, C13018c.a aVar) {
            this.f32765a = z10;
            this.f32766b = aVar;
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<Surface> list) {
            C12778g.m48587g(list);
            ArrayList arrayList = new ArrayList(list);
            if (this.f32765a) {
                arrayList.removeAll(Collections.singleton(null));
            }
            this.f32766b.m49680c(arrayList);
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            if (th2 instanceof TimeoutException) {
                this.f32766b.m49683f(th2);
            } else {
                this.f32766b.m49680c(Collections.EMPTY_LIST);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m35213a(final InterfaceFutureC10017x interfaceFutureC10017x, Executor executor, boolean z10, Collection collection, C13018c.a aVar) {
        aVar.m49678a(new Runnable() { // from class: n0.w1
            @Override // java.lang.Runnable
            public final void run() {
                interfaceFutureC10017x.cancel(true);
            }
        }, executor);
        C10577n.m41839j(interfaceFutureC10017x, new a(z10, aVar), executor);
        return "surfaceList[" + collection + "]";
    }

    /* JADX INFO: renamed from: c */
    public static void m35215c(List<AbstractC8551u1> list) {
        Iterator<AbstractC8551u1> it = list.iterator();
        while (it.hasNext()) {
            it.next().m35145e();
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m35216d(List<AbstractC8551u1> list) throws AbstractC8551u1.a {
        if (list.isEmpty()) {
            return;
        }
        int i10 = 0;
        do {
            try {
                list.get(i10).m35152l();
                i10++;
            } catch (AbstractC8551u1.a e10) {
                for (int i11 = i10 - 1; i11 >= 0; i11--) {
                    list.get(i11).m35145e();
                }
                throw e10;
            }
        } while (i10 < list.size());
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceFutureC10017x<List<Surface>> m35217e(final Collection<AbstractC8551u1> collection, final boolean z10, long j10, final Executor executor, ScheduledExecutorService scheduledExecutorService) {
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC8551u1> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(C10577n.m41848s(it.next().m35150j()));
        }
        final InterfaceFutureC10017x interfaceFutureC10017xM41847r = C10577n.m41847r(j10, scheduledExecutorService, C10577n.m41852w(arrayList));
        return C13018c.m49677a(new C13018c.c() { // from class: n0.v1
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C8566x1.m35213a(interfaceFutureC10017xM41847r, executor, z10, collection, aVar);
            }
        });
    }
}
