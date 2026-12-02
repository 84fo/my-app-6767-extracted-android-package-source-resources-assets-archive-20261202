package p245kc;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: kc.g */
/* JADX INFO: loaded from: classes2.dex */
public class C7104g implements TypeEvaluator<Matrix> {

    /* JADX INFO: renamed from: a */
    public final float[] f27847a = new float[9];

    /* JADX INFO: renamed from: b */
    public final float[] f27848b = new float[9];

    /* JADX INFO: renamed from: c */
    public final Matrix f27849c = new Matrix();

    @NonNull
    /* JADX INFO: renamed from: a */
    public Matrix mo13201a(float f10, @NonNull Matrix matrix, @NonNull Matrix matrix2) {
        matrix.getValues(this.f27847a);
        matrix2.getValues(this.f27848b);
        for (int i10 = 0; i10 < 9; i10++) {
            float[] fArr = this.f27848b;
            float f11 = fArr[i10];
            float f12 = this.f27847a[i10];
            fArr[i10] = f12 + ((f11 - f12) * f10);
        }
        this.f27849c.setValues(this.f27848b);
        return this.f27849c;
    }
}
