package p191i7;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import p151g7.C5724e;
import p151g7.C5731h0;
import p151g7.C5732i;
import p151g7.InterfaceC5745o0;
import p166h7.C6138a;
import p212j7.AbstractC6735a;
import p212j7.C6738d;
import p212j7.C6751q;
import p289m7.C7894e;
import p327o7.C9104d;
import p327o7.C9105e;
import p327o7.EnumC9107g;
import p360p7.AbstractC9967b;
import p454t7.C11193b;
import p454t7.C11201j;
import p472u7.C11672c;
import p519w1.C12402g;

/* JADX INFO: renamed from: i7.h */
/* JADX INFO: loaded from: classes3.dex */
public class C6435h implements InterfaceC6432e, AbstractC6735a.b, InterfaceC6438k {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final String f24926a;

    /* JADX INFO: renamed from: b */
    public final boolean f24927b;

    /* JADX INFO: renamed from: c */
    public final AbstractC9967b f24928c;

    /* JADX INFO: renamed from: d */
    public final C12402g<LinearGradient> f24929d = new C12402g<>();

    /* JADX INFO: renamed from: e */
    public final C12402g<RadialGradient> f24930e = new C12402g<>();

    /* JADX INFO: renamed from: f */
    public final Path f24931f;

    /* JADX INFO: renamed from: g */
    public final Paint f24932g;

    /* JADX INFO: renamed from: h */
    public final RectF f24933h;

    /* JADX INFO: renamed from: i */
    public final List<InterfaceC6440m> f24934i;

    /* JADX INFO: renamed from: j */
    public final EnumC9107g f24935j;

    /* JADX INFO: renamed from: k */
    public final AbstractC6735a<C9104d, C9104d> f24936k;

    /* JADX INFO: renamed from: l */
    public final AbstractC6735a<Integer, Integer> f24937l;

    /* JADX INFO: renamed from: m */
    public final AbstractC6735a<PointF, PointF> f24938m;

    /* JADX INFO: renamed from: n */
    public final AbstractC6735a<PointF, PointF> f24939n;

    /* JADX INFO: renamed from: o */
    public AbstractC6735a<ColorFilter, ColorFilter> f24940o;

    /* JADX INFO: renamed from: p */
    public C6751q f24941p;

    /* JADX INFO: renamed from: q */
    public final C5731h0 f24942q;

    /* JADX INFO: renamed from: r */
    public final int f24943r;

    /* JADX INFO: renamed from: s */
    public AbstractC6735a<Float, Float> f24944s;

    /* JADX INFO: renamed from: t */
    public float f24945t;

    public C6435h(C5731h0 c5731h0, C5732i c5732i, AbstractC9967b abstractC9967b, C9105e c9105e) {
        Path path = new Path();
        this.f24931f = path;
        this.f24932g = new C6138a(1);
        this.f24933h = new RectF();
        this.f24934i = new ArrayList();
        this.f24945t = 0.0f;
        this.f24928c = abstractC9967b;
        this.f24926a = c9105e.m37298f();
        this.f24927b = c9105e.m37301i();
        this.f24942q = c5731h0;
        this.f24935j = c9105e.m37297e();
        path.setFillType(c9105e.m37295c());
        this.f24943r = (int) (c5732i.m25858d() / 32.0f);
        AbstractC6735a<C9104d, C9104d> abstractC6735aMo35562a = c9105e.m37296d().mo35562a();
        this.f24936k = abstractC6735aMo35562a;
        abstractC6735aMo35562a.m28603a(this);
        abstractC9967b.m39809j(abstractC6735aMo35562a);
        AbstractC6735a<Integer, Integer> abstractC6735aMo35562a2 = c9105e.m37299g().mo35562a();
        this.f24937l = abstractC6735aMo35562a2;
        abstractC6735aMo35562a2.m28603a(this);
        abstractC9967b.m39809j(abstractC6735aMo35562a2);
        AbstractC6735a<PointF, PointF> abstractC6735aMo35562a3 = c9105e.m37300h().mo35562a();
        this.f24938m = abstractC6735aMo35562a3;
        abstractC6735aMo35562a3.m28603a(this);
        abstractC9967b.m39809j(abstractC6735aMo35562a3);
        AbstractC6735a<PointF, PointF> abstractC6735aMo35562a4 = c9105e.m37294b().mo35562a();
        this.f24939n = abstractC6735aMo35562a4;
        abstractC6735aMo35562a4.m28603a(this);
        abstractC9967b.m39809j(abstractC6735aMo35562a4);
        if (abstractC9967b.mo39822y() != null) {
            C6738d c6738dMo35562a = abstractC9967b.mo39822y().m37281a().mo35562a();
            this.f24944s = c6738dMo35562a;
            c6738dMo35562a.m28603a(this);
            abstractC9967b.m39809j(this.f24944s);
        }
    }

