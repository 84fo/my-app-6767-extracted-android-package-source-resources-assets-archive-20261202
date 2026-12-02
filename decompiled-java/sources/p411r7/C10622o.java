package p411r7;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p327o7.C9104d;
import p440s7.AbstractC10890c;
import p454t7.C11194c;
import p454t7.C11201j;

/* JADX INFO: renamed from: r7.o */
/* JADX INFO: loaded from: classes3.dex */
public class C10622o implements InterfaceC10621n0<C9104d> {

    /* JADX INFO: renamed from: a */
    public int f39600a;

    public C10622o(int i10) {
        this.f39600a = i10;
    }

    /* JADX INFO: renamed from: e */
    public static float[] m41972e(float[] fArr, float[] fArr2) {
        if (fArr.length == 0) {
            return fArr2;
        }
        if (fArr2.length == 0) {
            return fArr;
        }
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            float f10 = i11 < fArr.length ? fArr[i11] : Float.NaN;
            float f11 = i12 < fArr2.length ? fArr2[i12] : Float.NaN;
            if (Float.isNaN(f11) || f10 < f11) {
                fArr3[i13] = f10;
                i11++;
            } else if (Float.isNaN(f10) || f11 < f10) {
                fArr3[i13] = f11;
                i12++;
            } else {
                fArr3[i13] = f10;
                i11++;
                i12++;
                i10++;
            }
        }
        return i10 == 0 ? fArr3 : Arrays.copyOf(fArr3, length - i10);
    }

    /* JADX INFO: renamed from: b */
    public final C9104d m41973b(C9104d c9104d, List<Float> list) {
        int i10 = this.f39600a * 4;
        if (list.size() <= i10) {
            return c9104d;
        }
        float[] fArrM37291e = c9104d.m37291e();
        int[] iArrM37290d = c9104d.m37290d();
        int size = (list.size() - i10) / 2;
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        int i11 = 0;
        while (i10 < list.size()) {
            if (i10 % 2 == 0) {
                fArr[i11] = list.get(i10).floatValue();
            } else {
                fArr2[i11] = list.get(i10).floatValue();
                i11++;
            }
            i10++;
        }
        float[] fArrM41972e = m41972e(c9104d.m37291e(), fArr);
        int length = fArrM41972e.length;
        int[] iArr = new int[length];
        for (int i12 = 0; i12 < length; i12++) {
            float f10 = fArrM41972e[i12];
            int iBinarySearch = Arrays.binarySearch(fArrM37291e, f10);
            int iBinarySearch2 = Arrays.binarySearch(fArr, f10);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                iArr[i12] = m41974c(f10, fArr2[iBinarySearch2], fArrM37291e, iArrM37290d);
            } else {
                iArr[i12] = m41975d(f10, iArrM37290d[iBinarySearch], fArr, fArr2);
            }
        }
        return new C9104d(fArrM41972e, iArr);
    }

    /* JADX INFO: renamed from: c */
    public int m41974c(float f10, float f11, float[] fArr, int[] iArr) {
        if (iArr.length < 2 || f10 == fArr[0]) {
            return iArr[0];
        }
        for (int i10 = 1; i10 < fArr.length; i10++) {
            float f12 = fArr[i10];
            if (f12 >= f10 || i10 == fArr.length - 1) {
                if (i10 == fArr.length - 1 && f10 >= f12) {
                    return Color.argb((int) (f11 * 255.0f), Color.red(iArr[i10]), Color.green(iArr[i10]), Color.blue(iArr[i10]));
                }
                int i11 = i10 - 1;
                float f13 = fArr[i11];
                int iM44052c = C11194c.m44052c((f10 - f13) / (f12 - f13), iArr[i11], iArr[i10]);
                return Color.argb((int) (f11 * 255.0f), Color.red(iM44052c), Color.green(iM44052c), Color.blue(iM44052c));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* JADX INFO: renamed from: d */
    public final int m41975d(float f10, int i10, float[] fArr, float[] fArr2) {
        float fM44094i;
        if (fArr2.length < 2 || f10 <= fArr[0]) {
            return Color.argb((int) (fArr2[0] * 255.0f), Color.red(i10), Color.green(i10), Color.blue(i10));
        }
        for (int i11 = 1; i11 < fArr.length; i11++) {
            float f11 = fArr[i11];
            if (f11 >= f10 || i11 == fArr.length - 1) {
                if (f11 <= f10) {
                    fM44094i = fArr2[i11];
                } else {
                    int i12 = i11 - 1;
                    float f12 = fArr[i12];
                    fM44094i = C11201j.m44094i(fArr2[i12], fArr2[i11], (f10 - f12) / (f11 - f12));
                }
                return Color.argb((int) (fM44094i * 255.0f), Color.red(i10), Color.green(i10), Color.blue(i10));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    @Override // p411r7.InterfaceC10621n0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C9104d mo41921a(AbstractC10890c abstractC10890c, float f10) {
        ArrayList arrayList = new ArrayList();
        boolean z10 = abstractC10890c.mo43021p() == AbstractC10890c.b.BEGIN_ARRAY;
        if (z10) {
            abstractC10890c.mo43011b();
        }
        while (abstractC10890c.mo43015f()) {
            arrayList.add(Float.valueOf((float) abstractC10890c.mo43017h()));
        }
        if (arrayList.size() == 4 && arrayList.get(0).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add(arrayList.get(1));
            arrayList.add(arrayList.get(2));
            arrayList.add(arrayList.get(3));
            this.f39600a = 2;
        }
        if (z10) {
            abstractC10890c.mo43013d();
        }
        if (this.f39600a == -1) {
            this.f39600a = arrayList.size() / 4;
        }
        int i10 = this.f39600a;
        float[] fArr = new float[i10];
        int[] iArr = new int[i10];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < this.f39600a * 4; i13++) {
            int i14 = i13 / 4;
            double dFloatValue = arrayList.get(i13).floatValue();
            int i15 = i13 % 4;
            if (i15 != 0) {
                if (i15 == 1) {
                    i11 = (int) (dFloatValue * 255.0d);
                } else if (i15 == 2) {
                    i12 = (int) (dFloatValue * 255.0d);
                } else if (i15 == 3) {
                    iArr[i14] = Color.argb(255, i11, i12, (int) (dFloatValue * 255.0d));
                }
            } else if (i14 > 0) {
                float f11 = (float) dFloatValue;
                if (fArr[i14 - 1] >= f11) {
                    fArr[i14] = f11 + 0.01f;
                } else {
                    fArr[i14] = (float) dFloatValue;
                }
            } else {
                fArr[i14] = (float) dFloatValue;
            }
        }
        return m41973b(new C9104d(fArr, iArr), arrayList);
    }
}
