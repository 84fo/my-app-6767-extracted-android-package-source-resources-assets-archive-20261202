package p212j7;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;
import p151g7.InterfaceC5745o0;
import p304n7.C8647n;
import p360p7.AbstractC9967b;
import p472u7.C11670a;
import p472u7.C11672c;
import p472u7.C11673d;

/* JADX INFO: renamed from: j7.p */
/* JADX INFO: loaded from: classes3.dex */
public class C6750p {

    /* JADX INFO: renamed from: a */
    public final Matrix f26089a = new Matrix();

    /* JADX INFO: renamed from: b */
    public final Matrix f26090b;

    /* JADX INFO: renamed from: c */
    public final Matrix f26091c;

    /* JADX INFO: renamed from: d */
    public final Matrix f26092d;

    /* JADX INFO: renamed from: e */
    public final float[] f26093e;

    /* JADX INFO: renamed from: f */
    public AbstractC6735a<PointF, PointF> f26094f;

    /* JADX INFO: renamed from: g */
    public AbstractC6735a<?, PointF> f26095g;

    /* JADX INFO: renamed from: h */
    public AbstractC6735a<C11673d, C11673d> f26096h;

    /* JADX INFO: renamed from: i */
    public AbstractC6735a<Float, Float> f26097i;

    /* JADX INFO: renamed from: j */
    public AbstractC6735a<Integer, Integer> f26098j;

    /* JADX INFO: renamed from: k */
    public C6738d f26099k;

    /* JADX INFO: renamed from: l */
    public C6738d f26100l;

    /* JADX INFO: renamed from: m */
    public AbstractC6735a<?, Float> f26101m;

    /* JADX INFO: renamed from: n */
    public AbstractC6735a<?, Float> f26102n;

    /* JADX INFO: renamed from: o */
    public final boolean f26103o;

