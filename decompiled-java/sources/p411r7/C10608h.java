package p411r7;

import p151g7.C5732i;
import p327o7.InterfaceC9103c;
import p440s7.AbstractC10890c;
import p454t7.C11196e;

/* JADX INFO: renamed from: r7.h */
/* JADX INFO: loaded from: classes3.dex */
public class C10608h {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39573a = AbstractC10890c.a.m43028a("ty", "d");

    /* JADX INFO: renamed from: a */
    public static InterfaceC9103c m41954a(AbstractC10890c abstractC10890c, C5732i c5732i) {
        InterfaceC9103c interfaceC9103cM41950a;
        String strMo43020n;
        abstractC10890c.mo43012c();
        byte b = 2;
        int iMo43018k = 2;
        while (true) {
            interfaceC9103cM41950a = null;
            if (!abstractC10890c.mo43015f()) {
                strMo43020n = null;
                break;
            }
            int iMo43023s = abstractC10890c.mo43023s(f39573a);
            if (iMo43023s == 0) {
                strMo43020n = abstractC10890c.mo43020n();
                break;
            }
            if (iMo43023s != 1) {
                abstractC10890c.mo43024u();
                abstractC10890c.mo43025w();
            } else {
                iMo43018k = abstractC10890c.mo43018k();
            }
        }
        if (strMo43020n == null) {
            return null;
        }
        switch (strMo43020n.hashCode()) {
            case 3239:
                b = !strMo43020n.equals("el") ? (byte) -1 : (byte) 0;
                break;
            case 3270:
                b = !strMo43020n.equals("fl") ? (byte) -1 : (byte) 1;
                break;
            case 3295:
                if (!strMo43020n.equals("gf")) {
                    b = -1;
                }
                break;
            case 3307:
                b = !strMo43020n.equals("gr") ? (byte) -1 : (byte) 3;
                break;
            case 3308:
                b = !strMo43020n.equals("gs") ? (byte) -1 : (byte) 4;
                break;
            case 3488:
                b = !strMo43020n.equals("mm") ? (byte) -1 : (byte) 5;
                break;
            case 3633:
                b = !strMo43020n.equals("rc") ? (byte) -1 : (byte) 6;
                break;
            case 3634:
                b = !strMo43020n.equals("rd") ? (byte) -1 : (byte) 7;
                break;
            case 3646:
                b = !strMo43020n.equals("rp") ? (byte) -1 : (byte) 8;
                break;
            case 3669:
                b = !strMo43020n.equals("sh") ? (byte) -1 : (byte) 9;
                break;
            case 3679:
                b = !strMo43020n.equals("sr") ? (byte) -1 : (byte) 10;
                break;
            case 3681:
                b = !strMo43020n.equals("st") ? (byte) -1 : (byte) 11;
                break;
            case 3705:
                b = !strMo43020n.equals("tm") ? (byte) -1 : (byte) 12;
                break;
            case 3710:
                b = !strMo43020n.equals("tr") ? (byte) -1 : (byte) 13;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                interfaceC9103cM41950a = C10604f.m41950a(abstractC10890c, c5732i, iMo43018k);
                break;
            case 1:
                interfaceC9103cM41950a = C10611i0.m41957a(abstractC10890c, c5732i);
                break;
            case 2:
                interfaceC9103cM41950a = C10623p.m41977a(abstractC10890c, c5732i);
                break;
            case 3:
                interfaceC9103cM41950a = C10613j0.m41963a(abstractC10890c, c5732i);
                break;
            case 4:
                interfaceC9103cM41950a = C10624q.m41978a(abstractC10890c, c5732i);
                break;
            case 5:
                interfaceC9103cM41950a = C10632y.m42006a(abstractC10890c);
                c5732i.m25855a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                interfaceC9103cM41950a = C10601d0.m41946a(abstractC10890c, c5732i);
                break;
            case 7:
                interfaceC9103cM41950a = C10605f0.m41951a(abstractC10890c, c5732i);
                break;
            case 8:
                interfaceC9103cM41950a = C10603e0.m41949a(abstractC10890c, c5732i);
                break;
            case 9:
                interfaceC9103cM41950a = C10615k0.m41966a(abstractC10890c, c5732i);
                break;
            case 10:
                interfaceC9103cM41950a = C10599c0.m41934a(abstractC10890c, c5732i, iMo43018k);
                break;
            case 11:
                interfaceC9103cM41950a = C10617l0.m41968a(abstractC10890c, c5732i);
                break;
            case 12:
                interfaceC9103cM41950a = C10619m0.m41970a(abstractC10890c, c5732i);
                break;
            case 13:
                interfaceC9103cM41950a = C10598c.m41933g(abstractC10890c, c5732i);
                break;
            default:
                C11196e.m44056c("Unknown shape type " + strMo43020n);
                break;
        }
        while (abstractC10890c.mo43015f()) {
            abstractC10890c.mo43025w();
        }
        abstractC10890c.mo43014e();
        return interfaceC9103cM41950a;
    }
}
