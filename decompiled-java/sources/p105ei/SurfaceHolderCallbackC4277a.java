package p105ei;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import bh.C1250b1;
import bh.C1285l0;
import bh.C1291n0;
import bh.C1299q;
import bh.C1324y0;
import bh.C1326z;
import bh.InterfaceC1269g0;
import bi.C1336h;
import com.roblox.client.AbstractActivityC2931a;
import com.roblox.client.AbstractActivityC2942b;
import com.roblox.client.RbxKeyboard;
import com.roblox.client.purchase.IAPPurchaseManager;
import com.roblox.engine.jni.OnAppBridgeNotificationListener;
import com.roblox.engine.jni.RunOnMainEngineJavaCallback;
import com.roblox.engine.jni.autovalue.NativePurchaseContext;
import com.roblox.platform.util.DeviceUtils;
import dj.C3862h;
import p121f4.ActivityC4929v;
import p200ik.C6560k0;
import p295mj.InterfaceC8086a;
import p309nh.C8720e;
import p340ok.C9721q;
import p392qm.C10284a;
import p479ui.C11702a;
import p506vk.AbstractC12119a;
import p506vk.C12120b;
import p598ym.C13298g;
import tl.C11399a;
import uk.ViewOnTouchListenerC11751f;

/* JADX INFO: renamed from: ei.a */
/* JADX INFO: loaded from: classes2.dex */
public class SurfaceHolderCallbackC4277a extends C1324y0 implements SurfaceHolder.Callback, ViewOnTouchListenerC11751f.f, View.OnClickListener, InterfaceC8086a {

    /* JADX INFO: renamed from: I0 */
    public g f17611I0;

    /* JADX INFO: renamed from: J0 */
    public SurfaceView f17612J0;

    /* JADX INFO: renamed from: K0 */
    public View f17613K0;

    /* JADX INFO: renamed from: L0 */
    public View f17614L0;

    /* JADX INFO: renamed from: M0 */
    public AbstractC12119a f17615M0;

    /* JADX INFO: renamed from: N0 */
    public ViewTreeObserver.OnGlobalLayoutListener f17616N0;

    /* JADX INFO: renamed from: P0 */
    public InterfaceC4325x0 f17618P0;

    /* JADX INFO: renamed from: Q0 */
    public boolean f17619Q0;

    /* JADX INFO: renamed from: R0 */
    public IAPPurchaseManager f17620R0;

    /* JADX INFO: renamed from: S0 */
    public f f17621S0;

    /* JADX INFO: renamed from: T0 */
    public d f17622T0;

    /* JADX INFO: renamed from: U0 */
    public C4327y0 f17623U0;

    /* JADX INFO: renamed from: H0 */
    public final String f17610H0 = "AppShellFragment";

    /* JADX INFO: renamed from: O0 */
    public Handler f17617O0 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: ei.a$a */
    public class a extends AbstractC12119a {
        public a(Context context, AbstractC12119a.a aVar) {
            super(context, aVar);
        }

        @Override // p506vk.AbstractC12119a
        /* JADX INFO: renamed from: b */
        public C12120b mo21052b() {
            ActivityC4929v activityC4929vM23516p = SurfaceHolderCallbackC4277a.this.m23516p();
            if (activityC4929vM23516p == null) {
                return null;
            }
            C11702a c11702aM15324G1 = ((AbstractActivityC2931a) activityC4929vM23516p).m15324G1();
            return C12120b.m46734c(SurfaceHolderCallbackC4277a.this.f17612J0.getRootView(), activityC4929vM23516p.getWindowManager(), SurfaceHolderCallbackC4277a.this.f17613K0, c11702aM15324G1.m45349d(), C1336h.m7066a().mo7433z5(), c11702aM15324G1.m45351f(), c11702aM15324G1.m45347b());
        }
    }

