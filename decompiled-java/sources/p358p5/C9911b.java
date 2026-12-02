package p358p5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: renamed from: p5.b */
/* JADX INFO: loaded from: classes.dex */
public class C9911b extends AbstractC9941q {

    /* JADX INFO: renamed from: R */
    public static final String[] f37230R = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: S */
    public static final Property<i, PointF> f37231S = new a(PointF.class, "topLeft");

    /* JADX INFO: renamed from: T */
    public static final Property<i, PointF> f37232T = new b(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: U */
    public static final Property<View, PointF> f37233U = new c(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: V */
    public static final Property<View, PointF> f37234V = new d(PointF.class, "topLeft");

    /* JADX INFO: renamed from: W */
    public static final Property<View, PointF> f37235W = new e(PointF.class, "position");

    /* JADX INFO: renamed from: X */
    public static final C9933m f37236X = new C9933m();

    /* JADX INFO: renamed from: Q */
    public boolean f37237Q = false;

    /* JADX INFO: renamed from: p5.b$a */
    public class a extends Property<i, PointF> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.m39567c(pointF);
        }
    }

    /* JADX INFO: renamed from: p5.b$b */
    public class b extends Property<i, PointF> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.m39565a(pointF);
        }
    }

    /* JADX INFO: renamed from: p5.b$c */
    public class c extends Property<View, PointF> {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            C9926i0.m39647d(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* JADX INFO: renamed from: p5.b$d */
    public class d extends Property<View, PointF> {
        public d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            C9926i0.m39647d(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* JADX INFO: renamed from: p5.b$e */
    public class e extends Property<View, PointF> {
        public e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            C9926i0.m39647d(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    }

    /* JADX INFO: renamed from: p5.b$f */
    public class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ i f37238a;
        private final i mViewBounds;

        public f(i iVar) {
            this.f37238a = iVar;
            this.mViewBounds = iVar;
        }
    }

    /* JADX INFO: renamed from: p5.b$g */
    public static class g extends AnimatorListenerAdapter implements AbstractC9941q.h {

        /* JADX INFO: renamed from: a */
        public final View f37240a;

        /* JADX INFO: renamed from: b */
        public final Rect f37241b;

        /* JADX INFO: renamed from: c */
        public final boolean f37242c;

        /* JADX INFO: renamed from: d */
        public final Rect f37243d;

        /* JADX INFO: renamed from: e */
        public final boolean f37244e;

        /* JADX INFO: renamed from: f */
        public final int f37245f;

        /* JADX INFO: renamed from: g */
        public final int f37246g;

        /* JADX INFO: renamed from: h */
        public final int f37247h;

        /* JADX INFO: renamed from: i */
        public final int f37248i;

        /* JADX INFO: renamed from: j */
        public final int f37249j;

        /* JADX INFO: renamed from: k */
        public final int f37250k;

        /* JADX INFO: renamed from: l */
        public final int f37251l;

        /* JADX INFO: renamed from: m */
        public final int f37252m;

        /* JADX INFO: renamed from: n */
        public boolean f37253n;

        public g(View view, Rect rect, boolean z10, Rect rect2, boolean z11, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f37240a = view;
            this.f37241b = rect;
            this.f37242c = z10;
            this.f37243d = rect2;
            this.f37244e = z11;
            this.f37245f = i10;
            this.f37246g = i11;
            this.f37247h = i12;
            this.f37248i = i13;
            this.f37249j = i14;
            this.f37250k = i15;
            this.f37251l = i16;
            this.f37252m = i17;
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
            this.f37240a.setTag(C9931l.f37340b, this.f37240a.getClipBounds());
            this.f37240a.setClipBounds(this.f37244e ? null : this.f37243d);
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: h */
        public void mo39563h(@NonNull AbstractC9941q abstractC9941q) {
            Rect rect = (Rect) this.f37240a.getTag(C9931l.f37340b);
            this.f37240a.setTag(C9931l.f37340b, null);
            this.f37240a.setClipBounds(rect);
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: k */
        public void mo39564k(@NonNull AbstractC9941q abstractC9941q) {
            this.f37253n = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            onAnimationStart(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (this.f37253n) {
                return;
            }
            Rect rect = null;
            if (z10) {
                if (!this.f37242c) {
                    rect = this.f37241b;
                }
            } else if (!this.f37244e) {
                rect = this.f37243d;
            }
            this.f37240a.setClipBounds(rect);
            if (z10) {
                C9926i0.m39647d(this.f37240a, this.f37245f, this.f37246g, this.f37247h, this.f37248i);
            } else {
                C9926i0.m39647d(this.f37240a, this.f37249j, this.f37250k, this.f37251l, this.f37252m);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            int iMax = Math.max(this.f37247h - this.f37245f, this.f37251l - this.f37249j);
            int iMax2 = Math.max(this.f37248i - this.f37246g, this.f37252m - this.f37250k);
            int i10 = z10 ? this.f37249j : this.f37245f;
            int i11 = z10 ? this.f37250k : this.f37246g;
            C9926i0.m39647d(this.f37240a, i10, i11, iMax + i10, iMax2 + i11);
            this.f37240a.setClipBounds(z10 ? this.f37243d : this.f37241b);
        }
    }

    /* JADX INFO: renamed from: p5.b$h */
    public static class h extends C9948x {

        /* JADX INFO: renamed from: a */
        public boolean f37254a = false;

        /* JADX INFO: renamed from: b */
        public final ViewGroup f37255b;

        public h(@NonNull ViewGroup viewGroup) {
            this.f37255b = viewGroup;
        }

        @Override // p358p5.C9948x, p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: b */
        public void mo39560b(@NonNull AbstractC9941q abstractC9941q) {
            if (!this.f37254a) {
                C9924h0.m39640b(this.f37255b, false);
            }
            abstractC9941q.mo39592q0(this);
        }

        @Override // p358p5.C9948x, p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: f */
        public void mo39562f(@NonNull AbstractC9941q abstractC9941q) {
            C9924h0.m39640b(this.f37255b, false);
        }

        @Override // p358p5.C9948x, p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: h */
        public void mo39563h(@NonNull AbstractC9941q abstractC9941q) {
            C9924h0.m39640b(this.f37255b, true);
        }

        @Override // p358p5.C9948x, p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: k */
        public void mo39564k(@NonNull AbstractC9941q abstractC9941q) {
            C9924h0.m39640b(this.f37255b, false);
            this.f37254a = true;
        }
    }

    /* JADX INFO: renamed from: p5.b$i */
    public static class i {

        /* JADX INFO: renamed from: a */
        public int f37256a;

        /* JADX INFO: renamed from: b */
        public int f37257b;

        /* JADX INFO: renamed from: c */
        public int f37258c;

        /* JADX INFO: renamed from: d */
        public int f37259d;

        /* JADX INFO: renamed from: e */
        public final View f37260e;

        /* JADX INFO: renamed from: f */
        public int f37261f;

        /* JADX INFO: renamed from: g */
        public int f37262g;

        public i(View view) {
            this.f37260e = view;
        }

        /* JADX INFO: renamed from: a */
        public void m39565a(PointF pointF) {
            this.f37258c = Math.round(pointF.x);
            this.f37259d = Math.round(pointF.y);
            int i10 = this.f37262g + 1;
            this.f37262g = i10;
            if (this.f37261f == i10) {
                m39566b();
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m39566b() {
            C9926i0.m39647d(this.f37260e, this.f37256a, this.f37257b, this.f37258c, this.f37259d);
            this.f37261f = 0;
            this.f37262g = 0;
        }

        /* JADX INFO: renamed from: c */
        public void m39567c(PointF pointF) {
            this.f37256a = Math.round(pointF.x);
            this.f37257b = Math.round(pointF.y);
            int i10 = this.f37261f + 1;
            this.f37261f = i10;
            if (i10 == this.f37262g) {
                m39566b();
            }
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final void m39544F0(C9916d0 c9916d0) {
        View view = c9916d0.f37290b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        c9916d0.f37289a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        c9916d0.f37289a.put("android:changeBounds:parent", c9916d0.f37290b.getParent());
        if (this.f37237Q) {
            c9916d0.f37289a.put("android:changeBounds:clip", view.getClipBounds());
        }
    }

    @Override // p358p5.AbstractC9941q
    @NonNull
    /* JADX INFO: renamed from: Y */
    public String[] mo39545Y() {
        return f37230R;
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: c0 */
    public boolean mo39546c0() {
        return true;
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: l */
    public void mo39547l(@NonNull C9916d0 c9916d0) {
        m39544F0(c9916d0);
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: q */
    public void mo39548q(@NonNull C9916d0 c9916d0) {
        Rect rect;
        m39544F0(c9916d0);
        if (!this.f37237Q || (rect = (Rect) c9916d0.f37290b.getTag(C9931l.f37340b)) == null) {
            return;
        }
        c9916d0.f37289a.put("android:changeBounds:clip", rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: u */
    public Animator mo39549u(@NonNull ViewGroup viewGroup, C9916d0 c9916d0, C9916d0 c9916d1) {
        int i10;
        int i11;
        Rect rect;
        ObjectAnimator objectAnimatorOfObject;
        Animator animatorM39607c;
        if (c9916d0 == null || c9916d1 == null) {
            return null;
        }
        Map<String, Object> map = c9916d0.f37289a;
        Map<String, Object> map2 = c9916d1.f37289a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = c9916d1.f37290b;
        Rect rect2 = (Rect) c9916d0.f37289a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) c9916d1.f37289a.get("android:changeBounds:bounds");
        int i12 = rect2.left;
        int i13 = rect3.left;
        int i14 = rect2.top;
        int i15 = rect3.top;
        int i16 = rect2.right;
        int i17 = rect3.right;
        int i18 = rect2.bottom;
        int i19 = rect3.bottom;
        int i20 = i16 - i12;
        int i21 = i18 - i14;
        int i22 = i17 - i13;
        int i23 = i19 - i15;
        Rect rect4 = (Rect) c9916d0.f37289a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) c9916d1.f37289a.get("android:changeBounds:clip");
        if ((i20 == 0 || i21 == 0) && (i22 == 0 || i23 == 0)) {
            i10 = 0;
        } else {
            i10 = (i12 == i13 && i14 == i15) ? 0 : 1;
            if (i16 != i17 || i18 != i19) {
                i10++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i10++;
        }
        int i24 = i10;
        if (i24 <= 0) {
            return null;
        }
        if (this.f37237Q) {
            C9926i0.m39647d(view, i12, i14, Math.max(i20, i22) + i12, i14 + Math.max(i21, i23));
            ObjectAnimator objectAnimatorM39656a = (i12 == i13 && i14 == i15) ? null : C9927j.m39656a(view, f37235W, m39716J().mo39668a(i12, i14, i13, i15));
            boolean z10 = rect4 == null;
            if (z10) {
                i11 = 0;
                rect = new Rect(0, 0, i20, i21);
            } else {
                i11 = 0;
                rect = rect4;
            }
            int i25 = rect5 == null ? 1 : i11;
            Rect rect6 = i25 != 0 ? new Rect(i11, i11, i22, i23) : rect5;
            if (rect.equals(rect6)) {
                objectAnimatorOfObject = null;
            } else {
                view.setClipBounds(rect);
                objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", f37236X, rect, rect6);
                g gVar = new g(view, rect, z10, rect6, i25, i12, i14, i16, i18, i13, i15, i17, i19);
                objectAnimatorOfObject.addListener(gVar);
                mo39587c(gVar);
            }
            animatorM39607c = C9914c0.m39607c(objectAnimatorM39656a, objectAnimatorOfObject);
        } else {
            C9926i0.m39647d(view, i12, i14, i16, i18);
            if (i24 != 2) {
                animatorM39607c = (i12 == i13 && i14 == i15) ? C9927j.m39656a(view, f37233U, m39716J().mo39668a(i16, i18, i17, i19)) : C9927j.m39656a(view, f37234V, m39716J().mo39668a(i12, i14, i13, i15));
            } else if (i20 == i22 && i21 == i23) {
                animatorM39607c = C9927j.m39656a(view, f37235W, m39716J().mo39668a(i12, i14, i13, i15));
            } else {
                i iVar = new i(view);
                ObjectAnimator objectAnimatorM39656a2 = C9927j.m39656a(iVar, f37231S, m39716J().mo39668a(i12, i14, i13, i15));
                ObjectAnimator objectAnimatorM39656a3 = C9927j.m39656a(iVar, f37232T, m39716J().mo39668a(i16, i18, i17, i19));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorM39656a2, objectAnimatorM39656a3);
                animatorSet.addListener(new f(iVar));
                animatorM39607c = animatorSet;
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            C9924h0.m39640b(viewGroup4, true);
            m39718O().mo39587c(new h(viewGroup4));
        }
        return animatorM39607c;
    }
}
