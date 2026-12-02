package androidx.viewpager2.widget;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: androidx.viewpager2.widget.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0830a extends ViewPager2.AbstractC0823i {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final List<ViewPager2.AbstractC0823i> f3791a;

    public C0830a(int i10) {
        this.f3791a = new ArrayList(i10);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823i
    /* JADX INFO: renamed from: a */
    public void mo4909a(int i10) {
        try {
            Iterator<ViewPager2.AbstractC0823i> it = this.f3791a.iterator();
            while (it.hasNext()) {
                it.next().mo4909a(i10);
            }
        } catch (ConcurrentModificationException e10) {
            m4944f(e10);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823i
    /* JADX INFO: renamed from: b */
    public void mo4931b(int i10, float f10, int i11) {
        try {
            Iterator<ViewPager2.AbstractC0823i> it = this.f3791a.iterator();
            while (it.hasNext()) {
                it.next().mo4931b(i10, f10, i11);
            }
        } catch (ConcurrentModificationException e10) {
            m4944f(e10);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823i
    /* JADX INFO: renamed from: c */
    public void mo4910c(int i10) {
        try {
            Iterator<ViewPager2.AbstractC0823i> it = this.f3791a.iterator();
            while (it.hasNext()) {
                it.next().mo4910c(i10);
            }
        } catch (ConcurrentModificationException e10) {
            m4944f(e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m4942d(ViewPager2.AbstractC0823i abstractC0823i) {
        this.f3791a.add(abstractC0823i);
    }

    /* JADX INFO: renamed from: e */
    public void m4943e(ViewPager2.AbstractC0823i abstractC0823i) {
        this.f3791a.remove(abstractC0823i);
    }

    /* JADX INFO: renamed from: f */
    public final void m4944f(ConcurrentModificationException concurrentModificationException) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", concurrentModificationException);
    }
}
