package p105ei;

import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.annotation.NonNull;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0710p;
import androidx.p637lifecycle.InterfaceC0716s;
import bh.C1326z;
import bi.C1336h;
import com.roblox.client.AbstractActivityC2931a;
import com.roblox.client.RobloxApplication;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.engine.jni.util.AssertDialogUtil;
import com.roblox.platform.util.DeviceUtils;
import dj.C3856b;
import java.lang.ref.WeakReference;
import p106ej.C4330a;
import p198ih.InterfaceC6515a;
import p204j.ActivityC6690b;
import p340ok.C9721q;
import p422rj.C10760t;
import uk.ViewOnTouchListenerC11751f;

/* JADX INFO: renamed from: ei.t0 */
/* JADX INFO: loaded from: classes2.dex */
public class SurfaceHolderCallbackC4317t0 implements InterfaceC0710p, SurfaceHolderCallbackC4277a.f, ViewOnTouchListenerC11751f.f, SurfaceHolder.Callback {

    /* JADX INFO: renamed from: c */
    public InterfaceC6515a f17759c;

    /* JADX INFO: renamed from: e */
    public final WeakReference<AbstractActivityC2931a> f17761e;

    /* JADX INFO: renamed from: f */
    public final ViewOnTouchListenerC11751f f17762f;

    /* JADX INFO: renamed from: g */
    public final SurfaceView f17763g;

    /* JADX INFO: renamed from: h */
    public DisplayManager f17764h;

    /* JADX INFO: renamed from: i */
    public DisplayManager.DisplayListener f17765i;

    /* JADX INFO: renamed from: a */
    public EnumC4319u0 f17757a = EnumC4319u0.APP;

    /* JADX INFO: renamed from: b */
    public final String f17758b = "MainScreenController";

    /* JADX INFO: renamed from: d */
    public Boolean f17760d = Boolean.FALSE;

