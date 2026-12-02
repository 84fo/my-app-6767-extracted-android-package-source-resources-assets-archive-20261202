package p454t7;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import androidx.core.graphics.C0340d;
import androidx.core.graphics.EnumC0337a;
import p166h7.C6138a;

/* JADX INFO: renamed from: t7.l */
/* JADX INFO: loaded from: classes3.dex */
public class C11203l {

    /* JADX INFO: renamed from: B */
    public static final Matrix f41504B = new Matrix();

    /* JADX INFO: renamed from: A */
    public C11193b f41505A;

    /* JADX INFO: renamed from: a */
    public Canvas f41506a;

    /* JADX INFO: renamed from: b */
    public a f41507b;

    /* JADX INFO: renamed from: c */
    public b f41508c;

    /* JADX INFO: renamed from: d */
    public RectF f41509d;

    /* JADX INFO: renamed from: e */
    public RectF f41510e;

    /* JADX INFO: renamed from: f */
    public Rect f41511f;

    /* JADX INFO: renamed from: g */
    public RectF f41512g;

    /* JADX INFO: renamed from: h */
    public RectF f41513h;

    /* JADX INFO: renamed from: i */
    public Rect f41514i;

    /* JADX INFO: renamed from: j */
    public RectF f41515j;

    /* JADX INFO: renamed from: k */
    public Paint f41516k;

    /* JADX INFO: renamed from: l */
    public Bitmap f41517l;

    /* JADX INFO: renamed from: m */
    public Canvas f41518m;

    /* JADX INFO: renamed from: n */
    public Rect f41519n;

    /* JADX INFO: renamed from: o */
    public C6138a f41520o;

    /* JADX INFO: renamed from: p */
    public Matrix f41521p;

    /* JADX INFO: renamed from: q */
    public float[] f41522q;

    /* JADX INFO: renamed from: r */
    public Bitmap f41523r;

    /* JADX INFO: renamed from: s */
    public Bitmap f41524s;

    /* JADX INFO: renamed from: t */
    public Canvas f41525t;

    /* JADX INFO: renamed from: u */
    public Canvas f41526u;

    /* JADX INFO: renamed from: v */
    public C6138a f41527v;

    /* JADX INFO: renamed from: w */
    public BlurMaskFilter f41528w;

    /* JADX INFO: renamed from: x */
    public float f41529x = 0.0f;

    /* JADX INFO: renamed from: y */
    public RenderNode f41530y;

    /* JADX INFO: renamed from: z */
    public RenderNode f41531z;

    /* JADX INFO: renamed from: t7.l$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f41532a;

        /* JADX INFO: renamed from: b */
        public EnumC0337a f41533b;

        /* JADX INFO: renamed from: c */
        public ColorFilter f41534c;

        /* JADX INFO: renamed from: d */
        public C11193b f41535d;

        public a() {
            m44113f();
        }

        /* JADX INFO: renamed from: a */
        public boolean m44108a() {
            EnumC0337a enumC0337a = this.f41533b;
            return (enumC0337a == null || enumC0337a == EnumC0337a.SRC_OVER) ? false : true;
        }

        /* JADX INFO: renamed from: b */
        public boolean m44109b() {
            return this.f41534c != null;
        }

        /* JADX INFO: renamed from: c */
        public boolean m44110c() {
            return this.f41535d != null;
        }

        /* JADX INFO: renamed from: d */
        public boolean m44111d() {
            return (m44112e() || m44108a() || m44110c() || m44109b()) ? false : true;
        }

        /* JADX INFO: renamed from: e */
        public boolean m44112e() {
            return this.f41532a < 255;
        }

