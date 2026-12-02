package p044c8;

import p615z7.AbstractC13746d;
import p615z7.C13745c;
import p615z7.InterfaceC13749g;
import p615z7.InterfaceC13750h;
import p615z7.InterfaceC13752j;

/* JADX INFO: renamed from: c8.r */
/* JADX INFO: loaded from: classes.dex */
public final class C1512r<T> implements InterfaceC13750h<T> {

    /* JADX INFO: renamed from: a */
    public final AbstractC1509o f6391a;

    /* JADX INFO: renamed from: b */
    public final String f6392b;

    /* JADX INFO: renamed from: c */
    public final C13745c f6393c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC13749g<T, byte[]> f6394d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC1513s f6395e;

    public C1512r(AbstractC1509o abstractC1509o, String str, C13745c c13745c, InterfaceC13749g<T, byte[]> interfaceC13749g, InterfaceC1513s interfaceC1513s) {
        this.f6391a = abstractC1509o;
        this.f6392b = str;
        this.f6393c = c13745c;
        this.f6394d = interfaceC13749g;
        this.f6395e = interfaceC1513s;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m8224b(Exception exc) {
    }

    @Override // p615z7.InterfaceC13750h
    /* JADX INFO: renamed from: a */
    public void mo8225a(AbstractC13746d<T> abstractC13746d) {
        m8226c(abstractC13746d, new InterfaceC13752j() { // from class: c8.q
            @Override // p615z7.InterfaceC13752j
            /* JADX INFO: renamed from: a */
            public final void mo8223a(Exception exc) {
                C1512r.m8224b(exc);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public void m8226c(AbstractC13746d<T> abstractC13746d, InterfaceC13752j interfaceC13752j) {
        this.f6395e.mo8227a(AbstractC1508n.m8217a().mo8184e(this.f6391a).mo8182c(abstractC13746d).mo8185f(this.f6392b).mo8183d(this.f6394d).mo8181b(this.f6393c).mo8180a(), interfaceC13752j);
    }
}
