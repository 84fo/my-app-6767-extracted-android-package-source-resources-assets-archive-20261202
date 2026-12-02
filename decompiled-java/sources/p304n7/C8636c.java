package p304n7;

import java.util.Arrays;
import java.util.List;
import p212j7.AbstractC6735a;
import p212j7.C6739e;
import p327o7.C9104d;
import p472u7.C11670a;

/* JADX INFO: renamed from: n7.c */
/* JADX INFO: loaded from: classes3.dex */
public class C8636c extends AbstractC8649p<C9104d, C9104d> {
    public C8636c(List<C11670a<C9104d>> list) {
        super(m35567e(list));
    }

    /* JADX INFO: renamed from: d */
    public static C11670a<C9104d> m35566d(C11670a<C9104d> c11670a) {
        C9104d c9104d = c11670a.f42776b;
        C9104d c9104d2 = c11670a.f42777c;
        if (c9104d == null || c9104d2 == null || c9104d.m37291e().length == c9104d2.m37291e().length) {
            return c11670a;
        }
        float[] fArrM35568f = m35568f(c9104d.m37291e(), c9104d2.m37291e());
        return c11670a.m45232b(c9104d.m37288b(fArrM35568f), c9104d2.m37288b(fArrM35568f));
    }

    /* JADX INFO: renamed from: e */
    public static List<C11670a<C9104d>> m35567e(List<C11670a<C9104d>> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            list.set(i10, m35566d(list.get(i10)));
        }
        return list;
    }

    /* JADX INFO: renamed from: f */
    public static float[] m35568f(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f10 = Float.NaN;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            float f11 = fArr3[i11];
            if (f11 != f10) {
                fArr3[i10] = f11;
                i10++;
                f10 = fArr3[i11];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i10);
    }

    @Override // p304n7.InterfaceC8648o
    /* JADX INFO: renamed from: a */
    public AbstractC6735a<C9104d, C9104d> mo35562a() {
        return new C6739e(this.f33086a);
    }

    @Override // p304n7.AbstractC8649p, p304n7.InterfaceC8648o
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ List mo35563b() {
        return super.mo35563b();
    }

    @Override // p304n7.AbstractC8649p, p304n7.InterfaceC8648o
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ boolean mo35564c() {
        return super.mo35564c();
    }

    @Override // p304n7.AbstractC8649p
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
