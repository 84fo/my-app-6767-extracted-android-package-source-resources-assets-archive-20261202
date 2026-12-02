package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.lb */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9401lb implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9317gb f35646a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f35647b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9452ob f35648c;

    public RunnableC9401lb(C9452ob c9452ob, C9317gb c9317gb, long j10) {
        this.f35646a = c9317gb;
        this.f35647b = j10;
        Objects.requireNonNull(c9452ob);
        this.f35648c = c9452ob;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9452ob c9452ob = this.f35648c;
        c9452ob.m38092C(this.f35646a, false, this.f35647b);
        c9452ob.f35753e = null;
        c9452ob.f35744a.m37995J().m38535u(null);
    }
}