    /* JADX INFO: renamed from: h */
    private int[] m27566h(int[] iArr) {
        C6751q c6751q = this.f24941p;
        if (c6751q != null) {
            Integer[] numArr = (Integer[]) c6751q.mo28610h();
            int i10 = 0;
            if (iArr.length == numArr.length) {
                while (i10 < iArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i10 < numArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: j */
    private int m27567j() {
        int iRound = Math.round(this.f24938m.m28608f() * this.f24943r);
        int iRound2 = Math.round(this.f24939n.m28608f() * this.f24943r);
        int iRound3 = Math.round(this.f24936k.m28608f() * this.f24943r);
        int i10 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }

    /* JADX INFO: renamed from: k */
    private LinearGradient m27568k() {
        float[] fArr;
        int[] iArr;
        long jM27567j = m27567j();
        LinearGradient linearGradientM47881e = this.f24929d.m47881e(jM27567j);
        if (linearGradientM47881e != null) {
            return linearGradientM47881e;
        }
        PointF pointFMo28610h = this.f24938m.mo28610h();
        PointF pointFMo28610h2 = this.f24939n.mo28610h();
        C9104d c9104dMo28610h = this.f24936k.mo28610h();
        int[] iArrM27566h = m27566h(c9104dMo28610h.m37290d());
        float[] fArrM37291e = c9104dMo28610h.m37291e();
        if (iArrM27566h.length < 2) {
            iArr = new int[]{iArrM27566h[0], iArrM27566h[0]};
            fArr = new float[]{0.0f, 1.0f};
        } else {
            fArr = fArrM37291e;
            iArr = iArrM27566h;
        }
        LinearGradient linearGradient = new LinearGradient(pointFMo28610h.x, pointFMo28610h.y, pointFMo28610h2.x, pointFMo28610h2.y, iArr, fArr, Shader.TileMode.CLAMP);
        this.f24929d.m47884k(jM27567j, linearGradient);
        return linearGradient;
    }

    /* JADX INFO: renamed from: l */
    private RadialGradient m27569l() {
        float[] fArr;
        int[] iArr;
        long jM27567j = m27567j();
        RadialGradient radialGradientM47881e = this.f24930e.m47881e(jM27567j);
        if (radialGradientM47881e != null) {
            return radialGradientM47881e;
        }
        PointF pointFMo28610h = this.f24938m.mo28610h();
        PointF pointFMo28610h2 = this.f24939n.mo28610h();
        C9104d c9104dMo28610h = this.f24936k.mo28610h();
        int[] iArrM27566h = m27566h(c9104dMo28610h.m37290d());
        float[] fArrM37291e = c9104dMo28610h.m37291e();
        if (iArrM27566h.length < 2) {
            iArr = new int[]{iArrM27566h[0], iArrM27566h[0]};
            fArr = new float[]{0.0f, 1.0f};
        } else {
            fArr = fArrM37291e;
            iArr = iArrM27566h;
        }
        float f10 = pointFMo28610h.x;
        float f11 = pointFMo28610h.y;
        float fHypot = (float) Math.hypot(pointFMo28610h2.x - f10, pointFMo28610h2.y - f11);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient = new RadialGradient(f10, f11, fHypot, iArr, fArr, Shader.TileMode.CLAMP);
        this.f24930e.m47884k(jM27567j, radialGradient);
        return radialGradient;
    }

    @Override // p212j7.AbstractC6735a.b
    /* JADX INFO: renamed from: a */
    public void mo27546a() {
        this.f24942q.invalidateSelf();
    }

    @Override // p191i7.InterfaceC6430c
    /* JADX INFO: renamed from: b */
    public void mo27547b(List<InterfaceC6430c> list, List<InterfaceC6430c> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            InterfaceC6430c interfaceC6430c = list2.get(i10);
            if (interfaceC6430c instanceof InterfaceC6440m) {
                this.f24934i.add((InterfaceC6440m) interfaceC6430c);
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
        if (this.f24927b) {
            return;
        }
        if (C5724e.m25749h()) {
            C5724e.m25743b("GradientFillContent#draw");
        }
        this.f24931f.reset();
        for (int i11 = 0; i11 < this.f24934i.size(); i11++) {
            this.f24931f.addPath(this.f24934i.get(i11).mo27564x(), matrix);
        }
        this.f24931f.computeBounds(this.f24933h, false);
        Shader shaderM27568k = this.f24935j == EnumC9107g.LINEAR ? m27568k() : m27569l();
        shaderM27568k.setLocalMatrix(matrix);
        this.f24932g.setShader(shaderM27568k);
        AbstractC6735a<ColorFilter, ColorFilter> abstractC6735a = this.f24940o;
        if (abstractC6735a != null) {
            this.f24932g.setColorFilter(abstractC6735a.mo28610h());
        }
        AbstractC6735a<Float, Float> abstractC6735a2 = this.f24944s;
        if (abstractC6735a2 != null) {
            float fFloatValue = abstractC6735a2.mo28610h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f24932g.setMaskFilter(null);
            } else if (fFloatValue != this.f24945t) {
                this.f24932g.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f24945t = fFloatValue;
        }
        float fIntValue = this.f24937l.mo28610h().intValue() / 100.0f;
        this.f24932g.setAlpha(C11201j.m44088c((int) (i10 * fIntValue), 0, 255));
        if (c11193b != null) {
            c11193b.m44041c((int) (fIntValue * 255.0f), this.f24932g);
        }
        canvas.drawPath(this.f24931f, this.f24932g);
        if (C5724e.m25749h()) {
            C5724e.m25744c("GradientFillContent#draw");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p289m7.InterfaceC7895f
    /* JADX INFO: renamed from: e */
    public <T> void mo27550e(T t8, C11672c<T> c11672c) {
        if (t8 == InterfaceC5745o0.f22720d) {
            this.f24937l.m28617o(c11672c);
            return;
        }
        if (t8 == InterfaceC5745o0.f22711K) {
            AbstractC6735a<ColorFilter, ColorFilter> abstractC6735a = this.f24940o;
            if (abstractC6735a != null) {
                this.f24928c.m39801I(abstractC6735a);
            }
            if (c11672c == null) {
                this.f24940o = null;
                return;
            }
            C6751q c6751q = new C6751q(c11672c);
            this.f24940o = c6751q;
            c6751q.m28603a(this);
            this.f24928c.m39809j(this.f24940o);
            return;
        }
        if (t8 != InterfaceC5745o0.f22712L) {
            if (t8 == InterfaceC5745o0.f22726j) {
                AbstractC6735a<Float, Float> abstractC6735a2 = this.f24944s;
                if (abstractC6735a2 != null) {
                    abstractC6735a2.m28617o(c11672c);
                    return;
                }
                C6751q c6751q2 = new C6751q(c11672c);
                this.f24944s = c6751q2;
                c6751q2.m28603a(this);
                this.f24928c.m39809j(this.f24944s);
                return;
            }
            return;
        }
        C6751q c6751q3 = this.f24941p;
        if (c6751q3 != null) {
            this.f24928c.m39801I(c6751q3);
        }
        if (c11672c == null) {
            this.f24941p = null;
            return;
        }
        this.f24929d.m47878a();
        this.f24930e.m47878a();
        C6751q c6751q4 = new C6751q(c11672c);
        this.f24941p = c6751q4;
        c6751q4.m28603a(this);
        this.f24928c.m39809j(this.f24941p);
    }

    @Override // p191i7.InterfaceC6432e
    /* JADX INFO: renamed from: g */
    public void mo27551g(RectF rectF, Matrix matrix, boolean z10) {
        this.f24931f.reset();
        for (int i10 = 0; i10 < this.f24934i.size(); i10++) {
            this.f24931f.addPath(this.f24934i.get(i10).mo27564x(), matrix);
        }
        this.f24931f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p191i7.InterfaceC6430c
    public String getName() {
        return this.f24926a;
    }
}
