package p185i1;

import android.annotation.SuppressLint;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.nio.ByteBuffer;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import p144g0.C5555r1;
import p372q0.C10212c;
import p549x2.C12778g;

/* JADX INFO: renamed from: i1.c0 */
/* JADX INFO: loaded from: classes.dex */
public class C6383c0 implements InterfaceC6398p {

    /* JADX INFO: renamed from: g */
    public final InterfaceC6398p f24715g;

    /* JADX INFO: renamed from: h */
    public final int f24716h;

    /* JADX INFO: renamed from: i */
    public final int f24717i;

    /* JADX INFO: renamed from: j */
    public final int f24718j;

    /* JADX INFO: renamed from: l */
    public int f24720l;

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f24709a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f24710b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public final Queue<a> f24711c = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: d */
    public final Executor f24712d = C10212c.m40920g(C10212c.m40914a());

    /* JADX INFO: renamed from: e */
    public final Object f24713e = new Object();

    /* JADX INFO: renamed from: f */
    public a f24714f = null;

    /* JADX INFO: renamed from: k */
    public final AtomicBoolean f24719k = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i1.c0$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f24721a;

        /* JADX INFO: renamed from: b */
        public final int f24722b;

        /* JADX INFO: renamed from: c */
        public final ByteBuffer f24723c;

        /* JADX INFO: renamed from: d */
        public long f24724d;

        public a(ByteBuffer byteBuffer, InterfaceC6398p.c cVar, int i10, int i11) {
            byteBuffer.rewind();
            int iLimit = byteBuffer.limit() - byteBuffer.position();
            if (iLimit == cVar.mo27472a()) {
                this.f24721a = i10;
                this.f24722b = i11;
                this.f24723c = byteBuffer;
                this.f24724d = cVar.mo27473b();
                return;
            }
            throw new IllegalStateException("Byte buffer size is not match with packet info: " + iLimit + " != " + cVar.mo27472a());
        }

        /* JADX INFO: renamed from: a */
        public int m27422a() {
            return this.f24723c.remaining();
        }

