package p411r7;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p289m7.C7890a;
import p327o7.C9115o;
import p440s7.AbstractC10890c;
import p454t7.C11201j;

/* JADX INFO: renamed from: r7.h0 */
/* JADX INFO: loaded from: classes3.dex */
public class C10609h0 implements InterfaceC10621n0<C9115o> {

    /* JADX INFO: renamed from: a */
    public static final C10609h0 f39574a = new C10609h0();

    /* JADX INFO: renamed from: b */
    public static final AbstractC10890c.a f39575b = AbstractC10890c.a.m43028a("c", "v", "i", "o");

    @Override // p411r7.InterfaceC10621n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C9115o mo41921a(AbstractC10890c abstractC10890c, float f10) {
        if (abstractC10890c.mo43021p() == AbstractC10890c.b.BEGIN_ARRAY) {
            abstractC10890c.mo43011b();
        }
        abstractC10890c.mo43012c();
        List<PointF> listM41985f = null;
        List<PointF> listM41985f2 = null;
        List<PointF> listM41985f3 = null;
        boolean zMo43016g = false;
        while (abstractC10890c.mo43015f()) {
            int iMo43023s = abstractC10890c.mo43023s(f39575b);
            if (iMo43023s == 0) {
                zMo43016g = abstractC10890c.mo43016g();
            } else if (iMo43023s == 1) {
                listM41985f = C10626s.m41985f(abstractC10890c, f10);
            } else if (iMo43023s == 2) {
                listM41985f2 = C10626s.m41985f(abstractC10890c, f10);
            } else if (iMo43023s != 3) {
                abstractC10890c.mo43024u();
                abstractC10890c.mo43025w();
            } else {
                listM41985f3 = C10626s.m41985f(abstractC10890c, f10);
            }
        }
        abstractC10890c.mo43014e();
        if (abstractC10890c.mo43021p() == AbstractC10890c.b.END_ARRAY) {
            abstractC10890c.mo43013d();
        }
        if (listM41985f == null || listM41985f2 == null || listM41985f3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listM41985f.isEmpty()) {
            return new C9115o(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = listM41985f.size();
        PointF pointF = listM41985f.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 1; i10 < size; i10++) {
            PointF pointF2 = listM41985f.get(i10);
            int i11 = i10 - 1;
            arrayList.add(new C7890a(C11201j.m44086a(listM41985f.get(i11), listM41985f3.get(i11)), C11201j.m44086a(pointF2, listM41985f2.get(i10)), pointF2));
        }
        if (zMo43016g) {
            PointF pointF3 = listM41985f.get(0);
            int i12 = size - 1;
            arrayList.add(new C7890a(C11201j.m44086a(listM41985f.get(i12), listM41985f3.get(i12)), C11201j.m44086a(pointF3, listM41985f2.get(0)), pointF3));
        }
        return new C9115o(pointF, zMo43016g, arrayList);
    }
}
