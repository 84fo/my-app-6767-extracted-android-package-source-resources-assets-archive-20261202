package com.google.android.material.bottomsheet;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0359a;
import androidx.core.view.C0367c1;
import androidx.core.view.C0400o0;
import androidx.core.view.InterfaceC0419y;
import androidx.core.view.WindowInsetsCompat;
import bd.C1189d;
import bd.C1203r;
import id.C6502g;
import p074dd.C3702c;
import p204j.DialogC6700l;
import p217jc.C6833b;
import p217jc.C6837f;
import p217jc.C6839h;
import p217jc.C6841j;
import p580y2.C13038p;
import vc.C12025a;

/* JADX INFO: renamed from: com.google.android.material.bottomsheet.a */
/* JADX INFO: loaded from: classes2.dex */
public class DialogC2626a extends DialogC6700l {

    /* JADX INFO: renamed from: g */
    public BottomSheetBehavior<FrameLayout> f9857g;

    /* JADX INFO: renamed from: h */
    public FrameLayout f9858h;

    /* JADX INFO: renamed from: i */
    public CoordinatorLayout f9859i;

    /* JADX INFO: renamed from: j */
    public FrameLayout f9860j;

    /* JADX INFO: renamed from: k */
    public boolean f9861k;

    /* JADX INFO: renamed from: l */
    public boolean f9862l;

    /* JADX INFO: renamed from: m */
    public boolean f9863m;

    /* JADX INFO: renamed from: n */
    public boolean f9864n;

    /* JADX INFO: renamed from: o */
    public f f9865o;

    /* JADX INFO: renamed from: p */
    public boolean f9866p;

    /* JADX INFO: renamed from: q */
    public C3702c f9867q;

    /* JADX INFO: renamed from: r */
    @NonNull
    public BottomSheetBehavior.AbstractC2623g f9868r;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.a$a */
    public class a implements InterfaceC0419y {
        public a() {
        }

