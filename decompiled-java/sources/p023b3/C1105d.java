package p023b3;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.graphics.Insets;
import java.util.ArrayList;
import java.util.List;
import p207j2.C6721e;

/* JADX INFO: renamed from: b3.d */
/* JADX INFO: loaded from: classes.dex */
public class C1105d extends FrameLayout {

    /* JADX INFO: renamed from: c */
    public static final Object f4610c = new Object();

    /* JADX INFO: renamed from: a */
    public final List<AbstractC1103b> f4611a;

    /* JADX INFO: renamed from: b */
    public C1104c f4612b;

    /* JADX INFO: renamed from: b3.d$a */
    public class a implements AbstractC1103b.a.InterfaceC13996a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ FrameLayout.LayoutParams f4613a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f4614b;

        public a(FrameLayout.LayoutParams layoutParams, View view) {
            this.f4613a = layoutParams;
            this.f4614b = view;
        }

        @Override // p023b3.AbstractC1103b.a.InterfaceC13996a
        /* JADX INFO: renamed from: a */
        public void mo6248a(int i10) {
            FrameLayout.LayoutParams layoutParams = this.f4613a;
            layoutParams.height = i10;
            this.f4614b.setLayoutParams(layoutParams);
        }

        @Override // p023b3.AbstractC1103b.a.InterfaceC13996a
        /* JADX INFO: renamed from: b */
        public void mo6249b(boolean z10) {
            this.f4614b.setVisibility(z10 ? 0 : 4);
        }

        @Override // p023b3.AbstractC1103b.a.InterfaceC13996a
        /* JADX INFO: renamed from: c */
        public void mo6250c(Insets insets) {
            FrameLayout.LayoutParams layoutParams = this.f4613a;
            layoutParams.leftMargin = insets.left;
            layoutParams.topMargin = insets.top;
            layoutParams.rightMargin = insets.right;
            layoutParams.bottomMargin = insets.bottom;
            this.f4614b.setLayoutParams(layoutParams);
        }

        @Override // p023b3.AbstractC1103b.a.InterfaceC13996a
        /* JADX INFO: renamed from: d */
        public void mo6251d(float f10) {
            this.f4614b.setAlpha(f10);
        }

        @Override // p023b3.AbstractC1103b.a.InterfaceC13996a
        /* JADX INFO: renamed from: e */
        public void mo6252e(int i10) {
            FrameLayout.LayoutParams layoutParams = this.f4613a;
            layoutParams.width = i10;
            this.f4614b.setLayoutParams(layoutParams);
        }

        @Override // p023b3.AbstractC1103b.a.InterfaceC13996a
        /* JADX INFO: renamed from: f */
        public void mo6253f(float f10) {
            this.f4614b.setTranslationX(f10);
        }

        @Override // p023b3.AbstractC1103b.a.InterfaceC13996a
        /* JADX INFO: renamed from: g */
        public void mo6254g(float f10) {
            this.f4614b.setTranslationY(f10);
        }

