package p454t7;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;

/* JADX INFO: renamed from: t7.b */
/* JADX INFO: loaded from: classes3.dex */
public class C11193b {

    /* JADX INFO: renamed from: a */
    public float f41475a;

    /* JADX INFO: renamed from: b */
    public float f41476b;

    /* JADX INFO: renamed from: c */
    public float f41477c;

    /* JADX INFO: renamed from: d */
    public int f41478d;

    /* JADX INFO: renamed from: e */
    public float[] f41479e = null;

    public C11193b(float f10, float f11, float f12, int i10) {
        this.f41475a = f10;
        this.f41476b = f11;
        this.f41477c = f12;
        this.f41478d = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m44039a(Paint paint) {
        if (Color.alpha(this.f41478d) > 0) {
            paint.setShadowLayer(Math.max(this.f41475a, Float.MIN_VALUE), this.f41476b, this.f41477c, this.f41478d);
        } else {
            paint.clearShadowLayer();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m44040b(C11203l.a aVar) {
        if (Color.alpha(this.f41478d) > 0) {
            aVar.f41535d = this;
        } else {
            aVar.f41535d = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m44041c(int i10, Paint paint) {
        int iM44126l = C11204m.m44126l(Color.alpha(this.f41478d), C11201j.m44088c(i10, 0, 255));
        if (iM44126l <= 0) {
            paint.clearShadowLayer();
        } else {
            paint.setShadowLayer(Math.max(this.f41475a, Float.MIN_VALUE), this.f41476b, this.f41477c, Color.argb(iM44126l, Color.red(this.f41478d), Color.green(this.f41478d), Color.blue(this.f41478d)));
        }
    }

    /* JADX INFO: renamed from: d */
    public void m44042d(int i10, C11203l.a aVar) {
        C11193b c11193b = new C11193b(this);
        aVar.f41535d = c11193b;
        c11193b.m44047i(i10);
    }

    /* JADX INFO: renamed from: e */
    public int m44043e() {
        return this.f41478d;
    }

    /* JADX INFO: renamed from: f */
    public float m44044f() {
        return this.f41476b;
    }

    /* JADX INFO: renamed from: g */
    public float m44045g() {
        return this.f41477c;
    }

    /* JADX INFO: renamed from: h */
    public float m44046h() {
        return this.f41475a;
    }

    /* JADX INFO: renamed from: i */
    public void m44047i(int i10) {
        this.f41478d = Color.argb(Math.round((Color.alpha(this.f41478d) * C11201j.m44088c(i10, 0, 255)) / 255.0f), Color.red(this.f41478d), Color.green(this.f41478d), Color.blue(this.f41478d));
    }

    /* JADX INFO: renamed from: j */
    public boolean m44048j(C11193b c11193b) {
        return this.f41475a == c11193b.f41475a && this.f41476b == c11193b.f41476b && this.f41477c == c11193b.f41477c && this.f41478d == c11193b.f41478d;
    }

    /* JADX INFO: renamed from: k */
    public void m44049k(Matrix matrix) {
        if (this.f41479e == null) {
            this.f41479e = new float[2];
        }
        float[] fArr = this.f41479e;
        fArr[0] = this.f41476b;
        fArr[1] = this.f41477c;
        matrix.mapVectors(fArr);
        float[] fArr2 = this.f41479e;
        this.f41476b = fArr2[0];
        this.f41477c = fArr2[1];
        this.f41475a = matrix.mapRadius(this.f41475a);
    }

    public C11193b(C11193b c11193b) {
        this.f41475a = 0.0f;
        this.f41476b = 0.0f;
        this.f41477c = 0.0f;
        this.f41478d = 0;
        this.f41475a = c11193b.f41475a;
        this.f41476b = c11193b.f41476b;
        this.f41477c = c11193b.f41477c;
        this.f41478d = c11193b.f41478d;
    }
}
