package p216jb;

import java.util.Objects;

/* JADX INFO: renamed from: jb.i */
/* JADX INFO: loaded from: classes.dex */
public final class C6822i extends AbstractRunnableC6818e {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6828o f26251b;

    public C6822i(C6828o c6828o) {
        Objects.requireNonNull(c6828o);
        this.f26251b = c6828o;
    }

    @Override // p216jb.AbstractRunnableC6818e
    /* JADX INFO: renamed from: b */
    public final void mo28771b() {
        C6828o c6828o = this.f26251b;
        synchronized (c6828o.f26262f) {
            try {
                if (c6828o.f26267k.get() > 0 && c6828o.f26267k.decrementAndGet() > 0) {
                    c6828o.f26258b.m28768c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                if (c6828o.f26269m != null) {
                    c6828o.f26258b.m28768c("Unbind from service.", new Object[0]);
                    c6828o.f26257a.unbindService(c6828o.f26268l);
                    c6828o.f26263g = false;
                    c6828o.f26269m = null;
                    c6828o.f26268l = null;
                }
                c6828o.m28795w();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
