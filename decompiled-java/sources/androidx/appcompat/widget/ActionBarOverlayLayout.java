package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.InterfaceC0231i;
import androidx.core.graphics.Insets;
import androidx.core.view.C0400o0;
import androidx.core.view.C0417x;
import androidx.core.view.InterfaceC0413v;
import androidx.core.view.InterfaceC0415w;
import androidx.core.view.WindowInsetsCompat;
import com.google.mlkit.vision.barcode.common.Barcode;
import p183i.C6366a;
import p183i.C6371f;
import p371q.InterfaceC10165f0;
import p371q.InterfaceC10168g0;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC10165f0, InterfaceC0413v, InterfaceC0415w {

    /* JADX INFO: renamed from: G */
    public static final int[] f1047G = {C6366a.f24262b, R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: H */
    public static final WindowInsetsCompat f1048H = new WindowInsetsCompat.Builder().setSystemWindowInsets(Insets.m1907of(0, 1, 0, 1)).build();

    /* JADX INFO: renamed from: I */
    public static final Rect f1049I = new Rect();

    /* JADX INFO: renamed from: A */
    public ViewPropertyAnimator f1050A;

    /* JADX INFO: renamed from: B */
    public final AnimatorListenerAdapter f1051B;

    /* JADX INFO: renamed from: C */
    public final Runnable f1052C;

    /* JADX INFO: renamed from: D */
    public final Runnable f1053D;

    /* JADX INFO: renamed from: E */
    public final C0417x f1054E;

    /* JADX INFO: renamed from: F */
    public final C0242f f1055F;

    /* JADX INFO: renamed from: a */
    public int f1056a;

    /* JADX INFO: renamed from: b */
    public int f1057b;

    /* JADX INFO: renamed from: c */
    public ContentFrameLayout f1058c;

    /* JADX INFO: renamed from: d */
    public ActionBarContainer f1059d;

    /* JADX INFO: renamed from: e */
    public InterfaceC10168g0 f1060e;

    /* JADX INFO: renamed from: f */
    public Drawable f1061f;

    /* JADX INFO: renamed from: g */
    public boolean f1062g;

    /* JADX INFO: renamed from: h */
    public boolean f1063h;

    /* JADX INFO: renamed from: i */
    public boolean f1064i;

    /* JADX INFO: renamed from: j */
    public boolean f1065j;

    /* JADX INFO: renamed from: k */
    public int f1066k;

    /* JADX INFO: renamed from: l */
    public int f1067l;

    /* JADX INFO: renamed from: m */
    public final Rect f1068m;

    /* JADX INFO: renamed from: n */
    public final Rect f1069n;

    /* JADX INFO: renamed from: o */
    public final Rect f1070o;

    /* JADX INFO: renamed from: p */
    public final Rect f1071p;

    /* JADX INFO: renamed from: q */
    public final Rect f1072q;

    /* JADX INFO: renamed from: r */
    public final Rect f1073r;

    /* JADX INFO: renamed from: s */
    public final Rect f1074s;

    /* JADX INFO: renamed from: t */
    public final Rect f1075t;

    /* JADX INFO: renamed from: u */
    @NonNull
    public WindowInsetsCompat f1076u;

    /* JADX INFO: renamed from: v */
    @NonNull
    public WindowInsetsCompat f1077v;

    /* JADX INFO: renamed from: w */
    @NonNull
    public WindowInsetsCompat f1078w;

    /* JADX INFO: renamed from: x */
    @NonNull
    public WindowInsetsCompat f1079x;

    /* JADX INFO: renamed from: y */
    public InterfaceC0240d f1080y;

    /* JADX INFO: renamed from: z */
    public OverScroller f1081z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$a */
    public class C0237a extends AnimatorListenerAdapter {
        public C0237a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f1050A = null;
            actionBarOverlayLayout.f1065j = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f1050A = null;
            actionBarOverlayLayout.f1065j = false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$b */
    public class RunnableC0238b implements Runnable {
        public RunnableC0238b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.m1007v();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f1050A = actionBarOverlayLayout.f1059d.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f1051B);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$c */
    public class RunnableC0239c implements Runnable {
        public RunnableC0239c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.m1007v();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f1050A = actionBarOverlayLayout.f1059d.animate().translationY(-ActionBarOverlayLayout.this.f1059d.getHeight()).setListener(ActionBarOverlayLayout.this.f1051B);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$d */
    public interface InterfaceC0240d {
        /* JADX INFO: renamed from: a */
        void mo1012a();

        /* JADX INFO: renamed from: b */
        void mo1013b();

        /* JADX INFO: renamed from: c */
        void mo1014c(boolean z10);

        /* JADX INFO: renamed from: d */
        void mo1015d();

        /* JADX INFO: renamed from: e */
        void mo1016e();

        void onWindowVisibilityChanged(int i10);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$e */
    public static class C0241e extends ViewGroup.MarginLayoutParams {
        public C0241e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0241e(int i10, int i11) {
            super(i10, i11);
        }

        public C0241e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$f */
    public static final class C0242f extends View {
        public C0242f(Context context) {
            super(context);
            setWillNotDraw(true);
        }

        @Override // android.view.View
        public int getWindowSystemUiVisibility() {
            return 0;
        }
    }

    public ActionBarOverlayLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1057b = 0;
        this.f1068m = new Rect();
        this.f1069n = new Rect();
        this.f1070o = new Rect();
        this.f1071p = new Rect();
        this.f1072q = new Rect();
        this.f1073r = new Rect();
        this.f1074s = new Rect();
        this.f1075t = new Rect();
        WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.CONSUMED;
        this.f1076u = windowInsetsCompat;
        this.f1077v = windowInsetsCompat;
        this.f1078w = windowInsetsCompat;
        this.f1079x = windowInsetsCompat;
        this.f1051B = new C0237a();
        this.f1052C = new RunnableC0238b();
        this.f1053D = new RunnableC0239c();
        m1008w(context);
        this.f1054E = new C0417x(this);
        C0242f c0242f = new C0242f(context);
        this.f1055F = c0242f;
        addView(c0242f);
    }

    /* JADX INFO: renamed from: A */
    public void m983A() {
        if (this.f1058c == null) {
            this.f1058c = (ContentFrameLayout) findViewById(C6371f.f24374b);
            this.f1059d = (ActionBarContainer) findViewById(C6371f.f24375c);
            this.f1060e = m1006u(findViewById(C6371f.f24373a));
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m984B() {
        m1007v();
        this.f1052C.run();
    }

    /* JADX INFO: renamed from: C */
    public final boolean m985C(float f10) {
        this.f1081z.fling(0, 0, 0, (int) f10, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.f1081z.getFinalY() > this.f1059d.getHeight();
    }

    @Override // p371q.InterfaceC10165f0
    /* JADX INFO: renamed from: a */
    public boolean mo986a() {
        m983A();
        return this.f1060e.mo1247a();
    }

    @Override // p371q.InterfaceC10165f0
    /* JADX INFO: renamed from: b */
    public boolean mo987b() {
        m983A();
        return this.f1060e.mo1248b();
    }

    @Override // p371q.InterfaceC10165f0
    /* JADX INFO: renamed from: c */
    public boolean mo988c() {
        m983A();
        return this.f1060e.mo1249c();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0241e;
    }

    @Override // p371q.InterfaceC10165f0
    /* JADX INFO: renamed from: d */
    public void mo989d(Menu menu, InterfaceC0231i.a aVar) {
        m983A();
        this.f1060e.mo1250d(menu, aVar);
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (this.f1061f != null) {
            int bottom = this.f1059d.getVisibility() == 0 ? (int) (this.f1059d.getBottom() + this.f1059d.getTranslationY() + 0.5f) : 0;
            this.f1061f.setBounds(0, bottom, getWidth(), this.f1061f.getIntrinsicHeight() + bottom);
            this.f1061f.draw(canvas);
        }
    }

    @Override // p371q.InterfaceC10165f0
    /* JADX INFO: renamed from: e */
    public boolean mo990e() {
        m983A();
        return this.f1060e.mo1251e();
    }

    @Override // p371q.InterfaceC10165f0
    /* JADX INFO: renamed from: f */
    public void mo991f() {
        m983A();
        this.f1060e.mo1252f();
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // p371q.InterfaceC10165f0
    /* JADX INFO: renamed from: g */
    public boolean mo992g() {
        m983A();
        return this.f1060e.mo1253g();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f1059d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f1054E.m2462a();
    }

    public CharSequence getTitle() {
        m983A();
        return this.f1060e.getTitle();
    }

    @Override // p371q.InterfaceC10165f0
    /* JADX INFO: renamed from: h */
    public void mo993h(int i10) {
        m983A();
        if (i10 == 2) {
            this.f1060e.mo1259m();
        } else if (i10 == 5) {
            this.f1060e.mo1266t();
        } else {
            if (i10 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.core.view.InterfaceC0413v
    /* JADX INFO: renamed from: i */
    public void mo994i(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // androidx.core.view.InterfaceC0413v
    /* JADX INFO: renamed from: j */
    public void mo995j(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // androidx.core.view.InterfaceC0413v
    /* JADX INFO: renamed from: k */
    public void mo996k(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    @Override // p371q.InterfaceC10165f0
    /* JADX INFO: renamed from: l */
    public void mo997l() {
        m983A();
        this.f1060e.mo1261o();
    }

    @Override // androidx.core.view.InterfaceC0415w
    /* JADX INFO: renamed from: m */
    public void mo998m(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        mo999n(view, i10, i11, i12, i13, i14);
    }

    @Override // androidx.core.view.InterfaceC0413v
    /* JADX INFO: renamed from: n */
    public void mo999n(View view, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    @Override // androidx.core.view.InterfaceC0413v
    /* JADX INFO: renamed from: o */
    public boolean mo1000o(View view, View view2, int i10, int i11) {
        return i11 == 0 && onStartNestedScroll(view, view2, i10);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(@NonNull WindowInsets windowInsets) {
        m983A();
        WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.toWindowInsetsCompat(windowInsets, this);
        boolean zM1002q = m1002q(this.f1059d, new Rect(windowInsetsCompat.getSystemWindowInsetLeft(), windowInsetsCompat.getSystemWindowInsetTop(), windowInsetsCompat.getSystemWindowInsetRight(), windowInsetsCompat.getSystemWindowInsetBottom()), true, true, false, true);
        C0400o0.m2268f(this, windowInsetsCompat, this.f1068m);
        Rect rect = this.f1068m;
        WindowInsetsCompat windowInsetsCompatInset = windowInsetsCompat.inset(rect.left, rect.top, rect.right, rect.bottom);
        this.f1076u = windowInsetsCompatInset;
        boolean z10 = true;
        if (!this.f1077v.equals(windowInsetsCompatInset)) {
            this.f1077v = this.f1076u;
            zM1002q = true;
        }
        if (this.f1069n.equals(this.f1068m)) {
            z10 = zM1002q;
        } else {
            this.f1069n.set(this.f1068m);
        }
        if (z10) {
            requestLayout();
        }
        return windowInsetsCompat.consumeDisplayCutout().consumeSystemWindowInsets().consumeStableInsets().toWindowInsets();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m1008w(getContext());
        C0400o0.m2277j0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m1007v();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                C0241e c0241e = (C0241e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = ((ViewGroup.MarginLayoutParams) c0241e).leftMargin + paddingLeft;
                int i16 = ((ViewGroup.MarginLayoutParams) c0241e).topMargin + paddingTop;
                childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int measuredHeight;
        m983A();
        measureChildWithMargins(this.f1059d, i10, 0, i11, 0);
        C0241e c0241e = (C0241e) this.f1059d.getLayoutParams();
        int iMax = Math.max(0, this.f1059d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0241e).leftMargin + ((ViewGroup.MarginLayoutParams) c0241e).rightMargin);
        int iMax2 = Math.max(0, this.f1059d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0241e).topMargin + ((ViewGroup.MarginLayoutParams) c0241e).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f1059d.getMeasuredState());
        boolean z10 = (C0400o0.m2241K(this) & Barcode.FORMAT_QR_CODE) != 0;
        if (z10) {
            measuredHeight = this.f1056a;
            if (this.f1063h && this.f1059d.getTabContainer() != null) {
                measuredHeight += this.f1056a;
            }
        } else {
            measuredHeight = this.f1059d.getVisibility() != 8 ? this.f1059d.getMeasuredHeight() : 0;
        }
        this.f1070o.set(this.f1068m);
        this.f1078w = this.f1076u;
        if (this.f1062g || z10 || !m1003r()) {
            this.f1078w = new WindowInsetsCompat.Builder(this.f1078w).setSystemWindowInsets(Insets.m1907of(this.f1078w.getSystemWindowInsetLeft(), this.f1078w.getSystemWindowInsetTop() + measuredHeight, this.f1078w.getSystemWindowInsetRight(), this.f1078w.getSystemWindowInsetBottom())).build();
        } else {
            Rect rect = this.f1070o;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.f1078w = this.f1078w.inset(0, measuredHeight, 0, 0);
        }
        m1002q(this.f1058c, this.f1070o, true, true, true, true);
        if (!this.f1079x.equals(this.f1078w)) {
            WindowInsetsCompat windowInsetsCompat = this.f1078w;
            this.f1079x = windowInsetsCompat;
            C0400o0.m2270g(this.f1058c, windowInsetsCompat);
        }
        measureChildWithMargins(this.f1058c, i10, 0, i11, 0);
        C0241e c0241e2 = (C0241e) this.f1058c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f1058c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0241e2).leftMargin + ((ViewGroup.MarginLayoutParams) c0241e2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f1058c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0241e2).topMargin + ((ViewGroup.MarginLayoutParams) c0241e2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f1058c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (!this.f1064i || !z10) {
            return false;
        }
        if (m985C(f11)) {
            m1001p();
        } else {
            m984B();
        }
        this.f1065j = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.f1066k + i11;
        this.f1066k = i14;
        setActionBarHideOffset(i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f1054E.m2463b(view, view2, i10);
        this.f1066k = getActionBarHideOffset();
        m1007v();
        InterfaceC0240d interfaceC0240d = this.f1080y;
        if (interfaceC0240d != null) {
            interfaceC0240d.mo1016e();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) == 0 || this.f1059d.getVisibility() != 0) {
            return false;
        }
        return this.f1064i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f1064i && !this.f1065j) {
            if (this.f1066k <= this.f1059d.getHeight()) {
                m1011z();
            } else {
                m1010y();
            }
        }
        InterfaceC0240d interfaceC0240d = this.f1080y;
        if (interfaceC0240d != null) {
            interfaceC0240d.mo1013b();
        }
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i10) {
        super.onWindowSystemUiVisibilityChanged(i10);
        m983A();
        int i11 = this.f1067l ^ i10;
        this.f1067l = i10;
        boolean z10 = (i10 & 4) == 0;
        boolean z11 = (i10 & Barcode.FORMAT_QR_CODE) != 0;
        InterfaceC0240d interfaceC0240d = this.f1080y;
        if (interfaceC0240d != null) {
            interfaceC0240d.mo1014c(!z11);
            if (z10 || !z11) {
                this.f1080y.mo1012a();
            } else {
                this.f1080y.mo1015d();
            }
        }
        if ((i11 & Barcode.FORMAT_QR_CODE) == 0 || this.f1080y == null) {
            return;
        }
        C0400o0.m2277j0(this);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f1057b = i10;
        InterfaceC0240d interfaceC0240d = this.f1080y;
        if (interfaceC0240d != null) {
            interfaceC0240d.onWindowVisibilityChanged(i10);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m1001p() {
        m1007v();
        this.f1053D.run();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q */
    public final boolean m1002q(@NonNull View view, @NonNull Rect rect, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        C0241e c0241e = (C0241e) view.getLayoutParams();
        if (z10) {
            int i10 = ((ViewGroup.MarginLayoutParams) c0241e).leftMargin;
            int i11 = rect.left;
            if (i10 != i11) {
                ((ViewGroup.MarginLayoutParams) c0241e).leftMargin = i11;
                z14 = true;
            } else {
                z14 = false;
            }
        } else {
            z14 = false;
        }
        if (z11) {
            int i12 = ((ViewGroup.MarginLayoutParams) c0241e).topMargin;
            int i13 = rect.top;
            if (i12 != i13) {
                ((ViewGroup.MarginLayoutParams) c0241e).topMargin = i13;
                z14 = true;
            }
        }
        if (z13) {
            int i14 = ((ViewGroup.MarginLayoutParams) c0241e).rightMargin;
            int i15 = rect.right;
            if (i14 != i15) {
                ((ViewGroup.MarginLayoutParams) c0241e).rightMargin = i15;
                z14 = true;
            }
        }
        if (z12) {
            int i16 = ((ViewGroup.MarginLayoutParams) c0241e).bottomMargin;
            int i17 = rect.bottom;
            if (i16 != i17) {
                ((ViewGroup.MarginLayoutParams) c0241e).bottomMargin = i17;
                return true;
            }
        }
        return z14;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m1003r() {
        C0400o0.m2268f(this.f1055F, f1048H, this.f1071p);
        return !this.f1071p.equals(f1049I);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public C0241e generateDefaultLayoutParams() {
        return new C0241e(-1, -1);
    }

    public void setActionBarHideOffset(int i10) {
        m1007v();
        this.f1059d.setTranslationY(-Math.max(0, Math.min(i10, this.f1059d.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC0240d interfaceC0240d) {
        this.f1080y = interfaceC0240d;
        if (getWindowToken() != null) {
            this.f1080y.onWindowVisibilityChanged(this.f1057b);
            int i10 = this.f1067l;
            if (i10 != 0) {
                onWindowSystemUiVisibilityChanged(i10);
                C0400o0.m2277j0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z10) {
        this.f1063h = z10;
    }

    public void setHideOnContentScrollEnabled(boolean z10) {
        if (z10 != this.f1064i) {
            this.f1064i = z10;
            if (z10) {
                return;
            }
            m1007v();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i10) {
        m983A();
        this.f1060e.setIcon(i10);
    }

    public void setLogo(int i10) {
        m983A();
        this.f1060e.mo1263q(i10);
    }

    public void setOverlayMode(boolean z10) {
        this.f1062g = z10;
    }

    public void setShowingForActionMode(boolean z10) {
    }

    public void setUiOptions(int i10) {
    }

    @Override // p371q.InterfaceC10165f0
    public void setWindowCallback(Window.Callback callback) {
        m983A();
        this.f1060e.setWindowCallback(callback);
    }

    @Override // p371q.InterfaceC10165f0
    public void setWindowTitle(CharSequence charSequence) {
        m983A();
        this.f1060e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public C0241e generateLayoutParams(AttributeSet attributeSet) {
        return new C0241e(getContext(), attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public final InterfaceC10168g0 m1006u(View view) {
        if (view instanceof InterfaceC10168g0) {
            return (InterfaceC10168g0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: v */
    public void m1007v() {
        removeCallbacks(this.f1052C);
        removeCallbacks(this.f1053D);
        ViewPropertyAnimator viewPropertyAnimator = this.f1050A;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m1008w(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f1047G);
        this.f1056a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f1061f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f1081z = new OverScroller(context);
    }

    /* JADX INFO: renamed from: x */
    public boolean m1009x() {
        return this.f1062g;
    }

    /* JADX INFO: renamed from: y */
    public final void m1010y() {
        m1007v();
        postDelayed(this.f1053D, 600L);
    }

    /* JADX INFO: renamed from: z */
    public final void m1011z() {
        m1007v();
        postDelayed(this.f1052C, 600L);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0241e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        m983A();
        this.f1060e.setIcon(drawable);
    }
}
