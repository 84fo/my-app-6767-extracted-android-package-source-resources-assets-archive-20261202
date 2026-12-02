package p118f1;

import java.util.concurrent.Executor;
import p549x2.InterfaceC12772a;

/* JADX INFO: renamed from: f1.k */
/* JADX INFO: loaded from: classes.dex */
public final class C4803k extends C4825r0.j {

    /* JADX INFO: renamed from: h */
    public final AbstractC4833u f19211h;

    /* JADX INFO: renamed from: i */
    public final Executor f19212i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC12772a<AbstractC4777b2> f19213j;

    /* JADX INFO: renamed from: k */
    public final boolean f19214k;

    /* JADX INFO: renamed from: l */
    public final boolean f19215l;

    /* JADX INFO: renamed from: m */
    public final long f19216m;

    public C4803k(AbstractC4833u abstractC4833u, Executor executor, InterfaceC12772a<AbstractC4777b2> interfaceC12772a, boolean z10, boolean z11, long j10) {
        if (abstractC4833u == null) {
            throw new NullPointerException("Null getOutputOptions");
        }
        this.f19211h = abstractC4833u;
        this.f19212i = executor;
        this.f19213j = interfaceC12772a;
        this.f19214k = z10;
        this.f19215l = z11;
        this.f19216m = j10;
    }

    public boolean equals(Object obj) {
        Executor executor;
        InterfaceC12772a<AbstractC4777b2> interfaceC12772a;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C4825r0.j) {
            C4825r0.j jVar = (C4825r0.j) obj;
            if (this.f19211h.equals(jVar.mo22729p()) && ((executor = this.f19212i) != null ? executor.equals(jVar.mo22727n()) : jVar.mo22727n() == null) && ((interfaceC12772a = this.f19213j) != null ? interfaceC12772a.equals(jVar.mo22728o()) : jVar.mo22728o() == null) && this.f19214k == jVar.mo22731u() && this.f19215l == jVar.mo22732z() && this.f19216m == jVar.mo22730r()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f19211h.hashCode() ^ 1000003) * 1000003;
        Executor executor = this.f19212i;
        int iHashCode2 = (iHashCode ^ (executor == null ? 0 : executor.hashCode())) * 1000003;
        InterfaceC12772a<AbstractC4777b2> interfaceC12772a = this.f19213j;
        int iHashCode3 = (((iHashCode2 ^ (interfaceC12772a != null ? interfaceC12772a.hashCode() : 0)) * 1000003) ^ (this.f19214k ? 1231 : 1237)) * 1000003;
        int i10 = this.f19215l ? 1231 : 1237;
        long j10 = this.f19216m;
        return ((iHashCode3 ^ i10) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    @Override // p118f1.C4825r0.j
    /* JADX INFO: renamed from: n */
    public Executor mo22727n() {
        return this.f19212i;
    }

    @Override // p118f1.C4825r0.j
    /* JADX INFO: renamed from: o */
    public InterfaceC12772a<AbstractC4777b2> mo22728o() {
        return this.f19213j;
    }

    @Override // p118f1.C4825r0.j
    /* JADX INFO: renamed from: p */
    public AbstractC4833u mo22729p() {
        return this.f19211h;
    }

    @Override // p118f1.C4825r0.j
    /* JADX INFO: renamed from: r */
    public long mo22730r() {
        return this.f19216m;
    }

    public String toString() {
        return "RecordingRecord{getOutputOptions=" + this.f19211h + ", getCallbackExecutor=" + this.f19212i + ", getEventListener=" + this.f19213j + ", hasAudioEnabled=" + this.f19214k + ", isPersistent=" + this.f19215l + ", getRecordingId=" + this.f19216m + "}";
    }

    @Override // p118f1.C4825r0.j
    /* JADX INFO: renamed from: u */
    public boolean mo22731u() {
        return this.f19214k;
    }

    @Override // p118f1.C4825r0.j
    /* JADX INFO: renamed from: z */
    public boolean mo22732z() {
        return this.f19215l;
    }
}
