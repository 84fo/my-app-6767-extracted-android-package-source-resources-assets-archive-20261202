package p607z;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Log;
import androidx.camera.core.InterfaceC0298d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p001a0.C0008c0;
import p062d0.C3490a0;
import p062d0.C3492b0;
import p062d0.C3497g;
import p062d0.C3504n;
import p144g0.C5507f1;
import p144g0.C5515h1;
import p144g0.C5555r1;
import p282m0.InterfaceC7764m;
import p297n0.AbstractC8549u;
import p297n0.C8470f0;
import p297n0.C8503k3;
import p297n0.C8506l1;
import p297n0.C8531q1;
import p297n0.C8559w;
import p297n0.InterfaceC8464e0;
import p372q0.C10212c;
import p404r0.C10567d;
import p404r0.C10577n;
import p404r0.InterfaceC10564a;
import p446t.InterfaceC11160a;
import p577y.C12985a;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: z.g1 */
/* JADX INFO: loaded from: classes.dex */
public class C13485g1 {

    /* JADX INFO: renamed from: a */
    public final C13618y f49114a;

    /* JADX INFO: renamed from: b */
    public final C3492b0 f49115b;

    /* JADX INFO: renamed from: c */
    public final boolean f49116c;

    /* JADX INFO: renamed from: d */
    public final C8503k3 f49117d;

    /* JADX INFO: renamed from: e */
    public final Executor f49118e;

    /* JADX INFO: renamed from: f */
    public final ScheduledExecutorService f49119f;

    /* JADX INFO: renamed from: g */
    public final boolean f49120g;

    /* JADX INFO: renamed from: h */
    public int f49121h = 1;

    /* JADX INFO: renamed from: z.g1$a */
    public static class a implements e {

        /* JADX INFO: renamed from: a */
        public final C13618y f49122a;

        /* JADX INFO: renamed from: b */
        public final C3504n f49123b;

        /* JADX INFO: renamed from: c */
        public final int f49124c;

        /* JADX INFO: renamed from: d */
        public boolean f49125d = false;

        public a(C13618y c13618y, int i10, C3504n c3504n) {
            this.f49122a = c13618y;
            this.f49124c = i10;
            this.f49123b = c3504n;
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ Object m51250e(a aVar, C13018c.a aVar2) {
            aVar.f49122a.m51774I().m51399R(aVar2);
            aVar.f49123b.m18584b();
            return "AePreCapture";
        }

        @Override // p607z.C13485g1.e
        /* JADX INFO: renamed from: a */
        public InterfaceFutureC10017x<Boolean> mo51251a(TotalCaptureResult totalCaptureResult) {
            if (this.f49122a.m51792b0() || !C13485g1.m51241e(this.f49124c, totalCaptureResult)) {
                return C10577n.m41845p(Boolean.FALSE);
            }
            C5555r1.m25289a("Camera2CapturePipeline", "Trigger AE");
            this.f49125d = true;
            return C10567d.m41825c(C13018c.m49677a(new C13018c.c() { // from class: z.e1
                @Override // p579y1.C13018c.c
                /* JADX INFO: renamed from: a */
                public final Object mo18588a(C13018c.a aVar) {
                    return C13485g1.a.m51250e(this.f49084a, aVar);
                }
            })).m41828f(new InterfaceC11160a() { // from class: z.f1
                @Override // p446t.InterfaceC11160a
                public final Object apply(Object obj) {
                    return Boolean.TRUE;
                }
            }, C10212c.m40915b());
        }

        @Override // p607z.C13485g1.e
        /* JADX INFO: renamed from: b */
        public boolean mo51252b() {
            return this.f49124c == 0;
        }

        @Override // p607z.C13485g1.e
        /* JADX INFO: renamed from: c */
        public void mo51253c() {
            if (this.f49125d) {
                C5555r1.m25289a("Camera2CapturePipeline", "cancel TriggerAePreCapture");
                this.f49122a.m51774I().m51402o(false, true);
                this.f49123b.m18583a();
            }
        }
    }

    /* JADX INFO: renamed from: z.g1$b */
    public static class b implements e {

        /* JADX INFO: renamed from: a */
        public final C13618y f49126a;

        /* JADX INFO: renamed from: b */
        public boolean f49127b = false;

        public b(C13618y c13618y) {
            this.f49126a = c13618y;
        }

