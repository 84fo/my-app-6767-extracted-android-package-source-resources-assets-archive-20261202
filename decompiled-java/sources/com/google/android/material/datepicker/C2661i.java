package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.core.view.C0359a;
import androidx.core.view.C0400o0;
import androidx.recyclerview.widget.C0800o;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;
import p217jc.C6835d;
import p217jc.C6837f;
import p217jc.C6838g;
import p217jc.C6839h;
import p217jc.C6840i;
import p549x2.C12774c;
import p580y2.C13038p;

/* JADX INFO: renamed from: com.google.android.material.datepicker.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C2661i<S> extends AbstractC2670r<S> {

    /* JADX INFO: renamed from: t0 */
    public static final Object f10129t0 = "MONTHS_VIEW_GROUP_TAG";

    /* JADX INFO: renamed from: u0 */
    public static final Object f10130u0 = "NAVIGATION_PREV_TAG";

    /* JADX INFO: renamed from: v0 */
    public static final Object f10131v0 = "NAVIGATION_NEXT_TAG";

    /* JADX INFO: renamed from: w0 */
    public static final Object f10132w0 = "SELECTOR_TOGGLE_TAG";

    /* JADX INFO: renamed from: g0 */
    public int f10133g0;

    /* JADX INFO: renamed from: h0 */
    public InterfaceC2656d<S> f10134h0;

    /* JADX INFO: renamed from: i0 */
    public C2653a f10135i0;

    /* JADX INFO: renamed from: j0 */
    public AbstractC2659g f10136j0;

    /* JADX INFO: renamed from: k0 */
    public C2666n f10137k0;

    /* JADX INFO: renamed from: l0 */
    public l f10138l0;

    /* JADX INFO: renamed from: m0 */
    public C2655c f10139m0;

    /* JADX INFO: renamed from: n0 */
    public RecyclerView f10140n0;

    /* JADX INFO: renamed from: o0 */
    public RecyclerView f10141o0;

    /* JADX INFO: renamed from: p0 */
    public View f10142p0;

    /* JADX INFO: renamed from: q0 */
    public View f10143q0;

    /* JADX INFO: renamed from: r0 */
    public View f10144r0;

    /* JADX INFO: renamed from: s0 */
    public View f10145s0;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$a */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C2668p f10146a;

        public a(C2668p c2668p) {
            this.f10146a = c2668p;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iM3924f2 = C2661i.this.m13005s2().m3924f2() - 1;
            if (iM3924f2 >= 0) {
                C2661i.this.m13007v2(this.f10146a.m13070D(iM3924f2));
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f10148a;

        public b(int i10) {
            this.f10148a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            C2661i.this.f10141o0.m3987C1(this.f10148a);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$c */
    public class c extends C0359a {
        public c() {
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: g */
        public void mo2041g(View view, @NonNull C13038p c13038p) {
            super.mo2041g(view, c13038p);
            c13038p.m49778n0(null);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$d */
    public class d extends C2671s {

        /* JADX INFO: renamed from: I */
        public final /* synthetic */ int f10151I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, int i10, boolean z10, int i11) {
            super(context, i10, z10);
            this.f10151I = i11;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        /* JADX INFO: renamed from: R1 */
        public void mo3910R1(@NonNull RecyclerView.C0752c0 c0752c0, @NonNull int[] iArr) {
            if (this.f10151I == 0) {
                iArr[0] = C2661i.this.f10141o0.getWidth();
                iArr[1] = C2661i.this.f10141o0.getWidth();
            } else {
                iArr[0] = C2661i.this.f10141o0.getHeight();
                iArr[1] = C2661i.this.f10141o0.getHeight();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$e */
    public class e implements m {
        public e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.datepicker.C2661i.m
        /* JADX INFO: renamed from: a */
        public void mo13011a(long j10) {
            if (C2661i.this.f10135i0.m12939l().mo12950X0(j10)) {
                C2661i.this.f10134h0.m12963m3(j10);
                Iterator<AbstractC2669q<S>> it = C2661i.this.f10237f0.iterator();
                while (it.hasNext()) {
                    it.next().mo13035a(C2661i.this.f10134h0.m12962d3());
                }
                C2661i.this.f10141o0.getAdapter().m4221j();
                if (C2661i.this.f10140n0 != null) {
                    C2661i.this.f10140n0.getAdapter().m4221j();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$f */
    public class f extends C0359a {
        public f() {
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: g */
        public void mo2041g(View view, @NonNull C13038p c13038p) {
            super.mo2041g(view, c13038p);
            c13038p.m49728G0(false);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$g */
    public class g extends RecyclerView.AbstractC0769p {

        /* JADX INFO: renamed from: a */
        public final Calendar f10155a = C2673u.m13087i();

        /* JADX INFO: renamed from: b */
        public final Calendar f10156b = C2673u.m13087i();

        public g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0769p
        /* JADX INFO: renamed from: g */
        public void mo4282g(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.C0752c0 c0752c0) {
            if ((recyclerView.getAdapter() instanceof C2674v) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                C2674v c2674v = (C2674v) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (C12774c<Long, Long> c12774c : C2661i.this.f10134h0.m12960U1()) {
                    Long l10 = c12774c.f46429a;
                    if (l10 != null && c12774c.f46430b != null) {
                        this.f10155a.setTimeInMillis(l10.longValue());
                        this.f10156b.setTimeInMillis(c12774c.f46430b.longValue());
                        int iM13093E = c2674v.m13093E(this.f10155a.get(1));
                        int iM13093E2 = c2674v.m13093E(this.f10156b.get(1));
                        View viewMo3897H = gridLayoutManager.mo3897H(iM13093E);
                        View viewMo3897H2 = gridLayoutManager.mo3897H(iM13093E2);
                        int iM3859l3 = iM13093E / gridLayoutManager.m3859l3();
                        int iM3859l4 = iM13093E2 / gridLayoutManager.m3859l3();
                        int i10 = iM3859l3;
                        while (i10 <= iM3859l4) {
                            View viewMo3897H3 = gridLayoutManager.mo3897H(gridLayoutManager.m3859l3() * i10);
                            if (viewMo3897H3 != null) {
                                canvas.drawRect((i10 != iM3859l3 || viewMo3897H == null) ? 0 : viewMo3897H.getLeft() + (viewMo3897H.getWidth() / 2), viewMo3897H3.getTop() + C2661i.this.f10139m0.f10119d.m12953c(), (i10 != iM3859l4 || viewMo3897H2 == null) ? recyclerView.getWidth() : viewMo3897H2.getLeft() + (viewMo3897H2.getWidth() / 2), viewMo3897H3.getBottom() - C2661i.this.f10139m0.f10119d.m12952b(), C2661i.this.f10139m0.f10123h);
                            }
                            i10++;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$h */
    public class h extends C0359a {
        public h() {
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: g */
        public void mo2041g(View view, @NonNull C13038p c13038p) {
            super.mo2041g(view, c13038p);
            c13038p.m49796x0(C2661i.this.f10145s0.getVisibility() == 0 ? C2661i.this.m23494d0(C6840i.f26518u) : C2661i.this.m23494d0(C6840i.f26516s));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$i */
    public class i extends RecyclerView.AbstractC0775v {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C2668p f10159a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MaterialButton f10160b;

        public i(C2668p c2668p, MaterialButton materialButton) {
            this.f10159a = c2668p;
            this.f10160b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0775v
        /* JADX INFO: renamed from: a */
        public void mo4402a(@NonNull RecyclerView recyclerView, int i10) {
            if (i10 == 0) {
                recyclerView.announceForAccessibility(this.f10160b.getText());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0775v
        /* JADX INFO: renamed from: b */
        public void mo4403b(@NonNull RecyclerView recyclerView, int i10, int i11) {
            int iM3922d2 = i10 < 0 ? C2661i.this.m13005s2().m3922d2() : C2661i.this.m13005s2().m3924f2();
            C2661i.this.f10137k0 = this.f10159a.m13070D(iM3922d2);
            this.f10160b.setText(this.f10159a.m13071E(iM3922d2));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$j */
    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C2661i.this.m13010y2();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$k */
    public class k implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C2668p f10163a;

        public k(C2668p c2668p) {
            this.f10163a = c2668p;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iM3922d2 = C2661i.this.m13005s2().m3922d2() + 1;
            if (iM3922d2 < C2661i.this.f10141o0.getAdapter().mo4216e()) {
                C2661i.this.m13007v2(this.f10163a.m13070D(iM3922d2));
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$l */
    public enum l {
        DAY,
        YEAR
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.i$m */
    public interface m {
        /* JADX INFO: renamed from: a */
        void mo13011a(long j10);
    }

    /* JADX INFO: renamed from: q2 */
    public static int m12994q2(@NonNull Context context) {
        return context.getResources().getDimensionPixelSize(C6835d.f26362Q);
    }

    /* JADX INFO: renamed from: r2 */
    public static int m12995r2(@NonNull Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C6835d.f26369X) + resources.getDimensionPixelOffset(C6835d.f26370Y) + resources.getDimensionPixelOffset(C6835d.f26368W);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C6835d.f26364S);
        int i10 = C2667o.f10220g;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(C6835d.f26362Q) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(C6835d.f26367V)) + resources.getDimensionPixelOffset(C6835d.f26360O);
    }

    @NonNull
    /* JADX INFO: renamed from: t2 */
    public static <T> C2661i<T> m12996t2(@NonNull InterfaceC2656d<T> interfaceC2656d, int i10, @NonNull C2653a c2653a, AbstractC2659g abstractC2659g) {
        C2661i<T> c2661i = new C2661i<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("GRID_SELECTOR_KEY", interfaceC2656d);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c2653a);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", abstractC2659g);
        bundle.putParcelable("CURRENT_MONTH_KEY", c2653a.m12943q());
        c2661i.m23463O1(bundle);
        return c2661i;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: F0 */
    public void mo6933F0(Bundle bundle) {
        super.mo6933F0(bundle);
        if (bundle == null) {
            bundle = m23527t();
        }
        this.f10133g0 = bundle.getInt("THEME_RES_ID_KEY");
        this.f10134h0 = (InterfaceC2656d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f10135i0 = (C2653a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f10136j0 = (AbstractC2659g) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f10137k0 = (C2666n) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // p121f4.ComponentCallbacksC4919q
    @NonNull
    /* JADX INFO: renamed from: J0 */
    public View mo6840J0(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        int i11;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(mo17065v(), this.f10133g0);
        this.f10139m0 = new C2655c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        C2666n c2666nM12944r = this.f10135i0.m12944r();
        if (C2663k.m13015J2(contextThemeWrapper)) {
            i10 = C6839h.f26492r;
            i11 = 1;
        } else {
            i10 = C6839h.f26490p;
            i11 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i10, viewGroup, false);
        viewInflate.setMinimumHeight(m12995r2(m23451I1()));
        GridView gridView = (GridView) viewInflate.findViewById(C6837f.f26470y);
        C0400o0.m2283m0(gridView, new c());
        int iM12941o = this.f10135i0.m12941o();
        gridView.setAdapter((ListAdapter) (iM12941o > 0 ? new C2660h(iM12941o) : new C2660h()));
        gridView.setNumColumns(c2666nM12944r.f10216d);
        gridView.setEnabled(false);
        this.f10141o0 = (RecyclerView) viewInflate.findViewById(C6837f.f26424B);
        this.f10141o0.setLayoutManager(new d(mo17065v(), i11, false, i11));
        this.f10141o0.setTag(f10129t0);
        C2668p c2668p = new C2668p(contextThemeWrapper, this.f10134h0, this.f10135i0, this.f10136j0, new e());
        this.f10141o0.setAdapter(c2668p);
        int integer = contextThemeWrapper.getResources().getInteger(C6838g.f26474c);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(C6837f.f26425C);
        this.f10140n0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f10140n0.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f10140n0.setAdapter(new C2674v(this));
            this.f10140n0.m4060j(m13000l2());
        }
        if (viewInflate.findViewById(C6837f.f26465t) != null) {
            m12999k2(viewInflate, c2668p);
        }
        if (!C2663k.m13015J2(contextThemeWrapper)) {
            new C0800o().m4800b(this.f10141o0);
        }
        this.f10141o0.m4089t1(c2668p.m13072F(this.f10137k0));
        m13009x2();
        return viewInflate;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: b1 */
    public void mo12997b1(@NonNull Bundle bundle) {
        super.mo12997b1(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f10133g0);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f10134h0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f10135i0);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f10136j0);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f10137k0);
    }

    @Override // com.google.android.material.datepicker.AbstractC2670r
    /* JADX INFO: renamed from: b2 */
    public boolean mo12998b2(@NonNull AbstractC2669q<S> abstractC2669q) {
        return super.mo12998b2(abstractC2669q);
    }

    /* JADX INFO: renamed from: k2 */
    public final void m12999k2(@NonNull View view, @NonNull C2668p c2668p) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(C6837f.f26465t);
        materialButton.setTag(f10132w0);
        C0400o0.m2283m0(materialButton, new h());
        View viewFindViewById = view.findViewById(C6837f.f26467v);
        this.f10142p0 = viewFindViewById;
        viewFindViewById.setTag(f10130u0);
        View viewFindViewById2 = view.findViewById(C6837f.f26466u);
        this.f10143q0 = viewFindViewById2;
        viewFindViewById2.setTag(f10131v0);
        this.f10144r0 = view.findViewById(C6837f.f26425C);
        this.f10145s0 = view.findViewById(C6837f.f26469x);
        m13008w2(l.DAY);
        materialButton.setText(this.f10137k0.m13045u());
        this.f10141o0.m4072n(new i(c2668p, materialButton));
        materialButton.setOnClickListener(new j());
        this.f10143q0.setOnClickListener(new k(c2668p));
        this.f10142p0.setOnClickListener(new a(c2668p));
    }

    @NonNull
    /* JADX INFO: renamed from: l2 */
    public final RecyclerView.AbstractC0769p m13000l2() {
        return new g();
    }

    /* JADX INFO: renamed from: m2 */
    public C2653a m13001m2() {
        return this.f10135i0;
    }

    /* JADX INFO: renamed from: n2 */
    public C2655c m13002n2() {
        return this.f10139m0;
    }

    /* JADX INFO: renamed from: o2 */
    public C2666n m13003o2() {
        return this.f10137k0;
    }

    /* JADX INFO: renamed from: p2 */
    public InterfaceC2656d<S> m13004p2() {
        return this.f10134h0;
    }

    @NonNull
    /* JADX INFO: renamed from: s2 */
    public LinearLayoutManager m13005s2() {
        return (LinearLayoutManager) this.f10141o0.getLayoutManager();
    }

    /* JADX INFO: renamed from: u2 */
    public final void m13006u2(int i10) {
        this.f10141o0.post(new b(i10));
    }

    /* JADX INFO: renamed from: v2 */
    public void m13007v2(C2666n c2666n) {
        C2668p c2668p = (C2668p) this.f10141o0.getAdapter();
        int iM13072F = c2668p.m13072F(c2666n);
        int iM13072F2 = iM13072F - c2668p.m13072F(this.f10137k0);
        boolean z10 = Math.abs(iM13072F2) > 3;
        boolean z11 = iM13072F2 > 0;
        this.f10137k0 = c2666n;
        if (z10 && z11) {
            this.f10141o0.m4089t1(iM13072F - 3);
            m13006u2(iM13072F);
        } else if (!z10) {
            m13006u2(iM13072F);
        } else {
            this.f10141o0.m4089t1(iM13072F + 3);
            m13006u2(iM13072F);
        }
    }

    /* JADX INFO: renamed from: w2 */
    public void m13008w2(l lVar) {
        this.f10138l0 = lVar;
        if (lVar == l.YEAR) {
            this.f10140n0.getLayoutManager().mo3892C1(((C2674v) this.f10140n0.getAdapter()).m13093E(this.f10137k0.f10215c));
            this.f10144r0.setVisibility(0);
            this.f10145s0.setVisibility(8);
            this.f10142p0.setVisibility(8);
            this.f10143q0.setVisibility(8);
            return;
        }
        if (lVar == l.DAY) {
            this.f10144r0.setVisibility(8);
            this.f10145s0.setVisibility(0);
            this.f10142p0.setVisibility(0);
            this.f10143q0.setVisibility(0);
            m13007v2(this.f10137k0);
        }
    }

    /* JADX INFO: renamed from: x2 */
    public final void m13009x2() {
        C0400o0.m2283m0(this.f10141o0, new f());
    }

    /* JADX INFO: renamed from: y2 */
    public void m13010y2() {
        l lVar = this.f10138l0;
        l lVar2 = l.YEAR;
        if (lVar == lVar2) {
            m13008w2(l.DAY);
        } else if (lVar == l.DAY) {
            m13008w2(lVar2);
        }
    }
}
