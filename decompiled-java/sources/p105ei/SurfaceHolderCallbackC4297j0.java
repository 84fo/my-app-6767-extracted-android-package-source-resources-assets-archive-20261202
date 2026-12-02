package p105ei;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import bh.C1250b1;
import bh.C1291n0;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.AbstractActivityC2931a;
import com.roblox.client.game.ExperienceSession;
import com.roblox.client.startup.C3054a;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.engine.jni.autovalue.StartGameParams;
import com.roblox.engine.jni.model.C3126a;
import com.roblox.engine.jni.model.PlatformParams;
import com.roblox.platform.util.DeviceUtils;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import p200ik.C6594s2;
import p295mj.InterfaceC8096k;
import p310nj.C8729a0;
import p310nj.C8752m;
import p311nk.C8770c;
import p340ok.C9721q;
import uk.C11748c;

/* JADX INFO: renamed from: ei.j0 */
/* JADX INFO: loaded from: classes2.dex */
public class SurfaceHolderCallbackC4297j0 implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: a */
    public C4303m0 f17684a;

    /* JADX INFO: renamed from: c */
    public FrameLayout f17686c;

    /* JADX INFO: renamed from: g */
    public SurfaceView f17690g;

    /* JADX INFO: renamed from: h */
    public FrameLayout f17691h;

    /* JADX INFO: renamed from: j */
    public InterfaceC8096k f17693j;

    /* JADX INFO: renamed from: k */
    public ExecutorService f17694k;

    /* JADX INFO: renamed from: l */
    public InterfaceC4323w0 f17695l;

    /* JADX INFO: renamed from: m */
    public ExperienceSession f17696m;

    /* JADX INFO: renamed from: b */
    public final String f17685b = "rbx.game";

    /* JADX INFO: renamed from: d */
    public long f17687d = 0;

    /* JADX INFO: renamed from: e */
    public String f17688e = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: f */
    public boolean f17689f = false;

    /* JADX INFO: renamed from: i */
    public int f17692i = -1;

    public SurfaceHolderCallbackC4297j0(ExperienceSession experienceSession, C4303m0 c4303m0) {
        this.f17696m = experienceSession;
        this.f17695l = experienceSession;
        this.f17684a = c4303m0;
    }

    /* JADX INFO: renamed from: A */
    public View m21118A(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewStub viewStub;
        C9721q.m38942b("rbx.game", "onCreateView: savedInstanceState = " + bundle + ", surfaceState = " + this.f17692i);
        if (!C3054a.m16094m() && bundle != null) {
            C9721q.m38951k("rbx.game", "onCreateView: No Settings with non-null savedInstanceState. No need to create view.");
            this.f17695l.mo15557q();
            return null;
        }
        this.f17693j = C1336h.m7066a().mo7139K1() ? C8729a0.m35777R(m21127l()) : C8752m.m35902F0(m21127l());
        this.f17691h = (FrameLayout) m21132q().findViewById(C1291n0.f5273e);
        if (C1250b1.m6797k0() && bundle != null && this.f17692i == 2) {
            C9721q.m38948h("rbx.game", "onCreateView: The game is being recreated. Keep the current surface state.");
        } else {
            this.f17692i = 0;
        }
        if (!C1336h.m7066a().mo7166O0() || (viewStub = (ViewStub) this.f17691h.findViewById(C1291n0.f5260V)) == null) {
            this.f17686c = (FrameLayout) this.f17691h.findViewById(C1291n0.f5259U);
        } else {
            this.f17686c = (FrameLayout) viewStub.inflate();
        }
        m21134s(null);
        C11748c.m45475p().m45484s(new Consumer() { // from class: ei.b0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f17634a.m21136u((String) obj);
            }
        });
        return null;
    }

    /* JADX INFO: renamed from: B */
    public final void m21119B(final Runnable runnable) {
        m21130o().execute(new Runnable() { // from class: ei.g0
            @Override // java.lang.Runnable
            public final void run() {
                runnable.run();
            }
        });
    }

    /* JADX INFO: renamed from: C */
    public final void m21120C(C4303m0 c4303m0) {
        C9721q.m38948h("rbx.game", "startGame");
        Surface surface = this.f17690g.getHolder().getSurface();
        C3126a c3126a = new C3126a(m21131p());
        c3126a.f12693d = C1250b1.m6811r0();
        this.f17695l.mo15531b(c4303m0.f17723c);
        StartGameParams.AbstractC3109a abstractC3109aMo16284u = StartGameParams.builder().mo16286w(surface).mo16282s(c3126a).mo16269f(null).mo16281r(c4303m0.f17723c).mo16287x(c4303m0.f17722b).mo16266c(c4303m0.f17724d).mo16280q(c4303m0.f17725e).mo16271h(c4303m0.f17726f).mo16274k(C8770c.m36077c().m36090n()).mo16288y(C8770c.m36077c().m36087k()).mo16268e(c4303m0.f17727g).mo16285v(c4303m0.f17728h).mo16267d(c4303m0.f17729i).mo16278o(c4303m0.f17721a).mo16283t(c4303m0.f17730j).mo16279p(c4303m0.f17731k).mo16276m(c4303m0.f17734n).mo16277n(c4303m0.f17735o).mo16275l(c4303m0.f17736p).mo16284u(c4303m0.f17737q);
        if (C1250b1.m6728E0()) {
            abstractC3109aMo16284u.mo16289z(m21132q());
        }
        abstractC3109aMo16284u.mo16273j(c4303m0.f17732l);
        abstractC3109aMo16284u.mo16270g(c4303m0.f17733m);
        if (C1336h.m7066a().mo7106F3()) {
            abstractC3109aMo16284u.mo16272i(c4303m0.f17738r);
        }
        m21132q().runOnUiThread(new Runnable() { // from class: ei.h0
            @Override // java.lang.Runnable
            public final void run() {
                this.f17678a.m21137v();
            }
        });
        NativeGLInterface.nativeAppBridgeV2StartGameWithParam(abstractC3109aMo16284u.m16293b());
        m21132q().runOnUiThread(new Runnable() { // from class: ei.i0
            @Override // java.lang.Runnable
            public final void run() {
                this.f17683a.m21138w();
            }
        });
        this.f17695l.mo15537e(c4303m0.f17723c);
    }

    /* JADX INFO: renamed from: D */
    public void m21121D() {
        m21119B(new Runnable() { // from class: ei.e0
            @Override // java.lang.Runnable
            public final void run() {
                this.f17643a.m21139x();
            }
        });
    }

    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public final void m21139x() {
        C9721q.m38948h("rbx.game", "stopDataModel: dataModel = GAME, surfaceState = " + this.f17692i + ", graphicsStarted = " + this.f17689f);
        this.f17690g.getHolder().removeCallback(this);
        this.f17692i = -1;
    }

    /* JADX INFO: renamed from: F */
    public final void m21123F() {
        C9721q.m38948h("rbx.game", "surfaceDestroyed: surfaceState = " + this.f17692i + ", graphicsStarted = " + this.f17689f);
        if (this.f17692i != 2) {
            return;
        }
        if (this.f17689f) {
            this.f17689f = false;
            NativeGLInterface.nativeAppBridgeV2PauseGame();
        }
        AbstractActivityC2931a abstractActivityC2931aM21132q = m21132q();
        if (abstractActivityC2931aM21132q == null || abstractActivityC2931aM21132q.isFinishing()) {
            return;
        }
        C9721q.m38948h("rbx.game", "surfaceDestroyed() activity finishing ignore task scheduler");
        this.f17696m.m15532b0();
    }

    /* JADX INFO: renamed from: G */
    public final void m21124G() {
        C9721q.m38948h("rbx.game", "updateSurface() surfaceState = " + this.f17692i);
        AbstractActivityC2931a abstractActivityC2931aM21132q = m21132q();
        if (abstractActivityC2931aM21132q == null || abstractActivityC2931aM21132q.isFinishing() || abstractActivityC2931aM21132q.isDestroyed()) {
            C9721q.m38948h("rbx.game", "updateSurface() activity finishing ignore update");
            return;
        }
        int i10 = this.f17692i;
        if (i10 == 0) {
            this.f17692i = 2;
            this.f17689f = true;
            m21120C(this.f17684a);
            return;
        }
        if (i10 == 2) {
            Surface surface = this.f17690g.getHolder().getSurface();
            PlatformParams platformParams = new PlatformParams();
            float fM21128m = m21128m();
            Point screenPhysicalSizeInMillimeters = DeviceUtils.getScreenPhysicalSizeInMillimeters(m21129n().m15518L());
            platformParams.dpiScale = fM21128m;
            platformParams.viewportWidthMm = screenPhysicalSizeInMillimeters.x;
            platformParams.viewportHeightMm = screenPhysicalSizeInMillimeters.y;
            if (this.f17689f) {
                C9721q.m38948h("rbx.game", "updateSurface: nativeUpdateGraphics");
                NativeGLInterface.nativeAppBridgeV2UpdateSurfaceGameWithPlatformParams(surface, platformParams, C1250b1.m6809q0() ? m21132q() : null);
            } else {
                C9721q.m38948h("rbx.game", "updateSurface: nativeStartUpGraphics");
                this.f17689f = true;
                NativeGLInterface.nativeAppBridgeV2ResumeGameWithPlatformParams(surface, platformParams, C1250b1.m6809q0() ? m21132q() : null);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m21125j(final boolean z10) {
        m21119B(new Runnable() { // from class: ei.c0
            @Override // java.lang.Runnable
            public final void run() {
                this.f17636a.m21135t(z10);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    public FrameLayout m21126k() {
        return this.f17691h;
    }

    /* JADX INFO: renamed from: l */
    public Context m21127l() {
        return m21129n().m15518L();
    }

    /* JADX INFO: renamed from: m */
    public float m21128m() {
        return DeviceUtils.getScreenDensity(m21129n().m15518L());
    }

    /* JADX INFO: renamed from: n */
    public ExperienceSession m21129n() {
        return this.f17696m;
    }

    /* JADX INFO: renamed from: o */
    public final ExecutorService m21130o() {
        if (this.f17694k == null) {
            this.f17694k = Executors.newSingleThreadExecutor();
        }
        return this.f17694k;
    }

    /* JADX INFO: renamed from: p */
    public final PlatformParams m21131p() {
        String strM45483r = C11748c.m45475p().m45483r();
        C9721q.m38942b("rbx.game", "getPlatformParams: assetFolderPath = " + strM45483r);
        PlatformParams platformParams = new PlatformParams();
        platformParams.assetFolderPath = strM45483r;
        platformParams.isTouchDevice = m21132q().getPackageManager().hasSystemFeature("android.hardware.touchscreen");
        platformParams.isMouseDevice = m21132q().getPackageManager().hasSystemFeature("android.hardware.type.pc");
        platformParams.isKeyboardDevice = m21132q().getPackageManager().hasSystemFeature("android.hardware.type.pc");
        platformParams.dpiScale = m21128m();
        Point screenPhysicalSizeInMillimeters = DeviceUtils.getScreenPhysicalSizeInMillimeters(m21129n().m15518L());
        platformParams.viewportWidthMm = screenPhysicalSizeInMillimeters.x;
        platformParams.viewportHeightMm = screenPhysicalSizeInMillimeters.y;
        return platformParams;
    }

    /* JADX INFO: renamed from: q */
    public AbstractActivityC2931a m21132q() {
        return (AbstractActivityC2931a) this.f17696m.m15517K();
    }

    /* JADX INFO: renamed from: r */
    public SurfaceView m21133r() {
        return this.f17690g;
    }

    /* JADX INFO: renamed from: s */
    public final void m21134s(View view) {
        C9721q.m38942b("rbx.game", "initSurfaceView: ...");
        SurfaceView surfaceView = (SurfaceView) m21132q().findViewById(C1291n0.f5286k0);
        this.f17690g = surfaceView;
        surfaceView.setFocusable(true);
        this.f17690g.setFocusableInTouchMode(true);
        this.f17690g.getHolder().addCallback(this);
        if (m21129n().m15521P()) {
            surfaceCreated(null);
            surfaceChanged(null, 0, 0, 0);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        C9721q.m38948h("rbx.game", "surfaceChanged: ...");
        m21119B(new Runnable() { // from class: ei.f0
            @Override // java.lang.Runnable
            public final void run() {
                this.f17675a.m21124G();
            }
        });
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        C9721q.m38948h("rbx.game", "surfaceCreated: ...");
        m21119B(new Runnable() { // from class: ei.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.f17630a.m21140y();
            }
        });
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        try {
            this.f17694k.submit(new Runnable() { // from class: ei.d0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17639a.m21141z();
                }
            }).get();
        } catch (Exception unused) {
            C9721q.m38948h("rbx.game", "game thread times out");
        }
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ void m21135t(boolean z10) {
        m21139x();
        if (C1336h.m7066a().mo7240Y5() && z10 && C6594s2.m27952b()) {
            NativeGLInterface.nativeAppBridgeV2LeaveGameAfterIdle();
        } else {
            NativeGLInterface.nativeAppBridgeV2LeaveGame();
        }
    }

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ void m21136u(String str) {
        this.f17690g.setVisibility(0);
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ void m21137v() {
        FrameLayout frameLayout = this.f17686c;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ void m21138w() {
        FrameLayout frameLayout;
        if (m21132q().isDestroyed() || (frameLayout = this.f17686c) == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ void m21140y() {
        this.f17696m.m15530a0();
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ void m21141z() {
        if (m21132q() == null) {
            return;
        }
        m21123F();
    }
}
