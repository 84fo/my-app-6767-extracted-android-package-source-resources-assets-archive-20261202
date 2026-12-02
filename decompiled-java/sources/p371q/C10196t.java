package p371q;

import android.R;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import backtraceio.library.services.BacktraceMetrics;
import p374q2.InterfaceC10221b;

/* JADX INFO: renamed from: q.t */
/* JADX INFO: loaded from: classes.dex */
public class C10196t {

    /* JADX INFO: renamed from: c */
    public static final int[] f38387c = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* JADX INFO: renamed from: a */
    public final ProgressBar f38388a;

    /* JADX INFO: renamed from: b */
    public Bitmap f38389b;

    /* JADX INFO: renamed from: q.t$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m40846a(LayerDrawable layerDrawable, LayerDrawable layerDrawable2, int i10) {
            layerDrawable2.setLayerGravity(i10, layerDrawable.getLayerGravity(i10));
            layerDrawable2.setLayerWidth(i10, layerDrawable.getLayerWidth(i10));
            layerDrawable2.setLayerHeight(i10, layerDrawable.getLayerHeight(i10));
            layerDrawable2.setLayerInsetLeft(i10, layerDrawable.getLayerInsetLeft(i10));
            layerDrawable2.setLayerInsetRight(i10, layerDrawable.getLayerInsetRight(i10));
            layerDrawable2.setLayerInsetTop(i10, layerDrawable.getLayerInsetTop(i10));
            layerDrawable2.setLayerInsetBottom(i10, layerDrawable.getLayerInsetBottom(i10));
            layerDrawable2.setLayerInsetStart(i10, layerDrawable.getLayerInsetStart(i10));
            layerDrawable2.setLayerInsetEnd(i10, layerDrawable.getLayerInsetEnd(i10));
        }
    }

    public C10196t(ProgressBar progressBar) {
        this.f38388a = progressBar;
    }

    /* JADX INFO: renamed from: a */
    public final Shape m40841a() {
        return new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null);
    }

    /* JADX INFO: renamed from: b */
    public Bitmap m40842b() {
        return this.f38389b;
    }

    /* JADX INFO: renamed from: c */
    public void mo40843c(AttributeSet attributeSet, int i10) {
        C10154b1 c10154b1M40545v = C10154b1.m40545v(this.f38388a.getContext(), attributeSet, f38387c, i10, 0);
        Drawable drawableM40553h = c10154b1M40545v.m40553h(0);
        if (drawableM40553h != null) {
            this.f38388a.setIndeterminateDrawable(m40845e(drawableM40553h));
        }
        Drawable drawableM40553h2 = c10154b1M40545v.m40553h(1);
        if (drawableM40553h2 != null) {
            this.f38388a.setProgressDrawable(m40844d(drawableM40553h2, false));
        }
        c10154b1M40545v.m40566x();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public Drawable m40844d(Drawable drawable, boolean z10) {
        if (drawable instanceof InterfaceC10221b) {
            InterfaceC10221b interfaceC10221b = (InterfaceC10221b) drawable;
            Drawable drawableM40967a = interfaceC10221b.m40967a();
            if (drawableM40967a != null) {
                interfaceC10221b.m40968b(m40844d(drawableM40967a, z10));
                return drawable;
            }
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i10 = 0; i10 < numberOfLayers; i10++) {
                    int id2 = layerDrawable.getId(i10);
                    drawableArr[i10] = m40844d(layerDrawable.getDrawable(i10), id2 == 16908301 || id2 == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i11 = 0; i11 < numberOfLayers; i11++) {
                    layerDrawable2.setId(i11, layerDrawable.getId(i11));
                    a.m40846a(layerDrawable, layerDrawable2, i11);
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (this.f38389b == null) {
                    this.f38389b = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(m40841a());
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z10 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    /* JADX INFO: renamed from: e */
    public final Drawable m40845e(Drawable drawable) {
        if (!(drawable instanceof AnimationDrawable)) {
            return drawable;
        }
        AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        AnimationDrawable animationDrawable2 = new AnimationDrawable();
        animationDrawable2.setOneShot(animationDrawable.isOneShot());
        for (int i10 = 0; i10 < numberOfFrames; i10++) {
            Drawable drawableM40844d = m40844d(animationDrawable.getFrame(i10), true);
            drawableM40844d.setLevel(BacktraceMetrics.defaultTimeBetweenRetriesMs);
            animationDrawable2.addFrame(drawableM40844d, animationDrawable.getDuration(i10));
        }
        animationDrawable2.setLevel(BacktraceMetrics.defaultTimeBetweenRetriesMs);
        return animationDrawable2;
    }
}
