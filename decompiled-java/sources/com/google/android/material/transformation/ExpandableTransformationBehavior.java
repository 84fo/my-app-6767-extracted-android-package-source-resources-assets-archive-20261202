package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {

    /* JADX INFO: renamed from: b */
    public AnimatorSet f10814b;

    /* JADX INFO: renamed from: com.google.android.material.transformation.ExpandableTransformationBehavior$a */
    public class C2749a extends AnimatorListenerAdapter {
        public C2749a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ExpandableTransformationBehavior.this.f10814b = null;
        }
    }

    public ExpandableTransformationBehavior() {
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior
    /* JADX INFO: renamed from: L */
    public boolean mo13679L(View view, View view2, boolean z10, boolean z11) {
        AnimatorSet animatorSet = this.f10814b;
        boolean z12 = animatorSet != null;
        if (z12) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSetMo13681N = mo13681N(view, view2, z10, z12);
        this.f10814b = animatorSetMo13681N;
        animatorSetMo13681N.addListener(new C2749a());
        this.f10814b.start();
        if (!z11) {
            this.f10814b.end();
        }
        return true;
    }

    @NonNull
    /* JADX INFO: renamed from: N */
    public abstract AnimatorSet mo13681N(View view, View view2, boolean z10, boolean z11);

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
