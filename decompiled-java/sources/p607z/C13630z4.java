package p607z;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionShouldUseMrirQuirk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p020b0.C1073e;
import p021b1.C1090g;
import p036c0.C1434e;
import p117f0.C4769l;
import p117f0.InterfaceC4766i;
import p144g0.C5488a2;
import p144g0.C5507f1;
import p144g0.C5555r1;
import p144g0.C5566u0;
import p297n0.AbstractC8461d3;
import p297n0.AbstractC8467e3;
import p297n0.AbstractC8549u;
import p297n0.AbstractC8551u1;
import p297n0.C8506l1;
import p297n0.C8523o3;
import p297n0.C8538r3;
import p297n0.C8566x1;
import p297n0.InterfaceC8464e0;
import p297n0.InterfaceC8516n1;
import p297n0.InterfaceC8533q3;
import p372q0.C10212c;
import p404r0.C10567d;
import p404r0.C10577n;
import p404r0.InterfaceC10564a;
import p404r0.InterfaceC10566c;
import p446t.InterfaceC11160a;
import p549x2.C12778g;
import p577y.C12985a;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: z.z4 */
/* JADX INFO: loaded from: classes.dex */
public final class C13630z4 implements InterfaceC13527l3 {

    /* JADX INFO: renamed from: p */
    public static List<AbstractC8551u1> f49711p = new ArrayList();

    /* JADX INFO: renamed from: q */
    public static int f49712q = 0;

    /* JADX INFO: renamed from: a */
    public final InterfaceC8533q3 f49713a;

    /* JADX INFO: renamed from: b */
    public final C13626z0 f49714b;

    /* JADX INFO: renamed from: c */
    public final Executor f49715c;

    /* JADX INFO: renamed from: d */
    public final ScheduledExecutorService f49716d;

    /* JADX INFO: renamed from: e */
    public final C13519k3 f49717e;

    /* JADX INFO: renamed from: g */
    public C8523o3 f49719g;

    /* JADX INFO: renamed from: h */
    public C13572r2 f49720h;

    /* JADX INFO: renamed from: i */
    public C8523o3 f49721i;

    /* JADX INFO: renamed from: j */
    public c f49722j;

    /* JADX INFO: renamed from: l */
    public final d f49724l;

    /* JADX INFO: renamed from: o */
    public int f49727o;

    /* JADX INFO: renamed from: f */
    public List<AbstractC8551u1> f49718f = new ArrayList();

    /* JADX INFO: renamed from: k */
    public volatile List<C8506l1> f49723k = null;

    /* JADX INFO: renamed from: m */
    public C4769l f49725m = new C4769l.a().m22615c();

    /* JADX INFO: renamed from: n */
    public C4769l f49726n = new C4769l.a().m22615c();

    /* JADX INFO: renamed from: z.z4$a */
    public class a implements InterfaceC10566c<Void> {
        public a() {
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            C5555r1.m25292d("ProcessingCaptureSession", "open session failed ", th2);
            C13630z4.this.close();
            C13630z4.this.mo51488f(false);
        }
    }

    /* JADX INFO: renamed from: z.z4$b */
    public static class b implements InterfaceC8533q3.a {

        /* JADX INFO: renamed from: a */
        public List<AbstractC8549u> f49729a;

        /* JADX INFO: renamed from: b */
        public final int f49730b;

        /* JADX INFO: renamed from: c */
        public InterfaceC8464e0 f49731c;

        public /* synthetic */ b(int i10, List list, a aVar) {
            this(i10, list);
        }

        public b(int i10, List<AbstractC8549u> list) {
            this.f49731c = null;
            this.f49730b = i10;
            this.f49729a = list;
        }
    }

    /* JADX INFO: renamed from: z.z4$c */
    public enum c {
        UNINITIALIZED,
        SESSION_INITIALIZED,
        ON_CAPTURE_SESSION_STARTED,
        ON_CAPTURE_SESSION_ENDED,
        DE_INITIALIZED
    }

    /* JADX INFO: renamed from: z.z4$d */
    public static class d implements InterfaceC8533q3.a {
    }

