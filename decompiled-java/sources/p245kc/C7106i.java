package p245kc;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: kc.i */
/* JADX INFO: loaded from: classes2.dex */
public class C7106i {

    /* JADX INFO: renamed from: a */
    public long f27852a;

    /* JADX INFO: renamed from: b */
    public long f27853b;

    /* JADX INFO: renamed from: c */
    public TimeInterpolator f27854c;

    /* JADX INFO: renamed from: d */
    public int f27855d;

    /* JADX INFO: renamed from: e */
    public int f27856e;

    public C7106i(long j10, long j11) {
        this.f27854c = null;
        this.f27855d = 0;
        this.f27856e = 1;
        this.f27852a = j10;
        this.f27853b = j11;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static C7106i m29626b(@NonNull ValueAnimator valueAnimator) {
        C7106i c7106i = new C7106i(valueAnimator.getStartDelay(), valueAnimator.getDuration(), m29627f(valueAnimator));
        c7106i.f27855d = valueAnimator.getRepeatCount();
        c7106i.f27856e = valueAnimator.getRepeatMode();
        return c7106i;
    }

    /* JADX INFO: renamed from: f */
    public static TimeInterpolator m29627f(@NonNull ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
            return C7098a.f27838b;
        }
        if (interpolator instanceof AccelerateInterpolator) {
            return C7098a.f27839c;
        }
        return interpolator instanceof DecelerateInterpolator ? C7098a.f27840d : interpolator;
    }

    /* JADX INFO: renamed from: a */
    public void m29628a(@NonNull Animator animator) {
        animator.setStartDelay(m29629c());
        animator.setDuration(m29630d());
        animator.setInterpolator(m29631e());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(m29632g());
            valueAnimator.setRepeatMode(m29633h());
        }
    }

    /* JADX INFO: renamed from: c */
    public long m29629c() {
        return this.f27852a;
    }

    /* JADX INFO: renamed from: d */
    public long m29630d() {
        return this.f27853b;
    }

    /* JADX INFO: renamed from: e */
    public TimeInterpolator m29631e() {
        TimeInterpolator timeInterpolator = this.f27854c;
        return timeInterpolator != null ? timeInterpolator : C7098a.f27838b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7106i)) {
            return false;
        }
        C7106i c7106i = (C7106i) obj;
        if (m29629c() == c7106i.m29629c() && m29630d() == c7106i.m29630d() && m29632g() == c7106i.m29632g() && m29633h() == c7106i.m29633h()) {
            return m29631e().getClass().equals(c7106i.m29631e().getClass());
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public int m29632g() {
        return this.f27855d;
    }

    /* JADX INFO: renamed from: h */
    public int m29633h() {
        return this.f27856e;
    }

    public int hashCode() {
        return (((((((((int) (m29629c() ^ (m29629c() >>> 32))) * 31) + ((int) (m29630d() ^ (m29630d() >>> 32)))) * 31) + m29631e().getClass().hashCode()) * 31) + m29632g()) * 31) + m29633h();
    }

    @NonNull
    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + m29629c() + " duration: " + m29630d() + " interpolator: " + m29631e().getClass() + " repeatCount: " + m29632g() + " repeatMode: " + m29633h() + "}\n";
    }

    public C7106i(long j10, long j11, @NonNull TimeInterpolator timeInterpolator) {
        this.f27855d = 0;
        this.f27856e = 1;
        this.f27852a = j10;
        this.f27853b = j11;
        this.f27854c = timeInterpolator;
    }
}
