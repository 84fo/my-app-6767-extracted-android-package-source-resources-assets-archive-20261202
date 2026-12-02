package bo;

import java.util.Set;
import jo.C6899a;
import p111eo.C4370l;
import p156go.C5973h;
import p156go.C5974i;
import p156go.InterfaceC5966a;
import p156go.InterfaceC5967b;
import p156go.InterfaceC5968c;
import p156go.InterfaceC5972g;

/* JADX INFO: renamed from: bo.j */
/* JADX INFO: loaded from: classes3.dex */
public class C1376j implements InterfaceC5966a {

    /* JADX INFO: renamed from: a */
    public static final C6899a f5811a;

    /* JADX INFO: renamed from: b */
    public static final C6899a f5812b;

    /* JADX INFO: renamed from: c */
    public static final C6899a f5813c;

    /* JADX INFO: renamed from: d */
    public static final C6899a f5814d;

    /* JADX INFO: renamed from: e */
    public static final C6899a f5815e;

    /* JADX INFO: renamed from: f */
    public static final C6899a f5816f;

    /* JADX INFO: renamed from: bo.j$a */
    public static class a implements InterfaceC5967b {
        @Override // p156go.InterfaceC5967b
        /* JADX INFO: renamed from: a */
        public InterfaceC5966a mo7559a() {
            return new C1376j();
        }

        @Override // p156go.InterfaceC5967b
        /* JADX INFO: renamed from: b */
        public Set<Character> mo7560b() {
            return C1369c.m7557a(new Object[]{'<'});
        }
    }

