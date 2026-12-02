package p121f4;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import androidx.annotation.NonNull;
import androidx.core.view.ViewTreeObserverOnPreDrawListenerC0363b0;
import p094e4.C4061a;
import p094e4.C4062b;

/* JADX INFO: renamed from: f4.w */
/* JADX INFO: loaded from: classes.dex */
public class C4931w {
    /* JADX INFO: renamed from: a */
    public static int m23650a(ComponentCallbacksC4919q componentCallbacksC4919q, boolean z10, boolean z11) {
        if (z11) {
            return z10 ? componentCallbacksC4919q.m23460N() : componentCallbacksC4919q.m23462O();
        }
        return z10 ? componentCallbacksC4919q.m23537x() : componentCallbacksC4919q.m23431B();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071 A[Catch: RuntimeException -> 0x0077, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0077, blocks: (B:32:0x006b, B:34:0x0071), top: B:45:0x006b }] */
    @SuppressLint({"ResourceType"})
    /* JADX INFO: renamed from: b */
    public static a m23651b(@NonNull Context context, @NonNull ComponentCallbacksC4919q componentCallbacksC4919q, boolean z10, boolean z11) {
        Animator animatorLoadAnimator;
        int iM23449I = componentCallbacksC4919q.m23449I();
        int iM23650a = m23650a(componentCallbacksC4919q, z10, z11);
        componentCallbacksC4919q.m23461N1(0, 0, 0, 0);
        ViewGroup viewGroup = componentCallbacksC4919q.f19910J;
        if (viewGroup != null && viewGroup.getTag(C4062b.f17032c) != null) {
            componentCallbacksC4919q.f19910J.setTag(C4062b.f17032c, null);
        }
        ViewGroup viewGroup2 = componentCallbacksC4919q.f19910J;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationM23444G0 = componentCallbacksC4919q.m23444G0(iM23449I, z10, iM23650a);
        if (animationM23444G0 != null) {
            return new a(animationM23444G0);
        }
        Animator animatorM23447H0 = componentCallbacksC4919q.m23447H0(iM23449I, z10, iM23650a);
        if (animatorM23447H0 != null) {
            return new a(animatorM23447H0);
        }
        if (iM23650a == 0 && iM23449I != 0) {
            iM23650a = m23653d(context, iM23449I, z10);
        }
        if (iM23650a != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iM23650a));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iM23650a);
                    if (animationLoadAnimation != null) {
                        return new a(animationLoadAnimation);
                    }
                } catch (Resources.NotFoundException e10) {
                    throw e10;
                } catch (RuntimeException unused) {
                    try {
                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iM23650a);
                        if (animatorLoadAnimator != null) {
                            return new a(animatorLoadAnimator);
                        }
                    } catch (RuntimeException e11) {
                        if (zEquals) {
                            throw e11;
                        }
                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iM23650a);
                        if (animationLoadAnimation2 != null) {
                            return new a(animationLoadAnimation2);
                        }
                    }
                }
            } else {
                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iM23650a);
                if (animatorLoadAnimator != null) {
                    return new a(animatorLoadAnimator);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static int m23652c(@NonNull Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i10});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: renamed from: d */
    public static int m23653d(@NonNull Context context, int i10, boolean z10) {
        if (i10 == 4097) {
            return z10 ? C4061a.f17028e : C4061a.f17029f;
        }
        if (i10 == 8194) {
            return z10 ? C4061a.f17024a : C4061a.f17025b;
        }
        if (i10 == 8197) {
            return z10 ? m23652c(context, R.attr.activityCloseEnterAnimation) : m23652c(context, R.attr.activityCloseExitAnimation);
        }
        if (i10 == 4099) {
            return z10 ? C4061a.f17026c : C4061a.f17027d;
        }
        if (i10 != 4100) {
            return -1;
        }
        return z10 ? m23652c(context, R.attr.activityOpenEnterAnimation) : m23652c(context, R.attr.activityOpenExitAnimation);
    }

    /* JADX INFO: renamed from: f4.w$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Animation f20079a;

        /* JADX INFO: renamed from: b */
        public final AnimatorSet f20080b;

        public a(Animation animation) {
            this.f20079a = animation;
            this.f20080b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        public a(Animator animator) {
            this.f20079a = null;
            AnimatorSet animatorSet = new AnimatorSet();
            this.f20080b = animatorSet;
            animatorSet.play(animator);
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* JADX INFO: renamed from: f4.w$b */
    public static class b extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: a */
        public final ViewGroup f20081a;

        /* JADX INFO: renamed from: b */
        public final View f20082b;

        /* JADX INFO: renamed from: c */
        public boolean f20083c;

        /* JADX INFO: renamed from: d */
        public boolean f20084d;

        /* JADX INFO: renamed from: e */
        public boolean f20085e;

        public b(@NonNull Animation animation, @NonNull ViewGroup viewGroup, @NonNull View view) {
            super(false);
            this.f20085e = true;
            this.f20081a = viewGroup;
            this.f20082b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j10, @NonNull Transformation transformation) {
            this.f20085e = true;
            if (this.f20083c) {
                return !this.f20084d;
            }
            if (!super.getTransformation(j10, transformation)) {
                this.f20083c = true;
                ViewTreeObserverOnPreDrawListenerC0363b0.m2057a(this.f20081a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f20083c || !this.f20085e) {
                this.f20081a.endViewTransition(this.f20082b);
                this.f20084d = true;
            } else {
                this.f20085e = false;
                this.f20081a.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j10, @NonNull Transformation transformation, float f10) {
            this.f20085e = true;
            if (this.f20083c) {
                return !this.f20084d;
            }
            if (!super.getTransformation(j10, transformation, f10)) {
                this.f20083c = true;
                ViewTreeObserverOnPreDrawListenerC0363b0.m2057a(this.f20081a, this);
            }
            return true;
        }
    }
}
