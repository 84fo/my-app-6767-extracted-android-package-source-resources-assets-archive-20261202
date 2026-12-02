package p204j;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.C0227e;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.C0289c;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.C0361a1;
import androidx.core.view.C0400o0;
import androidx.core.view.C0420y0;
import androidx.core.view.InterfaceC0364b1;
import androidx.core.view.InterfaceC0422z0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p183i.C6366a;
import p183i.C6371f;
import p183i.C6375j;
import p319o.AbstractC9063b;
import p319o.C9062a;
import p319o.C9068g;
import p319o.C9069h;
import p371q.InterfaceC10168g0;

/* JADX INFO: renamed from: j.t */
/* JADX INFO: loaded from: classes.dex */
public class C6708t extends AbstractC6689a implements ActionBarOverlayLayout.InterfaceC0240d {

    /* JADX INFO: renamed from: E */
    public static final Interpolator f25832E = new AccelerateInterpolator();

    /* JADX INFO: renamed from: F */
    public static final Interpolator f25833F = new DecelerateInterpolator();

    /* JADX INFO: renamed from: A */
    public boolean f25834A;

    /* JADX INFO: renamed from: a */
    public Context f25838a;

    /* JADX INFO: renamed from: b */
    public Context f25839b;

    /* JADX INFO: renamed from: c */
    public Activity f25840c;

    /* JADX INFO: renamed from: d */
    public ActionBarOverlayLayout f25841d;

    /* JADX INFO: renamed from: e */
    public ActionBarContainer f25842e;

    /* JADX INFO: renamed from: f */
    public InterfaceC10168g0 f25843f;

    /* JADX INFO: renamed from: g */
    public ActionBarContextView f25844g;

    /* JADX INFO: renamed from: h */
    public View f25845h;

    /* JADX INFO: renamed from: i */
    public C0289c f25846i;

    /* JADX INFO: renamed from: l */
    public boolean f25849l;

    /* JADX INFO: renamed from: m */
    public d f25850m;

    /* JADX INFO: renamed from: n */
    public AbstractC9063b f25851n;

    /* JADX INFO: renamed from: o */
    public AbstractC9063b.a f25852o;

    /* JADX INFO: renamed from: p */
    public boolean f25853p;

    /* JADX INFO: renamed from: r */
    public boolean f25855r;

    /* JADX INFO: renamed from: u */
    public boolean f25858u;

    /* JADX INFO: renamed from: v */
    public boolean f25859v;

    /* JADX INFO: renamed from: w */
    public boolean f25860w;

    /* JADX INFO: renamed from: y */
    public C9069h f25862y;

    /* JADX INFO: renamed from: z */
    public boolean f25863z;

    /* JADX INFO: renamed from: j */
    public ArrayList<Object> f25847j = new ArrayList<>();

    /* JADX INFO: renamed from: k */
    public int f25848k = -1;

    /* JADX INFO: renamed from: q */
    public ArrayList<AbstractC6689a.b> f25854q = new ArrayList<>();

    /* JADX INFO: renamed from: s */
    public int f25856s = 0;

    /* JADX INFO: renamed from: t */
    public boolean f25857t = true;

    /* JADX INFO: renamed from: x */
    public boolean f25861x = true;

    /* JADX INFO: renamed from: B */
    public final InterfaceC0422z0 f25835B = new a();

    /* JADX INFO: renamed from: C */
    public final InterfaceC0422z0 f25836C = new b();

    /* JADX INFO: renamed from: D */
    public final InterfaceC0364b1 f25837D = new c();

    /* JADX INFO: renamed from: j.t$a */
    public class a extends C0361a1 {
        public a() {
        }

