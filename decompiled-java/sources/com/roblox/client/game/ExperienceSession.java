package com.roblox.client.game;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.annotation.Keep;
import bh.C1250b1;
import bh.C1259d2;
import bh.C1291n0;
import bh.C1299q;
import bh.C1303r0;
import bh.C1326z;
import bh.InterfaceC1269g0;
import bi.C1336h;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.roblox.client.AbstractActivityC2931a;
import com.roblox.client.AbstractActivityC2942b;
import com.roblox.client.ActivityNativeMain;
import com.roblox.client.RbxKeyboard;
import com.roblox.client.RobloxApplication;
import com.roblox.client.ossearch.C2985b;
import com.roblox.client.purchase.IAPPurchaseManager;
import com.roblox.client.shortcuts.PinShortcutHandler;
import com.roblox.engine.jni.EngineExitJavaCallback2;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.engine.jni.NativeGLJavaInterface;
import com.roblox.engine.jni.NativeReportingInterface;
import com.roblox.engine.jni.RunOnMainEngineJavaCallback;
import com.roblox.engine.jni.autovalue.NativePurchaseContext;
import com.roblox.protocols.mediapicker.MediaPickerProtocolV2;
import com.roblox.universalapp.facialageestimation.FacialAgeEstimationProtocol;
import com.roblox.universalapp.logging.LoggingProtocol;
import dj.C3861g;
import p105ei.AbstractC4329z0;
import p105ei.C4303m0;
import p105ei.C4327y0;
import p105ei.EnumC4319u0;
import p105ei.InterfaceC4323w0;
import p105ei.SurfaceHolderCallbackC4297j0;
import p121f4.ActivityC4929v;
import p276lm.C7615g;
import p295mj.InterfaceC8086a;
import p309nh.C8720e;
import p340ok.C9721q;
import p425rm.C10772a;
import p425rm.C10773b;
import p479ui.C11702a;
import p506vk.C12120b;
import p508vm.C12132b;
import p594yi.C13274b;

/* JADX INFO: loaded from: classes2.dex */
public class ExperienceSession implements InterfaceC4323w0, InterfaceC8086a, C2971a.a, C7615g.a {

    /* JADX INFO: renamed from: x */
    public static boolean f11709x = false;

    /* JADX INFO: renamed from: a */
    public C4327y0 f11710a;

    /* JADX INFO: renamed from: d */
    public boolean f11713d;

    /* JADX INFO: renamed from: e */
    public CountDownTimer f11714e;

    /* JADX INFO: renamed from: f */
    public InterfaceC2968d f11715f;

    /* JADX INFO: renamed from: g */
    public final Bundle f11716g;

    /* JADX INFO: renamed from: j */
    public SurfaceHolderCallbackC4297j0 f11719j;

    /* JADX INFO: renamed from: l */
    public Handler f11721l;

    /* JADX INFO: renamed from: m */
    public IAPPurchaseManager f11722m;

    /* JADX INFO: renamed from: n */
    public C1326z f11723n;

    /* JADX INFO: renamed from: o */
    public int f11724o;

    /* JADX INFO: renamed from: p */
    public boolean f11725p;

    /* JADX INFO: renamed from: q */
    public long f11726q;

    /* JADX INFO: renamed from: r */
    public AbstractC4329z0 f11727r;

    /* JADX INFO: renamed from: s */
    public ViewGroup f11728s;

    /* JADX INFO: renamed from: t */
    public ViewTreeObserver.OnGlobalLayoutListener f11729t;

    /* JADX INFO: renamed from: u */
    public long f11730u;

    /* JADX INFO: renamed from: b */
    public final String f11711b = "ExperienceSession";

    /* JADX INFO: renamed from: c */
    public boolean f11712c = false;

    /* JADX INFO: renamed from: h */
    public final long f11717h = 30000;

    /* JADX INFO: renamed from: i */
    public final C2970f f11718i = new C2970f();

    /* JADX INFO: renamed from: k */
    public ViewTreeObserverOnGlobalLayoutListenerC2972b f11720k = null;

    /* JADX INFO: renamed from: v */
    public boolean f11731v = false;

    /* JADX INFO: renamed from: w */
    public boolean f11732w = false;

