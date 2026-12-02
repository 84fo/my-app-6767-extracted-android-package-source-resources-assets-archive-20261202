package p204j;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.C0225c;
import androidx.appcompat.view.menu.C0227e;
import androidx.appcompat.view.menu.InterfaceC0231i;
import androidx.appcompat.view.menu.InterfaceC0232j;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.core.view.C0361a1;
import androidx.core.view.C0392l;
import androidx.core.view.C0395m;
import androidx.core.view.C0400o0;
import androidx.core.view.C0420y0;
import androidx.core.view.InterfaceC0419y;
import androidx.core.view.WindowInsetsCompat;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0716s;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import p065d3.C3551h;
import p183i.C6366a;
import p183i.C6368c;
import p183i.C6371f;
import p183i.C6372g;
import p183i.C6374i;
import p183i.C6375j;
import p232k.C6936a;
import p235k2.C6947b;
import p235k2.C6954i;
import p261l2.C7418b;
import p299n2.C8591h;
import p319o.AbstractC9063b;
import p319o.C9065d;
import p319o.C9066e;
import p319o.C9067f;
import p319o.C9068g;
import p319o.WindowCallbackC9070i;
import p371q.C10154b1;
import p371q.C10169g1;
import p371q.C10172h1;
import p371q.C10178k;
import p371q.InterfaceC10165f0;
import p467u2.C11587j;
import p519w1.C12405j;