    /* JADX INFO: renamed from: ei.t0$a */
    public class a implements DisplayManager.DisplayListener {
        public a() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i10) {
            if (i10 != 0 || SurfaceHolderCallbackC4317t0.this.f17764h == null) {
                return;
            }
            SurfaceHolderCallbackC4317t0 surfaceHolderCallbackC4317t0 = SurfaceHolderCallbackC4317t0.this;
            surfaceHolderCallbackC4317t0.m21219n(surfaceHolderCallbackC4317t0.f17764h.getDisplay(0));
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i10) {
        }
    }

    /* JADX INFO: renamed from: ei.t0$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17767a;

        static {
            int[] iArr = new int[AbstractC0702l.a.values().length];
            f17767a = iArr;
            try {
                iArr[AbstractC0702l.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17767a[AbstractC0702l.a.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17767a[AbstractC0702l.a.ON_PAUSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17767a[AbstractC0702l.a.ON_STOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17767a[AbstractC0702l.a.ON_DESTROY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public SurfaceHolderCallbackC4317t0(AbstractActivityC2931a abstractActivityC2931a, SurfaceView surfaceView) {
        this.f17761e = new WeakReference<>(abstractActivityC2931a);
        this.f17763g = surfaceView;
        ViewOnTouchListenerC11751f viewOnTouchListenerC11751f = new ViewOnTouchListenerC11751f(abstractActivityC2931a, surfaceView, this);
        this.f17762f = viewOnTouchListenerC11751f;
        surfaceView.setOnTouchListener(viewOnTouchListenerC11751f);
        surfaceView.getHolder().addCallback(this);
    }

    @Override // bh.InterfaceC1269g0
    /* JADX INFO: renamed from: H */
    public void mo6852H() {
    }

    @Override // bh.InterfaceC1269g0
    /* JADX INFO: renamed from: b */
    public boolean mo6853b() {
        return this.f17760d.booleanValue();
    }

    /* JADX INFO: renamed from: d */
    public final void m21213d() {
        DisplayManager.DisplayListener displayListener;
        DisplayManager displayManager = this.f17764h;
        if (displayManager != null && (displayListener = this.f17765i) != null) {
            displayManager.unregisterDisplayListener(displayListener);
        }
        this.f17765i = null;
        this.f17764h = null;
    }

    /* JADX INFO: renamed from: e */
    public final void m21214e() {
        C9721q.m38948h("MainScreenController", "Disposing RTC audio manager.");
        InterfaceC6515a interfaceC6515a = this.f17759c;
        if (interfaceC6515a != null) {
            interfaceC6515a.mo27861a();
            this.f17759c = null;
        }
    }

    @Override // bh.InterfaceC1269g0
    /* JADX INFO: renamed from: f */
    public void mo6854f(boolean z10) {
        this.f17762f.m45517H(z10);
    }

    @Override // androidx.p637lifecycle.InterfaceC0710p
    /* JADX INFO: renamed from: g */
    public void mo3605g(@NonNull InterfaceC0716s interfaceC0716s, @NonNull AbstractC0702l.a aVar) {
        C9721q.m38942b("MainScreenController", "onStateChanged: event: " + aVar);
        int i10 = b.f17767a[aVar.ordinal()];
        if (i10 == 1) {
            m21216i((ActivityC6690b) interfaceC0716s);
            m21215h();
            if (!C1336h.m7066a().mo7224W3() || C3856b.m19642m()) {
                return;
            }
            this.f17761e.get().getWindow().setFlags(8192, 8192);
            return;
        }
        if (i10 == 2) {
            this.f17762f.m45517H(false);
            C1326z.m6945h().m6955k().m7504c("POST_NOTIFICATIONS", C10760t.m42340g());
            C1326z.m6945h().m6955k().m7504c("MEDIA_PICKER", C4330a.m21244e());
            if (C1336h.m7066a().mo7341m4() && AssertDialogUtil.m16313b()) {
                AssertDialogUtil.m16314c(this.f17761e.get());
                return;
            }
            return;
        }
        if (i10 == 3) {
            this.f17762f.m45518I();
            return;
        }
        if (i10 != 4) {
            if (i10 != 5) {
                return;
            }
            m21214e();
            m21213d();
            return;
        }
        C1326z.m6945h().m6955k().m7497N("POST_NOTIFICATIONS");
        C1326z.m6945h().m6955k().m7497N("MEDIA_PICKER");
        if (C1336h.m7066a().mo7341m4() && AssertDialogUtil.m16313b()) {
            AssertDialogUtil.m16314c(null);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m21215h() {
        AbstractActivityC2931a abstractActivityC2931a = this.f17761e.get();
        if (abstractActivityC2931a == null) {
            return;
        }
        DisplayManager displayManager = (DisplayManager) abstractActivityC2931a.getApplicationContext().getSystemService("display");
        this.f17764h = displayManager;
        if (displayManager == null) {
            return;
        }
        a aVar = new a();
        this.f17765i = aVar;
        this.f17764h.registerDisplayListener(aVar, null);
        Display display = this.f17764h.getDisplay(0);
        if (display == null) {
            return;
        }
        m21219n(display);
        NativeGLInterface.nativePassSupportedRefreshRates(DeviceUtils.getSupportedRefreshRates(display));
    }

    /* JADX INFO: renamed from: i */
    public final void m21216i(ActivityC6690b activityC6690b) {
        C9721q.m38948h("MainScreenController", "Initializing RTC audio manager.");
        InterfaceC6515a interfaceC6515aM6948c = C1326z.m6945h().m6948c(activityC6690b.getApplicationContext());
        this.f17759c = interfaceC6515aM6948c;
        if (interfaceC6515aM6948c != null) {
            interfaceC6515aM6948c.mo27862b(activityC6690b);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m21217j(int i10) {
        if (this.f17757a == EnumC4319u0.EXPERIENCE) {
            C9721q.m38948h("MainScreenController", "Handling onTrimMemory level: " + i10);
            if (i10 == 15) {
                C9721q.m38951k("MainScreenController", "TRIM_MEMORY_RUNNING_CRITICAL: notify the engine...");
                NativeGLInterface.nativeAppBridgeV2OnLowMemory();
            }
        }
        RobloxApplication.m15179g("MainScreenController", this.f17757a, i10);
        NativeGLInterface.nativeAppBridgeV2OnLowMemoryForRenderView(this.f17757a.ordinal(), i10);
    }

    /* JADX INFO: renamed from: k */
    public void m21218k(EnumC4319u0 enumC4319u0) {
        C9721q.m38948h("MainScreenController", "Roblox has entered " + enumC4319u0.name() + " mode.");
        this.f17757a = enumC4319u0;
    }

    @Override // bh.InterfaceC1269g0
    /* JADX INFO: renamed from: l */
    public void mo6855l() {
        this.f17762f.m45518I();
    }

    /* JADX INFO: renamed from: n */
    public final void m21219n(Display display) {
        if (this.f17761e.get() == null) {
            return;
        }
        NativeGLInterface.nativePassCurrentDisplayRefreshRate(DeviceUtils.getCurrentRefreshRate(display));
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(@NonNull SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        C9721q.m38948h("MainScreenController", "surfaceChanged");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(@NonNull SurfaceHolder surfaceHolder) {
        C9721q.m38948h("MainScreenController", "surfaceCreated");
        this.f17760d = Boolean.TRUE;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(@NonNull SurfaceHolder surfaceHolder) {
        C9721q.m38948h("MainScreenController", "surfaceDestroyed");
        this.f17760d = Boolean.FALSE;
    }
}
