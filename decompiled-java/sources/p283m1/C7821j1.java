package p283m1;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p404r0.C10577n;
import p549x2.C12778g;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: m1.j1 */
/* JADX INFO: loaded from: classes.dex */
public class C7821j1 implements InterfaceC7815h1 {

    /* JADX INFO: renamed from: a */
    public final MediaCodec f29694a;

    /* JADX INFO: renamed from: b */
    public final int f29695b;

    /* JADX INFO: renamed from: c */
    public final ByteBuffer f29696c;

    /* JADX INFO: renamed from: d */
    public final InterfaceFutureC10017x<Void> f29697d;

    /* JADX INFO: renamed from: e */
    public final C13018c.a<Void> f29698e;

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f29699f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g */
    public long f29700g = 0;

    /* JADX INFO: renamed from: h */
    public boolean f29701h = false;

    public C7821j1(MediaCodec mediaCodec, int i10) {
        this.f29694a = (MediaCodec) C12778g.m48587g(mediaCodec);
        this.f29695b = C12778g.m48584d(i10);
        this.f29696c = mediaCodec.getInputBuffer(i10);
        final AtomicReference atomicReference = new AtomicReference();
        this.f29697d = C13018c.m49677a(new C13018c.c() { // from class: m1.i1
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C7821j1.m32282e(atomicReference, aVar);
            }
        });
        this.f29698e = (C13018c.a) C12778g.m48587g((C13018c.a) atomicReference.get());
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m32282e(AtomicReference atomicReference, C13018c.a aVar) {
        atomicReference.set(aVar);
        return "Terminate InputBuffer";
    }

    @Override // p283m1.InterfaceC7815h1
    /* JADX INFO: renamed from: a */
    public void mo32173a(boolean z10) {
        m32283f();
        this.f29701h = z10;
    }

    @Override // p283m1.InterfaceC7815h1
    /* JADX INFO: renamed from: b */
    public boolean mo32174b() {
        if (this.f29699f.getAndSet(true)) {
            return false;
        }
        try {
            this.f29694a.queueInputBuffer(this.f29695b, this.f29696c.position(), this.f29696c.limit(), this.f29700g, this.f29701h ? 4 : 0);
            this.f29698e.m49680c(null);
            return true;
        } catch (IllegalStateException e10) {
            this.f29698e.m49683f(e10);
            return false;
        }
    }

    @Override // p283m1.InterfaceC7815h1
    /* JADX INFO: renamed from: c */
    public void mo32175c(long j10) {
        m32283f();
        C12778g.m48581a(j10 >= 0);
        this.f29700g = j10;
    }

    @Override // p283m1.InterfaceC7815h1
    public boolean cancel() {
        if (this.f29699f.getAndSet(true)) {
            return false;
        }
        try {
            this.f29694a.queueInputBuffer(this.f29695b, 0, 0, 0L, 0);
            this.f29698e.m49680c(null);
        } catch (IllegalStateException e10) {
            this.f29698e.m49683f(e10);
        }
        return true;
    }

    @Override // p283m1.InterfaceC7815h1
    /* JADX INFO: renamed from: d */
    public InterfaceFutureC10017x<Void> mo32176d() {
        return C10577n.m41848s(this.f29697d);
    }

    /* JADX INFO: renamed from: f */
    public final void m32283f() {
        if (this.f29699f.get()) {
            throw new IllegalStateException("The buffer is submitted or canceled.");
        }
    }

    @Override // p283m1.InterfaceC7815h1
    /* JADX INFO: renamed from: v */
    public ByteBuffer mo32177v() {
        m32283f();
        return this.f29696c;
    }
}
