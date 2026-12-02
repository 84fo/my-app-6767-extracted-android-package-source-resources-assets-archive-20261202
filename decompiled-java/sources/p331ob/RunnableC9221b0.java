package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9221b0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f35017a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f35018b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9257d2 f35019c;

    public RunnableC9221b0(C9257d2 c9257d2, String str, long j10) {
        this.f35017a = str;
        this.f35018b = j10;
        Objects.requireNonNull(c9257d2);
        this.f35019c = c9257d2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35019c.m37693m(this.f35017a, this.f35018b);
    }
}
