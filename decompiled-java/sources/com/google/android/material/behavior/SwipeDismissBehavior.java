package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0400o0;
import p436s3.C10878c;
import p580y2.C13038p;
import p580y2.InterfaceC13041s;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.AbstractC0325c<V> {

    /* JADX INFO: renamed from: a */
    public C10878c f9710a;

    /* JADX INFO: renamed from: b */
    public InterfaceC2606c f9711b;

    /* JADX INFO: renamed from: c */
    public boolean f9712c;

    /* JADX INFO: renamed from: d */
    public boolean f9713d;

    /* JADX INFO: renamed from: f */
    public boolean f9715f;

    /* JADX INFO: renamed from: e */
    public float f9714e = 0.0f;

    /* JADX INFO: renamed from: g */
    public int f9716g = 2;

    /* JADX INFO: renamed from: h */
    public float f9717h = 0.5f;

    /* JADX INFO: renamed from: i */
    public float f9718i = 0.0f;

    /* JADX INFO: renamed from: j */
    public float f9719j = 0.5f;

    /* JADX INFO: renamed from: k */
    public final C10878c.c f9720k = new C2604a();

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$a */
    public class C2604a extends C10878c.c {

        /* JADX INFO: renamed from: a */
        public int f9721a;

        /* JADX INFO: renamed from: b */
        public int f9722b = -1;

        public C2604a() {
        }

        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: a */
        public int mo12385a(@NonNull View view, int i10, int i11) {
            int width;
            int width2;
            int width3;
            boolean z10 = C0400o0.m2308z(view) == 1;
            int i12 = SwipeDismissBehavior.this.f9716g;
            if (i12 == 0) {
                if (z10) {
                    width = this.f9721a - view.getWidth();
                    width2 = this.f9721a;
                } else {
                    width = this.f9721a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i12 != 1) {
                width = this.f9721a - view.getWidth();
                width2 = view.getWidth() + this.f9721a;
            } else if (z10) {
                width = this.f9721a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f9721a - view.getWidth();
                width2 = this.f9721a;
            }
            return SwipeDismissBehavior.m12376L(width, i10, width2);
        }

        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: b */
        public int mo12386b(@NonNull View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: d */
        public int mo12387d(@NonNull View view) {
            return view.getWidth();
        }

        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: i */
        public void mo12388i(@NonNull View view, int i10) {
            this.f9722b = i10;
            this.f9721a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.f9713d = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.f9713d = false;
            }
        }

        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: j */
        public void mo12389j(int i10) {
            InterfaceC2606c interfaceC2606c = SwipeDismissBehavior.this.f9711b;
            if (interfaceC2606c != null) {
                interfaceC2606c.mo12395b(i10);
            }
        }

        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: k */
        public void mo12390k(@NonNull View view, int i10, int i11, int i12, int i13) {
            float width = view.getWidth() * SwipeDismissBehavior.this.f9718i;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.f9719j;
            float fAbs = Math.abs(i10 - this.f9721a);
            if (fAbs <= width) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.m12375K(0.0f, 1.0f - SwipeDismissBehavior.m12377N(width, width2, fAbs), 1.0f));
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001d  */
        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: l */
        public void mo12391l(@NonNull View view, float f10, float f11) {
            int i10;
            boolean z10;
            InterfaceC2606c interfaceC2606c;
            this.f9722b = -1;
            int width = view.getWidth();
            if (m12393n(view, f10)) {
                if (f10 >= 0.0f) {
                    int left = view.getLeft();
                    int i11 = this.f9721a;
                    if (left < i11) {
                        i10 = this.f9721a - width;
                    } else {
                        i10 = i11 + width;
                    }
                } else {
                    i10 = this.f9721a - width;
                }
                z10 = true;
            } else {
                i10 = this.f9721a;
                z10 = false;
            }
            if (SwipeDismissBehavior.this.f9710a.m42958F(i10, view.getTop())) {
                C0400o0.m2267e0(view, new RunnableC2607d(view, z10));
            } else {
                if (!z10 || (interfaceC2606c = SwipeDismissBehavior.this.f9711b) == null) {
                    return;
                }
                interfaceC2606c.mo12394a(view);
            }
        }

        @Override // p436s3.C10878c.c
        /* JADX INFO: renamed from: m */
        public boolean mo12392m(View view, int i10) {
            int i11 = this.f9722b;
            return (i11 == -1 || i11 == i10) && SwipeDismissBehavior.this.mo12378J(view);
        }

        /* JADX INFO: renamed from: n */
        public final boolean m12393n(@NonNull View view, float f10) {
            if (f10 == 0.0f) {
                return Math.abs(view.getLeft() - this.f9721a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f9717h);
            }
            boolean z10 = C0400o0.m2308z(view) == 1;
            int i10 = SwipeDismissBehavior.this.f9716g;
            if (i10 == 2) {
                return true;
            }
            if (i10 == 0) {
                if (z10) {
                    return f10 < 0.0f;
                }
                return f10 > 0.0f;
            }
            if (i10 == 1) {
                if (z10) {
                    return f10 > 0.0f;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$b */
    public class C2605b implements InterfaceC13041s {
        public C2605b() {
        }

        @Override // p580y2.InterfaceC13041s
        /* JADX INFO: renamed from: a */
        public boolean mo4937a(@NonNull View view, InterfaceC13041s.a aVar) {
            if (!SwipeDismissBehavior.this.mo12378J(view)) {
                return false;
            }
            boolean z10 = C0400o0.m2308z(view) == 1;
            int i10 = SwipeDismissBehavior.this.f9716g;
            C0400o0.m2254W(view, (!(i10 == 0 && z10) && (i10 != 1 || z10)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            InterfaceC2606c interfaceC2606c = SwipeDismissBehavior.this.f9711b;
            if (interfaceC2606c != null) {
                interfaceC2606c.mo12394a(view);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$c */
    public interface InterfaceC2606c {
        /* JADX INFO: renamed from: a */
        void mo12394a(View view);

        /* JADX INFO: renamed from: b */
        void mo12395b(int i10);
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$d */
    public class RunnableC2607d implements Runnable {

        /* JADX INFO: renamed from: a */
        public final View f9725a;

        /* JADX INFO: renamed from: b */
        public final boolean f9726b;

        public RunnableC2607d(View view, boolean z10) {
            this.f9725a = view;
            this.f9726b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC2606c interfaceC2606c;
            C10878c c10878c = SwipeDismissBehavior.this.f9710a;
            if (c10878c != null && c10878c.m42972k(true)) {
                C0400o0.m2267e0(this.f9725a, this);
            } else {
                if (!this.f9726b || (interfaceC2606c = SwipeDismissBehavior.this.f9711b) == null) {
                    return;
                }
                interfaceC2606c.mo12394a(this.f9725a);
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public static float m12375K(float f10, float f11, float f12) {
        return Math.min(Math.max(f10, f11), f12);
    }

    /* JADX INFO: renamed from: L */
    public static int m12376L(int i10, int i11, int i12) {
        return Math.min(Math.max(i10, i11), i12);
    }

    /* JADX INFO: renamed from: N */
    public static float m12377N(float f10, float f11, float f12) {
        return (f12 - f10) / (f11 - f10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: H */
    public boolean mo1846H(CoordinatorLayout coordinatorLayout, V v8, MotionEvent motionEvent) {
        if (this.f9710a == null) {
            return false;
        }
        if (this.f9713d && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f9710a.m42985z(motionEvent);
        return true;
    }

    /* JADX INFO: renamed from: J */
    public boolean mo12378J(@NonNull View view) {
        return true;
    }

    /* JADX INFO: renamed from: M */
    public final void m12379M(ViewGroup viewGroup) {
        if (this.f9710a == null) {
            this.f9710a = this.f9715f ? C10878c.m42951l(viewGroup, this.f9714e, this.f9720k) : C10878c.m42952m(viewGroup, this.f9720k);
        }
    }

    /* JADX INFO: renamed from: O */
    public void m12380O(float f10) {
        this.f9719j = m12375K(0.0f, f10, 1.0f);
    }

    /* JADX INFO: renamed from: P */
    public void m12381P(InterfaceC2606c interfaceC2606c) {
        this.f9711b = interfaceC2606c;
    }

    /* JADX INFO: renamed from: Q */
    public void m12382Q(float f10) {
        this.f9718i = m12375K(0.0f, f10, 1.0f);
    }

    /* JADX INFO: renamed from: R */
    public void m12383R(int i10) {
        this.f9716g = i10;
    }

    /* JADX INFO: renamed from: S */
    public final void m12384S(View view) {
        C0400o0.m2271g0(view, 1048576);
        if (mo12378J(view)) {
            C0400o0.m2275i0(view, C13038p.a.f47774y, null, new C2605b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: o */
    public boolean mo1857o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull MotionEvent motionEvent) {
        boolean zM1802B = this.f9712c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zM1802B = coordinatorLayout.m1802B(v8, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f9712c = zM1802B;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f9712c = false;
        }
        if (zM1802B) {
            m12379M(coordinatorLayout);
            if (!this.f9713d && this.f9710a.m42959G(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: p */
    public boolean mo1858p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, int i10) {
        boolean zMo1858p = super.mo1858p(coordinatorLayout, v8, i10);
        if (C0400o0.m2304x(v8) == 0) {
            C0400o0.m2303w0(v8, 1);
            m12384S(v8);
        }
        return zMo1858p;
    }
}
