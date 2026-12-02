package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.core.graphics.C0339c;
import androidx.recyclerview.widget.C0797l;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p217jc.C6835d;
import p217jc.C6842k;
import p245kc.C7098a;
import p416rc.AbstractC10658e;
import p416rc.AbstractC10659f;
import p416rc.C10661h;
import p416rc.InterfaceC10655b;
import p416rc.InterfaceC10660g;
import p435s2.C10875a;
import p549x2.C12778g;

/* JADX INFO: loaded from: classes2.dex */
public class CarouselLayoutManager extends RecyclerView.AbstractC0770q implements InterfaceC10655b, RecyclerView.AbstractC0750b0.b {

    /* JADX INFO: renamed from: A */
    public int f9925A;

    /* JADX INFO: renamed from: B */
    public Map<Integer, C2642b> f9926B;

    /* JADX INFO: renamed from: C */
    public AbstractC10658e f9927C;

    /* JADX INFO: renamed from: D */
    public final View.OnLayoutChangeListener f9928D;

    /* JADX INFO: renamed from: E */
    public int f9929E;

    /* JADX INFO: renamed from: F */
    public int f9930F;

    /* JADX INFO: renamed from: G */
    public int f9931G;

    /* JADX INFO: renamed from: s */
    public int f9932s;

    /* JADX INFO: renamed from: t */
    public int f9933t;

    /* JADX INFO: renamed from: u */
    public int f9934u;

    /* JADX INFO: renamed from: v */
    public boolean f9935v;

    /* JADX INFO: renamed from: w */
    public final C2639c f9936w;

    /* JADX INFO: renamed from: x */
    @NonNull
    public AbstractC10659f f9937x;

    /* JADX INFO: renamed from: y */
    public C2643c f9938y;

    /* JADX INFO: renamed from: z */
    public C2642b f9939z;

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$a */
    public class C2637a extends C0797l {
        public C2637a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0750b0
        /* JADX INFO: renamed from: a */
        public PointF mo4111a(int i10) {
            return CarouselLayoutManager.this.mo3920c(i10);
        }

