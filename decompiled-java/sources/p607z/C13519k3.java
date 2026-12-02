package p607z;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.core.impl.utils.SurfaceUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import p020b0.C1071c;
import p020b0.C1073e;
import p020b0.C1076h;
import p020b0.C1077i;
import p020b0.C1083o;
import p062d0.C3509s;
import p062d0.C3512v;
import p062d0.C3515y;
import p062d0.C3516z;
import p117f0.InterfaceC4766i;
import p144g0.C5526k0;
import p144g0.C5555r1;
import p297n0.AbstractC8549u;
import p297n0.AbstractC8551u1;
import p297n0.C8503k3;
import p297n0.C8506l1;
import p297n0.C8523o3;
import p325o5.C9090a;
import p372q0.C10212c;
import p404r0.C10567d;
import p404r0.C10577n;
import p404r0.InterfaceC10564a;
import p404r0.InterfaceC10566c;
import p549x2.C12778g;
import p577y.C12985a;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: z.k3 */
/* JADX INFO: loaded from: classes.dex */
public final class C13519k3 implements InterfaceC13527l3 {

    /* JADX INFO: renamed from: a */
    public final Object f49279a;

    /* JADX INFO: renamed from: b */
    public final List<C8506l1> f49280b;

    /* JADX INFO: renamed from: c */
    public final d f49281c;

    /* JADX INFO: renamed from: d */
    public InterfaceC13497h5.a f49282d;

    /* JADX INFO: renamed from: e */
    public InterfaceC13497h5 f49283e;

    /* JADX INFO: renamed from: f */
    public C8523o3 f49284f;

    /* JADX INFO: renamed from: g */
    public final Map<AbstractC8551u1, Surface> f49285g;

    /* JADX INFO: renamed from: h */
    public List<AbstractC8551u1> f49286h;

    /* JADX INFO: renamed from: i */
    public c f49287i;

    /* JADX INFO: renamed from: j */
    public c f49288j;

    /* JADX INFO: renamed from: k */
    public InterfaceFutureC10017x<Void> f49289k;

    /* JADX INFO: renamed from: l */
    public C13018c.a<Void> f49290l;

    /* JADX INFO: renamed from: m */
    public Map<AbstractC8551u1, Long> f49291m;

    /* JADX INFO: renamed from: n */
    public final C3512v f49292n;

    /* JADX INFO: renamed from: o */
    public final C3516z f49293o;

    /* JADX INFO: renamed from: p */
    public final C3509s f49294p;

    /* JADX INFO: renamed from: q */
    public final C1073e f49295q;

    /* JADX INFO: renamed from: r */
    public final C3515y f49296r;

    /* JADX INFO: renamed from: s */
    public final boolean f49297s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC4766i f49298t;

