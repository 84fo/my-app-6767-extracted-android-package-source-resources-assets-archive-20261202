package p282m0;

import android.util.Log;
import androidx.camera.core.AbstractC0296b;
import androidx.camera.core.InterfaceC0298d;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p144g0.C5515h1;
import p144g0.C5555r1;
import p353p0.C9844z;
import p372q0.C10212c;
import p404r0.C10577n;
import p404r0.InterfaceC10566c;
import p549x2.C12774c;
import p549x2.C12778g;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: m0.f1 */
/* JADX INFO: loaded from: classes.dex */
public class C7745f1 implements InterfaceC7733b1, AbstractC0296b.a, AbstractC7763l1.a {

    /* JADX INFO: renamed from: b */
    public final InterfaceC7735c0 f29413b;

    /* JADX INFO: renamed from: c */
    public C7738d0 f29414c;

    /* JADX INFO: renamed from: d */
    public C7789y0 f29415d;

    /* JADX INFO: renamed from: e */
    public final List<C7789y0> f29416e;

    /* JADX INFO: renamed from: a */
    public final Deque<AbstractC7763l1> f29412a = new ArrayDeque();

    /* JADX INFO: renamed from: f */
    public boolean f29417f = false;

    /* JADX INFO: renamed from: m0.f1$a */
    public class a implements InterfaceC10566c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C7766n f29418a;

        public a(C7766n c7766n) {
            this.f29418a = c7766n;
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            C7745f1.this.f29413b.mo25124c();
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            if (this.f29418a.m32018b()) {
                return;
            }
            int iM34957f = this.f29418a.m32017a().get(0).m34957f();
            if (th2 instanceof C5515h1) {
                C7745f1.this.f29414c.m31942j(InterfaceC7733b1.a.m31926c(iM34957f, (C5515h1) th2));
            } else {
                C7745f1.this.f29414c.m31942j(InterfaceC7733b1.a.m31926c(iM34957f, new C5515h1(2, "Failed to submit capture request", th2)));
            }
            C7745f1.this.f29413b.mo25124c();
        }
    }

    public C7745f1(InterfaceC7735c0 interfaceC7735c0) {
        C9844z.m39373b();
        this.f29413b = interfaceC7735c0;
        this.f29416e = new ArrayList();
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m31956h(C7745f1 c7745f1) {
        c7745f1.f29415d = null;
        c7745f1.m31959j();
    }

    @Override // androidx.camera.core.AbstractC0296b.a
    /* JADX INFO: renamed from: a */
    public void mo1443a(InterfaceC0298d interfaceC0298d) {
        C10212c.m40918e().execute(new Runnable() { // from class: m0.e1
            @Override // java.lang.Runnable
            public final void run() {
                this.f29409a.m31959j();
            }
        });
    }

    @Override // p282m0.InterfaceC7733b1
    /* JADX INFO: renamed from: b */
    public void mo31922b(AbstractC7763l1 abstractC7763l1) {
        C9844z.m39373b();
        this.f29412a.offer(abstractC7763l1);
        m31959j();
    }

    @Override // p282m0.InterfaceC7733b1
    /* JADX INFO: renamed from: c */
    public void mo31923c() {
        C9844z.m39373b();
        C5515h1 c5515h1 = new C5515h1(3, "Camera is closed.", null);
        Iterator<AbstractC7763l1> it = this.f29412a.iterator();
        while (it.hasNext()) {
            it.next().m32012x(c5515h1);
        }
        this.f29412a.clear();
        ArrayList arrayList = new ArrayList(this.f29416e);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((C7789y0) obj).m32100m(c5515h1);
        }
    }

    @Override // p282m0.InterfaceC7733b1
    /* JADX INFO: renamed from: d */
    public void mo31924d(C7738d0 c7738d0) {
        C9844z.m39373b();
        this.f29414c = c7738d0;
        c7738d0.m31943k(this);
    }

    @Override // p282m0.InterfaceC7733b1
    /* JADX INFO: renamed from: e */
    public void mo31925e() {
        C9844z.m39373b();
        this.f29417f = false;
        m31959j();
    }

    @Override // p282m0.AbstractC7763l1.a
    /* JADX INFO: renamed from: f */
    public void mo31957f(AbstractC7763l1 abstractC7763l1) {
        C9844z.m39373b();
        C5555r1.m25289a("TakePictureManagerImpl", "Add a new request for retrying.");
        this.f29412a.addFirst(abstractC7763l1);
        m31959j();
    }

    /* JADX INFO: renamed from: i */
    public boolean m31958i() {
        return this.f29415d != null;
    }

    /* JADX INFO: renamed from: j */
    public void m31959j() {
        C9844z.m39373b();
        Log.d("TakePictureManagerImpl", "Issue the next TakePictureRequest.");
        if (m31958i()) {
            Log.d("TakePictureManagerImpl", "There is already a request in-flight.");
            return;
        }
        if (this.f29417f) {
            Log.d("TakePictureManagerImpl", "The class is paused.");
            return;
        }
        if (this.f29414c.m31940h() == 0) {
            Log.d("TakePictureManagerImpl", "Too many acquire images. Close image to be able to process next.");
            return;
        }
        AbstractC7763l1 abstractC7763l1Poll = this.f29412a.poll();
        if (abstractC7763l1Poll == null) {
            Log.d("TakePictureManagerImpl", "No new request.");
            return;
        }
        C7789y0 c7789y0 = new C7789y0(abstractC7763l1Poll, this);
        m31961l(c7789y0);
        C12774c<C7766n, C7783v0> c12774cM31937e = this.f29414c.m31937e(abstractC7763l1Poll, c7789y0, c7789y0.m32103p());
        C7766n c7766n = c12774cM31937e.f46429a;
        Objects.requireNonNull(c7766n);
        C7783v0 c7783v0 = c12774cM31937e.f46430b;
        Objects.requireNonNull(c7783v0);
        this.f29414c.m31945m(c7783v0);
        c7789y0.m32107t(m31960k(c7766n));
    }

    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC10017x<Void> m31960k(C7766n c7766n) {
        C9844z.m39373b();
        this.f29413b.mo25123b();
        InterfaceFutureC10017x<Void> interfaceFutureC10017xMo25122a = this.f29413b.mo25122a(c7766n.m32017a());
        C10577n.m41839j(interfaceFutureC10017xMo25122a, new a(c7766n), C10212c.m40918e());
        return interfaceFutureC10017xMo25122a;
    }

    /* JADX INFO: renamed from: l */
    public final void m31961l(final C7789y0 c7789y0) {
        C12778g.m48589i(!m31958i());
        this.f29415d = c7789y0;
        c7789y0.m32103p().mo39979a(new Runnable() { // from class: m0.c1
            @Override // java.lang.Runnable
            public final void run() {
                C7745f1.m31956h(this.f29395a);
            }
        }, C10212c.m40915b());
        this.f29416e.add(c7789y0);
        c7789y0.m32104q().mo39979a(new Runnable() { // from class: m0.d1
            @Override // java.lang.Runnable
            public final void run() {
                this.f29405a.f29416e.remove(c7789y0);
            }
        }, C10212c.m40915b());
    }

    @Override // p282m0.InterfaceC7733b1
    public void pause() {
        C9844z.m39373b();
        this.f29417f = true;
        C7789y0 c7789y0 = this.f29415d;
        if (c7789y0 != null) {
            c7789y0.m32101n();
        }
    }
}
