package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.o9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9450o9 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f35745a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f35746b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f35747c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f35748d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9566va f35749e;

    public RunnableC9450o9(C9566va c9566va, String str, String str2, Object obj, long j10) {
        this.f35745a = str;
        this.f35746b = str2;
        this.f35747c = obj;
        this.f35748d = j10;
        Objects.requireNonNull(c9566va);
        this.f35749e = c9566va;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35749e.m38239B(this.f35745a, this.f35746b, this.f35747c, this.f35748d);
    }
}
