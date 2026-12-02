package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: androidx.recyclerview.widget.r */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0803r extends RecyclerView.AbstractC0767n {

    /* JADX INFO: renamed from: g */
    public boolean f3670g = true;

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: A */
    public final void m4784A(RecyclerView.AbstractC0760g0 abstractC0760g0) {
        m4792I(abstractC0760g0);
        m4260h(abstractC0760g0);
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: B */
    public final void m4785B(RecyclerView.AbstractC0760g0 abstractC0760g0) {
        m4793J(abstractC0760g0);
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: C */
    public final void m4786C(RecyclerView.AbstractC0760g0 abstractC0760g0, boolean z10) {
        m4794K(abstractC0760g0, z10);
        m4260h(abstractC0760g0);
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: D */
    public final void m4787D(RecyclerView.AbstractC0760g0 abstractC0760g0, boolean z10) {
        m4795L(abstractC0760g0, z10);
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: E */
    public final void m4788E(RecyclerView.AbstractC0760g0 abstractC0760g0) {
        m4796M(abstractC0760g0);
        m4260h(abstractC0760g0);
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: F */
    public final void m4789F(RecyclerView.AbstractC0760g0 abstractC0760g0) {
        m4797N(abstractC0760g0);
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: G */
    public final void m4790G(RecyclerView.AbstractC0760g0 abstractC0760g0) {
        m4798O(abstractC0760g0);
        m4260h(abstractC0760g0);
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: H */
    public final void m4791H(RecyclerView.AbstractC0760g0 abstractC0760g0) {
        m4799P(abstractC0760g0);
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: I */
    public void m4792I(RecyclerView.AbstractC0760g0 abstractC0760g0) {
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: J */
    public void m4793J(RecyclerView.AbstractC0760g0 abstractC0760g0) {
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: K */
    public void m4794K(RecyclerView.AbstractC0760g0 abstractC0760g0, boolean z10) {
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: L */
    public void m4795L(RecyclerView.AbstractC0760g0 abstractC0760g0, boolean z10) {
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: M */
    public void m4796M(RecyclerView.AbstractC0760g0 abstractC0760g0) {
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: N */
    public void m4797N(RecyclerView.AbstractC0760g0 abstractC0760g0) {
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: O */
    public void m4798O(RecyclerView.AbstractC0760g0 abstractC0760g0) {
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: P */
    public void m4799P(RecyclerView.AbstractC0760g0 abstractC0760g0) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0767n
    /* JADX INFO: renamed from: a */
    public boolean mo4254a(@NonNull RecyclerView.AbstractC0760g0 abstractC0760g0, RecyclerView.AbstractC0767n.c cVar, @NonNull RecyclerView.AbstractC0767n.c cVar2) {
        int i10;
        int i11;
        return (cVar == null || ((i10 = cVar.f3361a) == (i11 = cVar2.f3361a) && cVar.f3362b == cVar2.f3362b)) ? mo4656w(abstractC0760g0) : mo4658y(abstractC0760g0, i10, cVar.f3362b, i11, cVar2.f3362b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0767n
    /* JADX INFO: renamed from: b */
    public boolean mo4255b(@NonNull RecyclerView.AbstractC0760g0 abstractC0760g0, @NonNull RecyclerView.AbstractC0760g0 abstractC0760g1, @NonNull RecyclerView.AbstractC0767n.c cVar, @NonNull RecyclerView.AbstractC0767n.c cVar2) {
        int i10;
        int i11;
        int i12 = cVar.f3361a;
        int i13 = cVar.f3362b;
        if (abstractC0760g1.m4181K()) {
            int i14 = cVar.f3361a;
            i11 = cVar.f3362b;
            i10 = i14;
        } else {
            i10 = cVar2.f3361a;
            i11 = cVar2.f3362b;
        }
        return mo4657x(abstractC0760g0, abstractC0760g1, i12, i13, i10, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0767n
    /* JADX INFO: renamed from: c */
    public boolean mo4256c(@NonNull RecyclerView.AbstractC0760g0 abstractC0760g0, @NonNull RecyclerView.AbstractC0767n.c cVar, RecyclerView.AbstractC0767n.c cVar2) {
        int i10 = cVar.f3361a;
        int i11 = cVar.f3362b;
        View view = abstractC0760g0.f3329a;
        int left = cVar2 == null ? view.getLeft() : cVar2.f3361a;
        int top = cVar2 == null ? view.getTop() : cVar2.f3362b;
        if (abstractC0760g0.m4206w() || (i10 == left && i11 == top)) {
            return mo4659z(abstractC0760g0);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return mo4658y(abstractC0760g0, i10, i11, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0767n
    /* JADX INFO: renamed from: d */
    public boolean mo4257d(@NonNull RecyclerView.AbstractC0760g0 abstractC0760g0, @NonNull RecyclerView.AbstractC0767n.c cVar, @NonNull RecyclerView.AbstractC0767n.c cVar2) {
        int i10 = cVar.f3361a;
        int i11 = cVar2.f3361a;
        if (i10 != i11 || cVar.f3362b != cVar2.f3362b) {
            return mo4658y(abstractC0760g0, i10, cVar.f3362b, i11, cVar2.f3362b);
        }
        m4788E(abstractC0760g0);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0767n
    /* JADX INFO: renamed from: f */
    public boolean mo4258f(@NonNull RecyclerView.AbstractC0760g0 abstractC0760g0) {
        return !this.f3670g || abstractC0760g0.m4204u();
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: w */
    public abstract boolean mo4656w(RecyclerView.AbstractC0760g0 abstractC0760g0);

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: x */
    public abstract boolean mo4657x(RecyclerView.AbstractC0760g0 abstractC0760g0, RecyclerView.AbstractC0760g0 abstractC0760g1, int i10, int i11, int i12, int i13);

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: y */
    public abstract boolean mo4658y(RecyclerView.AbstractC0760g0 abstractC0760g0, int i10, int i11, int i12, int i13);

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: z */
    public abstract boolean mo4659z(RecyclerView.AbstractC0760g0 abstractC0760g0);
}
