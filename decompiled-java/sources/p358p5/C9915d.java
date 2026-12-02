package p358p5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: renamed from: p5.d */
/* JADX INFO: loaded from: classes.dex */
public class C9915d extends AbstractC9941q {

    /* JADX INFO: renamed from: Q */
    public static final String[] f37281Q = {"android:changeImageTransform:matrix", "android:changeImageTransform:bounds"};

    /* JADX INFO: renamed from: R */
    public static final TypeEvaluator<Matrix> f37282R = new a();

    /* JADX INFO: renamed from: S */
    public static final Property<ImageView, Matrix> f37283S = new b(Matrix.class, "animatedTransform");

    /* JADX INFO: renamed from: p5.d$a */
    public class a implements TypeEvaluator<Matrix> {
        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f10, Matrix matrix, Matrix matrix2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: p5.d$b */
    public class b extends Property<ImageView, Matrix> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix get(ImageView imageView) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(ImageView imageView, Matrix matrix) {
            C9923h.m39636a(imageView, matrix);
        }
    }

    /* JADX INFO: renamed from: p5.d$c */
    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37284a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f37284a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_XY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37284a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: p5.d$d */
    public static class d extends AnimatorListenerAdapter implements AbstractC9941q.h {

        /* JADX INFO: renamed from: a */
        public final ImageView f37285a;

        /* JADX INFO: renamed from: b */
        public final Matrix f37286b;

        /* JADX INFO: renamed from: c */
        public final Matrix f37287c;

        /* JADX INFO: renamed from: d */
        public boolean f37288d = true;

        public d(ImageView imageView, Matrix matrix, Matrix matrix2) {
            this.f37285a = imageView;
            this.f37286b = matrix;
            this.f37287c = matrix2;
        }

        /* JADX INFO: renamed from: a */
        public final void m39619a() {
            Matrix matrix = (Matrix) this.f37285a.getTag(C9931l.f37342d);
            if (matrix != null) {
                C9923h.m39636a(this.f37285a, matrix);
                this.f37285a.setTag(C9931l.f37342d, null);
            }
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: b */
        public void mo39560b(@NonNull AbstractC9941q abstractC9941q) {
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: c */
        public void mo39561c(@NonNull AbstractC9941q abstractC9941q) {
        }

        /* JADX INFO: renamed from: d */
        public final void m39620d(Matrix matrix) {
            this.f37285a.setTag(C9931l.f37342d, matrix);
            C9923h.m39636a(this.f37285a, this.f37287c);
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: f */
        public void mo39562f(@NonNull AbstractC9941q abstractC9941q) {
            if (this.f37288d) {
                m39620d(this.f37286b);
            }
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: h */
        public void mo39563h(@NonNull AbstractC9941q abstractC9941q) {
            m39619a();
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: k */
        public void mo39564k(@NonNull AbstractC9941q abstractC9941q) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NonNull Animator animator, boolean z10) {
            this.f37288d = z10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            m39620d((Matrix) ((ObjectAnimator) animator).getAnimatedValue());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            m39619a();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NonNull Animator animator, boolean z10) {
            this.f37288d = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f37288d = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f37288d = false;
        }
    }

    /* JADX INFO: renamed from: F0 */
    private void m39610F0(C9916d0 c9916d0, boolean z10) {
        View view = c9916d0.f37290b;
        if ((view instanceof ImageView) && view.getVisibility() == 0) {
            ImageView imageView = (ImageView) view;
            if (imageView.getDrawable() == null) {
                return;
            }
            Map<String, Object> map = c9916d0.f37289a;
            map.put("android:changeImageTransform:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            Matrix matrixM39612H0 = z10 ? (Matrix) imageView.getTag(C9931l.f37342d) : null;
            if (matrixM39612H0 == null) {
                matrixM39612H0 = m39612H0(imageView);
            }
            map.put("android:changeImageTransform:matrix", matrixM39612H0);
        }
    }

    /* JADX INFO: renamed from: G0 */
    public static Matrix m39611G0(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        float width = imageView.getWidth();
        float f10 = intrinsicWidth;
        int intrinsicHeight = drawable.getIntrinsicHeight();
        float height = imageView.getHeight();
        float f11 = intrinsicHeight;
        float fMax = Math.max(width / f10, height / f11);
        int iRound = Math.round((width - (f10 * fMax)) / 2.0f);
        int iRound2 = Math.round((height - (f11 * fMax)) / 2.0f);
        Matrix matrix = new Matrix();
        matrix.postScale(fMax, fMax);
        matrix.postTranslate(iRound, iRound2);
        return matrix;
    }

    @NonNull
    /* JADX INFO: renamed from: H0 */
    public static Matrix m39612H0(@NonNull ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            return new Matrix(imageView.getImageMatrix());
        }
        int i10 = c.f37284a[imageView.getScaleType().ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? new Matrix(imageView.getImageMatrix()) : m39611G0(imageView);
        }
        return m39613K0(imageView);
    }

    /* JADX INFO: renamed from: K0 */
    public static Matrix m39613K0(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        Matrix matrix = new Matrix();
        matrix.postScale(imageView.getWidth() / drawable.getIntrinsicWidth(), imageView.getHeight() / drawable.getIntrinsicHeight());
        return matrix;
    }

    /* JADX INFO: renamed from: I0 */
    public final ObjectAnimator m39614I0(ImageView imageView, Matrix matrix, Matrix matrix2) {
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) f37283S, (TypeEvaluator) new C9914c0.b(), (Object[]) new Matrix[]{matrix, matrix2});
    }

    @NonNull
    /* JADX INFO: renamed from: J0 */
    public final ObjectAnimator m39615J0(@NonNull ImageView imageView) {
        Property<ImageView, Matrix> property = f37283S;
        TypeEvaluator<Matrix> typeEvaluator = f37282R;
        Matrix matrix = C9925i.f37330a;
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) property, (TypeEvaluator) typeEvaluator, (Object[]) new Matrix[]{matrix, matrix});
    }

