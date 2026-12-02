package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C0227e;
import androidx.appcompat.view.menu.C0229g;
import androidx.appcompat.view.menu.InterfaceC0231i;
import androidx.appcompat.view.menu.InterfaceC0232j;
import p371q.C10172h1;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends C0288b implements C0227e.b, InterfaceC0232j {

    /* JADX INFO: renamed from: A */
    public InterfaceC0247e f1085A;

    /* JADX INFO: renamed from: p */
    public C0227e f1086p;

    /* JADX INFO: renamed from: q */
    public Context f1087q;

    /* JADX INFO: renamed from: r */
    public int f1088r;

    /* JADX INFO: renamed from: s */
    public boolean f1089s;

    /* JADX INFO: renamed from: t */
    public C0287a f1090t;

    /* JADX INFO: renamed from: u */
    public InterfaceC0231i.a f1091u;

    /* JADX INFO: renamed from: v */
    public C0227e.a f1092v;

    /* JADX INFO: renamed from: w */
    public boolean f1093w;

    /* JADX INFO: renamed from: x */
    public int f1094x;

    /* JADX INFO: renamed from: y */
    public int f1095y;

    /* JADX INFO: renamed from: z */
    public int f1096z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$a */
    public interface InterfaceC0243a {
        /* JADX INFO: renamed from: a */
        boolean mo802a();

        /* JADX INFO: renamed from: b */
        boolean mo803b();
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$b */
    public static class C0244b implements InterfaceC0231i.a {
        @Override // androidx.appcompat.view.menu.InterfaceC0231i.a
        /* JADX INFO: renamed from: b */
        public void mo926b(@NonNull C0227e c0227e, boolean z10) {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0231i.a
        /* JADX INFO: renamed from: c */
        public boolean mo927c(@NonNull C0227e c0227e) {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$c */
    public static class C0245c extends C0288b.a {

        /* JADX INFO: renamed from: a */
        @ViewDebug.ExportedProperty
        public boolean f1097a;

        /* JADX INFO: renamed from: b */
        @ViewDebug.ExportedProperty
        public int f1098b;

        /* JADX INFO: renamed from: c */
        @ViewDebug.ExportedProperty
        public int f1099c;

        /* JADX INFO: renamed from: d */
        @ViewDebug.ExportedProperty
        public boolean f1100d;

        /* JADX INFO: renamed from: e */
        @ViewDebug.ExportedProperty
        public boolean f1101e;

        /* JADX INFO: renamed from: f */
        public boolean f1102f;

        public C0245c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0245c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C0245c(C0245c c0245c) {
            super((ViewGroup.LayoutParams) c0245c);
            this.f1097a = c0245c.f1097a;
        }

        public C0245c(int i10, int i11) {
            super(i10, i11);
            this.f1097a = false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$d */
    public class C0246d implements C0227e.a {
        public C0246d() {
        }

        @Override // androidx.appcompat.view.menu.C0227e.a
        /* JADX INFO: renamed from: a */
        public boolean mo923a(@NonNull C0227e c0227e, @NonNull MenuItem menuItem) {
            InterfaceC0247e interfaceC0247e = ActionMenuView.this.f1085A;
            return interfaceC0247e != null && interfaceC0247e.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.C0227e.a
        /* JADX INFO: renamed from: b */
        public void mo924b(@NonNull C0227e c0227e) {
            C0227e.a aVar = ActionMenuView.this.f1092v;
            if (aVar != null) {
                aVar.mo924b(c0227e);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$e */
    public interface InterfaceC0247e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX INFO: renamed from: J */
    public static int m1017J(View view, int i10, int i11, int i12, int i13) {
        int i14;
        C0245c c0245c = (C0245c) view.getLayoutParams();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i12) - i13, View.MeasureSpec.getMode(i12));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z10 = false;
        boolean z11 = actionMenuItemView != null && actionMenuItemView.m806s();
        if (i11 > 0) {
            i14 = 2;
            if (!z11 || i11 >= 2) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i11 * i10, Integer.MIN_VALUE), iMakeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i15 = measuredWidth / i10;
                if (measuredWidth % i10 != 0) {
                    i15++;
                }
                if (!z11 || i15 >= 2) {
                    i14 = i15;
                }
            } else {
                i14 = 0;
            }
        } else {
            i14 = 0;
        }
        if (!c0245c.f1097a && z11) {
            z10 = true;
        }
        c0245c.f1100d = z10;
        c0245c.f1098b = i14;
        view.measure(View.MeasureSpec.makeMeasureSpec(i10 * i14, 1073741824), iMakeMeasureSpec);
        return i14;
    }

    @Override // androidx.appcompat.widget.C0288b
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public C0245c generateDefaultLayoutParams() {
        C0245c c0245c = new C0245c(-2, -2);
        ((LinearLayout.LayoutParams) c0245c).gravity = 16;
        return c0245c;
    }

    @Override // androidx.appcompat.widget.C0288b
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public C0245c generateLayoutParams(AttributeSet attributeSet) {
        return new C0245c(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.C0288b
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public C0245c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        C0245c c0245c = layoutParams instanceof C0245c ? new C0245c((C0245c) layoutParams) : new C0245c(layoutParams);
        if (((LinearLayout.LayoutParams) c0245c).gravity <= 0) {
            ((LinearLayout.LayoutParams) c0245c).gravity = 16;
        }
        return c0245c;
    }

    /* JADX INFO: renamed from: D */
    public C0245c m1021D() {
        C0245c c0245cGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        c0245cGenerateDefaultLayoutParams.f1097a = true;
        return c0245cGenerateDefaultLayoutParams;
    }

    /* JADX INFO: renamed from: E */
    public boolean m1022E(int i10) {
        boolean zMo802a = false;
        if (i10 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i10 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i10);
        if (i10 < getChildCount() && (childAt instanceof InterfaceC0243a)) {
            zMo802a = ((InterfaceC0243a) childAt).mo802a();
        }
        return (i10 <= 0 || !(childAt2 instanceof InterfaceC0243a)) ? zMo802a : ((InterfaceC0243a) childAt2).mo803b() | zMo802a;
    }

    /* JADX INFO: renamed from: F */
    public boolean m1023F() {
        C0287a c0287a = this.f1090t;
        return c0287a != null && c0287a.m1201C();
    }

    /* JADX INFO: renamed from: G */
    public boolean m1024G() {
        C0287a c0287a = this.f1090t;
        return c0287a != null && c0287a.m1203E();
    }

    /* JADX INFO: renamed from: H */
    public boolean m1025H() {
        C0287a c0287a = this.f1090t;
        return c0287a != null && c0287a.m1204F();
    }

    /* JADX INFO: renamed from: I */
    public boolean m1026I() {
        return this.f1089s;
    }

    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX INFO: renamed from: K */
    public final void m1027K(int i10, int i11) {
        long j10;
        int i12;
        boolean z10;
        ?? r10;
        int i13;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, paddingTop, -2);
        int i14 = size - paddingLeft;
        int i15 = this.f1095y;
        int i16 = i14 / i15;
        int i17 = i14 % i15;
        if (i16 == 0) {
            setMeasuredDimension(i14, 0);
            return;
        }
        int i18 = i15 + (i17 / i16);
        int childCount = getChildCount();
        int iMax = 0;
        int i19 = 0;
        boolean z11 = false;
        int i20 = 0;
        int iMax2 = 0;
        int i21 = 0;
        long j11 = 0;
        while (i19 < childCount) {
            View childAt = getChildAt(i19);
            int i22 = size2;
            if (childAt.getVisibility() == 8) {
                i13 = i18;
            } else {
                boolean z12 = childAt instanceof ActionMenuItemView;
                i20++;
                if (z12) {
                    int i23 = this.f1096z;
                    r10 = 0;
                    childAt.setPadding(i23, 0, i23, 0);
                } else {
                    r10 = 0;
                }
                C0245c c0245c = (C0245c) childAt.getLayoutParams();
                c0245c.f1102f = r10;
                c0245c.f1099c = r10;
                c0245c.f1098b = r10;
                c0245c.f1100d = r10;
                ((LinearLayout.LayoutParams) c0245c).leftMargin = r10;
                ((LinearLayout.LayoutParams) c0245c).rightMargin = r10;
                c0245c.f1101e = z12 && ((ActionMenuItemView) childAt).m806s();
                int iM1017J = m1017J(childAt, i18, c0245c.f1097a ? 1 : i16, childMeasureSpec, paddingTop);
                iMax2 = Math.max(iMax2, iM1017J);
                i13 = i18;
                if (c0245c.f1100d) {
                    i21++;
                }
                if (c0245c.f1097a) {
                    z11 = true;
                }
                i16 -= iM1017J;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iM1017J == 1) {
                    j11 |= (long) (1 << i19);
                }
            }
            i19++;
            size2 = i22;
            i18 = i13;
        }
        int i24 = size2;
        int i25 = i18;
        char c10 = 2;
        boolean z13 = z11 && i20 == 2;
        boolean z14 = false;
        while (true) {
            if (i21 <= 0 || i16 <= 0) {
                j10 = 1;
                break;
            }
            int i26 = Integer.MAX_VALUE;
            long j12 = 0;
            char c11 = c10;
            int i27 = 0;
            int i28 = 0;
            j10 = 1;
            while (i28 < childCount) {
                C0245c c0245c2 = (C0245c) getChildAt(i28).getLayoutParams();
                boolean z15 = z13;
                if (c0245c2.f1100d) {
                    int i29 = c0245c2.f1098b;
                    if (i29 < i26) {
                        j12 = 1 << i28;
                        i26 = i29;
                        i27 = 1;
                    } else if (i29 == i26) {
                        j12 |= 1 << i28;
                        i27++;
                    }
                }
                i28++;
                z13 = z15;
            }
            boolean z16 = z13;
            j11 |= j12;
            if (i27 > i16) {
                break;
            }
            int i30 = i26 + 1;
            int i31 = 0;
            while (i31 < childCount) {
                View childAt2 = getChildAt(i31);
                C0245c c0245c3 = (C0245c) childAt2.getLayoutParams();
                long j13 = 1 << i31;
                if ((j12 & j13) == 0) {
                    if (c0245c3.f1098b == i30) {
                        j11 |= j13;
                    }
                    i31 = i31;
                } else {
                    if (!z16 || !c0245c3.f1101e) {
                        z10 = true;
                    } else if (i16 == 1) {
                        int i32 = this.f1096z;
                        z10 = true;
                        childAt2.setPadding(i32 + i25, 0, i32, 0);
                    } else {
                        z10 = true;
                    }
                    c0245c3.f1098b++;
                    c0245c3.f1102f = z10;
                    i16--;
                }
                i31++;
            }
            c10 = c11;
            z13 = z16;
            z14 = true;
        }
        boolean z17 = !z11 && i20 == 1;
        if (i16 <= 0 || j11 == 0 || (i16 >= i20 - 1 && !z17 && iMax2 <= 1)) {
            i12 = 0;
        } else {
            float fBitCount = Long.bitCount(j11);
            if (z17) {
                i12 = 0;
            } else {
                if ((j11 & j10) != 0) {
                    i12 = 0;
                    if (!((C0245c) getChildAt(0).getLayoutParams()).f1101e) {
                        fBitCount -= 0.5f;
                    }
                } else {
                    i12 = 0;
                }
                int i33 = childCount - 1;
                if ((j11 & ((long) (1 << i33))) != 0 && !((C0245c) getChildAt(i33).getLayoutParams()).f1101e) {
                    fBitCount -= 0.5f;
                }
            }
            int i34 = fBitCount > 0.0f ? (int) ((i16 * i25) / fBitCount) : i12;
            boolean z18 = z14;
            for (int i35 = i12; i35 < childCount; i35++) {
                if ((j11 & ((long) (1 << i35))) != 0) {
                    View childAt3 = getChildAt(i35);
                    C0245c c0245c4 = (C0245c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c0245c4.f1099c = i34;
                        c0245c4.f1102f = true;
                        if (i35 == 0 && !c0245c4.f1101e) {
                            ((LinearLayout.LayoutParams) c0245c4).leftMargin = (-i34) / 2;
                        }
                        z18 = true;
                    } else if (c0245c4.f1097a) {
                        c0245c4.f1099c = i34;
                        c0245c4.f1102f = true;
                        ((LinearLayout.LayoutParams) c0245c4).rightMargin = (-i34) / 2;
                        z18 = true;
                    } else {
                        if (i35 != 0) {
                            ((LinearLayout.LayoutParams) c0245c4).leftMargin = i34 / 2;
                        }
                        if (i35 != childCount - 1) {
                            ((LinearLayout.LayoutParams) c0245c4).rightMargin = i34 / 2;
                        }
                    }
                }
            }
            z14 = z18;
        }
        if (z14) {
            for (int i36 = i12; i36 < childCount; i36++) {
                View childAt4 = getChildAt(i36);
                C0245c c0245c5 = (C0245c) childAt4.getLayoutParams();
                if (c0245c5.f1102f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c0245c5.f1098b * i25) + c0245c5.f1099c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i14, mode != 1073741824 ? iMax : i24);
    }

    /* JADX INFO: renamed from: L */
    public C0227e m1028L() {
        return this.f1086p;
    }

    /* JADX INFO: renamed from: M */
    public void m1029M(InterfaceC0231i.a aVar, C0227e.a aVar2) {
        this.f1091u = aVar;
        this.f1092v = aVar2;
    }

    /* JADX INFO: renamed from: N */
    public boolean m1030N() {
        C0287a c0287a = this.f1090t;
        return c0287a != null && c0287a.m1210L();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0232j
    /* JADX INFO: renamed from: a */
    public void mo812a(C0227e c0227e) {
        this.f1086p = c0227e;
    }

    @Override // androidx.appcompat.view.menu.C0227e.b
    /* JADX INFO: renamed from: b */
    public boolean mo813b(C0229g c0229g) {
        return this.f1086p.m879M(c0229g, 0);
    }

    @Override // androidx.appcompat.widget.C0288b, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0245c;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.f1086p == null) {
            Context context = getContext();
            C0227e c0227e = new C0227e(context);
            this.f1086p = c0227e;
            c0227e.mo885S(new C0246d());
            C0287a c0287a = new C0287a(context);
            this.f1090t = c0287a;
            c0287a.m1209K(true);
            C0287a c0287a2 = this.f1090t;
            InterfaceC0231i.a c0244b = this.f1091u;
            if (c0244b == null) {
                c0244b = new C0244b();
            }
            c0287a2.mo822d(c0244b);
            this.f1086p.m897c(this.f1090t, this.f1087q);
            this.f1090t.m1207I(this);
        }
        return this.f1086p;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.f1090t.m1200B();
    }

    public int getPopupTheme() {
        return this.f1088r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C0287a c0287a = this.f1090t;
        if (c0287a != null) {
            c0287a.mo824f(false);
            if (this.f1090t.m1204F()) {
                this.f1090t.m1201C();
                this.f1090t.m1210L();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m1034z();
    }

    @Override // androidx.appcompat.widget.C0288b, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int width;
        int paddingLeft;
        if (!this.f1093w) {
            super.onLayout(z10, i10, i11, i12, i13);
            return;
        }
        int childCount = getChildCount();
        int i14 = (i13 - i11) / 2;
        int dividerWidth = getDividerWidth();
        int i15 = i12 - i10;
        int paddingRight = (i15 - getPaddingRight()) - getPaddingLeft();
        boolean zM40656b = C10172h1.m40656b(this);
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                C0245c c0245c = (C0245c) childAt.getLayoutParams();
                if (c0245c.f1097a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m1022E(i18)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zM40656b) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) c0245c).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c0245c).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i19 = i14 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i19, width, measuredHeight + i19);
                    paddingRight -= measuredWidth;
                    i16 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c0245c).leftMargin) + ((LinearLayout.LayoutParams) c0245c).rightMargin;
                    m1022E(i18);
                    i17++;
                }
            }
        }
        if (childCount == 1 && i16 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i20 = (i15 / 2) - (measuredWidth2 / 2);
            int i21 = i14 - (measuredHeight2 / 2);
            childAt2.layout(i20, i21, measuredWidth2 + i20, measuredHeight2 + i21);
            return;
        }
        int i22 = i17 - (i16 ^ 1);
        int iMax = Math.max(0, i22 > 0 ? paddingRight / i22 : 0);
        if (zM40656b) {
            int width2 = getWidth() - getPaddingRight();
            for (int i23 = 0; i23 < childCount; i23++) {
                View childAt3 = getChildAt(i23);
                C0245c c0245c2 = (C0245c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c0245c2.f1097a) {
                    int i24 = width2 - ((LinearLayout.LayoutParams) c0245c2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i25 = i14 - (measuredHeight3 / 2);
                    childAt3.layout(i24 - measuredWidth3, i25, i24, measuredHeight3 + i25);
                    width2 = i24 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c0245c2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i26 = 0; i26 < childCount; i26++) {
            View childAt4 = getChildAt(i26);
            C0245c c0245c3 = (C0245c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c0245c3.f1097a) {
                int i27 = paddingLeft2 + ((LinearLayout.LayoutParams) c0245c3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i28 = i14 - (measuredHeight4 / 2);
                childAt4.layout(i27, i28, i27 + measuredWidth4, measuredHeight4 + i28);
                paddingLeft2 = i27 + measuredWidth4 + ((LinearLayout.LayoutParams) c0245c3).rightMargin + iMax;
            }
        }
    }

    @Override // androidx.appcompat.widget.C0288b, android.view.View
    public void onMeasure(int i10, int i11) {
        C0227e c0227e;
        boolean z10 = this.f1093w;
        boolean z11 = View.MeasureSpec.getMode(i10) == 1073741824;
        this.f1093w = z11;
        if (z10 != z11) {
            this.f1094x = 0;
        }
        int size = View.MeasureSpec.getSize(i10);
        if (this.f1093w && (c0227e = this.f1086p) != null && size != this.f1094x) {
            this.f1094x = size;
            c0227e.m878L(true);
        }
        int childCount = getChildCount();
        if (this.f1093w && childCount > 0) {
            m1027K(i10, i11);
            return;
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            C0245c c0245c = (C0245c) getChildAt(i12).getLayoutParams();
            ((LinearLayout.LayoutParams) c0245c).rightMargin = 0;
            ((LinearLayout.LayoutParams) c0245c).leftMargin = 0;
        }
        super.onMeasure(i10, i11);
    }

    public void setExpandedActionViewsExclusive(boolean z10) {
        this.f1090t.m1206H(z10);
    }

    public void setOnMenuItemClickListener(InterfaceC0247e interfaceC0247e) {
        this.f1085A = interfaceC0247e;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.f1090t.m1208J(drawable);
    }

    public void setOverflowReserved(boolean z10) {
        this.f1089s = z10;
    }

    public void setPopupTheme(int i10) {
        if (this.f1088r != i10) {
            this.f1088r = i10;
            if (i10 == 0) {
                this.f1087q = getContext();
            } else {
                this.f1087q = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setPresenter(C0287a c0287a) {
        this.f1090t = c0287a;
        c0287a.m1207I(this);
    }

    /* JADX INFO: renamed from: z */
    public void m1034z() {
        C0287a c0287a = this.f1090t;
        if (c0287a != null) {
            c0287a.m1212z();
        }
    }

    public ActionMenuView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f1095y = (int) (56.0f * f10);
        this.f1096z = (int) (f10 * 4.0f);
        this.f1087q = context;
        this.f1088r = 0;
    }
}
