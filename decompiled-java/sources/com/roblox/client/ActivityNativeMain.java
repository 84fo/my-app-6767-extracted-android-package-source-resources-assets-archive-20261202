package com.roblox.client;

import ai.C0192h;
import ai.C0195k;
import ai.ExpBackOffRetryPolicy;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.p637lifecycle.AbstractC0702l;
import bh.C1248b;
import bh.C1250b1;
import bh.C1259d2;
import bh.C1267f2;
import bh.C1273h0;
import bh.C1291n0;
import bh.C1294o0;
import bh.C1299q;
import bh.C1303r0;
import bh.C1312u0;
import bh.C1326z;
import bh.C1327z0;
import bh.C1328z1;
import bi.C1336h;
import bm.C1345a;
import ch.C1644a;
import cm.EnumC1675a;
import cn.C1676a;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.captcha.ActivityFunCaptcha;
import com.roblox.client.datastructures.NameValuePair;
import com.roblox.client.game.ExperienceSession;
import com.roblox.client.purchase.IAPPurchaseManager;
import com.roblox.client.shortcuts.PinShortcutHandler;
import com.roblox.client.startup.ActivitySplash;
import com.roblox.client.startup.C3054a;
import com.roblox.client.startup.C3056c;
import com.roblox.client.startup.C3057d;
import com.roblox.client.startup.StartedForEnum;
import com.roblox.client.widgets.RecentlyPlayedWidgetHandler;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.engine.jni.NativeGLJavaInterface;
import com.roblox.engine.jni.NativeReportingInterface;
import com.roblox.protocols.apphangmonitor.AppHangMonitor;
import com.roblox.protocols.devicedisplay.DeviceDisplayHandler;
import com.roblox.protocols.externalidentity.ExternalIdentityHandler;
import com.roblox.protocols.mediapicker.MediaPickerProtocolV2;
import com.roblox.protocols.webview.C3160a;
import com.roblox.protocols.webview.WebViewProtocol;
import com.roblox.universalapp.appratingprompt.AppRatingPromptHandler;
import com.roblox.universalapp.facialageestimation.FacialAgeEstimationProtocol;
import com.roblox.universalapp.logging.LoggingProtocol;
import com.roblox.universalapp.systemtheme.SystemThemeProtocol;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import dj.C3856b;
import dj.C3859e;
import dj.C3862h;
import gh.C5931a;
import hk.C6209a;
import hk.InterfaceC6211c;
import java.lang.ref.WeakReference;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import lk.C7604i;
import mh.C8065b;
import mm.C8112c;
import mw.C8426c;
import mw.InterfaceC8433j;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import p030bk.C1339a;
import p078di.C3852k;
import p079dl.C3871h;
import p104eh.C4258o;
import p104eh.C4271u0;
import p105ei.C4279a1;
import p105ei.C4288f;
import p105ei.C4294i;
import p105ei.C4299k0;
import p105ei.C4308p;
import p105ei.C4321v0;
import p105ei.EnumC4319u0;
import p105ei.InterfaceC4310q;
import p105ei.SurfaceHolderCallbackC4277a;
import p105ei.SurfaceHolderCallbackC4317t0;
import p107ek.C4333c;
import p121f4.AbstractC4908k0;
import p121f4.AbstractC4926t0;
import p121f4.ActivityC4929v;
import p121f4.ComponentCallbacksC4919q;
import p133fh.C5217a;
import p133fh.C5218b;
import p143g.AbstractC5477d;
import p143g.C5474a;
import p143g.C5482i;
import p143g.InterfaceC5475b;
import p158h.C6071j;
import p200ik.C6560k0;
import p200ik.C6594s2;
import p200ik.C6602u2;
import p200ik.InterfaceC6572n0;
import p273lh.C7570b;
import p273lh.C7572d;
import p273lh.InterfaceC7569a;
import p294mi.C8075j;
import p294mi.InterfaceC8078m;
import p310nj.C8729a0;
import p310nj.C8752m;
import p311nk.C8770c;
import p340ok.C9704c;
import p340ok.C9710f;
import p340ok.C9721q;
import p340ok.C9724t;
import p340ok.C9726v;
import p340ok.C9727w;
import p340ok.C9728x;
import p389qj.C10279a;
import p389qj.C10280b;
import p392qm.C10284a;
import p422rj.C10758r;
import p479ui.C11704c;
import p479ui.C11705d;
import p508vm.C12132b;
import p535wk.C12612a;
import p536wl.C12617b;
import p563xi.C12848b;
import p563xi.C12849c;
import p563xi.C12859m;
import p567xm.C12880a;
import p593yh.C13264c;
import p593yh.C13267f;
import p593yh.C13268g;
import p593yh.C13271j;
import p594yi.C13274b;
import p594yi.C13278f;
import p598ym.C13292a;
import p623zh.C13854a;
import p623zh.C13855b;
import p623zh.C13856c;
import p623zh.InterfaceC13858e;
import p625zj.C13865f;
import sl.C11002d;
import sl.C11005g;
import sm.C11006a;
import uk.C11753h;

/* JADX INFO: loaded from: classes2.dex */
public class ActivityNativeMain extends AbstractActivityC2931a implements C3859e.e, InterfaceC13858e, InterfaceC6572n0, C5218b.d, SurfaceHolderCallbackC4277a.g, C3056c.b, NativeGLJavaInterface.OnAppShellReloadNeededListener, NativeGLJavaInterface.WebViewUserAgentGetter, NativeGLJavaInterface.MobileAdvertisingIdGetter, InterfaceC6211c, SurfaceHolderCallbackC4277a.f, ExperienceSession.InterfaceC2968d, C3160a.d, InterfaceC4310q {

    /* JADX INFO: renamed from: q0 */
    public static boolean f11438q0 = true;

    /* JADX INFO: renamed from: S */
    public boolean f11439S;

    /* JADX INFO: renamed from: T */
    public C13854a f11440T;

    /* JADX INFO: renamed from: U */
    public View f11441U;

    /* JADX INFO: renamed from: V */
    public View f11442V;

    /* JADX INFO: renamed from: W */
    public boolean f11443W;

    /* JADX INFO: renamed from: X */
    public long f11444X;

    /* JADX INFO: renamed from: Y */
    public String f11445Y;

    /* JADX INFO: renamed from: Z */
    public int f11446Z;

    /* JADX INFO: renamed from: a0 */
    public C13278f f11447a0;

    /* JADX INFO: renamed from: c0 */
    public WebViewProtocol f11449c0;

    /* JADX INFO: renamed from: d0 */
    public AppHangMonitor f11450d0;

    /* JADX INFO: renamed from: e0 */
    public ScheduledThreadPoolExecutor f11451e0;

    /* JADX INFO: renamed from: f0 */
    public SurfaceHolderCallbackC4317t0 f11452f0;

    /* JADX INFO: renamed from: g0 */
    public AbstractC5477d<C5482i> f11453g0;

    /* JADX INFO: renamed from: i0 */
    public C7604i f11455i0;

    /* JADX INFO: renamed from: j0 */
    public C4294i f11456j0;

    /* JADX INFO: renamed from: k0 */
    public C4279a1 f11457k0;

    /* JADX INFO: renamed from: l0 */
    public ImageView f11458l0;

    /* JADX INFO: renamed from: o0 */
    public C1644a f11461o0;

    /* JADX INFO: renamed from: b0 */
    public C5218b f11448b0 = null;

    /* JADX INFO: renamed from: h0 */
    public boolean f11454h0 = false;

    /* JADX INFO: renamed from: m0 */
    public final Runnable f11459m0 = new Runnable() { // from class: bh.j
        @Override // java.lang.Runnable
        public final void run() {
            this.f5177a.m15085J2();
        }
    };

    /* JADX INFO: renamed from: n0 */
    public final Runnable f11460n0 = new Runnable() { // from class: bh.k
        @Override // java.lang.Runnable
        public final void run() {
            this.f5181a.m15086K2();
        }
    };

    /* JADX INFO: renamed from: p0 */
    public final InterfaceC8078m f11462p0 = new C2918g();

    /* JADX INFO: renamed from: com.roblox.client.ActivityNativeMain$a */
    public class C2912a implements C2943c.i {
        public C2912a() {
        }

