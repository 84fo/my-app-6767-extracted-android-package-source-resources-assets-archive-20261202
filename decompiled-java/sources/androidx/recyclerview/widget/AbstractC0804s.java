package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: androidx.recyclerview.widget.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0804s extends RecyclerView.AbstractC0773t {

    /* JADX INFO: renamed from: a */
    public RecyclerView f3671a;

    /* JADX INFO: renamed from: b */
    public Scroller f3672b;

    /* JADX INFO: renamed from: c */
    public final RecyclerView.AbstractC0775v f3673c = new a();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.s$a */
    public class a extends RecyclerView.AbstractC0775v {

        /* JADX INFO: renamed from: a */
        public boolean f3674a = false;

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0775v
        /* JADX INFO: renamed from: a */
        public void mo4402a(RecyclerView recyclerView, int i10) {
            super.mo4402a(recyclerView, i10);
            if (i10 == 0 && this.f3674a) {
                this.f3674a = false;
                AbstractC0804s.this.m4804j();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0775v
        /* JADX INFO: renamed from: b */
        public void mo4403b(RecyclerView recyclerView, int i10, int i11) {
            if (i10 == 0 && i11 == 0) {
                return;
            }
            this.f3674a = true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0773t
    /* JADX INFO: renamed from: a */
    public boolean mo4398a(int i10, int i11) {
        RecyclerView.AbstractC0770q layoutManager = this.f3671a.getLayoutManager();
        if (layoutManager == null || this.f3671a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f3671a.getMinFlingVelocity();
        return (Math.abs(i11) > minFlingVelocity || Math.abs(i10) > minFlingVelocity) && m4803i(layoutManager, i10, i11);
    }

    /* JADX INFO: renamed from: b */
    public void m4800b(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f3671a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m4801e();
        }
        this.f3671a = recyclerView;
        if (recyclerView != null) {
            m4802h();
            this.f3672b = new Scroller(this.f3671a.getContext(), new DecelerateInterpolator());
            m4804j();
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract int[] mo4766c(@NonNull RecyclerView.AbstractC0770q abstractC0770q, @NonNull View view);

    /* JADX INFO: renamed from: d */
    public abstract RecyclerView.AbstractC0750b0 mo4767d(@NonNull RecyclerView.AbstractC0770q abstractC0770q);

    /* JADX INFO: renamed from: e */
    public final void m4801e() {
        this.f3671a.m4065k1(this.f3673c);
        this.f3671a.setOnFlingListener(null);
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: f */
    public abstract View mo4768f(RecyclerView.AbstractC0770q abstractC0770q);

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: g */
    public abstract int mo4769g(RecyclerView.AbstractC0770q abstractC0770q, int i10, int i11);

    /* JADX INFO: renamed from: h */
    public final void m4802h() {
        if (this.f3671a.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.f3671a.m4072n(this.f3673c);
        this.f3671a.setOnFlingListener(this);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m4803i(@NonNull RecyclerView.AbstractC0770q abstractC0770q, int i10, int i11) {
        RecyclerView.AbstractC0750b0 abstractC0750b0Mo4767d;
        int iMo4769g;
        if (!(abstractC0770q instanceof RecyclerView.AbstractC0750b0.b) || (abstractC0750b0Mo4767d = mo4767d(abstractC0770q)) == null || (iMo4769g = mo4769g(abstractC0770q, i10, i11)) == -1) {
            return false;
        }
        abstractC0750b0Mo4767d.m4126p(iMo4769g);
        abstractC0770q.m4318O1(abstractC0750b0Mo4767d);
        return true;
    }

    /* JADX INFO: renamed from: j */
    public void m4804j() {
        RecyclerView.AbstractC0770q layoutManager;
        View viewMo4768f;
        RecyclerView recyclerView = this.f3671a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewMo4768f = mo4768f(layoutManager)) == null) {
            return;
        }
        int[] iArrMo4766c = mo4766c(layoutManager, viewMo4768f);
        int i10 = iArrMo4766c[0];
        if (i10 == 0 && iArrMo4766c[1] == 0) {
            return;
        }
        this.f3671a.m4103y1(i10, iArrMo4766c[1]);
    }
}