        @Override // androidx.core.view.InterfaceC0422z0
        /* JADX INFO: renamed from: b */
        public void mo1274b(View view) {
            View view2;
            C6708t c6708t = C6708t.this;
            if (c6708t.f25857t && (view2 = c6708t.f25845h) != null) {
                view2.setTranslationY(0.0f);
                C6708t.this.f25842e.setTranslationY(0.0f);
            }
            C6708t.this.f25842e.setVisibility(8);
            C6708t.this.f25842e.setTransitioning(false);
            C6708t c6708t2 = C6708t.this;
            c6708t2.f25862y = null;
            c6708t2.m28508x();
            ActionBarOverlayLayout actionBarOverlayLayout = C6708t.this.f25841d;
            if (actionBarOverlayLayout != null) {
                C0400o0.m2277j0(actionBarOverlayLayout);
            }
        }
    }

    /* JADX INFO: renamed from: j.t$b */
    public class b extends C0361a1 {
        public b() {
        }

        @Override // androidx.core.view.InterfaceC0422z0
        /* JADX INFO: renamed from: b */
        public void mo1274b(View view) {
            C6708t c6708t = C6708t.this;
            c6708t.f25862y = null;
            c6708t.f25842e.requestLayout();
        }
    }

    /* JADX INFO: renamed from: j.t$c */
    public class c implements InterfaceC0364b1 {
        public c() {
        }

        @Override // androidx.core.view.InterfaceC0364b1
        /* JADX INFO: renamed from: a */
        public void mo2059a(View view) {
            ((View) C6708t.this.f25842e.getParent()).invalidate();
        }
    }

    /* JADX INFO: renamed from: j.t$d */
    public class d extends AbstractC9063b implements C0227e.a {

        /* JADX INFO: renamed from: c */
        public final Context f25867c;

        /* JADX INFO: renamed from: d */
        public final C0227e f25868d;

        /* JADX INFO: renamed from: e */
        public AbstractC9063b.a f25869e;

        /* JADX INFO: renamed from: f */
        public WeakReference<View> f25870f;

        public d(Context context, AbstractC9063b.a aVar) {
            this.f25867c = context;
            this.f25869e = aVar;
            C0227e c0227eM886T = new C0227e(context).m886T(1);
            this.f25868d = c0227eM886T;
            c0227eM886T.mo885S(this);
        }