        @Override // com.roblox.client.C2943c.i
        /* JADX INFO: renamed from: a */
        public void mo15138a(String str) {
            if (ActivityNativeMain.this.f11449c0 != null) {
                ActivityNativeMain.this.f11449c0.m16439s(str);
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ActivityNativeMain$b */
    public class RunnableC2913b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityNativeMain f11464a;

        public RunnableC2913b(ActivityNativeMain activityNativeMain) {
            this.f11464a = activityNativeMain;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ActivityNativeMain.this.isFinishing()) {
                return;
            }
            C3856b.m19643p();
            new AsyncTaskC2923l(this.f11464a).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ActivityNativeMain$c */
    public class RunnableC2914c implements Runnable {
        public RunnableC2914c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C9721q.m38942b("rbx.main", "[GrantPendingPurchase] Executor::run: ");
            ActivityNativeMain.this.m15074A2(false);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ActivityNativeMain$d */
    public class ViewTreeObserverOnGlobalFocusChangeListenerC2915d implements ViewTreeObserver.OnGlobalFocusChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ViewGroup f11467a;

        public ViewTreeObserverOnGlobalFocusChangeListenerC2915d(ViewGroup viewGroup) {
            this.f11467a = viewGroup;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
        public void onGlobalFocusChanged(View view, View view2) {
            SurfaceView surfaceView;
            if (C11753h.f43053a.m45543b() && view2 == null && (surfaceView = (SurfaceView) this.f11467a.findViewById(C1291n0.f5286k0)) != null) {
                surfaceView.requestFocus();
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ActivityNativeMain$e */
    public class SurfaceHolderCallbackC2916e implements SurfaceHolder.Callback {

        /* JADX INFO: renamed from: a */
        public Bitmap f11469a = null;

        /* JADX INFO: renamed from: b */
        public boolean f11470b = false;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ViewGroup f11471c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ SurfaceView f11472d;

        public SurfaceHolderCallbackC2916e(ViewGroup viewGroup, SurfaceView surfaceView) {
            this.f11471c = viewGroup;
            this.f11472d = surfaceView;
        }

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ void m15140b(int i10) {
            this.f11470b = i10 == 0;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(@NonNull SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(@NonNull SurfaceHolder surfaceHolder) {
            if (ActivityNativeMain.this.f11458l0 == null || this.f11469a == null || !this.f11470b) {
                return;
            }
            ActivityNativeMain.this.f11458l0.setVisibility(0);
            ActivityNativeMain.this.f11458l0.setImageBitmap(this.f11469a);
            ActivityNativeMain.this.m15120i3(3000L);
            this.f11469a = null;
            this.f11470b = false;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(@NonNull SurfaceHolder surfaceHolder) {
            if (ActivityNativeMain.this.f11458l0 != null) {
                long width = ((long) (this.f11471c.getWidth() * this.f11471c.getHeight())) * 4;
                long jFreeMemory = Runtime.getRuntime().freeMemory();
                if (jFreeMemory < width) {
                    C9721q.m38948h("rbx.main", "surfaceDestroyed: Not enough memory for screenshot. Available: " + jFreeMemory + ", Required: " + width);
                    return;
                }
                try {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f11471c.getWidth(), this.f11471c.getHeight(), Bitmap.Config.ARGB_8888);
                    this.f11469a = bitmapCreateBitmap;
                    PixelCopy.request(this.f11472d, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: bh.p
                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public final void onPixelCopyFinished(int i10) {
                            this.f5357a.m15140b(i10);
                        }
                    }, new Handler(Looper.getMainLooper()));
                } catch (OutOfMemoryError e10) {
                    C9721q.m38946f("rbx.main", "surfaceDestroyed: Out of memory while creating screenshot.", e10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ActivityNativeMain$f */
    public class ViewOnTouchListenerC2917f implements View.OnTouchListener {
        public ViewOnTouchListenerC2917f() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ActivityNativeMain$g */
    public class C2918g implements InterfaceC8078m {
        public C2918g() {
        }

        @Override // p294mi.InterfaceC8078m
        /* JADX INFO: renamed from: a */
        public void mo7044a(C8075j c8075j) {
            if (c8075j.m32885b() == 401) {
                C9721q.m38951k("rbx.main", "sessionCheckHandler: Got 401 error code from the server. Logout now...");
                C3856b.m19640f().m19647i(ActivityNativeMain.this, C3856b.d.LOGOUT_BY_401_ERROR_IN_NATIVE);
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ActivityNativeMain$h */
    public class C2919h extends C2955d.c {
        public C2919h() {
        }

        @Override // com.roblox.client.C2955d.d
        /* JADX INFO: renamed from: a */
        public void mo15141a(C2955d.e eVar) {
            if (eVar.m15446b()) {
                ActivityNativeMain.this.m15204f2(false);
                return;
            }
            if (eVar.m15447c()) {
                ActivityNativeMain.this.m15204f2(true);
            } else if (C9724t.m38980k() && eVar.m15445a()) {
                C3856b.m19640f().m19647i(ActivityNativeMain.this, C3856b.d.LOGOUT_BY_USER_IN_NATIVE);
            }
        }

        @Override // com.roblox.client.C2955d.c, com.roblox.client.C2955d.d
        /* JADX INFO: renamed from: b */
        public void mo15142b(C2955d.e eVar) {
            if (C1250b1.m6809q0() && eVar.m15447c()) {
                ActivityNativeMain.this.m15204f2(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ActivityNativeMain$i */
    public class RunnableC2920i implements Runnable {
        public RunnableC2920i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActivityNativeMain activityNativeMain = ActivityNativeMain.this;
            C1267f2.m6849i(activityNativeMain, activityNativeMain.f11441U);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ActivityNativeMain$j */
    public class RunnableC2921j implements Runnable {
        public RunnableC2921j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActivityNativeMain.this.f11442V.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ActivityNativeMain$k */
    public class C2922k extends C2955d.c {
        public C2922k() {
        }

        @Override // com.roblox.client.C2955d.d
        /* JADX INFO: renamed from: a */
        public void mo15141a(C2955d.e eVar) {
            if (eVar.m15446b()) {
                ActivityNativeMain.this.m15204f2(false);
            } else if (eVar.m15447c()) {
                ActivityNativeMain.this.m15204f2(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ActivityNativeMain$l */
    public static class AsyncTaskC2923l extends AsyncTask<Void, Void, Boolean> {

        /* JADX INFO: renamed from: a */
        public WeakReference<ActivityNativeMain> f11480a;

        public AsyncTaskC2923l(ActivityNativeMain activityNativeMain) {
            C9721q.m38948h("rbx.main", "Reloading lua app.");
            this.f11480a = new WeakReference<>(activityNativeMain);
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean doInBackground(Void... voidArr) {
            SurfaceHolderCallbackC4277a surfaceHolderCallbackC4277aM52444d;
            Surface surfaceM21043I2;
            ActivityNativeMain activityNativeMain = this.f11480a.get();
            if (activityNativeMain == null || (surfaceHolderCallbackC4277aM52444d = activityNativeMain.m15080F2().m52444d()) == null || (surfaceM21043I2 = surfaceHolderCallbackC4277aM52444d.m21043I2()) == null) {
                return Boolean.FALSE;
            }
            C3856b.m19639e();
            if (C1250b1.m6728E0()) {
                C4288f.m21062j().m21090y(activityNativeMain, surfaceM21043I2, activityNativeMain);
            } else {
                C4288f.m21062j().m21089x(activityNativeMain, surfaceM21043I2);
            }
            return Boolean.TRUE;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Boolean bool) {
            ActivityNativeMain activityNativeMain;
            if (bool.booleanValue() || (activityNativeMain = this.f11480a.get()) == null || activityNativeMain.f11442V == null) {
                return;
            }
            activityNativeMain.f11442V.setVisibility(8);
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            ActivityNativeMain activityNativeMain = this.f11480a.get();
            if (activityNativeMain == null || activityNativeMain.f11442V == null) {
                return;
            }
            activityNativeMain.f11442V.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: E2 */
    private void m15052E2() {
        C3056c.m16132v2(this);
    }

    /* JADX INFO: renamed from: Y2 */
    private void m15053Y2(String str, String str2) {
        C1299q.m6869f(this, C9710f.m38919c(str2), str);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: d3 */
    private void m15054d3() {
        C9721q.m38948h("rbx.main", "processPushNotification.");
        Bundle bundleM42322i = C10758r.m42311k().m42322i();
        if (bundleM42322i == null || C10758r.m42311k().m42331t(bundleM42322i)) {
            return;
        }
        try {
            String string = bundleM42322i.getString("EXTRA_NOTIFICATION_TYPE", BuildConfig.FLAVOR);
            switch (string.hashCode()) {
                case 624927928:
                    if (!string.equals("FriendRequestAccepted")) {
                        return;
                    }
                    break;
                case 929482719:
                    if (string.equals("ChatNewMessage")) {
                        long j10 = bundleM42322i.getLong("EXTRA_CONVERSATION_ID", -1L);
                        if (j10 != -1) {
                            m15104W2(j10);
                            return;
                        }
                        return;
                    }
                    return;
                case 1050705701:
                    if (string.equals("PrivateMessageReceived")) {
                        m15100S2(bundleM42322i);
                        return;
                    }
                    return;
                case 1715544492:
                    if (string.equals("DefaultNotification")) {
                        C1339a.m7441a().m7442b(bundleM42322i.getString("EXTRA_NOTIFICATION_LINK_ON_INTERACTION"));
                        return;
                    }
                    return;
                case 1962733298:
                    if (!string.equals("FriendRequestReceived")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            m15098R2(bundleM42322i);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: g3 */
    public static void m15055g3(ActivityNativeMain activityNativeMain, boolean z10) {
        SurfaceHolderCallbackC4277a surfaceHolderCallbackC4277aM52444d = activityNativeMain.m15080F2().m52444d();
        if (surfaceHolderCallbackC4277aM52444d != null && z10) {
            activityNativeMain.m23624l1().m23348r().mo23084m(surfaceHolderCallbackC4277aM52444d).mo23080h();
        }
        C9721q.m38942b("rbx.appshell", "removeGlApp() clearing app shell");
        C4288f.m21062j().m21072f();
    }

    /* JADX INFO: renamed from: o3 */
    private void m15063o3(int i10) {
        LoggingProtocol.m16514g("retry_during_main");
        C3056c.m16134y2(this, i10);
    }

    /* JADX INFO: renamed from: A2 */
    public final void m15074A2(boolean z10) {
        if (C1336h.m7066a().mo7293f5()) {
            IAPPurchaseManager.m15713M(this, z10);
            return;
        }
        if (!C9724t.m38977h()) {
            if (C9724t.m38979j()) {
                C8770c c8770cM36077c = C8770c.m36077c();
                String strM36087k = c8770cM36077c.m36087k();
                long jM36086j = c8770cM36077c.m36086j();
                if (TextUtils.isEmpty(strM36087k)) {
                    return;
                }
                if (C1336h.m7066a().mo7136J5()) {
                    C10280b.m41188a(this);
                    throw null;
                }
                if (jM36086j > 0) {
                    C10279a.m41187a(this);
                    throw null;
                }
                C10279a.m41187a(this);
                throw null;
            }
            return;
        }
        String strM36087k2 = C8770c.m36077c().m36087k();
        long jM36086j2 = C8770c.m36077c().m36086j();
        if (TextUtils.isEmpty(strM36087k2)) {
            return;
        }
        if (C1336h.m7066a().mo7139K1()) {
            if (jM36086j2 > 0) {
                C8729a0.m35777R(this).m35796K(jM36086j2, z10);
                return;
            } else {
                C8729a0.m35777R(this).m35797L(z10);
                return;
            }
        }
        if (C1336h.m7066a().mo7382s3() && C1336h.m7066a().mo7364q()) {
            C8752m.m35902F0(this).m36016m1(jM36086j2, strM36087k2, z10);
        } else if (jM36086j2 > 0) {
            C8752m.m35902F0(this).m35961A0(jM36086j2, strM36087k2, z10);
        } else {
            C8752m.m35902F0(this).m35963B0(strM36087k2, z10);
        }
    }

    /* JADX INFO: renamed from: B2 */
    public final void m15075B2() {
        this.f11441U.post(new RunnableC2920i());
    }

    /* JADX INFO: renamed from: C2 */
    public final void m15076C2() {
        int i10;
        View rootView = this.f11441U.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView;
        rootView.getViewTreeObserver().addOnGlobalFocusChangeListener(new ViewTreeObserverOnGlobalFocusChangeListenerC2915d(viewGroup));
        this.f11446Z = C1291n0.f5244F;
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setId(C1291n0.f5244F);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        if (C1336h.m7066a().mo7166O0()) {
            i10 = C1294o0.f5337k;
        } else {
            i10 = C1336h.m7066a().mo7121H4() ? C1294o0.f5338l : C1294o0.f5336j;
        }
        if (C1336h.m7066a().mo7367q2()) {
            LoggingProtocol.m16514g("fragment_shared_inflate_begin");
        }
        getLayoutInflater().inflate(i10, (ViewGroup) frameLayout, true);
        if (C1336h.m7066a().mo7367q2()) {
            LoggingProtocol.m16514g("fragment_shared_inflate_end");
        }
        this.f11452f0 = new SurfaceHolderCallbackC4317t0(this, (SurfaceView) frameLayout.findViewById(C1291n0.f5286k0));
        mo3649a().mo3678a(this.f11452f0);
        C11753h.f43053a.m45544c(getResources().getConfiguration());
        C9721q.m38948h("rbx.main", "createGlAppsFrame() apps frame created");
        viewGroup.addView(frameLayout, 0);
        if (m15125l3()) {
            SurfaceView surfaceView = (SurfaceView) viewGroup.findViewById(C1291n0.f5286k0);
            surfaceView.getHolder().addCallback(new SurfaceHolderCallbackC2916e(viewGroup, surfaceView));
        }
    }

    /* JADX INFO: renamed from: D2 */
    public final void m15077D2() {
        if (this.f11458l0 != null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.f11441U.getRootView();
        this.f11458l0 = new ImageView(this);
        new FrameLayout.LayoutParams(-1, -1);
        this.f11458l0.setVisibility(8);
        this.f11458l0.setOnTouchListener(new ViewOnTouchListenerC2917f());
        viewGroup.addView(this.f11458l0);
        NativeGLInterface.nativeScheduleOnFirstFrame(this.f11460n0);
    }

    @Override // p105ei.InterfaceC4310q
    /* JADX INFO: renamed from: E */
    public void mo15078E() {
        mo15322E1();
    }

    @Override // p200ik.InterfaceC6572n0
    /* JADX INFO: renamed from: F */
    public void mo15079F() {
        C9721q.m38948h("rbx.main", "updateViewAppSettingsLoaded:");
        m15124k3();
    }

    /* JADX INFO: renamed from: F2 */
    public final C13854a m15080F2() {
        if (this.f11440T == null) {
            this.f11440T = new C13854a(this, this.f11446Z);
        }
        return this.f11440T;
    }

    /* JADX INFO: renamed from: G2 */
    public final C13268g m15081G2() {
        C13268g c13268gM50695b = C13268g.m50695b("CUSTOM_WEBVIEW_TAG");
        c13268gM50695b.m50700g(C1250b1.m6751Q(this));
        c13268gM50695b.m50703j(true);
        return c13268gM50695b;
    }

    @Override // bh.InterfaceC1269g0
    /* JADX INFO: renamed from: H */
    public void mo6852H() {
        mo15322E1();
    }

    /* JADX INFO: renamed from: H2 */
    public final void m15082H2() {
        C9721q.m38948h("rbx.main", "internalOnResume:");
        m15074A2(true);
        C2955d.m15436e().m15437b(new C2919h());
        if ((C9724t.m38980k() || C3862h.m19727e().m19736i()) && C1267f2.m6850j(this)) {
            C3862h.m19727e().m19733d(this.f11462p0);
        }
        C9721q.m38948h("rbx.main", "internalOnResume: NotificationManager addObserver");
        C3859e.m19659c().m19660b(this);
        if (C10758r.m42311k().m42332u() && C1267f2.m6850j(this)) {
            if (this.f11443W) {
                this.f11443W = false;
            }
            m15054d3();
        }
        if (this.f11443W) {
            C9721q.m38948h("rbx.main", "Back from game. Resuming Lua App.");
            m15108a3();
        }
        C13854a c13854aM15080F2 = m15080F2();
        m23624l1().m23328j0();
        if (c13854aM15080F2.m52444d() == null) {
            c13854aM15080F2.m52447g(new C13856c("CUSTOM_LUAVIEW_TAG"));
        }
    }

    @Override // p200ik.InterfaceC6572n0
    /* JADX INFO: renamed from: I */
    public void mo15083I() {
        C9721q.m38948h("rbx.main", "showRetryUI:");
        if (C1250b1.m6809q0()) {
            C9728x.m38988a(this, C1303r0.f5421S);
            finish();
        } else if (m15327J1()) {
            m15063o3(C1303r0.f5421S);
        }
    }

    /* JADX INFO: renamed from: I2 */
    public final /* synthetic */ void m15084I2(JSONObject jSONObject) {
        C1299q.m6865b(jSONObject, this);
    }

    /* JADX INFO: renamed from: J2 */
    public final /* synthetic */ void m15085J2() {
        ImageView imageView = this.f11458l0;
        if (imageView != null) {
            imageView.setVisibility(8);
            this.f11458l0.setImageBitmap(null);
        }
    }

    /* JADX INFO: renamed from: K2 */
    public final /* synthetic */ void m15086K2() {
        m15120i3(500L);
    }

    /* JADX INFO: renamed from: L2 */
    public final /* synthetic */ void m15087L2() {
        this.f11442V.setVisibility(8);
    }

    @Override // com.roblox.client.startup.C3056c.b
    /* JADX INFO: renamed from: M */
    public void mo15088M() {
        m15052E2();
        m15133q3();
    }

    /* JADX INFO: renamed from: M2 */
    public final /* synthetic */ void m15089M2(final String str) {
        runOnUiThread(new Runnable() { // from class: bh.e
            @Override // java.lang.Runnable
            public final void run() {
                C8770c.m36077c().m36097u(EnumC1675a.m9112b(str));
            }
        });
    }

    @Override // p200ik.InterfaceC6572n0
    /* JADX INFO: renamed from: N */
    public void mo15090N() {
        C9721q.m38948h("rbx.main", "navigateToLandingScreen:");
        Intent intentM6959o = C1326z.m6945h().m6959o(this);
        intentM6959o.putExtra("send_app_input_focus_to_lua", true);
        startActivity(intentM6959o);
        finish();
    }

    /* JADX INFO: renamed from: N2 */
    public final /* synthetic */ void m15091N2(boolean z10) {
        C12849c.f47115a.m49195j(z10);
        C12848b.f47114a.m49186b(this, z10);
    }

    /* JADX INFO: renamed from: O2 */
    public final /* synthetic */ void m15092O2() {
        this.f11443W = true;
        mo15123k0();
    }

    @Override // com.roblox.client.AbstractActivityC2931a
    /* JADX INFO: renamed from: P1 */
    public boolean mo15093P1() {
        return true;
    }

    /* JADX INFO: renamed from: P2 */
    public final /* synthetic */ void m15094P2(C5474a c5474a) {
        C1326z.m6945h().m6952g().m48279r(this, c5474a.getData());
    }

    @Override // com.roblox.client.AbstractActivityC2931a
    /* JADX INFO: renamed from: Q1 */
    public C11704c mo15095Q1() {
        return new C11705d();
    }

    /* JADX INFO: renamed from: Q2 */
    public final void m15096Q2(C13856c c13856c) {
        C9721q.m38948h("rbx.appshell", "loadDataModel()");
        C4288f.m21062j().m21068F(this);
        C4288f.m21062j().m21076k(C4308p.m21193a(this));
        if (NativeGLInterface.isColdStartDeeplinkToGame() && C3862h.m19728h()) {
            C10284a.m41190a().m41191b(new C10284a.b() { // from class: bh.h
                @Override // p392qm.C10284a.b
                /* JADX INFO: renamed from: a */
                public final void mo6859a(JSONObject jSONObject) {
                    this.f5169a.m15084I2(jSONObject);
                }
            });
            C6560k0.m27895G(this, C3862h.m19729l().toString());
        }
        if (C1326z.m6945h().m6951f().m15621i()) {
            return;
        }
        m15127m3(c13856c);
        NativeGLInterface.nativeAppBridgeStartLuaAppDM();
    }

    @Override // dj.C3859e.e
    /* JADX INFO: renamed from: R */
    public void mo15097R(int i10, Bundle bundle) {
        if (i10 != 2) {
            if (i10 != 101) {
                return;
            }
            C1299q.m6873j(C4299k0.m21149c(bundle.getBundle("game_init_params")), this);
        } else {
            C9721q.m38948h("rbx.main", "ANM.handleNotification() Logout event...");
            NativeGLInterface.nativeAppBridgeV2UserDidLogout();
            if (C4333c.m21259a()) {
                new AsyncTaskC2923l(this).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            } else {
                m15196X1(C3856b.m19641g(bundle));
            }
        }
    }

    /* JADX INFO: renamed from: R2 */
    public final void m15098R2(Bundle bundle) {
        long j10 = bundle.getLong("EXTRA_NOTIFICATION_USER_ID", -1L);
        String string = bundle.getString("EXTRA_NOTIFICATION_TYPE");
        boolean z10 = bundle.getBoolean("EXTRA_STACKED_NOTIFICATION", false);
        String strM6775b0 = null;
        if (string == null) {
            finish();
        } else if (z10) {
            if (string.equals("FriendRequestAccepted")) {
                strM6775b0 = C1250b1.m6775b0(C3862h.m19727e().m19735g());
            } else if (string.equals("FriendRequestReceived")) {
                strM6775b0 = C1250b1.m6772a0(C3862h.m19727e().m19735g());
            }
        } else if (string.equals("FriendRequestAccepted")) {
            strM6775b0 = j10 == -1 ? C1250b1.m6775b0(C3862h.m19727e().m19735g()) : C1250b1.m6778c0(j10);
        } else if (string.equals("FriendRequestReceived")) {
            strM6775b0 = j10 == -1 ? C1250b1.m6772a0(C3862h.m19727e().m19735g()) : C1250b1.m6778c0(j10);
        }
        m15132p3(strM6775b0);
    }

    @Override // com.roblox.engine.jni.NativeGLJavaInterface.MobileAdvertisingIdGetter
    /* JADX INFO: renamed from: S */
    public void mo15099S() {
        if (isFinishing()) {
            return;
        }
        NativeGLInterface.setMobileAdvertisingId(C9704c.m38900d());
    }

    /* JADX INFO: renamed from: S2 */
    public final void m15100S2(Bundle bundle) {
        long j10 = bundle.getLong("EXTRA_CONVERSATION_ID", -1L);
        m15132p3(j10 == -1 ? C1250b1.m6821w0() : C1250b1.m6720A0(j10));
    }

    /* JADX INFO: renamed from: T2 */
    public final boolean m15101T2() {
        Intent intent = getIntent();
        if (intent != null) {
            return intent.getBooleanExtra("loginAfterSignup", false);
        }
        return false;
    }

    /* JADX INFO: renamed from: U2 */
    public final void m15102U2(Intent intent) {
        String stringExtra;
        if (intent == null || (stringExtra = intent.getStringExtra("FEATURE_EXTRA")) == null) {
            return;
        }
        if ("CHAT_TAG".equals(stringExtra)) {
            long longExtra = intent.getLongExtra("USER_ID_EXTRA", -1L);
            if (longExtra != -1) {
                m15107Z2(longExtra);
                return;
            } else {
                m15104W2(intent.getLongExtra("CONVERSATION_ID_EXTRA", -1L));
                return;
            }
        }
        if ("PROFILE_TAG".equals(stringExtra)) {
            C1299q.m6872i(this, intent.getStringExtra("PATH_EXTRA"), getString(C1303r0.f5394I), false, false, true);
        } else if ("SETTINGS_TAG".equals(stringExtra)) {
            C1299q.m6869f(this, intent.getStringExtra("PATH_EXTRA"), getString(C1303r0.f5403L));
        } else {
            C1299q.m6869f(this, intent.getStringExtra("PATH_EXTRA"), C13855b.m52451a(this, stringExtra));
        }
    }

    /* JADX INFO: renamed from: V2 */
    public final String m15103V2() {
        return "OVERLAY_" + m23624l1().m23358u0();
    }

    /* JADX INFO: renamed from: W2 */
    public final void m15104W2(long j10) {
        C9721q.m38942b("rbx.main", "navigateToConversation() conversation:" + j10);
        C13856c c13856c = new C13856c("CHAT_TAG");
        c13856c.m52454g("CHAT_CONVERSATION_ID", j10);
        m15105X2(c13856c);
    }

    /* JADX INFO: renamed from: X2 */
    public final void m15105X2(C13856c c13856c) {
        C9721q.m38949i("rbx.main", "navigateToFeature:" + c13856c.getName() + " bundle:" + c13856c.m52452a());
        m15127m3(c13856c);
    }

    @Override // p105ei.SurfaceHolderCallbackC4277a.g
    /* JADX INFO: renamed from: Z */
    public void mo15106Z() {
        C9721q.m38948h("rbx.main", "onAppStarted: ");
        if (m15327J1() && C3856b.m19639e()) {
            new AsyncTaskC2923l(this).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    /* JADX INFO: renamed from: Z2 */
    public final void m15107Z2(long j10) {
        C9721q.m38942b("rbx.main", "navigateToUserConversation() user:" + j10);
        C13856c c13856c = new C13856c("CHAT_TAG");
        c13856c.m52454g("USER_ID_EXTRA", j10);
        m15105X2(c13856c);
    }

    /* JADX INFO: renamed from: a3 */
    public final void m15108a3() {
        m15130n3();
        this.f11443W = false;
    }

    @Override // bh.InterfaceC1269g0
    /* JADX INFO: renamed from: b */
    public boolean mo6853b() {
        return this.f11452f0.mo6853b();
    }

    /* JADX INFO: renamed from: b3 */
    public void m15109b3(String str, String str2) {
        C6209a.m26896c(str, str2);
    }

    @Override // p105ei.SurfaceHolderCallbackC4277a.g
    /* JADX INFO: renamed from: c */
    public void mo15110c(String str) {
        C9721q.m38948h("rbx.main", "onAppReady: " + str);
        View view = this.f11442V;
        if (view != null && view.getVisibility() != 8) {
            this.f11442V.post(new RunnableC2921j());
        }
        if ("Landing".equals(str) || "Home".equals(str)) {
            C2955d.m15436e().m15437b(new C2922k());
        } else if ("Push".equals(str)) {
            C1326z.m6945h().m6955k().m7500Q(getApplicationContext());
        }
        if (C1336h.m7066a().mo7332l2()) {
            final Context applicationContext = getApplicationContext();
            AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: bh.f
                @Override // java.lang.Runnable
                public final void run() {
                    C6602u2.m27958b(applicationContext);
                }
            });
        }
    }

    /* JADX INFO: renamed from: c3 */
    public final void m15111c3(String str) {
        JSONObject jSONObject;
        InterfaceC7569a c7572d;
        C7570b.c cVar;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            C9721q.m38951k("rbx.main", "openFunCaptchaActivity: Exception parsing json data.");
            jSONObject = null;
        }
        if (jSONObject != null) {
            if (jSONObject.optString("captchaType").equals("login")) {
                String strOptString = jSONObject.optString("cvalueType");
                String strOptString2 = jSONObject.optString("cvalue");
                strOptString.getClass();
                switch (strOptString) {
                    case "phone_number":
                        cVar = C7570b.c.PHONE_NUMBER;
                        break;
                    case "username":
                        cVar = C7570b.c.USERNAME;
                        break;
                    case "email":
                        cVar = C7570b.c.EMAIL;
                        break;
                    default:
                        throw new RuntimeException("Unsupported credential Type: " + strOptString + ".");
                }
                c7572d = new C7570b(cVar, strOptString2);
            } else {
                c7572d = new C7572d();
            }
            C9721q.m38948h("rbx.main", "openFunCaptchaActivity: config = " + c7572d);
            startActivityForResult(ActivityFunCaptcha.m15401i2(this, c7572d), 20115);
        }
    }

    @Override // p133fh.C5218b.d, com.roblox.protocols.webview.C3160a.d
    /* JADX INFO: renamed from: d */
    public void mo15112d(C1345a c1345a) {
        m15075B2();
        Boolean bool = c1345a.f5758d;
        boolean z10 = false;
        boolean z11 = bool != null && bool.booleanValue();
        Boolean bool2 = c1345a.f5757c;
        boolean zBooleanValue = bool2 == null ? true : bool2.booleanValue();
        Boolean bool3 = c1345a.f5759e;
        boolean z12 = bool3 != null && bool3.booleanValue();
        Boolean bool4 = c1345a.f5760f;
        boolean z13 = bool4 != null && bool4.booleanValue();
        Boolean bool5 = c1345a.f5761g;
        if (bool5 != null && bool5.booleanValue()) {
            z10 = true;
        }
        C2943c c1327z0 = z11 ? new C1327z0() : new C3852k();
        c1327z0.mo3649a().mo3678a(new C5217a());
        Bundle bundle = new Bundle();
        bundle.putString("DEFAULT_URL", c1345a.f5755a);
        bundle.putBoolean("USE_APP_HYBRID", true);
        bundle.putBoolean("VISIBLE", zBooleanValue);
        bundle.putBoolean("BACK_NAVIGATION_DISABLED", z12);
        bundle.putString("TITLE_STRING", c1345a.f5756b);
        bundle.putBoolean("HAS_PARENT", true);
        bundle.putBoolean("HIDE_ACCESSORY_BUTTONS", true);
        bundle.putBoolean("SHOW_DOMAIN_AS_TITLE", z13);
        bundle.putBoolean("hideNativeHeader", z10);
        c1327z0.m23463O1(bundle);
        c1327z0.m15356B3(new C2912a());
        AbstractC4926t0 abstractC4926t0M23348r = m23624l1().m23348r();
        abstractC4926t0M23348r.m23599b(C1291n0.f5283j, c1327z0, m15103V2());
        abstractC4926t0M23348r.m23603f(null);
        abstractC4926t0M23348r.mo23080h();
    }

    @Override // p133fh.C5218b.d, com.roblox.protocols.webview.C3160a.d
    /* JADX INFO: renamed from: e */
    public void mo15113e() {
        WebViewProtocol webViewProtocol;
        if (!m15117h3() || (webViewProtocol = this.f11449c0) == null) {
            return;
        }
        webViewProtocol.m16440t();
    }

    /* JADX INFO: renamed from: e3 */
    public void m15114e3() {
        new C3057d().m16138c(this, new C3057d.a() { // from class: bh.l
            @Override // com.roblox.client.startup.C3057d.a
            /* JADX INFO: renamed from: a */
            public final void mo6861a() {
                this.f5199a.finish();
            }
        });
    }

    @Override // bh.InterfaceC1269g0
    /* JADX INFO: renamed from: f */
    public void mo6854f(boolean z10) {
        this.f11452f0.mo6854f(z10);
    }

    /* JADX INFO: renamed from: f3 */
    public void m15115f3() {
        C9721q.m38948h("rbx.main", "Registering activity result for IdentityProtocol.");
        this.f11453g0 = mo20193h(new C6071j(), new InterfaceC5475b() { // from class: bh.d
            @Override // p143g.InterfaceC5475b
            /* JADX INFO: renamed from: a */
            public final void mo5368a(Object obj) {
                this.f5143a.m15094P2((C5474a) obj);
            }
        });
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (C1336h.m7066a().mo7189R2() && C1250b1.m6809q0()) {
            Process.killProcess(Process.myPid());
        }
    }

    @Override // p133fh.C5218b.d, com.roblox.protocols.webview.C3160a.d
    /* JADX INFO: renamed from: g */
    public void mo15116g(C1345a c1345a) {
        if (m23624l1().m23358u0() > 0) {
            ComponentCallbacksC4919q componentCallbacksC4919qM23337m0 = m23624l1().m23337m0(C1291n0.f5283j);
            if (componentCallbacksC4919qM23337m0 instanceof C2943c) {
                ((C2943c) componentCallbacksC4919qM23337m0).mo6965H3(c1345a);
            }
        }
    }

    /* JADX INFO: renamed from: h3 */
    public final boolean m15117h3() {
        int i10 = 0;
        if (m23624l1().m23300U0()) {
            return false;
        }
        int iM23358u0 = m23624l1().m23358u0();
        boolean z10 = false;
        while (i10 < iM23358u0) {
            m23624l1().m23312a1();
            i10++;
            z10 = true;
        }
        return z10;
    }

    @Override // com.roblox.client.startup.C3056c.b
    /* JADX INFO: renamed from: i */
    public void mo15118i() {
        m15052E2();
        m15133q3();
    }

    @Override // p200ik.InterfaceC6572n0
    /* JADX INFO: renamed from: i0 */
    public void mo15119i0() {
    }

    /* JADX INFO: renamed from: i3 */
    public final void m15120i3(long j10) {
        this.f11458l0.removeCallbacks(this.f11459m0);
        this.f11458l0.postDelayed(this.f11459m0, j10);
    }

    /* JADX INFO: renamed from: j3 */
    public void m15121j3(boolean z10) {
        C12612a c12612a = new C12612a(z10);
        NativeGLInterface.nativeBroadcastEventWithNamespace(c12612a.f46094a, c12612a.f46095b, c12612a.f46096c);
    }

    @Override // hk.InterfaceC6211c
    /* JADX INFO: renamed from: k */
    public void mo15122k(String str) {
        if (TextUtils.isEmpty(str)) {
            C9721q.m38942b("rbx.main", "Share data is empty");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("url");
            String string2 = jSONObject.getString("context");
            if (TextUtils.isEmpty(string)) {
                return;
            }
            C6209a.m26896c(string2, string);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.TEXT", string);
            PendingIntent broadcast = PendingIntent.getBroadcast(this, 0, new Intent(this, (Class<?>) ShareAppChosenReceiver.class), 167772160);
            m15121j3(false);
            startActivityForResult(Intent.createChooser(intent, null, broadcast.getIntentSender()), 20124);
        } catch (JSONException unused) {
            C9721q.m38942b("rbx.main", "Error parsing share data.");
        }
    }

    @Override // p200ik.InterfaceC6572n0
    /* JADX INFO: renamed from: k0 */
    public void mo15123k0() {
        C9721q.m38948h("rbx.main", "navigateToMainScreen: IsLoggedIn = " + C3862h.m19727e().m19734f());
        m15124k3();
        if (!C1326z.m6945h().m6951f().m15621i() && m15327J1() && C3862h.m19727e().m19734f()) {
            m15082H2();
        }
    }

    /* JADX INFO: renamed from: k3 */
    public final void m15124k3() {
        C9721q.m38942b("rbx.main", "setupMainTabs: tabs-loaded = " + this.f11439S);
        if (this.f11439S) {
            return;
        }
        this.f11439S = true;
        m15096Q2((!m15101T2() || C9724t.m38980k()) ? new C13856c("CUSTOM_LUAVIEW_TAG") : new C13856c("GAMES_TAG"));
        if (this.f11448b0 == null) {
            C5218b c5218b = new C5218b(this, new Handler(Looper.getMainLooper()));
            this.f11448b0 = c5218b;
            c5218b.m24232c();
        }
        if (C1250b1.m6809q0()) {
            return;
        }
        this.f11449c0 = new WebViewProtocol(this);
    }

    @Override // bh.InterfaceC1269g0
    /* JADX INFO: renamed from: l */
    public void mo6855l() {
        this.f11452f0.mo6855l();
    }

    /* JADX INFO: renamed from: l3 */
    public final boolean m15125l3() {
        return !C1250b1.m6809q0();
    }

    @Override // com.roblox.client.game.ExperienceSession.InterfaceC2968d
    /* JADX INFO: renamed from: m */
    public void mo15126m(Bundle bundle) {
        C9721q.m38948h("rbx.main", "Request to end the game. Performing app restoration.");
        if (C1336h.m7066a().mo7344n0()) {
            this.f11444X = bundle.getLong(PinShortcutHandler.EXTRA_PLACE_ID);
            this.f11445Y = bundle.getString("gameId");
        }
        C1326z.m6945h().m6951f().m15624l(null);
        m15135r3(EnumC4319u0.APP);
        AbstractC4908k0 abstractC4908k0M23624l1 = m23624l1();
        if (!m15327J1() || abstractC4908k0M23624l1.m23300U0()) {
            C9721q.m38948h("rbx.main", "Experience has been ended in the background.");
            this.f11454h0 = true;
        } else {
            C1250b1.m6759U(this).edit().putBoolean("ROBLOXCrash", true).apply();
            C4288f.m21062j().m21091z();
            C4288f.m21062j().m21064B(true);
            runOnUiThread(new Runnable() { // from class: bh.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5164a.m15092O2();
                }
            });
        }
    }

    /* JADX INFO: renamed from: m3 */
    public void m15127m3(C13856c c13856c) {
        C9721q.m38948h("rbx.main", "ANM.showFeature: " + c13856c.getName());
        m15080F2().m52447g(c13856c);
    }

    @Override // com.roblox.engine.jni.NativeGLJavaInterface.OnAppShellReloadNeededListener
    /* JADX INFO: renamed from: n */
    public void mo15128n() {
        if (isFinishing()) {
            return;
        }
        runOnUiThread(new RunnableC2913b(this));
    }

    @Override // com.roblox.engine.jni.NativeGLJavaInterface.WebViewUserAgentGetter
    /* JADX INFO: renamed from: n0 */
    public void mo15129n0() {
        if (C1336h.m7066a().mo7332l2()) {
            NativeGLInterface.setWebviewUserAgent(C6602u2.m27959c(this));
        } else {
            NativeGLInterface.setWebviewUserAgent(WebSettings.getDefaultUserAgent(this));
        }
    }

    /* JADX INFO: renamed from: n3 */
    public final void m15130n3() {
        if (C1336h.m7066a().mo7333l3() || C1336h.m7066a().mo7339m2() || C8065b.m32853b().m32855c() < C1336h.m7066a().mo7385t()) {
            return;
        }
        C5931a.m26166e().m26174i(this, this.f11444X, this.f11445Y);
    }

    @Override // com.roblox.client.game.ExperienceSession.InterfaceC2968d
    /* JADX INFO: renamed from: o0 */
    public ActivityC4929v mo15131o0() {
        return this;
    }

    @Override // com.roblox.client.AbstractActivityC2931a, p121f4.ActivityC4929v, p089e.ActivityC3984p, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        C9721q.m38942b("rbx.main", "onActivityResult: requestCode = " + i10 + " resultCode = " + i11 + " Intent data = " + intent);
        if (i10 != -1) {
            if (i10 == 20104) {
                this.f11443W = true;
                return;
            }
            if (i10 == 20110) {
                if (i11 == -1) {
                    m15102U2(intent);
                    return;
                }
                return;
            }
            if (i10 != 20115) {
                if (i10 != 20124) {
                    super.onActivityResult(i10, i11, intent);
                    return;
                }
                C6209a.m26894a();
                m15121j3(true);
                if (C1336h.m7066a().mo7298g3()) {
                    C11006a.m43341k().m43342e(intent);
                    return;
                }
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onActivityResult from FunCaptcha: code:");
            sb2.append(i11);
            sb2.append(", result:");
            sb2.append(i11 == 101 ? "success" : "dismiss");
            C9721q.m38948h("rbx.main", sb2.toString());
            C4288f.m21062j().m21063A(new C12612a(true));
            m15127m3(new C13856c("HOME_TAG"));
        }
    }

    @InterfaceC8433j(threadMode = ThreadMode.MAIN)
    public void onBackButtonNotConsumedEvent(C13264c c13264c) {
        m15114e3();
    }

    @Override // p089e.ActivityC3984p, android.app.Activity
    public void onBackPressed() {
        if (m23624l1().m23358u0() <= 0) {
            if (m15080F2().m52446f()) {
                return;
            }
            m15114e3();
            return;
        }
        ComponentCallbacksC4919q componentCallbacksC4919qM23337m0 = m23624l1().m23337m0(C1291n0.f5283j);
        if (componentCallbacksC4919qM23337m0 instanceof C2943c) {
            C2943c c2943c = (C2943c) componentCallbacksC4919qM23337m0;
            if (this.f11449c0 != null) {
                if (c2943c.m15371h3() || !c2943c.mo15368e3()) {
                    this.f11449c0.m16440t();
                    return;
                }
                return;
            }
            if (c2943c.m15371h3() || c2943c.mo15368e3()) {
                return;
            }
            m23624l1().m23312a1();
            return;
        }
        if (!(componentCallbacksC4919qM23337m0 instanceof C1328z1)) {
            if (C13865f.m52472d(this)) {
                C9721q.m38948h("rbx.main", "onBackPressed: BACK button is handled for QrCodeScanner.");
                return;
            } else {
                m23624l1().m23312a1();
                return;
            }
        }
        C1328z1 c1328z1 = (C1328z1) componentCallbacksC4919qM23337m0;
        if (c1328z1.m7014J2() || c1328z1.m7013G2()) {
            return;
        }
        m23624l1().m23312a1();
    }

    @InterfaceC8433j(threadMode = ThreadMode.MAIN)
    public void onCodeParsedFromSMS(C13271j c13271j) {
        C9721q.m38948h("rbx.main", "SMS code received.");
        C9721q.m38948h("rbx.main", "Calling IdentityProtocol to parse OTP.");
        C1326z.m6945h().m6952g().m48276o(c13271j.f48560a);
    }

    @Override // p204j.ActivityC6690b, p089e.ActivityC3984p, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C11753h.f43053a.m45545d(configuration);
        if (m15125l3()) {
            this.f11459m0.run();
        }
        SystemThemeProtocol.f12888a.m16570C();
        if (C1250b1.m6799l0()) {
            m15137z2(configuration);
        }
    }

    @Override // com.roblox.client.AbstractActivityC2931a, com.roblox.client.AbstractActivityC2942b, p121f4.ActivityC4929v, p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (!ActivitySplash.m15912r2() && !C3054a.m16094m() && bundle != null) {
            C6560k0.m27913x(bundle.getBoolean("RESTART_AFTER_PROCESS_DEATH", false));
            if (C6560k0.m27894B()) {
                C9721q.m38948h("rbx.main", "onCreate: App was previously destroyed due to process death");
                super.onCreate(bundle);
                finish();
                return;
            }
        }
        if (C1336h.m7066a().mo7183Q3()) {
            if (f11438q0) {
                f11438q0 = false;
            } else {
                C9721q.m38951k("rbx.main", "onCreate: Activity recreated");
                LoggingProtocol.m16514g("activity_recreated");
            }
        }
        if (!C9727w.m38985a(this).equals("foreground")) {
            LoggingProtocol.m16514g("background_process_detected");
        }
        LoggingProtocol.m16514g("main_activity_oncreate");
        super.onCreate(bundle);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("onCreate NativeMain. savedInstanceState is null: ");
        sb2.append(bundle == null);
        C9721q.m38948h("rbx.main", sb2.toString());
        if (this.f11450d0 == null) {
            AppHangMonitor appHangMonitor = new AppHangMonitor();
            this.f11450d0 = appHangMonitor;
            appHangMonitor.m16330c();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            LoggingProtocol.m16515h("android_thermal_throttling", ((PowerManager) getSystemService("power")).getCurrentThermalStatus() + 1000);
        }
        this.f11447a0 = C13274b.m50707f().m50714j();
        C6560k0.m27911s(this).m27925N(this);
        setContentView(C1294o0.f5330d);
        if (bundle != null) {
            this.f11443W = bundle.getBoolean("BACK_FROM_GAME");
        }
        C12880a.m49322c(this);
        if (!this.f11443W) {
            C12880a.m49324j().m49325a(C12880a.a.MAIN, bundle);
        }
        this.f11441U = findViewById(C1291n0.f5281i);
        this.f11442V = findViewById(C1291n0.f5262X);
        if (C6594s2.m27952b()) {
            this.f11442V.setBackgroundColor(-16777216);
        } else {
            ((ViewStub) findViewById(C1291n0.f5258T)).inflate();
        }
        if (C1326z.m6945h().m6951f().m15620h()) {
            this.f11442V.post(new Runnable() { // from class: bh.m
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5208a.m15087L2();
                }
            });
        } else {
            this.f11442V.setVisibility(0);
        }
        m15076C2();
        NativeGLJavaInterface.setAppShellReloadNeededListener(this);
        NativeGLJavaInterface.setWebviewUserAgentGetter(this);
        NativeGLJavaInterface.setMobileAdvertisingIdGetter(this);
        if (this.f11451e0 == null && C1336h.m7066a().mo7372r0()) {
            long jMo7134J3 = C1336h.m7066a().mo7134J3();
            C9721q.m38942b("rbx.main", "Setup mPendingPurchaseExecutor to run every " + jMo7134J3 + " seconds");
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
            this.f11451e0 = scheduledThreadPoolExecutor;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(new RunnableC2914c(), jMo7134J3, jMo7134J3, TimeUnit.SECONDS);
        }
        if (C1336h.m7066a().mo7282e2()) {
            C1326z.m6945h().m6952g().m48275n(this);
        } else {
            m15115f3();
        }
        if (C1336h.m7066a().mo7243Z1() && this.f11455i0 == null) {
            C7604i c7604i = new C7604i(new Handler(Looper.getMainLooper()));
            this.f11455i0 = c7604i;
            c7604i.m31491b();
        }
        if (C10758r.m42311k().m42332u()) {
            m15054d3();
        }
        if (C1336h.m7066a().mo7333l3()) {
            mo3649a().mo3678a(AppRatingPromptHandler.f12854a);
        }
        if (C1336h.m7066a().mo7257b1()) {
            mo3649a().mo3678a(PinShortcutHandler.INSTANCE);
        }
        if (C1336h.m7066a().mo7150L5()) {
            mo3649a().mo3678a(RecentlyPlayedWidgetHandler.INSTANCE);
        }
        if (C1336h.m7066a().mo7186R() || C1336h.m7066a().mo7307h5()) {
            mo3649a().mo3678a(DeviceDisplayHandler.INSTANCE);
        }
        AbstractC0702l abstractC0702lMo3649a = mo3649a();
        SystemThemeProtocol systemThemeProtocol = SystemThemeProtocol.f12888a;
        abstractC0702lMo3649a.mo3678a(systemThemeProtocol);
        systemThemeProtocol.m16578O(new SystemThemeProtocol.InterfaceC3190d() { // from class: bh.n
            @Override // com.roblox.universalapp.systemtheme.SystemThemeProtocol.InterfaceC3190d
            /* JADX INFO: renamed from: a */
            public final void mo6862a(String str) {
                this.f5238a.m15089M2(str);
            }
        });
        if (C1336h.m7066a().mo7285e5()) {
            final C12859m c12859m = C12859m.f47134a;
            Objects.requireNonNull(c12859m);
            systemThemeProtocol.m16575H(new SystemThemeProtocol.InterfaceC3187a() { // from class: bh.o
                @Override // com.roblox.universalapp.systemtheme.SystemThemeProtocol.InterfaceC3187a
                /* JADX INFO: renamed from: a */
                public final void mo6863a(String str) {
                    c12859m.m49234f(str);
                }
            });
        } else if (C1336h.m7066a().mo7242Z0()) {
            systemThemeProtocol.m16576K(new SystemThemeProtocol.InterfaceC3188b() { // from class: bh.c
                @Override // com.roblox.universalapp.systemtheme.SystemThemeProtocol.InterfaceC3188b
                /* JADX INFO: renamed from: a */
                public final void mo6829a(boolean z10) {
                    this.f5133a.m15091N2(z10);
                }
            });
        }
        if (C0195k.m647a()) {
            C0192h.m632r(C1248b.m6718a(new Map.Entry[]{new AbstractMap.SimpleEntry("webrtcsdk", new ExpBackOffRetryPolicy(3, 2000L))}));
            C9721q.m38948h("rbx.main", "Requesting WebRTC SDK module download immediately.");
            C0192h.m627m("webrtcsdk");
        }
        if (C9726v.m38984b()) {
            C9726v.m38983a(C0192h.f579a, "rbx.main");
            mo3649a().mo3678a(FacialAgeEstimationProtocol.INSTANCE);
        }
        if (C1336h.m7066a().mo7405v5()) {
            if (C1336h.m7066a().mo7381s2()) {
                mo3649a().mo3678a(C11005g.f40670a);
            } else {
                mo3649a().mo3678a(C11002d.f40665a);
            }
        }
        mo3649a().mo3678a(MediaPickerProtocolV2.INSTANCE);
        C1644a c1644a = new C1644a();
        this.f11461o0 = c1644a;
        c1644a.m8997d(this);
        if (this.f11456j0 == null) {
            C4294i c4294i = new C4294i(getApplicationContext());
            this.f11456j0 = c4294i;
            c4294i.m21106i();
        }
        if (this.f11457k0 == null) {
            C4279a1 c4279a1 = new C4279a1(getApplicationContext());
            this.f11457k0 = c4279a1;
            c4279a1.m21056a();
        }
        if (C1336h.m7066a().mo7244Z2()) {
            mo3649a().mo3678a(C4321v0.f17773a);
        }
        mo3649a().mo3678a(C12617b.m48252a());
        if (C1336h.m7066a().mo7352o1()) {
            mo3649a().mo3678a(ExternalIdentityHandler.INSTANCE);
        }
        if (C3862h.m19727e().m19736i()) {
            ArrayList arrayList = new ArrayList(C10758r.m42312l());
            arrayList.add(new NameValuePair("recipient_user_id", String.valueOf(C3862h.m19727e().m19735g())));
            C4258o.m20920c("androidNotificationsSettings", "onAppForeground", arrayList, true);
        }
        C3054a.m16088g(getApplicationContext());
    }

    @Override // com.roblox.client.AbstractActivityC2931a, com.roblox.client.AbstractActivityC2942b, p204j.ActivityC6690b, p121f4.ActivityC4929v, android.app.Activity
    public void onDestroy() {
        C7604i c7604i;
        if (C6560k0.m27894B()) {
            C9721q.m38948h("rbx.main", "onDestroy: App was previously destroyed due to process death");
            super.onDestroy();
            return;
        }
        C9721q.m38948h("rbx.main", "onDestroy. isFinishing = " + isFinishing());
        NativeGLJavaInterface.setAppShellReloadNeededListener(null);
        NativeGLJavaInterface.setWebviewUserAgentGetter(null);
        NativeGLJavaInterface.setMobileAdvertisingIdGetter(null);
        if (this.f11452f0.f17757a == EnumC4319u0.EXPERIENCE) {
            C1326z.m6945h().m6951f().m15619g(true);
        } else {
            m15055g3(this, isFinishing());
        }
        this.f11439S = false;
        C6560k0.m27911s(this).m27930S(this);
        C5218b c5218b = this.f11448b0;
        if (c5218b != null) {
            c5218b.m24234e();
            this.f11448b0 = null;
        }
        if (C1336h.m7066a().mo7243Z1() && (c7604i = this.f11455i0) != null) {
            c7604i.m31494e();
            this.f11455i0 = null;
        }
        this.f11461o0.m8998e();
        C4294i c4294i = this.f11456j0;
        if (c4294i != null) {
            c4294i.m21107j();
            this.f11456j0 = null;
        }
        C4279a1 c4279a1 = this.f11457k0;
        if (c4279a1 != null) {
            c4279a1.m21057b();
            this.f11457k0 = null;
        }
        super.onDestroy();
    }

    @Override // p204j.ActivityC6690b, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        return C11753h.f43053a.m45546e(keyEvent) || super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        return C11753h.f43053a.m45547f(keyEvent) || super.onKeyUp(i10, keyEvent);
    }

    @InterfaceC8433j(threadMode = ThreadMode.MAIN)
    public void onNavigateToConversationEvent(C13267f c13267f) {
        long j10 = c13267f.f48552b;
        if (j10 != -1) {
            m15107Z2(j10);
        } else {
            m15104W2(c13267f.f48551a);
        }
    }

    @InterfaceC8433j(threadMode = ThreadMode.MAIN)
    public void onNavigateToFeatureEvent(C13268g c13268g) {
        JSONObject jSONObject;
        String str;
        C9721q.m38942b("rbx.main", "NavigateToFeature: " + c13268g.f48553a);
        if ("FRIEND_FINDER_TAG".equals(c13268g.f48553a) || "UNIVERSAL_FRIENDS_TAG".equals(c13268g.f48553a)) {
            c13268g = m15081G2();
        }
        if ("PROFILE_TAG".equals(c13268g.f48553a)) {
            C1299q.m6872i(this, c13268g.f48554b, getString(C1303r0.f5394I), c13268g.f48557e, c13268g.m50699f(), true);
            return;
        }
        if ("GAME_DETAILS_TAG".equals(c13268g.f48553a)) {
            C1299q.m6868e(this, C1250b1.m6788g() + "games/" + c13268g.f48554b, C1303r0.f5500v, c13268g.f48557e, c13268g.m50699f());
            return;
        }
        if ("CUSTOM_WEBVIEW_TAG".equals(c13268g.f48553a) || "YOUTUBE_TAG".equals(c13268g.f48553a)) {
            try {
                jSONObject = new JSONObject(c13268g.m50697d());
            } catch (JSONException unused) {
                C9721q.m38951k("rbx.main", "Exception parsing data onNavigateToFeatureEvent CUSTOM_WEBVIEW_TAG");
                jSONObject = null;
            }
            if (jSONObject != null) {
                String strOptString = jSONObject.optString(Title.type);
                String strOptString2 = jSONObject.optString("url");
                if (strOptString2.isEmpty()) {
                    C9721q.m38951k("rbx.main", "URL must not be empty onNavigateToFeatureEvent CUSTOM_WEBVIEW_TAG");
                    return;
                }
                if ("YOUTUBE_TAG".equals(c13268g.f48553a) && C1250b1.m6809q0()) {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(strOptString2));
                    if (intent.resolveActivity(getPackageManager()) != null) {
                        startActivity(intent);
                        return;
                    } else {
                        C9721q.m38951k("rbx.main", "Unable to handle youtube links on Maquettes device.");
                        return;
                    }
                }
                if (!c13268g.f48557e) {
                    C1299q.m6871h(this, strOptString2, strOptString, false, true);
                    return;
                } else {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("searchParams");
                    C1299q.m6870g(this, strOptString2, strOptString, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : null);
                    return;
                }
            }
            return;
        }
        if ("SOCIAL_MEDIA_TAG".equals(c13268g.f48553a)) {
            new C13292a("rbx.main").m50773h(this, c13268g.m50697d());
            return;
        }
        if ("MY_FEED_TAG".equals(c13268g.f48553a)) {
            C1299q.m6868e(this, C1250b1.m6788g() + "feeds/inapp", C1303r0.f5388G, c13268g.f48557e, c13268g.m50699f());
            return;
        }
        if ("SEARCH_GAMES_TAG".equals(c13268g.f48553a)) {
            C1299q.m6868e(this, C1250b1.m6734H0(c13268g.f48554b), C1303r0.f5397J, c13268g.f48557e, c13268g.m50699f());
            return;
        }
        if ("GAMES_SEE_ALL_TAG".equals(c13268g.f48553a)) {
            C1299q.m6868e(this, C1250b1.m6719A(c13268g.f48554b), C1303r0.f5379D, c13268g.f48557e, c13268g.m50699f());
            return;
        }
        if ("ABUSE_REPORT_TAG".equals(c13268g.f48553a)) {
            C1299q.m6867d(this, c13268g.f48554b, c13268g.m50699f());
            return;
        }
        if (!"ANIMATED_ASSET_DETAILS_TAG".equals(c13268g.f48553a)) {
            if ("CAPTCHA_SUCCESS_TAG".equals(c13268g.f48553a)) {
                C9721q.m38948h("rbx.main", "NavigateToFeature: Received 'CAPTCHA_SUCCESS' tag. Do nothing for now.");
                return;
            }
            if ("CAPTCHA_TAG".equals(c13268g.f48553a)) {
                m15111c3(c13268g.m50697d());
                return;
            } else if ("SCAN_QR_CODE".equals(c13268g.f48553a)) {
                C13865f.m52474f(this, this.f11446Z);
                return;
            } else {
                m15053Y2(C13855b.m52451a(this, c13268g.f48553a), c13268g.f48554b);
                return;
            }
        }
        if (c13268g.f48554b != null) {
            str = C1250b1.m6788g() + "catalog/" + c13268g.f48554b;
        } else {
            str = C1250b1.m6788g() + "games/";
        }
        C1299q.m6872i(this, str, getString(C1303r0.f5406M), c13268g.f48557e, true, false);
    }

    @InterfaceC8433j
    public void onNavigateToLuaEvent(C2943c.h hVar) {
        mo15113e();
    }

    @Override // com.roblox.client.AbstractActivityC2942b, p089e.ActivityC3984p, android.app.Activity
    public void onNewIntent(Intent intent) {
        Bundle extras;
        super.onNewIntent(intent);
        if (C1336h.m7066a().mo7416x2()) {
            setIntent(intent);
            if (!intent.hasExtra("EXTRA_NOTIFICATION_LINK_ON_INTERACTION") || (extras = intent.getExtras()) == null) {
                return;
            }
            C9721q.m38948h("rbx.main", "onNewIntent: received notification intent.");
            C10758r.m42311k().m42318G(extras);
        }
    }

    @Override // com.roblox.client.AbstractActivityC2931a, com.roblox.client.AbstractActivityC2942b, p121f4.ActivityC4929v, android.app.Activity
    public void onPause() {
        super.onPause();
        C9721q.m38948h("rbx.main", "onPause");
        C11006a.m43341k().m43344m();
        C12880a.m49324j().m49326b(C12880a.a.MAIN);
        if (m15125l3()) {
            m15077D2();
        }
        if (!C1336h.m7066a().mo7334l4()) {
            C9721q.m38948h("rbx.main", "onPause: NotificationManager removerObserver");
            C3859e.m19659c().m19664g(this);
        }
        C8112c.m32953i().m32959k(this);
        C1312u0.m6898k("onAppBackground");
    }

    @Override // p121f4.ActivityC4929v, p089e.ActivityC3984p, android.app.Activity
    public void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        C1326z.m6945h().m6955k().m7489E(i10, strArr, iArr);
    }

    @Override // com.roblox.client.AbstractActivityC2931a, com.roblox.client.AbstractActivityC2942b, p121f4.ActivityC4929v, android.app.Activity
    public void onResume() {
        super.onResume();
        C9721q.m38948h("rbx.main", "onResume: IsLoggedIn = " + C3862h.m19727e().m19734f());
        C8112c.m32953i().m32958j(this);
        C13278f c13278fM50714j = C13274b.m50707f().m50714j();
        if (this.f11447a0 != c13278fM50714j) {
            this.f11447a0 = c13278fM50714j;
            C9721q.m38948h("rbx.main", "onResume: Recreating activity due to Locale change.");
            recreate();
            return;
        }
        C6560k0.m27911s(this).m27925N(this);
        if (!C1326z.m6945h().m6951f().m15621i()) {
            m15133q3();
        } else if (this.f11452f0.f17757a == EnumC4319u0.EXPERIENCE && C10758r.m42311k().m42332u()) {
            C1326z.m6945h().m6951f().m15619g(false);
        }
        if (this.f11454h0) {
            C4288f.m21062j().m21064B(true);
            this.f11454h0 = false;
        }
        if (C1250b1.m6799l0()) {
            m15137z2(getResources().getConfiguration());
        }
        C1326z.m6945h().m6955k().m7502S(this);
        C1326z.m6945h().m6955k().m7501R();
        C11006a.m43341k().m43343l(this, new Intent(this, (Class<?>) ShareAppChosenReceiver.class), 20124, new C11006a.g() { // from class: bh.i
            @Override // sm.C11006a.g
            /* JADX INFO: renamed from: a */
            public final void mo6860a(String str, String str2) {
                this.f5175a.m15109b3(str, str2);
            }
        });
        if (!C1336h.m7066a().mo7282e2()) {
            C9721q.m38948h("rbx.main", "Setting result launcher for IdentityProtocol");
            C1326z.m6945h().m6952g().m48286y(this.f11453g0);
        }
        if (C9724t.m38975f()) {
            C1326z.m6945h().m6950e().m40209x(this);
        }
    }

    @Override // com.roblox.client.AbstractActivityC2942b, p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("BACK_FROM_GAME", this.f11443W);
        super.onSaveInstanceState(bundle);
    }

    @Override // com.roblox.client.AbstractActivityC2931a, com.roblox.client.AbstractActivityC2942b, p204j.ActivityC6690b, p121f4.ActivityC4929v, android.app.Activity
    public void onStart() {
        super.onStart();
        C12880a.m49324j().m49330g();
        this.f11450d0.m16329b();
        C1267f2.f5163a = getResources().getDisplayMetrics();
        if (AbstractActivityC2931a.f11511R == 1 && this.f11452f0.f17757a == EnumC4319u0.APP) {
            NativeReportingInterface.applicationForegrounded();
        }
        if (C1336h.m7066a().mo7094D5()) {
            C9721q.m38948h("rbx.main", "onStart: App is going to foreground. setAppSuspended(false)");
            NativeReportingInterface.setAppSuspended(false);
        }
        C8426c.m34652d().m34663n(this);
        C3871h.m19797j().m19799k(C4288f.m21062j());
        C1312u0.m6909v("main");
        C12132b.m46742h().m46743e();
        if (this.f11452f0.f17757a == EnumC4319u0.EXPERIENCE) {
            C1326z.m6945h().m6951f().m15628p();
        }
        C1676a.m9114c().m9115a();
    }

    @Override // com.roblox.client.AbstractActivityC2931a, com.roblox.client.AbstractActivityC2942b, p204j.ActivityC6690b, p121f4.ActivityC4929v, android.app.Activity
    public void onStop() {
        C8426c.m34652d().m34665p(this);
        this.f11450d0.m16328a();
        if (AbstractActivityC2931a.f11511R == 1 && this.f11452f0.f17757a == EnumC4319u0.APP) {
            NativeReportingInterface.applicationBackgrounded();
        }
        if (C1336h.m7066a().mo7094D5() && this.f11452f0.f17757a == EnumC4319u0.APP) {
            C9721q.m38948h("rbx.main", "onStop: App is going to background. setAppSuspended(true)");
            NativeReportingInterface.setAppSuspended(true);
        }
        C3871h.m19797j().m19801m(C4288f.m21062j());
        C12132b.m46742h().m46744f();
        if (this.f11452f0.f17757a == EnumC4319u0.EXPERIENCE) {
            C1326z.m6945h().m6951f().m15626n();
        }
        C1676a.m9114c().m9116b();
        if (C1336h.m7066a().mo7334l4()) {
            C9721q.m38948h("rbx.main", "onStop: NotificationManager removerObserver");
            C3859e.m19659c().m19664g(this);
        }
        super.onStop();
        C9721q.m38948h("rbx.main", "onStop");
    }

    @Override // com.roblox.client.AbstractActivityC2942b, p089e.ActivityC3984p, android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        super.onTrimMemory(i10);
        if (C1336h.m7066a().mo7209U2()) {
            C4271u0.m20972s(i10);
        }
        this.f11452f0.m21217j(i10);
    }

    /* JADX INFO: renamed from: p3 */
    public final void m15132p3(String str) {
        Intent intent = new Intent(this, (Class<?>) RobloxWebActivity.class);
        intent.putExtra("URL_EXTRA", str);
        startActivity(intent);
        overridePendingTransition(C1273h0.f5171b, C1273h0.f5172c);
    }

    /* JADX INFO: renamed from: q3 */
    public final void m15133q3() {
        C9721q.m38948h("rbx.main", "startup:");
        if (C6560k0.m27911s(this).m27937v() || C3862h.m19727e().m19734f() || C3054a.m16094m() || !C9724t.m38976g()) {
            C6560k0.m27911s(this).m27928Q();
            return;
        }
        C9721q.m38945e("rbx.main", "Incomplete initialization, restarting app");
        startActivity(ActivitySplash.m15910o2(this, StartedForEnum.SHELL_PROCESS_RESTART));
        finish();
    }

    @Override // p623zh.InterfaceC13858e
    /* JADX INFO: renamed from: r */
    public ComponentCallbacksC4919q mo15134r(String str) {
        return m23624l1().m23340n0(str);
    }

    /* JADX INFO: renamed from: r3 */
    public void m15135r3(EnumC4319u0 enumC4319u0) {
        this.f11452f0.m21218k(enumC4319u0);
    }

    @Override // p623zh.InterfaceC13858e
    /* JADX INFO: renamed from: v */
    public void mo15136v(int i10, ComponentCallbacksC4919q componentCallbacksC4919q, String str) {
        if (componentCallbacksC4919q != null) {
            AbstractC4926t0 abstractC4926t0M23348r = m23624l1().m23348r();
            if (componentCallbacksC4919q.m23517p0()) {
                abstractC4926t0M23348r.mo23085t(componentCallbacksC4919q);
            } else {
                abstractC4926t0M23348r.m23599b(i10, componentCallbacksC4919q, str);
            }
            abstractC4926t0M23348r.mo23080h();
        }
    }

    /* JADX INFO: renamed from: z2 */
    public final void m15137z2(Configuration configuration) {
        SurfaceHolderCallbackC4317t0 surfaceHolderCallbackC4317t0 = this.f11452f0;
        if (surfaceHolderCallbackC4317t0 == null || surfaceHolderCallbackC4317t0.f17757a != EnumC4319u0.EXPERIENCE) {
            C1259d2.m6830a(getWindow(), configuration);
        }
    }
}
