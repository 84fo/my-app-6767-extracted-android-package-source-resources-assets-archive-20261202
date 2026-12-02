package p302n5;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import androidx.core.view.C0400o0;
import androidx.core.view.C0411u;
import androidx.core.view.C0417x;
import androidx.core.view.InterfaceC0409t;
import androidx.core.view.InterfaceC0413v;
import androidx.core.view.InterfaceC0415w;
import p261l2.C7418b;

/* JADX INFO: renamed from: n5.d */
/* JADX INFO: loaded from: classes.dex */
public class C8607d extends ViewGroup implements InterfaceC0415w, InterfaceC0413v, InterfaceC0409t {

    /* JADX INFO: renamed from: P */
    public static final String f32936P = "d";

    /* JADX INFO: renamed from: Q */
    public static final int[] f32937Q = {R.attr.enabled};

    /* JADX INFO: renamed from: A */
    public int f32938A;

    /* JADX INFO: renamed from: B */
    public int f32939B;

    /* JADX INFO: renamed from: C */
    public C8605b f32940C;

    /* JADX INFO: renamed from: D */
    public Animation f32941D;

    /* JADX INFO: renamed from: E */
    public Animation f32942E;

    /* JADX INFO: renamed from: F */
    public Animation f32943F;

    /* JADX INFO: renamed from: G */
    public Animation f32944G;

    /* JADX INFO: renamed from: H */
    public Animation f32945H;

    /* JADX INFO: renamed from: I */
    public boolean f32946I;

    /* JADX INFO: renamed from: J */
    public int f32947J;

    /* JADX INFO: renamed from: K */
    public boolean f32948K;

    /* JADX INFO: renamed from: L */
    public boolean f32949L;

    /* JADX INFO: renamed from: M */
    public Animation.AnimationListener f32950M;

    /* JADX INFO: renamed from: N */
    public final Animation f32951N;

    /* JADX INFO: renamed from: O */
    public final Animation f32952O;

    /* JADX INFO: renamed from: a */
    public View f32953a;

    /* JADX INFO: renamed from: b */
    public j f32954b;

    /* JADX INFO: renamed from: c */
    public boolean f32955c;

    /* JADX INFO: renamed from: d */
    public int f32956d;

    /* JADX INFO: renamed from: e */
    public float f32957e;

    /* JADX INFO: renamed from: f */
    public float f32958f;

    /* JADX INFO: renamed from: g */
    public final C0417x f32959g;

    /* JADX INFO: renamed from: h */
    public final C0411u f32960h;

    /* JADX INFO: renamed from: i */
    public final int[] f32961i;

    /* JADX INFO: renamed from: j */
    public final int[] f32962j;

    /* JADX INFO: renamed from: k */
    public final int[] f32963k;

    /* JADX INFO: renamed from: l */
    public boolean f32964l;

    /* JADX INFO: renamed from: m */
    public int f32965m;

    /* JADX INFO: renamed from: n */
    public int f32966n;

    /* JADX INFO: renamed from: o */
    public float f32967o;

    /* JADX INFO: renamed from: p */
    public float f32968p;

    /* JADX INFO: renamed from: q */
    public boolean f32969q;

    /* JADX INFO: renamed from: r */
    public int f32970r;

    /* JADX INFO: renamed from: s */
    public boolean f32971s;

    /* JADX INFO: renamed from: t */
    public boolean f32972t;

    /* JADX INFO: renamed from: u */
    public final DecelerateInterpolator f32973u;

    /* JADX INFO: renamed from: v */
    public C8604a f32974v;

    /* JADX INFO: renamed from: w */
    public int f32975w;

    /* JADX INFO: renamed from: x */
    public int f32976x;

    /* JADX INFO: renamed from: y */
    public float f32977y;

    /* JADX INFO: renamed from: z */
    public int f32978z;

