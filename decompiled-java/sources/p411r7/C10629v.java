package p411r7;

import android.graphics.Color;
import android.graphics.Rect;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p151g7.C5732i;
import p304n7.C8635b;
import p304n7.C8643j;
import p304n7.C8644k;
import p304n7.C8647n;
import p327o7.C9101a;
import p327o7.EnumC9108h;
import p327o7.InterfaceC9103c;
import p360p7.C9970e;
import p440s7.AbstractC10890c;
import p454t7.C11204m;
import p472u7.C11670a;

/* JADX INFO: renamed from: r7.v */
/* JADX INFO: loaded from: classes3.dex */
public class C10629v {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39614a = AbstractC10890c.a.m43028a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd", "ao", "bm");

    /* JADX INFO: renamed from: b */
    public static final AbstractC10890c.a f39615b = AbstractC10890c.a.m43028a("d", "a");

    /* JADX INFO: renamed from: c */
    public static final AbstractC10890c.a f39616c = AbstractC10890c.a.m43028a("ty", "nm");

    /* JADX INFO: renamed from: r7.v$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39617a;

        static {
            int[] iArr = new int[C9970e.b.values().length];
            f39617a = iArr;
            try {
                iArr[C9970e.b.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39617a[C9970e.b.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C9970e m41997a(C5732i c5732i) {
        Rect rectM25856b = c5732i.m25856b();
        List list = Collections.EMPTY_LIST;
        return new C9970e(list, c5732i, "__container", -1L, C9970e.a.PRE_COMP, -1L, null, list, new C8647n(), 0, 0, 0, 0.0f, 0.0f, rectM25856b.width(), rectM25856b.height(), null, null, list, C9970e.b.NONE, null, false, null, null, EnumC9108h.NORMAL);
    }

    /* JADX INFO: renamed from: b */
    public static C9970e m41998b(AbstractC10890c abstractC10890c, C5732i c5732i) {
        float f10;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        C9970e.b bVar = C9970e.b.NONE;
        EnumC9108h enumC9108h = EnumC9108h.NORMAL;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        abstractC10890c.mo43012c();
        boolean z10 = false;
        C9970e.b bVar2 = bVar;
        EnumC9108h enumC9108h2 = enumC9108h;
        float fMo43017h = 0.0f;
        float fM25860f = 0.0f;
        float fMo43017h2 = 0.0f;
        float fMo43017h3 = 0.0f;
        float fMo43017h4 = 0.0f;
        String strMo43020n = null;
        C8643j c8643jM41938d = null;
        C8644k c8644kM41923a = null;
        C8635b c8635bM41940f = null;
        C9101a c9101aM41948b = null;
        C10612j c10612jM41965b = null;
        long jMo43018k = 0;
        int iMo43018k = 0;
        int iMo43018k2 = 0;
        int color = 0;
        boolean zMo43016g = false;
        long jMo43018k2 = -1;
        float fMo43017h5 = 1.0f;
        String strMo43020n2 = "UNSET";
        String strMo43020n3 = null;
        C8647n c8647n = null;
        C9970e.a aVar = null;
        boolean z11 = false;
        while (abstractC10890c.mo43015f()) {
            switch (abstractC10890c.mo43023s(f39614a)) {
                case 0:
                    strMo43020n2 = abstractC10890c.mo43020n();
                    z10 = false;
                    break;
                case 1:
                    jMo43018k = abstractC10890c.mo43018k();
                    z10 = false;
                    break;
                case 2:
                    strMo43020n = abstractC10890c.mo43020n();
                    z10 = false;
                    break;
                case 3:
                    f10 = fMo43017h5;
                    int iMo43018k3 = abstractC10890c.mo43018k();
                    aVar = C9970e.a.UNKNOWN;
                    if (iMo43018k3 < aVar.ordinal()) {
                        aVar = C9970e.a.values()[iMo43018k3];
                    }
                    fMo43017h5 = f10;
                    z10 = false;
                    break;
                case 4:
                    jMo43018k2 = abstractC10890c.mo43018k();
                    z10 = false;
                    break;
                case 5:
                    iMo43018k = (int) (abstractC10890c.mo43018k() * C11204m.m44119e());
                    z10 = false;
                    break;
                case 6:
                    iMo43018k2 = (int) (abstractC10890c.mo43018k() * C11204m.m44119e());
                    z10 = false;
                    break;
                case 7:
                    color = Color.parseColor(abstractC10890c.mo43020n());
                    z10 = false;
                    break;
                case 8:
                    c8647n = C10598c.m41933g(abstractC10890c, c5732i);
                    z10 = false;
                    break;
                case 9:
                    f10 = fMo43017h5;
                    int iMo43018k4 = abstractC10890c.mo43018k();
                    if (iMo43018k4 >= C9970e.b.values().length) {
                        c5732i.m25855a("Unsupported matte type: " + iMo43018k4);
                    } else {
                        bVar2 = C9970e.b.values()[iMo43018k4];
                        int i10 = a.f39617a[bVar2.ordinal()];
                        if (i10 == 1) {
                            c5732i.m25855a("Unsupported matte type: Luma");
                        } else if (i10 == 2) {
                            c5732i.m25855a("Unsupported matte type: Luma Inverted");
                        }
                        c5732i.m25872r(1);
                    }
                    fMo43017h5 = f10;
                    z10 = false;
                    break;
                case 10:
                    f10 = fMo43017h5;
                    abstractC10890c.mo43011b();
                    while (abstractC10890c.mo43015f()) {
                        arrayList.add(C10631x.m42005a(abstractC10890c, c5732i));
                    }
                    c5732i.m25872r(arrayList.size());
                    abstractC10890c.mo43013d();
                    fMo43017h5 = f10;
                    z10 = false;
                    break;
                case 11:
                    f10 = fMo43017h5;
                    abstractC10890c.mo43011b();
                    while (abstractC10890c.mo43015f()) {
                        InterfaceC9103c interfaceC9103cM41954a = C10608h.m41954a(abstractC10890c, c5732i);
                        if (interfaceC9103cM41954a != null) {
                            arrayList2.add(interfaceC9103cM41954a);
                        }
                    }
                    abstractC10890c.mo43013d();
                    fMo43017h5 = f10;
                    z10 = false;
                    break;
                case 12:
                    f10 = fMo43017h5;
                    abstractC10890c.mo43012c();
                    while (abstractC10890c.mo43015f()) {
                        int iMo43023s = abstractC10890c.mo43023s(f39615b);
                        if (iMo43023s == 0) {
                            c8643jM41938d = C10600d.m41938d(abstractC10890c, c5732i);
                        } else if (iMo43023s != 1) {
                            abstractC10890c.mo43024u();
                            abstractC10890c.mo43025w();
                        } else {
                            abstractC10890c.mo43011b();
                            if (abstractC10890c.mo43015f()) {
                                c8644kM41923a = C10596b.m41923a(abstractC10890c, c5732i);
                            }
                            while (abstractC10890c.mo43015f()) {
                                abstractC10890c.mo43025w();
                            }
                            abstractC10890c.mo43013d();
                        }
                    }
                    abstractC10890c.mo43014e();
                    fMo43017h5 = f10;
                    z10 = false;
                    break;
                case 13:
                    f10 = fMo43017h5;
                    abstractC10890c.mo43011b();
                    ArrayList arrayList3 = new ArrayList();
                    while (abstractC10890c.mo43015f()) {
                        abstractC10890c.mo43012c();
                        while (abstractC10890c.mo43015f()) {
                            int iMo43023s2 = abstractC10890c.mo43023s(f39616c);
                            if (iMo43023s2 == 0) {
                                int iMo43018k5 = abstractC10890c.mo43018k();
                                if (iMo43018k5 == 29) {
                                    c9101aM41948b = C10602e.m41948b(abstractC10890c, c5732i);
                                } else if (iMo43018k5 == 25) {
                                    c10612jM41965b = new C10614k().m41965b(abstractC10890c, c5732i);
                                }
                            } else if (iMo43023s2 != 1) {
                                abstractC10890c.mo43024u();
                                abstractC10890c.mo43025w();
                            } else {
                                arrayList3.add(abstractC10890c.mo43020n());
                            }
                        }
                        abstractC10890c.mo43014e();
                    }
                    abstractC10890c.mo43013d();
                    c5732i.m25855a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    fMo43017h5 = f10;
                    z10 = false;
                    break;
                case 14:
                    fMo43017h5 = (float) abstractC10890c.mo43017h();
                    z10 = false;
                    break;
                case 15:
                    fMo43017h4 = (float) abstractC10890c.mo43017h();
                    z10 = false;
                    break;
                case 16:
                    f10 = fMo43017h5;
                    fMo43017h2 = (float) (abstractC10890c.mo43017h() * ((double) C11204m.m44119e()));
                    fMo43017h5 = f10;
                    z10 = false;
                    break;
                case 17:
                    f10 = fMo43017h5;
                    fMo43017h3 = (float) (abstractC10890c.mo43017h() * ((double) C11204m.m44119e()));
                    fMo43017h5 = f10;
                    z10 = false;
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    fMo43017h = (float) abstractC10890c.mo43017h();
                    break;
                case 19:
                    fM25860f = (float) abstractC10890c.mo43017h();
                    break;
                case 20:
                    c8635bM41940f = C10600d.m41940f(abstractC10890c, c5732i, z10);
                    break;
                case 21:
                    strMo43020n3 = abstractC10890c.mo43020n();
                    break;
                case 22:
                    zMo43016g = abstractC10890c.mo43016g();
                    break;
                case 23:
                    z11 = abstractC10890c.mo43018k() != 1 ? z10 : true;
                    break;
                case 24:
                    int iMo43018k6 = abstractC10890c.mo43018k();
                    if (iMo43018k6 < EnumC9108h.values().length) {
                        enumC9108h2 = EnumC9108h.values()[iMo43018k6];
                    } else {
                        c5732i.m25855a("Unsupported Blend Mode: " + iMo43018k6);
                        enumC9108h2 = EnumC9108h.NORMAL;
                    }
                    break;
                default:
                    abstractC10890c.mo43024u();
                    abstractC10890c.mo43025w();
                    f10 = fMo43017h5;
                    fMo43017h5 = f10;
                    z10 = false;
                    break;
            }
        }
        float f11 = fMo43017h5;
        abstractC10890c.mo43014e();
        ArrayList arrayList4 = new ArrayList();
        if (fMo43017h > 0.0f) {
            arrayList4.add(new C11670a(c5732i, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fMo43017h)));
        }
        if (fM25860f <= 0.0f) {
            fM25860f = c5732i.m25860f();
        }
        arrayList4.add(new C11670a(c5732i, fValueOf2, fValueOf2, null, fMo43017h, Float.valueOf(fM25860f)));
        arrayList4.add(new C11670a(c5732i, fValueOf, fValueOf, null, fM25860f, Float.valueOf(Float.MAX_VALUE)));
        if (strMo43020n2.endsWith(".ai") || "ai".equals(strMo43020n3)) {
            c5732i.m25855a("Convert your Illustrator layers to shape layers.");
        }
        if (z11 != 0) {
            if (c8647n == null) {
                c8647n = new C8647n();
            }
            c8647n.m35583m(z11);
        }
        return new C9970e(arrayList2, c5732i, strMo43020n2, jMo43018k, aVar, jMo43018k2, strMo43020n, arrayList, c8647n, iMo43018k, iMo43018k2, color, f11, fMo43017h4, fMo43017h2, fMo43017h3, c8643jM41938d, c8644kM41923a, arrayList4, bVar2, c8635bM41940f, zMo43016g, c9101aM41948b, c10612jM41965b, enumC9108h2);
    }
}
