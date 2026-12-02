package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import p580y2.C13038p;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: U */
    public static final Set<Integer> f3132U = Collections.unmodifiableSet(new HashSet(Arrays.asList(17, 66, 33, 130)));

    /* JADX INFO: renamed from: I */
    public boolean f3133I;

    /* JADX INFO: renamed from: J */
    public int f3134J;

    /* JADX INFO: renamed from: K */
    public int[] f3135K;

    /* JADX INFO: renamed from: L */
    public View[] f3136L;

    /* JADX INFO: renamed from: M */
    public final SparseIntArray f3137M;

    /* JADX INFO: renamed from: N */
    public final SparseIntArray f3138N;

    /* JADX INFO: renamed from: O */
    public AbstractC0742d f3139O;

    /* JADX INFO: renamed from: P */
    public final Rect f3140P;

    /* JADX INFO: renamed from: Q */
    public boolean f3141Q;

    /* JADX INFO: renamed from: R */
    public int f3142R;

    /* JADX INFO: renamed from: S */
    public int f3143S;

    /* JADX INFO: renamed from: T */
    public int f3144T;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GridLayoutManager$a */
    public static class C0739a {
        /* JADX INFO: renamed from: a */
        public static boolean m3876a(@NonNull View view) {
            return view.isAccessibilityFocused();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GridLayoutManager$b */
    public static final class C0740b extends AbstractC0742d {
        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0742d
        /* JADX INFO: renamed from: e */
        public int mo3877e(int i10, int i11) {
            return i10 % i11;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0742d
        /* JADX INFO: renamed from: f */
        public int mo3878f(int i10) {
            return 1;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GridLayoutManager$d */
    public static abstract class AbstractC0742d {

        /* JADX INFO: renamed from: a */
        public final SparseIntArray f3147a = new SparseIntArray();

        /* JADX INFO: renamed from: b */
        public final SparseIntArray f3148b = new SparseIntArray();

        /* JADX INFO: renamed from: c */
        public boolean f3149c = false;

        /* JADX INFO: renamed from: d */
        public boolean f3150d = false;

        /* JADX INFO: renamed from: a */
        public static int m3881a(SparseIntArray sparseIntArray, int i10) {
            int size = sparseIntArray.size() - 1;
            int i11 = 0;
            while (i11 <= size) {
                int i12 = (i11 + size) >>> 1;
                if (sparseIntArray.keyAt(i12) < i10) {
                    i11 = i12 + 1;
                } else {
                    size = i12 - 1;
                }
            }
            int i13 = i11 - 1;
            if (i13 < 0 || i13 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i13);
        }

        /* JADX INFO: renamed from: b */
        public int m3882b(int i10, int i11) {
            if (!this.f3150d) {
                return m3884d(i10, i11);
            }
            int i12 = this.f3148b.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int iM3884d = m3884d(i10, i11);
            this.f3148b.put(i10, iM3884d);
            return iM3884d;
        }

        /* JADX INFO: renamed from: c */
        public int m3883c(int i10, int i11) {
            if (!this.f3149c) {
                return mo3877e(i10, i11);
            }
            int i12 = this.f3147a.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int iMo3877e = mo3877e(i10, i11);
            this.f3147a.put(i10, iMo3877e);
            return iMo3877e;
        }

        /* JADX INFO: renamed from: d */
        public int m3884d(int i10, int i11) {
            int i12;
            int i13;
            int iM3883c;
            int iM3881a;
            if (!this.f3150d || (iM3881a = m3881a(this.f3148b, i10)) == -1) {
                i12 = 0;
                i13 = 0;
                iM3883c = 0;
            } else {
                i12 = this.f3148b.get(iM3881a);
                i13 = iM3881a + 1;
                iM3883c = m3883c(iM3881a, i11) + mo3878f(iM3881a);
                if (iM3883c == i11) {
                    i12++;
                    iM3883c = 0;
                }
            }
            int iMo3878f = mo3878f(i10);
            while (i13 < i10) {
                int iMo3878f2 = mo3878f(i13);
                iM3883c += iMo3878f2;
                if (iM3883c == i11) {
                    i12++;
                    iM3883c = 0;
                } else if (iM3883c > i11) {
                    i12++;
                    iM3883c = iMo3878f2;
                }
                i13++;
            }
            return iM3883c + iMo3878f > i11 ? i12 + 1 : i12;
        }

        /* JADX INFO: renamed from: e */
        public abstract int mo3877e(int i10, int i11);

        /* JADX INFO: renamed from: f */
        public abstract int mo3878f(int i10);

        /* JADX INFO: renamed from: g */
        public void m3885g() {
            this.f3148b.clear();
        }

        /* JADX INFO: renamed from: h */
        public void m3886h() {
            this.f3147a.clear();
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f3133I = false;
        this.f3134J = -1;
        this.f3137M = new SparseIntArray();
        this.f3138N = new SparseIntArray();
        this.f3139O = new C0740b();
        this.f3140P = new Rect();
        this.f3142R = -1;
        this.f3143S = -1;
        this.f3144T = -1;
        m3870t3(RecyclerView.AbstractC0770q.m4287m0(context, attributeSet, i10, i11).f3387b);
    }

    /* JADX INFO: renamed from: S2 */
    public static int[] m3814S2(int[] iArr, int i10, int i11) {
        int i12;
        if (iArr == null || iArr.length != i10 + 1 || iArr[iArr.length - 1] != i11) {
            iArr = new int[i10 + 1];
        }
        int i13 = 0;
        iArr[0] = 0;
        int i14 = i11 / i10;
        int i15 = i11 % i10;
        int i16 = 0;
        for (int i17 = 1; i17 <= i10; i17++) {
            i13 += i15;
            if (i13 <= 0 || i10 - i13 >= i15) {
                i12 = i14;
            } else {
                i12 = i14 + 1;
                i13 -= i10;
            }
            i16 += i12;
            iArr[i17] = i16;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: A */
    public int mo3815A(RecyclerView.C0752c0 c0752c0) {
        return this.f3141Q ? m3834V2(c0752c0) : super.mo3815A(c0752c0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: B1 */
    public int mo3816B1(int i10, RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0) {
        m3871u3();
        m3838X2();
        return super.mo3816B1(i10, c0777x, c0752c0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: D1 */
    public int mo3817D1(int i10, RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0) {
        m3871u3();
        m3838X2();
        return super.mo3817D1(i10, c0777x, c0752c0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: G2 */
    public void mo3818G2(boolean z10) {
        if (z10) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.mo3818G2(false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: H1 */
    public void mo3819H1(Rect rect, int i10, int i11) {
        int iM4288s;
        int iM4288s2;
        if (this.f3135K == null) {
            super.mo3819H1(rect, i10, i11);
        }
        int iM4349i0 = m4349i0() + m4351j0();
        int iM4354k0 = m4354k0() + m4347h0();
        if (this.f3159s == 1) {
            iM4288s2 = RecyclerView.AbstractC0770q.m4288s(i11, rect.height() + iM4354k0, m4341f0());
            int[] iArr = this.f3135K;
            iM4288s = RecyclerView.AbstractC0770q.m4288s(i10, iArr[iArr.length - 1] + iM4349i0, m4344g0());
        } else {
            iM4288s = RecyclerView.AbstractC0770q.m4288s(i10, rect.width() + iM4349i0, m4344g0());
            int[] iArr2 = this.f3135K;
            iM4288s2 = RecyclerView.AbstractC0770q.m4288s(i11, iArr2[iArr2.length - 1] + iM4354k0, m4341f0());
        }
        m4303G1(iM4288s, iM4288s2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: I */
    public RecyclerView.C0771r mo3820I() {
        return this.f3159s == 0 ? new C0741c(-2, -1) : new C0741c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: J */
    public RecyclerView.C0771r mo3821J(Context context, AttributeSet attributeSet) {
        return new C0741c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: K */
    public RecyclerView.C0771r mo3822K(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0741c((ViewGroup.MarginLayoutParams) layoutParams) : new C0741c(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d3, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: O0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View mo3823O0(View view, int i10, RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0) {
        int iM4317O;
        int i11;
        int iM4317O2;
        View view2;
        View view3;
        View view4;
        int i12;
        int i13;
        int i14;
        RecyclerView.C0777x c0777x2 = c0777x;
        RecyclerView.C0752c0 c0752c1 = c0752c0;
        View viewM4301G = m4301G(view);
        View view5 = null;
        if (viewM4301G == null) {
            return null;
        }
        C0741c c0741c = (C0741c) viewM4301G.getLayoutParams();
        int i15 = c0741c.f3145e;
        int i16 = c0741c.f3146f + i15;
        if (super.mo3823O0(view, i10, c0777x, c0752c0) == null) {
            return null;
        }
        if ((m3914W1(i10) == 1) != this.f3164x) {
            iM4317O2 = m4317O() - 1;
            iM4317O = -1;
            i11 = -1;
        } else {
            iM4317O = m4317O();
            i11 = 1;
            iM4317O2 = 0;
        }
        boolean z10 = this.f3159s == 1 && m3938r2();
        int iM3860m3 = m3860m3(c0777x2, c0752c1, iM4317O2);
        int i17 = -1;
        int i18 = -1;
        int iMin = 0;
        int iMin2 = 0;
        int i19 = iM4317O2;
        View view6 = null;
        while (i19 != iM4317O) {
            int iM3860m4 = m3860m3(c0777x2, c0752c1, i19);
            View viewM4316N = m4316N(i19);
            if (viewM4316N == viewM4301G) {
                break;
            }
            if (!viewM4316N.hasFocusable() || iM3860m4 == iM3860m3) {
                C0741c c0741c2 = (C0741c) viewM4316N.getLayoutParams();
                int i20 = c0741c2.f3145e;
                view2 = viewM4301G;
                int i21 = c0741c2.f3146f + i20;
                if (viewM4316N.hasFocusable() && i20 == i15 && i21 == i16) {
                    return viewM4316N;
                }
                if (!(viewM4316N.hasFocusable() && view5 == null) && (viewM4316N.hasFocusable() || view6 != null)) {
                    view3 = view5;
                    int iMin3 = Math.min(i21, i16) - Math.max(i20, i15);
                    if (!viewM4316N.hasFocusable()) {
                        if (view3 == null) {
                            view4 = view6;
                            i12 = iMin;
                            if (m4294D0(viewM4316N, false, true)) {
                                i13 = iMin2;
                                if (iMin3 > i13) {
                                    i14 = i18;
                                } else if (iMin3 == i13) {
                                    i14 = i18;
                                    if (z10 == (i20 > i14)) {
                                    }
                                    iMin = i12;
                                    view5 = view3;
                                    i19 += i11;
                                    c0777x2 = c0777x;
                                    c0752c1 = c0752c0;
                                    viewM4301G = view2;
                                } else {
                                    i14 = i18;
                                }
                                if (viewM4316N.hasFocusable()) {
                                    i18 = i14;
                                    iMin2 = i13;
                                    i17 = c0741c2.f3145e;
                                    view6 = view4;
                                    view5 = viewM4316N;
                                    iMin = Math.min(i21, i16) - Math.max(i20, i15);
                                } else {
                                    int i22 = c0741c2.f3145e;
                                    iMin2 = Math.min(i21, i16) - Math.max(i20, i15);
                                    view6 = viewM4316N;
                                    i18 = i22;
                                    iMin = i12;
                                    view5 = view3;
                                }
                                i19 += i11;
                                c0777x2 = c0777x;
                                c0752c1 = c0752c0;
                                viewM4301G = view2;
                            }
                            i18 = i14;
                            iMin2 = i13;
                            view6 = view4;
                            iMin = i12;
                            view5 = view3;
                            i19 += i11;
                            c0777x2 = c0777x;
                            c0752c1 = c0752c0;
                            viewM4301G = view2;
                        }
                        i14 = i18;
                        i13 = iMin2;
                        i18 = i14;
                        iMin2 = i13;
                        view6 = view4;
                        iMin = i12;
                        view5 = view3;
                        i19 += i11;
                        c0777x2 = c0777x;
                        c0752c1 = c0752c0;
                        viewM4301G = view2;
                    } else if (iMin3 <= iMin) {
                        if (iMin3 == iMin) {
                        }
                    }
                } else {
                    view3 = view5;
                }
                view4 = view6;
                i12 = iMin;
                i14 = i18;
                i13 = iMin2;
                if (viewM4316N.hasFocusable()) {
                    i18 = i14;
                    iMin2 = i13;
                    i17 = c0741c2.f3145e;
                    view6 = view4;
                    view5 = viewM4316N;
                    iMin = Math.min(i21, i16) - Math.max(i20, i15);
                } else {
                    int i23 = c0741c2.f3145e;
                    iMin2 = Math.min(i21, i16) - Math.max(i20, i15);
                    view6 = viewM4316N;
                    i18 = i23;
                    iMin = i12;
                    view5 = view3;
                }
                i19 += i11;
                c0777x2 = c0777x;
                c0752c1 = c0752c0;
                viewM4301G = view2;
            } else {
                if (view5 != null) {
                    break;
                }
                view2 = viewM4301G;
                view3 = view5;
            }
            view4 = view6;
            i12 = iMin;
            i14 = i18;
            i13 = iMin2;
            i18 = i14;
            iMin2 = i13;
            view6 = view4;
            iMin = i12;
            view5 = view3;
            i19 += i11;
            c0777x2 = c0777x;
            c0752c1 = c0752c0;
            viewM4301G = view2;
        }
        View view7 = view5;
        return view7 != null ? view7 : view6;
    }

    /* JADX INFO: renamed from: P2 */
    public final void m3824P2(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0, int i10, boolean z10) {
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        if (z10) {
            i13 = 1;
            i12 = i10;
            i11 = 0;
        } else {
            i11 = i10 - 1;
            i12 = -1;
            i13 = -1;
        }
        while (i11 != i12) {
            View view = this.f3136L[i11];
            C0741c c0741c = (C0741c) view.getLayoutParams();
            int iM3863o3 = m3863o3(c0777x, c0752c0, m4356l0(view));
            c0741c.f3146f = iM3863o3;
            c0741c.f3145e = i14;
            i14 += iM3863o3;
            i11 += i13;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: Q1 */
    public boolean mo3825Q1() {
        return this.f3154D == null && !this.f3133I;
    }

    /* JADX INFO: renamed from: Q2 */
    public final void m3826Q2() {
        int iM4317O = m4317O();
        for (int i10 = 0; i10 < iM4317O; i10++) {
            C0741c c0741c = (C0741c) m4316N(i10).getLayoutParams();
            int iM4392b = c0741c.m4392b();
            this.f3137M.put(iM4392b, c0741c.m3880g());
            this.f3138N.put(iM4392b, c0741c.m3879f());
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: R0 */
    public void mo3827R0(@NonNull RecyclerView.C0777x c0777x, @NonNull RecyclerView.C0752c0 c0752c0, @NonNull C13038p c13038p) {
        super.mo3827R0(c0777x, c0752c0, c13038p);
        c13038p.m49774l0(GridView.class.getName());
        RecyclerView.AbstractC0761h abstractC0761h = this.f3367b.f3254m;
        if (abstractC0761h == null || abstractC0761h.mo4216e() <= 1) {
            return;
        }
        c13038p.m49754b(C13038p.a.f47753V);
    }

    /* JADX INFO: renamed from: R2 */
    public final void m3828R2(int i10) {
        this.f3135K = m3814S2(this.f3135K, this.f3134J, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: S */
    public int mo3829S(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0) {
        if (this.f3159s == 1) {
            return Math.min(this.f3134J, m4338e());
        }
        if (c0752c0.m4135b() < 1) {
            return 0;
        }
        return m3860m3(c0777x, c0752c0, c0752c0.m4135b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: S1 */
    public void mo3830S1(RecyclerView.C0752c0 c0752c0, LinearLayoutManager.C0745c c0745c, RecyclerView.AbstractC0770q.c cVar) {
        int iMo3878f = this.f3134J;
        for (int i10 = 0; i10 < this.f3134J && c0745c.m3958c(c0752c0) && iMo3878f > 0; i10++) {
            int i11 = c0745c.f3179d;
            cVar.mo4390a(i11, Math.max(0, c0745c.f3182g));
            iMo3878f -= this.f3139O.mo3878f(i11);
            c0745c.f3179d += c0745c.f3180e;
        }
    }

    /* JADX INFO: renamed from: T2 */
    public final void m3831T2() {
        this.f3137M.clear();
        this.f3138N.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: U0 */
    public void mo3832U0(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0, View view, C13038p c13038p) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C0741c)) {
            super.m4325T0(view, c13038p);
            return;
        }
        C0741c c0741c = (C0741c) layoutParams;
        int iM3860m3 = m3860m3(c0777x, c0752c0, c0741c.m4392b());
        if (this.f3159s == 0) {
            c13038p.m49780o0(C13038p.g.m49821b(c0741c.m3879f(), c0741c.m3880g(), iM3860m3, 1, false, false));
        } else {
            c13038p.m49780o0(C13038p.g.m49821b(iM3860m3, 1, c0741c.m3879f(), c0741c.m3880g(), false, false));
        }
    }

    /* JADX INFO: renamed from: U2 */
    public final int m3833U2(RecyclerView.C0752c0 c0752c0) {
        if (m4317O() != 0 && c0752c0.m4135b() != 0) {
            m3916Y1();
            boolean zM3939s2 = m3939s2();
            View viewM3921c2 = m3921c2(!zM3939s2, true);
            View viewM3919b2 = m3919b2(!zM3939s2, true);
            if (viewM3921c2 != null && viewM3919b2 != null) {
                int iM3882b = this.f3139O.m3882b(m4356l0(viewM3921c2), this.f3134J);
                int iM3882b2 = this.f3139O.m3882b(m4356l0(viewM3919b2), this.f3134J);
                int iMax = this.f3164x ? Math.max(0, ((this.f3139O.m3882b(c0752c0.m4135b() - 1, this.f3134J) + 1) - Math.max(iM3882b, iM3882b2)) - 1) : Math.max(0, Math.min(iM3882b, iM3882b2));
                if (zM3939s2) {
                    return Math.round((iMax * (Math.abs(this.f3161u.mo4750d(viewM3919b2) - this.f3161u.mo4753g(viewM3921c2)) / ((this.f3139O.m3882b(m4356l0(viewM3919b2), this.f3134J) - this.f3139O.m3882b(m4356l0(viewM3921c2), this.f3134J)) + 1))) + (this.f3161u.mo4759m() - this.f3161u.mo4753g(viewM3921c2)));
                }
                return iMax;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: V2 */
    public final int m3834V2(RecyclerView.C0752c0 c0752c0) {
        if (m4317O() != 0 && c0752c0.m4135b() != 0) {
            m3916Y1();
            View viewM3921c2 = m3921c2(!m3939s2(), true);
            View viewM3919b2 = m3919b2(!m3939s2(), true);
            if (viewM3921c2 != null && viewM3919b2 != null) {
                if (!m3939s2()) {
                    return this.f3139O.m3882b(c0752c0.m4135b() - 1, this.f3134J) + 1;
                }
                return (int) (((this.f3161u.mo4750d(viewM3919b2) - this.f3161u.mo4753g(viewM3921c2)) / ((this.f3139O.m3882b(m4356l0(viewM3919b2), this.f3134J) - this.f3139O.m3882b(m4356l0(viewM3921c2), this.f3134J)) + 1)) * (this.f3139O.m3882b(c0752c0.m4135b() - 1, this.f3134J) + 1));
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: W0 */
    public void mo3835W0(RecyclerView recyclerView, int i10, int i11) {
        this.f3139O.m3886h();
        this.f3139O.m3885g();
    }

    /* JADX INFO: renamed from: W2 */
    public final void m3836W2(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0, LinearLayoutManager.C0743a c0743a, int i10) {
        boolean z10 = i10 == 1;
        int iM3861n3 = m3861n3(c0777x, c0752c0, c0743a.f3168b);
        if (z10) {
            while (iM3861n3 > 0) {
                int i11 = c0743a.f3168b;
                if (i11 <= 0) {
                    return;
                }
                int i12 = i11 - 1;
                c0743a.f3168b = i12;
                iM3861n3 = m3861n3(c0777x, c0752c0, i12);
            }
            return;
        }
        int iM4135b = c0752c0.m4135b() - 1;
        int i13 = c0743a.f3168b;
        while (i13 < iM4135b) {
            int i14 = i13 + 1;
            int iM3861n4 = m3861n3(c0777x, c0752c0, i14);
            if (iM3861n4 <= iM3861n3) {
                break;
            }
            i13 = i14;
            iM3861n3 = iM3861n4;
        }
        c0743a.f3168b = i13;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: X0 */
    public void mo3837X0(RecyclerView recyclerView) {
        this.f3139O.m3886h();
        this.f3139O.m3885g();
    }

    /* JADX INFO: renamed from: X2 */
    public final void m3838X2() {
        View[] viewArr = this.f3136L;
        if (viewArr == null || viewArr.length != this.f3134J) {
            this.f3136L = new View[this.f3134J];
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: Y0 */
    public void mo3839Y0(RecyclerView recyclerView, int i10, int i11, int i12) {
        this.f3139O.m3886h();
        this.f3139O.m3885g();
    }

    /* JADX INFO: renamed from: Y2 */
    public final View m3840Y2() {
        for (int i10 = 0; i10 < m4317O(); i10++) {
            View viewM4316N = m4316N(i10);
            Objects.requireNonNull(viewM4316N);
            if (C0739a.m3876a(viewM4316N)) {
                return m4316N(i10);
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: Z0 */
    public void mo3841Z0(RecyclerView recyclerView, int i10, int i11) {
        this.f3139O.m3886h();
        this.f3139O.m3885g();
    }

    /* JADX INFO: renamed from: Z2 */
    public int m3842Z2(int i10) {
        if (i10 < 0 || this.f3159s == 1) {
            return -1;
        }
        TreeMap treeMap = new TreeMap();
        for (int i11 = 0; i11 < m4338e(); i11++) {
            for (Integer num : m3854i3(i11)) {
                if (num.intValue() < 0) {
                    return -1;
                }
                if (!treeMap.containsKey(num)) {
                    treeMap.put(num, Integer.valueOf(i11));
                }
            }
        }
        for (Integer num2 : treeMap.keySet()) {
            int iIntValue = num2.intValue();
            if (iIntValue > i10) {
                int iIntValue2 = ((Integer) treeMap.get(num2)).intValue();
                this.f3143S = iIntValue;
                this.f3144T = 0;
                return iIntValue2;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a3 */
    public int m3843a3(int i10) {
        if (i10 < 0 || this.f3159s == 1) {
            return -1;
        }
        TreeMap treeMap = new TreeMap(Collections.reverseOrder());
        for (int i11 = 0; i11 < m4338e(); i11++) {
            for (Integer num : m3854i3(i11)) {
                if (num.intValue() < 0) {
                    return -1;
                }
                treeMap.put(num, Integer.valueOf(i11));
            }
        }
        for (Integer num2 : treeMap.keySet()) {
            int iIntValue = num2.intValue();
            if (iIntValue < i10) {
                int iIntValue2 = ((Integer) treeMap.get(num2)).intValue();
                this.f3143S = iIntValue;
                this.f3144T = m3851f3(iIntValue2);
                return iIntValue2;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: b1 */
    public void mo3844b1(RecyclerView recyclerView, int i10, int i11, Object obj) {
        this.f3139O.m3886h();
        this.f3139O.m3885g();
    }

    /* JADX INFO: renamed from: b3 */
    public final int m3845b3(int i10, int i11, int i12) {
        for (int i13 = i12 - 1; i13 >= 0; i13--) {
            int iM3853h3 = m3853h3(i13);
            int iM3851f3 = m3851f3(i13);
            if (iM3853h3 < 0 || iM3851f3 < 0) {
                break;
            }
            if (this.f3159s == 1) {
                if (iM3853h3 < i10 && m3852g3(i13).contains(Integer.valueOf(i11))) {
                    this.f3143S = iM3853h3;
                    return i13;
                }
            } else if (iM3853h3 < i10 && iM3851f3 == i11) {
                this.f3143S = ((Integer) Collections.max(m3854i3(i13))).intValue();
                return i13;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: c1 */
    public void mo3846c1(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0) {
        if (c0752c0.m4138e()) {
            m3826Q2();
        }
        super.mo3846c1(c0777x, c0752c0);
        m3831T2();
    }

    /* JADX INFO: renamed from: c3 */
    public final int m3847c3(int i10, int i11, int i12) {
        for (int i13 = i12 + 1; i13 < m4338e(); i13++) {
            int iM3853h3 = m3853h3(i13);
            int iM3851f3 = m3851f3(i13);
            if (iM3853h3 < 0 || iM3851f3 < 0) {
                break;
            }
            if (this.f3159s == 1) {
                if (iM3853h3 > i10 && (iM3851f3 == i11 || m3852g3(i13).contains(Integer.valueOf(i11)))) {
                    this.f3143S = iM3853h3;
                    return i13;
                }
            } else if (iM3853h3 > i10 && iM3851f3 == i11) {
                this.f3143S = m3853h3(i13);
                return i13;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: d1 */
    public void mo3848d1(RecyclerView.C0752c0 c0752c0) {
        View viewMo3897H;
        super.mo3848d1(c0752c0);
        this.f3133I = false;
        int i10 = this.f3142R;
        if (i10 == -1 || (viewMo3897H = mo3897H(i10)) == null) {
            return;
        }
        viewMo3897H.sendAccessibilityEvent(67108864);
        this.f3142R = -1;
    }

    /* JADX INFO: renamed from: d3 */
    public final int m3849d3(int i10, int i11, int i12) {
        for (int i13 = i12 - 1; i13 >= 0; i13--) {
            int iM3853h3 = m3853h3(i13);
            int iM3851f3 = m3851f3(i13);
            if (iM3853h3 < 0 || iM3851f3 < 0) {
                break;
            }
            if (this.f3159s == 1) {
                if ((iM3853h3 == i10 && iM3851f3 < i11) || iM3853h3 < i10) {
                    this.f3143S = iM3853h3;
                    this.f3144T = iM3851f3;
                    return i13;
                }
            } else if (m3854i3(i13).contains(Integer.valueOf(i10)) && iM3851f3 < i11) {
                this.f3144T = iM3851f3;
                return i13;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: e3 */
    public final int m3850e3(int i10, int i11, int i12) {
        for (int i13 = i12 + 1; i13 < m4338e(); i13++) {
            int iM3853h3 = m3853h3(i13);
            int iM3851f3 = m3851f3(i13);
            if (iM3853h3 < 0 || iM3851f3 < 0) {
                break;
            }
            if (this.f3159s == 1) {
                if ((iM3853h3 == i10 && iM3851f3 > i11) || iM3853h3 > i10) {
                    this.f3143S = iM3853h3;
                    this.f3144T = iM3851f3;
                    return i13;
                }
            } else if (iM3851f3 > i11 && m3854i3(i13).contains(Integer.valueOf(i10))) {
                this.f3144T = iM3851f3;
                return i13;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: f3 */
    public final int m3851f3(int i10) {
        if (this.f3159s == 0) {
            RecyclerView recyclerView = this.f3367b;
            return m3860m3(recyclerView.f3234c, recyclerView.f3249j0, i10);
        }
        RecyclerView recyclerView2 = this.f3367b;
        return m3861n3(recyclerView2.f3234c, recyclerView2.f3249j0, i10);
    }

    /* JADX INFO: renamed from: g3 */
    public final Set<Integer> m3852g3(int i10) {
        return m3855j3(m3851f3(i10), i10);
    }

    /* JADX INFO: renamed from: h3 */
    public final int m3853h3(int i10) {
        if (this.f3159s == 1) {
            RecyclerView recyclerView = this.f3367b;
            return m3860m3(recyclerView.f3234c, recyclerView.f3249j0, i10);
        }
        RecyclerView recyclerView2 = this.f3367b;
        return m3861n3(recyclerView2.f3234c, recyclerView2.f3249j0, i10);
    }

    /* JADX INFO: renamed from: i3 */
    public final Set<Integer> m3854i3(int i10) {
        return m3855j3(m3853h3(i10), i10);
    }

    /* JADX INFO: renamed from: j3 */
    public final Set<Integer> m3855j3(int i10, int i11) {
        HashSet hashSet = new HashSet();
        RecyclerView recyclerView = this.f3367b;
        int iM3863o3 = m3863o3(recyclerView.f3234c, recyclerView.f3249j0, i11);
        for (int i12 = i10; i12 < i10 + iM3863o3; i12++) {
            hashSet.add(Integer.valueOf(i12));
        }
        return hashSet;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: k2 */
    public View mo3856k2(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0, boolean z10, boolean z11) {
        int i10;
        int iM4317O;
        int iM4317O2 = m4317O();
        int i11 = 1;
        if (z11) {
            iM4317O = m4317O() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = iM4317O2;
            iM4317O = 0;
        }
        int iM4135b = c0752c0.m4135b();
        m3916Y1();
        int iMo4759m = this.f3161u.mo4759m();
        int iMo4755i = this.f3161u.mo4755i();
        View view = null;
        View view2 = null;
        while (iM4317O != i10) {
            View viewM4316N = m4316N(iM4317O);
            int iM4356l0 = m4356l0(viewM4316N);
            if (iM4356l0 >= 0 && iM4356l0 < iM4135b && m3861n3(c0777x, c0752c0, iM4356l0) == 0) {
                if (((RecyclerView.C0771r) viewM4316N.getLayoutParams()).m4394d()) {
                    if (view2 == null) {
                        view2 = viewM4316N;
                    }
                } else {
                    if (this.f3161u.mo4753g(viewM4316N) < iMo4755i && this.f3161u.mo4750d(viewM4316N) >= iMo4759m) {
                        return viewM4316N;
                    }
                    if (view == null) {
                        view = viewM4316N;
                    }
                }
            }
            iM4317O += i11;
        }
        return view != null ? view : view2;
    }

    /* JADX INFO: renamed from: k3 */
    public int m3857k3(int i10, int i11) {
        if (this.f3159s != 1 || !m3938r2()) {
            int[] iArr = this.f3135K;
            return iArr[i11 + i10] - iArr[i10];
        }
        int[] iArr2 = this.f3135K;
        int i12 = this.f3134J;
        return iArr2[i12 - i10] - iArr2[(i12 - i10) - i11];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: l1 */
    public boolean mo3858l1(int i10, Bundle bundle) {
        RecyclerView.AbstractC0760g0 abstractC0760g0M4070m0;
        int iM3849d3;
        if (i10 != C13038p.a.f47753V.m49802b() || i10 == -1) {
            if (i10 != 16908343 || bundle == null) {
                return super.mo3858l1(i10, bundle);
            }
            int i11 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
            int i12 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
            if (i11 != -1 && i12 != -1) {
                int iMo4216e = this.f3367b.f3254m.mo4216e();
                int i13 = 0;
                while (true) {
                    if (i13 >= iMo4216e) {
                        i13 = -1;
                        break;
                    }
                    RecyclerView recyclerView = this.f3367b;
                    int iM3861n3 = m3861n3(recyclerView.f3234c, recyclerView.f3249j0, i13);
                    RecyclerView recyclerView2 = this.f3367b;
                    int iM3860m3 = m3860m3(recyclerView2.f3234c, recyclerView2.f3249j0, i13);
                    if (this.f3159s != 1) {
                        if (iM3861n3 == i11 && iM3860m3 == i12) {
                            break;
                        }
                        i13++;
                    } else {
                        if (iM3861n3 == i12 && iM3860m3 == i11) {
                            break;
                        }
                        i13++;
                    }
                }
                if (i13 > -1) {
                    m3894D2(i13, 0);
                    return true;
                }
            }
            return false;
        }
        View viewM3840Y2 = m3840Y2();
        if (viewM3840Y2 == null || bundle == null) {
            return false;
        }
        int i14 = bundle.getInt("android.view.accessibility.action.ARGUMENT_DIRECTION_INT", -1);
        if (!f3132U.contains(Integer.valueOf(i14)) || (abstractC0760g0M4070m0 = this.f3367b.m4070m0(viewM3840Y2)) == null) {
            return false;
        }
        int iM4193j = abstractC0760g0M4070m0.m4193j();
        int iM3853h3 = m3853h3(iM4193j);
        int iM3851f3 = m3851f3(iM4193j);
        if (iM3853h3 >= 0 && iM3851f3 >= 0) {
            if (m3865q3(iM4193j)) {
                this.f3143S = iM3853h3;
                this.f3144T = iM3851f3;
            }
            int i15 = this.f3143S;
            if (i15 == -1) {
                i15 = iM3853h3;
            }
            int i16 = this.f3144T;
            if (i16 != -1) {
                iM3851f3 = i16;
            }
            if (i14 == 17) {
                iM3849d3 = m3849d3(i15, iM3851f3, iM4193j);
            } else if (i14 == 33) {
                iM3849d3 = m3845b3(i15, iM3851f3, iM4193j);
            } else if (i14 == 66) {
                iM3849d3 = m3850e3(i15, iM3851f3, iM4193j);
            } else {
                if (i14 != 130) {
                    return false;
                }
                iM3849d3 = m3847c3(i15, iM3851f3, iM4193j);
            }
            if (iM3849d3 == -1 && this.f3159s == 0) {
                if (i14 == 17) {
                    iM3849d3 = m3843a3(iM3853h3);
                } else if (i14 == 66) {
                    iM3849d3 = m3842Z2(iM3853h3);
                }
            }
            if (iM3849d3 != -1) {
                mo3892C1(iM3849d3);
                this.f3142R = iM3849d3;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l3 */
    public int m3859l3() {
        return this.f3134J;
    }

    /* JADX INFO: renamed from: m3 */
    public final int m3860m3(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0, int i10) {
        if (!c0752c0.m4138e()) {
            return this.f3139O.m3882b(i10, this.f3134J);
        }
        int iM4441f = c0777x.m4441f(i10);
        if (iM4441f != -1) {
            return this.f3139O.m3882b(iM4441f, this.f3134J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i10);
        return 0;
    }

    /* JADX INFO: renamed from: n3 */
    public final int m3861n3(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0, int i10) {
        if (!c0752c0.m4138e()) {
            return this.f3139O.m3883c(i10, this.f3134J);
        }
        int i11 = this.f3138N.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iM4441f = c0777x.m4441f(i10);
        if (iM4441f != -1) {
            return this.f3139O.m3883c(iM4441f, this.f3134J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: o0 */
    public int mo3862o0(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0) {
        if (this.f3159s == 0) {
            return Math.min(this.f3134J, m4338e());
        }
        if (c0752c0.m4135b() < 1) {
            return 0;
        }
        return m3860m3(c0777x, c0752c0, c0752c0.m4135b() - 1) + 1;
    }

    /* JADX INFO: renamed from: o3 */
    public final int m3863o3(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0, int i10) {
        if (!c0752c0.m4138e()) {
            return this.f3139O.mo3878f(i10);
        }
        int i11 = this.f3137M.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iM4441f = c0777x.m4441f(i10);
        if (iM4441f != -1) {
            return this.f3139O.mo3878f(iM4441f);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 1;
    }

    /* JADX INFO: renamed from: p3 */
    public final void m3864p3(float f10, int i10) {
        m3828R2(Math.max(Math.round(f10 * this.f3134J), i10));
    }

    /* JADX INFO: renamed from: q3 */
    public final boolean m3865q3(int i10) {
        return (m3854i3(i10).contains(Integer.valueOf(this.f3143S)) && m3852g3(i10).contains(Integer.valueOf(this.f3144T))) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: r */
    public boolean mo3866r(RecyclerView.C0771r c0771r) {
        return c0771r instanceof C0741c;
    }

    /* JADX INFO: renamed from: r3 */
    public final void m3867r3(View view, int i10, boolean z10) {
        int iM4286P;
        int iM4286P2;
        C0741c c0741c = (C0741c) view.getLayoutParams();
        Rect rect = c0741c.f3391b;
        int i11 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c0741c).topMargin + ((ViewGroup.MarginLayoutParams) c0741c).bottomMargin;
        int i12 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c0741c).leftMargin + ((ViewGroup.MarginLayoutParams) c0741c).rightMargin;
        int iM3857k3 = m3857k3(c0741c.f3145e, c0741c.f3146f);
        if (this.f3159s == 1) {
            iM4286P2 = RecyclerView.AbstractC0770q.m4286P(iM3857k3, i10, i12, ((ViewGroup.MarginLayoutParams) c0741c).width, false);
            iM4286P = RecyclerView.AbstractC0770q.m4286P(this.f3161u.mo4760n(), m4336c0(), i11, ((ViewGroup.MarginLayoutParams) c0741c).height, true);
        } else {
            int iM4286P3 = RecyclerView.AbstractC0770q.m4286P(iM3857k3, i10, i11, ((ViewGroup.MarginLayoutParams) c0741c).height, false);
            int iM4286P4 = RecyclerView.AbstractC0770q.m4286P(this.f3161u.mo4760n(), m4372t0(), i12, ((ViewGroup.MarginLayoutParams) c0741c).width, true);
            iM4286P = iM4286P3;
            iM4286P2 = iM4286P4;
        }
        m3868s3(view, iM4286P2, iM4286P, z10);
    }

    /* JADX INFO: renamed from: s3 */
    public final void m3868s3(View view, int i10, int i11, boolean z10) {
        RecyclerView.C0771r c0771r = (RecyclerView.C0771r) view.getLayoutParams();
        if (z10 ? m4315M1(view, i10, i11, c0771r) : m4310K1(view, i10, i11, c0771r)) {
            view.measure(i10, i11);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: t2 */
    public void mo3869t2(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0, LinearLayoutManager.C0745c c0745c, LinearLayoutManager.C0744b c0744b) {
        int i10;
        int i11;
        int iM4349i0;
        int iM4354k0;
        int iMo4752f;
        int iMo4752f2;
        int i12;
        int iM4286P;
        int iM4286P2;
        View viewM3959d;
        int iMo4758l = this.f3161u.mo4758l();
        boolean z10 = iMo4758l != 1073741824;
        int i13 = m4317O() > 0 ? this.f3135K[this.f3134J] : 0;
        if (z10) {
            m3871u3();
        }
        boolean z11 = c0745c.f3180e == 1;
        int iM3861n3 = this.f3134J;
        if (!z11) {
            iM3861n3 = m3861n3(c0777x, c0752c0, c0745c.f3179d) + m3863o3(c0777x, c0752c0, c0745c.f3179d);
        }
        int i14 = 0;
        while (i14 < this.f3134J && c0745c.m3958c(c0752c0) && iM3861n3 > 0) {
            int i15 = c0745c.f3179d;
            int iM3863o3 = m3863o3(c0777x, c0752c0, i15);
            if (iM3863o3 > this.f3134J) {
                throw new IllegalArgumentException("Item at position " + i15 + " requires " + iM3863o3 + " spans but GridLayoutManager has only " + this.f3134J + " spans.");
            }
            iM3861n3 -= iM3863o3;
            if (iM3861n3 < 0 || (viewM3959d = c0745c.m3959d(c0777x)) == null) {
                break;
            }
            this.f3136L[i14] = viewM3959d;
            i14++;
        }
        if (i14 == 0) {
            c0744b.f3173b = true;
            return;
        }
        m3824P2(c0777x, c0752c0, i14, z11);
        float f10 = 0.0f;
        int i16 = 0;
        for (int i17 = 0; i17 < i14; i17++) {
            View view = this.f3136L[i17];
            if (c0745c.f3187l == null) {
                if (z11) {
                    m4348i(view);
                } else {
                    m4350j(view, 0);
                }
            } else if (z11) {
                m4343g(view);
            } else {
                m4346h(view, 0);
            }
            m4362o(view, this.f3140P);
            m3867r3(view, iMo4758l, false);
            int iMo4751e = this.f3161u.mo4751e(view);
            if (iMo4751e > i16) {
                i16 = iMo4751e;
            }
            float fMo4752f = (this.f3161u.mo4752f(view) * 1.0f) / ((C0741c) view.getLayoutParams()).f3146f;
            if (fMo4752f > f10) {
                f10 = fMo4752f;
            }
        }
        if (z10) {
            m3864p3(f10, i13);
            i16 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                View view2 = this.f3136L[i18];
                m3867r3(view2, 1073741824, true);
                int iMo4751e2 = this.f3161u.mo4751e(view2);
                if (iMo4751e2 > i16) {
                    i16 = iMo4751e2;
                }
            }
        }
        for (int i19 = 0; i19 < i14; i19++) {
            View view3 = this.f3136L[i19];
            if (this.f3161u.mo4751e(view3) != i16) {
                C0741c c0741c = (C0741c) view3.getLayoutParams();
                Rect rect = c0741c.f3391b;
                int i20 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c0741c).topMargin + ((ViewGroup.MarginLayoutParams) c0741c).bottomMargin;
                int i21 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c0741c).leftMargin + ((ViewGroup.MarginLayoutParams) c0741c).rightMargin;
                int iM3857k3 = m3857k3(c0741c.f3145e, c0741c.f3146f);
                if (this.f3159s == 1) {
                    iM4286P2 = RecyclerView.AbstractC0770q.m4286P(iM3857k3, 1073741824, i21, ((ViewGroup.MarginLayoutParams) c0741c).width, false);
                    iM4286P = View.MeasureSpec.makeMeasureSpec(i16 - i20, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - i21, 1073741824);
                    iM4286P = RecyclerView.AbstractC0770q.m4286P(iM3857k3, 1073741824, i20, ((ViewGroup.MarginLayoutParams) c0741c).height, false);
                    iM4286P2 = iMakeMeasureSpec;
                }
                m3868s3(view3, iM4286P2, iM4286P, true);
            }
        }
        c0744b.f3172a = i16;
        if (this.f3159s == 1) {
            if (c0745c.f3181f == -1) {
                iMo4752f2 = c0745c.f3177b;
                i12 = iMo4752f2 - i16;
            } else {
                i12 = c0745c.f3177b;
                iMo4752f2 = i12 + i16;
            }
            iM4354k0 = i12;
            iMo4752f = 0;
            iM4349i0 = 0;
        } else {
            if (c0745c.f3181f == -1) {
                i11 = c0745c.f3177b;
                i10 = i11 - i16;
            } else {
                i10 = c0745c.f3177b;
                i11 = i10 + i16;
            }
            iM4349i0 = i10;
            iM4354k0 = 0;
            iMo4752f = i11;
            iMo4752f2 = 0;
        }
        for (int i22 = 0; i22 < i14; i22++) {
            View view4 = this.f3136L[i22];
            C0741c c0741c2 = (C0741c) view4.getLayoutParams();
            if (this.f3159s != 1) {
                iM4354k0 = this.f3135K[c0741c2.f3145e] + m4354k0();
                iMo4752f2 = this.f3161u.mo4752f(view4) + iM4354k0;
            } else if (m3938r2()) {
                iMo4752f = m4349i0() + this.f3135K[this.f3134J - c0741c2.f3145e];
                iM4349i0 = iMo4752f - this.f3161u.mo4752f(view4);
            } else {
                iM4349i0 = this.f3135K[c0741c2.f3145e] + m4349i0();
                iMo4752f = this.f3161u.mo4752f(view4) + iM4349i0;
            }
            int i23 = iMo4752f2;
            int i24 = iM4354k0;
            int i25 = iMo4752f;
            int i26 = iM4349i0;
            m4296E0(view4, i26, i24, i25, i23);
            iMo4752f2 = i23;
            iM4349i0 = i26;
            iMo4752f = i25;
            iM4354k0 = i24;
            if (c0741c2.m4394d() || c0741c2.m4393c()) {
                c0744b.f3174c = true;
            }
            c0744b.f3175d = view4.hasFocusable() | c0744b.f3175d;
        }
        Arrays.fill(this.f3136L, (Object) null);
    }

    /* JADX INFO: renamed from: t3 */
    public void m3870t3(int i10) {
        if (i10 == this.f3134J) {
            return;
        }
        this.f3133I = true;
        if (i10 >= 1) {
            this.f3134J = i10;
            this.f3139O.m3886h();
            m4382y1();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i10);
        }
    }

    /* JADX INFO: renamed from: u3 */
    public final void m3871u3() {
        int iM4335b0;
        int iM4354k0;
        if (m3937q2() == 1) {
            iM4335b0 = m4370s0() - m4351j0();
            iM4354k0 = m4349i0();
        } else {
            iM4335b0 = m4335b0() - m4347h0();
            iM4354k0 = m4354k0();
        }
        m3828R2(iM4335b0 - iM4354k0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: v2 */
    public void mo3872v2(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0, LinearLayoutManager.C0743a c0743a, int i10) {
        super.mo3872v2(c0777x, c0752c0, c0743a, i10);
        m3871u3();
        if (c0752c0.m4135b() > 0 && !c0752c0.m4138e()) {
            m3836W2(c0777x, c0752c0, c0743a, i10);
        }
        m3838X2();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: w */
    public int mo3873w(RecyclerView.C0752c0 c0752c0) {
        return this.f3141Q ? m3833U2(c0752c0) : super.mo3873w(c0752c0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: x */
    public int mo3874x(RecyclerView.C0752c0 c0752c0) {
        return this.f3141Q ? m3834V2(c0752c0) : super.mo3874x(c0752c0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: z */
    public int mo3875z(RecyclerView.C0752c0 c0752c0) {
        return this.f3141Q ? m3833U2(c0752c0) : super.mo3875z(c0752c0);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GridLayoutManager$c */
    public static class C0741c extends RecyclerView.C0771r {

        /* JADX INFO: renamed from: e */
        public int f3145e;

        /* JADX INFO: renamed from: f */
        public int f3146f;

        public C0741c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3145e = -1;
            this.f3146f = 0;
        }

        /* JADX INFO: renamed from: f */
        public int m3879f() {
            return this.f3145e;
        }

        /* JADX INFO: renamed from: g */
        public int m3880g() {
            return this.f3146f;
        }

        public C0741c(int i10, int i11) {
            super(i10, i11);
            this.f3145e = -1;
            this.f3146f = 0;
        }

        public C0741c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3145e = -1;
            this.f3146f = 0;
        }

        public C0741c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3145e = -1;
            this.f3146f = 0;
        }
    }

    public GridLayoutManager(Context context, int i10) {
        super(context);
        this.f3133I = false;
        this.f3134J = -1;
        this.f3137M = new SparseIntArray();
        this.f3138N = new SparseIntArray();
        this.f3139O = new C0740b();
        this.f3140P = new Rect();
        this.f3142R = -1;
        this.f3143S = -1;
        this.f3144T = -1;
        m3870t3(i10);
    }

    public GridLayoutManager(Context context, int i10, int i11, boolean z10) {
        super(context, i11, z10);
        this.f3133I = false;
        this.f3134J = -1;
        this.f3137M = new SparseIntArray();
        this.f3138N = new SparseIntArray();
        this.f3139O = new C0740b();
        this.f3140P = new Rect();
        this.f3142R = -1;
        this.f3143S = -1;
        this.f3144T = -1;
        m3870t3(i10);
    }
}
