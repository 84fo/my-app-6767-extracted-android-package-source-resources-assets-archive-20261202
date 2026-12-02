package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.C0389k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p183i.C6369d;
import p183i.C6372g;
import p352p.AbstractC9814d;
import p371q.C10193r0;
import p371q.InterfaceC10191q0;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.b */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC0224b extends AbstractC9814d implements InterfaceC0231i, View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: B */
    public static final int f868B = C6372g.f24405g;

    /* JADX INFO: renamed from: A */
    public boolean f869A;

    /* JADX INFO: renamed from: b */
    public final Context f870b;

    /* JADX INFO: renamed from: c */
    public final int f871c;

    /* JADX INFO: renamed from: d */
    public final int f872d;

    /* JADX INFO: renamed from: e */
    public final int f873e;

    /* JADX INFO: renamed from: f */
    public final boolean f874f;

    /* JADX INFO: renamed from: g */
    public final Handler f875g;

    /* JADX INFO: renamed from: o */
    public View f883o;

    /* JADX INFO: renamed from: p */
    public View f884p;

    /* JADX INFO: renamed from: r */
    public boolean f886r;

    /* JADX INFO: renamed from: s */
    public boolean f887s;

    /* JADX INFO: renamed from: t */
    public int f888t;

    /* JADX INFO: renamed from: u */
    public int f889u;

    /* JADX INFO: renamed from: w */
    public boolean f891w;

    /* JADX INFO: renamed from: x */
    public InterfaceC0231i.a f892x;

    /* JADX INFO: renamed from: y */
    public ViewTreeObserver f893y;

    /* JADX INFO: renamed from: z */
    public PopupWindow.OnDismissListener f894z;

    /* JADX INFO: renamed from: h */
    public final List<C0227e> f876h = new ArrayList();

    /* JADX INFO: renamed from: i */
    public final List<d> f877i = new ArrayList();

    /* JADX INFO: renamed from: j */
    public final ViewTreeObserver.OnGlobalLayoutListener f878j = new a();

    /* JADX INFO: renamed from: k */
    public final View.OnAttachStateChangeListener f879k = new b();

    /* JADX INFO: renamed from: l */
    public final InterfaceC10191q0 f880l = new c();

    /* JADX INFO: renamed from: m */
    public int f881m = 0;

    /* JADX INFO: renamed from: n */
    public int f882n = 0;

    /* JADX INFO: renamed from: v */
    public boolean f890v = false;

    /* JADX INFO: renamed from: q */
    public int f885q = m838C();

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$a */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!ViewOnKeyListenerC0224b.this.mo841a() || ViewOnKeyListenerC0224b.this.f877i.size() <= 0 || ViewOnKeyListenerC0224b.this.f877i.get(0).f902a.m40766A()) {
                return;
            }
            View view = ViewOnKeyListenerC0224b.this.f884p;
            if (view == null || !view.isShown()) {
                ViewOnKeyListenerC0224b.this.dismiss();
                return;
            }
            Iterator<d> it = ViewOnKeyListenerC0224b.this.f877i.iterator();
            while (it.hasNext()) {
                it.next().f902a.show();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$b */
    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = ViewOnKeyListenerC0224b.this.f893y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    ViewOnKeyListenerC0224b.this.f893y = view.getViewTreeObserver();
                }
                ViewOnKeyListenerC0224b viewOnKeyListenerC0224b = ViewOnKeyListenerC0224b.this;
                viewOnKeyListenerC0224b.f893y.removeGlobalOnLayoutListener(viewOnKeyListenerC0224b.f878j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$c */
    public class c implements InterfaceC10191q0 {

        /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$c$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ d f898a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ MenuItem f899b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C0227e f900c;

            public a(d dVar, MenuItem menuItem, C0227e c0227e) {
                this.f898a = dVar;
                this.f899b = menuItem;
                this.f900c = c0227e;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f898a;
                if (dVar != null) {
                    ViewOnKeyListenerC0224b.this.f869A = true;
                    dVar.f903b.m901e(false);
                    ViewOnKeyListenerC0224b.this.f869A = false;
                }
                if (this.f899b.isEnabled() && this.f899b.hasSubMenu()) {
                    this.f900c.m879M(this.f899b, 4);
                }
            }
        }

        public c() {
        }

        @Override // p371q.InterfaceC10191q0
        /* JADX INFO: renamed from: d */
        public void mo855d(@NonNull C0227e c0227e, @NonNull MenuItem menuItem) {
            ViewOnKeyListenerC0224b.this.f875g.removeCallbacksAndMessages(null);
            int size = ViewOnKeyListenerC0224b.this.f877i.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                } else if (c0227e == ViewOnKeyListenerC0224b.this.f877i.get(i10).f903b) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1) {
                return;
            }
            int i11 = i10 + 1;
            ViewOnKeyListenerC0224b.this.f875g.postAtTime(new a(i11 < ViewOnKeyListenerC0224b.this.f877i.size() ? ViewOnKeyListenerC0224b.this.f877i.get(i11) : null, menuItem, c0227e), c0227e, SystemClock.uptimeMillis() + 200);
        }

        @Override // p371q.InterfaceC10191q0
        /* JADX INFO: renamed from: n */
        public void mo856n(@NonNull C0227e c0227e, @NonNull MenuItem menuItem) {
            ViewOnKeyListenerC0224b.this.f875g.removeCallbacksAndMessages(c0227e);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public final C10193r0 f902a;

        /* JADX INFO: renamed from: b */
        public final C0227e f903b;

        /* JADX INFO: renamed from: c */
        public final int f904c;

        public d(@NonNull C10193r0 c10193r0, @NonNull C0227e c0227e, int i10) {
            this.f902a = c10193r0;
            this.f903b = c0227e;
            this.f904c = i10;
        }

        /* JADX INFO: renamed from: a */
        public ListView m857a() {
            return this.f902a.mo846o();
        }
    }

    public ViewOnKeyListenerC0224b(@NonNull Context context, @NonNull View view, int i10, int i11, boolean z10) {
        this.f870b = context;
        this.f883o = view;
        this.f872d = i10;
        this.f873e = i11;
        this.f874f = z10;
        Resources resources = context.getResources();
        this.f871c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C6369d.f24299d));
        this.f875g = new Handler();
    }

    /* JADX INFO: renamed from: A */
    public final MenuItem m836A(@NonNull C0227e c0227e, @NonNull C0227e c0227e2) {
        int size = c0227e.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = c0227e.getItem(i10);
            if (item.hasSubMenu() && c0227e2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public final View m837B(@NonNull d dVar, @NonNull C0227e c0227e) {
        C0226d c0226d;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemM836A = m836A(dVar.f903b, c0227e);
        if (menuItemM836A == null) {
            return null;
        }
        ListView listViewM857a = dVar.m857a();
        ListAdapter adapter = listViewM857a.getAdapter();
        int i10 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            c0226d = (C0226d) headerViewListAdapter.getWrappedAdapter();
        } else {
            c0226d = (C0226d) adapter;
            headersCount = 0;
        }
        int count = c0226d.getCount();
        while (true) {
            if (i10 >= count) {
                i10 = -1;
                break;
            }
            if (menuItemM836A == c0226d.getItem(i10)) {
                break;
            }
            i10++;
        }
        if (i10 != -1 && (firstVisiblePosition = (i10 + headersCount) - listViewM857a.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewM857a.getChildCount()) {
            return listViewM857a.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public final int m838C() {
        return this.f883o.getLayoutDirection() == 1 ? 0 : 1;
    }

    /* JADX INFO: renamed from: D */
    public final int m839D(int i10) {
        List<d> list = this.f877i;
        ListView listViewM857a = list.get(list.size() - 1).m857a();
        int[] iArr = new int[2];
        listViewM857a.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f884p.getWindowVisibleDisplayFrame(rect);
        if (this.f885q == 1) {
            return (iArr[0] + listViewM857a.getWidth()) + i10 > rect.right ? 0 : 1;
        }
        return iArr[0] - i10 < 0 ? 1 : 0;
    }

    /* JADX INFO: renamed from: E */
    public final void m840E(@NonNull C0227e c0227e) {
        d dVar;
        View viewM837B;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f870b);
        C0226d c0226d = new C0226d(c0227e, layoutInflaterFrom, this.f874f, f868B);
        if (!mo841a() && this.f890v) {
            c0226d.m865d(true);
        } else if (mo841a()) {
            c0226d.m865d(AbstractC9814d.m39225w(c0227e));
        }
        int iM39224m = AbstractC9814d.m39224m(c0226d, null, this.f870b, this.f871c);
        C10193r0 c10193r0M853y = m853y();
        c10193r0M853y.mo40789m(c0226d);
        c10193r0M853y.m40770E(iM39224m);
        c10193r0M853y.m40771F(this.f882n);
        if (this.f877i.size() > 0) {
            List<d> list = this.f877i;
            dVar = list.get(list.size() - 1);
            viewM837B = m837B(dVar, c0227e);
        } else {
            dVar = null;
            viewM837B = null;
        }
        if (viewM837B != null) {
            c10193r0M853y.m40808U(false);
            c10193r0M853y.m40805R(null);
            int iM839D = m839D(iM39224m);
            boolean z10 = iM839D == 1;
            this.f885q = iM839D;
            c10193r0M853y.m40768C(viewM837B);
            if ((this.f882n & 5) != 5) {
                iM39224m = z10 ? viewM837B.getWidth() : 0 - iM39224m;
            } else if (!z10) {
                iM39224m = 0 - viewM837B.getWidth();
            }
            c10193r0M853y.m40785e(iM39224m);
            c10193r0M853y.m40778M(true);
            c10193r0M853y.m40787i(0);
        } else {
            if (this.f886r) {
                c10193r0M853y.m40785e(this.f888t);
            }
            if (this.f887s) {
                c10193r0M853y.m40787i(this.f889u);
            }
            c10193r0M853y.m40772G(m39227l());
        }
        this.f877i.add(new d(c10193r0M853y, c0227e, this.f885q));
        c10193r0M853y.show();
        ListView listViewMo846o = c10193r0M853y.mo846o();
        listViewMo846o.setOnKeyListener(this);
        if (dVar == null && this.f891w && c0227e.m920x() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(C6372g.f24412n, (ViewGroup) listViewMo846o, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(c0227e.m920x());
            listViewMo846o.addHeaderView(frameLayout, null, false);
            c10193r0M853y.show();
        }
    }

    @Override // p352p.InterfaceC9816f
    /* JADX INFO: renamed from: a */
    public boolean mo841a() {
        return this.f877i.size() > 0 && this.f877i.get(0).f902a.mo841a();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: b */
    public void mo820b(C0227e c0227e, boolean z10) {
        int iM854z = m854z(c0227e);
        if (iM854z < 0) {
            return;
        }
        int i10 = iM854z + 1;
        if (i10 < this.f877i.size()) {
            this.f877i.get(i10).f903b.m901e(false);
        }
        d dVarRemove = this.f877i.remove(iM854z);
        dVarRemove.f903b.m882P(this);
        if (this.f869A) {
            dVarRemove.f902a.m40806S(null);
            dVarRemove.f902a.m40769D(0);
        }
        dVarRemove.f902a.dismiss();
        int size = this.f877i.size();
        if (size > 0) {
            this.f885q = this.f877i.get(size - 1).f904c;
        } else {
            this.f885q = m838C();
        }
        if (size != 0) {
            if (z10) {
                this.f877i.get(0).f903b.m901e(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC0231i.a aVar = this.f892x;
        if (aVar != null) {
            aVar.mo926b(c0227e, true);
        }
        ViewTreeObserver viewTreeObserver = this.f893y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f893y.removeGlobalOnLayoutListener(this.f878j);
            }
            this.f893y = null;
        }
        this.f884p.removeOnAttachStateChangeListener(this.f879k);
        this.f894z.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: d */
    public void mo822d(InterfaceC0231i.a aVar) {
        this.f892x = aVar;
    }

    @Override // p352p.InterfaceC9816f
    public void dismiss() {
        int size = this.f877i.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f877i.toArray(new d[size]);
            for (int i10 = size - 1; i10 >= 0; i10--) {
                d dVar = dVarArr[i10];
                if (dVar.f902a.mo841a()) {
                    dVar.f902a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: e */
    public boolean mo823e(SubMenuC0234l subMenuC0234l) {
        for (d dVar : this.f877i) {
            if (subMenuC0234l == dVar.f903b) {
                dVar.m857a().requestFocus();
                return true;
            }
        }
        if (!subMenuC0234l.hasVisibleItems()) {
            return false;
        }
        mo843j(subMenuC0234l);
        InterfaceC0231i.a aVar = this.f892x;
        if (aVar != null) {
            aVar.mo927c(subMenuC0234l);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: f */
    public void mo824f(boolean z10) {
        Iterator<d> it = this.f877i.iterator();
        while (it.hasNext()) {
            AbstractC9814d.m39226x(it.next().m857a().getAdapter()).notifyDataSetChanged();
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
        c0227e.m897c(this, this.f870b);
        if (mo841a()) {
            m840E(c0227e);
        } else {
            this.f876h.add(c0227e);
        }
    }

    @Override // p352p.AbstractC9814d
    /* JADX INFO: renamed from: k */
    public boolean mo844k() {
        return false;
    }

    @Override // p352p.AbstractC9814d
    /* JADX INFO: renamed from: n */
    public void mo845n(@NonNull View view) {
        if (this.f883o != view) {
            this.f883o = view;
            this.f882n = C0389k.m2173b(this.f881m, view.getLayoutDirection());
        }
    }

    @Override // p352p.InterfaceC9816f
    /* JADX INFO: renamed from: o */
    public ListView mo846o() {
        if (this.f877i.isEmpty()) {
            return null;
        }
        List<d> list = this.f877i;
        return list.get(list.size() - 1).m857a();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f877i.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                dVar = null;
                break;
            }
            dVar = this.f877i.get(i10);
            if (!dVar.f902a.mo841a()) {
                break;
            } else {
                i10++;
            }
        }
        if (dVar != null) {
            dVar.f903b.m901e(false);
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
        this.f890v = z10;
    }

    @Override // p352p.AbstractC9814d
    /* JADX INFO: renamed from: r */
    public void mo848r(int i10) {
        if (this.f881m != i10) {
            this.f881m = i10;
            this.f882n = C0389k.m2173b(i10, this.f883o.getLayoutDirection());
        }
    }

    @Override // p352p.AbstractC9814d
    /* JADX INFO: renamed from: s */
    public void mo849s(int i10) {
        this.f886r = true;
        this.f888t = i10;
    }

    @Override // p352p.InterfaceC9816f
    public void show() {
        if (mo841a()) {
            return;
        }
        Iterator<C0227e> it = this.f876h.iterator();
        while (it.hasNext()) {
            m840E(it.next());
        }
        this.f876h.clear();
        View view = this.f883o;
        this.f884p = view;
        if (view != null) {
            boolean z10 = this.f893y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f893y = viewTreeObserver;
            if (z10) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f878j);
            }
            this.f884p.addOnAttachStateChangeListener(this.f879k);
        }
    }

    @Override // p352p.AbstractC9814d
    /* JADX INFO: renamed from: t */
    public void mo850t(PopupWindow.OnDismissListener onDismissListener) {
        this.f894z = onDismissListener;
    }

    @Override // p352p.AbstractC9814d
    /* JADX INFO: renamed from: u */
    public void mo851u(boolean z10) {
        this.f891w = z10;
    }

    @Override // p352p.AbstractC9814d
    /* JADX INFO: renamed from: v */
    public void mo852v(int i10) {
        this.f887s = true;
        this.f889u = i10;
    }

    /* JADX INFO: renamed from: y */
    public final C10193r0 m853y() {
        C10193r0 c10193r0 = new C10193r0(this.f870b, null, this.f872d, this.f873e);
        c10193r0.m40807T(this.f880l);
        c10193r0.m40776K(this);
        c10193r0.m40775J(this);
        c10193r0.m40768C(this.f883o);
        c10193r0.m40771F(this.f882n);
        c10193r0.m40774I(true);
        c10193r0.m40773H(2);
        return c10193r0;
    }

    /* JADX INFO: renamed from: z */
    public final int m854z(@NonNull C0227e c0227e) {
        int size = this.f877i.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (c0227e == this.f877i.get(i10).f903b) {
                return i10;
            }
        }
        return -1;
    }
}
