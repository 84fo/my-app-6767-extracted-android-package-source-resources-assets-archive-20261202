package p191i7;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import p151g7.C5731h0;
import p151g7.InterfaceC5745o0;
import p212j7.AbstractC6735a;
import p212j7.C6751q;
import p327o7.C9104d;
import p327o7.C9106f;
import p327o7.EnumC9107g;
import p360p7.AbstractC9967b;
import p454t7.C11193b;
import p472u7.C11672c;
import p519w1.C12402g;

/* JADX INFO: renamed from: i7.i */
/* JADX INFO: loaded from: classes3.dex */
public class C6436i extends AbstractC6428a {

    /* JADX INFO: renamed from: A */
    public C6751q f24946A;

    /* JADX INFO: renamed from: q */
    public final String f24947q;

    /* JADX INFO: renamed from: r */
    public final boolean f24948r;

    /* JADX INFO: renamed from: s */
    public final C12402g<LinearGradient> f24949s;

    /* JADX INFO: renamed from: t */
    public final C12402g<RadialGradient> f24950t;

    /* JADX INFO: renamed from: u */
    public final RectF f24951u;

    /* JADX INFO: renamed from: v */
    public final EnumC9107g f24952v;

    /* JADX INFO: renamed from: w */
    public final int f24953w;

    /* JADX INFO: renamed from: x */
    public final AbstractC6735a<C9104d, C9104d> f24954x;

    /* JADX INFO: renamed from: y */
    public final AbstractC6735a<PointF, PointF> f24955y;

    /* JADX INFO: renamed from: z */
    public final AbstractC6735a<PointF, PointF> f24956z;

    public C6436i(C5731h0 c5731h0, AbstractC9967b abstractC9967b, C9106f c9106f) {
        super(c5731h0, abstractC9967b, c9106f.m37302b().m37381b(), c9106f.m37307g().m37383b(), c9106f.m37309i(), c9106f.m37311k(), c9106f.m37313m(), c9106f.m37308h(), c9106f.m37303c());
        this.f24949s = new C12402g<>();
        this.f24950t = new C12402g<>();
        this.f24951u = new RectF();
        this.f24947q = c9106f.m37310j();
        this.f24952v = c9106f.m37306f();
        this.f24948r = c9106f.m37314n();
        this.f24953w = (int) (c5731h0.m25786J().m25858d() / 32.0f);
        AbstractC6735a<C9104d, C9104d> abstractC6735aMo35562a = c9106f.m37305e().mo35562a();
        this.f24954x = abstractC6735aMo35562a;
        abstractC6735aMo35562a.m28603a(this);
        abstractC9967b.m39809j(abstractC6735aMo35562a);
        AbstractC6735a<PointF, PointF> abstractC6735aMo35562a2 = c9106f.m37312l().mo35562a();
        this.f24955y = abstractC6735aMo35562a2;
        abstractC6735aMo35562a2.m28603a(this);
        abstractC9967b.m39809j(abstractC6735aMo35562a2);
        AbstractC6735a<PointF, PointF> abstractC6735aMo35562a3 = c9106f.m37304d().mo35562a();
        this.f24956z = abstractC6735aMo35562a3;
        abstractC6735aMo35562a3.m28603a(this);
        abstractC9967b.m39809j(abstractC6735aMo35562a3);
    }

    @Override // p191i7.AbstractC6428a, p191i7.InterfaceC6432e
    /* JADX INFO: renamed from: d */
    public void mo27549d(Canvas canvas, Matrix matrix, int i10, C11193b c11193b) {
        if (this.f24948r) {
            return;
        }
        mo27551g(this.f24951u, matrix, false);
        this.f24883i.setShader(this.f24952v == EnumC9107g.LINEAR ? m27572m() : m27573n());
        super.mo27549d(canvas, matrix, i10, c11193b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p191i7.AbstractC6428a, p289m7.InterfaceC7895f
    /* JADX INFO: renamed from: e */
    public <T> void mo27550e(T t8, C11672c<T> c11672c) {
        super.mo27550e(t8, c11672c);
        if (t8 == InterfaceC5745o0.f22712L) {
            C6751q c6751q = this.f24946A;
            if (c6751q != null) {
                this.f24880f.m39801I(c6751q);
            }
            if (c11672c == null) {
                this.f24946A = null;
                return;
            }
            C6751q c6751q2 = new C6751q(c11672c);
            this.f24946A = c6751q2;
            c6751q2.m28603a(this);
            this.f24880f.m39809j(this.f24946A);
        }
    }

    @Override // p191i7.InterfaceC6430c
    public String getName() {
        return this.f24947q;
    }

    /* JADX INFO: renamed from: k */
    public final int[] m27570k(int[] iArr) {
        C6751q c6751q = this.f24946A;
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

    /* JADX INFO: renamed from: l */
    public final int m27571l() {
        int iRound = Math.round(this.f24955y.m28608f() * this.f24953w);
        int iRound2 = Math.round(this.f24956z.m28608f() * this.f24953w);
        int iRound3 = Math.round(this.f24954x.m28608f() * this.f24953w);
        int i10 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }

    /* JADX INFO: renamed from: m */
    public final LinearGradient m27572m() {
        long jM27571l = m27571l();
        LinearGradient linearGradientM47881e = this.f24949s.m47881e(jM27571l);
        if (linearGradientM47881e != null) {
            return linearGradientM47881e;
        }
        PointF pointFMo28610h = this.f24955y.mo28610h();
        PointF pointFMo28610h2 = this.f24956z.mo28610h();
        C9104d c9104dMo28610h = this.f24954x.mo28610h();
        LinearGradient linearGradient = new LinearGradient(pointFMo28610h.x, pointFMo28610h.y, pointFMo28610h2.x, pointFMo28610h2.y, m27570k(c9104dMo28610h.m37290d()), c9104dMo28610h.m37291e(), Shader.TileMode.CLAMP);
        this.f24949s.m47884k(jM27571l, linearGradient);
        return linearGradient;
    }

    /* JADX INFO: renamed from: n */
    public final RadialGradient m27573n() {
        long jM27571l = m27571l();
        RadialGradient radialGradientM47881e = this.f24950t.m47881e(jM27571l);
        if (radialGradientM47881e != null) {
            return radialGradientM47881e;
        }
        PointF pointFMo28610h = this.f24955y.mo28610h();
        PointF pointFMo28610h2 = this.f24956z.mo28610h();
        C9104d c9104dMo28610h = this.f24954x.mo28610h();
        int[] iArrM27570k = m27570k(c9104dMo28610h.m37290d());
        float[] fArrM37291e = c9104dMo28610h.m37291e();
        float f10 = pointFMo28610h.x;
        float f11 = pointFMo28610h.y;
        RadialGradient radialGradient = new RadialGradient(f10, f11, (float) Math.hypot(pointFMo28610h2.x - f10, pointFMo28610h2.y - f11), iArrM27570k, fArrM37291e, Shader.TileMode.CLAMP);
        this.f24950t.m47884k(jM27571l, radialGradient);
        return radialGradient;
    }
}
