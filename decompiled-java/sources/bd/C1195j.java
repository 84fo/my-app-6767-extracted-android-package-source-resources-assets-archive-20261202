package bd;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* JADX INFO: renamed from: bd.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C1195j {

    /* JADX INFO: renamed from: a */
    public final ArrayList<b> f4986a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    public b f4987b = null;

    /* JADX INFO: renamed from: c */
    public ValueAnimator f4988c = null;

    /* JADX INFO: renamed from: d */
    public final Animator.AnimatorListener f4989d = new a();

    /* JADX INFO: renamed from: bd.j$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1195j c1195j = C1195j.this;
            if (c1195j.f4988c == animator) {
                c1195j.f4988c = null;
            }
        }
    }

    /* JADX INFO: renamed from: bd.j$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final int[] f4991a;

        /* JADX INFO: renamed from: b */
        public final ValueAnimator f4992b;

        public b(int[] iArr, ValueAnimator valueAnimator) {
            this.f4991a = iArr;
            this.f4992b = valueAnimator;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m6550a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.f4989d);
        this.f4986a.add(bVar);
    }
}
