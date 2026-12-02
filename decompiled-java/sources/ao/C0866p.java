package ao;

import co.C1683f;
import fo.C5275i;
import java.util.ArrayList;
import java.util.List;
import jo.C6902d;
import p111eo.AbstractC4355a;
import p111eo.C4372n;
import p111eo.C4381w;
import p178ho.AbstractC6253a;
import p178ho.AbstractC6254b;
import p178ho.AbstractC6258f;
import p178ho.C6255c;
import p178ho.InterfaceC6259g;
import p178ho.InterfaceC6260h;

/* JADX INFO: renamed from: ao.p */
/* JADX INFO: loaded from: classes3.dex */
public class C0866p extends AbstractC6253a {

    /* JADX INFO: renamed from: a */
    public final C4372n f3993a = new C4372n();

    /* JADX INFO: renamed from: b */
    public final List<CharSequence> f3994b = new ArrayList();

    /* JADX INFO: renamed from: ao.p$a */
    public static class a extends AbstractC6254b {
        @Override // p178ho.InterfaceC6257e
        /* JADX INFO: renamed from: a */
        public AbstractC6258f mo5163a(InterfaceC6260h interfaceC6260h, InterfaceC6259g interfaceC6259g) {
            return (interfaceC6260h.mo5201d() < C1683f.f7270a || interfaceC6260h.mo5198a() || (interfaceC6260h.mo5203f().mo5162f() instanceof C4381w)) ? AbstractC6258f.m27111c() : AbstractC6258f.m27112d(new C0866p()).mo5169a(interfaceC6260h.mo5200c() + C1683f.f7270a);
        }
    }

    @Override // p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: a */
    public C6255c mo5161a(InterfaceC6260h interfaceC6260h) {
        if (interfaceC6260h.mo5201d() >= C1683f.f7270a) {
            return C6255c.m27107a(interfaceC6260h.mo5200c() + C1683f.f7270a);
        }
        return interfaceC6260h.mo5198a() ? C6255c.m27108b(interfaceC6260h.mo5202e()) : C6255c.m27110d();
    }

    @Override // p178ho.AbstractC6253a, p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: c */
    public void mo5229c(C5275i c5275i) {
        this.f3994b.add(c5275i.m24412a());
    }

    @Override // p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: f */
    public AbstractC4355a mo5162f() {
        return this.f3993a;
    }

    @Override // p178ho.AbstractC6253a, p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: h */
    public void mo5230h() {
        int size = this.f3994b.size() - 1;
        while (size >= 0 && C6902d.m29005d(this.f3994b.get(size))) {
            size--;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < size + 1; i10++) {
            sb2.append(this.f3994b.get(i10));
            sb2.append('\n');
        }
        this.f3993a.m21337q(sb2.toString());
    }
}