    /* JADX INFO: renamed from: com.roblox.client.game.ExperienceSession$a */
    public class RunnableC2965a implements Runnable {
        public RunnableC2965a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ExperienceSession.this.m15534c0();
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.game.ExperienceSession$b */
    public class C2966b extends EngineExitJavaCallback2 {
        public C2966b() {
        }

        @Override // com.roblox.engine.jni.EngineExitJavaCallback2
        /* JADX INFO: renamed from: a */
        public void mo15559a() {
            C9721q.m38948h("ExperienceSession", "... (onCreate) gameDidLeave callback invoked.");
            ExperienceSession.this.m15516J();
            ExperienceSession.this.m15528Z(true);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.game.ExperienceSession$c */
    public class CountDownTimerC2967c extends CountDownTimer {
        public CountDownTimerC2967c(long j10, long j11) {
            super(j10, j11);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            C9721q.m38948h("ExperienceSession", "CountDownTimer::onFinish -> onGameTimeoutInBackground()");
            ExperienceSession.this.m15511E();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.game.ExperienceSession$d */
    public interface InterfaceC2968d extends InterfaceC1269g0 {
        /* JADX INFO: renamed from: m */
        void mo15126m(Bundle bundle);

        /* JADX INFO: renamed from: o0 */
        ActivityC4929v mo15131o0();
    }

    /* JADX INFO: renamed from: com.roblox.client.game.ExperienceSession$e */
    public class C2969e extends AbstractC4329z0 {
        @Override // p105ei.AbstractC4329z0
        /* JADX INFO: renamed from: h */
        public void mo15560h(int i10) {
            C9721q.m38948h("rbx.game.orientation", "setting orientation: " + i10);
            ExperienceSession.this.m15517K().setRequestedOrientation(i10);
        }

        public C2969e() {
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.game.ExperienceSession$f */
    public class C2970f {
        public C2970f() {
        }

        /* JADX INFO: renamed from: a */
        public C12120b m15561a() {
            if (ExperienceSession.this.m15517K() == null) {
                return null;
            }
            C11702a c11702aM15324G1 = ((AbstractActivityC2931a) ExperienceSession.this.m15517K()).m15324G1();
            return C12120b.m46734c(ExperienceSession.this.f11728s.getRootView(), ExperienceSession.this.m15517K().getWindowManager(), null, c11702aM15324G1.m45349d(), C1336h.m7066a().mo7433z5(), c11702aM15324G1.m45351f(), c11702aM15324G1.m45347b());
        }
    }

    public ExperienceSession(Bundle bundle) {
        this.f11716g = bundle;
    }

    /* JADX INFO: renamed from: O */
    private void m15500O(View view) {
        ViewStub viewStub;
        if (C1336h.m7066a().mo7166O0() && (viewStub = (ViewStub) view.findViewById(C1291n0.f5257S)) != null) {
            viewStub.inflate();
        }
        RbxKeyboard rbxKeyboard = (RbxKeyboard) view.findViewById(C1291n0.f5245G);
        if (rbxKeyboard == null) {
            return;
        }
        rbxKeyboard.setBackgroundColor(0);
        C8720e.m35731d(rbxKeyboard, m15518L(), "SourceSansPro-Regular.ttf");
        this.f11720k = new ViewTreeObserverOnGlobalLayoutListenerC2972b(rbxKeyboard, this.f11719j, this.f11718i);
        RobloxApplication.m15178f().registerComponentCallbacks(this.f11720k);
    }

    /* JADX INFO: renamed from: o0 */
    private void m15501o0() {
        Window window;
        if (Build.VERSION.SDK_INT < 28 || this.f11715f == null || (window = m15517K().getWindow()) == null) {
            return;
        }
        window.getAttributes().layoutInDisplayCutoutMode = 1;
        mo15558q0().m15324G1().m45352g(window.getDecorView());
        if (this.f11710a == null) {
            this.f11710a = new C4327y0(m15518L());
        }
        this.f11710a.m21235i(mo15558q0(), mo15558q0().m15324G1().m45346a());
    }

    @Keep
    public static boolean shouldDisableExperienceIdleTimer() {
        if (C7615g.m31501x().m31503h() || MediaPickerProtocolV2.isCapturingMedia()) {
            return true;
        }
        return C1336h.m7066a().mo7113G3() && FacialAgeEstimationProtocol.INSTANCE.isInInquiryFlow();
    }

    @Override // p276lm.C7615g.a
    /* JADX INFO: renamed from: C */
    public void mo15153C(String str, boolean z10) {
    }

    /* JADX INFO: renamed from: D */
    public final void m15510D() {
        C9721q.m38948h("ExperienceSession", "GameSession cancelScheduledGameExit");
        CountDownTimer countDownTimer = this.f11714e;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f11714e = null;
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m15511E() {
        if (m15517K() != null) {
            C9721q.m38948h("ExperienceSession", "endGameInBackground: call finish() on this GL activity.");
            m15513G(true, true);
        }
        if (C1336h.m7066a().mo7094D5()) {
            C9721q.m38948h("ExperienceSession", "endGameInBackground: setAppSuspended(true)");
            NativeReportingInterface.setAppSuspended(true);
        }
        NativeGLInterface.setTaskSchedulerBackgroundMode(true, "ES.endGameInBackground");
        m15528Z(true);
    }

    /* JADX INFO: renamed from: F */
    public void m15512F(boolean z10) {
        m15513G(z10, false);
    }

    /* JADX INFO: renamed from: G */
    public final void m15513G(boolean z10, boolean z11) {
        C9721q.m38948h("ExperienceSession", "Ending game session with place ID " + this.f11730u);
        this.f11732w = false;
        m15510D();
        C7615g.m31501x().m31518w(this);
        if (!z10) {
            NativeReportingInterface.applicationForegrounded();
        }
        m15550k0(false);
        if (this.f11712c) {
            C9721q.m38951k("ExperienceSession", "Trying to end the session but it has already ended.");
            return;
        }
        this.f11712c = true;
        m15542g0();
        Bundle bundle = new Bundle();
        bundle.putInt("gameExitStatus", MlKitException.MODEL_HASH_MISMATCH);
        if (C1336h.m7066a().mo7344n0()) {
            bundle.putLong(PinShortcutHandler.EXTRA_PLACE_ID, this.f11716g.getLong("roblox_placeId"));
            bundle.putString("gameId", this.f11716g.getString("roblox_gameId"));
        }
        boolean zIsChangingConfigurations = m15517K().isChangingConfigurations();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("onDestroy: shutdown = ");
        sb2.append(!zIsChangingConfigurations);
        sb2.append(", hasGameStarted = ");
        sb2.append(this.f11713d);
        C9721q.m38948h("ExperienceSession", sb2.toString());
        if (!zIsChangingConfigurations && this.f11713d) {
            C9721q.m38948h("ExperienceSession", "onDestroy: Call stopDataModel (SYNC) if the GL fragment is still there...");
            if (z10) {
                this.f11719j.m21125j(z11);
            } else {
                this.f11719j.m21121D();
            }
        }
        m15517K().runOnUiThread(new Runnable() { // from class: ei.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f17753a.m15522Q();
            }
        });
        NativeGLJavaInterface.setExitImplementation(null);
        this.f11715f.mo15126m(bundle);
        RobloxApplication.m15178f().unregisterComponentCallbacks(this.f11720k);
    }

    /* JADX INFO: renamed from: H */
    public final void m15514H() {
        C9721q.m38948h("ExperienceSession", "Entering immersive mode");
        if (this.f11725p) {
            C1259d2.m6831b(m15517K().getWindow());
        } else {
            C9721q.m38948h("ExperienceSession", "System visibility " + this.f11724o);
            if (this.f11724o == 0) {
                this.f11724o = m15517K().getWindow().getDecorView().getSystemUiVisibility();
            }
            m15517K().getWindow().getDecorView().setSystemUiVisibility(5894);
        }
        ((ActivityNativeMain) m15517K()).m15195W1().m45367o(EnumC4319u0.EXPERIENCE);
    }

    /* JADX INFO: renamed from: I */
    public final void m15515I() {
        C9721q.m38948h("ExperienceSession", "Exiting immersive mode");
        Activity activityM15517K = m15517K();
        if (activityM15517K == null || activityM15517K.isFinishing()) {
            return;
        }
        ((AbstractActivityC2931a) activityM15517K).m15195W1().m45367o(EnumC4319u0.APP);
        if (this.f11725p) {
            C1259d2.m6832c(activityM15517K.getWindow());
        } else {
            activityM15517K.getWindow().getDecorView().setSystemUiVisibility(this.f11724o);
        }
        if (C1250b1.m6754R0(activityM15517K.getResources().getConfiguration())) {
            activityM15517K.getWindow().getDecorView().post(new Runnable() { // from class: ei.s
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17755a.m15523R();
                }
            });
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m15516J() {
        C9721q.m38948h("ExperienceSession", "finishGame:");
        if (((ActivityC4929v) m15517K()) != null) {
            m15540f0();
            m15512F(false);
        }
    }

    /* JADX INFO: renamed from: K */
    public Activity m15517K() {
        return this.f11715f.mo15131o0();
    }

    /* JADX INFO: renamed from: L */
    public Context m15518L() {
        return this.f11715f.mo15131o0();
    }

    /* JADX INFO: renamed from: M */
    public final void m15519M() {
        m15516J();
        m15528Z(false);
    }

    /* JADX INFO: renamed from: N */
    public final void m15520N() {
        final View viewFindViewById = m15517K().findViewById(C1291n0.f5262X);
        if (viewFindViewById == null || viewFindViewById.getVisibility() == 8) {
            return;
        }
        viewFindViewById.post(new Runnable() { // from class: ei.u
            @Override // java.lang.Runnable
            public final void run() {
                viewFindViewById.setVisibility(8);
            }
        });
    }

    /* JADX INFO: renamed from: P */
    public boolean m15521P() {
        InterfaceC2968d interfaceC2968d = this.f11715f;
        if (interfaceC2968d != null) {
            return interfaceC2968d.mo6853b();
        }
        return false;
    }

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ void m15522Q() {
        if (!C1336h.m7066a().mo7307h5()) {
            m15517K().getWindow().clearFlags(Barcode.FORMAT_ITF);
        }
        m15540f0();
        if (!this.f11725p) {
            m15517K().getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(null);
        }
        m15515I();
    }

    /* JADX INFO: renamed from: R */
    public final /* synthetic */ void m15523R() {
        Activity activityM15517K = m15517K();
        if (activityM15517K == null || activityM15517K.isFinishing()) {
            return;
        }
        C1259d2.m6831b(activityM15517K.getWindow());
    }

    /* JADX INFO: renamed from: S */
    public final /* synthetic */ void m15524S(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        m15519M();
    }

    @Override // p295mj.InterfaceC8086a
    /* JADX INFO: renamed from: T */
    public void mo6934T(int i10) {
        ((AbstractActivityC2942b) m15517K()).m15330T(i10);
    }

    @Override // p276lm.C7615g.a
    /* JADX INFO: renamed from: U */
    public void mo15157U(String str) {
    }

    @Override // p295mj.InterfaceC8086a
    /* JADX INFO: renamed from: V */
    public void mo6935V(String str) {
        ((AbstractActivityC2942b) m15517K()).m15331V(str);
    }

    /* JADX INFO: renamed from: W */
    public final /* synthetic */ void m15525W(DialogInterface dialogInterface) {
        dialogInterface.dismiss();
        m15519M();
    }

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ void m15526X(int i10) {
        C13274b.m50707f().m50725u(m15518L());
        new AlertDialog.Builder(m15518L()).setMessage(i10).setNegativeButton(m15517K().getString(C1303r0.f5409N), new DialogInterface.OnClickListener() { // from class: ei.x
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f17784a.m15524S(dialogInterface, i11);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ei.y
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f17785a.m15525W(dialogInterface);
            }
        }).create().show();
    }

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ void m15527Y(int i10) {
        if (this.f11712c || (i10 & 4) != 0) {
            return;
        }
        m15514H();
    }

    /* JADX INFO: renamed from: Z */
    public void m15528Z(boolean z10) {
        C9721q.m38948h("ExperienceSession", "onGameEnded: success = " + z10 + ", hasGameStarted = " + this.f11713d);
        this.f11713d = false;
    }

    @Override // com.roblox.client.game.C2971a.a
    /* JADX INFO: renamed from: a */
    public void mo15529a(long j10, String str, NativePurchaseContext nativePurchaseContext) {
        this.f11722m.m15739H(j10, str, nativePurchaseContext);
    }

    /* JADX INFO: renamed from: a0 */
    public void m15530a0() {
        C9721q.m38942b("ExperienceSession", "onSurfaceCreated: finished = " + this.f11712c);
        NativeGLInterface.setTaskSchedulerBackgroundMode(false, "ES.onSurfaceCreated");
    }

    @Override // p105ei.InterfaceC4323w0
    /* JADX INFO: renamed from: b */
    public void mo15531b(long j10) {
        C9721q.m38948h("ExperienceSession", "onGameStarting: placeId = " + j10);
        this.f11723n.m6960p().m19748b();
    }

    /* JADX INFO: renamed from: b0 */
    public void m15532b0() {
        C9721q.m38942b("ExperienceSession", "onSurfaceDestroyed: finished = " + this.f11712c);
    }

    @Override // com.roblox.client.game.C2971a.a
    /* JADX INFO: renamed from: c */
    public void mo15533c(int i10) {
        if (this.f11727r == null) {
            this.f11727r = new C2969e();
        }
        this.f11727r.m35719e(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: c0 */
    public void m15534c0() {
        if (shouldDisableExperienceIdleTimer()) {
            C9721q.m38948h("ExperienceSession", "Not pausing game session, user is in a call or capturing media or in a persona session");
            this.f11732w = true;
            return;
        }
        C9721q.m38948h("ExperienceSession", "Pause game session");
        this.f11723n.m6960p().m19750d();
        m15550k0(true);
        m15546i0();
        m15540f0();
    }

    @Override // com.roblox.client.game.C2971a.a
    /* JADX INFO: renamed from: d */
    public void mo15535d(long j10, String str, String str2) {
        this.f11722m.m15740I(j10, str, str2);
    }

    /* JADX INFO: renamed from: d0 */
    public void m15536d0(Runnable runnable) {
        this.f11721l.post(runnable);
    }

    @Override // p105ei.InterfaceC4323w0
    /* JADX INFO: renamed from: e */
    public void mo15537e(long j10) {
        C9721q.m38948h("ExperienceSession", "onGameStarted: placeId = " + j10);
        this.f11713d = true;
        this.f11723n.m6960p().m19747a();
        C2985b.m15659b(m15518L(), j10);
    }

    @Override // p295mj.InterfaceC8086a
    /* JADX INFO: renamed from: e0 */
    public Activity mo15538e0() {
        return m15517K();
    }

    @Override // com.roblox.client.game.C2971a.a
    /* JADX INFO: renamed from: f */
    public void mo15539f(boolean z10) {
        this.f11715f.mo6854f(z10);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m15540f0() {
        if (this.f11729t != null) {
            C9721q.m38942b("rbx.screen", "removing GlobalLayoutListener");
            this.f11728s.getViewTreeObserver().removeOnGlobalLayoutListener(this.f11729t);
            this.f11729t = null;
        }
    }

    @Override // com.roblox.client.game.C2971a.a
    /* JADX INFO: renamed from: g */
    public void mo15541g(String str, String str2, String str3) {
        C1299q.m6870g(this.f11715f.mo15131o0(), str, str2, str3);
    }

    /* JADX INFO: renamed from: g0 */
    public final void m15542g0() {
        if (this.f11726q > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f11726q;
            C9721q.m38948h("ExperienceSession", "Game duration: " + jElapsedRealtime + "ms.");
            C3861g.m19667b().m19711k(m15518L(), jElapsedRealtime);
        }
    }

    @Override // com.roblox.client.game.C2971a.a
    /* JADX INFO: renamed from: h */
    public void mo15543h(long j10, String str, String str2) {
        this.f11722m.m15738G(j10, str, str2);
    }

    /* JADX INFO: renamed from: h0 */
    public void m15544h0() {
        C9721q.m38948h("ExperienceSession", "Resume game session");
        this.f11732w = false;
        m15548j0(true);
        m15510D();
        this.f11723n.m6960p().m19751e();
    }

    @Override // com.roblox.client.game.C2971a.a
    /* JADX INFO: renamed from: i */
    public void mo15545i(long j10, String str, String str2) {
        this.f11722m.m15741J(j10, str, str2);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m15546i0() {
        long jM42367a = C1336h.m7066a().mo7200T0() ? new C10772a(C10773b.m42370i().m42372d("Backgrounding.General"), 30000L).m42367a() : 30000L;
        C9721q.m38948h("ExperienceSession", "CountDownTimer constructed with delay:" + jM42367a);
        this.f11714e = new CountDownTimerC2967c(jM42367a, 1000L).start();
    }

    @Override // com.roblox.client.game.C2971a.a
    /* JADX INFO: renamed from: j */
    public void mo15547j(long j10, String str, String str2, String str3) {
        this.f11722m.m15742K(j10, str, str2, str3);
    }

    /* JADX INFO: renamed from: j0 */
    public final synchronized void m15548j0(boolean z10) {
        try {
            if (this.f11731v) {
                return;
            }
            this.f11731v = true;
            NativeReportingInterface.gameForegrounded();
            if (z10) {
                NativeGLInterface.nativeOnExperienceSessionResume();
            } else {
                NativeGLInterface.nativeOnFragmentStart();
            }
            C12132b.m46742h().m46743e();
            if (this.f11729t == null && this.f11720k != null) {
                C9721q.m38942b("rbx.screen", "adding GlobalLayoutListener");
                this.f11729t = this.f11720k;
                this.f11728s.getViewTreeObserver().addOnGlobalLayoutListener(this.f11729t);
            }
            ViewTreeObserverOnGlobalLayoutListenerC2972b viewTreeObserverOnGlobalLayoutListenerC2972b = this.f11720k;
            if (viewTreeObserverOnGlobalLayoutListenerC2972b != null) {
                viewTreeObserverOnGlobalLayoutListenerC2972b.m15608y();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.roblox.client.game.C2971a.a
    /* JADX INFO: renamed from: k */
    public void mo15549k() {
        final ActivityC4929v activityC4929vMo15131o0 = this.f11715f.mo15131o0();
        if (activityC4929vMo15131o0 == null) {
            C9721q.m38951k("ExperienceSession", "exitApp: no activity to finish");
        } else {
            C9721q.m38948h("ExperienceSession", "exitApp: finishing task at the user's request");
            activityC4929vMo15131o0.runOnUiThread(new Runnable() { // from class: ei.v
                @Override // java.lang.Runnable
                public final void run() {
                    activityC4929vMo15131o0.finishAndRemoveTask();
                }
            });
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final synchronized void m15550k0(boolean z10) {
        try {
            if (this.f11731v) {
                this.f11731v = false;
                NativeReportingInterface.gameBackgrounded();
                if (z10) {
                    NativeGLInterface.nativeOnExperienceSessionPause();
                } else {
                    NativeGLInterface.nativeOnFragmentStop();
                }
                C12132b.m46742h().m46744f();
                ViewTreeObserverOnGlobalLayoutListenerC2972b viewTreeObserverOnGlobalLayoutListenerC2972b = this.f11720k;
                if (viewTreeObserverOnGlobalLayoutListenerC2972b != null) {
                    viewTreeObserverOnGlobalLayoutListenerC2972b.m15594G();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.roblox.client.game.C2971a.a
    /* JADX INFO: renamed from: l */
    public void mo15551l(long j10) {
        C9721q.m38948h("ExperienceSession", "onGameLoaded: placeId = " + j10);
        ViewTreeObserverOnGlobalLayoutListenerC2972b viewTreeObserverOnGlobalLayoutListenerC2972b = this.f11720k;
        if (viewTreeObserverOnGlobalLayoutListenerC2972b != null) {
            viewTreeObserverOnGlobalLayoutListenerC2972b.m15598K(j10);
        }
        this.f11726q = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: l0 */
    public void m15552l0(InterfaceC2968d interfaceC2968d) {
        this.f11715f = interfaceC2968d;
    }

    @Override // com.roblox.client.game.C2971a.a
    /* JADX INFO: renamed from: m */
    public void mo15553m(long j10, String str) {
        this.f11722m.m15737F(j10, str);
    }

    @Override // p276lm.C7615g.a
    /* JADX INFO: renamed from: m0 */
    public void mo15158m0(String str) {
    }

    @Override // com.roblox.client.game.C2971a.a
    /* JADX INFO: renamed from: n */
    public void mo15554n(final int i10) {
        m15536d0(new Runnable() { // from class: ei.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f17782a.m15526X(i10);
            }
        });
    }

    /* JADX INFO: renamed from: n0 */
    public final void m15555n0(long j10) {
        NativeGLJavaInterface.setImplementation(new RunOnMainEngineJavaCallback(this.f11721l, new C2971a(this, this.f11720k)));
        NativeGLJavaInterface.setExitImplementation(new C2966b());
    }

    @Override // p276lm.C7615g.a
    /* JADX INFO: renamed from: o */
    public void mo15159o(String str, String str2, String str3, String str4, String str5, String str6) {
    }

    @Override // p276lm.C7615g.a
    /* JADX INFO: renamed from: p */
    public void mo15160p(String str, String str2, String str3, String str4, String str5, String str6) {
    }

    /* JADX INFO: renamed from: p0 */
    public void m15556p0() {
        C9721q.m38948h("ExperienceSession", "Start game session");
        if (C1336h.m7066a().mo7376r4()) {
            LoggingProtocol.m16514g("native_experience_start");
        }
        m15510D();
        this.f11721l = new Handler(Looper.getMainLooper());
        this.f11722m = new IAPPurchaseManager(this, false);
        this.f11725p = C1336h.m7066a().mo7192R5();
        m15514H();
        if (!this.f11725p) {
            m15517K().getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: ei.t
                @Override // android.view.View.OnSystemUiVisibilityChangeListener
                public final void onSystemUiVisibilityChange(int i10) {
                    this.f17756a.m15527Y(i10);
                }
            });
        }
        m15520N();
        Bundle bundle = this.f11716g;
        this.f11728s = (ViewGroup) m15517K().findViewById(C1291n0.f5273e);
        m15501o0();
        if (!AbstractC4329z0.m21239j()) {
            this.f11715f.mo6852H();
        }
        this.f11723n = C1326z.m6945h();
        C4303m0 c4303m0 = new C4303m0(bundle);
        this.f11730u = bundle.getLong("roblox_placeId", 0L);
        C1250b1.m6764W0();
        if (!f11709x) {
            f11709x = true;
            NativeGLInterface.nativeGameGlobalInit();
        }
        C1250b1.m6762V0();
        SurfaceHolderCallbackC4297j0 surfaceHolderCallbackC4297j0 = new SurfaceHolderCallbackC4297j0(this, c4303m0);
        this.f11719j = surfaceHolderCallbackC4297j0;
        surfaceHolderCallbackC4297j0.m21118A(null, null, null);
        m15500O(this.f11728s);
        m15555n0(this.f11730u);
        m15548j0(false);
        NativeReportingInterface.applicationBackgrounded();
        if (!C1336h.m7066a().mo7307h5()) {
            m15517K().getWindow().addFlags(Barcode.FORMAT_ITF);
        }
        C7615g.m31501x().m31502g(this);
    }

    @Override // p105ei.InterfaceC4323w0
    /* JADX INFO: renamed from: q */
    public void mo15557q() {
        C9721q.m38948h("ExperienceSession", "onSettingsNotLoaded (detected from Game fragment)");
        if (m15517K().isFinishing()) {
            return;
        }
        m15517K().setResult(103);
        m15512F(false);
    }

    @Override // p295mj.InterfaceC8086a
    /* JADX INFO: renamed from: q0 */
    public AbstractActivityC2942b mo15558q0() {
        return (AbstractActivityC2931a) m15517K();
    }

    @Override // p276lm.C7615g.a
    /* JADX INFO: renamed from: u */
    public void mo15161u(String str, String str2) {
        if (this.f11732w) {
            this.f11721l.post(new RunnableC2965a());
            this.f11732w = false;
        }
    }
}
