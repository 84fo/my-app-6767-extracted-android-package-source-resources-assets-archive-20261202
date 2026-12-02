package com.roblox.client.game;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.text.InputFilter;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.core.view.C0370d1;
import androidx.core.view.C0400o0;
import androidx.core.view.WindowInsetsCompat;
import backtraceio.library.breadcrumbs.BacktraceBreadcrumbs;
import bh.C1267f2;
import bi.C1336h;
import com.roblox.client.RbxKeyboard;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.engine.jni.model.NativeTextBoxInfo;
import fi.AbstractC5220a;
import java.util.Iterator;
import java.util.List;
import p105ei.SurfaceHolderCallbackC4297j0;
import p309nh.AbstractRunnableC8717b;
import p340ok.C9721q;
import p506vk.C12120b;

/* JADX INFO: renamed from: com.roblox.client.game.b */
/* JADX INFO: loaded from: classes2.dex */
public class ViewTreeObserverOnGlobalLayoutListenerC2972b extends AbstractC5220a implements ViewTreeObserver.OnGlobalLayoutListener, ComponentCallbacks {

    /* JADX INFO: renamed from: c */
    public final boolean f11741c;

    /* JADX INFO: renamed from: d */
    public final int f11742d;

    /* JADX INFO: renamed from: e */
    public final int f11743e;

    /* JADX INFO: renamed from: f */
    public final int f11744f;

    /* JADX INFO: renamed from: g */
    public C12120b f11745g;

    /* JADX INFO: renamed from: h */
    public SurfaceHolderCallbackC4297j0 f11746h;

    /* JADX INFO: renamed from: i */
    public ExperienceSession.C2970f f11747i;

    /* JADX INFO: renamed from: j */
    public NativeTextBoxInfo f11748j;

    /* JADX INFO: renamed from: k */
    public d f11749k;

    /* JADX INFO: renamed from: l */
    public Handler f11750l;

    /* JADX INFO: renamed from: m */
    public long f11751m;

    /* JADX INFO: renamed from: n */
    public int f11752n;

    /* JADX INFO: renamed from: o */
    public int f11753o;

    /* JADX INFO: renamed from: p */
    public boolean f11754p;

    /* JADX INFO: renamed from: q */
    public boolean f11755q;

    /* JADX INFO: renamed from: r */
    public int f11756r;

    /* JADX INFO: renamed from: s */
    public int f11757s;

    /* JADX INFO: renamed from: t */
    public b f11758t;

    /* JADX INFO: renamed from: com.roblox.client.game.b$a */
    public class a extends C0370d1.b {

        /* JADX INFO: renamed from: c */
        public int f11759c;

        public a(int i10) {
            super(i10);
            this.f11759c = 0;
        }

        @Override // androidx.core.view.C0370d1.b
        /* JADX INFO: renamed from: b */
        public void mo2097b(@NonNull C0370d1 c0370d1) {
            super.mo2097b(c0370d1);
            if (!C1336h.m7066a().mo7253a5() || (c0370d1.m2090d() & WindowInsetsCompat.Type.ime()) == 0) {
                return;
            }
            ViewTreeObserverOnGlobalLayoutListenerC2972b.this.f11754p = false;
            if (ViewTreeObserverOnGlobalLayoutListenerC2972b.this.f11745g != null) {
                ViewTreeObserverOnGlobalLayoutListenerC2972b viewTreeObserverOnGlobalLayoutListenerC2972b = ViewTreeObserverOnGlobalLayoutListenerC2972b.this;
                viewTreeObserverOnGlobalLayoutListenerC2972b.m15591D(viewTreeObserverOnGlobalLayoutListenerC2972b.f11745g, ViewTreeObserverOnGlobalLayoutListenerC2972b.this.m24236g());
            }
        }

        @Override // androidx.core.view.C0370d1.b
        @NonNull
        /* JADX INFO: renamed from: d */
        public WindowInsetsCompat mo2099d(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull List<C0370d1> list) {
            C0370d1 next;
            Iterator<C0370d1> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while ((next.m2090d() & WindowInsetsCompat.Type.ime()) == 0);
            if (next != null) {
                ViewTreeObserverOnGlobalLayoutListenerC2972b viewTreeObserverOnGlobalLayoutListenerC2972b = ViewTreeObserverOnGlobalLayoutListenerC2972b.this;
                viewTreeObserverOnGlobalLayoutListenerC2972b.f11756r = this.f11759c + ((int) ((viewTreeObserverOnGlobalLayoutListenerC2972b.f11757s - this.f11759c) * next.m2089c()));
                ViewTreeObserverOnGlobalLayoutListenerC2972b viewTreeObserverOnGlobalLayoutListenerC2972b2 = ViewTreeObserverOnGlobalLayoutListenerC2972b.this;
                viewTreeObserverOnGlobalLayoutListenerC2972b2.m15607x(viewTreeObserverOnGlobalLayoutListenerC2972b2.f11756r);
            }
            return windowInsetsCompat;
        }

