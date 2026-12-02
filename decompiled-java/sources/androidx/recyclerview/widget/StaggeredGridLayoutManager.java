package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import p580y2.C13038p;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.AbstractC0770q implements RecyclerView.AbstractC0750b0.b {

    /* JADX INFO: renamed from: B */
    public BitSet f3411B;

    /* JADX INFO: renamed from: G */
    public boolean f3416G;

    /* JADX INFO: renamed from: H */
    public boolean f3417H;

    /* JADX INFO: renamed from: I */
    public C0784e f3418I;

    /* JADX INFO: renamed from: J */
    public int f3419J;

    /* JADX INFO: renamed from: O */
    public int[] f3424O;

    /* JADX INFO: renamed from: t */
    public C0785f[] f3427t;

    /* JADX INFO: renamed from: u */
    @NonNull
    public AbstractC0799n f3428u;

    /* JADX INFO: renamed from: v */
    @NonNull
    public AbstractC0799n f3429v;

    /* JADX INFO: renamed from: w */
    public int f3430w;

    /* JADX INFO: renamed from: x */
    public int f3431x;

    /* JADX INFO: renamed from: y */
    @NonNull
    public final C0796k f3432y;

    /* JADX INFO: renamed from: s */
    public int f3426s = -1;

    /* JADX INFO: renamed from: z */
    public boolean f3433z = false;

    /* JADX INFO: renamed from: A */
    public boolean f3410A = false;

    /* JADX INFO: renamed from: C */
    public int f3412C = -1;

    /* JADX INFO: renamed from: D */
    public int f3413D = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: E */
    public C0783d f3414E = new C0783d();

    /* JADX INFO: renamed from: F */
    public int f3415F = 2;

    /* JADX INFO: renamed from: K */
    public final Rect f3420K = new Rect();

    /* JADX INFO: renamed from: L */
    public final C0781b f3421L = new C0781b();

    /* JADX INFO: renamed from: M */
    public boolean f3422M = false;

    /* JADX INFO: renamed from: N */
    public boolean f3423N = true;

    /* JADX INFO: renamed from: P */
    public final Runnable f3425P = new RunnableC0780a();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$a */
    public class RunnableC0780a implements Runnable {
        public RunnableC0780a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.m4498X1();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$b */
    public class C0781b {

        /* JADX INFO: renamed from: a */
        public int f3435a;

        /* JADX INFO: renamed from: b */
        public int f3436b;

        /* JADX INFO: renamed from: c */
        public boolean f3437c;

        /* JADX INFO: renamed from: d */
        public boolean f3438d;

        /* JADX INFO: renamed from: e */
        public boolean f3439e;

        /* JADX INFO: renamed from: f */
        public int[] f3440f;

        public C0781b() {
            m4524c();
        }

        /* JADX INFO: renamed from: a */
        public void m4522a() {
            this.f3436b = this.f3437c ? StaggeredGridLayoutManager.this.f3428u.mo4755i() : StaggeredGridLayoutManager.this.f3428u.mo4759m();
        }

        /* JADX INFO: renamed from: b */
        public void m4523b(int i10) {
            if (this.f3437c) {
                this.f3436b = StaggeredGridLayoutManager.this.f3428u.mo4755i() - i10;
            } else {
                this.f3436b = StaggeredGridLayoutManager.this.f3428u.mo4759m() + i10;
            }
        }

        /* JADX INFO: renamed from: c */
        public void m4524c() {
            this.f3435a = -1;
            this.f3436b = Integer.MIN_VALUE;
            this.f3437c = false;
            this.f3438d = false;
            this.f3439e = false;
            int[] iArr = this.f3440f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        /* JADX INFO: renamed from: d */
        public void m4525d(C0785f[] c0785fArr) {
            int length = c0785fArr.length;
            int[] iArr = this.f3440f;
            if (iArr == null || iArr.length < length) {
                this.f3440f = new int[StaggeredGridLayoutManager.this.f3427t.length];
            }
            for (int i10 = 0; i10 < length; i10++) {
                this.f3440f[i10] = c0785fArr[i10].m4565p(Integer.MIN_VALUE);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$c */
    public static class C0782c extends RecyclerView.C0771r {

        /* JADX INFO: renamed from: e */
        public C0785f f3442e;

        /* JADX INFO: renamed from: f */
        public boolean f3443f;

        public C0782c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* JADX INFO: renamed from: f */
        public final int m4526f() {
            C0785f c0785f = this.f3442e;
            if (c0785f == null) {
                return -1;
            }
            return c0785f.f3464e;
        }

        /* JADX INFO: renamed from: g */
        public boolean m4527g() {
            return this.f3443f;
        }

        public C0782c(int i10, int i11) {
            super(i10, i11);
        }

        public C0782c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public C0782c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$e */
    @SuppressLint({"BanParcelableUsage"})
    public static class C0784e implements Parcelable {
        public static final Parcelable.Creator<C0784e> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public int f3450a;

        /* JADX INFO: renamed from: b */
        public int f3451b;

        /* JADX INFO: renamed from: c */
        public int f3452c;

        /* JADX INFO: renamed from: d */
        public int[] f3453d;

        /* JADX INFO: renamed from: e */
        public int f3454e;

        /* JADX INFO: renamed from: f */
        public int[] f3455f;

        /* JADX INFO: renamed from: g */
        public List<C0783d.a> f3456g;

        /* JADX INFO: renamed from: h */
        public boolean f3457h;

        /* JADX INFO: renamed from: i */
        public boolean f3458i;

        /* JADX INFO: renamed from: j */
        public boolean f3459j;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$e$a */
        public class a implements Parcelable.Creator<C0784e> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0784e createFromParcel(Parcel parcel) {
                return new C0784e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C0784e[] newArray(int i10) {
                return new C0784e[i10];
            }
        }

        public C0784e() {
        }

        /* JADX INFO: renamed from: a */
        public void m4546a() {
            this.f3453d = null;
            this.f3452c = 0;
            this.f3450a = -1;
            this.f3451b = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* JADX INFO: renamed from: f */
        public void m4547f() {
            this.f3453d = null;
            this.f3452c = 0;
            this.f3454e = 0;
            this.f3455f = null;
            this.f3456g = null;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f3450a);
            parcel.writeInt(this.f3451b);
            parcel.writeInt(this.f3452c);
            if (this.f3452c > 0) {
                parcel.writeIntArray(this.f3453d);
            }
            parcel.writeInt(this.f3454e);
            if (this.f3454e > 0) {
                parcel.writeIntArray(this.f3455f);
            }
            parcel.writeInt(this.f3457h ? 1 : 0);
            parcel.writeInt(this.f3458i ? 1 : 0);
            parcel.writeInt(this.f3459j ? 1 : 0);
            parcel.writeList(this.f3456g);
        }

        public C0784e(Parcel parcel) {
            this.f3450a = parcel.readInt();
            this.f3451b = parcel.readInt();
            int i10 = parcel.readInt();
            this.f3452c = i10;
            if (i10 > 0) {
                int[] iArr = new int[i10];
                this.f3453d = iArr;
                parcel.readIntArray(iArr);
            }
            int i11 = parcel.readInt();
            this.f3454e = i11;
            if (i11 > 0) {
                int[] iArr2 = new int[i11];
                this.f3455f = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f3457h = parcel.readInt() == 1;
            this.f3458i = parcel.readInt() == 1;
            this.f3459j = parcel.readInt() == 1;
            this.f3456g = parcel.readArrayList(C0783d.a.class.getClassLoader());
        }

        public C0784e(C0784e c0784e) {
            this.f3452c = c0784e.f3452c;
            this.f3450a = c0784e.f3450a;
            this.f3451b = c0784e.f3451b;
            this.f3453d = c0784e.f3453d;
            this.f3454e = c0784e.f3454e;
            this.f3455f = c0784e.f3455f;
            this.f3457h = c0784e.f3457h;
            this.f3458i = c0784e.f3458i;
            this.f3459j = c0784e.f3459j;
            this.f3456g = c0784e.f3456g;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$f */
    public class C0785f {

        /* JADX INFO: renamed from: a */
        public ArrayList<View> f3460a = new ArrayList<>();

        /* JADX INFO: renamed from: b */
        public int f3461b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c */
        public int f3462c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d */
        public int f3463d = 0;

        /* JADX INFO: renamed from: e */
        public final int f3464e;

        public C0785f(int i10) {
            this.f3464e = i10;
        }

        /* JADX INFO: renamed from: a */
        public void m4550a(View view) {
            C0782c c0782cM4563n = m4563n(view);
            c0782cM4563n.f3442e = this;
            this.f3460a.add(view);
            this.f3462c = Integer.MIN_VALUE;
            if (this.f3460a.size() == 1) {
                this.f3461b = Integer.MIN_VALUE;
            }
            if (c0782cM4563n.m4394d() || c0782cM4563n.m4393c()) {
                this.f3463d += StaggeredGridLayoutManager.this.f3428u.mo4751e(view);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m4551b(boolean z10, int i10) {
            int iM4561l = z10 ? m4561l(Integer.MIN_VALUE) : m4565p(Integer.MIN_VALUE);
            m4554e();
            if (iM4561l == Integer.MIN_VALUE) {
                return;
            }
            if (!z10 || iM4561l >= StaggeredGridLayoutManager.this.f3428u.mo4755i()) {
                if (z10 || iM4561l <= StaggeredGridLayoutManager.this.f3428u.mo4759m()) {
                    if (i10 != Integer.MIN_VALUE) {
                        iM4561l += i10;
                    }
                    this.f3462c = iM4561l;
                    this.f3461b = iM4561l;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public void m4552c() {
            C0783d.a aVarM4533f;
            ArrayList<View> arrayList = this.f3460a;
            View view = arrayList.get(arrayList.size() - 1);
            C0782c c0782cM4563n = m4563n(view);
            this.f3462c = StaggeredGridLayoutManager.this.f3428u.mo4750d(view);
            if (c0782cM4563n.f3443f && (aVarM4533f = StaggeredGridLayoutManager.this.f3414E.m4533f(c0782cM4563n.m4392b())) != null && aVarM4533f.f3447b == 1) {
                this.f3462c += aVarM4533f.m4543a(this.f3464e);
            }
        }

        /* JADX INFO: renamed from: d */
        public void m4553d() {
            C0783d.a aVarM4533f;
            View view = this.f3460a.get(0);
            C0782c c0782cM4563n = m4563n(view);
            this.f3461b = StaggeredGridLayoutManager.this.f3428u.mo4753g(view);
            if (c0782cM4563n.f3443f && (aVarM4533f = StaggeredGridLayoutManager.this.f3414E.m4533f(c0782cM4563n.m4392b())) != null && aVarM4533f.f3447b == -1) {
                this.f3461b -= aVarM4533f.m4543a(this.f3464e);
            }
        }

        /* JADX INFO: renamed from: e */
        public void m4554e() {
            this.f3460a.clear();
            m4566q();
            this.f3463d = 0;
        }

        /* JADX INFO: renamed from: f */
        public int m4555f() {
            return StaggeredGridLayoutManager.this.f3433z ? m4558i(this.f3460a.size() - 1, -1, true) : m4558i(0, this.f3460a.size(), true);
        }

        /* JADX INFO: renamed from: g */
        public int m4556g() {
            return StaggeredGridLayoutManager.this.f3433z ? m4558i(0, this.f3460a.size(), true) : m4558i(this.f3460a.size() - 1, -1, true);
        }

        /* JADX INFO: renamed from: h */
        public int m4557h(int i10, int i11, boolean z10, boolean z11, boolean z12) {
            int iMo4759m = StaggeredGridLayoutManager.this.f3428u.mo4759m();
            int iMo4755i = StaggeredGridLayoutManager.this.f3428u.mo4755i();
            int i12 = i11 > i10 ? 1 : -1;
            while (i10 != i11) {
                View view = this.f3460a.get(i10);
                int iMo4753g = StaggeredGridLayoutManager.this.f3428u.mo4753g(view);
                int iMo4750d = StaggeredGridLayoutManager.this.f3428u.mo4750d(view);
                boolean z13 = false;
                boolean z14 = !z12 ? iMo4753g >= iMo4755i : iMo4753g > iMo4755i;
                if (!z12 ? iMo4750d > iMo4759m : iMo4750d >= iMo4759m) {
                    z13 = true;
                }
                if (z14 && z13) {
                    if (z10 && z11) {
                        if (iMo4753g >= iMo4759m && iMo4750d <= iMo4755i) {
                            return StaggeredGridLayoutManager.this.m4356l0(view);
                        }
                    } else {
                        if (z11) {
                            return StaggeredGridLayoutManager.this.m4356l0(view);
                        }
                        if (iMo4753g < iMo4759m || iMo4750d > iMo4755i) {
                            return StaggeredGridLayoutManager.this.m4356l0(view);
                        }
                    }
                }
                i10 += i12;
            }
            return -1;
        }

        /* JADX INFO: renamed from: i */
        public int m4558i(int i10, int i11, boolean z10) {
            return m4557h(i10, i11, false, false, z10);
        }

        /* JADX INFO: renamed from: j */
        public int m4559j() {
            return this.f3463d;
        }

        /* JADX INFO: renamed from: k */
        public int m4560k() {
            int i10 = this.f3462c;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            m4552c();
            return this.f3462c;
        }

        /* JADX INFO: renamed from: l */
        public int m4561l(int i10) {
            int i11 = this.f3462c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f3460a.size() == 0) {
                return i10;
            }
            m4552c();
            return this.f3462c;
        }

        /* JADX INFO: renamed from: m */
        public View m4562m(int i10, int i11) {
            View view = null;
            if (i11 != -1) {
                int size = this.f3460a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f3460a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f3433z && staggeredGridLayoutManager.m4356l0(view2) >= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f3433z && staggeredGridLayoutManager2.m4356l0(view2) <= i10) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            int size2 = this.f3460a.size();
            int i12 = 0;
            while (i12 < size2) {
                View view3 = this.f3460a.get(i12);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                if (staggeredGridLayoutManager3.f3433z && staggeredGridLayoutManager3.m4356l0(view3) <= i10) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                if ((!staggeredGridLayoutManager4.f3433z && staggeredGridLayoutManager4.m4356l0(view3) >= i10) || !view3.hasFocusable()) {
                    break;
                }
                i12++;
                view = view3;
            }
            return view;
        }

        /* JADX INFO: renamed from: n */
        public C0782c m4563n(View view) {
            return (C0782c) view.getLayoutParams();
        }

        /* JADX INFO: renamed from: o */
        public int m4564o() {
            int i10 = this.f3461b;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            m4553d();
            return this.f3461b;
        }

        /* JADX INFO: renamed from: p */
        public int m4565p(int i10) {
            int i11 = this.f3461b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f3460a.size() == 0) {
                return i10;
            }
            m4553d();
            return this.f3461b;
        }

        /* JADX INFO: renamed from: q */
        public void m4566q() {
            this.f3461b = Integer.MIN_VALUE;
            this.f3462c = Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: r */
        public void m4567r(int i10) {
            int i11 = this.f3461b;
            if (i11 != Integer.MIN_VALUE) {
                this.f3461b = i11 + i10;
            }
            int i12 = this.f3462c;
            if (i12 != Integer.MIN_VALUE) {
                this.f3462c = i12 + i10;
            }
        }

        /* JADX INFO: renamed from: s */
        public void m4568s() {
            int size = this.f3460a.size();
            View viewRemove = this.f3460a.remove(size - 1);
            C0782c c0782cM4563n = m4563n(viewRemove);
            c0782cM4563n.f3442e = null;
            if (c0782cM4563n.m4394d() || c0782cM4563n.m4393c()) {
                this.f3463d -= StaggeredGridLayoutManager.this.f3428u.mo4751e(viewRemove);
            }
            if (size == 1) {
                this.f3461b = Integer.MIN_VALUE;
            }
            this.f3462c = Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: t */
        public void m4569t() {
            View viewRemove = this.f3460a.remove(0);
            C0782c c0782cM4563n = m4563n(viewRemove);
            c0782cM4563n.f3442e = null;
            if (this.f3460a.size() == 0) {
                this.f3462c = Integer.MIN_VALUE;
            }
            if (c0782cM4563n.m4394d() || c0782cM4563n.m4393c()) {
                this.f3463d -= StaggeredGridLayoutManager.this.f3428u.mo4751e(viewRemove);
            }
            this.f3461b = Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: u */
        public void m4570u(View view) {
            C0782c c0782cM4563n = m4563n(view);
            c0782cM4563n.f3442e = this;
            this.f3460a.add(0, view);
            this.f3461b = Integer.MIN_VALUE;
            if (this.f3460a.size() == 1) {
                this.f3462c = Integer.MIN_VALUE;
            }
            if (c0782cM4563n.m4394d() || c0782cM4563n.m4393c()) {
                this.f3463d += StaggeredGridLayoutManager.this.f3428u.mo4751e(view);
            }
        }

        /* JADX INFO: renamed from: v */
        public void m4571v(int i10) {
            this.f3461b = i10;
            this.f3462c = i10;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        RecyclerView.AbstractC0770q.d dVarM4287m0 = RecyclerView.AbstractC0770q.m4287m0(context, attributeSet, i10, i11);
        m4481M2(dVarM4287m0.f3386a);
        m4483O2(dVarM4287m0.f3387b);
        m4482N2(dVarM4287m0.f3388c);
        this.f3432y = new C0796k();
        m4502f2();
    }

    /* JADX INFO: renamed from: J2 */
    private void m4464J2() {
        if (this.f3430w == 1 || !m4521y2()) {
            this.f3410A = this.f3433z;
        } else {
            this.f3410A = !this.f3433z;
        }
    }

    /* JADX INFO: renamed from: Z1 */
    private int m4465Z1(RecyclerView.C0752c0 c0752c0) {
        if (m4317O() == 0) {
            return 0;
        }
        return C0802q.m4781a(c0752c0, this.f3428u, m4506j2(!this.f3423N), m4505i2(!this.f3423N), this, this.f3423N);
    }

    /* JADX INFO: renamed from: a2 */
    private int m4466a2(RecyclerView.C0752c0 c0752c0) {
        if (m4317O() == 0) {
            return 0;
        }
        return C0802q.m4782b(c0752c0, this.f3428u, m4506j2(!this.f3423N), m4505i2(!this.f3423N), this, this.f3423N, this.f3410A);
    }

    /* JADX INFO: renamed from: b2 */
    private int m4467b2(RecyclerView.C0752c0 c0752c0) {
        if (m4317O() == 0) {
            return 0;
        }
        return C0802q.m4783c(c0752c0, this.f3428u, m4506j2(!this.f3423N), m4505i2(!this.f3423N), this, this.f3423N);
    }

    /* JADX INFO: renamed from: c2 */
    private int m4468c2(int i10) {
        if (i10 == 1) {
            return (this.f3430w != 1 && m4521y2()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.f3430w != 1 && m4521y2()) ? -1 : 1;
        }
        if (i10 == 17) {
            return this.f3430w == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return this.f3430w == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 != 66) {
            return (i10 == 130 && this.f3430w == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f3430w == 0 ? 1 : Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: z2 */
    private void m4469z2(View view, int i10, int i11, boolean z10) {
        m4362o(view, this.f3420K);
        C0782c c0782c = (C0782c) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) c0782c).leftMargin;
        Rect rect = this.f3420K;
        int iM4497W2 = m4497W2(i10, i12 + rect.left, ((ViewGroup.MarginLayoutParams) c0782c).rightMargin + rect.right);
        int i13 = ((ViewGroup.MarginLayoutParams) c0782c).topMargin;
        Rect rect2 = this.f3420K;
        int iM4497W3 = m4497W2(i11, i13 + rect2.top, ((ViewGroup.MarginLayoutParams) c0782c).bottomMargin + rect2.bottom);
        if (z10 ? m4315M1(view, iM4497W2, iM4497W3, c0782c) : m4310K1(view, iM4497W2, iM4497W3, c0782c)) {
            view.measure(iM4497W2, iM4497W3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: A */
    public int mo3815A(RecyclerView.C0752c0 c0752c0) {
        return m4467b2(c0752c0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: A0 */
    public boolean mo3889A0() {
        return this.f3433z;
    }

    /* JADX INFO: renamed from: A2 */
    public final void m4470A2(View view, C0782c c0782c, boolean z10) {
        if (c0782c.f3443f) {
            if (this.f3430w == 1) {
                m4469z2(view, this.f3419J, RecyclerView.AbstractC0770q.m4286P(m4335b0(), m4336c0(), m4354k0() + m4347h0(), ((ViewGroup.MarginLayoutParams) c0782c).height, true), z10);
                return;
            } else {
                m4469z2(view, RecyclerView.AbstractC0770q.m4286P(m4370s0(), m4372t0(), m4349i0() + m4351j0(), ((ViewGroup.MarginLayoutParams) c0782c).width, true), this.f3419J, z10);
                return;
            }
        }
        if (this.f3430w == 1) {
            m4469z2(view, RecyclerView.AbstractC0770q.m4286P(this.f3431x, m4372t0(), 0, ((ViewGroup.MarginLayoutParams) c0782c).width, false), RecyclerView.AbstractC0770q.m4286P(m4335b0(), m4336c0(), m4354k0() + m4347h0(), ((ViewGroup.MarginLayoutParams) c0782c).height, true), z10);
        } else {
            m4469z2(view, RecyclerView.AbstractC0770q.m4286P(m4370s0(), m4372t0(), m4349i0() + m4351j0(), ((ViewGroup.MarginLayoutParams) c0782c).width, true), RecyclerView.AbstractC0770q.m4286P(this.f3431x, m4336c0(), 0, ((ViewGroup.MarginLayoutParams) c0782c).height, false), z10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: B1 */
    public int mo3816B1(int i10, RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0) {
        return m4479K2(i10, c0777x, c0752c0);
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0155  */
    /* JADX INFO: renamed from: B2 */
    public final void m4471B2(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0, boolean z10) {
        boolean z11;
        C0784e c0784e;
        C0781b c0781b = this.f3421L;
        if (!(this.f3418I == null && this.f3412C == -1) && c0752c0.m4135b() == 0) {
            m4365p1(c0777x);
            c0781b.m4524c();
            return;
        }
        boolean z12 = (c0781b.f3439e && this.f3412C == -1 && this.f3418I == null) ? false : true;
        if (z12) {
            c0781b.m4524c();
            if (this.f3418I != null) {
                m4488S1(c0781b);
            } else {
                m4464J2();
                c0781b.f3437c = this.f3410A;
            }
            m4489S2(c0752c0, c0781b);
            c0781b.f3439e = true;
        }
        if (this.f3418I == null && this.f3412C == -1 && (c0781b.f3437c != this.f3416G || m4521y2() != this.f3417H)) {
            this.f3414E.m4529b();
            c0781b.f3438d = true;
        }
        if (m4317O() > 0 && ((c0784e = this.f3418I) == null || c0784e.f3452c < 1)) {
            if (c0781b.f3438d) {
                for (int i10 = 0; i10 < this.f3426s; i10++) {
                    this.f3427t[i10].m4554e();
                    int i11 = c0781b.f3436b;
                    if (i11 != Integer.MIN_VALUE) {
                        this.f3427t[i10].m4571v(i11);
                    }
                }
            } else if (z12 || this.f3421L.f3440f == null) {
                for (int i12 = 0; i12 < this.f3426s; i12++) {
                    this.f3427t[i12].m4551b(this.f3410A, c0781b.f3436b);
                }
                this.f3421L.m4525d(this.f3427t);
            } else {
                for (int i13 = 0; i13 < this.f3426s; i13++) {
                    C0785f c0785f = this.f3427t[i13];
                    c0785f.m4554e();
                    c0785f.m4571v(this.f3421L.f3440f[i13]);
                }
            }
        }
        m4290B(c0777x);
        this.f3432y.f3642a = false;
        this.f3422M = false;
        m4493U2(this.f3429v.mo4760n());
        m4491T2(c0781b.f3435a, c0752c0);
        if (c0781b.f3437c) {
            m4480L2(-1);
            m4503g2(c0777x, this.f3432y, c0752c0);
            m4480L2(1);
            C0796k c0796k = this.f3432y;
            c0796k.f3644c = c0781b.f3435a + c0796k.f3645d;
            m4503g2(c0777x, c0796k, c0752c0);
        } else {
            m4480L2(1);
            m4503g2(c0777x, this.f3432y, c0752c0);
            m4480L2(-1);
            C0796k c0796k2 = this.f3432y;
            c0796k2.f3644c = c0781b.f3435a + c0796k2.f3645d;
            m4503g2(c0777x, c0796k2, c0752c0);
        }
        m4478I2();
        if (m4317O() > 0) {
            if (this.f3410A) {
                m4509m2(c0777x, c0752c0, true);
                m4510n2(c0777x, c0752c0, false);
            } else {
                m4510n2(c0777x, c0752c0, true);
                m4509m2(c0777x, c0752c0, false);
            }
        }
        if (z10 && !c0752c0.m4138e() && this.f3415F != 0 && m4317O() > 0 && (this.f3422M || m4519w2() != null)) {
            m4373t1(this.f3425P);
            z11 = m4498X1();
        }
        if (c0752c0.m4138e()) {
            this.f3421L.m4524c();
        }
        this.f3416G = c0781b.f3437c;
        this.f3417H = m4521y2();
        if (z11) {
            this.f3421L.m4524c();
            m4471B2(c0777x, c0752c0, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: C1 */
    public void mo3892C1(int i10) {
        C0784e c0784e = this.f3418I;
        if (c0784e != null && c0784e.f3450a != i10) {
            c0784e.m4546a();
        }
        this.f3412C = i10;
        this.f3413D = Integer.MIN_VALUE;
        m4382y1();
    }

    /* JADX INFO: renamed from: C2 */
    public final boolean m4472C2(int i10) {
        if (this.f3430w == 0) {
            return (i10 == -1) != this.f3410A;
        }
        return ((i10 == -1) == this.f3410A) == m4521y2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: D1 */
    public int mo3817D1(int i10, RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0) {
        return m4479K2(i10, c0777x, c0752c0);
    }

    /* JADX INFO: renamed from: D2 */
    public void m4473D2(int i10, RecyclerView.C0752c0 c0752c0) {
        int iM4511o2;
        int i11;
        if (i10 > 0) {
            iM4511o2 = m4512p2();
            i11 = 1;
        } else {
            iM4511o2 = m4511o2();
            i11 = -1;
        }
        this.f3432y.f3642a = true;
        m4491T2(iM4511o2, c0752c0);
        m4480L2(i11);
        C0796k c0796k = this.f3432y;
        c0796k.f3644c = iM4511o2 + c0796k.f3645d;
        c0796k.f3643b = Math.abs(i10);
    }

    /* JADX INFO: renamed from: E2 */
    public final void m4474E2(View view) {
        for (int i10 = this.f3426s - 1; i10 >= 0; i10--) {
            this.f3427t[i10].m4570u(view);
        }
    }

    /* JADX INFO: renamed from: F2 */
    public final void m4475F2(RecyclerView.C0777x c0777x, C0796k c0796k) {
        int iMin;
        if (!c0796k.f3642a || c0796k.f3650i) {
            return;
        }
        if (c0796k.f3643b == 0) {
            if (c0796k.f3646e == -1) {
                m4476G2(c0777x, c0796k.f3648g);
                return;
            } else {
                m4477H2(c0777x, c0796k.f3647f);
                return;
            }
        }
        if (c0796k.f3646e == -1) {
            int i10 = c0796k.f3647f;
            int iM4514r2 = i10 - m4514r2(i10);
            m4476G2(c0777x, iM4514r2 < 0 ? c0796k.f3648g : c0796k.f3648g - Math.min(iM4514r2, c0796k.f3643b));
        } else {
            int iM4515s2 = m4515s2(c0796k.f3648g) - c0796k.f3648g;
            if (iM4515s2 < 0) {
                iMin = c0796k.f3647f;
            } else {
                iMin = Math.min(iM4515s2, c0796k.f3643b) + c0796k.f3647f;
            }
            m4477H2(c0777x, iMin);
        }
    }

    /* JADX INFO: renamed from: G2 */
    public final void m4476G2(RecyclerView.C0777x c0777x, int i10) {
        for (int iM4317O = m4317O() - 1; iM4317O >= 0; iM4317O--) {
            View viewM4316N = m4316N(iM4317O);
            if (this.f3428u.mo4753g(viewM4316N) < i10 || this.f3428u.mo4763q(viewM4316N) < i10) {
                return;
            }
            C0782c c0782c = (C0782c) viewM4316N.getLayoutParams();
            if (c0782c.f3443f) {
                for (int i11 = 0; i11 < this.f3426s; i11++) {
                    if (this.f3427t[i11].f3460a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f3426s; i12++) {
                    this.f3427t[i12].m4568s();
                }
            } else if (c0782c.f3442e.f3460a.size() == 1) {
                return;
            } else {
                c0782c.f3442e.m4568s();
            }
            m4369r1(viewM4316N, c0777x);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: H0 */
    public void mo4304H0(int i10) {
        super.mo4304H0(i10);
        for (int i11 = 0; i11 < this.f3426s; i11++) {
            this.f3427t[i11].m4567r(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: H1 */
    public void mo3819H1(Rect rect, int i10, int i11) {
        int iM4288s;
        int iM4288s2;
        int iM4349i0 = m4349i0() + m4351j0();
        int iM4354k0 = m4354k0() + m4347h0();
        if (this.f3430w == 1) {
            iM4288s2 = RecyclerView.AbstractC0770q.m4288s(i11, rect.height() + iM4354k0, m4341f0());
            iM4288s = RecyclerView.AbstractC0770q.m4288s(i10, (this.f3431x * this.f3426s) + iM4349i0, m4344g0());
        } else {
            iM4288s = RecyclerView.AbstractC0770q.m4288s(i10, rect.width() + iM4349i0, m4344g0());
            iM4288s2 = RecyclerView.AbstractC0770q.m4288s(i11, (this.f3431x * this.f3426s) + iM4354k0, m4341f0());
        }
        m4303G1(iM4288s, iM4288s2);
    }

    /* JADX INFO: renamed from: H2 */
    public final void m4477H2(RecyclerView.C0777x c0777x, int i10) {
        while (m4317O() > 0) {
            View viewM4316N = m4316N(0);
            if (this.f3428u.mo4750d(viewM4316N) > i10 || this.f3428u.mo4762p(viewM4316N) > i10) {
                return;
            }
            C0782c c0782c = (C0782c) viewM4316N.getLayoutParams();
            if (c0782c.f3443f) {
                for (int i11 = 0; i11 < this.f3426s; i11++) {
                    if (this.f3427t[i11].f3460a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f3426s; i12++) {
                    this.f3427t[i12].m4569t();
                }
            } else if (c0782c.f3442e.f3460a.size() == 1) {
                return;
            } else {
                c0782c.f3442e.m4569t();
            }
            m4369r1(viewM4316N, c0777x);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: I */
    public RecyclerView.C0771r mo3820I() {
        return this.f3430w == 0 ? new C0782c(-2, -1) : new C0782c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: I0 */
    public void mo4305I0(int i10) {
        super.mo4305I0(i10);
        for (int i11 = 0; i11 < this.f3426s; i11++) {
            this.f3427t[i11].m4567r(i10);
        }
    }

    /* JADX INFO: renamed from: I2 */
    public final void m4478I2() {
        if (this.f3429v.mo4757k() == 1073741824) {
            return;
        }
        int iM4317O = m4317O();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < iM4317O; i10++) {
            View viewM4316N = m4316N(i10);
            float fMo4751e = this.f3429v.mo4751e(viewM4316N);
            if (fMo4751e >= fMax) {
                if (((C0782c) viewM4316N.getLayoutParams()).m4527g()) {
                    fMo4751e = (fMo4751e * 1.0f) / this.f3426s;
                }
                fMax = Math.max(fMax, fMo4751e);
            }
        }
        int i11 = this.f3431x;
        int iRound = Math.round(fMax * this.f3426s);
        if (this.f3429v.mo4757k() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.f3429v.mo4760n());
        }
        m4493U2(iRound);
        if (this.f3431x == i11) {
            return;
        }
        for (int i12 = 0; i12 < iM4317O; i12++) {
            View viewM4316N2 = m4316N(i12);
            C0782c c0782c = (C0782c) viewM4316N2.getLayoutParams();
            if (!c0782c.f3443f) {
                if (m4521y2() && this.f3430w == 1) {
                    int i13 = this.f3426s;
                    int i14 = c0782c.f3442e.f3464e;
                    viewM4316N2.offsetLeftAndRight(((-((i13 - 1) - i14)) * this.f3431x) - ((-((i13 - 1) - i14)) * i11));
                } else {
                    int i15 = c0782c.f3442e.f3464e;
                    int i16 = this.f3431x * i15;
                    int i17 = i15 * i11;
                    if (this.f3430w == 1) {
                        viewM4316N2.offsetLeftAndRight(i16 - i17);
                    } else {
                        viewM4316N2.offsetTopAndBottom(i16 - i17);
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: J */
    public RecyclerView.C0771r mo3821J(Context context, AttributeSet attributeSet) {
        return new C0782c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: J0 */
    public void mo4307J0(RecyclerView.AbstractC0761h abstractC0761h, RecyclerView.AbstractC0761h abstractC0761h2) {
        this.f3414E.m4529b();
        for (int i10 = 0; i10 < this.f3426s; i10++) {
            this.f3427t[i10].m4554e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: K */
    public RecyclerView.C0771r mo3822K(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0782c((ViewGroup.MarginLayoutParams) layoutParams) : new C0782c(layoutParams);
    }

    /* JADX INFO: renamed from: K2 */
    public int m4479K2(int i10, RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0) {
        if (m4317O() == 0 || i10 == 0) {
            return 0;
        }
        m4473D2(i10, c0752c0);
        int iM4503g2 = m4503g2(c0777x, this.f3432y, c0752c0);
        if (this.f3432y.f3643b >= iM4503g2) {
            i10 = i10 < 0 ? -iM4503g2 : iM4503g2;
        }
        this.f3428u.mo4764r(-i10);
        this.f3416G = this.f3410A;
        C0796k c0796k = this.f3432y;
        c0796k.f3643b = 0;
        m4475F2(c0777x, c0796k);
        return i10;
    }

    /* JADX INFO: renamed from: L2 */
    public final void m4480L2(int i10) {
        C0796k c0796k = this.f3432y;
        c0796k.f3646e = i10;
        c0796k.f3645d = this.f3410A != (i10 == -1) ? -1 : 1;
    }

    /* JADX INFO: renamed from: M2 */
    public void m4481M2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        mo3931l(null);
        if (i10 == this.f3430w) {
            return;
        }
        this.f3430w = i10;
        AbstractC0799n abstractC0799n = this.f3428u;
        this.f3428u = this.f3429v;
        this.f3429v = abstractC0799n;
        m4382y1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: N0 */
    public void mo3905N0(RecyclerView recyclerView, RecyclerView.C0777x c0777x) {
        super.mo3905N0(recyclerView, c0777x);
        m4373t1(this.f3425P);
        for (int i10 = 0; i10 < this.f3426s; i10++) {
            this.f3427t[i10].m4554e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: N1 */
    public void mo3906N1(RecyclerView recyclerView, RecyclerView.C0752c0 c0752c0, int i10) {
        C0797l c0797l = new C0797l(recyclerView.getContext());
        c0797l.m4126p(i10);
        m4318O1(c0797l);
    }

    /* JADX INFO: renamed from: N2 */
    public void m4482N2(boolean z10) {
        mo3931l(null);
        C0784e c0784e = this.f3418I;
        if (c0784e != null && c0784e.f3457h != z10) {
            c0784e.f3457h = z10;
        }
        this.f3433z = z10;
        m4382y1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: O0 */
    public View mo3823O0(View view, int i10, RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0) {
        View viewM4301G;
        View viewM4562m;
        if (m4317O() == 0 || (viewM4301G = m4301G(view)) == null) {
            return null;
        }
        m4464J2();
        int iM4468c2 = m4468c2(i10);
        if (iM4468c2 == Integer.MIN_VALUE) {
            return null;
        }
        C0782c c0782c = (C0782c) viewM4301G.getLayoutParams();
        boolean z10 = c0782c.f3443f;
        C0785f c0785f = c0782c.f3442e;
        int iM4512p2 = iM4468c2 == 1 ? m4512p2() : m4511o2();
        m4491T2(iM4512p2, c0752c0);
        m4480L2(iM4468c2);
        C0796k c0796k = this.f3432y;
        c0796k.f3644c = c0796k.f3645d + iM4512p2;
        c0796k.f3643b = (int) (this.f3428u.mo4760n() * 0.33333334f);
        C0796k c0796k2 = this.f3432y;
        c0796k2.f3649h = true;
        c0796k2.f3642a = false;
        m4503g2(c0777x, c0796k2, c0752c0);
        this.f3416G = this.f3410A;
        if (!z10 && (viewM4562m = c0785f.m4562m(iM4512p2, iM4468c2)) != null && viewM4562m != viewM4301G) {
            return viewM4562m;
        }
        if (m4472C2(iM4468c2)) {
            for (int i11 = this.f3426s - 1; i11 >= 0; i11--) {
                View viewM4562m2 = this.f3427t[i11].m4562m(iM4512p2, iM4468c2);
                if (viewM4562m2 != null && viewM4562m2 != viewM4301G) {
                    return viewM4562m2;
                }
            }
        } else {
            for (int i12 = 0; i12 < this.f3426s; i12++) {
                View viewM4562m3 = this.f3427t[i12].m4562m(iM4512p2, iM4468c2);
                if (viewM4562m3 != null && viewM4562m3 != viewM4301G) {
                    return viewM4562m3;
                }
            }
        }
        boolean z11 = (this.f3433z ^ true) == (iM4468c2 == -1);
        if (!z10) {
            View viewMo3897H = mo3897H(z11 ? c0785f.m4555f() : c0785f.m4556g());
            if (viewMo3897H != null && viewMo3897H != viewM4301G) {
                return viewMo3897H;
            }
        }
        if (m4472C2(iM4468c2)) {
            for (int i13 = this.f3426s - 1; i13 >= 0; i13--) {
                if (i13 != c0785f.f3464e) {
                    View viewMo3897H2 = mo3897H(z11 ? this.f3427t[i13].m4555f() : this.f3427t[i13].m4556g());
                    if (viewMo3897H2 != null && viewMo3897H2 != viewM4301G) {
                        return viewMo3897H2;
                    }
                }
            }
        } else {
            for (int i14 = 0; i14 < this.f3426s; i14++) {
                View viewMo3897H3 = mo3897H(z11 ? this.f3427t[i14].m4555f() : this.f3427t[i14].m4556g());
                if (viewMo3897H3 != null && viewMo3897H3 != viewM4301G) {
                    return viewMo3897H3;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: O2 */
    public void m4483O2(int i10) {
        mo3931l(null);
        if (i10 != this.f3426s) {
            m4520x2();
            this.f3426s = i10;
            this.f3411B = new BitSet(this.f3426s);
            this.f3427t = new C0785f[this.f3426s];
            for (int i11 = 0; i11 < this.f3426s; i11++) {
                this.f3427t[i11] = new C0785f(i11);
            }
            m4382y1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: P0 */
    public void mo3909P0(AccessibilityEvent accessibilityEvent) {
        super.mo3909P0(accessibilityEvent);
        if (m4317O() > 0) {
            View viewM4506j2 = m4506j2(false);
            View viewM4505i2 = m4505i2(false);
            if (viewM4506j2 == null || viewM4505i2 == null) {
                return;
            }
            int iM4356l0 = m4356l0(viewM4506j2);
            int iM4356l1 = m4356l0(viewM4505i2);
            if (iM4356l0 < iM4356l1) {
                accessibilityEvent.setFromIndex(iM4356l0);
                accessibilityEvent.setToIndex(iM4356l1);
            } else {
                accessibilityEvent.setFromIndex(iM4356l1);
                accessibilityEvent.setToIndex(iM4356l0);
            }
        }
    }

    /* JADX INFO: renamed from: P2 */
    public final void m4484P2(int i10, int i11) {
        for (int i12 = 0; i12 < this.f3426s; i12++) {
            if (!this.f3427t[i12].f3460a.isEmpty()) {
                m4495V2(this.f3427t[i12], i10, i11);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: Q1 */
    public boolean mo3825Q1() {
        return this.f3418I == null;
    }

    /* JADX INFO: renamed from: Q2 */
    public final boolean m4485Q2(RecyclerView.C0752c0 c0752c0, C0781b c0781b) {
        c0781b.f3435a = this.f3416G ? m4508l2(c0752c0.m4135b()) : m4504h2(c0752c0.m4135b());
        c0781b.f3436b = Integer.MIN_VALUE;
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: R0 */
    public void mo3827R0(@NonNull RecyclerView.C0777x c0777x, @NonNull RecyclerView.C0752c0 c0752c0, @NonNull C13038p c13038p) {
        super.mo3827R0(c0777x, c0752c0, c13038p);
        c13038p.m49774l0("androidx.recyclerview.widget.StaggeredGridLayoutManager");
    }

    /* JADX INFO: renamed from: R1 */
    public final void m4486R1(View view) {
        for (int i10 = this.f3426s - 1; i10 >= 0; i10--) {
            this.f3427t[i10].m4550a(view);
        }
    }

    /* JADX INFO: renamed from: R2 */
    public boolean m4487R2(RecyclerView.C0752c0 c0752c0, C0781b c0781b) {
        int i10;
        if (!c0752c0.m4138e() && (i10 = this.f3412C) != -1) {
            if (i10 >= 0 && i10 < c0752c0.m4135b()) {
                C0784e c0784e = this.f3418I;
                if (c0784e == null || c0784e.f3450a == -1 || c0784e.f3452c < 1) {
                    View viewMo3897H = mo3897H(this.f3412C);
                    if (viewMo3897H != null) {
                        c0781b.f3435a = this.f3410A ? m4512p2() : m4511o2();
                        if (this.f3413D != Integer.MIN_VALUE) {
                            if (c0781b.f3437c) {
                                c0781b.f3436b = (this.f3428u.mo4755i() - this.f3413D) - this.f3428u.mo4750d(viewMo3897H);
                            } else {
                                c0781b.f3436b = (this.f3428u.mo4759m() + this.f3413D) - this.f3428u.mo4753g(viewMo3897H);
                            }
                            return true;
                        }
                        if (this.f3428u.mo4751e(viewMo3897H) > this.f3428u.mo4760n()) {
                            c0781b.f3436b = c0781b.f3437c ? this.f3428u.mo4755i() : this.f3428u.mo4759m();
                            return true;
                        }
                        int iMo4753g = this.f3428u.mo4753g(viewMo3897H) - this.f3428u.mo4759m();
                        if (iMo4753g < 0) {
                            c0781b.f3436b = -iMo4753g;
                            return true;
                        }
                        int iMo4755i = this.f3428u.mo4755i() - this.f3428u.mo4750d(viewMo3897H);
                        if (iMo4755i < 0) {
                            c0781b.f3436b = iMo4755i;
                            return true;
                        }
                        c0781b.f3436b = Integer.MIN_VALUE;
                    } else {
                        int i11 = this.f3412C;
                        c0781b.f3435a = i11;
                        int i12 = this.f3413D;
                        if (i12 == Integer.MIN_VALUE) {
                            c0781b.f3437c = m4496W1(i11) == 1;
                            c0781b.m4522a();
                        } else {
                            c0781b.m4523b(i12);
                        }
                        c0781b.f3438d = true;
                    }
                } else {
                    c0781b.f3436b = Integer.MIN_VALUE;
                    c0781b.f3435a = this.f3412C;
                }
                return true;
            }
            this.f3412C = -1;
            this.f3413D = Integer.MIN_VALUE;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: S */
    public int mo3829S(@NonNull RecyclerView.C0777x c0777x, @NonNull RecyclerView.C0752c0 c0752c0) {
        if (this.f3430w == 1) {
            return Math.min(this.f3426s, c0752c0.m4135b());
        }
        return -1;
    }

    /* JADX INFO: renamed from: S1 */
    public final void m4488S1(C0781b c0781b) {
        C0784e c0784e = this.f3418I;
        int i10 = c0784e.f3452c;
        if (i10 > 0) {
            if (i10 == this.f3426s) {
                for (int i11 = 0; i11 < this.f3426s; i11++) {
                    this.f3427t[i11].m4554e();
                    C0784e c0784e2 = this.f3418I;
                    int iMo4755i = c0784e2.f3453d[i11];
                    if (iMo4755i != Integer.MIN_VALUE) {
                        iMo4755i += c0784e2.f3458i ? this.f3428u.mo4755i() : this.f3428u.mo4759m();
                    }
                    this.f3427t[i11].m4571v(iMo4755i);
                }
            } else {
                c0784e.m4547f();
                C0784e c0784e3 = this.f3418I;
                c0784e3.f3450a = c0784e3.f3451b;
            }
        }
        C0784e c0784e4 = this.f3418I;
        this.f3417H = c0784e4.f3459j;
        m4482N2(c0784e4.f3457h);
        m4464J2();
        C0784e c0784e5 = this.f3418I;
        int i12 = c0784e5.f3450a;
        if (i12 != -1) {
            this.f3412C = i12;
            c0781b.f3437c = c0784e5.f3458i;
        } else {
            c0781b.f3437c = this.f3410A;
        }
        if (c0784e5.f3454e > 1) {
            C0783d c0783d = this.f3414E;
            c0783d.f3444a = c0784e5.f3455f;
            c0783d.f3445b = c0784e5.f3456g;
        }
    }

    /* JADX INFO: renamed from: S2 */
    public void m4489S2(RecyclerView.C0752c0 c0752c0, C0781b c0781b) {
        if (m4487R2(c0752c0, c0781b) || m4485Q2(c0752c0, c0781b)) {
            return;
        }
        c0781b.m4522a();
        c0781b.f3435a = 0;
    }

    /* JADX INFO: renamed from: T1 */
    public boolean m4490T1() {
        int iM4561l = this.f3427t[0].m4561l(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f3426s; i10++) {
            if (this.f3427t[i10].m4561l(Integer.MIN_VALUE) != iM4561l) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: T2 */
    public final void m4491T2(int i10, RecyclerView.C0752c0 c0752c0) {
        int iMo4760n;
        int iMo4760n2;
        int iM4136c;
        C0796k c0796k = this.f3432y;
        boolean z10 = false;
        c0796k.f3643b = 0;
        c0796k.f3644c = i10;
        if (!m4292C0() || (iM4136c = c0752c0.m4136c()) == -1) {
            iMo4760n = 0;
            iMo4760n2 = 0;
        } else {
            if (this.f3410A == (iM4136c < i10)) {
                iMo4760n = this.f3428u.mo4760n();
                iMo4760n2 = 0;
            } else {
                iMo4760n2 = this.f3428u.mo4760n();
                iMo4760n = 0;
            }
        }
        if (m4322R()) {
            this.f3432y.f3647f = this.f3428u.mo4759m() - iMo4760n2;
            this.f3432y.f3648g = this.f3428u.mo4755i() + iMo4760n;
        } else {
            this.f3432y.f3648g = this.f3428u.mo4754h() + iMo4760n;
            this.f3432y.f3647f = -iMo4760n2;
        }
        C0796k c0796k2 = this.f3432y;
        c0796k2.f3649h = false;
        c0796k2.f3642a = true;
        if (this.f3428u.mo4757k() == 0 && this.f3428u.mo4754h() == 0) {
            z10 = true;
        }
        c0796k2.f3650i = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: U0 */
    public void mo3832U0(@NonNull RecyclerView.C0777x c0777x, @NonNull RecyclerView.C0752c0 c0752c0, @NonNull View view, @NonNull C13038p c13038p) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C0782c)) {
            super.m4325T0(view, c13038p);
            return;
        }
        C0782c c0782c = (C0782c) layoutParams;
        if (this.f3430w == 0) {
            c13038p.m49780o0(C13038p.g.m49821b(c0782c.m4526f(), c0782c.f3443f ? this.f3426s : 1, -1, -1, false, false));
        } else {
            c13038p.m49780o0(C13038p.g.m49821b(-1, -1, c0782c.m4526f(), c0782c.f3443f ? this.f3426s : 1, false, false));
        }
    }

    /* JADX INFO: renamed from: U1 */
    public boolean m4492U1() {
        int iM4565p = this.f3427t[0].m4565p(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f3426s; i10++) {
            if (this.f3427t[i10].m4565p(Integer.MIN_VALUE) != iM4565p) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: U2 */
    public void m4493U2(int i10) {
        this.f3431x = i10 / this.f3426s;
        this.f3419J = View.MeasureSpec.makeMeasureSpec(i10, this.f3429v.mo4757k());
    }

    /* JADX INFO: renamed from: V1 */
    public final void m4494V1(View view, C0782c c0782c, C0796k c0796k) {
        if (c0796k.f3646e == 1) {
            if (c0782c.f3443f) {
                m4486R1(view);
                return;
            } else {
                c0782c.f3442e.m4550a(view);
                return;
            }
        }
        if (c0782c.f3443f) {
            m4474E2(view);
        } else {
            c0782c.f3442e.m4570u(view);
        }
    }

    /* JADX INFO: renamed from: V2 */
    public final void m4495V2(C0785f c0785f, int i10, int i11) {
        int iM4559j = c0785f.m4559j();
        if (i10 == -1) {
            if (c0785f.m4564o() + iM4559j <= i11) {
                this.f3411B.set(c0785f.f3464e, false);
            }
        } else if (c0785f.m4560k() - iM4559j >= i11) {
            this.f3411B.set(c0785f.f3464e, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: W0 */
    public void mo3835W0(RecyclerView recyclerView, int i10, int i11) {
        m4518v2(i10, i11, 1);
    }

    /* JADX INFO: renamed from: W1 */
    public final int m4496W1(int i10) {
        if (m4317O() == 0) {
            return this.f3410A ? 1 : -1;
        }
        return (i10 < m4511o2()) != this.f3410A ? -1 : 1;
    }

    /* JADX INFO: renamed from: W2 */
    public final int m4497W2(int i10, int i11, int i12) {
        int mode;
        return (!(i11 == 0 && i12 == 0) && ((mode = View.MeasureSpec.getMode(i10)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode) : i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: X0 */
    public void mo3837X0(RecyclerView recyclerView) {
        this.f3414E.m4529b();
        m4382y1();
    }

    /* JADX INFO: renamed from: X1 */
    public boolean m4498X1() {
        int iM4511o2;
        int iM4512p2;
        if (m4317O() == 0 || this.f3415F == 0 || !m4376v0()) {
            return false;
        }
        if (this.f3410A) {
            iM4511o2 = m4512p2();
            iM4512p2 = m4511o2();
        } else {
            iM4511o2 = m4511o2();
            iM4512p2 = m4512p2();
        }
        if (iM4511o2 == 0 && m4519w2() != null) {
            this.f3414E.m4529b();
            m4384z1();
            m4382y1();
            return true;
        }
        if (!this.f3422M) {
            return false;
        }
        int i10 = this.f3410A ? -1 : 1;
        int i11 = iM4512p2 + 1;
        C0783d.a aVarM4532e = this.f3414E.m4532e(iM4511o2, i11, i10, true);
        if (aVarM4532e == null) {
            this.f3422M = false;
            this.f3414E.m4531d(i11);
            return false;
        }
        C0783d.a aVarM4532e2 = this.f3414E.m4532e(iM4511o2, aVarM4532e.f3446a, i10 * (-1), true);
        if (aVarM4532e2 == null) {
            this.f3414E.m4531d(aVarM4532e.f3446a);
        } else {
            this.f3414E.m4531d(aVarM4532e2.f3446a + 1);
        }
        m4384z1();
        m4382y1();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: Y0 */
    public void mo3839Y0(RecyclerView recyclerView, int i10, int i11, int i12) {
        m4518v2(i10, i11, 8);
    }

    /* JADX INFO: renamed from: Y1 */
    public final boolean m4499Y1(C0785f c0785f) {
        boolean z10;
        if (!this.f3410A) {
            if (c0785f.m4564o() > this.f3428u.mo4759m()) {
                z10 = c0785f.m4563n(c0785f.f3460a.get(0)).f3443f;
                return !z10;
            }
            return false;
        }
        if (c0785f.m4560k() < this.f3428u.mo4755i()) {
            ArrayList<View> arrayList = c0785f.f3460a;
            z10 = c0785f.m4563n(arrayList.get(arrayList.size() - 1)).f3443f;
            return !z10;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: Z0 */
    public void mo3841Z0(RecyclerView recyclerView, int i10, int i11) {
        m4518v2(i10, i11, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: b1 */
    public void mo3844b1(RecyclerView recyclerView, int i10, int i11, Object obj) {
        m4518v2(i10, i11, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0750b0.b
    /* JADX INFO: renamed from: c */
    public PointF mo3920c(int i10) {
        int iM4496W1 = m4496W1(i10);
        PointF pointF = new PointF();
        if (iM4496W1 == 0) {
            return null;
        }
        if (this.f3430w == 0) {
            pointF.x = iM4496W1;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = iM4496W1;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: c1 */
    public void mo3846c1(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0) {
        m4471B2(c0777x, c0752c0, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: d1 */
    public void mo3848d1(RecyclerView.C0752c0 c0752c0) {
        super.mo3848d1(c0752c0);
        this.f3412C = -1;
        this.f3413D = Integer.MIN_VALUE;
        this.f3418I = null;
        this.f3421L.m4524c();
    }

    /* JADX INFO: renamed from: d2 */
    public final C0783d.a m4500d2(int i10) {
        C0783d.a aVar = new C0783d.a();
        aVar.f3448c = new int[this.f3426s];
        for (int i11 = 0; i11 < this.f3426s; i11++) {
            aVar.f3448c[i11] = i10 - this.f3427t[i11].m4561l(i10);
        }
        return aVar;
    }

    /* JADX INFO: renamed from: e2 */
    public final C0783d.a m4501e2(int i10) {
        C0783d.a aVar = new C0783d.a();
        aVar.f3448c = new int[this.f3426s];
        for (int i11 = 0; i11 < this.f3426s; i11++) {
            aVar.f3448c[i11] = this.f3427t[i11].m4565p(i10) - i10;
        }
        return aVar;
    }

    /* JADX INFO: renamed from: f2 */
    public final void m4502f2() {
        this.f3428u = AbstractC0799n.m4748b(this, this.f3430w);
        this.f3429v = AbstractC0799n.m4748b(this, 1 - this.f3430w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.recyclerview.widget.RecyclerView$q, androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX INFO: renamed from: g2 */
    public final int m4503g2(RecyclerView.C0777x c0777x, C0796k c0796k, RecyclerView.C0752c0 c0752c0) {
        int i10;
        int iM4513q2;
        C0785f c0785fM4517u2;
        int iM4516t2;
        int iMo4751e;
        int iMo4759m;
        int iMo4751e2;
        ?? r10;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this;
        ?? r11 = 0;
        staggeredGridLayoutManager.f3411B.set(0, staggeredGridLayoutManager.f3426s, true);
        if (staggeredGridLayoutManager.f3432y.f3650i) {
            i10 = c0796k.f3646e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i10 = c0796k.f3646e == 1 ? c0796k.f3648g + c0796k.f3643b : c0796k.f3647f - c0796k.f3643b;
        }
        int i11 = i10;
        staggeredGridLayoutManager.m4484P2(c0796k.f3646e, i11);
        int iMo4755i = staggeredGridLayoutManager.f3410A ? staggeredGridLayoutManager.f3428u.mo4755i() : staggeredGridLayoutManager.f3428u.mo4759m();
        boolean z10 = false;
        ?? r12 = staggeredGridLayoutManager;
        while (c0796k.m4728a(c0752c0) && (r12.f3432y.f3650i || !r12.f3411B.isEmpty())) {
            View viewM4729b = c0796k.m4729b(c0777x);
            C0782c c0782c = (C0782c) viewM4729b.getLayoutParams();
            int iM4392b = c0782c.m4392b();
            int iM4534g = r12.f3414E.m4534g(iM4392b);
            ?? r13 = iM4534g == -1 ? 1 : r11;
            if (r13 != 0) {
                c0785fM4517u2 = c0782c.f3443f ? r12.f3427t[r11] : r12.m4517u2(c0796k);
                r12.f3414E.m4541n(iM4392b, c0785fM4517u2);
            } else {
                c0785fM4517u2 = r12.f3427t[iM4534g];
            }
            C0785f c0785f = c0785fM4517u2;
            c0782c.f3442e = c0785f;
            if (c0796k.f3646e == 1) {
                r12.m4348i(viewM4729b);
            } else {
                r12.m4350j(viewM4729b, r11);
            }
            r12.m4470A2(viewM4729b, c0782c, r11);
            if (c0796k.f3646e == 1) {
                iMo4751e = c0782c.f3443f ? r12.m4513q2(iMo4755i) : c0785f.m4561l(iMo4755i);
                iM4516t2 = r12.f3428u.mo4751e(viewM4729b) + iMo4751e;
                if (r13 != 0 && c0782c.f3443f) {
                    C0783d.a aVarM4500d2 = r12.m4500d2(iMo4751e);
                    aVarM4500d2.f3447b = -1;
                    aVarM4500d2.f3446a = iM4392b;
                    r12.f3414E.m4528a(aVarM4500d2);
                }
            } else {
                iM4516t2 = c0782c.f3443f ? r12.m4516t2(iMo4755i) : c0785f.m4565p(iMo4755i);
                iMo4751e = iM4516t2 - r12.f3428u.mo4751e(viewM4729b);
                if (r13 != 0 && c0782c.f3443f) {
                    C0783d.a aVarM4501e2 = r12.m4501e2(iM4516t2);
                    aVarM4501e2.f3447b = 1;
                    aVarM4501e2.f3446a = iM4392b;
                    r12.f3414E.m4528a(aVarM4501e2);
                }
            }
            if (c0782c.f3443f && c0796k.f3645d == -1) {
                if (r13 != 0) {
                    r12.f3422M = true;
                } else {
                    if (!(c0796k.f3646e == 1 ? r12.m4490T1() : r12.m4492U1())) {
                        C0783d.a aVarM4533f = r12.f3414E.m4533f(iM4392b);
                        if (aVarM4533f != null) {
                            aVarM4533f.f3449d = true;
                        }
                        r12.f3422M = true;
                    }
                }
            }
            r12.m4494V1(viewM4729b, c0782c, c0796k);
            if (r12.m4521y2() && r12.f3430w == 1) {
                iMo4751e2 = c0782c.f3443f ? r12.f3429v.mo4755i() : r12.f3429v.mo4755i() - (((r12.f3426s - 1) - c0785f.f3464e) * r12.f3431x);
                iMo4759m = iMo4751e2 - r12.f3429v.mo4751e(viewM4729b);
            } else {
                iMo4759m = c0782c.f3443f ? r12.f3429v.mo4759m() : (c0785f.f3464e * r12.f3431x) + r12.f3429v.mo4759m();
                iMo4751e2 = r12.f3429v.mo4751e(viewM4729b) + iMo4759m;
            }
            int i12 = iMo4751e2;
            int i13 = iMo4759m;
            if (r12.f3430w == 1) {
                r12.m4296E0(viewM4729b, i13, iMo4751e, i12, iM4516t2);
                r10 = this;
            } else {
                r12.m4296E0(viewM4729b, iMo4751e, i13, iM4516t2, i12);
                r10 = r12;
            }
            if (c0782c.f3443f) {
                r10.m4484P2(r10.f3432y.f3646e, i11);
            } else {
                r10.m4495V2(c0785f, r10.f3432y.f3646e, i11);
            }
            r10.m4475F2(c0777x, r10.f3432y);
            if (r10.f3432y.f3649h && viewM4729b.hasFocusable()) {
                if (c0782c.f3443f) {
                    r10.f3411B.clear();
                } else {
                    r10.f3411B.set(c0785f.f3464e, false);
                }
            }
            z10 = true;
            r11 = 0;
            r12 = r10;
        }
        if (!z10) {
            r12.m4475F2(c0777x, r12.f3432y);
        }
        if (r12.f3432y.f3646e == -1) {
            iM4513q2 = r12.f3428u.mo4759m() - r12.m4516t2(r12.f3428u.mo4759m());
        } else {
            iM4513q2 = r12.m4513q2(r12.f3428u.mo4755i()) - r12.f3428u.mo4755i();
        }
        if (iM4513q2 > 0) {
            return Math.min(c0796k.f3643b, iM4513q2);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: h1 */
    public void mo3926h1(Parcelable parcelable) {
        if (parcelable instanceof C0784e) {
            C0784e c0784e = (C0784e) parcelable;
            this.f3418I = c0784e;
            if (this.f3412C != -1) {
                c0784e.m4546a();
                this.f3418I.m4547f();
            }
            m4382y1();
        }
    }

    /* JADX INFO: renamed from: h2 */
    public final int m4504h2(int i10) {
        int iM4317O = m4317O();
        for (int i11 = 0; i11 < iM4317O; i11++) {
            int iM4356l0 = m4356l0(m4316N(i11));
            if (iM4356l0 >= 0 && iM4356l0 < i10) {
                return iM4356l0;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: i1 */
    public Parcelable mo3928i1() {
        int iM4565p;
        int iMo4759m;
        int[] iArr;
        if (this.f3418I != null) {
            return new C0784e(this.f3418I);
        }
        C0784e c0784e = new C0784e();
        c0784e.f3457h = this.f3433z;
        c0784e.f3458i = this.f3416G;
        c0784e.f3459j = this.f3417H;
        C0783d c0783d = this.f3414E;
        if (c0783d == null || (iArr = c0783d.f3444a) == null) {
            c0784e.f3454e = 0;
        } else {
            c0784e.f3455f = iArr;
            c0784e.f3454e = iArr.length;
            c0784e.f3456g = c0783d.f3445b;
        }
        if (m4317O() <= 0) {
            c0784e.f3450a = -1;
            c0784e.f3451b = -1;
            c0784e.f3452c = 0;
            return c0784e;
        }
        c0784e.f3450a = this.f3416G ? m4512p2() : m4511o2();
        c0784e.f3451b = m4507k2();
        int i10 = this.f3426s;
        c0784e.f3452c = i10;
        c0784e.f3453d = new int[i10];
        for (int i11 = 0; i11 < this.f3426s; i11++) {
            if (this.f3416G) {
                iM4565p = this.f3427t[i11].m4561l(Integer.MIN_VALUE);
                if (iM4565p != Integer.MIN_VALUE) {
                    iMo4759m = this.f3428u.mo4755i();
                    iM4565p -= iMo4759m;
                }
            } else {
                iM4565p = this.f3427t[i11].m4565p(Integer.MIN_VALUE);
                if (iM4565p != Integer.MIN_VALUE) {
                    iMo4759m = this.f3428u.mo4759m();
                    iM4565p -= iMo4759m;
                }
            }
            c0784e.f3453d[i11] = iM4565p;
        }
        return c0784e;
    }

    /* JADX INFO: renamed from: i2 */
    public View m4505i2(boolean z10) {
        int iMo4759m = this.f3428u.mo4759m();
        int iMo4755i = this.f3428u.mo4755i();
        View view = null;
        for (int iM4317O = m4317O() - 1; iM4317O >= 0; iM4317O--) {
            View viewM4316N = m4316N(iM4317O);
            int iMo4753g = this.f3428u.mo4753g(viewM4316N);
            int iMo4750d = this.f3428u.mo4750d(viewM4316N);
            if (iMo4750d > iMo4759m && iMo4753g < iMo4755i) {
                if (iMo4750d <= iMo4755i || !z10) {
                    return viewM4316N;
                }
                if (view == null) {
                    view = viewM4316N;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: j1 */
    public void mo4352j1(int i10) {
        if (i10 == 0) {
            m4498X1();
        }
    }

    /* JADX INFO: renamed from: j2 */
    public View m4506j2(boolean z10) {
        int iMo4759m = this.f3428u.mo4759m();
        int iMo4755i = this.f3428u.mo4755i();
        int iM4317O = m4317O();
        View view = null;
        for (int i10 = 0; i10 < iM4317O; i10++) {
            View viewM4316N = m4316N(i10);
            int iMo4753g = this.f3428u.mo4753g(viewM4316N);
            if (this.f3428u.mo4750d(viewM4316N) > iMo4759m && iMo4753g < iMo4755i) {
                if (iMo4753g >= iMo4759m || !z10) {
                    return viewM4316N;
                }
                if (view == null) {
                    view = viewM4316N;
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: k2 */
    public int m4507k2() {
        View viewM4505i2 = this.f3410A ? m4505i2(true) : m4506j2(true);
        if (viewM4505i2 == null) {
            return -1;
        }
        return m4356l0(viewM4505i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: l */
    public void mo3931l(String str) {
        if (this.f3418I == null) {
            super.mo3931l(str);
        }
    }

    /* JADX INFO: renamed from: l2 */
    public final int m4508l2(int i10) {
        for (int iM4317O = m4317O() - 1; iM4317O >= 0; iM4317O--) {
            int iM4356l0 = m4356l0(m4316N(iM4317O));
            if (iM4356l0 >= 0 && iM4356l0 < i10) {
                return iM4356l0;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: m2 */
    public final void m4509m2(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0, boolean z10) {
        int iMo4755i;
        int iM4513q2 = m4513q2(Integer.MIN_VALUE);
        if (iM4513q2 != Integer.MIN_VALUE && (iMo4755i = this.f3428u.mo4755i() - iM4513q2) > 0) {
            int i10 = iMo4755i - (-m4479K2(-iMo4755i, c0777x, c0752c0));
            if (!z10 || i10 <= 0) {
                return;
            }
            this.f3428u.mo4764r(i10);
        }
    }

    /* JADX INFO: renamed from: n2 */
    public final void m4510n2(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0, boolean z10) {
        int iMo4759m;
        int iM4516t2 = m4516t2(Integer.MAX_VALUE);
        if (iM4516t2 != Integer.MAX_VALUE && (iMo4759m = iM4516t2 - this.f3428u.mo4759m()) > 0) {
            int iM4479K2 = iMo4759m - m4479K2(iMo4759m, c0777x, c0752c0);
            if (!z10 || iM4479K2 <= 0) {
                return;
            }
            this.f3428u.mo4764r(-iM4479K2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: o0 */
    public int mo3862o0(@NonNull RecyclerView.C0777x c0777x, @NonNull RecyclerView.C0752c0 c0752c0) {
        if (this.f3430w == 0) {
            return Math.min(this.f3426s, c0752c0.m4135b());
        }
        return -1;
    }

    /* JADX INFO: renamed from: o2 */
    public int m4511o2() {
        if (m4317O() == 0) {
            return 0;
        }
        return m4356l0(m4316N(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: p */
    public boolean mo3934p() {
        return this.f3430w == 0;
    }

    /* JADX INFO: renamed from: p2 */
    public int m4512p2() {
        int iM4317O = m4317O();
        if (iM4317O == 0) {
            return 0;
        }
        return m4356l0(m4316N(iM4317O - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: q */
    public boolean mo3936q() {
        return this.f3430w == 1;
    }

    /* JADX INFO: renamed from: q2 */
    public final int m4513q2(int i10) {
        int iM4561l = this.f3427t[0].m4561l(i10);
        for (int i11 = 1; i11 < this.f3426s; i11++) {
            int iM4561l2 = this.f3427t[i11].m4561l(i10);
            if (iM4561l2 > iM4561l) {
                iM4561l = iM4561l2;
            }
        }
        return iM4561l;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: r */
    public boolean mo3866r(RecyclerView.C0771r c0771r) {
        return c0771r instanceof C0782c;
    }

    /* JADX INFO: renamed from: r2 */
    public final int m4514r2(int i10) {
        int iM4565p = this.f3427t[0].m4565p(i10);
        for (int i11 = 1; i11 < this.f3426s; i11++) {
            int iM4565p2 = this.f3427t[i11].m4565p(i10);
            if (iM4565p2 > iM4565p) {
                iM4565p = iM4565p2;
            }
        }
        return iM4565p;
    }

    /* JADX INFO: renamed from: s2 */
    public final int m4515s2(int i10) {
        int iM4561l = this.f3427t[0].m4561l(i10);
        for (int i11 = 1; i11 < this.f3426s; i11++) {
            int iM4561l2 = this.f3427t[i11].m4561l(i10);
            if (iM4561l2 < iM4561l) {
                iM4561l = iM4561l2;
            }
        }
        return iM4561l;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: t */
    public void mo3940t(int i10, int i11, RecyclerView.C0752c0 c0752c0, RecyclerView.AbstractC0770q.c cVar) {
        int iM4561l;
        int iM4565p;
        if (this.f3430w != 0) {
            i10 = i11;
        }
        if (m4317O() == 0 || i10 == 0) {
            return;
        }
        m4473D2(i10, c0752c0);
        int[] iArr = this.f3424O;
        if (iArr == null || iArr.length < this.f3426s) {
            this.f3424O = new int[this.f3426s];
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f3426s; i13++) {
            C0796k c0796k = this.f3432y;
            if (c0796k.f3645d == -1) {
                iM4561l = c0796k.f3647f;
                iM4565p = this.f3427t[i13].m4565p(iM4561l);
            } else {
                iM4561l = this.f3427t[i13].m4561l(c0796k.f3648g);
                iM4565p = this.f3432y.f3648g;
            }
            int i14 = iM4561l - iM4565p;
            if (i14 >= 0) {
                this.f3424O[i12] = i14;
                i12++;
            }
        }
        Arrays.sort(this.f3424O, 0, i12);
        for (int i15 = 0; i15 < i12 && this.f3432y.m4728a(c0752c0); i15++) {
            cVar.mo4390a(this.f3432y.f3644c, this.f3424O[i15]);
            C0796k c0796k2 = this.f3432y;
            c0796k2.f3644c += c0796k2.f3645d;
        }
    }

    /* JADX INFO: renamed from: t2 */
    public final int m4516t2(int i10) {
        int iM4565p = this.f3427t[0].m4565p(i10);
        for (int i11 = 1; i11 < this.f3426s; i11++) {
            int iM4565p2 = this.f3427t[i11].m4565p(i10);
            if (iM4565p2 < iM4565p) {
                iM4565p = iM4565p2;
            }
        }
        return iM4565p;
    }

    /* JADX INFO: renamed from: u2 */
    public final C0785f m4517u2(C0796k c0796k) {
        int i10;
        int i11;
        int i12;
        if (m4472C2(c0796k.f3646e)) {
            i11 = this.f3426s - 1;
            i10 = -1;
            i12 = -1;
        } else {
            i10 = this.f3426s;
            i11 = 0;
            i12 = 1;
        }
        C0785f c0785f = null;
        if (c0796k.f3646e == 1) {
            int iMo4759m = this.f3428u.mo4759m();
            int i13 = Integer.MAX_VALUE;
            while (i11 != i10) {
                C0785f c0785f2 = this.f3427t[i11];
                int iM4561l = c0785f2.m4561l(iMo4759m);
                if (iM4561l < i13) {
                    c0785f = c0785f2;
                    i13 = iM4561l;
                }
                i11 += i12;
            }
            return c0785f;
        }
        int iMo4755i = this.f3428u.mo4755i();
        int i14 = Integer.MIN_VALUE;
        while (i11 != i10) {
            C0785f c0785f3 = this.f3427t[i11];
            int iM4565p = c0785f3.m4565p(iMo4755i);
            if (iM4565p > i14) {
                c0785f = c0785f3;
                i14 = iM4565p;
            }
            i11 += i12;
        }
        return c0785f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: v */
    public int mo3943v(RecyclerView.C0752c0 c0752c0) {
        return m4465Z1(c0752c0);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: v2 */
    public final void m4518v2(int i10, int i11, int i12) {
        int i13;
        int i14;
        int iM4512p2;
        int iM4512p3 = this.f3410A ? m4512p2() : m4511o2();
        if (i12 == 8) {
            if (i10 < i11) {
                i13 = i11 + 1;
            } else {
                i13 = i10 + 1;
                i14 = i11;
            }
            this.f3414E.m4535h(i14);
            if (i12 != 1) {
                this.f3414E.m4537j(i10, i11);
            } else if (i12 != 2) {
                this.f3414E.m4538k(i10, i11);
            } else if (i12 == 8) {
                this.f3414E.m4538k(i10, 1);
                this.f3414E.m4537j(i11, 1);
            }
            if (i13 <= iM4512p3) {
                return;
            }
            if (this.f3410A) {
                iM4512p2 = m4511o2();
            } else {
                iM4512p2 = m4512p2();
            }
            if (i14 <= iM4512p2) {
                m4382y1();
            }
        }
        i13 = i10 + i11;
        i14 = i10;
        this.f3414E.m4535h(i14);
        if (i12 != 1) {
            this.f3414E.m4537j(i10, i11);
        } else if (i12 != 2) {
            this.f3414E.m4538k(i10, i11);
        } else if (i12 == 8) {
            this.f3414E.m4538k(i10, 1);
            this.f3414E.m4537j(i11, 1);
        }
        if (i13 <= iM4512p3) {
            return;
        }
        if (this.f3410A) {
            iM4512p2 = m4511o2();
        } else {
            iM4512p2 = m4512p2();
        }
        if (i14 <= iM4512p2) {
            m4382y1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: w */
    public int mo3873w(RecyclerView.C0752c0 c0752c0) {
        return m4466a2(c0752c0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: w0 */
    public boolean mo3944w0() {
        return this.f3415F != 0;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[SYNTHETIC] */
    /* JADX INFO: renamed from: w2 */
    public View m4519w2() {
        int i10;
        View viewM4316N;
        int iMo4753g;
        int iMo4753g2;
        boolean z10;
        boolean z11;
        int iMo4750d;
        int iMo4750d2;
        int iM4317O = m4317O();
        int i11 = iM4317O - 1;
        BitSet bitSet = new BitSet(this.f3426s);
        bitSet.set(0, this.f3426s, true);
        byte b = (this.f3430w == 1 && m4521y2()) ? (byte) 1 : (byte) -1;
        if (this.f3410A) {
            iM4317O = -1;
        } else {
            i11 = 0;
        }
        int i12 = i11 < iM4317O ? 1 : -1;
        while (i11 != iM4317O) {
            View viewM4316N2 = m4316N(i11);
            C0782c c0782c = (C0782c) viewM4316N2.getLayoutParams();
            if (!bitSet.get(c0782c.f3442e.f3464e)) {
                if (!c0782c.f3443f && (i10 = i11 + i12) != iM4317O) {
                    viewM4316N = m4316N(i10);
                    if (this.f3410A) {
                        iMo4750d = this.f3428u.mo4750d(viewM4316N2);
                        iMo4750d2 = this.f3428u.mo4750d(viewM4316N);
                        if (iMo4750d >= iMo4750d2) {
                            if (iMo4750d == iMo4750d2) {
                                if (c0782c.f3442e.f3464e - ((C0782c) viewM4316N.getLayoutParams()).f3442e.f3464e < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iMo4753g = this.f3428u.mo4753g(viewM4316N2);
                        iMo4753g2 = this.f3428u.mo4753g(viewM4316N);
                        if (iMo4753g <= iMo4753g2) {
                            if (iMo4753g == iMo4753g2) {
                                if (c0782c.f3442e.f3464e - ((C0782c) viewM4316N.getLayoutParams()).f3442e.f3464e < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i11 += i12;
            } else if (!m4499Y1(c0782c.f3442e)) {
                bitSet.clear(c0782c.f3442e.f3464e);
                if (!c0782c.f3443f) {
                    viewM4316N = m4316N(i10);
                    if (this.f3410A) {
                        iMo4750d = this.f3428u.mo4750d(viewM4316N2);
                        iMo4750d2 = this.f3428u.mo4750d(viewM4316N);
                        if (iMo4750d >= iMo4750d2) {
                            if (iMo4750d == iMo4750d2) {
                                if (c0782c.f3442e.f3464e - ((C0782c) viewM4316N.getLayoutParams()).f3442e.f3464e < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iMo4753g = this.f3428u.mo4753g(viewM4316N2);
                        iMo4753g2 = this.f3428u.mo4753g(viewM4316N);
                        if (iMo4753g <= iMo4753g2) {
                            if (iMo4753g == iMo4753g2) {
                                if (c0782c.f3442e.f3464e - ((C0782c) viewM4316N.getLayoutParams()).f3442e.f3464e < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i11 += i12;
            }
            return viewM4316N2;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: x */
    public int mo3874x(RecyclerView.C0752c0 c0752c0) {
        return m4467b2(c0752c0);
    }

    /* JADX INFO: renamed from: x2 */
    public void m4520x2() {
        this.f3414E.m4529b();
        m4382y1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: y */
    public int mo3947y(RecyclerView.C0752c0 c0752c0) {
        return m4465Z1(c0752c0);
    }

    /* JADX INFO: renamed from: y2 */
    public boolean m4521y2() {
        return m4337d0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: z */
    public int mo3875z(RecyclerView.C0752c0 c0752c0) {
        return m4466a2(c0752c0);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d */
    public static class C0783d {

        /* JADX INFO: renamed from: a */
        public int[] f3444a;

        /* JADX INFO: renamed from: b */
        public List<a> f3445b;

        /* JADX INFO: renamed from: a */
        public void m4528a(a aVar) {
            if (this.f3445b == null) {
                this.f3445b = new ArrayList();
            }
            int size = this.f3445b.size();
            for (int i10 = 0; i10 < size; i10++) {
                a aVar2 = this.f3445b.get(i10);
                if (aVar2.f3446a == aVar.f3446a) {
                    this.f3445b.remove(i10);
                }
                if (aVar2.f3446a >= aVar.f3446a) {
                    this.f3445b.add(i10, aVar);
                    return;
                }
            }
            this.f3445b.add(aVar);
        }

        /* JADX INFO: renamed from: b */
        public void m4529b() {
            int[] iArr = this.f3444a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f3445b = null;
        }

        /* JADX INFO: renamed from: c */
        public void m4530c(int i10) {
            int[] iArr = this.f3444a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i10, 10) + 1];
                this.f3444a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i10 >= iArr.length) {
                int[] iArr3 = new int[m4542o(i10)];
                this.f3444a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f3444a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* JADX INFO: renamed from: d */
        public int m4531d(int i10) {
            List<a> list = this.f3445b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f3445b.get(size).f3446a >= i10) {
                        this.f3445b.remove(size);
                    }
                }
            }
            return m4535h(i10);
        }

        /* JADX INFO: renamed from: e */
        public a m4532e(int i10, int i11, int i12, boolean z10) {
            List<a> list = this.f3445b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                a aVar = this.f3445b.get(i13);
                int i14 = aVar.f3446a;
                if (i14 >= i11) {
                    return null;
                }
                if (i14 >= i10 && (i12 == 0 || aVar.f3447b == i12 || (z10 && aVar.f3449d))) {
                    return aVar;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: f */
        public a m4533f(int i10) {
            List<a> list = this.f3445b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f3445b.get(size);
                if (aVar.f3446a == i10) {
                    return aVar;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: g */
        public int m4534g(int i10) {
            int[] iArr = this.f3444a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            return iArr[i10];
        }

        /* JADX INFO: renamed from: h */
        public int m4535h(int i10) {
            int[] iArr = this.f3444a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            int iM4536i = m4536i(i10);
            if (iM4536i == -1) {
                int[] iArr2 = this.f3444a;
                Arrays.fill(iArr2, i10, iArr2.length, -1);
                return this.f3444a.length;
            }
            int iMin = Math.min(iM4536i + 1, this.f3444a.length);
            Arrays.fill(this.f3444a, i10, iMin, -1);
            return iMin;
        }

        /* JADX INFO: renamed from: i */
        public final int m4536i(int i10) {
            if (this.f3445b == null) {
                return -1;
            }
            a aVarM4533f = m4533f(i10);
            if (aVarM4533f != null) {
                this.f3445b.remove(aVarM4533f);
            }
            int size = this.f3445b.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    i11 = -1;
                    break;
                }
                if (this.f3445b.get(i11).f3446a >= i10) {
                    break;
                }
                i11++;
            }
            if (i11 == -1) {
                return -1;
            }
            a aVar = this.f3445b.get(i11);
            this.f3445b.remove(i11);
            return aVar.f3446a;
        }

        /* JADX INFO: renamed from: j */
        public void m4537j(int i10, int i11) {
            int[] iArr = this.f3444a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            m4530c(i12);
            int[] iArr2 = this.f3444a;
            System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
            Arrays.fill(this.f3444a, i10, i12, -1);
            m4539l(i10, i11);
        }

        /* JADX INFO: renamed from: k */
        public void m4538k(int i10, int i11) {
            int[] iArr = this.f3444a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            m4530c(i12);
            int[] iArr2 = this.f3444a;
            System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
            int[] iArr3 = this.f3444a;
            Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
            m4540m(i10, i11);
        }

        /* JADX INFO: renamed from: l */
        public final void m4539l(int i10, int i11) {
            List<a> list = this.f3445b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f3445b.get(size);
                int i12 = aVar.f3446a;
                if (i12 >= i10) {
                    aVar.f3446a = i12 + i11;
                }
            }
        }

        /* JADX INFO: renamed from: m */
        public final void m4540m(int i10, int i11) {
            List<a> list = this.f3445b;
            if (list == null) {
                return;
            }
            int i12 = i10 + i11;
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f3445b.get(size);
                int i13 = aVar.f3446a;
                if (i13 >= i10) {
                    if (i13 < i12) {
                        this.f3445b.remove(size);
                    } else {
                        aVar.f3446a = i13 - i11;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: n */
        public void m4541n(int i10, C0785f c0785f) {
            m4530c(i10);
            this.f3444a[i10] = c0785f.f3464e;
        }

        /* JADX INFO: renamed from: o */
        public int m4542o(int i10) {
            int length = this.f3444a.length;
            while (length <= i10) {
                length *= 2;
            }
            return length;
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a */
        @SuppressLint({"BanParcelableUsage"})
        public static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C13988a();

            /* JADX INFO: renamed from: a */
            public int f3446a;

            /* JADX INFO: renamed from: b */
            public int f3447b;

            /* JADX INFO: renamed from: c */
            public int[] f3448c;

            /* JADX INFO: renamed from: d */
            public boolean f3449d;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            public class C13988a implements Parcelable.Creator<a> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public a[] newArray(int i10) {
                    return new a[i10];
                }
            }

            public a(Parcel parcel) {
                this.f3446a = parcel.readInt();
                this.f3447b = parcel.readInt();
                this.f3449d = parcel.readInt() == 1;
                int i10 = parcel.readInt();
                if (i10 > 0) {
                    int[] iArr = new int[i10];
                    this.f3448c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            /* JADX INFO: renamed from: a */
            public int m4543a(int i10) {
                int[] iArr = this.f3448c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i10];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f3446a + ", mGapDir=" + this.f3447b + ", mHasUnwantedGapAfter=" + this.f3449d + ", mGapPerSpan=" + Arrays.toString(this.f3448c) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f3446a);
                parcel.writeInt(this.f3447b);
                parcel.writeInt(this.f3449d ? 1 : 0);
                int[] iArr = this.f3448c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f3448c);
                }
            }

            public a() {
            }
        }
    }
}