        @Override // androidx.core.view.InterfaceC0419y
        /* JADX INFO: renamed from: J */
        public WindowInsetsCompat mo1838J(View view, WindowInsetsCompat windowInsetsCompat) {
            if (DialogC2626a.this.f9865o != null) {
                DialogC2626a.this.f9857g.m12478F0(DialogC2626a.this.f9865o);
            }
            if (windowInsetsCompat != null) {
                DialogC2626a dialogC2626a = DialogC2626a.this;
                dialogC2626a.f9865o = new f(dialogC2626a.f9860j, windowInsetsCompat, null);
                DialogC2626a.this.f9865o.m12562e(DialogC2626a.this.getWindow());
                DialogC2626a.this.f9857g.m12504c0(DialogC2626a.this.f9865o);
            }
            return windowInsetsCompat;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.a$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogC2626a dialogC2626a = DialogC2626a.this;
            if (dialogC2626a.f9862l && dialogC2626a.isShowing() && DialogC2626a.this.m12560z()) {
                DialogC2626a.this.cancel();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.a$c */
    public class c extends C0359a {
        public c() {
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: g */
        public void mo2041g(View view, @NonNull C13038p c13038p) {
            super.mo2041g(view, c13038p);
            if (!DialogC2626a.this.f9862l) {
                c13038p.m49783q0(false);
            } else {
                c13038p.m49753a(1048576);
                c13038p.m49783q0(true);
            }
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: j */
        public boolean mo2044j(View view, int i10, Bundle bundle) {
            if (i10 == 1048576) {
                DialogC2626a dialogC2626a = DialogC2626a.this;
                if (dialogC2626a.f9862l) {
                    dialogC2626a.cancel();
                    return true;
                }
            }
            return super.mo2044j(view, i10, bundle);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.a$d */
    public class d implements View.OnTouchListener {
        public d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.a$e */
    public class e extends BottomSheetBehavior.AbstractC2623g {
        public e() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC2623g
        /* JADX INFO: renamed from: b */
        public void mo12541b(@NonNull View view, float f10) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC2623g
        /* JADX INFO: renamed from: c */
        public void mo12542c(@NonNull View view, int i10) {
            if (i10 == 5) {
                DialogC2626a.this.cancel();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.a$f */
    public static class f extends BottomSheetBehavior.AbstractC2623g {

        /* JADX INFO: renamed from: a */
        public final Boolean f9874a;

        /* JADX INFO: renamed from: b */
        @NonNull
        public final WindowInsetsCompat f9875b;

        /* JADX INFO: renamed from: c */
        public Window f9876c;

        /* JADX INFO: renamed from: d */
        public boolean f9877d;

        public /* synthetic */ f(View view, WindowInsetsCompat windowInsetsCompat, a aVar) {
            this(view, windowInsetsCompat);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC2623g
        /* JADX INFO: renamed from: a */
        public void mo12540a(@NonNull View view) {
            m12561d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC2623g
        /* JADX INFO: renamed from: b */
        public void mo12541b(@NonNull View view, float f10) {
            m12561d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC2623g
        /* JADX INFO: renamed from: c */
        public void mo12542c(@NonNull View view, int i10) {
            m12561d(view);
        }

        /* JADX INFO: renamed from: d */
        public final void m12561d(View view) {
            if (view.getTop() < this.f9875b.getSystemWindowInsetTop()) {
                Window window = this.f9876c;
                if (window != null) {
                    Boolean bool = this.f9874a;
                    C1189d.m6543f(window, bool == null ? this.f9877d : bool.booleanValue());
                }
                view.setPadding(view.getPaddingLeft(), this.f9875b.getSystemWindowInsetTop() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
                return;
            }
            if (view.getTop() != 0) {
                Window window2 = this.f9876c;
                if (window2 != null) {
                    C1189d.m6543f(window2, this.f9877d);
                }
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        /* JADX INFO: renamed from: e */
        public void m12562e(Window window) {
            if (this.f9876c == window) {
                return;
            }
            this.f9876c = window;
            if (window != null) {
                this.f9877d = C0367c1.m2062a(window, window.getDecorView()).m2191b();
            }
        }

        public f(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
            this.f9875b = windowInsetsCompat;
            C6502g c6502gM12531t0 = BottomSheetBehavior.m12472q0(view).m12531t0();
            ColorStateList colorStateListM27724x = c6502gM12531t0 != null ? c6502gM12531t0.m27724x() : C0400o0.m2292r(view);
            if (colorStateListM27724x != null) {
                this.f9874a = Boolean.valueOf(C12025a.m46592h(colorStateListM27724x.getDefaultColor()));
                return;
            }
            Integer numM6598e = C1203r.m6598e(view);
            if (numM6598e != null) {
                this.f9874a = Boolean.valueOf(C12025a.m46592h(numM6598e.intValue()));
            } else {
                this.f9874a = null;
            }
        }
    }

    public DialogC2626a(@NonNull Context context, int i10) {
        super(context, m12549m(context, i10));
        this.f9862l = true;
        this.f9863m = true;
        this.f9868r = new e();
        m28458o(1);
        this.f9866p = getContext().getTheme().obtainStyledAttributes(new int[]{C6833b.f26329t}).getBoolean(0, false);
    }

    /* JADX INFO: renamed from: m */
    public static int m12549m(@NonNull Context context, int i10) {
        if (i10 != 0) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(C6833b.f26303b, typedValue, true) ? typedValue.resourceId : C6841j.f26527c;
    }

    /* JADX INFO: renamed from: B */
    public final void m12554B() {
        C3702c c3702c = this.f9867q;
        if (c3702c == null) {
            return;
        }
        if (this.f9862l) {
            c3702c.m19231b();
        } else {
            c3702c.m19233d();
        }
    }

    /* JADX INFO: renamed from: C */
    public final View m12555C(int i10, View view, ViewGroup.LayoutParams layoutParams) {
        m12556u();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f9858h.findViewById(C6837f.f26450e);
        if (i10 != 0 && view == null) {
            view = getLayoutInflater().inflate(i10, (ViewGroup) coordinatorLayout, false);
        }
        if (this.f9866p) {
            C0400o0.m2222A0(this.f9860j, new a());
        }
        this.f9860j.removeAllViews();
        if (layoutParams == null) {
            this.f9860j.addView(view);
        } else {
            this.f9860j.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(C6837f.f26444V).setOnClickListener(new b());
        C0400o0.m2283m0(this.f9860j, new c());
        this.f9860j.setOnTouchListener(new d());
        return this.f9858h;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorM12557v = m12557v();
        if (!this.f9861k || bottomSheetBehaviorM12557v.m12533v0() == 5) {
            super.cancel();
        } else {
            bottomSheetBehaviorM12557v.m12495X0(5);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z10 = this.f9866p && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.f9858h;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z10);
            }
            CoordinatorLayout coordinatorLayout = this.f9859i;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z10);
            }
            C0367c1.m2063b(window, !z10);
            f fVar = this.f9865o;
            if (fVar != null) {
                fVar.m12562e(window);
            }
        }
        m12554B();
    }

    @Override // p204j.DialogC6700l, p089e.DialogC3998w, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        f fVar = this.f9865o;
        if (fVar != null) {
            fVar.m12562e(null);
        }
        C3702c c3702c = this.f9867q;
        if (c3702c != null) {
            c3702c.m19233d();
        }
    }

    @Override // p089e.DialogC3998w, android.app.Dialog
    public void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f9857g;
        if (bottomSheetBehavior == null || bottomSheetBehavior.m12533v0() != 5) {
            return;
        }
        this.f9857g.m12495X0(4);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z10) {
        super.setCancelable(z10);
        if (this.f9862l != z10) {
            this.f9862l = z10;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f9857g;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.m12487P0(z10);
            }
            if (getWindow() != null) {
                m12554B();
            }
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z10) {
        super.setCanceledOnTouchOutside(z10);
        if (z10 && !this.f9862l) {
            this.f9862l = true;
        }
        this.f9863m = z10;
        this.f9864n = true;
    }

    @Override // p204j.DialogC6700l, p089e.DialogC3998w, android.app.Dialog
    public void setContentView(int i10) {
        super.setContentView(m12555C(i10, null, null));
    }

    /* JADX INFO: renamed from: u */
    public final FrameLayout m12556u() {
        if (this.f9858h == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), C6839h.f26475a, null);
            this.f9858h = frameLayout;
            this.f9859i = (CoordinatorLayout) frameLayout.findViewById(C6837f.f26450e);
            FrameLayout frameLayout2 = (FrameLayout) this.f9858h.findViewById(C6837f.f26451f);
            this.f9860j = frameLayout2;
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorM12472q0 = BottomSheetBehavior.m12472q0(frameLayout2);
            this.f9857g = bottomSheetBehaviorM12472q0;
            bottomSheetBehaviorM12472q0.m12504c0(this.f9868r);
            this.f9857g.m12487P0(this.f9862l);
            this.f9867q = new C3702c(this.f9857g, this.f9860j);
        }
        return this.f9858h;
    }

    @NonNull
    /* JADX INFO: renamed from: v */
    public BottomSheetBehavior<FrameLayout> m12557v() {
        if (this.f9857g == null) {
            m12556u();
        }
        return this.f9857g;
    }

    /* JADX INFO: renamed from: w */
    public boolean m12558w() {
        return this.f9861k;
    }

    /* JADX INFO: renamed from: y */
    public void m12559y() {
        this.f9857g.m12478F0(this.f9868r);
    }

    /* JADX INFO: renamed from: z */
    public boolean m12560z() {
        if (!this.f9864n) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            this.f9863m = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f9864n = true;
        }
        return this.f9863m;
    }

    @Override // p204j.DialogC6700l, p089e.DialogC3998w, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(m12555C(0, view, null));
    }

    @Override // p204j.DialogC6700l, p089e.DialogC3998w, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(m12555C(0, view, layoutParams));
    }
}