    public C6750p(C8647n c8647n) {
        this.f26094f = c8647n.m35573c() == null ? null : c8647n.m35573c().mo35562a();
        this.f26095g = c8647n.m35576f() == null ? null : c8647n.m35576f().mo35562a();
        this.f26096h = c8647n.m35578h() == null ? null : c8647n.m35578h().mo35562a();
        this.f26097i = c8647n.m35577g() == null ? null : c8647n.m35577g().mo35562a();
        this.f26099k = c8647n.m35579i() == null ? null : c8647n.m35579i().mo35562a();
        this.f26103o = c8647n.m35582l();
        if (this.f26099k != null) {
            this.f26090b = new Matrix();
            this.f26091c = new Matrix();
            this.f26092d = new Matrix();
            this.f26093e = new float[9];
        } else {
            this.f26090b = null;
            this.f26091c = null;
            this.f26092d = null;
            this.f26093e = null;
        }
        this.f26100l = c8647n.m35580j() == null ? null : c8647n.m35580j().mo35562a();
        if (c8647n.m35575e() != null) {
            this.f26098j = c8647n.m35575e().mo35562a();
        }
        if (c8647n.m35581k() != null) {
            this.f26101m = c8647n.m35581k().mo35562a();
        } else {
            this.f26101m = null;
        }
        if (c8647n.m35574d() != null) {
            this.f26102n = c8647n.m35574d().mo35562a();
        } else {
            this.f26102n = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m28659a(AbstractC9967b abstractC9967b) {
        abstractC9967b.m39809j(this.f26098j);
        abstractC9967b.m39809j(this.f26101m);
        abstractC9967b.m39809j(this.f26102n);
        abstractC9967b.m39809j(this.f26094f);
        abstractC9967b.m39809j(this.f26095g);
        abstractC9967b.m39809j(this.f26096h);
        abstractC9967b.m39809j(this.f26097i);
        abstractC9967b.m39809j(this.f26099k);
        abstractC9967b.m39809j(this.f26100l);
    }

    /* JADX INFO: renamed from: b */
    public void m28660b(AbstractC6735a.b bVar) {
        AbstractC6735a<Integer, Integer> abstractC6735a = this.f26098j;
        if (abstractC6735a != null) {
            abstractC6735a.m28603a(bVar);
        }
        AbstractC6735a<?, Float> abstractC6735a2 = this.f26101m;
        if (abstractC6735a2 != null) {
            abstractC6735a2.m28603a(bVar);
        }
        AbstractC6735a<?, Float> abstractC6735a3 = this.f26102n;
        if (abstractC6735a3 != null) {
            abstractC6735a3.m28603a(bVar);
        }
        AbstractC6735a<PointF, PointF> abstractC6735a4 = this.f26094f;
        if (abstractC6735a4 != null) {
            abstractC6735a4.m28603a(bVar);
        }
        AbstractC6735a<?, PointF> abstractC6735a5 = this.f26095g;
        if (abstractC6735a5 != null) {
            abstractC6735a5.m28603a(bVar);
        }
        AbstractC6735a<C11673d, C11673d> abstractC6735a6 = this.f26096h;
        if (abstractC6735a6 != null) {
            abstractC6735a6.m28603a(bVar);
        }
        AbstractC6735a<Float, Float> abstractC6735a7 = this.f26097i;
        if (abstractC6735a7 != null) {
            abstractC6735a7.m28603a(bVar);
        }
        C6738d c6738d = this.f26099k;
        if (c6738d != null) {
            c6738d.m28603a(bVar);
        }
        C6738d c6738d2 = this.f26100l;
        if (c6738d2 != null) {
            c6738d2.m28603a(bVar);
        }
    }

    /* JADX INFO: renamed from: c */
    public <T> boolean m28661c(T t8, C11672c<T> c11672c) {
        Float fValueOf = Float.valueOf(100.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        if (t8 == InterfaceC5745o0.f22722f) {
            AbstractC6735a<PointF, PointF> abstractC6735a = this.f26094f;
            if (abstractC6735a == null) {
                this.f26094f = new C6751q(c11672c, new PointF());
                return true;
            }
            abstractC6735a.m28617o(c11672c);
            return true;
        }
        if (t8 == InterfaceC5745o0.f22723g) {
            AbstractC6735a<?, PointF> abstractC6735a2 = this.f26095g;
            if (abstractC6735a2 == null) {
                this.f26095g = new C6751q(c11672c, new PointF());
                return true;
            }
            abstractC6735a2.m28617o(c11672c);
            return true;
        }
        if (t8 == InterfaceC5745o0.f22724h) {
            AbstractC6735a<?, PointF> abstractC6735a3 = this.f26095g;
            if (abstractC6735a3 instanceof C6748n) {
                ((C6748n) abstractC6735a3).m28654t(c11672c);
                return true;
            }
        }
        if (t8 == InterfaceC5745o0.f22725i) {
            AbstractC6735a<?, PointF> abstractC6735a4 = this.f26095g;
            if (abstractC6735a4 instanceof C6748n) {
                ((C6748n) abstractC6735a4).m28655u(c11672c);
                return true;
            }
        }
        if (t8 == InterfaceC5745o0.f22731o) {
            AbstractC6735a<C11673d, C11673d> abstractC6735a5 = this.f26096h;
            if (abstractC6735a5 == null) {
                this.f26096h = new C6751q(c11672c, new C11673d());
                return true;
            }
            abstractC6735a5.m28617o(c11672c);
            return true;
        }
        if (t8 == InterfaceC5745o0.f22732p) {
            AbstractC6735a<Float, Float> abstractC6735a6 = this.f26097i;
            if (abstractC6735a6 == null) {
                this.f26097i = new C6751q(c11672c, fValueOf2);
                return true;
            }
            abstractC6735a6.m28617o(c11672c);
            return true;
        }
        if (t8 == InterfaceC5745o0.f22719c) {
            AbstractC6735a<Integer, Integer> abstractC6735a7 = this.f26098j;
            if (abstractC6735a7 == null) {
                this.f26098j = new C6751q(c11672c, 100);
                return true;
            }
            abstractC6735a7.m28617o(c11672c);
            return true;
        }
        if (t8 == InterfaceC5745o0.f22703C) {
            AbstractC6735a<?, Float> abstractC6735a8 = this.f26101m;
            if (abstractC6735a8 == null) {
                this.f26101m = new C6751q(c11672c, fValueOf);
                return true;
            }
            abstractC6735a8.m28617o(c11672c);
            return true;
        }
        if (t8 == InterfaceC5745o0.f22704D) {
            AbstractC6735a<?, Float> abstractC6735a9 = this.f26102n;
            if (abstractC6735a9 == null) {
                this.f26102n = new C6751q(c11672c, fValueOf);
                return true;
            }
            abstractC6735a9.m28617o(c11672c);
            return true;
        }
        if (t8 == InterfaceC5745o0.f22733q) {
            if (this.f26099k == null) {
                this.f26099k = new C6738d(Collections.singletonList(new C11670a(fValueOf2)));
            }
            this.f26099k.m28617o(c11672c);
            return true;
        }
        if (t8 != InterfaceC5745o0.f22734r) {
            return false;
        }
        if (this.f26100l == null) {
            this.f26100l = new C6738d(Collections.singletonList(new C11670a(fValueOf2)));
        }
        this.f26100l.m28617o(c11672c);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m28662d() {
        for (int i10 = 0; i10 < 9; i10++) {
            this.f26093e[i10] = 0.0f;
        }
    }

    /* JADX INFO: renamed from: e */
    public AbstractC6735a<?, Float> m28663e() {
        return this.f26102n;
    }

    /* JADX INFO: renamed from: f */
    public Matrix m28664f() {
        PointF pointFMo28610h;
        C11673d c11673dMo28610h;
        PointF pointFMo28610h2;
        this.f26089a.reset();
        AbstractC6735a<?, PointF> abstractC6735a = this.f26095g;
        if (abstractC6735a != null && (pointFMo28610h2 = abstractC6735a.mo28610h()) != null) {
            float f10 = pointFMo28610h2.x;
            if (f10 != 0.0f || pointFMo28610h2.y != 0.0f) {
                this.f26089a.preTranslate(f10, pointFMo28610h2.y);
            }
        }
        if (!this.f26103o) {
            AbstractC6735a<Float, Float> abstractC6735a2 = this.f26097i;
            if (abstractC6735a2 != null) {
                float fFloatValue = abstractC6735a2 instanceof C6751q ? abstractC6735a2.mo28610h().floatValue() : ((C6738d) abstractC6735a2).m28635r();
                if (fFloatValue != 0.0f) {
                    this.f26089a.preRotate(fFloatValue);
                }
            }
        } else if (abstractC6735a != null) {
            float fM28608f = abstractC6735a.m28608f();
            PointF pointFMo28610h3 = abstractC6735a.mo28610h();
            float f11 = pointFMo28610h3.x;
            float f12 = pointFMo28610h3.y;
            abstractC6735a.mo28616n(1.0E-4f + fM28608f);
            PointF pointFMo28610h4 = abstractC6735a.mo28610h();
            abstractC6735a.mo28616n(fM28608f);
            this.f26089a.preRotate((float) Math.toDegrees(Math.atan2(pointFMo28610h4.y - f12, pointFMo28610h4.x - f11)));
        }
        C6738d c6738d = this.f26099k;
        if (c6738d != null) {
            C6738d c6738d2 = this.f26100l;
            float fCos = c6738d2 == null ? 0.0f : (float) Math.cos(Math.toRadians((-c6738d2.m28635r()) + 90.0f));
            C6738d c6738d3 = this.f26100l;
            float fSin = c6738d3 == null ? 1.0f : (float) Math.sin(Math.toRadians((-c6738d3.m28635r()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(c6738d.m28635r()));
            m28662d();
            float[] fArr = this.f26093e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f13 = -fSin;
            fArr[3] = f13;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.f26090b.setValues(fArr);
            m28662d();
            float[] fArr2 = this.f26093e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f26091c.setValues(fArr2);
            m28662d();
            float[] fArr3 = this.f26093e;
            fArr3[0] = fCos;
            fArr3[1] = f13;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.f26092d.setValues(fArr3);
            this.f26091c.preConcat(this.f26090b);
            this.f26092d.preConcat(this.f26091c);
            this.f26089a.preConcat(this.f26092d);
        }
        AbstractC6735a<C11673d, C11673d> abstractC6735a3 = this.f26096h;
        if (abstractC6735a3 != null && (c11673dMo28610h = abstractC6735a3.mo28610h()) != null && (c11673dMo28610h.m45251b() != 1.0f || c11673dMo28610h.m45252c() != 1.0f)) {
            this.f26089a.preScale(c11673dMo28610h.m45251b(), c11673dMo28610h.m45252c());
        }
        AbstractC6735a<PointF, PointF> abstractC6735a4 = this.f26094f;
        if (abstractC6735a4 != null && (pointFMo28610h = abstractC6735a4.mo28610h()) != null) {
            float f14 = pointFMo28610h.x;
            if (f14 != 0.0f || pointFMo28610h.y != 0.0f) {
                this.f26089a.preTranslate(-f14, -pointFMo28610h.y);
            }
        }
        return this.f26089a;
    }

    /* JADX INFO: renamed from: g */
    public Matrix m28665g(float f10) {
        AbstractC6735a<?, PointF> abstractC6735a = this.f26095g;
        PointF pointFMo28610h = abstractC6735a == null ? null : abstractC6735a.mo28610h();
        AbstractC6735a<C11673d, C11673d> abstractC6735a2 = this.f26096h;
        C11673d c11673dMo28610h = abstractC6735a2 == null ? null : abstractC6735a2.mo28610h();
        this.f26089a.reset();
        if (pointFMo28610h != null) {
            this.f26089a.preTranslate(pointFMo28610h.x * f10, pointFMo28610h.y * f10);
        }
        if (c11673dMo28610h != null) {
            double d10 = f10;
            this.f26089a.preScale((float) Math.pow(c11673dMo28610h.m45251b(), d10), (float) Math.pow(c11673dMo28610h.m45252c(), d10));
        }
        AbstractC6735a<Float, Float> abstractC6735a3 = this.f26097i;
        if (abstractC6735a3 != null) {
            float fFloatValue = abstractC6735a3.mo28610h().floatValue();
            AbstractC6735a<PointF, PointF> abstractC6735a4 = this.f26094f;
            PointF pointFMo28610h2 = abstractC6735a4 != null ? abstractC6735a4.mo28610h() : null;
            this.f26089a.preRotate(fFloatValue * f10, pointFMo28610h2 == null ? 0.0f : pointFMo28610h2.x, pointFMo28610h2 != null ? pointFMo28610h2.y : 0.0f);
        }
        return this.f26089a;
    }

    /* JADX INFO: renamed from: h */
    public AbstractC6735a<?, Integer> m28666h() {
        return this.f26098j;
    }

    /* JADX INFO: renamed from: i */
    public AbstractC6735a<?, Float> m28667i() {
        return this.f26101m;
    }

    /* JADX INFO: renamed from: j */
    public void m28668j(float f10) {
        AbstractC6735a<Integer, Integer> abstractC6735a = this.f26098j;
        if (abstractC6735a != null) {
            abstractC6735a.mo28616n(f10);
        }
        AbstractC6735a<?, Float> abstractC6735a2 = this.f26101m;
        if (abstractC6735a2 != null) {
            abstractC6735a2.mo28616n(f10);
        }
        AbstractC6735a<?, Float> abstractC6735a3 = this.f26102n;
        if (abstractC6735a3 != null) {
            abstractC6735a3.mo28616n(f10);
        }
        AbstractC6735a<PointF, PointF> abstractC6735a4 = this.f26094f;
        if (abstractC6735a4 != null) {
            abstractC6735a4.mo28616n(f10);
        }
        AbstractC6735a<?, PointF> abstractC6735a5 = this.f26095g;
        if (abstractC6735a5 != null) {
            abstractC6735a5.mo28616n(f10);
        }
        AbstractC6735a<C11673d, C11673d> abstractC6735a6 = this.f26096h;
        if (abstractC6735a6 != null) {
            abstractC6735a6.mo28616n(f10);
        }
        AbstractC6735a<Float, Float> abstractC6735a7 = this.f26097i;
        if (abstractC6735a7 != null) {
            abstractC6735a7.mo28616n(f10);
        }
        C6738d c6738d = this.f26099k;
        if (c6738d != null) {
            c6738d.mo28616n(f10);
        }
        C6738d c6738d2 = this.f26100l;
        if (c6738d2 != null) {
            c6738d2.mo28616n(f10);
        }
    }
}