    static {
        C6899a c6899aM28999b = C6899a.m28995b().m29001d('A', 'Z').m29001d('a', 'z').m28999b();
        f5811a = c6899aM28999b;
        f5812b = c6899aM28999b;
        f5813c = c6899aM28999b.m28997c().m29001d('0', '9').m29000c('-').m28999b();
        C6899a c6899aM28999b2 = c6899aM28999b.m28997c().m29000c('_').m29000c(':').m28999b();
        f5814d = c6899aM28999b2;
        f5815e = c6899aM28999b2.m28997c().m29001d('0', '9').m29000c('.').m29000c('-').m28999b();
        f5816f = C6899a.m28995b().m29000c(' ').m29000c('\t').m29000c('\n').m29000c((char) 11).m29000c('\f').m29000c('\r').m29000c('\"').m29000c('\'').m29000c('=').m29000c('<').m29000c('>').m29000c('`').m28999b();
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC5972g m7564b(C5973h c5973h, C5974i c5974i) {
        String strM24419c = c5974i.m26259d(c5973h, c5974i.m26269o()).m24419c();
        C4370l c4370l = new C4370l();
        c4370l.m21334o(strM24419c);
        return InterfaceC5972g.m26254b(c4370l, c5974i.m26269o());
    }

    /* JADX INFO: renamed from: c */
    public static boolean m7565c(C5974i c5974i) {
        c5974i.m26263h();
        if (!c5974i.m26265j("CDATA[")) {
            return false;
        }
        while (c5974i.m26257b(']') >= 0) {
            if (c5974i.m26265j("]]>")) {
                return true;
            }
            c5974i.m26263h();
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m7566d(C5974i c5974i) {
        c5974i.m26263h();
        if (c5974i.m26261f(f5812b) < 1) {
            return false;
        }
        c5974i.m26261f(f5813c);
        c5974i.m26272r();
        return c5974i.m26264i('>');
    }

    /* JADX INFO: renamed from: e */
    public static boolean m7567e(C5974i c5974i) {
        c5974i.m26263h();
        if (!c5974i.m26264i('-')) {
            return false;
        }
        if (c5974i.m26264i('>') || c5974i.m26265j("->")) {
            return true;
        }
        while (c5974i.m26257b('-') >= 0) {
            if (c5974i.m26265j("-->")) {
                return true;
            }
            c5974i.m26263h();
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m7568f(C5974i c5974i) {
        c5974i.m26261f(f5811a);
        if (c5974i.m26272r() <= 0 || c5974i.m26257b('>') < 0) {
            return false;
        }
        c5974i.m26263h();
        return true;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x006b -> B:4:0x0010). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:6:0x0013
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: renamed from: g */
    public static boolean m7569g(p156go.C5974i r4) {
        /*
            r4.m26263h()
            jo.a r0 = bo.C1376j.f5813c
            r4.m26261f(r0)
            int r0 = r4.m26272r()
            r1 = 0
            r2 = 1
            if (r0 < r2) goto L12
        L10:
            r0 = r2
            goto L13
        L12:
            r0 = r1
        L13:
            if (r0 == 0) goto L6e
            jo.a r0 = bo.C1376j.f5814d
            int r0 = r4.m26261f(r0)
            if (r0 < r2) goto L6e
            jo.a r0 = bo.C1376j.f5815e
            r4.m26261f(r0)
            int r0 = r4.m26272r()
            if (r0 < r2) goto L2a
            r0 = r2
            goto L2b
        L2a:
            r0 = r1
        L2b:
            r3 = 61
            boolean r3 = r4.m26264i(r3)
            if (r3 == 0) goto L13
            r4.m26272r()
            char r0 = r4.m26266l()
            r3 = 39
            if (r0 != r3) goto L4c
            r4.m26263h()
            int r0 = r4.m26257b(r3)
            if (r0 >= 0) goto L48
            return r1
        L48:
            r4.m26263h()
            goto L67
        L4c:
            r3 = 34
            if (r0 != r3) goto L5e
            r4.m26263h()
            int r0 = r4.m26257b(r3)
            if (r0 >= 0) goto L5a
            return r1
        L5a:
            r4.m26263h()
            goto L67
        L5e:
            jo.a r0 = bo.C1376j.f5816f
            int r0 = r4.m26258c(r0)
            if (r0 > 0) goto L67
            return r1
        L67:
            int r0 = r4.m26272r()
            if (r0 < r2) goto L12
            goto L10
        L6e:
            r0 = 47
            r4.m26264i(r0)
            r0 = 62
            boolean r4 = r4.m26264i(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: bo.C1376j.m7569g(go.i):boolean");
    }

    /* JADX INFO: renamed from: h */
    public static boolean m7570h(C5974i c5974i) {
        c5974i.m26263h();
        while (c5974i.m26257b('?') > 0) {
            c5974i.m26263h();
            if (c5974i.m26264i('>')) {
                return true;
            }
        }
        return false;
    }

    @Override // p156go.InterfaceC5966a
    /* JADX INFO: renamed from: a */
    public InterfaceC5972g mo7558a(InterfaceC5968c interfaceC5968c) {
        C5974i c5974iMo5269a = interfaceC5968c.mo5269a();
        C5973h c5973hM26269o = c5974iMo5269a.m26269o();
        c5974iMo5269a.m26263h();
        char cM26266l = c5974iMo5269a.m26266l();
        if (f5812b.mo28996a(cM26266l)) {
            if (m7569g(c5974iMo5269a)) {
                return m7564b(c5973hM26269o, c5974iMo5269a);
            }
        } else if (cM26266l == '/') {
            if (m7566d(c5974iMo5269a)) {
                return m7564b(c5973hM26269o, c5974iMo5269a);
            }
        } else if (cM26266l == '?') {
            if (m7570h(c5974iMo5269a)) {
                return m7564b(c5973hM26269o, c5974iMo5269a);
            }
        } else if (cM26266l == '!') {
            c5974iMo5269a.m26263h();
            char cM26266l2 = c5974iMo5269a.m26266l();
            if (cM26266l2 == '-') {
                if (m7567e(c5974iMo5269a)) {
                    return m7564b(c5973hM26269o, c5974iMo5269a);
                }
            } else if (cM26266l2 == '[') {
                if (m7565c(c5974iMo5269a)) {
                    return m7564b(c5973hM26269o, c5974iMo5269a);
                }
            } else if (f5811a.mo28996a(cM26266l2) && m7568f(c5974iMo5269a)) {
                return m7564b(c5973hM26269o, c5974iMo5269a);
            }
        }
        return InterfaceC5972g.m26253a();
    }
}
