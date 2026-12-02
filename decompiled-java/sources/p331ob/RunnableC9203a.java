package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.a */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9203a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f34974a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f34975b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9257d2 f34976c;

    public RunnableC9203a(C9257d2 c9257d2, String str, long j10) {
        this.f34974a = str;
        this.f34975b = j10;
        Objects.requireNonNull(c9257d2);
        this.f34976c = c9257d2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f34976c.m37692l(this.f34974a, this.f34975b);
    }
}