        @Override // androidx.appcompat.view.menu.C0227e.a
        /* JADX INFO: renamed from: a */
        public boolean mo923a(@NonNull C0227e c0227e, @NonNull MenuItem menuItem) {
            AbstractC9063b.a aVar = this.f25869e;
            if (aVar != null) {
                return aVar.mo28427c(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.C0227e.a
        /* JADX INFO: renamed from: b */
        public void mo924b(@NonNull C0227e c0227e) {
            if (this.f25869e == null) {
                return;
            }
            mo28517k();
            C6708t.this.f25844g.m982l();
        }

        @Override // p319o.AbstractC9063b
        /* JADX INFO: renamed from: c */
        public void mo28511c() {
            C6708t c6708t = C6708t.this;
            if (c6708t.f25850m != this) {
                return;
            }
            if (C6708t.m28493w(c6708t.f25858u, c6708t.f25859v, false)) {
                this.f25869e.mo28426b(this);
            } else {
                C6708t c6708t2 = C6708t.this;
                c6708t2.f25851n = this;
                c6708t2.f25852o = this.f25869e;
            }
            this.f25869e = null;
            C6708t.this.m28507v(false);
            C6708t.this.f25844g.m977g();
            C6708t c6708t3 = C6708t.this;
            c6708t3.f25841d.setHideOnContentScrollEnabled(c6708t3.f25834A);
            C6708t.this.f25850m = null;
        }

        @Override // p319o.AbstractC9063b
        /* JADX INFO: renamed from: d */
        public View mo28512d() {
            WeakReference<View> weakReference = this.f25870f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // p319o.AbstractC9063b
        /* JADX INFO: renamed from: e */
        public Menu mo28513e() {
            return this.f25868d;
        }

        @Override // p319o.AbstractC9063b
        /* JADX INFO: renamed from: f */
        public MenuInflater mo28514f() {
            return new C9068g(this.f25867c);
        }

        @Override // p319o.AbstractC9063b
        /* JADX INFO: renamed from: g */
        public CharSequence mo28515g() {
            return C6708t.this.f25844g.getSubtitle();
        }

        @Override // p319o.AbstractC9063b
        /* JADX INFO: renamed from: i */
        public CharSequence mo28516i() {
            return C6708t.this.f25844g.getTitle();
        }

        @Override // p319o.AbstractC9063b
        /* JADX INFO: renamed from: k */
        public void mo28517k() {
            if (C6708t.this.f25850m != this) {
                return;
            }
            this.f25868d.m902e0();
            try {
                this.f25869e.mo28428d(this, this.f25868d);
            } finally {
                this.f25868d.m900d0();
            }
        }

        @Override // p319o.AbstractC9063b
        /* JADX INFO: renamed from: l */
        public boolean mo28518l() {
            return C6708t.this.f25844g.m980j();
        }

        @Override // p319o.AbstractC9063b
        /* JADX INFO: renamed from: m */
        public void mo28519m(View view) {
            C6708t.this.f25844g.setCustomView(view);
            this.f25870f = new WeakReference<>(view);
        }

        @Override // p319o.AbstractC9063b
        /* JADX INFO: renamed from: n */
        public void mo28520n(int i10) {
            mo28521o(C6708t.this.f25838a.getResources().getString(i10));
        }

        @Override // p319o.AbstractC9063b
        /* JADX INFO: renamed from: o */
        public void mo28521o(CharSequence charSequence) {
            C6708t.this.f25844g.setSubtitle(charSequence);
        }

        @Override // p319o.AbstractC9063b
        /* JADX INFO: renamed from: q */
        public void mo28522q(int i10) {
            mo28523r(C6708t.this.f25838a.getResources().getString(i10));
        }

        @Override // p319o.AbstractC9063b
        /* JADX INFO: renamed from: r */
        public void mo28523r(CharSequence charSequence) {
            C6708t.this.f25844g.setTitle(charSequence);
        }

        @Override // p319o.AbstractC9063b
        /* JADX INFO: renamed from: s */
        public void mo28524s(boolean z10) {
            super.mo28524s(z10);
            C6708t.this.f25844g.setTitleOptional(z10);
        }

        /* JADX INFO: renamed from: t */
        public boolean m28525t() {
            this.f25868d.m902e0();
            try {
                return this.f25869e.mo28425a(this, this.f25868d);
            } finally {
                this.f25868d.m900d0();
            }
        }
    }

    public C6708t(Activity activity, boolean z10) {
        this.f25840c = activity;
        View decorView = activity.getWindow().getDecorView();
        m28497D(decorView);
        if (z10) {
            return;
        }
        this.f25845h = decorView.findViewById(R.id.content);
    }

    /* JADX INFO: renamed from: w */
    public static boolean m28493w(boolean z10, boolean z11, boolean z12) {
        if (z12) {
            return true;
        }
        return (z10 || z11) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A */
    public final InterfaceC10168g0 m28494A(View view) {
        if (view instanceof InterfaceC10168g0) {
            return (InterfaceC10168g0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Can't make a decor toolbar out of ");
        sb2.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb2.toString());
    }

    /* JADX INFO: renamed from: B */
    public int m28495B() {
        return this.f25843f.mo1256j();
    }

    /* JADX INFO: renamed from: C */
    public final void m28496C() {
        if (this.f25860w) {
            this.f25860w = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f25841d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            m28506M(false);
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m28497D(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(C6371f.f24389q);
        this.f25841d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f25843f = m28494A(view.findViewById(C6371f.f24373a));
        this.f25844g = (ActionBarContextView) view.findViewById(C6371f.f24378f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(C6371f.f24375c);
        this.f25842e = actionBarContainer;
        InterfaceC10168g0 interfaceC10168g0 = this.f25843f;
        if (interfaceC10168g0 == null || this.f25844g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f25838a = interfaceC10168g0.getContext();
        boolean z10 = (this.f25843f.mo1265s() & 4) != 0;
        if (z10) {
            this.f25849l = true;
        }
        C9062a c9062aM37043b = C9062a.m37043b(this.f25838a);
        m28503J(c9062aM37043b.m37044a() || z10);
        m28501H(c9062aM37043b.m37049g());
        TypedArray typedArrayObtainStyledAttributes = this.f25838a.obtainStyledAttributes(null, C6375j.f24565a, C6366a.f24263c, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(C6375j.f24615k, false)) {
            m28502I(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C6375j.f24605i, 0);
        if (dimensionPixelSize != 0) {
            m28500G(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: E */
    public void m28498E(boolean z10) {
        m28499F(z10 ? 4 : 0, 4);
    }

    /* JADX INFO: renamed from: F */
    public void m28499F(int i10, int i11) {
        int iMo1265s = this.f25843f.mo1265s();
        if ((i11 & 4) != 0) {
            this.f25849l = true;
        }
        this.f25843f.mo1255i((i10 & i11) | ((~i11) & iMo1265s));
    }

    /* JADX INFO: renamed from: G */
    public void m28500G(float f10) {
        C0400o0.m2299u0(this.f25842e, f10);
    }

    /* JADX INFO: renamed from: H */
    public final void m28501H(boolean z10) {
        this.f25855r = z10;
        if (z10) {
            this.f25842e.setTabContainer(null);
            this.f25843f.mo1262p(this.f25846i);
        } else {
            this.f25843f.mo1262p(null);
            this.f25842e.setTabContainer(this.f25846i);
        }
        boolean z11 = m28495B() == 2;
        C0289c c0289c = this.f25846i;
        if (c0289c != null) {
            if (z11) {
                c0289c.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f25841d;
                if (actionBarOverlayLayout != null) {
                    C0400o0.m2277j0(actionBarOverlayLayout);
                }
            } else {
                c0289c.setVisibility(8);
            }
        }
        this.f25843f.mo1260n(!this.f25855r && z11);
        this.f25841d.setHasNonEmbeddedTabs(!this.f25855r && z11);
    }

    /* JADX INFO: renamed from: I */
    public void m28502I(boolean z10) {
        if (z10 && !this.f25841d.m1009x()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.f25834A = z10;
        this.f25841d.setHideOnContentScrollEnabled(z10);
    }

    /* JADX INFO: renamed from: J */
    public void m28503J(boolean z10) {
        this.f25843f.mo1258l(z10);
    }

    /* JADX INFO: renamed from: K */
    public final boolean m28504K() {
        return this.f25842e.isLaidOut();
    }

    /* JADX INFO: renamed from: L */
    public final void m28505L() {
        if (this.f25860w) {
            return;
        }
        this.f25860w = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f25841d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        m28506M(false);
    }

    /* JADX INFO: renamed from: M */
    public final void m28506M(boolean z10) {
        if (m28493w(this.f25858u, this.f25859v, this.f25860w)) {
            if (this.f25861x) {
                return;
            }
            this.f25861x = true;
            m28510z(z10);
            return;
        }
        if (this.f25861x) {
            this.f25861x = false;
            m28509y(z10);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0240d
    /* JADX INFO: renamed from: a */
    public void mo1012a() {
        if (this.f25859v) {
            this.f25859v = false;
            m28506M(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0240d
    /* JADX INFO: renamed from: b */
    public void mo1013b() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0240d
    /* JADX INFO: renamed from: c */
    public void mo1014c(boolean z10) {
        this.f25857t = z10;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0240d
    /* JADX INFO: renamed from: d */
    public void mo1015d() {
        if (this.f25859v) {
            return;
        }
        this.f25859v = true;
        m28506M(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0240d
    /* JADX INFO: renamed from: e */
    public void mo1016e() {
        C9069h c9069h = this.f25862y;
        if (c9069h != null) {
            c9069h.m37074a();
            this.f25862y = null;
        }
    }

    @Override // p204j.AbstractC6689a
    /* JADX INFO: renamed from: g */
    public boolean mo28278g() {
        InterfaceC10168g0 interfaceC10168g0 = this.f25843f;
        if (interfaceC10168g0 == null || !interfaceC10168g0.mo1254h()) {
            return false;
        }
        this.f25843f.collapseActionView();
        return true;
    }

    @Override // p204j.AbstractC6689a
    /* JADX INFO: renamed from: h */
    public void mo28279h(boolean z10) {
        if (z10 == this.f25853p) {
            return;
        }
        this.f25853p = z10;
        int size = this.f25854q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f25854q.get(i10).onMenuVisibilityChanged(z10);
        }
    }

    @Override // p204j.AbstractC6689a
    /* JADX INFO: renamed from: i */
    public int mo28280i() {
        return this.f25843f.mo1265s();
    }

    @Override // p204j.AbstractC6689a
    /* JADX INFO: renamed from: j */
    public Context mo28281j() {
        if (this.f25839b == null) {
            TypedValue typedValue = new TypedValue();
            this.f25838a.getTheme().resolveAttribute(C6366a.f24267g, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f25839b = new ContextThemeWrapper(this.f25838a, i10);
            } else {
                this.f25839b = this.f25838a;
            }
        }
        return this.f25839b;
    }

    @Override // p204j.AbstractC6689a
    /* JADX INFO: renamed from: k */
    public void mo28282k() {
        if (this.f25858u) {
            return;
        }
        this.f25858u = true;
        m28506M(false);
    }

    @Override // p204j.AbstractC6689a
    /* JADX INFO: renamed from: m */
    public void mo28284m(Configuration configuration) {
        m28501H(C9062a.m37043b(this.f25838a).m37049g());
    }

    @Override // p204j.AbstractC6689a
    /* JADX INFO: renamed from: o */
    public boolean mo28286o(int i10, KeyEvent keyEvent) {
        Menu menuMo28513e;
        d dVar = this.f25850m;
        if (dVar == null || (menuMo28513e = dVar.mo28513e()) == null) {
            return false;
        }
        menuMo28513e.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuMo28513e.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0240d
    public void onWindowVisibilityChanged(int i10) {
        this.f25856s = i10;
    }

    @Override // p204j.AbstractC6689a
    /* JADX INFO: renamed from: r */
    public void mo28289r(boolean z10) {
        if (this.f25849l) {
            return;
        }
        m28498E(z10);
    }

    @Override // p204j.AbstractC6689a
    /* JADX INFO: renamed from: s */
    public void mo28290s(boolean z10) {
        C9069h c9069h;
        this.f25863z = z10;
        if (z10 || (c9069h = this.f25862y) == null) {
            return;
        }
        c9069h.m37074a();
    }

    @Override // p204j.AbstractC6689a
    /* JADX INFO: renamed from: t */
    public void mo28291t(CharSequence charSequence) {
        this.f25843f.setWindowTitle(charSequence);
    }

    @Override // p204j.AbstractC6689a
    /* JADX INFO: renamed from: u */
    public AbstractC9063b mo28292u(AbstractC9063b.a aVar) {
        d dVar = this.f25850m;
        if (dVar != null) {
            dVar.mo28511c();
        }
        this.f25841d.setHideOnContentScrollEnabled(false);
        this.f25844g.m981k();
        d dVar2 = new d(this.f25844g.getContext(), aVar);
        if (!dVar2.m28525t()) {
            return null;
        }
        this.f25850m = dVar2;
        dVar2.mo28517k();
        this.f25844g.m978h(dVar2);
        m28507v(true);
        return dVar2;
    }

    /* JADX INFO: renamed from: v */
    public void m28507v(boolean z10) {
        C0420y0 c0420y0Mo1257k;
        C0420y0 c0420y0Mo976f;
        if (z10) {
            m28505L();
        } else {
            m28496C();
        }
        if (!m28504K()) {
            if (z10) {
                this.f25843f.mo1264r(4);
                this.f25844g.setVisibility(0);
                return;
            } else {
                this.f25843f.mo1264r(0);
                this.f25844g.setVisibility(8);
                return;
            }
        }
        if (z10) {
            c0420y0Mo976f = this.f25843f.mo1257k(4, 100L);
            c0420y0Mo1257k = this.f25844g.mo976f(0, 200L);
        } else {
            c0420y0Mo1257k = this.f25843f.mo1257k(0, 200L);
            c0420y0Mo976f = this.f25844g.mo976f(8, 100L);
        }
        C9069h c9069h = new C9069h();
        c9069h.m37077d(c0420y0Mo976f, c0420y0Mo1257k);
        c9069h.m37081h();
    }

    /* JADX INFO: renamed from: x */
    public void m28508x() {
        AbstractC9063b.a aVar = this.f25852o;
        if (aVar != null) {
            aVar.mo28426b(this.f25851n);
            this.f25851n = null;
            this.f25852o = null;
        }
    }

    /* JADX INFO: renamed from: y */
    public void m28509y(boolean z10) {
        View view;
        C9069h c9069h = this.f25862y;
        if (c9069h != null) {
            c9069h.m37074a();
        }
        if (this.f25856s != 0 || (!this.f25863z && !z10)) {
            this.f25835B.mo1274b(null);
            return;
        }
        this.f25842e.setAlpha(1.0f);
        this.f25842e.setTransitioning(true);
        C9069h c9069h2 = new C9069h();
        float f10 = -this.f25842e.getHeight();
        if (z10) {
            int[] iArr = {0, 0};
            this.f25842e.getLocationInWindow(iArr);
            f10 -= iArr[1];
        }
        C0420y0 c0420y0M2478l = C0400o0.m2266e(this.f25842e).m2478l(f10);
        c0420y0M2478l.m2476j(this.f25837D);
        c9069h2.m37076c(c0420y0M2478l);
        if (this.f25857t && (view = this.f25845h) != null) {
            c9069h2.m37076c(C0400o0.m2266e(view).m2478l(f10));
        }
        c9069h2.m37079f(f25832E);
        c9069h2.m37078e(250L);
        c9069h2.m37080g(this.f25835B);
        this.f25862y = c9069h2;
        c9069h2.m37081h();
    }

    /* JADX INFO: renamed from: z */
    public void m28510z(boolean z10) {
        View view;
        View view2;
        C9069h c9069h = this.f25862y;
        if (c9069h != null) {
            c9069h.m37074a();
        }
        this.f25842e.setVisibility(0);
        if (this.f25856s == 0 && (this.f25863z || z10)) {
            this.f25842e.setTranslationY(0.0f);
            float f10 = -this.f25842e.getHeight();
            if (z10) {
                int[] iArr = {0, 0};
                this.f25842e.getLocationInWindow(iArr);
                f10 -= iArr[1];
            }
            this.f25842e.setTranslationY(f10);
            C9069h c9069h2 = new C9069h();
            C0420y0 c0420y0M2478l = C0400o0.m2266e(this.f25842e).m2478l(0.0f);
            c0420y0M2478l.m2476j(this.f25837D);
            c9069h2.m37076c(c0420y0M2478l);
            if (this.f25857t && (view2 = this.f25845h) != null) {
                view2.setTranslationY(f10);
                c9069h2.m37076c(C0400o0.m2266e(this.f25845h).m2478l(0.0f));
            }
            c9069h2.m37079f(f25833F);
            c9069h2.m37078e(250L);
            c9069h2.m37080g(this.f25836C);
            this.f25862y = c9069h2;
            c9069h2.m37081h();
        } else {
            this.f25842e.setAlpha(1.0f);
            this.f25842e.setTranslationY(0.0f);
            if (this.f25857t && (view = this.f25845h) != null) {
                view.setTranslationY(0.0f);
            }
            this.f25836C.mo1274b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f25841d;
        if (actionBarOverlayLayout != null) {
            C0400o0.m2277j0(actionBarOverlayLayout);
        }
    }

    public C6708t(Dialog dialog) {
        m28497D(dialog.getWindow().getDecorView());
    }
}
