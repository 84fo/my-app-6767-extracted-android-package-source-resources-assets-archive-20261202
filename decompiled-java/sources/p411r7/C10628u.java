package p411r7;

import java.util.ArrayList;
import java.util.List;
import p151g7.C5732i;
import p212j7.C6743i;
import p440s7.AbstractC10890c;
import p472u7.C11670a;

/* JADX INFO: renamed from: r7.u */
/* JADX INFO: loaded from: classes3.dex */
public class C10628u {

    /* JADX INFO: renamed from: a */
    public static AbstractC10890c.a f39613a = AbstractC10890c.a.m43028a("k");

    /* JADX INFO: renamed from: a */
    public static <T> List<C11670a<T>> m41995a(AbstractC10890c abstractC10890c, C5732i c5732i, float f10, InterfaceC10621n0<T> interfaceC10621n0, boolean z10) {
        AbstractC10890c abstractC10890c2;
        C5732i c5732i2;
        float f11;
        InterfaceC10621n0<T> interfaceC10621n1;
        boolean z11;
        ArrayList arrayList = new ArrayList();
        if (abstractC10890c.mo43021p() == AbstractC10890c.b.STRING) {
            c5732i.m25855a("Lottie doesn't support expressions.");
            return arrayList;
        }
        abstractC10890c.mo43012c();
        while (abstractC10890c.mo43015f()) {
            if (abstractC10890c.mo43023s(f39613a) != 0) {
                abstractC10890c.mo43025w();
            } else if (abstractC10890c.mo43021p() == AbstractC10890c.b.BEGIN_ARRAY) {
                abstractC10890c.mo43011b();
                if (abstractC10890c.mo43021p() == AbstractC10890c.b.NUMBER) {
                    AbstractC10890c abstractC10890c3 = abstractC10890c;
                    C5732i c5732i3 = c5732i;
                    float f12 = f10;
                    InterfaceC10621n0<T> interfaceC10621n2 = interfaceC10621n0;
                    boolean z12 = z10;
                    C11670a c11670aM41989c = C10627t.m41989c(abstractC10890c3, c5732i3, f12, interfaceC10621n2, false, z12);
                    abstractC10890c2 = abstractC10890c3;
                    c5732i2 = c5732i3;
                    f11 = f12;
                    interfaceC10621n1 = interfaceC10621n2;
                    z11 = z12;
                    arrayList.add(c11670aM41989c);
                } else {
                    abstractC10890c2 = abstractC10890c;
                    c5732i2 = c5732i;
                    f11 = f10;
                    interfaceC10621n1 = interfaceC10621n0;
                    z11 = z10;
                    while (abstractC10890c2.mo43015f()) {
                        arrayList.add(C10627t.m41989c(abstractC10890c2, c5732i2, f11, interfaceC10621n1, true, z11));
                    }
                }
                abstractC10890c2.mo43013d();
                abstractC10890c = abstractC10890c2;
                c5732i = c5732i2;
                f10 = f11;
                interfaceC10621n0 = interfaceC10621n1;
                z10 = z11;
            } else {
                AbstractC10890c abstractC10890c4 = abstractC10890c;
                arrayList.add(C10627t.m41989c(abstractC10890c4, c5732i, f10, interfaceC10621n0, false, z10));
                abstractC10890c = abstractC10890c4;
            }
        }
        abstractC10890c.mo43014e();
        m41996b(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static <T> void m41996b(List<? extends C11670a<T>> list) {
        int i10;
        T t8;
        int size = list.size();
        int i11 = 0;
        while (true) {
            i10 = size - 1;
            if (i11 >= i10) {
                break;
            }
            C11670a<T> c11670a = list.get(i11);
            i11++;
            C11670a<T> c11670a2 = list.get(i11);
            c11670a.f42782h = Float.valueOf(c11670a2.f42781g);
            if (c11670a.f42777c == null && (t8 = c11670a2.f42776b) != null) {
                c11670a.f42777c = t8;
                if (c11670a instanceof C6743i) {
                    ((C6743i) c11670a).m28644j();
                }
            }
        }
        C11670a<T> c11670a3 = list.get(i10);
        if ((c11670a3.f42776b == null || c11670a3.f42777c == null) && list.size() > 1) {
            list.remove(c11670a3);
        }
    }
}