        @Override // androidx.recyclerview.widget.C0797l
        /* JADX INFO: renamed from: t */
        public int mo4734t(View view, int i10) {
            if (CarouselLayoutManager.this.f9938y == null || !CarouselLayoutManager.this.mo12660f()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.m12663h2(carouselLayoutManager.m4356l0(view));
        }

        @Override // androidx.recyclerview.widget.C0797l
        /* JADX INFO: renamed from: u */
        public int mo4735u(View view, int i10) {
            if (CarouselLayoutManager.this.f9938y == null || CarouselLayoutManager.this.mo12660f()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.m12663h2(carouselLayoutManager.m4356l0(view));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$b */
    public static final class C2638b {

        /* JADX INFO: renamed from: a */
        public final View f9941a;

        /* JADX INFO: renamed from: b */
        public final float f9942b;

        /* JADX INFO: renamed from: c */
        public final float f9943c;

        /* JADX INFO: renamed from: d */
        public final C2640d f9944d;

        public C2638b(View view, float f10, float f11, C2640d c2640d) {
            this.f9941a = view;
            this.f9942b = f10;
            this.f9943c = f11;
            this.f9944d = c2640d;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$c */
    public static class C2639c extends RecyclerView.AbstractC0769p {

        /* JADX INFO: renamed from: a */
        public final Paint f9945a;

        /* JADX INFO: renamed from: b */
        public List<C2642b.c> f9946b;

        public C2639c() {
            Paint paint = new Paint();
            this.f9945a = paint;
            this.f9946b = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0769p
        /* JADX INFO: renamed from: i */
        public void mo4284i(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.C0752c0 c0752c0) {
            super.mo4284i(canvas, recyclerView, c0752c0);
            this.f9945a.setStrokeWidth(recyclerView.getResources().getDimension(C6835d.f26397n));
            for (C2642b.c cVar : this.f9946b) {
                this.f9945a.setColor(C0339c.m1915c(-65281, -16776961, cVar.f9964c));
                if (((CarouselLayoutManager) recyclerView.getLayoutManager()).mo12660f()) {
                    canvas.drawLine(cVar.f9963b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m12628B2(), cVar.f9963b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m12676w2(), this.f9945a);
                } else {
                    canvas.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).m12678y2(), cVar.f9963b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m12679z2(), cVar.f9963b, this.f9945a);
                }
            }
        }

        /* JADX INFO: renamed from: j */
        public void m12680j(List<C2642b.c> list) {
            this.f9946b = Collections.unmodifiableList(list);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$d */
    public static class C2640d {

        /* JADX INFO: renamed from: a */
        public final C2642b.c f9947a;

        /* JADX INFO: renamed from: b */
        public final C2642b.c f9948b;

        public C2640d(C2642b.c cVar, C2642b.c cVar2) {
            C12778g.m48581a(cVar.f9962a <= cVar2.f9962a);
            this.f9947a = cVar;
            this.f9948b = cVar2;
        }
    }

    public CarouselLayoutManager() {
        this(new C10661h());
    }

    /* JADX INFO: renamed from: F2 */
    public static C2640d m12616F2(List<C2642b.c> list, float f10, boolean z10) {
        float f11 = Float.MAX_VALUE;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        float f12 = -3.4028235E38f;
        float f13 = Float.MAX_VALUE;
        float f14 = Float.MAX_VALUE;
        for (int i14 = 0; i14 < list.size(); i14++) {
            C2642b.c cVar = list.get(i14);
            float f15 = z10 ? cVar.f9963b : cVar.f9962a;
            float fAbs = Math.abs(f15 - f10);
            if (f15 <= f10 && fAbs <= f11) {
                i10 = i14;
                f11 = fAbs;
            }
            if (f15 > f10 && fAbs <= f13) {
                i12 = i14;
                f13 = fAbs;
            }
            if (f15 <= f14) {
                i11 = i14;
                f14 = f15;
            }
            if (f15 > f12) {
                i13 = i14;
                f12 = f15;
            }
        }
        if (i10 == -1) {
            i10 = i11;
        }
        if (i12 == -1) {
            i12 = i13;
        }
        return new C2640d(list.get(i10), list.get(i12));
    }

    /* JADX INFO: renamed from: P2 */
    private int m12617P2(int i10, RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0) {
        if (m4317O() == 0 || i10 == 0) {
            return 0;
        }
        if (this.f9938y == null) {
            m12638M2(c0777x);
        }
        int iM12625i2 = m12625i2(i10, this.f9932s, this.f9933t, this.f9934u);
        this.f9932s += iM12625i2;
        m12647W2(this.f9938y);
        float fM12698f = this.f9939z.m12698f() / 2.0f;
        float fM12661f2 = m12661f2(m4356l0(m4316N(0)));
        Rect rect = new Rect();
        float f10 = m12632G2() ? this.f9939z.m12700h().f9963b : this.f9939z.m12693a().f9963b;
        float f11 = Float.MAX_VALUE;
        for (int i11 = 0; i11 < m4317O(); i11++) {
            View viewM4316N = m4316N(i11);
            float fAbs = Math.abs(f10 - m12637L2(viewM4316N, fM12661f2, fM12698f, rect));
            if (viewM4316N != null && fAbs < f11) {
                this.f9930F = m4356l0(viewM4316N);
                f11 = fAbs;
            }
            fM12661f2 = m12651Z1(fM12661f2, this.f9939z.m12698f());
        }
        m12665l2(c0777x, c0752c0);
        return iM12625i2;
    }

    /* JADX INFO: renamed from: S1 */
    public static /* synthetic */ void m12619S1(final CarouselLayoutManager carouselLayoutManager, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        carouselLayoutManager.getClass();
        if (i10 == i14 && i11 == i15 && i12 == i16 && i13 == i17) {
            return;
        }
        view.post(new Runnable() { // from class: rc.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f39665a.m12639N2();
            }
        });
    }

    /* JADX INFO: renamed from: i2 */
    public static int m12625i2(int i10, int i11, int i12, int i13) {
        int i14 = i11 + i10;
        if (i14 < i12) {
            return i12 - i11;
        }
        return i14 > i13 ? i13 - i11 : i10;
    }

    /* JADX INFO: renamed from: k2 */
    private int m12626k2(int i10) {
        int iM12675v2 = m12675v2();
        if (i10 == 1) {
            return -1;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 17) {
            if (iM12675v2 == 0) {
                return m12632G2() ? 1 : -1;
            }
            return Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return iM12675v2 == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 66) {
            if (iM12675v2 == 0) {
                return m12632G2() ? -1 : 1;
            }
            return Integer.MIN_VALUE;
        }
        if (i10 == 130) {
            return iM12675v2 == 1 ? 1 : Integer.MIN_VALUE;
        }
        Log.d("CarouselLayoutManager", "Unknown focus request:" + i10);
        return Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: A */
    public int mo3815A(@NonNull RecyclerView.C0752c0 c0752c0) {
        return this.f9934u - this.f9933t;
    }

    /* JADX INFO: renamed from: A2 */
    public final int m12627A2() {
        return this.f9927C.mo42046k();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: B1 */
    public int mo3816B1(int i10, RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0) {
        if (mo3934p()) {
            return m12617P2(i10, c0777x, c0752c0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: B2 */
    public final int m12628B2() {
        return this.f9927C.mo42047l();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: C1 */
    public void mo3892C1(int i10) {
        this.f9930F = i10;
        if (this.f9938y == null) {
            return;
        }
        this.f9932s = m12630D2(i10, m12671r2(i10));
        this.f9925A = C10875a.m42897c(i10, 0, Math.max(0, m4338e() - 1));
        m12647W2(this.f9938y);
        m4382y1();
    }

    /* JADX INFO: renamed from: C2 */
    public final int m12629C2() {
        if (m4322R() || !this.f9937x.m42058f()) {
            return 0;
        }
        return m12675v2() == 1 ? m4347h0() : m4351j0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: D1 */
    public int mo3817D1(int i10, RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0) {
        if (mo3936q()) {
            return m12617P2(i10, c0777x, c0752c0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: D2 */
    public final int m12630D2(int i10, C2642b c2642b) {
        return m12632G2() ? (int) (((m12668o2() - c2642b.m12700h().f9962a) - (i10 * c2642b.m12698f())) - (c2642b.m12698f() / 2.0f)) : (int) (((i10 * c2642b.m12698f()) - c2642b.m12693a().f9962a) + (c2642b.m12698f() / 2.0f));
    }

    /* JADX INFO: renamed from: E2 */
    public final int m12631E2(int i10, @NonNull C2642b c2642b) {
        int i11 = Integer.MAX_VALUE;
        for (C2642b.c cVar : c2642b.m12697e()) {
            float fM12698f = (i10 * c2642b.m12698f()) + (c2642b.m12698f() / 2.0f);
            int iM12668o2 = (m12632G2() ? (int) ((m12668o2() - cVar.f9962a) - fM12698f) : (int) (fM12698f - cVar.f9962a)) - this.f9932s;
            if (Math.abs(i11) > Math.abs(iM12668o2)) {
                i11 = iM12668o2;
            }
        }
        return i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: F0 */
    public void mo4299F0(@NonNull View view, int i10, int i11) {
        if (!(view instanceof InterfaceC10660g)) {
            throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        }
        RecyclerView.C0771r c0771r = (RecyclerView.C0771r) view.getLayoutParams();
        Rect rect = new Rect();
        m4362o(view, rect);
        int i12 = i10 + rect.left + rect.right;
        int i13 = i11 + rect.top + rect.bottom;
        C2643c c2643c = this.f9938y;
        float fM12698f = (c2643c == null || this.f9927C.f39666a != 0) ? ((ViewGroup.MarginLayoutParams) c0771r).width : c2643c.m12732g().m12698f();
        C2643c c2643c2 = this.f9938y;
        view.measure(RecyclerView.AbstractC0770q.m4286P(m4370s0(), m4372t0(), m4349i0() + m4351j0() + ((ViewGroup.MarginLayoutParams) c0771r).leftMargin + ((ViewGroup.MarginLayoutParams) c0771r).rightMargin + i12, (int) fM12698f, mo3934p()), RecyclerView.AbstractC0770q.m4286P(m4335b0(), m4336c0(), m4354k0() + m4347h0() + ((ViewGroup.MarginLayoutParams) c0771r).topMargin + ((ViewGroup.MarginLayoutParams) c0771r).bottomMargin + i13, (int) ((c2643c2 == null || this.f9927C.f39666a != 1) ? ((ViewGroup.MarginLayoutParams) c0771r).height : c2643c2.m12732g().m12698f()), mo3936q()));
    }

    /* JADX INFO: renamed from: G2 */
    public boolean m12632G2() {
        return mo12660f() && m4337d0() == 1;
    }

    /* JADX INFO: renamed from: H2 */
    public final boolean m12633H2(float f10, C2640d c2640d) {
        float fM12653a2 = m12653a2(f10, m12673t2(f10, c2640d) / 2.0f);
        if (m12632G2()) {
            return fM12653a2 < 0.0f;
        }
        return fM12653a2 > ((float) m12668o2());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: I */
    public RecyclerView.C0771r mo3820I() {
        return new RecyclerView.C0771r(-2, -2);
    }

    /* JADX INFO: renamed from: I2 */
    public final boolean m12634I2(float f10, C2640d c2640d) {
        float fM12651Z1 = m12651Z1(f10, m12673t2(f10, c2640d) / 2.0f);
        if (m12632G2()) {
            return fM12651Z1 > ((float) m12668o2());
        }
        return fM12651Z1 < 0.0f;
    }

    /* JADX INFO: renamed from: J2 */
    public final void m12635J2() {
        if (this.f9935v && Log.isLoggable("CarouselLayoutManager", 3)) {
            Log.d("CarouselLayoutManager", "internal representation of views on the screen");
            for (int i10 = 0; i10 < m4317O(); i10++) {
                View viewM4316N = m4316N(i10);
                Log.d("CarouselLayoutManager", "item position " + m4356l0(viewM4316N) + ", center:" + m12669p2(viewM4316N) + ", child index:" + i10);
            }
            Log.d("CarouselLayoutManager", "==============");
        }
    }

    /* JADX INFO: renamed from: K2 */
    public final C2638b m12636K2(RecyclerView.C0777x c0777x, float f10, int i10) {
        View viewM4450o = c0777x.m4450o(i10);
        mo4299F0(viewM4450o, 0, 0);
        float fM12651Z1 = m12651Z1(f10, this.f9939z.m12698f() / 2.0f);
        C2640d c2640dM12616F2 = m12616F2(this.f9939z.m12699g(), fM12651Z1, false);
        return new C2638b(viewM4450o, fM12651Z1, m12659e2(viewM4450o, fM12651Z1, c2640dM12616F2), c2640dM12616F2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: L0 */
    public void mo4312L0(RecyclerView recyclerView) {
        super.mo4312L0(recyclerView);
        this.f9937x.m42057e(recyclerView.getContext());
        m12639N2();
        recyclerView.addOnLayoutChangeListener(this.f9928D);
    }

    /* JADX INFO: renamed from: L2 */
    public final float m12637L2(View view, float f10, float f11, Rect rect) {
        float fM12651Z1 = m12651Z1(f10, f11);
        C2640d c2640dM12616F2 = m12616F2(this.f9939z.m12699g(), fM12651Z1, false);
        float fM12659e2 = m12659e2(view, fM12651Z1, c2640dM12616F2);
        super.mo4326U(view, rect);
        m12646V2(view, fM12651Z1, c2640dM12616F2);
        this.f9927C.mo42050o(view, rect, f11, fM12659e2);
        return fM12659e2;
    }

    /* JADX INFO: renamed from: M2 */
    public final void m12638M2(RecyclerView.C0777x c0777x) {
        View viewM4450o = c0777x.m4450o(0);
        mo4299F0(viewM4450o, 0, 0);
        C2642b c2642bMo42059g = this.f9937x.mo42059g(this, viewM4450o);
        if (m12632G2()) {
            c2642bMo42059g = C2642b.m12692n(c2642bMo42059g, m12668o2());
        }
        this.f9938y = C2643c.m12720f(this, c2642bMo42059g, m12670q2(), m12672s2(), m12629C2());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: N0 */
    public void mo3905N0(RecyclerView recyclerView, RecyclerView.C0777x c0777x) {
        super.mo3905N0(recyclerView, c0777x);
        recyclerView.removeOnLayoutChangeListener(this.f9928D);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: N1 */
    public void mo3906N1(RecyclerView recyclerView, RecyclerView.C0752c0 c0752c0, int i10) {
        C2637a c2637a = new C2637a(recyclerView.getContext());
        c2637a.m4126p(i10);
        m4318O1(c2637a);
    }

    /* JADX INFO: renamed from: N2 */
    public final void m12639N2() {
        this.f9938y = null;
        m4382y1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: O0 */
    public View mo3823O0(@NonNull View view, int i10, @NonNull RecyclerView.C0777x c0777x, @NonNull RecyclerView.C0752c0 c0752c0) {
        int iM12626k2;
        if (m4317O() == 0 || (iM12626k2 = m12626k2(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        if (iM12626k2 == -1) {
            if (m4356l0(view) == 0) {
                return null;
            }
            m12655b2(c0777x, m4356l0(m4316N(0)) - 1, 0);
            return m12667n2();
        }
        if (m4356l0(view) == m4338e() - 1) {
            return null;
        }
        m12655b2(c0777x, m4356l0(m4316N(m4317O() - 1)) + 1, -1);
        return m12666m2();
    }

    /* JADX INFO: renamed from: O2 */
    public final void m12640O2(RecyclerView.C0777x c0777x) {
        while (m4317O() > 0) {
            View viewM4316N = m4316N(0);
            float fM12669p2 = m12669p2(viewM4316N);
            if (!m12634I2(fM12669p2, m12616F2(this.f9939z.m12699g(), fM12669p2, true))) {
                break;
            } else {
                m4369r1(viewM4316N, c0777x);
            }
        }
        while (m4317O() - 1 >= 0) {
            View viewM4316N2 = m4316N(m4317O() - 1);
            float fM12669p3 = m12669p2(viewM4316N2);
            if (!m12633H2(fM12669p3, m12616F2(this.f9939z.m12699g(), fM12669p3, true))) {
                return;
            } else {
                m4369r1(viewM4316N2, c0777x);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: P0 */
    public void mo3909P0(@NonNull AccessibilityEvent accessibilityEvent) {
        super.mo3909P0(accessibilityEvent);
        if (m4317O() > 0) {
            accessibilityEvent.setFromIndex(m4356l0(m4316N(0)));
            accessibilityEvent.setToIndex(m4356l0(m4316N(m4317O() - 1)));
        }
    }

    /* JADX INFO: renamed from: Q2 */
    public final void m12641Q2(RecyclerView recyclerView, int i10) {
        if (mo12660f()) {
            recyclerView.scrollBy(i10, 0);
        } else {
            recyclerView.scrollBy(0, i10);
        }
    }

    /* JADX INFO: renamed from: R2 */
    public void m12642R2(int i10) {
        this.f9931G = i10;
        m12639N2();
    }

    /* JADX INFO: renamed from: S2 */
    public final void m12643S2(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6842k.f26888l0);
            m12642R2(typedArrayObtainStyledAttributes.getInt(C6842k.f26897m0, 0));
            m12645U2(typedArrayObtainStyledAttributes.getInt(C6842k.f26811c5, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: T2 */
    public void m12644T2(@NonNull AbstractC10659f abstractC10659f) {
        this.f9937x = abstractC10659f;
        m12639N2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: U */
    public void mo4326U(@NonNull View view, @NonNull Rect rect) {
        super.mo4326U(view, rect);
        float fCenterY = rect.centerY();
        if (mo12660f()) {
            fCenterY = rect.centerX();
        }
        float fM12673t2 = m12673t2(fCenterY, m12616F2(this.f9939z.m12699g(), fCenterY, true));
        float fWidth = mo12660f() ? (rect.width() - fM12673t2) / 2.0f : 0.0f;
        float fHeight = mo12660f() ? 0.0f : (rect.height() - fM12673t2) / 2.0f;
        rect.set((int) (rect.left + fWidth), (int) (rect.top + fHeight), (int) (rect.right - fWidth), (int) (rect.bottom - fHeight));
    }

    /* JADX INFO: renamed from: U2 */
    public void m12645U2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i10);
        }
        mo3931l(null);
        AbstractC10658e abstractC10658e = this.f9927C;
        if (abstractC10658e == null || i10 != abstractC10658e.f39666a) {
            this.f9927C = AbstractC10658e.m42037c(this, i10);
            m12639N2();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: V2 */
    public final void m12646V2(View view, float f10, C2640d c2640d) {
        if (view instanceof InterfaceC10660g) {
            C2642b.c cVar = c2640d.f9947a;
            float f11 = cVar.f9964c;
            C2642b.c cVar2 = c2640d.f9948b;
            float fM29606b = C7098a.m29606b(f11, cVar2.f9964c, cVar.f9962a, cVar2.f9962a, f10);
            float height = view.getHeight();
            float width = view.getWidth();
            RectF rectFMo42041f = this.f9927C.mo42041f(height, width, C7098a.m29606b(0.0f, height / 2.0f, 0.0f, 1.0f, fM29606b), C7098a.m29606b(0.0f, width / 2.0f, 0.0f, 1.0f, fM29606b));
            float fM12659e2 = m12659e2(view, f10, c2640d);
            RectF rectF = new RectF(fM12659e2 - (rectFMo42041f.width() / 2.0f), fM12659e2 - (rectFMo42041f.height() / 2.0f), fM12659e2 + (rectFMo42041f.width() / 2.0f), (rectFMo42041f.height() / 2.0f) + fM12659e2);
            RectF rectF2 = new RectF(m12678y2(), m12628B2(), m12679z2(), m12676w2());
            if (this.f9937x.m42058f()) {
                this.f9927C.mo42039a(rectFMo42041f, rectF, rectF2);
            }
            this.f9927C.mo42049n(rectFMo42041f, rectF, rectF2);
            ((InterfaceC10660g) view).m42061a(rectFMo42041f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: W0 */
    public void mo3835W0(@NonNull RecyclerView recyclerView, int i10, int i11) {
        super.mo3835W0(recyclerView, i10, i11);
        m12648X2();
    }

    /* JADX INFO: renamed from: W2 */
    public final void m12647W2(@NonNull C2643c c2643c) {
        int i10 = this.f9934u;
        int i11 = this.f9933t;
        if (i10 <= i11) {
            this.f9939z = m12632G2() ? c2643c.m12733h() : c2643c.m12737l();
        } else {
            this.f9939z = c2643c.m12735j(this.f9932s, i11, i10);
        }
        this.f9936w.m12680j(this.f9939z.m12699g());
    }

    /* JADX INFO: renamed from: X2 */
    public final void m12648X2() {
        int iM4338e = m4338e();
        int i10 = this.f9929E;
        if (iM4338e == i10 || this.f9938y == null) {
            return;
        }
        if (this.f9937x.mo42060h(this, i10)) {
            m12639N2();
        }
        this.f9929E = iM4338e;
    }

    /* JADX INFO: renamed from: Y1 */
    public final void m12649Y1(View view, int i10, C2638b c2638b) {
        float fM12698f = this.f9939z.m12698f() / 2.0f;
        m4350j(view, i10);
        float f10 = c2638b.f9943c;
        this.f9927C.mo42048m(view, (int) (f10 - fM12698f), (int) (f10 + fM12698f));
        m12646V2(view, c2638b.f9942b, c2638b.f9944d);
    }

    /* JADX INFO: renamed from: Y2 */
    public final void m12650Y2() {
        if (!this.f9935v || m4317O() < 1) {
            return;
        }
        int i10 = 0;
        while (i10 < m4317O() - 1) {
            int iM4356l0 = m4356l0(m4316N(i10));
            int i11 = i10 + 1;
            int iM4356l1 = m4356l0(m4316N(i11));
            if (iM4356l0 > iM4356l1) {
                m12635J2();
                throw new IllegalStateException("Detected invalid child order. Child at index [" + i10 + "] had adapter position [" + iM4356l0 + "] and child at index [" + i11 + "] had adapter position [" + iM4356l1 + "].");
            }
            i10 = i11;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: Z0 */
    public void mo3841Z0(@NonNull RecyclerView recyclerView, int i10, int i11) {
        super.mo3841Z0(recyclerView, i10, i11);
        m12648X2();
    }

    /* JADX INFO: renamed from: Z1 */
    public final float m12651Z1(float f10, float f11) {
        return m12632G2() ? f10 - f11 : f10 + f11;
    }

    @Override // p416rc.InterfaceC10655b
    /* JADX INFO: renamed from: a */
    public int mo12652a() {
        return m4370s0();
    }

    /* JADX INFO: renamed from: a2 */
    public final float m12653a2(float f10, float f11) {
        return m12632G2() ? f10 + f11 : f10 - f11;
    }

    @Override // p416rc.InterfaceC10655b
    /* JADX INFO: renamed from: b */
    public int mo12654b() {
        return m4335b0();
    }

    /* JADX INFO: renamed from: b2 */
    public final void m12655b2(@NonNull RecyclerView.C0777x c0777x, int i10, int i11) {
        if (i10 < 0 || i10 >= m4338e()) {
            return;
        }
        C2638b c2638bM12636K2 = m12636K2(c0777x, m12661f2(i10), i10);
        m12649Y1(c2638bM12636K2.f9941a, i11, c2638bM12636K2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0750b0.b
    /* JADX INFO: renamed from: c */
    public PointF mo3920c(int i10) {
        if (this.f9938y == null) {
            return null;
        }
        int iM12674u2 = m12674u2(i10, m12671r2(i10));
        return mo12660f() ? new PointF(iM12674u2, 0.0f) : new PointF(0.0f, iM12674u2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: c1 */
    public void mo3846c1(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0) {
        if (c0752c0.m4135b() <= 0 || m12668o2() <= 0.0f) {
            m4365p1(c0777x);
            this.f9925A = 0;
            return;
        }
        boolean zM12632G2 = m12632G2();
        boolean z10 = this.f9938y == null;
        if (z10) {
            m12638M2(c0777x);
        }
        int iM12664j2 = m12664j2(this.f9938y);
        int iM12662g2 = m12662g2(c0752c0, this.f9938y);
        this.f9933t = zM12632G2 ? iM12662g2 : iM12664j2;
        if (zM12632G2) {
            iM12662g2 = iM12664j2;
        }
        this.f9934u = iM12662g2;
        if (z10) {
            this.f9932s = iM12664j2;
            this.f9926B = this.f9938y.m12734i(m4338e(), this.f9933t, this.f9934u, m12632G2());
            int i10 = this.f9930F;
            if (i10 != -1) {
                this.f9932s = m12630D2(i10, m12671r2(i10));
            }
        }
        int i11 = this.f9932s;
        this.f9932s = i11 + m12625i2(0, i11, this.f9933t, this.f9934u);
        this.f9925A = C10875a.m42897c(this.f9925A, 0, c0752c0.m4135b());
        m12647W2(this.f9938y);
        m4290B(c0777x);
        m12665l2(c0777x, c0752c0);
        this.f9929E = m4338e();
    }

    /* JADX INFO: renamed from: c2 */
    public final void m12656c2(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0, int i10) {
        float fM12661f2 = m12661f2(i10);
        while (i10 < c0752c0.m4135b()) {
            C2638b c2638bM12636K2 = m12636K2(c0777x, fM12661f2, i10);
            if (m12633H2(c2638bM12636K2.f9943c, c2638bM12636K2.f9944d)) {
                return;
            }
            fM12661f2 = m12651Z1(fM12661f2, this.f9939z.m12698f());
            if (!m12634I2(c2638bM12636K2.f9943c, c2638bM12636K2.f9944d)) {
                m12649Y1(c2638bM12636K2.f9941a, -1, c2638bM12636K2);
            }
            i10++;
        }
    }

    @Override // p416rc.InterfaceC10655b
    /* JADX INFO: renamed from: d */
    public int mo12657d() {
        return this.f9931G;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: d1 */
    public void mo3848d1(RecyclerView.C0752c0 c0752c0) {
        super.mo3848d1(c0752c0);
        if (m4317O() == 0) {
            this.f9925A = 0;
        } else {
            this.f9925A = m4356l0(m4316N(0));
        }
        m12650Y2();
    }

    /* JADX INFO: renamed from: d2 */
    public final void m12658d2(RecyclerView.C0777x c0777x, int i10) {
        float fM12661f2 = m12661f2(i10);
        while (i10 >= 0) {
            C2638b c2638bM12636K2 = m12636K2(c0777x, fM12661f2, i10);
            if (m12634I2(c2638bM12636K2.f9943c, c2638bM12636K2.f9944d)) {
                return;
            }
            fM12661f2 = m12653a2(fM12661f2, this.f9939z.m12698f());
            if (!m12633H2(c2638bM12636K2.f9943c, c2638bM12636K2.f9944d)) {
                m12649Y1(c2638bM12636K2.f9941a, 0, c2638bM12636K2);
            }
            i10--;
        }
    }

    /* JADX INFO: renamed from: e2 */
    public final float m12659e2(View view, float f10, C2640d c2640d) {
        C2642b.c cVar = c2640d.f9947a;
        float f11 = cVar.f9963b;
        C2642b.c cVar2 = c2640d.f9948b;
        float fM29606b = C7098a.m29606b(f11, cVar2.f9963b, cVar.f9962a, cVar2.f9962a, f10);
        if (c2640d.f9948b != this.f9939z.m12695c() && c2640d.f9947a != this.f9939z.m12702j()) {
            return fM29606b;
        }
        float fMo42040e = this.f9927C.mo42040e((RecyclerView.C0771r) view.getLayoutParams()) / this.f9939z.m12698f();
        C2642b.c cVar3 = c2640d.f9948b;
        return fM29606b + ((f10 - cVar3.f9962a) * ((1.0f - cVar3.f9964c) + fMo42040e));
    }

    @Override // p416rc.InterfaceC10655b
    /* JADX INFO: renamed from: f */
    public boolean mo12660f() {
        return this.f9927C.f39666a == 0;
    }

    /* JADX INFO: renamed from: f2 */
    public final float m12661f2(int i10) {
        return m12651Z1(m12627A2() - this.f9932s, this.f9939z.m12698f() * i10);
    }

    /* JADX INFO: renamed from: g2 */
    public final int m12662g2(RecyclerView.C0752c0 c0752c0, C2643c c2643c) {
        boolean zM12632G2 = m12632G2();
        C2642b c2642bM12737l = zM12632G2 ? c2643c.m12737l() : c2643c.m12733h();
        C2642b.c cVarM12693a = zM12632G2 ? c2642bM12737l.m12693a() : c2642bM12737l.m12700h();
        int iM4135b = (int) (((((c0752c0.m4135b() - 1) * c2642bM12737l.m12698f()) * (zM12632G2 ? -1.0f : 1.0f)) - (cVarM12693a.f9962a - m12627A2())) + (m12677x2() - cVarM12693a.f9962a) + (zM12632G2 ? -cVarM12693a.f9968g : cVarM12693a.f9969h));
        return zM12632G2 ? Math.min(0, iM4135b) : Math.max(0, iM4135b);
    }

    /* JADX INFO: renamed from: h2 */
    public int m12663h2(int i10) {
        return (int) (this.f9932s - m12630D2(i10, m12671r2(i10)));
    }

    /* JADX INFO: renamed from: j2 */
    public final int m12664j2(@NonNull C2643c c2643c) {
        boolean zM12632G2 = m12632G2();
        C2642b c2642bM12733h = zM12632G2 ? c2643c.m12733h() : c2643c.m12737l();
        return (int) (m12627A2() - m12653a2((zM12632G2 ? c2642bM12733h.m12700h() : c2642bM12733h.m12693a()).f9962a, c2642bM12733h.m12698f() / 2.0f));
    }

    /* JADX INFO: renamed from: l2 */
    public final void m12665l2(RecyclerView.C0777x c0777x, RecyclerView.C0752c0 c0752c0) {
        m12640O2(c0777x);
        if (m4317O() == 0) {
            m12658d2(c0777x, this.f9925A - 1);
            m12656c2(c0777x, c0752c0, this.f9925A);
        } else {
            int iM4356l0 = m4356l0(m4316N(0));
            int iM4356l1 = m4356l0(m4316N(m4317O() - 1));
            m12658d2(c0777x, iM4356l0 - 1);
            m12656c2(c0777x, c0752c0, iM4356l1 + 1);
        }
        m12650Y2();
    }

    /* JADX INFO: renamed from: m2 */
    public final View m12666m2() {
        return m4316N(m12632G2() ? 0 : m4317O() - 1);
    }

    /* JADX INFO: renamed from: n2 */
    public final View m12667n2() {
        return m4316N(m12632G2() ? m4317O() - 1 : 0);
    }

    /* JADX INFO: renamed from: o2 */
    public final int m12668o2() {
        return mo12660f() ? mo12652a() : mo12654b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: p */
    public boolean mo3934p() {
        return mo12660f();
    }

    /* JADX INFO: renamed from: p2 */
    public final float m12669p2(View view) {
        Rect rect = new Rect();
        super.mo4326U(view, rect);
        return mo12660f() ? rect.centerX() : rect.centerY();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: q */
    public boolean mo3936q() {
        return !mo12660f();
    }

    /* JADX INFO: renamed from: q2 */
    public final int m12670q2() {
        int i10;
        int i11;
        if (m4317O() <= 0) {
            return 0;
        }
        RecyclerView.C0771r c0771r = (RecyclerView.C0771r) m4316N(0).getLayoutParams();
        if (this.f9927C.f39666a == 0) {
            i10 = ((ViewGroup.MarginLayoutParams) c0771r).leftMargin;
            i11 = ((ViewGroup.MarginLayoutParams) c0771r).rightMargin;
        } else {
            i10 = ((ViewGroup.MarginLayoutParams) c0771r).topMargin;
            i11 = ((ViewGroup.MarginLayoutParams) c0771r).bottomMargin;
        }
        return i10 + i11;
    }

    /* JADX INFO: renamed from: r2 */
    public final C2642b m12671r2(int i10) {
        C2642b c2642b;
        Map<Integer, C2642b> map = this.f9926B;
        return (map == null || (c2642b = map.get(Integer.valueOf(C10875a.m42897c(i10, 0, Math.max(0, m4338e() + (-1)))))) == null) ? this.f9938y.m12732g() : c2642b;
    }

    /* JADX INFO: renamed from: s2 */
    public final int m12672s2() {
        if (m4322R() || !this.f9937x.m42058f()) {
            return 0;
        }
        return m12675v2() == 1 ? m4354k0() : m4349i0();
    }

    /* JADX INFO: renamed from: t2 */
    public final float m12673t2(float f10, C2640d c2640d) {
        C2642b.c cVar = c2640d.f9947a;
        float f11 = cVar.f9965d;
        C2642b.c cVar2 = c2640d.f9948b;
        return C7098a.m29606b(f11, cVar2.f9965d, cVar.f9963b, cVar2.f9963b, f10);
    }

    /* JADX INFO: renamed from: u2 */
    public int m12674u2(int i10, @NonNull C2642b c2642b) {
        return m12630D2(i10, c2642b) - this.f9932s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: v */
    public int mo3943v(@NonNull RecyclerView.C0752c0 c0752c0) {
        if (m4317O() == 0 || this.f9938y == null || m4338e() <= 1) {
            return 0;
        }
        return (int) (m4370s0() * (this.f9938y.m12732g().m12698f() / mo3874x(c0752c0)));
    }

    /* JADX INFO: renamed from: v2 */
    public int m12675v2() {
        return this.f9927C.f39666a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: w */
    public int mo3873w(@NonNull RecyclerView.C0752c0 c0752c0) {
        return this.f9932s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: w0 */
    public boolean mo3944w0() {
        return true;
    }

    /* JADX INFO: renamed from: w2 */
    public final int m12676w2() {
        return this.f9927C.mo42042g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: x */
    public int mo3874x(@NonNull RecyclerView.C0752c0 c0752c0) {
        return this.f9934u - this.f9933t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: x1 */
    public boolean mo4380x1(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z10, boolean z11) {
        int iM12631E2;
        if (this.f9938y == null || (iM12631E2 = m12631E2(m4356l0(view), m12671r2(m4356l0(view)))) == 0) {
            return false;
        }
        m12641Q2(recyclerView, m12631E2(m4356l0(view), this.f9938y.m12735j(this.f9932s + m12625i2(iM12631E2, this.f9932s, this.f9933t, this.f9934u), this.f9933t, this.f9934u)));
        return true;
    }

    /* JADX INFO: renamed from: x2 */
    public final int m12677x2() {
        return this.f9927C.mo42043h();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: y */
    public int mo3947y(@NonNull RecyclerView.C0752c0 c0752c0) {
        if (m4317O() == 0 || this.f9938y == null || m4338e() <= 1) {
            return 0;
        }
        return (int) (m4335b0() * (this.f9938y.m12732g().m12698f() / mo3815A(c0752c0)));
    }

    /* JADX INFO: renamed from: y2 */
    public final int m12678y2() {
        return this.f9927C.mo42044i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: z */
    public int mo3875z(@NonNull RecyclerView.C0752c0 c0752c0) {
        return this.f9932s;
    }

    /* JADX INFO: renamed from: z2 */
    public final int m12679z2() {
        return this.f9927C.mo42045j();
    }

    public CarouselLayoutManager(@NonNull AbstractC10659f abstractC10659f) {
        this(abstractC10659f, 0);
    }

    public CarouselLayoutManager(@NonNull AbstractC10659f abstractC10659f, int i10) {
        this.f9935v = false;
        this.f9936w = new C2639c();
        this.f9925A = 0;
        this.f9928D = new View.OnLayoutChangeListener() { // from class: rc.c
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                CarouselLayoutManager.m12619S1(this.f39664a, view, i11, i12, i13, i14, i15, i16, i17, i18);
            }
        };
        this.f9930F = -1;
        this.f9931G = 0;
        m12644T2(abstractC10659f);
        m12645U2(i10);
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f9935v = false;
        this.f9936w = new C2639c();
        this.f9925A = 0;
        this.f9928D = new View.OnLayoutChangeListener() { // from class: rc.c
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                CarouselLayoutManager.m12619S1(this.f39664a, view, i12, i13, i14, i15, i16, i17, i18, i19);
            }
        };
        this.f9930F = -1;
        this.f9931G = 0;
        m12644T2(new C10661h());
        m12643S2(context, attributeSet);
    }
}