        /* JADX INFO: renamed from: f */
        public void m44113f() {
            this.f41532a = 255;
            this.f41533b = null;
            this.f41534c = null;
            this.f41535d = null;
        }
    }

    /* JADX INFO: renamed from: t7.l$b */
    public enum b {
        DIRECT,
        SAVE_LAYER,
        BITMAP,
        RENDER_NODE
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m44098a(RectF rectF, Bitmap.Config config) {
        return Bitmap.createBitmap(Math.max((int) Math.ceil(((double) rectF.width()) * 1.05d), 1), Math.max((int) Math.ceil(((double) rectF.height()) * 1.05d), 1), config);
    }

    /* JADX INFO: renamed from: b */
    public final RectF m44099b(RectF rectF, C11193b c11193b) {
        if (this.f41510e == null) {
            this.f41510e = new RectF();
        }
        if (this.f41512g == null) {
            this.f41512g = new RectF();
        }
        this.f41510e.set(rectF);
        this.f41510e.offsetTo(rectF.left + c11193b.m44044f(), rectF.top + c11193b.m44045g());
        this.f41510e.inset(-c11193b.m44046h(), -c11193b.m44046h());
        this.f41512g.set(rectF);
        this.f41510e.union(this.f41512g);
        return this.f41510e;
    }

    /* JADX INFO: renamed from: c */
    public final b m44100c(Canvas canvas, a aVar) {
        if (aVar.m44111d()) {
            return b.DIRECT;
        }
        if (!aVar.m44110c()) {
            return b.SAVE_LAYER;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29 || !canvas.isHardwareAccelerated()) {
            return b.BITMAP;
        }
        return i10 <= 31 ? b.BITMAP : b.RENDER_NODE;
    }

    /* JADX INFO: renamed from: d */
    public final void m44101d(Bitmap bitmap) {
        bitmap.recycle();
    }

    /* JADX INFO: renamed from: e */
    public void m44102e() {
        if (this.f41506a == null || this.f41507b == null || this.f41522q == null || this.f41509d == null) {
            throw new IllegalStateException("OffscreenBitmap: finish() call without matching start()");
        }
        int iOrdinal = this.f41508c.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            this.f41506a.restore();
        } else if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                if (this.f41530y == null) {
                    throw new IllegalStateException("RenderNode is not ready; should've been initialized at start() time");
                }
                if (Build.VERSION.SDK_INT < 29) {
                    throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
                }
                this.f41506a.save();
                Canvas canvas = this.f41506a;
                float[] fArr = this.f41522q;
                canvas.scale(1.0f / fArr[0], 1.0f / fArr[4]);
                this.f41530y.endRecording();
                if (this.f41507b.m44110c()) {
                    m44106i(this.f41506a, this.f41507b.f41535d);
                }
                this.f41506a.drawRenderNode(this.f41530y);
                this.f41506a.restore();
            }
        } else {
            if (this.f41517l == null) {
                throw new IllegalStateException("Bitmap is not ready; should've been initialized at start() time");
            }
            if (this.f41507b.m44110c()) {
                m44105h(this.f41506a, this.f41507b.f41535d);
            }
            if (this.f41519n == null) {
                this.f41519n = new Rect();
            }
            this.f41519n.set(0, 0, (int) (this.f41509d.width() * this.f41522q[0]), (int) (this.f41509d.height() * this.f41522q[4]));
            this.f41506a.drawBitmap(this.f41517l, this.f41519n, this.f41509d, this.f41516k);
        }
        this.f41506a = null;
    }

    /* JADX INFO: renamed from: f */
    public boolean m44103f() {
        return this.f41508c == b.RENDER_NODE;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m44104g(Bitmap bitmap, RectF rectF) {
        return bitmap == null || rectF.width() >= ((float) bitmap.getWidth()) || rectF.height() >= ((float) bitmap.getHeight()) || rectF.width() < ((float) bitmap.getWidth()) * 0.75f || rectF.height() < ((float) bitmap.getHeight()) * 0.75f;
    }

    /* JADX INFO: renamed from: h */
    public final void m44105h(Canvas canvas, C11193b c11193b) {
        C6138a c6138a;
        RectF rectF = this.f41509d;
        if (rectF == null || this.f41517l == null) {
            throw new IllegalStateException("Cannot render to bitmap outside a start()/finish() block");
        }
        RectF rectFM44099b = m44099b(rectF, c11193b);
        if (this.f41511f == null) {
            this.f41511f = new Rect();
        }
        this.f41511f.set((int) Math.floor(rectFM44099b.left), (int) Math.floor(rectFM44099b.top), (int) Math.ceil(rectFM44099b.right), (int) Math.ceil(rectFM44099b.bottom));
        float[] fArr = this.f41522q;
        float f10 = fArr != null ? fArr[0] : 1.0f;
        float f11 = fArr != null ? fArr[4] : 1.0f;
        if (this.f41513h == null) {
            this.f41513h = new RectF();
        }
        this.f41513h.set(rectFM44099b.left * f10, rectFM44099b.top * f11, rectFM44099b.right * f10, rectFM44099b.bottom * f11);
        if (this.f41514i == null) {
            this.f41514i = new Rect();
        }
        this.f41514i.set(0, 0, Math.round(this.f41513h.width()), Math.round(this.f41513h.height()));
        if (m44104g(this.f41523r, this.f41513h)) {
            Bitmap bitmap = this.f41523r;
            if (bitmap != null) {
                m44101d(bitmap);
            }
            Bitmap bitmap2 = this.f41524s;
            if (bitmap2 != null) {
                m44101d(bitmap2);
            }
            this.f41523r = m44098a(this.f41513h, Bitmap.Config.ARGB_8888);
            this.f41524s = m44098a(this.f41513h, Bitmap.Config.ALPHA_8);
            this.f41525t = new Canvas(this.f41523r);
            this.f41526u = new Canvas(this.f41524s);
        } else {
            Canvas canvas2 = this.f41525t;
            if (canvas2 == null || this.f41526u == null || (c6138a = this.f41520o) == null) {
                throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas and bitmap ready");
            }
            canvas2.drawRect(this.f41514i, c6138a);
            this.f41526u.drawRect(this.f41514i, this.f41520o);
        }
        if (this.f41524s == null) {
            throw new IllegalStateException("Expected to have allocated a shadow mask bitmap");
        }
        if (this.f41527v == null) {
            this.f41527v = new C6138a(1);
        }
        RectF rectF2 = this.f41509d;
        this.f41526u.drawBitmap(this.f41517l, Math.round((rectF2.left - rectFM44099b.left) * f10), Math.round((rectF2.top - rectFM44099b.top) * f11), (Paint) null);
        if (this.f41528w == null || this.f41529x != c11193b.m44046h()) {
            float fM44046h = (c11193b.m44046h() * (f10 + f11)) / 2.0f;
            if (fM44046h > 0.0f) {
                this.f41528w = new BlurMaskFilter(fM44046h, BlurMaskFilter.Blur.NORMAL);
            } else {
                this.f41528w = null;
            }
            this.f41529x = c11193b.m44046h();
        }
        this.f41527v.setColor(c11193b.m44043e());
        if (c11193b.m44046h() > 0.0f) {
            this.f41527v.setMaskFilter(this.f41528w);
        } else {
            this.f41527v.setMaskFilter(null);
        }
        this.f41527v.setFilterBitmap(true);
        this.f41525t.drawBitmap(this.f41524s, Math.round(c11193b.m44044f() * f10), Math.round(c11193b.m44045g() * f11), this.f41527v);
        canvas.drawBitmap(this.f41523r, this.f41514i, this.f41511f, this.f41516k);
    }

    /* JADX INFO: renamed from: i */
    public final void m44106i(Canvas canvas, C11193b c11193b) {
        if (this.f41530y == null || this.f41531z == null) {
            throw new IllegalStateException("Cannot render to render node outside a start()/finish() block");
        }
        if (Build.VERSION.SDK_INT < 31) {
            throw new RuntimeException("RenderEffect is not supported on API level <31");
        }
        float[] fArr = this.f41522q;
        float f10 = fArr != null ? fArr[0] : 1.0f;
        float f11 = fArr != null ? fArr[4] : 1.0f;
        C11193b c11193b2 = this.f41505A;
        if (c11193b2 == null || !c11193b.m44048j(c11193b2)) {
            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new PorterDuffColorFilter(c11193b.m44043e(), PorterDuff.Mode.SRC_IN));
            if (c11193b.m44046h() > 0.0f) {
                float fM44046h = (c11193b.m44046h() * (f10 + f11)) / 2.0f;
                renderEffectCreateColorFilterEffect = RenderEffect.createBlurEffect(fM44046h, fM44046h, renderEffectCreateColorFilterEffect, Shader.TileMode.CLAMP);
            }
            this.f41531z.setRenderEffect(renderEffectCreateColorFilterEffect);
            this.f41505A = c11193b;
        }
        RectF rectFM44099b = m44099b(this.f41509d, c11193b);
        RectF rectF = new RectF(rectFM44099b.left * f10, rectFM44099b.top * f11, rectFM44099b.right * f10, rectFM44099b.bottom * f11);
        this.f41531z.setPosition(0, 0, (int) rectF.width(), (int) rectF.height());
        RecordingCanvas recordingCanvasBeginRecording = this.f41531z.beginRecording((int) rectF.width(), (int) rectF.height());
        recordingCanvasBeginRecording.translate((-rectF.left) + (c11193b.m44044f() * f10), (-rectF.top) + (c11193b.m44045g() * f11));
        recordingCanvasBeginRecording.drawRenderNode(this.f41530y);
        this.f41531z.endRecording();
        canvas.save();
        canvas.translate(rectF.left, rectF.top);
        canvas.drawRenderNode(this.f41531z);
        canvas.restore();
    }

    /* JADX INFO: renamed from: j */
    public Canvas m44107j(Canvas canvas, RectF rectF, a aVar) {
        if (this.f41506a != null) {
            throw new IllegalStateException("Cannot nest start() calls on a single OffscreenBitmap - call finish() first");
        }
        if (this.f41522q == null) {
            this.f41522q = new float[9];
        }
        if (this.f41521p == null) {
            this.f41521p = new Matrix();
        }
        canvas.getMatrix(this.f41521p);
        this.f41521p.getValues(this.f41522q);
        float[] fArr = this.f41522q;
        float f10 = fArr[0];
        float f11 = fArr[4];
        if (this.f41515j == null) {
            this.f41515j = new RectF();
        }
        this.f41515j.set(rectF.left * f10, rectF.top * f11, rectF.right * f10, rectF.bottom * f11);
        this.f41506a = canvas;
        this.f41507b = aVar;
        this.f41508c = m44100c(canvas, aVar);
        if (this.f41509d == null) {
            this.f41509d = new RectF();
        }
        this.f41509d.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        if (this.f41516k == null) {
            this.f41516k = new C6138a();
        }
        this.f41516k.reset();
        int iOrdinal = this.f41508c.ordinal();
        if (iOrdinal == 0) {
            canvas.save();
            return canvas;
        }
        if (iOrdinal == 1) {
            this.f41516k.setAlpha(aVar.f41532a);
            this.f41516k.setColorFilter(aVar.f41534c);
            if (aVar.m44108a()) {
                C0340d.m1926b(this.f41516k, aVar.f41533b);
            }
            C11204m.m44128n(canvas, rectF, this.f41516k);
            return canvas;
        }
        if (iOrdinal == 2) {
            if (this.f41520o == null) {
                C6138a c6138a = new C6138a();
                this.f41520o = c6138a;
                c6138a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            if (m44104g(this.f41517l, this.f41515j)) {
                Bitmap bitmap = this.f41517l;
                if (bitmap != null) {
                    m44101d(bitmap);
                }
                this.f41517l = m44098a(this.f41515j, Bitmap.Config.ARGB_8888);
                this.f41518m = new Canvas(this.f41517l);
            } else {
                Canvas canvas2 = this.f41518m;
                if (canvas2 == null) {
                    throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas ready");
                }
                canvas2.setMatrix(f41504B);
                this.f41518m.drawRect(-1.0f, -1.0f, this.f41515j.width() + 1.0f, this.f41515j.height() + 1.0f, this.f41520o);
            }
            C0340d.m1926b(this.f41516k, aVar.f41533b);
            this.f41516k.setColorFilter(aVar.f41534c);
            this.f41516k.setAlpha(aVar.f41532a);
            Canvas canvas3 = this.f41518m;
            canvas3.scale(f10, f11);
            canvas3.translate(-rectF.left, -rectF.top);
            return canvas3;
        }
        if (iOrdinal != 3) {
            throw new RuntimeException("Invalid render strategy for OffscreenLayer");
        }
        if (Build.VERSION.SDK_INT < 29) {
            throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
        }
        if (this.f41530y == null) {
            this.f41530y = C11202k.m44097a("OffscreenLayer.main");
        }
        if (aVar.m44110c() && this.f41531z == null) {
            this.f41531z = C11202k.m44097a("OffscreenLayer.shadow");
            this.f41505A = null;
        }
        if (aVar.m44108a() || aVar.m44109b()) {
            if (this.f41516k == null) {
                this.f41516k = new C6138a();
            }
            this.f41516k.reset();
            C0340d.m1926b(this.f41516k, aVar.f41533b);
            this.f41516k.setColorFilter(aVar.f41534c);
            this.f41530y.setUseCompositingLayer(true, this.f41516k);
            if (aVar.m44110c()) {
                RenderNode renderNode = this.f41531z;
                if (renderNode == null) {
                    throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
                }
                renderNode.setUseCompositingLayer(true, this.f41516k);
            }
        }
        this.f41530y.setAlpha(aVar.f41532a / 255.0f);
        if (aVar.m44110c()) {
            RenderNode renderNode2 = this.f41531z;
            if (renderNode2 == null) {
                throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
            }
            renderNode2.setAlpha(aVar.f41532a / 255.0f);
        }
        this.f41530y.setHasOverlappingRendering(true);
        RenderNode renderNode3 = this.f41530y;
        RectF rectF2 = this.f41515j;
        renderNode3.setPosition((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
        RecordingCanvas recordingCanvasBeginRecording = this.f41530y.beginRecording((int) this.f41515j.width(), (int) this.f41515j.height());
        recordingCanvasBeginRecording.setMatrix(f41504B);
        recordingCanvasBeginRecording.scale(f10, f11);
        recordingCanvasBeginRecording.translate(-rectF.left, -rectF.top);
        return recordingCanvasBeginRecording;
    }
}
