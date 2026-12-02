package p358p5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: p5.c */
/* JADX INFO: loaded from: classes.dex */
public class C9913c extends AbstractC9941q {

    /* JADX INFO: renamed from: Q */
    public static final String[] f37272Q = {"android:clipBounds:clip"};

    /* JADX INFO: renamed from: R */
    public static final Rect f37273R = new Rect();

    /* JADX INFO: renamed from: p5.c$a */
    public static class a extends AnimatorListenerAdapter implements AbstractC9941q.h {

        /* JADX INFO: renamed from: a */
        public final Rect f37274a;

        /* JADX INFO: renamed from: b */
        public final Rect f37275b;

        /* JADX INFO: renamed from: c */
        public final View f37276c;

        public a(View view, Rect rect, Rect rect2) {
            this.f37276c = view;
            this.f37274a = rect;
            this.f37275b = rect2;
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: b */
        public void mo39560b(@NonNull AbstractC9941q abstractC9941q) {
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: c */
        public void mo39561c(@NonNull AbstractC9941q abstractC9941q) {
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: f */
        public void mo39562f(@NonNull AbstractC9941q abstractC9941q) {
            Rect clipBounds = this.f37276c.getClipBounds();
            if (clipBounds == null) {
                clipBounds = C9913c.f37273R;
            }
            this.f37276c.setTag(C9931l.f37340b, clipBounds);
            this.f37276c.setClipBounds(this.f37275b);
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: h */
        public void mo39563h(@NonNull AbstractC9941q abstractC9941q) {
            this.f37276c.setClipBounds((Rect) this.f37276c.getTag(C9931l.f37340b));
            this.f37276c.setTag(C9931l.f37340b, null);
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: k */
        public void mo39564k(@NonNull AbstractC9941q abstractC9941q) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                this.f37276c.setClipBounds(this.f37274a);
            } else {
                this.f37276c.setClipBounds(this.f37275b);
            }
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final void m39604F0(C9916d0 c9916d0, boolean z10) {
        View view = c9916d0.f37290b;
        if (view.getVisibility() == 8) {
            return;
        }
        Rect clipBounds = z10 ? (Rect) view.getTag(C9931l.f37340b) : null;
        if (clipBounds == null) {
            clipBounds = view.getClipBounds();
        }
        Rect rect = clipBounds != f37273R ? clipBounds : null;
        c9916d0.f37289a.put("android:clipBounds:clip", rect);
        if (rect == null) {
            c9916d0.f37289a.put("android:clipBounds:bounds", new Rect(0, 0, view.getWidth(), view.getHeight()));
        }
    }

    @Override // p358p5.AbstractC9941q
    @NonNull
    /* JADX INFO: renamed from: Y */
    public String[] mo39545Y() {
        return f37272Q;
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: c0 */
    public boolean mo39546c0() {
        return true;
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: l */
    public void mo39547l(@NonNull C9916d0 c9916d0) {
        m39604F0(c9916d0, false);
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: q */
    public void mo39548q(@NonNull C9916d0 c9916d0) {
        m39604F0(c9916d0, true);
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: u */
    public Animator mo39549u(@NonNull ViewGroup viewGroup, C9916d0 c9916d0, C9916d0 c9916d1) {
        if (c9916d0 == null || c9916d1 == null || !c9916d0.f37289a.containsKey("android:clipBounds:clip") || !c9916d1.f37289a.containsKey("android:clipBounds:clip")) {
            return null;
        }
        Rect rect = (Rect) c9916d0.f37289a.get("android:clipBounds:clip");
        Rect rect2 = (Rect) c9916d1.f37289a.get("android:clipBounds:clip");
        if (rect == null && rect2 == null) {
            return null;
        }
        Rect rect3 = rect == null ? (Rect) c9916d0.f37289a.get("android:clipBounds:bounds") : rect;
        Rect rect4 = rect2 == null ? (Rect) c9916d1.f37289a.get("android:clipBounds:bounds") : rect2;
        if (rect3.equals(rect4)) {
            return null;
        }
        c9916d1.f37290b.setClipBounds(rect);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(c9916d1.f37290b, (Property<View, V>) C9926i0.f37333c, (TypeEvaluator) new C9933m(new Rect()), (Object[]) new Rect[]{rect3, rect4});
        a aVar = new a(c9916d1.f37290b, rect, rect2);
        objectAnimatorOfObject.addListener(aVar);
        mo39587c(aVar);
        return objectAnimatorOfObject;
    }
}
