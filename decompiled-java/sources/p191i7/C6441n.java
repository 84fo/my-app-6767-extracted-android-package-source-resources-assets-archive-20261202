package p191i7;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;
import p151g7.C5731h0;
import p151g7.InterfaceC5745o0;
import p212j7.AbstractC6735a;
import p212j7.C6738d;
import p289m7.C7894e;
import p327o7.C9111k;
import p327o7.C9120t;
import p360p7.AbstractC9967b;
import p454t7.C11201j;
import p472u7.C11672c;

/* JADX INFO: renamed from: i7.n */
/* JADX INFO: loaded from: classes3.dex */
public class C6441n implements InterfaceC6440m, AbstractC6735a.b, InterfaceC6438k {

    /* JADX INFO: renamed from: e */
    public final String f24968e;

    /* JADX INFO: renamed from: f */
    public final C5731h0 f24969f;

    /* JADX INFO: renamed from: g */
    public final C9111k.a f24970g;

    /* JADX INFO: renamed from: h */
    public final boolean f24971h;

    /* JADX INFO: renamed from: i */
    public final boolean f24972i;

    /* JADX INFO: renamed from: j */
    public final AbstractC6735a<?, Float> f24973j;

    /* JADX INFO: renamed from: k */
    public final AbstractC6735a<?, PointF> f24974k;

    /* JADX INFO: renamed from: l */
    public final AbstractC6735a<?, Float> f24975l;

    /* JADX INFO: renamed from: m */
    public final AbstractC6735a<?, Float> f24976m;

    /* JADX INFO: renamed from: n */
    public final AbstractC6735a<?, Float> f24977n;

    /* JADX INFO: renamed from: o */
    public final AbstractC6735a<?, Float> f24978o;

    /* JADX INFO: renamed from: p */
    public final AbstractC6735a<?, Float> f24979p;

    /* JADX INFO: renamed from: r */
    public boolean f24981r;

    /* JADX INFO: renamed from: a */
    public final Path f24964a = new Path();

    /* JADX INFO: renamed from: b */
    public final Path f24965b = new Path();

    /* JADX INFO: renamed from: c */
    public final PathMeasure f24966c = new PathMeasure();

    /* JADX INFO: renamed from: d */
    public final float[] f24967d = new float[2];

    /* JADX INFO: renamed from: q */
    public final C6429b f24980q = new C6429b();

    /* JADX INFO: renamed from: i7.n$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f24982a;

        static {
            int[] iArr = new int[C9111k.a.values().length];
            f24982a = iArr;
            try {
                iArr[C9111k.a.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24982a[C9111k.a.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C6441n(C5731h0 c5731h0, AbstractC9967b abstractC9967b, C9111k c9111k) {
        this.f24969f = c5731h0;
        this.f24968e = c9111k.m37330d();
        C9111k.a aVarM37336j = c9111k.m37336j();
        this.f24970g = aVarM37336j;
        this.f24971h = c9111k.m37337k();
        this.f24972i = c9111k.m37338l();
        C6738d c6738dMo35562a = c9111k.m37333g().mo35562a();
        this.f24973j = c6738dMo35562a;
        AbstractC6735a<PointF, PointF> abstractC6735aMo35562a = c9111k.m37334h().mo35562a();
        this.f24974k = abstractC6735aMo35562a;
        C6738d c6738dMo35562a2 = c9111k.m37335i().mo35562a();
        this.f24975l = c6738dMo35562a2;
        C6738d c6738dMo35562a3 = c9111k.m37331e().mo35562a();
        this.f24977n = c6738dMo35562a3;
        C6738d c6738dMo35562a4 = c9111k.m37332f().mo35562a();
        this.f24979p = c6738dMo35562a4;
        C9111k.a aVar = C9111k.a.STAR;
        if (aVarM37336j == aVar) {
            this.f24976m = c9111k.m37328b().mo35562a();
            this.f24978o = c9111k.m37329c().mo35562a();
        } else {
            this.f24976m = null;
            this.f24978o = null;
        }
        abstractC9967b.m39809j(c6738dMo35562a);
        abstractC9967b.m39809j(abstractC6735aMo35562a);
        abstractC9967b.m39809j(c6738dMo35562a2);
        abstractC9967b.m39809j(c6738dMo35562a3);
        abstractC9967b.m39809j(c6738dMo35562a4);
        if (aVarM37336j == aVar) {
            abstractC9967b.m39809j(this.f24976m);
            abstractC9967b.m39809j(this.f24978o);
        }
        c6738dMo35562a.m28603a(this);
        abstractC6735aMo35562a.m28603a(this);
        c6738dMo35562a2.m28603a(this);
        c6738dMo35562a3.m28603a(this);
        c6738dMo35562a4.m28603a(this);
        if (aVarM37336j == aVar) {
            this.f24976m.m28603a(this);
            this.f24978o.m28603a(this);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m27577k() {
        this.f24981r = false;
        this.f24969f.invalidateSelf();
    }

    @Override // p212j7.AbstractC6735a.b
    /* JADX INFO: renamed from: a */
    public void mo27546a() {
        m27577k();
    }

