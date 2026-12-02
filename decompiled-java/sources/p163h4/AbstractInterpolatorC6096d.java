package p163h4;

import android.view.animation.Interpolator;

/* JADX INFO: renamed from: h4.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractInterpolatorC6096d implements Interpolator {

    /* JADX INFO: renamed from: a */
    public final float[] f23408a;

    /* JADX INFO: renamed from: b */
    public final float f23409b;

    public AbstractInterpolatorC6096d(float[] fArr) {
        this.f23408a = fArr;
        this.f23409b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f10) {
        if (f10 >= 1.0f) {
            return 1.0f;
        }
        if (f10 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f23408a;
        int iMin = Math.min((int) ((fArr.length - 1) * f10), fArr.length - 2);
        float f11 = this.f23409b;
        float f12 = (f10 - (iMin * f11)) / f11;
        float[] fArr2 = this.f23408a;
        float f13 = fArr2[iMin];
        return f13 + (f12 * (fArr2[iMin + 1] - f13));
    }
}
