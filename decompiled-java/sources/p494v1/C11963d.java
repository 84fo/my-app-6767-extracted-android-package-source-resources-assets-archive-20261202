package p494v1;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: v1.d */
/* JADX INFO: loaded from: classes.dex */
public class C11963d extends Drawable {

    /* JADX INFO: renamed from: a */
    public float f43883a;

    /* JADX INFO: renamed from: c */
    public final RectF f43885c;

    /* JADX INFO: renamed from: d */
    public final Rect f43886d;

    /* JADX INFO: renamed from: e */
    public float f43887e;

    /* JADX INFO: renamed from: h */
    public ColorStateList f43890h;

    /* JADX INFO: renamed from: i */
    public PorterDuffColorFilter f43891i;

    /* JADX INFO: renamed from: j */
    public ColorStateList f43892j;

    /* JADX INFO: renamed from: f */
    public boolean f43888f = false;

    /* JADX INFO: renamed from: g */
    public boolean f43889g = true;

    /* JADX INFO: renamed from: k */
    public PorterDuff.Mode f43893k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b */
    public final Paint f43884b = new Paint(5);

    public C11963d(ColorStateList colorStateList, float f10) {
        this.f43883a = f10;
        m46385e(colorStateList);
        this.f43885c = new RectF();
        this.f43886d = new Rect();
    }

    /* JADX INFO: renamed from: a */
    public final PorterDuffColorFilter m46381a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* JADX INFO: renamed from: b */
    public ColorStateList m46382b() {
        return this.f43890h;
    }

    /* JADX INFO: renamed from: c */
    public float m46383c() {
        return this.f43887e;
    }

    /* JADX INFO: renamed from: d */
    public float m46384d() {
        return this.f43883a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.f43884b;
        if (this.f43891i == null || paint.getColorFilter() != null) {
            z10 = false;
        } else {
            paint.setColorFilter(this.f43891i);
            z10 = true;
        }
        RectF rectF = this.f43885c;
        float f10 = this.f43883a;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        if (z10) {
            paint.setColorFilter(null);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m46385e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f43890h = colorStateList;
        this.f43884b.setColor(colorStateList.getColorForState(getState(), this.f43890h.getDefaultColor()));
    }

    /* JADX INFO: renamed from: f */
    public void m46386f(ColorStateList colorStateList) {
        m46385e(colorStateList);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: g */
    public void m46387g(float f10, boolean z10, boolean z11) {
        if (f10 == this.f43887e && this.f43888f == z10 && this.f43889g == z11) {
            return;
        }
        this.f43887e = f10;
        this.f43888f = z10;
        this.f43889g = z11;
        m46389i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f43886d, this.f43883a);
    }

    /* JADX INFO: renamed from: h */
    public void m46388h(float f10) {
        if (f10 == this.f43883a) {
            return;
        }
        this.f43883a = f10;
        m46389i(null);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: i */
    public final void m46389i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f43885c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f43886d.set(rect);
        if (this.f43888f) {
            this.f43886d.inset((int) Math.ceil(C11964e.m46390a(this.f43887e, this.f43883a, this.f43889g)), (int) Math.ceil(C11964e.m46391b(this.f43887e, this.f43883a, this.f43889g)));
            this.f43885c.set(this.f43886d);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f43892j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f43890h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m46389i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f43890h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z10 = colorForState != this.f43884b.getColor();
        if (z10) {
            this.f43884b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f43892j;
        if (colorStateList2 == null || (mode = this.f43893k) == null) {
            return z10;
        }
        this.f43891i = m46381a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f43884b.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f43884b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f43892j = colorStateList;
        this.f43891i = m46381a(colorStateList, this.f43893k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f43893k = mode;
        this.f43891i = m46381a(this.f43892j, mode);
        invalidateSelf();
    }
}
