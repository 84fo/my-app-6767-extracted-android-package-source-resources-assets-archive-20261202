package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import java.util.List;
import p580y2.C13038p;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.AbstractC0770q implements RecyclerView.AbstractC0750b0.b {

    /* JADX INFO: renamed from: A */
    public int f3151A;

    /* JADX INFO: renamed from: B */
    public int f3152B;

    /* JADX INFO: renamed from: C */
    public boolean f3153C;

    /* JADX INFO: renamed from: D */
    public C0746d f3154D;

    /* JADX INFO: renamed from: E */
    public final C0743a f3155E;

    /* JADX INFO: renamed from: F */
    public final C0744b f3156F;

    /* JADX INFO: renamed from: G */
    public int f3157G;

    /* JADX INFO: renamed from: H */
    public int[] f3158H;

    /* JADX INFO: renamed from: s */
    public int f3159s;

    /* JADX INFO: renamed from: t */
    public C0745c f3160t;

    /* JADX INFO: renamed from: u */
    public AbstractC0799n f3161u;

    /* JADX INFO: renamed from: v */
    public boolean f3162v;

    /* JADX INFO: renamed from: w */
    public boolean f3163w;

    /* JADX INFO: renamed from: x */
    public boolean f3164x;

    /* JADX INFO: renamed from: y */
    public boolean f3165y;

    /* JADX INFO: renamed from: z */
    public boolean f3166z;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$a */
    public static class C0743a {

        /* JADX INFO: renamed from: a */
        public AbstractC0799n f3167a;

        /* JADX INFO: renamed from: b */
        public int f3168b;

        /* JADX INFO: renamed from: c */
        public int f3169c;

        /* JADX INFO: renamed from: d */
        public boolean f3170d;

        /* JADX INFO: renamed from: e */
        public boolean f3171e;

        public C0743a() {
            m3954e();
        }

        /* JADX INFO: renamed from: a */
        public void m3950a() {
            this.f3169c = this.f3170d ? this.f3167a.mo4755i() : this.f3167a.mo4759m();
        }

        /* JADX INFO: renamed from: b */
        public void m3951b(View view, int i10) {
            if (this.f3170d) {
                this.f3169c = this.f3167a.mo4750d(view) + this.f3167a.m4761o();
            } else {
                this.f3169c = this.f3167a.mo4753g(view);
            }
            this.f3168b = i10;
        }

        /* JADX INFO: renamed from: c */
        public void m3952c(View view, int i10) {
            int iM4761o = this.f3167a.m4761o();
            if (iM4761o >= 0) {
                m3951b(view, i10);
                return;
            }
            this.f3168b = i10;
            if (this.f3170d) {
                int iMo4755i = (this.f3167a.mo4755i() - iM4761o) - this.f3167a.mo4750d(view);
                this.f3169c = this.f3167a.mo4755i() - iMo4755i;
                if (iMo4755i > 0) {
                    int iMo4751e = this.f3169c - this.f3167a.mo4751e(view);
                    int iMo4759m = this.f3167a.mo4759m();
                    int iMin = iMo4751e - (iMo4759m + Math.min(this.f3167a.mo4753g(view) - iMo4759m, 0));
                    if (iMin < 0) {
                        this.f3169c += Math.min(iMo4755i, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iMo4753g = this.f3167a.mo4753g(view);
            int iMo4759m2 = iMo4753g - this.f3167a.mo4759m();
            this.f3169c = iMo4753g;
            if (iMo4759m2 > 0) {
                int iMo4755i2 = (this.f3167a.mo4755i() - Math.min(0, (this.f3167a.mo4755i() - iM4761o) - this.f3167a.mo4750d(view))) - (iMo4753g + this.f3167a.mo4751e(view));
                if (iMo4755i2 < 0) {
                    this.f3169c -= Math.min(iMo4759m2, -iMo4755i2);
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public boolean m3953d(View view, RecyclerView.C0752c0 c0752c0) {
            RecyclerView.C0771r c0771r = (RecyclerView.C0771r) view.getLayoutParams();
            return !c0771r.m4394d() && c0771r.m4392b() >= 0 && c0771r.m4392b() < c0752c0.m4135b();
        }

        /* JADX INFO: renamed from: e */
        public void m3954e() {
            this.f3168b = -1;
            this.f3169c = Integer.MIN_VALUE;
            this.f3170d = false;
            this.f3171e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f3168b + ", mCoordinate=" + this.f3169c + ", mLayoutFromEnd=" + this.f3170d + ", mValid=" + this.f3171e + '}';
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$b */
    public static class C0744b {

        /* JADX INFO: renamed from: a */
        public int f3172a;

        /* JADX INFO: renamed from: b */
        public boolean f3173b;

        /* JADX INFO: renamed from: c */
        public boolean f3174c;

        /* JADX INFO: renamed from: d */
        public boolean f3175d;

        /* JADX INFO: renamed from: a */
        public void m3955a() {
            this.f3172a = 0;
            this.f3173b = false;
            this.f3174c = false;
            this.f3175d = false;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$c */
    public static class C0745c {

        /* JADX INFO: renamed from: b */
        public int f3177b;

        /* JADX INFO: renamed from: c */
        public int f3178c;

        /* JADX INFO: renamed from: d */
        public int f3179d;

        /* JADX INFO: renamed from: e */
        public int f3180e;

        /* JADX INFO: renamed from: f */
        public int f3181f;

        /* JADX INFO: renamed from: g */
        public int f3182g;

        /* JADX INFO: renamed from: k */
        public int f3186k;

        /* JADX INFO: renamed from: m */
        public boolean f3188m;

        /* JADX INFO: renamed from: a */
        public boolean f3176a = true;

        /* JADX INFO: renamed from: h */
        public int f3183h = 0;

        /* JADX INFO: renamed from: i */
        public int f3184i = 0;

        /* JADX INFO: renamed from: j */
        public boolean f3185j = false;

        /* JADX INFO: renamed from: l */
        public List<RecyclerView.AbstractC0760g0> f3187l = null;

        /* JADX INFO: renamed from: a */
        public void m3956a() {
            m3957b(null);
        }

        /* JADX INFO: renamed from: b */
        public void m3957b(View view) {
            View viewM3961f = m3961f(view);
            if (viewM3961f == null) {
                this.f3179d = -1;
            } else {
                this.f3179d = ((RecyclerView.C0771r) viewM3961f.getLayoutParams()).m4392b();
            }
        }

        /* JADX INFO: renamed from: c */
        public boolean m3958c(RecyclerView.C0752c0 c0752c0) {
            int i10 = this.f3179d;
            return i10 >= 0 && i10 < c0752c0.m4135b();
        }

        /* JADX INFO: renamed from: d */
        public View m3959d(RecyclerView.C0777x c0777x) {
            if (this.f3187l != null) {
                return m3960e();
            }
            View viewM4450o = c0777x.m4450o(this.f3179d);
            this.f3179d += this.f3180e;
            return viewM4450o;
        }

        /* JADX INFO: renamed from: e */
        public final View m3960e() {
            int size = this.f3187l.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = this.f3187l.get(i10).f3329a;
                RecyclerView.C0771r c0771r = (RecyclerView.C0771r) view.getLayoutParams();
                if (!c0771r.m4394d() && this.f3179d == c0771r.m4392b()) {
                    m3957b(view);
                    return view;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: f */
        public View m3961f(View view) {
            int iM4392b;
            int size = this.f3187l.size();
            View view2 = null;
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < size; i11++) {
                View view3 = this.f3187l.get(i11).f3329a;
                RecyclerView.C0771r c0771r = (RecyclerView.C0771r) view3.getLayoutParams();
                if (view3 != view && !c0771r.m4394d() && (iM4392b = (c0771r.m4392b() - this.f3179d) * this.f3180e) >= 0 && iM4392b < i10) {
                    if (iM4392b == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i10 = iM4392b;
                }
            }
            return view2;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$d */
    @SuppressLint({"BanParcelableUsage"})
    public static class C0746d implements Parcelable {
        public static final Parcelable.Creator<C0746d> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public int f3189a;

        /* JADX INFO: renamed from: b */
        public int f3190b;

        /* JADX INFO: renamed from: c */
        public boolean f3191c;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$d$a */
        public class a implements Parcelable.Creator<C0746d> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0746d createFromParcel(Parcel parcel) {
                return new C0746d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C0746d[] newArray(int i10) {
                return new C0746d[i10];
            }
        }

        public C0746d() {
        }

        /* JADX INFO: renamed from: a */
        public boolean m3962a() {
            return this.f3189a >= 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* JADX INFO: renamed from: f */
        public void m3963f() {
            this.f3189a = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f3189a);
            parcel.writeInt(this.f3190b);
            parcel.writeInt(this.f3191c ? 1 : 0);
        }

        public C0746d(Parcel parcel) {
            this.f3189a = parcel.readInt();
            this.f3190b = parcel.readInt();
            this.f3191c = parcel.readInt() == 1;
        }

        @SuppressLint({"UnknownNullness"})
        public C0746d(C0746d c0746d) {
            this.f3189a = c0746d.f3189a;
            this.f3190b = c0746d.f3190b;
            this.f3191c = c0746d.f3191c;
        }
    }

    public LinearLayoutManager(@SuppressLint({"UnknownNullness"}) Context context) {
        this(context, 1, false);
    }

    /* JADX INFO: renamed from: n2 */
    private View m3887n2() {
        return m4316N(this.f3164x ? 0 : m4317O() - 1);
    }

    /* JADX INFO: renamed from: o2 */
    private View m3888o2() {
        return m4316N(this.f3164x ? m4317O() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: A */
    public int mo3815A(RecyclerView.C0752c0 c0752c0) {
        return m3913V1(c0752c0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: A0 */
    public boolean mo3889A0() {
        return this.f3163w;
    }

    /* JADX INFO: renamed from: A2 */
    public boolean m3890A2() {
        return this.f3161u.mo4757k() == 0 && this.f3161u.mo4754h() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: B1 */
    public int mo3816B1(int i10, RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0) {
        if (this.f3159s == 1) {
            return 0;
        }
        return m3893C2(i10, c0777x, c0752c0);
    }

    /* JADX INFO: renamed from: B2 */
    public final void m3891B2() {
        if (this.f3159s == 1 || !m3938r2()) {
            this.f3164x = this.f3163w;
        } else {
            this.f3164x = !this.f3163w;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: C1 */
    public void mo3892C1(int i10) {
        this.f3151A = i10;
        this.f3152B = Integer.MIN_VALUE;
        C0746d c0746d = this.f3154D;
        if (c0746d != null) {
            c0746d.m3963f();
        }
        m4382y1();
    }

    /* JADX INFO: renamed from: C2 */
    public int m3893C2(int i10, RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0) {
        if (m4317O() == 0 || i10 == 0) {
            return 0;
        }
        m3916Y1();
        this.f3160t.f3176a = true;
        int i11 = i10 > 0 ? 1 : -1;
        int iAbs = Math.abs(i10);
        m3901K2(i11, iAbs, true, c0752c0);
        C0745c c0745c = this.f3160t;
        int iM3917Z1 = c0745c.f3182g + m3917Z1(c0777x, c0745c, c0752c0, false);
        if (iM3917Z1 < 0) {
            return 0;
        }
        if (iAbs > iM3917Z1) {
            i10 = i11 * iM3917Z1;
        }
        this.f3161u.mo4764r(-i10);
        this.f3160t.f3186k = i10;
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: D1 */
    public int mo3817D1(int i10, RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0) {
        if (this.f3159s == 0) {
            return 0;
        }
        return m3893C2(i10, c0777x, c0752c0);
    }

    /* JADX INFO: renamed from: D2 */
    public void m3894D2(int i10, int i11) {
        this.f3151A = i10;
        this.f3152B = i11;
        C0746d c0746d = this.f3154D;
        if (c0746d != null) {
            c0746d.m3963f();
        }
        m4382y1();
    }

    /* JADX INFO: renamed from: E2 */
    public void m3895E2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i10);
        }
        mo3931l(null);
        if (i10 != this.f3159s || this.f3161u == null) {
            AbstractC0799n abstractC0799nM4748b = AbstractC0799n.m4748b(this, i10);
            this.f3161u = abstractC0799nM4748b;
            this.f3155E.f3167a = abstractC0799nM4748b;
            this.f3159s = i10;
            m4382y1();
        }
    }

    /* JADX INFO: renamed from: F2 */
    public void m3896F2(boolean z10) {
        mo3931l(null);
        if (z10 == this.f3163w) {
            return;
        }
        this.f3163w = z10;
        m4382y1();
    }

    /* JADX INFO: renamed from: G2 */
    public void mo3818G2(boolean z10) {
        mo3931l(null);
        if (this.f3165y == z10) {
            return;
        }
        this.f3165y = z10;
        m4382y1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: H */
    public View mo3897H(int i10) {
        int iM4317O = m4317O();
        if (iM4317O == 0) {
            return null;
        }
        int iM4356l0 = i10 - m4356l0(m4316N(0));
        if (iM4356l0 >= 0 && iM4356l0 < iM4317O) {
            View viewM4316N = m4316N(iM4356l0);
            if (m4356l0(viewM4316N) == i10) {
                return viewM4316N;
            }
        }
        return super.mo3897H(i10);
    }

    /* JADX INFO: renamed from: H2 */
    public final boolean m3898H2(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0, C0743a c0743a) {
        View viewMo3856k2;
        boolean z10 = false;
        if (m4317O() == 0) {
            return false;
        }
        View viewM4333a0 = m4333a0();
        if (viewM4333a0 != null && c0743a.m3953d(viewM4333a0, c0752c0)) {
            c0743a.m3952c(viewM4333a0, m4356l0(viewM4333a0));
            return true;
        }
        boolean z11 = this.f3162v;
        boolean z12 = this.f3165y;
        if (z11 != z12 || (viewMo3856k2 = mo3856k2(c0777x, c0752c0, c0743a.f3170d, z12)) == null) {
            return false;
        }
        c0743a.m3951b(viewMo3856k2, m4356l0(viewMo3856k2));
        if (!c0752c0.m4138e() && mo3825Q1()) {
            int iMo4753g = this.f3161u.mo4753g(viewMo3856k2);
            int iMo4750d = this.f3161u.mo4750d(viewMo3856k2);
            int iMo4759m = this.f3161u.mo4759m();
            int iMo4755i = this.f3161u.mo4755i();
            boolean z13 = iMo4750d <= iMo4759m && iMo4753g < iMo4759m;
            if (iMo4753g >= iMo4755i && iMo4750d > iMo4755i) {
                z10 = true;
            }
            if (z13 || z10) {
                if (c0743a.f3170d) {
                    iMo4759m = iMo4755i;
                }
                c0743a.f3169c = iMo4759m;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: I */
    public RecyclerView.C0771r mo3820I() {
        return new RecyclerView.C0771r(-2, -2);
    }

    /* JADX INFO: renamed from: I2 */
    public final boolean m3899I2(RecyclerView.C0752c0 c0752c0, C0743a c0743a) {
        int i10;
        if (!c0752c0.m4138e() && (i10 = this.f3151A) != -1) {
            if (i10 >= 0 && i10 < c0752c0.m4135b()) {
                c0743a.f3168b = this.f3151A;
                C0746d c0746d = this.f3154D;
                if (c0746d != null && c0746d.m3962a()) {
                    boolean z10 = this.f3154D.f3191c;
                    c0743a.f3170d = z10;
                    if (z10) {
                        c0743a.f3169c = this.f3161u.mo4755i() - this.f3154D.f3190b;
                    } else {
                        c0743a.f3169c = this.f3161u.mo4759m() + this.f3154D.f3190b;
                    }
                    return true;
                }
                if (this.f3152B != Integer.MIN_VALUE) {
                    boolean z11 = this.f3164x;
                    c0743a.f3170d = z11;
                    if (z11) {
                        c0743a.f3169c = this.f3161u.mo4755i() - this.f3152B;
                    } else {
                        c0743a.f3169c = this.f3161u.mo4759m() + this.f3152B;
                    }
                    return true;
                }
                View viewMo3897H = mo3897H(this.f3151A);
                if (viewMo3897H == null) {
                    if (m4317O() > 0) {
                        c0743a.f3170d = (this.f3151A < m4356l0(m4316N(0))) == this.f3164x;
                    }
                    c0743a.m3950a();
                } else {
                    if (this.f3161u.mo4751e(viewMo3897H) > this.f3161u.mo4760n()) {
                        c0743a.m3950a();
                        return true;
                    }
                    if (this.f3161u.mo4753g(viewMo3897H) - this.f3161u.mo4759m() < 0) {
                        c0743a.f3169c = this.f3161u.mo4759m();
                        c0743a.f3170d = false;
                        return true;
                    }
                    if (this.f3161u.mo4755i() - this.f3161u.mo4750d(viewMo3897H) < 0) {
                        c0743a.f3169c = this.f3161u.mo4755i();
                        c0743a.f3170d = true;
                        return true;
                    }
                    c0743a.f3169c = c0743a.f3170d ? this.f3161u.mo4750d(viewMo3897H) + this.f3161u.m4761o() : this.f3161u.mo4753g(viewMo3897H);
                }
                return true;
            }
            this.f3151A = -1;
            this.f3152B = Integer.MIN_VALUE;
        }
        return false;
    }

    /* JADX INFO: renamed from: J2 */
    public final void m3900J2(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0, C0743a c0743a) {
        if (m3899I2(c0752c0, c0743a) || m3898H2(c0777x, c0752c0, c0743a)) {
            return;
        }
        c0743a.m3950a();
        c0743a.f3168b = this.f3165y ? c0752c0.m4135b() - 1 : 0;
    }

    /* JADX INFO: renamed from: K2 */
    public final void m3901K2(int i10, int i11, boolean z10, RecyclerView.C0752c0 c0752c0) {
        int iMo4759m;
        this.f3160t.f3188m = m3890A2();
        this.f3160t.f3181f = i10;
        int[] iArr = this.f3158H;
        iArr[0] = 0;
        iArr[1] = 0;
        mo3910R1(c0752c0, iArr);
        int iMax = Math.max(0, this.f3158H[0]);
        int iMax2 = Math.max(0, this.f3158H[1]);
        boolean z11 = i10 == 1;
        C0745c c0745c = this.f3160t;
        int i12 = z11 ? iMax2 : iMax;
        c0745c.f3183h = i12;
        if (!z11) {
            iMax = iMax2;
        }
        c0745c.f3184i = iMax;
        if (z11) {
            c0745c.f3183h = i12 + this.f3161u.mo4756j();
            View viewM3887n2 = m3887n2();
            C0745c c0745c2 = this.f3160t;
            c0745c2.f3180e = this.f3164x ? -1 : 1;
            int iM4356l0 = m4356l0(viewM3887n2);
            C0745c c0745c3 = this.f3160t;
            c0745c2.f3179d = iM4356l0 + c0745c3.f3180e;
            c0745c3.f3177b = this.f3161u.mo4750d(viewM3887n2);
            iMo4759m = this.f3161u.mo4750d(viewM3887n2) - this.f3161u.mo4755i();
        } else {
            View viewM3888o2 = m3888o2();
            this.f3160t.f3183h += this.f3161u.mo4759m();
            C0745c c0745c4 = this.f3160t;
            c0745c4.f3180e = this.f3164x ? 1 : -1;
            int iM4356l1 = m4356l0(viewM3888o2);
            C0745c c0745c5 = this.f3160t;
            c0745c4.f3179d = iM4356l1 + c0745c5.f3180e;
            c0745c5.f3177b = this.f3161u.mo4753g(viewM3888o2);
            iMo4759m = (-this.f3161u.mo4753g(viewM3888o2)) + this.f3161u.mo4759m();
        }
        C0745c c0745c6 = this.f3160t;
        c0745c6.f3178c = i11;
        if (z10) {
            c0745c6.f3178c = i11 - iMo4759m;
        }
        c0745c6.f3182g = iMo4759m;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: L1 */
    public boolean mo3902L1() {
        return (m4336c0() == 1073741824 || m4372t0() == 1073741824 || !m4374u0()) ? false : true;
    }

    /* JADX INFO: renamed from: L2 */
    public final void m3903L2(int i10, int i11) {
        this.f3160t.f3178c = this.f3161u.mo4755i() - i11;
        C0745c c0745c = this.f3160t;
        c0745c.f3180e = this.f3164x ? -1 : 1;
        c0745c.f3179d = i10;
        c0745c.f3181f = 1;
        c0745c.f3177b = i11;
        c0745c.f3182g = Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: M2 */
    public final void m3904M2(C0743a c0743a) {
        m3903L2(c0743a.f3168b, c0743a.f3169c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: N0 */
    public void mo3905N0(RecyclerView recyclerView, RecyclerView.C0777x c0777x) {
        super.mo3905N0(recyclerView, c0777x);
        if (this.f3153C) {
            m4365p1(c0777x);
            c0777x.m4438c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: N1 */
    public void mo3906N1(RecyclerView recyclerView, RecyclerView.C0752c0 c0752c0, int i10) {
        C0797l c0797l = new C0797l(recyclerView.getContext());
        c0797l.m4126p(i10);
        m4318O1(c0797l);
    }

    /* JADX INFO: renamed from: N2 */
    public final void m3907N2(int i10, int i11) {
        this.f3160t.f3178c = i11 - this.f3161u.mo4759m();
        C0745c c0745c = this.f3160t;
        c0745c.f3179d = i10;
        c0745c.f3180e = this.f3164x ? 1 : -1;
        c0745c.f3181f = -1;
        c0745c.f3177b = i11;
        c0745c.f3182g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: O0 */
    public View mo3823O0(View view, int i10, RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0) {
        int iM3914W1;
        m3891B2();
        if (m4317O() == 0 || (iM3914W1 = m3914W1(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        m3916Y1();
        m3901K2(iM3914W1, (int) (this.f3161u.mo4760n() * 0.33333334f), false, c0752c0);
        C0745c c0745c = this.f3160t;
        c0745c.f3182g = Integer.MIN_VALUE;
        c0745c.f3176a = false;
        m3917Z1(c0777x, c0745c, c0752c0, true);
        View viewM3930j2 = iM3914W1 == -1 ? m3930j2() : m3929i2();
        View viewM3888o2 = iM3914W1 == -1 ? m3888o2() : m3887n2();
        if (!viewM3888o2.hasFocusable()) {
            return viewM3930j2;
        }
        if (viewM3930j2 == null) {
            return null;
        }
        return viewM3888o2;
    }

    /* JADX INFO: renamed from: O2 */
    public final void m3908O2(C0743a c0743a) {
        m3907N2(c0743a.f3168b, c0743a.f3169c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: P0 */
    public void mo3909P0(AccessibilityEvent accessibilityEvent) {
        super.mo3909P0(accessibilityEvent);
        if (m4317O() > 0) {
            accessibilityEvent.setFromIndex(m3922d2());
            accessibilityEvent.setToIndex(m3924f2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: Q1 */
    public boolean mo3825Q1() {
        return this.f3154D == null && this.f3162v == this.f3165y;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: R0 */
    public void mo3827R0(@NonNull RecyclerView.C0777x c0777x, @NonNull RecyclerView.C0752c0 c0752c0, @NonNull C13038p c13038p) {
        super.mo3827R0(c0777x, c0752c0, c13038p);
        RecyclerView.AbstractC0761h abstractC0761h = this.f3367b.f3254m;
        if (abstractC0761h == null || abstractC0761h.mo4216e() <= 0) {
            return;
        }
        c13038p.m49754b(C13038p.a.f47733B);
    }

    /* JADX INFO: renamed from: R1 */
    public void mo3910R1(@NonNull RecyclerView.C0752c0 c0752c0, @NonNull int[] iArr) {
        int i10;
        int iM3935p2 = m3935p2(c0752c0);
        if (this.f3160t.f3181f == -1) {
            i10 = 0;
        } else {
            i10 = iM3935p2;
            iM3935p2 = 0;
        }
        iArr[0] = iM3935p2;
        iArr[1] = i10;
    }

    /* JADX INFO: renamed from: S1 */
    public void mo3830S1(RecyclerView.C0752c0 c0752c0, C0745c c0745c, RecyclerView.AbstractC0770q.c cVar) {
        int i10 = c0745c.f3179d;
        if (i10 < 0 || i10 >= c0752c0.m4135b()) {
            return;
        }
        cVar.mo4390a(i10, Math.max(0, c0745c.f3182g));
    }

    /* JADX INFO: renamed from: T1 */
    public final int m3911T1(RecyclerView.C0752c0 c0752c0) {
        if (m4317O() == 0) {
            return 0;
        }
        m3916Y1();
        return C0802q.m4781a(c0752c0, this.f3161u, m3921c2(!this.f3166z, true), m3919b2(!this.f3166z, true), this, this.f3166z);
    }

    /* JADX INFO: renamed from: U1 */
    public final int m3912U1(RecyclerView.C0752c0 c0752c0) {
        if (m4317O() == 0) {
            return 0;
        }
        m3916Y1();
        return C0802q.m4782b(c0752c0, this.f3161u, m3921c2(!this.f3166z, true), m3919b2(!this.f3166z, true), this, this.f3166z, this.f3164x);
    }

    /* JADX INFO: renamed from: V1 */
    public final int m3913V1(RecyclerView.C0752c0 c0752c0) {
        if (m4317O() == 0) {
            return 0;
        }
        m3916Y1();
        return C0802q.m4783c(c0752c0, this.f3161u, m3921c2(!this.f3166z, true), m3919b2(!this.f3166z, true), this, this.f3166z);
    }

    /* JADX INFO: renamed from: W1 */
    public int m3914W1(int i10) {
        if (i10 == 1) {
            return (this.f3159s != 1 && m3938r2()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.f3159s != 1 && m3938r2()) ? -1 : 1;
        }
        if (i10 == 17) {
            return this.f3159s == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return this.f3159s == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 != 66) {
            return (i10 == 130 && this.f3159s == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f3159s == 0 ? 1 : Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: X1 */
    public C0745c m3915X1() {
        return new C0745c();
    }

    /* JADX INFO: renamed from: Y1 */
    public void m3916Y1() {
        if (this.f3160t == null) {
            this.f3160t = m3915X1();
        }
    }

    /* JADX INFO: renamed from: Z1 */
    public int m3917Z1(RecyclerView.C0777x c0777x, C0745c c0745c, RecyclerView.C0752c0 c0752c0, boolean z10) {
        int i10 = c0745c.f3178c;
        int i11 = c0745c.f3182g;
        if (i11 != Integer.MIN_VALUE) {
            if (i10 < 0) {
                c0745c.f3182g = i11 + i10;
            }
            m3945w2(c0777x, c0745c);
        }
        int i12 = c0745c.f3178c + c0745c.f3183h;
        C0744b c0744b = this.f3156F;
        while (true) {
            if ((!c0745c.f3188m && i12 <= 0) || !c0745c.m3958c(c0752c0)) {
                break;
            }
            c0744b.m3955a();
            mo3869t2(c0777x, c0752c0, c0745c, c0744b);
            if (!c0744b.f3173b) {
                c0745c.f3177b += c0744b.f3172a * c0745c.f3181f;
                if (!c0744b.f3174c || c0745c.f3187l != null || !c0752c0.m4138e()) {
                    int i13 = c0745c.f3178c;
                    int i14 = c0744b.f3172a;
                    c0745c.f3178c = i13 - i14;
                    i12 -= i14;
                }
                int i15 = c0745c.f3182g;
                if (i15 != Integer.MIN_VALUE) {
                    int i16 = i15 + c0744b.f3172a;
                    c0745c.f3182g = i16;
                    int i17 = c0745c.f3178c;
                    if (i17 < 0) {
                        c0745c.f3182g = i16 + i17;
                    }
                    m3945w2(c0777x, c0745c);
                }
                if (z10 && c0744b.f3175d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i10 - c0745c.f3178c;
    }

    /* JADX INFO: renamed from: a2 */
    public final View m3918a2() {
        return m3925g2(0, m4317O());
    }

    /* JADX INFO: renamed from: b2 */
    public View m3919b2(boolean z10, boolean z11) {
        return this.f3164x ? m3927h2(0, m4317O(), z10, z11) : m3927h2(m4317O() - 1, -1, z10, z11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0750b0.b
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: c */
    public PointF mo3920c(int i10) {
        if (m4317O() == 0) {
            return null;
        }
        int i11 = (i10 < m4356l0(m4316N(0))) != this.f3164x ? -1 : 1;
        return this.f3159s == 0 ? new PointF(i11, 0.0f) : new PointF(0.0f, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: c1 */
    public void mo3846c1(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0) {
        int i10;
        int i11;
        int i12;
        int i13;
        int iM3932l2;
        int i14;
        View viewMo3897H;
        int iMo4753g;
        int iMo4755i;
        int i15 = -1;
        if (!(this.f3154D == null && this.f3151A == -1) && c0752c0.m4135b() == 0) {
            m4365p1(c0777x);
            return;
        }
        C0746d c0746d = this.f3154D;
        if (c0746d != null && c0746d.m3962a()) {
            this.f3151A = this.f3154D.f3189a;
        }
        m3916Y1();
        this.f3160t.f3176a = false;
        m3891B2();
        View viewM4333a0 = m4333a0();
        C0743a c0743a = this.f3155E;
        if (!c0743a.f3171e || this.f3151A != -1 || this.f3154D != null) {
            c0743a.m3954e();
            C0743a c0743a2 = this.f3155E;
            c0743a2.f3170d = this.f3164x ^ this.f3165y;
            m3900J2(c0777x, c0752c0, c0743a2);
            this.f3155E.f3171e = true;
        } else if (viewM4333a0 != null && (this.f3161u.mo4753g(viewM4333a0) >= this.f3161u.mo4755i() || this.f3161u.mo4750d(viewM4333a0) <= this.f3161u.mo4759m())) {
            this.f3155E.m3952c(viewM4333a0, m4356l0(viewM4333a0));
        }
        C0745c c0745c = this.f3160t;
        c0745c.f3181f = c0745c.f3186k >= 0 ? 1 : -1;
        int[] iArr = this.f3158H;
        iArr[0] = 0;
        iArr[1] = 0;
        mo3910R1(c0752c0, iArr);
        int iMax = Math.max(0, this.f3158H[0]) + this.f3161u.mo4759m();
        int iMax2 = Math.max(0, this.f3158H[1]) + this.f3161u.mo4756j();
        if (c0752c0.m4138e() && (i14 = this.f3151A) != -1 && this.f3152B != Integer.MIN_VALUE && (viewMo3897H = mo3897H(i14)) != null) {
            if (this.f3164x) {
                iMo4755i = this.f3161u.mo4755i() - this.f3161u.mo4750d(viewMo3897H);
                iMo4753g = this.f3152B;
            } else {
                iMo4753g = this.f3161u.mo4753g(viewMo3897H) - this.f3161u.mo4759m();
                iMo4755i = this.f3152B;
            }
            int i16 = iMo4755i - iMo4753g;
            if (i16 > 0) {
                iMax += i16;
            } else {
                iMax2 -= i16;
            }
        }
        C0743a c0743a3 = this.f3155E;
        if (!c0743a3.f3170d ? !this.f3164x : this.f3164x) {
            i15 = 1;
        }
        mo3872v2(c0777x, c0752c0, c0743a3, i15);
        m4290B(c0777x);
        this.f3160t.f3188m = m3890A2();
        this.f3160t.f3185j = c0752c0.m4138e();
        this.f3160t.f3184i = 0;
        C0743a c0743a4 = this.f3155E;
        if (c0743a4.f3170d) {
            m3908O2(c0743a4);
            C0745c c0745c2 = this.f3160t;
            c0745c2.f3183h = iMax;
            m3917Z1(c0777x, c0745c2, c0752c0, false);
            C0745c c0745c3 = this.f3160t;
            i11 = c0745c3.f3177b;
            int i17 = c0745c3.f3179d;
            int i18 = c0745c3.f3178c;
            if (i18 > 0) {
                iMax2 += i18;
            }
            m3904M2(this.f3155E);
            C0745c c0745c4 = this.f3160t;
            c0745c4.f3183h = iMax2;
            c0745c4.f3179d += c0745c4.f3180e;
            m3917Z1(c0777x, c0745c4, c0752c0, false);
            C0745c c0745c5 = this.f3160t;
            i10 = c0745c5.f3177b;
            int i19 = c0745c5.f3178c;
            if (i19 > 0) {
                m3907N2(i17, i11);
                C0745c c0745c6 = this.f3160t;
                c0745c6.f3183h = i19;
                m3917Z1(c0777x, c0745c6, c0752c0, false);
                i11 = this.f3160t.f3177b;
            }
        } else {
            m3904M2(c0743a4);
            C0745c c0745c7 = this.f3160t;
            c0745c7.f3183h = iMax2;
            m3917Z1(c0777x, c0745c7, c0752c0, false);
            C0745c c0745c8 = this.f3160t;
            i10 = c0745c8.f3177b;
            int i20 = c0745c8.f3179d;
            int i21 = c0745c8.f3178c;
            if (i21 > 0) {
                iMax += i21;
            }
            m3908O2(this.f3155E);
            C0745c c0745c9 = this.f3160t;
            c0745c9.f3183h = iMax;
            c0745c9.f3179d += c0745c9.f3180e;
            m3917Z1(c0777x, c0745c9, c0752c0, false);
            C0745c c0745c10 = this.f3160t;
            i11 = c0745c10.f3177b;
            int i22 = c0745c10.f3178c;
            if (i22 > 0) {
                m3903L2(i20, i10);
                C0745c c0745c11 = this.f3160t;
                c0745c11.f3183h = i22;
                m3917Z1(c0777x, c0745c11, c0752c0, false);
                i10 = this.f3160t.f3177b;
            }
        }
        if (m4317O() > 0) {
            if (this.f3164x ^ this.f3165y) {
                int iM3932l3 = m3932l2(i10, c0777x, c0752c0, true);
                i12 = i11 + iM3932l3;
                i13 = i10 + iM3932l3;
                iM3932l2 = m3933m2(i12, c0777x, c0752c0, false);
            } else {
                int iM3933m2 = m3933m2(i11, c0777x, c0752c0, true);
                i12 = i11 + iM3933m2;
                i13 = i10 + iM3933m2;
                iM3932l2 = m3932l2(i13, c0777x, c0752c0, false);
            }
            i11 = i12 + iM3932l2;
            i10 = i13 + iM3932l2;
        }
        m3942u2(c0777x, c0752c0, i11, i10);
        if (c0752c0.m4138e()) {
            this.f3155E.m3954e();
        } else {
            this.f3161u.m4765s();
        }
        this.f3162v = this.f3165y;
    }

    /* JADX INFO: renamed from: c2 */
    public View m3921c2(boolean z10, boolean z11) {
        return this.f3164x ? m3927h2(m4317O() - 1, -1, z10, z11) : m3927h2(0, m4317O(), z10, z11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: d1 */
    public void mo3848d1(RecyclerView.C0752c0 c0752c0) {
        super.mo3848d1(c0752c0);
        this.f3154D = null;
        this.f3151A = -1;
        this.f3152B = Integer.MIN_VALUE;
        this.f3155E.m3954e();
    }

    /* JADX INFO: renamed from: d2 */
    public int m3922d2() {
        View viewM3927h2 = m3927h2(0, m4317O(), false, true);
        if (viewM3927h2 == null) {
            return -1;
        }
        return m4356l0(viewM3927h2);
    }

    /* JADX INFO: renamed from: e2 */
    public final View m3923e2() {
        return m3925g2(m4317O() - 1, -1);
    }

    /* JADX INFO: renamed from: f2 */
    public int m3924f2() {
        View viewM3927h2 = m3927h2(m4317O() - 1, -1, false, true);
        if (viewM3927h2 == null) {
            return -1;
        }
        return m4356l0(viewM3927h2);
    }

    /* JADX INFO: renamed from: g2 */
    public View m3925g2(int i10, int i11) {
        int i12;
        int i13;
        m3916Y1();
        if (i11 <= i10 && i11 >= i10) {
            return m4316N(i10);
        }
        if (this.f3161u.mo4753g(m4316N(i10)) < this.f3161u.mo4759m()) {
            i12 = 16644;
            i13 = 16388;
        } else {
            i12 = 4161;
            i13 = 4097;
        }
        return this.f3159s == 0 ? this.f3370e.m4805a(i10, i11, i12, i13) : this.f3371f.m4805a(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: h1 */
    public void mo3926h1(Parcelable parcelable) {
        if (parcelable instanceof C0746d) {
            C0746d c0746d = (C0746d) parcelable;
            this.f3154D = c0746d;
            if (this.f3151A != -1) {
                c0746d.m3963f();
            }
            m4382y1();
        }
    }

    /* JADX INFO: renamed from: h2 */
    public View m3927h2(int i10, int i11, boolean z10, boolean z11) {
        m3916Y1();
        int i12 = z10 ? 24579 : 320;
        int i13 = z11 ? 320 : 0;
        return this.f3159s == 0 ? this.f3370e.m4805a(i10, i11, i12, i13) : this.f3371f.m4805a(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: i1 */
    public Parcelable mo3928i1() {
        if (this.f3154D != null) {
            return new C0746d(this.f3154D);
        }
        C0746d c0746d = new C0746d();
        if (m4317O() <= 0) {
            c0746d.m3963f();
            return c0746d;
        }
        m3916Y1();
        boolean z10 = this.f3162v ^ this.f3164x;
        c0746d.f3191c = z10;
        if (z10) {
            View viewM3887n2 = m3887n2();
            c0746d.f3190b = this.f3161u.mo4755i() - this.f3161u.mo4750d(viewM3887n2);
            c0746d.f3189a = m4356l0(viewM3887n2);
            return c0746d;
        }
        View viewM3888o2 = m3888o2();
        c0746d.f3189a = m4356l0(viewM3888o2);
        c0746d.f3190b = this.f3161u.mo4753g(viewM3888o2) - this.f3161u.mo4759m();
        return c0746d;
    }

    /* JADX INFO: renamed from: i2 */
    public final View m3929i2() {
        return this.f3164x ? m3918a2() : m3923e2();
    }

    /* JADX INFO: renamed from: j2 */
    public final View m3930j2() {
        return this.f3164x ? m3923e2() : m3918a2();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX INFO: renamed from: k2 */
    public View mo3856k2(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0, boolean z10, boolean z11) {
        int i10;
        int iM4317O;
        int i11;
        m3916Y1();
        int iM4317O2 = m4317O();
        if (z11) {
            iM4317O = m4317O() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = iM4317O2;
            iM4317O = 0;
            i11 = 1;
        }
        int iM4135b = c0752c0.m4135b();
        int iMo4759m = this.f3161u.mo4759m();
        int iMo4755i = this.f3161u.mo4755i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iM4317O != i10) {
            View viewM4316N = m4316N(iM4317O);
            int iM4356l0 = m4356l0(viewM4316N);
            int iMo4753g = this.f3161u.mo4753g(viewM4316N);
            int iMo4750d = this.f3161u.mo4750d(viewM4316N);
            if (iM4356l0 >= 0 && iM4356l0 < iM4135b) {
                if (!((RecyclerView.C0771r) viewM4316N.getLayoutParams()).m4394d()) {
                    boolean z12 = iMo4750d <= iMo4759m && iMo4753g < iMo4759m;
                    boolean z13 = iMo4753g >= iMo4755i && iMo4750d > iMo4755i;
                    if (!z12 && !z13) {
                        return viewM4316N;
                    }
                    if (z10) {
                        if (z13) {
                            view2 = viewM4316N;
                        } else if (view == null) {
                            view = viewM4316N;
                        }
                    } else if (z12) {
                        view2 = viewM4316N;
                    } else if (view == null) {
                        view = viewM4316N;
                    }
                } else if (view3 == null) {
                    view3 = viewM4316N;
                }
            }
            iM4317O += i11;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: l */
    public void mo3931l(String str) {
        if (this.f3154D == null) {
            super.mo3931l(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: l1 */
    public boolean mo3858l1(int i10, Bundle bundle) {
        int iMin;
        if (super.mo3858l1(i10, bundle)) {
            return true;
        }
        if (i10 == 16908343 && bundle != null) {
            if (this.f3159s == 1) {
                int i11 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
                if (i11 < 0) {
                    return false;
                }
                RecyclerView recyclerView = this.f3367b;
                iMin = Math.min(i11, mo3862o0(recyclerView.f3234c, recyclerView.f3249j0) - 1);
            } else {
                int i12 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
                if (i12 < 0) {
                    return false;
                }
                RecyclerView recyclerView2 = this.f3367b;
                iMin = Math.min(i12, mo3829S(recyclerView2.f3234c, recyclerView2.f3249j0) - 1);
            }
            if (iMin >= 0) {
                m3894D2(iMin, 0);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l2 */
    public final int m3932l2(int i10, RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0, boolean z10) {
        int iMo4755i;
        int iMo4755i2 = this.f3161u.mo4755i() - i10;
        if (iMo4755i2 <= 0) {
            return 0;
        }
        int i11 = -m3893C2(-iMo4755i2, c0777x, c0752c0);
        int i12 = i10 + i11;
        if (!z10 || (iMo4755i = this.f3161u.mo4755i() - i12) <= 0) {
            return i11;
        }
        this.f3161u.mo4764r(iMo4755i);
        return iMo4755i + i11;
    }

    /* JADX INFO: renamed from: m2 */
    public final int m3933m2(int i10, RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0, boolean z10) {
        int iMo4759m;
        int iMo4759m2 = i10 - this.f3161u.mo4759m();
        if (iMo4759m2 <= 0) {
            return 0;
        }
        int i11 = -m3893C2(iMo4759m2, c0777x, c0752c0);
        int i12 = i10 + i11;
        if (!z10 || (iMo4759m = i12 - this.f3161u.mo4759m()) <= 0) {
            return i11;
        }
        this.f3161u.mo4764r(-iMo4759m);
        return i11 - iMo4759m;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: p */
    public boolean mo3934p() {
        return this.f3159s == 0;
    }

    @Deprecated
    /* JADX INFO: renamed from: p2 */
    public int m3935p2(RecyclerView.C0752c0 c0752c0) {
        if (c0752c0.m4137d()) {
            return this.f3161u.mo4760n();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: q */
    public boolean mo3936q() {
        return this.f3159s == 1;
    }

    /* JADX INFO: renamed from: q2 */
    public int m3937q2() {
        return this.f3159s;
    }

    /* JADX INFO: renamed from: r2 */
    public boolean m3938r2() {
        return m4337d0() == 1;
    }

    /* JADX INFO: renamed from: s2 */
    public boolean m3939s2() {
        return this.f3166z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: t */
    public void mo3940t(int i10, int i11, RecyclerView.C0752c0 c0752c0, RecyclerView.AbstractC0770q.c cVar) {
        if (this.f3159s != 0) {
            i10 = i11;
        }
        if (m4317O() == 0 || i10 == 0) {
            return;
        }
        m3916Y1();
        m3901K2(i10 > 0 ? 1 : -1, Math.abs(i10), true, c0752c0);
        mo3830S1(c0752c0, this.f3160t, cVar);
    }

    /* JADX INFO: renamed from: t2 */
    public void mo3869t2(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0, C0745c c0745c, C0744b c0744b) {
        int iMo4752f;
        int i10;
        int i11;
        int i12;
        int iM4349i0;
        int iMo4752f2;
        int i13;
        int i14;
        View viewM3959d = c0745c.m3959d(c0777x);
        if (viewM3959d == null) {
            c0744b.f3173b = true;
            return;
        }
        RecyclerView.C0771r c0771r = (RecyclerView.C0771r) viewM3959d.getLayoutParams();
        if (c0745c.f3187l == null) {
            if (this.f3164x == (c0745c.f3181f == -1)) {
                m4348i(viewM3959d);
            } else {
                m4350j(viewM3959d, 0);
            }
        } else {
            if (this.f3164x == (c0745c.f3181f == -1)) {
                m4343g(viewM3959d);
            } else {
                m4346h(viewM3959d, 0);
            }
        }
        mo4299F0(viewM3959d, 0, 0);
        c0744b.f3172a = this.f3161u.mo4751e(viewM3959d);
        if (this.f3159s == 1) {
            if (m3938r2()) {
                iMo4752f2 = m4370s0() - m4351j0();
                iM4349i0 = iMo4752f2 - this.f3161u.mo4752f(viewM3959d);
            } else {
                iM4349i0 = m4349i0();
                iMo4752f2 = this.f3161u.mo4752f(viewM3959d) + iM4349i0;
            }
            if (c0745c.f3181f == -1) {
                i14 = c0745c.f3177b;
                i13 = i14 - c0744b.f3172a;
            } else {
                i13 = c0745c.f3177b;
                i14 = c0744b.f3172a + i13;
            }
            int i15 = iM4349i0;
            i12 = i13;
            i11 = i15;
            iMo4752f = i14;
            i10 = iMo4752f2;
        } else {
            int iM4354k0 = m4354k0();
            iMo4752f = this.f3161u.mo4752f(viewM3959d) + iM4354k0;
            if (c0745c.f3181f == -1) {
                int i16 = c0745c.f3177b;
                i11 = i16 - c0744b.f3172a;
                i10 = i16;
            } else {
                int i17 = c0745c.f3177b;
                i10 = c0744b.f3172a + i17;
                i11 = i17;
            }
            i12 = iM4354k0;
        }
        m4296E0(viewM3959d, i11, i12, i10, iMo4752f);
        if (c0771r.m4394d() || c0771r.m4393c()) {
            c0744b.f3174c = true;
        }
        c0744b.f3175d = viewM3959d.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: u */
    public void mo3941u(int i10, RecyclerView.AbstractC0770q.c cVar) {
        boolean z10;
        int i11;
        C0746d c0746d = this.f3154D;
        if (c0746d == null || !c0746d.m3962a()) {
            m3891B2();
            z10 = this.f3164x;
            i11 = this.f3151A;
            if (i11 == -1) {
                i11 = z10 ? i10 - 1 : 0;
            }
        } else {
            C0746d c0746d2 = this.f3154D;
            z10 = c0746d2.f3191c;
            i11 = c0746d2.f3189a;
        }
        int i12 = z10 ? -1 : 1;
        for (int i13 = 0; i13 < this.f3157G && i11 >= 0 && i11 < i10; i13++) {
            cVar.mo4390a(i11, 0);
            i11 += i12;
        }
    }

    /* JADX INFO: renamed from: u2 */
    public final void m3942u2(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0, int i10, int i11) {
        if (!c0752c0.m4140g() || m4317O() == 0 || c0752c0.m4138e() || !mo3825Q1()) {
            return;
        }
        List<RecyclerView.AbstractC0760g0> listM4446k = c0777x.m4446k();
        int size = listM4446k.size();
        int iM4356l0 = m4356l0(m4316N(0));
        int iMo4751e = 0;
        int iMo4751e2 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            RecyclerView.AbstractC0760g0 abstractC0760g0 = listM4446k.get(i12);
            if (!abstractC0760g0.m4206w()) {
                if ((abstractC0760g0.m4197n() < iM4356l0) != this.f3164x) {
                    iMo4751e += this.f3161u.mo4751e(abstractC0760g0.f3329a);
                } else {
                    iMo4751e2 += this.f3161u.mo4751e(abstractC0760g0.f3329a);
                }
            }
        }
        this.f3160t.f3187l = listM4446k;
        if (iMo4751e > 0) {
            m3907N2(m4356l0(m3888o2()), i10);
            C0745c c0745c = this.f3160t;
            c0745c.f3183h = iMo4751e;
            c0745c.f3178c = 0;
            c0745c.m3956a();
            m3917Z1(c0777x, this.f3160t, c0752c0, false);
        }
        if (iMo4751e2 > 0) {
            m3903L2(m4356l0(m3887n2()), i11);
            C0745c c0745c2 = this.f3160t;
            c0745c2.f3183h = iMo4751e2;
            c0745c2.f3178c = 0;
            c0745c2.m3956a();
            m3917Z1(c0777x, this.f3160t, c0752c0, false);
        }
        this.f3160t.f3187l = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: v */
    public int mo3943v(RecyclerView.C0752c0 c0752c0) {
        return m3911T1(c0752c0);
    }

    /* JADX INFO: renamed from: v2 */
    public void mo3872v2(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0, C0743a c0743a, int i10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: w */
    public int mo3873w(RecyclerView.C0752c0 c0752c0) {
        return m3912U1(c0752c0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: w0 */
    public boolean mo3944w0() {
        return true;
    }

    /* JADX INFO: renamed from: w2 */
    public final void m3945w2(RecyclerView.C0777x c0777x, C0745c c0745c) {
        if (!c0745c.f3176a || c0745c.f3188m) {
            return;
        }
        int i10 = c0745c.f3182g;
        int i11 = c0745c.f3184i;
        if (c0745c.f3181f == -1) {
            m3948y2(c0777x, i10, i11);
        } else {
            m3949z2(c0777x, i10, i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: x */
    public int mo3874x(RecyclerView.C0752c0 c0752c0) {
        return m3913V1(c0752c0);
    }

    /* JADX INFO: renamed from: x2 */
    public final void m3946x2(RecyclerView.C0777x c0777x, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        if (i11 <= i10) {
            while (i10 > i11) {
                m4371s1(i10, c0777x);
                i10--;
            }
        } else {
            for (int i12 = i11 - 1; i12 >= i10; i12--) {
                m4371s1(i12, c0777x);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: y */
    public int mo3947y(RecyclerView.C0752c0 c0752c0) {
        return m3911T1(c0752c0);
    }

    /* JADX INFO: renamed from: y2 */
    public final void m3948y2(RecyclerView.C0777x c0777x, int i10, int i11) {
        int iM4317O = m4317O();
        if (i10 < 0) {
            return;
        }
        int iMo4754h = (this.f3161u.mo4754h() - i10) + i11;
        if (this.f3164x) {
            for (int i12 = 0; i12 < iM4317O; i12++) {
                View viewM4316N = m4316N(i12);
                if (this.f3161u.mo4753g(viewM4316N) < iMo4754h || this.f3161u.mo4763q(viewM4316N) < iMo4754h) {
                    m3946x2(c0777x, 0, i12);
                    return;
                }
            }
            return;
        }
        int i13 = iM4317O - 1;
        for (int i14 = i13; i14 >= 0; i14--) {
            View viewM4316N2 = m4316N(i14);
            if (this.f3161u.mo4753g(viewM4316N2) < iMo4754h || this.f3161u.mo4763q(viewM4316N2) < iMo4754h) {
                m3946x2(c0777x, i13, i14);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: z */
    public int mo3875z(RecyclerView.C0752c0 c0752c0) {
        return m3912U1(c0752c0);
    }

    /* JADX INFO: renamed from: z2 */
    public final void m3949z2(RecyclerView.C0777x c0777x, int i10, int i11) {
        if (i10 < 0) {
            return;
        }
        int i12 = i10 - i11;
        int iM4317O = m4317O();
        if (!this.f3164x) {
            for (int i13 = 0; i13 < iM4317O; i13++) {
                View viewM4316N = m4316N(i13);
                if (this.f3161u.mo4750d(viewM4316N) > i12 || this.f3161u.mo4762p(viewM4316N) > i12) {
                    m3946x2(c0777x, 0, i13);
                    return;
                }
            }
            return;
        }
        int i14 = iM4317O - 1;
        for (int i15 = i14; i15 >= 0; i15--) {
            View viewM4316N2 = m4316N(i15);
            if (this.f3161u.mo4750d(viewM4316N2) > i12 || this.f3161u.mo4762p(viewM4316N2) > i12) {
                m3946x2(c0777x, i14, i15);
                return;
            }
        }
    }

    public LinearLayoutManager(@SuppressLint({"UnknownNullness"}) Context context, int i10, boolean z10) {
        this.f3159s = 1;
        this.f3163w = false;
        this.f3164x = false;
        this.f3165y = false;
        this.f3166z = true;
        this.f3151A = -1;
        this.f3152B = Integer.MIN_VALUE;
        this.f3154D = null;
        this.f3155E = new C0743a();
        this.f3156F = new C0744b();
        this.f3157G = 2;
        this.f3158H = new int[2];
        m3895E2(i10);
        m3896F2(z10);
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f3159s = 1;
        this.f3163w = false;
        this.f3164x = false;
        this.f3165y = false;
        this.f3166z = true;
        this.f3151A = -1;
        this.f3152B = Integer.MIN_VALUE;
        this.f3154D = null;
        this.f3155E = new C0743a();
        this.f3156F = new C0744b();
        this.f3157G = 2;
        this.f3158H = new int[2];
        RecyclerView.AbstractC0770q.d dVarM4287m0 = RecyclerView.AbstractC0770q.m4287m0(context, attributeSet, i10, i11);
        m3895E2(dVarM4287m0.f3386a);
        m3896F2(dVarM4287m0.f3388c);
        mo3818G2(dVarM4287m0.f3389d);
    }
}
