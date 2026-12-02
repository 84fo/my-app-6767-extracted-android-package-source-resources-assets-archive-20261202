package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: androidx.recyclerview.widget.o */
/* JADX INFO: loaded from: classes.dex */
public class C0800o extends AbstractC0804s {

    /* JADX INFO: renamed from: d */
    public AbstractC0799n f3663d;

    /* JADX INFO: renamed from: e */
    public AbstractC0799n f3664e;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.o$a */
    public class a extends C0797l {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C0797l, androidx.recyclerview.widget.RecyclerView.AbstractC0750b0
        /* JADX INFO: renamed from: o */
        public void mo4125o(@NonNull View view, @NonNull RecyclerView.C0752c0 c0752c0, @NonNull RecyclerView.AbstractC0750b0.a aVar) {
            C0800o c0800o = C0800o.this;
            int[] iArrMo4766c = c0800o.mo4766c(c0800o.f3671a.getLayoutManager(), view);
            int i10 = iArrMo4766c[0];
            int i11 = iArrMo4766c[1];
            int iM4737w = m4737w(Math.max(Math.abs(i10), Math.abs(i11)));
            if (iM4737w > 0) {
                aVar.m4132d(i10, i11, iM4737w, this.f3652j);
            }
        }

        @Override // androidx.recyclerview.widget.C0797l
        /* JADX INFO: renamed from: v */
        public float mo4736v(@NonNull DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.C0797l
        /* JADX INFO: renamed from: x */
        public int mo4738x(int i10) {
            return Math.min(100, super.mo4738x(i10));
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0804s
    /* JADX INFO: renamed from: c */
    public int[] mo4766c(@NonNull RecyclerView.AbstractC0770q abstractC0770q, @NonNull View view) {
        int[] iArr = new int[2];
        if (abstractC0770q.mo3934p()) {
            iArr[0] = m4770k(view, m4772m(abstractC0770q));
        } else {
            iArr[0] = 0;
        }
        if (abstractC0770q.mo3936q()) {
            iArr[1] = m4770k(view, m4774o(abstractC0770q));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC0804s
    /* JADX INFO: renamed from: d */
    public RecyclerView.AbstractC0750b0 mo4767d(@NonNull RecyclerView.AbstractC0770q abstractC0770q) {
        if (abstractC0770q instanceof RecyclerView.AbstractC0750b0.b) {
            return new a(this.f3671a.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC0804s
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: f */
    public View mo4768f(RecyclerView.AbstractC0770q abstractC0770q) {
        if (abstractC0770q.mo3936q()) {
            return m4771l(abstractC0770q, m4774o(abstractC0770q));
        }
        if (abstractC0770q.mo3934p()) {
            return m4771l(abstractC0770q, m4772m(abstractC0770q));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC0804s
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: g */
    public int mo4769g(RecyclerView.AbstractC0770q abstractC0770q, int i10, int i11) {
        AbstractC0799n abstractC0799nM4773n;
        int iM4338e = abstractC0770q.m4338e();
        if (iM4338e == 0 || (abstractC0799nM4773n = m4773n(abstractC0770q)) == null) {
            return -1;
        }
        int iM4317O = abstractC0770q.m4317O();
        View view = null;
        int i12 = Integer.MAX_VALUE;
        int i13 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i14 = 0; i14 < iM4317O; i14++) {
            View viewM4316N = abstractC0770q.m4316N(i14);
            if (viewM4316N != null) {
                int iM4770k = m4770k(viewM4316N, abstractC0799nM4773n);
                if (iM4770k <= 0 && iM4770k > i13) {
                    view2 = viewM4316N;
                    i13 = iM4770k;
                }
                if (iM4770k >= 0 && iM4770k < i12) {
                    view = viewM4316N;
                    i12 = iM4770k;
                }
            }
        }
        boolean zM4775p = m4775p(abstractC0770q, i10, i11);
        if (zM4775p && view != null) {
            return abstractC0770q.m4356l0(view);
        }
        if (!zM4775p && view2 != null) {
            return abstractC0770q.m4356l0(view2);
        }
        if (zM4775p) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int iM4356l0 = abstractC0770q.m4356l0(view) + (m4776q(abstractC0770q) == zM4775p ? -1 : 1);
        if (iM4356l0 < 0 || iM4356l0 >= iM4338e) {
            return -1;
        }
        return iM4356l0;
    }

    /* JADX INFO: renamed from: k */
    public final int m4770k(@NonNull View view, AbstractC0799n abstractC0799n) {
        return (abstractC0799n.mo4753g(view) + (abstractC0799n.mo4751e(view) / 2)) - (abstractC0799n.mo4759m() + (abstractC0799n.mo4760n() / 2));
    }

    /* JADX INFO: renamed from: l */
    public final View m4771l(RecyclerView.AbstractC0770q abstractC0770q, AbstractC0799n abstractC0799n) {
        int iM4317O = abstractC0770q.m4317O();
        View view = null;
        if (iM4317O == 0) {
            return null;
        }
        int iMo4759m = abstractC0799n.mo4759m() + (abstractC0799n.mo4760n() / 2);
        int i10 = Integer.MAX_VALUE;
        for (int i11 = 0; i11 < iM4317O; i11++) {
            View viewM4316N = abstractC0770q.m4316N(i11);
            int iAbs = Math.abs((abstractC0799n.mo4753g(viewM4316N) + (abstractC0799n.mo4751e(viewM4316N) / 2)) - iMo4759m);
            if (iAbs < i10) {
                view = viewM4316N;
                i10 = iAbs;
            }
        }
        return view;
    }

    @NonNull
    /* JADX INFO: renamed from: m */
    public final AbstractC0799n m4772m(@NonNull RecyclerView.AbstractC0770q abstractC0770q) {
        AbstractC0799n abstractC0799n = this.f3664e;
        if (abstractC0799n == null || abstractC0799n.f3660a != abstractC0770q) {
            this.f3664e = AbstractC0799n.m4747a(abstractC0770q);
        }
        return this.f3664e;
    }

    /* JADX INFO: renamed from: n */
    public final AbstractC0799n m4773n(RecyclerView.AbstractC0770q abstractC0770q) {
        if (abstractC0770q.mo3936q()) {
            return m4774o(abstractC0770q);
        }
        if (abstractC0770q.mo3934p()) {
            return m4772m(abstractC0770q);
        }
        return null;
    }

    @NonNull
    /* JADX INFO: renamed from: o */
    public final AbstractC0799n m4774o(@NonNull RecyclerView.AbstractC0770q abstractC0770q) {
        AbstractC0799n abstractC0799n = this.f3663d;
        if (abstractC0799n == null || abstractC0799n.f3660a != abstractC0770q) {
            this.f3663d = AbstractC0799n.m4749c(abstractC0770q);
        }
        return this.f3663d;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m4775p(RecyclerView.AbstractC0770q abstractC0770q, int i10, int i11) {
        if (abstractC0770q.mo3934p()) {
            return i10 > 0;
        }
        return i11 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public final boolean m4776q(RecyclerView.AbstractC0770q abstractC0770q) {
        PointF pointFMo3920c;
        int iM4338e = abstractC0770q.m4338e();
        if (!(abstractC0770q instanceof RecyclerView.AbstractC0750b0.b) || (pointFMo3920c = ((RecyclerView.AbstractC0750b0.b) abstractC0770q).mo3920c(iM4338e - 1)) == null) {
            return false;
        }
        return pointFMo3920c.x < 0.0f || pointFMo3920c.y < 0.0f;
    }
}
