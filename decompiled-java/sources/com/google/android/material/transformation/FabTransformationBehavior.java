package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0400o0;
import cd.C1532a;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
import p217jc.C6837f;
import p245kc.C7098a;
import p245kc.C7099b;
import p245kc.C7100c;
import p245kc.C7101d;
import p245kc.C7102e;
import p245kc.C7105h;
import p245kc.C7106i;
import p245kc.C7107j;
import p363pd.C9984a;
import p363pd.C9985b;
import tc.C11313a;
import tc.C11315c;
import tc.InterfaceC11316d;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: c */
    public final Rect f10816c;

    /* JADX INFO: renamed from: d */
    public final RectF f10817d;

    /* JADX INFO: renamed from: e */
    public final RectF f10818e;

    /* JADX INFO: renamed from: f */
    public final int[] f10819f;

    /* JADX INFO: renamed from: g */
    public float f10820g;

    /* JADX INFO: renamed from: h */
    public float f10821h;

    /* JADX INFO: renamed from: com.google.android.material.transformation.FabTransformationBehavior$a */
    public class C2750a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f10822a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f10823b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ View f10824c;

        public C2750a(boolean z10, View view, View view2) {
            this.f10822a = z10;
            this.f10823b = view;
            this.f10824c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f10822a) {
                return;
            }
            this.f10823b.setVisibility(4);
            this.f10824c.setAlpha(1.0f);
            this.f10824c.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f10822a) {
                this.f10823b.setVisibility(0);
                this.f10824c.setAlpha(0.0f);
                this.f10824c.setVisibility(4);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.transformation.FabTransformationBehavior$b */
    public class C2751b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f10826a;

        public C2751b(View view) {
            this.f10826a = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f10826a.invalidate();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.transformation.FabTransformationBehavior$c */
    public class C2752c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC11316d f10828a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Drawable f10829b;

        public C2752c(InterfaceC11316d interfaceC11316d, Drawable drawable) {
            this.f10828a = interfaceC11316d;
            this.f10829b = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f10828a.setCircularRevealOverlayDrawable(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f10828a.setCircularRevealOverlayDrawable(this.f10829b);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.transformation.FabTransformationBehavior$d */
    public class C2753d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC11316d f10831a;

        public C2753d(InterfaceC11316d interfaceC11316d) {
            this.f10831a = interfaceC11316d;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            InterfaceC11316d.e revealInfo = this.f10831a.getRevealInfo();
            revealInfo.f41699c = Float.MAX_VALUE;
            this.f10831a.setRevealInfo(revealInfo);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.transformation.FabTransformationBehavior$e */
    public static class C2754e {

        /* JADX INFO: renamed from: a */
        public C7105h f10833a;

        /* JADX INFO: renamed from: b */
        public C7107j f10834b;
    }

    public FabTransformationBehavior() {
        this.f10816c = new Rect();
        this.f10817d = new RectF();
        this.f10818e = new RectF();
        this.f10819f = new int[2];
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    @NonNull
    /* JADX INFO: renamed from: N */
    public AnimatorSet mo13681N(@NonNull View view, @NonNull View view2, boolean z10, boolean z11) {
        C2754e c2754eMo13702i0 = mo13702i0(view2.getContext(), z10);
        if (z10) {
            this.f10820g = view.getTranslationX();
            this.f10821h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        m13695b0(view, view2, z10, z11, c2754eMo13702i0, arrayList, arrayList2);
        RectF rectF = this.f10817d;
        m13700g0(view, view2, z10, z11, c2754eMo13702i0, arrayList, arrayList2, rectF);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        m13694a0(view, view2, z10, c2754eMo13702i0, arrayList);
        m13697d0(view, view2, z10, z11, c2754eMo13702i0, arrayList, arrayList2);
        m13696c0(view, view2, z10, z11, c2754eMo13702i0, fWidth, fHeight, arrayList, arrayList2);
        m13693Z(view, view2, z10, z11, c2754eMo13702i0, arrayList, arrayList2);
        m13692Y(view, view2, z10, z11, c2754eMo13702i0, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        C7099b.m29608a(animatorSet, arrayList);
        animatorSet.addListener(new C2750a(z10, view2, view));
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            animatorSet.addListener(arrayList2.get(i10));
        }
        return animatorSet;
    }

    /* JADX INFO: renamed from: O */
    public final ViewGroup m13682O(@NonNull View view) {
        View viewFindViewById = view.findViewById(C6837f.f26427E);
        if (viewFindViewById != null) {
            return m13703j0(viewFindViewById);
        }
        return ((view instanceof C9985b) || (view instanceof C9984a)) ? m13703j0(((ViewGroup) view).getChildAt(0)) : m13703j0(view);
    }

    /* JADX INFO: renamed from: P */
    public final void m13683P(@NonNull View view, @NonNull C2754e c2754e, @NonNull C7106i c7106i, @NonNull C7106i c7106i2, float f10, float f11, float f12, float f13, @NonNull RectF rectF) {
        float fM13690W = m13690W(c2754e, c7106i, f10, f12);
        float fM13690W2 = m13690W(c2754e, c7106i2, f11, f13);
        Rect rect = this.f10816c;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f10817d;
        rectF2.set(rect);
        RectF rectF3 = this.f10818e;
        m13691X(view, rectF3);
        rectF3.offset(fM13690W, fM13690W2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    /* JADX INFO: renamed from: Q */
    public final void m13684Q(@NonNull View view, @NonNull RectF rectF) {
        m13691X(view, rectF);
        rectF.offset(this.f10820g, this.f10821h);
    }

    @NonNull
    /* JADX INFO: renamed from: R */
    public final Pair<C7106i, C7106i> m13685R(float f10, float f11, boolean z10, @NonNull C2754e c2754e) {
        C7106i c7106iM29621e;
        C7106i c7106iM29621e2;
        if (f10 == 0.0f || f11 == 0.0f) {
            c7106iM29621e = c2754e.f10833a.m29621e("translationXLinear");
            c7106iM29621e2 = c2754e.f10833a.m29621e("translationYLinear");
        } else if ((!z10 || f11 >= 0.0f) && (z10 || f11 <= 0.0f)) {
            c7106iM29621e = c2754e.f10833a.m29621e("translationXCurveDownwards");
            c7106iM29621e2 = c2754e.f10833a.m29621e("translationYCurveDownwards");
        } else {
            c7106iM29621e = c2754e.f10833a.m29621e("translationXCurveUpwards");
            c7106iM29621e2 = c2754e.f10833a.m29621e("translationYCurveUpwards");
        }
        return new Pair<>(c7106iM29621e, c7106iM29621e2);
    }

    /* JADX INFO: renamed from: S */
    public final float m13686S(@NonNull View view, @NonNull View view2, @NonNull C7107j c7107j) {
        RectF rectF = this.f10817d;
        RectF rectF2 = this.f10818e;
        m13684Q(view, rectF);
        m13691X(view2, rectF2);
        rectF2.offset(-m13688U(view, view2, c7107j), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    /* JADX INFO: renamed from: T */
    public final float m13687T(@NonNull View view, @NonNull View view2, @NonNull C7107j c7107j) {
        RectF rectF = this.f10817d;
        RectF rectF2 = this.f10818e;
        m13684Q(view, rectF);
        m13691X(view2, rectF2);
        rectF2.offset(0.0f, -m13689V(view, view2, c7107j));
        return rectF.centerY() - rectF2.top;
    }

    /* JADX INFO: renamed from: U */
    public final float m13688U(@NonNull View view, @NonNull View view2, @NonNull C7107j c7107j) {
        float fCenterX;
        float fCenterX2;
        float f10;
        RectF rectF = this.f10817d;
        RectF rectF2 = this.f10818e;
        m13684Q(view, rectF);
        m13691X(view2, rectF2);
        int i10 = c7107j.f27857a & 7;
        if (i10 == 1) {
            fCenterX = rectF2.centerX();
            fCenterX2 = rectF.centerX();
        } else {
            if (i10 != 3) {
                if (i10 != 5) {
                    f10 = 0.0f;
                } else {
                    fCenterX = rectF2.right;
                    fCenterX2 = rectF.right;
                }
                return f10 + c7107j.f27858b;
            }
            fCenterX = rectF2.left;
            fCenterX2 = rectF.left;
        }
        f10 = fCenterX - fCenterX2;
        return f10 + c7107j.f27858b;
    }

    /* JADX INFO: renamed from: V */
    public final float m13689V(@NonNull View view, @NonNull View view2, @NonNull C7107j c7107j) {
        float fCenterY;
        float fCenterY2;
        float f10;
        RectF rectF = this.f10817d;
        RectF rectF2 = this.f10818e;
        m13684Q(view, rectF);
        m13691X(view2, rectF2);
        int i10 = c7107j.f27857a & 112;
        if (i10 == 16) {
            fCenterY = rectF2.centerY();
            fCenterY2 = rectF.centerY();
        } else {
            if (i10 != 48) {
                if (i10 != 80) {
                    f10 = 0.0f;
                } else {
                    fCenterY = rectF2.bottom;
                    fCenterY2 = rectF.bottom;
                }
                return f10 + c7107j.f27859c;
            }
            fCenterY = rectF2.top;
            fCenterY2 = rectF.top;
        }
        f10 = fCenterY - fCenterY2;
        return f10 + c7107j.f27859c;
    }

    /* JADX INFO: renamed from: W */
    public final float m13690W(@NonNull C2754e c2754e, @NonNull C7106i c7106i, float f10, float f11) {
        long jM29629c = c7106i.m29629c();
        long jM29630d = c7106i.m29630d();
        C7106i c7106iM29621e = c2754e.f10833a.m29621e("expansion");
        return C7098a.m29605a(f10, f11, c7106i.m29631e().getInterpolation((((c7106iM29621e.m29629c() + c7106iM29621e.m29630d()) + 17) - jM29629c) / jM29630d));
    }

    /* JADX INFO: renamed from: X */
    public final void m13691X(@NonNull View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f10819f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    /* JADX INFO: renamed from: Y */
    public final void m13692Y(View view, View view2, boolean z10, boolean z11, @NonNull C2754e c2754e, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup viewGroupM13682O;
        ObjectAnimator objectAnimatorOfFloat;
        if (view2 instanceof ViewGroup) {
            if (((view2 instanceof InterfaceC11316d) && C11315c.f41692a == 0) || (viewGroupM13682O = m13682O(view2)) == null) {
                return;
            }
            if (z10) {
                if (!z11) {
                    C7101d.f27843a.set(viewGroupM13682O, Float.valueOf(0.0f));
                }
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupM13682O, C7101d.f27843a, 1.0f);
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupM13682O, C7101d.f27843a, 0.0f);
            }
            c2754e.f10833a.m29621e("contentFade").m29628a(objectAnimatorOfFloat);
            list.add(objectAnimatorOfFloat);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Z */
    public final void m13693Z(@NonNull View view, View view2, boolean z10, boolean z11, @NonNull C2754e c2754e, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfInt;
        if (view2 instanceof InterfaceC11316d) {
            InterfaceC11316d interfaceC11316d = (InterfaceC11316d) view2;
            int iM13701h0 = m13701h0(view);
            int i10 = 16777215 & iM13701h0;
            if (z10) {
                if (!z11) {
                    interfaceC11316d.setCircularRevealScrimColor(iM13701h0);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(interfaceC11316d, InterfaceC11316d.d.f41696a, i10);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(interfaceC11316d, InterfaceC11316d.d.f41696a, iM13701h0);
            }
            objectAnimatorOfInt.setEvaluator(C7100c.m29609b());
            c2754e.f10833a.m29621e("color").m29628a(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m13694a0(@NonNull View view, @NonNull View view2, boolean z10, @NonNull C2754e c2754e, @NonNull List<Animator> list) {
        float fM13688U = m13688U(view, view2, c2754e.f10834b);
        float fM13689V = m13689V(view, view2, c2754e.f10834b);
        Pair<C7106i, C7106i> pairM13685R = m13685R(fM13688U, fM13689V, z10, c2754e);
        C7106i c7106i = (C7106i) pairM13685R.first;
        C7106i c7106i2 = (C7106i) pairM13685R.second;
        Property property = View.TRANSLATION_X;
        if (!z10) {
            fM13688U = this.f10820g;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fM13688U);
        Property property2 = View.TRANSLATION_Y;
        if (!z10) {
            fM13689V = this.f10821h;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fM13689V);
        c7106i.m29628a(objectAnimatorOfFloat);
        c7106i2.m29628a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    @TargetApi(21)
    /* JADX INFO: renamed from: b0 */
    public final void m13695b0(View view, @NonNull View view2, boolean z10, boolean z11, @NonNull C2754e c2754e, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfFloat;
        float fM2298u = C0400o0.m2298u(view2) - C0400o0.m2298u(view);
        if (z10) {
            if (!z11) {
                view2.setTranslationZ(-fM2298u);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fM2298u);
        }
        c2754e.f10833a.m29621e("elevation").m29628a(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c0 */
    public final void m13696c0(@NonNull View view, View view2, boolean z10, boolean z11, @NonNull C2754e c2754e, float f10, float f11, @NonNull List<Animator> list, @NonNull List<Animator.AnimatorListener> list2) {
        Animator animatorM44298a;
        if (view2 instanceof InterfaceC11316d) {
            InterfaceC11316d interfaceC11316d = (InterfaceC11316d) view2;
            float fM13686S = m13686S(view, view2, c2754e.f10834b);
            float fM13687T = m13687T(view, view2, c2754e.f10834b);
            ((FloatingActionButton) view).m13124i(this.f10816c);
            float fWidth = this.f10816c.width() / 2.0f;
            C7106i c7106iM29621e = c2754e.f10833a.m29621e("expansion");
            if (z10) {
                if (!z11) {
                    interfaceC11316d.setRevealInfo(new InterfaceC11316d.e(fM13686S, fM13687T, fWidth));
                }
                if (z11) {
                    fWidth = interfaceC11316d.getRevealInfo().f41699c;
                }
                animatorM44298a = C11313a.m44298a(interfaceC11316d, fM13686S, fM13687T, C1532a.m8250b(fM13686S, fM13687T, 0.0f, 0.0f, f10, f11));
                animatorM44298a.addListener(new C2753d(interfaceC11316d));
                m13699f0(view2, c7106iM29621e.m29629c(), (int) fM13686S, (int) fM13687T, fWidth, list);
            } else {
                float f12 = interfaceC11316d.getRevealInfo().f41699c;
                Animator animatorM44298a2 = C11313a.m44298a(interfaceC11316d, fM13686S, fM13687T, fWidth);
                int i10 = (int) fM13686S;
                int i11 = (int) fM13687T;
                m13699f0(view2, c7106iM29621e.m29629c(), i10, i11, f12, list);
                m13698e0(view2, c7106iM29621e.m29629c(), c7106iM29621e.m29630d(), c2754e.f10833a.m29622f(), i10, i11, fWidth, list);
                animatorM44298a = animatorM44298a2;
            }
            c7106iM29621e.m29628a(animatorM44298a);
            list.add(animatorM44298a);
            list2.add(C11313a.m44299b(interfaceC11316d));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d0 */
    public final void m13697d0(View view, View view2, boolean z10, boolean z11, @NonNull C2754e c2754e, @NonNull List<Animator> list, @NonNull List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfInt;
        if ((view2 instanceof InterfaceC11316d) && (view instanceof ImageView)) {
            InterfaceC11316d interfaceC11316d = (InterfaceC11316d) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                return;
            }
            drawable.mutate();
            if (z10) {
                if (!z11) {
                    drawable.setAlpha(255);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, C7102e.f27844b, 0);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, C7102e.f27844b, 255);
            }
            objectAnimatorOfInt.addUpdateListener(new C2751b(view2));
            c2754e.f10833a.m29621e("iconFade").m29628a(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
            list2.add(new C2752c(interfaceC11316d, drawable));
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m13698e0(View view, long j10, long j11, long j12, int i10, int i11, float f10, @NonNull List<Animator> list) {
        long j13 = j10 + j11;
        if (j13 < j12) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i10, i11, f10, f10);
            animatorCreateCircularReveal.setStartDelay(j13);
            animatorCreateCircularReveal.setDuration(j12 - j13);
            list.add(animatorCreateCircularReveal);
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m13699f0(View view, long j10, int i10, int i11, float f10, @NonNull List<Animator> list) {
        if (j10 > 0) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i10, i11, f10, f10);
            animatorCreateCircularReveal.setStartDelay(0L);
            animatorCreateCircularReveal.setDuration(j10);
            list.add(animatorCreateCircularReveal);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m13700g0(@NonNull View view, @NonNull View view2, boolean z10, boolean z11, @NonNull C2754e c2754e, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2, @NonNull RectF rectF) {
        C7106i c7106i;
        C7106i c7106i2;
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        float fM13688U = m13688U(view, view2, c2754e.f10834b);
        float fM13689V = m13689V(view, view2, c2754e.f10834b);
        Pair<C7106i, C7106i> pairM13685R = m13685R(fM13688U, fM13689V, z10, c2754e);
        C7106i c7106i3 = (C7106i) pairM13685R.first;
        C7106i c7106i4 = (C7106i) pairM13685R.second;
        if (z10) {
            if (!z11) {
                view2.setTranslationX(-fM13688U);
                view2.setTranslationY(-fM13689V);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            c7106i = c7106i4;
            c7106i2 = c7106i3;
            m13683P(view2, c2754e, c7106i2, c7106i, -fM13688U, -fM13689V, 0.0f, 0.0f, rectF);
        } else {
            c7106i = c7106i4;
            c7106i2 = c7106i3;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fM13688U);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fM13689V);
        }
        c7106i2.m29628a(objectAnimatorOfFloat);
        c7106i.m29628a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    /* JADX INFO: renamed from: h0 */
    public final int m13701h0(@NonNull View view) {
        ColorStateList colorStateListM2292r = C0400o0.m2292r(view);
        if (colorStateListM2292r != null) {
            return colorStateListM2292r.getColorForState(view.getDrawableState(), colorStateListM2292r.getDefaultColor());
        }
        return 0;
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: i */
    public boolean mo1851i(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    /* JADX INFO: renamed from: i0 */
    public abstract C2754e mo13702i0(Context context, boolean z10);

    /* JADX INFO: renamed from: j0 */
    public final ViewGroup m13703j0(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: k */
    public void mo1853k(@NonNull CoordinatorLayout.C0328f c0328f) {
        if (c0328f.f1948h == 0) {
            c0328f.f1948h = 80;
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10816c = new Rect();
        this.f10817d = new RectF();
        this.f10818e = new RectF();
        this.f10819f = new int[2];
    }
}
