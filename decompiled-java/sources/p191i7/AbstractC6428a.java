package p191i7;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import p151g7.C5724e;
import p151g7.C5731h0;
import p151g7.InterfaceC5745o0;
import p166h7.C6138a;
import p212j7.AbstractC6735a;
import p212j7.C6738d;
import p212j7.C6751q;
import p289m7.C7894e;
import p304n7.C8635b;
import p304n7.C8637d;
import p327o7.C9120t;
import p360p7.AbstractC9967b;
import p454t7.C11193b;
import p454t7.C11201j;
import p454t7.C11204m;
import p472u7.C11672c;

/* JADX INFO: renamed from: i7.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6428a implements AbstractC6735a.b, InterfaceC6438k, InterfaceC6432e {

    /* JADX INFO: renamed from: e */
    public final C5731h0 f24879e;

    /* JADX INFO: renamed from: f */
    public final AbstractC9967b f24880f;

    /* JADX INFO: renamed from: h */
    public final float[] f24882h;

    /* JADX INFO: renamed from: i */
    public final Paint f24883i;

    /* JADX INFO: renamed from: j */
    public final AbstractC6735a<?, Float> f24884j;

    /* JADX INFO: renamed from: k */
    public final AbstractC6735a<?, Integer> f24885k;

    /* JADX INFO: renamed from: l */
    public final List<AbstractC6735a<?, Float>> f24886l;

    /* JADX INFO: renamed from: m */
    public final AbstractC6735a<?, Float> f24887m;

    /* JADX INFO: renamed from: n */
    public AbstractC6735a<ColorFilter, ColorFilter> f24888n;

    /* JADX INFO: renamed from: o */
    public AbstractC6735a<Float, Float> f24889o;

    /* JADX INFO: renamed from: p */
    public float f24890p;

    /* JADX INFO: renamed from: a */
    public final PathMeasure f24875a = new PathMeasure();

    /* JADX INFO: renamed from: b */
    public final Path f24876b = new Path();

    /* JADX INFO: renamed from: c */
    public final Path f24877c = new Path();

    /* JADX INFO: renamed from: d */
    public final RectF f24878d = new RectF();

    /* JADX INFO: renamed from: g */
    public final List<b> f24881g = new ArrayList();

    /* JADX INFO: renamed from: i7.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC6440m> f24891a;

        /* JADX INFO: renamed from: b */
        public final C6448u f24892b;

        public b(C6448u c6448u) {
            this.f24891a = new ArrayList();
            this.f24892b = c6448u;
        }
    }

    public AbstractC6428a(C5731h0 c5731h0, AbstractC9967b abstractC9967b, Paint.Cap cap, Paint.Join join, float f10, C8637d c8637d, C8635b c8635b, List<C8635b> list, C8635b c8635b2) {
        C6138a c6138a = new C6138a(1);
        this.f24883i = c6138a;
        this.f24890p = 0.0f;
        this.f24879e = c5731h0;
        this.f24880f = abstractC9967b;
        c6138a.setStyle(Paint.Style.STROKE);
        c6138a.setStrokeCap(cap);
        c6138a.setStrokeJoin(join);
        c6138a.setStrokeMiter(f10);
        this.f24885k = c8637d.mo35562a();
        this.f24884j = c8635b.mo35562a();
        if (c8635b2 == null) {
            this.f24887m = null;
        } else {
            this.f24887m = c8635b2.mo35562a();
        }
        this.f24886l = new ArrayList(list.size());
        this.f24882h = new float[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f24886l.add(list.get(i10).mo35562a());
        }
        abstractC9967b.m39809j(this.f24885k);
        abstractC9967b.m39809j(this.f24884j);
        for (int i11 = 0; i11 < this.f24886l.size(); i11++) {
            abstractC9967b.m39809j(this.f24886l.get(i11));
        }
        AbstractC6735a<?, Float> abstractC6735a = this.f24887m;
        if (abstractC6735a != null) {
            abstractC9967b.m39809j(abstractC6735a);
        }
        this.f24885k.m28603a(this);
        this.f24884j.m28603a(this);
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.f24886l.get(i12).m28603a(this);
        }
        AbstractC6735a<?, Float> abstractC6735a2 = this.f24887m;
        if (abstractC6735a2 != null) {
            abstractC6735a2.m28603a(this);
        }
        if (abstractC9967b.mo39822y() != null) {
            C6738d c6738dMo35562a = abstractC9967b.mo39822y().m37281a().mo35562a();
            this.f24889o = c6738dMo35562a;
            c6738dMo35562a.m28603a(this);
            abstractC9967b.m39809j(this.f24889o);
        }
    }

    @Override // p212j7.AbstractC6735a.b
    /* JADX INFO: renamed from: a */
    public void mo27546a() {
        this.f24879e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[SYNTHETIC] */
    @Override // p191i7.InterfaceC6430c
    /* JADX INFO: renamed from: b */
    public void mo27547b(List<InterfaceC6430c> list, List<InterfaceC6430c> list2) {
        C6448u c6448u = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            InterfaceC6430c interfaceC6430c = list.get(size);
            if (interfaceC6430c instanceof C6448u) {
                C6448u c6448u2 = (C6448u) interfaceC6430c;
                if (c6448u2.m27592k() == C9120t.a.INDIVIDUALLY) {
                    c6448u = c6448u2;
                }
            }
        }
        if (c6448u != null) {
            c6448u.m27588c(this);
        }
        b bVar = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            InterfaceC6430c interfaceC6430c2 = list2.get(size2);
            if (interfaceC6430c2 instanceof C6448u) {
                C6448u c6448u3 = (C6448u) interfaceC6430c2;
                if (c6448u3.m27592k() == C9120t.a.INDIVIDUALLY) {
                    if (bVar != null) {
                        this.f24881g.add(bVar);
                    }
                    bVar = new b(c6448u3);
                    c6448u3.m27588c(this);
                } else if (!(interfaceC6430c2 instanceof InterfaceC6440m)) {
                    if (bVar == null) {
                        bVar = new b(c6448u);
                    }
                    bVar.f24891a.add((InterfaceC6440m) interfaceC6430c2);
                }
            } else if (!(interfaceC6430c2 instanceof InterfaceC6440m)) {
                if (bVar == null) {
                    bVar = new b(c6448u);
                }
                bVar.f24891a.add((InterfaceC6440m) interfaceC6430c2);
            }
        }
        if (bVar != null) {
            this.f24881g.add(bVar);
        }
    }

    @Override // p289m7.InterfaceC7895f
    /* JADX INFO: renamed from: c */
    public void mo27548c(C7894e c7894e, int i10, List<C7894e> list, C7894e c7894e2) {
        C11201j.m44096k(c7894e, i10, list, c7894e2, this);
    }

    @Override // p191i7.InterfaceC6432e
    /* JADX INFO: renamed from: d */
    public void mo27549d(Canvas canvas, Matrix matrix, int i10, C11193b c11193b) {
        if (C5724e.m25749h()) {
            C5724e.m25743b("StrokeContent#draw");
        }
        if (C11204m.m44122h(matrix)) {
            if (C5724e.m25749h()) {
                C5724e.m25744c("StrokeContent#draw");
                return;
            }
            return;
        }
        float fIntValue = this.f24885k.mo28610h().intValue() / 100.0f;
        this.f24883i.setAlpha(C11201j.m44088c((int) (i10 * fIntValue), 0, 255));
        this.f24883i.setStrokeWidth(((C6738d) this.f24884j).m28635r());
        if (this.f24883i.getStrokeWidth() <= 0.0f) {
            if (C5724e.m25749h()) {
                C5724e.m25744c("StrokeContent#draw");
                return;
            }
            return;
        }
        m27552h();
        AbstractC6735a<ColorFilter, ColorFilter> abstractC6735a = this.f24888n;
        if (abstractC6735a != null) {
            this.f24883i.setColorFilter(abstractC6735a.mo28610h());
        }
        AbstractC6735a<Float, Float> abstractC6735a2 = this.f24889o;
        if (abstractC6735a2 != null) {
            float fFloatValue = abstractC6735a2.mo28610h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f24883i.setMaskFilter(null);
            } else if (fFloatValue != this.f24890p) {
                this.f24883i.setMaskFilter(this.f24880f.m39823z(fFloatValue));
            }
            this.f24890p = fFloatValue;
        }
        if (c11193b != null) {
            c11193b.m44041c((int) (fIntValue * 255.0f), this.f24883i);
        }
        canvas.save();
        canvas.concat(matrix);
        for (int i11 = 0; i11 < this.f24881g.size(); i11++) {
            b bVar = this.f24881g.get(i11);
            if (bVar.f24892b != null) {
                m27553j(canvas, bVar);
            } else {
                if (C5724e.m25749h()) {
                    C5724e.m25743b("StrokeContent#buildPath");
                }
                this.f24876b.reset();
                for (int size = bVar.f24891a.size() - 1; size >= 0; size--) {
                    this.f24876b.addPath(((InterfaceC6440m) bVar.f24891a.get(size)).mo27564x());
                }
                if (C5724e.m25749h()) {
                    C5724e.m25744c("StrokeContent#buildPath");
                    C5724e.m25743b("StrokeContent#drawPath");
                }
                canvas.drawPath(this.f24876b, this.f24883i);
                if (C5724e.m25749h()) {
                    C5724e.m25744c("StrokeContent#drawPath");
                }
            }
        }
        canvas.restore();
        if (C5724e.m25749h()) {
            C5724e.m25744c("StrokeContent#draw");
        }
    }

    @Override // p289m7.InterfaceC7895f
    /* JADX INFO: renamed from: e */
    public <T> void mo27550e(T t8, C11672c<T> c11672c) {
        if (t8 == InterfaceC5745o0.f22720d) {
            this.f24885k.m28617o(c11672c);
            return;
        }
        if (t8 == InterfaceC5745o0.f22735s) {
            this.f24884j.m28617o(c11672c);
            return;
        }
        if (t8 == InterfaceC5745o0.f22711K) {
            AbstractC6735a<ColorFilter, ColorFilter> abstractC6735a = this.f24888n;
            if (abstractC6735a != null) {
                this.f24880f.m39801I(abstractC6735a);
            }
            if (c11672c == null) {
                this.f24888n = null;
                return;
            }
            C6751q c6751q = new C6751q(c11672c);
            this.f24888n = c6751q;
            c6751q.m28603a(this);
            this.f24880f.m39809j(this.f24888n);
            return;
        }
        if (t8 == InterfaceC5745o0.f22726j) {
            AbstractC6735a<Float, Float> abstractC6735a2 = this.f24889o;
            if (abstractC6735a2 != null) {
                abstractC6735a2.m28617o(c11672c);
                return;
            }
            C6751q c6751q2 = new C6751q(c11672c);
            this.f24889o = c6751q2;
            c6751q2.m28603a(this);
            this.f24880f.m39809j(this.f24889o);
        }
    }

    @Override // p191i7.InterfaceC6432e
    /* JADX INFO: renamed from: g */
    public void mo27551g(RectF rectF, Matrix matrix, boolean z10) {
        if (C5724e.m25749h()) {
            C5724e.m25743b("StrokeContent#getBounds");
        }
        this.f24876b.reset();
        for (int i10 = 0; i10 < this.f24881g.size(); i10++) {
            b bVar = this.f24881g.get(i10);
            for (int i11 = 0; i11 < bVar.f24891a.size(); i11++) {
                this.f24876b.addPath(((InterfaceC6440m) bVar.f24891a.get(i11)).mo27564x(), matrix);
            }
        }
        this.f24876b.computeBounds(this.f24878d, false);
        float fM28635r = ((C6738d) this.f24884j).m28635r();
        RectF rectF2 = this.f24878d;
        float f10 = fM28635r / 2.0f;
        rectF2.set(rectF2.left - f10, rectF2.top - f10, rectF2.right + f10, rectF2.bottom + f10);
        rectF.set(this.f24878d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        if (C5724e.m25749h()) {
            C5724e.m25744c("StrokeContent#getBounds");
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m27552h() {
        if (C5724e.m25749h()) {
            C5724e.m25743b("StrokeContent#applyDashPattern");
        }
        if (this.f24886l.isEmpty()) {
            if (C5724e.m25749h()) {
                C5724e.m25744c("StrokeContent#applyDashPattern");
                return;
            }
            return;
        }
        for (int i10 = 0; i10 < this.f24886l.size(); i10++) {
            this.f24882h[i10] = this.f24886l.get(i10).mo28610h().floatValue();
            if (i10 % 2 == 0) {
                float[] fArr = this.f24882h;
                if (fArr[i10] < 1.0f) {
                    fArr[i10] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f24882h;
                if (fArr2[i10] < 0.1f) {
                    fArr2[i10] = 0.1f;
                }
            }
        }
        AbstractC6735a<?, Float> abstractC6735a = this.f24887m;
        this.f24883i.setPathEffect(new DashPathEffect(this.f24882h, abstractC6735a == null ? 0.0f : abstractC6735a.mo28610h().floatValue()));
        if (C5724e.m25749h()) {
            C5724e.m25744c("StrokeContent#applyDashPattern");
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0123  */
    /* JADX INFO: renamed from: j */
    public final void m27553j(Canvas canvas, b bVar) {
        float f10;
        if (C5724e.m25749h()) {
            C5724e.m25743b("StrokeContent#applyTrimPath");
        }
        if (bVar.f24892b == null) {
            if (C5724e.m25749h()) {
                C5724e.m25744c("StrokeContent#applyTrimPath");
                return;
            }
            return;
        }
        this.f24876b.reset();
        for (int size = bVar.f24891a.size() - 1; size >= 0; size--) {
            this.f24876b.addPath(((InterfaceC6440m) bVar.f24891a.get(size)).mo27564x());
        }
        float fFloatValue = bVar.f24892b.m27591j().mo28610h().floatValue() / 100.0f;
        float fFloatValue2 = bVar.f24892b.m27589e().mo28610h().floatValue() / 100.0f;
        float fFloatValue3 = bVar.f24892b.m27590h().mo28610h().floatValue() / 360.0f;
        if (fFloatValue < 0.01f && fFloatValue2 > 0.99f) {
            canvas.drawPath(this.f24876b, this.f24883i);
            if (C5724e.m25749h()) {
                C5724e.m25744c("StrokeContent#applyTrimPath");
                return;
            }
            return;
        }
        this.f24875a.setPath(this.f24876b, false);
        float length = this.f24875a.getLength();
        while (this.f24875a.nextContour()) {
            length += this.f24875a.getLength();
        }
        float f11 = fFloatValue3 * length;
        float f12 = (fFloatValue * length) + f11;
        float fMin = Math.min((fFloatValue2 * length) + f11, (f12 + length) - 1.0f);
        float f13 = 0.0f;
        for (int size2 = bVar.f24891a.size() - 1; size2 >= 0; size2--) {
            this.f24877c.set(((InterfaceC6440m) bVar.f24891a.get(size2)).mo27564x());
            this.f24875a.setPath(this.f24877c, false);
            float length2 = this.f24875a.getLength();
            if (fMin > length) {
                float f14 = fMin - length;
                if (f14 >= f13 + length2 || f13 >= f14) {
                    f10 = f13 + length2;
                    if (f10 < f12 && f13 <= fMin) {
                        if (f10 > fMin || f12 >= f13) {
                            C11204m.m44115a(this.f24877c, f12 < f13 ? 0.0f : (f12 - f13) / length2, fMin > f10 ? 1.0f : (fMin - f13) / length2, 0.0f);
                            canvas.drawPath(this.f24877c, this.f24883i);
                        } else {
                            canvas.drawPath(this.f24877c, this.f24883i);
                        }
                    }
                } else {
                    C11204m.m44115a(this.f24877c, f12 > length ? (f12 - length) / length2 : 0.0f, Math.min(f14 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.f24877c, this.f24883i);
                }
            } else {
                f10 = f13 + length2;
                if (f10 < f12) {
                }
            }
            f13 += length2;
        }
        if (C5724e.m25749h()) {
            C5724e.m25744c("StrokeContent#applyTrimPath");
        }
    }
}