/* JADX INFO: renamed from: j.g */
/* JADX INFO: loaded from: classes.dex */
public class LayoutInflaterFactory2C6695g extends AbstractC6693e implements C0227e.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: j0 */
    public static final C12405j<String, Integer> f25707j0 = new C12405j<>();

    /* JADX INFO: renamed from: k0 */
    public static final boolean f25708k0 = false;

    /* JADX INFO: renamed from: l0 */
    public static final int[] f25709l0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: m0 */
    public static final boolean f25710m0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: A */
    public boolean f25711A;

    /* JADX INFO: renamed from: B */
    public ViewGroup f25712B;

    /* JADX INFO: renamed from: C */
    public TextView f25713C;

    /* JADX INFO: renamed from: D */
    public View f25714D;

    /* JADX INFO: renamed from: E */
    public boolean f25715E;

    /* JADX INFO: renamed from: F */
    public boolean f25716F;

    /* JADX INFO: renamed from: G */
    public boolean f25717G;

    /* JADX INFO: renamed from: H */
    public boolean f25718H;

    /* JADX INFO: renamed from: I */
    public boolean f25719I;

    /* JADX INFO: renamed from: J */
    public boolean f25720J;

    /* JADX INFO: renamed from: K */
    public boolean f25721K;

    /* JADX INFO: renamed from: L */
    public boolean f25722L;

    /* JADX INFO: renamed from: M */
    public q[] f25723M;

    /* JADX INFO: renamed from: N */
    public q f25724N;

    /* JADX INFO: renamed from: O */
    public boolean f25725O;

    /* JADX INFO: renamed from: P */
    public boolean f25726P;

    /* JADX INFO: renamed from: Q */
    public boolean f25727Q;

    /* JADX INFO: renamed from: R */
    public boolean f25728R;

    /* JADX INFO: renamed from: S */
    public Configuration f25729S;

    /* JADX INFO: renamed from: T */
    public int f25730T;

    /* JADX INFO: renamed from: U */
    public int f25731U;

    /* JADX INFO: renamed from: V */
    public int f25732V;

    /* JADX INFO: renamed from: W */
    public boolean f25733W;

    /* JADX INFO: renamed from: X */
    public n f25734X;

    /* JADX INFO: renamed from: Y */
    public n f25735Y;

    /* JADX INFO: renamed from: Z */
    public boolean f25736Z;

    /* JADX INFO: renamed from: a0 */
    public int f25737a0;

    /* JADX INFO: renamed from: b0 */
    public final Runnable f25738b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f25739c0;

    /* JADX INFO: renamed from: d0 */
    public Rect f25740d0;

    /* JADX INFO: renamed from: e0 */
    public Rect f25741e0;

    /* JADX INFO: renamed from: f0 */
    public C6702n f25742f0;

    /* JADX INFO: renamed from: g0 */
    public C6704p f25743g0;

    /* JADX INFO: renamed from: h0 */
    public OnBackInvokedDispatcher f25744h0;

    /* JADX INFO: renamed from: i0 */
    public OnBackInvokedCallback f25745i0;

    /* JADX INFO: renamed from: j */
    public final Object f25746j;

    /* JADX INFO: renamed from: k */
    public final Context f25747k;

    /* JADX INFO: renamed from: l */
    public Window f25748l;

    /* JADX INFO: renamed from: m */
    public l f25749m;

    /* JADX INFO: renamed from: n */
    public final InterfaceC6691c f25750n;

    /* JADX INFO: renamed from: o */
    public AbstractC6689a f25751o;

    /* JADX INFO: renamed from: p */
    public MenuInflater f25752p;

    /* JADX INFO: renamed from: q */
    public CharSequence f25753q;

    /* JADX INFO: renamed from: r */
    public InterfaceC10165f0 f25754r;

    /* JADX INFO: renamed from: s */
    public f f25755s;

    /* JADX INFO: renamed from: t */
    public r f25756t;

    /* JADX INFO: renamed from: u */
    public AbstractC9063b f25757u;

    /* JADX INFO: renamed from: v */
    public ActionBarContextView f25758v;

    /* JADX INFO: renamed from: w */
    public PopupWindow f25759w;

    /* JADX INFO: renamed from: x */
    public Runnable f25760x;

    /* JADX INFO: renamed from: y */
    public C0420y0 f25761y;

    /* JADX INFO: renamed from: z */
    public boolean f25762z;

    /* JADX INFO: renamed from: j.g$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LayoutInflaterFactory2C6695g layoutInflaterFactory2C6695g = LayoutInflaterFactory2C6695g.this;
            if ((layoutInflaterFactory2C6695g.f25737a0 & 1) != 0) {
                layoutInflaterFactory2C6695g.m28405f0(0);
            }
            LayoutInflaterFactory2C6695g layoutInflaterFactory2C6695g2 = LayoutInflaterFactory2C6695g.this;
            if ((layoutInflaterFactory2C6695g2.f25737a0 & Barcode.FORMAT_AZTEC) != 0) {
                layoutInflaterFactory2C6695g2.m28405f0(108);
            }
            LayoutInflaterFactory2C6695g layoutInflaterFactory2C6695g3 = LayoutInflaterFactory2C6695g.this;
            layoutInflaterFactory2C6695g3.f25736Z = false;
            layoutInflaterFactory2C6695g3.f25737a0 = 0;
        }
    }

    /* JADX INFO: renamed from: j.g$b */
    public class b implements InterfaceC0419y {
        public b() {
        }

        @Override // androidx.core.view.InterfaceC0419y
        /* JADX INFO: renamed from: J */
        public WindowInsetsCompat mo1838J(View view, WindowInsetsCompat windowInsetsCompat) {
            int systemWindowInsetTop = windowInsetsCompat.getSystemWindowInsetTop();
            int iM28401c1 = LayoutInflaterFactory2C6695g.this.m28401c1(windowInsetsCompat, null);
            if (systemWindowInsetTop != iM28401c1) {
                windowInsetsCompat = windowInsetsCompat.replaceSystemWindowInsets(windowInsetsCompat.getSystemWindowInsetLeft(), iM28401c1, windowInsetsCompat.getSystemWindowInsetRight(), windowInsetsCompat.getSystemWindowInsetBottom());
            }
            return C0400o0.m2256Y(view, windowInsetsCompat);
        }
    }

    /* JADX INFO: renamed from: j.g$c */
    public class c implements ContentFrameLayout.InterfaceC0255a {
        public c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.InterfaceC0255a
        /* JADX INFO: renamed from: a */
        public void mo1059a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.InterfaceC0255a
        public void onDetachedFromWindow() {
            LayoutInflaterFactory2C6695g.this.m28402d0();
        }
    }

    /* JADX INFO: renamed from: j.g$d */
    public class d implements Runnable {

        /* JADX INFO: renamed from: j.g$d$a */
        public class a extends C0361a1 {
            public a() {
            }

            @Override // androidx.core.view.InterfaceC0422z0
            /* JADX INFO: renamed from: b */
            public void mo1274b(View view) {
                LayoutInflaterFactory2C6695g.this.f25758v.setAlpha(1.0f);
                LayoutInflaterFactory2C6695g.this.f25761y.m2473g(null);
                LayoutInflaterFactory2C6695g.this.f25761y = null;
            }

            @Override // androidx.core.view.C0361a1, androidx.core.view.InterfaceC0422z0
            /* JADX INFO: renamed from: c */
            public void mo1275c(View view) {
                LayoutInflaterFactory2C6695g.this.f25758v.setVisibility(0);
            }
        }

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LayoutInflaterFactory2C6695g layoutInflaterFactory2C6695g = LayoutInflaterFactory2C6695g.this;
            layoutInflaterFactory2C6695g.f25759w.showAtLocation(layoutInflaterFactory2C6695g.f25758v, 55, 0, 0);
            LayoutInflaterFactory2C6695g.this.m28406g0();
            if (!LayoutInflaterFactory2C6695g.this.m28379R0()) {
                LayoutInflaterFactory2C6695g.this.f25758v.setAlpha(1.0f);
                LayoutInflaterFactory2C6695g.this.f25758v.setVisibility(0);
            } else {
                LayoutInflaterFactory2C6695g.this.f25758v.setAlpha(0.0f);
                LayoutInflaterFactory2C6695g layoutInflaterFactory2C6695g2 = LayoutInflaterFactory2C6695g.this;
                layoutInflaterFactory2C6695g2.f25761y = C0400o0.m2266e(layoutInflaterFactory2C6695g2.f25758v).m2468b(1.0f);
                LayoutInflaterFactory2C6695g.this.f25761y.m2473g(new a());
            }
        }
    }

    /* JADX INFO: renamed from: j.g$e */
    public class e extends C0361a1 {
        public e() {
        }

        @Override // androidx.core.view.InterfaceC0422z0
        /* JADX INFO: renamed from: b */
        public void mo1274b(View view) {
            LayoutInflaterFactory2C6695g.this.f25758v.setAlpha(1.0f);
            LayoutInflaterFactory2C6695g.this.f25761y.m2473g(null);
            LayoutInflaterFactory2C6695g.this.f25761y = null;
        }

        @Override // androidx.core.view.C0361a1, androidx.core.view.InterfaceC0422z0
        /* JADX INFO: renamed from: c */
        public void mo1275c(View view) {
            LayoutInflaterFactory2C6695g.this.f25758v.setVisibility(0);
            if (LayoutInflaterFactory2C6695g.this.f25758v.getParent() instanceof View) {
                C0400o0.m2277j0((View) LayoutInflaterFactory2C6695g.this.f25758v.getParent());
            }
        }
    }

    /* JADX INFO: renamed from: j.g$f */
    public final class f implements InterfaceC0231i.a {
        public f() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0231i.a
        /* JADX INFO: renamed from: b */
        public void mo926b(@NonNull C0227e c0227e, boolean z10) {
            LayoutInflaterFactory2C6695g.this.m28388W(c0227e);
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0231i.a
        /* JADX INFO: renamed from: c */
        public boolean mo927c(@NonNull C0227e c0227e) {
            Window.Callback callbackM28417s0 = LayoutInflaterFactory2C6695g.this.m28417s0();
            if (callbackM28417s0 == null) {
                return true;
            }
            callbackM28417s0.onMenuOpened(108, c0227e);
            return true;
        }
    }

    /* JADX INFO: renamed from: j.g$g */
    public class g implements AbstractC9063b.a {

        /* JADX INFO: renamed from: a */
        public AbstractC9063b.a f25770a;

        /* JADX INFO: renamed from: j.g$g$a */
        public class a extends C0361a1 {
            public a() {
            }

            @Override // androidx.core.view.InterfaceC0422z0
            /* JADX INFO: renamed from: b */
            public void mo1274b(View view) {
                LayoutInflaterFactory2C6695g.this.f25758v.setVisibility(8);
                LayoutInflaterFactory2C6695g layoutInflaterFactory2C6695g = LayoutInflaterFactory2C6695g.this;
                PopupWindow popupWindow = layoutInflaterFactory2C6695g.f25759w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (layoutInflaterFactory2C6695g.f25758v.getParent() instanceof View) {
                    C0400o0.m2277j0((View) LayoutInflaterFactory2C6695g.this.f25758v.getParent());
                }
                LayoutInflaterFactory2C6695g.this.f25758v.m981k();
                LayoutInflaterFactory2C6695g.this.f25761y.m2473g(null);
                LayoutInflaterFactory2C6695g layoutInflaterFactory2C6695g2 = LayoutInflaterFactory2C6695g.this;
                layoutInflaterFactory2C6695g2.f25761y = null;
                C0400o0.m2277j0(layoutInflaterFactory2C6695g2.f25712B);
            }
        }

        public g(AbstractC9063b.a aVar) {
            this.f25770a = aVar;
        }

        @Override // p319o.AbstractC9063b.a
        /* JADX INFO: renamed from: a */
        public boolean mo28425a(AbstractC9063b abstractC9063b, Menu menu) {
            return this.f25770a.mo28425a(abstractC9063b, menu);
        }

        @Override // p319o.AbstractC9063b.a
        /* JADX INFO: renamed from: b */
        public void mo28426b(AbstractC9063b abstractC9063b) {
            this.f25770a.mo28426b(abstractC9063b);
            LayoutInflaterFactory2C6695g layoutInflaterFactory2C6695g = LayoutInflaterFactory2C6695g.this;
            if (layoutInflaterFactory2C6695g.f25759w != null) {
                layoutInflaterFactory2C6695g.f25748l.getDecorView().removeCallbacks(LayoutInflaterFactory2C6695g.this.f25760x);
            }
            LayoutInflaterFactory2C6695g layoutInflaterFactory2C6695g2 = LayoutInflaterFactory2C6695g.this;
            if (layoutInflaterFactory2C6695g2.f25758v != null) {
                layoutInflaterFactory2C6695g2.m28406g0();
                LayoutInflaterFactory2C6695g layoutInflaterFactory2C6695g3 = LayoutInflaterFactory2C6695g.this;
                layoutInflaterFactory2C6695g3.f25761y = C0400o0.m2266e(layoutInflaterFactory2C6695g3.f25758v).m2468b(0.0f);
                LayoutInflaterFactory2C6695g.this.f25761y.m2473g(new a());
            }
            LayoutInflaterFactory2C6695g layoutInflaterFactory2C6695g4 = LayoutInflaterFactory2C6695g.this;
            InterfaceC6691c interfaceC6691c = layoutInflaterFactory2C6695g4.f25750n;
            if (interfaceC6691c != null) {
                interfaceC6691c.mo28302L(layoutInflaterFactory2C6695g4.f25757u);
            }
            LayoutInflaterFactory2C6695g layoutInflaterFactory2C6695g5 = LayoutInflaterFactory2C6695g.this;
            layoutInflaterFactory2C6695g5.f25757u = null;
            C0400o0.m2277j0(layoutInflaterFactory2C6695g5.f25712B);
            LayoutInflaterFactory2C6695g.this.m28397a1();
        }

        @Override // p319o.AbstractC9063b.a
        /* JADX INFO: renamed from: c */
        public boolean mo28427c(AbstractC9063b abstractC9063b, MenuItem menuItem) {
            return this.f25770a.mo28427c(abstractC9063b, menuItem);
        }

        @Override // p319o.AbstractC9063b.a
        /* JADX INFO: renamed from: d */
        public boolean mo28428d(AbstractC9063b abstractC9063b, Menu menu) {
            C0400o0.m2277j0(LayoutInflaterFactory2C6695g.this.f25712B);
            return this.f25770a.mo28428d(abstractC9063b, menu);
        }
    }

    /* JADX INFO: renamed from: j.g$h */
    public static class h {
        /* JADX INFO: renamed from: a */
        public static boolean m28429a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        /* JADX INFO: renamed from: b */
        public static String m28430b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* JADX INFO: renamed from: j.g$i */
    public static class i {
        /* JADX INFO: renamed from: a */
        public static void m28431a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        /* JADX INFO: renamed from: b */
        public static C11587j m28432b(Configuration configuration) {
            return C11587j.m44990b(configuration.getLocales().toLanguageTags());
        }

        /* JADX INFO: renamed from: c */
        public static void m28433c(C11587j c11587j) {
            LocaleList.setDefault(LocaleList.forLanguageTags(c11587j.m44996g()));
        }

        /* JADX INFO: renamed from: d */
        public static void m28434d(Configuration configuration, C11587j c11587j) {
            configuration.setLocales(LocaleList.forLanguageTags(c11587j.m44996g()));
        }
    }

    /* JADX INFO: renamed from: j.g$j */
    public static class j {
        /* JADX INFO: renamed from: a */
        public static void m28435a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            int i10 = configuration.colorMode & 3;
            int i11 = configuration2.colorMode;
            if (i10 != (i11 & 3)) {
                configuration3.colorMode |= i11 & 3;
            }
            int i12 = configuration.colorMode & 12;
            int i13 = configuration2.colorMode;
            if (i12 != (i13 & 12)) {
                configuration3.colorMode |= i13 & 12;
            }
        }
    }

    /* JADX INFO: renamed from: j.g$k */
    public static class k {
        /* JADX INFO: renamed from: a */
        public static OnBackInvokedDispatcher m28436a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        /* JADX INFO: renamed from: b */
        public static OnBackInvokedCallback m28437b(Object obj, final LayoutInflaterFactory2C6695g layoutInflaterFactory2C6695g) {
            Objects.requireNonNull(layoutInflaterFactory2C6695g);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: j.j
                public final void onBackInvoked() {
                    layoutInflaterFactory2C6695g.m28358A0();
                }
            };
            C6697i.m28454a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        /* JADX INFO: renamed from: c */
        public static void m28438c(Object obj, Object obj2) {
            C6697i.m28454a(obj).unregisterOnBackInvokedCallback(C6696h.m28453a(obj2));
        }
    }

    /* JADX INFO: renamed from: j.g$l */
    public class l extends WindowCallbackC9070i {

        /* JADX INFO: renamed from: b */
        public boolean f25773b;

        /* JADX INFO: renamed from: c */
        public boolean f25774c;

        /* JADX INFO: renamed from: d */
        public boolean f25775d;

        public l(Window.Callback callback) {
            super(callback);
        }

        /* JADX INFO: renamed from: b */
        public boolean m28439b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f25774c = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f25774c = false;
            }
        }

        /* JADX INFO: renamed from: c */
        public void m28440c(Window.Callback callback) {
            try {
                this.f25773b = true;
                callback.onContentChanged();
            } finally {
                this.f25773b = false;
            }
        }

        /* JADX INFO: renamed from: d */
        public void m28441d(Window.Callback callback, int i10, Menu menu) {
            try {
                this.f25775d = true;
                callback.onPanelClosed(i10, menu);
            } finally {
                this.f25775d = false;
            }
        }

        @Override // p319o.WindowCallbackC9070i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.f25774c) {
                return m37083a().dispatchKeyEvent(keyEvent);
            }
            return LayoutInflaterFactory2C6695g.this.m28404e0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // p319o.WindowCallbackC9070i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || LayoutInflaterFactory2C6695g.this.m28361D0(keyEvent.getKeyCode(), keyEvent);
        }

        /* JADX INFO: renamed from: e */
        public final ActionMode m28442e(ActionMode.Callback callback) {
            C9067f.a aVar = new C9067f.a(LayoutInflaterFactory2C6695g.this.f25747k, callback);
            AbstractC9063b abstractC9063bM28385U0 = LayoutInflaterFactory2C6695g.this.m28385U0(aVar);
            if (abstractC9063bM28385U0 != null) {
                return aVar.m37060e(abstractC9063bM28385U0);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f25773b) {
                m37083a().onContentChanged();
            }
        }

        @Override // p319o.WindowCallbackC9070i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i10, Menu menu) {
            if (i10 != 0 || (menu instanceof C0227e)) {
                return super.onCreatePanelMenu(i10, menu);
            }
            return false;
        }

        @Override // p319o.WindowCallbackC9070i, android.view.Window.Callback
        public View onCreatePanelView(int i10) {
            return super.onCreatePanelView(i10);
        }

        @Override // p319o.WindowCallbackC9070i, android.view.Window.Callback
        public boolean onMenuOpened(int i10, Menu menu) {
            super.onMenuOpened(i10, menu);
            LayoutInflaterFactory2C6695g.this.m28364G0(i10);
            return true;
        }

        @Override // p319o.WindowCallbackC9070i, android.view.Window.Callback
        public void onPanelClosed(int i10, Menu menu) {
            if (this.f25775d) {
                m37083a().onPanelClosed(i10, menu);
            } else {
                super.onPanelClosed(i10, menu);
                LayoutInflaterFactory2C6695g.this.m28365H0(i10);
            }
        }

        @Override // p319o.WindowCallbackC9070i, android.view.Window.Callback
        public boolean onPreparePanel(int i10, View view, Menu menu) {
            C0227e c0227e = menu instanceof C0227e ? (C0227e) menu : null;
            if (i10 == 0 && c0227e == null) {
                return false;
            }
            if (c0227e != null) {
                c0227e.m896b0(true);
            }
            boolean zOnPreparePanel = super.onPreparePanel(i10, view, menu);
            if (c0227e != null) {
                c0227e.m896b0(false);
            }
            return zOnPreparePanel;
        }

        @Override // p319o.WindowCallbackC9070i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i10) {
            C0227e c0227e;
            q qVarM28415q0 = LayoutInflaterFactory2C6695g.this.m28415q0(0, true);
            if (qVarM28415q0 == null || (c0227e = qVarM28415q0.f25794j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i10);
            } else {
                super.onProvideKeyboardShortcuts(list, c0227e, i10);
            }
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // p319o.WindowCallbackC9070i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
            return (LayoutInflaterFactory2C6695g.this.m28423y0() && i10 == 0) ? m28442e(callback) : super.onWindowStartingActionMode(callback, i10);
        }
    }

    /* JADX INFO: renamed from: j.g$m */
    public class m extends n {

        /* JADX INFO: renamed from: c */
        public final PowerManager f25777c;

        public m(Context context) {
            super();
            this.f25777c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // p204j.LayoutInflaterFactory2C6695g.n
        /* JADX INFO: renamed from: b */
        public IntentFilter mo28443b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // p204j.LayoutInflaterFactory2C6695g.n
        /* JADX INFO: renamed from: c */
        public int mo28444c() {
            return h.m28429a(this.f25777c) ? 2 : 1;
        }

        @Override // p204j.LayoutInflaterFactory2C6695g.n
        /* JADX INFO: renamed from: d */
        public void mo28445d() {
            LayoutInflaterFactory2C6695g.this.m28376Q();
        }
    }

    /* JADX INFO: renamed from: j.g$n */
    public abstract class n {

        /* JADX INFO: renamed from: a */
        public BroadcastReceiver f25779a;

        /* JADX INFO: renamed from: j.g$n$a */
        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                n.this.mo28445d();
            }
        }

        public n() {
        }

        /* JADX INFO: renamed from: a */
        public void m28446a() {
            BroadcastReceiver broadcastReceiver = this.f25779a;
            if (broadcastReceiver != null) {
                try {
                    LayoutInflaterFactory2C6695g.this.f25747k.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f25779a = null;
            }
        }

        /* JADX INFO: renamed from: b */
        public abstract IntentFilter mo28443b();

        /* JADX INFO: renamed from: c */
        public abstract int mo28444c();

        /* JADX INFO: renamed from: d */
        public abstract void mo28445d();

        /* JADX INFO: renamed from: e */
        public void m28447e() {
            m28446a();
            IntentFilter intentFilterMo28443b = mo28443b();
            if (intentFilterMo28443b == null || intentFilterMo28443b.countActions() == 0) {
                return;
            }
            if (this.f25779a == null) {
                this.f25779a = new a();
            }
            LayoutInflaterFactory2C6695g.this.f25747k.registerReceiver(this.f25779a, intentFilterMo28443b);
        }
    }

    /* JADX INFO: renamed from: j.g$o */
    public class o extends n {

        /* JADX INFO: renamed from: c */
        public final C6707s f25782c;

        public o(C6707s c6707s) {
            super();
            this.f25782c = c6707s;
        }

        @Override // p204j.LayoutInflaterFactory2C6695g.n
        /* JADX INFO: renamed from: b */
        public IntentFilter mo28443b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // p204j.LayoutInflaterFactory2C6695g.n
        /* JADX INFO: renamed from: c */
        public int mo28444c() {
            return this.f25782c.m28490d() ? 2 : 1;
        }

        @Override // p204j.LayoutInflaterFactory2C6695g.n
        /* JADX INFO: renamed from: d */
        public void mo28445d() {
            LayoutInflaterFactory2C6695g.this.m28376Q();
        }
    }

    /* JADX INFO: renamed from: j.g$p */
    public class p extends ContentFrameLayout {
        public p(Context context) {
            super(context);
        }

        /* JADX INFO: renamed from: b */
        public final boolean m28448b(int i10, int i11) {
            return i10 < -5 || i11 < -5 || i10 > getWidth() + 5 || i11 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return LayoutInflaterFactory2C6695g.this.m28404e0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !m28448b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            LayoutInflaterFactory2C6695g.this.m28392Y(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i10) {
            setBackgroundDrawable(C6936a.m29095b(getContext(), i10));
        }
    }

    /* JADX INFO: renamed from: j.g$q */
    public static final class q {

        /* JADX INFO: renamed from: a */
        public int f25785a;

        /* JADX INFO: renamed from: b */
        public int f25786b;

        /* JADX INFO: renamed from: c */
        public int f25787c;

        /* JADX INFO: renamed from: d */
        public int f25788d;

        /* JADX INFO: renamed from: e */
        public int f25789e;

        /* JADX INFO: renamed from: f */
        public int f25790f;

        /* JADX INFO: renamed from: g */
        public ViewGroup f25791g;

        /* JADX INFO: renamed from: h */
        public View f25792h;

        /* JADX INFO: renamed from: i */
        public View f25793i;

        /* JADX INFO: renamed from: j */
        public C0227e f25794j;

        /* JADX INFO: renamed from: k */
        public C0225c f25795k;

        /* JADX INFO: renamed from: l */
        public Context f25796l;

        /* JADX INFO: renamed from: m */
        public boolean f25797m;

        /* JADX INFO: renamed from: n */
        public boolean f25798n;

        /* JADX INFO: renamed from: o */
        public boolean f25799o;

        /* JADX INFO: renamed from: p */
        public boolean f25800p;

        /* JADX INFO: renamed from: q */
        public boolean f25801q = false;

        /* JADX INFO: renamed from: r */
        public boolean f25802r;

        /* JADX INFO: renamed from: s */
        public Bundle f25803s;

        public q(int i10) {
            this.f25785a = i10;
        }

        /* JADX INFO: renamed from: a */
        public InterfaceC0232j m28449a(InterfaceC0231i.a aVar) {
            if (this.f25794j == null) {
                return null;
            }
            if (this.f25795k == null) {
                C0225c c0225c = new C0225c(this.f25796l, C6372g.f24410l);
                this.f25795k = c0225c;
                c0225c.mo822d(aVar);
                this.f25794j.m895b(this.f25795k);
            }
            return this.f25795k.m859j(this.f25791g);
        }

        /* JADX INFO: renamed from: b */
        public boolean m28450b() {
            if (this.f25792h == null) {
                return false;
            }
            return this.f25793i != null || this.f25795k.m858a().getCount() > 0;
        }

        /* JADX INFO: renamed from: c */
        public void m28451c(C0227e c0227e) {
            C0225c c0225c;
            C0227e c0227e2 = this.f25794j;
            if (c0227e == c0227e2) {
                return;
            }
            if (c0227e2 != null) {
                c0227e2.m882P(this.f25795k);
            }
            this.f25794j = c0227e;
            if (c0227e == null || (c0225c = this.f25795k) == null) {
                return;
            }
            c0227e.m895b(c0225c);
        }

        /* JADX INFO: renamed from: d */
        public void m28452d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(C6366a.f24261a, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                themeNewTheme.applyStyle(i10, true);
            }
            themeNewTheme.resolveAttribute(C6366a.f24251H, typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 != 0) {
                themeNewTheme.applyStyle(i11, true);
            } else {
                themeNewTheme.applyStyle(C6374i.f24438a, true);
            }
            C9065d c9065d = new C9065d(context, 0);
            c9065d.getTheme().setTo(themeNewTheme);
            this.f25796l = c9065d;
            TypedArray typedArrayObtainStyledAttributes = c9065d.obtainStyledAttributes(C6375j.f24442A0);
            this.f25786b = typedArrayObtainStyledAttributes.getResourceId(C6375j.f24457D0, 0);
            this.f25790f = typedArrayObtainStyledAttributes.getResourceId(C6375j.f24452C0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: j.g$r */
    public final class r implements InterfaceC0231i.a {
        public r() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0231i.a
        /* JADX INFO: renamed from: b */
        public void mo926b(@NonNull C0227e c0227e, boolean z10) {
            C0227e c0227eMo870D = c0227e.mo870D();
            boolean z11 = c0227eMo870D != c0227e;
            LayoutInflaterFactory2C6695g layoutInflaterFactory2C6695g = LayoutInflaterFactory2C6695g.this;
            if (z11) {
                c0227e = c0227eMo870D;
            }
            q qVarM28409j0 = layoutInflaterFactory2C6695g.m28409j0(c0227e);
            if (qVarM28409j0 != null) {
                if (!z11) {
                    LayoutInflaterFactory2C6695g.this.m28394Z(qVarM28409j0, z10);
                } else {
                    LayoutInflaterFactory2C6695g.this.m28386V(qVarM28409j0.f25785a, qVarM28409j0, c0227eMo870D);
                    LayoutInflaterFactory2C6695g.this.m28394Z(qVarM28409j0, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0231i.a
        /* JADX INFO: renamed from: c */
        public boolean mo927c(@NonNull C0227e c0227e) {
            Window.Callback callbackM28417s0;
            if (c0227e != c0227e.mo870D()) {
                return true;
            }
            LayoutInflaterFactory2C6695g layoutInflaterFactory2C6695g = LayoutInflaterFactory2C6695g.this;
            if (!layoutInflaterFactory2C6695g.f25717G || (callbackM28417s0 = layoutInflaterFactory2C6695g.m28417s0()) == null || LayoutInflaterFactory2C6695g.this.f25728R) {
                return true;
            }
            callbackM28417s0.onMenuOpened(108, c0227e);
            return true;
        }
    }

    public LayoutInflaterFactory2C6695g(Activity activity, InterfaceC6691c interfaceC6691c) {
        this(activity, null, interfaceC6691c, activity);
    }

    @NonNull
    /* JADX INFO: renamed from: k0 */
    public static Configuration m28357k0(@NonNull Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f10 = configuration.fontScale;
            float f11 = configuration2.fontScale;
            if (f10 != f11) {
                configuration3.fontScale = f11;
            }
            int i10 = configuration.mcc;
            int i11 = configuration2.mcc;
            if (i10 != i11) {
                configuration3.mcc = i11;
            }
            int i12 = configuration.mnc;
            int i13 = configuration2.mnc;
            if (i12 != i13) {
                configuration3.mnc = i13;
            }
            i.m28431a(configuration, configuration2, configuration3);
            int i14 = configuration.touchscreen;
            int i15 = configuration2.touchscreen;
            if (i14 != i15) {
                configuration3.touchscreen = i15;
            }
            int i16 = configuration.keyboard;
            int i17 = configuration2.keyboard;
            if (i16 != i17) {
                configuration3.keyboard = i17;
            }
            int i18 = configuration.keyboardHidden;
            int i19 = configuration2.keyboardHidden;
            if (i18 != i19) {
                configuration3.keyboardHidden = i19;
            }
            int i20 = configuration.navigation;
            int i21 = configuration2.navigation;
            if (i20 != i21) {
                configuration3.navigation = i21;
            }
            int i22 = configuration.navigationHidden;
            int i23 = configuration2.navigationHidden;
            if (i22 != i23) {
                configuration3.navigationHidden = i23;
            }
            int i24 = configuration.orientation;
            int i25 = configuration2.orientation;
            if (i24 != i25) {
                configuration3.orientation = i25;
            }
            int i26 = configuration.screenLayout & 15;
            int i27 = configuration2.screenLayout;
            if (i26 != (i27 & 15)) {
                configuration3.screenLayout |= i27 & 15;
            }
            int i28 = configuration.screenLayout & 192;
            int i29 = configuration2.screenLayout;
            if (i28 != (i29 & 192)) {
                configuration3.screenLayout |= i29 & 192;
            }
            int i30 = configuration.screenLayout & 48;
            int i31 = configuration2.screenLayout;
            if (i30 != (i31 & 48)) {
                configuration3.screenLayout |= i31 & 48;
            }
            int i32 = configuration.screenLayout & 768;
            int i33 = configuration2.screenLayout;
            if (i32 != (i33 & 768)) {
                configuration3.screenLayout |= i33 & 768;
            }
            j.m28435a(configuration, configuration2, configuration3);
            int i34 = configuration.uiMode & 15;
            int i35 = configuration2.uiMode;
            if (i34 != (i35 & 15)) {
                configuration3.uiMode |= i35 & 15;
            }
            int i36 = configuration.uiMode & 48;
            int i37 = configuration2.uiMode;
            if (i36 != (i37 & 48)) {
                configuration3.uiMode |= i37 & 48;
            }
            int i38 = configuration.screenWidthDp;
            int i39 = configuration2.screenWidthDp;
            if (i38 != i39) {
                configuration3.screenWidthDp = i39;
            }
            int i40 = configuration.screenHeightDp;
            int i41 = configuration2.screenHeightDp;
            if (i40 != i41) {
                configuration3.screenHeightDp = i41;
            }
            int i42 = configuration.smallestScreenWidthDp;
            int i43 = configuration2.smallestScreenWidthDp;
            if (i42 != i43) {
                configuration3.smallestScreenWidthDp = i43;
            }
            int i44 = configuration.densityDpi;
            int i45 = configuration2.densityDpi;
            if (i44 != i45) {
                configuration3.densityDpi = i45;
            }
        }
        return configuration3;
    }

    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: A */
    public void mo28327A(Bundle bundle) {
    }

    /* JADX INFO: renamed from: A0 */
    public boolean m28358A0() {
        boolean z10 = this.f25725O;
        this.f25725O = false;
        q qVarM28415q0 = m28415q0(0, false);
        if (qVarM28415q0 != null && qVarM28415q0.f25799o) {
            if (!z10) {
                m28394Z(qVarM28415q0, true);
            }
            return true;
        }
        AbstractC9063b abstractC9063b = this.f25757u;
        if (abstractC9063b != null) {
            abstractC9063b.mo28511c();
            return true;
        }
        AbstractC6689a abstractC6689aMo28344r = mo28344r();
        return abstractC6689aMo28344r != null && abstractC6689aMo28344r.mo28278g();
    }

    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: B */
    public void mo28328B() {
        m28374P(true, false);
    }

    /* JADX INFO: renamed from: B0 */
    public boolean m28359B0(int i10, KeyEvent keyEvent) {
        if (i10 == 4) {
            this.f25725O = (keyEvent.getFlags() & Barcode.FORMAT_ITF) != 0;
        } else if (i10 == 82) {
            m28360C0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: C */
    public void mo28329C() {
        AbstractC6689a abstractC6689aMo28344r = mo28344r();
        if (abstractC6689aMo28344r != null) {
            abstractC6689aMo28344r.mo28290s(false);
        }
    }

    /* JADX INFO: renamed from: C0 */
    public final boolean m28360C0(int i10, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        q qVarM28415q0 = m28415q0(i10, true);
        if (qVarM28415q0.f25799o) {
            return false;
        }
        return m28370M0(qVarM28415q0, keyEvent);
    }

    /* JADX INFO: renamed from: D0 */
    public boolean m28361D0(int i10, KeyEvent keyEvent) {
        AbstractC6689a abstractC6689aMo28344r = mo28344r();
        if (abstractC6689aMo28344r != null && abstractC6689aMo28344r.mo28286o(i10, keyEvent)) {
            return true;
        }
        q qVar = this.f25724N;
        if (qVar != null && m28369L0(qVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            q qVar2 = this.f25724N;
            if (qVar2 != null) {
                qVar2.f25798n = true;
            }
            return true;
        }
        if (this.f25724N == null) {
            q qVarM28415q0 = m28415q0(0, true);
            m28370M0(qVarM28415q0, keyEvent);
            boolean zM28369L0 = m28369L0(qVarM28415q0, keyEvent.getKeyCode(), keyEvent, 1);
            qVarM28415q0.f25797m = false;
            if (zM28369L0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: E0 */
    public boolean m28362E0(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            if (i10 == 82) {
                m28363F0(0, keyEvent);
                return true;
            }
        } else if (m28358A0()) {
            return true;
        }
        return false;
    }

    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: F */
    public boolean mo28330F(int i10) {
        int iM28373O0 = m28373O0(i10);
        if (this.f25721K && iM28373O0 == 108) {
            return false;
        }
        if (this.f25717G && iM28373O0 == 1) {
            this.f25717G = false;
        }
        if (iM28373O0 == 1) {
            m28389W0();
            this.f25721K = true;
            return true;
        }
        if (iM28373O0 == 2) {
            m28389W0();
            this.f25715E = true;
            return true;
        }
        if (iM28373O0 == 5) {
            m28389W0();
            this.f25716F = true;
            return true;
        }
        if (iM28373O0 == 10) {
            m28389W0();
            this.f25719I = true;
            return true;
        }
        if (iM28373O0 == 108) {
            m28389W0();
            this.f25717G = true;
            return true;
        }
        if (iM28373O0 != 109) {
            return this.f25748l.requestFeature(iM28373O0);
        }
        m28389W0();
        this.f25718H = true;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX INFO: renamed from: F0 */
    public final boolean m28363F0(int i10, KeyEvent keyEvent) {
        boolean zM28370M0;
        InterfaceC10165f0 interfaceC10165f0;
        if (this.f25757u != null) {
            return false;
        }
        boolean zMo987b = true;
        q qVarM28415q0 = m28415q0(i10, true);
        if (i10 != 0 || (interfaceC10165f0 = this.f25754r) == null || !interfaceC10165f0.mo986a() || ViewConfiguration.get(this.f25747k).hasPermanentMenuKey()) {
            boolean z10 = qVarM28415q0.f25799o;
            if (z10 || qVarM28415q0.f25798n) {
                m28394Z(qVarM28415q0, true);
                zMo987b = z10;
            } else if (qVarM28415q0.f25797m) {
                if (qVarM28415q0.f25802r) {
                    qVarM28415q0.f25797m = false;
                    zM28370M0 = m28370M0(qVarM28415q0, keyEvent);
                } else {
                    zM28370M0 = true;
                }
                if (zM28370M0) {
                    m28367J0(qVarM28415q0, keyEvent);
                } else {
                    zMo987b = false;
                }
            } else {
                zMo987b = false;
            }
        } else if (this.f25754r.mo990e()) {
            zMo987b = this.f25754r.mo987b();
        } else if (this.f25728R || !m28370M0(qVarM28415q0, keyEvent)) {
            zMo987b = false;
        } else {
            zMo987b = this.f25754r.mo988c();
        }
        if (zMo987b) {
            AudioManager audioManager = (AudioManager) this.f25747k.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
                return zMo987b;
            }
            Log.w("AppCompatDelegate", "Couldn't get audio manager");
        }
        return zMo987b;
    }

    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: G */
    public void mo28331G(int i10) {
        m28407h0();
        ViewGroup viewGroup = (ViewGroup) this.f25712B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f25747k).inflate(i10, viewGroup);
        this.f25749m.m28440c(this.f25748l.getCallback());
    }

    /* JADX INFO: renamed from: G0 */
    public void m28364G0(int i10) {
        AbstractC6689a abstractC6689aMo28344r;
        if (i10 != 108 || (abstractC6689aMo28344r = mo28344r()) == null) {
            return;
        }
        abstractC6689aMo28344r.mo28279h(true);
    }

    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: H */
    public void mo28332H(View view) {
        m28407h0();
        ViewGroup viewGroup = (ViewGroup) this.f25712B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f25749m.m28440c(this.f25748l.getCallback());
    }

    /* JADX INFO: renamed from: H0 */
    public void m28365H0(int i10) {
        if (i10 == 108) {
            AbstractC6689a abstractC6689aMo28344r = mo28344r();
            if (abstractC6689aMo28344r != null) {
                abstractC6689aMo28344r.mo28279h(false);
                return;
            }
            return;
        }
        if (i10 == 0) {
            q qVarM28415q0 = m28415q0(i10, true);
            if (qVarM28415q0.f25799o) {
                m28394Z(qVarM28415q0, false);
            }
        }
    }

    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: I */
    public void mo28333I(View view, ViewGroup.LayoutParams layoutParams) {
        m28407h0();
        ViewGroup viewGroup = (ViewGroup) this.f25712B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f25749m.m28440c(this.f25748l.getCallback());
    }

    /* JADX INFO: renamed from: I0 */
    public void m28366I0(ViewGroup viewGroup) {
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: J */
    public void mo28334J(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.mo28334J(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f25744h0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.f25745i0) != null) {
            k.m28438c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f25745i0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f25746j;
            if (!(obj instanceof Activity) || ((Activity) obj).getWindow() == null) {
                this.f25744h0 = onBackInvokedDispatcher;
            } else {
                this.f25744h0 = k.m28436a((Activity) this.f25746j);
            }
        } else {
            this.f25744h0 = onBackInvokedDispatcher;
        }
        m28397a1();
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: J0 */
    public final void m28367J0(q qVar, KeyEvent keyEvent) {
        int i10;
        ViewGroup.LayoutParams layoutParams;
        if (qVar.f25799o || this.f25728R) {
            return;
        }
        if (qVar.f25785a == 0 && (this.f25747k.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callbackM28417s0 = m28417s0();
        if (callbackM28417s0 != null && !callbackM28417s0.onMenuOpened(qVar.f25785a, qVar.f25794j)) {
            m28394Z(qVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f25747k.getSystemService("window");
        if (windowManager != null && m28370M0(qVar, keyEvent)) {
            ViewGroup viewGroup = qVar.f25791g;
            if (viewGroup != null && !qVar.f25801q) {
                View view = qVar.f25793i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i10 = -1;
                }
                qVar.f25798n = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i10, -2, qVar.f25788d, qVar.f25789e, 1002, 8519680, -3);
                layoutParams2.gravity = qVar.f25787c;
                layoutParams2.windowAnimations = qVar.f25790f;
                windowManager.addView(qVar.f25791g, layoutParams2);
                qVar.f25799o = true;
                if (qVar.f25785a == 0) {
                    m28397a1();
                }
            }
            if (viewGroup == null) {
                if (!m28420v0(qVar) || qVar.f25791g == null) {
                    return;
                }
            } else if (qVar.f25801q && viewGroup.getChildCount() > 0) {
                qVar.f25791g.removeAllViews();
            }
            if (!m28419u0(qVar) || !qVar.m28450b()) {
                qVar.f25801q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = qVar.f25792h.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            qVar.f25791g.setBackgroundResource(qVar.f25786b);
            ViewParent parent = qVar.f25792h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(qVar.f25792h);
            }
            qVar.f25791g.addView(qVar.f25792h, layoutParams3);
            if (!qVar.f25792h.hasFocus()) {
                qVar.f25792h.requestFocus();
            }
            i10 = -2;
            qVar.f25798n = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i10, -2, qVar.f25788d, qVar.f25789e, 1002, 8519680, -3);
            layoutParams4.gravity = qVar.f25787c;
            layoutParams4.windowAnimations = qVar.f25790f;
            windowManager.addView(qVar.f25791g, layoutParams4);
            qVar.f25799o = true;
            if (qVar.f25785a == 0) {
                m28397a1();
            }
        }
    }

    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: K */
    public void mo28335K(int i10) {
        this.f25731U = i10;
    }

    /* JADX INFO: renamed from: K0 */
    public final AbstractC6689a m28368K0() {
        return this.f25751o;
    }

    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: L */
    public final void mo28336L(CharSequence charSequence) {
        this.f25753q = charSequence;
        InterfaceC10165f0 interfaceC10165f0 = this.f25754r;
        if (interfaceC10165f0 != null) {
            interfaceC10165f0.setWindowTitle(charSequence);
            return;
        }
        if (m28368K0() != null) {
            m28368K0().mo28291t(charSequence);
            return;
        }
        TextView textView = this.f25713C;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX INFO: renamed from: L0 */
    public final boolean m28369L0(q qVar, int i10, KeyEvent keyEvent, int i11) {
        C0227e c0227e;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((qVar.f25797m || m28370M0(qVar, keyEvent)) && (c0227e = qVar.f25794j) != null) {
            zPerformShortcut = c0227e.performShortcut(i10, keyEvent, i11);
        }
        if (zPerformShortcut && (i11 & 1) == 0 && this.f25754r == null) {
            m28394Z(qVar, true);
        }
        return zPerformShortcut;
    }

    /* JADX INFO: renamed from: M0 */
    public final boolean m28370M0(q qVar, KeyEvent keyEvent) {
        InterfaceC10165f0 interfaceC10165f0;
        InterfaceC10165f0 interfaceC10165f1;
        InterfaceC10165f0 interfaceC10165f2;
        if (this.f25728R) {
            return false;
        }
        if (qVar.f25797m) {
            return true;
        }
        q qVar2 = this.f25724N;
        if (qVar2 != null && qVar2 != qVar) {
            m28394Z(qVar2, false);
        }
        Window.Callback callbackM28417s0 = m28417s0();
        if (callbackM28417s0 != null) {
            qVar.f25793i = callbackM28417s0.onCreatePanelView(qVar.f25785a);
        }
        int i10 = qVar.f25785a;
        boolean z10 = i10 == 0 || i10 == 108;
        if (z10 && (interfaceC10165f2 = this.f25754r) != null) {
            interfaceC10165f2.mo991f();
        }
        if (qVar.f25793i == null) {
            if (z10) {
                m28368K0();
            }
            C0227e c0227e = qVar.f25794j;
            if (c0227e == null || qVar.f25802r) {
                if (c0227e == null && (!m28421w0(qVar) || qVar.f25794j == null)) {
                    return false;
                }
                if (z10 && this.f25754r != null) {
                    if (this.f25755s == null) {
                        this.f25755s = new f();
                    }
                    this.f25754r.mo989d(qVar.f25794j, this.f25755s);
                }
                qVar.f25794j.m902e0();
                if (!callbackM28417s0.onCreatePanelMenu(qVar.f25785a, qVar.f25794j)) {
                    qVar.m28451c(null);
                    if (z10 && (interfaceC10165f0 = this.f25754r) != null) {
                        interfaceC10165f0.mo989d(null, this.f25755s);
                    }
                    return false;
                }
                qVar.f25802r = false;
            }
            qVar.f25794j.m902e0();
            Bundle bundle = qVar.f25803s;
            if (bundle != null) {
                qVar.f25794j.m883Q(bundle);
                qVar.f25803s = null;
            }
            if (!callbackM28417s0.onPreparePanel(0, qVar.f25793i, qVar.f25794j)) {
                if (z10 && (interfaceC10165f1 = this.f25754r) != null) {
                    interfaceC10165f1.mo989d(null, this.f25755s);
                }
                qVar.f25794j.m900d0();
                return false;
            }
            boolean z11 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            qVar.f25800p = z11;
            qVar.f25794j.setQwertyMode(z11);
            qVar.f25794j.m900d0();
        }
        qVar.f25797m = true;
        qVar.f25798n = false;
        this.f25724N = qVar;
        return true;
    }

    /* JADX INFO: renamed from: N0 */
    public final void m28371N0(boolean z10) {
        InterfaceC10165f0 interfaceC10165f0 = this.f25754r;
        if (interfaceC10165f0 == null || !interfaceC10165f0.mo986a() || (ViewConfiguration.get(this.f25747k).hasPermanentMenuKey() && !this.f25754r.mo992g())) {
            q qVarM28415q0 = m28415q0(0, true);
            qVarM28415q0.f25801q = true;
            m28394Z(qVarM28415q0, false);
            m28367J0(qVarM28415q0, null);
            return;
        }
        Window.Callback callbackM28417s0 = m28417s0();
        if (this.f25754r.mo990e() && z10) {
            this.f25754r.mo987b();
            if (this.f25728R) {
                return;
            }
            callbackM28417s0.onPanelClosed(108, m28415q0(0, true).f25794j);
            return;
        }
        if (callbackM28417s0 == null || this.f25728R) {
            return;
        }
        if (this.f25736Z && (this.f25737a0 & 1) != 0) {
            this.f25748l.getDecorView().removeCallbacks(this.f25738b0);
            this.f25738b0.run();
        }
        q qVarM28415q1 = m28415q0(0, true);
        C0227e c0227e = qVarM28415q1.f25794j;
        if (c0227e == null || qVarM28415q1.f25802r || !callbackM28417s0.onPreparePanel(0, qVarM28415q1.f25793i, c0227e)) {
            return;
        }
        callbackM28417s0.onMenuOpened(108, qVarM28415q1.f25794j);
        this.f25754r.mo988c();
    }

    /* JADX INFO: renamed from: O */
    public final boolean m28372O(boolean z10) {
        return m28374P(z10, true);
    }

    /* JADX INFO: renamed from: O0 */
    public final int m28373O0(int i10) {
        if (i10 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i10 != 9) {
            return i10;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m28374P(boolean z10, boolean z11) {
        if (this.f25728R) {
            return false;
        }
        int iM28384U = m28384U();
        int iM28424z0 = m28424z0(this.f25747k, iM28384U);
        C11587j c11587jM28382T = Build.VERSION.SDK_INT < 33 ? m28382T(this.f25747k) : null;
        if (!z11 && c11587jM28382T != null) {
            c11587jM28382T = m28414p0(this.f25747k.getResources().getConfiguration());
        }
        boolean zM28395Z0 = m28395Z0(iM28424z0, c11587jM28382T, z10);
        if (iM28384U == 0) {
            m28413o0(this.f25747k).m28447e();
        } else {
            n nVar = this.f25734X;
            if (nVar != null) {
                nVar.m28446a();
            }
        }
        if (iM28384U == 3) {
            m28412n0(this.f25747k).m28447e();
            return zM28395Z0;
        }
        n nVar2 = this.f25735Y;
        if (nVar2 != null) {
            nVar2.m28446a();
        }
        return zM28395Z0;
    }

    /* JADX INFO: renamed from: P0 */
    public void m28375P0(Configuration configuration, @NonNull C11587j c11587j) {
        i.m28434d(configuration, c11587j);
    }

    /* JADX INFO: renamed from: Q */
    public boolean m28376Q() {
        return m28372O(true);
    }

    /* JADX INFO: renamed from: Q0 */
    public void m28377Q0(C11587j c11587j) {
        i.m28433c(c11587j);
    }

    /* JADX INFO: renamed from: R */
    public final void m28378R() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f25712B.findViewById(R.id.content);
        View decorView = this.f25748l.getDecorView();
        contentFrameLayout.m1058a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f25747k.obtainStyledAttributes(C6375j.f24442A0);
        typedArrayObtainStyledAttributes.getValue(C6375j.f24502M0, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(C6375j.f24507N0, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(C6375j.f24492K0)) {
            typedArrayObtainStyledAttributes.getValue(C6375j.f24492K0, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(C6375j.f24497L0)) {
            typedArrayObtainStyledAttributes.getValue(C6375j.f24497L0, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(C6375j.f24482I0)) {
            typedArrayObtainStyledAttributes.getValue(C6375j.f24482I0, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(C6375j.f24487J0)) {
            typedArrayObtainStyledAttributes.getValue(C6375j.f24487J0, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    /* JADX INFO: renamed from: R0 */
    public final boolean m28379R0() {
        ViewGroup viewGroup;
        return this.f25711A && (viewGroup = this.f25712B) != null && viewGroup.isLaidOut();
    }

    /* JADX INFO: renamed from: S */
    public final void m28380S(@NonNull Window window) {
        if (this.f25748l != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof l) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        l lVar = new l(callback);
        this.f25749m = lVar;
        window.setCallback(lVar);
        C10154b1 c10154b1M40544u = C10154b1.m40544u(this.f25747k, null, f25709l0);
        Drawable drawableM40553h = c10154b1M40544u.m40553h(0);
        if (drawableM40553h != null) {
            window.setBackgroundDrawable(drawableM40553h);
        }
        c10154b1M40544u.m40566x();
        this.f25748l = window;
        if (Build.VERSION.SDK_INT < 33 || this.f25744h0 != null) {
            return;
        }
        mo28334J(null);
    }

    /* JADX INFO: renamed from: S0 */
    public final boolean m28381S0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f25748l.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    /* JADX INFO: renamed from: T */
    public C11587j m28382T(@NonNull Context context) {
        C11587j c11587jM28325q;
        if (Build.VERSION.SDK_INT >= 33 || (c11587jM28325q = AbstractC6693e.m28325q()) == null) {
            return null;
        }
        C11587j c11587jM28414p0 = m28414p0(context.getApplicationContext().getResources().getConfiguration());
        C11587j c11587jM28484b = C6705q.m28484b(c11587jM28325q, c11587jM28414p0);
        return c11587jM28484b.m44994e() ? c11587jM28414p0 : c11587jM28484b;
    }

    /* JADX INFO: renamed from: T0 */
    public boolean m28383T0() {
        if (this.f25744h0 == null) {
            return false;
        }
        q qVarM28415q0 = m28415q0(0, false);
        return (qVarM28415q0 != null && qVarM28415q0.f25799o) || this.f25757u != null;
    }

    /* JADX INFO: renamed from: U */
    public final int m28384U() {
        int i10 = this.f25730T;
        return i10 != -100 ? i10 : AbstractC6693e.m28323m();
    }

    /* JADX INFO: renamed from: U0 */
    public AbstractC9063b m28385U0(@NonNull AbstractC9063b.a aVar) {
        InterfaceC6691c interfaceC6691c;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        AbstractC9063b abstractC9063b = this.f25757u;
        if (abstractC9063b != null) {
            abstractC9063b.mo28511c();
        }
        g gVar = new g(aVar);
        AbstractC6689a abstractC6689aMo28344r = mo28344r();
        if (abstractC6689aMo28344r != null) {
            AbstractC9063b abstractC9063bMo28292u = abstractC6689aMo28344r.mo28292u(gVar);
            this.f25757u = abstractC9063bMo28292u;
            if (abstractC9063bMo28292u != null && (interfaceC6691c = this.f25750n) != null) {
                interfaceC6691c.mo28310x(abstractC9063bMo28292u);
            }
        }
        if (this.f25757u == null) {
            this.f25757u = m28387V0(gVar);
        }
        m28397a1();
        return this.f25757u;
    }

    /* JADX INFO: renamed from: V */
    public void m28386V(int i10, q qVar, Menu menu) {
        if (menu == null) {
            if (qVar == null && i10 >= 0) {
                q[] qVarArr = this.f25723M;
                if (i10 < qVarArr.length) {
                    qVar = qVarArr[i10];
                }
            }
            if (qVar != null) {
                menu = qVar.f25794j;
            }
        }
        if ((qVar == null || qVar.f25799o) && !this.f25728R) {
            this.f25749m.m28441d(this.f25748l.getCallback(), i10, menu);
        }
    }

    /* JADX INFO: renamed from: V0 */
    public AbstractC9063b m28387V0(@NonNull AbstractC9063b.a aVar) {
        AbstractC9063b abstractC9063bMo28303s;
        Context c9065d;
        InterfaceC6691c interfaceC6691c;
        m28406g0();
        AbstractC9063b abstractC9063b = this.f25757u;
        if (abstractC9063b != null) {
            abstractC9063b.mo28511c();
        }
        if (!(aVar instanceof g)) {
            aVar = new g(aVar);
        }
        InterfaceC6691c interfaceC6691c2 = this.f25750n;
        if (interfaceC6691c2 == null || this.f25728R) {
            abstractC9063bMo28303s = null;
        } else {
            try {
                abstractC9063bMo28303s = interfaceC6691c2.mo28303s(aVar);
            } catch (AbstractMethodError unused) {
                abstractC9063bMo28303s = null;
            }
        }
        if (abstractC9063bMo28303s != null) {
            this.f25757u = abstractC9063bMo28303s;
        } else {
            if (this.f25758v == null) {
                if (this.f25720J) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f25747k.getTheme();
                    theme.resolveAttribute(C6366a.f24266f, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f25747k.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        c9065d = new C9065d(this.f25747k, 0);
                        c9065d.getTheme().setTo(themeNewTheme);
                    } else {
                        c9065d = this.f25747k;
                    }
                    this.f25758v = new ActionBarContextView(c9065d);
                    PopupWindow popupWindow = new PopupWindow(c9065d, (AttributeSet) null, C6366a.f24269i);
                    this.f25759w = popupWindow;
                    C3551h.m18827b(popupWindow, 2);
                    this.f25759w.setContentView(this.f25758v);
                    this.f25759w.setWidth(-1);
                    c9065d.getTheme().resolveAttribute(C6366a.f24262b, typedValue, true);
                    this.f25758v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, c9065d.getResources().getDisplayMetrics()));
                    this.f25759w.setHeight(-2);
                    this.f25760x = new d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.f25712B.findViewById(C6371f.f24380h);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(m28410l0()));
                        this.f25758v = (ActionBarContextView) viewStubCompat.m1191a();
                    }
                }
            }
            if (this.f25758v != null) {
                m28406g0();
                this.f25758v.m981k();
                C9066e c9066e = new C9066e(this.f25758v.getContext(), this.f25758v, aVar, this.f25759w == null);
                if (aVar.mo28425a(c9066e, c9066e.mo28513e())) {
                    c9066e.mo28517k();
                    this.f25758v.m978h(c9066e);
                    this.f25757u = c9066e;
                    if (m28379R0()) {
                        this.f25758v.setAlpha(0.0f);
                        C0420y0 c0420y0M2468b = C0400o0.m2266e(this.f25758v).m2468b(1.0f);
                        this.f25761y = c0420y0M2468b;
                        c0420y0M2468b.m2473g(new e());
                    } else {
                        this.f25758v.setAlpha(1.0f);
                        this.f25758v.setVisibility(0);
                        if (this.f25758v.getParent() instanceof View) {
                            C0400o0.m2277j0((View) this.f25758v.getParent());
                        }
                    }
                    if (this.f25759w != null) {
                        this.f25748l.getDecorView().post(this.f25760x);
                    }
                } else {
                    this.f25757u = null;
                }
            }
        }
        AbstractC9063b abstractC9063b2 = this.f25757u;
        if (abstractC9063b2 != null && (interfaceC6691c = this.f25750n) != null) {
            interfaceC6691c.mo28310x(abstractC9063b2);
        }
        m28397a1();
        return this.f25757u;
    }

    /* JADX INFO: renamed from: W */
    public void m28388W(@NonNull C0227e c0227e) {
        if (this.f25722L) {
            return;
        }
        this.f25722L = true;
        this.f25754r.mo997l();
        Window.Callback callbackM28417s0 = m28417s0();
        if (callbackM28417s0 != null && !this.f25728R) {
            callbackM28417s0.onPanelClosed(108, c0227e);
        }
        this.f25722L = false;
    }

    /* JADX INFO: renamed from: W0 */
    public final void m28389W0() {
        if (this.f25711A) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m28390X() {
        n nVar = this.f25734X;
        if (nVar != null) {
            nVar.m28446a();
        }
        n nVar2 = this.f25735Y;
        if (nVar2 != null) {
            nVar2.m28446a();
        }
    }

    /* JADX INFO: renamed from: X0 */
    public final ActivityC6690b m28391X0() {
        for (Context baseContext = this.f25747k; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof ActivityC6690b) {
                return (ActivityC6690b) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Y */
    public void m28392Y(int i10) {
        m28394Z(m28415q0(i10, true), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Y0 */
    public final void m28393Y0(Configuration configuration) {
        Activity activity = (Activity) this.f25746j;
        if (activity instanceof InterfaceC0716s) {
            if (((InterfaceC0716s) activity).mo3649a().getState().m3688b(AbstractC0702l.b.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.f25727Q || this.f25728R) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX INFO: renamed from: Z */
    public void m28394Z(q qVar, boolean z10) {
        ViewGroup viewGroup;
        InterfaceC10165f0 interfaceC10165f0;
        if (z10 && qVar.f25785a == 0 && (interfaceC10165f0 = this.f25754r) != null && interfaceC10165f0.mo990e()) {
            m28388W(qVar.f25794j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f25747k.getSystemService("window");
        if (windowManager != null && qVar.f25799o && (viewGroup = qVar.f25791g) != null) {
            windowManager.removeView(viewGroup);
            if (z10) {
                m28386V(qVar.f25785a, qVar, null);
            }
        }
        qVar.f25797m = false;
        qVar.f25798n = false;
        qVar.f25799o = false;
        qVar.f25792h = null;
        qVar.f25801q = true;
        if (this.f25724N == qVar) {
            this.f25724N = null;
        }
        if (qVar.f25785a == 0) {
            m28397a1();
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008c  */
    /* JADX INFO: renamed from: Z0 */
    public final boolean m28395Z0(int i10, C11587j c11587j, boolean z10) {
        boolean z11;
        Configuration configurationM28396a0 = m28396a0(this.f25747k, i10, c11587j, null, false);
        int iM28411m0 = m28411m0(this.f25747k);
        Configuration configuration = this.f25729S;
        if (configuration == null) {
            configuration = this.f25747k.getResources().getConfiguration();
        }
        int i11 = configuration.uiMode & 48;
        int i12 = configurationM28396a0.uiMode & 48;
        C11587j c11587jM28414p0 = m28414p0(configuration);
        C11587j c11587jM28414p1 = c11587j == null ? null : m28414p0(configurationM28396a0);
        int i13 = i11 != i12 ? Barcode.FORMAT_UPC_A : 0;
        if (c11587jM28414p1 != null && !c11587jM28414p0.equals(c11587jM28414p1)) {
            i13 |= 8196;
        }
        boolean z12 = true;
        if (((~iM28411m0) & i13) != 0 && z10 && this.f25726P && (f25710m0 || this.f25727Q)) {
            Object obj = this.f25746j;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z11 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 31 && (i13 & 8192) != 0) {
                    ((Activity) this.f25746j).getWindow().getDecorView().setLayoutDirection(configurationM28396a0.getLayoutDirection());
                }
                C6947b.m29112t((Activity) this.f25746j);
                z11 = true;
            }
        } else {
            z11 = false;
        }
        if (z11 || i13 == 0) {
            z12 = z11;
        } else {
            m28399b1(i12, c11587jM28414p1, (i13 & iM28411m0) == i13, null);
        }
        if (z12) {
            Object obj2 = this.f25746j;
            if (obj2 instanceof ActivityC6690b) {
                if ((i13 & Barcode.FORMAT_UPC_A) != 0) {
                    ((ActivityC6690b) obj2).m28311x1(i10);
                }
                if ((i13 & 4) != 0) {
                    ((ActivityC6690b) this.f25746j).m28309w1(c11587j);
                }
            }
        }
        if (c11587jM28414p1 != null) {
            m28377Q0(m28414p0(this.f25747k.getResources().getConfiguration()));
        }
        return z12;
    }

    @Override // androidx.appcompat.view.menu.C0227e.a
    /* JADX INFO: renamed from: a */
    public boolean mo923a(@NonNull C0227e c0227e, @NonNull MenuItem menuItem) {
        q qVarM28409j0;
        Window.Callback callbackM28417s0 = m28417s0();
        if (callbackM28417s0 == null || this.f25728R || (qVarM28409j0 = m28409j0(c0227e.mo870D())) == null) {
            return false;
        }
        return callbackM28417s0.onMenuItemSelected(qVarM28409j0.f25785a, menuItem);
    }

    @NonNull
    /* JADX INFO: renamed from: a0 */
    public final Configuration m28396a0(@NonNull Context context, int i10, C11587j c11587j, Configuration configuration, boolean z10) {
        int i11;
        if (i10 == 1) {
            i11 = 16;
        } else if (i10 != 2) {
            i11 = z10 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i11 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i11 | (configuration2.uiMode & (-49));
        if (c11587j != null) {
            m28375P0(configuration2, c11587j);
        }
        return configuration2;
    }

    /* JADX INFO: renamed from: a1 */
    public void m28397a1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zM28383T0 = m28383T0();
            if (zM28383T0 && this.f25745i0 == null) {
                this.f25745i0 = k.m28437b(this.f25744h0, this);
            } else {
                if (zM28383T0 || (onBackInvokedCallback = this.f25745i0) == null) {
                    return;
                }
                k.m28438c(this.f25744h0, onBackInvokedCallback);
                this.f25745i0 = null;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.C0227e.a
    /* JADX INFO: renamed from: b */
    public void mo924b(@NonNull C0227e c0227e) {
        m28371N0(true);
    }

    /* JADX INFO: renamed from: b0 */
    public final ViewGroup m28398b0() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f25747k.obtainStyledAttributes(C6375j.f24442A0);
        if (!typedArrayObtainStyledAttributes.hasValue(C6375j.f24467F0)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C6375j.f24512O0, false)) {
            mo28330F(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(C6375j.f24467F0, false)) {
            mo28330F(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C6375j.f24472G0, false)) {
            mo28330F(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C6375j.f24477H0, false)) {
            mo28330F(10);
        }
        this.f25720J = typedArrayObtainStyledAttributes.getBoolean(C6375j.f24447B0, false);
        typedArrayObtainStyledAttributes.recycle();
        m28408i0();
        this.f25748l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f25747k);
        if (this.f25721K) {
            viewGroup = this.f25719I ? (ViewGroup) layoutInflaterFrom.inflate(C6372g.f24415q, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(C6372g.f24414p, (ViewGroup) null);
        } else if (this.f25720J) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(C6372g.f24406h, (ViewGroup) null);
            this.f25718H = false;
            this.f25717G = false;
        } else if (this.f25717G) {
            TypedValue typedValue = new TypedValue();
            this.f25747k.getTheme().resolveAttribute(C6366a.f24266f, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C9065d(this.f25747k, typedValue.resourceId) : this.f25747k).inflate(C6372g.f24416r, (ViewGroup) null);
            InterfaceC10165f0 interfaceC10165f0 = (InterfaceC10165f0) viewGroup.findViewById(C6371f.f24389q);
            this.f25754r = interfaceC10165f0;
            interfaceC10165f0.setWindowCallback(m28417s0());
            if (this.f25718H) {
                this.f25754r.mo993h(109);
            }
            if (this.f25715E) {
                this.f25754r.mo993h(2);
            }
            if (this.f25716F) {
                this.f25754r.mo993h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f25717G + ", windowActionBarOverlay: " + this.f25718H + ", android:windowIsFloating: " + this.f25720J + ", windowActionModeOverlay: " + this.f25719I + ", windowNoTitle: " + this.f25721K + " }");
        }
        C0400o0.m2222A0(viewGroup, new b());
        if (this.f25754r == null) {
            this.f25713C = (TextView) viewGroup.findViewById(C6371f.f24369R);
        }
        C10172h1.m40657c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(C6371f.f24374b);
        ViewGroup viewGroup2 = (ViewGroup) this.f25748l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f25748l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    /* JADX INFO: renamed from: b1 */
    public final void m28399b1(int i10, C11587j c11587j, boolean z10, Configuration configuration) {
        Resources resources = this.f25747k.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i10 | (resources.getConfiguration().uiMode & (-49));
        if (c11587j != null) {
            m28375P0(configuration2, c11587j);
        }
        resources.updateConfiguration(configuration2, null);
        int i11 = this.f25731U;
        if (i11 != 0) {
            this.f25747k.setTheme(i11);
            this.f25747k.getTheme().applyStyle(this.f25731U, true);
        }
        if (z10 && (this.f25746j instanceof Activity)) {
            m28393Y0(configuration2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c0 */
    public View m28400c0(View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        boolean z10;
        if (this.f25742f0 == null) {
            TypedArray typedArrayObtainStyledAttributes = this.f25747k.obtainStyledAttributes(C6375j.f24442A0);
            String string = typedArrayObtainStyledAttributes.getString(C6375j.f24462E0);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f25742f0 = new C6702n();
            } else {
                try {
                    this.f25742f0 = (C6702n) this.f25747k.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th2) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th2);
                    this.f25742f0 = new C6702n();
                }
            }
        }
        boolean z11 = f25708k0;
        boolean zM28381S0 = false;
        if (z11) {
            if (this.f25743g0 == null) {
                this.f25743g0 = new C6704p();
            }
            if (this.f25743g0.m28482a(attributeSet)) {
                z10 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zM28381S0 = m28381S0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zM28381S0 = true;
                }
                z10 = zM28381S0;
            }
        } else {
            z10 = zM28381S0;
        }
        return this.f25742f0.m28472r(view, str, context, attributeSet, z10, z11, true, C10169g1.m40653c());
    }

    /* JADX INFO: renamed from: c1 */
    public final int m28401c1(WindowInsetsCompat windowInsetsCompat, Rect rect) {
        int systemWindowInsetTop;
        boolean z10;
        boolean z11;
        if (windowInsetsCompat != null) {
            systemWindowInsetTop = windowInsetsCompat.getSystemWindowInsetTop();
        } else {
            systemWindowInsetTop = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.f25758v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z10 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f25758v.getLayoutParams();
            boolean z12 = true;
            if (this.f25758v.isShown()) {
                if (this.f25740d0 == null) {
                    this.f25740d0 = new Rect();
                    this.f25741e0 = new Rect();
                }
                Rect rect2 = this.f25740d0;
                Rect rect3 = this.f25741e0;
                if (windowInsetsCompat == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(windowInsetsCompat.getSystemWindowInsetLeft(), windowInsetsCompat.getSystemWindowInsetTop(), windowInsetsCompat.getSystemWindowInsetRight(), windowInsetsCompat.getSystemWindowInsetBottom());
                }
                C10172h1.m40655a(this.f25712B, rect2, rect3);
                int i10 = rect2.top;
                int i11 = rect2.left;
                int i12 = rect2.right;
                WindowInsetsCompat windowInsetsCompatM2231F = C0400o0.m2231F(this.f25712B);
                int systemWindowInsetLeft = windowInsetsCompatM2231F == null ? 0 : windowInsetsCompatM2231F.getSystemWindowInsetLeft();
                int systemWindowInsetRight = windowInsetsCompatM2231F == null ? 0 : windowInsetsCompatM2231F.getSystemWindowInsetRight();
                if (marginLayoutParams.topMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12) {
                    z11 = false;
                } else {
                    marginLayoutParams.topMargin = i10;
                    marginLayoutParams.leftMargin = i11;
                    marginLayoutParams.rightMargin = i12;
                    z11 = true;
                }
                if (i10 <= 0 || this.f25714D != null) {
                    View view = this.f25714D;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i13 = marginLayoutParams2.height;
                        int i14 = marginLayoutParams.topMargin;
                        if (i13 != i14 || marginLayoutParams2.leftMargin != systemWindowInsetLeft || marginLayoutParams2.rightMargin != systemWindowInsetRight) {
                            marginLayoutParams2.height = i14;
                            marginLayoutParams2.leftMargin = systemWindowInsetLeft;
                            marginLayoutParams2.rightMargin = systemWindowInsetRight;
                            this.f25714D.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f25747k);
                    this.f25714D = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = systemWindowInsetLeft;
                    layoutParams.rightMargin = systemWindowInsetRight;
                    this.f25712B.addView(this.f25714D, -1, layoutParams);
                }
                View view3 = this.f25714D;
                z12 = view3 != null;
                if (z12 && view3.getVisibility() != 0) {
                    m28403d1(this.f25714D);
                }
                if (!this.f25719I && z12) {
                    systemWindowInsetTop = 0;
                }
                z10 = z12;
                z12 = z11;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z10 = false;
            } else {
                z10 = false;
                z12 = false;
            }
            if (z12) {
                this.f25758v.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.f25714D;
        if (view4 != null) {
            view4.setVisibility(z10 ? 0 : 8);
        }
        return systemWindowInsetTop;
    }

    /* JADX INFO: renamed from: d0 */
    public void m28402d0() {
        C0227e c0227e;
        InterfaceC10165f0 interfaceC10165f0 = this.f25754r;
        if (interfaceC10165f0 != null) {
            interfaceC10165f0.mo997l();
        }
        if (this.f25759w != null) {
            this.f25748l.getDecorView().removeCallbacks(this.f25760x);
            if (this.f25759w.isShowing()) {
                try {
                    this.f25759w.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f25759w = null;
        }
        m28406g0();
        q qVarM28415q0 = m28415q0(0, false);
        if (qVarM28415q0 == null || (c0227e = qVarM28415q0.f25794j) == null) {
            return;
        }
        c0227e.close();
    }

    /* JADX INFO: renamed from: d1 */
    public final void m28403d1(View view) {
        view.setBackgroundColor((C0400o0.m2241K(view) & 8192) != 0 ? C7418b.m30983c(this.f25747k, C6368c.f24289b) : C7418b.m30983c(this.f25747k, C6368c.f24288a));
    }

    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: e */
    public void mo28337e(View view, ViewGroup.LayoutParams layoutParams) {
        m28407h0();
        ((ViewGroup) this.f25712B.findViewById(R.id.content)).addView(view, layoutParams);
        this.f25749m.m28440c(this.f25748l.getCallback());
    }

    /* JADX INFO: renamed from: e0 */
    public boolean m28404e0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f25746j;
        if (((obj instanceof C0392l.a) || (obj instanceof DialogC6700l)) && (decorView = this.f25748l.getDecorView()) != null && C0392l.m2179d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f25749m.m28439b(this.f25748l.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? m28359B0(keyCode, keyEvent) : m28362E0(keyCode, keyEvent);
    }

    /* JADX INFO: renamed from: f0 */
    public void m28405f0(int i10) {
        q qVarM28415q0;
        q qVarM28415q1 = m28415q0(i10, true);
        if (qVarM28415q1.f25794j != null) {
            Bundle bundle = new Bundle();
            qVarM28415q1.f25794j.m884R(bundle);
            if (bundle.size() > 0) {
                qVarM28415q1.f25803s = bundle;
            }
            qVarM28415q1.f25794j.m902e0();
            qVarM28415q1.f25794j.clear();
        }
        qVarM28415q1.f25802r = true;
        qVarM28415q1.f25801q = true;
        if ((i10 != 108 && i10 != 0) || this.f25754r == null || (qVarM28415q0 = m28415q0(0, false)) == null) {
            return;
        }
        qVarM28415q0.f25797m = false;
        m28370M0(qVarM28415q0, null);
    }

    @Override // p204j.AbstractC6693e
    @NonNull
    /* JADX INFO: renamed from: g */
    public Context mo28339g(@NonNull Context context) {
        Context context2;
        this.f25726P = true;
        int iM28424z0 = m28424z0(context, m28384U());
        if (AbstractC6693e.m28326u(context)) {
            AbstractC6693e.m28317N(context);
        }
        C11587j c11587jM28382T = m28382T(context);
        if (context instanceof ContextThemeWrapper) {
            context2 = context;
            try {
                ((ContextThemeWrapper) context2).applyOverrideConfiguration(m28396a0(context2, iM28424z0, c11587jM28382T, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            context2 = context;
        }
        if (context2 instanceof C9065d) {
            try {
                ((C9065d) context2).m37055a(m28396a0(context2, iM28424z0, c11587jM28382T, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f25710m0) {
            return super.mo28339g(context2);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context2.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationM28396a0 = m28396a0(context2, iM28424z0, c11587jM28382T, !configuration2.equals(configuration3) ? m28357k0(configuration2, configuration3) : null, true);
        C9065d c9065d = new C9065d(context2, C6374i.f24439b);
        c9065d.m37055a(configurationM28396a0);
        try {
            if (context2.getTheme() != null) {
                C8591h.g.m35396a(c9065d.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.mo28339g(c9065d);
    }

    /* JADX INFO: renamed from: g0 */
    public void m28406g0() {
        C0420y0 c0420y0 = this.f25761y;
        if (c0420y0 != null) {
            c0420y0.m2469c();
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m28407h0() {
        if (this.f25711A) {
            return;
        }
        this.f25712B = m28398b0();
        CharSequence charSequenceM28416r0 = m28416r0();
        if (!TextUtils.isEmpty(charSequenceM28416r0)) {
            InterfaceC10165f0 interfaceC10165f0 = this.f25754r;
            if (interfaceC10165f0 != null) {
                interfaceC10165f0.setWindowTitle(charSequenceM28416r0);
            } else if (m28368K0() != null) {
                m28368K0().mo28291t(charSequenceM28416r0);
            } else {
                TextView textView = this.f25713C;
                if (textView != null) {
                    textView.setText(charSequenceM28416r0);
                }
            }
        }
        m28378R();
        m28366I0(this.f25712B);
        this.f25711A = true;
        q qVarM28415q0 = m28415q0(0, false);
        if (this.f25728R) {
            return;
        }
        if (qVarM28415q0 == null || qVarM28415q0.f25794j == null) {
            m28422x0(108);
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final void m28408i0() {
        if (this.f25748l == null) {
            Object obj = this.f25746j;
            if (obj instanceof Activity) {
                m28380S(((Activity) obj).getWindow());
            }
        }
        if (this.f25748l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: j */
    public <T extends View> T mo28340j(int i10) {
        m28407h0();
        return (T) this.f25748l.findViewById(i10);
    }

    /* JADX INFO: renamed from: j0 */
    public q m28409j0(Menu menu) {
        q[] qVarArr = this.f25723M;
        int length = qVarArr != null ? qVarArr.length : 0;
        for (int i10 = 0; i10 < length; i10++) {
            q qVar = qVarArr[i10];
            if (qVar != null && qVar.f25794j == menu) {
                return qVar;
            }
        }
        return null;
    }

    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: l */
    public Context mo28341l() {
        return this.f25747k;
    }

    /* JADX INFO: renamed from: l0 */
    public final Context m28410l0() {
        AbstractC6689a abstractC6689aMo28344r = mo28344r();
        Context contextMo28281j = abstractC6689aMo28344r != null ? abstractC6689aMo28344r.mo28281j() : null;
        return contextMo28281j == null ? this.f25747k : contextMo28281j;
    }

    /* JADX INFO: renamed from: m0 */
    public final int m28411m0(Context context) {
        if (!this.f25733W && (this.f25746j instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f25746j.getClass()), Build.VERSION.SDK_INT >= 29 ? 269221888 : 786432);
                if (activityInfo != null) {
                    this.f25732V = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e10) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e10);
                this.f25732V = 0;
            }
        }
        this.f25733W = true;
        return this.f25732V;
    }

    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: n */
    public int mo28342n() {
        return this.f25730T;
    }

    /* JADX INFO: renamed from: n0 */
    public final n m28412n0(@NonNull Context context) {
        if (this.f25735Y == null) {
            this.f25735Y = new m(context);
        }
        return this.f25735Y;
    }

    /* JADX INFO: renamed from: o0 */
    public final n m28413o0(@NonNull Context context) {
        if (this.f25734X == null) {
            this.f25734X = new o(C6707s.m28487a(context));
        }
        return this.f25734X;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return m28400c0(view, str, context, attributeSet);
    }

    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: p */
    public MenuInflater mo28343p() {
        if (this.f25752p == null) {
            m28418t0();
            AbstractC6689a abstractC6689a = this.f25751o;
            this.f25752p = new C9068g(abstractC6689a != null ? abstractC6689a.mo28281j() : this.f25747k);
        }
        return this.f25752p;
    }

    /* JADX INFO: renamed from: p0 */
    public C11587j m28414p0(Configuration configuration) {
        return i.m28432b(configuration);
    }

    /* JADX INFO: renamed from: q0 */
    public q m28415q0(int i10, boolean z10) {
        q[] qVarArr = this.f25723M;
        if (qVarArr == null || qVarArr.length <= i10) {
            q[] qVarArr2 = new q[i10 + 1];
            if (qVarArr != null) {
                System.arraycopy(qVarArr, 0, qVarArr2, 0, qVarArr.length);
            }
            this.f25723M = qVarArr2;
            qVarArr = qVarArr2;
        }
        q qVar = qVarArr[i10];
        if (qVar != null) {
            return qVar;
        }
        q qVar2 = new q(i10);
        qVarArr[i10] = qVar2;
        return qVar2;
    }

    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: r */
    public AbstractC6689a mo28344r() {
        m28418t0();
        return this.f25751o;
    }

    /* JADX INFO: renamed from: r0 */
    public final CharSequence m28416r0() {
        Object obj = this.f25746j;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f25753q;
    }

    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: s */
    public void mo28345s() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f25747k);
        if (layoutInflaterFrom.getFactory() == null) {
            C0395m.m2210a(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof LayoutInflaterFactory2C6695g) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final Window.Callback m28417s0() {
        return this.f25748l.getCallback();
    }

    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: t */
    public void mo28346t() {
        if (m28368K0() == null || mo28344r().m28283l()) {
            return;
        }
        m28422x0(0);
    }

    /* JADX INFO: renamed from: t0 */
    public final void m28418t0() {
        m28407h0();
        if (this.f25717G && this.f25751o == null) {
            Object obj = this.f25746j;
            if (obj instanceof Activity) {
                this.f25751o = new C6708t((Activity) this.f25746j, this.f25718H);
            } else if (obj instanceof Dialog) {
                this.f25751o = new C6708t((Dialog) this.f25746j);
            }
            AbstractC6689a abstractC6689a = this.f25751o;
            if (abstractC6689a != null) {
                abstractC6689a.mo28289r(this.f25739c0);
            }
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final boolean m28419u0(q qVar) {
        View view = qVar.f25793i;
        if (view != null) {
            qVar.f25792h = view;
            return true;
        }
        if (qVar.f25794j == null) {
            return false;
        }
        if (this.f25756t == null) {
            this.f25756t = new r();
        }
        View view2 = (View) qVar.m28449a(this.f25756t);
        qVar.f25792h = view2;
        return view2 != null;
    }

    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: v */
    public void mo28347v(Configuration configuration) {
        AbstractC6689a abstractC6689aMo28344r;
        if (this.f25717G && this.f25711A && (abstractC6689aMo28344r = mo28344r()) != null) {
            abstractC6689aMo28344r.mo28284m(configuration);
        }
        C10178k.m40677b().m40684g(this.f25747k);
        this.f25729S = new Configuration(this.f25747k.getResources().getConfiguration());
        m28374P(false, false);
    }

    /* JADX INFO: renamed from: v0 */
    public final boolean m28420v0(q qVar) {
        qVar.m28452d(m28410l0());
        qVar.f25791g = new p(qVar.f25796l);
        qVar.f25787c = 81;
        return true;
    }

    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: w */
    public void mo28348w(Bundle bundle) {
        String strM29149c;
        this.f25726P = true;
        m28372O(false);
        m28408i0();
        Object obj = this.f25746j;
        if (obj instanceof Activity) {
            try {
                strM29149c = C6954i.m29149c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strM29149c = null;
            }
            if (strM29149c != null) {
                AbstractC6689a abstractC6689aM28368K0 = m28368K0();
                if (abstractC6689aM28368K0 == null) {
                    this.f25739c0 = true;
                } else {
                    abstractC6689aM28368K0.mo28289r(true);
                }
            }
            AbstractC6693e.m28319d(this);
        }
        this.f25729S = new Configuration(this.f25747k.getResources().getConfiguration());
        this.f25727Q = true;
    }

    /* JADX INFO: renamed from: w0 */
    public final boolean m28421w0(q qVar) {
        Resources.Theme themeNewTheme;
        Context context = this.f25747k;
        int i10 = qVar.f25785a;
        if ((i10 == 0 || i10 == 108) && this.f25754r != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(C6366a.f24266f, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(C6366a.f24267g, typedValue, true);
            } else {
                theme.resolveAttribute(C6366a.f24267g, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                C9065d c9065d = new C9065d(context, 0);
                c9065d.getTheme().setTo(themeNewTheme);
                context = c9065d;
            }
        }
        C0227e c0227e = new C0227e(context);
        c0227e.mo885S(this);
        qVar.m28451c(c0227e);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: x */
    public void mo28349x() {
        if (this.f25746j instanceof Activity) {
            AbstractC6693e.m28314D(this);
        }
        if (this.f25736Z) {
            this.f25748l.getDecorView().removeCallbacks(this.f25738b0);
        }
        this.f25728R = true;
        if (this.f25730T != -100) {
            Object obj = this.f25746j;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f25707j0.put(this.f25746j.getClass().getName(), Integer.valueOf(this.f25730T));
            } else {
                f25707j0.remove(this.f25746j.getClass().getName());
            }
        } else {
            f25707j0.remove(this.f25746j.getClass().getName());
        }
        AbstractC6689a abstractC6689a = this.f25751o;
        if (abstractC6689a != null) {
            abstractC6689a.m28285n();
        }
        m28390X();
    }

    /* JADX INFO: renamed from: x0 */
    public final void m28422x0(int i10) {
        this.f25737a0 = (1 << i10) | this.f25737a0;
        if (this.f25736Z) {
            return;
        }
        C0400o0.m2267e0(this.f25748l.getDecorView(), this.f25738b0);
        this.f25736Z = true;
    }

    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: y */
    public void mo28350y(Bundle bundle) {
        m28407h0();
    }

    /* JADX INFO: renamed from: y0 */
    public boolean m28423y0() {
        return this.f25762z;
    }

    @Override // p204j.AbstractC6693e
    /* JADX INFO: renamed from: z */
    public void mo28351z() {
        AbstractC6689a abstractC6689aMo28344r = mo28344r();
        if (abstractC6689aMo28344r != null) {
            abstractC6689aMo28344r.mo28290s(true);
        }
    }

    /* JADX INFO: renamed from: z0 */
    public int m28424z0(@NonNull Context context, int i10) {
        if (i10 == -100) {
            return -1;
        }
        if (i10 != -1) {
            if (i10 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return m28413o0(context).mo28444c();
            }
            if (i10 != 1 && i10 != 2) {
                if (i10 == 3) {
                    return m28412n0(context).mo28444c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i10;
    }

    public LayoutInflaterFactory2C6695g(Dialog dialog, InterfaceC6691c interfaceC6691c) {
        this(dialog.getContext(), dialog.getWindow(), interfaceC6691c, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    public LayoutInflaterFactory2C6695g(Context context, Window window, InterfaceC6691c interfaceC6691c, Object obj) {
        C12405j<String, Integer> c12405j;
        Integer num;
        ActivityC6690b activityC6690bM28391X0;
        this.f25761y = null;
        this.f25762z = true;
        this.f25730T = -100;
        this.f25738b0 = new a();
        this.f25747k = context;
        this.f25750n = interfaceC6691c;
        this.f25746j = obj;
        if (this.f25730T == -100 && (obj instanceof Dialog) && (activityC6690bM28391X0 = m28391X0()) != null) {
            this.f25730T = activityC6690bM28391X0.m28304s1().mo28342n();
        }
        if (this.f25730T == -100 && (num = (c12405j = f25707j0).get(obj.getClass().getName())) != null) {
            this.f25730T = num.intValue();
            c12405j.remove(obj.getClass().getName());
        }
        if (window != null) {
            m28380S(window);
        }
        C10178k.m40679h();
    }
}
