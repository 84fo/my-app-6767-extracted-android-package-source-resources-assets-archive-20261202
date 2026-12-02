package ao;

import co.C1683f;
import fo.C5275i;
import fo.C5276j;
import fo.EnumC5267a;
import fo.InterfaceC5268b;
import fo.InterfaceC5270d;
import io.InterfaceC6623a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jo.C6902d;
import p111eo.AbstractC4355a;
import p111eo.AbstractC4375q;
import p111eo.C4357b;
import p111eo.C4360c0;
import p111eo.C4363e;
import p111eo.C4364f;
import p111eo.C4366h;
import p111eo.C4368j;
import p111eo.C4369k;
import p111eo.C4372n;
import p111eo.C4381w;
import p111eo.C4383y;
import p156go.InterfaceC5967b;
import p156go.InterfaceC5970e;
import p178ho.AbstractC6258f;
import p178ho.C6255c;
import p178ho.InterfaceC6256d;
import p178ho.InterfaceC6257e;
import p178ho.InterfaceC6259g;
import p178ho.InterfaceC6260h;

/* JADX INFO: renamed from: ao.k */
/* JADX INFO: loaded from: classes3.dex */
public class C0861k implements InterfaceC6260h {

    /* JADX INFO: renamed from: v */
    public static final Set<Class<? extends AbstractC4355a>> f3955v = new LinkedHashSet(C0860j.m5191a(new Object[]{C4357b.class, C4368j.class, C4366h.class, C4369k.class, C4360c0.class, AbstractC4375q.class, C4372n.class}));

    /* JADX INFO: renamed from: w */
    public static final Map<Class<? extends AbstractC4355a>, InterfaceC6257e> f3956w;

    /* JADX INFO: renamed from: a */
    public C5275i f3957a;

    /* JADX INFO: renamed from: e */
    public boolean f3961e;

    /* JADX INFO: renamed from: i */
    public boolean f3965i;

    /* JADX INFO: renamed from: j */
    public final List<InterfaceC6257e> f3966j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC5270d f3967k;

    /* JADX INFO: renamed from: l */
    public final List<InterfaceC5967b> f3968l;

    /* JADX INFO: renamed from: m */
    public final List<InterfaceC6623a> f3969m;

    /* JADX INFO: renamed from: n */
    public final List<InterfaceC5970e> f3970n;

    /* JADX INFO: renamed from: o */
    public final Set<Character> f3971o;

    /* JADX INFO: renamed from: p */
    public final EnumC5267a f3972p;

    /* JADX INFO: renamed from: q */
    public final int f3973q;

    /* JADX INFO: renamed from: r */
    public final C0858h f3974r;

    /* JADX INFO: renamed from: b */
    public int f3958b = -1;

    /* JADX INFO: renamed from: c */
    public int f3959c = 0;

    /* JADX INFO: renamed from: d */
    public int f3960d = 0;

    /* JADX INFO: renamed from: f */
    public int f3962f = 0;

    /* JADX INFO: renamed from: g */
    public int f3963g = 0;

    /* JADX INFO: renamed from: h */
    public int f3964h = 0;

    /* JADX INFO: renamed from: s */
    public final C0856f f3975s = new C0856f();

    /* JADX INFO: renamed from: t */
    public final List<b> f3976t = new ArrayList();

    /* JADX INFO: renamed from: u */
    public final List<InterfaceC6256d> f3977u = new ArrayList();

    /* JADX INFO: renamed from: ao.k$a */
    public static class a implements InterfaceC6259g {

        /* JADX INFO: renamed from: a */
        public final InterfaceC6256d f3978a;

        public a(InterfaceC6256d interfaceC6256d) {
            this.f3978a = interfaceC6256d;
        }

        @Override // p178ho.InterfaceC6259g
        /* JADX INFO: renamed from: a */
        public InterfaceC6256d mo5221a() {
            return this.f3978a;
        }

        @Override // p178ho.InterfaceC6259g
        /* JADX INFO: renamed from: b */
        public C5276j mo5222b() {
            InterfaceC6256d interfaceC6256d = this.f3978a;
            return interfaceC6256d instanceof C0876z ? ((C0876z) interfaceC6256d).m5315k() : C5276j.m24415b();
        }
    }

    /* JADX INFO: renamed from: ao.k$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC6256d f3979a;

        /* JADX INFO: renamed from: b */
        public int f3980b;

        public b(InterfaceC6256d interfaceC6256d, int i10) {
            this.f3979a = interfaceC6256d;
            this.f3980b = i10;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put(C4357b.class, new C0853c.a());
        map.put(C4368j.class, new C0863m.a());
        map.put(C4366h.class, new C0862l.a());
        map.put(C4369k.class, new C0864n.a());
        map.put(C4360c0.class, new C0852b0.a());
        map.put(AbstractC4375q.class, new C0874x.a());
        map.put(C4372n.class, new C0866p.a());
        f3956w = Collections.unmodifiableMap(map);
    }

