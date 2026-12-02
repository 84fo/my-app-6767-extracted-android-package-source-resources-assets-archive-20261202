package p044c8;

import java.util.Set;
import p615z7.C13745c;
import p615z7.InterfaceC13749g;
import p615z7.InterfaceC13750h;
import p615z7.InterfaceC13751i;

/* JADX INFO: renamed from: c8.p */
/* JADX INFO: loaded from: classes.dex */
public final class C1510p implements InterfaceC13751i {

    /* JADX INFO: renamed from: a */
    public final Set<C13745c> f6388a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1509o f6389b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1513s f6390c;

    public C1510p(Set<C13745c> set, AbstractC1509o abstractC1509o, InterfaceC1513s interfaceC1513s) {
        this.f6388a = set;
        this.f6389b = abstractC1509o;
        this.f6390c = interfaceC1513s;
    }

    @Override // p615z7.InterfaceC13751i
    /* JADX INFO: renamed from: a */
    public <T> InterfaceC13750h<T> mo8222a(String str, Class<T> cls, C13745c c13745c, InterfaceC13749g<T, byte[]> interfaceC13749g) {
        if (this.f6388a.contains(c13745c)) {
            return new C1512r(this.f6389b, str, c13745c, interfaceC13749g, this.f6390c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", c13745c, this.f6388a));
    }
}
