package com.google.android.material.imageview;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.NonNull;
import id.C6502g;
import id.C6506k;
import id.C6507l;
import id.InterfaceC6509n;
import p129fd.C5155c;
import p217jc.C6841j;
import p217jc.C6842k;
import p232k.C6936a;
import p333od.C9636a;
import p371q.C10190q;

/* JADX INFO: loaded from: classes2.dex */
public class ShapeableImageView extends C10190q implements InterfaceC6509n {

    /* JADX INFO: renamed from: v */
    public static final int f10361v = C6841j.f26522B;

    /* JADX INFO: renamed from: d */
    public final C6507l f10362d;

    /* JADX INFO: renamed from: e */
    public final RectF f10363e;

    /* JADX INFO: renamed from: f */
    public final RectF f10364f;

    /* JADX INFO: renamed from: g */
    public final Paint f10365g;

    /* JADX INFO: renamed from: h */
    public final Paint f10366h;

    /* JADX INFO: renamed from: i */
    public final Path f10367i;

    /* JADX INFO: renamed from: j */
    public ColorStateList f10368j;

    /* JADX INFO: renamed from: k */
    public C6502g f10369k;

    /* JADX INFO: renamed from: l */
    public C6506k f10370l;

    /* JADX INFO: renamed from: m */
    public float f10371m;

    /* JADX INFO: renamed from: n */
    public Path f10372n;

    /* JADX INFO: renamed from: o */
    public int f10373o;

    /* JADX INFO: renamed from: p */
    public int f10374p;

    /* JADX INFO: renamed from: q */
    public int f10375q;

    /* JADX INFO: renamed from: r */
    public int f10376r;

    /* JADX INFO: renamed from: s */
    public int f10377s;

    /* JADX INFO: renamed from: t */
    public int f10378t;

    /* JADX INFO: renamed from: u */
    public boolean f10379u;

    /* JADX INFO: renamed from: com.google.android.material.imageview.ShapeableImageView$a */
    @TargetApi(21)
    public class C2685a extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a */
        public final Rect f10380a = new Rect();