    public C0861k(List<InterfaceC6257e> list, InterfaceC5270d interfaceC5270d, List<InterfaceC5967b> list2, List<InterfaceC6623a> list3, List<InterfaceC5970e> list4, Set<Character> set, EnumC5267a enumC5267a, int i10) {
        this.f3966j = list;
        this.f3967k = interfaceC5270d;
        this.f3968l = list2;
        this.f3969m = list3;
        this.f3970n = list4;
        this.f3971o = set;
        this.f3972p = enumC5267a;
        this.f3973q = i10;
        C0858h c0858h = new C0858h();
        this.f3974r = c0858h;
        m5204g(new b(c0858h, 0));
    }

    /* JADX INFO: renamed from: m */
    public static List<InterfaceC6257e> m5192m(List<InterfaceC6257e> list, Set<Class<? extends AbstractC4355a>> set) {
        ArrayList arrayList = new ArrayList(list);
        Iterator<Class<? extends AbstractC4355a>> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(f3956w.get(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: t */
    public static Set<Class<? extends AbstractC4355a>> m5193t() {
        return f3955v;
    }

    /* JADX INFO: renamed from: x */
    public static String m5194x(String str) {
        return str.indexOf(0) == -1 ? str : str.replace((char) 0, (char) 65533);
    }

    /* JADX INFO: renamed from: A */
    public final void m5195A(String str, int i10) {
        this.f3958b++;
        this.f3959c = 0;
        this.f3960d = 0;
        this.f3961e = false;
        String strM5194x = m5194x(str);
        this.f3957a = C5275i.m24411c(strM5194x, this.f3972p != EnumC5267a.NONE ? C4383y.m21364e(this.f3958b, 0, i10, strM5194x.length()) : null);
    }

    /* JADX INFO: renamed from: B */
    public final void m5196B(int i10) {
        int i11;
        int i12 = this.f3963g;
        if (i10 >= i12) {
            this.f3959c = this.f3962f;
            this.f3960d = i12;
        }
        int length = this.f3957a.m24412a().length();
        while (true) {
            i11 = this.f3960d;
            if (i11 >= i10 || this.f3959c == length) {
                break;
            } else {
                m5209l();
            }
        }
        if (i11 <= i10) {
            this.f3961e = false;
            return;
        }
        this.f3959c--;
        this.f3960d = i10;
        this.f3961e = true;
    }

    /* JADX INFO: renamed from: C */
    public final void m5197C(int i10) {
        int i11 = this.f3962f;
        if (i10 >= i11) {
            this.f3959c = i11;
            this.f3960d = this.f3963g;
        }
        int length = this.f3957a.m24412a().length();
        while (true) {
            int i12 = this.f3959c;
            if (i12 >= i10 || i12 == length) {
                break;
            } else {
                m5209l();
            }
        }
        this.f3961e = false;
    }

    @Override // p178ho.InterfaceC6260h
    /* JADX INFO: renamed from: a */
    public boolean mo5198a() {
        return this.f3965i;
    }

    @Override // p178ho.InterfaceC6260h
    /* JADX INFO: renamed from: b */
    public C5275i mo5199b() {
        return this.f3957a;
    }

    @Override // p178ho.InterfaceC6260h
    /* JADX INFO: renamed from: c */
    public int mo5200c() {
        return this.f3960d;
    }

    @Override // p178ho.InterfaceC6260h
    /* JADX INFO: renamed from: d */
    public int mo5201d() {
        return this.f3964h;
    }

    @Override // p178ho.InterfaceC6260h
    /* JADX INFO: renamed from: e */
    public int mo5202e() {
        return this.f3962f;
    }

    @Override // p178ho.InterfaceC6260h
    /* JADX INFO: renamed from: f */
    public InterfaceC6256d mo5203f() {
        List<b> list = this.f3976t;
        return list.get(list.size() - 1).f3979a;
    }

    /* JADX INFO: renamed from: g */
    public final void m5204g(b bVar) {
        this.f3976t.add(bVar);
    }

    @Override // p178ho.InterfaceC6260h
    public int getIndex() {
        return this.f3959c;
    }

    /* JADX INFO: renamed from: h */
    public final void m5205h(b bVar) {
        while (!mo5203f().mo5167g(bVar.f3979a.mo5162f())) {
            m5210n(1);
        }
        mo5203f().mo5162f().mo21344c(bVar.f3979a.mo5162f());
        m5204g(bVar);
    }

    /* JADX INFO: renamed from: i */
    public final void m5206i(InterfaceC6256d interfaceC6256d) {
        Iterator<C4363e<?>> it = interfaceC6256d.mo5314i().iterator();
        while (it.hasNext()) {
            this.f3975s.m5179a(it.next());
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m5207j() {
        CharSequence charSequenceM24412a;
        if (this.f3961e) {
            CharSequence charSequenceSubSequence = this.f3957a.m24412a().subSequence(this.f3959c + 1, this.f3957a.m24412a().length());
            int iM9132a = C1683f.m9132a(this.f3960d);
            StringBuilder sb2 = new StringBuilder(charSequenceSubSequence.length() + iM9132a);
            for (int i10 = 0; i10 < iM9132a; i10++) {
                sb2.append(' ');
            }
            sb2.append(charSequenceSubSequence);
            charSequenceM24412a = sb2.toString();
        } else {
            charSequenceM24412a = this.f3959c == 0 ? this.f3957a.m24412a() : this.f3957a.m24412a().subSequence(this.f3959c, this.f3957a.m24412a().length());
        }
        mo5203f().mo5229c(C5275i.m24411c(charSequenceM24412a, (this.f3972p != EnumC5267a.BLOCKS_AND_INLINES || this.f3959c >= this.f3957a.m24413b().m21367c()) ? null : this.f3957a.m24413b().m21369f(this.f3959c)));
        m5208k();
    }

    /* JADX INFO: renamed from: k */
    public final void m5208k() {
        if (this.f3972p != EnumC5267a.NONE) {
            for (int i10 = 1; i10 < this.f3976t.size(); i10++) {
                b bVar = this.f3976t.get(i10);
                int iMin = Math.min(bVar.f3980b, this.f3959c);
                if (this.f3957a.m24412a().length() - iMin != 0) {
                    bVar.f3979a.mo5312d(this.f3957a.m24413b().m21369f(iMin));
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m5209l() {
        char cCharAt = this.f3957a.m24412a().charAt(this.f3959c);
        this.f3959c++;
        if (cCharAt != '\t') {
            this.f3960d++;
        } else {
            int i10 = this.f3960d;
            this.f3960d = i10 + C1683f.m9132a(i10);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m5210n(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            InterfaceC6256d interfaceC6256d = m5211o().f3979a;
            m5212p(interfaceC6256d);
            this.f3977u.add(interfaceC6256d);
        }
    }

    /* JADX INFO: renamed from: o */
    public final b m5211o() {
        List<b> list = this.f3976t;
        return list.remove(list.size() - 1);
    }

    /* JADX INFO: renamed from: p */
    public final void m5212p(InterfaceC6256d interfaceC6256d) {
        m5206i(interfaceC6256d);
        interfaceC6256d.mo5230h();
    }

    /* JADX INFO: renamed from: q */
    public final C4364f m5213q() {
        m5210n(this.f3976t.size());
        m5219y();
        return this.f3974r.mo5162f();
    }

    /* JADX INFO: renamed from: r */
    public final C0854d m5214r(InterfaceC6256d interfaceC6256d) {
        if (this.f3976t.size() > this.f3973q) {
            return null;
        }
        a aVar = new a(interfaceC6256d);
        Iterator<InterfaceC6257e> it = this.f3966j.iterator();
        while (it.hasNext()) {
            AbstractC6258f abstractC6258fMo5163a = it.next().mo5163a(this, aVar);
            if (abstractC6258fMo5163a instanceof C0854d) {
                return (C0854d) abstractC6258fMo5163a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public final void m5215s() {
        int i10 = this.f3959c;
        int i11 = this.f3960d;
        this.f3965i = true;
        int length = this.f3957a.m24412a().length();
        while (i10 < length) {
            char cCharAt = this.f3957a.m24412a().charAt(i10);
            if (cCharAt == '\t') {
                i10++;
                i11 += 4 - (i11 % 4);
            } else if (cCharAt != ' ') {
                this.f3965i = false;
                break;
            } else {
                i10++;
                i11++;
            }
        }
        this.f3962f = i10;
        this.f3963g = i11;
        this.f3964h = i11 - this.f3960d;
    }

    /* JADX INFO: renamed from: u */
    public C4364f m5216u(String str) {
        int i10 = 0;
        while (true) {
            int iM29003b = C6902d.m29003b(str, i10);
            if (iM29003b == -1) {
                break;
            }
            m5217v(str.substring(i10, iM29003b), i10);
            i10 = iM29003b + 1;
            if (i10 < str.length() && str.charAt(iM29003b) == '\r' && str.charAt(i10) == '\n') {
                i10 = iM29003b + 2;
            }
        }
        if (!str.isEmpty() && (i10 == 0 || i10 < str.length())) {
            m5217v(str.substring(i10), i10);
        }
        return m5213q();
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0116  */
    /* JADX INFO: renamed from: v */
    public final void m5217v(String str, int i10) {
        List<C4383y> listM5218w;
        m5195A(str, i10);
        int i11 = 1;
        for (int i12 = 1; i12 < this.f3976t.size(); i12++) {
            b bVar = this.f3976t.get(i12);
            InterfaceC6256d interfaceC6256d = bVar.f3979a;
            m5215s();
            C6255c c6255cMo5161a = interfaceC6256d.mo5161a(this);
            if (!(c6255cMo5161a instanceof C0851b)) {
                break;
            }
            C0851b c0851b = (C0851b) c6255cMo5161a;
            bVar.f3980b = getIndex();
            if (c0851b.m5158g()) {
                m5208k();
                m5210n(this.f3976t.size() - i12);
                return;
            }
            if (c0851b.m5157f() != -1) {
                m5197C(c0851b.m5157f());
            } else if (c0851b.m5156e() != -1) {
                m5196B(c0851b.m5156e());
            }
            i11++;
        }
        int size = this.f3976t.size() - i11;
        interfaceC6256d = this.f3976t.get(i11 - 1).f3979a;
        int i13 = this.f3959c;
        boolean zMo5166b = (interfaceC6256d.mo5162f() instanceof C4381w) || interfaceC6256d.mo5166b();
        boolean z10 = false;
        while (zMo5166b) {
            i13 = this.f3959c;
            m5215s();
            if (mo5198a() || (this.f3964h < C1683f.f7270a && C6902d.m29006e(this.f3957a.m24412a(), this.f3962f))) {
                m5197C(this.f3962f);
                break;
            }
            C0854d c0854dM5214r = m5214r(interfaceC6256d);
            if (c0854dM5214r == null) {
                m5197C(this.f3962f);
                break;
            }
            int index = getIndex();
            if (size > 0) {
                m5210n(size);
                size = 0;
            }
            if (c0854dM5214r.m5174h() != -1) {
                m5197C(c0854dM5214r.m5174h());
            } else if (c0854dM5214r.m5173g() != -1) {
                m5196B(c0854dM5214r.m5173g());
            }
            if (c0854dM5214r.m5175i() >= 1 || c0854dM5214r.m5176j()) {
                InterfaceC6256d interfaceC6256dMo5203f = mo5203f();
                if (interfaceC6256dMo5203f instanceof C0876z) {
                    listM5218w = m5220z(c0854dM5214r.m5176j() ? Integer.MAX_VALUE : c0854dM5214r.m5175i(), (C0876z) interfaceC6256dMo5203f);
                } else if (c0854dM5214r.m5176j()) {
                    listM5218w = m5218w(interfaceC6256dMo5203f);
                } else {
                    listM5218w = null;
                }
            } else {
                listM5218w = null;
            }
            for (InterfaceC6256d interfaceC6256d2 : c0854dM5214r.m5172f()) {
                m5205h(new b(interfaceC6256d2, index));
                if (listM5218w != null) {
                    interfaceC6256d2.mo5162f().m21354l(listM5218w);
                }
                zMo5166b = interfaceC6256d2.mo5166b();
            }
            z10 = true;
        }
        if (!z10 && !mo5198a() && mo5203f().mo5313e()) {
            List<b> list = this.f3976t;
            list.get(list.size() - 1).f3980b = i13;
            m5207j();
            return;
        }
        if (size > 0) {
            m5210n(size);
        }
        if (!interfaceC6256d2.mo5166b()) {
            m5207j();
        } else if (mo5198a()) {
            m5208k();
        } else {
            m5205h(new b(new C0876z(), i13));
            m5207j();
        }
    }

    /* JADX INFO: renamed from: w */
    public final List<C4383y> m5218w(InterfaceC6256d interfaceC6256d) {
        m5211o();
        interfaceC6256d.mo5230h();
        interfaceC6256d.mo5162f().m21355n();
        return interfaceC6256d.mo5162f().m21351h();
    }

    /* JADX INFO: renamed from: y */
    public final void m5219y() {
        InterfaceC5268b interfaceC5268bMo24394a = this.f3967k.mo24394a(new C0867q(this.f3968l, this.f3969m, this.f3970n, this.f3971o, this.f3975s));
        Iterator<InterfaceC6256d> it = this.f3977u.iterator();
        while (it.hasNext()) {
            it.next().mo5237j(interfaceC5268bMo24394a);
        }
    }

    /* JADX INFO: renamed from: z */
    public final List<C4383y> m5220z(int i10, C0876z c0876z) {
        List<C4383y> listM5316l = c0876z.m5316l(i10);
        m5210n(1);
        return listM5316l;
    }
}