        @Override // p607z.C13485g1.e
        /* JADX INFO: renamed from: a */
        public InterfaceFutureC10017x<Boolean> mo51251a(TotalCaptureResult totalCaptureResult) {
            Integer num;
            int iIntValue;
            InterfaceFutureC10017x<Boolean> interfaceFutureC10017xM41845p = C10577n.m41845p(Boolean.TRUE);
            if (totalCaptureResult != null && (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)) != null && ((iIntValue = num.intValue()) == 1 || iIntValue == 2)) {
                C5555r1.m25289a("Camera2CapturePipeline", "TriggerAf? AF mode auto");
                Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num2 != null && num2.intValue() == 0) {
                    C5555r1.m25289a("Camera2CapturePipeline", "Trigger AF");
                    this.f49127b = true;
                    this.f49126a.m51774I().m51400S(null, false);
                }
            }
            return interfaceFutureC10017xM41845p;
        }

        @Override // p607z.C13485g1.e
        /* JADX INFO: renamed from: b */
        public boolean mo51252b() {
            return true;
        }

        @Override // p607z.C13485g1.e
        /* JADX INFO: renamed from: c */
        public void mo51253c() {
            if (this.f49127b) {
                C5555r1.m25289a("Camera2CapturePipeline", "cancel TriggerAF");
                this.f49126a.m51774I().m51402o(true, false);
            }
        }
    }

    /* JADX INFO: renamed from: z.g1$c */
    public static class c implements InterfaceC7764m {

        /* JADX INFO: renamed from: a */
        public final Executor f49128a;

        /* JADX INFO: renamed from: b */
        public final d f49129b;

        /* JADX INFO: renamed from: c */
        public int f49130c;

        public c(d dVar, Executor executor, int i10) {
            this.f49129b = dVar;
            this.f49128a = executor;
            this.f49130c = i10;
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ Object m51254c(c cVar, C13018c.a aVar) {
            cVar.f49129b.m51265j();
            aVar.m49680c(null);
            return "invokePostCaptureFuture";
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ Void m51255d(TotalCaptureResult totalCaptureResult) {
            return null;
        }

        @Override // p282m0.InterfaceC7764m
        /* JADX INFO: renamed from: a */
        public InterfaceFutureC10017x<Void> mo32015a() {
            C5555r1.m25289a("Camera2CapturePipeline", "invokePreCapture");
            return C10567d.m41825c(this.f49129b.m51266k(this.f49130c)).m41828f(new InterfaceC11160a() { // from class: z.i1
                @Override // p446t.InterfaceC11160a
                public final Object apply(Object obj) {
                    return C13485g1.c.m51255d((TotalCaptureResult) obj);
                }
            }, this.f49128a);
        }

        @Override // p282m0.InterfaceC7764m
        /* JADX INFO: renamed from: b */
        public InterfaceFutureC10017x<Void> mo32016b() {
            return C13018c.m49677a(new C13018c.c() { // from class: z.h1
                @Override // p579y1.C13018c.c
                /* JADX INFO: renamed from: a */
                public final Object mo18588a(C13018c.a aVar) {
                    return C13485g1.c.m51254c(this.f49212a, aVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: z.g1$d */
    public static class d {

        /* JADX INFO: renamed from: j */
        public static final long f49131j;

        /* JADX INFO: renamed from: k */
        public static final long f49132k;

        /* JADX INFO: renamed from: a */
        public final int f49133a;

        /* JADX INFO: renamed from: b */
        public final Executor f49134b;

        /* JADX INFO: renamed from: c */
        public final ScheduledExecutorService f49135c;

        /* JADX INFO: renamed from: d */
        public final C13618y f49136d;

        /* JADX INFO: renamed from: e */
        public final C3504n f49137e;

        /* JADX INFO: renamed from: f */
        public final boolean f49138f;

        /* JADX INFO: renamed from: g */
        public long f49139g = f49131j;

        /* JADX INFO: renamed from: h */
        public final List<e> f49140h = new ArrayList();

        /* JADX INFO: renamed from: i */
        public final e f49141i = new a();

        /* JADX INFO: renamed from: z.g1$d$a */
        public class a implements e {
            public a() {
            }

            @Override // p607z.C13485g1.e
            /* JADX INFO: renamed from: a */
            public InterfaceFutureC10017x<Boolean> mo51251a(TotalCaptureResult totalCaptureResult) {
                ArrayList arrayList = new ArrayList();
                Iterator<e> it = d.this.f49140h.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().mo51251a(totalCaptureResult));
                }
                return C10577n.m41853x(C10577n.m41840k(arrayList), new InterfaceC11160a() { // from class: z.p1
                    @Override // p446t.InterfaceC11160a
                    public final Object apply(Object obj) {
                        return Boolean.valueOf(((List) obj).contains(Boolean.TRUE));
                    }
                }, C10212c.m40915b());
            }

            @Override // p607z.C13485g1.e
            /* JADX INFO: renamed from: b */
            public boolean mo51252b() {
                Iterator<e> it = d.this.f49140h.iterator();
                while (it.hasNext()) {
                    if (it.next().mo51252b()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // p607z.C13485g1.e
            /* JADX INFO: renamed from: c */
            public void mo51253c() {
                Iterator<e> it = d.this.f49140h.iterator();
                while (it.hasNext()) {
                    it.next().mo51253c();
                }
            }
        }

        /* JADX INFO: renamed from: z.g1$d$b */
        public class b extends AbstractC8549u {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C13018c.a f49143a;

            public b(C13018c.a aVar) {
                this.f49143a = aVar;
            }

            @Override // p297n0.AbstractC8549u
            /* JADX INFO: renamed from: a */
            public void mo35139a(int i10) {
                this.f49143a.m49683f(new C5515h1(3, "Capture request is cancelled because camera is closed", null));
            }

            @Override // p297n0.AbstractC8549u
            /* JADX INFO: renamed from: b */
            public void mo1467b(int i10, InterfaceC8464e0 interfaceC8464e0) {
                this.f49143a.m49680c(null);
            }

            @Override // p297n0.AbstractC8549u
            /* JADX INFO: renamed from: c */
            public void mo35140c(int i10, C8559w c8559w) {
                this.f49143a.m49683f(new C5515h1(2, "Capture request failed with reason " + c8559w.m35184a(), null));
            }
        }

        static {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            f49131j = timeUnit.toNanos(1L);
            f49132k = timeUnit.toNanos(5L);
        }

        public d(int i10, Executor executor, ScheduledExecutorService scheduledExecutorService, C13618y c13618y, boolean z10, C3504n c3504n) {
            this.f49133a = i10;
            this.f49134b = executor;
            this.f49135c = scheduledExecutorService;
            this.f49136d = c13618y;
            this.f49138f = z10;
            this.f49137e = c3504n;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ InterfaceFutureC10017x m51256a(d dVar, int i10, TotalCaptureResult totalCaptureResult) {
            if (!dVar.f49136d.m51792b0() && C13485g1.m51241e(i10, totalCaptureResult)) {
                dVar.m51267l(f49132k);
            }
            return dVar.f49141i.mo51251a(totalCaptureResult);
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ InterfaceFutureC10017x m51259d(d dVar, Boolean bool) {
            dVar.getClass();
            return Boolean.TRUE.equals(bool) ? C13485g1.m51242i(dVar.f49139g, dVar.f49135c, dVar.f49136d, new f.a() { // from class: z.o1
                @Override // p607z.C13485g1.f.a
                /* JADX INFO: renamed from: a */
                public final boolean mo51273a(TotalCaptureResult totalCaptureResult) {
                    return C13485g1.m51240d(totalCaptureResult, false);
                }
            }) : C10577n.m41845p(null);
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ Object m51260e(d dVar, C8506l1.a aVar, C13018c.a aVar2) {
            dVar.getClass();
            aVar.m34970c(dVar.new b(aVar2));
            return "submitStillCapture";
        }

        /* JADX INFO: renamed from: f */
        public void m51261f(e eVar) {
            this.f49140h.add(eVar);
        }

        /* JADX INFO: renamed from: g */
        public final void m51262g(C8506l1.a aVar) {
            C12985a.a aVar2 = new C12985a.a();
            aVar2.m49587f(CaptureRequest.CONTROL_AE_MODE, 3);
            aVar.m34972e(aVar2.m49584b());
        }

        /* JADX INFO: renamed from: h */
        public final void m51263h(C8506l1.a aVar, C8506l1 c8506l1) {
            int i10;
            if (this.f49133a != 3 || this.f49138f) {
                i10 = (c8506l1.m34962k() == -1 || c8506l1.m34962k() == 5) ? 2 : -1;
            } else {
                i10 = 4;
            }
            if (i10 != -1) {
                aVar.m34987v(i10);
            }
            C5555r1.m25289a("Camera2CapturePipeline", "applyStillCaptureTemplate: templateToModify = " + i10);
        }

        /* JADX INFO: renamed from: i */
        public InterfaceFutureC10017x<List<Void>> m51264i(final List<C8506l1> list, final int i10) {
            C10567d c10567dM41829g = C10567d.m41825c(m51266k(i10)).m41829g(new InterfaceC10564a() { // from class: z.j1
                @Override // p404r0.InterfaceC10564a
                public final InterfaceFutureC10017x apply(Object obj) {
                    return this.f49268a.m51268m(list, i10);
                }
            }, this.f49134b);
            c10567dM41829g.mo39979a(new Runnable() { // from class: z.k1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f49278a.m51265j();
                }
            }, this.f49134b);
            return c10567dM41829g;
        }

        /* JADX INFO: renamed from: j */
        public void m51265j() {
            this.f49141i.mo51253c();
        }

        /* JADX INFO: renamed from: k */
        public InterfaceFutureC10017x<TotalCaptureResult> m51266k(final int i10) {
            InterfaceFutureC10017x<TotalCaptureResult> interfaceFutureC10017xM41845p = C10577n.m41845p(null);
            if (this.f49140h.isEmpty()) {
                return interfaceFutureC10017xM41845p;
            }
            return C10567d.m41825c(this.f49141i.mo51252b() ? C13485g1.m51243j(this.f49136d, null) : C10577n.m41845p(null)).m41829g(new InterfaceC10564a() { // from class: z.m1
                @Override // p404r0.InterfaceC10564a
                public final InterfaceFutureC10017x apply(Object obj) {
                    return C13485g1.d.m51256a(this.f49330a, i10, (TotalCaptureResult) obj);
                }
            }, this.f49134b).m41829g(new InterfaceC10564a() { // from class: z.n1
                @Override // p404r0.InterfaceC10564a
                public final InterfaceFutureC10017x apply(Object obj) {
                    return C13485g1.d.m51259d(this.f49366a, (Boolean) obj);
                }
            }, this.f49134b);
        }

        /* JADX INFO: renamed from: l */
        public final void m51267l(long j10) {
            this.f49139g = j10;
        }

        /* JADX INFO: renamed from: m */
        public InterfaceFutureC10017x<List<Void>> m51268m(List<C8506l1> list, int i10) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (C8506l1 c8506l1 : list) {
                final C8506l1.a aVarM34967k = C8506l1.a.m34967k(c8506l1);
                InterfaceC8464e0 interfaceC8464e0M34801a = null;
                if (c8506l1.m34962k() == 5 && !this.f49136d.m51788X().mo51464h() && !this.f49136d.m51788X().mo51457a()) {
                    InterfaceC0298d interfaceC0298dMo51462f = this.f49136d.m51788X().mo51462f();
                    if (interfaceC0298dMo51462f != null) {
                        if (this.f49136d.m51788X().mo51463g(interfaceC0298dMo51462f)) {
                            interfaceC8464e0M34801a = C8470f0.m34801a(interfaceC0298dMo51462f.mo1438L2());
                        } else {
                            C5555r1.m25291c("Camera2CapturePipeline", "Failed to enqueue image to image writer");
                        }
                        if (interfaceC8464e0M34801a == null) {
                            interfaceC0298dMo51462f.close();
                        }
                    } else {
                        C5555r1.m25289a("Camera2CapturePipeline", "ZSL capture skipped due to no valid buffer image");
                    }
                }
                if (interfaceC8464e0M34801a != null) {
                    aVarM34967k.m34981p(interfaceC8464e0M34801a);
                } else {
                    m51263h(aVarM34967k, c8506l1);
                }
                if (this.f49137e.m18585c(i10)) {
                    m51262g(aVarM34967k);
                }
                arrayList.add(C13018c.m49677a(new C13018c.c() { // from class: z.l1
                    @Override // p579y1.C13018c.c
                    /* JADX INFO: renamed from: a */
                    public final Object mo18588a(C13018c.a aVar) {
                        return C13485g1.d.m51260e(this.f49317a, aVarM34967k, aVar);
                    }
                }));
                arrayList2.add(aVarM34967k.m34975h());
            }
            this.f49136d.m51805q0(arrayList2);
            return C10577n.m41840k(arrayList);
        }
    }

    /* JADX INFO: renamed from: z.g1$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        InterfaceFutureC10017x<Boolean> mo51251a(TotalCaptureResult totalCaptureResult);

        /* JADX INFO: renamed from: b */
        boolean mo51252b();

        /* JADX INFO: renamed from: c */
        void mo51253c();
    }

    /* JADX INFO: renamed from: z.g1$f */
    public static class f implements C13618y.c {

        /* JADX INFO: renamed from: a */
        public C13018c.a<TotalCaptureResult> f49145a;

        /* JADX INFO: renamed from: b */
        public final InterfaceFutureC10017x<TotalCaptureResult> f49146b = C13018c.m49677a(new C13018c.c() { // from class: z.q1
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C13485g1.f.m51270b(this.f49419a, aVar);
            }
        });

        /* JADX INFO: renamed from: c */
        public final a f49147c;

        /* JADX INFO: renamed from: z.g1$f$a */
        public interface a {
            /* JADX INFO: renamed from: a */
            boolean mo51273a(TotalCaptureResult totalCaptureResult);
        }

        public f(a aVar) {
            this.f49147c = aVar;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ Object m51270b(f fVar, C13018c.a aVar) {
            fVar.f49145a = aVar;
            return "waitFor3AResult";
        }

        @Override // p607z.C13618y.c
        /* JADX INFO: renamed from: a */
        public boolean mo51271a(TotalCaptureResult totalCaptureResult) {
            a aVar = this.f49147c;
            if (aVar != null && !aVar.mo51273a(totalCaptureResult)) {
                return false;
            }
            this.f49145a.m49680c(totalCaptureResult);
            return true;
        }

        /* JADX INFO: renamed from: c */
        public InterfaceFutureC10017x<TotalCaptureResult> m51272c() {
            return this.f49146b;
        }
    }

    /* JADX INFO: renamed from: z.g1$g */
    public static class g implements e {

        /* JADX INFO: renamed from: f */
        public static final long f49148f = TimeUnit.SECONDS.toNanos(2);

        /* JADX INFO: renamed from: a */
        public final C13618y f49149a;

        /* JADX INFO: renamed from: b */
        public final Executor f49150b;

        /* JADX INFO: renamed from: c */
        public final ScheduledExecutorService f49151c;

        /* JADX INFO: renamed from: d */
        public final C5507f1.j f49152d;

        /* JADX INFO: renamed from: e */
        public final C3490a0 f49153e;

        public g(C13618y c13618y, Executor executor, ScheduledExecutorService scheduledExecutorService, C3490a0 c3490a0) {
            this.f49149a = c13618y;
            this.f49150b = executor;
            this.f49151c = scheduledExecutorService;
            this.f49153e = c3490a0;
            C5507f1.j jVarM51779N = c13618y.m51779N();
            Objects.requireNonNull(jVarM51779N);
            this.f49152d = jVarM51779N;
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m51274d(g gVar, AtomicReference atomicReference, C13018c.a aVar) {
            gVar.getClass();
            C5555r1.m25289a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: invoking applyScreenFlashUi");
            gVar.f49152d.mo25166a(System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(3L), (C5507f1.k) atomicReference.get());
            aVar.m49680c(null);
        }

        /* JADX INFO: renamed from: h */
        public static /* synthetic */ InterfaceFutureC10017x m51278h(final g gVar, Void r10) {
            gVar.getClass();
            return C13018c.m49677a(new C13018c.c() { // from class: z.s1
                @Override // p579y1.C13018c.c
                /* JADX INFO: renamed from: a */
                public final Object mo18588a(C13018c.a aVar) {
                    return C13485g1.g.m51282l(this.f49475a, aVar);
                }
            });
        }

        /* JADX INFO: renamed from: j */
        public static /* synthetic */ Object m51280j(final g gVar, final AtomicReference atomicReference, final C13018c.a aVar) {
            gVar.getClass();
            C10212c.m40918e().execute(new Runnable() { // from class: z.t1
                @Override // java.lang.Runnable
                public final void run() {
                    C13485g1.g.m51274d(this.f49490a, atomicReference, aVar);
                }
            });
            return "OnScreenFlashStart";
        }

        /* JADX INFO: renamed from: k */
        public static /* synthetic */ void m51281k(C13018c.a aVar) {
            C5555r1.m25289a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: UI change applied");
            aVar.m49680c(null);
        }

        /* JADX INFO: renamed from: l */
        public static /* synthetic */ Object m51282l(g gVar, C13018c.a aVar) {
            if (!gVar.f49153e.m18561a()) {
                aVar.m49680c(null);
                return "EnableTorchInternal";
            }
            C5555r1.m25289a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: enable torch");
            gVar.f49149a.m51771F(2);
            aVar.m49680c(null);
            return "EnableTorchInternal";
        }

        /* JADX INFO: renamed from: n */
        public static /* synthetic */ Object m51284n(AtomicReference atomicReference, final C13018c.a aVar) {
            atomicReference.set(new C5507f1.k() { // from class: z.v1
                @Override // p144g0.C5507f1.k
                /* JADX INFO: renamed from: a */
                public final void mo25167a() {
                    C13485g1.g.m51281k(aVar);
                }
            });
            return "OnScreenFlashUiApplied";
        }

        /* JADX INFO: renamed from: p */
        public static /* synthetic */ InterfaceFutureC10017x m51286p(g gVar, InterfaceFutureC10017x interfaceFutureC10017x, Object obj) {
            gVar.getClass();
            return C10577n.m41846q(TimeUnit.SECONDS.toMillis(3L), gVar.f49151c, null, true, interfaceFutureC10017x);
        }

        @Override // p607z.C13485g1.e
        /* JADX INFO: renamed from: a */
        public InterfaceFutureC10017x<Boolean> mo51251a(TotalCaptureResult totalCaptureResult) {
            C5555r1.m25289a("Camera2CapturePipeline", "ScreenFlashTask#preCapture");
            final AtomicReference atomicReference = new AtomicReference();
            final InterfaceFutureC10017x interfaceFutureC10017xM49677a = C13018c.m49677a(new C13018c.c() { // from class: z.x1
                @Override // p579y1.C13018c.c
                /* JADX INFO: renamed from: a */
                public final Object mo18588a(C13018c.a aVar) {
                    return C13485g1.g.m51284n(atomicReference, aVar);
                }
            });
            return C10567d.m41825c(C13018c.m49677a(new C13018c.c() { // from class: z.y1
                @Override // p579y1.C13018c.c
                /* JADX INFO: renamed from: a */
                public final Object mo18588a(C13018c.a aVar) {
                    return C13485g1.g.m51280j(this.f49681a, atomicReference, aVar);
                }
            })).m41829g(new InterfaceC10564a() { // from class: z.z1
                @Override // p404r0.InterfaceC10564a
                public final InterfaceFutureC10017x apply(Object obj) {
                    return this.f49704a.f49149a.m51774I().m51409v(true);
                }
            }, this.f49150b).m41829g(new InterfaceC10564a() { // from class: z.a2
                @Override // p404r0.InterfaceC10564a
                public final InterfaceFutureC10017x apply(Object obj) {
                    return C13485g1.g.m51278h(this.f49017a, (Void) obj);
                }
            }, this.f49150b).m41829g(new InterfaceC10564a() { // from class: z.b2
                @Override // p404r0.InterfaceC10564a
                public final InterfaceFutureC10017x apply(Object obj) {
                    return C13485g1.g.m51286p(this.f49025a, interfaceFutureC10017xM49677a, obj);
                }
            }, this.f49150b).m41829g(new InterfaceC10564a() { // from class: z.c2
                @Override // p404r0.InterfaceC10564a
                public final InterfaceFutureC10017x apply(Object obj) {
                    return this.f49046a.f49149a.m51774I().m51398Q();
                }
            }, this.f49150b).m41829g(new InterfaceC10564a() { // from class: z.d2
                @Override // p404r0.InterfaceC10564a
                public final InterfaceFutureC10017x apply(Object obj) {
                    C13485g1.g gVar = this.f49067a;
                    return C13485g1.m51242i(C13485g1.g.f49148f, gVar.f49151c, gVar.f49149a, new C13485g1.f.a() { // from class: z.u1
                        @Override // p607z.C13485g1.f.a
                        /* JADX INFO: renamed from: a */
                        public final boolean mo51273a(TotalCaptureResult totalCaptureResult2) {
                            return C13485g1.m51240d(totalCaptureResult2, false);
                        }
                    });
                }
            }, this.f49150b).m41828f(new InterfaceC11160a() { // from class: z.e2
                @Override // p446t.InterfaceC11160a
                public final Object apply(Object obj) {
                    return Boolean.FALSE;
                }
            }, C10212c.m40915b());
        }

        @Override // p607z.C13485g1.e
        /* JADX INFO: renamed from: b */
        public boolean mo51252b() {
            return false;
        }

        @Override // p607z.C13485g1.e
        /* JADX INFO: renamed from: c */
        public void mo51253c() {
            C5555r1.m25289a("Camera2CapturePipeline", "ScreenFlashTask#postCapture");
            if (this.f49153e.m18561a()) {
                this.f49149a.m51771F(0);
            }
            this.f49149a.m51774I().m51409v(false).mo39979a(new Runnable() { // from class: z.r1
                @Override // java.lang.Runnable
                public final void run() {
                    Log.d("Camera2CapturePipeline", "enableExternalFlashAeMode disabled");
                }
            }, this.f49150b);
            this.f49149a.m51774I().m51402o(false, true);
            ScheduledExecutorService scheduledExecutorServiceM40918e = C10212c.m40918e();
            final C5507f1.j jVar = this.f49152d;
            Objects.requireNonNull(jVar);
            scheduledExecutorServiceM40918e.execute(new Runnable() { // from class: z.w1
                @Override // java.lang.Runnable
                public final void run() {
                    jVar.clear();
                }
            });
        }
    }

    /* JADX INFO: renamed from: z.g1$h */
    public static class h implements e {

        /* JADX INFO: renamed from: g */
        public static final long f49154g = TimeUnit.SECONDS.toNanos(2);

        /* JADX INFO: renamed from: a */
        public final C13618y f49155a;

        /* JADX INFO: renamed from: b */
        public final int f49156b;

        /* JADX INFO: renamed from: c */
        public boolean f49157c = false;

        /* JADX INFO: renamed from: d */
        public final Executor f49158d;

        /* JADX INFO: renamed from: e */
        public final ScheduledExecutorService f49159e;

        /* JADX INFO: renamed from: f */
        public final boolean f49160f;

        public h(C13618y c13618y, int i10, Executor executor, ScheduledExecutorService scheduledExecutorService, boolean z10) {
            this.f49155a = c13618y;
            this.f49156b = i10;
            this.f49158d = executor;
            this.f49159e = scheduledExecutorService;
            this.f49160f = z10;
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ InterfaceFutureC10017x m51287d(h hVar, Void r10) {
            return hVar.f49160f ? hVar.f49155a.m51774I().m51398Q() : C10577n.m41845p(null);
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ Object m51288e(h hVar, C13018c.a aVar) {
            hVar.f49155a.m51785U().m51745e(aVar, 2);
            return "TorchOn";
        }

        @Override // p607z.C13485g1.e
        /* JADX INFO: renamed from: a */
        public InterfaceFutureC10017x<Boolean> mo51251a(TotalCaptureResult totalCaptureResult) {
            C5555r1.m25289a("Camera2CapturePipeline", "TorchTask#preCapture: isFlashRequired = " + C13485g1.m51241e(this.f49156b, totalCaptureResult));
            if (C13485g1.m51241e(this.f49156b, totalCaptureResult)) {
                if (this.f49155a.m51792b0()) {
                    C5555r1.m25289a("Camera2CapturePipeline", "Low-light boost already on, not turn on");
                } else {
                    if (!this.f49155a.m51794f0()) {
                        C5555r1.m25289a("Camera2CapturePipeline", "Turn on torch");
                        this.f49157c = true;
                        return C10567d.m41825c(C13018c.m49677a(new C13018c.c() { // from class: z.f2
                            @Override // p579y1.C13018c.c
                            /* JADX INFO: renamed from: a */
                            public final Object mo18588a(C13018c.a aVar) {
                                return C13485g1.h.m51288e(this.f49102a, aVar);
                            }
                        })).m41829g(new InterfaceC10564a() { // from class: z.g2
                            @Override // p404r0.InterfaceC10564a
                            public final InterfaceFutureC10017x apply(Object obj) {
                                return C13485g1.h.m51287d(this.f49161a, (Void) obj);
                            }
                        }, this.f49158d).m41829g(new InterfaceC10564a() { // from class: z.h2
                            @Override // p404r0.InterfaceC10564a
                            public final InterfaceFutureC10017x apply(Object obj) {
                                C13485g1.h hVar = this.f49213a;
                                return C13485g1.m51242i(C13485g1.h.f49154g, hVar.f49159e, hVar.f49155a, new C13485g1.f.a() { // from class: z.j2
                                    @Override // p607z.C13485g1.f.a
                                    /* JADX INFO: renamed from: a */
                                    public final boolean mo51273a(TotalCaptureResult totalCaptureResult2) {
                                        return C13485g1.m51240d(totalCaptureResult2, true);
                                    }
                                });
                            }
                        }, this.f49158d).m41828f(new InterfaceC11160a() { // from class: z.i2
                            @Override // p446t.InterfaceC11160a
                            public final Object apply(Object obj) {
                                return Boolean.FALSE;
                            }
                        }, C10212c.m40915b());
                    }
                    C5555r1.m25289a("Camera2CapturePipeline", "Torch already on, not turn on");
                }
            }
            return C10577n.m41845p(Boolean.FALSE);
        }

        @Override // p607z.C13485g1.e
        /* JADX INFO: renamed from: b */
        public boolean mo51252b() {
            return this.f49156b == 0;
        }

        @Override // p607z.C13485g1.e
        /* JADX INFO: renamed from: c */
        public void mo51253c() {
            if (this.f49157c) {
                this.f49155a.m51785U().m51745e(null, 0);
                C5555r1.m25289a("Camera2CapturePipeline", "Turning off torch");
                if (this.f49160f) {
                    this.f49155a.m51774I().m51402o(false, true);
                }
            }
        }
    }

    public C13485g1(C13618y c13618y, C0008c0 c0008c0, C8503k3 c8503k3, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.f49114a = c13618y;
        Integer num = (Integer) c0008c0.m9a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.f49120g = num != null && num.intValue() == 2;
        this.f49118e = executor;
        this.f49119f = scheduledExecutorService;
        this.f49117d = c8503k3;
        this.f49115b = new C3492b0(c8503k3);
        this.f49116c = C3497g.m18568a(new C13461d1(c0008c0));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m51240d(TotalCaptureResult totalCaptureResult, boolean z10) {
        if (totalCaptureResult == null) {
            return false;
        }
        return C8531q1.m35088a(new C13491h(totalCaptureResult), z10);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m51241e(int i10, TotalCaptureResult totalCaptureResult) {
        C5555r1.m25289a("Camera2CapturePipeline", "isFlashRequired: flashMode = " + i10);
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    return false;
                }
                if (i10 != 3) {
                    throw new AssertionError(i10);
                }
            }
            return true;
        }
        Integer num = totalCaptureResult != null ? (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE) : null;
        C5555r1.m25289a("Camera2CapturePipeline", "isFlashRequired: aeState = " + num);
        return num != null && num.intValue() == 4;
    }

    /* JADX INFO: renamed from: i */
    public static InterfaceFutureC10017x<TotalCaptureResult> m51242i(long j10, ScheduledExecutorService scheduledExecutorService, C13618y c13618y, f.a aVar) {
        return C10577n.m41846q(TimeUnit.NANOSECONDS.toMillis(j10), scheduledExecutorService, null, true, m51243j(c13618y, aVar));
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceFutureC10017x<TotalCaptureResult> m51243j(final C13618y c13618y, f.a aVar) {
        final f fVar = new f(aVar);
        c13618y.m51767B(fVar);
        InterfaceFutureC10017x<TotalCaptureResult> interfaceFutureC10017xM51272c = fVar.m51272c();
        interfaceFutureC10017xM51272c.mo39979a(new Runnable() { // from class: z.c1
            @Override // java.lang.Runnable
            public final void run() {
                c13618y.m51795g0(fVar);
            }
        }, c13618y.f49652c);
        return interfaceFutureC10017xM51272c;
    }

    /* JADX INFO: renamed from: b */
    public d m51244b(int i10, int i11, int i12) {
        int i13;
        C3504n c3504n = new C3504n(this.f49117d);
        d dVar = new d(this.f49121h, this.f49118e, this.f49119f, this.f49114a, this.f49120g, c3504n);
        if (i10 == 0) {
            dVar.m51261f(new b(this.f49114a));
        }
        if (i11 != 3) {
            if (this.f49116c) {
                if (m51246f(i12)) {
                    i13 = i11;
                    dVar.m51261f(new h(this.f49114a, i13, this.f49118e, this.f49119f, (this.f49115b.m18563a() || this.f49114a.m51791a0()) ? false : true));
                } else {
                    i13 = i11;
                    dVar.m51261f(new a(this.f49114a, i13, c3504n));
                }
            }
            C5555r1.m25289a("Camera2CapturePipeline", "createPipeline: captureMode = " + i10 + ", flashMode = " + i13 + ", flashType = " + i12 + ", pipeline tasks = " + dVar.f49140h);
            return dVar;
        }
        dVar.m51261f(new g(this.f49114a, this.f49118e, this.f49119f, new C3490a0(this.f49117d)));
        i13 = i11;
        C5555r1.m25289a("Camera2CapturePipeline", "createPipeline: captureMode = " + i10 + ", flashMode = " + i13 + ", flashType = " + i12 + ", pipeline tasks = " + dVar.f49140h);
        return dVar;
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC7764m m51245c(int i10, int i11, int i12) {
        return new c(m51244b(i10, i11, i12), this.f49118e, i11);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m51246f(int i10) {
        return this.f49115b.m18563a() || this.f49121h == 3 || i10 == 1;
    }

    /* JADX INFO: renamed from: g */
    public void m51247g(int i10) {
        this.f49121h = i10;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceFutureC10017x<List<Void>> m51248h(List<C8506l1> list, int i10, int i11, int i12) {
        return C10577n.m41848s(m51244b(i10, i11, i12).m51264i(list, i11));
    }
}