    /* JADX INFO: renamed from: z.k3$a */
    public class a implements InterfaceC10566c<Void> {
        public a() {
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            synchronized (C13519k3.this.f49279a) {
                try {
                    C13519k3.this.f49282d.stop();
                    int iOrdinal = C13519k3.this.f49288j.ordinal();
                    if ((iOrdinal == 4 || iOrdinal == 5 || iOrdinal == 6) && !(th2 instanceof CancellationException)) {
                        C5555r1.m25301m("CaptureSession", "Opening session with fail " + C13519k3.this.f49288j, th2);
                        C13519k3.this.m51494s();
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: z.k3$b */
    public class b extends CameraCaptureSession.CaptureCallback {
        public b() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            synchronized (C13519k3.this.f49279a) {
                try {
                    C8523o3 c8523o3 = C13519k3.this.f49284f;
                    if (c8523o3 == null) {
                        return;
                    }
                    C8506l1 c8506l1M35020l = c8523o3.m35020l();
                    C5555r1.m25289a("CaptureSession", "Submit FLASH_MODE_OFF request");
                    C13519k3 c13519k3 = C13519k3.this;
                    c13519k3.mo51484b(Collections.singletonList(c13519k3.f49293o.m18604a(c8506l1M35020l)));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: z.k3$c */
    public enum c {
        UNINITIALIZED,
        RELEASED,
        INITIALIZED,
        GET_SURFACE,
        RELEASING,
        CLOSED,
        OPENING,
        OPENED
    }

    /* JADX INFO: renamed from: z.k3$d */
    public final class d extends InterfaceC13497h5.c {
        public d() {
        }

        @Override // p607z.InterfaceC13497h5.c
        /* JADX INFO: renamed from: s */
        public void mo51433s(InterfaceC13497h5 interfaceC13497h5) {
            synchronized (C13519k3.this.f49279a) {
                try {
                    switch (C13519k3.this.f49288j) {
                        case UNINITIALIZED:
                        case INITIALIZED:
                        case GET_SURFACE:
                        case OPENED:
                            throw new IllegalStateException("onConfigureFailed() should not be possible in state: " + C13519k3.this.f49288j);
                        case RELEASED:
                            C5555r1.m25289a("CaptureSession", "ConfigureFailed callback after change to RELEASED state");
                            break;
                        case RELEASING:
                        case CLOSED:
                        case OPENING:
                            C13519k3.this.m51494s();
                            break;
                    }
                    C5555r1.m25291c("CaptureSession", "CameraCaptureSession.onConfigureFailed() " + C13519k3.this.f49288j);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p607z.InterfaceC13497h5.c
        /* JADX INFO: renamed from: t */
        public void mo51434t(InterfaceC13497h5 interfaceC13497h5) {
            synchronized (C13519k3.this.f49279a) {
                try {
                    switch (C13519k3.this.f49288j) {
                        case UNINITIALIZED:
                        case RELEASED:
                        case INITIALIZED:
                        case GET_SURFACE:
                        case OPENED:
                            throw new IllegalStateException("onConfigured() should not be possible in state: " + C13519k3.this.f49288j);
                        case RELEASING:
                            interfaceC13497h5.close();
                            break;
                        case CLOSED:
                            C13519k3.this.f49283e = interfaceC13497h5;
                            break;
                        case OPENING:
                            C13519k3.this.m51482A(c.OPENED);
                            C13519k3.this.f49283e = interfaceC13497h5;
                            C5555r1.m25289a("CaptureSession", "Attempting to send capture request onConfigured");
                            C13519k3 c13519k3 = C13519k3.this;
                            c13519k3.m51499y(c13519k3.f49284f);
                            C13519k3.this.m51498x();
                            break;
                    }
                    C5555r1.m25289a("CaptureSession", "CameraCaptureSession.onConfigured() mState=" + C13519k3.this.f49288j);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p607z.InterfaceC13497h5.c
        /* JADX INFO: renamed from: u */
        public void mo51435u(InterfaceC13497h5 interfaceC13497h5) {
            synchronized (C13519k3.this.f49279a) {
                try {
                    if (C13519k3.this.f49288j.ordinal() == 0) {
                        throw new IllegalStateException("onReady() should not be possible in state: " + C13519k3.this.f49288j);
                    }
                    C5555r1.m25289a("CaptureSession", "CameraCaptureSession.onReady() " + C13519k3.this.f49288j);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p607z.InterfaceC13497h5.c
        /* JADX INFO: renamed from: v */
        public void mo51436v(InterfaceC13497h5 interfaceC13497h5) {
            synchronized (C13519k3.this.f49279a) {
                try {
                    if (C13519k3.this.f49288j == c.UNINITIALIZED) {
                        throw new IllegalStateException("onSessionFinished() should not be possible in state: " + C13519k3.this.f49288j);
                    }
                    C5555r1.m25289a("CaptureSession", "onSessionFinished()");
                    C13519k3.this.m51494s();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public C13519k3(C1073e c1073e) {
        this(c1073e, false);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m51474j(C13519k3 c13519k3) {
        synchronized (c13519k3.f49279a) {
            if (c13519k3.f49280b.isEmpty()) {
                return;
            }
            try {
                c13519k3.m51497w(c13519k3.f49280b);
                c13519k3.f49280b.clear();
            } catch (Throwable th2) {
                c13519k3.f49280b.clear();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Object m51475k(C13519k3 c13519k3, C13018c.a aVar) {
        String str;
        synchronized (c13519k3.f49279a) {
            C12778g.m48590j(c13519k3.f49290l == null, "Release completer expected to be null");
            c13519k3.f49290l = aVar;
            str = "Release[session=" + c13519k3 + "]";
        }
        return str;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m51477m(C13519k3 c13519k3, CameraCaptureSession cameraCaptureSession, int i10, boolean z10) {
        synchronized (c13519k3.f49279a) {
            try {
                if (c13519k3.f49288j == c.OPENED) {
                    c13519k3.m51499y(c13519k3.f49284f);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public static Map<C8523o3.f, C1077i> m51480r(Map<Integer, List<C8523o3.f>> map, Map<AbstractC8551u1, Surface> map2) {
        HashMap map3 = new HashMap();
        for (Integer num : map.keySet()) {
            num.intValue();
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            for (C8523o3.f fVar : map.get(num)) {
                SurfaceUtil.C0301a c0301aM1474a = SurfaceUtil.m1474a(map2.get(fVar.mo35062f()));
                if (i10 == 0) {
                    i10 = c0301aM1474a.f1507a;
                }
                C13479f3.m51236a();
                int i11 = c0301aM1474a.f1508b;
                int i12 = c0301aM1474a.f1509c;
                String strMo35060d = fVar.mo35060d();
                Objects.requireNonNull(strMo35060d);
                arrayList.add(C13471e3.m51225a(i11, i12, strMo35060d));
            }
            if (i10 == 0 || arrayList.isEmpty()) {
                C5555r1.m25291c("CaptureSession", "Skips to create instances for multi-resolution output. imageFormat: " + i10 + ", streamInfos size: " + arrayList.size());
            } else {
                List listCreateInstancesForMultiResolutionOutput = OutputConfiguration.createInstancesForMultiResolutionOutput(arrayList, i10);
                if (listCreateInstancesForMultiResolutionOutput != null) {
                    for (C8523o3.f fVar2 : map.get(num)) {
                        OutputConfiguration outputConfiguration = (OutputConfiguration) listCreateInstancesForMultiResolutionOutput.remove(0);
                        outputConfiguration.addSurface(map2.get(fVar2.mo35062f()));
                        map3.put(fVar2, new C1077i(outputConfiguration));
                    }
                }
            }
        }
        return map3;
    }

    /* JADX INFO: renamed from: v */
    public static Map<Integer, List<C8523o3.f>> m51481v(Collection<C8523o3.f> collection) {
        HashMap map = new HashMap();
        for (C8523o3.f fVar : collection) {
            if (fVar.mo35063g() > 0 && fVar.mo35061e().isEmpty()) {
                List arrayList = (List) map.get(Integer.valueOf(fVar.mo35063g()));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(Integer.valueOf(fVar.mo35063g()), arrayList);
                }
                arrayList.add(fVar);
            }
        }
        HashMap map2 = new HashMap();
        for (Integer num : map.keySet()) {
            num.intValue();
            if (((List) map.get(num)).size() >= 2) {
                map2.put(num, (List) map.get(num));
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: A */
    public final void m51482A(c cVar) {
        if (cVar.ordinal() > this.f49287i.ordinal()) {
            this.f49287i = cVar;
        }
        this.f49288j = cVar;
        if (!C9090a.m37194h() || this.f49287i.ordinal() < c.GET_SURFACE.ordinal()) {
            return;
        }
        C9090a.m37196j("CX:C2State[" + String.format("CaptureSession@%x", Integer.valueOf(hashCode())) + "]", cVar.ordinal());
    }

    @Override // p607z.InterfaceC13527l3
    /* JADX INFO: renamed from: a */
    public InterfaceFutureC10017x<Void> mo51483a(final C8523o3 c8523o3, final CameraDevice cameraDevice, InterfaceC13497h5.a aVar) {
        synchronized (this.f49279a) {
            try {
                if (this.f49288j.ordinal() == 2) {
                    m51482A(c.GET_SURFACE);
                    ArrayList arrayList = new ArrayList(c8523o3.m35024p());
                    this.f49286h = arrayList;
                    this.f49282d = aVar;
                    C10567d c10567dM41829g = C10567d.m41825c(aVar.mo51427j(arrayList, 5000L)).m41829g(new InterfaceC10564a() { // from class: z.i3
                        @Override // p404r0.InterfaceC10564a
                        public final InterfaceFutureC10017x apply(Object obj) {
                            return this.f49259a.m51500z((List) obj, c8523o3, cameraDevice);
                        }
                    }, this.f49282d.getExecutor());
                    C10577n.m41839j(c10567dM41829g, new a(), this.f49282d.getExecutor());
                    return C10577n.m41848s(c10567dM41829g);
                }
                C5555r1.m25291c("CaptureSession", "Open not allowed in state: " + this.f49288j);
                return C10577n.m41843n(new IllegalStateException("open() should not allow the state: " + this.f49288j));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p607z.InterfaceC13527l3
    /* JADX INFO: renamed from: b */
    public void mo51484b(List<C8506l1> list) {
        synchronized (this.f49279a) {
            try {
                switch (this.f49288j) {
                    case UNINITIALIZED:
                        throw new IllegalStateException("issueCaptureRequests() should not be possible in state: " + this.f49288j);
                    case RELEASED:
                    case RELEASING:
                    case CLOSED:
                        throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
                    case INITIALIZED:
                    case GET_SURFACE:
                    case OPENING:
                        this.f49280b.addAll(list);
                        break;
                    case OPENED:
                        this.f49280b.addAll(list);
                        m51498x();
                        break;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p607z.InterfaceC13527l3
    /* JADX INFO: renamed from: c */
    public boolean mo51485c() {
        boolean z10;
        synchronized (this.f49279a) {
            try {
                c cVar = this.f49288j;
                z10 = cVar == c.OPENED || cVar == c.OPENING;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // p607z.InterfaceC13527l3
    public void close() {
        synchronized (this.f49279a) {
            try {
                int iOrdinal = this.f49288j.ordinal();
                if (iOrdinal == 0) {
                    throw new IllegalStateException("close() should not be possible in state: " + this.f49288j);
                }
                if (iOrdinal == 2) {
                    m51482A(c.RELEASED);
                } else if (iOrdinal == 3) {
                    C12778g.m48588h(this.f49282d, "The Opener shouldn't null in state:" + this.f49288j);
                    this.f49282d.stop();
                    m51482A(c.RELEASED);
                } else if (iOrdinal == 6 || iOrdinal == 7) {
                    C12778g.m48588h(this.f49282d, "The Opener shouldn't null in state:" + this.f49288j);
                    this.f49282d.stop();
                    m51482A(c.CLOSED);
                    this.f49294p.m18595g();
                    this.f49284f = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p607z.InterfaceC13527l3
    /* JADX INFO: renamed from: d */
    public void mo51486d(C8523o3 c8523o3) {
        synchronized (this.f49279a) {
            try {
                switch (this.f49288j) {
                    case UNINITIALIZED:
                        throw new IllegalStateException("setSessionConfig() should not be possible in state: " + this.f49288j);
                    case RELEASED:
                    case RELEASING:
                    case CLOSED:
                        throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
                    case INITIALIZED:
                    case GET_SURFACE:
                    case OPENING:
                        this.f49284f = c8523o3;
                        break;
                    case OPENED:
                        this.f49284f = c8523o3;
                        if (c8523o3 == null) {
                            return;
                        }
                        if (!this.f49285g.keySet().containsAll(c8523o3.m35024p())) {
                            C5555r1.m25291c("CaptureSession", "Does not have the proper configured lists");
                            return;
                        } else {
                            C5555r1.m25289a("CaptureSession", "Attempting to submit CaptureRequest after setting");
                            m51499y(this.f49284f);
                        }
                        break;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p607z.InterfaceC13527l3
    /* JADX INFO: renamed from: e */
    public void mo51487e() {
        ArrayList arrayList;
        synchronized (this.f49279a) {
            try {
                if (this.f49280b.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(this.f49280b);
                    this.f49280b.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                C8506l1 c8506l1 = (C8506l1) obj;
                Iterator<AbstractC8549u> it = c8506l1.m34954c().iterator();
                while (it.hasNext()) {
                    it.next().mo35139a(c8506l1.m34957f());
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0054 A[Catch: all -> 0x001a, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:29:0x008d, B:8:0x0010, B:11:0x0016, B:17:0x0025, B:16:0x001e, B:18:0x002a, B:20:0x0054, B:21:0x0058, B:23:0x005c, B:24:0x0067, B:25:0x0069, B:27:0x006b, B:28:0x0088, B:32:0x0094, B:33:0x00ac), top: B:38:0x0003, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x005c A[Catch: all -> 0x001a, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:29:0x008d, B:8:0x0010, B:11:0x0016, B:17:0x0025, B:16:0x001e, B:18:0x002a, B:20:0x0054, B:21:0x0058, B:23:0x005c, B:24:0x0067, B:25:0x0069, B:27:0x006b, B:28:0x0088, B:32:0x0094, B:33:0x00ac), top: B:38:0x0003, inners: #0 }] */
    @Override // p607z.InterfaceC13527l3
    /* JADX INFO: renamed from: f */
    public InterfaceFutureC10017x<Void> mo51488f(boolean z10) {
        synchronized (this.f49279a) {
            int iOrdinal = this.f49288j.ordinal();
            if (iOrdinal == 0) {
                throw new IllegalStateException("release() should not be possible in state: " + this.f49288j);
            }
            switch (iOrdinal) {
                case 2:
                    m51482A(c.RELEASED);
                    return C10577n.m41845p(null);
                case 3:
                    C12778g.m48588h(this.f49282d, "The Opener shouldn't null in state:" + this.f49288j);
                    this.f49282d.stop();
                    m51482A(c.RELEASED);
                    return C10577n.m41845p(null);
                case 4:
                    if (this.f49289k == null) {
                        this.f49289k = C13018c.m49677a(new C13018c.c() { // from class: z.h3
                            @Override // p579y1.C13018c.c
                            /* JADX INFO: renamed from: a */
                            public final Object mo18588a(C13018c.a aVar) {
                                return C13519k3.m51475k(this.f49214a, aVar);
                            }
                        });
                    }
                    return this.f49289k;
                case 5:
                case 7:
                    InterfaceC13497h5 interfaceC13497h5 = this.f49283e;
                    if (interfaceC13497h5 != null) {
                        if (z10) {
                            try {
                                interfaceC13497h5.mo51418e();
                            } catch (CameraAccessException e10) {
                                C5555r1.m25292d("CaptureSession", "Unable to abort captures.", e10);
                            }
                        }
                        this.f49283e.close();
                        break;
                    }
                    m51482A(c.RELEASING);
                    this.f49294p.m18595g();
                    C12778g.m48588h(this.f49282d, "The Opener shouldn't null in state:" + this.f49288j);
                    if (this.f49282d.stop()) {
                        m51494s();
                        return C10577n.m41845p(null);
                    }
                    if (this.f49289k == null) {
                        this.f49289k = C13018c.m49677a(new C13018c.c() { // from class: z.h3
                            @Override // p579y1.C13018c.c
                            /* JADX INFO: renamed from: a */
                            public final Object mo18588a(C13018c.a aVar) {
                                return C13519k3.m51475k(this.f49214a, aVar);
                            }
                        });
                    }
                    return this.f49289k;
                case 6:
                    m51482A(c.RELEASING);
                    this.f49294p.m18595g();
                    C12778g.m48588h(this.f49282d, "The Opener shouldn't null in state:" + this.f49288j);
                    if (this.f49282d.stop()) {
                        m51494s();
                        return C10577n.m41845p(null);
                    }
                    if (this.f49289k == null) {
                        this.f49289k = C13018c.m49677a(new C13018c.c() { // from class: z.h3
                            @Override // p579y1.C13018c.c
                            /* JADX INFO: renamed from: a */
                            public final Object mo18588a(C13018c.a aVar) {
                                return C13519k3.m51475k(this.f49214a, aVar);
                            }
                        });
                    }
                    return this.f49289k;
                default:
                    return C10577n.m41845p(null);
            }
        }
    }

    @Override // p607z.InterfaceC13527l3
    /* JADX INFO: renamed from: g */
    public List<C8506l1> mo51489g() {
        List<C8506l1> listUnmodifiableList;
        synchronized (this.f49279a) {
            listUnmodifiableList = Collections.unmodifiableList(this.f49280b);
        }
        return listUnmodifiableList;
    }

    @Override // p607z.InterfaceC13527l3
    /* JADX INFO: renamed from: h */
    public C8523o3 mo51490h() {
        C8523o3 c8523o3;
        synchronized (this.f49279a) {
            c8523o3 = this.f49284f;
        }
        return c8523o3;
    }

    @Override // p607z.InterfaceC13527l3
    /* JADX INFO: renamed from: i */
    public void mo51491i(Map<AbstractC8551u1, Long> map) {
        synchronized (this.f49279a) {
            this.f49291m = map;
        }
    }

    /* JADX INFO: renamed from: p */
    public final int m51492p(List<CaptureRequest> list, C13593u2 c13593u2) {
        C13593u2 c13593u3 = new C13593u2();
        int iMo51423m = -1;
        for (CaptureRequest captureRequest : list) {
            InterfaceC13497h5 interfaceC13497h5 = this.f49283e;
            Objects.requireNonNull(interfaceC13497h5);
            List<CaptureRequest> listMo51421i = interfaceC13497h5.mo51421i(captureRequest);
            Iterator<CaptureRequest> it = listMo51421i.iterator();
            while (it.hasNext()) {
                c13593u3.m51733a(it.next(), Collections.singletonList(new C13441a5(captureRequest, c13593u2)));
            }
            iMo51423m = this.f49283e.mo51423m(listMo51421i, c13593u3);
        }
        return iMo51423m;
    }

    /* JADX INFO: renamed from: q */
    public final CameraCaptureSession.CaptureCallback m51493q(List<AbstractC8549u> list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        Iterator<AbstractC8549u> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C13463d3.m51217a(it.next()));
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return C13437a1.m51171a(arrayList);
    }

    /* JADX INFO: renamed from: s */
    public void m51494s() {
        c cVar = this.f49288j;
        c cVar2 = c.RELEASED;
        if (cVar == cVar2) {
            C5555r1.m25289a("CaptureSession", "Skipping finishClose due to being state RELEASED.");
            return;
        }
        m51482A(cVar2);
        this.f49283e = null;
        C13018c.a<Void> aVar = this.f49290l;
        if (aVar != null) {
            aVar.m49680c(null);
            this.f49290l = null;
        }
    }

    /* JADX INFO: renamed from: t */
    public final C1077i m51495t(C8523o3.f fVar, Map<AbstractC8551u1, Surface> map, String str) {
        long jLongValue;
        DynamicRangeProfiles dynamicRangeProfilesM5998d;
        Surface surface = map.get(fVar.mo35062f());
        C12778g.m48588h(surface, "Surface in OutputConfig not found in configuredSurfaceMap.");
        C1077i c1077i = new C1077i(fVar.mo35063g(), surface);
        if (str != null) {
            c1077i.m6015g(str);
        } else {
            c1077i.m6015g(fVar.mo35060d());
        }
        if (fVar.mo35059c() == 0) {
            c1077i.m6014f(1);
        } else if (fVar.mo35059c() == 1) {
            c1077i.m6014f(2);
        }
        if (!fVar.mo35061e().isEmpty()) {
            c1077i.m6010b();
            Iterator<AbstractC8551u1> it = fVar.mo35061e().iterator();
            while (it.hasNext()) {
                Surface surface2 = map.get(it.next());
                C12778g.m48588h(surface2, "Surface in OutputConfig not found in configuredSurfaceMap.");
                c1077i.m6009a(surface2);
            }
        }
        if (Build.VERSION.SDK_INT < 33 || (dynamicRangeProfilesM5998d = this.f49295q.m5998d()) == null) {
            jLongValue = 1;
        } else {
            C5526k0 c5526k0Mo35058b = fVar.mo35058b();
            Long lM5991a = C1071c.m5991a(c5526k0Mo35058b, dynamicRangeProfilesM5998d);
            if (lM5991a == null) {
                C5555r1.m25291c("CaptureSession", "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n  " + c5526k0Mo35058b);
                jLongValue = 1;
            } else {
                jLongValue = lM5991a.longValue();
            }
        }
        c1077i.m6013e(jLongValue);
        return c1077i;
    }

    /* JADX INFO: renamed from: u */
    public final List<C1077i> m51496u(List<C1077i> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C1077i c1077i : list) {
            if (!arrayList.contains(c1077i.m6012d())) {
                arrayList.add(c1077i.m6012d());
                arrayList2.add(c1077i);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: w */
    public int m51497w(List<C8506l1> list) {
        synchronized (this.f49279a) {
            try {
                if (this.f49288j != c.OPENED) {
                    C5555r1.m25289a("CaptureSession", "Skipping issueBurstCaptureRequest due to session closed");
                    return -1;
                }
                if (list.isEmpty()) {
                    return -1;
                }
                try {
                    C13593u2 c13593u2 = new C13593u2();
                    ArrayList arrayList = new ArrayList();
                    C5555r1.m25289a("CaptureSession", "Issuing capture request.");
                    int i10 = 0;
                    boolean z10 = false;
                    for (C8506l1 c8506l1 : list) {
                        if (!c8506l1.m34960i().isEmpty()) {
                            Iterator<AbstractC8551u1> it = c8506l1.m34960i().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    if (c8506l1.m34962k() == 2) {
                                        z10 = true;
                                    }
                                    C8506l1.a aVarM34967k = C8506l1.a.m34967k(c8506l1);
                                    if (c8506l1.m34962k() == 5 && c8506l1.m34955d() != null) {
                                        aVarM34967k.m34981p(c8506l1.m34955d());
                                    }
                                    C8523o3 c8523o3 = this.f49284f;
                                    if (c8523o3 != null) {
                                        aVarM34967k.m34972e(c8523o3.m35020l().m34958g());
                                    }
                                    aVarM34967k.m34972e(c8506l1.m34958g());
                                    CaptureRequest captureRequestM51469e = C13518k2.m51469e(aVarM34967k.m34975h(), this.f49283e.mo51419f(), this.f49285g, false, this.f49296r);
                                    if (captureRequestM51469e != null) {
                                        List<CameraCaptureSession.CaptureCallback> arrayList2 = new ArrayList<>();
                                        Iterator<AbstractC8549u> it2 = c8506l1.m34954c().iterator();
                                        while (it2.hasNext()) {
                                            C13463d3.m51218b(it2.next(), arrayList2);
                                        }
                                        c13593u2.m51733a(captureRequestM51469e, arrayList2);
                                        arrayList.add(captureRequestM51469e);
                                        break;
                                    }
                                    C5555r1.m25289a("CaptureSession", "Skipping issuing request without surface.");
                                    return -1;
                                }
                                AbstractC8551u1 next = it.next();
                                if (!this.f49285g.containsKey(next)) {
                                    C5555r1.m25289a("CaptureSession", "Skipping capture request with invalid surface: " + next);
                                    break;
                                }
                            }
                        } else {
                            C5555r1.m25289a("CaptureSession", "Skipping issuing empty capture request.");
                        }
                    }
                    if (arrayList.isEmpty()) {
                        C5555r1.m25289a("CaptureSession", "Skipping issuing burst request due to no valid request elements");
                        return -1;
                    }
                    if (this.f49292n.m18600a(arrayList, z10)) {
                        this.f49283e.mo51414a();
                        c13593u2.m51735c(new C13593u2.a() { // from class: z.g3
                            @Override // p607z.C13593u2.a
                            /* JADX INFO: renamed from: a */
                            public final void mo51292a(CameraCaptureSession cameraCaptureSession, int i11, boolean z11) {
                                C13519k3.m51477m(this.f49162a, cameraCaptureSession, i11, z11);
                            }
                        });
                    }
                    if (this.f49293o.m18605b(arrayList, z10)) {
                        c13593u2.m51733a((CaptureRequest) arrayList.get(arrayList.size() - 1), Collections.singletonList(new b()));
                    }
                    if (this.f49298t != null) {
                        int size = arrayList.size();
                        while (i10 < size) {
                            Object obj = arrayList.get(i10);
                            i10++;
                            this.f49298t.m22610a((CaptureRequest) obj);
                        }
                    }
                    C8523o3 c8523o4 = this.f49284f;
                    if (c8523o4 == null || c8523o4.m35022n() != 1) {
                        return this.f49283e.mo51423m(arrayList, c13593u2);
                    }
                    return m51492p(arrayList, c13593u2);
                } catch (CameraAccessException e10) {
                    C5555r1.m25291c("CaptureSession", "Unable to access camera: " + e10.getMessage());
                    Thread.dumpStack();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public void m51498x() {
        this.f49294p.m18593e().mo39979a(new Runnable() { // from class: z.j3
            @Override // java.lang.Runnable
            public final void run() {
                C13519k3.m51474j(this.f49271a);
            }
        }, C10212c.m40915b());
    }

    /* JADX INFO: renamed from: y */
    public int m51499y(C8523o3 c8523o3) {
        synchronized (this.f49279a) {
            try {
                if (c8523o3 == null) {
                    C5555r1.m25289a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no configuration case.");
                    return -1;
                }
                if (this.f49288j != c.OPENED) {
                    C5555r1.m25289a("CaptureSession", "Skipping issueRepeatingCaptureRequests due to session closed");
                    return -1;
                }
                C8506l1 c8506l1M35020l = c8523o3.m35020l();
                if (c8506l1M35020l.m34960i().isEmpty()) {
                    C5555r1.m25289a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no surface.");
                    try {
                        this.f49283e.mo51414a();
                    } catch (CameraAccessException e10) {
                        C5555r1.m25291c("CaptureSession", "Unable to access camera: " + e10.getMessage());
                        Thread.dumpStack();
                    }
                    return -1;
                }
                try {
                    C5555r1.m25289a("CaptureSession", "Issuing request for session.");
                    CaptureRequest captureRequestM51469e = C13518k2.m51469e(c8506l1M35020l, this.f49283e.mo51419f(), this.f49285g, true, this.f49296r);
                    if (captureRequestM51469e == null) {
                        C5555r1.m25289a("CaptureSession", "Skipping issuing empty request for session.");
                        return -1;
                    }
                    CameraCaptureSession.CaptureCallback captureCallbackM18592d = this.f49294p.m18592d(m51493q(c8506l1M35020l.m34954c(), new CameraCaptureSession.CaptureCallback[0]));
                    InterfaceC4766i interfaceC4766i = this.f49298t;
                    if (interfaceC4766i != null) {
                        interfaceC4766i.m22610a(captureRequestM51469e);
                    }
                    if (c8523o3.m35022n() != 1) {
                        return this.f49283e.mo51420g(captureRequestM51469e, captureCallbackM18592d);
                    }
                    return this.f49283e.mo51422l(this.f49283e.mo51421i(captureRequestM51469e), captureCallbackM18592d);
                } catch (CameraAccessException e11) {
                    C5555r1.m25291c("CaptureSession", "Unable to access camera: " + e11.getMessage());
                    Thread.dumpStack();
                    return -1;
                }
                throw th;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public final InterfaceFutureC10017x<Void> m51500z(List<Surface> list, C8523o3 c8523o3, CameraDevice cameraDevice) {
        synchronized (this.f49279a) {
            try {
                int iOrdinal = this.f49288j.ordinal();
                if (iOrdinal == 0 || iOrdinal == 7 || iOrdinal == 2) {
                    return C10577n.m41843n(new IllegalStateException("openCaptureSession() should not be possible in state: " + this.f49288j));
                }
                if (iOrdinal != 3) {
                    return C10577n.m41843n(new CancellationException("openCaptureSession() not execute in state: " + this.f49288j));
                }
                this.f49285g.clear();
                for (int i10 = 0; i10 < list.size(); i10++) {
                    this.f49285g.put(this.f49286h.get(i10), list.get(i10));
                }
                m51482A(c.OPENING);
                C5555r1.m25289a("CaptureSession", "Opening capture session.");
                InterfaceC13497h5.c cVarM51613x = C13582s5.m51613x(this.f49281c, new C13582s5.a(c8523o3.m35021m()));
                C12985a c12985a = new C12985a(c8523o3.m35015g());
                C8506l1.a aVarM34967k = C8506l1.a.m34967k(c8523o3.m35020l());
                Map map = new HashMap();
                if (this.f49297s && Build.VERSION.SDK_INT >= 35) {
                    map = m51480r(m51481v(c8523o3.m35017i()), this.f49285g);
                }
                ArrayList arrayList = new ArrayList();
                String strM49580l0 = c12985a.m49580l0(null);
                for (C8523o3.f fVar : c8523o3.m35017i()) {
                    C1077i c1077iM51495t = (!this.f49297s || Build.VERSION.SDK_INT < 35) ? null : (C1077i) map.get(fVar);
                    if (c1077iM51495t == null) {
                        c1077iM51495t = m51495t(fVar, this.f49285g, strM49580l0);
                        if (this.f49291m.containsKey(fVar.mo35062f())) {
                            c1077iM51495t.m6016h(this.f49291m.get(fVar.mo35062f()).longValue());
                        }
                    }
                    arrayList.add(c1077iM51495t);
                }
                C1083o c1083oMo51428k = this.f49282d.mo51428k(c8523o3.m35022n(), m51496u(arrayList), cVarM51613x);
                if (c8523o3.m35025q() == 5 && c8523o3.m35016h() != null) {
                    c1083oMo51428k.m6036f(C1076h.m6005b(c8523o3.m35016h()));
                }
                try {
                    CaptureRequest captureRequestM51470f = C13518k2.m51470f(aVarM34967k.m34975h(), cameraDevice, this.f49296r);
                    if (captureRequestM51470f != null) {
                        InterfaceC4766i interfaceC4766i = this.f49298t;
                        if (interfaceC4766i != null) {
                            interfaceC4766i.m22610a(captureRequestM51470f);
                        }
                        c1083oMo51428k.m6037g(captureRequestM51470f);
                    }
                    return this.f49282d.mo51426h(cameraDevice, c1083oMo51428k, this.f49286h);
                } catch (CameraAccessException e10) {
                    return C10577n.m41843n(e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C13519k3(C1073e c1073e, boolean z10) {
        this(c1073e, new C8503k3(Collections.EMPTY_LIST), z10, null);
    }

    public C13519k3(C1073e c1073e, boolean z10, InterfaceC4766i interfaceC4766i) {
        this(c1073e, new C8503k3(Collections.EMPTY_LIST), z10, interfaceC4766i);
    }

    public C13519k3(C1073e c1073e, C8503k3 c8503k3, InterfaceC4766i interfaceC4766i) {
        this(c1073e, c8503k3, false, interfaceC4766i);
    }

    public C13519k3(C1073e c1073e, C8503k3 c8503k3, boolean z10, InterfaceC4766i interfaceC4766i) {
        this.f49279a = new Object();
        this.f49280b = new ArrayList();
        this.f49285g = new HashMap();
        this.f49286h = Collections.EMPTY_LIST;
        c cVar = c.UNINITIALIZED;
        this.f49287i = cVar;
        this.f49288j = cVar;
        this.f49291m = new HashMap();
        this.f49292n = new C3512v();
        this.f49293o = new C3516z();
        m51482A(c.INITIALIZED);
        this.f49295q = c1073e;
        this.f49281c = new d();
        this.f49294p = new C3509s(c8503k3.m34947a(CaptureNoResponseQuirk.class));
        this.f49296r = new C3515y(c8503k3);
        this.f49297s = z10;
        this.f49298t = interfaceC4766i;
    }
}