        @Override // androidx.core.view.C0370d1.b
        @NonNull
        /* JADX INFO: renamed from: e */
        public C0370d1.a mo2100e(@NonNull C0370d1 c0370d1, @NonNull C0370d1.a aVar) {
            if (C1336h.m7066a().mo7253a5() && (c0370d1.m2090d() & WindowInsetsCompat.Type.ime()) != 0) {
                ViewTreeObserverOnGlobalLayoutListenerC2972b.this.f11754p = true;
            }
            this.f11759c = ViewTreeObserverOnGlobalLayoutListenerC2972b.this.f11756r;
            return aVar;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.game.b$b */
    public class b extends AbstractRunnableC8717b<c> {

        /* JADX INFO: renamed from: com.roblox.client.game.b$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (ViewTreeObserverOnGlobalLayoutListenerC2972b.this.f11757s == ViewTreeObserverOnGlobalLayoutListenerC2972b.this.f11756r) {
                    C9721q.m38942b("rbx.glview.text", "Y Shift animated successfully!");
                    return;
                }
                C9721q.m38942b("rbx.glview.text", "The Y shift wasn't animated in time, force set!");
                ViewTreeObserverOnGlobalLayoutListenerC2972b viewTreeObserverOnGlobalLayoutListenerC2972b = ViewTreeObserverOnGlobalLayoutListenerC2972b.this;
                viewTreeObserverOnGlobalLayoutListenerC2972b.f11756r = viewTreeObserverOnGlobalLayoutListenerC2972b.f11757s;
                ViewTreeObserverOnGlobalLayoutListenerC2972b viewTreeObserverOnGlobalLayoutListenerC2972b2 = ViewTreeObserverOnGlobalLayoutListenerC2972b.this;
                viewTreeObserverOnGlobalLayoutListenerC2972b2.m15607x(viewTreeObserverOnGlobalLayoutListenerC2972b2.f11757s);
            }
        }

        public b(String str) {
            super(str);
        }

        @Override // p309nh.AbstractRunnableC8717b
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo15610a(c cVar) {
            ViewTreeObserverOnGlobalLayoutListenerC2972b.this.f11750l.post(new a());
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.game.b$c */
    public class c {

        /* JADX INFO: renamed from: a */
        public int f11763a;

        public c(int i10) {
            this.f11763a = i10;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.game.b$d */
    public class d extends AbstractRunnableC8717b<NativeTextBoxInfo> {

        /* JADX INFO: renamed from: com.roblox.client.game.b$d$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ NativeTextBoxInfo f11766a;

            public a(NativeTextBoxInfo nativeTextBoxInfo) {
                this.f11766a = nativeTextBoxInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                ViewTreeObserverOnGlobalLayoutListenerC2972b.this.m15609z("positioning native textbox: (" + this.f11766a.f12688x + ", " + this.f11766a.f12689y + ") align: (" + this.f11766a.xAlignment + ", " + this.f11766a.yAlignment + ")");
                ViewTreeObserverOnGlobalLayoutListenerC2972b viewTreeObserverOnGlobalLayoutListenerC2972b = ViewTreeObserverOnGlobalLayoutListenerC2972b.this;
                viewTreeObserverOnGlobalLayoutListenerC2972b.m15591D(viewTreeObserverOnGlobalLayoutListenerC2972b.f11745g, ViewTreeObserverOnGlobalLayoutListenerC2972b.this.m24236g());
                ViewTreeObserverOnGlobalLayoutListenerC2972b.this.m15601N(this.f11766a);
                ViewTreeObserverOnGlobalLayoutListenerC2972b.this.m15600M(this.f11766a);
                ViewTreeObserverOnGlobalLayoutListenerC2972b.this.f20720b.requestFocus();
            }
        }

        public d(String str) {
            super(str);
        }

        @Override // p309nh.AbstractRunnableC8717b
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo15610a(NativeTextBoxInfo nativeTextBoxInfo) {
            ViewTreeObserverOnGlobalLayoutListenerC2972b.this.f11750l.post(new a(nativeTextBoxInfo));
        }
    }

    public ViewTreeObserverOnGlobalLayoutListenerC2972b(RbxKeyboard rbxKeyboard, SurfaceHolderCallbackC4297j0 surfaceHolderCallbackC4297j0, ExperienceSession.C2970f c2970f) {
        super(rbxKeyboard);
        this.f11741c = false;
        this.f11742d = 12;
        this.f11743e = 10;
        this.f11744f = BacktraceBreadcrumbs.DEFAULT_MAX_LOG_SIZE_BYTES;
        this.f11749k = new d("rbx.glview.text");
        this.f11752n = 0;
        this.f11753o = 0;
        this.f11754p = false;
        this.f11755q = false;
        this.f11756r = 0;
        this.f11757s = 0;
        this.f11758t = new b("rbx.glview.text");
        this.f11746h = surfaceHolderCallbackC4297j0;
        this.f11747i = c2970f;
        this.f11750l = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: A */
    public final float m15588A(float f10, float f11) {
        return f10 * f11;
    }

    /* JADX INFO: renamed from: B */
    public void m15589B() {
        FrameLayout frameLayoutM21126k = this.f11746h.m21126k();
        int width = frameLayoutM21126k.getWidth();
        int height = frameLayoutM21126k.getHeight();
        m15609z("Lock screen: (" + width + ", " + height + ")");
        m15590C(frameLayoutM21126k, width, height);
    }

    /* JADX INFO: renamed from: C */
    public final void m15590C(View view, int i10, int i11) {
        boolean z10;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        boolean z11 = true;
        if (layoutParams.width != i10) {
            layoutParams.width = i10;
            z10 = true;
        } else {
            z10 = false;
        }
        if (layoutParams.height != i11) {
            layoutParams.height = i11;
        } else {
            z11 = z10;
        }
        if (z11) {
            view.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m15591D(C12120b c12120b, float f10) {
        if (c12120b.f44222e > 10) {
            NativeTextBoxInfo nativeTextBoxInfoNativeGetTextBoxInfo = NativeGLInterface.nativeGetTextBoxInfo();
            float f11 = nativeTextBoxInfoNativeGetTextBoxInfo != null ? nativeTextBoxInfoNativeGetTextBoxInfo.f12688x : 0.0f;
            float f12 = nativeTextBoxInfoNativeGetTextBoxInfo != null ? nativeTextBoxInfoNativeGetTextBoxInfo.f12689y : 0.0f;
            float f13 = nativeTextBoxInfoNativeGetTextBoxInfo != null ? nativeTextBoxInfoNativeGetTextBoxInfo.width : 0.0f;
            float f14 = nativeTextBoxInfoNativeGetTextBoxInfo != null ? nativeTextBoxInfoNativeGetTextBoxInfo.height : 0.0f;
            float f15 = nativeTextBoxInfoNativeGetTextBoxInfo != null ? nativeTextBoxInfoNativeGetTextBoxInfo.fontSize : 0.0f;
            m15609z("textbox pos/size/fontSize: (" + f11 + ", " + f12 + ", " + f13 + ", " + f14 + ", " + f15 + ")");
            float fM15588A = m15588A(f14 + f12, f10);
            float fM15588A2 = fM15588A >= ((float) c12120b.f44219b) ? c12120b.f44223f - m15588A(f12 + f15, f10) : c12120b.f44223f - fM15588A;
            float fM15588A3 = m15588A(12.0f, f10);
            int i10 = (int) (fM15588A2 - fM15588A3);
            m15609z("margin:" + fM15588A3 + " delta:" + fM15588A2 + " adjustment:" + i10);
            if (C1336h.m7066a().mo7292f4()) {
                m15597J(Math.min(0, i10));
            } else if (i10 < 0) {
                m15597J(i10);
            }
        } else if (C1336h.m7066a().mo7387t1()) {
            m15607x(0);
        }
        if (C1336h.m7066a().mo7253a5()) {
            m15592E(c12120b, f10);
        }
    }

    /* JADX INFO: renamed from: E */
    public void m15592E(C12120b c12120b, float f10) {
        float fM15593F;
        boolean z10 = c12120b.f44222e > 10;
        if (C1336h.m7066a().mo7253a5()) {
            fM15593F = m15593F(c12120b.f44223f - (this.f11754p ? 0 : this.f11756r), f10);
        } else {
            fM15593F = m15593F(c12120b.f44223f, f10);
        }
        int i10 = (int) fM15593F;
        int iM15593F = (int) m15593F(c12120b.f44218a.right, f10);
        int iM15593F2 = (int) m15593F(c12120b.f44222e, f10);
        C9721q.m38949i("rbx.glview.text", "onUpdateKeyboardSize() v:" + z10 + " x:0 y:" + i10 + " w:" + iM15593F + " h:" + iM15593F2);
        if (z10) {
            NativeGLInterface.updateKeyboardSize(true, 0, i10, iM15593F, iM15593F2);
        } else {
            NativeGLInterface.updateKeyboardSize(false, 0, i10, iM15593F, 0);
        }
    }

    /* JADX INFO: renamed from: F */
    public final float m15593F(int i10, float f10) {
        return (i10 / f10) + 0.5f;
    }

    /* JADX INFO: renamed from: G */
    public void m15594G() {
        C0400o0.m2236H0(this.f11746h.m21126k(), null);
    }

    /* JADX INFO: renamed from: H */
    public void m15595H() {
        m15590C(this.f11746h.m21126k(), -1, -1);
    }

    /* JADX INFO: renamed from: I */
    public final void m15596I(NativeTextBoxInfo nativeTextBoxInfo) {
        if (nativeTextBoxInfo != null) {
            this.f11749k.m35723e(nativeTextBoxInfo, C1336h.m7066a().mo7129I5());
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m15597J(int i10) {
        this.f11758t.m35723e(new c(i10), C1336h.m7066a().mo7394u1());
        this.f11757s = i10;
    }

    /* JADX INFO: renamed from: K */
    public void m15598K(long j10) {
        this.f11751m = j10;
    }

    /* JADX INFO: renamed from: L */
    public final void m15599L(float f10, float f11, float f12, float f13) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f20720b.getLayoutParams();
        float fM24236g = m24236g();
        float fM15588A = m15588A(f10, fM24236g);
        float fM15588A2 = m15588A(f11, fM24236g);
        float fM15588A3 = m15588A(f12, fM24236g);
        float fM15588A4 = m15588A(f13, fM24236g);
        layoutParams.topMargin = (int) fM15588A2;
        layoutParams.width = (int) fM15588A3;
        layoutParams.height = (int) fM15588A4;
        layoutParams.leftMargin = (int) fM15588A;
        this.f20720b.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: M */
    public final void m15600M(NativeTextBoxInfo nativeTextBoxInfo) {
        m15599L(nativeTextBoxInfo.f12688x, nativeTextBoxInfo.f12689y, nativeTextBoxInfo.width, nativeTextBoxInfo.height);
        float fM24236g = m24236g();
        this.f20720b.setPadding((int) m15588A(nativeTextBoxInfo.paddingLeft, fM24236g), (int) m15588A(nativeTextBoxInfo.paddingTop, fM24236g), (int) m15588A(nativeTextBoxInfo.paddingRight, fM24236g), (int) m15588A(nativeTextBoxInfo.paddingBottom, fM24236g));
    }

    /* JADX INFO: renamed from: N */
    public final void m15601N(NativeTextBoxInfo nativeTextBoxInfo) {
        if (nativeTextBoxInfo != null) {
            this.f20720b.m15175l(nativeTextBoxInfo);
            this.f20720b.m15176m(nativeTextBoxInfo.font, nativeTextBoxInfo.fontSize, m24236g());
        }
    }

    @Override // p105ei.InterfaceC4325x0
    /* JADX INFO: renamed from: a */
    public void mo15602a() {
        if (C1336h.m7066a().mo7387t1()) {
            C9721q.m38942b("rbx.glview.text", "hideKeyboard()");
        }
        m15597J(0);
        this.f20720b.m15168e();
        this.f11748j = null;
    }

    @Override // p105ei.InterfaceC4325x0
    /* JADX INFO: renamed from: b */
    public void mo15603b(long j10, boolean z10, String str, NativeTextBoxInfo nativeTextBoxInfo) {
        this.f11748j = nativeTextBoxInfo;
        m15589B();
        C9721q.m38942b("rbx.glview.text", "showKeyboard() " + str);
        this.f20720b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(BacktraceBreadcrumbs.DEFAULT_MAX_LOG_SIZE_BYTES)});
        this.f20720b.setCurrentTextBox(j10);
        if (C1336h.m7066a().mo7133J2()) {
            this.f20720b.m15172i(nativeTextBoxInfo, str);
        }
        this.f20720b.setText(str);
        if (z10) {
            NativeTextBoxInfo nativeTextBoxInfo2 = this.f11748j;
            if (nativeTextBoxInfo2 != null) {
                m15599L(0.0f, -150.0f, nativeTextBoxInfo2.width, nativeTextBoxInfo2.height);
            } else {
                m15599L(0.0f, -150.0f, -1.0f, 10.0f);
            }
            m15596I(this.f11748j);
        }
        this.f20720b.setVisibility(0);
        this.f20720b.requestFocus();
        if (!C1336h.m7066a().mo7309i0() || nativeTextBoxInfo == null || nativeTextBoxInfo.editable) {
            C1267f2.m6851k(this.f20720b, 2);
        }
        RbxKeyboard rbxKeyboard = this.f20720b;
        rbxKeyboard.setSelection(rbxKeyboard.getText().length());
        m24239j();
    }

    @Override // p105ei.InterfaceC4325x0
    /* JADX INFO: renamed from: c */
    public void mo15604c() {
        NativeTextBoxInfo nativeTextBoxInfoNativeGetTextBoxInfo = NativeGLInterface.nativeGetTextBoxInfo();
        if (nativeTextBoxInfoNativeGetTextBoxInfo != null) {
            C9721q.m38942b("rbx.glview.text", "onLuaTextBoxPropertyChanged() x:" + nativeTextBoxInfoNativeGetTextBoxInfo.f12688x + " y:" + nativeTextBoxInfoNativeGetTextBoxInfo.f12689y + " width:" + nativeTextBoxInfoNativeGetTextBoxInfo.width + " height:" + nativeTextBoxInfoNativeGetTextBoxInfo.height + " fontSize:" + nativeTextBoxInfoNativeGetTextBoxInfo.fontSize);
            m15596I(nativeTextBoxInfoNativeGetTextBoxInfo);
        }
        this.f11748j = nativeTextBoxInfoNativeGetTextBoxInfo;
    }

    @Override // p105ei.InterfaceC4325x0
    /* JADX INFO: renamed from: d */
    public void mo15605d(String str) {
        m24238i(str);
    }

    @Override // p105ei.InterfaceC4325x0
    /* JADX INFO: renamed from: e */
    public void mo15606e() {
        RbxKeyboard rbxKeyboard = this.f20720b;
        if (rbxKeyboard != null) {
            rbxKeyboard.m15171h();
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        C9721q.m38948h("rbx.glview.text", "Configuration change detected");
        m15595H();
        if (!C1336h.m7066a().mo7387t1()) {
            NativeGLInterface.nativeReleaseFocus(m24237h());
            mo15602a();
        } else {
            this.f11752n = this.f11746h.m21133r().getWidth();
            this.f11753o = this.f11746h.m21133r().getHeight();
            m15607x(0);
            this.f11756r = 0;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        C12120b c12120bM15561a = this.f11747i.m15561a();
        if (c12120bM15561a == null) {
            return;
        }
        C12120b c12120b = this.f11745g;
        if (c12120b == null || !c12120b.equals(c12120bM15561a)) {
            this.f11745g = c12120bM15561a;
            if (C1336h.m7066a().mo7387t1()) {
                C9721q.m38942b("rbx.glview.text", "onGlobalLayout()");
                InputMethodManager inputMethodManager = (InputMethodManager) m24235f().getSystemService("input_method");
                if (inputMethodManager != null && inputMethodManager.isAcceptingText()) {
                    FrameLayout frameLayoutM21126k = this.f11746h.m21126k();
                    int width = frameLayoutM21126k.getWidth();
                    int height = frameLayoutM21126k.getHeight();
                    if (width != this.f11752n || height != this.f11753o) {
                        this.f11752n = width;
                        this.f11753o = height;
                        m15589B();
                    }
                }
            }
            C9721q.m38942b("rbx.glview.text", String.format("Keyboard height: %d", Integer.valueOf(c12120bM15561a.f44222e)));
            boolean z10 = this.f11755q;
            boolean z11 = c12120bM15561a.f44222e > 10;
            this.f11755q = z11;
            if (z10 && !z11) {
                C9721q.m38942b("rbx.glview.text", "Remove view shift on keyboard close");
                m15597J(0);
            }
            float fM24236g = m24236g();
            m15591D(c12120bM15561a, fM24236g);
            if (C1336h.m7066a().mo7253a5()) {
                return;
            }
            m15592E(c12120bM15561a, fM24236g);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    /* JADX INFO: renamed from: x */
    public void m15607x(int i10) {
        FrameLayout frameLayoutM21126k = this.f11746h.m21126k();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayoutM21126k.getLayoutParams();
        if (layoutParams.topMargin != i10) {
            layoutParams.topMargin = i10;
            frameLayoutM21126k.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m15608y() {
        C0400o0.m2236H0(this.f11746h.m21126k(), new a(1));
    }

    /* JADX INFO: renamed from: z */
    public final void m15609z(String str) {
    }
}
