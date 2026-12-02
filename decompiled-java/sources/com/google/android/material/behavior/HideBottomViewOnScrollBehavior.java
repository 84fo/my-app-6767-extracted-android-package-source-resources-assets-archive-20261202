package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p074dd.C3707h;
import p217jc.C6833b;
import p245kc.C7098a;

/* JADX INFO: loaded from: classes2.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.AbstractC0325c<V> {

    /* JADX INFO: renamed from: j */
    public static final int f9697j = C6833b.f26280F;

    /* JADX INFO: renamed from: k */
    public static final int f9698k = C6833b.f26283I;

    /* JADX INFO: renamed from: l */
    public static final int f9699l = C6833b.f26290P;

    /* JADX INFO: renamed from: a */
    @NonNull
    public final LinkedHashSet<InterfaceC2603b> f9700a;

    /* JADX INFO: renamed from: b */
    public int f9701b;

    /* JADX INFO: renamed from: c */
    public int f9702c;

    /* JADX INFO: renamed from: d */
    public TimeInterpolator f9703d;

    /* JADX INFO: renamed from: e */
    public TimeInterpolator f9704e;

    /* JADX INFO: renamed from: f */
    public int f9705f;

    /* JADX INFO: renamed from: g */
    public int f9706g;

    /* JADX INFO: renamed from: h */
    public int f9707h;

    /* JADX INFO: renamed from: i */
    public ViewPropertyAnimator f9708i;

    /* JADX INFO: renamed from: com.google.android.material.behavior.HideBottomViewOnScrollBehavior$a */
    public class C2602a extends AnimatorListenerAdapter {
        public C2602a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f9708i = null;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.HideBottomViewOnScrollBehavior$b */
    public interface InterfaceC2603b {
        /* JADX INFO: renamed from: a */
        void m12373a(@NonNull View view, int i10);
    }

    public HideBottomViewOnScrollBehavior() {
        this.f9700a = new LinkedHashSet<>();
        this.f9705f = 0;
        this.f9706g = 2;
        this.f9707h = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: E */
    public boolean mo1843E(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view, @NonNull View view2, int i10, int i11) {
        return i10 == 2;
    }

    /* JADX INFO: renamed from: J */
    public final void m12364J(@NonNull V v8, int i10, long j10, TimeInterpolator timeInterpolator) {
        this.f9708i = v8.animate().translationY(i10).setInterpolator(timeInterpolator).setDuration(j10).setListener(new C2602a());
    }

    /* JADX INFO: renamed from: K */
    public boolean m12365K() {
        return this.f9706g == 1;
    }

    /* JADX INFO: renamed from: L */
    public boolean m12366L() {
        return this.f9706g == 2;
    }

    /* JADX INFO: renamed from: M */
    public void m12367M(@NonNull V v8, int i10) {
        this.f9707h = i10;
        if (this.f9706g == 1) {
            v8.setTranslationY(this.f9705f + i10);
        }
    }

    /* JADX INFO: renamed from: N */
    public void m12368N(@NonNull V v8) {
        m12369O(v8, true);
    }

    /* JADX INFO: renamed from: O */
    public void m12369O(@NonNull V v8, boolean z10) {
        if (m12365K()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f9708i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v8.clearAnimation();
        }
        m12372R(v8, 1);
        int i10 = this.f9705f + this.f9707h;
        if (z10) {
            m12364J(v8, i10, this.f9702c, this.f9704e);
        } else {
            v8.setTranslationY(i10);
        }
    }

    /* JADX INFO: renamed from: P */
    public void m12370P(@NonNull V v8) {
        m12371Q(v8, true);
    }

    /* JADX INFO: renamed from: Q */
    public void m12371Q(@NonNull V v8, boolean z10) {
        if (m12366L()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f9708i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v8.clearAnimation();
        }
        m12372R(v8, 2);
        if (z10) {
            m12364J(v8, 0, this.f9701b, this.f9703d);
        } else {
            v8.setTranslationY(0);
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m12372R(@NonNull V v8, int i10) {
        this.f9706g = i10;
        Iterator<InterfaceC2603b> it = this.f9700a.iterator();
        while (it.hasNext()) {
            it.next().m12373a(v8, this.f9706g);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: p */
    public boolean mo1858p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, int i10) {
        this.f9705f = v8.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v8.getLayoutParams()).bottomMargin;
        this.f9701b = C3707h.m19257f(v8.getContext(), f9697j, 225);
        this.f9702c = C3707h.m19257f(v8.getContext(), f9698k, 175);
        Context context = v8.getContext();
        int i11 = f9699l;
        this.f9703d = C3707h.m19258g(context, i11, C7098a.f27840d);
        this.f9704e = C3707h.m19258g(v8.getContext(), i11, C7098a.f27839c);
        return super.mo1858p(coordinatorLayout, v8, i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: x */
    public void mo1866x(CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
        if (i11 > 0) {
            m12368N(v8);
        } else if (i11 < 0) {
            m12370P(v8);
        }
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9700a = new LinkedHashSet<>();
        this.f9705f = 0;
        this.f9706g = 2;
        this.f9707h = 0;
    }
}
