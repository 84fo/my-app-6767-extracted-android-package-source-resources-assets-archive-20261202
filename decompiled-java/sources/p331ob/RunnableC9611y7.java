package p331ob;

import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.y7 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9611y7 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9338hf f36175a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BinderC9432n8 f36176b;

    public RunnableC9611y7(BinderC9432n8 binderC9432n8, C9338hf c9338hf) {
        this.f36175a = c9338hf;
        Objects.requireNonNull(binderC9432n8);
        this.f36176b = binderC9432n8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC9432n8 binderC9432n8 = this.f36176b;
        binderC9432n8.m38082z2().m38317E();
        C9570ve c9570veM38082z2 = binderC9432n8.m38082z2();
        c9570veM38082z2.mo38002b().mo37719h();
        c9570veM38082z2.m38335O0();
        C9338hf c9338hf = this.f36175a;
        C9177s.m37501f(c9338hf.f35475f);
        c9570veM38082z2.m38337P0(c9338hf);
        c9570veM38082z2.m38338Q0(c9338hf);
    }
}
