package p191i7;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;
import p151g7.C5731h0;
import p151g7.InterfaceC5745o0;
import p212j7.AbstractC6735a;
import p212j7.C6738d;
import p289m7.C7894e;
import p327o7.C9112l;
import p327o7.C9120t;
import p360p7.AbstractC9967b;
import p454t7.C11201j;
import p472u7.C11672c;

/* JADX INFO: renamed from: i7.o */
/* JADX INFO: loaded from: classes3.dex */
public class C6442o implements AbstractC6735a.b, InterfaceC6438k, InterfaceC6440m {

    /* JADX INFO: renamed from: c */
    public final String f24985c;

    /* JADX INFO: renamed from: d */
    public final boolean f24986d;

    /* JADX INFO: renamed from: e */
    public final C5731h0 f24987e;

    /* JADX INFO: renamed from: f */
    public final AbstractC6735a<?, PointF> f24988f;

    /* JADX INFO: renamed from: g */
    public final AbstractC6735a<?, PointF> f24989g;

    /* JADX INFO: renamed from: h */
    public final AbstractC6735a<?, Float> f24990h;

    /* JADX INFO: renamed from: k */
    public boolean f24993k;

    /* JADX INFO: renamed from: a */
    public final Path f24983a = new Path();

    /* JADX INFO: renamed from: b */
    public final RectF f24984b = new RectF();

    /* JADX INFO: renamed from: i */
    public final C6429b f24991i = new C6429b();

    /* JADX INFO: renamed from: j */
    public AbstractC6735a<Float, Float> f24992j = null;

    public C6442o(C5731h0 c5731h0, AbstractC9967b abstractC9967b, C9112l c9112l) {
        this.f24985c = c9112l.m37342c();
        this.f24986d = c9112l.m37345f();
        this.f24987e = c5731h0;
        AbstractC6735a<PointF, PointF> abstractC6735aMo35562a = c9112l.m37343d().mo35562a();
        this.f24988f = abstractC6735aMo35562a;
        AbstractC6735a<PointF, PointF> abstractC6735aMo35562a2 = c9112l.m37344e().mo35562a();
        this.f24989g = abstractC6735aMo35562a2;
        C6738d c6738dMo35562a = c9112l.m37341b().mo35562a();
        this.f24990h = c6738dMo35562a;
        abstractC9967b.m39809j(abstractC6735aMo35562a);
        abstractC9967b.m39809j(abstractC6735aMo35562a2);
        abstractC9967b.m39809j(c6738dMo35562a);
        abstractC6735aMo35562a.m28603a(this);
        abstractC6735aMo35562a2.m28603a(this);
        c6738dMo35562a.m28603a(this);
    }

    /* JADX INFO: renamed from: h */
    private void m27580h() {
        this.f24993k = false;
        this.f24987e.invalidateSelf();
    }

    @Override // p212j7.AbstractC6735a.b
    /* JADX INFO: renamed from: a */
    public void mo27546a() {
        m27580h();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:18:0x0031 A[SYNTHETIC] */
    @Override // p191i7.InterfaceC6430c
    /* JADX INFO: renamed from: b */
    public void mo27547b(List<InterfaceC6430c> list, List<InterfaceC6430c> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            InterfaceC6430c interfaceC6430c = list.get(i10);
            if (interfaceC6430c instanceof C6448u) {
                C6448u c6448u = (C6448u) interfaceC6430c;
                if (c6448u.m27592k() == C9120t.a.SIMULTANEOUSLY) {
                    this.f24991i.m27556a(c6448u);
                    c6448u.m27588c(this);
                } else if (interfaceC6430c instanceof C6444q) {
                    this.f24992j = ((C6444q) interfaceC6430c).m27584h();
                }
            } else if (interfaceC6430c instanceof C6444q) {
                this.f24992j = ((C6444q) interfaceC6430c).m27584h();
            }
        }
    }

    @Override // p289m7.InterfaceC7895f
    /* JADX INFO: renamed from: c */
    public void mo27548c(C7894e c7894e, int i10, List<C7894e> list, C7894e c7894e2) {
        C11201j.m44096k(c7894e, i10, list, c7894e2, this);
    }

