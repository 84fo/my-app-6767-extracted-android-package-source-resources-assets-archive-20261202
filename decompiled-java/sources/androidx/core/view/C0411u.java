package androidx.core.view;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: androidx.core.view.u */
/* JADX INFO: loaded from: classes.dex */
public class C0411u {

    /* JADX INFO: renamed from: a */
    public ViewParent f2171a;

    /* JADX INFO: renamed from: b */
    public ViewParent f2172b;

    /* JADX INFO: renamed from: c */
    public final View f2173c;

    /* JADX INFO: renamed from: d */
    public boolean f2174d;

    /* JADX INFO: renamed from: e */
    public int[] f2175e;

    public C0411u(View view) {
        this.f2173c = view;
    }

    /* JADX INFO: renamed from: a */
    public boolean m2423a(float f10, float f11, boolean z10) {
        ViewParent viewParentM2430h;
        if (!m2434l() || (viewParentM2430h = m2430h(0)) == null) {
            return false;
        }
        return C0416w0.m2448a(viewParentM2430h, this.f2173c, f10, f11, z10);
    }

    /* JADX INFO: renamed from: b */
    public boolean m2424b(float f10, float f11) {
        ViewParent viewParentM2430h;
        if (!m2434l() || (viewParentM2430h = m2430h(0)) == null) {
            return false;
        }
        return C0416w0.m2449b(viewParentM2430h, this.f2173c, f10, f11);
    }

    /* JADX INFO: renamed from: c */
    public boolean m2425c(int i10, int i11, int[] iArr, int[] iArr2) {
        return m2426d(i10, i11, iArr, iArr2, 0);
    }

    /* JADX INFO: renamed from: d */
    public boolean m2426d(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        ViewParent viewParentM2430h;
        int i13;
        int i14;
        if (!m2434l() || (viewParentM2430h = m2430h(i12)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0) {
            if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
            }
            return false;
        }
        if (iArr2 != null) {
            this.f2173c.getLocationInWindow(iArr2);
            i13 = iArr2[0];
            i14 = iArr2[1];
        } else {
            i13 = 0;
            i14 = 0;
        }
        if (iArr == null) {
            iArr = m2431i();
        }
        int[] iArr3 = iArr;
        iArr3[0] = 0;
        iArr3[1] = 0;
        C0416w0.m2450c(viewParentM2430h, this.f2173c, i10, i11, iArr3, i12);
        if (iArr2 != null) {
            this.f2173c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i13;
            iArr2[1] = iArr2[1] - i14;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public void m2427e(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        m2429g(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    /* JADX INFO: renamed from: f */
    public boolean m2428f(int i10, int i11, int i12, int i13, int[] iArr) {
        return m2429g(i10, i11, i12, i13, iArr, 0, null);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m2429g(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        ViewParent viewParentM2430h;
        int i15;
        int i16;
        int[] iArr3;
        if (!m2434l() || (viewParentM2430h = m2430h(i14)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f2173c.getLocationInWindow(iArr);
            i15 = iArr[0];
            i16 = iArr[1];
        } else {
            i15 = 0;
            i16 = 0;
        }
        if (iArr2 == null) {
            int[] iArrM2431i = m2431i();
            iArrM2431i[0] = 0;
            iArrM2431i[1] = 0;
            iArr3 = iArrM2431i;
        } else {
            iArr3 = iArr2;
        }
        C0416w0.m2451d(viewParentM2430h, this.f2173c, i10, i11, i12, i13, i14, iArr3);
        if (iArr != null) {
            this.f2173c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i15;
            iArr[1] = iArr[1] - i16;
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final ViewParent m2430h(int i10) {
        if (i10 == 0) {
            return this.f2171a;
        }
        if (i10 != 1) {
            return null;
        }
        return this.f2172b;
    }

    /* JADX INFO: renamed from: i */
    public final int[] m2431i() {
        if (this.f2175e == null) {
            this.f2175e = new int[2];
        }
        return this.f2175e;
    }

    /* JADX INFO: renamed from: j */
    public boolean m2432j() {
        return m2433k(0);
    }

    /* JADX INFO: renamed from: k */
    public boolean m2433k(int i10) {
        return m2430h(i10) != null;
    }

    /* JADX INFO: renamed from: l */
    public boolean m2434l() {
        return this.f2174d;
    }

    /* JADX INFO: renamed from: m */
    public void m2435m(boolean z10) {
        if (this.f2174d) {
            C0400o0.m2242K0(this.f2173c);
        }
        this.f2174d = z10;
    }

    /* JADX INFO: renamed from: n */
    public final void m2436n(int i10, ViewParent viewParent) {
        if (i10 == 0) {
            this.f2171a = viewParent;
        } else {
            if (i10 != 1) {
                return;
            }
            this.f2172b = viewParent;
        }
    }

    /* JADX INFO: renamed from: o */
    public boolean m2437o(int i10) {
        return m2438p(i10, 0);
    }

    /* JADX INFO: renamed from: p */
    public boolean m2438p(int i10, int i11) {
        if (m2433k(i11)) {
            return true;
        }
        if (!m2434l()) {
            return false;
        }
        View view = this.f2173c;
        for (ViewParent parent = this.f2173c.getParent(); parent != null; parent = parent.getParent()) {
            if (C0416w0.m2453f(parent, view, this.f2173c, i10, i11)) {
                m2436n(i11, parent);
                C0416w0.m2452e(parent, view, this.f2173c, i10, i11);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public void m2439q() {
        m2440r(0);
    }

    /* JADX INFO: renamed from: r */
    public void m2440r(int i10) {
        ViewParent viewParentM2430h = m2430h(i10);
        if (viewParentM2430h != null) {
            C0416w0.m2454g(viewParentM2430h, this.f2173c, i10);
            m2436n(i10, null);
        }
    }
}
