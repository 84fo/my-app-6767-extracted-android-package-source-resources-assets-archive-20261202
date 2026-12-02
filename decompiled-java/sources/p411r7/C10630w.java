package p411r7;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p151g7.C5732i;
import p151g7.C5737k0;
import p289m7.C7892c;
import p289m7.C7893d;
import p289m7.C7897h;
import p360p7.C9970e;
import p440s7.AbstractC10890c;
import p454t7.C11196e;
import p454t7.C11204m;
import p519w1.C12402g;
import p519w1.C12406k;

/* JADX INFO: renamed from: r7.w */
/* JADX INFO: loaded from: classes3.dex */
public class C10630w {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39618a = AbstractC10890c.a.m43028a("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b */
    public static AbstractC10890c.a f39619b = AbstractC10890c.a.m43028a("id", "layers", "w", "h", "p", "u");

    /* JADX INFO: renamed from: c */
    public static final AbstractC10890c.a f39620c = AbstractC10890c.a.m43028a("list");

    /* JADX INFO: renamed from: d */
    public static final AbstractC10890c.a f39621d = AbstractC10890c.a.m43028a("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0044. Please report as an issue. */
    /* JADX INFO: renamed from: a */
    public static C5732i m41999a(AbstractC10890c abstractC10890c) {
        abstractC10890c = abstractC10890c;
        float fM44119e = C11204m.m44119e();
        C12402g<C9970e> c12402g = new C12402g<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        C12406k<C7893d> c12406k = new C12406k<>();
        C5732i c5732i = new C5732i();
        abstractC10890c.mo43012c();
        float fMo43017h = 0.0f;
        float fMo43017h2 = 0.0f;
        float fMo43017h3 = 0.0f;
        int iMo43017h = 0;
        int iMo43017h2 = 0;
        while (abstractC10890c.mo43015f()) {
            switch (abstractC10890c.mo43023s(f39618a)) {
                case 0:
                    iMo43017h2 = (int) abstractC10890c.mo43017h();
                    fM44119e = fM44119e;
                    break;
                case 1:
                    iMo43017h = (int) abstractC10890c.mo43017h();
                    fM44119e = fM44119e;
                    break;
                case 2:
                    fMo43017h = (float) abstractC10890c.mo43017h();
                    fM44119e = fM44119e;
                    break;
                case 3:
                    fMo43017h2 = ((float) abstractC10890c.mo43017h()) - 0.01f;
                    fM44119e = fM44119e;
                    break;
                case 4:
                    fMo43017h3 = (float) abstractC10890c.mo43017h();
                    fM44119e = fM44119e;
                    break;
                case 5:
                    String[] strArrSplit = abstractC10890c.mo43020n().split("\\.");
                    if (!C11204m.m44124j(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        c5732i.m25855a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    break;
                case 6:
                    m42003e(abstractC10890c, c5732i, arrayList, c12402g);
                    break;
                case 7:
                    m42000b(abstractC10890c, c5732i, map, map2);
                    break;
                case 8:
                    m42002d(abstractC10890c, map3);
                    break;
                case 9:
                    m42001c(abstractC10890c, c5732i, c12406k);
                    break;
                case 10:
                    m42004f(abstractC10890c, arrayList2);
                    break;
                default:
                    abstractC10890c.mo43024u();
                    abstractC10890c.mo43025w();
                    break;
            }
        }
        float f10 = fM44119e;
        c5732i.m25873s(new Rect(0, 0, (int) (iMo43017h2 * f10), (int) (iMo43017h * f10)), fMo43017h, fMo43017h2, fMo43017h3, arrayList, c12402g, map, map2, C11204m.m44119e(), c12406k, map3, arrayList2, iMo43017h2, iMo43017h);
        return c5732i;
    }

    /* JADX INFO: renamed from: b */
    public static void m42000b(AbstractC10890c abstractC10890c, C5732i c5732i, Map<String, List<C9970e>> map, Map<String, C5737k0> map2) {
        abstractC10890c.mo43011b();
        while (abstractC10890c.mo43015f()) {
            ArrayList arrayList = new ArrayList();
            C12402g c12402g = new C12402g();
            abstractC10890c.mo43012c();
            int iMo43018k = 0;
            int iMo43018k2 = 0;
            String strMo43020n = null;
            String strMo43020n2 = null;
            String strMo43020n3 = null;
            while (abstractC10890c.mo43015f()) {
                int iMo43023s = abstractC10890c.mo43023s(f39619b);
                if (iMo43023s == 0) {
                    strMo43020n = abstractC10890c.mo43020n();
                } else if (iMo43023s == 1) {
                    abstractC10890c.mo43011b();
                    while (abstractC10890c.mo43015f()) {
                        C9970e c9970eM41998b = C10629v.m41998b(abstractC10890c, c5732i);
                        c12402g.m47884k(c9970eM41998b.m39831e(), c9970eM41998b);
                        arrayList.add(c9970eM41998b);
                    }
                    abstractC10890c.mo43013d();
                } else if (iMo43023s == 2) {
                    iMo43018k = abstractC10890c.mo43018k();
                } else if (iMo43023s == 3) {
                    iMo43018k2 = abstractC10890c.mo43018k();
                } else if (iMo43023s == 4) {
                    strMo43020n2 = abstractC10890c.mo43020n();
                } else if (iMo43023s != 5) {
                    abstractC10890c.mo43024u();
                    abstractC10890c.mo43025w();
                } else {
                    strMo43020n3 = abstractC10890c.mo43020n();
                }
            }
            abstractC10890c.mo43014e();
            if (strMo43020n2 != null) {
                C5737k0 c5737k0 = new C5737k0(iMo43018k, iMo43018k2, strMo43020n, strMo43020n2, strMo43020n3);
                map2.put(c5737k0.m25884e(), c5737k0);
            } else {
                map.put(strMo43020n, arrayList);
            }
        }
        abstractC10890c.mo43013d();
    }

    /* JADX INFO: renamed from: c */
    public static void m42001c(AbstractC10890c abstractC10890c, C5732i c5732i, C12406k<C7893d> c12406k) {
        abstractC10890c.mo43011b();
        while (abstractC10890c.mo43015f()) {
            C7893d c7893dM41969a = C10618m.m41969a(abstractC10890c, c5732i);
            c12406k.m47915k(c7893dM41969a.hashCode(), c7893dM41969a);
        }
        abstractC10890c.mo43013d();
    }

    /* JADX INFO: renamed from: d */
    public static void m42002d(AbstractC10890c abstractC10890c, Map<String, C7892c> map) {
        abstractC10890c.mo43012c();
        while (abstractC10890c.mo43015f()) {
            if (abstractC10890c.mo43023s(f39620c) != 0) {
                abstractC10890c.mo43024u();
                abstractC10890c.mo43025w();
            } else {
                abstractC10890c.mo43011b();
                while (abstractC10890c.mo43015f()) {
                    C7892c c7892cM41971a = C10620n.m41971a(abstractC10890c);
                    map.put(c7892cM41971a.m32381b(), c7892cM41971a);
                }
                abstractC10890c.mo43013d();
            }
        }
        abstractC10890c.mo43014e();
    }

    /* JADX INFO: renamed from: e */
    public static void m42003e(AbstractC10890c abstractC10890c, C5732i c5732i, List<C9970e> list, C12402g<C9970e> c12402g) {
        abstractC10890c.mo43011b();
        int i10 = 0;
        while (abstractC10890c.mo43015f()) {
            C9970e c9970eM41998b = C10629v.m41998b(abstractC10890c, c5732i);
            if (c9970eM41998b.m39833g() == C9970e.a.IMAGE) {
                i10++;
            }
            list.add(c9970eM41998b);
            c12402g.m47884k(c9970eM41998b.m39831e(), c9970eM41998b);
            if (i10 > 4) {
                C11196e.m44056c("You have " + i10 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        abstractC10890c.mo43013d();
    }

    /* JADX INFO: renamed from: f */
    public static void m42004f(AbstractC10890c abstractC10890c, List<C7897h> list) {
        abstractC10890c.mo43011b();
        while (abstractC10890c.mo43015f()) {
            abstractC10890c.mo43012c();
            float fMo43017h = 0.0f;
            String strMo43020n = null;
            float fMo43017h2 = 0.0f;
            while (abstractC10890c.mo43015f()) {
                int iMo43023s = abstractC10890c.mo43023s(f39621d);
                if (iMo43023s == 0) {
                    strMo43020n = abstractC10890c.mo43020n();
                } else if (iMo43023s == 1) {
                    fMo43017h = (float) abstractC10890c.mo43017h();
                } else if (iMo43023s != 2) {
                    abstractC10890c.mo43024u();
                    abstractC10890c.mo43025w();
                } else {
                    fMo43017h2 = (float) abstractC10890c.mo43017h();
                }
            }
            abstractC10890c.mo43014e();
            list.add(new C7897h(strMo43020n, fMo43017h, fMo43017h2));
        }
        abstractC10890c.mo43013d();
    }
}
