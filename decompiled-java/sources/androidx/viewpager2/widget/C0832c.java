package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Locale;
import p498v5.C11986a;

/* JADX INFO: renamed from: androidx.viewpager2.widget.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0832c extends RecyclerView.AbstractC0775v {

    /* JADX INFO: renamed from: a */
    public ViewPager2.AbstractC0823i f3793a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final ViewPager2 f3794b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final RecyclerView f3795c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final LinearLayoutManager f3796d;

    /* JADX INFO: renamed from: e */
    public int f3797e;

    /* JADX INFO: renamed from: f */
    public int f3798f;

    /* JADX INFO: renamed from: g */
    public a f3799g;

    /* JADX INFO: renamed from: h */
    public int f3800h;

    /* JADX INFO: renamed from: i */
    public int f3801i;

    /* JADX INFO: renamed from: j */
    public boolean f3802j;

    /* JADX INFO: renamed from: k */
    public boolean f3803k;

    /* JADX INFO: renamed from: l */
    public boolean f3804l;

    /* JADX INFO: renamed from: m */
    public boolean f3805m;

    /* JADX INFO: renamed from: androidx.viewpager2.widget.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public int f3806a;

        /* JADX INFO: renamed from: b */
        public float f3807b;

        /* JADX INFO: renamed from: c */
        public int f3808c;

        /* JADX INFO: renamed from: a */
        public void m4962a() {
            this.f3806a = -1;
            this.f3807b = 0.0f;
            this.f3808c = 0;
        }
    }

    public C0832c(@NonNull ViewPager2 viewPager2) {
        this.f3794b = viewPager2;
        RecyclerView recyclerView = viewPager2.f3759j;
        this.f3795c = recyclerView;
        this.f3796d = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.f3799g = new a();
        m4958n();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0775v
    /* JADX INFO: renamed from: a */
    public void mo4402a(@NonNull RecyclerView recyclerView, int i10) {
        if (!(this.f3797e == 1 && this.f3798f == 1) && i10 == 1) {
            m4960p(false);
            return;
        }
        if (m4955k() && i10 == 2) {
            if (this.f3803k) {
                m4949e(2);
                this.f3802j = true;
                return;
            }
            return;
        }
        if (m4955k() && i10 == 0) {
            m4961q();
            if (this.f3803k) {
                a aVar = this.f3799g;
                if (aVar.f3808c == 0) {
                    int i11 = this.f3800h;
                    int i12 = aVar.f3806a;
                    if (i11 != i12) {
                        m4948d(i12);
                    }
                }
            } else {
                int i13 = this.f3799g.f3806a;
                if (i13 != -1) {
                    m4947c(i13, 0.0f, 0);
                }
            }
            m4949e(0);
            m4958n();
        }
        if (this.f3797e == 2 && i10 == 0 && this.f3804l) {
            m4961q();
            a aVar2 = this.f3799g;
            if (aVar2.f3808c == 0) {
                int i14 = this.f3801i;
                int i15 = aVar2.f3806a;
                if (i14 != i15) {
                    if (i15 == -1) {
                        i15 = 0;
                    }
                    m4948d(i15);
                }
                m4949e(0);
                m4958n();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0775v
    /* JADX INFO: renamed from: b */
    public void mo4403b(@NonNull RecyclerView recyclerView, int i10, int i11) {
        a aVar;
        int i12;
        this.f3803k = true;
        m4961q();
        if (this.f3802j) {
            this.f3802j = false;
            if (i11 > 0) {
                aVar = this.f3799g;
                if (aVar.f3808c != 0) {
                    i12 = aVar.f3806a + 1;
                } else {
                    i12 = this.f3799g.f3806a;
                }
            } else {
                if (i11 == 0) {
                    if ((i10 < 0) == this.f3794b.m4897d()) {
                        aVar = this.f3799g;
                        if (aVar.f3808c != 0) {
                            i12 = aVar.f3806a + 1;
                        }
                    }
                }
                i12 = this.f3799g.f3806a;
            }
            this.f3801i = i12;
            if (this.f3800h != i12) {
                m4948d(i12);
            }
        } else if (this.f3797e == 0) {
            int i13 = this.f3799g.f3806a;
            if (i13 == -1) {
                i13 = 0;
            }
            m4948d(i13);
        }
        a aVar2 = this.f3799g;
        int i14 = aVar2.f3806a;
        if (i14 == -1) {
            i14 = 0;
        }
        m4947c(i14, aVar2.f3807b, aVar2.f3808c);
        a aVar3 = this.f3799g;
        int i15 = aVar3.f3806a;
        int i16 = this.f3801i;
        if ((i15 == i16 || i16 == -1) && aVar3.f3808c == 0 && this.f3798f != 1) {
            m4949e(0);
            m4958n();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4947c(int i10, float f10, int i11) {
        ViewPager2.AbstractC0823i abstractC0823i = this.f3793a;
        if (abstractC0823i != null) {
            abstractC0823i.mo4931b(i10, f10, i11);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4948d(int i10) {
        ViewPager2.AbstractC0823i abstractC0823i = this.f3793a;
        if (abstractC0823i != null) {
            abstractC0823i.mo4910c(i10);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m4949e(int i10) {
        if ((this.f3797e == 3 && this.f3798f == 0) || this.f3798f == i10) {
            return;
        }
        this.f3798f = i10;
        ViewPager2.AbstractC0823i abstractC0823i = this.f3793a;
        if (abstractC0823i != null) {
            abstractC0823i.mo4909a(i10);
        }
    }

    /* JADX INFO: renamed from: f */
    public final int m4950f() {
        return this.f3796d.m3922d2();
    }

    /* JADX INFO: renamed from: g */
    public double m4951g() {
        m4961q();
        a aVar = this.f3799g;
        return ((double) aVar.f3806a) + ((double) aVar.f3807b);
    }

    /* JADX INFO: renamed from: h */
    public int m4952h() {
        return this.f3798f;
    }

    /* JADX INFO: renamed from: i */
    public boolean m4953i() {
        return this.f3805m;
    }

    /* JADX INFO: renamed from: j */
    public boolean m4954j() {
        return this.f3798f == 0;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m4955k() {
        int i10 = this.f3797e;
        return i10 == 1 || i10 == 4;
    }

    /* JADX INFO: renamed from: l */
    public void m4956l() {
        this.f3804l = true;
    }

    /* JADX INFO: renamed from: m */
    public void m4957m(int i10, boolean z10) {
        this.f3797e = z10 ? 2 : 3;
        this.f3805m = false;
        boolean z11 = this.f3801i != i10;
        this.f3801i = i10;
        m4949e(2);
        if (z11) {
            m4948d(i10);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m4958n() {
        this.f3797e = 0;
        this.f3798f = 0;
        this.f3799g.m4962a();
        this.f3800h = -1;
        this.f3801i = -1;
        this.f3802j = false;
        this.f3803k = false;
        this.f3805m = false;
        this.f3804l = false;
    }

    /* JADX INFO: renamed from: o */
    public void m4959o(ViewPager2.AbstractC0823i abstractC0823i) {
        this.f3793a = abstractC0823i;
    }

    /* JADX INFO: renamed from: p */
    public final void m4960p(boolean z10) {
        this.f3805m = z10;
        this.f3797e = z10 ? 4 : 1;
        int i10 = this.f3801i;
        if (i10 != -1) {
            this.f3800h = i10;
            this.f3801i = -1;
        } else if (this.f3800h == -1) {
            this.f3800h = m4950f();
        }
        m4949e(1);
    }

    /* JADX INFO: renamed from: q */
    public final void m4961q() {
        int top;
        a aVar = this.f3799g;
        int iM3922d2 = this.f3796d.m3922d2();
        aVar.f3806a = iM3922d2;
        if (iM3922d2 == -1) {
            aVar.m4962a();
            return;
        }
        View viewMo3897H = this.f3796d.mo3897H(iM3922d2);
        if (viewMo3897H == null) {
            aVar.m4962a();
            return;
        }
        int iM4339e0 = this.f3796d.m4339e0(viewMo3897H);
        int iM4360n0 = this.f3796d.m4360n0(viewMo3897H);
        int iM4366q0 = this.f3796d.m4366q0(viewMo3897H);
        int iM4313M = this.f3796d.m4313M(viewMo3897H);
        ViewGroup.LayoutParams layoutParams = viewMo3897H.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            iM4339e0 += marginLayoutParams.leftMargin;
            iM4360n0 += marginLayoutParams.rightMargin;
            iM4366q0 += marginLayoutParams.topMargin;
            iM4313M += marginLayoutParams.bottomMargin;
        }
        int height = viewMo3897H.getHeight() + iM4366q0 + iM4313M;
        int width = viewMo3897H.getWidth() + iM4339e0 + iM4360n0;
        if (this.f3796d.m3937q2() == 0) {
            top = (viewMo3897H.getLeft() - iM4339e0) - this.f3795c.getPaddingLeft();
            if (this.f3794b.m4897d()) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewMo3897H.getTop() - iM4366q0) - this.f3795c.getPaddingTop();
        }
        int i10 = -top;
        aVar.f3808c = i10;
        if (i10 >= 0) {
            aVar.f3807b = height == 0 ? 0.0f : i10 / height;
        } else {
            if (!new C11986a(this.f3796d).m46513d()) {
                throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.f3808c)));
            }
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        }
    }
}
