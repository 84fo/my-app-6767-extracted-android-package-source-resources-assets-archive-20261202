package com.google.android.material.floatingactionbutton;

import ad.C0159a;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import bd.C1195j;
import gd.C5873b;
import id.C6502g;
import id.C6503h;
import id.C6506k;
import id.InterfaceC6509n;
import java.util.ArrayList;
import p074dd.C3707h;
import p171hd.InterfaceC6181b;
import p217jc.C6833b;
import p217jc.C6838g;
import p245kc.C7098a;
import p245kc.C7099b;
import p245kc.C7103f;
import p245kc.C7104g;
import p245kc.C7105h;
import p374q2.C10220a;
import p549x2.C12778g;

/* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a */
/* JADX INFO: loaded from: classes2.dex */
public class C2684a {

    /* JADX INFO: renamed from: D */
    public static final TimeInterpolator f10293D = C7098a.f27839c;

    /* JADX INFO: renamed from: E */
    public static final int f10294E = C6833b.f26280F;

    /* JADX INFO: renamed from: F */
    public static final int f10295F = C6833b.f26290P;

    /* JADX INFO: renamed from: G */
    public static final int f10296G = C6833b.f26281G;

    /* JADX INFO: renamed from: H */
    public static final int f10297H = C6833b.f26288N;

    /* JADX INFO: renamed from: I */
    public static final int[] f10298I = {R.attr.state_pressed, R.attr.state_enabled};

