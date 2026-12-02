package p358p5;

import android.graphics.Matrix;
import android.graphics.RectF;

/* JADX INFO: renamed from: p5.i */
/* JADX INFO: loaded from: classes.dex */
public class C9925i {

    /* JADX INFO: renamed from: a */
    public static final Matrix f37330a = new a();

    /* JADX INFO: renamed from: p5.i$a */
    public class a extends Matrix {
        /* JADX INFO: renamed from: a */
        public void m39643a() {
            throw new IllegalStateException("Matrix can not be modified");
        }

        @Override // android.graphics.Matrix
        public boolean postConcat(Matrix matrix) {
            m39643a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postRotate(float f10, float f11, float f12) {
            m39643a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postScale(float f10, float f11, float f12, float f13) {
            m39643a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postSkew(float f10, float f11, float f12, float f13) {
            m39643a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postTranslate(float f10, float f11) {
            m39643a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preConcat(Matrix matrix) {
            m39643a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preRotate(float f10, float f11, float f12) {
            m39643a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preScale(float f10, float f11, float f12, float f13) {
            m39643a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preSkew(float f10, float f11, float f12, float f13) {
            m39643a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preTranslate(float f10, float f11) {
            m39643a();
            return false;
        }

        @Override // android.graphics.Matrix
        public void reset() {
            m39643a();
        }

        @Override // android.graphics.Matrix
        public void set(Matrix matrix) {
            m39643a();
        }

        @Override // android.graphics.Matrix
        public boolean setConcat(Matrix matrix, Matrix matrix2) {
            m39643a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean setPolyToPoly(float[] fArr, int i10, float[] fArr2, int i11, int i12) {
            m39643a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean setRectToRect(RectF rectF, RectF rectF2, Matrix.ScaleToFit scaleToFit) {
            m39643a();
            return false;
        }

        @Override // android.graphics.Matrix
        public void setRotate(float f10, float f11, float f12) {
            m39643a();
        }

        @Override // android.graphics.Matrix
        public void setScale(float f10, float f11, float f12, float f13) {
            m39643a();
        }

        @Override // android.graphics.Matrix
        public void setSinCos(float f10, float f11, float f12, float f13) {
            m39643a();
        }

        @Override // android.graphics.Matrix
        public void setSkew(float f10, float f11, float f12, float f13) {
            m39643a();
        }

        @Override // android.graphics.Matrix
        public void setTranslate(float f10, float f11) {
            m39643a();
        }

        @Override // android.graphics.Matrix
        public void setValues(float[] fArr) {
            m39643a();
        }

        @Override // android.graphics.Matrix
        public boolean postRotate(float f10) {
            m39643a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postScale(float f10, float f11) {
            m39643a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postSkew(float f10, float f11) {
            m39643a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preRotate(float f10) {
            m39643a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preScale(float f10, float f11) {
            m39643a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preSkew(float f10, float f11) {
            m39643a();
            return false;
        }

        @Override // android.graphics.Matrix
        public void setRotate(float f10) {
            m39643a();
        }

        @Override // android.graphics.Matrix
        public void setScale(float f10, float f11) {
            m39643a();
        }

        @Override // android.graphics.Matrix
        public void setSinCos(float f10, float f11) {
            m39643a();
        }

        @Override // android.graphics.Matrix
        public void setSkew(float f10, float f11) {
            m39643a();
        }
    }
}
