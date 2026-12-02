package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.ib */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9351ib implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9317gb f35526a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9317gb f35527b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f35528c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f35529d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9452ob f35530e;

    public RunnableC9351ib(C9452ob c9452ob, C9317gb c9317gb, C9317gb c9317gb2, long j10, boolean z10) {
        this.f35526a = c9317gb;
        this.f35527b = c9317gb2;
        this.f35528c = j10;
        this.f35529d = z10;
        Objects.requireNonNull(c9452ob);
        this.f35530e = c9452ob;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35530e.m38091B(this.f35526a, this.f35527b, this.f35528c, this.f35529d, null);
    }
}