    /* JADX INFO: renamed from: ei.a$b */
    public class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!SurfaceHolderCallbackC4277a.this.m23517p0()) {
                C9721q.m38951k("AppShellFragment", "onGlobalLayout() fragment not attached");
                return;
            }
            SurfaceHolderCallbackC4277a.this.f17615M0.m46728d(false);
            if (SurfaceHolderCallbackC4277a.this.m23516p() != null) {
                View viewFindViewById = SurfaceHolderCallbackC4277a.this.m23516p().findViewById(C1291n0.f5273e);
                if (viewFindViewById == null) {
                    C9721q.m38945e("AppShellFragment", "Surface view not found! Cannot reset its layout.");
                    return;
                }
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                if (layoutParams.width == -1 && layoutParams.height == -1) {
                    return;
                }
                C9721q.m38948h("AppShellFragment", "Resetting surface container's layout.");
                layoutParams.width = -1;
                layoutParams.height = -1;
                viewFindViewById.setLayoutParams(layoutParams);
            }
        }
    }

    /* JADX INFO: renamed from: ei.a$c */
    public class c implements C4304n.a {
        @Override // p105ei.C4304n.a
        /* JADX INFO: renamed from: c */
        public void mo21053c(String str) {
            C9721q.m38942b("AppShellFragment", "onAppReady() " + str);
            if (SurfaceHolderCallbackC4277a.this.f17611I0 != null) {
                SurfaceHolderCallbackC4277a.this.f17611I0.mo15110c(str);
            }
        }

        public c() {
        }
    }

    /* JADX INFO: renamed from: ei.a$d */
    public class d extends AbstractC4298k {

        /* JADX INFO: renamed from: a */
        public OnAppBridgeNotificationListener f17627a;

        @Override // com.roblox.engine.jni.EngineJavaCallback2
        /* JADX INFO: renamed from: b */
        public void mo15563b(long j10) {
            if (SurfaceHolderCallbackC4277a.this.f17615M0 != null) {
                SurfaceHolderCallbackC4277a.this.f17615M0.m46728d(true);
            }
        }

        @Override // com.roblox.engine.jni.EngineJavaCallback2
        /* JADX INFO: renamed from: e */
        public void mo15564e(String str) {
            if (SurfaceHolderCallbackC4277a.this.f17621S0 != null) {
                SurfaceHolderCallbackC4277a.this.f17621S0.mo6854f(true);
            }
        }

        @Override // com.roblox.engine.jni.EngineJavaCallback2
        /* JADX INFO: renamed from: f */
        public void mo15565f(String str, String str2) {
            if (this.f17627a == null) {
                this.f17627a = C1326z.m6945h().m6946a(new c(), new e());
            }
            this.f17627a.mo16186a(str, str2);
        }

        @Override // com.roblox.engine.jni.EngineJavaCallback2
        /* JADX INFO: renamed from: i */
        public void mo16176i(String str, String str2) {
            C1299q.m6869f(SurfaceHolderCallbackC4277a.this.m23516p(), str2, str);
        }

        @Override // com.roblox.engine.jni.EngineJavaCallback2
        /* JADX INFO: renamed from: j */
        public void mo15566j(long j10, String str) {
            SurfaceHolderCallbackC4277a.this.f17620R0.m15737F(j10, str);
        }

        @Override // com.roblox.engine.jni.EngineJavaCallback2
        /* JADX INFO: renamed from: k */
        public void mo15567k(long j10, String str, String str2) {
            SurfaceHolderCallbackC4277a.this.f17620R0.m15738G(j10, str, str2);
        }

        @Override // com.roblox.engine.jni.EngineJavaCallback2
        /* JADX INFO: renamed from: l */
        public void mo15568l(long j10, String str, NativePurchaseContext nativePurchaseContext) {
            SurfaceHolderCallbackC4277a.this.f17620R0.m15739H(j10, str, nativePurchaseContext);
        }

        @Override // com.roblox.engine.jni.EngineJavaCallback2
        /* JADX INFO: renamed from: m */
        public void mo15569m(long j10, String str, String str2) {
            SurfaceHolderCallbackC4277a.this.f17620R0.m15740I(j10, str, str2);
        }

        @Override // com.roblox.engine.jni.EngineJavaCallback2
        /* JADX INFO: renamed from: n */
        public void mo15570n(long j10, String str, String str2) {
            SurfaceHolderCallbackC4277a.this.f17620R0.m15741J(j10, str, str2);
        }

        @Override // com.roblox.engine.jni.EngineJavaCallback2
        /* JADX INFO: renamed from: o */
        public void mo15571o(long j10, String str, String str2, String str3) {
            SurfaceHolderCallbackC4277a.this.f17620R0.m15742K(j10, str, str2, str3);
        }

        @Override // p105ei.AbstractC4298k
        /* JADX INFO: renamed from: s */
        public InterfaceC4325x0 mo15573s() {
            return SurfaceHolderCallbackC4277a.this.f17618P0;
        }

        /* JADX INFO: renamed from: w */
        public void m21054w() {
            if (this.f17627a == null) {
                this.f17627a = C1326z.m6945h().m6946a(new c(), new e());
            }
            ((C4304n) this.f17627a).m21191g();
        }

        public d() {
        }
    }

    /* JADX INFO: renamed from: ei.a$e */
    public class e implements C4304n.b {
        @Override // p105ei.C4304n.b
        /* JADX INFO: renamed from: a */
        public C1324y0 mo21055a() {
            return SurfaceHolderCallbackC4277a.this;
        }

        public e() {
        }
    }

    /* JADX INFO: renamed from: ei.a$f */
    public interface f extends InterfaceC1269g0 {
    }

    /* JADX INFO: renamed from: ei.a$g */
    public interface g {
        /* JADX INFO: renamed from: Z */
        void mo15106Z();

        /* JADX INFO: renamed from: c */
        void mo15110c(String str);
    }

    public SurfaceHolderCallbackC4277a() {
        d dVar = new d();
        C4288f.m21062j().m21066D(new RunOnMainEngineJavaCallback(this.f17617O0, dVar));
        this.f17620R0 = new IAPPurchaseManager(this, false);
        this.f17622T0 = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: B0 */
    public void mo21041B0(@NonNull Activity activity) {
        super.mo21041B0(activity);
        if (activity instanceof f) {
            this.f17621S0 = (f) activity;
        } else {
            C9721q.m38945e("AppShellFragment", "Error: AppShellFragment cannot find the listener!");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: C0 */
    public void mo6963C0(@NonNull Context context) {
        super.mo6963C0(context);
        if (context instanceof g) {
            this.f17611I0 = (g) context;
            return;
        }
        throw new RuntimeException(context.toString() + " must implement OnFragmentInteractionListener");
    }

    @Override // bh.C1324y0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: F0 */
    public void mo6933F0(Bundle bundle) {
        if (C6560k0.m27894B()) {
            C9721q.m38948h("AppShellFragment", "onCreate: App was previously destroyed due to process death");
            super.mo6933F0(bundle);
        } else {
            super.mo6933F0(bundle);
            C9721q.m38948h("AppShellFragment", "onCreate:");
            C4288f.m21062j().m21068F(mo17065v());
            C4288f.m21062j().m21076k(C1250b1.m6728E0() ? C4308p.m21194b(mo17065v(), m23516p()) : C4308p.m21193a(mo17065v()));
        }
    }

    /* JADX INFO: renamed from: H2 */
    public final AbstractC12119a.a m21042H2() {
        AbstractC12119a.a aVar = new AbstractC12119a.a();
        TypedValue typedValue = new TypedValue();
        m23471S().getValue(C1285l0.f5202c, typedValue, true);
        aVar.f44216a = (int) TypedValue.complexToFloat(typedValue.data);
        return aVar;
    }

    /* JADX INFO: renamed from: I2 */
    public Surface m21043I2() {
        if (this.f17619Q0) {
            return this.f17612J0.getHolder().getSurface();
        }
        return null;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: J0 */
    public View mo6840J0(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C9721q.m38948h("AppShellFragment", "onCreateView:");
        m21047M2(null);
        m21045K2(null);
        m21046L2();
        boolean zMo6853b = this.f17621S0.mo6853b();
        this.f17619Q0 = zMo6853b;
        if (zMo6853b) {
            m21050P2();
        }
        if (!C1336h.m7066a().mo7166O0() && !C1336h.m7066a().mo7121H4()) {
            View viewFindViewById = m23516p().findViewById(C1291n0.f5280h0);
            this.f17614L0 = viewFindViewById;
            viewFindViewById.findViewById(C1291n0.f5278g0).setOnClickListener(this);
            if (C4288f.m21062j().m21078m()) {
                this.f17612J0.setVisibility(0);
            } else {
                this.f17614L0.setVisibility(0);
            }
        } else if (C4288f.m21062j().m21078m()) {
            this.f17612J0.setVisibility(0);
        } else {
            m21044J2();
            this.f17614L0.setVisibility(0);
        }
        return null;
    }

    /* JADX INFO: renamed from: J2 */
    public final void m21044J2() {
        ViewStub viewStub;
        if (this.f17614L0 != null || (viewStub = (ViewStub) m23516p().findViewById(C1291n0.f5282i0)) == null) {
            return;
        }
        View viewInflate = viewStub.inflate();
        this.f17614L0 = viewInflate;
        viewInflate.findViewById(C1291n0.f5278g0).setOnClickListener(this);
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: K0 */
    public void mo7015K0() {
        if (C6560k0.m27894B()) {
            C9721q.m38948h("AppShellFragment", "onDestroy: App was previously destroyed due to process death");
            super.mo7015K0();
        } else {
            super.mo7015K0();
            C9721q.m38948h("AppShellFragment", "onDestroy()");
            this.f17612J0.getHolder().removeCallback(this);
        }
    }

    /* JADX INFO: renamed from: K2 */
    public final void m21045K2(View view) {
        ViewStub viewStub;
        if (C1336h.m7066a().mo7166O0() && (viewStub = (ViewStub) m23516p().findViewById(C1291n0.f5257S)) != null) {
            viewStub.inflate();
        }
        RbxKeyboard rbxKeyboard = (RbxKeyboard) m23516p().findViewById(C1291n0.f5245G);
        if (rbxKeyboard == null) {
            return;
        }
        rbxKeyboard.setLayoutParams((FrameLayout.LayoutParams) rbxKeyboard.getLayoutParams());
        rbxKeyboard.setBackgroundColor(0);
        C8720e.m35731d(rbxKeyboard, mo17065v(), "SourceSansPro-Regular.ttf");
        this.f17618P0 = new C4313r0(rbxKeyboard);
    }

    /* JADX INFO: renamed from: L2 */
    public final void m21046L2() {
        this.f17615M0 = new a(mo17065v(), m21042H2());
        this.f17616N0 = new b();
        this.f17612J0.getViewTreeObserver().addOnGlobalLayoutListener(this.f17616N0);
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: M0 */
    public void mo7016M0() {
        super.mo7016M0();
        C9721q.m38942b("AppShellFragment", "onDestroyView()");
        this.f17612J0.getViewTreeObserver().removeOnGlobalLayoutListener(this.f17616N0);
    }

    /* JADX INFO: renamed from: M2 */
    public final void m21047M2(View view) {
        C9721q.m38942b("AppShellFragment", "initSurfaceView()");
        SurfaceView surfaceView = (SurfaceView) m23516p().findViewById(C1291n0.f5286k0);
        this.f17612J0 = surfaceView;
        surfaceView.setFocusable(true);
        this.f17612J0.setFocusableInTouchMode(true);
        this.f17612J0.getHolder().addCallback(this);
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: N0 */
    public void mo6967N0() {
        super.mo6967N0();
        this.f17621S0 = null;
    }

    /* JADX INFO: renamed from: N2 */
    public final void m21048N2() {
        C9721q.m38942b("AppShellFragment", "loadSettings()");
        View view = this.f17614L0;
        if (view != null) {
            view.setVisibility(8);
        }
        C4288f.m21062j().m21076k(C1250b1.m6728E0() ? C4308p.m21194b(mo17065v(), m23516p()) : C4308p.m21193a(mo17065v()));
        this.f17612J0.setVisibility(0);
    }

    /* JADX INFO: renamed from: O2 */
    public final void m21049O2() {
        ActivityC4929v activityC4929vM23516p;
        Window window;
        if (Build.VERSION.SDK_INT < 28 || (activityC4929vM23516p = m23516p()) == null || (window = activityC4929vM23516p.getWindow()) == null) {
            return;
        }
        window.getAttributes().layoutInDisplayCutoutMode = 1;
        AbstractActivityC2931a abstractActivityC2931a = (AbstractActivityC2931a) activityC4929vM23516p;
        abstractActivityC2931a.m15324G1().m45352g(window.getDecorView());
        if (this.f17623U0 == null) {
            this.f17623U0 = new C4327y0(activityC4929vM23516p);
        }
        this.f17623U0.m21235i(abstractActivityC2931a, abstractActivityC2931a.m15324G1().m45346a());
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: P0 */
    public void mo7018P0(boolean z10) {
        super.mo7018P0(z10);
        C9721q.m38942b("AppShellFragment", "onHiddenChanged() hidden:" + z10);
        if (z10) {
            C4288f.m21062j().m21085t();
            return;
        }
        if (this.f17619Q0) {
            C4288f.m21062j().m21069G(this.f17612J0.getHolder().getSurface());
            return;
        }
        C9721q.m38942b("AppShellFragment", "onHiddenChanged() surface not yet created - show surface");
        this.f17612J0.setVisibility(0);
        View view = this.f17614L0;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: P2 */
    public final void m21050P2() {
        C4288f.d dVarM21075i;
        if (C1250b1.m6728E0() && (dVarM21075i = C4288f.m21062j().m21075i()) != null) {
            dVarM21075i.f17661a = m23516p();
        }
        C4288f.m21062j().m21069G(this.f17612J0.getHolder().getSurface());
        g gVar = this.f17611I0;
        if (gVar != null) {
            gVar.mo15106Z();
        }
    }

    @Override // bh.C1324y0, p295mj.InterfaceC8086a
    /* JADX INFO: renamed from: T */
    public void mo6934T(int i10) {
        AbstractActivityC2942b abstractActivityC2942b = (AbstractActivityC2942b) m23516p();
        if (abstractActivityC2942b != null) {
            abstractActivityC2942b.m15330T(i10);
        }
    }

    @Override // bh.C1324y0, p295mj.InterfaceC8086a
    /* JADX INFO: renamed from: V */
    public void mo6935V(String str) {
        AbstractActivityC2942b abstractActivityC2942b = (AbstractActivityC2942b) m23516p();
        if (abstractActivityC2942b != null) {
            abstractActivityC2942b.m15331V(str);
        }
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: V0 */
    public void mo6968V0() {
        super.mo6968V0();
        f fVar = this.f17621S0;
        if (fVar != null) {
            fVar.mo6855l();
        }
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: a1 */
    public void mo6969a1() {
        super.mo6969a1();
        View view = this.f17614L0;
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        m21048N2();
    }

    @Override // uk.ViewOnTouchListenerC11751f.f
    /* JADX INFO: renamed from: b */
    public boolean getIsSurfaceReady() {
        return this.f17619Q0;
    }

    @Override // bh.C1324y0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: c1 */
    public void mo6835c1() {
        super.mo6835c1();
        if (C3862h.m19727e().m19734f()) {
            this.f17622T0.m21054w();
        }
        f fVar = this.f17621S0;
        if (fVar != null) {
            fVar.mo6852H();
        }
        C13298g.m50776G().m50788H(mo17065v());
        C11399a.m44539b().m44541d(m23448H1());
        if (C1336h.m7066a().mo7239Y4()) {
            m21049O2();
        }
    }

    @Override // bh.C1324y0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: d1 */
    public void mo6836d1() {
        super.mo6836d1();
        C9721q.m38948h("AppShellFragment", "onStop()");
        C10284a.m41190a().m41192c();
        C13298g.m50776G().m50789I();
        C11399a.m44539b().m44542e();
    }

    @Override // p295mj.InterfaceC8086a
    /* JADX INFO: renamed from: e0 */
    public Activity mo15538e0() {
        return m23516p();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != C1291n0.f5278g0 || mo6938u2()) {
            return;
        }
        m21048N2();
    }

    @Override // p295mj.InterfaceC8086a
    /* JADX INFO: renamed from: q0 */
    public AbstractActivityC2942b mo15558q0() {
        return (AbstractActivityC2942b) m23516p();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        C9721q.m38948h("AppShellFragment", "surfaceChanged()");
        if (m23522r0()) {
            return;
        }
        float screenDensity = DeviceUtils.getScreenDensity(mo17065v());
        Point screenPhysicalSizeInMillimeters = DeviceUtils.getScreenPhysicalSizeInMillimeters(mo17065v());
        C4288f.m21062j().m21071I(surfaceHolder.getSurface(), screenDensity, screenPhysicalSizeInMillimeters.x, screenPhysicalSizeInMillimeters.y);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        C9721q.m38948h("AppShellFragment", "surfaceCreated()");
        this.f17619Q0 = true;
        if (m23522r0()) {
            return;
        }
        C9721q.m38948h("AppShellFragment", "Start the lua app");
        m21050P2();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        C9721q.m38948h("AppShellFragment", "surfaceDestroyed()");
        this.f17619Q0 = false;
        C4288f.m21062j().m21070H();
    }

    @Override // bh.C1324y0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: z0 */
    public void mo6943z0(Bundle bundle) {
        super.mo6943z0(bundle);
        this.f17613K0 = m23516p().findViewById(C1291n0.f5281i);
    }
}
