package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.kb */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9384kb implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f35587a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9452ob f35588b;

    public RunnableC9384kb(C9452ob c9452ob, long j10) {
        this.f35587a = j10;
        Objects.requireNonNull(c9452ob);
        this.f35588b = c9452ob;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9452ob c9452ob = this.f35588b;
        c9452ob.f35744a.m37998M().m37691k(this.f35587a);
        c9452ob.f35753e = null;
    }
}
