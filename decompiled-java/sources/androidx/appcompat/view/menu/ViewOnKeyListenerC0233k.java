package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import p183i.C6369d;
import p183i.C6372g;
import p352p.AbstractC9814d;
import p371q.C10193r0;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.k */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC0233k extends AbstractC9814d implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, InterfaceC0231i, View.OnKeyListener {

    /* JADX INFO: renamed from: v */
    public static final int f998v = C6372g.f24413o;

    /* JADX INFO: renamed from: b */
    public final Context f999b;

    /* JADX INFO: renamed from: c */
    public final C0227e f1000c;

    /* JADX INFO: renamed from: d */
    public final C0226d f1001d;

    /* JADX INFO: renamed from: e */
    public final boolean f1002e;

    /* JADX INFO: renamed from: f */
    public final int f1003f;

    /* JADX INFO: renamed from: g */
    public final int f1004g;

    /* JADX INFO: renamed from: h */
    public final int f1005h;

    /* JADX INFO: renamed from: i */
    public final C10193r0 f1006i;

    /* JADX INFO: renamed from: l */
    public PopupWindow.OnDismissListener f1009l;

    /* JADX INFO: renamed from: m */
    public View f1010m;

    /* JADX INFO: renamed from: n */
    public View f1011n;

    /* JADX INFO: renamed from: o */
    public InterfaceC0231i.a f1012o;

    /* JADX INFO: renamed from: p */
    public ViewTreeObserver f1013p;

    /* JADX INFO: renamed from: q */
    public boolean f1014q;

    /* JADX INFO: renamed from: r */
    public boolean f1015r;

    /* JADX INFO: renamed from: s */
    public int f1016s;

    /* JADX INFO: renamed from: u */
    public boolean f1018u;

    /* JADX INFO: renamed from: j */
    public final ViewTreeObserver.OnGlobalLayoutListener f1007j = new a();

    /* JADX INFO: renamed from: k */
    public final View.OnAttachStateChangeListener f1008k = new b();

    /* JADX INFO: renamed from: t */
    public int f1017t = 0;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.k$a */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!ViewOnKeyListenerC0233k.this.mo841a() || ViewOnKeyListenerC0233k.this.f1006i.m40766A()) {
                return;
            }
            View view = ViewOnKeyListenerC0233k.this.f1011n;
            if (view == null || !view.isShown()) {
                ViewOnKeyListenerC0233k.this.dismiss();
            } else {
                ViewOnKeyListenerC0233k.this.f1006i.show();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.k$b */
    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = ViewOnKeyListenerC0233k.this.f1013p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    ViewOnKeyListenerC0233k.this.f1013p = view.getViewTreeObserver();
                }
                ViewOnKeyListenerC0233k viewOnKeyListenerC0233k = ViewOnKeyListenerC0233k.this;
                viewOnKeyListenerC0233k.f1013p.removeGlobalOnLayoutListener(viewOnKeyListenerC0233k.f1007j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public ViewOnKeyListenerC0233k(Context context, C0227e c0227e, View view, int i10, int i11, boolean z10) {
        this.f999b = context;
        this.f1000c = c0227e;
        this.f1002e = z10;
        this.f1001d = new C0226d(c0227e, LayoutInflater.from(context), z10, f998v);
        this.f1004g = i10;
        this.f1005h = i11;
        Resources resources = context.getResources();
        this.f1003f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C6369d.f24299d));
        this.f1010m = view;
        this.f1006i = new C10193r0(context, null, i10, i11);
        c0227e.m897c(this, context);
    }

    @Override // p352p.InterfaceC9816f
    /* JADX INFO: renamed from: a */
    public boolean mo841a() {
        return !this.f1014q && this.f1006i.mo841a();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: b */
    public void mo820b(C0227e c0227e, boolean z10) {
        if (c0227e != this.f1000c) {
            return;
        }
        dismiss();
        InterfaceC0231i.a aVar = this.f1012o;
        if (aVar != null) {
            aVar.mo926b(c0227e, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: d */
    public void mo822d(InterfaceC0231i.a aVar) {
        this.f1012o = aVar;
    }

    @Override // p352p.InterfaceC9816f
    public void dismiss() {
        if (mo841a()) {
            this.f1006i.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: e */
    public boolean mo823e(SubMenuC0234l subMenuC0234l) {
        if (subMenuC0234l.hasVisibleItems()) {
            C0230h c0230h = new C0230h(this.f999b, subMenuC0234l, this.f1011n, this.f1002e, this.f1004g, this.f1005h);
            c0230h.m966j(this.f1012o);
            c0230h.m963g(AbstractC9814d.m39225w(subMenuC0234l));
            c0230h.m965i(this.f1009l);
            this.f1009l = null;
            this.f1000c.m901e(false);
            int iM40784c = this.f1006i.m40784c();
            int iM40788l = this.f1006i.m40788l();
            if ((Gravity.getAbsoluteGravity(this.f1017t, this.f1010m.getLayoutDirection()) & 7) == 5) {
                iM40784c += this.f1010m.getWidth();
            }
            if (c0230h.m970n(iM40784c, iM40788l)) {
                InterfaceC0231i.a aVar = this.f1012o;
                if (aVar == null) {
                    return true;
                }
                aVar.mo927c(subMenuC0234l);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: f */
    public void mo824f(boolean z10) {
        this.f1015r = false;
        C0226d c0226d = this.f1001d;
        if (c0226d != null) {
            c0226d.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: g */
    public boolean mo842g() {
        return false;
    }

    @Override // p352p.AbstractC9814d
    /* JADX INFO: renamed from: j */
    public void mo843j(C0227e c0227e) {
    }

    @Override // p352p.AbstractC9814d
    /* JADX INFO: renamed from: n */
    public void mo845n(View view) {
        this.f1010m = view;
    }

    @Override // p352p.InterfaceC9816f
    /* JADX INFO: renamed from: o */
    public ListView mo846o() {
        return this.f1006i.mo846o();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f1014q = true;
        this.f1000c.close();
        ViewTreeObserver viewTreeObserver = this.f1013p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f1013p = this.f1011n.getViewTreeObserver();
            }
            this.f1013p.removeGlobalOnLayoutListener(this.f1007j);
            this.f1013p = null;
        }
        this.f1011n.removeOnAttachStateChangeListener(this.f1008k);
        PopupWindow.OnDismissListener onDismissListener = this.f1009l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p352p.AbstractC9814d
    /* JADX INFO: renamed from: q */
    public void mo847q(boolean z10) {
        this.f1001d.m865d(z10);
    }

    @Override // p352p.AbstractC9814d
    /* JADX INFO: renamed from: r */
    public void mo848r(int i10) {
        this.f1017t = i10;
    }

    @Override // p352p.AbstractC9814d
    /* JADX INFO: renamed from: s */
    public void mo849s(int i10) {
        this.f1006i.m40785e(i10);
    }

    @Override // p352p.InterfaceC9816f
    public void show() {
        if (!m971y()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // p352p.AbstractC9814d
    /* JADX INFO: renamed from: t */
    public void mo850t(PopupWindow.OnDismissListener onDismissListener) {
        this.f1009l = onDismissListener;
    }

    @Override // p352p.AbstractC9814d
    /* JADX INFO: renamed from: u */
    public void mo851u(boolean z10) {
        this.f1018u = z10;
    }

    @Override // p352p.AbstractC9814d
    /* JADX INFO: renamed from: v */
    public void mo852v(int i10) {
        this.f1006i.m40787i(i10);
    }

    /* JADX INFO: renamed from: y */
    public final boolean m971y() {
        View view;
        if (mo841a()) {
            return true;
        }
        if (this.f1014q || (view = this.f1010m) == null) {
            return false;
        }
        this.f1011n = view;
        this.f1006i.m40775J(this);
        this.f1006i.m40776K(this);
        this.f1006i.m40774I(true);
        View view2 = this.f1011n;
        boolean z10 = this.f1013p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f1013p = viewTreeObserver;
        if (z10) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f1007j);
        }
        view2.addOnAttachStateChangeListener(this.f1008k);
        this.f1006i.m40768C(view2);
        this.f1006i.m40771F(this.f1017t);
        if (!this.f1015r) {
            this.f1016s = AbstractC9814d.m39224m(this.f1001d, null, this.f999b, this.f1003f);
            this.f1015r = true;
        }
        this.f1006i.m40770E(this.f1016s);
        this.f1006i.m40773H(2);
        this.f1006i.m40772G(m39227l());
        this.f1006i.show();
        ListView listViewMo846o = this.f1006i.mo846o();
        listViewMo846o.setOnKeyListener(this);
        if (this.f1018u && this.f1000c.m920x() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f999b).inflate(C6372g.f24412n, (ViewGroup) listViewMo846o, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f1000c.m920x());
            }
            frameLayout.setEnabled(false);
            listViewMo846o.addHeaderView(frameLayout, null, false);
        }
        this.f1006i.mo40789m(this.f1001d);
        this.f1006i.show();
        return true;
    }
}
