package lt;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p111eo.AbstractC4377s;
import p111eo.C4356a0;
import p111eo.C4357b;
import p111eo.C4358b0;
import p111eo.C4359c;
import p111eo.C4360c0;
import p111eo.C4361d;
import p111eo.C4364f;
import p111eo.C4365g;
import p111eo.C4366h;
import p111eo.C4367i;
import p111eo.C4368j;
import p111eo.C4369k;
import p111eo.C4370l;
import p111eo.C4371m;
import p111eo.C4372n;
import p111eo.C4373o;
import p111eo.C4374p;
import p111eo.C4376r;
import p111eo.C4380v;
import p111eo.C4381w;
import p111eo.C4382x;

/* JADX INFO: renamed from: lt.o */
/* JADX INFO: loaded from: classes3.dex */
public class C7704o implements InterfaceC7702m {

    /* JADX INFO: renamed from: a */
    public final C7696g f29330a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7707r f29331b;

    /* JADX INFO: renamed from: c */
    public final C7710u f29332c;

    /* JADX INFO: renamed from: d */
    public final Map<Class<? extends AbstractC4377s>, InterfaceC7702m.c<? extends AbstractC4377s>> f29333d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC7702m.a f29334e;

    /* JADX INFO: renamed from: lt.o$a */
    public static class a implements InterfaceC7702m.b {

        /* JADX INFO: renamed from: a */
        public final Map<Class<? extends AbstractC4377s>, InterfaceC7702m.c<? extends AbstractC4377s>> f29335a = new HashMap();

        /* JADX INFO: renamed from: b */
        public InterfaceC7702m.a f29336b;

        @Override // lt.InterfaceC7702m.b
        @NonNull
        /* JADX INFO: renamed from: a */
        public InterfaceC7702m mo31818a(@NonNull C7696g c7696g, @NonNull InterfaceC7707r interfaceC7707r) {
            InterfaceC7702m.a c7691b = this.f29336b;
            if (c7691b == null) {
                c7691b = new C7691b();
            }
            return new C7704o(c7696g, interfaceC7707r, new C7710u(), Collections.unmodifiableMap(this.f29335a), c7691b);
        }

        @Override // lt.InterfaceC7702m.b
        @NonNull
        /* JADX INFO: renamed from: b */
        public <N extends AbstractC4377s> InterfaceC7702m.b mo31819b(@NonNull Class<N> cls, InterfaceC7702m.c<? super N> cVar) {
            if (cVar == null) {
                this.f29335a.remove(cls);
                return this;
            }
            this.f29335a.put(cls, cVar);
            return this;
        }
    }

    public C7704o(@NonNull C7696g c7696g, @NonNull InterfaceC7707r interfaceC7707r, @NonNull C7710u c7710u, @NonNull Map<Class<? extends AbstractC4377s>, InterfaceC7702m.c<? extends AbstractC4377s>> map, @NonNull InterfaceC7702m.a aVar) {
        this.f29330a = c7696g;
        this.f29331b = interfaceC7707r;
        this.f29332c = c7710u;
        this.f29333d = map;
        this.f29334e = aVar;
    }

    @Override // p111eo.InterfaceC4362d0
    /* JADX INFO: renamed from: A */
    public void mo21295A(C4360c0 c4360c0) {
        m31824G(c4360c0);
    }

    @Override // p111eo.InterfaceC4362d0
    /* JADX INFO: renamed from: B */
    public void mo21296B(C4371m c4371m) {
        m31824G(c4371m);
    }

    @Override // p111eo.InterfaceC4362d0
    /* JADX INFO: renamed from: C */
    public void mo21297C(C4364f c4364f) {
        m31824G(c4364f);
    }

    @Override // p111eo.InterfaceC4362d0
    /* JADX INFO: renamed from: D */
    public void mo21298D(C4365g c4365g) {
        m31824G(c4365g);
    }

    @Override // lt.InterfaceC7702m
    /* JADX INFO: renamed from: E */
    public void mo31808E(@NonNull AbstractC4377s abstractC4377s) {
        AbstractC4377s abstractC4377sM21348d = abstractC4377s.m21348d();
        while (abstractC4377sM21348d != null) {
            AbstractC4377s abstractC4377sM21350f = abstractC4377sM21348d.m21350f();
            abstractC4377sM21348d.mo21286a(this);
            abstractC4377sM21348d = abstractC4377sM21350f;
        }
    }

