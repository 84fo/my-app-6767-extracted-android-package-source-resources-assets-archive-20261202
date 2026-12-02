package id;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p171hd.C6180a;

/* JADX INFO: renamed from: id.m */
/* JADX INFO: loaded from: classes2.dex */
public class C6508m {

    /* JADX INFO: renamed from: a */
    @Deprecated
    public float f25239a;

    /* JADX INFO: renamed from: b */
    @Deprecated
    public float f25240b;

    /* JADX INFO: renamed from: c */
    @Deprecated
    public float f25241c;

    /* JADX INFO: renamed from: d */
    @Deprecated
    public float f25242d;

    /* JADX INFO: renamed from: e */
    @Deprecated
    public float f25243e;

    /* JADX INFO: renamed from: f */
    @Deprecated
    public float f25244f;

    /* JADX INFO: renamed from: g */
    public final List<f> f25245g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public final List<g> f25246h = new ArrayList();

    /* JADX INFO: renamed from: i */
    public boolean f25247i;

    /* JADX INFO: renamed from: id.m$a */
    public class a extends g {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ List f25248c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Matrix f25249d;

        public a(List list, Matrix matrix) {
            this.f25248c = list;
            this.f25249d = matrix;
        }

        @Override // id.C6508m.g
        /* JADX INFO: renamed from: a */
        public void mo27829a(Matrix matrix, C6180a c6180a, int i10, Canvas canvas) {
            Iterator it = this.f25248c.iterator();
            while (it.hasNext()) {
                ((g) it.next()).mo27829a(this.f25249d, c6180a, i10, canvas);
            }
        }
    }

    /* JADX INFO: renamed from: id.m$b */
    public static class b extends g {

        /* JADX INFO: renamed from: c */
        public final d f25251c;

        public b(d dVar) {
            this.f25251c = dVar;
        }

        @Override // id.C6508m.g
        /* JADX INFO: renamed from: a */
        public void mo27829a(Matrix matrix, @NonNull C6180a c6180a, int i10, @NonNull Canvas canvas) {
            c6180a.m26794a(canvas, matrix, new RectF(this.f25251c.m27841k(), this.f25251c.m27845o(), this.f25251c.m27842l(), this.f25251c.m27840j()), i10, this.f25251c.m27843m(), this.f25251c.m27844n());
        }
    }

    /* JADX INFO: renamed from: id.m$c */
    public static class c extends g {

        /* JADX INFO: renamed from: c */
        public final e f25252c;

        /* JADX INFO: renamed from: d */
        public final float f25253d;

        /* JADX INFO: renamed from: e */
        public final float f25254e;

        public c(e eVar, float f10, float f11) {
            this.f25252c = eVar;
            this.f25253d = f10;
            this.f25254e = f11;
        }

