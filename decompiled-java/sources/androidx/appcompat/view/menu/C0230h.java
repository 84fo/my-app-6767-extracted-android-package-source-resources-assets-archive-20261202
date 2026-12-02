package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.core.view.C0389k;
import p183i.C6369d;
import p352p.AbstractC9814d;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.h */
/* JADX INFO: loaded from: classes.dex */
public class C0230h {

    /* JADX INFO: renamed from: a */
    public final Context f985a;

    /* JADX INFO: renamed from: b */
    public final C0227e f986b;

    /* JADX INFO: renamed from: c */
    public final boolean f987c;

    /* JADX INFO: renamed from: d */
    public final int f988d;

    /* JADX INFO: renamed from: e */
    public final int f989e;

    /* JADX INFO: renamed from: f */
    public View f990f;

    /* JADX INFO: renamed from: g */
    public int f991g;

    /* JADX INFO: renamed from: h */
    public boolean f992h;

    /* JADX INFO: renamed from: i */
    public InterfaceC0231i.a f993i;

    /* JADX INFO: renamed from: j */
    public AbstractC9814d f994j;

    /* JADX INFO: renamed from: k */
    public PopupWindow.OnDismissListener f995k;

    /* JADX INFO: renamed from: l */
    public final PopupWindow.OnDismissListener f996l;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.h$a */
    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            C0230h.this.mo961e();
        }
    }

    public C0230h(@NonNull Context context, @NonNull C0227e c0227e, @NonNull View view, boolean z10, int i10) {
        this(context, c0227e, view, z10, i10, 0);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final AbstractC9814d m957a() {
        Display defaultDisplay = ((WindowManager) this.f985a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        AbstractC9814d viewOnKeyListenerC0224b = Math.min(point.x, point.y) >= this.f985a.getResources().getDimensionPixelSize(C6369d.f24298c) ? new ViewOnKeyListenerC0224b(this.f985a, this.f990f, this.f988d, this.f989e, this.f987c) : new ViewOnKeyListenerC0233k(this.f985a, this.f986b, this.f990f, this.f988d, this.f989e, this.f987c);
        viewOnKeyListenerC0224b.mo843j(this.f986b);
        viewOnKeyListenerC0224b.mo850t(this.f996l);
        viewOnKeyListenerC0224b.mo845n(this.f990f);
        viewOnKeyListenerC0224b.mo822d(this.f993i);
        viewOnKeyListenerC0224b.mo847q(this.f992h);
        viewOnKeyListenerC0224b.mo848r(this.f991g);
        return viewOnKeyListenerC0224b;
    }

    /* JADX INFO: renamed from: b */
    public void m958b() {
        if (m960d()) {
            this.f994j.dismiss();
        }
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public AbstractC9814d m959c() {
        if (this.f994j == null) {
            this.f994j = m957a();
        }
        return this.f994j;
    }

    /* JADX INFO: renamed from: d */
    public boolean m960d() {
        AbstractC9814d abstractC9814d = this.f994j;
        return abstractC9814d != null && abstractC9814d.mo841a();
    }

    /* JADX INFO: renamed from: e */
    public void mo961e() {
        this.f994j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f995k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m962f(@NonNull View view) {
        this.f990f = view;
    }

    /* JADX INFO: renamed from: g */
    public void m963g(boolean z10) {
        this.f992h = z10;
        AbstractC9814d abstractC9814d = this.f994j;
        if (abstractC9814d != null) {
            abstractC9814d.mo847q(z10);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m964h(int i10) {
        this.f991g = i10;
    }

    /* JADX INFO: renamed from: i */
    public void m965i(PopupWindow.OnDismissListener onDismissListener) {
        this.f995k = onDismissListener;
    }

    /* JADX INFO: renamed from: j */
    public void m966j(InterfaceC0231i.a aVar) {
        this.f993i = aVar;
        AbstractC9814d abstractC9814d = this.f994j;
        if (abstractC9814d != null) {
            abstractC9814d.mo822d(aVar);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m967k() {
        if (!m969m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m968l(int i10, int i11, boolean z10, boolean z11) {
        AbstractC9814d abstractC9814dM959c = m959c();
        abstractC9814dM959c.mo851u(z11);
        if (z10) {
            if ((C0389k.m2173b(this.f991g, this.f990f.getLayoutDirection()) & 7) == 5) {
                i10 -= this.f990f.getWidth();
            }
            abstractC9814dM959c.mo849s(i10);
            abstractC9814dM959c.mo852v(i11);
            int i12 = (int) ((this.f985a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            abstractC9814dM959c.m39228p(new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12));
        }
        abstractC9814dM959c.show();
    }

    /* JADX INFO: renamed from: m */
    public boolean m969m() {
        if (m960d()) {
            return true;
        }
        if (this.f990f == null) {
            return false;
        }
        m968l(0, 0, false, false);
        return true;
    }

    /* JADX INFO: renamed from: n */
    public boolean m970n(int i10, int i11) {
        if (m960d()) {
            return true;
        }
        if (this.f990f == null) {
            return false;
        }
        m968l(i10, i11, true, true);
        return true;
    }

    public C0230h(@NonNull Context context, @NonNull C0227e c0227e, @NonNull View view, boolean z10, int i10, int i11) {
        this.f991g = 8388611;
        this.f996l = new a();
        this.f985a = context;
        this.f986b = c0227e;
        this.f990f = view;
        this.f987c = z10;
        this.f988d = i10;
        this.f989e = i11;
    }
}