    /* JADX INFO: renamed from: F */
    public <N extends AbstractC4377s> void m31823F(@NonNull Class<N> cls, int i10) {
        InterfaceC7709t interfaceC7709tMo31806a = this.f29330a.m31789c().mo31806a(cls);
        if (interfaceC7709tMo31806a != null) {
            mo31809c(i10, interfaceC7709tMo31806a.mo31833a(this.f29330a, this.f29331b));
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m31824G(@NonNull AbstractC4377s abstractC4377s) {
        InterfaceC7702m.c<? extends AbstractC4377s> cVar = this.f29333d.get(abstractC4377s.getClass());
        if (cVar != null) {
            cVar.mo31820a(this, abstractC4377s);
        } else {
            mo31808E(abstractC4377s);
        }
    }

    @Override // p111eo.InterfaceC4362d0
    /* JADX INFO: renamed from: a */
    public void mo21299a(C4367i c4367i) {
        m31824G(c4367i);
    }

    @Override // p111eo.InterfaceC4362d0
    /* JADX INFO: renamed from: b */
    public void mo21300b(C4369k c4369k) {
        m31824G(c4369k);
    }

    @Override // lt.InterfaceC7702m
    @NonNull
    public C7710u builder() {
        return this.f29332c;
    }

    @Override // lt.InterfaceC7702m
    /* JADX INFO: renamed from: c */
    public void mo31809c(int i10, Object obj) {
        C7710u c7710u = this.f29332c;
        C7710u.m31835j(c7710u, obj, i10, c7710u.length());
    }

    @Override // lt.InterfaceC7702m
    /* JADX INFO: renamed from: d */
    public boolean mo31810d(@NonNull AbstractC4377s abstractC4377s) {
        return abstractC4377s.m21350f() != null;
    }

    @Override // p111eo.InterfaceC4362d0
    /* JADX INFO: renamed from: e */
    public void mo21301e(C4372n c4372n) {
        m31824G(c4372n);
    }

    @Override // p111eo.InterfaceC4362d0
    /* JADX INFO: renamed from: f */
    public void mo21302f(C4361d c4361d) {
        m31824G(c4361d);
    }

    @Override // p111eo.InterfaceC4362d0
    /* JADX INFO: renamed from: g */
    public void mo21303g(C4368j c4368j) {
        m31824G(c4368j);
    }

    @Override // p111eo.InterfaceC4362d0
    /* JADX INFO: renamed from: h */
    public void mo21304h(C4358b0 c4358b0) {
        m31824G(c4358b0);
    }

    @Override // lt.InterfaceC7702m
    /* JADX INFO: renamed from: i */
    public <N extends AbstractC4377s> void mo31811i(@NonNull N n10, int i10) {
        m31823F(n10.getClass(), i10);
    }

    @Override // p111eo.InterfaceC4362d0
    /* JADX INFO: renamed from: j */
    public void mo21305j(C4359c c4359c) {
        m31824G(c4359c);
    }

    @Override // lt.InterfaceC7702m
    @NonNull
    /* JADX INFO: renamed from: k */
    public InterfaceC7707r mo31812k() {
        return this.f29331b;
    }

    @Override // p111eo.InterfaceC4362d0
    /* JADX INFO: renamed from: l */
    public void mo21306l(C4382x c4382x) {
        m31824G(c4382x);
    }

    @Override // lt.InterfaceC7702m
    public int length() {
        return this.f29332c.length();
    }

    @Override // p111eo.InterfaceC4362d0
    /* JADX INFO: renamed from: m */
    public void mo21307m(C4381w c4381w) {
        m31824G(c4381w);
    }

    @Override // lt.InterfaceC7702m
    /* JADX INFO: renamed from: n */
    public void mo31813n(@NonNull AbstractC4377s abstractC4377s) {
        this.f29334e.mo31777b(this, abstractC4377s);
    }

    @Override // p111eo.InterfaceC4362d0
    /* JADX INFO: renamed from: o */
    public void mo21308o(C4356a0 c4356a0) {
        m31824G(c4356a0);
    }

    @Override // p111eo.InterfaceC4362d0
    /* JADX INFO: renamed from: p */
    public void mo21309p(C4366h c4366h) {
        m31824G(c4366h);
    }

    @Override // p111eo.InterfaceC4362d0
    /* JADX INFO: renamed from: q */
    public void mo21310q(C4373o c4373o) {
        m31824G(c4373o);
    }

    @Override // p111eo.InterfaceC4362d0
    /* JADX INFO: renamed from: r */
    public void mo21311r(C4370l c4370l) {
        m31824G(c4370l);
    }

    @Override // lt.InterfaceC7702m
    /* JADX INFO: renamed from: s */
    public void mo31814s(@NonNull AbstractC4377s abstractC4377s) {
        this.f29334e.mo31776a(this, abstractC4377s);
    }

    @Override // p111eo.InterfaceC4362d0
    /* JADX INFO: renamed from: t */
    public void mo21312t(C4376r c4376r) {
        m31824G(c4376r);
    }

    @Override // lt.InterfaceC7702m
    @NonNull
    /* JADX INFO: renamed from: u */
    public C7696g mo31815u() {
        return this.f29330a;
    }

    @Override // lt.InterfaceC7702m
    /* JADX INFO: renamed from: v */
    public void mo31816v() {
        this.f29332c.append('\n');
    }

    @Override // p111eo.InterfaceC4362d0
    /* JADX INFO: renamed from: w */
    public void mo21313w(C4357b c4357b) {
        m31824G(c4357b);
    }

    @Override // p111eo.InterfaceC4362d0
    /* JADX INFO: renamed from: x */
    public void mo21314x(C4374p c4374p) {
        m31824G(c4374p);
    }

    @Override // lt.InterfaceC7702m
    /* JADX INFO: renamed from: y */
    public void mo31817y() {
        if (this.f29332c.length() <= 0 || '\n' == this.f29332c.m31843h()) {
            return;
        }
        this.f29332c.append('\n');
    }

    @Override // p111eo.InterfaceC4362d0
    /* JADX INFO: renamed from: z */
    public void mo21315z(C4380v c4380v) {
        m31824G(c4380v);
    }
}
