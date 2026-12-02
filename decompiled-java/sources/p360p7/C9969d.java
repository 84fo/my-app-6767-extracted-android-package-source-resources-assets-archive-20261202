package p360p7;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import p151g7.C5731h0;
import p151g7.C5737k0;
import p151g7.InterfaceC5745o0;
import p166h7.C6138a;
import p212j7.AbstractC6735a;
import p212j7.C6737c;
import p212j7.C6751q;
import p454t7.C11193b;
import p454t7.C11203l;
import p454t7.C11204m;
import p472u7.C11672c;

/* JADX INFO: renamed from: p7.d */
/* JADX INFO: loaded from: classes3.dex */
public class C9969d extends AbstractC9967b {

    /* JADX INFO: renamed from: E */
    public final Paint f37533E;

    /* JADX INFO: renamed from: F */
    public final Rect f37534F;

    /* JADX INFO: renamed from: G */
    public final Rect f37535G;

    /* JADX INFO: renamed from: H */
    public final RectF f37536H;

    /* JADX INFO: renamed from: I */
    public final C5737k0 f37537I;

    /* JADX INFO: renamed from: J */
    public AbstractC6735a<ColorFilter, ColorFilter> f37538J;

    /* JADX INFO: renamed from: K */
    public AbstractC6735a<Bitmap, Bitmap> f37539K;

    /* JADX INFO: renamed from: L */
    public C6737c f37540L;

    /* JADX INFO: renamed from: M */
    public C11203l f37541M;

    /* JADX INFO: renamed from: N */
    public C11203l.a f37542N;

    public C9969d(C5731h0 c5731h0, C9970e c9970e) {
        super(c5731h0, c9970e);
        this.f37533E = new C6138a(3);
        this.f37534F = new Rect();
        this.f37535G = new Rect();
        this.f37536H = new RectF();
        this.f37537I = c5731h0.m25798P(c9970e.m39840n());
        if (m39793A() != null) {
            this.f37540L = new C6737c(this, this, m39793A());
        }
    }

    /* JADX INFO: renamed from: Q */
    public final Bitmap m39826Q() {
        Bitmap bitmapMo28610h;
        AbstractC6735a<Bitmap, Bitmap> abstractC6735a = this.f37539K;
        if (abstractC6735a != null && (bitmapMo28610h = abstractC6735a.mo28610h()) != null) {
            return bitmapMo28610h;
        }
        Bitmap bitmapM25780G = this.f37509p.m25780G(this.f37510q.m39840n());
        if (bitmapM25780G != null) {
            return bitmapM25780G;
        }
        C5737k0 c5737k0 = this.f37537I;
        if (c5737k0 != null) {
            return c5737k0.m25881b();
        }
        return null;
    }

    @Override // p360p7.AbstractC9967b, p289m7.InterfaceC7895f
    /* JADX INFO: renamed from: e */
    public <T> void mo27550e(T t8, C11672c<T> c11672c) {
        C6737c c6737c;
        C6737c c6737c2;
        C6737c c6737c3;
        C6737c c6737c4;
        C6737c c6737c5;
        super.mo27550e(t8, c11672c);
        if (t8 == InterfaceC5745o0.f22711K) {
            if (c11672c == null) {
                this.f37538J = null;
                return;
            } else {
                this.f37538J = new C6751q(c11672c);
                return;
            }
        }
        if (t8 == InterfaceC5745o0.f22714N) {
            if (c11672c == null) {
                this.f37539K = null;
                return;
            } else {
                this.f37539K = new C6751q(c11672c);
                return;
            }
        }
        if (t8 == InterfaceC5745o0.f22721e && (c6737c5 = this.f37540L) != null) {
            c6737c5.m28629c(c11672c);
            return;
        }
        if (t8 == InterfaceC5745o0.f22707G && (c6737c4 = this.f37540L) != null) {
            c6737c4.m28632f(c11672c);
            return;
        }
        if (t8 == InterfaceC5745o0.f22708H && (c6737c3 = this.f37540L) != null) {
            c6737c3.m28630d(c11672c);
            return;
        }
        if (t8 == InterfaceC5745o0.f22709I && (c6737c2 = this.f37540L) != null) {
            c6737c2.m28631e(c11672c);
        } else {
            if (t8 != InterfaceC5745o0.f22710J || (c6737c = this.f37540L) == null) {
                return;
            }
            c6737c.m28633g(c11672c);
        }
    }

    @Override // p360p7.AbstractC9967b, p191i7.InterfaceC6432e
    /* JADX INFO: renamed from: g */
    public void mo27551g(RectF rectF, Matrix matrix, boolean z10) {
        Bitmap bitmapM39826Q;
        super.mo27551g(rectF, matrix, z10);
        if (this.f37537I != null) {
            float fM44119e = C11204m.m44119e();
            if (this.f37509p.m25800Q() || (bitmapM39826Q = m39826Q()) == null) {
                rectF.set(0.0f, 0.0f, this.f37537I.m25885f() * fM44119e, this.f37537I.m25883d() * fM44119e);
            } else {
                rectF.set(0.0f, 0.0f, bitmapM39826Q.getWidth() * fM44119e, bitmapM39826Q.getHeight() * fM44119e);
            }
            this.f37508o.mapRect(rectF);
        }
    }

    @Override // p360p7.AbstractC9967b
    /* JADX INFO: renamed from: u */
    public void mo39820u(@NonNull Canvas canvas, Matrix matrix, int i10, C11193b c11193b) {
        Bitmap bitmapM39826Q = m39826Q();
        if (bitmapM39826Q == null || bitmapM39826Q.isRecycled() || this.f37537I == null) {
            return;
        }
        float fM44119e = C11204m.m44119e();
        this.f37533E.setAlpha(i10);
        AbstractC6735a<ColorFilter, ColorFilter> abstractC6735a = this.f37538J;
        if (abstractC6735a != null) {
            this.f37533E.setColorFilter(abstractC6735a.mo28610h());
        }
        C6737c c6737c = this.f37540L;
        if (c6737c != null) {
            c11193b = c6737c.m28628b(matrix, i10);
        }
        this.f37534F.set(0, 0, bitmapM39826Q.getWidth(), bitmapM39826Q.getHeight());
        if (this.f37509p.m25800Q()) {
            this.f37535G.set(0, 0, (int) (this.f37537I.m25885f() * fM44119e), (int) (this.f37537I.m25883d() * fM44119e));
        } else {
            this.f37535G.set(0, 0, (int) (bitmapM39826Q.getWidth() * fM44119e), (int) (bitmapM39826Q.getHeight() * fM44119e));
        }
        boolean z10 = c11193b != null;
        if (z10) {
            if (this.f37541M == null) {
                this.f37541M = new C11203l();
            }
            if (this.f37542N == null) {
                this.f37542N = new C11203l.a();
            }
            this.f37542N.m44113f();
            c11193b.m44042d(i10, this.f37542N);
            RectF rectF = this.f37536H;
            Rect rect = this.f37535G;
            rectF.set(rect.left, rect.top, rect.right, rect.bottom);
            matrix.mapRect(this.f37536H);
            canvas = this.f37541M.m44107j(canvas, this.f37536H, this.f37542N);
        }
        canvas.save();
        canvas.concat(matrix);
        canvas.drawBitmap(bitmapM39826Q, this.f37534F, this.f37535G, this.f37533E);
        if (z10) {
            this.f37541M.m44102e();
            if (this.f37541M.m44103f()) {
                return;
            }
        }
        canvas.restore();
    }
}
