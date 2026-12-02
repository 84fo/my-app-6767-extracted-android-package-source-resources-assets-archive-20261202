package id;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: id.l */
/* JADX INFO: loaded from: classes2.dex */
public class C6507l {

    /* JADX INFO: renamed from: a */
    public final C6508m[] f25221a = new C6508m[4];

    /* JADX INFO: renamed from: b */
    public final Matrix[] f25222b = new Matrix[4];

    /* JADX INFO: renamed from: c */
    public final Matrix[] f25223c = new Matrix[4];

    /* JADX INFO: renamed from: d */
    public final PointF f25224d = new PointF();

    /* JADX INFO: renamed from: e */
    public final Path f25225e = new Path();

    /* JADX INFO: renamed from: f */
    public final Path f25226f = new Path();

    /* JADX INFO: renamed from: g */
    public final C6508m f25227g = new C6508m();

    /* JADX INFO: renamed from: h */
    public final float[] f25228h = new float[2];

    /* JADX INFO: renamed from: i */
    public final float[] f25229i = new float[2];

    /* JADX INFO: renamed from: j */
    public final Path f25230j = new Path();

    /* JADX INFO: renamed from: k */
    public final Path f25231k = new Path();

    /* JADX INFO: renamed from: l */
    public boolean f25232l = true;

