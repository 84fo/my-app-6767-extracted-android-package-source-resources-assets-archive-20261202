package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.r7 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9499r7 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9339i f35883a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BinderC9432n8 f35884b;

    public RunnableC9499r7(BinderC9432n8 binderC9432n8, C9339i c9339i) {
        this.f35883a = c9339i;
        Objects.requireNonNull(binderC9432n8);
        this.f35884b = binderC9432n8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC9432n8 binderC9432n8 = this.f35884b;
        binderC9432n8.m38082z2().m38317E();
        C9339i c9339i = this.f35883a;
        if (c9339i.f35498h.zza() == null) {
            binderC9432n8.m38082z2().m38365l0(c9339i);
        } else {
            binderC9432n8.m38082z2().m38361j0(c9339i);
        }
    }
}
