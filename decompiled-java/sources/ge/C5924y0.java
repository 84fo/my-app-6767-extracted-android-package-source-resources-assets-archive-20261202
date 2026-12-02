package ge;

/* JADX INFO: renamed from: ge.y0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5924y0 extends AbstractRunnableC5916u0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5885f f23010b;

    public C5924y0(C5885f c5885f) {
        this.f23010b = c5885f;
    }

    @Override // ge.AbstractRunnableC5916u0
    /* JADX INFO: renamed from: b */
    public final void mo26076b() {
        synchronized (this.f23010b.f22972f) {
            try {
                if (this.f23010b.f22978l.get() > 0 && this.f23010b.f22978l.decrementAndGet() > 0) {
                    this.f23010b.f22968b.m26146c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                C5885f c5885f = this.f23010b;
                if (c5885f.f22980n != null) {
                    c5885f.f22968b.m26146c("Unbind from service.", new Object[0]);
                    C5885f c5885f2 = this.f23010b;
                    c5885f2.f22967a.unbindService(c5885f2.f22979m);
                    this.f23010b.f22973g = false;
                    this.f23010b.f22980n = null;
                    this.f23010b.f22979m = null;
                }
                this.f23010b.m26102x();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
