package p191i7;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;
import p151g7.C5731h0;
import p151g7.InterfaceC5745o0;
import p212j7.AbstractC6735a;
import p289m7.C7894e;
import p327o7.C9102b;
import p327o7.C9120t;
import p360p7.AbstractC9967b;
import p454t7.C11201j;
import p472u7.C11672c;

/* JADX INFO: renamed from: i7.f */
/* JADX INFO: loaded from: classes3.dex */
public class C6433f implements InterfaceC6440m, AbstractC6735a.b, InterfaceC6438k {

    /* JADX INFO: renamed from: b */
    public final String f24907b;

    /* JADX INFO: renamed from: c */
    public final C5731h0 f24908c;

    /* JADX INFO: renamed from: d */
    public final AbstractC6735a<?, PointF> f24909d;

    /* JADX INFO: renamed from: e */
    public final AbstractC6735a<?, PointF> f24910e;

    /* JADX INFO: renamed from: f */
    public final C9102b f24911f;

    /* JADX INFO: renamed from: h */
    public boolean f24913h;

    /* JADX INFO: renamed from: a */
    public final Path f24906a = new Path();

    /* JADX INFO: renamed from: g */
    public final C6429b f24912g = new C6429b();

    public C6433f(C5731h0 c5731h0, AbstractC9967b abstractC9967b, C9102b c9102b) {
        this.f24907b = c9102b.m37282b();
        this.f24908c = c5731h0;
        AbstractC6735a<PointF, PointF> abstractC6735aMo35562a = c9102b.m37284d().mo35562a();
        this.f24909d = abstractC6735aMo35562a;
        AbstractC6735a<PointF, PointF> abstractC6735aMo35562a2 = c9102b.m37283c().mo35562a();
        this.f24910e = abstractC6735aMo35562a2;
        this.f24911f = c9102b;
        abstractC9967b.m39809j(abstractC6735aMo35562a);
        abstractC9967b.m39809j(abstractC6735aMo35562a2);
        abstractC6735aMo35562a.m28603a(this);
        abstractC6735aMo35562a2.m28603a(this);
    }

    @Override // p212j7.AbstractC6735a.b
    /* JADX INFO: renamed from: a */
    public void mo27546a() {
        m27565h();
    }

    @Override // p191i7.InterfaceC6430c
    /* JADX INFO: renamed from: b */
    public void mo27547b(List<InterfaceC6430c> list, List<InterfaceC6430c> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            InterfaceC6430c interfaceC6430c = list.get(i10);
            if (interfaceC6430c instanceof C6448u) {
                C6448u c6448u = (C6448u) interfaceC6430c;
                if (c6448u.m27592k() == C9120t.a.SIMULTANEOUSLY) {
                    this.f24912g.m27556a(c6448u);
                    c6448u.m27588c(this);
                }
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
        if (t8 == InterfaceC5745o0.f22727k) {
            this.f24909d.m28617o(c11672c);
        } else if (t8 == InterfaceC5745o0.f22730n) {
            this.f24910e.m28617o(c11672c);
        }
    }

    @Override // p191i7.InterfaceC6430c
    public String getName() {
        return this.f24907b;
    }

    /* JADX INFO: renamed from: h */
    public final void m27565h() {
        this.f24913h = false;
        this.f24908c.invalidateSelf();
    }

    @Override // p191i7.InterfaceC6440m
    /* JADX INFO: renamed from: x */
    public Path mo27564x() {
        if (this.f24913h) {
            return this.f24906a;
        }
        this.f24906a.reset();
        if (this.f24911f.m37285e()) {
            this.f24913h = true;
            return this.f24906a;
        }
        PointF pointFMo28610h = this.f24909d.mo28610h();
        float f10 = pointFMo28610h.x / 2.0f;
        float f11 = pointFMo28610h.y / 2.0f;
        float f12 = f10 * 0.55228f;
        float f13 = 0.55228f * f11;
        this.f24906a.reset();
        if (this.f24911f.m37286f()) {
            float f14 = -f11;
            this.f24906a.moveTo(0.0f, f14);
            float f15 = 0.0f - f12;
            float f16 = -f10;
            float f17 = 0.0f - f13;
            this.f24906a.cubicTo(f15, f14, f16, f17, f16, 0.0f);
            float f18 = f13 + 0.0f;
            this.f24906a.cubicTo(f16, f18, f15, f11, 0.0f, f11);
            float f19 = f12 + 0.0f;
            this.f24906a.cubicTo(f19, f11, f10, f18, f10, 0.0f);
            this.f24906a.cubicTo(f10, f17, f19, f14, 0.0f, f14);
        } else {
            float f20 = -f11;
            this.f24906a.moveTo(0.0f, f20);
            float f21 = f12 + 0.0f;
            float f22 = 0.0f - f13;
            this.f24906a.cubicTo(f21, f20, f10, f22, f10, 0.0f);
            float f23 = f13 + 0.0f;
            this.f24906a.cubicTo(f10, f23, f21, f11, 0.0f, f11);
            float f24 = 0.0f - f12;
            float f25 = -f10;
            this.f24906a.cubicTo(f24, f11, f25, f23, f25, 0.0f);
            this.f24906a.cubicTo(f25, f22, f24, f20, 0.0f, f20);
        }
        PointF pointFMo28610h2 = this.f24910e.mo28610h();
        this.f24906a.offset(pointFMo28610h2.x, pointFMo28610h2.y);
        this.f24906a.close();
        this.f24912g.m27557b(this.f24906a);
        this.f24913h = true;
        return this.f24906a;
    }
}
