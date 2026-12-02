package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.view.menu.C0227e;
import androidx.appcompat.view.menu.InterfaceC0231i;
import androidx.core.view.C0361a1;
import androidx.core.view.C0400o0;
import androidx.core.view.C0420y0;
import p183i.C6366a;
import p183i.C6370e;
import p183i.C6371f;
import p183i.C6373h;
import p183i.C6375j;
import p232k.C6936a;
import p352p.C9811a;
import p371q.C10154b1;
import p371q.InterfaceC10168g0;

/* JADX INFO: renamed from: androidx.appcompat.widget.d */
/* JADX INFO: loaded from: classes.dex */
public class C0290d implements InterfaceC10168g0 {

    /* JADX INFO: renamed from: a */
    public Toolbar f1400a;

    /* JADX INFO: renamed from: b */
    public int f1401b;

    /* JADX INFO: renamed from: c */
    public View f1402c;

    /* JADX INFO: renamed from: d */
    public View f1403d;

    /* JADX INFO: renamed from: e */
    public Drawable f1404e;

    /* JADX INFO: renamed from: f */
    public Drawable f1405f;

    /* JADX INFO: renamed from: g */
    public Drawable f1406g;

    /* JADX INFO: renamed from: h */
    public boolean f1407h;

    /* JADX INFO: renamed from: i */
    public CharSequence f1408i;

    /* JADX INFO: renamed from: j */
    public CharSequence f1409j;

    /* JADX INFO: renamed from: k */
    public CharSequence f1410k;

    /* JADX INFO: renamed from: l */
    public Window.Callback f1411l;

    /* JADX INFO: renamed from: m */
    public boolean f1412m;

    /* JADX INFO: renamed from: n */
    public C0287a f1413n;

    /* JADX INFO: renamed from: o */
    public int f1414o;

    /* JADX INFO: renamed from: p */
    public int f1415p;

    /* JADX INFO: renamed from: q */
    public Drawable f1416q;

    /* JADX INFO: renamed from: androidx.appcompat.widget.d$a */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final C9811a f1417a;

