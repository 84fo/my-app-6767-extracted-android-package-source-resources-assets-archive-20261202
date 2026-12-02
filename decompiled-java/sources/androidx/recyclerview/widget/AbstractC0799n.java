package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.recyclerview.widget.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0799n {

    /* JADX INFO: renamed from: a */
    public final RecyclerView.AbstractC0770q f3660a;

    /* JADX INFO: renamed from: b */
    public int f3661b;

    /* JADX INFO: renamed from: c */
    public final Rect f3662c;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.n$a */
    public class a extends AbstractC0799n {
        public a(RecyclerView.AbstractC0770q abstractC0770q) {
            super(abstractC0770q, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: d */
        public int mo4750d(View view) {
            return this.f3660a.m4331Y(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0771r) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: e */
        public int mo4751e(View view) {
            RecyclerView.C0771r c0771r = (RecyclerView.C0771r) view.getLayoutParams();
            return this.f3660a.m4330X(view) + ((ViewGroup.MarginLayoutParams) c0771r).leftMargin + ((ViewGroup.MarginLayoutParams) c0771r).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: f */
        public int mo4752f(View view) {
            RecyclerView.C0771r c0771r = (RecyclerView.C0771r) view.getLayoutParams();
            return this.f3660a.m4329W(view) + ((ViewGroup.MarginLayoutParams) c0771r).topMargin + ((ViewGroup.MarginLayoutParams) c0771r).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: g */
        public int mo4753g(View view) {
            return this.f3660a.m4327V(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0771r) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: h */
        public int mo4754h() {
            return this.f3660a.m4370s0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: i */
        public int mo4755i() {
            return this.f3660a.m4370s0() - this.f3660a.m4351j0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: j */
        public int mo4756j() {
            return this.f3660a.m4351j0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: k */
        public int mo4757k() {
            return this.f3660a.m4372t0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: l */
        public int mo4758l() {
            return this.f3660a.m4336c0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: m */
        public int mo4759m() {
            return this.f3660a.m4349i0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: n */
        public int mo4760n() {
            return (this.f3660a.m4370s0() - this.f3660a.m4349i0()) - this.f3660a.m4351j0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: p */
        public int mo4762p(View view) {
            this.f3660a.m4368r0(view, true, this.f3662c);
            return this.f3662c.right;
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: q */
        public int mo4763q(View view) {
            this.f3660a.m4368r0(view, true, this.f3662c);
            return this.f3662c.left;
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: r */
        public void mo4764r(int i10) {
            this.f3660a.mo4304H0(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.n$b */
    public class b extends AbstractC0799n {
        public b(RecyclerView.AbstractC0770q abstractC0770q) {
            super(abstractC0770q, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: d */
        public int mo4750d(View view) {
            return this.f3660a.m4324T(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0771r) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: e */
        public int mo4751e(View view) {
            RecyclerView.C0771r c0771r = (RecyclerView.C0771r) view.getLayoutParams();
            return this.f3660a.m4329W(view) + ((ViewGroup.MarginLayoutParams) c0771r).topMargin + ((ViewGroup.MarginLayoutParams) c0771r).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: f */
        public int mo4752f(View view) {
            RecyclerView.C0771r c0771r = (RecyclerView.C0771r) view.getLayoutParams();
            return this.f3660a.m4330X(view) + ((ViewGroup.MarginLayoutParams) c0771r).leftMargin + ((ViewGroup.MarginLayoutParams) c0771r).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: g */
        public int mo4753g(View view) {
            return this.f3660a.m4332Z(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0771r) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: h */
        public int mo4754h() {
            return this.f3660a.m4335b0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: i */
        public int mo4755i() {
            return this.f3660a.m4335b0() - this.f3660a.m4347h0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: j */
        public int mo4756j() {
            return this.f3660a.m4347h0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: k */
        public int mo4757k() {
            return this.f3660a.m4336c0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: l */
        public int mo4758l() {
            return this.f3660a.m4372t0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: m */
        public int mo4759m() {
            return this.f3660a.m4354k0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: n */
        public int mo4760n() {
            return (this.f3660a.m4335b0() - this.f3660a.m4354k0()) - this.f3660a.m4347h0();
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: p */
        public int mo4762p(View view) {
            this.f3660a.m4368r0(view, true, this.f3662c);
            return this.f3662c.bottom;
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: q */
        public int mo4763q(View view) {
            this.f3660a.m4368r0(view, true, this.f3662c);
            return this.f3662c.top;
        }

        @Override // androidx.recyclerview.widget.AbstractC0799n
        /* JADX INFO: renamed from: r */
        public void mo4764r(int i10) {
            this.f3660a.mo4305I0(i10);
        }
    }

    public /* synthetic */ AbstractC0799n(RecyclerView.AbstractC0770q abstractC0770q, a aVar) {
        this(abstractC0770q);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC0799n m4747a(RecyclerView.AbstractC0770q abstractC0770q) {
        return new a(abstractC0770q);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC0799n m4748b(RecyclerView.AbstractC0770q abstractC0770q, int i10) {
        if (i10 == 0) {
            return m4747a(abstractC0770q);
        }
        if (i10 == 1) {
            return m4749c(abstractC0770q);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC0799n m4749c(RecyclerView.AbstractC0770q abstractC0770q) {
        return new b(abstractC0770q);
    }

    /* JADX INFO: renamed from: d */
    public abstract int mo4750d(View view);

    /* JADX INFO: renamed from: e */
    public abstract int mo4751e(View view);

    /* JADX INFO: renamed from: f */
    public abstract int mo4752f(View view);

    /* JADX INFO: renamed from: g */
    public abstract int mo4753g(View view);

    /* JADX INFO: renamed from: h */
    public abstract int mo4754h();

    /* JADX INFO: renamed from: i */
    public abstract int mo4755i();

    /* JADX INFO: renamed from: j */
    public abstract int mo4756j();

    /* JADX INFO: renamed from: k */
    public abstract int mo4757k();

    /* JADX INFO: renamed from: l */
    public abstract int mo4758l();

    /* JADX INFO: renamed from: m */
    public abstract int mo4759m();

    /* JADX INFO: renamed from: n */
    public abstract int mo4760n();

    /* JADX INFO: renamed from: o */
    public int m4761o() {
        if (Integer.MIN_VALUE == this.f3661b) {
            return 0;
        }
        return mo4760n() - this.f3661b;
    }

    /* JADX INFO: renamed from: p */
    public abstract int mo4762p(View view);

    /* JADX INFO: renamed from: q */
    public abstract int mo4763q(View view);

    /* JADX INFO: renamed from: r */
    public abstract void mo4764r(int i10);

    /* JADX INFO: renamed from: s */
    public void m4765s() {
        this.f3661b = mo4760n();
    }

    public AbstractC0799n(RecyclerView.AbstractC0770q abstractC0770q) {
        this.f3661b = Integer.MIN_VALUE;
        this.f3662c = new Rect();
        this.f3660a = abstractC0770q;
    }
}
