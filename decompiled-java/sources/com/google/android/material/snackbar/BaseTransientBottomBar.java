package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0359a;
import androidx.core.view.C0400o0;
import androidx.core.view.InterfaceC0419y;
import androidx.core.view.WindowInsetsCompat;
import bd.C1200o;
import bd.C1203r;
import bd.C1205t;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import id.C6502g;
import id.C6506k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import p074dd.C3707h;
import p129fd.C5155c;
import p217jc.C6833b;
import p217jc.C6835d;
import p217jc.C6839h;
import p217jc.C6842k;
import p245kc.C7098a;
import p246kd.InterfaceC7109a;
import p333od.C9636a;
import p374q2.C10220a;
import p580y2.C13038p;
import vc.C12025a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* JADX INFO: renamed from: a */
    public final int f10531a;

    /* JADX INFO: renamed from: b */
    public final int f10532b;

    /* JADX INFO: renamed from: c */
    public final int f10533c;

    /* JADX INFO: renamed from: d */
    public final TimeInterpolator f10534d;

    /* JADX INFO: renamed from: e */
    public final TimeInterpolator f10535e;

    /* JADX INFO: renamed from: f */
    public final TimeInterpolator f10536f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final ViewGroup f10537g;

    /* JADX INFO: renamed from: h */
    public final Context f10538h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final C2717t f10539i;

    /* JADX INFO: renamed from: j */
    @NonNull
    public final InterfaceC7109a f10540j;

    /* JADX INFO: renamed from: k */
    public int f10541k;

    /* JADX INFO: renamed from: l */
    public boolean f10542l;

    /* JADX INFO: renamed from: m */
    public ViewOnAttachStateChangeListenerC2714q f10543m;

    /* JADX INFO: renamed from: p */
    public int f10546p;

    /* JADX INFO: renamed from: q */
    public int f10547q;

    /* JADX INFO: renamed from: r */
    public int f10548r;

    /* JADX INFO: renamed from: s */
    public int f10549s;

    /* JADX INFO: renamed from: t */
    public int f10550t;

    /* JADX INFO: renamed from: u */
    public int f10551u;

    /* JADX INFO: renamed from: v */
    public boolean f10552v;

    /* JADX INFO: renamed from: w */
    public List<AbstractC2715r<B>> f10553w;

    /* JADX INFO: renamed from: x */
    public Behavior f10554x;

    /* JADX INFO: renamed from: y */
    public final AccessibilityManager f10555y;

    /* JADX INFO: renamed from: A */
    public static final TimeInterpolator f10524A = C7098a.f27838b;

    /* JADX INFO: renamed from: B */
    public static final TimeInterpolator f10525B = C7098a.f27837a;

    /* JADX INFO: renamed from: C */
    public static final TimeInterpolator f10526C = C7098a.f27840d;

    /* JADX INFO: renamed from: E */
    public static final boolean f10528E = false;

    /* JADX INFO: renamed from: F */
    public static final int[] f10529F = {C6833b.f26296V};

    /* JADX INFO: renamed from: G */
    public static final String f10530G = BaseTransientBottomBar.class.getSimpleName();

    /* JADX INFO: renamed from: D */
    @NonNull
    public static final Handler f10527D = new Handler(Looper.getMainLooper(), new C2705h());

    /* JADX INFO: renamed from: n */
    public boolean f10544n = false;

    /* JADX INFO: renamed from: o */
    public final Runnable f10545o = new RunnableC2706i();

    /* JADX INFO: renamed from: z */
    @NonNull
    public C2719a.b f10556z = new C2709l();

    public static class Behavior extends SwipeDismissBehavior<View> {

        /* JADX INFO: renamed from: l */
        @NonNull
        public final C2716s f10557l = new C2716s(this);

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        /* JADX INFO: renamed from: J */
        public boolean mo12378J(View view) {
            return this.f10557l.m13402a(view);
        }

        /* JADX INFO: renamed from: U */
        public final void m13394U(@NonNull BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f10557l.m13404c(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
        /* JADX INFO: renamed from: o */
        public boolean mo1857o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            this.f10557l.m13403b(coordinatorLayout, view, motionEvent);
            return super.mo1857o(coordinatorLayout, view, motionEvent);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$a */
    public class C2698a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f10558a;

        public C2698a(int i10) {
            this.f10558a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m13373R(this.f10558a);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$b */
    public class C2699b implements ValueAnimator.AnimatorUpdateListener {
        public C2699b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f10539i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$c */
    public class C2700c implements ValueAnimator.AnimatorUpdateListener {
        public C2700c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.f10539i.setScaleX(fFloatValue);
            BaseTransientBottomBar.this.f10539i.setScaleY(fFloatValue);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$d */
    public class C2701d extends AnimatorListenerAdapter {
        public C2701d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m13374S();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f10540j.mo13420a(BaseTransientBottomBar.this.f10533c - BaseTransientBottomBar.this.f10531a, BaseTransientBottomBar.this.f10531a);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$e */
    public class C2702e implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public int f10563a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f10564b;

        public C2702e(int i10) {
            this.f10564b = i10;
            this.f10563a = i10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.f10528E) {
                C0400o0.m2255X(BaseTransientBottomBar.this.f10539i, iIntValue - this.f10563a);
            } else {
                BaseTransientBottomBar.this.f10539i.setTranslationY(iIntValue);
            }
            this.f10563a = iIntValue;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$f */
    public class C2703f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f10566a;

        public C2703f(int i10) {
            this.f10566a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m13373R(this.f10566a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f10540j.mo13421b(0, BaseTransientBottomBar.this.f10532b);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$g */
    public class C2704g implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public int f10568a = 0;

        public C2704g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.f10528E) {
                C0400o0.m2255X(BaseTransientBottomBar.this.f10539i, iIntValue - this.f10568a);
            } else {
                BaseTransientBottomBar.this.f10539i.setTranslationY(iIntValue);
            }
            this.f10568a = iIntValue;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$h */
    public class C2705h implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                ((BaseTransientBottomBar) message.obj).m13382a0();
                return true;
            }
            if (i10 != 1) {
                return false;
            }
            ((BaseTransientBottomBar) message.obj).m13367L(message.arg1);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$i */
    public class RunnableC2706i implements Runnable {
        public RunnableC2706i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f10539i == null || baseTransientBottomBar.f10538h == null) {
                return;
            }
            int iHeight = (C1205t.m6610a(BaseTransientBottomBar.this.f10538h).height() - BaseTransientBottomBar.this.m13365J()) + ((int) BaseTransientBottomBar.this.f10539i.getTranslationY());
            if (iHeight >= BaseTransientBottomBar.this.f10550t) {
                BaseTransientBottomBar baseTransientBottomBar2 = BaseTransientBottomBar.this;
                baseTransientBottomBar2.f10551u = baseTransientBottomBar2.f10550t;
                return;
            }
            ViewGroup.LayoutParams layoutParams = BaseTransientBottomBar.this.f10539i.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                Log.w(BaseTransientBottomBar.f10530G, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                return;
            }
            BaseTransientBottomBar baseTransientBottomBar3 = BaseTransientBottomBar.this;
            baseTransientBottomBar3.f10551u = baseTransientBottomBar3.f10550t;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += BaseTransientBottomBar.this.f10550t - iHeight;
            BaseTransientBottomBar.this.f10539i.requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$j */
    public class C2707j implements InterfaceC0419y {
        public C2707j() {
        }

        @Override // androidx.core.view.InterfaceC0419y
        @NonNull
        /* JADX INFO: renamed from: J */
        public WindowInsetsCompat mo1838J(View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
            BaseTransientBottomBar.this.f10546p = windowInsetsCompat.getSystemWindowInsetBottom();
            BaseTransientBottomBar.this.f10547q = windowInsetsCompat.getSystemWindowInsetLeft();
            BaseTransientBottomBar.this.f10548r = windowInsetsCompat.getSystemWindowInsetRight();
            BaseTransientBottomBar.this.m13388g0();
            return windowInsetsCompat;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$k */
    public class C2708k extends C0359a {
        public C2708k() {
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: g */
        public void mo2041g(View view, @NonNull C13038p c13038p) {
            super.mo2041g(view, c13038p);
            c13038p.m49753a(1048576);
            c13038p.m49783q0(true);
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: j */
        public boolean mo2044j(View view, int i10, Bundle bundle) {
            if (i10 != 1048576) {
                return super.mo2044j(view, i10, bundle);
            }
            BaseTransientBottomBar.this.mo13356A();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$l */
    public class C2709l implements C2719a.b {
        public C2709l() {
        }

        @Override // com.google.android.material.snackbar.C2719a.b
        /* JADX INFO: renamed from: a */
        public void mo13395a(int i10) {
            Handler handler = BaseTransientBottomBar.f10527D;
            handler.sendMessage(handler.obtainMessage(1, i10, 0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.C2719a.b
        public void show() {
            Handler handler = BaseTransientBottomBar.f10527D;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$m */
    public class RunnableC2710m implements Runnable {
        public RunnableC2710m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar.this.m13373R(3);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$n */
    public class C2711n implements SwipeDismissBehavior.InterfaceC2606c {
        public C2711n() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.InterfaceC2606c
        /* JADX INFO: renamed from: a */
        public void mo12394a(@NonNull View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.m13357B(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.InterfaceC2606c
        /* JADX INFO: renamed from: b */
        public void mo12395b(int i10) {
            if (i10 == 0) {
                C2719a.m13424c().m13434k(BaseTransientBottomBar.this.f10556z);
            } else if (i10 == 1 || i10 == 2) {
                C2719a.m13424c().m13433j(BaseTransientBottomBar.this.f10556z);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$o */
    public class RunnableC2712o implements Runnable {
        public RunnableC2712o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2717t c2717t = BaseTransientBottomBar.this.f10539i;
            if (c2717t == null) {
                return;
            }
            if (c2717t.getParent() != null) {
                BaseTransientBottomBar.this.f10539i.setVisibility(0);
            }
            if (BaseTransientBottomBar.this.f10539i.getAnimationMode() == 1) {
                BaseTransientBottomBar.this.m13384c0();
            } else {
                BaseTransientBottomBar.this.m13386e0();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$p */
    public class C2713p extends AnimatorListenerAdapter {
        public C2713p() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m13374S();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$q */
    public static class ViewOnAttachStateChangeListenerC2714q implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a */
        @NonNull
        public final WeakReference<BaseTransientBottomBar> f10578a;

        /* JADX INFO: renamed from: b */
        @NonNull
        public final WeakReference<View> f10579b;

        public ViewOnAttachStateChangeListenerC2714q(@NonNull BaseTransientBottomBar baseTransientBottomBar, @NonNull View view) {
            this.f10578a = new WeakReference<>(baseTransientBottomBar);
            this.f10579b = new WeakReference<>(view);
        }

        /* JADX INFO: renamed from: a */
        public static ViewOnAttachStateChangeListenerC2714q m13396a(@NonNull BaseTransientBottomBar baseTransientBottomBar, @NonNull View view) {
            ViewOnAttachStateChangeListenerC2714q viewOnAttachStateChangeListenerC2714q = new ViewOnAttachStateChangeListenerC2714q(baseTransientBottomBar, view);
            if (C0400o0.m2248Q(view)) {
                C1203r.m6595b(view, viewOnAttachStateChangeListenerC2714q);
            }
            view.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC2714q);
            return viewOnAttachStateChangeListenerC2714q;
        }

        /* JADX INFO: renamed from: b */
        public View m13397b() {
            return this.f10579b.get();
        }

        /* JADX INFO: renamed from: c */
        public void m13398c() {
            if (this.f10579b.get() != null) {
                this.f10579b.get().removeOnAttachStateChangeListener(this);
                C1203r.m6603j(this.f10579b.get(), this);
            }
            this.f10579b.clear();
            this.f10578a.clear();
        }

        /* JADX INFO: renamed from: d */
        public final boolean m13399d() {
            if (this.f10578a.get() != null) {
                return false;
            }
            m13398c();
            return true;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (m13399d() || !this.f10578a.get().f10544n) {
                return;
            }
            this.f10578a.get().m13375T();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (m13399d()) {
                return;
            }
            C1203r.m6595b(view, this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (m13399d()) {
                return;
            }
            C1203r.m6603j(view, this);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$r */
    public static abstract class AbstractC2715r<B> {
        /* JADX INFO: renamed from: a */
        public void mo13400a(B b, int i10) {
        }

        /* JADX INFO: renamed from: b */
        public void mo13401b(B b) {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$s */
    public static class C2716s {

        /* JADX INFO: renamed from: a */
        public C2719a.b f10580a;

        public C2716s(@NonNull SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.m12382Q(0.1f);
            swipeDismissBehavior.m12380O(0.6f);
            swipeDismissBehavior.m12383R(0);
        }

        /* JADX INFO: renamed from: a */
        public boolean m13402a(View view) {
            return view instanceof C2717t;
        }

        /* JADX INFO: renamed from: b */
        public void m13403b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.m1802B(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    C2719a.m13424c().m13433j(this.f10580a);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                C2719a.m13424c().m13434k(this.f10580a);
            }
        }

        /* JADX INFO: renamed from: c */
        public void m13404c(@NonNull BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f10580a = baseTransientBottomBar.f10556z;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$t */
    public static class C2717t extends FrameLayout {

        /* JADX INFO: renamed from: l */
        public static final View.OnTouchListener f10581l = new a();

        /* JADX INFO: renamed from: a */
        public BaseTransientBottomBar<?> f10582a;

        /* JADX INFO: renamed from: b */
        public C6506k f10583b;

        /* JADX INFO: renamed from: c */
        public int f10584c;

        /* JADX INFO: renamed from: d */
        public final float f10585d;

        /* JADX INFO: renamed from: e */
        public final float f10586e;

        /* JADX INFO: renamed from: f */
        public final int f10587f;

        /* JADX INFO: renamed from: g */
        public final int f10588g;

        /* JADX INFO: renamed from: h */
        public ColorStateList f10589h;

        /* JADX INFO: renamed from: i */
        public PorterDuff.Mode f10590i;

        /* JADX INFO: renamed from: j */
        public Rect f10591j;

        /* JADX INFO: renamed from: k */
        public boolean f10592k;

        /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$t$a */
        public class a implements View.OnTouchListener {
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        public C2717t(@NonNull Context context, AttributeSet attributeSet) {
            super(C9636a.m38607c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C6842k.f26656L5);
            if (typedArrayObtainStyledAttributes.hasValue(C6842k.f26719S5)) {
                C0400o0.m2299u0(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(C6842k.f26719S5, 0));
            }
            this.f10584c = typedArrayObtainStyledAttributes.getInt(C6842k.f26683O5, 0);
            if (typedArrayObtainStyledAttributes.hasValue(C6842k.f26737U5) || typedArrayObtainStyledAttributes.hasValue(C6842k.f26746V5)) {
                this.f10583b = C6506k.m27741e(context2, attributeSet, 0, 0).m27781m();
            }
            this.f10585d = typedArrayObtainStyledAttributes.getFloat(C6842k.f26692P5, 1.0f);
            setBackgroundTintList(C5155c.m24055a(context2, typedArrayObtainStyledAttributes, C6842k.f26701Q5));
            setBackgroundTintMode(C1203r.m6602i(typedArrayObtainStyledAttributes.getInt(C6842k.f26710R5, -1), PorterDuff.Mode.SRC_IN));
            this.f10586e = typedArrayObtainStyledAttributes.getFloat(C6842k.f26674N5, 1.0f);
            this.f10587f = typedArrayObtainStyledAttributes.getDimensionPixelSize(C6842k.f26665M5, -1);
            this.f10588g = typedArrayObtainStyledAttributes.getDimensionPixelSize(C6842k.f26728T5, -1);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(f10581l);
            setFocusable(true);
            if (getBackground() == null) {
                C0400o0.m2291q0(this, m13408d());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseTransientBottomBar(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f10582a = baseTransientBottomBar;
        }

        /* JADX INFO: renamed from: c */
        public void m13407c(ViewGroup viewGroup) {
            this.f10592k = true;
            viewGroup.addView(this);
            this.f10592k = false;
        }

        @NonNull
        /* JADX INFO: renamed from: d */
        public final Drawable m13408d() {
            int iM46595k = C12025a.m46595k(this, C6833b.f26324o, C6833b.f26319j, getBackgroundOverlayColorAlpha());
            C6506k c6506k = this.f10583b;
            Drawable drawableM13355z = c6506k != null ? BaseTransientBottomBar.m13355z(iM46595k, c6506k) : BaseTransientBottomBar.m13354y(iM46595k, getResources());
            if (this.f10589h == null) {
                return C10220a.m40955r(drawableM13355z);
            }
            Drawable drawableM40955r = C10220a.m40955r(drawableM13355z);
            C10220a.m40952o(drawableM40955r, this.f10589h);
            return drawableM40955r;
        }

        /* JADX INFO: renamed from: e */
        public final void m13409e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f10591j = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        public float getActionTextColorAlpha() {
            return this.f10586e;
        }

        public int getAnimationMode() {
            return this.f10584c;
        }

        public float getBackgroundOverlayColorAlpha() {
            return this.f10585d;
        }

        public int getMaxInlineActionWidth() {
            return this.f10588g;
        }

        public int getMaxWidth() {
            return this.f10587f;
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f10582a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m13370O();
            }
            C0400o0.m2277j0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f10582a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m13371P();
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f10582a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m13372Q();
            }
        }

        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (this.f10587f > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = this.f10587f;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
                }
            }
        }

        public void setAnimationMode(int i10) {
            this.f10584c = i10;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f10589h != null) {
                drawable = C10220a.m40955r(drawable.mutate());
                C10220a.m40952o(drawable, this.f10589h);
                C10220a.m40953p(drawable, this.f10590i);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f10589h = colorStateList;
            if (getBackground() != null) {
                Drawable drawableM40955r = C10220a.m40955r(getBackground().mutate());
                C10220a.m40952o(drawableM40955r, colorStateList);
                C10220a.m40953p(drawableM40955r, this.f10590i);
                if (drawableM40955r != getBackground()) {
                    super.setBackgroundDrawable(drawableM40955r);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f10590i = mode;
            if (getBackground() != null) {
                Drawable drawableM40955r = C10220a.m40955r(getBackground().mutate());
                C10220a.m40953p(drawableM40955r, mode);
                if (drawableM40955r != getBackground()) {
                    super.setBackgroundDrawable(drawableM40955r);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.f10592k || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            m13409e((ViewGroup.MarginLayoutParams) layoutParams);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f10582a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m13388g0();
            }
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f10581l);
            super.setOnClickListener(onClickListener);
        }
    }

    public BaseTransientBottomBar(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull View view, @NonNull InterfaceC7109a interfaceC7109a) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        }
        if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (interfaceC7109a == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.f10537g = viewGroup;
        this.f10540j = interfaceC7109a;
        this.f10538h = context;
        C1200o.m6576a(context);
        C2717t c2717t = (C2717t) LayoutInflater.from(context).inflate(m13363H(), viewGroup, false);
        this.f10539i = c2717t;
        c2717t.setBaseTransientBottomBar(this);
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
            snackbarContentLayout.m13422c(c2717t.getActionTextColorAlpha());
            snackbarContentLayout.setMaxInlineActionWidth(c2717t.getMaxInlineActionWidth());
        }
        c2717t.addView(view);
        C0400o0.m2287o0(c2717t, 1);
        C0400o0.m2303w0(c2717t, 1);
        C0400o0.m2301v0(c2717t, true);
        C0400o0.m2222A0(c2717t, new C2707j());
        C0400o0.m2283m0(c2717t, new C2708k());
        this.f10555y = (AccessibilityManager) context.getSystemService("accessibility");
        this.f10533c = C3707h.m19257f(context, C6833b.f26280F, 250);
        this.f10531a = C3707h.m19257f(context, C6833b.f26280F, 150);
        this.f10532b = C3707h.m19257f(context, C6833b.f26281G, 75);
        this.f10534d = C3707h.m19258g(context, C6833b.f26290P, f10525B);
        this.f10536f = C3707h.m19258g(context, C6833b.f26290P, f10526C);
        this.f10535e = C3707h.m19258g(context, C6833b.f26290P, f10524A);
    }

    @NonNull
    /* JADX INFO: renamed from: y */
    public static GradientDrawable m13354y(int i10, @NonNull Resources resources) {
        float dimension = resources.getDimension(C6835d.f26387h0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }

    @NonNull
    /* JADX INFO: renamed from: z */
    public static C6502g m13355z(int i10, @NonNull C6506k c6506k) {
        C6502g c6502g = new C6502g(c6506k);
        c6502g.m27694a0(ColorStateList.valueOf(i10));
        return c6502g;
    }

    /* JADX INFO: renamed from: A */
    public void mo13356A() {
        m13357B(3);
    }

    /* JADX INFO: renamed from: B */
    public void m13357B(int i10) {
        C2719a.m13424c().m13426b(this.f10556z, i10);
    }

    /* JADX INFO: renamed from: C */
    public final ValueAnimator m13358C(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f10534d);
        valueAnimatorOfFloat.addUpdateListener(new C2699b());
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: D */
    public View m13359D() {
        ViewOnAttachStateChangeListenerC2714q viewOnAttachStateChangeListenerC2714q = this.f10543m;
        if (viewOnAttachStateChangeListenerC2714q == null) {
            return null;
        }
        return viewOnAttachStateChangeListenerC2714q.m13397b();
    }

    /* JADX INFO: renamed from: E */
    public int mo13360E() {
        return this.f10541k;
    }

    @NonNull
    /* JADX INFO: renamed from: F */
    public SwipeDismissBehavior<? extends View> m13361F() {
        return new Behavior();
    }

    /* JADX INFO: renamed from: G */
    public final ValueAnimator m13362G(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f10536f);
        valueAnimatorOfFloat.addUpdateListener(new C2700c());
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: H */
    public int m13363H() {
        return m13366K() ? C6839h.f26494t : C6839h.f26476b;
    }

    /* JADX INFO: renamed from: I */
    public final int m13364I() {
        int height = this.f10539i.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f10539i.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    /* JADX INFO: renamed from: J */
    public final int m13365J() {
        int[] iArr = new int[2];
        this.f10539i.getLocationInWindow(iArr);
        return iArr[1] + this.f10539i.getHeight();
    }

    /* JADX INFO: renamed from: K */
    public boolean m13366K() {
        TypedArray typedArrayObtainStyledAttributes = this.f10538h.obtainStyledAttributes(f10529F);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    /* JADX INFO: renamed from: L */
    public final void m13367L(int i10) {
        if (m13379X() && this.f10539i.getVisibility() == 0) {
            m13391w(i10);
        } else {
            m13373R(i10);
        }
    }

    /* JADX INFO: renamed from: M */
    public boolean m13368M() {
        return C2719a.m13424c().m13428e(this.f10556z);
    }

    /* JADX INFO: renamed from: N */
    public final boolean m13369N() {
        ViewGroup.LayoutParams layoutParams = this.f10539i.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.C0328f) && (((CoordinatorLayout.C0328f) layoutParams).m1874f() instanceof SwipeDismissBehavior);
    }

    /* JADX INFO: renamed from: O */
    public void m13370O() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = this.f10539i.getRootWindowInsets()) == null) {
            return;
        }
        this.f10550t = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
        m13388g0();
    }

    /* JADX INFO: renamed from: P */
    public void m13371P() {
        if (m13368M()) {
            f10527D.post(new RunnableC2710m());
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m13372Q() {
        if (this.f10552v) {
            m13383b0();
            this.f10552v = false;
        }
    }

    /* JADX INFO: renamed from: R */
    public void m13373R(int i10) {
        C2719a.m13424c().m13431h(this.f10556z);
        List<AbstractC2715r<B>> list = this.f10553w;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f10553w.get(size).mo13400a(this, i10);
            }
        }
        ViewParent parent = this.f10539i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f10539i);
        }
    }

    /* JADX INFO: renamed from: S */
    public void m13374S() {
        C2719a.m13424c().m13432i(this.f10556z);
        List<AbstractC2715r<B>> list = this.f10553w;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f10553w.get(size).mo13401b(this);
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m13375T() {
        this.f10549s = m13392x();
        m13388g0();
    }

    @NonNull
    /* JADX INFO: renamed from: U */
    public B m13376U(View view) {
        ViewOnAttachStateChangeListenerC2714q viewOnAttachStateChangeListenerC2714q = this.f10543m;
        if (viewOnAttachStateChangeListenerC2714q != null) {
            viewOnAttachStateChangeListenerC2714q.m13398c();
        }
        this.f10543m = view == null ? null : ViewOnAttachStateChangeListenerC2714q.m13396a(this, view);
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: V */
    public B m13377V(int i10) {
        this.f10541k = i10;
        return this;
    }

    /* JADX INFO: renamed from: W */
    public final void m13378W(CoordinatorLayout.C0328f c0328f) {
        SwipeDismissBehavior<? extends View> swipeDismissBehaviorM13361F = this.f10554x;
        if (swipeDismissBehaviorM13361F == null) {
            swipeDismissBehaviorM13361F = m13361F();
        }
        if (swipeDismissBehaviorM13361F instanceof Behavior) {
            ((Behavior) swipeDismissBehaviorM13361F).m13394U(this);
        }
        swipeDismissBehaviorM13361F.m12381P(new C2711n());
        c0328f.m1883o(swipeDismissBehaviorM13361F);
        if (m13359D() == null) {
            c0328f.f1947g = 80;
        }
    }

    /* JADX INFO: renamed from: X */
    public boolean m13379X() {
        AccessibilityManager accessibilityManager = this.f10555y;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m13380Y() {
        return this.f10550t > 0 && !this.f10542l && m13369N();
    }

    /* JADX INFO: renamed from: Z */
    public void mo13381Z() {
        C2719a.m13424c().m13436m(mo13360E(), this.f10556z);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m13382a0() {
        if (this.f10539i.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f10539i.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0328f) {
                m13378W((CoordinatorLayout.C0328f) layoutParams);
            }
            this.f10539i.m13407c(this.f10537g);
            m13375T();
            this.f10539i.setVisibility(4);
        }
        if (C0400o0.m2249R(this.f10539i)) {
            m13383b0();
        } else {
            this.f10552v = true;
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m13383b0() {
        if (m13379X()) {
            m13390v();
            return;
        }
        if (this.f10539i.getParent() != null) {
            this.f10539i.setVisibility(0);
        }
        m13374S();
    }

    /* JADX INFO: renamed from: c0 */
    public final void m13384c0() {
        ValueAnimator valueAnimatorM13358C = m13358C(0.0f, 1.0f);
        ValueAnimator valueAnimatorM13362G = m13362G(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorM13358C, valueAnimatorM13362G);
        animatorSet.setDuration(this.f10531a);
        animatorSet.addListener(new C2713p());
        animatorSet.start();
    }

    /* JADX INFO: renamed from: d0 */
    public final void m13385d0(int i10) {
        ValueAnimator valueAnimatorM13358C = m13358C(1.0f, 0.0f);
        valueAnimatorM13358C.setDuration(this.f10532b);
        valueAnimatorM13358C.addListener(new C2698a(i10));
        valueAnimatorM13358C.start();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m13386e0() {
        int iM13364I = m13364I();
        if (f10528E) {
            C0400o0.m2255X(this.f10539i, iM13364I);
        } else {
            this.f10539i.setTranslationY(iM13364I);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(iM13364I, 0);
        valueAnimator.setInterpolator(this.f10535e);
        valueAnimator.setDuration(this.f10533c);
        valueAnimator.addListener(new C2701d());
        valueAnimator.addUpdateListener(new C2702e(iM13364I));
        valueAnimator.start();
    }

    /* JADX INFO: renamed from: f0 */
    public final void m13387f0(int i10) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, m13364I());
        valueAnimator.setInterpolator(this.f10535e);
        valueAnimator.setDuration(this.f10533c);
        valueAnimator.addListener(new C2703f(i10));
        valueAnimator.addUpdateListener(new C2704g());
        valueAnimator.start();
    }

    /* JADX INFO: renamed from: g0 */
    public final void m13388g0() {
        ViewGroup.LayoutParams layoutParams = this.f10539i.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            Log.w(f10530G, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        if (this.f10539i.f10591j == null) {
            Log.w(f10530G, "Unable to update margins because original view margins are not set");
            return;
        }
        if (this.f10539i.getParent() == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i10 = this.f10539i.f10591j.bottom + (m13359D() != null ? this.f10549s : this.f10546p);
        int i11 = this.f10539i.f10591j.left + this.f10547q;
        int i12 = this.f10539i.f10591j.right + this.f10548r;
        int i13 = this.f10539i.f10591j.top;
        boolean z10 = (marginLayoutParams.bottomMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12 && marginLayoutParams.topMargin == i13) ? false : true;
        if (z10) {
            marginLayoutParams.bottomMargin = i10;
            marginLayoutParams.leftMargin = i11;
            marginLayoutParams.rightMargin = i12;
            marginLayoutParams.topMargin = i13;
            this.f10539i.requestLayout();
        }
        if ((z10 || this.f10551u != this.f10550t) && Build.VERSION.SDK_INT >= 29 && m13380Y()) {
            this.f10539i.removeCallbacks(this.f10545o);
            this.f10539i.post(this.f10545o);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: u */
    public B m13389u(AbstractC2715r<B> abstractC2715r) {
        if (abstractC2715r == null) {
            return this;
        }
        if (this.f10553w == null) {
            this.f10553w = new ArrayList();
        }
        this.f10553w.add(abstractC2715r);
        return this;
    }

    /* JADX INFO: renamed from: v */
    public void m13390v() {
        this.f10539i.post(new RunnableC2712o());
    }

    /* JADX INFO: renamed from: w */
    public final void m13391w(int i10) {
        if (this.f10539i.getAnimationMode() == 1) {
            m13385d0(i10);
        } else {
            m13387f0(i10);
        }
    }

    /* JADX INFO: renamed from: x */
    public final int m13392x() {
        if (m13359D() == null) {
            return 0;
        }
        int[] iArr = new int[2];
        m13359D().getLocationOnScreen(iArr);
        int i10 = iArr[1];
        int[] iArr2 = new int[2];
        this.f10537g.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.f10537g.getHeight()) - i10;
    }
}
