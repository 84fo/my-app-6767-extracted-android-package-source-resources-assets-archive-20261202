package p302n5;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.core.view.C0400o0;
import p287m5.C7888a;

/* JADX INFO: renamed from: n5.a */
/* JADX INFO: loaded from: classes.dex */
public class C8604a extends ImageView {

    /* JADX INFO: renamed from: a */
    public Animation.AnimationListener f32895a;

    /* JADX INFO: renamed from: b */
    public int f32896b;

    /* JADX INFO: renamed from: c */
    public int f32897c;

    /* JADX INFO: renamed from: n5.a$a */
    public static class a extends OvalShape {

        /* JADX INFO: renamed from: a */
        public Paint f32898a = new Paint();

        /* JADX INFO: renamed from: b */
        public int f32899b;

        /* JADX INFO: renamed from: c */
        public C8604a f32900c;

        public a(C8604a c8604a, int i10) {
            this.f32900c = c8604a;
            this.f32899b = i10;
            m35443a((int) rect().width());
        }

        /* JADX INFO: renamed from: a */
        public final void m35443a(int i10) {
            float f10 = i10 / 2;
            this.f32898a.setShader(new RadialGradient(f10, f10, this.f32899b, new int[]{1023410176, 0}, (float[]) null, Shader.TileMode.CLAMP));
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            int width = this.f32900c.getWidth() / 2;
            float f10 = width;
            float height = this.f32900c.getHeight() / 2;
            canvas.drawCircle(f10, height, f10, this.f32898a);
            canvas.drawCircle(f10, height, width - this.f32899b, paint);
        }

        @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void onResize(float f10, float f11) {
            super.onResize(f10, f11);
            m35443a((int) f10);
        }
    }

    public C8604a(Context context) {
        ShapeDrawable shapeDrawable;
        super(context);
        float f10 = getContext().getResources().getDisplayMetrics().density;
        int i10 = (int) (1.75f * f10);
        int i11 = (int) (0.0f * f10);
        this.f32896b = (int) (3.5f * f10);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(C7888a.f29840a);
        this.f32897c = typedArrayObtainStyledAttributes.getColor(C7888a.f29841b, -328966);
        typedArrayObtainStyledAttributes.recycle();
        if (m35441a()) {
            shapeDrawable = new ShapeDrawable(new OvalShape());
            C0400o0.m2299u0(this, f10 * 4.0f);
        } else {
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new a(this, this.f32896b));
            setLayerType(1, shapeDrawable2.getPaint());
            shapeDrawable2.getPaint().setShadowLayer(this.f32896b, i11, i10, 503316480);
            int i12 = this.f32896b;
            setPadding(i12, i12, i12, i12);
            shapeDrawable = shapeDrawable2;
        }
        shapeDrawable.getPaint().setColor(this.f32897c);
        setBackground(shapeDrawable);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m35441a() {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m35442b(Animation.AnimationListener animationListener) {
        this.f32895a = animationListener;
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.f32895a;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.f32895a;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (m35441a()) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth() + (this.f32896b * 2), getMeasuredHeight() + (this.f32896b * 2));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i10);
            this.f32897c = i10;
        }
    }
}
