package p607z;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.media.CamcorderProfile;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import backtraceio.library.services.BacktraceMetrics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p001a0.C0003a;
import p001a0.C0008c0;
import p001a0.C0013f;
import p001a0.C0034p0;
import p020b0.C1073e;
import p021b1.C1090g;
import p036c0.C1434e;
import p062d0.C3493c;
import p117f0.C4767j;
import p117f0.InterfaceC4766i;
import p144g0.AbstractC5573w;
import p144g0.AbstractC5576w2;
import p144g0.C5488a2;
import p144g0.C5510g0;
import p144g0.C5555r1;
import p144g0.C5577x;
import p159h0.InterfaceC6073a;
import p205j0.InterfaceC6709a;
import p297n0.AbstractC8475g;
import p297n0.AbstractC8548t3;
import p297n0.AbstractC8551u1;
import p297n0.C8477g1;
import p297n0.C8486h4;
import p297n0.C8500k0;
import p297n0.C8502k2;
import p297n0.C8506l1;
import p297n0.C8523o3;
import p297n0.C8552u2;
import p297n0.InterfaceC8443a3;
import p297n0.InterfaceC8482h0;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8498j4;
import p297n0.InterfaceC8505l0;
import p297n0.InterfaceC8520o0;
import p297n0.InterfaceC8525p0;
import p297n0.InterfaceC8533q3;
import p325o5.C9090a;
import p372q0.C10212c;
import p404r0.C10567d;
import p404r0.C10577n;
import p404r0.InterfaceC10564a;
import p404r0.InterfaceC10566c;
import p549x2.C12778g;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: z.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C13591u0 implements InterfaceC8525p0 {

    /* JADX INFO: renamed from: A */
    public boolean f49509A;

    /* JADX INFO: renamed from: B */
    public boolean f49510B;

    /* JADX INFO: renamed from: C */
    public C13588t4 f49511C;

    /* JADX INFO: renamed from: D */
    public final C13551o3 f49512D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC13497h5.b f49513E;

    /* JADX INFO: renamed from: F */
    public final Set<String> f49514F;

    /* JADX INFO: renamed from: G */
    public InterfaceC8482h0 f49515G;

    /* JADX INFO: renamed from: H */
    public final Object f49516H;

    /* JADX INFO: renamed from: I */
    public InterfaceC8533q3 f49517I;

    /* JADX INFO: renamed from: J */
    public boolean f49518J;

    /* JADX INFO: renamed from: K */
    public final C13566q3 f49519K;

    /* JADX INFO: renamed from: L */
    public final C0008c0 f49520L;

    /* JADX INFO: renamed from: M */
    public final C1073e f49521M;

    /* JADX INFO: renamed from: N */
    public final C13489g5 f49522N;

    /* JADX INFO: renamed from: O */
    public final h f49523O;

    /* JADX INFO: renamed from: a */
    public final C8486h4 f49524a;

    /* JADX INFO: renamed from: b */
    public final C0034p0 f49525b;

    /* JADX INFO: renamed from: c */
    public final Executor f49526c;

    /* JADX INFO: renamed from: d */
    public final ScheduledExecutorService f49527d;

    /* JADX INFO: renamed from: e */
    public volatile i f49528e = i.INITIALIZED;

    /* JADX INFO: renamed from: f */
    public final C8552u2<InterfaceC8525p0.a> f49529f;

    /* JADX INFO: renamed from: g */
    public final C13628z2 f49530g;

    /* JADX INFO: renamed from: h */
    public final C13618y f49531h;

    /* JADX INFO: renamed from: i */
    public final j f49532i;

    /* JADX INFO: renamed from: j */
    public final C13626z0 f49533j;

    /* JADX INFO: renamed from: k */
    public CameraDevice f49534k;

    /* JADX INFO: renamed from: l */
    public int f49535l;

    /* JADX INFO: renamed from: m */
    public InterfaceC13527l3 f49536m;

    /* JADX INFO: renamed from: n */
    public final AtomicInteger f49537n;

    /* JADX INFO: renamed from: o */
    public InterfaceFutureC10017x<Void> f49538o;

    /* JADX INFO: renamed from: p */
    public C13018c.a<Void> f49539p;

    /* JADX INFO: renamed from: q */
    public final Map<InterfaceC13527l3, InterfaceFutureC10017x<Void>> f49540q;

    /* JADX INFO: renamed from: r */
    public int f49541r;

    /* JADX INFO: renamed from: s */
    public final e f49542s;

    /* JADX INFO: renamed from: t */
    public final f f49543t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC6073a f49544u;

    /* JADX INFO: renamed from: v */
    public final C8477g1 f49545v;

    /* JADX INFO: renamed from: w */
    public final C5510g0 f49546w;

    /* JADX INFO: renamed from: x */
    public final boolean f49547x;

    /* JADX INFO: renamed from: y */
    public final boolean f49548y;

    /* JADX INFO: renamed from: z */
    public boolean f49549z;

    /* JADX INFO: renamed from: z.u0$a */
    public class a implements InterfaceC13483g {
        public a() {
        }

        @Override // p607z.InterfaceC13483g
        /* JADX INFO: renamed from: a */
        public CamcorderProfile mo51237a(int i10, int i11) {
            return CamcorderProfile.get(i10, i11);
        }

        @Override // p607z.InterfaceC13483g
        /* JADX INFO: renamed from: b */
        public boolean mo51238b(int i10, int i11) {
            return CamcorderProfile.hasProfile(i10, i11);
        }
    }

    /* JADX INFO: renamed from: z.u0$b */
    public class b extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C13018c.a f49551a;

        public b(C13018c.a aVar) {
            this.f49551a = aVar;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            C13591u0.this.m51682a0("openCameraConfigAndClose camera closed");
            this.f49551a.m49680c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            C13591u0.this.m51682a0("openCameraConfigAndClose camera disconnected");
            this.f49551a.m49680c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            C13591u0.this.m51682a0("openCameraConfigAndClose camera error " + i10);
            this.f49551a.m49680c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(final CameraDevice cameraDevice) {
            C13591u0.this.m51682a0("openCameraConfigAndClose camera opened");
            InterfaceFutureC10017x interfaceFutureC10017xM51679X = C13591u0.this.m51679X(cameraDevice);
            Objects.requireNonNull(cameraDevice);
            interfaceFutureC10017xM51679X.mo39979a(new Runnable() { // from class: z.v0
                @Override // java.lang.Runnable
                public final void run() {
                    cameraDevice.close();
                }
            }, C13591u0.this.f49526c);
        }
    }

    /* JADX INFO: renamed from: z.u0$c */
    public class c implements InterfaceC10566c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC13527l3 f49553a;

        public c(InterfaceC13527l3 interfaceC13527l3) {
            this.f49553a = interfaceC13527l3;
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            C13591u0.this.f49540q.remove(this.f49553a);
            int iOrdinal = C13591u0.this.f49528e.ordinal();
            if (iOrdinal != 1 && iOrdinal != 5) {
                if (iOrdinal != 6 && (iOrdinal != 7 || C13591u0.this.f49535l == 0)) {
                    return;
                } else {
                    C13591u0.this.m51682a0("Camera reopen required. Checking if the current camera can be closed safely.");
                }
            }
            if (C13591u0.this.m51692o0()) {
                C13591u0 c13591u0 = C13591u0.this;
                if (c13591u0.f49534k != null) {
                    c13591u0.m51682a0("closing camera");
                    C0003a.m3a(C13591u0.this.f49534k);
                    C13591u0.this.f49534k = null;
                }
            }
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
        }
    }

    /* JADX INFO: renamed from: z.u0$d */
    public class d implements InterfaceC10566c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC13527l3 f49555a;

        public d(InterfaceC13527l3 interfaceC13527l3) {
            this.f49555a = interfaceC13527l3;
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            if (C13591u0.this.f49544u.mo20255e() == 2 && C13591u0.this.f49528e == i.OPENED) {
                C13591u0.this.m51661D0(i.CONFIGURED);
            }
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            if (th2 instanceof AbstractC8551u1.a) {
                C8523o3 c8523o3M51684c0 = C13591u0.this.m51684c0(((AbstractC8551u1.a) th2).m35156a());
                if (c8523o3M51684c0 != null) {
                    C13591u0.this.m51701x0(c8523o3M51684c0);
                    return;
                }
                return;
            }
            if (th2 instanceof CancellationException) {
                C13591u0.this.m51682a0("Unable to configure camera cancelled");
                return;
            }
            i iVar = C13591u0.this.f49528e;
            i iVar2 = i.OPENED;
            if (iVar == iVar2) {
                C13591u0.this.m51662E0(iVar2, AbstractC5573w.a.m25403b(4, th2));
            }
            C5555r1.m25292d("Camera2CameraImpl", "Unable to configure camera " + C13591u0.this, th2);
            C13591u0 c13591u0 = C13591u0.this;
            if (c13591u0.f49536m == this.f49555a) {
                c13591u0.m51659B0(false);
            }
        }
    }

    /* JADX INFO: renamed from: z.u0$e */
    public final class e extends CameraManager.AvailabilityCallback implements C8477g1.c {

        /* JADX INFO: renamed from: a */
        public final String f49557a;

        /* JADX INFO: renamed from: b */
        public boolean f49558b = true;

        public e(String str) {
            this.f49557a = str;
        }

        @Override // p297n0.C8477g1.c
        /* JADX INFO: renamed from: a */
        public void mo34836a() {
            if (C13591u0.this.f49528e == i.PENDING_OPEN || C13591u0.this.f49528e == i.OPENING_WITH_ERROR) {
                C13591u0.this.m51670M0(false);
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m51706b() {
            return this.f49558b;
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(String str) {
            if (this.f49557a.equals(str)) {
                this.f49558b = true;
                if (C13591u0.this.f49528e == i.PENDING_OPEN || C13591u0.this.f49528e == i.OPENING_WITH_ERROR) {
                    C13591u0.this.m51670M0(false);
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(String str) {
            if (this.f49557a.equals(str)) {
                this.f49558b = false;
            }
        }
    }

    /* JADX INFO: renamed from: z.u0$f */
    public final class f implements C8477g1.b {
        public f() {
        }

        @Override // p297n0.C8477g1.b
        /* JADX INFO: renamed from: a */
        public void mo34835a() {
            if (C13591u0.this.f49528e == i.OPENED) {
                C13591u0.this.m51699v0();
            }
        }
    }

    /* JADX INFO: renamed from: z.u0$g */
    public final class g implements InterfaceC8505l0.d {
        public g() {
        }

        @Override // p297n0.InterfaceC8505l0.d
        /* JADX INFO: renamed from: a */
        public void mo34950a() {
            C13591u0.this.m51671N0();
        }

        @Override // p297n0.InterfaceC8505l0.d
        /* JADX INFO: renamed from: b */
        public void mo34951b(List<C8506l1> list) {
            C13591u0.this.m51664G0((List) C12778g.m48587g(list));
        }
    }

    /* JADX INFO: renamed from: z.u0$i */
    public enum i {
        RELEASED,
        RELEASING,
        INITIALIZED,
        PENDING_OPEN,
        OPENING_WITH_ERROR,
        CLOSING,
        REOPENING_QUIRK,
        REOPENING,
        OPENING,
        OPENED,
        CONFIGURED
    }

    /* JADX INFO: renamed from: z.u0$j */
    public final class j extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a */
        public final Executor f49579a;

        /* JADX INFO: renamed from: b */
        public final ScheduledExecutorService f49580b;

        /* JADX INFO: renamed from: c */
        public b f49581c;

        /* JADX INFO: renamed from: d */
        public ScheduledFuture<?> f49582d;

        /* JADX INFO: renamed from: e */
        public final a f49583e;

        /* JADX INFO: renamed from: z.u0$j$a */
        public class a {

            /* JADX INFO: renamed from: a */
            public final long f49585a;

            /* JADX INFO: renamed from: b */
            public long f49586b = -1;

            public a(long j10) {
                this.f49585a = j10;
            }

            /* JADX INFO: renamed from: a */
            public boolean m51724a() {
                if (m51725b() < m51727d()) {
                    return true;
                }
                m51728e();
                return false;
            }

            /* JADX INFO: renamed from: b */
            public long m51725b() {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (this.f49586b == -1) {
                    this.f49586b = jUptimeMillis;
                }
                return jUptimeMillis - this.f49586b;
            }

            /* JADX INFO: renamed from: c */
            public int m51726c() {
                if (!j.this.m51723f()) {
                    return 700;
                }
                long jM51725b = m51725b();
                if (jM51725b <= 120000) {
                    return 1000;
                }
                return jM51725b <= 300000 ? 2000 : 4000;
            }

            /* JADX INFO: renamed from: d */
            public int m51727d() {
                if (!j.this.m51723f()) {
                    long j10 = this.f49585a;
                    return j10 > 0 ? Math.min((int) j10, BacktraceMetrics.defaultTimeBetweenRetriesMs) : BacktraceMetrics.defaultTimeBetweenRetriesMs;
                }
                long j11 = this.f49585a;
                if (j11 > 0) {
                    return Math.min((int) j11, 1800000);
                }
                return 1800000;
            }

            /* JADX INFO: renamed from: e */
            public void m51728e() {
                this.f49586b = -1L;
            }
        }

        /* JADX INFO: renamed from: z.u0$j$b */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a */
            public Executor f49588a;

            /* JADX INFO: renamed from: b */
            public boolean f49589b = false;

            public b(Executor executor) {
                this.f49588a = executor;
            }

            /* JADX INFO: renamed from: a */
            public static /* synthetic */ void m51729a(b bVar) {
                if (bVar.f49589b) {
                    return;
                }
                C12778g.m48589i(C13591u0.this.f49528e == i.REOPENING || C13591u0.this.f49528e == i.REOPENING_QUIRK);
                if (j.this.m51723f()) {
                    C13591u0.this.m51669L0(true);
                } else {
                    C13591u0.this.m51670M0(true);
                }
            }

            /* JADX INFO: renamed from: b */
            public void m51730b() {
                this.f49589b = true;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f49588a.execute(new Runnable() { // from class: z.y0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C13591u0.j.b.m51729a(this.f49680a);
                    }
                });
            }
        }

        public j(Executor executor, ScheduledExecutorService scheduledExecutorService, long j10) {
            this.f49579a = executor;
            this.f49580b = scheduledExecutorService;
            this.f49583e = new a(j10);
        }

        /* JADX INFO: renamed from: a */
        public boolean m51718a() {
            if (this.f49582d == null) {
                return false;
            }
            C13591u0.this.m51682a0("Cancelling scheduled re-open: " + this.f49581c);
            this.f49581c.m51730b();
            this.f49581c = null;
            this.f49582d.cancel(false);
            this.f49582d = null;
            return true;
        }

        /* JADX INFO: renamed from: b */
        public final void m51719b(CameraDevice cameraDevice, int i10) {
            C12778g.m48590j(C13591u0.this.f49528e == i.OPENING || C13591u0.this.f49528e == i.OPENED || C13591u0.this.f49528e == i.CONFIGURED || C13591u0.this.f49528e == i.REOPENING || C13591u0.this.f49528e == i.REOPENING_QUIRK, "Attempt to handle open error from non open state: " + C13591u0.this.f49528e);
            if (i10 == 1 || i10 == 2 || i10 == 4) {
                C5555r1.m25289a("Camera2CameraImpl", String.format("Attempt to reopen camera[%s] after error[%s]", cameraDevice.getId(), C13591u0.m51648g0(i10)));
                m51720c(i10);
                return;
            }
            C5555r1.m25291c("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ": " + C13591u0.m51648g0(i10) + " closing camera.");
            C13591u0.this.m51662E0(i.CLOSING, AbstractC5573w.a.m25402a(i10 == 3 ? 5 : 6));
            C13591u0.this.m51677V(false);
        }

        /* JADX INFO: renamed from: c */
        public final void m51720c(int i10) {
            int i11 = 1;
            C12778g.m48590j(C13591u0.this.f49535l != 0, "Can only reopen camera device after error if the camera device is actually in an error state.");
            if (i10 == 1) {
                i11 = 2;
            } else if (i10 != 2) {
                i11 = 3;
            }
            C13591u0.this.m51662E0(i.REOPENING, AbstractC5573w.a.m25402a(i11));
            C13591u0.this.m51677V(false);
        }

        /* JADX INFO: renamed from: d */
        public void m51721d() {
            this.f49583e.m51728e();
        }

        /* JADX INFO: renamed from: e */
        public void m51722e() {
            C12778g.m48589i(this.f49581c == null);
            C12778g.m48589i(this.f49582d == null);
            if (!this.f49583e.m51724a()) {
                C5555r1.m25291c("Camera2CameraImpl", "Camera reopening attempted for " + this.f49583e.m51727d() + "ms without success.");
                C13591u0.this.m51663F0(i.PENDING_OPEN, null, false);
                return;
            }
            this.f49581c = new b(this.f49579a);
            C13591u0.this.m51682a0("Attempting camera re-open in " + this.f49583e.m51726c() + "ms: " + this.f49581c + " activeResuming = " + C13591u0.this.f49518J);
            this.f49582d = this.f49580b.schedule(this.f49581c, (long) this.f49583e.m51726c(), TimeUnit.MILLISECONDS);
        }

        /* JADX INFO: renamed from: f */
        public boolean m51723f() {
            C13591u0 c13591u0 = C13591u0.this;
            if (!c13591u0.f49518J) {
                return false;
            }
            int i10 = c13591u0.f49535l;
            return i10 == 1 || i10 == 2;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            C13591u0.this.m51682a0("CameraDevice.onClosed()");
            C12778g.m48590j(C13591u0.this.f49534k == null, "Unexpected onClose callback on camera device: " + cameraDevice);
            int iOrdinal = C13591u0.this.f49528e.ordinal();
            if (iOrdinal == 1 || iOrdinal == 5) {
                C12778g.m48589i(C13591u0.this.m51692o0());
                C13591u0.this.m51680Y();
                return;
            }
            if (iOrdinal != 6 && iOrdinal != 7) {
                throw new IllegalStateException("Camera closed while in state: " + C13591u0.this.f49528e);
            }
            C13591u0 c13591u0 = C13591u0.this;
            if (c13591u0.f49535l == 0) {
                c13591u0.m51670M0(false);
                return;
            }
            c13591u0.m51682a0("Camera closed due to error: " + C13591u0.m51648g0(C13591u0.this.f49535l));
            m51722e();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            C13591u0.this.m51682a0("CameraDevice.onDisconnected()");
            onError(cameraDevice, 1);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            C13591u0 c13591u0 = C13591u0.this;
            c13591u0.f49534k = cameraDevice;
            c13591u0.f49535l = i10;
            c13591u0.f49523O.m51708b();
            int iOrdinal = C13591u0.this.f49528e.ordinal();
            if (iOrdinal != 1) {
                switch (iOrdinal) {
                    case 5:
                        break;
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        C5555r1.m25289a("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will attempt recovering from error.", cameraDevice.getId(), C13591u0.m51648g0(i10), C13591u0.this.f49528e.name()));
                        m51719b(cameraDevice, i10);
                        return;
                    default:
                        throw new IllegalStateException("onError() should not be possible from state: " + C13591u0.this.f49528e);
                }
            }
            C5555r1.m25291c("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will finish closing camera.", cameraDevice.getId(), C13591u0.m51648g0(i10), C13591u0.this.f49528e.name()));
            C13591u0.this.m51677V(false);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            C13591u0.this.m51682a0("CameraDevice.onOpened()");
            C13591u0 c13591u0 = C13591u0.this;
            c13591u0.f49534k = cameraDevice;
            c13591u0.f49535l = 0;
            m51721d();
            int iOrdinal = C13591u0.this.f49528e.ordinal();
            if (iOrdinal == 1 || iOrdinal == 5) {
                C12778g.m48589i(C13591u0.this.m51692o0());
                C13591u0.this.f49534k.close();
                C13591u0.this.f49534k = null;
            } else {
                if (iOrdinal != 6 && iOrdinal != 7 && iOrdinal != 8) {
                    throw new IllegalStateException("onOpened() should not be possible from state: " + C13591u0.this.f49528e);
                }
                C13591u0.this.m51661D0(i.OPENED);
                C8477g1 c8477g1 = C13591u0.this.f49545v;
                String id2 = cameraDevice.getId();
                C13591u0 c13591u1 = C13591u0.this;
                if (c8477g1.m34828j(id2, c13591u1.f49544u.mo20254d(c13591u1.f49534k.getId()))) {
                    C13591u0.this.m51699v0();
                }
            }
        }
    }

    /* JADX INFO: renamed from: z.u0$k */
    public static abstract class k {
        /* JADX INFO: renamed from: a */
        public static k m51731a(String str, Class<?> cls, C8523o3 c8523o3, InterfaceC8492i4<?> interfaceC8492i4, Size size, AbstractC8548t3 abstractC8548t3, List<InterfaceC8498j4.b> list) {
            return new C13459d(str, cls, c8523o3, interfaceC8492i4, size, abstractC8548t3, list);
        }

        /* JADX INFO: renamed from: b */
        public static k m51732b(AbstractC5576w2 abstractC5576w2, boolean z10) {
            return m51731a(C13591u0.m51650j0(abstractC5576w2), abstractC5576w2.getClass(), z10 ? abstractC5576w2.m25448z() : abstractC5576w2.m25446x(), abstractC5576w2.m25435l(), abstractC5576w2.m25431h(), abstractC5576w2.m25430g(), C13591u0.m51647f0(abstractC5576w2));
        }

        /* JADX INFO: renamed from: c */
        public abstract List<InterfaceC8498j4.b> mo51210c();

        /* JADX INFO: renamed from: d */
        public abstract C8523o3 mo51211d();

        /* JADX INFO: renamed from: e */
        public abstract AbstractC8548t3 mo51212e();

        /* JADX INFO: renamed from: f */
        public abstract Size mo51213f();

        /* JADX INFO: renamed from: g */
        public abstract InterfaceC8492i4<?> mo51214g();

        /* JADX INFO: renamed from: h */
        public abstract String mo51215h();

        /* JADX INFO: renamed from: i */
        public abstract Class<?> mo51216i();
    }

    @SuppressLint({"NullAnnotationGroup"})
    public C13591u0(Context context, C0034p0 c0034p0, String str, C13626z0 c13626z0, InterfaceC6073a interfaceC6073a, C8477g1 c8477g1, Executor executor, Handler handler, C13566q3 c13566q3, long j10, C5510g0 c5510g0) throws C5577x {
        C8552u2<InterfaceC8525p0.a> c8552u2 = new C8552u2<>();
        this.f49529f = c8552u2;
        this.f49535l = 0;
        this.f49537n = new AtomicInteger(0);
        this.f49540q = new LinkedHashMap();
        this.f49541r = 0;
        this.f49549z = false;
        this.f49509A = false;
        this.f49510B = true;
        this.f49514F = new HashSet();
        this.f49515G = C8500k0.m34945a();
        this.f49516H = new Object();
        this.f49518J = false;
        this.f49523O = new h(this, null);
        this.f49525b = c0034p0;
        this.f49544u = interfaceC6073a;
        this.f49545v = c8477g1;
        ScheduledExecutorService scheduledExecutorServiceM40919f = C10212c.m40919f(handler);
        this.f49527d = scheduledExecutorServiceM40919f;
        Executor executorM40920g = C10212c.m40920g(executor);
        this.f49526c = executorM40920g;
        this.f49532i = new j(executorM40920g, scheduledExecutorServiceM40919f, j10);
        this.f49524a = new C8486h4(str);
        c8552u2.m35166n(InterfaceC8525p0.a.CLOSED);
        C13628z2 c13628z2 = new C13628z2(c8477g1);
        this.f49530g = c13628z2;
        C13551o3 c13551o3 = new C13551o3(executorM40920g);
        this.f49512D = c13551o3;
        this.f49519K = c13566q3;
        this.f49546w = c5510g0;
        try {
            C0008c0 c0008c0M64c = c0034p0.m64c(str);
            this.f49520L = c0008c0M64c;
            C13618y c13618y = new C13618y(c0008c0M64c, scheduledExecutorServiceM40919f, executorM40920g, new g(), c13626z0.mo34763l());
            this.f49531h = c13618y;
            this.f49533j = c13626z0;
            c13626z0.m51825G(c13618y);
            c13626z0.m51828J(c13628z2.m51829a());
            this.f49521M = C1073e.m5994a(c0008c0M64c);
            this.f49536m = m51694q0();
            this.f49513E = new InterfaceC13497h5.b(executorM40920g, scheduledExecutorServiceM40919f, handler, c13551o3, c13626z0.mo34763l(), C1434e.m7712c());
            this.f49547x = C3493c.m18564a(c13626z0.mo34763l());
            this.f49548y = c13626z0.mo34763l().m34947a(LegacyCameraSurfaceCleanupQuirk.class);
            e eVar = new e(str);
            this.f49542s = eVar;
            f fVar = new f();
            this.f49543t = fVar;
            c8477g1.m34826g(this, executorM40920g, fVar, eVar);
            c0034p0.m68g(executorM40920g, eVar);
            this.f49522N = new C13489g5(context, str, c0034p0, new a(), InterfaceC6709a.f25873b);
        } catch (C0013f e10) {
            throw C13439a3.m51174a(e10);
        }
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ InterfaceFutureC10017x m51629A(C13519k3 c13519k3, AbstractC8551u1 abstractC8551u1, Void r10) {
        c13519k3.close();
        abstractC8551u1.mo35144d();
        return c13519k3.mo51488f(false);
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m51630B(C13591u0 c13591u0, boolean z10) {
        c13591u0.f49518J = z10;
        if (z10) {
            if (c13591u0.f49528e == i.PENDING_OPEN || c13591u0.f49528e == i.OPENING_WITH_ERROR) {
                c13591u0.m51669L0(false);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ void m51633E(C13591u0 c13591u0, String str, C8523o3 c8523o3, InterfaceC8492i4 interfaceC8492i4, AbstractC8548t3 abstractC8548t3, List list) {
        c13591u0.getClass();
        c13591u0.m51682a0("Use case " + str + " ACTIVE");
        c13591u0.f49524a.m34882q(str, c8523o3, interfaceC8492i4, abstractC8548t3, list);
        c13591u0.f49524a.m34886u(str, c8523o3, interfaceC8492i4, abstractC8548t3, list);
        c13591u0.m51671N0();
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ void m51634F(C13591u0 c13591u0, String str, C8523o3 c8523o3, InterfaceC8492i4 interfaceC8492i4, AbstractC8548t3 abstractC8548t3, List list) {
        c13591u0.getClass();
        c13591u0.m51682a0("Use case " + str + " RESET");
        c13591u0.f49524a.m34886u(str, c8523o3, interfaceC8492i4, abstractC8548t3, list);
        c13591u0.m51675T();
        c13591u0.m51659B0(false);
        c13591u0.m51671N0();
        if (c13591u0.f49528e == i.OPENED) {
            c13591u0.m51699v0();
        }
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ Object m51635G(final C13591u0 c13591u0, final C13018c.a aVar) {
        c13591u0.f49526c.execute(new Runnable() { // from class: z.m0
            @Override // java.lang.Runnable
            public final void run() {
                C10577n.m41849t(this.f49328a.m51702y0(), aVar);
            }
        });
        return "Release[request=" + c13591u0.f49537n.getAndIncrement() + "]";
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ void m51637I(C13591u0 c13591u0) {
        c13591u0.m51682a0("Camera is removed. Updating state and cleaning up.");
        i iVar = c13591u0.f49528e;
        i iVar2 = i.RELEASING;
        if (iVar == iVar2 || c13591u0.f49528e == i.RELEASED) {
            return;
        }
        AbstractC5573w.a aVarM25402a = AbstractC5573w.a.m25402a(8);
        c13591u0.f49530g.m51831c(InterfaceC8525p0.a.CLOSED, aVarM25402a);
        c13591u0.m51662E0(iVar2, aVarM25402a);
        c13591u0.f49532i.m51718a();
        c13591u0.f49523O.m51707a();
        if (c13591u0.f49534k != null) {
            c13591u0.m51677V(false);
        } else {
            c13591u0.m51685d0();
        }
    }

    /* JADX INFO: renamed from: K */
    public static /* synthetic */ void m51639K(C13591u0 c13591u0, List list) {
        c13591u0.getClass();
        try {
            c13591u0.m51667J0(list);
        } finally {
            c13591u0.f49531h.m51769D();
        }
    }

    /* JADX INFO: renamed from: L */
    public static /* synthetic */ Object m51640L(C13591u0 c13591u0, C13018c.a aVar) {
        C12778g.m48590j(c13591u0.f49539p == null, "Camera can only be released once, so release completer should be null on creation.");
        c13591u0.f49539p = aVar;
        return "Release[camera=" + c13591u0 + "]";
    }

    /* JADX INFO: renamed from: f0 */
    public static List<InterfaceC8498j4.b> m51647f0(AbstractC5576w2 abstractC5576w2) {
        if (abstractC5576w2.m25432i() == null) {
            return null;
        }
        return C1090g.m6102q0(abstractC5576w2);
    }

    /* JADX INFO: renamed from: g0 */
    public static String m51648g0(int i10) {
        if (i10 == 0) {
            return "ERROR_NONE";
        }
        if (i10 == 1) {
            return "ERROR_CAMERA_IN_USE";
        }
        if (i10 == 2) {
            return "ERROR_MAX_CAMERAS_IN_USE";
        }
        if (i10 == 3) {
            return "ERROR_CAMERA_DISABLED";
        }
        if (i10 != 4) {
            return i10 != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE";
        }
        return "ERROR_CAMERA_DEVICE";
    }

    /* JADX INFO: renamed from: h0 */
    public static String m51649h0(C13588t4 c13588t4) {
        return c13588t4.m51621f() + c13588t4.hashCode();
    }

    /* JADX INFO: renamed from: j0 */
    public static String m51650j0(AbstractC5576w2 abstractC5576w2) {
        return abstractC5576w2.m25440r() + abstractC5576w2.hashCode();
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ Object m51651t(C13591u0 c13591u0, C13018c.a aVar) {
        c13591u0.getClass();
        try {
            ArrayList arrayList = new ArrayList(c13591u0.f49524a.m34872g().m35073c().m35012c());
            arrayList.add(c13591u0.f49512D.m51555c());
            arrayList.add(c13591u0.new b(aVar));
            c13591u0.f49525b.m67f(c13591u0.f49533j.mo6202e(), c13591u0.f49526c, C13607w2.m51738a(arrayList));
            return "configAndCloseTask";
        } catch (C0013f | RuntimeException e10) {
            c13591u0.m51683b0("Unable to open camera for configAndClose: " + e10.getMessage(), e10);
            aVar.m49683f(e10);
            return "configAndCloseTask";
        }
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ Object m51652u(final C13591u0 c13591u0, final C13018c.a aVar) {
        c13591u0.getClass();
        try {
            c13591u0.f49526c.execute(new Runnable() { // from class: z.r0
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.m49680c(Boolean.valueOf(this.f49453a.m51689l0()));
                }
            });
            return "isMeteringRepeatingAttached";
        } catch (RejectedExecutionException unused) {
            aVar.m49683f(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
            return "isMeteringRepeatingAttached";
        }
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m51653v(C13591u0 c13591u0) {
        if (c13591u0.m51688k0()) {
            c13591u0.m51660C0(m51649h0(c13591u0.f49511C), c13591u0.f49511C.m51623h(), c13591u0.f49511C.m51624i(), null, Collections.singletonList(InterfaceC8498j4.b.METERING_REPEATING));
        }
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m51654w(C13591u0 c13591u0) {
        c13591u0.f49509A = false;
        c13591u0.f49549z = false;
        c13591u0.m51682a0("OpenCameraConfigAndClose is done, state: " + c13591u0.f49528e);
        int iOrdinal = c13591u0.f49528e.ordinal();
        if (iOrdinal == 1 || iOrdinal == 5) {
            C12778g.m48589i(c13591u0.m51692o0());
            c13591u0.m51685d0();
            return;
        }
        if (iOrdinal != 7) {
            c13591u0.m51682a0("OpenCameraConfigAndClose finished while in state: " + c13591u0.f49528e);
            return;
        }
        if (c13591u0.f49535l == 0) {
            c13591u0.m51670M0(false);
            return;
        }
        c13591u0.m51682a0("OpenCameraConfigAndClose in error: " + m51648g0(c13591u0.f49535l));
        c13591u0.f49532i.m51722e();
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m51655x(Surface surface, SurfaceTexture surfaceTexture) {
        surface.release();
        surfaceTexture.release();
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m51656y(C13591u0 c13591u0, String str) {
        c13591u0.getClass();
        c13591u0.m51682a0("Use case " + str + " INACTIVE");
        c13591u0.f49524a.m34885t(str);
        c13591u0.m51671N0();
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m51657z(C13591u0 c13591u0, String str, C8523o3 c8523o3, InterfaceC8492i4 interfaceC8492i4, AbstractC8548t3 abstractC8548t3, List list) {
        c13591u0.getClass();
        c13591u0.m51682a0("Use case " + str + " UPDATED");
        c13591u0.f49524a.m34886u(str, c8523o3, interfaceC8492i4, abstractC8548t3, list);
        c13591u0.m51671N0();
    }

    /* JADX INFO: renamed from: A0 */
    public final void m51658A0() {
        if (this.f49511C != null) {
            this.f49524a.m34884s(this.f49511C.m51621f() + this.f49511C.hashCode());
            this.f49524a.m34885t(this.f49511C.m51621f() + this.f49511C.hashCode());
            this.f49511C.m51618c();
            this.f49511C = null;
        }
    }

    /* JADX INFO: renamed from: B0 */
    public void m51659B0(boolean z10) {
        C12778g.m48589i(this.f49536m != null);
        m51682a0("Resetting Capture Session");
        InterfaceC13527l3 interfaceC13527l3 = this.f49536m;
        C8523o3 c8523o3Mo51490h = interfaceC13527l3.mo51490h();
        List<C8506l1> listMo51489g = interfaceC13527l3.mo51489g();
        InterfaceC13527l3 interfaceC13527l3M51694q0 = m51694q0();
        this.f49536m = interfaceC13527l3M51694q0;
        interfaceC13527l3M51694q0.mo51486d(c8523o3Mo51490h);
        this.f49536m.mo51484b(listMo51489g);
        if (this.f49528e.ordinal() != 9) {
            m51682a0("Skipping Capture Session state check due to current camera state: " + this.f49528e + " and previous session status: " + interfaceC13527l3.mo51485c());
        } else if (this.f49547x && interfaceC13527l3.mo51485c()) {
            m51682a0("Close camera before creating new session");
            m51661D0(i.REOPENING_QUIRK);
        }
        if (this.f49548y && interfaceC13527l3.mo51485c()) {
            m51682a0("ConfigAndClose is required when close the camera.");
            this.f49549z = true;
        }
        m51703z0(interfaceC13527l3, z10);
    }

    /* JADX INFO: renamed from: C0 */
    public final void m51660C0(final String str, final C8523o3 c8523o3, final InterfaceC8492i4<?> interfaceC8492i4, final AbstractC8548t3 abstractC8548t3, final List<InterfaceC8498j4.b> list) {
        this.f49526c.execute(new Runnable() { // from class: z.i0
            @Override // java.lang.Runnable
            public final void run() {
                C13591u0.m51634F(this.f49253a, str, c8523o3, interfaceC8492i4, abstractC8548t3, list);
            }
        });
    }

    /* JADX INFO: renamed from: D0 */
    public void m51661D0(i iVar) {
        m51662E0(iVar, null);
    }

    /* JADX INFO: renamed from: E0 */
    public void m51662E0(i iVar, AbstractC5573w.a aVar) {
        m51663F0(iVar, aVar, true);
    }

    /* JADX INFO: renamed from: F0 */
    public void m51663F0(i iVar, AbstractC5573w.a aVar, boolean z10) {
        InterfaceC8525p0.a aVar2;
        m51682a0("Transitioning camera internal state: " + this.f49528e + " --> " + iVar);
        m51666I0(iVar, aVar);
        this.f49528e = iVar;
        switch (iVar) {
            case RELEASED:
                aVar2 = InterfaceC8525p0.a.RELEASED;
                break;
            case RELEASING:
                aVar2 = InterfaceC8525p0.a.RELEASING;
                break;
            case INITIALIZED:
                aVar2 = InterfaceC8525p0.a.CLOSED;
                break;
            case PENDING_OPEN:
                aVar2 = InterfaceC8525p0.a.PENDING_OPEN;
                break;
            case OPENING_WITH_ERROR:
            case CLOSING:
            case REOPENING_QUIRK:
                aVar2 = InterfaceC8525p0.a.CLOSING;
                break;
            case REOPENING:
            case OPENING:
                aVar2 = InterfaceC8525p0.a.OPENING;
                break;
            case OPENED:
                aVar2 = InterfaceC8525p0.a.OPEN;
                break;
            case CONFIGURED:
                aVar2 = InterfaceC8525p0.a.CONFIGURED;
                break;
            default:
                throw new IllegalStateException("Unknown state: " + iVar);
        }
        this.f49545v.m34824e(this, aVar2, z10);
        this.f49529f.m35166n(aVar2);
        this.f49530g.m51831c(aVar2, aVar);
    }

    /* JADX INFO: renamed from: G0 */
    public void m51664G0(List<C8506l1> list) {
        ArrayList arrayList = new ArrayList();
        for (C8506l1 c8506l1 : list) {
            C8506l1.a aVarM34967k = C8506l1.a.m34967k(c8506l1);
            if (c8506l1.m34962k() == 5 && c8506l1.m34955d() != null) {
                aVarM34967k.m34981p(c8506l1.m34955d());
            }
            if (!c8506l1.m34960i().isEmpty() || !c8506l1.m34965n() || m51676U(aVarM34967k)) {
                arrayList.add(aVarM34967k.m34975h());
            }
        }
        m51682a0("Issue capture request");
        this.f49536m.mo51484b(arrayList);
    }

    /* JADX INFO: renamed from: H0 */
    public final Collection<k> m51665H0(Collection<AbstractC5576w2> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC5576w2> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(k.m51732b(it.next(), this.f49510B));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: I0 */
    public void m51666I0(i iVar, AbstractC5573w.a aVar) {
        if (C9090a.m37194h()) {
            C9090a.m37196j("CX:C2State[" + this + "]", iVar.ordinal());
            if (aVar != null) {
                this.f49541r++;
            }
            if (this.f49541r > 0) {
                C9090a.m37196j("CX:C2StateErrorCode[" + this + "]", aVar != null ? aVar.mo25056d() : 0);
            }
        }
    }

    /* JADX INFO: renamed from: J0 */
    public final void m51667J0(Collection<k> collection) {
        Size sizeMo51213f;
        boolean zIsEmpty = this.f49524a.m34873h().isEmpty();
        ArrayList arrayList = new ArrayList();
        Rational rational = null;
        for (k kVar : collection) {
            if (!this.f49524a.m34880o(kVar.mo51215h())) {
                this.f49524a.m34883r(kVar.mo51215h(), kVar.mo51211d(), kVar.mo51214g(), kVar.mo51212e(), kVar.mo51210c());
                arrayList.add(kVar.mo51215h());
                if (kVar.mo51216i() == C5488a2.class && (sizeMo51213f = kVar.mo51213f()) != null) {
                    rational = new Rational(sizeMo51213f.getWidth(), sizeMo51213f.getHeight());
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        m51682a0("Use cases [" + TextUtils.join(", ", arrayList) + "] now ATTACHED");
        if (zIsEmpty) {
            this.f49531h.m51799k0(true);
            this.f49531h.m51789Y();
        }
        m51675T();
        m51673P0();
        m51672O0();
        m51671N0();
        m51659B0(false);
        if (this.f49528e == i.OPENED) {
            m51699v0();
        } else {
            m51700w0();
        }
        if (rational != null) {
            this.f49531h.m51802n0(rational);
        }
    }

    /* JADX INFO: renamed from: K0 */
    public final void m51668K0(Collection<k> collection) {
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        for (k kVar : collection) {
            if (this.f49524a.m34880o(kVar.mo51215h())) {
                this.f49524a.m34881p(kVar.mo51215h());
                arrayList.add(kVar.mo51215h());
                if (kVar.mo51216i() == C5488a2.class) {
                    z10 = true;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        m51682a0("Use cases [" + TextUtils.join(", ", arrayList) + "] now DETACHED for camera");
        if (z10) {
            this.f49531h.m51802n0(null);
        }
        m51675T();
        if (this.f49524a.m34874i().isEmpty()) {
            this.f49531h.m51804p0(false);
            this.f49531h.m51801m0(false);
        } else {
            m51673P0();
            m51672O0();
        }
        if (this.f49524a.m34873h().isEmpty()) {
            this.f49531h.m51769D();
            m51659B0(false);
            this.f49531h.m51799k0(false);
            this.f49536m = m51694q0();
            m51678W();
            return;
        }
        m51671N0();
        m51659B0(false);
        if (this.f49528e == i.OPENED) {
            m51699v0();
        }
    }

    /* JADX INFO: renamed from: L0 */
    public void m51669L0(boolean z10) {
        m51682a0("Attempting to force open the camera.");
        if (this.f49545v.m34827i(this)) {
            m51698u0(z10);
        } else {
            m51682a0("No cameras available. Waiting for available camera before opening camera.");
            m51661D0(i.PENDING_OPEN);
        }
    }

    /* JADX INFO: renamed from: M0 */
    public void m51670M0(boolean z10) {
        m51682a0("Attempting to open the camera.");
        if (this.f49542s.m51706b() && this.f49545v.m34827i(this)) {
            m51698u0(z10);
        } else {
            m51682a0("No cameras available. Waiting for available camera before opening camera.");
            m51661D0(i.PENDING_OPEN);
        }
    }

    /* JADX INFO: renamed from: N0 */
    public void m51671N0() {
        C8523o3.h hVarM34870e = this.f49524a.m34870e();
        if (!hVarM34870e.m35077g()) {
            this.f49531h.m51798j0();
            this.f49536m.mo51486d(this.f49531h.m51780O());
            return;
        }
        this.f49531h.m51803o0(hVarM34870e.m35073c().m35025q());
        hVarM34870e.m35072b(this.f49531h.m51780O());
        this.f49536m.mo51486d(hVarM34870e.m35073c());
    }

    /* JADX INFO: renamed from: O0 */
    public final void m51672O0() {
        if (this.f49533j.m51824F()) {
            C8523o3.h hVarM34870e = this.f49524a.m34870e();
            if (hVarM34870e.m35077g()) {
                if (((Integer) hVarM34870e.m35073c().m35014e().getUpper()).intValue() > 30) {
                    this.f49531h.m51801m0(true);
                } else {
                    this.f49531h.m51801m0(false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: P0 */
    public final void m51673P0() {
        Iterator<InterfaceC8492i4<?>> it = this.f49524a.m34874i().iterator();
        boolean zM34919T = false;
        while (it.hasNext()) {
            zM34919T |= it.next().m34919T(false);
        }
        this.f49531h.m51804p0(zM34919T);
    }

    /* JADX INFO: renamed from: S */
    public final void m51674S() {
        C13588t4 c13588t4 = this.f49511C;
        if (c13588t4 != null) {
            String strM51649h0 = m51649h0(c13588t4);
            C8486h4 c8486h4 = this.f49524a;
            C8523o3 c8523o3M51623h = this.f49511C.m51623h();
            InterfaceC8492i4<?> interfaceC8492i4M51624i = this.f49511C.m51624i();
            InterfaceC8498j4.b bVar = InterfaceC8498j4.b.METERING_REPEATING;
            c8486h4.m34883r(strM51649h0, c8523o3M51623h, interfaceC8492i4M51624i, null, Collections.singletonList(bVar));
            this.f49524a.m34882q(strM51649h0, this.f49511C.m51623h(), this.f49511C.m51624i(), null, Collections.singletonList(bVar));
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX INFO: renamed from: T */
    public final void m51675T() {
        C8523o3 c8523o3M35073c = this.f49524a.m34872g().m35073c();
        int size = c8523o3M35073c.m35020l().m34960i().size();
        int size2 = c8523o3M35073c.m35024p().size();
        boolean z10 = false;
        if (m51689l0()) {
            boolean z11 = size != 1 || size2 == 1;
            if (z11 || m51691n0(this.f49511C)) {
                m51658A0();
                if (z11) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
        } else if (size != 0 || size2 <= 0) {
            z10 = true;
        } else {
            if (this.f49511C == null) {
                this.f49511C = new C13588t4(this.f49533j.m51821C(), this.f49519K, new C13588t4.c() { // from class: z.l0
                    @Override // p607z.C13588t4.c
                    /* JADX INFO: renamed from: a */
                    public final void mo51503a() {
                        C13591u0.m51653v(this.f49316a);
                    }
                });
            }
            if (!m51691n0(this.f49511C)) {
                m51674S();
                z10 = true;
            }
        }
        this.f49531h.m51800l0(z10);
        if (z10) {
            return;
        }
        C5555r1.m25291c("Camera2CameraImpl", "The repeating surface is missing, CameraControl and ImageCapture may encounter issues due to the absence of repeating surface. Please add a UseCase (Preview or ImageAnalysis) that can provide a repeating surface for CameraControl and ImageCapture to function properly.");
    }

    /* JADX INFO: renamed from: U */
    public final boolean m51676U(C8506l1.a aVar) {
        if (!aVar.m34978m().isEmpty()) {
            C5555r1.m25300l("Camera2CameraImpl", "The capture config builder already has surface inside.");
            return false;
        }
        Iterator<C8523o3> it = this.f49524a.m34871f().iterator();
        while (it.hasNext()) {
            C8506l1 c8506l1M35020l = it.next().m35020l();
            List<AbstractC8551u1> listM34960i = c8506l1M35020l.m34960i();
            if (!listM34960i.isEmpty()) {
                if (c8506l1M35020l.m34959h() != 0) {
                    aVar.m34986u(c8506l1M35020l.m34959h());
                }
                if (c8506l1M35020l.m34963l() != 0) {
                    aVar.m34989x(c8506l1M35020l.m34963l());
                }
                Iterator<AbstractC8551u1> it2 = listM34960i.iterator();
                while (it2.hasNext()) {
                    aVar.m34973f(it2.next());
                }
            }
        }
        if (!aVar.m34978m().isEmpty()) {
            return true;
        }
        C5555r1.m25300l("Camera2CameraImpl", "Unable to find a repeating surface to attach to CaptureConfig");
        return false;
    }

    /* JADX INFO: renamed from: V */
    public void m51677V(boolean z10) {
        C12778g.m48590j(this.f49528e == i.CLOSING || this.f49528e == i.RELEASING || (this.f49528e == i.REOPENING && this.f49535l != 0), "closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + this.f49528e + " (error: " + m51648g0(this.f49535l) + ")");
        m51659B0(z10);
        this.f49536m.mo51487e();
    }

    /* JADX INFO: renamed from: W */
    public final void m51678W() {
        m51682a0("Closing camera.");
        boolean z10 = true;
        switch (this.f49528e.ordinal()) {
            case 3:
            case 4:
                C12778g.m48589i(this.f49534k == null);
                m51661D0(i.INITIALIZED);
                break;
            case 5:
            default:
                m51682a0("close() ignored due to being in state: " + this.f49528e);
                break;
            case 6:
            case 7:
            case 8:
                if (!this.f49532i.m51718a() && !this.f49523O.m51709c()) {
                    z10 = false;
                }
                this.f49523O.m51707a();
                m51661D0(i.CLOSING);
                if (z10) {
                    C12778g.m48589i(m51692o0());
                    m51680Y();
                }
                break;
            case 9:
            case 10:
                m51661D0(i.CLOSING);
                m51677V(false);
                break;
        }
    }

    /* JADX INFO: renamed from: X */
    public final InterfaceFutureC10017x<Void> m51679X(CameraDevice cameraDevice) {
        final C13519k3 c13519k3 = new C13519k3(this.f49521M);
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(640, 480);
        final Surface surface = new Surface(surfaceTexture);
        final C8502k2 c8502k2 = new C8502k2(surface);
        c8502k2.m35151k().mo39979a(new Runnable() { // from class: z.p0
            @Override // java.lang.Runnable
            public final void run() {
                C13591u0.m51655x(surface, surfaceTexture);
            }
        }, C10212c.m40915b());
        C8523o3.b bVar = new C8523o3.b();
        bVar.m35037h(c8502k2);
        bVar.m35028B(1);
        m51682a0("Start configAndClose.");
        return C10567d.m41825c(C10577n.m41855z(c13519k3.mo51483a(bVar.m35045p(), cameraDevice, this.f49513E.m51429a()))).m41829g(new InterfaceC10564a() { // from class: z.q0
            @Override // p404r0.InterfaceC10564a
            public final InterfaceFutureC10017x apply(Object obj) {
                return C13591u0.m51629A(c13519k3, c8502k2, (Void) obj);
            }
        }, this.f49526c);
    }

    /* JADX INFO: renamed from: Y */
    public final void m51680Y() {
        C12778g.m48589i(this.f49528e == i.RELEASING || this.f49528e == i.CLOSING);
        C12778g.m48589i(this.f49540q.isEmpty());
        if (!this.f49549z) {
            m51685d0();
            return;
        }
        if (this.f49509A) {
            m51682a0("Ignored since configAndClose is processing");
            return;
        }
        if (!this.f49542s.m51706b()) {
            this.f49549z = false;
            m51685d0();
            m51682a0("Ignore configAndClose and finish the close flow directly since camera is unavailable.");
        } else {
            m51682a0("Open camera to configAndClose");
            InterfaceFutureC10017x<Void> interfaceFutureC10017xM51697t0 = m51697t0();
            this.f49509A = true;
            interfaceFutureC10017xM51697t0.mo39979a(new Runnable() { // from class: z.s0
                @Override // java.lang.Runnable
                public final void run() {
                    C13591u0.m51654w(this.f49474a);
                }
            }, this.f49526c);
        }
    }

    /* JADX INFO: renamed from: Z */
    public final CameraDevice.StateCallback m51681Z() {
        ArrayList arrayList = new ArrayList(this.f49524a.m34872g().m35073c().m35012c());
        arrayList.add(this.f49512D.m51555c());
        arrayList.add(this.f49532i);
        return C13607w2.m51738a(arrayList);
    }

    @Override // p297n0.InterfaceC8525p0
    /* JADX INFO: renamed from: a */
    public InterfaceFutureC10017x<Void> mo6144a() {
        return C13018c.m49677a(new C13018c.c() { // from class: z.f0
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C13591u0.m51635G(this.f49101a, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: a0 */
    public void m51682a0(String str) {
        m51683b0(str, null);
    }

    @Override // p297n0.InterfaceC8525p0
    /* JADX INFO: renamed from: b */
    public InterfaceC8443a3<InterfaceC8525p0.a> mo6145b() {
        return this.f49529f;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m51683b0(String str, Throwable th2) {
        C5555r1.m25290b("Camera2CameraImpl", String.format("{%s} %s", toString(), str), th2);
    }

    /* JADX INFO: renamed from: c0 */
    public C8523o3 m51684c0(AbstractC8551u1 abstractC8551u1) {
        for (C8523o3 c8523o3 : this.f49524a.m34873h()) {
            if (c8523o3.m35024p().contains(abstractC8551u1)) {
                return c8523o3;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d0 */
    public void m51685d0() {
        C12778g.m48589i(this.f49528e == i.RELEASING || this.f49528e == i.CLOSING);
        C12778g.m48589i(this.f49540q.isEmpty());
        this.f49534k = null;
        if (this.f49528e == i.CLOSING) {
            m51661D0(i.INITIALIZED);
            return;
        }
        this.f49525b.m69h(this.f49542s);
        m51661D0(i.RELEASED);
        C13018c.a<Void> aVar = this.f49539p;
        if (aVar != null) {
            aVar.m49680c(null);
            this.f49539p = null;
        }
    }

    @Override // p297n0.InterfaceC8525p0
    /* JADX INFO: renamed from: e */
    public InterfaceC8505l0 mo6146e() {
        return this.f49531h;
    }

    /* JADX INFO: renamed from: e0 */
    public final int m51686e0() {
        synchronized (this.f49516H) {
            try {
                return this.f49544u.mo20255e() == 2 ? 1 : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p297n0.InterfaceC8525p0
    /* JADX INFO: renamed from: f */
    public InterfaceC8482h0 mo34796f() {
        return this.f49515G;
    }

    @Override // p144g0.AbstractC5576w2.c
    /* JADX INFO: renamed from: g */
    public void mo6147g(AbstractC5576w2 abstractC5576w2) {
        C12778g.m48587g(abstractC5576w2);
        final String strM51650j0 = m51650j0(abstractC5576w2);
        final C8523o3 c8523o3M25448z = this.f49510B ? abstractC5576w2.m25448z() : abstractC5576w2.m25446x();
        final InterfaceC8492i4<?> interfaceC8492i4M25435l = abstractC5576w2.m25435l();
        final AbstractC8548t3 abstractC8548t3M25430g = abstractC5576w2.m25430g();
        final List<InterfaceC8498j4.b> listM51647f0 = m51647f0(abstractC5576w2);
        this.f49526c.execute(new Runnable() { // from class: z.c0
            @Override // java.lang.Runnable
            public final void run() {
                C13591u0.m51657z(this.f49038a, strM51650j0, c8523o3M25448z, interfaceC8492i4M25435l, abstractC8548t3M25430g, listM51647f0);
            }
        });
    }

    @Override // p297n0.InterfaceC8525p0
    /* JADX INFO: renamed from: h */
    public void mo34797h(final boolean z10) {
        this.f49526c.execute(new Runnable() { // from class: z.j0
            @Override // java.lang.Runnable
            public final void run() {
                C13591u0.m51630B(this.f49266a, z10);
            }
        });
    }

    @Override // p297n0.InterfaceC8525p0
    /* JADX INFO: renamed from: i */
    public void mo6148i(Collection<AbstractC5576w2> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        this.f49531h.m51789Y();
        m51695r0(new ArrayList(arrayList));
        final ArrayList arrayList2 = new ArrayList(m51665H0(arrayList));
        try {
            this.f49526c.execute(new Runnable() { // from class: z.t0
                @Override // java.lang.Runnable
                public final void run() {
                    C13591u0.m51639K(this.f49488a, arrayList2);
                }
            });
        } catch (RejectedExecutionException e10) {
            m51683b0("Unable to attach use cases.", e10);
            this.f49531h.m51769D();
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final InterfaceFutureC10017x<Void> m51687i0() {
        if (this.f49538o == null) {
            if (this.f49528e != i.RELEASED) {
                this.f49538o = C13018c.m49677a(new C13018c.c() { // from class: z.n0
                    @Override // p579y1.C13018c.c
                    /* JADX INFO: renamed from: a */
                    public final Object mo18588a(C13018c.a aVar) {
                        return C13591u0.m51640L(this.f49365a, aVar);
                    }
                });
            } else {
                this.f49538o = C10577n.m41845p(null);
            }
        }
        return this.f49538o;
    }

    @Override // p297n0.InterfaceC8525p0
    /* JADX INFO: renamed from: j */
    public void mo6149j(Collection<AbstractC5576w2> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        final ArrayList arrayList2 = new ArrayList(m51665H0(arrayList));
        m51696s0(new ArrayList(arrayList));
        this.f49526c.execute(new Runnable() { // from class: z.h0
            @Override // java.lang.Runnable
            public final void run() {
                this.f49210a.m51668K0(arrayList2);
            }
        });
    }

    @Override // p297n0.InterfaceC8525p0
    /* JADX INFO: renamed from: k */
    public InterfaceC8520o0 mo6150k() {
        return this.f49533j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k0 */
    public boolean m51688k0() {
        try {
            return ((Boolean) C13018c.m49677a(new C13018c.c() { // from class: z.o0
                @Override // p579y1.C13018c.c
                /* JADX INFO: renamed from: a */
                public final Object mo18588a(C13018c.a aVar) {
                    return C13591u0.m51652u(this.f49390a, aVar);
                }
            }).get()).booleanValue();
        } catch (InterruptedException | ExecutionException e10) {
            throw new RuntimeException("Unable to check if MeteringRepeating is attached.", e10);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final boolean m51689l0() {
        C13588t4 c13588t4 = this.f49511C;
        if (c13588t4 == null) {
            return false;
        }
        return this.f49524a.m34880o(m51649h0(c13588t4));
    }

    @Override // p144g0.AbstractC5576w2.c
    /* JADX INFO: renamed from: m */
    public void mo6151m(AbstractC5576w2 abstractC5576w2) {
        C12778g.m48587g(abstractC5576w2);
        final String strM51650j0 = m51650j0(abstractC5576w2);
        this.f49526c.execute(new Runnable() { // from class: z.d0
            @Override // java.lang.Runnable
            public final void run() {
                C13591u0.m51656y(this.f49064a, strM51650j0);
            }
        });
    }

    /* JADX INFO: renamed from: m0 */
    public final boolean m51690m0() {
        C5510g0 c5510g0 = this.f49546w;
        return (c5510g0 == null || c5510g0.m25182r0()) ? false : true;
    }

    @Override // p144g0.AbstractC5576w2.c
    /* JADX INFO: renamed from: n */
    public void mo6152n(AbstractC5576w2 abstractC5576w2) {
        C12778g.m48587g(abstractC5576w2);
        m51660C0(m51650j0(abstractC5576w2), this.f49510B ? abstractC5576w2.m25448z() : abstractC5576w2.m25446x(), abstractC5576w2.m25435l(), abstractC5576w2.m25430g(), m51647f0(abstractC5576w2));
    }

    /* JADX INFO: renamed from: n0 */
    public final boolean m51691n0(C13588t4 c13588t4) {
        C12778g.m48587g(c13588t4);
        return !m51693p0(c13588t4) || m51690m0();
    }

    @Override // p297n0.InterfaceC8525p0
    /* JADX INFO: renamed from: o */
    public void mo34799o(InterfaceC8482h0 interfaceC8482h0) {
        if (interfaceC8482h0 == null) {
            interfaceC8482h0 = C8500k0.m34945a();
        }
        InterfaceC8533q3 interfaceC8533q3M34853w = interfaceC8482h0.m34853w(null);
        this.f49515G = interfaceC8482h0;
        synchronized (this.f49516H) {
            this.f49517I = interfaceC8533q3M34853w;
        }
    }

    /* JADX INFO: renamed from: o0 */
    public boolean m51692o0() {
        return this.f49540q.isEmpty();
    }

    @Override // p297n0.InterfaceC8525p0
    /* JADX INFO: renamed from: p */
    public void mo35081p() {
        this.f49526c.execute(new Runnable() { // from class: z.k0
            @Override // java.lang.Runnable
            public final void run() {
                C13591u0.m51637I(this.f49277a);
            }
        });
    }

    /* JADX INFO: renamed from: p0 */
    public final boolean m51693p0(C13588t4 c13588t4) {
        ArrayList arrayList = new ArrayList();
        int iM51686e0 = m51686e0();
        for (C8486h4.b bVar : this.f49524a.m34875j()) {
            if (bVar.m34889c() == null || bVar.m34889c().get(0) != InterfaceC8498j4.b.METERING_REPEATING) {
                if (bVar.m34891e() == null || bVar.m34889c() == null) {
                    C5555r1.m25300l("Camera2CameraImpl", "Invalid stream spec or capture types in " + bVar);
                    return false;
                }
                C8523o3 c8523o3M34890d = bVar.m34890d();
                InterfaceC8492i4<?> interfaceC8492i4M34892f = bVar.m34892f();
                for (AbstractC8551u1 abstractC8551u1 : c8523o3M34890d.m35024p()) {
                    arrayList.add(AbstractC8475g.m34808a(this.f49522N.m51322a0(iM51686e0, interfaceC8492i4M34892f.mo25495p(), abstractC8551u1.m35148h(), interfaceC8492i4M34892f.m34920W()), interfaceC8492i4M34892f.mo25495p(), abstractC8551u1.m35148h(), bVar.m34891e().mo35105b(), bVar.m34889c(), bVar.m34891e().mo35107d(), bVar.m34891e().mo35110g(), bVar.m34891e().mo35106c(), interfaceC8492i4M34892f.m34916H()));
                }
            }
        }
        C12778g.m48587g(c13588t4);
        HashMap map = new HashMap();
        map.put(c13588t4.m51624i(), Collections.singletonList(c13588t4.m51620e()));
        try {
            this.f49522N.m51309K(iM51686e0, arrayList, map, false, false, false, false);
            m51682a0("Surface combination with metering repeating supported!");
            return true;
        } catch (IllegalArgumentException e10) {
            m51683b0("Surface combination with metering repeating  not supported!", e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final InterfaceC13527l3 m51694q0() {
        synchronized (this.f49516H) {
            try {
                C5510g0 c5510g0 = this.f49546w;
                InterfaceC4766i interfaceC4766iM22611a = c5510g0 == null ? null : C4767j.m22611a(c5510g0);
                if (this.f49517I == null) {
                    return new C13519k3(this.f49521M, this.f49533j.mo34763l(), interfaceC4766iM22611a);
                }
                return new C13630z4(this.f49517I, this.f49533j, this.f49521M, this.f49526c, this.f49527d, interfaceC4766iM22611a);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p297n0.InterfaceC8525p0
    /* JADX INFO: renamed from: r */
    public void mo34800r(boolean z10) {
        this.f49510B = z10;
    }

    /* JADX INFO: renamed from: r0 */
    public final void m51695r0(List<AbstractC5576w2> list) {
        for (AbstractC5576w2 abstractC5576w2 : list) {
            String strM51650j0 = m51650j0(abstractC5576w2);
            if (!this.f49514F.contains(strM51650j0)) {
                this.f49514F.add(strM51650j0);
                abstractC5576w2.mo6117R();
                abstractC5576w2.mo6115P();
            }
        }
    }

    @Override // p144g0.AbstractC5576w2.c
    /* JADX INFO: renamed from: s */
    public void mo6154s(AbstractC5576w2 abstractC5576w2) {
        C12778g.m48587g(abstractC5576w2);
        final String strM51650j0 = m51650j0(abstractC5576w2);
        final C8523o3 c8523o3M25448z = this.f49510B ? abstractC5576w2.m25448z() : abstractC5576w2.m25446x();
        final InterfaceC8492i4<?> interfaceC8492i4M25435l = abstractC5576w2.m25435l();
        final AbstractC8548t3 abstractC8548t3M25430g = abstractC5576w2.m25430g();
        final List<InterfaceC8498j4.b> listM51647f0 = m51647f0(abstractC5576w2);
        this.f49526c.execute(new Runnable() { // from class: z.e0
            @Override // java.lang.Runnable
            public final void run() {
                C13591u0.m51633E(this.f49078a, strM51650j0, c8523o3M25448z, interfaceC8492i4M25435l, abstractC8548t3M25430g, listM51647f0);
            }
        });
    }

    /* JADX INFO: renamed from: s0 */
    public final void m51696s0(List<AbstractC5576w2> list) {
        for (AbstractC5576w2 abstractC5576w2 : list) {
            String strM51650j0 = m51650j0(abstractC5576w2);
            if (this.f49514F.contains(strM51650j0)) {
                abstractC5576w2.mo6118S();
                this.f49514F.remove(strM51650j0);
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: t0 */
    public final InterfaceFutureC10017x<Void> m51697t0() {
        return C13018c.m49677a(new C13018c.c() { // from class: z.b0
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C13591u0.m51651t(this.f49023a, aVar);
            }
        });
    }

    public String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.f49533j.mo6202e());
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: u0 */
    public final void m51698u0(boolean z10) {
        if (!z10) {
            this.f49532i.m51721d();
        }
        this.f49532i.m51718a();
        this.f49523O.m51707a();
        m51682a0("Opening camera.");
        m51661D0(i.OPENING);
        try {
            this.f49525b.m67f(this.f49533j.mo6202e(), this.f49526c, m51681Z());
        } catch (C0013f e10) {
            m51682a0("Unable to open camera due to " + e10.getMessage());
            if (e10.m34d() != 10001) {
                this.f49523O.m51710d();
            } else {
                m51662E0(i.INITIALIZED, AbstractC5573w.a.m25403b(7, e10));
            }
        } catch (SecurityException e11) {
            m51682a0("Unable to open camera due to " + e11.getMessage());
            m51661D0(i.REOPENING);
            this.f49532i.m51722e();
        } catch (RuntimeException e12) {
            m51683b0("Unexpected error occurred when opening camera.", e12);
            m51662E0(i.OPENING_WITH_ERROR, AbstractC5573w.a.m25402a(6));
        }
    }

    /* JADX INFO: renamed from: v0 */
    public void m51699v0() {
        C12778g.m48589i(this.f49528e == i.OPENED);
        C8523o3.h hVarM34872g = this.f49524a.m34872g();
        if (!hVarM34872g.m35077g()) {
            m51682a0("Unable to create capture session due to conflicting configurations");
            return;
        }
        if (!this.f49545v.m34828j(this.f49534k.getId(), this.f49544u.mo20254d(this.f49534k.getId()))) {
            m51682a0("Unable to create capture session in camera operating mode = " + this.f49544u.mo20255e());
            return;
        }
        HashMap map = new HashMap();
        C13457c5.m51202m(this.f49524a.m34873h(), this.f49524a.m34874i(), map);
        this.f49536m.mo51491i(map);
        InterfaceC13527l3 interfaceC13527l3 = this.f49536m;
        C10577n.m41839j(interfaceC13527l3.mo51483a(hVarM34872g.m35073c(), (CameraDevice) C12778g.m48587g(this.f49534k), this.f49513E.m51429a()), new d(interfaceC13527l3), this.f49526c);
    }

    /* JADX INFO: renamed from: w0 */
    public final void m51700w0() {
        int iOrdinal = this.f49528e.ordinal();
        if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
            m51669L0(false);
            return;
        }
        if (iOrdinal != 5) {
            m51682a0("open() ignored due to being in state: " + this.f49528e);
            return;
        }
        m51661D0(i.REOPENING);
        if (m51692o0() || this.f49509A || this.f49535l != 0) {
            return;
        }
        C12778g.m48590j(this.f49534k != null, "Camera Device should be open if session close is not complete");
        m51661D0(i.OPENED);
        m51699v0();
    }

    /* JADX INFO: renamed from: x0 */
    public void m51701x0(final C8523o3 c8523o3) {
        ScheduledExecutorService scheduledExecutorServiceM40918e = C10212c.m40918e();
        final C8523o3.d dVarM35013d = c8523o3.m35013d();
        if (dVarM35013d != null) {
            m51683b0("Posting surface closed", new Throwable());
            scheduledExecutorServiceM40918e.execute(new Runnable() { // from class: z.g0
                @Override // java.lang.Runnable
                public final void run() {
                    dVarM35013d.mo6096a(c8523o3, C8523o3.g.SESSION_ERROR_SURFACE_NEEDS_RESET);
                }
            });
        }
    }

    /* JADX INFO: renamed from: y0 */
    public final InterfaceFutureC10017x<Void> m51702y0() {
        InterfaceFutureC10017x<Void> interfaceFutureC10017xM51687i0 = m51687i0();
        boolean z10 = true;
        switch (this.f49528e.ordinal()) {
            case 1:
            case 5:
            case 6:
            case 7:
            case 8:
                if (!this.f49532i.m51718a() && !this.f49523O.m51709c()) {
                    z10 = false;
                }
                this.f49523O.m51707a();
                m51661D0(i.RELEASING);
                if (z10) {
                    C12778g.m48589i(m51692o0());
                    m51680Y();
                }
                break;
            case 2:
            case 3:
            case 4:
                C12778g.m48589i(this.f49534k == null);
                m51661D0(i.RELEASING);
                C12778g.m48589i(m51692o0());
                m51680Y();
                break;
            case 9:
            case 10:
                m51661D0(i.RELEASING);
                m51677V(false);
                break;
            default:
                m51682a0("release() ignored due to being in state: " + this.f49528e);
                break;
        }
        return interfaceFutureC10017xM51687i0;
    }

    /* JADX INFO: renamed from: z0 */
    public InterfaceFutureC10017x<Void> m51703z0(InterfaceC13527l3 interfaceC13527l3, boolean z10) {
        interfaceC13527l3.close();
        InterfaceFutureC10017x<Void> interfaceFutureC10017xMo51488f = interfaceC13527l3.mo51488f(z10);
        m51682a0("Releasing session in state " + this.f49528e.name());
        this.f49540q.put(interfaceC13527l3, interfaceFutureC10017xMo51488f);
        C10577n.m41839j(interfaceFutureC10017xMo51488f, new c(interfaceC13527l3), C10212c.m40915b());
        return interfaceFutureC10017xMo51488f;
    }

    /* JADX INFO: renamed from: z.u0$h */
    public class h {

        /* JADX INFO: renamed from: a */
        public a f49562a;

        /* JADX INFO: renamed from: z.u0$h$a */
        public class a {

            /* JADX INFO: renamed from: a */
            public final ScheduledFuture<?> f49564a;

            /* JADX INFO: renamed from: b */
            public final AtomicBoolean f49565b = new AtomicBoolean(false);

            public a() {
                this.f49564a = C13591u0.this.f49527d.schedule(new Runnable() { // from class: z.x0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f49627a.m51714d();
                    }
                }, 2000L, TimeUnit.MILLISECONDS);
            }

            /* JADX INFO: renamed from: c */
            public void m51713c() {
                this.f49565b.set(true);
                this.f49564a.cancel(true);
            }

            /* JADX INFO: renamed from: d */
            public final void m51714d() {
                if (this.f49565b.getAndSet(true)) {
                    return;
                }
                C13591u0.this.f49526c.execute(new Runnable() { // from class: z.w0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f49617a.m51715e();
                    }
                });
            }

            /* JADX INFO: renamed from: e */
            public final void m51715e() {
                if (C13591u0.this.f49528e == i.OPENING) {
                    C13591u0.this.m51682a0("Camera onError timeout, reopen it.");
                    C13591u0.this.m51661D0(i.REOPENING);
                    C13591u0.this.f49532i.m51722e();
                } else {
                    C13591u0.this.m51682a0("Camera skip reopen at state: " + C13591u0.this.f49528e);
                }
            }

            /* JADX INFO: renamed from: f */
            public boolean m51716f() {
                return this.f49565b.get();
            }
        }

        public h() {
            this.f49562a = null;
        }

        /* JADX INFO: renamed from: a */
        public void m51707a() {
            a aVar = this.f49562a;
            if (aVar != null) {
                aVar.m51713c();
            }
            this.f49562a = null;
        }

        /* JADX INFO: renamed from: b */
        public void m51708b() {
            C13591u0.this.m51682a0("Camera receive onErrorCallback");
            m51707a();
        }

        /* JADX INFO: renamed from: c */
        public boolean m51709c() {
            a aVar = this.f49562a;
            return (aVar == null || aVar.m51716f()) ? false : true;
        }

        /* JADX INFO: renamed from: d */
        public void m51710d() {
            if (C13591u0.this.f49528e != i.OPENING) {
                C13591u0.this.m51682a0("Don't need the onError timeout handler.");
                return;
            }
            C13591u0.this.m51682a0("Camera waiting for onError.");
            m51707a();
            this.f49562a = new a();
        }

        public /* synthetic */ h(C13591u0 c13591u0, a aVar) {
            this();
        }
    }
}