        /* JADX INFO: renamed from: b */
        public InterfaceC6398p.c m27423b(ByteBuffer byteBuffer) {
            int iRemaining;
            long j10 = this.f24724d;
            int iPosition = this.f24723c.position();
            int iPosition2 = byteBuffer.position();
            if (this.f24723c.remaining() > byteBuffer.remaining()) {
                iRemaining = byteBuffer.remaining();
                this.f24724d += C6402t.m27490d(C6402t.m27493g(iRemaining, this.f24721a), this.f24722b);
                ByteBuffer byteBufferDuplicate = this.f24723c.duplicate();
                byteBufferDuplicate.position(iPosition).limit(iPosition + iRemaining);
                byteBuffer.put(byteBufferDuplicate).limit(iPosition2 + iRemaining).position(iPosition2);
            } else {
                iRemaining = this.f24723c.remaining();
                byteBuffer.put(this.f24723c).limit(iPosition2 + iRemaining).position(iPosition2);
            }
            this.f24723c.position(iPosition + iRemaining);
            return InterfaceC6398p.c.m27471c(iRemaining, j10);
        }
    }

    public C6383c0(InterfaceC6398p interfaceC6398p, AbstractC6378a abstractC6378a) {
        this.f24715g = interfaceC6398p;
        int iM27397d = abstractC6378a.m27397d();
        this.f24716h = iM27397d;
        int iMo27398e = abstractC6378a.mo27398e();
        this.f24717i = iMo27398e;
        C12778g.m48582b(((long) iM27397d) > 0, "mBytesPerFrame must be greater than 0.");
        C12778g.m48582b(((long) iMo27398e) > 0, "mSampleRate must be greater than 0.");
        this.f24718j = 500;
        this.f24720l = iM27397d * Barcode.FORMAT_UPC_E;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m27408c(C6383c0 c6383c0) {
        c6383c0.f24719k.set(false);
        c6383c0.f24715g.stop();
        synchronized (c6383c0.f24713e) {
            c6383c0.f24714f = null;
            c6383c0.f24711c.clear();
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m27409d(C6383c0 c6383c0) {
        c6383c0.getClass();
        try {
            c6383c0.f24715g.start();
            c6383c0.m27419l();
        } catch (InterfaceC6398p.b e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m27410e(C6383c0 c6383c0) {
        c6383c0.f24719k.set(false);
        c6383c0.f24715g.mo27416a();
        synchronized (c6383c0.f24713e) {
            c6383c0.f24714f = null;
            c6383c0.f24711c.clear();
        }
    }

    /* JADX INFO: renamed from: i */
    private void m27414i() {
        C12778g.m48590j(!this.f24710b.get(), "AudioStream has been released.");
    }

    /* JADX INFO: renamed from: j */
    private void m27415j() {
        C12778g.m48590j(this.f24709a.get(), "AudioStream has not been started.");
    }

    @Override // p185i1.InterfaceC6398p
    /* JADX INFO: renamed from: a */
    public void mo27416a() {
        if (this.f24710b.getAndSet(true)) {
            return;
        }
        this.f24712d.execute(new Runnable() { // from class: i1.b0
            @Override // java.lang.Runnable
            public final void run() {
                C6383c0.m27410e(this.f24706a);
            }
        });
    }

    @Override // p185i1.InterfaceC6398p
    /* JADX INFO: renamed from: b */
    public void mo27417b(final InterfaceC6398p.a aVar, final Executor executor) {
        boolean z10 = true;
        C12778g.m48590j(!this.f24709a.get(), "AudioStream can not be started when setCallback.");
        m27414i();
        if (aVar != null && executor == null) {
            z10 = false;
        }
        C12778g.m48582b(z10, "executor can't be null with non-null callback.");
        this.f24712d.execute(new Runnable() { // from class: i1.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f24813a.f24715g.mo27417b(aVar, executor);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    public final void m27418k() {
        if (this.f24719k.get()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f24720l);
            a aVar = new a(byteBufferAllocateDirect, this.f24715g.read(byteBufferAllocateDirect), this.f24716h, this.f24717i);
            int i10 = this.f24718j;
            synchronized (this.f24713e) {
                try {
                    this.f24711c.offer(aVar);
                    while (this.f24711c.size() > i10) {
                        this.f24711c.poll();
                        C5555r1.m25300l("BufferedAudioStream", "Drop audio data due to full of queue.");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f24719k.get()) {
                this.f24712d.execute(new Runnable() { // from class: i1.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f24704a.m27418k();
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m27419l() {
        if (this.f24719k.getAndSet(true)) {
            return;
        }
        m27418k();
    }

    /* JADX INFO: renamed from: m */
    public final void m27420m(int i10) {
        int i11 = this.f24720l;
        if (i11 == i10) {
            return;
        }
        int i12 = this.f24716h;
        this.f24720l = (i10 / i12) * i12;
        C5555r1.m25289a("BufferedAudioStream", "Update buffer size from " + i11 + " to " + this.f24720l);
    }

    /* JADX INFO: renamed from: n */
    public final void m27421n(final int i10) {
        this.f24712d.execute(new Runnable() { // from class: i1.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f24817a.m27420m(i10);
            }
        });
    }

    @Override // p185i1.InterfaceC6398p
    @SuppressLint({"BanThreadSleep"})
    public InterfaceC6398p.c read(ByteBuffer byteBuffer) {
        boolean z10;
        m27414i();
        m27415j();
        m27421n(byteBuffer.remaining());
        InterfaceC6398p.c cVarM27471c = InterfaceC6398p.c.m27471c(0, 0L);
        do {
            synchronized (this.f24713e) {
                try {
                    a aVarPoll = this.f24714f;
                    this.f24714f = null;
                    if (aVarPoll == null) {
                        aVarPoll = this.f24711c.poll();
                    }
                    if (aVarPoll != null) {
                        cVarM27471c = aVarPoll.m27423b(byteBuffer);
                        if (aVarPoll.m27422a() > 0) {
                            this.f24714f = aVarPoll;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            z10 = cVarM27471c.mo27472a() <= 0 && this.f24709a.get() && !this.f24710b.get();
            if (z10) {
                try {
                    Thread.sleep(1L);
                } catch (InterruptedException e10) {
                    C5555r1.m25301m("BufferedAudioStream", "Interruption while waiting for audio data", e10);
                    return cVarM27471c;
                }
            }
        } while (z10);
        return cVarM27471c;
    }

    @Override // p185i1.InterfaceC6398p
    public void start() throws InterfaceC6398p.b {
        m27414i();
        if (this.f24709a.getAndSet(true)) {
            return;
        }
        FutureTask futureTask = new FutureTask(new Runnable() { // from class: i1.y
            @Override // java.lang.Runnable
            public final void run() {
                C6383c0.m27409d(this.f24816a);
            }
        }, null);
        this.f24712d.execute(futureTask);
        try {
            futureTask.get();
        } catch (InterruptedException | ExecutionException e10) {
            this.f24709a.set(false);
            throw new InterfaceC6398p.b(e10);
        }
    }

    @Override // p185i1.InterfaceC6398p
    public void stop() {
        m27414i();
        if (this.f24709a.getAndSet(false)) {
            this.f24712d.execute(new Runnable() { // from class: i1.w
                @Override // java.lang.Runnable
                public final void run() {
                    C6383c0.m27408c(this.f24812a);
                }
            });
        }
    }
}
