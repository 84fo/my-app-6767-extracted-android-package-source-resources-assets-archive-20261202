package p358p5;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: p5.p */
/* JADX INFO: loaded from: classes.dex */
public class C9939p extends AbstractC9938o0 {

    /* JADX INFO: renamed from: U */
    public static final TimeInterpolator f37375U = new DecelerateInterpolator();

    /* JADX INFO: renamed from: V */
    public static final TimeInterpolator f37376V = new AccelerateInterpolator();

    /* JADX INFO: renamed from: W */
    public static final g f37377W = new a();

    /* JADX INFO: renamed from: X */
    public static final g f37378X = new b();

    /* JADX INFO: renamed from: Y */
    public static final g f37379Y = new c();

    /* JADX INFO: renamed from: Z */
    public static final g f37380Z = new d();

    /* JADX INFO: renamed from: a0 */
    public static final g f37381a0 = new e();

    /* JADX INFO: renamed from: b0 */
    public static final g f37382b0 = new f();

    /* JADX INFO: renamed from: S */
    public g f37383S = f37382b0;

    /* JADX INFO: renamed from: T */
    public int f37384T = 80;

    /* JADX INFO: renamed from: p5.p$a */
    public class a extends h {
        public a() {
            super(null);
        }

        @Override // p358p5.C9939p.g
        /* JADX INFO: renamed from: b */
        public float mo39696b(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    }

    /* JADX INFO: renamed from: p5.p$b */
    public class b extends h {
        public b() {
            super(null);
        }

        @Override // p358p5.C9939p.g
        /* JADX INFO: renamed from: b */
        public float mo39696b(ViewGroup viewGroup, View view) {
            return viewGroup.getLayoutDirection() == 1 ? view.getTranslationX() + viewGroup.getWidth() : view.getTranslationX() - viewGroup.getWidth();
        }
    }

    /* JADX INFO: renamed from: p5.p$c */
    public class c extends i {
        public c() {
            super(null);
        }

        @Override // p358p5.C9939p.g
        /* JADX INFO: renamed from: a */
        public float mo39697a(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    }

    /* JADX INFO: renamed from: p5.p$d */
    public class d extends h {
        public d() {
            super(null);
        }

        @Override // p358p5.C9939p.g
        /* JADX INFO: renamed from: b */
        public float mo39696b(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    }

    /* JADX INFO: renamed from: p5.p$e */
    public class e extends h {
        public e() {
            super(null);
        }

        @Override // p358p5.C9939p.g
        /* JADX INFO: renamed from: b */
        public float mo39696b(ViewGroup viewGroup, View view) {
            return viewGroup.getLayoutDirection() == 1 ? view.getTranslationX() - viewGroup.getWidth() : view.getTranslationX() + viewGroup.getWidth();
        }
    }

    /* JADX INFO: renamed from: p5.p$f */
    public class f extends i {
        public f() {
            super(null);
        }

        @Override // p358p5.C9939p.g
        /* JADX INFO: renamed from: a */
        public float mo39697a(ViewGroup viewGroup, View view) {
            return view.getTranslationY() + viewGroup.getHeight();
        }
    }

    /* JADX INFO: renamed from: p5.p$g */
    public interface g {
        /* JADX INFO: renamed from: a */
        float mo39697a(ViewGroup viewGroup, View view);

        /* JADX INFO: renamed from: b */
        float mo39696b(ViewGroup viewGroup, View view);
    }

    /* JADX INFO: renamed from: p5.p$h */
    public static abstract class h implements g {
        public h() {
        }

        @Override // p358p5.C9939p.g
        /* JADX INFO: renamed from: a */
        public float mo39697a(ViewGroup viewGroup, View view) {
            return view.getTranslationY();
        }

        public /* synthetic */ h(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: p5.p$i */
    public static abstract class i implements g {
        public i() {
        }

        @Override // p358p5.C9939p.g
        /* JADX INFO: renamed from: b */
        public float mo39696b(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }

        public /* synthetic */ i(a aVar) {
            this();
        }
    }

    public C9939p(int i10) {
        m39695M0(i10);
    }

    /* JADX INFO: renamed from: F0 */
    private void m39694F0(C9916d0 c9916d0) {
        int[] iArr = new int[2];
        c9916d0.f37290b.getLocationOnScreen(iArr);
        c9916d0.f37289a.put("android:slide:screenPosition", iArr);
    }

    @Override // p358p5.AbstractC9938o0
    /* JADX INFO: renamed from: H0 */
    public Animator mo39622H0(@NonNull ViewGroup viewGroup, @NonNull View view, C9916d0 c9916d0, C9916d0 c9916d1) {
        if (c9916d1 == null) {
            return null;
        }
        int[] iArr = (int[]) c9916d1.f37289a.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return C9920f0.m39626a(view, c9916d1, iArr[0], iArr[1], this.f37383S.mo39696b(viewGroup, view), this.f37383S.mo39697a(viewGroup, view), translationX, translationY, f37375U, this);
    }

    @Override // p358p5.AbstractC9938o0
    /* JADX INFO: renamed from: J0 */
    public Animator mo39623J0(@NonNull ViewGroup viewGroup, @NonNull View view, C9916d0 c9916d0, C9916d0 c9916d1) {
        if (c9916d0 == null) {
            return null;
        }
        int[] iArr = (int[]) c9916d0.f37289a.get("android:slide:screenPosition");
        return C9920f0.m39626a(view, c9916d0, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.f37383S.mo39696b(viewGroup, view), this.f37383S.mo39697a(viewGroup, view), f37376V, this);
    }

    /* JADX INFO: renamed from: M0 */
    public void m39695M0(int i10) {
        if (i10 == 3) {
            this.f37383S = f37377W;
        } else if (i10 == 5) {
            this.f37383S = f37380Z;
        } else if (i10 == 48) {
            this.f37383S = f37379Y;
        } else if (i10 == 80) {
            this.f37383S = f37382b0;
        } else if (i10 == 8388611) {
            this.f37383S = f37378X;
        } else {
            if (i10 != 8388613) {
                throw new IllegalArgumentException("Invalid slide direction");
            }
            this.f37383S = f37381a0;
        }
        this.f37384T = i10;
        C9937o c9937o = new C9937o();
        c9937o.m39684j(i10);
        mo39569B0(c9937o);
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: c0 */
    public boolean mo39546c0() {
        return true;
    }

    @Override // p358p5.AbstractC9938o0, p358p5.AbstractC9941q
    /* JADX INFO: renamed from: l */
    public void mo39547l(@NonNull C9916d0 c9916d0) {
        super.mo39547l(c9916d0);
        m39694F0(c9916d0);
    }

    @Override // p358p5.AbstractC9938o0, p358p5.AbstractC9941q
    /* JADX INFO: renamed from: q */
    public void mo39548q(@NonNull C9916d0 c9916d0) {
        super.mo39548q(c9916d0);
        m39694F0(c9916d0);
    }
}