    @Override // p191i7.InterfaceC6430c
    /* JADX INFO: renamed from: b */
    public void mo27547b(List<InterfaceC6430c> list, List<InterfaceC6430c> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            InterfaceC6430c interfaceC6430c = list.get(i10);
            if (interfaceC6430c instanceof C6448u) {
                C6448u c6448u = (C6448u) interfaceC6430c;
                if (c6448u.m27592k() == C9120t.a.SIMULTANEOUSLY) {
                    this.f24980q.m27556a(c6448u);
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
        AbstractC6735a<?, Float> abstractC6735a;
        AbstractC6735a<?, Float> abstractC6735a2;
        if (t8 == InterfaceC5745o0.f22739w) {
            this.f24973j.m28617o(c11672c);
            return;
        }
        if (t8 == InterfaceC5745o0.f22740x) {
            this.f24975l.m28617o(c11672c);
            return;
        }
        if (t8 == InterfaceC5745o0.f22730n) {
            this.f24974k.m28617o(c11672c);
            return;
        }
        if (t8 == InterfaceC5745o0.f22741y && (abstractC6735a2 = this.f24976m) != null) {
            abstractC6735a2.m28617o(c11672c);
            return;
        }
        if (t8 == InterfaceC5745o0.f22742z) {
            this.f24977n.m28617o(c11672c);
            return;
        }
        if (t8 == InterfaceC5745o0.f22701A && (abstractC6735a = this.f24978o) != null) {
            abstractC6735a.m28617o(c11672c);
        } else if (t8 == InterfaceC5745o0.f22702B) {
            this.f24979p.m28617o(c11672c);
        }
    }

    @Override // p191i7.InterfaceC6430c
    public String getName() {
        return this.f24968e;
    }

    /* JADX INFO: renamed from: h */
    public final void m27578h() {
        double d10;
        float f10;
        float f11;
        float f12;
        int iFloor = (int) Math.floor(this.f24973j.mo28610h().floatValue());
        AbstractC6735a<?, Float> abstractC6735a = this.f24975l;
        double radians = Math.toRadians((abstractC6735a == null ? 0.0d : abstractC6735a.mo28610h().floatValue()) - 90.0d);
        double d11 = iFloor;
        float fFloatValue = this.f24979p.mo28610h().floatValue() / 100.0f;
        float fFloatValue2 = this.f24977n.mo28610h().floatValue();
        double d12 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d12);
        float fSin = (float) (Math.sin(radians) * d12);
        this.f24964a.moveTo(fCos, fSin);
        double d13 = (float) (6.283185307179586d / d11);
        double dCeil = Math.ceil(d11);
        double d14 = radians + d13;
        int i10 = 0;
        while (true) {
            double d15 = i10;
            if (d15 >= dCeil) {
                PointF pointFMo28610h = this.f24974k.mo28610h();
                this.f24964a.offset(pointFMo28610h.x, pointFMo28610h.y);
                this.f24964a.close();
                return;
            }
            float fCos2 = (float) (d12 * Math.cos(d14));
            float fSin2 = (float) (Math.sin(d14) * d12);
            if (fFloatValue != 0.0f) {
                d10 = dCeil;
                f10 = fFloatValue;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan3 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f13 = fFloatValue2 * f10 * 0.25f;
                float f14 = f13 * fCos3;
                float f15 = f13 * fSin3;
                float fCos4 = ((float) Math.cos(dAtan3)) * f13;
                float fSin4 = f13 * ((float) Math.sin(dAtan3));
                if (d15 == d10 - 1.0d) {
                    this.f24965b.reset();
                    this.f24965b.moveTo(fCos, fSin);
                    float f16 = fCos - f14;
                    float f17 = fSin - f15;
                    float f18 = fCos2 + fCos4;
                    float f19 = fSin2 + fSin4;
                    f11 = fCos2;
                    f12 = fSin2;
                    this.f24965b.cubicTo(f16, f17, f18, f19, f11, f12);
                    this.f24966c.setPath(this.f24965b, false);
                    PathMeasure pathMeasure = this.f24966c;
                    pathMeasure.getPosTan(pathMeasure.getLength() * 0.9999f, this.f24967d, null);
                    Path path = this.f24964a;
                    float[] fArr = this.f24967d;
                    path.cubicTo(f16, f17, f18, f19, fArr[0], fArr[1]);
                } else {
                    f11 = fCos2;
                    f12 = fSin2;
                    this.f24964a.cubicTo(fCos - f14, fSin - f15, f11 + fCos4, f12 + fSin4, f11, f12);
                }
                fCos = f11;
                fSin = f12;
            } else {
                fCos = fCos2;
                fSin = fSin2;
                d10 = dCeil;
                f10 = fFloatValue;
                if (d15 != d10 - 1.0d) {
                    this.f24964a.lineTo(fCos, fSin);
                }
                i10++;
                dCeil = d10;
                fFloatValue = f10;
            }
            d14 += d13;
            i10++;
            dCeil = d10;
            fFloatValue = f10;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m27579j() {
        float f10;
        float f11;
        float fCos;
        float fSin;
        float f12;
        double d10;
        float f13;
        float f14;
        float f15;
        float fFloatValue = this.f24973j.mo28610h().floatValue();
        AbstractC6735a<?, Float> abstractC6735a = this.f24975l;
        double radians = Math.toRadians((abstractC6735a == null ? 0.0d : abstractC6735a.mo28610h().floatValue()) - 90.0d);
        double d11 = fFloatValue;
        float f16 = (float) (6.283185307179586d / d11);
        if (this.f24972i) {
            f16 *= -1.0f;
        }
        float f17 = f16 / 2.0f;
        float f18 = fFloatValue - ((int) fFloatValue);
        if (f18 != 0.0f) {
            radians += (double) ((1.0f - f18) * f17);
        }
        float fFloatValue2 = this.f24977n.mo28610h().floatValue();
        float fFloatValue3 = this.f24976m.mo28610h().floatValue();
        AbstractC6735a<?, Float> abstractC6735a2 = this.f24978o;
        float fFloatValue4 = abstractC6735a2 != null ? abstractC6735a2.mo28610h().floatValue() / 100.0f : 0.0f;
        AbstractC6735a<?, Float> abstractC6735a3 = this.f24979p;
        float fFloatValue5 = abstractC6735a3 != null ? abstractC6735a3.mo28610h().floatValue() / 100.0f : 0.0f;
        if (f18 != 0.0f) {
            f13 = ((fFloatValue2 - fFloatValue3) * f18) + fFloatValue3;
            f11 = 0.0f;
            double d12 = f13;
            f10 = 2.0f;
            float fCos2 = (float) (d12 * Math.cos(radians));
            fSin = (float) (d12 * Math.sin(radians));
            this.f24964a.moveTo(fCos2, fSin);
            d10 = radians + ((double) ((f16 * f18) / 2.0f));
            fCos = fCos2;
            f12 = f17;
        } else {
            f10 = 2.0f;
            f11 = 0.0f;
            double d13 = fFloatValue2;
            fCos = (float) (Math.cos(radians) * d13);
            fSin = (float) (d13 * Math.sin(radians));
            this.f24964a.moveTo(fCos, fSin);
            f12 = f17;
            d10 = radians + ((double) f12);
            f13 = 0.0f;
        }
        double dCeil = Math.ceil(d11) * 2.0d;
        int i10 = 0;
        boolean z10 = false;
        double d14 = d10;
        float f19 = fSin;
        float f20 = fCos;
        double d15 = d14;
        while (true) {
            double d16 = i10;
            if (d16 >= dCeil) {
                PointF pointFMo28610h = this.f24974k.mo28610h();
                this.f24964a.offset(pointFMo28610h.x, pointFMo28610h.y);
                this.f24964a.close();
                return;
            }
            float f21 = z10 ? fFloatValue2 : fFloatValue3;
            float f22 = (f13 == f11 || d16 != dCeil - 2.0d) ? f12 : (f16 * f18) / f10;
            double d17 = (f13 == f11 || d16 != dCeil - 1.0d) ? f21 : f13;
            float fCos3 = (float) (d17 * Math.cos(d15));
            float f23 = f16;
            float fSin2 = (float) (d17 * Math.sin(d15));
            if (fFloatValue4 == f11 && fFloatValue5 == f11) {
                this.f24964a.lineTo(fCos3, fSin2);
                f15 = fCos3;
                f14 = fSin2;
            } else {
                double dAtan2 = (float) (Math.atan2(f19, f20) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                float f24 = f20;
                float f25 = f19;
                f14 = fSin2;
                double dAtan3 = (float) (Math.atan2(fSin2, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan3);
                float fSin4 = (float) Math.sin(dAtan3);
                float f26 = z10 ? fFloatValue4 : fFloatValue5;
                float f27 = z10 ? fFloatValue5 : fFloatValue4;
                float f28 = (z10 ? fFloatValue3 : fFloatValue2) * f26 * 0.47829f;
                float f29 = fCos4 * f28;
                float f30 = f28 * fSin3;
                float f31 = (z10 ? fFloatValue2 : fFloatValue3) * f27 * 0.47829f;
                float f32 = fCos5 * f31;
                float f33 = f31 * fSin4;
                if (f18 != 0.0f) {
                    if (i10 == 0) {
                        f29 *= f18;
                        f30 *= f18;
                    } else if (d16 == dCeil - 1.0d) {
                        f32 *= f18;
                        f33 *= f18;
                    }
                }
                f15 = fCos3;
                this.f24964a.cubicTo(f24 - f29, f25 - f30, fCos3 + f32, f14 + f33, f15, f14);
            }
            d15 += (double) f22;
            z10 = !z10;
            i10++;
            f12 = f12;
            f20 = f15;
            f19 = f14;
            f16 = f23;
        }
    }

    @Override // p191i7.InterfaceC6440m
    /* JADX INFO: renamed from: x */
    public Path mo27564x() {
        if (this.f24981r) {
            return this.f24964a;
        }
        this.f24964a.reset();
        if (this.f24971h) {
            this.f24981r = true;
            return this.f24964a;
        }
        int i10 = a.f24982a[this.f24970g.ordinal()];
        if (i10 == 1) {
            m27579j();
        } else if (i10 == 2) {
            m27578h();
        }
        this.f24964a.close();
        this.f24980q.m27557b(this.f24964a);
        this.f24981r = true;
        return this.f24964a;
    }
}
