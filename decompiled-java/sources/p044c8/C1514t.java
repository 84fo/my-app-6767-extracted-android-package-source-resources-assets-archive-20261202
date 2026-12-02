package p044c8;

import android.content.Context;
import java.util.Collections;
import java.util.Set;
import p192i8.InterfaceC6453e;
import p213j8.C6769r;
import p213j8.C6773v;
import p290m8.InterfaceC7899a;
import p615z7.C13745c;
import p615z7.InterfaceC13751i;
import p615z7.InterfaceC13752j;

/* JADX INFO: renamed from: c8.t */
/* JADX INFO: loaded from: classes.dex */
public class C1514t implements InterfaceC1513s {

    /* JADX INFO: renamed from: e */
    public static volatile AbstractC1515u f6396e;

    /* JADX INFO: renamed from: a */
    public final InterfaceC7899a f6397a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7899a f6398b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC6453e f6399c;

    /* JADX INFO: renamed from: d */
    public final C6769r f6400d;

    public C1514t(InterfaceC7899a interfaceC7899a, InterfaceC7899a interfaceC7899a2, InterfaceC6453e interfaceC6453e, C6769r c6769r, C6773v c6773v) {
        this.f6397a = interfaceC7899a;
        this.f6398b = interfaceC7899a2;
        this.f6399c = interfaceC6453e;
        this.f6400d = c6769r;
        c6773v.m28712c();
    }

    /* JADX INFO: renamed from: c */
    public static C1514t m8228c() {
        AbstractC1515u abstractC1515u = f6396e;
        if (abstractC1515u != null) {
            return abstractC1515u.mo8195b();
        }
        throw new IllegalStateException("Not initialized!");
    }

    /* JADX INFO: renamed from: d */
    public static Set<C13745c> m8229d(InterfaceC1500f interfaceC1500f) {
        return interfaceC1500f instanceof InterfaceC1501g ? Collections.unmodifiableSet(((InterfaceC1501g) interfaceC1500f).mo315a()) : Collections.singleton(C13745c.m52282b("proto"));
    }

    /* JADX INFO: renamed from: f */
    public static void m8230f(Context context) {
        if (f6396e == null) {
            synchronized (C1514t.class) {
                try {
                    if (f6396e == null) {
                        f6396e = C1499e.m8193c().mo8197a(context).build();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // p044c8.InterfaceC1513s
    /* JADX INFO: renamed from: a */
    public void mo8227a(AbstractC1508n abstractC1508n, InterfaceC13752j interfaceC13752j) {
        this.f6399c.mo27597a(abstractC1508n.mo8178f().m8221f(abstractC1508n.mo8176c().mo52279c()), m8231b(abstractC1508n), interfaceC13752j);
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC1503i m8231b(AbstractC1508n abstractC1508n) {
        return AbstractC1503i.m8201a().mo8172i(this.f6397a.mo32403a()).mo8174k(this.f6398b.mo32403a()).mo8173j(abstractC1508n.mo8179g()).mo8171h(new C1502h(abstractC1508n.mo8175b(), abstractC1508n.m8218d())).mo8170g(abstractC1508n.mo8176c().mo52277a()).mo8167d();
    }

    /* JADX INFO: renamed from: e */
    public C6769r m8232e() {
        return this.f6400d;
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC13751i m8233g(InterfaceC1500f interfaceC1500f) {
        return new C1510p(m8229d(interfaceC1500f), AbstractC1509o.m8219a().mo8190b(interfaceC1500f.getName()).mo8191c(interfaceC1500f.getExtras()).mo8189a(), this);
    }
}