    /* JADX INFO: renamed from: n5.d$a */
    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            j jVar;
            C8607d c8607d = C8607d.this;
            if (!c8607d.f32955c) {
                c8607d.m35499s();
                return;
            }
            c8607d.f32940C.setAlpha(255);
            C8607d.this.f32940C.start();
            C8607d c8607d2 = C8607d.this;
            if (c8607d2.f32946I && (jVar = c8607d2.f32954b) != null) {
                jVar.mo7029e();
            }
            C8607d c8607d3 = C8607d.this;
            c8607d3.f32966n = c8607d3.f32974v.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: n5.d$b */
    public class b extends Animation {
        public b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            C8607d.this.setAnimationProgress(f10);
        }
    }

    /* JADX INFO: renamed from: n5.d$c */
    public class c extends Animation {
        public c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            C8607d.this.setAnimationProgress(1.0f - f10);
        }
    }

    /* JADX INFO: renamed from: n5.d$d */
    public class d extends Animation {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f32982a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f32983b;

        public d(int i10, int i11) {
            this.f32982a = i10;
            this.f32983b = i11;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            C8605b c8605b = C8607d.this.f32940C;
            int i10 = this.f32982a;
            c8605b.setAlpha((int) (i10 + ((this.f32983b - i10) * f10)));
        }
    }

    /* JADX INFO: renamed from: n5.d$e */
    public class e implements Animation.AnimationListener {
        public e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C8607d c8607d = C8607d.this;
            if (c8607d.f32971s) {
                return;
            }
            c8607d.m35506z(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: n5.d$f */
    public class f extends Animation {
        public f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            C8607d c8607d = C8607d.this;
            int iAbs = !c8607d.f32948K ? c8607d.f32938A - Math.abs(c8607d.f32978z) : c8607d.f32938A;
            C8607d c8607d2 = C8607d.this;
            int i10 = c8607d2.f32976x;
            C8607d.this.setTargetOffsetTopAndBottom((i10 + ((int) ((iAbs - i10) * f10))) - c8607d2.f32974v.getTop());
            C8607d.this.f32940C.m35448e(1.0f - f10);
        }
    }

    /* JADX INFO: renamed from: n5.d$g */
    public class g extends Animation {
        public g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            C8607d.this.m35498q(f10);
        }
    }

    /* JADX INFO: renamed from: n5.d$h */
    public class h extends Animation {
        public h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            C8607d c8607d = C8607d.this;
            float f11 = c8607d.f32977y;
            c8607d.setAnimationProgress(f11 + ((-f11) * f10));
            C8607d.this.m35498q(f10);
        }
    }

    /* JADX INFO: renamed from: n5.d$i */
    public interface i {
    }

    /* JADX INFO: renamed from: n5.d$j */
    public interface j {
        /* JADX INFO: renamed from: e */
        void mo7029e();
    }

    public C8607d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32955c = false;
        this.f32957e = -1.0f;
        this.f32961i = new int[2];
        this.f32962j = new int[2];
        this.f32963k = new int[2];
        this.f32970r = -1;
        this.f32975w = -1;
        this.f32950M = new a();
        this.f32951N = new f();
        this.f32952O = new g();
        this.f32956d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f32965m = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f32973u = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f32947J = (int) (displayMetrics.density * 40.0f);
        m35492e();
        setChildrenDrawingOrderEnabled(true);
        int i10 = (int) (displayMetrics.density * 64.0f);
        this.f32938A = i10;
        this.f32957e = i10;
        this.f32959g = new C0417x(this);
        this.f32960h = new C0411u(this);
        setNestedScrollingEnabled(true);
        int i11 = -this.f32947J;
        this.f32966n = i11;
        this.f32978z = i11;
        m35498q(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f32937Q);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: r */
    private void m35486r(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f32970r) {
            this.f32970r = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    private void setColorViewAlpha(int i10) {
        this.f32974v.getBackground().setAlpha(i10);
        this.f32940C.setAlpha(i10);
    }

    /* JADX INFO: renamed from: A */
    public final void m35487A(int i10, Animation.AnimationListener animationListener) {
        this.f32976x = i10;
        this.f32977y = this.f32974v.getScaleX();
        h hVar = new h();
        this.f32945H = hVar;
        hVar.setDuration(150L);
        if (animationListener != null) {
            this.f32974v.m35442b(animationListener);
        }
        this.f32974v.clearAnimation();
        this.f32974v.startAnimation(this.f32945H);
    }

    /* JADX INFO: renamed from: B */
    public final void m35488B(Animation.AnimationListener animationListener) {
        this.f32974v.setVisibility(0);
        this.f32940C.setAlpha(255);
        b bVar = new b();
        this.f32941D = bVar;
        bVar.setDuration(this.f32965m);
        if (animationListener != null) {
            this.f32974v.m35442b(animationListener);
        }
        this.f32974v.clearAnimation();
        this.f32974v.startAnimation(this.f32941D);
    }

    /* JADX INFO: renamed from: b */
    public final void m35489b(int i10, Animation.AnimationListener animationListener) {
        this.f32976x = i10;
        this.f32951N.reset();
        this.f32951N.setDuration(200L);
        this.f32951N.setInterpolator(this.f32973u);
        if (animationListener != null) {
            this.f32974v.m35442b(animationListener);
        }
        this.f32974v.clearAnimation();
        this.f32974v.startAnimation(this.f32951N);
    }

    /* JADX INFO: renamed from: c */
    public final void m35490c(int i10, Animation.AnimationListener animationListener) {
        if (this.f32971s) {
            m35487A(i10, animationListener);
            return;
        }
        this.f32976x = i10;
        this.f32952O.reset();
        this.f32952O.setDuration(200L);
        this.f32952O.setInterpolator(this.f32973u);
        if (animationListener != null) {
            this.f32974v.m35442b(animationListener);
        }
        this.f32974v.clearAnimation();
        this.f32974v.startAnimation(this.f32952O);
    }

    /* JADX INFO: renamed from: d */
    public boolean m35491d() {
        View view = this.f32953a;
        return view instanceof ListView ? ((ListView) view).canScrollList(-1) : view.canScrollVertically(-1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 285) {
            return super.dispatchKeyEvent(keyEvent);
        }
        m35501u(true, true);
        return true;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f32960h.m2423a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f32960h.m2424b(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f32960h.m2425c(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f32960h.m2428f(i10, i11, i12, i13, iArr);
    }

    /* JADX INFO: renamed from: e */
    public final void m35492e() {
        this.f32974v = new C8604a(getContext());
        C8605b c8605b = new C8605b(getContext());
        this.f32940C = c8605b;
        c8605b.m35455l(1);
        this.f32974v.setImageDrawable(this.f32940C);
        this.f32974v.setVisibility(8);
        addView(this.f32974v);
    }

    /* JADX INFO: renamed from: f */
    public void m35493f(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        if (i14 == 0) {
            this.f32960h.m2427e(i10, i11, i12, i13, iArr, i14, iArr2);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m35494g() {
        if (this.f32953a == null) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (!childAt.equals(this.f32974v)) {
                    this.f32953a = childAt;
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i10, int i11) {
        int i12 = this.f32975w;
        if (i12 < 0) {
            return i11;
        }
        if (i11 == i10 - 1) {
            return i12;
        }
        return i11 >= i12 ? i11 + 1 : i11;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f32959g.m2462a();
    }

    public int getProgressCircleDiameter() {
        return this.f32947J;
    }

    public int getProgressViewEndOffset() {
        return this.f32938A;
    }

    public int getProgressViewStartOffset() {
        return this.f32978z;
    }

    /* JADX INFO: renamed from: h */
    public final void m35495h(float f10) {
        if (f10 > this.f32957e) {
            m35500t(true, true);
            return;
        }
        this.f32955c = false;
        this.f32940C.m35453j(0.0f, 0.0f);
        m35490c(this.f32966n, !this.f32971s ? new e() : null);
        this.f32940C.m35447d(false);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f32960h.m2432j();
    }

    @Override // androidx.core.view.InterfaceC0413v
    /* JADX INFO: renamed from: i */
    public void mo994i(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f32960h.m2434l();
    }

    @Override // androidx.core.view.InterfaceC0413v
    /* JADX INFO: renamed from: j */
    public void mo995j(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // androidx.core.view.InterfaceC0413v
    /* JADX INFO: renamed from: k */
    public void mo996k(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m35496l(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    @Override // androidx.core.view.InterfaceC0415w
    /* JADX INFO: renamed from: m */
    public void mo998m(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (i14 != 0) {
            return;
        }
        int i15 = iArr[1];
        m35493f(i10, i11, i12, i13, this.f32962j, i14, iArr);
        int i16 = i13 - (iArr[1] - i15);
        int i17 = i16 == 0 ? i13 + this.f32962j[1] : i16;
        if (i17 >= 0 || m35491d()) {
            return;
        }
        float fAbs = this.f32958f + Math.abs(i17);
        this.f32958f = fAbs;
        m35497p(fAbs);
        iArr[1] = iArr[1] + i16;
    }

    @Override // androidx.core.view.InterfaceC0413v
    /* JADX INFO: renamed from: n */
    public void mo999n(View view, int i10, int i11, int i12, int i13, int i14) {
        mo998m(view, i10, i11, i12, i13, i14, this.f32963k);
    }

    @Override // androidx.core.view.InterfaceC0413v
    /* JADX INFO: renamed from: o */
    public boolean mo1000o(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            return onStartNestedScroll(view, view2, i10);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m35499s();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0058  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        m35494g();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f32972t && actionMasked == 0) {
            this.f32972t = false;
        }
        if (!isEnabled() || this.f32972t || m35491d() || this.f32955c || this.f32964l) {
            return false;
        }
        if (actionMasked == 0) {
            setTargetOffsetTopAndBottom(this.f32978z - this.f32974v.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f32970r = pointerId;
            this.f32969q = false;
            int iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex < 0) {
                return false;
            }
            this.f32968p = motionEvent.getY(iFindPointerIndex);
        } else if (actionMasked == 1) {
            this.f32969q = false;
            this.f32970r = -1;
        } else if (actionMasked == 2) {
            int i10 = this.f32970r;
            if (i10 == -1) {
                Log.e(f32936P, "Got ACTION_MOVE event but don't have an active pointer id.");
                return false;
            }
            int iFindPointerIndex2 = motionEvent.findPointerIndex(i10);
            if (iFindPointerIndex2 < 0) {
                return false;
            }
            m35503w(motionEvent.getY(iFindPointerIndex2));
        } else if (actionMasked == 3) {
            this.f32969q = false;
            this.f32970r = -1;
        } else if (actionMasked == 6) {
            m35486r(motionEvent);
        }
        return this.f32969q;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f32953a == null) {
            m35494g();
        }
        View view = this.f32953a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f32974v.getMeasuredWidth();
        int measuredHeight2 = this.f32974v.getMeasuredHeight();
        int i14 = measuredWidth / 2;
        int i15 = measuredWidth2 / 2;
        int i16 = this.f32966n;
        this.f32974v.layout(i14 - i15, i16, i14 + i15, measuredHeight2 + i16);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f32953a == null) {
            m35494g();
        }
        View view = this.f32953a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.f32974v.measure(View.MeasureSpec.makeMeasureSpec(this.f32947J, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f32947J, 1073741824));
        this.f32975w = -1;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (getChildAt(i12) == this.f32974v) {
                this.f32975w = i12;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return dispatchNestedFling(f10, f11, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        if (i11 > 0) {
            float f10 = this.f32958f;
            if (f10 > 0.0f) {
                float f11 = i11;
                if (f11 > f10) {
                    iArr[1] = (int) f10;
                    this.f32958f = 0.0f;
                } else {
                    this.f32958f = f10 - f11;
                    iArr[1] = i11;
                }
                m35497p(this.f32958f);
            }
        }
        if (this.f32948K && i11 > 0 && this.f32958f == 0.0f && Math.abs(i11 - iArr[1]) > 0) {
            this.f32974v.setVisibility(8);
        }
        int[] iArr2 = this.f32961i;
        if (dispatchNestedPreScroll(i10 - iArr[0], i11 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        mo998m(view, i10, i11, i12, i13, 0, this.f32963k);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f32959g.m2463b(view, view2, i10);
        startNestedScroll(i10 & 2);
        this.f32958f = 0.0f;
        this.f32964l = true;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        k kVar = (k) parcelable;
        super.onRestoreInstanceState(kVar.getSuperState());
        setRefreshing(kVar.f32989a);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return new k(super.onSaveInstanceState(), this.f32955c);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return (!isEnabled() || this.f32972t || this.f32955c || (i10 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.f32959g.m2465d(view);
        this.f32964l = false;
        float f10 = this.f32958f;
        if (f10 > 0.0f) {
            m35495h(f10);
            this.f32958f = 0.0f;
        } else {
            post(new Runnable() { // from class: n5.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f32935a.m35499s();
                }
            });
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f32972t && actionMasked == 0) {
            this.f32972t = false;
        }
        if (!isEnabled() || this.f32972t || m35491d() || this.f32955c || this.f32964l) {
            return false;
        }
        if (actionMasked == 0) {
            this.f32970r = motionEvent.getPointerId(0);
            this.f32969q = false;
        } else {
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f32970r);
                if (iFindPointerIndex < 0) {
                    Log.e(f32936P, "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.f32969q) {
                    float y10 = (motionEvent.getY(iFindPointerIndex) - this.f32967o) * 0.5f;
                    this.f32969q = false;
                    m35495h(y10);
                }
                this.f32970r = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f32970r);
                if (iFindPointerIndex2 < 0) {
                    Log.e(f32936P, "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y11 = motionEvent.getY(iFindPointerIndex2);
                m35503w(y11);
                if (this.f32969q) {
                    float f10 = (y11 - this.f32967o) * 0.5f;
                    if (f10 <= 0.0f) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    m35497p(f10);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        Log.e(f32936P, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                        return false;
                    }
                    this.f32970r = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    m35486r(motionEvent);
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final void m35497p(float f10) {
        this.f32940C.m35447d(true);
        float fMin = Math.min(1.0f, Math.abs(f10 / this.f32957e));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f10) - this.f32957e;
        int i10 = this.f32939B;
        if (i10 <= 0) {
            i10 = this.f32948K ? this.f32938A - this.f32978z : this.f32938A;
        }
        float f11 = i10;
        double dMax = Math.max(0.0f, Math.min(fAbs, f11 * 2.0f) / f11) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i11 = this.f32978z + ((int) ((f11 * fMin) + (f11 * fPow * 2.0f)));
        if (this.f32974v.getVisibility() != 0) {
            this.f32974v.setVisibility(0);
        }
        if (!this.f32971s) {
            this.f32974v.setScaleX(1.0f);
            this.f32974v.setScaleY(1.0f);
        }
        if (this.f32971s) {
            setAnimationProgress(Math.min(1.0f, f10 / this.f32957e));
        }
        if (f10 < this.f32957e) {
            if (this.f32940C.getAlpha() > 76 && !m35496l(this.f32943F)) {
                m35505y();
            }
        } else if (this.f32940C.getAlpha() < 255 && !m35496l(this.f32944G)) {
            m35504x();
        }
        this.f32940C.m35453j(0.0f, Math.min(0.8f, fMax * 0.8f));
        this.f32940C.m35448e(Math.min(1.0f, fMax));
        this.f32940C.m35450g((((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i11 - this.f32966n);
    }

    /* JADX INFO: renamed from: q */
    public void m35498q(float f10) {
        int i10 = this.f32976x;
        setTargetOffsetTopAndBottom((i10 + ((int) ((this.f32978z - i10) * f10))) - this.f32974v.getTop());
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        View view;
        if (!this.f32949L || (view = this.f32953a) == null || C0400o0.m2250S(view)) {
            super.requestDisallowInterceptTouchEvent(z10);
        }
    }

    /* JADX INFO: renamed from: s */
    public void m35499s() {
        this.f32974v.clearAnimation();
        this.f32940C.stop();
        this.f32974v.setVisibility(8);
        setColorViewAlpha(255);
        if (this.f32971s) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.f32978z - this.f32966n);
        }
        this.f32966n = this.f32974v.getTop();
    }

    public void setAnimationProgress(float f10) {
        this.f32974v.setScaleX(f10);
        this.f32974v.setScaleY(f10);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        m35494g();
        this.f32940C.m35449f(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr2[i10] = C7418b.m30983c(context, iArr[i10]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i10) {
        this.f32957e = i10;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (z10) {
            return;
        }
        m35499s();
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z10) {
        this.f32949L = z10;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        this.f32960h.m2435m(z10);
    }

    public void setOnChildScrollUpCallback(i iVar) {
    }

    public void setOnRefreshListener(j jVar) {
        this.f32954b = jVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i10) {
        setProgressBackgroundColorSchemeResource(i10);
    }

    public void setProgressBackgroundColorSchemeColor(int i10) {
        this.f32974v.setBackgroundColor(i10);
    }

    public void setProgressBackgroundColorSchemeResource(int i10) {
        setProgressBackgroundColorSchemeColor(C7418b.m30983c(getContext(), i10));
    }

    public void setRefreshing(boolean z10) {
        m35501u(z10, false);
    }

    public void setSize(int i10) {
        if (i10 == 0 || i10 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i10 == 0) {
                this.f32947J = (int) (displayMetrics.density * 56.0f);
            } else {
                this.f32947J = (int) (displayMetrics.density * 40.0f);
            }
            this.f32974v.setImageDrawable(null);
            this.f32940C.m35455l(i10);
            this.f32974v.setImageDrawable(this.f32940C);
        }
    }

    public void setSlingshotDistance(int i10) {
        this.f32939B = i10;
    }

    public void setTargetOffsetTopAndBottom(int i10) {
        this.f32974v.bringToFront();
        C0400o0.m2255X(this.f32974v, i10);
        this.f32966n = this.f32974v.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return this.f32960h.m2437o(i10);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.f32960h.m2439q();
    }

    /* JADX INFO: renamed from: t */
    public final void m35500t(boolean z10, boolean z11) {
        if (this.f32955c != z10) {
            this.f32946I = z11;
            m35494g();
            this.f32955c = z10;
            if (z10) {
                m35489b(this.f32966n, this.f32950M);
            } else {
                m35506z(this.f32950M);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m35501u(boolean z10, boolean z11) {
        if (!z10 || this.f32955c == z10) {
            m35500t(z10, false);
            return;
        }
        this.f32955c = z10;
        setTargetOffsetTopAndBottom((!this.f32948K ? this.f32938A + this.f32978z : this.f32938A) - this.f32966n);
        this.f32946I = z11;
        m35488B(this.f32950M);
    }

    /* JADX INFO: renamed from: v */
    public final Animation m35502v(int i10, int i11) {
        d dVar = new d(i10, i11);
        dVar.setDuration(300L);
        this.f32974v.m35442b(null);
        this.f32974v.clearAnimation();
        this.f32974v.startAnimation(dVar);
        return dVar;
    }

    /* JADX INFO: renamed from: w */
    public final void m35503w(float f10) {
        float f11 = this.f32968p;
        float f12 = f10 - f11;
        int i10 = this.f32956d;
        if (f12 <= i10 || this.f32969q) {
            return;
        }
        this.f32967o = f11 + i10;
        this.f32969q = true;
        this.f32940C.setAlpha(76);
    }

    /* JADX INFO: renamed from: x */
    public final void m35504x() {
        this.f32944G = m35502v(this.f32940C.getAlpha(), 255);
    }

    /* JADX INFO: renamed from: y */
    public final void m35505y() {
        this.f32943F = m35502v(this.f32940C.getAlpha(), 76);
    }

    /* JADX INFO: renamed from: z */
    public void m35506z(Animation.AnimationListener animationListener) {
        c cVar = new c();
        this.f32942E = cVar;
        cVar.setDuration(150L);
        this.f32974v.m35442b(animationListener);
        this.f32974v.clearAnimation();
        this.f32974v.startAnimation(this.f32942E);
    }

    /* JADX INFO: renamed from: n5.d$k */
    public static class k extends View.BaseSavedState {
        public static final Parcelable.Creator<k> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public final boolean f32989a;

        /* JADX INFO: renamed from: n5.d$k$a */
        public class a implements Parcelable.Creator<k> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public k createFromParcel(Parcel parcel) {
                return new k(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public k[] newArray(int i10) {
                return new k[i10];
            }
        }

        public k(Parcelable parcelable, boolean z10) {
            super(parcelable);
            this.f32989a = z10;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f32989a ? (byte) 1 : (byte) 0);
        }

        public k(Parcel parcel) {
            super(parcel);
            this.f32989a = parcel.readByte() != 0;
        }
    }
}
