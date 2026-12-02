package p358p5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: p5.o0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9938o0 extends AbstractC9941q {

    /* JADX INFO: renamed from: R */
    public static final String[] f37356R = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: Q */
    public int f37357Q = 3;

    /* JADX INFO: renamed from: p5.o0$a */
    public static class a extends AnimatorListenerAdapter implements AbstractC9941q.h {

        /* JADX INFO: renamed from: a */
        public final View f37358a;

        /* JADX INFO: renamed from: b */
        public final int f37359b;

        /* JADX INFO: renamed from: c */
        public final ViewGroup f37360c;

        /* JADX INFO: renamed from: d */
        public final boolean f37361d;

        /* JADX INFO: renamed from: e */
        public boolean f37362e;

        /* JADX INFO: renamed from: f */
        public boolean f37363f = false;

        public a(View view, int i10, boolean z10) {
            this.f37358a = view;
            this.f37359b = i10;
            this.f37360c = (ViewGroup) view.getParent();
            this.f37361d = z10;
            m39692d(true);
        }

        /* JADX INFO: renamed from: a */
        public final void m39691a() {
            if (!this.f37363f) {
                C9926i0.m39649f(this.f37358a, this.f37359b);
                ViewGroup viewGroup = this.f37360c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m39692d(false);
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: b */
        public void mo39560b(@NonNull AbstractC9941q abstractC9941q) {
            abstractC9941q.mo39592q0(this);
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: c */
        public void mo39561c(@NonNull AbstractC9941q abstractC9941q) {
        }

        /* JADX INFO: renamed from: d */
        public final void m39692d(boolean z10) {
            ViewGroup viewGroup;
            if (!this.f37361d || this.f37362e == z10 || (viewGroup = this.f37360c) == null) {
                return;
            }
            this.f37362e = z10;
            C9924h0.m39640b(viewGroup, z10);
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: f */
        public void mo39562f(@NonNull AbstractC9941q abstractC9941q) {
            m39692d(false);
            if (this.f37363f) {
                return;
            }
            C9926i0.m39649f(this.f37358a, this.f37359b);
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: h */
        public void mo39563h(@NonNull AbstractC9941q abstractC9941q) {
            m39692d(true);
            if (this.f37363f) {
                return;
            }
            C9926i0.m39649f(this.f37358a, 0);
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: k */
        public void mo39564k(@NonNull AbstractC9941q abstractC9941q) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f37363f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m39691a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NonNull Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            m39691a();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NonNull Animator animator, boolean z10) {
            if (z10) {
                C9926i0.m39649f(this.f37358a, 0);
                ViewGroup viewGroup = this.f37360c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        }
    }

    /* JADX INFO: renamed from: p5.o0$b */
    public class b extends AnimatorListenerAdapter implements AbstractC9941q.h {

        /* JADX INFO: renamed from: a */
        public final ViewGroup f37364a;

        /* JADX INFO: renamed from: b */
        public final View f37365b;

        /* JADX INFO: renamed from: c */
        public final View f37366c;

        /* JADX INFO: renamed from: d */
        public boolean f37367d = true;

        public b(ViewGroup viewGroup, View view, View view2) {
            this.f37364a = viewGroup;
            this.f37365b = view;
            this.f37366c = view2;
        }

        /* JADX INFO: renamed from: a */
        public final void m39693a() {
            this.f37366c.setTag(C9931l.f37339a, null);
            this.f37364a.getOverlay().remove(this.f37365b);
            this.f37367d = false;
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: b */
        public void mo39560b(@NonNull AbstractC9941q abstractC9941q) {
            abstractC9941q.mo39592q0(this);
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: c */
        public void mo39561c(@NonNull AbstractC9941q abstractC9941q) {
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: f */
        public void mo39562f(@NonNull AbstractC9941q abstractC9941q) {
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: h */
        public void mo39563h(@NonNull AbstractC9941q abstractC9941q) {
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: k */
        public void mo39564k(@NonNull AbstractC9941q abstractC9941q) {
            if (this.f37367d) {
                m39693a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m39693a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f37364a.getOverlay().remove(this.f37365b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f37365b.getParent() == null) {
                this.f37364a.getOverlay().add(this.f37365b);
            } else {
                AbstractC9938o0.this.cancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NonNull Animator animator, boolean z10) {
            if (z10) {
                this.f37366c.setTag(C9931l.f37339a, this.f37365b);
                this.f37364a.getOverlay().add(this.f37365b);
                this.f37367d = true;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NonNull Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            m39693a();
        }
    }

    /* JADX INFO: renamed from: p5.o0$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public boolean f37369a;

        /* JADX INFO: renamed from: b */
        public boolean f37370b;

        /* JADX INFO: renamed from: c */
        public int f37371c;

        /* JADX INFO: renamed from: d */
        public int f37372d;

        /* JADX INFO: renamed from: e */
        public ViewGroup f37373e;

        /* JADX INFO: renamed from: f */
        public ViewGroup f37374f;
    }

    /* JADX INFO: renamed from: F0 */
    private void m39685F0(C9916d0 c9916d0) {
        c9916d0.f37289a.put("android:visibility:visibility", Integer.valueOf(c9916d0.f37290b.getVisibility()));
        c9916d0.f37289a.put("android:visibility:parent", c9916d0.f37290b.getParent());
        int[] iArr = new int[2];
        c9916d0.f37290b.getLocationOnScreen(iArr);
        c9916d0.f37289a.put("android:visibility:screenLocation", iArr);
    }

    /* JADX INFO: renamed from: G0 */
    public final c m39686G0(C9916d0 c9916d0, C9916d0 c9916d1) {
        c cVar = new c();
        cVar.f37369a = false;
        cVar.f37370b = false;
        if (c9916d0 == null || !c9916d0.f37289a.containsKey("android:visibility:visibility")) {
            cVar.f37371c = -1;
            cVar.f37373e = null;
        } else {
            cVar.f37371c = ((Integer) c9916d0.f37289a.get("android:visibility:visibility")).intValue();
            cVar.f37373e = (ViewGroup) c9916d0.f37289a.get("android:visibility:parent");
        }
        if (c9916d1 == null || !c9916d1.f37289a.containsKey("android:visibility:visibility")) {
            cVar.f37372d = -1;
            cVar.f37374f = null;
        } else {
            cVar.f37372d = ((Integer) c9916d1.f37289a.get("android:visibility:visibility")).intValue();
            cVar.f37374f = (ViewGroup) c9916d1.f37289a.get("android:visibility:parent");
        }
        if (c9916d0 != null && c9916d1 != null) {
            int i10 = cVar.f37371c;
            int i11 = cVar.f37372d;
            if (i10 != i11 || cVar.f37373e != cVar.f37374f) {
                if (i10 != i11) {
                    if (i10 == 0) {
                        cVar.f37370b = false;
                        cVar.f37369a = true;
                        return cVar;
                    }
                    if (i11 == 0) {
                        cVar.f37370b = true;
                        cVar.f37369a = true;
                        return cVar;
                    }
                } else {
                    if (cVar.f37374f == null) {
                        cVar.f37370b = false;
                        cVar.f37369a = true;
                        return cVar;
                    }
                    if (cVar.f37373e == null) {
                        cVar.f37370b = true;
                        cVar.f37369a = true;
                        return cVar;
                    }
                }
            }
        } else {
            if (c9916d0 == null && cVar.f37372d == 0) {
                cVar.f37370b = true;
                cVar.f37369a = true;
                return cVar;
            }
            if (c9916d1 == null && cVar.f37371c == 0) {
                cVar.f37370b = false;
                cVar.f37369a = true;
            }
        }
        return cVar;
    }

    /* JADX INFO: renamed from: H0 */
    public abstract Animator mo39622H0(@NonNull ViewGroup viewGroup, @NonNull View view, C9916d0 c9916d0, C9916d0 c9916d1);

    /* JADX INFO: renamed from: I0 */
    public Animator m39687I0(@NonNull ViewGroup viewGroup, C9916d0 c9916d0, int i10, C9916d0 c9916d1, int i11) {
        if ((this.f37357Q & 1) != 1 || c9916d1 == null) {
            return null;
        }
        if (c9916d0 == null) {
            View view = (View) c9916d1.f37290b.getParent();
            if (m39686G0(m39714G(view, false), m39725Z(view, false)).f37369a) {
                return null;
            }
        }
        return mo39622H0(viewGroup, c9916d1.f37290b, c9916d0, c9916d1);
    }

    /* JADX INFO: renamed from: J0 */
    public abstract Animator mo39623J0(@NonNull ViewGroup viewGroup, @NonNull View view, C9916d0 c9916d0, C9916d0 c9916d1);

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    /* JADX INFO: renamed from: K0 */
    public Animator m39688K0(@NonNull ViewGroup viewGroup, C9916d0 c9916d0, int i10, C9916d0 c9916d1, int i11) {
        View view;
        boolean z10;
        View view2;
        boolean z11;
        if ((this.f37357Q & 2) != 2 || c9916d0 == null) {
            return null;
        }
        View view3 = c9916d0.f37290b;
        View viewM39605a = c9916d1 != null ? c9916d1.f37290b : null;
        View view4 = (View) view3.getTag(C9931l.f37339a);
        if (view4 != null) {
            view2 = null;
            z11 = true;
        } else {
            if (viewM39605a == null || viewM39605a.getParent() == null) {
                if (viewM39605a != null) {
                    view = null;
                    z10 = false;
                } else {
                    viewM39605a = null;
                    view = null;
                    z10 = true;
                }
            } else if (i11 == 4 || view3 == viewM39605a) {
                view = viewM39605a;
                z10 = false;
                viewM39605a = null;
            } else {
                viewM39605a = null;
                view = null;
                z10 = true;
            }
            if (z10) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (m39686G0(m39725Z(view5, true), m39714G(view5, true)).f37369a) {
                            int id2 = view5.getId();
                            if (view5.getParent() != null || id2 == -1 || viewGroup.findViewById(id2) == null || !this.f37424w) {
                            }
                        } else {
                            viewM39605a = C9914c0.m39605a(viewGroup, view3, view5);
                        }
                    }
                    View view6 = view;
                    view4 = viewM39605a;
                    view2 = view6;
                    z11 = false;
                }
                view2 = view;
                z11 = false;
                view4 = view3;
            } else {
                View view7 = view;
                view4 = viewM39605a;
                view2 = view7;
                z11 = false;
            }
        }
        if (view4 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            C9926i0.m39649f(view2, 0);
            Animator animatorMo39623J0 = mo39623J0(viewGroup, view2, c9916d0, c9916d1);
            if (animatorMo39623J0 == null) {
                C9926i0.m39649f(view2, visibility);
                return animatorMo39623J0;
            }
            a aVar = new a(view2, i11, true);
            animatorMo39623J0.addListener(aVar);
            m39718O().mo39587c(aVar);
            return animatorMo39623J0;
        }
        if (!z11) {
            int[] iArr = (int[]) c9916d0.f37289a.get("android:visibility:screenLocation");
            int i12 = iArr[0];
            int i13 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i12 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i13 - iArr2[1]) - view4.getTop());
            viewGroup.getOverlay().add(view4);
        }
        Animator animatorMo39623J1 = mo39623J0(viewGroup, view4, c9916d0, c9916d1);
        if (!z11) {
            if (animatorMo39623J1 == null) {
                viewGroup.getOverlay().remove(view4);
                return animatorMo39623J1;
            }
            view3.setTag(C9931l.f37339a, view4);
            b bVar = new b(viewGroup, view4, view3);
            animatorMo39623J1.addListener(bVar);
            animatorMo39623J1.addPauseListener(bVar);
            m39718O().mo39587c(bVar);
        }
        return animatorMo39623J1;
    }

    /* JADX INFO: renamed from: L0 */
    public void m39689L0(int i10) {
        if ((i10 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.f37357Q = i10;
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: Y */
    public String[] mo39545Y() {
        return f37356R;
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: d0 */
    public boolean mo39690d0(C9916d0 c9916d0, C9916d0 c9916d1) {
        if (c9916d0 == null && c9916d1 == null) {
            return false;
        }
        if (c9916d0 != null && c9916d1 != null && c9916d1.f37289a.containsKey("android:visibility:visibility") != c9916d0.f37289a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarM39686G0 = m39686G0(c9916d0, c9916d1);
        return cVarM39686G0.f37369a && (cVarM39686G0.f37371c == 0 || cVarM39686G0.f37372d == 0);
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: l */
    public void mo39547l(@NonNull C9916d0 c9916d0) {
        m39685F0(c9916d0);
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: q */
    public void mo39548q(@NonNull C9916d0 c9916d0) {
        m39685F0(c9916d0);
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: u */
    public Animator mo39549u(@NonNull ViewGroup viewGroup, C9916d0 c9916d0, C9916d0 c9916d1) {
        c cVarM39686G0 = m39686G0(c9916d0, c9916d1);
        if (!cVarM39686G0.f37369a) {
            return null;
        }
        if (cVarM39686G0.f37373e == null && cVarM39686G0.f37374f == null) {
            return null;
        }
        return cVarM39686G0.f37370b ? m39687I0(viewGroup, c9916d0, cVarM39686G0.f37371c, c9916d1, cVarM39686G0.f37372d) : m39688K0(viewGroup, c9916d0, cVarM39686G0.f37371c, c9916d1, cVarM39686G0.f37372d);
    }
}