        @Override // p023b3.AbstractC1103b.a.InterfaceC13996a
        /* JADX INFO: renamed from: h */
        public void mo6255h(Drawable drawable) {
            this.f4614b.setBackground(drawable);
        }
    }

    public C1105d(Context context, List<AbstractC1103b> list) {
        super(context);
        this.f4611a = new ArrayList();
        setProtections(list);
    }

    private C1108g getOrInstallSystemBarStateMonitor() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(C6721e.f25917R);
        if (tag instanceof C1108g) {
            return (C1108g) tag;
        }
        C1108g c1108g = new C1108g(viewGroup);
        viewGroup.setTag(C6721e.f25917R, c1108g);
        return c1108g;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x008c  */
    /* JADX INFO: renamed from: a */
    public final void m6266a(Context context, int i10, AbstractC1103b abstractC1103b) {
        int iM6238q;
        int i11;
        int iM6234m;
        AbstractC1103b.a aVarM6209c = abstractC1103b.m6209c();
        int iM6211e = abstractC1103b.m6211e();
        int i12 = -1;
        if (iM6211e != 1) {
            if (iM6211e == 2) {
                iM6234m = aVarM6209c.m6234m();
                i11 = 48;
            } else if (iM6211e == 4) {
                iM6238q = aVarM6209c.m6238q();
                i11 = 5;
            } else {
                if (iM6211e != 8) {
                    throw new IllegalArgumentException("Unexpected side: " + abstractC1103b.m6211e());
                }
                iM6234m = aVarM6209c.m6234m();
                i11 = 80;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i12, iM6234m, i11);
            Insets insetsM6235n = aVarM6209c.m6235n();
            layoutParams.leftMargin = insetsM6235n.left;
            layoutParams.topMargin = insetsM6235n.top;
            layoutParams.rightMargin = insetsM6235n.right;
            layoutParams.bottomMargin = insetsM6235n.bottom;
            View view = new View(context);
            view.setTag(f4610c);
            view.setTranslationX(aVarM6209c.m6236o());
            view.setTranslationY(aVarM6209c.m6237p());
            view.setAlpha(aVarM6209c.m6232k());
            view.setVisibility(aVarM6209c.m6239r() ? 0 : 4);
            view.setBackground(aVarM6209c.m6233l());
            aVarM6209c.m6241t(new a(layoutParams, view));
            addView(view, i10, layoutParams);
        }
        iM6238q = aVarM6209c.m6238q();
        i11 = 3;
        i12 = iM6238q;
        iM6234m = -1;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i12, iM6234m, i11);
        Insets insetsM6235n2 = aVarM6209c.m6235n();
        layoutParams2.leftMargin = insetsM6235n2.left;
        layoutParams2.topMargin = insetsM6235n2.top;
        layoutParams2.rightMargin = insetsM6235n2.right;
        layoutParams2.bottomMargin = insetsM6235n2.bottom;
        View view2 = new View(context);
        view2.setTag(f4610c);
        view2.setTranslationX(aVarM6209c.m6236o());
        view2.setTranslationY(aVarM6209c.m6237p());
        view2.setAlpha(aVarM6209c.m6232k());
        view2.setVisibility(aVarM6209c.m6239r() ? 0 : 4);
        view2.setBackground(aVarM6209c.m6233l());
        aVarM6209c.m6241t(new a(layoutParams2, view2));
        addView(view2, i10, layoutParams2);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (view != null && view.getTag() != f4610c) {
            C1104c c1104c = this.f4612b;
            int childCount = getChildCount() - (c1104c != null ? c1104c.m6264i() : 0);
            if (i10 > childCount || i10 < 0) {
                i10 = childCount;
            }
        }
        super.addView(view, i10, layoutParams);
    }

    /* JADX INFO: renamed from: b */
    public final void m6267b() {
        if (this.f4611a.isEmpty()) {
            return;
        }
        this.f4612b = new C1104c(getOrInstallSystemBarStateMonitor(), this.f4611a);
        int childCount = getChildCount();
        int iM6264i = this.f4612b.m6264i();
        for (int i10 = 0; i10 < iM6264i; i10++) {
            m6266a(getContext(), i10 + childCount, this.f4612b.m6263h(i10));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m6268c() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(C6721e.f25917R);
        if (tag instanceof C1108g) {
            C1108g c1108g = (C1108g) tag;
            if (c1108g.m6280k()) {
                return;
            }
            c1108g.m6277h();
            viewGroup.setTag(C6721e.f25917R, null);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m6269d() {
        if (this.f4612b != null) {
            removeViews(getChildCount() - this.f4612b.m6264i(), this.f4612b.m6264i());
            int iM6264i = this.f4612b.m6264i();
            for (int i10 = 0; i10 < iM6264i; i10++) {
                this.f4612b.m6263h(i10).m6209c().m6241t(null);
            }
            this.f4612b.m6262g();
            this.f4612b = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f4612b != null) {
            m6269d();
        }
        m6267b();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m6269d();
        m6268c();
    }

    public void setProtections(List<AbstractC1103b> list) {
        this.f4611a.clear();
        this.f4611a.addAll(list);
        if (isAttachedToWindow()) {
            m6269d();
            m6267b();
            requestApplyInsets();
        }
    }
}
