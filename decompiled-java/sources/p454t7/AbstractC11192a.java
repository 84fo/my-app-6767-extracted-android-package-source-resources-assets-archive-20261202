package p454t7;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: t7.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC11192a extends ValueAnimator {

    /* JADX INFO: renamed from: a */
    public final Set<ValueAnimator.AnimatorUpdateListener> f41472a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b */
    public final Set<Animator.AnimatorListener> f41473b = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: c */
    public final Set<Animator.AnimatorPauseListener> f41474c = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: a */
    public void mo44032a() {
        Iterator<Animator.AnimatorListener> it = this.f41473b.iterator();
        while (it.hasNext()) {
            it.next().onAnimationCancel(this);
        }
    }

    @Override // android.animation.Animator
    public void addListener(Animator.AnimatorListener animatorListener) {
        this.f41473b.add(animatorListener);
    }

    @Override // android.animation.Animator
    public void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f41474c.add(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f41472a.add(animatorUpdateListener);
    }

    /* JADX INFO: renamed from: b */
    public void m44033b(boolean z10) {
        Iterator<Animator.AnimatorListener> it = this.f41473b.iterator();
        while (it.hasNext()) {
            it.next().onAnimationEnd(this, z10);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m44034c() {
        Iterator<Animator.AnimatorPauseListener> it = this.f41474c.iterator();
        while (it.hasNext()) {
            it.next().onAnimationPause(this);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m44035e() {
        Iterator<Animator.AnimatorListener> it = this.f41473b.iterator();
        while (it.hasNext()) {
            it.next().onAnimationRepeat(this);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m44036f() {
        Iterator<Animator.AnimatorPauseListener> it = this.f41474c.iterator();
        while (it.hasNext()) {
            it.next().onAnimationResume(this);
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    /* JADX INFO: renamed from: i */
    public void m44037i(boolean z10) {
        Iterator<Animator.AnimatorListener> it = this.f41473b.iterator();
        while (it.hasNext()) {
            it.next().onAnimationStart(this, z10);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m44038k() {
        Iterator<ValueAnimator.AnimatorUpdateListener> it = this.f41472a.iterator();
        while (it.hasNext()) {
            it.next().onAnimationUpdate(this);
        }
    }

    @Override // android.animation.Animator
    public void removeAllListeners() {
        this.f41473b.clear();
    }

    @Override // android.animation.ValueAnimator
    public void removeAllUpdateListeners() {
        this.f41472a.clear();
    }

    @Override // android.animation.Animator
    public void removeListener(Animator.AnimatorListener animatorListener) {
        this.f41473b.remove(animatorListener);
    }

    @Override // android.animation.Animator
    public void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f41474c.remove(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f41472a.remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setStartDelay(long j10) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public ValueAnimator setDuration(long j10) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }
}
