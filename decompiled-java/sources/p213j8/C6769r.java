package p213j8;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import p044c8.AbstractC1503i;
import p044c8.AbstractC1509o;
import p044c8.C1502h;
import p070d8.AbstractC3592f;
import p070d8.AbstractC3593g;
import p070d8.InterfaceC3591e;
import p070d8.InterfaceC3599m;
import p125f8.C4978a;
import p125f8.C4980c;
import p152g8.C5768a;
import p241k8.AbstractC7009k;
import p241k8.InterfaceC6993c;
import p241k8.InterfaceC6995d;
import p267l8.C7478a;
import p267l8.InterfaceC7479b;
import p290m8.InterfaceC7899a;
import p615z7.C13745c;

/* JADX INFO: renamed from: j8.r */
/* JADX INFO: loaded from: classes.dex */
public class C6769r {

    /* JADX INFO: renamed from: a */
    public final Context f26149a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC3591e f26150b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC6995d f26151c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC6775x f26152d;

    /* JADX INFO: renamed from: e */
    public final Executor f26153e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC7479b f26154f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC7899a f26155g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC7899a f26156h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC6993c f26157i;

    public C6769r(Context context, InterfaceC3591e interfaceC3591e, InterfaceC6995d interfaceC6995d, InterfaceC6775x interfaceC6775x, Executor executor, InterfaceC7479b interfaceC7479b, InterfaceC7899a interfaceC7899a, InterfaceC7899a interfaceC7899a2, InterfaceC6993c interfaceC6993c) {
        this.f26149a = context;
        this.f26150b = interfaceC3591e;
        this.f26151c = interfaceC6995d;
        this.f26152d = interfaceC6775x;
        this.f26153e = executor;
        this.f26154f = interfaceC7479b;
        this.f26155g = interfaceC7899a;
        this.f26156h = interfaceC7899a2;
        this.f26157i = interfaceC6993c;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m28695b(C6769r c6769r, Iterable iterable, AbstractC1509o abstractC1509o, long j10) {
        c6769r.f26151c.mo29435t1(iterable);
        c6769r.f26151c.mo29432k2(abstractC1509o, c6769r.f26155g.mo32403a() + j10);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m28696c(C6769r c6769r) {
        c6769r.f26157i.mo29426a();
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m28698e(C6769r c6769r, Iterable iterable) {
        c6769r.f26151c.mo29429M(iterable);
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Object m28699f(C6769r c6769r, AbstractC1509o abstractC1509o, int i10) {
        c6769r.f26152d.mo28679b(abstractC1509o, i10 + 1);
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Object m28700g(C6769r c6769r, AbstractC1509o abstractC1509o, long j10) {
        c6769r.f26151c.mo29432k2(abstractC1509o, c6769r.f26155g.mo32403a() + j10);
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Object m28701h(C6769r c6769r, Map map) {
        c6769r.getClass();
        for (Map.Entry entry : map.entrySet()) {
            c6769r.f26157i.mo29428d(((Integer) entry.getValue()).intValue(), C4980c.b.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m28702i(final C6769r c6769r, final AbstractC1509o abstractC1509o, final int i10, Runnable runnable) {
        c6769r.getClass();
        try {
            InterfaceC7479b interfaceC7479b = c6769r.f26154f;
            final InterfaceC6995d interfaceC6995d = c6769r.f26151c;
            Objects.requireNonNull(interfaceC6995d);
            interfaceC7479b.mo29493b(new InterfaceC7479b.a() { // from class: j8.i
                @Override // p267l8.InterfaceC7479b.a
                /* JADX INFO: renamed from: j */
                public final Object mo27594j() {
                    return Integer.valueOf(interfaceC6995d.cleanUp());
                }
            });
            if (c6769r.m28704k()) {
                c6769r.m28705l(abstractC1509o, i10);
            } else {
                c6769r.f26154f.mo29493b(new InterfaceC7479b.a() { // from class: j8.j
                    @Override // p267l8.InterfaceC7479b.a
                    /* JADX INFO: renamed from: j */
                    public final Object mo27594j() {
                        return C6769r.m28699f(this.f26130a, abstractC1509o, i10);
                    }
                });
            }
        } catch (C7478a unused) {
            c6769r.f26152d.mo28679b(abstractC1509o, i10 + 1);
        } finally {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: j */
    public AbstractC1503i m28703j(InterfaceC3599m interfaceC3599m) {
        InterfaceC7479b interfaceC7479b = this.f26154f;
        final InterfaceC6993c interfaceC6993c = this.f26157i;
        Objects.requireNonNull(interfaceC6993c);
        return interfaceC3599m.mo330b(AbstractC1503i.m8201a().mo8172i(this.f26155g.mo32403a()).mo8174k(this.f26156h.mo32403a()).mo8173j("GDT_CLIENT_METRICS").mo8171h(new C1502h(C13745c.m52282b("proto"), ((C4978a) interfaceC7479b.mo29493b(new InterfaceC7479b.a() { // from class: j8.h
            @Override // p267l8.InterfaceC7479b.a
            /* JADX INFO: renamed from: j */
            public final Object mo27594j() {
                return interfaceC6993c.mo29427c();
            }
        })).m23811f())).mo8167d());
    }

    /* JADX INFO: renamed from: k */
    public boolean m28704k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f26149a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: renamed from: l */
    public AbstractC3593g m28705l(final AbstractC1509o abstractC1509o, int i10) {
        AbstractC3593g abstractC3593gMo329a;
        InterfaceC3599m interfaceC3599mMo19084a = this.f26150b.mo19084a(abstractC1509o.mo8186b());
        AbstractC3593g abstractC3593gM19088e = AbstractC3593g.m19088e(0L);
        final long j10 = 0;
        while (((Boolean) this.f26154f.mo29493b(new InterfaceC7479b.a() { // from class: j8.k
            @Override // p267l8.InterfaceC7479b.a
            /* JADX INFO: renamed from: j */
            public final Object mo27594j() {
                return Boolean.valueOf(this.f26133a.f26151c.mo29433o2(abstractC1509o));
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f26154f.mo29493b(new InterfaceC7479b.a() { // from class: j8.l
                @Override // p267l8.InterfaceC7479b.a
                /* JADX INFO: renamed from: j */
                public final Object mo27594j() {
                    return this.f26135a.f26151c.mo29434q1(abstractC1509o);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return abstractC3593gM19088e;
            }
            if (interfaceC3599mMo19084a == null) {
                C5768a.m25949a("Uploader", "Unknown backend for %s, deleting event batch for it...", abstractC1509o);
                abstractC3593gMo329a = AbstractC3593g.m19086a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC7009k) it.next()).mo29423b());
                }
                if (abstractC1509o.m8220e()) {
                    arrayList.add(m28703j(interfaceC3599mMo19084a));
                }
                abstractC3593gMo329a = interfaceC3599mMo19084a.mo329a(AbstractC3592f.m19085a().mo19076b(arrayList).mo19077c(abstractC1509o.mo8187c()).mo19075a());
            }
            abstractC3593gM19088e = abstractC3593gMo329a;
            if (abstractC3593gM19088e.mo19079c() == AbstractC3593g.a.TRANSIENT_ERROR) {
                final AbstractC1509o abstractC1509o2 = abstractC1509o;
                this.f26154f.mo29493b(new InterfaceC7479b.a() { // from class: j8.m
                    @Override // p267l8.InterfaceC7479b.a
                    /* JADX INFO: renamed from: j */
                    public final Object mo27594j() {
                        return C6769r.m28695b(this.f26137a, iterable, abstractC1509o2, j10);
                    }
                });
                this.f26152d.mo28678a(abstractC1509o2, i10 + 1, true);
                return abstractC3593gM19088e;
            }
            AbstractC1509o abstractC1509o3 = abstractC1509o;
            this.f26154f.mo29493b(new InterfaceC7479b.a() { // from class: j8.n
                @Override // p267l8.InterfaceC7479b.a
                /* JADX INFO: renamed from: j */
                public final Object mo27594j() {
                    return C6769r.m28698e(this.f26141a, iterable);
                }
            });
            if (abstractC3593gM19088e.mo19079c() == AbstractC3593g.a.OK) {
                long jMax = Math.max(j10, abstractC3593gM19088e.mo19078b());
                if (abstractC1509o3.m8220e()) {
                    this.f26154f.mo29493b(new InterfaceC7479b.a() { // from class: j8.o
                        @Override // p267l8.InterfaceC7479b.a
                        /* JADX INFO: renamed from: j */
                        public final Object mo27594j() {
                            return C6769r.m28696c(this.f26143a);
                        }
                    });
                }
                j10 = jMax;
            } else if (abstractC3593gM19088e.mo19079c() == AbstractC3593g.a.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strMo8165j = ((AbstractC7009k) it2.next()).mo29423b().mo8165j();
                    if (map.containsKey(strMo8165j)) {
                        map.put(strMo8165j, Integer.valueOf(((Integer) map.get(strMo8165j)).intValue() + 1));
                    } else {
                        map.put(strMo8165j, 1);
                    }
                }
                this.f26154f.mo29493b(new InterfaceC7479b.a() { // from class: j8.p
                    @Override // p267l8.InterfaceC7479b.a
                    /* JADX INFO: renamed from: j */
                    public final Object mo27594j() {
                        return C6769r.m28701h(this.f26144a, map);
                    }
                });
            }
            abstractC1509o = abstractC1509o3;
        }
        final AbstractC1509o abstractC1509o4 = abstractC1509o;
        this.f26154f.mo29493b(new InterfaceC7479b.a() { // from class: j8.q
            @Override // p267l8.InterfaceC7479b.a
            /* JADX INFO: renamed from: j */
            public final Object mo27594j() {
                return C6769r.m28700g(this.f26146a, abstractC1509o4, j10);
            }
        });
        return abstractC3593gM19088e;
    }

    /* JADX INFO: renamed from: m */
    public void m28706m(final AbstractC1509o abstractC1509o, final int i10, final Runnable runnable) {
        this.f26153e.execute(new Runnable() { // from class: j8.g
            @Override // java.lang.Runnable
            public final void run() {
                C6769r.m28702i(this.f26124a, abstractC1509o, i10, runnable);
            }
        });
    }
}
