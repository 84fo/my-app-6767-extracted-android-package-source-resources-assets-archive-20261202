package p327o7;

import java.util.Arrays;
import p454t7.C11194c;
import p454t7.C11201j;

/* JADX INFO: renamed from: o7.d */
/* JADX INFO: loaded from: classes3.dex */
public class C9104d {

    /* JADX INFO: renamed from: a */
    public final float[] f34681a;

    /* JADX INFO: renamed from: b */
    public final int[] f34682b;

    public C9104d(float[] fArr, int[] iArr) {
        this.f34681a = fArr;
        this.f34682b = iArr;
    }

    /* JADX INFO: renamed from: a */
    public final void m37287a(C9104d c9104d) {
        int i10 = 0;
        while (true) {
            int[] iArr = c9104d.f34682b;
            if (i10 >= iArr.length) {
                return;
            }
            this.f34681a[i10] = c9104d.f34681a[i10];
            this.f34682b[i10] = iArr[i10];
            i10++;
        }
    }

    /* JADX INFO: renamed from: b */
    public C9104d m37288b(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            iArr[i10] = m37289c(fArr[i10]);
        }
        return new C9104d(fArr, iArr);
    }

    /* JADX INFO: renamed from: c */
    public final int m37289c(float f10) {
        int iBinarySearch = Arrays.binarySearch(this.f34681a, f10);
        if (iBinarySearch >= 0) {
            return this.f34682b[iBinarySearch];
        }
        int i10 = -(iBinarySearch + 1);
        if (i10 == 0) {
            return this.f34682b[0];
        }
        int[] iArr = this.f34682b;
        if (i10 == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.f34681a;
        int i11 = i10 - 1;
        float f11 = fArr[i11];
        return C11194c.m44052c((f10 - f11) / (fArr[i10] - f11), iArr[i11], iArr[i10]);
    }

    /* JADX INFO: renamed from: d */
    public int[] m37290d() {
        return this.f34682b;
    }

    /* JADX INFO: renamed from: e */
    public float[] m37291e() {
        return this.f34681a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C9104d c9104d = (C9104d) obj;
            if (Arrays.equals(this.f34681a, c9104d.f34681a) && Arrays.equals(this.f34682b, c9104d.f34682b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public int m37292f() {
        return this.f34682b.length;
    }

    /* JADX INFO: renamed from: g */
    public void m37293g(C9104d c9104d, C9104d c9104d2, float f10) {
        int[] iArr;
        if (c9104d.equals(c9104d2)) {
            m37287a(c9104d);
            return;
        }
        if (f10 <= 0.0f) {
            m37287a(c9104d);
            return;
        }
        if (f10 >= 1.0f) {
            m37287a(c9104d2);
            return;
        }
        if (c9104d.f34682b.length != c9104d2.f34682b.length) {
            throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + c9104d.f34682b.length + " vs " + c9104d2.f34682b.length + ")");
        }
        int i10 = 0;
        while (true) {
            iArr = c9104d.f34682b;
            if (i10 >= iArr.length) {
                break;
            }
            this.f34681a[i10] = C11201j.m44094i(c9104d.f34681a[i10], c9104d2.f34681a[i10], f10);
            this.f34682b[i10] = C11194c.m44052c(f10, c9104d.f34682b[i10], c9104d2.f34682b[i10]);
            i10++;
        }
        int length = iArr.length;
        while (true) {
            float[] fArr = this.f34681a;
            if (length >= fArr.length) {
                return;
            }
            int[] iArr2 = c9104d.f34682b;
            fArr[length] = fArr[iArr2.length - 1];
            int[] iArr3 = this.f34682b;
            iArr3[length] = iArr3[iArr2.length - 1];
            length++;
        }
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f34681a) * 31) + Arrays.hashCode(this.f34682b);
    }
}
