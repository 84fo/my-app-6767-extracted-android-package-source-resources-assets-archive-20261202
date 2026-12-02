package p191i7;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import p151g7.C5724e;
import p151g7.C5731h0;
import p151g7.InterfaceC5745o0;
import p166h7.C6138a;
import p212j7.AbstractC6735a;
import p212j7.C6736b;
import p212j7.C6738d;
import p212j7.C6751q;
import p289m7.C7894e;
import p327o7.C9116p;
import p360p7.AbstractC9967b;
import p454t7.C11193b;
import p454t7.C11201j;
import p472u7.C11672c;

/* JADX INFO: renamed from: i7.g */
/* JADX INFO: loaded from: classes3.dex */
public class C6434g implements InterfaceC6432e, AbstractC6735a.b, InterfaceC6438k {

    /* JADX INFO: renamed from: a */
    public final Path f24914a;

    /* JADX INFO: renamed from: b */
    public final Paint f24915b;

    /* JADX INFO: renamed from: c */
    public final AbstractC9967b f24916c;

    /* JADX INFO: renamed from: d */
    public final String f24917d;

    /* JADX INFO: renamed from: e */
    public final boolean f24918e;

    /* JADX INFO: renamed from: f */
    public final List<InterfaceC6440m> f24919f;

    /* JADX INFO: renamed from: g */
    public final AbstractC6735a<Integer, Integer> f24920g;

    /* JADX INFO: renamed from: h */
    public final AbstractC6735a<Integer, Integer> f24921h;

    /* JADX INFO: renamed from: i */
    public AbstractC6735a<ColorFilter, ColorFilter> f24922i;

    /* JADX INFO: renamed from: j */
    public final C5731h0 f24923j;

    /* JADX INFO: renamed from: k */
    public AbstractC6735a<Float, Float> f24924k;

    /* JADX INFO: renamed from: l */
    public float f24925l;

    public C6434g(C5731h0 c5731h0, AbstractC9967b abstractC9967b, C9116p c9116p) {
        Path path = new Path();
        this.f24914a = path;
        this.f24915b = new C6138a(1);
        this.f24919f = new ArrayList();
        this.f24916c = abstractC9967b;
        this.f24917d = c9116p.m37361d();
        this.f24918e = c9116p.m37363f();
        this.f24923j = c5731h0;
        if (abstractC9967b.mo39822y() != null) {
            C6738d c6738dMo35562a = abstractC9967b.mo39822y().m37281a().mo35562a();
            this.f24924k = c6738dMo35562a;
            c6738dMo35562a.m28603a(this);
            abstractC9967b.m39809j(this.f24924k);
        }
        if (c9116p.m37359b() == null || c9116p.m37362e() == null) {
            this.f24920g = null;
            this.f24921h = null;
            return;
        }
        path.setFillType(c9116p.m37360c());
        AbstractC6735a<Integer, Integer> abstractC6735aMo35562a = c9116p.m37359b().mo35562a();
        this.f24920g = abstractC6735aMo35562a;
        abstractC6735aMo35562a.m28603a(this);
        abstractC9967b.m39809j(abstractC6735aMo35562a);
        AbstractC6735a<Integer, Integer> abstractC6735aMo35562a2 = c9116p.m37362e().mo35562a();
        this.f24921h = abstractC6735aMo35562a2;
        abstractC6735aMo35562a2.m28603a(this);
        abstractC9967b.m39809j(abstractC6735aMo35562a2);
    }

    @Override // p212j7.AbstractC6735a.b
    /* JADX INFO: renamed from: a */
    public void mo27546a() {
        this.f24923j.invalidateSelf();
    }

    @Override // p191i7.InterfaceC6430c
    /* JADX INFO: renamed from: b */
    public void mo27547b(List<InterfaceC6430c> list, List<InterfaceC6430c> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            InterfaceC6430c interfaceC6430c = list2.get(i10);
            if (interfaceC6430c instanceof InterfaceC6440m) {
                this.f24919f.add((InterfaceC6440m) interfaceC6430c);
            }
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
        if (this.f24918e) {
            return;
        }
        if (C5724e.m25749h()) {
            C5724e.m25743b("FillContent#draw");
        }
        int iM28625r = ((C6736b) this.f24920g).m28625r();
        float fIntValue = this.f24921h.mo28610h().intValue() / 100.0f;
        this.f24915b.setColor((C11201j.m44088c((int) (i10 * fIntValue), 0, 255) << 24) | (iM28625r & 16777215));
        AbstractC6735a<ColorFilter, ColorFilter> abstractC6735a = this.f24922i;
        if (abstractC6735a != null) {
            this.f24915b.setColorFilter(abstractC6735a.mo28610h());
        }
        AbstractC6735a<Float, Float> abstractC6735a2 = this.f24924k;
        if (abstractC6735a2 != null) {
            float fFloatValue = abstractC6735a2.mo28610h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f24915b.setMaskFilter(null);
            } else if (fFloatValue != this.f24925l) {
                this.f24915b.setMaskFilter(this.f24916c.m39823z(fFloatValue));
            }
            this.f24925l = fFloatValue;
        }
        if (c11193b != null) {
            c11193b.m44041c((int) (fIntValue * 255.0f), this.f24915b);
        } else {
            this.f24915b.clearShadowLayer();
        }
        this.f24914a.reset();
        for (int i11 = 0; i11 < this.f24919f.size(); i11++) {
            this.f24914a.addPath(this.f24919f.get(i11).mo27564x(), matrix);
        }
        canvas.drawPath(this.f24914a, this.f24915b);
        if (C5724e.m25749h()) {
            C5724e.m25744c("FillContent#draw");
        }
    }

    @Override // p289m7.InterfaceC7895f
    /* JADX INFO: renamed from: e */
    public <T> void mo27550e(T t8, C11672c<T> c11672c) {
        if (t8 == InterfaceC5745o0.f22717a) {
            this.f24920g.m28617o(c11672c);
            return;
        }
        if (t8 == InterfaceC5745o0.f22720d) {
            this.f24921h.m28617o(c11672c);
            return;
        }
        if (t8 == InterfaceC5745o0.f22711K) {
            AbstractC6735a<ColorFilter, ColorFilter> abstractC6735a = this.f24922i;
            if (abstractC6735a != null) {
                this.f24916c.m39801I(abstractC6735a);
            }
            if (c11672c == null) {
                this.f24922i = null;
                return;
            }
            C6751q c6751q = new C6751q(c11672c);
            this.f24922i = c6751q;
            c6751q.m28603a(this);
            this.f24916c.m39809j(this.f24922i);
            return;
        }
        if (t8 == InterfaceC5745o0.f22726j) {
            AbstractC6735a<Float, Float> abstractC6735a2 = this.f24924k;
            if (abstractC6735a2 != null) {
                abstractC6735a2.m28617o(c11672c);
                return;
            }
            C6751q c6751q2 = new C6751q(c11672c);
            this.f24924k = c6751q2;
            c6751q2.m28603a(this);
            this.f24916c.m39809j(this.f24924k);
        }
    }

    @Override // p191i7.InterfaceC6432e
    /* JADX INFO: renamed from: g */
    public void mo27551g(RectF rectF, Matrix matrix, boolean z10) {
        this.f24914a.reset();
        for (int i10 = 0; i10 < this.f24919f.size(); i10++) {
            this.f24914a.addPath(this.f24919f.get(i10).mo27564x(), matrix);
        }
        this.f24914a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p191i7.InterfaceC6430c
    public String getName() {
        return this.f24917d;
    }
}