    public C13630z4(InterfaceC8533q3 interfaceC8533q3, C13626z0 c13626z0, C1073e c1073e, Executor executor, ScheduledExecutorService scheduledExecutorService, InterfaceC4766i interfaceC4766i) {
        this.f49727o = 0;
        this.f49717e = new C13519k3(c1073e, C1434e.m7711b(CaptureSessionShouldUseMrirQuirk.class) != null, interfaceC4766i);
        this.f49713a = interfaceC8533q3;
        this.f49714b = c13626z0;
        this.f49715c = executor;
        this.f49716d = scheduledExecutorService;
        this.f49722j = c.UNINITIALIZED;
        this.f49724l = new d();
        int i10 = f49712q;
        f49712q = i10 + 1;
        this.f49727o = i10;
        C5555r1.m25289a("ProcessingCaptureSession", "New ProcessingCaptureSession (id=" + this.f49727o + ")");
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Void m51832j(C13630z4 c13630z4, Void r10) {
        c13630z4.m51847y(c13630z4.f49717e);
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m51834l(C13630z4 c13630z4, AbstractC8551u1 abstractC8551u1) {
        C8566x1.m35215c(c13630z4.f49718f);
        if (abstractC8551u1 != null) {
            abstractC8551u1.m35145e();
        }
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ InterfaceFutureC10017x m51835m(final C13630z4 c13630z4, C8523o3 c8523o3, CameraDevice cameraDevice, InterfaceC13497h5.a aVar, List list) {
        AbstractC8461d3 abstractC8461d3M34774a;
        c13630z4.getClass();
        C5555r1.m25289a("ProcessingCaptureSession", "-- getSurfaces done, start init (id=" + c13630z4.f49727o + ")");
        if (c13630z4.f49722j == c.DE_INITIALIZED) {
            return C10577n.m41843n(new IllegalStateException("SessionProcessorCaptureSession is closed."));
        }
        final AbstractC8551u1 abstractC8551u1Mo35062f = null;
        if (list.contains(null)) {
            return C10577n.m41843n(new AbstractC8551u1.a("Surface closed", c8523o3.m35024p().get(list.indexOf(null))));
        }
        AbstractC8461d3 abstractC8461d3M34774a2 = null;
        AbstractC8461d3 abstractC8461d3M34774a3 = null;
        AbstractC8461d3 abstractC8461d3M34774a4 = null;
        for (int i10 = 0; i10 < c8523o3.m35024p().size(); i10++) {
            AbstractC8551u1 abstractC8551u1 = c8523o3.m35024p().get(i10);
            if (m51842t(abstractC8551u1) || m51843u(abstractC8551u1)) {
                abstractC8461d3M34774a2 = AbstractC8461d3.m34774a(abstractC8551u1.m35150j().get(), abstractC8551u1.m35148h(), abstractC8551u1.m35149i());
            } else if (m51841s(abstractC8551u1)) {
                abstractC8461d3M34774a3 = AbstractC8461d3.m34774a(abstractC8551u1.m35150j().get(), abstractC8551u1.m35148h(), abstractC8551u1.m35149i());
            } else if (m51840r(abstractC8551u1)) {
                abstractC8461d3M34774a4 = AbstractC8461d3.m34774a(abstractC8551u1.m35150j().get(), abstractC8551u1.m35148h(), abstractC8551u1.m35149i());
            }
        }
        if (c8523o3.m35018j() != null) {
            abstractC8551u1Mo35062f = c8523o3.m35018j().mo35062f();
            abstractC8461d3M34774a = AbstractC8461d3.m34774a(abstractC8551u1Mo35062f.m35150j().get(), abstractC8551u1Mo35062f.m35148h(), abstractC8551u1Mo35062f.m35149i());
        } else {
            abstractC8461d3M34774a = null;
        }
        c13630z4.f49722j = c.SESSION_INITIALIZED;
        try {
            ArrayList arrayList = new ArrayList(c13630z4.f49718f);
            if (abstractC8551u1Mo35062f != null) {
                arrayList.add(abstractC8551u1Mo35062f);
            }
            C8566x1.m35216d(arrayList);
            C5555r1.m25300l("ProcessingCaptureSession", "== initSession (id=" + c13630z4.f49727o + ")");
            try {
                C8523o3 c8523o3M35097i = c13630z4.f49713a.m35097i(c13630z4.f49714b, AbstractC8467e3.m34791a(abstractC8461d3M34774a2, abstractC8461d3M34774a3, abstractC8461d3M34774a4, abstractC8461d3M34774a));
                c13630z4.f49721i = c8523o3M35097i;
                c8523o3M35097i.m35024p().get(0).m35151k().mo39979a(new Runnable() { // from class: z.u4
                    @Override // java.lang.Runnable
                    public final void run() {
                        C13630z4.m51834l(this.f49597a, abstractC8551u1Mo35062f);
                    }
                }, C10212c.m40915b());
                for (final AbstractC8551u1 abstractC8551u2 : c13630z4.f49721i.m35024p()) {
                    f49711p.add(abstractC8551u2);
                    abstractC8551u2.m35151k().mo39979a(new Runnable() { // from class: z.v4
                        @Override // java.lang.Runnable
                        public final void run() {
                            C13630z4.f49711p.remove(abstractC8551u2);
                        }
                    }, c13630z4.f49715c);
                }
                C8523o3.h hVar = new C8523o3.h();
                hVar.m35072b(c8523o3);
                hVar.m35074d();
                hVar.m35072b(c13630z4.f49721i);
                C12778g.m48582b(hVar.m35077g(), "Cannot transform the SessionConfig");
                InterfaceFutureC10017x<Void> interfaceFutureC10017xMo51483a = c13630z4.f49717e.mo51483a(hVar.m35073c(), (CameraDevice) C12778g.m48587g(cameraDevice), aVar);
                C10577n.m41839j(interfaceFutureC10017xMo51483a, c13630z4.new a(), c13630z4.f49715c);
                return interfaceFutureC10017xMo51483a;
            } catch (Throwable th2) {
                C5555r1.m25292d("ProcessingCaptureSession", "initSession failed", th2);
                C8566x1.m35215c(c13630z4.f49718f);
                if (abstractC8551u1Mo35062f != null) {
                    abstractC8551u1Mo35062f.m35145e();
                }
                throw th2;
            }
        } catch (AbstractC8551u1.a e10) {
            return C10577n.m41843n(e10);
        }
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m51836n(C13630z4 c13630z4) {
        c13630z4.getClass();
        C5555r1.m25289a("ProcessingCaptureSession", "== deInitSession (id=" + c13630z4.f49727o + ")");
        c13630z4.f49713a.m35092d();
    }

    /* JADX INFO: renamed from: o */
    public static void m51837o(List<C8506l1> list) {
        for (C8506l1 c8506l1 : list) {
            Iterator<AbstractC8549u> it = c8506l1.m34954c().iterator();
            while (it.hasNext()) {
                it.next().mo35139a(c8506l1.m34957f());
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public static List<C8538r3> m51838p(List<AbstractC8551u1> list) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC8551u1 abstractC8551u1 : list) {
            C12778g.m48582b(abstractC8551u1 instanceof C8538r3, "Surface must be SessionProcessorSurface");
            arrayList.add((C8538r3) abstractC8551u1);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m51839q(C8506l1 c8506l1) {
        for (AbstractC8551u1 abstractC8551u1 : c8506l1.m34960i()) {
            if (m51842t(abstractC8551u1) || m51843u(abstractC8551u1)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m51840r(AbstractC8551u1 abstractC8551u1) {
        return Objects.equals(abstractC8551u1.m35147g(), C5566u0.class);
    }

    /* JADX INFO: renamed from: s */
    public static boolean m51841s(AbstractC8551u1 abstractC8551u1) {
        return Objects.equals(abstractC8551u1.m35147g(), C5507f1.class);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m51842t(AbstractC8551u1 abstractC8551u1) {
        return Objects.equals(abstractC8551u1.m35147g(), C5488a2.class);
    }

    /* JADX INFO: renamed from: u */
    public static boolean m51843u(AbstractC8551u1 abstractC8551u1) {
        return Objects.equals(abstractC8551u1.m35147g(), C1090g.class);
    }

    @Override // p607z.InterfaceC13527l3
    /* JADX INFO: renamed from: a */
    public InterfaceFutureC10017x<Void> mo51483a(final C8523o3 c8523o3, final CameraDevice cameraDevice, final InterfaceC13497h5.a aVar) {
        C12778g.m48582b(this.f49722j == c.UNINITIALIZED, "Invalid state state:" + this.f49722j);
        C12778g.m48582b(c8523o3.m35024p().isEmpty() ^ true, "SessionConfig contains no surfaces");
        C5555r1.m25289a("ProcessingCaptureSession", "open (id=" + this.f49727o + ")");
        List<AbstractC8551u1> listM35024p = c8523o3.m35024p();
        this.f49718f = listM35024p;
        return C10567d.m41825c(C8566x1.m35217e(listM35024p, false, 5000L, this.f49715c, this.f49716d)).m41829g(new InterfaceC10564a() { // from class: z.x4
            @Override // p404r0.InterfaceC10564a
            public final InterfaceFutureC10017x apply(Object obj) {
                return C13630z4.m51835m(this.f49632a, c8523o3, cameraDevice, aVar, (List) obj);
            }
        }, this.f49715c).m41828f(new InterfaceC11160a() { // from class: z.y4
            @Override // p446t.InterfaceC11160a
            public final Object apply(Object obj) {
                return C13630z4.m51832j(this.f49686a, (Void) obj);
            }
        }, this.f49715c);
    }

    @Override // p607z.InterfaceC13527l3
    /* JADX INFO: renamed from: b */
    public void mo51484b(List<C8506l1> list) {
        if (list.isEmpty()) {
            return;
        }
        C5555r1.m25289a("ProcessingCaptureSession", "issueCaptureRequests (id=" + this.f49727o + ") + state =" + this.f49722j);
        int iOrdinal = this.f49722j.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            if (this.f49723k == null) {
                this.f49723k = list;
                return;
            } else {
                m51837o(list);
                C5555r1.m25289a("ProcessingCaptureSession", "cancel the request because are pending un-submitted request");
                return;
            }
        }
        if (iOrdinal == 2) {
            for (C8506l1 c8506l1 : list) {
                if (m51844v(c8506l1.m34962k())) {
                    m51845w(c8506l1);
                } else {
                    m51846x(c8506l1);
                }
            }
            return;
        }
        if (iOrdinal == 3 || iOrdinal == 4) {
            C5555r1.m25289a("ProcessingCaptureSession", "Run issueCaptureRequests in wrong state, state = " + this.f49722j);
            m51837o(list);
        }
    }

    @Override // p607z.InterfaceC13527l3
    /* JADX INFO: renamed from: c */
    public boolean mo51485c() {
        return this.f49717e.mo51485c();
    }

    @Override // p607z.InterfaceC13527l3
    public void close() {
        C5555r1.m25289a("ProcessingCaptureSession", "close (id=" + this.f49727o + ") state=" + this.f49722j);
        if (this.f49722j == c.ON_CAPTURE_SESSION_STARTED) {
            C5555r1.m25289a("ProcessingCaptureSession", "== onCaptureSessionEnd (id = " + this.f49727o + ")");
            this.f49713a.m35091c();
            C13572r2 c13572r2 = this.f49720h;
            if (c13572r2 != null) {
                c13572r2.m51592a();
            }
            this.f49722j = c.ON_CAPTURE_SESSION_ENDED;
        }
        this.f49717e.close();
    }

    @Override // p607z.InterfaceC13527l3
    /* JADX INFO: renamed from: d */
    public void mo51486d(C8523o3 c8523o3) {
        C5555r1.m25289a("ProcessingCaptureSession", "setSessionConfig (id=" + this.f49727o + ")");
        this.f49719g = c8523o3;
        if (c8523o3 == null) {
            return;
        }
        C13572r2 c13572r2 = this.f49720h;
        if (c13572r2 != null) {
            c13572r2.m51593b(c8523o3);
        }
        if (this.f49722j == c.ON_CAPTURE_SESSION_STARTED) {
            C4769l.a aVarM22614d = C4769l.a.m22614d(c8523o3.m35015g());
            Integer numM51472h = C13518k2.m51472h(c8523o3.m35020l());
            if (numM51472h != null) {
                aVarM22614d.m22616f(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, numM51472h);
            }
            C4769l c4769lM22615c = aVarM22614d.m22615c();
            this.f49725m = c4769lM22615c;
            m51848z(c4769lM22615c, this.f49726n);
            if (m51839q(c8523o3.m35020l())) {
                this.f49713a.m35100l(c8523o3.m35020l().m34961j(), this.f49724l);
            } else {
                this.f49713a.m35089a();
            }
        }
    }

    @Override // p607z.InterfaceC13527l3
    /* JADX INFO: renamed from: e */
    public void mo51487e() {
        C5555r1.m25289a("ProcessingCaptureSession", "cancelIssuedCaptureRequests (id=" + this.f49727o + ")");
        if (this.f49723k != null) {
            for (C8506l1 c8506l1 : this.f49723k) {
                Iterator<AbstractC8549u> it = c8506l1.m34954c().iterator();
                while (it.hasNext()) {
                    it.next().mo35139a(c8506l1.m34957f());
                }
            }
            this.f49723k = null;
        }
    }

    @Override // p607z.InterfaceC13527l3
    /* JADX INFO: renamed from: f */
    public InterfaceFutureC10017x<Void> mo51488f(boolean z10) {
        C5555r1.m25289a("ProcessingCaptureSession", "release (id=" + this.f49727o + ") mProcessorState=" + this.f49722j);
        InterfaceFutureC10017x<Void> interfaceFutureC10017xMo51488f = this.f49717e.mo51488f(z10);
        int iOrdinal = this.f49722j.ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            interfaceFutureC10017xMo51488f.mo39979a(new Runnable() { // from class: z.w4
                @Override // java.lang.Runnable
                public final void run() {
                    C13630z4.m51836n(this.f49623a);
                }
            }, C10212c.m40915b());
        }
        this.f49722j = c.DE_INITIALIZED;
        return interfaceFutureC10017xMo51488f;
    }

    @Override // p607z.InterfaceC13527l3
    /* JADX INFO: renamed from: g */
    public List<C8506l1> mo51489g() {
        return this.f49723k != null ? this.f49723k : Collections.EMPTY_LIST;
    }

    @Override // p607z.InterfaceC13527l3
    /* JADX INFO: renamed from: h */
    public C8523o3 mo51490h() {
        return this.f49719g;
    }

    @Override // p607z.InterfaceC13527l3
    /* JADX INFO: renamed from: i */
    public void mo51491i(Map<AbstractC8551u1, Long> map) {
    }

    /* JADX INFO: renamed from: v */
    public final boolean m51844v(int i10) {
        return i10 == 2 || i10 == 4;
    }

    /* JADX INFO: renamed from: w */
    public void m51845w(C8506l1 c8506l1) {
        C4769l.a aVarM22614d = C4769l.a.m22614d(c8506l1.m34958g());
        InterfaceC8516n1 interfaceC8516n1M34958g = c8506l1.m34958g();
        InterfaceC8516n1.a<Integer> aVar = C8506l1.f32505i;
        if (interfaceC8516n1M34958g.mo34737a(aVar)) {
            aVarM22614d.m22616f(CaptureRequest.JPEG_ORIENTATION, (Integer) c8506l1.m34958g().mo34741e(aVar));
        }
        InterfaceC8516n1 interfaceC8516n1M34958g2 = c8506l1.m34958g();
        InterfaceC8516n1.a<Integer> aVar2 = C8506l1.f32506j;
        if (interfaceC8516n1M34958g2.mo34737a(aVar2)) {
            aVarM22614d.m22616f(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) c8506l1.m34958g().mo34741e(aVar2)).byteValue()));
        }
        C4769l c4769lM22615c = aVarM22614d.m22615c();
        this.f49726n = c4769lM22615c;
        m51848z(this.f49725m, c4769lM22615c);
        this.f49713a.m35090b(c8506l1.m34964m(), c8506l1.m34961j(), new b(c8506l1.m34957f(), c8506l1.m34954c(), null));
    }

    /* JADX INFO: renamed from: x */
    public void m51846x(C8506l1 c8506l1) {
        C5555r1.m25289a("ProcessingCaptureSession", "issueTriggerRequest");
        C4769l c4769lM22615c = C4769l.a.m22614d(c8506l1.m34958g()).m22615c();
        Iterator<InterfaceC8516n1.a<?>> it = c4769lM22615c.mo34738b().iterator();
        while (it.hasNext()) {
            CaptureRequest.Key key = (CaptureRequest.Key) it.next().mo34931d();
            if (key.equals(CaptureRequest.CONTROL_AF_TRIGGER) || key.equals(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER)) {
                this.f49713a.m35102n(c4769lM22615c, c8506l1.m34961j(), new b(c8506l1.m34957f(), c8506l1.m34954c(), null));
                return;
            }
        }
        m51837o(Arrays.asList(c8506l1));
    }

    /* JADX INFO: renamed from: y */
    public void m51847y(C13519k3 c13519k3) {
        if (this.f49722j != c.SESSION_INITIALIZED) {
            return;
        }
        this.f49720h = new C13572r2(c13519k3, m51838p(this.f49721i.m35024p()));
        C5555r1.m25289a("ProcessingCaptureSession", "== onCaptureSessinStarted (id = " + this.f49727o + ")");
        this.f49713a.m35099k(this.f49720h);
        this.f49722j = c.ON_CAPTURE_SESSION_STARTED;
        C8523o3 c8523o3 = this.f49719g;
        if (c8523o3 != null) {
            mo51486d(c8523o3);
        }
        if (this.f49723k != null) {
            mo51484b(this.f49723k);
            this.f49723k = null;
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m51848z(C4769l c4769l, C4769l c4769l2) {
        C12985a.a aVar = new C12985a.a();
        aVar.m49585c(c4769l);
        aVar.m49585c(c4769l2);
        this.f49713a.m35095g(aVar.m49584b());
    }
}
