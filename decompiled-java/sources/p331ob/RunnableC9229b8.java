package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.b8 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9229b8 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9340i0 f35039a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f35040b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BinderC9432n8 f35041c;

    public RunnableC9229b8(BinderC9432n8 binderC9432n8, C9340i0 c9340i0, String str) {
        this.f35039a = c9340i0;
        this.f35040b = str;
        Objects.requireNonNull(binderC9432n8);
        this.f35041c = binderC9432n8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC9432n8 binderC9432n8 = this.f35041c;
        binderC9432n8.m38082z2().m38317E();
        binderC9432n8.m38082z2().m38358i(this.f35039a, this.f35040b);
    }
}