        @Override // id.C6508m.g
        /* JADX INFO: renamed from: a */
        public void mo27829a(Matrix matrix, @NonNull C6180a c6180a, int i10, @NonNull Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f25252c.f25263c - this.f25254e, this.f25252c.f25262b - this.f25253d), 0.0f);
            this.f25266a.set(matrix);
            this.f25266a.preTranslate(this.f25253d, this.f25254e);
            this.f25266a.preRotate(m27830c());
            c6180a.m26795b(canvas, this.f25266a, rectF, i10);
        }

        /* JADX INFO: renamed from: c */
        public float m27830c() {
            return (float) Math.toDegrees(Math.atan((this.f25252c.f25263c - this.f25254e) / (this.f25252c.f25262b - this.f25253d)));
        }
    }

    /* JADX INFO: renamed from: id.m$d */
    public static class d extends f {

        /* JADX INFO: renamed from: h */
        public static final RectF f25255h = new RectF();

        /* JADX INFO: renamed from: b */
        @Deprecated
        public float f25256b;

        /* JADX INFO: renamed from: c */
        @Deprecated
        public float f25257c;

        /* JADX INFO: renamed from: d */
        @Deprecated
        public float f25258d;

        /* JADX INFO: renamed from: e */
        @Deprecated
        public float f25259e;

        /* JADX INFO: renamed from: f */
        @Deprecated
        public float f25260f;

        /* JADX INFO: renamed from: g */
        @Deprecated
        public float f25261g;

        public d(float f10, float f11, float f12, float f13) {
            m27847q(f10);
            m27851u(f11);
            m27848r(f12);
            m27846p(f13);
        }

        @Override // id.C6508m.f
        /* JADX INFO: renamed from: a */
        public void mo27839a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f25264a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f25255h;
            rectF.set(m27841k(), m27845o(), m27842l(), m27840j());
            path.arcTo(rectF, m27843m(), m27844n(), false);
            path.transform(matrix);
        }

        /* JADX INFO: renamed from: j */
        public final float m27840j() {
            return this.f25259e;
        }

        /* JADX INFO: renamed from: k */
        public final float m27841k() {
            return this.f25256b;
        }

        /* JADX INFO: renamed from: l */
        public final float m27842l() {
            return this.f25258d;
        }

        /* JADX INFO: renamed from: m */
        public final float m27843m() {
            return this.f25260f;
        }

        /* JADX INFO: renamed from: n */
        public final float m27844n() {
            return this.f25261g;
        }

        /* JADX INFO: renamed from: o */
        public final float m27845o() {
            return this.f25257c;
        }

        /* JADX INFO: renamed from: p */
        public final void m27846p(float f10) {
            this.f25259e = f10;
        }

        /* JADX INFO: renamed from: q */
        public final void m27847q(float f10) {
            this.f25256b = f10;
        }

        /* JADX INFO: renamed from: r */
        public final void m27848r(float f10) {
            this.f25258d = f10;
        }

        /* JADX INFO: renamed from: s */
        public final void m27849s(float f10) {
            this.f25260f = f10;
        }

        /* JADX INFO: renamed from: t */
        public final void m27850t(float f10) {
            this.f25261g = f10;
        }

        /* JADX INFO: renamed from: u */
        public final void m27851u(float f10) {
            this.f25257c = f10;
        }
    }

    /* JADX INFO: renamed from: id.m$e */
    public static class e extends f {

        /* JADX INFO: renamed from: b */
        public float f25262b;

        /* JADX INFO: renamed from: c */
        public float f25263c;

        @Override // id.C6508m.f
        /* JADX INFO: renamed from: a */
        public void mo27839a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f25264a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f25262b, this.f25263c);
            path.transform(matrix);
        }
    }

    /* JADX INFO: renamed from: id.m$f */
    public static abstract class f {

        /* JADX INFO: renamed from: a */
        public final Matrix f25264a = new Matrix();

        /* JADX INFO: renamed from: a */
        public abstract void mo27839a(Matrix matrix, Path path);
    }

    /* JADX INFO: renamed from: id.m$g */
    public static abstract class g {

        /* JADX INFO: renamed from: b */
        public static final Matrix f25265b = new Matrix();

        /* JADX INFO: renamed from: a */
        public final Matrix f25266a = new Matrix();

        /* JADX INFO: renamed from: a */
        public abstract void mo27829a(Matrix matrix, C6180a c6180a, int i10, Canvas canvas);

        /* JADX INFO: renamed from: b */
        public final void m27856b(C6180a c6180a, int i10, Canvas canvas) {
            mo27829a(f25265b, c6180a, i10, canvas);
        }
    }

    public C6508m() {
        m27821n(0.0f, 0.0f);
    }

    /* JADX INFO: renamed from: a */
    public void m27808a(float f10, float f11, float f12, float f13, float f14, float f15) {
        d dVar = new d(f10, f11, f12, f13);
        dVar.m27849s(f14);
        dVar.m27850t(f15);
        this.f25245g.add(dVar);
        b bVar = new b(dVar);
        float f16 = f14 + f15;
        boolean z10 = f15 < 0.0f;
        if (z10) {
            f14 = (f14 + 180.0f) % 360.0f;
        }
        m27810c(bVar, f14, z10 ? (180.0f + f16) % 360.0f : f16);
        double d10 = f16;
        m27825r(((f10 + f12) * 0.5f) + (((f12 - f10) / 2.0f) * ((float) Math.cos(Math.toRadians(d10)))));
        m27826s(((f11 + f13) * 0.5f) + (((f13 - f11) / 2.0f) * ((float) Math.sin(Math.toRadians(d10)))));
    }

    /* JADX INFO: renamed from: b */
    public final void m27809b(float f10) {
        if (m27814g() == f10) {
            return;
        }
        float fM27814g = ((f10 - m27814g()) + 360.0f) % 360.0f;
        if (fM27814g > 180.0f) {
            return;
        }
        d dVar = new d(m27816i(), m27817j(), m27816i(), m27817j());
        dVar.m27849s(m27814g());
        dVar.m27850t(fM27814g);
        this.f25246h.add(new b(dVar));
        m27823p(f10);
    }

    /* JADX INFO: renamed from: c */
    public final void m27810c(g gVar, float f10, float f11) {
        m27809b(f10);
        this.f25246h.add(gVar);
        m27823p(f11);
    }

    /* JADX INFO: renamed from: d */
    public void m27811d(Matrix matrix, Path path) {
        int size = this.f25245g.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f25245g.get(i10).mo27839a(matrix, path);
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m27812e() {
        return this.f25247i;
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public g m27813f(Matrix matrix) {
        m27809b(m27815h());
        return new a(new ArrayList(this.f25246h), new Matrix(matrix));
    }

    /* JADX INFO: renamed from: g */
    public final float m27814g() {
        return this.f25243e;
    }

    /* JADX INFO: renamed from: h */
    public final float m27815h() {
        return this.f25244f;
    }

    /* JADX INFO: renamed from: i */
    public float m27816i() {
        return this.f25241c;
    }

    /* JADX INFO: renamed from: j */
    public float m27817j() {
        return this.f25242d;
    }

    /* JADX INFO: renamed from: k */
    public float m27818k() {
        return this.f25239a;
    }

    /* JADX INFO: renamed from: l */
    public float m27819l() {
        return this.f25240b;
    }

    /* JADX INFO: renamed from: m */
    public void m27820m(float f10, float f11) {
        e eVar = new e();
        eVar.f25262b = f10;
        eVar.f25263c = f11;
        this.f25245g.add(eVar);
        c cVar = new c(eVar, m27816i(), m27817j());
        m27810c(cVar, cVar.m27830c() + 270.0f, cVar.m27830c() + 270.0f);
        m27825r(f10);
        m27826s(f11);
    }

    /* JADX INFO: renamed from: n */
    public void m27821n(float f10, float f11) {
        m27822o(f10, f11, 270.0f, 0.0f);
    }

    /* JADX INFO: renamed from: o */
    public void m27822o(float f10, float f11, float f12, float f13) {
        m27827t(f10);
        m27828u(f11);
        m27825r(f10);
        m27826s(f11);
        m27823p(f12);
        m27824q((f12 + f13) % 360.0f);
        this.f25245g.clear();
        this.f25246h.clear();
        this.f25247i = false;
    }

    /* JADX INFO: renamed from: p */
    public final void m27823p(float f10) {
        this.f25243e = f10;
    }

    /* JADX INFO: renamed from: q */
    public final void m27824q(float f10) {
        this.f25244f = f10;
    }

    /* JADX INFO: renamed from: r */
    public final void m27825r(float f10) {
        this.f25241c = f10;
    }

    /* JADX INFO: renamed from: s */
    public final void m27826s(float f10) {
        this.f25242d = f10;
    }

    /* JADX INFO: renamed from: t */
    public final void m27827t(float f10) {
        this.f25239a = f10;
    }

    /* JADX INFO: renamed from: u */
    public final void m27828u(float f10) {
        this.f25240b = f10;
    }
}
