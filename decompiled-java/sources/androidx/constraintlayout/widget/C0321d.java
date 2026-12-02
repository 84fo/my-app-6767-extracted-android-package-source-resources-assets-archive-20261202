package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import p146g2.C5593d;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.d */
/* JADX INFO: loaded from: classes.dex */
public class C0321d extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public C0320c f1897a;

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public C0320c getConstraintSet() {
        if (this.f1897a == null) {
            this.f1897a = new C0320c();
        }
        this.f1897a.m1754g(this);
        return this.f1897a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.C0315b(layoutParams);
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$a */
    public static class a extends ConstraintLayout.C0315b {

        /* JADX INFO: renamed from: A0 */
        public float f1898A0;

        /* JADX INFO: renamed from: B0 */
        public float f1899B0;

        /* JADX INFO: renamed from: C0 */
        public float f1900C0;

        /* JADX INFO: renamed from: D0 */
        public float f1901D0;

        /* JADX INFO: renamed from: E0 */
        public float f1902E0;

        /* JADX INFO: renamed from: F0 */
        public float f1903F0;

        /* JADX INFO: renamed from: G0 */
        public float f1904G0;

        /* JADX INFO: renamed from: H0 */
        public float f1905H0;

        /* JADX INFO: renamed from: I0 */
        public float f1906I0;

        /* JADX INFO: renamed from: J0 */
        public float f1907J0;

        /* JADX INFO: renamed from: x0 */
        public float f1908x0;

        /* JADX INFO: renamed from: y0 */
        public boolean f1909y0;

        /* JADX INFO: renamed from: z0 */
        public float f1910z0;

        public a(int i10, int i11) {
            super(i10, i11);
            this.f1908x0 = 1.0f;
            this.f1909y0 = false;
            this.f1910z0 = 0.0f;
            this.f1898A0 = 0.0f;
            this.f1899B0 = 0.0f;
            this.f1900C0 = 0.0f;
            this.f1901D0 = 1.0f;
            this.f1902E0 = 1.0f;
            this.f1903F0 = 0.0f;
            this.f1904G0 = 0.0f;
            this.f1905H0 = 0.0f;
            this.f1906I0 = 0.0f;
            this.f1907J0 = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1908x0 = 1.0f;
            this.f1909y0 = false;
            this.f1910z0 = 0.0f;
            this.f1898A0 = 0.0f;
            this.f1899B0 = 0.0f;
            this.f1900C0 = 0.0f;
            this.f1901D0 = 1.0f;
            this.f1902E0 = 1.0f;
            this.f1903F0 = 0.0f;
            this.f1904G0 = 0.0f;
            this.f1905H0 = 0.0f;
            this.f1906I0 = 0.0f;
            this.f1907J0 = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5593d.f22278s4);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == C5593d.f22286t4) {
                    this.f1908x0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1908x0);
                } else if (index == C5593d.f21942E4) {
                    this.f1910z0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1910z0);
                    this.f1909y0 = true;
                } else if (index == C5593d.f21918B4) {
                    this.f1899B0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1899B0);
                } else if (index == C5593d.f21926C4) {
                    this.f1900C0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1900C0);
                } else if (index == C5593d.f21910A4) {
                    this.f1898A0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1898A0);
                } else if (index == C5593d.f22326y4) {
                    this.f1901D0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1901D0);
                } else if (index == C5593d.f22334z4) {
                    this.f1902E0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1902E0);
                } else if (index == C5593d.f22294u4) {
                    this.f1903F0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1903F0);
                } else if (index == C5593d.f22302v4) {
                    this.f1904G0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1904G0);
                } else if (index == C5593d.f22310w4) {
                    this.f1905H0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1905H0);
                } else if (index == C5593d.f22318x4) {
                    this.f1906I0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1906I0);
                } else if (index == C5593d.f21934D4) {
                    this.f1907J0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1907J0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
