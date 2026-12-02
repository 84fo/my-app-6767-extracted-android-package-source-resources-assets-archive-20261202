package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import p183i.C6371f;
import p183i.C6375j;
import p371q.C10152b;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public boolean f1023a;

    /* JADX INFO: renamed from: b */
    public View f1024b;

    /* JADX INFO: renamed from: c */
    public View f1025c;

    /* JADX INFO: renamed from: d */
    public View f1026d;

    /* JADX INFO: renamed from: e */
    public Drawable f1027e;

    /* JADX INFO: renamed from: f */
    public Drawable f1028f;

    /* JADX INFO: renamed from: g */
    public Drawable f1029g;

    /* JADX INFO: renamed from: h */
    public boolean f1030h;

    /* JADX INFO: renamed from: i */
    public boolean f1031i;

    /* JADX INFO: renamed from: j */
    public int f1032j;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarContainer$a */
    public static class C0235a {
        /* JADX INFO: renamed from: a */
        public static void m975a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C10152b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6375j.f24565a);
        this.f1027e = typedArrayObtainStyledAttributes.getDrawable(C6375j.f24570b);
        this.f1028f = typedArrayObtainStyledAttributes.getDrawable(C6375j.f24580d);
        this.f1032j = typedArrayObtainStyledAttributes.getDimensionPixelSize(C6375j.f24610j, -1);
        boolean z10 = true;
        if (getId() == C6371f.f24364M) {
            this.f1030h = true;
            this.f1029g = typedArrayObtainStyledAttributes.getDrawable(C6375j.f24575c);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f1030h ? this.f1027e != null || this.f1028f != null : this.f1029g != null) {
            z10 = false;
        }
        setWillNotDraw(z10);
    }

    /* JADX INFO: renamed from: a */
    public final int m973a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m974b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f1027e;
        if (drawable != null && drawable.isStateful()) {
            this.f1027e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f1028f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f1028f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f1029g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f1029g.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f1024b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1027e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1028f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f1029g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f1025c = findViewById(C6371f.f24373a);
        this.f1026d = findViewById(C6371f.f24378f);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f1023a || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049 A[PHI: r1
      0x0049: PHI (r1v8 boolean) = (r1v1 boolean), (r1v1 boolean), (r1v0 boolean) binds: [B:31:0x00a6, B:33:0x00aa, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Drawable drawable;
        super.onLayout(z10, i10, i11, i12, i13);
        View view = this.f1024b;
        boolean z11 = true;
        boolean z12 = false;
        boolean z13 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i14 = layoutParams.bottomMargin;
            view.layout(i10, measuredHeight2 - i14, i12, measuredHeight - i14);
        }
        if (this.f1030h) {
            Drawable drawable2 = this.f1029g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z11 = z12;
            }
        } else {
            if (this.f1027e != null) {
                if (this.f1025c.getVisibility() == 0) {
                    this.f1027e.setBounds(this.f1025c.getLeft(), this.f1025c.getTop(), this.f1025c.getRight(), this.f1025c.getBottom());
                } else {
                    View view2 = this.f1026d;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f1027e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f1027e.setBounds(this.f1026d.getLeft(), this.f1026d.getTop(), this.f1026d.getRight(), this.f1026d.getBottom());
                    }
                }
                z12 = true;
            }
            this.f1031i = z13;
            if (!z13 || (drawable = this.f1028f) == null) {
                z11 = z12;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z11) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int iM973a;
        int i12;
        if (this.f1025c == null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && (i12 = this.f1032j) >= 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i12, View.MeasureSpec.getSize(i11)), Integer.MIN_VALUE);
        }
        super.onMeasure(i10, i11);
        if (this.f1025c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        View view = this.f1024b;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (m974b(this.f1025c)) {
            iM973a = !m974b(this.f1026d) ? m973a(this.f1026d) : 0;
        } else {
            iM973a = m973a(this.f1025c);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(iM973a + m973a(this.f1024b), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i11) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f1027e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f1027e);
        }
        this.f1027e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f1025c;
            if (view != null) {
                this.f1027e.setBounds(view.getLeft(), this.f1025c.getTop(), this.f1025c.getRight(), this.f1025c.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f1030h ? !(this.f1027e != null || this.f1028f != null) : this.f1029g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        C0235a.m975a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1029g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1029g);
        }
        this.f1029g = drawable;
        boolean z10 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1030h && (drawable2 = this.f1029g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f1030h ? !(this.f1027e != null || this.f1028f != null) : this.f1029g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        C0235a.m975a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1028f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1028f);
        }
        this.f1028f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1031i && (drawable2 = this.f1028f) != null) {
                drawable2.setBounds(this.f1024b.getLeft(), this.f1024b.getTop(), this.f1024b.getRight(), this.f1024b.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f1030h ? !(this.f1027e != null || this.f1028f != null) : this.f1029g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        C0235a.m975a(this);
    }

    public void setTabContainer(C0289c c0289c) {
        View view = this.f1024b;
        if (view != null) {
            removeView(view);
        }
        this.f1024b = c0289c;
        if (c0289c != null) {
            addView(c0289c);
            ViewGroup.LayoutParams layoutParams = c0289c.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            c0289c.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z10) {
        this.f1023a = z10;
        setDescendantFocusability(z10 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f1027e;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
        Drawable drawable2 = this.f1028f;
        if (drawable2 != null) {
            drawable2.setVisible(z10, false);
        }
        Drawable drawable3 = this.f1029g;
        if (drawable3 != null) {
            drawable3.setVisible(z10, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public boolean verifyDrawable(@NonNull Drawable drawable) {
        if (drawable == this.f1027e && !this.f1030h) {
            return true;
        }
        if (drawable == this.f1028f && this.f1031i) {
            return true;
        }
        return (drawable == this.f1029g && this.f1030h) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i10) {
        if (i10 != 0) {
            return super.startActionModeForChild(view, callback, i10);
        }
        return null;
    }
}
