package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.d8 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9263d8 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9236bf f35123a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9338hf f35124b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BinderC9432n8 f35125c;

    public RunnableC9263d8(BinderC9432n8 binderC9432n8, C9236bf c9236bf, C9338hf c9338hf) {
        this.f35123a = c9236bf;
        this.f35124b = c9338hf;
        Objects.requireNonNull(binderC9432n8);
        this.f35125c = binderC9432n8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC9432n8 binderC9432n8 = this.f35125c;
        binderC9432n8.m38082z2().m38317E();
        C9236bf c9236bf = this.f35123a;
        if (c9236bf.zza() != null) {
            binderC9432n8.m38082z2().m38349c0(c9236bf, this.f35124b);
        } else {
            C9338hf c9338hf = this.f35124b;
            binderC9432n8.m38082z2().m38350d0(c9236bf.f35052g, c9338hf);
        }
    }
}
