package p220jg;

import java.util.Iterator;
import java.util.Set;
import p335of.C9643c;
import p335of.C9662r;
import p335of.InterfaceC9645d;
import p335of.InterfaceC9651g;

/* JADX INFO: renamed from: jg.c */
/* JADX INFO: loaded from: classes2.dex */
public class C6877c implements InterfaceC6883i {

    /* JADX INFO: renamed from: a */
    public final String f27115a;

    /* JADX INFO: renamed from: b */
    public final C6878d f27116b;

    public C6877c(Set<AbstractC6880f> set, C6878d c6878d) {
        this.f27115a = m28925d(set);
        this.f27116b = c6878d;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC6883i m28923b(InterfaceC9645d interfaceC9645d) {
        return new C6877c(interfaceC9645d.m38644c(AbstractC6880f.class), C6878d.m28927a());
    }

    /* JADX INFO: renamed from: c */
    public static C9643c<InterfaceC6883i> m28924c() {
        return C9643c.m38612c(InterfaceC6883i.class).m38629b(C9662r.m38700m(AbstractC6880f.class)).m38633f(new InterfaceC9651g() { // from class: jg.b
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return C6877c.m28923b(interfaceC9645d);
            }
        }).m38631d();
    }

    /* JADX INFO: renamed from: d */
    public static String m28925d(Set<AbstractC6880f> set) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<AbstractC6880f> it = set.iterator();
        while (it.hasNext()) {
            AbstractC6880f next = it.next();
            sb2.append(next.mo28921b());
            sb2.append('/');
            sb2.append(next.mo28922c());
            if (it.hasNext()) {
                sb2.append(' ');
            }
        }
        return sb2.toString();
    }

    @Override // p220jg.InterfaceC6883i
    /* JADX INFO: renamed from: a */
    public String mo28926a() {
        if (this.f27116b.m28928b().isEmpty()) {
            return this.f27115a;
        }
        return this.f27115a + ' ' + m28925d(this.f27116b.m28928b());
    }
}
