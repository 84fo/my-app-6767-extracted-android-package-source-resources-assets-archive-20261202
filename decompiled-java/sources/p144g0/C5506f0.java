package p144g0;

import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.camera.core.impl.MetadataHolderService;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.concurrent.Executor;
import p159h0.InterfaceC6073a;
import p297n0.AbstractC8483h1;
import p297n0.C8459d1;
import p297n0.C8485h3;
import p297n0.C8491i3;
import p297n0.C8495j1;
import p297n0.C8497j3;
import p297n0.C8570y0;
import p297n0.C8575z0;
import p297n0.InterfaceC8498j4;
import p297n0.InterfaceC8510m0;
import p297n0.InterfaceC8515n0;
import p297n0.InterfaceC8525p0;
import p325o5.C9090a;
import p353p0.C9824f;
import p404r0.C10577n;
import p433s0.C10866n;
import p433s0.InterfaceC10865m;
import p446t.InterfaceC11160a;
import p467u2.C11586i;
import p549x2.C12778g;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: g0.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5506f0 {

    /* JADX INFO: renamed from: s */
    public static final Object f21538s = new Object();

    /* JADX INFO: renamed from: t */
    public static final SparseArray<Integer> f21539t = new SparseArray<>();

    /* JADX INFO: renamed from: a */
    public final C8459d1 f21540a;

    /* JADX INFO: renamed from: b */
    public final Object f21541b;

    /* JADX INFO: renamed from: c */
    public final C5510g0 f21542c;

    /* JADX INFO: renamed from: d */
    public final Executor f21543d;

    /* JADX INFO: renamed from: e */
    public final Handler f21544e;

    /* JADX INFO: renamed from: f */
    public final HandlerThread f21545f;

    /* JADX INFO: renamed from: g */
    public InterfaceC8515n0 f21546g;

    /* JADX INFO: renamed from: h */
    public InterfaceC8510m0 f21547h;

    /* JADX INFO: renamed from: i */
    public InterfaceC8498j4 f21548i;

    /* JADX INFO: renamed from: j */
    public InterfaceC10865m f21549j;

    /* JADX INFO: renamed from: k */
    public InterfaceC5581y f21550k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC5496c2 f21551l;

    /* JADX INFO: renamed from: m */
    public final InterfaceFutureC10017x<Void> f21552m;

    /* JADX INFO: renamed from: n */
    public final C8570y0 f21553n;

    /* JADX INFO: renamed from: o */
    public a f21554o;

    /* JADX INFO: renamed from: p */
    public InterfaceFutureC10017x<Void> f21555p;

    /* JADX INFO: renamed from: q */
    public final Integer f21556q;

    /* JADX INFO: renamed from: r */
    public final int f21557r;

    /* JADX INFO: renamed from: g0.f0$a */
    public enum a {
        UNINITIALIZED,
        INITIALIZING,
        INITIALIZING_ERROR,
        INITIALIZED,
        SHUTDOWN
    }

    public C5506f0(Context context, C5510g0.b bVar) {
        this(context, bVar, new C8497j3());
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0136  */
    /* JADX WARN: Code duplicated, block: B:39:0x016f A[Catch: all -> 0x01cb, TryCatch #4 {all -> 0x01cb, blocks: (B:3:0x0017, B:5:0x001f, B:7:0x003b, B:9:0x005a, B:11:0x0075, B:18:0x0087, B:19:0x00b0, B:21:0x00b6, B:22:0x00c6, B:24:0x00e9, B:25:0x00ec, B:28:0x00f6, B:29:0x0102, B:30:0x0103, B:31:0x010f, B:32:0x0110, B:33:0x011c, B:34:0x011d, B:38:0x013b, B:39:0x016f, B:40:0x0171, B:43:0x0177, B:45:0x017d, B:46:0x0184, B:48:0x0188, B:49:0x01b4, B:51:0x01b8, B:52:0x01bc, B:57:0x01ca, B:41:0x0172, B:42:0x0176), top: B:63:0x0017, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x017d A[Catch: all -> 0x01cb, TryCatch #4 {all -> 0x01cb, blocks: (B:3:0x0017, B:5:0x001f, B:7:0x003b, B:9:0x005a, B:11:0x0075, B:18:0x0087, B:19:0x00b0, B:21:0x00b6, B:22:0x00c6, B:24:0x00e9, B:25:0x00ec, B:28:0x00f6, B:29:0x0102, B:30:0x0103, B:31:0x010f, B:32:0x0110, B:33:0x011c, B:34:0x011d, B:38:0x013b, B:39:0x016f, B:40:0x0171, B:43:0x0177, B:45:0x017d, B:46:0x0184, B:48:0x0188, B:49:0x01b4, B:51:0x01b8, B:52:0x01bc, B:57:0x01ca, B:41:0x0172, B:42:0x0176), top: B:63:0x0017, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0184 A[Catch: all -> 0x01cb, TryCatch #4 {all -> 0x01cb, blocks: (B:3:0x0017, B:5:0x001f, B:7:0x003b, B:9:0x005a, B:11:0x0075, B:18:0x0087, B:19:0x00b0, B:21:0x00b6, B:22:0x00c6, B:24:0x00e9, B:25:0x00ec, B:28:0x00f6, B:29:0x0102, B:30:0x0103, B:31:0x010f, B:32:0x0110, B:33:0x011c, B:34:0x011d, B:38:0x013b, B:39:0x016f, B:40:0x0171, B:43:0x0177, B:45:0x017d, B:46:0x0184, B:48:0x0188, B:49:0x01b4, B:51:0x01b8, B:52:0x01bc, B:57:0x01ca, B:41:0x0172, B:42:0x0176), top: B:63:0x0017, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0188 A[Catch: all -> 0x01cb, TryCatch #4 {all -> 0x01cb, blocks: (B:3:0x0017, B:5:0x001f, B:7:0x003b, B:9:0x005a, B:11:0x0075, B:18:0x0087, B:19:0x00b0, B:21:0x00b6, B:22:0x00c6, B:24:0x00e9, B:25:0x00ec, B:28:0x00f6, B:29:0x0102, B:30:0x0103, B:31:0x010f, B:32:0x0110, B:33:0x011c, B:34:0x011d, B:38:0x013b, B:39:0x016f, B:40:0x0171, B:43:0x0177, B:45:0x017d, B:46:0x0184, B:48:0x0188, B:49:0x01b4, B:51:0x01b8, B:52:0x01bc, B:57:0x01ca, B:41:0x0172, B:42:0x0176), top: B:63:0x0017, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x01b4 A[Catch: all -> 0x01cb, TryCatch #4 {all -> 0x01cb, blocks: (B:3:0x0017, B:5:0x001f, B:7:0x003b, B:9:0x005a, B:11:0x0075, B:18:0x0087, B:19:0x00b0, B:21:0x00b6, B:22:0x00c6, B:24:0x00e9, B:25:0x00ec, B:28:0x00f6, B:29:0x0102, B:30:0x0103, B:31:0x010f, B:32:0x0110, B:33:0x011c, B:34:0x011d, B:38:0x013b, B:39:0x016f, B:40:0x0171, B:43:0x0177, B:45:0x017d, B:46:0x0184, B:48:0x0188, B:49:0x01b4, B:51:0x01b8, B:52:0x01bc, B:57:0x01ca, B:41:0x0172, B:42:0x0176), top: B:63:0x0017, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x01b8 A[Catch: all -> 0x01cb, TryCatch #4 {all -> 0x01cb, blocks: (B:3:0x0017, B:5:0x001f, B:7:0x003b, B:9:0x005a, B:11:0x0075, B:18:0x0087, B:19:0x00b0, B:21:0x00b6, B:22:0x00c6, B:24:0x00e9, B:25:0x00ec, B:28:0x00f6, B:29:0x0102, B:30:0x0103, B:31:0x010f, B:32:0x0110, B:33:0x011c, B:34:0x011d, B:38:0x013b, B:39:0x016f, B:40:0x0171, B:43:0x0177, B:45:0x017d, B:46:0x0184, B:48:0x0188, B:49:0x01b4, B:51:0x01b8, B:52:0x01bc, B:57:0x01ca, B:41:0x0172, B:42:0x0176), top: B:63:0x0017, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x01bc A[Catch: all -> 0x01cb, TRY_LEAVE, TryCatch #4 {all -> 0x01cb, blocks: (B:3:0x0017, B:5:0x001f, B:7:0x003b, B:9:0x005a, B:11:0x0075, B:18:0x0087, B:19:0x00b0, B:21:0x00b6, B:22:0x00c6, B:24:0x00e9, B:25:0x00ec, B:28:0x00f6, B:29:0x0102, B:30:0x0103, B:31:0x010f, B:32:0x0110, B:33:0x011c, B:34:0x011d, B:38:0x013b, B:39:0x016f, B:40:0x0171, B:43:0x0177, B:45:0x017d, B:46:0x0184, B:48:0x0188, B:49:0x01b4, B:51:0x01b8, B:52:0x01bc, B:57:0x01ca, B:41:0x0172, B:42:0x0176), top: B:63:0x0017, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0172 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x0188, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m25057a(final C5506f0 c5506f0, Context context, final Executor executor, final int i10, final C13018c.a aVar, final long j10) {
        InterfaceC5496c2.c cVarMo25037e;
        c5506f0.getClass();
        C9090a.m37189c("CX:initAndRetryRecursively");
        final Context contextM39276a = C9824f.m39276a(context);
        try {
            try {
                InterfaceC8515n0.a aVarM25174j0 = c5506f0.f21542c.m25174j0(null);
                if (aVarM25174j0 == null) {
                    throw new C5547p1(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
                }
                AbstractC8483h1 abstractC8483h1M34854a = AbstractC8483h1.m34854a(c5506f0.f21543d, c5506f0.f21544e);
                C5569v c5569vM25172h0 = c5506f0.f21542c.m25172h0(null);
                long jM25175k0 = c5506f0.f21542c.m25175k0();
                InterfaceC8498j4.c cVarM25181q0 = c5506f0.f21542c.m25181q0(null);
                if (cVarM25181q0 == null) {
                    throw new C5547p1(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                }
                c5506f0.f21548i = cVarM25181q0.mo34944a(contextM39276a);
                C10866n c10866n = new C10866n(c5506f0.f21548i, null);
                c5506f0.f21549j = c10866n;
                c5506f0.f21546g = aVarM25174j0.mo35001a(contextM39276a, abstractC8483h1M34854a, c5569vM25172h0, jM25175k0, c5506f0.f21542c, c10866n);
                InterfaceC8510m0.a aVarM25178n0 = c5506f0.f21542c.m25178n0(null);
                if (aVarM25178n0 == null) {
                    throw new C5547p1(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                }
                InterfaceC8510m0 interfaceC8510m0Mo34993a = aVarM25178n0.mo34993a(contextM39276a, c5506f0.f21546g.mo34996a(), c5506f0.f21546g.mo34999d());
                c5506f0.f21547h = interfaceC8510m0Mo34993a;
                c5506f0.f21549j.mo42853b(interfaceC8510m0Mo34993a);
                if (executor instanceof ExecutorC5549q) {
                    ((ExecutorC5549q) executor).m25285e(c5506f0.f21546g);
                }
                c5506f0.f21540a.m34755n(c5506f0.f21546g);
                InterfaceC6073a interfaceC6073aMo35000f = c5506f0.f21546g.mo35000f();
                interfaceC6073aMo35000f.m26567a(c5506f0.f21540a);
                c5506f0.f21550k = new C5585z(c5506f0.f21540a, interfaceC6073aMo35000f, c5506f0.f21548i, c5506f0.f21549j);
                Iterator<InterfaceC8525p0> it = c5506f0.f21540a.m34754m().iterator();
                while (it.hasNext()) {
                    it.next().mo6150k().mo34759g(c5506f0.f21550k);
                }
                c5506f0.f21553n.m35246A(c5506f0.f21546g, c5506f0.f21540a);
                c5506f0.f21553n.m35247k(c5506f0.f21547h);
                c5506f0.f21553n.m35247k(c5506f0.f21546g.mo35000f());
                C8495j1.m34934a(contextM39276a, c5506f0.f21540a, c5569vM25172h0);
                if (i10 > 1) {
                    c5506f0.m25077s(null);
                }
                c5506f0.m25074p();
                aVar.m49680c(null);
                C9090a.m37192f();
            } catch (Throwable th2) {
                C9090a.m37192f();
                throw th2;
            }
        } catch (C5547p1 e10) {
            e = e10;
            C8575z0 c8575z0 = new C8575z0(j10, i10, e);
            cVarMo25037e = c5506f0.f21551l.mo25037e(c8575z0);
            c5506f0.m25077s(c8575z0);
            c5506f0.f21553n.m35256z();
            if (cVarMo25037e.m25051d() || i10 >= Integer.MAX_VALUE) {
                synchronized (c5506f0.f21541b) {
                    c5506f0.f21554o = a.INITIALIZING_ERROR;
                }
                if (cVarMo25037e.m25050c()) {
                    c5506f0.m25074p();
                    aVar.m49680c(null);
                } else if (e instanceof C8495j1.b) {
                    String str = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((C8495j1.b) e).m34936a();
                    C5555r1.m25292d("CameraX", str, e);
                    aVar.m49683f(new C5547p1(new C5577x(3, str)));
                } else if (e instanceof C5547p1) {
                    aVar.m49683f(e);
                } else {
                    aVar.m49683f(new C5547p1(e));
                }
            } else {
                C5555r1.m25301m("CameraX", "Retry init. Start time " + j10 + " current time " + SystemClock.elapsedRealtime(), e);
                C11586i.m44986b(c5506f0.f21544e, new Runnable() { // from class: g0.e0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f21525a.m25072n(executor, j10, i10 + 1, contextM39276a, aVar);
                    }
                }, "retry_token", cVarMo25037e.m25049b());
            }
            C9090a.m37192f();
        } catch (RuntimeException e11) {
            e = e11;
            C8575z0 c8575z1 = new C8575z0(j10, i10, e);
            cVarMo25037e = c5506f0.f21551l.mo25037e(c8575z1);
            c5506f0.m25077s(c8575z1);
            c5506f0.f21553n.m35256z();
            if (cVarMo25037e.m25051d()) {
                synchronized (c5506f0.f21541b) {
                    c5506f0.f21554o = a.INITIALIZING_ERROR;
                    if (cVarMo25037e.m25050c()) {
                        c5506f0.m25074p();
                        aVar.m49680c(null);
                    } else if (e instanceof C8495j1.b) {
                        String str2 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((C8495j1.b) e).m34936a();
                        C5555r1.m25292d("CameraX", str2, e);
                        aVar.m49683f(new C5547p1(new C5577x(3, str2)));
                    } else if (e instanceof C5547p1) {
                        aVar.m49683f(e);
                    } else {
                        aVar.m49683f(new C5547p1(e));
                    }
                }
            } else {
                synchronized (c5506f0.f21541b) {
                    c5506f0.f21554o = a.INITIALIZING_ERROR;
                    if (cVarMo25037e.m25050c()) {
                        c5506f0.m25074p();
                        aVar.m49680c(null);
                    } else if (e instanceof C8495j1.b) {
                        String str3 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((C8495j1.b) e).m34936a();
                        C5555r1.m25292d("CameraX", str3, e);
                        aVar.m49683f(new C5547p1(new C5577x(3, str3)));
                    } else if (e instanceof C5547p1) {
                        aVar.m49683f(e);
                    } else {
                        aVar.m49683f(new C5547p1(e));
                    }
                }
            }
            C9090a.m37192f();
        } catch (C8495j1.b e12) {
            e = e12;
            C8575z0 c8575z2 = new C8575z0(j10, i10, e);
            cVarMo25037e = c5506f0.f21551l.mo25037e(c8575z2);
            c5506f0.m25077s(c8575z2);
            c5506f0.f21553n.m35256z();
            if (cVarMo25037e.m25051d()) {
                synchronized (c5506f0.f21541b) {
                    c5506f0.f21554o = a.INITIALIZING_ERROR;
                    if (cVarMo25037e.m25050c()) {
                        c5506f0.m25074p();
                        aVar.m49680c(null);
                    } else if (e instanceof C8495j1.b) {
                        String str4 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((C8495j1.b) e).m34936a();
                        C5555r1.m25292d("CameraX", str4, e);
                        aVar.m49683f(new C5547p1(new C5577x(3, str4)));
                    } else if (e instanceof C5547p1) {
                        aVar.m49683f(e);
                    } else {
                        aVar.m49683f(new C5547p1(e));
                    }
                }
            } else {
                synchronized (c5506f0.f21541b) {
                    c5506f0.f21554o = a.INITIALIZING_ERROR;
                    if (cVarMo25037e.m25050c()) {
                        c5506f0.m25074p();
                        aVar.m49680c(null);
                    } else if (e instanceof C8495j1.b) {
                        String str5 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((C8495j1.b) e).m34936a();
                        C5555r1.m25292d("CameraX", str5, e);
                        aVar.m49683f(new C5547p1(new C5577x(3, str5)));
                    } else if (e instanceof C5547p1) {
                        aVar.m49683f(e);
                    } else {
                        aVar.m49683f(new C5547p1(e));
                    }
                }
            }
            C9090a.m37192f();
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m25058b(C5506f0 c5506f0, C13018c.a aVar) {
        c5506f0.f21546g.shutdown();
        if (c5506f0.f21545f != null) {
            Executor executor = c5506f0.f21543d;
            if (executor instanceof ExecutorC5549q) {
                ((ExecutorC5549q) executor).m25284d();
            }
            c5506f0.f21545f.quit();
        }
        aVar.m49680c(null);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m25059c(C5506f0 c5506f0, Context context, C13018c.a aVar) {
        c5506f0.m25072n(c5506f0.f21543d, SystemClock.elapsedRealtime(), 1, context, aVar);
        return "CameraX initInternal";
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Object m25060d(final C5506f0 c5506f0, final C13018c.a aVar) {
        c5506f0.f21553n.m35256z();
        c5506f0.f21540a.m34752k().mo39979a(new Runnable() { // from class: g0.d0
            @Override // java.lang.Runnable
            public final void run() {
                C5506f0.m25058b(this.f21519a, aVar);
            }
        }, c5506f0.f21543d);
        return "CameraX shutdownInternal";
    }

    /* JADX INFO: renamed from: f */
    public static void m25062f(Integer num) {
        synchronized (f21538s) {
            try {
                if (num == null) {
                    return;
                }
                SparseArray<Integer> sparseArray = f21539t;
                int iIntValue = sparseArray.get(num.intValue()).intValue() - 1;
                if (iIntValue == 0) {
                    sparseArray.remove(num.intValue());
                } else {
                    sparseArray.put(num.intValue(), Integer.valueOf(iIntValue));
                }
                m25065t();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static C5510g0.b m25063k(Context context) {
        ComponentCallbacks2 componentCallbacks2M39277b = C9824f.m39277b(context);
        if (componentCallbacks2M39277b instanceof C5510g0.b) {
            return (C5510g0.b) componentCallbacks2M39277b;
        }
        try {
            Context contextM39276a = C9824f.m39276a(context);
            Bundle bundle = contextM39276a.getPackageManager().getServiceInfo(new ComponentName(contextM39276a, (Class<?>) MetadataHolderService.class), 640).metaData;
            String string = bundle != null ? bundle.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER") : null;
            if (string != null) {
                return (C5510g0.b) Class.forName(string).getDeclaredConstructor(null).newInstance(null);
            }
            C5555r1.m25291c("CameraX", "No default CameraXConfig.Provider specified in meta-data. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            e = e10;
            C5555r1.m25292d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (ClassNotFoundException e11) {
            e = e11;
            C5555r1.m25292d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (IllegalAccessException e12) {
            e = e12;
            C5555r1.m25292d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (InstantiationException e13) {
            e = e13;
            C5555r1.m25292d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (NoSuchMethodException e14) {
            e = e14;
            C5555r1.m25292d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (NullPointerException e15) {
            e = e15;
            C5555r1.m25292d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (InvocationTargetException e16) {
            e = e16;
            C5555r1.m25292d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m25064m(Integer num) {
        synchronized (f21538s) {
            try {
                if (num == null) {
                    return;
                }
                C12778g.m48583c(num.intValue(), 3, 6, "minLogLevel");
                SparseArray<Integer> sparseArray = f21539t;
                sparseArray.put(num.intValue(), Integer.valueOf(sparseArray.get(num.intValue()) != null ? 1 + sparseArray.get(num.intValue()).intValue() : 1));
                m25065t();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m25065t() {
        SparseArray<Integer> sparseArray = f21539t;
        if (sparseArray.size() == 0) {
            C5555r1.m25297i();
            return;
        }
        if (sparseArray.get(3) != null) {
            C5555r1.m25298j(3);
            return;
        }
        if (sparseArray.get(4) != null) {
            C5555r1.m25298j(4);
        } else if (sparseArray.get(5) != null) {
            C5555r1.m25298j(5);
        } else if (sparseArray.get(6) != null) {
            C5555r1.m25298j(6);
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m25066u(Context context, C8485h3 c8485h3, InterfaceC11160a<Context, C8485h3> interfaceC11160a) {
        if (c8485h3 != null) {
            C5555r1.m25289a("CameraX", "QuirkSettings from CameraXConfig: " + c8485h3);
        } else {
            c8485h3 = interfaceC11160a.apply(context);
            C5555r1.m25289a("CameraX", "QuirkSettings from app metadata: " + c8485h3);
        }
        if (c8485h3 == null) {
            c8485h3 = C8491i3.f32454b;
            C5555r1.m25289a("CameraX", "QuirkSettings by default: " + c8485h3);
        }
        C8491i3.m34909b().m34912d(c8485h3);
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC8515n0 m25067g() {
        InterfaceC8515n0 interfaceC8515n0 = this.f21546g;
        if (interfaceC8515n0 != null) {
            return interfaceC8515n0;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    /* JADX INFO: renamed from: h */
    public C8459d1 m25068h() {
        return this.f21540a;
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC5581y m25069i() {
        InterfaceC5581y interfaceC5581y = this.f21550k;
        if (interfaceC5581y != null) {
            return interfaceC5581y;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    /* JADX INFO: renamed from: j */
    public int m25070j() {
        return this.f21557r;
    }

    /* JADX INFO: renamed from: l */
    public InterfaceFutureC10017x<Void> m25071l() {
        return this.f21552m;
    }

    /* JADX INFO: renamed from: n */
    public final void m25072n(final Executor executor, final long j10, final int i10, final Context context, final C13018c.a<Void> aVar) {
        executor.execute(new Runnable() { // from class: g0.b0
            @Override // java.lang.Runnable
            public final void run() {
                C5506f0.m25057a(this.f21496a, context, executor, i10, aVar, j10);
            }
        });
    }

    /* JADX INFO: renamed from: o */
    public final InterfaceFutureC10017x<Void> m25073o(final Context context) {
        InterfaceFutureC10017x<Void> interfaceFutureC10017xM49677a;
        synchronized (this.f21541b) {
            C12778g.m48590j(this.f21554o == a.UNINITIALIZED, "CameraX.initInternal() should only be called once per instance");
            this.f21554o = a.INITIALIZING;
            interfaceFutureC10017xM49677a = C13018c.m49677a(new C13018c.c() { // from class: g0.a0
                @Override // p579y1.C13018c.c
                /* JADX INFO: renamed from: a */
                public final Object mo18588a(C13018c.a aVar) {
                    return C5506f0.m25059c(this.f21477a, context, aVar);
                }
            });
        }
        return interfaceFutureC10017xM49677a;
    }

    /* JADX INFO: renamed from: p */
    public final void m25074p() {
        synchronized (this.f21541b) {
            this.f21554o = a.INITIALIZED;
        }
    }

    /* JADX INFO: renamed from: q */
    public InterfaceFutureC10017x<Void> m25075q() {
        return m25076r();
    }

    /* JADX INFO: renamed from: r */
    public final InterfaceFutureC10017x<Void> m25076r() {
        synchronized (this.f21541b) {
            try {
                this.f21544e.removeCallbacksAndMessages("retry_token");
                int iOrdinal = this.f21554o.ordinal();
                if (iOrdinal == 0) {
                    this.f21554o = a.SHUTDOWN;
                    return C10577n.m41845p(null);
                }
                if (iOrdinal == 1) {
                    throw new IllegalStateException("CameraX could not be shutdown when it is initializing.");
                }
                if (iOrdinal == 2 || iOrdinal == 3) {
                    this.f21554o = a.SHUTDOWN;
                    m25062f(this.f21556q);
                    this.f21555p = C13018c.m49677a(new C13018c.c() { // from class: g0.c0
                        @Override // p579y1.C13018c.c
                        /* JADX INFO: renamed from: a */
                        public final Object mo18588a(C13018c.a aVar) {
                            return C5506f0.m25060d(this.f21506a, aVar);
                        }
                    });
                }
                return this.f21555p;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m25077s(InterfaceC5496c2.b bVar) {
        if (C9090a.m37194h()) {
            C9090a.m37196j("CX:CameraProvider-RetryStatus", bVar != null ? bVar.mo25045n() : -1);
        }
    }

    public C5506f0(Context context, C5510g0.b bVar, InterfaceC11160a<Context, C8485h3> interfaceC11160a) {
        this.f21540a = new C8459d1();
        this.f21541b = new Object();
        this.f21554o = a.UNINITIALIZED;
        this.f21555p = C10577n.m41845p(null);
        if (bVar != null) {
            this.f21542c = bVar.getCameraXConfig();
        } else {
            C5510g0.b bVarM25063k = m25063k(context);
            if (bVarM25063k == null) {
                throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            }
            this.f21542c = bVarM25063k.getCameraXConfig();
        }
        m25066u(context, this.f21542c.m25179o0(), interfaceC11160a);
        this.f21557r = this.f21542c.m25177m0();
        Executor executorM25173i0 = this.f21542c.m25173i0(null);
        Handler handlerM25180p0 = this.f21542c.m25180p0(null);
        executorM25173i0 = executorM25173i0 == null ? new ExecutorC5549q() : executorM25173i0;
        this.f21543d = executorM25173i0;
        if (handlerM25180p0 == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            this.f21545f = handlerThread;
            handlerThread.start();
            this.f21544e = C11586i.m44985a(handlerThread.getLooper());
        } else {
            this.f21545f = null;
            this.f21544e = handlerM25180p0;
        }
        Integer num = (Integer) this.f21542c.mo34744h(C5510g0.f21613V, null);
        this.f21556q = num;
        m25064m(num);
        this.f21551l = new InterfaceC5496c2.a(this.f21542c.m25176l0()).m25044a();
        this.f21553n = new C8570y0(executorM25173i0);
        this.f21552m = m25073o(context);
    }
}