    @Override // p358p5.AbstractC9941q
    @NonNull
    /* JADX INFO: renamed from: Y */
    public String[] mo39545Y() {
        return f37281Q;
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: c0 */
    public boolean mo39546c0() {
        return true;
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: l */
    public void mo39547l(@NonNull C9916d0 c9916d0) {
        m39610F0(c9916d0, false);
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: q */
    public void mo39548q(@NonNull C9916d0 c9916d0) {
        m39610F0(c9916d0, true);
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: u */
    public Animator mo39549u(@NonNull ViewGroup viewGroup, C9916d0 c9916d0, C9916d0 c9916d1) {
        if (c9916d0 == null || c9916d1 == null) {
            return null;
        }
        Rect rect = (Rect) c9916d0.f37289a.get("android:changeImageTransform:bounds");
        Rect rect2 = (Rect) c9916d1.f37289a.get("android:changeImageTransform:bounds");
        if (rect == null || rect2 == null) {
            return null;
        }
        Matrix matrix = (Matrix) c9916d0.f37289a.get("android:changeImageTransform:matrix");
        Matrix matrix2 = (Matrix) c9916d1.f37289a.get("android:changeImageTransform:matrix");
        boolean z10 = (matrix == null && matrix2 == null) || (matrix != null && matrix.equals(matrix2));
        if (rect.equals(rect2) && z10) {
            return null;
        }
        ImageView imageView = (ImageView) c9916d1.f37290b;
        Drawable drawable = imageView.getDrawable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return m39615J0(imageView);
        }
        if (matrix == null) {
            matrix = C9925i.f37330a;
        }
        if (matrix2 == null) {
            matrix2 = C9925i.f37330a;
        }
        f37283S.set(imageView, matrix);
        ObjectAnimator objectAnimatorM39614I0 = m39614I0(imageView, matrix, matrix2);
        d dVar = new d(imageView, matrix, matrix2);
        objectAnimatorM39614I0.addListener(dVar);
        objectAnimatorM39614I0.addPauseListener(dVar);
        mo39587c(dVar);
        return objectAnimatorM39614I0;
    }
}
