package mt;

import android.text.Spannable;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import lt.AbstractC7690a;
import lt.C7696g;
import lt.InterfaceC7700k;
import lt.InterfaceC7702m;
import lt.InterfaceC7707r;
import lt.InterfaceC7709t;
import p111eo.AbstractC4355a;
import p111eo.AbstractC4375q;
import p111eo.AbstractC4377s;
import p111eo.C4356a0;
import p111eo.C4357b;
import p111eo.C4358b0;
import p111eo.C4359c;
import p111eo.C4360c0;
import p111eo.C4361d;
import p111eo.C4365g;
import p111eo.C4366h;
import p111eo.C4367i;
import p111eo.C4368j;
import p111eo.C4371m;
import p111eo.C4372n;
import p111eo.C4373o;
import p111eo.C4376r;
import p111eo.C4380v;
import p111eo.C4381w;
import p111eo.C4382x;
import p316nt.C9033a;
import p316nt.C9034b;
import p316nt.C9035c;
import p316nt.C9036d;
import p316nt.C9037e;
import p316nt.C9038f;
import p316nt.C9039g;
import p316nt.C9040h;
import p316nt.C9041i;
import p348ot.C9803i;
import p348ot.C9805k;
import pt.AbstractC10109c;

/* JADX INFO: renamed from: mt.a */
/* JADX INFO: loaded from: classes3.dex */
public class C8381a extends AbstractC7690a {

    /* JADX INFO: renamed from: a */
    public final List<p> f31668a = new ArrayList(0);

    /* JADX INFO: renamed from: b */
    public boolean f31669b;