        public C2685a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (ShapeableImageView.this.f10370l == null) {
                return;
            }
            if (ShapeableImageView.this.f10369k == null) {
                ShapeableImageView.this.f10369k = new C6502g(ShapeableImageView.this.f10370l);
            }
            ShapeableImageView.this.f10363e.round(this.f10380a);
            ShapeableImageView.this.f10369k.setBounds(this.f10380a);
            ShapeableImageView.this.f10369k.getOutline(outline);
        }
    }

    public ShapeableImageView(Context context) {
        this(context, null, 0);
    }

    /* JADX INFO: renamed from: i */
    private boolean m13208i() {
        return getLayoutDirection() == 1;
    }

    /* JADX INFO: renamed from: g */
    public final void m13209g(Canvas canvas) {
        if (this.f10368j == null) {
            return;
        }
        this.f10365g.setStrokeWidth(this.f10371m);
        int colorForState = this.f10368j.getColorForState(getDrawableState(), this.f10368j.getDefaultColor());
        if (this.f10371m <= 0.0f || colorForState == 0) {
            return;
        }
        this.f10365g.setColor(colorForState);
        canvas.drawPath(this.f10367i, this.f10365g);
    }

    public int getContentPaddingBottom() {
        return this.f10376r;
    }

    public final int getContentPaddingEnd() {
        int i10 = this.f10378t;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        return m13208i() ? this.f10373o : this.f10375q;
    }

    public int getContentPaddingLeft() {
        int i10;
        int i11;
        if (m13210h()) {
            if (m13208i() && (i11 = this.f10378t) != Integer.MIN_VALUE) {
                return i11;
            }
            if (!m13208i() && (i10 = this.f10377s) != Integer.MIN_VALUE) {
                return i10;
            }
        }
        return this.f10373o;
    }

    public int getContentPaddingRight() {
        int i10;
        int i11;
        if (m13210h()) {
            if (m13208i() && (i11 = this.f10377s) != Integer.MIN_VALUE) {
                return i11;
            }
            if (!m13208i() && (i10 = this.f10378t) != Integer.MIN_VALUE) {
                return i10;
            }
        }
        return this.f10375q;
    }

    public final int getContentPaddingStart() {
        int i10 = this.f10377s;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        return m13208i() ? this.f10375q : this.f10373o;
    }

    public int getContentPaddingTop() {
        return this.f10374p;
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    @NonNull
    public C6506k getShapeAppearanceModel() {
        return this.f10370l;
    }

    public ColorStateList getStrokeColor() {
        return this.f10368j;
    }

    public float getStrokeWidth() {
        return this.f10371m;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m13210h() {
        return (this.f10377s == Integer.MIN_VALUE && this.f10378t == Integer.MIN_VALUE) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public final void m13211j(int i10, int i11) {
        this.f10363e.set(getPaddingLeft(), getPaddingTop(), i10 - getPaddingRight(), i11 - getPaddingBottom());
        this.f10362d.m27798d(this.f10370l, 1.0f, this.f10363e, this.f10367i);
        this.f10372n.rewind();
        this.f10372n.addPath(this.f10367i);
        this.f10364f.set(0.0f, 0.0f, i10, i11);
        this.f10372n.addRect(this.f10364f, Path.Direction.CCW);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f10372n, this.f10366h);
        m13209g(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (!this.f10379u && isLayoutDirectionResolved()) {
            this.f10379u = true;
            if (isPaddingRelative() || m13210h()) {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            } else {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        m13211j(i10, i11);
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(i10 + getContentPaddingLeft(), i11 + getContentPaddingTop(), i12 + getContentPaddingRight(), i13 + getContentPaddingBottom());
    }

    @Override // android.view.View
    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(i10 + getContentPaddingStart(), i11 + getContentPaddingTop(), i12 + getContentPaddingEnd(), i13 + getContentPaddingBottom());
    }

    @Override // id.InterfaceC6509n
    public void setShapeAppearanceModel(@NonNull C6506k c6506k) {
        this.f10370l = c6506k;
        C6502g c6502g = this.f10369k;
        if (c6502g != null) {
            c6502g.setShapeAppearanceModel(c6506k);
        }
        m13211j(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f10368j = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i10) {
        setStrokeColor(C6936a.m29094a(getContext(), i10));
    }

    public void setStrokeWidth(float f10) {
        if (this.f10371m != f10) {
            this.f10371m = f10;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i10) {
        setStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ShapeableImageView(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f10361v;
        super(C9636a.m38607c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f10362d = C6507l.m27794k();
        this.f10367i = new Path();
        this.f10379u = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f10366h = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f10363e = new RectF();
        this.f10364f = new RectF();
        this.f10372n = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C6842k.f26965t5, i10, i11);
        setLayerType(2, null);
        this.f10368j = C5155c.m24055a(context2, typedArrayObtainStyledAttributes, C6842k.f26566B5);
        this.f10371m = typedArrayObtainStyledAttributes.getDimensionPixelSize(C6842k.f26575C5, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C6842k.f26974u5, 0);
        this.f10373o = dimensionPixelSize;
        this.f10374p = dimensionPixelSize;
        this.f10375q = dimensionPixelSize;
        this.f10376r = dimensionPixelSize;
        this.f10373o = typedArrayObtainStyledAttributes.getDimensionPixelSize(C6842k.f27001x5, dimensionPixelSize);
        this.f10374p = typedArrayObtainStyledAttributes.getDimensionPixelSize(C6842k.f26557A5, dimensionPixelSize);
        this.f10375q = typedArrayObtainStyledAttributes.getDimensionPixelSize(C6842k.f27010y5, dimensionPixelSize);
        this.f10376r = typedArrayObtainStyledAttributes.getDimensionPixelSize(C6842k.f26983v5, dimensionPixelSize);
        this.f10377s = typedArrayObtainStyledAttributes.getDimensionPixelSize(C6842k.f27019z5, Integer.MIN_VALUE);
        this.f10378t = typedArrayObtainStyledAttributes.getDimensionPixelSize(C6842k.f26992w5, Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f10365g = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f10370l = C6506k.m27741e(context2, attributeSet, i10, i11).m27781m();
        setOutlineProvider(new C2685a());
    }
}
