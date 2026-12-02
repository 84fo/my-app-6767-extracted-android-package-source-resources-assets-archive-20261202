package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import p144g0.C5555r1;
import p144g0.C5572v2;
import p353p0.C9819a0;
import p353p0.C9821c;
import p549x2.C12778g;

/* JADX INFO: renamed from: androidx.camera.view.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0309b {

    /* JADX INFO: renamed from: i */
    public static final PreviewView.EnumC0306d f1575i = PreviewView.EnumC0306d.FILL_CENTER;

    /* JADX INFO: renamed from: a */
    public Size f1576a;

    /* JADX INFO: renamed from: b */
    public Rect f1577b;

    /* JADX INFO: renamed from: c */
    public int f1578c;

    /* JADX INFO: renamed from: d */
    public Matrix f1579d;

    /* JADX INFO: renamed from: e */
    public int f1580e;

    /* JADX INFO: renamed from: f */
    public boolean f1581f;

    /* JADX INFO: renamed from: g */
    public boolean f1582g;

    /* JADX INFO: renamed from: h */
    public PreviewView.EnumC0306d f1583h = f1575i;

    /* JADX INFO: renamed from: androidx.camera.view.b$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1584a;

        static {
            int[] iArr = new int[PreviewView.EnumC0306d.values().length];
            f1584a = iArr;
            try {
                iArr[PreviewView.EnumC0306d.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1584a[PreviewView.EnumC0306d.FILL_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1584a[PreviewView.EnumC0306d.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1584a[PreviewView.EnumC0306d.FILL_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1584a[PreviewView.EnumC0306d.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1584a[PreviewView.EnumC0306d.FILL_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static RectF m1621b(RectF rectF, float f10) {
        float f11 = f10 + f10;
        return new RectF(f11 - rectF.right, rectF.top, f11 - rectF.left, rectF.bottom);
    }

    /* JADX INFO: renamed from: p */
    public static void m1622p(Matrix matrix, RectF rectF, RectF rectF2, PreviewView.EnumC0306d enumC0306d) {
        Matrix.ScaleToFit scaleToFit;
        switch (a.f1584a[enumC0306d.ordinal()]) {
            case 1:
            case 2:
                scaleToFit = Matrix.ScaleToFit.CENTER;
                break;
            case 3:
            case 4:
                scaleToFit = Matrix.ScaleToFit.END;
                break;
            case 5:
            case 6:
                scaleToFit = Matrix.ScaleToFit.START;
                break;
            default:
                C5555r1.m25291c("PreviewTransform", "Unexpected crop rect: " + enumC0306d);
                scaleToFit = Matrix.ScaleToFit.FILL;
                break;
        }
        if (enumC0306d == PreviewView.EnumC0306d.FIT_CENTER || enumC0306d == PreviewView.EnumC0306d.FIT_START || enumC0306d == PreviewView.EnumC0306d.FIT_END) {
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
        } else {
            matrix.setRectToRect(rectF2, rectF, scaleToFit);
            matrix.invert(matrix);
        }
    }

    /* JADX INFO: renamed from: a */
    public Bitmap m1623a(Bitmap bitmap, Size size, int i10) {
        if (!m1634m()) {
            return bitmap;
        }
        Matrix matrixM1632k = m1632k();
        RectF rectFM1633l = m1633l(size, i10);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(matrixM1632k);
        matrix.postScale(rectFM1633l.width() / this.f1576a.getWidth(), rectFM1633l.height() / this.f1576a.getHeight());
        matrix.postTranslate(rectFM1633l.left, rectFM1633l.top);
        canvas.drawBitmap(bitmap, matrix, new Paint(7));
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: c */
    public Matrix m1624c(Size size, int i10, Rect rect) {
        if (!m1634m()) {
            return null;
        }
        Matrix matrix = new Matrix();
        m1629h(size, i10).invert(matrix);
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(new RectF(0.0f, 0.0f, rect.width(), rect.height()), new RectF(0.0f, 0.0f, 1.0f, 1.0f), Matrix.ScaleToFit.FILL);
        matrix.postConcat(matrix2);
        return matrix;
    }

    /* JADX INFO: renamed from: d */
    public RectF m1625d(Size size, int i10) {
        RectF rectF = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
        Size sizeM1627f = m1627f();
        RectF rectF2 = new RectF(0.0f, 0.0f, sizeM1627f.getWidth(), sizeM1627f.getHeight());
        Matrix matrix = new Matrix();
        m1622p(matrix, rectF2, rectF, this.f1583h);
        matrix.mapRect(rectF2);
        return i10 == 1 ? m1621b(rectF2, size.getWidth() / 2.0f) : rectF2;
    }

    /* JADX INFO: renamed from: e */
    public final int m1626e() {
        return !this.f1582g ? this.f1578c : -C9821c.m39268b(this.f1580e);
    }

    /* JADX INFO: renamed from: f */
    public final Size m1627f() {
        return C9819a0.m39246i(this.f1578c) ? new Size(this.f1577b.height(), this.f1577b.width()) : new Size(this.f1577b.width(), this.f1577b.height());
    }

    /* JADX INFO: renamed from: g */
    public PreviewView.EnumC0306d m1628g() {
        return this.f1583h;
    }

    /* JADX INFO: renamed from: h */
    public Matrix m1629h(Size size, int i10) {
        if (!m1634m()) {
            return null;
        }
        Matrix matrix = new Matrix(this.f1579d);
        matrix.postConcat(m1631j(size, i10));
        return matrix;
    }

    /* JADX INFO: renamed from: i */
    public Rect m1630i() {
        return this.f1577b;
    }

    /* JADX INFO: renamed from: j */
    public Matrix m1631j(Size size, int i10) {
        C12778g.m48589i(m1634m());
        Matrix matrixM39241d = C9819a0.m39241d(new RectF(this.f1577b), m1635n(size) ? new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()) : m1625d(size, i10), this.f1578c);
        if (this.f1581f && this.f1582g) {
            if (C9819a0.m39246i(this.f1578c)) {
                matrixM39241d.preScale(1.0f, -1.0f, this.f1577b.centerX(), this.f1577b.centerY());
                return matrixM39241d;
            }
            matrixM39241d.preScale(-1.0f, 1.0f, this.f1577b.centerX(), this.f1577b.centerY());
        }
        return matrixM39241d;
    }

    /* JADX INFO: renamed from: k */
    public Matrix m1632k() {
        C12778g.m48589i(m1634m());
        RectF rectF = new RectF(0.0f, 0.0f, this.f1576a.getWidth(), this.f1576a.getHeight());
        return C9819a0.m39241d(rectF, rectF, m1626e());
    }

    /* JADX INFO: renamed from: l */
    public final RectF m1633l(Size size, int i10) {
        C12778g.m48589i(m1634m());
        Matrix matrixM1631j = m1631j(size, i10);
        RectF rectF = new RectF(0.0f, 0.0f, this.f1576a.getWidth(), this.f1576a.getHeight());
        matrixM1631j.mapRect(rectF);
        return rectF;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m1634m() {
        return (this.f1577b == null || this.f1576a == null || !(!this.f1582g || this.f1580e != -1)) ? false : true;
    }

    /* JADX INFO: renamed from: n */
    public boolean m1635n(Size size) {
        return C9819a0.m39248k(size, true, m1627f(), false);
    }

    /* JADX INFO: renamed from: o */
    public void m1636o(int i10, int i11) {
        if (this.f1582g) {
            this.f1578c = i10;
            this.f1580e = i11;
        }
    }

    /* JADX INFO: renamed from: q */
    public void m1637q(PreviewView.EnumC0306d enumC0306d) {
        this.f1583h = enumC0306d;
    }

    /* JADX INFO: renamed from: r */
    public void m1638r(C5572v2.h hVar, Size size, boolean z10) {
        C5555r1.m25289a("PreviewTransform", "Transformation info set: " + hVar + " " + size + " " + z10);
        this.f1577b = hVar.mo25237a();
        this.f1578c = hVar.mo25238b();
        this.f1580e = hVar.mo25240d();
        this.f1576a = size;
        this.f1581f = z10;
        this.f1582g = hVar.mo25241e();
        this.f1579d = hVar.mo25239c();
    }

    /* JADX INFO: renamed from: s */
    public void m1639s(Size size, int i10, View view) {
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            C5555r1.m25300l("PreviewTransform", "Transform not applied due to PreviewView size: " + size);
            return;
        }
        if (m1634m()) {
            if (view instanceof TextureView) {
                ((TextureView) view).setTransform(m1632k());
            } else {
                Display display = view.getDisplay();
                boolean z10 = false;
                boolean z11 = (!this.f1582g || display == null || display.getRotation() == this.f1580e) ? false : true;
                if (!this.f1582g && m1626e() != 0) {
                    z10 = true;
                }
                if (z11 || z10) {
                    C5555r1.m25291c("PreviewTransform", "Custom rotation not supported with SurfaceView/PERFORMANCE mode.");
                }
            }
            RectF rectFM1633l = m1633l(size, i10);
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
            view.setScaleX(rectFM1633l.width() / this.f1576a.getWidth());
            view.setScaleY(rectFM1633l.height() / this.f1576a.getHeight());
            view.setTranslationX(rectFM1633l.left - view.getLeft());
            view.setTranslationY(rectFM1633l.top - view.getTop());
        }
    }
}