    /* JADX INFO: renamed from: mt.a$a */
    public class a implements InterfaceC7702m.c<C4360c0> {
        @Override // lt.InterfaceC7702m.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo31820a(@NonNull InterfaceC7702m interfaceC7702m, @NonNull C4360c0 c4360c0) {
            interfaceC7702m.mo31814s(c4360c0);
            int length = interfaceC7702m.length();
            interfaceC7702m.builder().append((char) 160);
            interfaceC7702m.mo31811i(c4360c0, length);
            interfaceC7702m.mo31813n(c4360c0);
        }
    }

    /* JADX INFO: renamed from: mt.a$b */
    public class b implements InterfaceC7702m.c<C4368j> {
        @Override // lt.InterfaceC7702m.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo31820a(@NonNull InterfaceC7702m interfaceC7702m, @NonNull C4368j c4368j) {
            interfaceC7702m.mo31814s(c4368j);
            int length = interfaceC7702m.length();
            interfaceC7702m.mo31808E(c4368j);
            AbstractC8382b.f31674d.m31828d(interfaceC7702m.mo31812k(), Integer.valueOf(c4368j.m21331p()));
            interfaceC7702m.mo31811i(c4368j, length);
            interfaceC7702m.mo31813n(c4368j);
        }
    }

    /* JADX INFO: renamed from: mt.a$c */
    public class c implements InterfaceC7702m.c<C4382x> {
        @Override // lt.InterfaceC7702m.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo31820a(@NonNull InterfaceC7702m interfaceC7702m, @NonNull C4382x c4382x) {
            interfaceC7702m.builder().append(' ');
        }
    }

    /* JADX INFO: renamed from: mt.a$d */
    public class d implements InterfaceC7702m.c<C4367i> {
        @Override // lt.InterfaceC7702m.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo31820a(@NonNull InterfaceC7702m interfaceC7702m, @NonNull C4367i c4367i) {
            interfaceC7702m.mo31817y();
        }
    }

    /* JADX INFO: renamed from: mt.a$e */
    public class e implements InterfaceC7702m.c<C4381w> {
        @Override // lt.InterfaceC7702m.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo31820a(@NonNull InterfaceC7702m interfaceC7702m, @NonNull C4381w c4381w) {
            boolean zM34097y = C8381a.m34097y(c4381w);
            if (!zM34097y) {
                interfaceC7702m.mo31814s(c4381w);
            }
            int length = interfaceC7702m.length();
            interfaceC7702m.mo31808E(c4381w);
            AbstractC8382b.f31676f.m31828d(interfaceC7702m.mo31812k(), Boolean.valueOf(zM34097y));
            interfaceC7702m.mo31811i(c4381w, length);
            if (zM34097y) {
                return;
            }
            interfaceC7702m.mo31813n(c4381w);
        }
    }

    /* JADX INFO: renamed from: mt.a$f */
    public class f implements InterfaceC7702m.c<C4373o> {
        @Override // lt.InterfaceC7702m.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo31820a(@NonNull InterfaceC7702m interfaceC7702m, @NonNull C4373o c4373o) {
            int length = interfaceC7702m.length();
            interfaceC7702m.mo31808E(c4373o);
            AbstractC8382b.f31675e.m31828d(interfaceC7702m.mo31812k(), c4373o.m21338o());
            interfaceC7702m.mo31811i(c4373o, length);
        }
    }

    /* JADX INFO: renamed from: mt.a$g */
    public class g implements InterfaceC7702m.c<C4358b0> {
        public g() {
        }

        @Override // lt.InterfaceC7702m.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo31820a(@NonNull InterfaceC7702m interfaceC7702m, @NonNull C4358b0 c4358b0) {
            String strM21288o = c4358b0.m21288o();
            interfaceC7702m.builder().m31840d(strM21288o);
            if (C8381a.this.f31668a.isEmpty()) {
                return;
            }
            int length = interfaceC7702m.length() - strM21288o.length();
            Iterator it = C8381a.this.f31668a.iterator();
            while (it.hasNext()) {
                ((p) it.next()).m34115a(interfaceC7702m, strM21288o, length);
            }
        }
    }

    /* JADX INFO: renamed from: mt.a$h */
    public class h implements InterfaceC7702m.c<C4356a0> {
        @Override // lt.InterfaceC7702m.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo31820a(@NonNull InterfaceC7702m interfaceC7702m, @NonNull C4356a0 c4356a0) {
            int length = interfaceC7702m.length();
            interfaceC7702m.mo31808E(c4356a0);
            interfaceC7702m.mo31811i(c4356a0, length);
        }
    }

    /* JADX INFO: renamed from: mt.a$i */
    public class i implements InterfaceC7702m.c<C4365g> {
        @Override // lt.InterfaceC7702m.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo31820a(@NonNull InterfaceC7702m interfaceC7702m, @NonNull C4365g c4365g) {
            int length = interfaceC7702m.length();
            interfaceC7702m.mo31808E(c4365g);
            interfaceC7702m.mo31811i(c4365g, length);
        }
    }

    /* JADX INFO: renamed from: mt.a$j */
    public class j implements InterfaceC7702m.c<C4357b> {
        @Override // lt.InterfaceC7702m.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo31820a(@NonNull InterfaceC7702m interfaceC7702m, @NonNull C4357b c4357b) {
            interfaceC7702m.mo31814s(c4357b);
            int length = interfaceC7702m.length();
            interfaceC7702m.mo31808E(c4357b);
            interfaceC7702m.mo31811i(c4357b, length);
            interfaceC7702m.mo31813n(c4357b);
        }
    }

    /* JADX INFO: renamed from: mt.a$k */
    public class k implements InterfaceC7702m.c<C4361d> {
        @Override // lt.InterfaceC7702m.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo31820a(@NonNull InterfaceC7702m interfaceC7702m, @NonNull C4361d c4361d) {
            int length = interfaceC7702m.length();
            interfaceC7702m.builder().append((char) 160).m31840d(c4361d.m21293o()).append((char) 160);
            interfaceC7702m.mo31811i(c4361d, length);
        }
    }

    /* JADX INFO: renamed from: mt.a$l */
    public class l implements InterfaceC7702m.c<C4366h> {
        @Override // lt.InterfaceC7702m.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo31820a(@NonNull InterfaceC7702m interfaceC7702m, @NonNull C4366h c4366h) {
            C8381a.m34083I(interfaceC7702m, c4366h.m21322r(), c4366h.m21323s(), c4366h);
        }
    }

    /* JADX INFO: renamed from: mt.a$m */
    public class m implements InterfaceC7702m.c<C4372n> {
        @Override // lt.InterfaceC7702m.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo31820a(@NonNull InterfaceC7702m interfaceC7702m, @NonNull C4372n c4372n) {
            C8381a.m34083I(interfaceC7702m, null, c4372n.m21336p(), c4372n);
        }
    }

    /* JADX INFO: renamed from: mt.a$n */
    public class n implements InterfaceC7702m.c<C4371m> {
        @Override // lt.InterfaceC7702m.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo31820a(@NonNull InterfaceC7702m interfaceC7702m, @NonNull C4371m c4371m) {
            InterfaceC7709t interfaceC7709tMo31806a = interfaceC7702m.mo31815u().m31789c().mo31806a(C4371m.class);
            if (interfaceC7709tMo31806a == null) {
                interfaceC7702m.mo31808E(c4371m);
                return;
            }
            int length = interfaceC7702m.length();
            interfaceC7702m.mo31808E(c4371m);
            if (length == interfaceC7702m.length()) {
                interfaceC7702m.builder().append((char) 65532);
            }
            C7696g c7696gMo31815u = interfaceC7702m.mo31815u();
            boolean z10 = c4371m.mo21283g() instanceof C4373o;
            String strMo41746b = c7696gMo31815u.m31787a().mo41746b(c4371m.m21335o());
            InterfaceC7707r interfaceC7707rMo31812k = interfaceC7702m.mo31812k();
            AbstractC10109c.f37987a.m31828d(interfaceC7707rMo31812k, strMo41746b);
            AbstractC10109c.f37988b.m31828d(interfaceC7707rMo31812k, Boolean.valueOf(z10));
            AbstractC10109c.f37989c.m31828d(interfaceC7707rMo31812k, null);
            interfaceC7702m.mo31809c(length, interfaceC7709tMo31806a.mo31833a(c7696gMo31815u, interfaceC7707rMo31812k));
        }
    }

    /* JADX INFO: renamed from: mt.a$o */
    public class o implements InterfaceC7702m.c<C4376r> {
        @Override // lt.InterfaceC7702m.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo31820a(@NonNull InterfaceC7702m interfaceC7702m, @NonNull C4376r c4376r) {
            int length = interfaceC7702m.length();
            interfaceC7702m.mo31808E(c4376r);
            AbstractC4355a abstractC4355aMo21283g = c4376r.mo21283g();
            if (abstractC4355aMo21283g instanceof C4380v) {
                C4380v c4380v = (C4380v) abstractC4355aMo21283g;
                int iM21360t = c4380v.m21360t();
                AbstractC8382b.f31671a.m31828d(interfaceC7702m.mo31812k(), AbstractC8382b.a.ORDERED);
                AbstractC8382b.f31673c.m31828d(interfaceC7702m.mo31812k(), Integer.valueOf(iM21360t));
                c4380v.m21363w(c4380v.m21360t() + 1);
            } else {
                AbstractC8382b.f31671a.m31828d(interfaceC7702m.mo31812k(), AbstractC8382b.a.BULLET);
                AbstractC8382b.f31672b.m31828d(interfaceC7702m.mo31812k(), Integer.valueOf(C8381a.m34077B(c4376r)));
            }
            interfaceC7702m.mo31811i(c4376r, length);
            if (interfaceC7702m.mo31810d(c4376r)) {
                interfaceC7702m.mo31817y();
            }
        }
    }

    /* JADX INFO: renamed from: mt.a$p */
    public interface p {
        /* JADX INFO: renamed from: a */
        void m34115a(@NonNull InterfaceC7702m interfaceC7702m, @NonNull String str, int i10);
    }

    /* JADX INFO: renamed from: A */
    public static void m34076A(@NonNull InterfaceC7702m.b bVar) {
        bVar.mo31819b(C4376r.class, new o());
    }

    /* JADX INFO: renamed from: B */
    public static int m34077B(@NonNull AbstractC4377s abstractC4377s) {
        int i10 = 0;
        for (AbstractC4377s abstractC4377sMo21283g = abstractC4377s.mo21283g(); abstractC4377sMo21283g != null; abstractC4377sMo21283g = abstractC4377sMo21283g.mo21283g()) {
            if (abstractC4377sMo21283g instanceof C4376r) {
                i10++;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: C */
    public static void m34078C(@NonNull InterfaceC7702m.b bVar) {
        bVar.mo31819b(C4380v.class, new C8384d());
    }

    /* JADX INFO: renamed from: D */
    public static void m34079D(@NonNull InterfaceC7702m.b bVar) {
        bVar.mo31819b(C4381w.class, new e());
    }

    /* JADX INFO: renamed from: E */
    public static void m34080E(@NonNull InterfaceC7702m.b bVar) {
        bVar.mo31819b(C4382x.class, new c());
    }

    /* JADX INFO: renamed from: F */
    public static void m34081F(@NonNull InterfaceC7702m.b bVar) {
        bVar.mo31819b(C4356a0.class, new h());
    }

    /* JADX INFO: renamed from: H */
    public static void m34082H(@NonNull InterfaceC7702m.b bVar) {
        bVar.mo31819b(C4360c0.class, new a());
    }

    /* JADX INFO: renamed from: I */
    public static void m34083I(@NonNull InterfaceC7702m interfaceC7702m, String str, @NonNull String str2, @NonNull AbstractC4377s abstractC4377s) {
        interfaceC7702m.mo31814s(abstractC4377s);
        int length = interfaceC7702m.length();
        interfaceC7702m.builder().append((char) 160).append('\n').append(interfaceC7702m.mo31815u().m31790d().mo42538a(str, str2));
        interfaceC7702m.mo31817y();
        interfaceC7702m.builder().append((char) 160);
        AbstractC8382b.f31677g.m31828d(interfaceC7702m.mo31812k(), str);
        interfaceC7702m.mo31811i(abstractC4377s, length);
        interfaceC7702m.mo31813n(abstractC4377s);
    }

    /* JADX INFO: renamed from: o */
    public static void m34087o(@NonNull InterfaceC7702m.b bVar) {
        bVar.mo31819b(C4357b.class, new j());
    }

    /* JADX INFO: renamed from: p */
    public static void m34088p(@NonNull InterfaceC7702m.b bVar) {
        bVar.mo31819b(C4359c.class, new C8384d());
    }

    /* JADX INFO: renamed from: q */
    public static void m34089q(@NonNull InterfaceC7702m.b bVar) {
        bVar.mo31819b(C4361d.class, new k());
    }

    @NonNull
    /* JADX INFO: renamed from: r */
    public static C8381a m34090r() {
        return new C8381a();
    }

    /* JADX INFO: renamed from: s */
    public static void m34091s(@NonNull InterfaceC7702m.b bVar) {
        bVar.mo31819b(C4365g.class, new i());
    }

    /* JADX INFO: renamed from: t */
    public static void m34092t(@NonNull InterfaceC7702m.b bVar) {
        bVar.mo31819b(C4366h.class, new l());
    }

    /* JADX INFO: renamed from: u */
    public static void m34093u(@NonNull InterfaceC7702m.b bVar) {
        bVar.mo31819b(C4367i.class, new d());
    }

    /* JADX INFO: renamed from: v */
    public static void m34094v(@NonNull InterfaceC7702m.b bVar) {
        bVar.mo31819b(C4368j.class, new b());
    }

    /* JADX INFO: renamed from: w */
    public static void m34095w(InterfaceC7702m.b bVar) {
        bVar.mo31819b(C4371m.class, new n());
    }

    /* JADX INFO: renamed from: x */
    public static void m34096x(@NonNull InterfaceC7702m.b bVar) {
        bVar.mo31819b(C4372n.class, new m());
    }

    /* JADX INFO: renamed from: y */
    public static boolean m34097y(@NonNull C4381w c4381w) {
        AbstractC4355a abstractC4355aMo21283g = c4381w.mo21283g();
        if (abstractC4355aMo21283g == null) {
            return false;
        }
        AbstractC4377s abstractC4377sMo21283g = abstractC4355aMo21283g.mo21283g();
        if (abstractC4377sMo21283g instanceof AbstractC4375q) {
            return ((AbstractC4375q) abstractC4377sMo21283g).m21342p();
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    public static void m34098z(@NonNull InterfaceC7702m.b bVar) {
        bVar.mo31819b(C4373o.class, new f());
    }

    /* JADX INFO: renamed from: G */
    public final void m34099G(@NonNull InterfaceC7702m.b bVar) {
        bVar.mo31819b(C4358b0.class, new g());
    }

    @Override // lt.InterfaceC7699j
    /* JADX INFO: renamed from: b */
    public void mo31802b(@NonNull InterfaceC7700k.a aVar) {
        C9034b c9034b = new C9034b();
        aVar.mo31807a(C4356a0.class, new C9040h()).mo31807a(C4365g.class, new C9036d()).mo31807a(C4357b.class, new C9033a()).mo31807a(C4361d.class, new C9035c()).mo31807a(C4366h.class, c9034b).mo31807a(C4372n.class, c9034b).mo31807a(C4376r.class, new C9039g()).mo31807a(C4368j.class, new C9037e()).mo31807a(C4373o.class, new C9038f()).mo31807a(C4360c0.class, new C9041i());
    }

    @Override // lt.InterfaceC7699j
    /* JADX INFO: renamed from: c */
    public void mo31803c(@NonNull TextView textView) {
        if (this.f31669b || textView.getMovementMethod() != null) {
            return;
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // lt.InterfaceC7699j
    /* JADX INFO: renamed from: g */
    public void mo31804g(@NonNull InterfaceC7702m.b bVar) {
        m34099G(bVar);
        m34081F(bVar);
        m34091s(bVar);
        m34087o(bVar);
        m34089q(bVar);
        m34092t(bVar);
        m34096x(bVar);
        m34095w(bVar);
        m34088p(bVar);
        m34078C(bVar);
        m34076A(bVar);
        m34082H(bVar);
        m34094v(bVar);
        m34080E(bVar);
        m34093u(bVar);
        m34079D(bVar);
        m34098z(bVar);
    }

    @Override // lt.InterfaceC7699j
    /* JADX INFO: renamed from: k */
    public void mo31805k(@NonNull TextView textView, @NonNull Spanned spanned) {
        C9803i.m39204a(textView, spanned);
        if (spanned instanceof Spannable) {
            C9805k.m39205a((Spannable) spanned, textView);
        }
    }
}
