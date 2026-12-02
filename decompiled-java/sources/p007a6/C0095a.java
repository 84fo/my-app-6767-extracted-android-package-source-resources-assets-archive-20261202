package p007a6;

import java.util.HashMap;
import java.util.Map;
import p150g6.C5670j0;
import p583y5.AbstractC13134w;
import p583y5.InterfaceC13092b;
import p583y5.InterfaceC13109j0;
import p613z5.InterfaceC13719u;

/* JADX INFO: renamed from: a6.a */
/* JADX INFO: loaded from: classes.dex */
public class C0095a {

    /* JADX INFO: renamed from: e */
    public static final String f316e = AbstractC13134w.m50185i("DelayedWorkTracker");

    /* JADX INFO: renamed from: a */
    public final InterfaceC13719u f317a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC13109j0 f318b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC13092b f319c;

    /* JADX INFO: renamed from: d */
    public final Map<String, Runnable> f320d = new HashMap();

    /* JADX INFO: renamed from: a6.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C5670j0 f321a;

        public a(C5670j0 c5670j0) {
            this.f321a = c5670j0;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC13134w.m50183e().mo50186a(C0095a.f316e, "Scheduling work " + this.f321a.id);
            C0095a.this.f317a.mo277e(this.f321a);
        }
    }

    public C0095a(InterfaceC13719u interfaceC13719u, InterfaceC13109j0 interfaceC13109j0, InterfaceC13092b interfaceC13092b) {
        this.f317a = interfaceC13719u;
        this.f318b = interfaceC13109j0;
        this.f319c = interfaceC13092b;
    }

    /* JADX INFO: renamed from: a */
    public void m271a(C5670j0 c5670j0, long j10) {
        Runnable runnableRemove = this.f320d.remove(c5670j0.id);
        if (runnableRemove != null) {
            this.f318b.mo50123a(runnableRemove);
        }
        a aVar = new a(c5670j0);
        this.f320d.put(c5670j0.id, aVar);
        this.f318b.mo50124b(j10 - this.f319c.mo50065a(), aVar);
    }

    /* JADX INFO: renamed from: b */
    public void m272b(String str) {
        Runnable runnableRemove = this.f320d.remove(str);
        if (runnableRemove != null) {
            this.f318b.mo50123a(runnableRemove);
        }
    }
}