        public a() {
            this.f1417a = new C9811a(C0290d.this.f1400a.getContext(), 0, R.id.home, 0, 0, C0290d.this.f1408i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C0290d c0290d = C0290d.this;
            Window.Callback callback = c0290d.f1411l;
            if (callback == null || !c0290d.f1412m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f1417a);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.d$b */
    public class b extends C0361a1 {

        /* JADX INFO: renamed from: a */
        public boolean f1419a = false;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f1420b;

        public b(int i10) {
            this.f1420b = i10;
        }

        @Override // androidx.core.view.C0361a1, androidx.core.view.InterfaceC0422z0
        /* JADX INFO: renamed from: a */
        public void mo1273a(View view) {
            this.f1419a = true;
        }

        @Override // androidx.core.view.InterfaceC0422z0
        /* JADX INFO: renamed from: b */
        public void mo1274b(View view) {
            if (this.f1419a) {
                return;
            }
            C0290d.this.f1400a.setVisibility(this.f1420b);
        }

        @Override // androidx.core.view.C0361a1, androidx.core.view.InterfaceC0422z0
        /* JADX INFO: renamed from: c */
        public void mo1275c(View view) {
            C0290d.this.f1400a.setVisibility(0);
        }
    }

    public C0290d(Toolbar toolbar, boolean z10) {
        this(toolbar, z10, C6373h.f24420a, C6370e.f24339n);
    }

    /* JADX INFO: renamed from: A */
    public void m1240A(Drawable drawable) {
        this.f1406g = drawable;
        m1245F();
    }

    /* JADX INFO: renamed from: B */
    public void m1241B(CharSequence charSequence) {
        this.f1409j = charSequence;
        if ((this.f1401b & 8) != 0) {
            this.f1400a.setSubtitle(charSequence);
        }
    }

    /* JADX INFO: renamed from: C */
    public void m1242C(CharSequence charSequence) {
        this.f1407h = true;
        m1243D(charSequence);
    }

    /* JADX INFO: renamed from: D */
    public final void m1243D(CharSequence charSequence) {
        this.f1408i = charSequence;
        if ((this.f1401b & 8) != 0) {
            this.f1400a.setTitle(charSequence);
            if (this.f1407h) {
                C0400o0.m2289p0(this.f1400a.getRootView(), charSequence);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m1244E() {
        if ((this.f1401b & 4) != 0) {
            if (TextUtils.isEmpty(this.f1410k)) {
                this.f1400a.setNavigationContentDescription(this.f1415p);
            } else {
                this.f1400a.setNavigationContentDescription(this.f1410k);
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m1245F() {
        if ((this.f1401b & 4) == 0) {
            this.f1400a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f1400a;
        Drawable drawable = this.f1406g;
        if (drawable == null) {
            drawable = this.f1416q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    /* JADX INFO: renamed from: G */
    public final void m1246G() {
        Drawable drawable;
        int i10 = this.f1401b;
        if ((i10 & 2) == 0) {
            drawable = null;
        } else if ((i10 & 1) == 0 || (drawable = this.f1405f) == null) {
            drawable = this.f1404e;
        }
        this.f1400a.setLogo(drawable);
    }

    @Override // p371q.InterfaceC10168g0
    /* JADX INFO: renamed from: a */
    public boolean mo1247a() {
        return this.f1400a.m1159d();
    }

    @Override // p371q.InterfaceC10168g0
    /* JADX INFO: renamed from: b */
    public boolean mo1248b() {
        return this.f1400a.m1179w();
    }

    @Override // p371q.InterfaceC10168g0
    /* JADX INFO: renamed from: c */
    public boolean mo1249c() {
        return this.f1400a.m1154R();
    }

    @Override // p371q.InterfaceC10168g0
    public void collapseActionView() {
        this.f1400a.m1160e();
    }

    @Override // p371q.InterfaceC10168g0
    /* JADX INFO: renamed from: d */
    public void mo1250d(Menu menu, InterfaceC0231i.a aVar) {
        if (this.f1413n == null) {
            C0287a c0287a = new C0287a(this.f1400a.getContext());
            this.f1413n = c0287a;
            c0287a.m834q(C6371f.f24379g);
        }
        this.f1413n.mo822d(aVar);
        this.f1400a.m1148L((C0227e) menu, this.f1413n);
    }

    @Override // p371q.InterfaceC10168g0
    /* JADX INFO: renamed from: e */
    public boolean mo1251e() {
        return this.f1400a.m1138B();
    }

    @Override // p371q.InterfaceC10168g0
    /* JADX INFO: renamed from: f */
    public void mo1252f() {
        this.f1412m = true;
    }

    @Override // p371q.InterfaceC10168g0
    /* JADX INFO: renamed from: g */
    public boolean mo1253g() {
        return this.f1400a.m1137A();
    }

    @Override // p371q.InterfaceC10168g0
    public Context getContext() {
        return this.f1400a.getContext();
    }

    @Override // p371q.InterfaceC10168g0
    public CharSequence getTitle() {
        return this.f1400a.getTitle();
    }

    @Override // p371q.InterfaceC10168g0
    /* JADX INFO: renamed from: h */
    public boolean mo1254h() {
        return this.f1400a.m1178v();
    }

    @Override // p371q.InterfaceC10168g0
    /* JADX INFO: renamed from: i */
    public void mo1255i(int i10) {
        View view;
        int i11 = this.f1401b ^ i10;
        this.f1401b = i10;
        if (i11 != 0) {
            if ((i11 & 4) != 0) {
                if ((i10 & 4) != 0) {
                    m1244E();
                }
                m1245F();
            }
            if ((i11 & 3) != 0) {
                m1246G();
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 8) != 0) {
                    this.f1400a.setTitle(this.f1408i);
                    this.f1400a.setSubtitle(this.f1409j);
                } else {
                    this.f1400a.setTitle((CharSequence) null);
                    this.f1400a.setSubtitle((CharSequence) null);
                }
            }
            if ((i11 & 16) == 0 || (view = this.f1403d) == null) {
                return;
            }
            if ((i10 & 16) != 0) {
                this.f1400a.addView(view);
            } else {
                this.f1400a.removeView(view);
            }
        }
    }

    @Override // p371q.InterfaceC10168g0
    /* JADX INFO: renamed from: j */
    public int mo1256j() {
        return this.f1414o;
    }

    @Override // p371q.InterfaceC10168g0
    /* JADX INFO: renamed from: k */
    public C0420y0 mo1257k(int i10, long j10) {
        return C0400o0.m2266e(this.f1400a).m2468b(i10 == 0 ? 1.0f : 0.0f).m2471e(j10).m2473g(new b(i10));
    }

    @Override // p371q.InterfaceC10168g0
    /* JADX INFO: renamed from: l */
    public void mo1258l(boolean z10) {
    }

    @Override // p371q.InterfaceC10168g0
    /* JADX INFO: renamed from: m */
    public void mo1259m() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // p371q.InterfaceC10168g0
    /* JADX INFO: renamed from: n */
    public void mo1260n(boolean z10) {
        this.f1400a.setCollapsible(z10);
    }

    @Override // p371q.InterfaceC10168g0
    /* JADX INFO: renamed from: o */
    public void mo1261o() {
        this.f1400a.m1161f();
    }

    @Override // p371q.InterfaceC10168g0
    /* JADX INFO: renamed from: p */
    public void mo1262p(C0289c c0289c) {
        View view = this.f1402c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f1400a;
            if (parent == toolbar) {
                toolbar.removeView(this.f1402c);
            }
        }
        this.f1402c = c0289c;
        if (c0289c == null || this.f1414o != 2) {
            return;
        }
        this.f1400a.addView(c0289c, 0);
        Toolbar.C0283g c0283g = (Toolbar.C0283g) this.f1402c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) c0283g).width = -2;
        ((ViewGroup.MarginLayoutParams) c0283g).height = -2;
        c0283g.f25686a = 8388691;
        c0289c.setAllowCollapse(true);
    }

    @Override // p371q.InterfaceC10168g0
    /* JADX INFO: renamed from: q */
    public void mo1263q(int i10) {
        m1270x(i10 != 0 ? C6936a.m29095b(getContext(), i10) : null);
    }

    @Override // p371q.InterfaceC10168g0
    /* JADX INFO: renamed from: r */
    public void mo1264r(int i10) {
        this.f1400a.setVisibility(i10);
    }

    @Override // p371q.InterfaceC10168g0
    /* JADX INFO: renamed from: s */
    public int mo1265s() {
        return this.f1401b;
    }

    @Override // p371q.InterfaceC10168g0
    public void setIcon(int i10) {
        setIcon(i10 != 0 ? C6936a.m29095b(getContext(), i10) : null);
    }

    @Override // p371q.InterfaceC10168g0
    public void setWindowCallback(Window.Callback callback) {
        this.f1411l = callback;
    }

    @Override // p371q.InterfaceC10168g0
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f1407h) {
            return;
        }
        m1243D(charSequence);
    }

    @Override // p371q.InterfaceC10168g0
    /* JADX INFO: renamed from: t */
    public void mo1266t() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    /* JADX INFO: renamed from: u */
    public final int m1267u() {
        if (this.f1400a.getNavigationIcon() == null) {
            return 11;
        }
        this.f1416q = this.f1400a.getNavigationIcon();
        return 15;
    }

    /* JADX INFO: renamed from: v */
    public void m1268v(View view) {
        View view2 = this.f1403d;
        if (view2 != null && (this.f1401b & 16) != 0) {
            this.f1400a.removeView(view2);
        }
        this.f1403d = view;
        if (view == null || (this.f1401b & 16) == 0) {
            return;
        }
        this.f1400a.addView(view);
    }

    /* JADX INFO: renamed from: w */
    public void m1269w(int i10) {
        if (i10 == this.f1415p) {
            return;
        }
        this.f1415p = i10;
        if (TextUtils.isEmpty(this.f1400a.getNavigationContentDescription())) {
            m1271y(this.f1415p);
        }
    }

    /* JADX INFO: renamed from: x */
    public void m1270x(Drawable drawable) {
        this.f1405f = drawable;
        m1246G();
    }

    /* JADX INFO: renamed from: y */
    public void m1271y(int i10) {
        m1272z(i10 == 0 ? null : getContext().getString(i10));
    }

    /* JADX INFO: renamed from: z */
    public void m1272z(CharSequence charSequence) {
        this.f1410k = charSequence;
        m1244E();
    }

    public C0290d(Toolbar toolbar, boolean z10, int i10, int i11) {
        Drawable drawable;
        this.f1414o = 0;
        this.f1415p = 0;
        this.f1400a = toolbar;
        this.f1408i = toolbar.getTitle();
        this.f1409j = toolbar.getSubtitle();
        this.f1407h = this.f1408i != null;
        this.f1406g = toolbar.getNavigationIcon();
        C10154b1 c10154b1M40545v = C10154b1.m40545v(toolbar.getContext(), null, C6375j.f24565a, C6366a.f24263c, 0);
        this.f1416q = c10154b1M40545v.m40552g(C6375j.f24620l);
        if (z10) {
            CharSequence charSequenceM40561p = c10154b1M40545v.m40561p(C6375j.f24650r);
            if (!TextUtils.isEmpty(charSequenceM40561p)) {
                m1242C(charSequenceM40561p);
            }
            CharSequence charSequenceM40561p2 = c10154b1M40545v.m40561p(C6375j.f24640p);
            if (!TextUtils.isEmpty(charSequenceM40561p2)) {
                m1241B(charSequenceM40561p2);
            }
            Drawable drawableM40552g = c10154b1M40545v.m40552g(C6375j.f24630n);
            if (drawableM40552g != null) {
                m1270x(drawableM40552g);
            }
            Drawable drawableM40552g2 = c10154b1M40545v.m40552g(C6375j.f24625m);
            if (drawableM40552g2 != null) {
                setIcon(drawableM40552g2);
            }
            if (this.f1406g == null && (drawable = this.f1416q) != null) {
                m1240A(drawable);
            }
            mo1255i(c10154b1M40545v.m40556k(C6375j.f24600h, 0));
            int iM40559n = c10154b1M40545v.m40559n(C6375j.f24595g, 0);
            if (iM40559n != 0) {
                m1268v(LayoutInflater.from(this.f1400a.getContext()).inflate(iM40559n, (ViewGroup) this.f1400a, false));
                mo1255i(this.f1401b | 16);
            }
            int iM40558m = c10154b1M40545v.m40558m(C6375j.f24610j, 0);
            if (iM40558m > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1400a.getLayoutParams();
                layoutParams.height = iM40558m;
                this.f1400a.setLayoutParams(layoutParams);
            }
            int iM40550e = c10154b1M40545v.m40550e(C6375j.f24590f, -1);
            int iM40550e2 = c10154b1M40545v.m40550e(C6375j.f24585e, -1);
            if (iM40550e >= 0 || iM40550e2 >= 0) {
                this.f1400a.m1147K(Math.max(iM40550e, 0), Math.max(iM40550e2, 0));
            }
            int iM40559n2 = c10154b1M40545v.m40559n(C6375j.f24655s, 0);
            if (iM40559n2 != 0) {
                Toolbar toolbar2 = this.f1400a;
                toolbar2.m1150N(toolbar2.getContext(), iM40559n2);
            }
            int iM40559n3 = c10154b1M40545v.m40559n(C6375j.f24645q, 0);
            if (iM40559n3 != 0) {
                Toolbar toolbar3 = this.f1400a;
                toolbar3.m1149M(toolbar3.getContext(), iM40559n3);
            }
            int iM40559n4 = c10154b1M40545v.m40559n(C6375j.f24635o, 0);
            if (iM40559n4 != 0) {
                this.f1400a.setPopupTheme(iM40559n4);
            }
        } else {
            this.f1401b = m1267u();
        }
        c10154b1M40545v.m40566x();
        m1269w(i10);
        this.f1410k = this.f1400a.getNavigationContentDescription();
        this.f1400a.setNavigationOnClickListener(new a());
    }

    @Override // p371q.InterfaceC10168g0
    public void setIcon(Drawable drawable) {
        this.f1404e = drawable;
        m1246G();
    }
}