    /* JADX INFO: renamed from: J */
    public static final int[] f10299J = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};

    /* JADX INFO: renamed from: K */
    public static final int[] f10300K = {R.attr.state_focused, R.attr.state_enabled};

    /* JADX INFO: renamed from: L */
    public static final int[] f10301L = {R.attr.state_hovered, R.attr.state_enabled};

    /* JADX INFO: renamed from: M */
    public static final int[] f10302M = {R.attr.state_enabled};

    /* JADX INFO: renamed from: N */
    public static final int[] f10303N = new int[0];

    /* JADX INFO: renamed from: C */
    public ViewTreeObserver.OnPreDrawListener f10306C;

    /* JADX INFO: renamed from: a */
    public C6506k f10307a;

    /* JADX INFO: renamed from: b */
    public C6502g f10308b;

    /* JADX INFO: renamed from: c */
    public Drawable f10309c;

    /* JADX INFO: renamed from: d */
    public C0159a f10310d;

    /* JADX INFO: renamed from: e */
    public Drawable f10311e;

    /* JADX INFO: renamed from: f */
    public boolean f10312f;

    /* JADX INFO: renamed from: h */
    public float f10314h;

    /* JADX INFO: renamed from: i */
    public float f10315i;

    /* JADX INFO: renamed from: j */
    public float f10316j;

    /* JADX INFO: renamed from: k */
    public int f10317k;

    /* JADX INFO: renamed from: l */
    @NonNull
    public final C1195j f10318l;

    /* JADX INFO: renamed from: m */
    public Animator f10319m;

    /* JADX INFO: renamed from: n */
    public C7105h f10320n;

    /* JADX INFO: renamed from: o */
    public C7105h f10321o;

    /* JADX INFO: renamed from: p */
    public float f10322p;

    /* JADX INFO: renamed from: r */
    public int f10324r;

    /* JADX INFO: renamed from: t */
    public ArrayList<Animator.AnimatorListener> f10326t;

    /* JADX INFO: renamed from: u */
    public ArrayList<Animator.AnimatorListener> f10327u;

    /* JADX INFO: renamed from: v */
    public ArrayList<j> f10328v;

    /* JADX INFO: renamed from: w */
    public final FloatingActionButton f10329w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC6181b f10330x;

    /* JADX INFO: renamed from: g */
    public boolean f10313g = true;

    /* JADX INFO: renamed from: q */
    public float f10323q = 1.0f;

    /* JADX INFO: renamed from: s */
    public int f10325s = 0;

    /* JADX INFO: renamed from: y */
    public final Rect f10331y = new Rect();

    /* JADX INFO: renamed from: z */
    public final RectF f10332z = new RectF();

    /* JADX INFO: renamed from: A */
    public final RectF f10304A = new RectF();

    /* JADX INFO: renamed from: B */
    public final Matrix f10305B = new Matrix();

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$a */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public boolean f10333a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f10334b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ k f10335c;

        public a(boolean z10, k kVar) {
            this.f10334b = z10;
            this.f10335c = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f10333a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C2684a.this.f10325s = 0;
            C2684a.this.f10319m = null;
            if (this.f10333a) {
                return;
            }
            FloatingActionButton floatingActionButton = C2684a.this.f10329w;
            boolean z10 = this.f10334b;
            floatingActionButton.m6609b(z10 ? 8 : 4, z10);
            k kVar = this.f10335c;
            if (kVar != null) {
                kVar.mo13146b();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C2684a.this.f10329w.m6609b(0, this.f10334b);
            C2684a.this.f10325s = 1;
            C2684a.this.f10319m = animator;
            this.f10333a = false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$b */
    public class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f10337a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ k f10338b;

        public b(boolean z10, k kVar) {
            this.f10337a = z10;
            this.f10338b = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C2684a.this.f10325s = 0;
            C2684a.this.f10319m = null;
            k kVar = this.f10338b;
            if (kVar != null) {
                kVar.mo13145a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C2684a.this.f10329w.m6609b(0, this.f10337a);
            C2684a.this.f10325s = 2;
            C2684a.this.f10319m = animator;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$c */
    public class c extends C7104g {
        public c() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f10, @NonNull Matrix matrix, @NonNull Matrix matrix2) {
            C2684a.this.f10323q = f10;
            return super.evaluate(f10, matrix, matrix2);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$d */
    public class d implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ float f10341a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ float f10342b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ float f10343c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ float f10344d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ float f10345e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ float f10346f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ float f10347g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ Matrix f10348h;

        public d(float f10, float f11, float f12, float f13, float f14, float f15, float f16, Matrix matrix) {
            this.f10341a = f10;
            this.f10342b = f11;
            this.f10343c = f12;
            this.f10344d = f13;
            this.f10345e = f14;
            this.f10346f = f15;
            this.f10347g = f16;
            this.f10348h = matrix;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            C2684a.this.f10329w.setAlpha(C7098a.m29606b(this.f10341a, this.f10342b, 0.0f, 0.2f, fFloatValue));
            C2684a.this.f10329w.setScaleX(C7098a.m29605a(this.f10343c, this.f10344d, fFloatValue));
            C2684a.this.f10329w.setScaleY(C7098a.m29605a(this.f10345e, this.f10344d, fFloatValue));
            C2684a.this.f10323q = C7098a.m29605a(this.f10346f, this.f10347g, fFloatValue);
            C2684a.this.m13184h(C7098a.m29605a(this.f10346f, this.f10347g, fFloatValue), this.f10348h);
            C2684a.this.f10329w.setImageMatrix(this.f10348h);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$e */
    public class e implements TypeEvaluator<Float> {

        /* JADX INFO: renamed from: a */
        public FloatEvaluator f10350a = new FloatEvaluator();

        public e() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float evaluate(float f10, Float f11, Float f12) {
            float fFloatValue = this.f10350a.evaluate(f10, (Number) f11, (Number) f12).floatValue();
            if (fFloatValue < 0.1f) {
                fFloatValue = 0.0f;
            }
            return Float.valueOf(fFloatValue);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$f */
    public class f implements ViewTreeObserver.OnPreDrawListener {
        public f() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            C2684a.this.m13159H();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$g */
    public class g extends m {
        public g() {
            super(C2684a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.C2684a.m
        /* JADX INFO: renamed from: a */
        public float mo13203a() {
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$h */
    public class h extends m {
        public h() {
            super(C2684a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.C2684a.m
        /* JADX INFO: renamed from: a */
        public float mo13203a() {
            C2684a c2684a = C2684a.this;
            return c2684a.f10314h + c2684a.f10315i;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$i */
    public class i extends m {
        public i() {
            super(C2684a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.C2684a.m
        /* JADX INFO: renamed from: a */
        public float mo13203a() {
            C2684a c2684a = C2684a.this;
            return c2684a.f10314h + c2684a.f10316j;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$j */
    public interface j {
        /* JADX INFO: renamed from: a */
        void mo13150a();

        /* JADX INFO: renamed from: b */
        void mo13151b();
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$k */
    public interface k {
        /* JADX INFO: renamed from: a */
        void mo13145a();

        /* JADX INFO: renamed from: b */
        void mo13146b();
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$l */
    public class l extends m {
        public l() {
            super(C2684a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.C2684a.m
        /* JADX INFO: renamed from: a */
        public float mo13203a() {
            return C2684a.this.f10314h;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$m */
    public abstract class m extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public boolean f10357a;

        /* JADX INFO: renamed from: b */
        public float f10358b;

        /* JADX INFO: renamed from: c */
        public float f10359c;

        public m() {
        }

        /* JADX INFO: renamed from: a */
        public abstract float mo13203a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C2684a.this.m13183g0((int) this.f10359c);
            this.f10357a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            if (!this.f10357a) {
                C6502g c6502g = C2684a.this.f10308b;
                this.f10358b = c6502g == null ? 0.0f : c6502g.m27723w();
                this.f10359c = mo13203a();
                this.f10357a = true;
            }
            C2684a c2684a = C2684a.this;
            float f10 = this.f10358b;
            c2684a.m13183g0((int) (f10 + ((this.f10359c - f10) * valueAnimator.getAnimatedFraction())));
        }

        public /* synthetic */ m(C2684a c2684a, a aVar) {
            this();
        }
    }

    public C2684a(FloatingActionButton floatingActionButton, InterfaceC6181b interfaceC6181b) {
        this.f10329w = floatingActionButton;
        this.f10330x = interfaceC6181b;
        C1195j c1195j = new C1195j();
        this.f10318l = c1195j;
        c1195j.m6550a(f10298I, m13188k(new i()));
        c1195j.m6550a(f10299J, m13188k(new h()));
        c1195j.m6550a(f10300K, m13188k(new h()));
        c1195j.m6550a(f10301L, m13188k(new h()));
        c1195j.m6550a(f10302M, m13188k(new l()));
        c1195j.m6550a(f10303N, m13188k(new g()));
        this.f10322p = floatingActionButton.getRotation();
    }

    /* JADX INFO: renamed from: A */
    public void mo456A() {
        throw null;
    }

    /* JADX INFO: renamed from: B */
    public void m13156B() {
        C6502g c6502g = this.f10308b;
        if (c6502g != null) {
            C6503h.m27735f(this.f10329w, c6502g);
        }
        if (mo460K()) {
            this.f10329w.getViewTreeObserver().addOnPreDrawListener(m13193q());
        }
    }

    /* JADX INFO: renamed from: C */
    public void mo457C() {
        throw null;
    }

    /* JADX INFO: renamed from: D */
    public void m13157D() {
        ViewTreeObserver viewTreeObserver = this.f10329w.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.f10306C;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.f10306C = null;
        }
    }

    /* JADX INFO: renamed from: E */
    public void mo458E(int[] iArr) {
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public void mo459F(float f10, float f11, float f12) {
        throw null;
    }

    /* JADX INFO: renamed from: G */
    public void m13158G(@NonNull Rect rect) {
        C12778g.m48588h(this.f10311e, "Didn't initialize content background");
        if (!mo462Z()) {
            this.f10330x.mo13148b(this.f10311e);
        } else {
            this.f10330x.mo13148b(new InsetDrawable(this.f10311e, rect.left, rect.top, rect.right, rect.bottom));
        }
    }

    /* JADX INFO: renamed from: H */
    public void m13159H() {
        float rotation = this.f10329w.getRotation();
        if (this.f10322p != rotation) {
            this.f10322p = rotation;
            mo463d0();
        }
    }

    /* JADX INFO: renamed from: I */
    public void m13160I() {
        ArrayList<j> arrayList = this.f10328v;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                j jVar = arrayList.get(i10);
                i10++;
                jVar.mo13151b();
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public void m13161J() {
        ArrayList<j> arrayList = this.f10328v;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                j jVar = arrayList.get(i10);
                i10++;
                jVar.mo13150a();
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public boolean mo460K() {
        throw null;
    }

    /* JADX INFO: renamed from: L */
    public void m13162L(ColorStateList colorStateList) {
        C6502g c6502g = this.f10308b;
        if (c6502g != null) {
            c6502g.setTintList(colorStateList);
        }
        C0159a c0159a = this.f10310d;
        if (c0159a != null) {
            c0159a.m452c(colorStateList);
        }
    }

    /* JADX INFO: renamed from: M */
    public void m13163M(PorterDuff.Mode mode) {
        C6502g c6502g = this.f10308b;
        if (c6502g != null) {
            c6502g.setTintMode(mode);
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m13164N(float f10) {
        if (this.f10314h != f10) {
            this.f10314h = f10;
            mo459F(f10, this.f10315i, this.f10316j);
        }
    }

    /* JADX INFO: renamed from: O */
    public void m13165O(boolean z10) {
        this.f10312f = z10;
    }

    /* JADX INFO: renamed from: P */
    public final void m13166P(C7105h c7105h) {
        this.f10321o = c7105h;
    }

    /* JADX INFO: renamed from: Q */
    public final void m13167Q(float f10) {
        if (this.f10315i != f10) {
            this.f10315i = f10;
            mo459F(this.f10314h, f10, this.f10316j);
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m13168R(float f10) {
        this.f10323q = f10;
        Matrix matrix = this.f10305B;
        m13184h(f10, matrix);
        this.f10329w.setImageMatrix(matrix);
    }

    /* JADX INFO: renamed from: S */
    public final void m13169S(int i10) {
        if (this.f10324r != i10) {
            this.f10324r = i10;
            m13179e0();
        }
    }

    /* JADX INFO: renamed from: T */
    public void m13170T(int i10) {
        this.f10317k = i10;
    }

    /* JADX INFO: renamed from: U */
    public final void m13171U(float f10) {
        if (this.f10316j != f10) {
            this.f10316j = f10;
            mo459F(this.f10314h, this.f10315i, f10);
        }
    }

    /* JADX INFO: renamed from: V */
    public void mo461V(ColorStateList colorStateList) {
        Drawable drawable = this.f10309c;
        if (drawable != null) {
            C10220a.m40952o(drawable, C5873b.m26069a(colorStateList));
        }
    }

    /* JADX INFO: renamed from: W */
    public void m13172W(boolean z10) {
        this.f10313g = z10;
        m13181f0();
    }

    /* JADX INFO: renamed from: X */
    public final void m13173X(@NonNull C6506k c6506k) {
        this.f10307a = c6506k;
        C6502g c6502g = this.f10308b;
        if (c6502g != null) {
            c6502g.setShapeAppearanceModel(c6506k);
        }
        Object obj = this.f10309c;
        if (obj instanceof InterfaceC6509n) {
            ((InterfaceC6509n) obj).setShapeAppearanceModel(c6506k);
        }
        C0159a c0159a = this.f10310d;
        if (c0159a != null) {
            c0159a.m455f(c6506k);
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m13174Y(C7105h c7105h) {
        this.f10320n = c7105h;
    }

    /* JADX INFO: renamed from: Z */
    public boolean mo462Z() {
        throw null;
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m13175a0() {
        return C0400o0.m2249R(this.f10329w) && !this.f10329w.isInEditMode();
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m13176b0() {
        return !this.f10312f || this.f10329w.getSizeDimension() >= this.f10317k;
    }

    /* JADX INFO: renamed from: c0 */
    public void m13177c0(k kVar, boolean z10) {
        C2684a c2684a;
        AnimatorSet animatorSetM13187j;
        if (m13200z()) {
            return;
        }
        Animator animator = this.f10319m;
        if (animator != null) {
            animator.cancel();
        }
        int i10 = 0;
        boolean z11 = this.f10320n == null;
        if (!m13175a0()) {
            this.f10329w.m6609b(0, z10);
            this.f10329w.setAlpha(1.0f);
            this.f10329w.setScaleY(1.0f);
            this.f10329w.setScaleX(1.0f);
            m13168R(1.0f);
            if (kVar != null) {
                kVar.mo13145a();
                return;
            }
            return;
        }
        if (this.f10329w.getVisibility() != 0) {
            this.f10329w.setAlpha(0.0f);
            this.f10329w.setScaleY(z11 ? 0.4f : 0.0f);
            this.f10329w.setScaleX(z11 ? 0.4f : 0.0f);
            m13168R(z11 ? 0.4f : 0.0f);
        }
        C7105h c7105h = this.f10320n;
        if (c7105h != null) {
            animatorSetM13187j = m13186i(c7105h, 1.0f, 1.0f, 1.0f);
            c2684a = this;
        } else {
            c2684a = this;
            animatorSetM13187j = c2684a.m13187j(1.0f, 1.0f, 1.0f, f10294E, f10295F);
        }
        animatorSetM13187j.addListener(new b(z10, kVar));
        ArrayList<Animator.AnimatorListener> arrayList = c2684a.f10326t;
        if (arrayList != null) {
            int size = arrayList.size();
            while (i10 < size) {
                Animator.AnimatorListener animatorListener = arrayList.get(i10);
                i10++;
                animatorSetM13187j.addListener(animatorListener);
            }
        }
        animatorSetM13187j.start();
    }

    /* JADX INFO: renamed from: d0 */
    public void mo463d0() {
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public void m13178e(@NonNull Animator.AnimatorListener animatorListener) {
        if (this.f10327u == null) {
            this.f10327u = new ArrayList<>();
        }
        this.f10327u.add(animatorListener);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m13179e0() {
        m13168R(this.f10323q);
    }

    /* JADX INFO: renamed from: f */
    public void m13180f(@NonNull Animator.AnimatorListener animatorListener) {
        if (this.f10326t == null) {
            this.f10326t = new ArrayList<>();
        }
        this.f10326t.add(animatorListener);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m13181f0() {
        Rect rect = this.f10331y;
        mo469r(rect);
        m13158G(rect);
        this.f10330x.mo13147a(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: g */
    public void m13182g(@NonNull j jVar) {
        if (this.f10328v == null) {
            this.f10328v = new ArrayList<>();
        }
        this.f10328v.add(jVar);
    }

    /* JADX INFO: renamed from: g0 */
    public void m13183g0(float f10) {
        C6502g c6502g = this.f10308b;
        if (c6502g != null) {
            c6502g.m27693Z(f10);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m13184h(float f10, @NonNull Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f10329w.getDrawable();
        if (drawable == null || this.f10324r == 0) {
            return;
        }
        RectF rectF = this.f10332z;
        RectF rectF2 = this.f10304A;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i10 = this.f10324r;
        rectF2.set(0.0f, 0.0f, i10, i10);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i11 = this.f10324r;
        matrix.postScale(f10, f10, i11 / 2.0f, i11 / 2.0f);
    }

    /* JADX INFO: renamed from: h0 */
    public final void m13185h0(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new e());
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public final AnimatorSet m13186i(@NonNull C7105h c7105h, float f10, float f11, float f12) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f10329w, (Property<FloatingActionButton, Float>) View.ALPHA, f10);
        c7105h.m29621e("opacity").m29628a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f10329w, (Property<FloatingActionButton, Float>) View.SCALE_X, f11);
        c7105h.m29621e("scale").m29628a(objectAnimatorOfFloat2);
        m13185h0(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f10329w, (Property<FloatingActionButton, Float>) View.SCALE_Y, f11);
        c7105h.m29621e("scale").m29628a(objectAnimatorOfFloat3);
        m13185h0(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        m13184h(f12, this.f10305B);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.f10329w, new C7103f(), new c(), new Matrix(this.f10305B));
        c7105h.m29621e("iconScale").m29628a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        C7099b.m29608a(animatorSet, arrayList);
        return animatorSet;
    }

    /* JADX INFO: renamed from: j */
    public final AnimatorSet m13187j(float f10, float f11, float f12, int i10, int i11) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new d(this.f10329w.getAlpha(), f10, this.f10329w.getScaleX(), f11, this.f10329w.getScaleY(), this.f10323q, f12, new Matrix(this.f10305B)));
        arrayList.add(valueAnimatorOfFloat);
        C7099b.m29608a(animatorSet, arrayList);
        animatorSet.setDuration(C3707h.m19257f(this.f10329w.getContext(), i10, this.f10329w.getContext().getResources().getInteger(C6838g.f26473b)));
        animatorSet.setInterpolator(C3707h.m19258g(this.f10329w.getContext(), i11, C7098a.f27838b));
        return animatorSet;
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public final ValueAnimator m13188k(@NonNull m mVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f10293D);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(mVar);
        valueAnimator.addUpdateListener(mVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    /* JADX INFO: renamed from: l */
    public final Drawable m13189l() {
        return this.f10311e;
    }

    /* JADX INFO: renamed from: m */
    public float mo468m() {
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public boolean m13190n() {
        return this.f10312f;
    }

    /* JADX INFO: renamed from: o */
    public final C7105h m13191o() {
        return this.f10321o;
    }

    /* JADX INFO: renamed from: p */
    public float m13192p() {
        return this.f10315i;
    }

    @NonNull
    /* JADX INFO: renamed from: q */
    public final ViewTreeObserver.OnPreDrawListener m13193q() {
        if (this.f10306C == null) {
            this.f10306C = new f();
        }
        return this.f10306C;
    }

    /* JADX INFO: renamed from: r */
    public void mo469r(@NonNull Rect rect) {
        int iM13197v = m13197v();
        float fMo468m = this.f10313g ? mo468m() + this.f10316j : 0.0f;
        int iMax = Math.max(iM13197v, (int) Math.ceil(fMo468m));
        int iMax2 = Math.max(iM13197v, (int) Math.ceil(fMo468m * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    /* JADX INFO: renamed from: s */
    public float m13194s() {
        return this.f10316j;
    }

    /* JADX INFO: renamed from: t */
    public final C6506k m13195t() {
        return this.f10307a;
    }

    /* JADX INFO: renamed from: u */
    public final C7105h m13196u() {
        return this.f10320n;
    }

    /* JADX INFO: renamed from: v */
    public int m13197v() {
        if (this.f10312f) {
            return Math.max((this.f10317k - this.f10329w.getSizeDimension()) / 2, 0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: w */
    public void m13198w(k kVar, boolean z10) {
        C2684a c2684a;
        AnimatorSet animatorSetM13187j;
        if (m13199y()) {
            return;
        }
        Animator animator = this.f10319m;
        if (animator != null) {
            animator.cancel();
        }
        if (!m13175a0()) {
            this.f10329w.m6609b(z10 ? 8 : 4, z10);
            if (kVar != null) {
                kVar.mo13146b();
                return;
            }
            return;
        }
        C7105h c7105h = this.f10321o;
        if (c7105h != null) {
            animatorSetM13187j = m13186i(c7105h, 0.0f, 0.0f, 0.0f);
            c2684a = this;
        } else {
            c2684a = this;
            animatorSetM13187j = c2684a.m13187j(0.0f, 0.4f, 0.4f, f10296G, f10297H);
        }
        animatorSetM13187j.addListener(new a(z10, kVar));
        ArrayList<Animator.AnimatorListener> arrayList = c2684a.f10327u;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Animator.AnimatorListener animatorListener = arrayList.get(i10);
                i10++;
                animatorSetM13187j.addListener(animatorListener);
            }
        }
        animatorSetM13187j.start();
    }

    /* JADX INFO: renamed from: x */
    public void mo470x(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        throw null;
    }

    /* JADX INFO: renamed from: y */
    public boolean m13199y() {
        if (this.f10329w.getVisibility() == 0) {
            return this.f10325s == 1;
        }
        return this.f10325s != 2;
    }

    /* JADX INFO: renamed from: z */
    public boolean m13200z() {
        if (this.f10329w.getVisibility() != 0) {
            return this.f10325s == 2;
        }
        return this.f10325s != 1;
    }
}
