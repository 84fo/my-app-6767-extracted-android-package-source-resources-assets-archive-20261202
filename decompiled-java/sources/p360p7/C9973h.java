package p360p7;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import p151g7.C5731h0;
import p151g7.InterfaceC5745o0;
import p166h7.C6138a;
import p212j7.AbstractC6735a;
import p212j7.C6751q;
import p454t7.C11193b;
import p472u7.C11672c;

/* JADX INFO: renamed from: p7.h */
/* JADX INFO: loaded from: classes3.dex */
public class C9973h extends AbstractC9967b {

    /* JADX INFO: renamed from: E */
    public final RectF f37586E;

    /* JADX INFO: renamed from: F */
    public final Paint f37587F;

    /* JADX INFO: renamed from: G */
    public final float[] f37588G;

    /* JADX INFO: renamed from: H */
    public final Path f37589H;

    /* JADX INFO: renamed from: I */
    public final C9970e f37590I;

    /* JADX INFO: renamed from: J */
    public AbstractC6735a<ColorFilter, ColorFilter> f37591J;

    /* JADX INFO: renamed from: K */
    public AbstractC6735a<Integer, Integer> f37592K;

    public C9973h(C5731h0 c5731h0, C9970e c9970e) {
        super(c5731h0, c9970e);
        this.f37586E = new RectF();
        C6138a c6138a = new C6138a();
        this.f37587F = c6138a;
        this.f37588G = new float[8];
        this.f37589H = new Path();
        this.f37590I = c9970e;
        c6138a.setAlpha(0);
        c6138a.setStyle(Paint.Style.FILL);
        c6138a.setColor(c9970e.m39842p());
    }

    @Override // p360p7.AbstractC9967b, p289m7.InterfaceC7895f
    /* JADX INFO: renamed from: e */
    public <T> void mo27550e(T t8, C11672c<T> c11672c) {
        super.mo27550e(t8, c11672c);
        if (t8 == InterfaceC5745o0.f22711K) {
            if (c11672c == null) {
                this.f37591J = null;
                return;
            } else {
                this.f37591J = new C6751q(c11672c);
                return;
            }
        }
        if (t8 == InterfaceC5745o0.f22717a) {
            if (c11672c != null) {
                this.f37592K = new C6751q(c11672c);
            } else {
                this.f37592K = null;
                this.f37587F.setColor(this.f37590I.m39842p());
            }
        }
    }

    @Override // p360p7.AbstractC9967b, p191i7.InterfaceC6432e
    /* JADX INFO: renamed from: g */
    public void mo27551g(RectF rectF, Matrix matrix, boolean z10) {
        super.mo27551g(rectF, matrix, z10);
        this.f37586E.set(0.0f, 0.0f, this.f37590I.m39844r(), this.f37590I.m39843q());
        this.f37508o.mapRect(this.f37586E);
        rectF.set(this.f37586E);
    }

    @Override // p360p7.AbstractC9967b
    /* JADX INFO: renamed from: u */
    public void mo39820u(Canvas canvas, Matrix matrix, int i10, C11193b c11193b) {
        int iAlpha = Color.alpha(this.f37590I.m39842p());
        if (iAlpha == 0) {
            return;
        }
        AbstractC6735a<Integer, Integer> abstractC6735a = this.f37592K;
        Integer numMo28610h = abstractC6735a == null ? null : abstractC6735a.mo28610h();
        if (numMo28610h != null) {
            this.f37587F.setColor(numMo28610h.intValue());
        } else {
            this.f37587F.setColor(this.f37590I.m39842p());
        }
        int iIntValue = (int) ((i10 / 255.0f) * (((iAlpha / 255.0f) * (this.f37517x.m28666h() == null ? 100 : this.f37517x.m28666h().mo28610h().intValue())) / 100.0f) * 255.0f);
        this.f37587F.setAlpha(iIntValue);
        if (c11193b != null) {
            c11193b.m44039a(this.f37587F);
        } else {
            this.f37587F.clearShadowLayer();
        }
        AbstractC6735a<ColorFilter, ColorFilter> abstractC6735a2 = this.f37591J;
        if (abstractC6735a2 != null) {
            this.f37587F.setColorFilter(abstractC6735a2.mo28610h());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f37588G;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.f37590I.m39844r();
            float[] fArr2 = this.f37588G;
            fArr2[3] = 0.0f;
            fArr2[4] = this.f37590I.m39844r();
            this.f37588G[5] = this.f37590I.m39843q();
            float[] fArr3 = this.f37588G;
            fArr3[6] = 0.0f;
            fArr3[7] = this.f37590I.m39843q();
            matrix.mapPoints(this.f37588G);
            this.f37589H.reset();
            Path path = this.f37589H;
            float[] fArr4 = this.f37588G;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.f37589H;
            float[] fArr5 = this.f37588G;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.f37589H;
            float[] fArr6 = this.f37588G;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.f37589H;
            float[] fArr7 = this.f37588G;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.f37589H;
            float[] fArr8 = this.f37588G;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.f37589H.close();
            canvas.drawPath(this.f37589H, this.f37587F);
        }
    }
}