    /* JADX INFO: renamed from: id.l$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C6507l f25233a = new C6507l();
    }

    /* JADX INFO: renamed from: id.l$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo27727a(C6508m c6508m, Matrix matrix, int i10);

        /* JADX INFO: renamed from: b */
        void mo27728b(C6508m c6508m, Matrix matrix, int i10);
    }

    /* JADX INFO: renamed from: id.l$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        @NonNull
        public final C6506k f25234a;

        /* JADX INFO: renamed from: b */
        @NonNull
        public final Path f25235b;

        /* JADX INFO: renamed from: c */
        @NonNull
        public final RectF f25236c;

        /* JADX INFO: renamed from: d */
        public final b f25237d;

        /* JADX INFO: renamed from: e */
        public final float f25238e;

        public c(@NonNull C6506k c6506k, float f10, RectF rectF, b bVar, Path path) {
            this.f25237d = bVar;
            this.f25234a = c6506k;
            this.f25238e = f10;
            this.f25236c = rectF;
            this.f25235b = path;
        }
    }

    public C6507l() {
        for (int i10 = 0; i10 < 4; i10++) {
            this.f25221a[i10] = new C6508m();
            this.f25222b[i10] = new Matrix();
            this.f25223c[i10] = new Matrix();
        }
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public static C6507l m27794k() {
        return a.f25233a;
    }

    /* JADX INFO: renamed from: a */
    public final float m27795a(int i10) {
        return ((i10 + 1) % 4) * 90;
    }

    /* JADX INFO: renamed from: b */
    public final void m27796b(@NonNull c cVar, int i10) {
        this.f25228h[0] = this.f25221a[i10].m27818k();
        this.f25228h[1] = this.f25221a[i10].m27819l();
        this.f25222b[i10].mapPoints(this.f25228h);
        if (i10 == 0) {
            Path path = cVar.f25235b;
            float[] fArr = this.f25228h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = cVar.f25235b;
            float[] fArr2 = this.f25228h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f25221a[i10].m27811d(this.f25222b[i10], cVar.f25235b);
        b bVar = cVar.f25237d;
        if (bVar != null) {
            bVar.mo27728b(this.f25221a[i10], this.f25222b[i10], i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m27797c(@NonNull c cVar, int i10) {
        int i11 = (i10 + 1) % 4;
        this.f25228h[0] = this.f25221a[i10].m27816i();
        this.f25228h[1] = this.f25221a[i10].m27817j();
        this.f25222b[i10].mapPoints(this.f25228h);
        this.f25229i[0] = this.f25221a[i11].m27818k();
        this.f25229i[1] = this.f25221a[i11].m27819l();
        this.f25222b[i11].mapPoints(this.f25229i);
        float[] fArr = this.f25228h;
        float f10 = fArr[0];
        float[] fArr2 = this.f25229i;
        float fMax = Math.max(((float) Math.hypot(f10 - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float fM27803i = m27803i(cVar.f25236c, i10);
        this.f25227g.m27821n(0.0f, 0.0f);
        C6501f c6501fM27804j = m27804j(i10, cVar.f25234a);
        c6501fM27804j.mo27662b(fMax, fM27803i, cVar.f25238e, this.f25227g);
        this.f25230j.reset();
        this.f25227g.m27811d(this.f25223c[i10], this.f25230j);
        if (this.f25232l && (c6501fM27804j.m27661a() || m27805l(this.f25230j, i10) || m27805l(this.f25230j, i11))) {
            Path path = this.f25230j;
            path.op(path, this.f25226f, Path.Op.DIFFERENCE);
            this.f25228h[0] = this.f25227g.m27818k();
            this.f25228h[1] = this.f25227g.m27819l();
            this.f25223c[i10].mapPoints(this.f25228h);
            Path path2 = this.f25225e;
            float[] fArr3 = this.f25228h;
            path2.moveTo(fArr3[0], fArr3[1]);
            this.f25227g.m27811d(this.f25223c[i10], this.f25225e);
        } else {
            this.f25227g.m27811d(this.f25223c[i10], cVar.f25235b);
        }
        b bVar = cVar.f25237d;
        if (bVar != null) {
            bVar.mo27727a(this.f25227g, this.f25223c[i10], i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m27798d(C6506k c6506k, float f10, RectF rectF, @NonNull Path path) {
        m27799e(c6506k, f10, rectF, null, path);
    }

    /* JADX INFO: renamed from: e */
    public void m27799e(C6506k c6506k, float f10, RectF rectF, b bVar, @NonNull Path path) {
        path.rewind();
        this.f25225e.rewind();
        this.f25226f.rewind();
        this.f25226f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(c6506k, f10, rectF, bVar, path);
        for (int i10 = 0; i10 < 4; i10++) {
            m27806m(cVar, i10);
            m27807n(i10);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            m27796b(cVar, i11);
            m27797c(cVar, i11);
        }
        path.close();
        this.f25225e.close();
        if (this.f25225e.isEmpty()) {
            return;
        }
        path.op(this.f25225e, Path.Op.UNION);
    }

    /* JADX INFO: renamed from: f */
    public final void m27800f(int i10, @NonNull RectF rectF, @NonNull PointF pointF) {
        if (i10 == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i10 == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i10 != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC6498c m27801g(int i10, @NonNull C6506k c6506k) {
        if (i10 == 1) {
            return c6506k.m27749l();
        }
        if (i10 != 2) {
            return i10 != 3 ? c6506k.m27756t() : c6506k.m27754r();
        }
        return c6506k.m27747j();
    }

    /* JADX INFO: renamed from: h */
    public final C6499d m27802h(int i10, @NonNull C6506k c6506k) {
        if (i10 == 1) {
            return c6506k.m27748k();
        }
        if (i10 != 2) {
            return i10 != 3 ? c6506k.m27755s() : c6506k.m27753q();
        }
        return c6506k.m27746i();
    }

    /* JADX INFO: renamed from: i */
    public final float m27803i(@NonNull RectF rectF, int i10) {
        float[] fArr = this.f25228h;
        C6508m c6508m = this.f25221a[i10];
        fArr[0] = c6508m.f25241c;
        fArr[1] = c6508m.f25242d;
        this.f25222b[i10].mapPoints(fArr);
        return (i10 == 1 || i10 == 3) ? Math.abs(rectF.centerX() - this.f25228h[0]) : Math.abs(rectF.centerY() - this.f25228h[1]);
    }

    /* JADX INFO: renamed from: j */
    public final C6501f m27804j(int i10, @NonNull C6506k c6506k) {
        if (i10 == 1) {
            return c6506k.m27745h();
        }
        if (i10 != 2) {
            return i10 != 3 ? c6506k.m27751o() : c6506k.m27752p();
        }
        return c6506k.m27750n();
    }

    /* JADX INFO: renamed from: l */
    public final boolean m27805l(Path path, int i10) {
        this.f25231k.reset();
        this.f25221a[i10].m27811d(this.f25222b[i10], this.f25231k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f25231k.computeBounds(rectF, true);
        path.op(this.f25231k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    /* JADX INFO: renamed from: m */
    public final void m27806m(@NonNull c cVar, int i10) {
        m27802h(i10, cVar.f25234a).m27660b(this.f25221a[i10], 90.0f, cVar.f25238e, cVar.f25236c, m27801g(i10, cVar.f25234a));
        float fM27795a = m27795a(i10);
        this.f25222b[i10].reset();
        m27800f(i10, cVar.f25236c, this.f25224d);
        Matrix matrix = this.f25222b[i10];
        PointF pointF = this.f25224d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f25222b[i10].preRotate(fM27795a);
    }

    /* JADX INFO: renamed from: n */
    public final void m27807n(int i10) {
        this.f25228h[0] = this.f25221a[i10].m27816i();
        this.f25228h[1] = this.f25221a[i10].m27817j();
        this.f25222b[i10].mapPoints(this.f25228h);
        float fM27795a = m27795a(i10);
        this.f25223c[i10].reset();
        Matrix matrix = this.f25223c[i10];
        float[] fArr = this.f25228h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f25223c[i10].preRotate(fM27795a);
    }
}
