package p212j7;

import java.util.List;
import p327o7.C9104d;
import p472u7.C11670a;

/* JADX INFO: renamed from: j7.e */
/* JADX INFO: loaded from: classes3.dex */
public class C6739e extends AbstractC6741g<C9104d> {

    /* JADX INFO: renamed from: i */
    public final C9104d f26061i;

    public C6739e(List<C11670a<C9104d>> list) {
        super(list);
        int iMax = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            C9104d c9104d = list.get(i10).f42776b;
            if (c9104d != null) {
                iMax = Math.max(iMax, c9104d.m37292f());
            }
        }
        this.f26061i = new C9104d(new float[iMax], new int[iMax]);
    }

    @Override // p212j7.AbstractC6735a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public C9104d mo28611i(C11670a<C9104d> c11670a, float f10) {
        this.f26061i.m37293g(c11670a.f42776b, c11670a.f42777c, f10);
        return this.f26061i;
    }
}
