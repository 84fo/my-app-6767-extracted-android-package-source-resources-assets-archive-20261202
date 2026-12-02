package p331ob;

import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import p242k9.C7038b;

/* JADX INFO: renamed from: ob.rc */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9504rc implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7038b f35891a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ServiceConnectionC9520sc f35892b;

    public RunnableC9504rc(ServiceConnectionC9520sc serviceConnectionC9520sc, C7038b c7038b) {
        this.f35891a = c7038b;
        Objects.requireNonNull(serviceConnectionC9520sc);
        this.f35892b = serviceConnectionC9520sc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9616yc c9616yc = this.f35892b.f35934c;
        c9616yc.m38506O(null);
        if (this.f35891a.m29526B3() != 7777) {
            c9616yc.m38503L();
            return;
        }
        if (c9616yc.m38507P() == null) {
            c9616yc.m38508Q(Executors.newScheduledThreadPool(1));
        }
        c9616yc.m38507P().schedule(new Runnable() { // from class: ob.pc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                final C9616yc c9616yc2 = this.f35829a.f35892b.f35934c;
                c9616yc2.f35744a.mo38002b().m37951t(new Runnable() { // from class: ob.qc
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        c9616yc2.m38537w();
                    }
                });
            }
        }, ((Long) C9277e5.f35218a0.m37699b(null)).longValue(), TimeUnit.MILLISECONDS);
    }
}
