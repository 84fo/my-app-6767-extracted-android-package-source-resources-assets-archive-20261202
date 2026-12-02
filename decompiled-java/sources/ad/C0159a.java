package ad;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.core.graphics.C0339c;
import id.C6506k;
import id.C6507l;
import p557xc.C12832c;

/* JADX INFO: renamed from: ad.a */
/* JADX INFO: loaded from: classes2.dex */
public class C0159a extends Drawable {

    /* JADX INFO: renamed from: b */
    @NonNull
    public final Paint f486b;

    /* JADX INFO: renamed from: h */
    public float f492h;

    /* JADX INFO: renamed from: i */
    public int f493i;

    /* JADX INFO: renamed from: j */
    public int f494j;

    /* JADX INFO: renamed from: k */
    public int f495k;

    /* JADX INFO: renamed from: l */
    public int f496l;

    /* JADX INFO: renamed from: m */
    public int f497m;

    /* JADX INFO: renamed from: o */
    public C6506k f499o;

    /* JADX INFO: renamed from: p */
    public ColorStateList f500p;

    /* JADX INFO: renamed from: a */
    public final C6507l f485a = C6507l.m27794k();

    /* JADX INFO: renamed from: c */
    public final Path f487c = new Path();

    /* JADX INFO: renamed from: d */
    public final Rect f488d = new Rect();

    /* JADX INFO: renamed from: e */
    public final RectF f489e = new RectF();

    /* JADX INFO: renamed from: f */
    public final RectF f490f = new RectF();

    /* JADX INFO: renamed from: g */
    public final b f491g = new b();

    /* JADX INFO: renamed from: n */
    public boolean f498n = true;

    /* JADX INFO: renamed from: ad.a$b */
    public class b extends Drawable.ConstantState {
        public b() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return C0159a.this;
        }
    }

    public C0159a(C6506k c6506k) {
        this.f499o = c6506k;
        Paint paint = new Paint(1);
        this.f486b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final Shader m450a() {
        Rect rect = this.f488d;
        copyBounds(rect);
        float fHeight = this.f492h / rect.height();
        return new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{C0339c.m1920h(this.f493i, this.f497m), C0339c.m1920h(this.f494j, this.f497m), C0339c.m1920h(C0339c.m1924l(this.f494j, 0), this.f497m), C0339c.m1920h(C0339c.m1924l(this.f496l, 0), this.f497m), C0339c.m1920h(this.f496l, this.f497m), C0339c.m1920h(this.f495k, this.f497m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public RectF m451b() {
        this.f490f.set(getBounds());
        return this.f490f;
    }

    /* JADX INFO: renamed from: c */
    public void m452c(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f497m = colorStateList.getColorForState(getState(), this.f497m);
        }
        this.f500p = colorStateList;
        this.f498n = true;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: d */
    public void m453d(float f10) {
        if (this.f492h != f10) {
            this.f492h = f10;
            this.f486b.setStrokeWidth(f10 * 1.3333f);
            this.f498n = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (this.f498n) {
            this.f486b.setShader(m450a());
            this.f498n = false;
        }
        float strokeWidth = this.f486b.getStrokeWidth() / 2.0f;
        copyBounds(this.f488d);
        this.f489e.set(this.f488d);
        float fMin = Math.min(this.f499o.m27754r().mo27658a(m451b()), this.f489e.width() / 2.0f);
        if (this.f499o.m27757u(m451b())) {
            this.f489e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f489e, fMin, fMin, this.f486b);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m454e(int i10, int i11, int i12, int i13) {
        this.f493i = i10;
        this.f494j = i11;
        this.f495k = i12;
        this.f496l = i13;
    }

    /* JADX INFO: renamed from: f */
    public void m455f(C6506k c6506k) {
        this.f499o = c6506k;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f491g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f492h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(@NonNull Outline outline) {
        if (this.f499o.m27757u(m451b())) {
            outline.setRoundRect(getBounds(), this.f499o.m27754r().mo27658a(m451b()));
        } else {
            copyBounds(this.f488d);
            this.f489e.set(this.f488d);
            this.f485a.m27798d(this.f499o, 1.0f, this.f489e, this.f487c);
            C12832c.m49122k(outline, this.f487c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        if (!this.f499o.m27757u(m451b())) {
            return true;
        }
        int iRound = Math.round(this.f492h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f500p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f498n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f500p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f497m)) != this.f497m) {
            this.f498n = true;
            this.f497m = colorForState;
        }
        if (this.f498n) {
            invalidateSelf();
        }
        return this.f498n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f486b.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f486b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