    @Override // p289m7.InterfaceC7895f
    /* JADX INFO: renamed from: e */
    public <T> void mo27550e(T t8, C11672c<T> c11672c) {
        if (t8 == InterfaceC5745o0.f22728l) {
            this.f24989g.m28617o(c11672c);
        } else if (t8 == InterfaceC5745o0.f22730n) {
            this.f24988f.m28617o(c11672c);
        } else if (t8 == InterfaceC5745o0.f22729m) {
            this.f24990h.m28617o(c11672c);
        }
    }

    @Override // p191i7.InterfaceC6430c
    public String getName() {
        return this.f24985c;
    }

    @Override // p191i7.InterfaceC6440m
    /* JADX INFO: renamed from: x */
    public Path mo27564x() {
        AbstractC6735a<Float, Float> abstractC6735a;
        if (this.f24993k) {
            return this.f24983a;
        }
        this.f24983a.reset();
        if (this.f24986d) {
            this.f24993k = true;
            return this.f24983a;
        }
        PointF pointFMo28610h = this.f24989g.mo28610h();
        float f10 = pointFMo28610h.x / 2.0f;
        float f11 = pointFMo28610h.y / 2.0f;
        AbstractC6735a<?, Float> abstractC6735a2 = this.f24990h;
        float fM28635r = abstractC6735a2 == null ? 0.0f : ((C6738d) abstractC6735a2).m28635r();
        if (fM28635r == 0.0f && (abstractC6735a = this.f24992j) != null) {
            fM28635r = Math.min(abstractC6735a.mo28610h().floatValue(), Math.min(f10, f11));
        }
        float fMin = Math.min(f10, f11);
        if (fM28635r > fMin) {
            fM28635r = fMin;
        }
        PointF pointFMo28610h2 = this.f24988f.mo28610h();
        this.f24983a.moveTo(pointFMo28610h2.x + f10, (pointFMo28610h2.y - f11) + fM28635r);
        this.f24983a.lineTo(pointFMo28610h2.x + f10, (pointFMo28610h2.y + f11) - fM28635r);
        if (fM28635r > 0.0f) {
            RectF rectF = this.f24984b;
            float f12 = pointFMo28610h2.x;
            float f13 = fM28635r * 2.0f;
            float f14 = pointFMo28610h2.y;
            rectF.set((f12 + f10) - f13, (f14 + f11) - f13, f12 + f10, f14 + f11);
            this.f24983a.arcTo(this.f24984b, 0.0f, 90.0f, false);
        }
        this.f24983a.lineTo((pointFMo28610h2.x - f10) + fM28635r, pointFMo28610h2.y + f11);
        if (fM28635r > 0.0f) {
            RectF rectF2 = this.f24984b;
            float f15 = pointFMo28610h2.x;
            float f16 = pointFMo28610h2.y;
            float f17 = fM28635r * 2.0f;
            rectF2.set(f15 - f10, (f16 + f11) - f17, (f15 - f10) + f17, f16 + f11);
            this.f24983a.arcTo(this.f24984b, 90.0f, 90.0f, false);
        }
        this.f24983a.lineTo(pointFMo28610h2.x - f10, (pointFMo28610h2.y - f11) + fM28635r);
        if (fM28635r > 0.0f) {
            RectF rectF3 = this.f24984b;
            float f18 = pointFMo28610h2.x;
            float f19 = pointFMo28610h2.y;
            float f20 = fM28635r * 2.0f;
            rectF3.set(f18 - f10, f19 - f11, (f18 - f10) + f20, (f19 - f11) + f20);
            this.f24983a.arcTo(this.f24984b, 180.0f, 90.0f, false);
        }
        this.f24983a.lineTo((pointFMo28610h2.x + f10) - fM28635r, pointFMo28610h2.y - f11);
        if (fM28635r > 0.0f) {
            RectF rectF4 = this.f24984b;
            float f21 = pointFMo28610h2.x;
            float f22 = fM28635r * 2.0f;
            float f23 = pointFMo28610h2.y;
            rectF4.set((f21 + f10) - f22, f23 - f11, f21 + f10, (f23 - f11) + f22);
            this.f24983a.arcTo(this.f24984b, 270.0f, 90.0f, false);
        }
        this.f24983a.close();
        this.f24991i.m27557b(this.f24983a);
        this.f24993k = true;
        return this.f24983a;
    }
}
