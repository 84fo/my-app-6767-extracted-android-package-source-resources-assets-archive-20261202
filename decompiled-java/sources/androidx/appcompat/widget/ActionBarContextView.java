package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.C0227e;
import androidx.core.view.C0400o0;
import androidx.core.view.C0420y0;
import p183i.C6366a;
import p183i.C6371f;
import p183i.C6372g;
import p183i.C6375j;
import p319o.AbstractC9063b;
import p371q.AbstractC10149a;
import p371q.C10154b1;
import p371q.C10172h1;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends AbstractC10149a {

    /* JADX INFO: renamed from: i */
    public CharSequence f1033i;

    /* JADX INFO: renamed from: j */
    public CharSequence f1034j;

    /* JADX INFO: renamed from: k */
    public View f1035k;

    /* JADX INFO: renamed from: l */
    public View f1036l;

    /* JADX INFO: renamed from: m */
    public View f1037m;

    /* JADX INFO: renamed from: n */
    public LinearLayout f1038n;

    /* JADX INFO: renamed from: o */
    public TextView f1039o;

    /* JADX INFO: renamed from: p */
    public TextView f1040p;

    /* JADX INFO: renamed from: q */
    public int f1041q;

    /* JADX INFO: renamed from: r */
    public int f1042r;

    /* JADX INFO: renamed from: s */
    public boolean f1043s;

    /* JADX INFO: renamed from: t */
    public int f1044t;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarContextView$a */
    public class ViewOnClickListenerC0236a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC9063b f1045a;

        public ViewOnClickListenerC0236a(AbstractC9063b abstractC9063b) {
            this.f1045a = abstractC9063b;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f1045a.mo28511c();
        }
    }

    public ActionBarContextView(@NonNull Context context) {
        this(context, null);
    }

    @Override // p371q.AbstractC10149a
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ C0420y0 mo976f(int i10, long j10) {
        return super.mo976f(i10, j10);
    }

    /* JADX INFO: renamed from: g */
    public void m977g() {
        if (this.f1035k == null) {
            m981k();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // p371q.AbstractC10149a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // p371q.AbstractC10149a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f1034j;
    }

    public CharSequence getTitle() {
        return this.f1033i;
    }

    /* JADX INFO: renamed from: h */
    public void m978h(AbstractC9063b abstractC9063b) {
        View view = this.f1035k;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f1044t, (ViewGroup) this, false);
            this.f1035k = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f1035k);
        }
        View viewFindViewById = this.f1035k.findViewById(C6371f.f24381i);
        this.f1036l = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC0236a(abstractC9063b));
        C0227e c0227e = (C0227e) abstractC9063b.mo28513e();
        C0287a c0287a = this.f38131d;
        if (c0287a != null) {
            c0287a.m1212z();
        }
        C0287a c0287a2 = new C0287a(getContext());
        this.f38131d = c0287a2;
        c0287a2.m1209K(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        c0227e.m897c(this.f38131d, this.f38129b);
        ActionMenuView actionMenuView = (ActionMenuView) this.f38131d.mo833p(this);
        this.f38130c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f38130c, layoutParams);
    }

    /* JADX INFO: renamed from: i */
    public final void m979i() {
        if (this.f1038n == null) {
            LayoutInflater.from(getContext()).inflate(C6372g.f24399a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f1038n = linearLayout;
            this.f1039o = (TextView) linearLayout.findViewById(C6371f.f24377e);
            this.f1040p = (TextView) this.f1038n.findViewById(C6371f.f24376d);
            if (this.f1041q != 0) {
                this.f1039o.setTextAppearance(getContext(), this.f1041q);
            }
            if (this.f1042r != 0) {
                this.f1040p.setTextAppearance(getContext(), this.f1042r);
            }
        }
        this.f1039o.setText(this.f1033i);
        this.f1040p.setText(this.f1034j);
        boolean zIsEmpty = TextUtils.isEmpty(this.f1033i);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f1034j);
        this.f1040p.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f1038n.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f1038n.getParent() == null) {
            addView(this.f1038n);
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m980j() {
        return this.f1043s;
    }

    /* JADX INFO: renamed from: k */
    public void m981k() {
        removeAllViews();
        this.f1037m = null;
        this.f38130c = null;
        this.f38131d = null;
        View view = this.f1036l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    /* JADX INFO: renamed from: l */
    public boolean m982l() {
        C0287a c0287a = this.f38131d;
        if (c0287a != null) {
            return c0287a.m1210L();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0287a c0287a = this.f38131d;
        if (c0287a != null) {
            c0287a.m1201C();
            this.f38131d.m1202D();
        }
    }

    @Override // p371q.AbstractC10149a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean zM40656b = C10172h1.m40656b(this);
        int paddingRight = zM40656b ? (i12 - i10) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
        View view = this.f1035k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1035k.getLayoutParams();
            int i14 = zM40656b ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i15 = zM40656b ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iM40499d = AbstractC10149a.m40499d(paddingRight, i14, zM40656b);
            paddingRight = AbstractC10149a.m40499d(iM40499d + m40501e(this.f1035k, iM40499d, paddingTop, paddingTop2, zM40656b), i15, zM40656b);
        }
        int iM40501e = paddingRight;
        LinearLayout linearLayout = this.f1038n;
        if (linearLayout != null && this.f1037m == null && linearLayout.getVisibility() != 8) {
            iM40501e += m40501e(this.f1038n, iM40501e, paddingTop, paddingTop2, zM40656b);
        }
        View view2 = this.f1037m;
        if (view2 != null) {
            m40501e(view2, iM40501e, paddingTop, paddingTop2, zM40656b);
        }
        int paddingLeft = zM40656b ? getPaddingLeft() : (i12 - i10) - getPaddingRight();
        ActionMenuView actionMenuView = this.f38130c;
        if (actionMenuView != null) {
            m40501e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zM40656b);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i11) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = this.f38132e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i11);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f1035k;
        if (view != null) {
            int iM40500c = m40500c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1035k.getLayoutParams();
            paddingLeft = iM40500c - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f38130c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = m40500c(this.f38130c, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f1038n;
        if (linearLayout != null && this.f1037m == null) {
            if (this.f1043s) {
                this.f1038n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f1038n.getMeasuredWidth();
                boolean z10 = measuredWidth <= paddingLeft;
                if (z10) {
                    paddingLeft -= measuredWidth;
                }
                this.f1038n.setVisibility(z10 ? 0 : 8);
            } else {
                paddingLeft = m40500c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f1037m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i12 = layoutParams.width;
            int i13 = i12 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i12 >= 0) {
                paddingLeft = Math.min(i12, paddingLeft);
            }
            int i14 = layoutParams.height;
            int i15 = i14 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i14 >= 0) {
                iMin = Math.min(i14, iMin);
            }
            this.f1037m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i13), View.MeasureSpec.makeMeasureSpec(iMin, i15));
        }
        if (this.f38132e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            int measuredHeight = getChildAt(i17).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i16) {
                i16 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i16);
    }

    @Override // p371q.AbstractC10149a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // p371q.AbstractC10149a
    public void setContentHeight(int i10) {
        this.f38132e = i10;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f1037m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f1037m = view;
        if (view != null && (linearLayout = this.f1038n) != null) {
            removeView(linearLayout);
            this.f1038n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f1034j = charSequence;
        m979i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f1033i = charSequence;
        m979i();
        C0400o0.m2289p0(this, charSequence);
    }

    public void setTitleOptional(boolean z10) {
        if (z10 != this.f1043s) {
            requestLayout();
        }
        this.f1043s = z10;
    }

    @Override // p371q.AbstractC10149a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6366a.f24271k);
    }

    public ActionBarContextView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C10154b1 c10154b1M40545v = C10154b1.m40545v(context, attributeSet, C6375j.f24685y, i10, 0);
        setBackground(c10154b1M40545v.m40552g(C6375j.f24690z));
        this.f1041q = c10154b1M40545v.m40559n(C6375j.f24456D, 0);
        this.f1042r = c10154b1M40545v.m40559n(C6375j.f24451C, 0);
        this.f38132e = c10154b1M40545v.m40558m(C6375j.f24446B, 0);
        this.f1044t = c10154b1M40545v.m40559n(C6375j.f24441A, C6372g.f24402d);
        c10154b1M40545v.m40566x();
    }
}
