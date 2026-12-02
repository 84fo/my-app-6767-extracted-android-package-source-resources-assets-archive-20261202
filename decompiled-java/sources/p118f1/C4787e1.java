package p118f1;

import java.util.concurrent.atomic.AtomicBoolean;
import p353p0.C9822d;
import p549x2.C12778g;

/* JADX INFO: renamed from: f1.e1 */
/* JADX INFO: loaded from: classes.dex */
public final class C4787e1 implements AutoCloseable {

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f19169a;

    /* JADX INFO: renamed from: b */
    public final C4825r0 f19170b;

    /* JADX INFO: renamed from: c */
    public final long f19171c;

    /* JADX INFO: renamed from: d */
    public final AbstractC4833u f19172d;

    /* JADX INFO: renamed from: e */
    public final boolean f19173e;

    /* JADX INFO: renamed from: f */
    public final C9822d f19174f;

    public C4787e1(C4825r0 c4825r0, long j10, AbstractC4833u abstractC4833u, boolean z10, boolean z11) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f19169a = atomicBoolean;
        C9822d c9822dM39269b = C9822d.m39269b();
        this.f19174f = c9822dM39269b;
        this.f19170b = c4825r0;
        this.f19171c = j10;
        this.f19172d = abstractC4833u;
        this.f19173e = z10;
        if (z11) {
            atomicBoolean.set(true);
        } else {
            c9822dM39269b.m39271c("stop");
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4787e1 m22683a(C4839w c4839w, long j10) {
        C12778g.m48588h(c4839w, "The given PendingRecording cannot be null.");
        return new C4787e1(c4839w.getRecorder(), j10, c4839w.getOutputOptions(), c4839w.getIsPersistent(), true);
    }

    /* JADX INFO: renamed from: b */
    public static C4787e1 m22684b(C4839w c4839w, long j10) {
        C12778g.m48588h(c4839w, "The given PendingRecording cannot be null.");
        return new C4787e1(c4839w.getRecorder(), j10, c4839w.getOutputOptions(), c4839w.getIsPersistent(), false);
    }

    /* JADX INFO: renamed from: c */
    public AbstractC4833u m22685c() {
        return this.f19172d;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        m22688f(0, null);
    }

    /* JADX INFO: renamed from: d */
    public long m22686d() {
        return this.f19171c;
    }

    /* JADX INFO: renamed from: e */
    public void m22687e() {
        close();
    }

    /* JADX INFO: renamed from: f */
    public final void m22688f(int i10, Throwable th2) throws Throwable {
        this.f19174f.m39270a();
        if (this.f19169a.getAndSet(true)) {
            return;
        }
        this.f19170b.m22910x0(this, i10, th2);
    }

    public void finalize() throws Throwable {
        try {
            this.f19174f.m39272d();
            m22688f(10, new RuntimeException("Recording stopped due to being garbage collected."));
        } finally {
            super.finalize();
        }
    }
}
