package fo;

import ao.C0856f;
import ao.C0861k;
import ao.C0867q;
import ao.C0871u;
import io.InterfaceC6623a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import p111eo.AbstractC4355a;
import p111eo.AbstractC4377s;
import p156go.InterfaceC5967b;
import p156go.InterfaceC5970e;
import p178ho.InterfaceC6257e;

/* JADX INFO: renamed from: fo.f */
/* JADX INFO: loaded from: classes3.dex */
public class C5272f {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC6257e> f20825a;

    /* JADX INFO: renamed from: b */
    public final List<InterfaceC5967b> f20826b;

    /* JADX INFO: renamed from: c */
    public final List<InterfaceC6623a> f20827c;

    /* JADX INFO: renamed from: d */
    public final List<InterfaceC5970e> f20828d;

    /* JADX INFO: renamed from: e */
    public final Set<Character> f20829e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC5270d f20830f;

    /* JADX INFO: renamed from: g */
    public final List<InterfaceC5274h> f20831g;

    /* JADX INFO: renamed from: h */
    public final EnumC5267a f20832h;

    /* JADX INFO: renamed from: i */
    public final int f20833i;

    /* JADX INFO: renamed from: fo.f$a */
    public static class a {

        /* JADX INFO: renamed from: h */
        public InterfaceC5270d f20841h;

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC6257e> f20834a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final List<InterfaceC5967b> f20835b = new ArrayList();

        /* JADX INFO: renamed from: c */
        public final List<InterfaceC6623a> f20836c = new ArrayList();

        /* JADX INFO: renamed from: d */
        public final List<InterfaceC5970e> f20837d = new ArrayList();

        /* JADX INFO: renamed from: e */
        public final List<InterfaceC5274h> f20838e = new ArrayList();

        /* JADX INFO: renamed from: f */
        public final Set<Character> f20839f = new HashSet();

        /* JADX INFO: renamed from: g */
        public Set<Class<? extends AbstractC4355a>> f20840g = C0861k.m5193t();

        /* JADX INFO: renamed from: i */
        public EnumC5267a f20842i = EnumC5267a.NONE;

        /* JADX INFO: renamed from: j */
        public int f20843j = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: k */
        public C5272f m24408k() {
            return new C5272f(this);
        }

        /* JADX INFO: renamed from: l */
        public final InterfaceC5270d m24409l() {
            InterfaceC5270d interfaceC5270d = this.f20841h;
            return interfaceC5270d != null ? interfaceC5270d : new InterfaceC5270d() { // from class: fo.e
                @Override // fo.InterfaceC5270d
                /* JADX INFO: renamed from: a */
                public final InterfaceC5268b mo24394a(InterfaceC5269c interfaceC5269c) {
                    return new C0871u(interfaceC5269c);
                }
            };
        }
    }

    /* JADX INFO: renamed from: a */
    public final C0861k m24395a() {
        return new C0861k(this.f20825a, this.f20830f, this.f20826b, this.f20827c, this.f20828d, this.f20829e, this.f20832h, this.f20833i);
    }

    /* JADX INFO: renamed from: b */
    public AbstractC4377s m24396b(String str) {
        Objects.requireNonNull(str, "input must not be null");
        return m24397c(m24395a().m5216u(str));
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC4377s m24397c(AbstractC4377s abstractC4377s) {
        Iterator<InterfaceC5274h> it = this.f20831g.iterator();
        while (it.hasNext()) {
            abstractC4377s = it.next().m24410a(abstractC4377s);
        }
        return abstractC4377s;
    }

    public C5272f(a aVar) {
        this.f20825a = C0861k.m5192m(aVar.f20834a, aVar.f20840g);
        InterfaceC5270d interfaceC5270dM24409l = aVar.m24409l();
        this.f20830f = interfaceC5270dM24409l;
        this.f20831g = aVar.f20838e;
        List<InterfaceC5967b> list = aVar.f20835b;
        this.f20826b = list;
        List<InterfaceC6623a> list2 = aVar.f20836c;
        this.f20827c = list2;
        List<InterfaceC5970e> list3 = aVar.f20837d;
        this.f20828d = list3;
        Set<Character> set = aVar.f20839f;
        this.f20829e = set;
        this.f20832h = aVar.f20842i;
        this.f20833i = aVar.f20843j;
        interfaceC5270dM24409l.mo24394a(new C0867q(list, list2, list3, set, new C0856f()));
    }
}
