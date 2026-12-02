package p212j7;

import android.graphics.Color;
import android.graphics.Matrix;
import p360p7.AbstractC9967b;
import p411r7.C10612j;
import p454t7.C11193b;
import p472u7.C11671b;
import p472u7.C11672c;

/* JADX INFO: renamed from: j7.c */
/* JADX INFO: loaded from: classes3.dex */
public class C6737c implements AbstractC6735a.b {

    /* JADX INFO: renamed from: a */
    public final AbstractC9967b f26051a;

    /* JADX INFO: renamed from: b */
    public final AbstractC6735a.b f26052b;

    /* JADX INFO: renamed from: c */
    public final AbstractC6735a<Integer, Integer> f26053c;

    /* JADX INFO: renamed from: d */
    public final C6738d f26054d;

    /* JADX INFO: renamed from: e */
    public final C6738d f26055e;

    /* JADX INFO: renamed from: f */
    public final C6738d f26056f;

    /* JADX INFO: renamed from: g */
    public final C6738d f26057g;

    /* JADX INFO: renamed from: h */
    public Matrix f26058h;

    /* JADX INFO: renamed from: j7.c$a */
    public class a extends C11672c<Float> {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C11672c f26059d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C6737c f26060e;

        public a(C6737c c6737c, C11672c c11672c) {
            this.f26059d = c11672c;
            this.f26060e = c6737c;
        }

        @Override // p472u7.C11672c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Float mo9159a(C11671b<Float> c11671b) {
            Float f10 = (Float) this.f26059d.mo9159a(c11671b);
            if (f10 == null) {
                return null;
            }
            return Float.valueOf(f10.floatValue() * 2.55f);
        }
    }

    public C6737c(AbstractC6735a.b bVar, AbstractC9967b abstractC9967b, C10612j c10612j) {
        this.f26052b = bVar;
        this.f26051a = abstractC9967b;
        AbstractC6735a<Integer, Integer> abstractC6735aMo35562a = c10612j.m41958a().mo35562a();
        this.f26053c = abstractC6735aMo35562a;
        abstractC6735aMo35562a.m28603a(this);
        abstractC9967b.m39809j(abstractC6735aMo35562a);
        C6738d c6738dMo35562a = c10612j.m41961d().mo35562a();
        this.f26054d = c6738dMo35562a;
        c6738dMo35562a.m28603a(this);
        abstractC9967b.m39809j(c6738dMo35562a);
        C6738d c6738dMo35562a2 = c10612j.m41959b().mo35562a();
        this.f26055e = c6738dMo35562a2;
        c6738dMo35562a2.m28603a(this);
        abstractC9967b.m39809j(c6738dMo35562a2);
        C6738d c6738dMo35562a3 = c10612j.m41960c().mo35562a();
        this.f26056f = c6738dMo35562a3;
        c6738dMo35562a3.m28603a(this);
        abstractC9967b.m39809j(c6738dMo35562a3);
        C6738d c6738dMo35562a4 = c10612j.m41962e().mo35562a();
        this.f26057g = c6738dMo35562a4;
        c6738dMo35562a4.m28603a(this);
        abstractC9967b.m39809j(c6738dMo35562a4);
    }

    @Override // p212j7.AbstractC6735a.b
    /* JADX INFO: renamed from: a */
    public void mo27546a() {
        this.f26052b.mo27546a();
    }

    /* JADX INFO: renamed from: b */
    public C11193b m28628b(Matrix matrix, int i10) {
        float fM28635r = this.f26055e.m28635r() * 0.017453292f;
        float fFloatValue = this.f26056f.mo28610h().floatValue();
        double d10 = fM28635r;
        float fSin = ((float) Math.sin(d10)) * fFloatValue;
        float fCos = ((float) Math.cos(d10 + 3.141592653589793d)) * fFloatValue;
        float fFloatValue2 = this.f26057g.mo28610h().floatValue();
        int iIntValue = this.f26053c.mo28610h().intValue();
        C11193b c11193b = new C11193b(fFloatValue2 * 0.33f, fSin, fCos, Color.argb(Math.round((this.f26054d.mo28610h().floatValue() * i10) / 255.0f), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        c11193b.m44049k(matrix);
        if (this.f26058h == null) {
            this.f26058h = new Matrix();
        }
        this.f26051a.f37517x.m28664f().invert(this.f26058h);
        c11193b.m44049k(this.f26058h);
        return c11193b;
    }

    /* JADX INFO: renamed from: c */
    public void m28629c(C11672c<Integer> c11672c) {
        this.f26053c.m28617o(c11672c);
    }

    /* JADX INFO: renamed from: d */
    public void m28630d(C11672c<Float> c11672c) {
        this.f26055e.m28617o(c11672c);
    }

    /* JADX INFO: renamed from: e */
    public void m28631e(C11672c<Float> c11672c) {
        this.f26056f.m28617o(c11672c);
    }

    /* JADX INFO: renamed from: f */
    public void m28632f(C11672c<Float> c11672c) {
        if (c11672c == null) {
            this.f26054d.m28617o(null);
        } else {
            this.f26054d.m28617o(new a(this, c11672c));
        }
    }

    /* JADX INFO: renamed from: g */
    public void m28633g(C11672c<Float> c11672c) {
        this.f26057g.m28617o(c11672c);
    }
}
