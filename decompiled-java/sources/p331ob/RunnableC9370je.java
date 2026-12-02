package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.je */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9370je implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9586we f35563a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9570ve f35564b;

    public RunnableC9370je(C9570ve c9570ve, C9586we c9586we) {
        this.f35563a = c9586we;
        Objects.requireNonNull(c9570ve);
        this.f35564b = c9570ve;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9570ve c9570ve = this.f35564b;
        c9570ve.m38383u0(this.f35563a);
        c9570ve.m38310A0();
    }
}
