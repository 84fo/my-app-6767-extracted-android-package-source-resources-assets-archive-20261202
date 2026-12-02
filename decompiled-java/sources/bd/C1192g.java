package bd;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.C0288b;
import p217jc.C6842k;

/* JADX INFO: renamed from: bd.g */
/* JADX INFO: loaded from: classes2.dex */
public class C1192g extends C0288b {

    /* JADX INFO: renamed from: p */
    public Drawable f4980p;

    /* JADX INFO: renamed from: q */
    public final Rect f4981q;

    /* JADX INFO: renamed from: r */
    public final Rect f4982r;

    /* JADX INFO: renamed from: s */
    public int f4983s;

    /* JADX INFO: renamed from: t */
    public boolean f4984t;

    /* JADX INFO: renamed from: u */
    public boolean f4985u;

    public C1192g(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f4980p;
        if (drawable != null) {
            if (this.f4985u) {
                this.f4985u = false;
                Rect rect = this.f4981q;
                Rect rect2 = this.f4982r;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f4984t) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f4983s, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    @TargetApi(21)
    public void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        Drawable drawable = this.f4980p;
        if (drawable != null) {
            drawable.setHotspot(f10, f11);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f4980p;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f4980p.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f4980p;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f4983s;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f4980p;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.C0288b, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f4985u = z10 | this.f4985u;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f4985u = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f4980p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f4980p);
            }
            this.f4980p = drawable;
            this.f4985u = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f4983s == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i10) {
        if (this.f4983s != i10) {
            if ((8388615 & i10) == 0) {
                i10 |= 8388611;
            }
            if ((i10 & 112) == 0) {
                i10 |= 48;
            }
            this.f4983s = i10;
            if (i10 == 119 && this.f4980p != null) {
                this.f4980p.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f4980p;
    }

    public C1192g(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f4981q = new Rect();
        this.f4982r = new Rect();
        this.f4983s = 119;
        this.f4984t = true;
        this.f4985u = false;
        TypedArray typedArrayM6584i = C1200o.m6584i(context, attributeSet, C6842k.f26798b2, i10, 0, new int[0]);
        this.f4983s = typedArrayM6584i.getInt(C6842k.f26818d2, this.f4983s);
        Drawable drawable = typedArrayM6584i.getDrawable(C6842k.f26808c2);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f4984t = typedArrayM6584i.getBoolean(C6842k.f26827e2, true);
        typedArrayM6584i.recycle();
    }
}
