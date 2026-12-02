package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.q7 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9482q7 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9339i f35852a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9338hf f35853b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BinderC9432n8 f35854c;

    public RunnableC9482q7(BinderC9432n8 binderC9432n8, C9339i c9339i, C9338hf c9338hf) {
        this.f35852a = c9339i;
        this.f35853b = c9338hf;
        Objects.requireNonNull(binderC9432n8);
        this.f35854c = binderC9432n8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC9432n8 binderC9432n8 = this.f35854c;
        binderC9432n8.m38082z2().m38317E();
        C9339i c9339i = this.f35852a;
        if (c9339i.f35498h.zza() == null) {
            binderC9432n8.m38082z2().m38367m0(c9339i, this.f35853b);
        } else {
            binderC9432n8.m38082z2().m38363k0(c9339i, this.f35853b);
        }
    }
}
