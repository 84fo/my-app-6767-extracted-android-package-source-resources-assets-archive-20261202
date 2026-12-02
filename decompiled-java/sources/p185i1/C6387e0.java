package p185i1;

import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p144g0.C5555r1;
import p549x2.C12778g;

/* JADX INFO: renamed from: i1.e0 */
/* JADX INFO: loaded from: classes.dex */
public class C6387e0 implements InterfaceC6398p {

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f24729a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f24730b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public final int f24731c;

    /* JADX INFO: renamed from: d */
    public final int f24732d;

    /* JADX INFO: renamed from: e */
    public byte[] f24733e;

    /* JADX INFO: renamed from: f */
    public long f24734f;

    /* JADX INFO: renamed from: g */
    public InterfaceC6398p.a f24735g;

    /* JADX INFO: renamed from: h */
    public Executor f24736h;

    public C6387e0(AbstractC6378a abstractC6378a) {
        this.f24731c = abstractC6378a.m27397d();
        this.f24732d = abstractC6378a.mo27398e();
    }

    /* JADX INFO: renamed from: d */
    public static void m27425d(long j10) {
        long jM27428g = j10 - m27428g();
        if (jM27428g > 0) {
            try {
                Thread.sleep(TimeUnit.NANOSECONDS.toMillis(jM27428g));
            } catch (InterruptedException e10) {
                C5555r1.m25301m("SilentAudioStream", "Ignore interruption", e10);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m27426e() {
        C12778g.m48590j(!this.f24730b.get(), "AudioStream has been released.");
    }

    /* JADX INFO: renamed from: f */
    private void m27427f() {
        C12778g.m48590j(this.f24729a.get(), "AudioStream has not been started.");
    }

    /* JADX INFO: renamed from: g */
    public static long m27428g() {
        return System.nanoTime();
    }

    @Override // p185i1.InterfaceC6398p
    /* JADX INFO: renamed from: a */
    public void mo27416a() {
        this.f24730b.getAndSet(true);
    }

    @Override // p185i1.InterfaceC6398p
    /* JADX INFO: renamed from: b */
    public void mo27417b(InterfaceC6398p.a aVar, Executor executor) {
        boolean z10 = true;
        C12778g.m48590j(!this.f24729a.get(), "AudioStream can not be started when setCallback.");
        m27426e();
        if (aVar != null && executor == null) {
            z10 = false;
        }
        C12778g.m48582b(z10, "executor can't be null with non-null callback.");
        this.f24735g = aVar;
        this.f24736h = executor;
    }

    /* JADX INFO: renamed from: h */
    public final void m27429h() {
        final InterfaceC6398p.a aVar = this.f24735g;
        Executor executor = this.f24736h;
        if (aVar == null || executor == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: i1.d0
            @Override // java.lang.Runnable
            public final void run() {
                aVar.mo27469a(true);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public final void m27430i(ByteBuffer byteBuffer, int i10) {
        C12778g.m48589i(i10 <= byteBuffer.remaining());
        byte[] bArr = this.f24733e;
        if (bArr == null || bArr.length < i10) {
            this.f24733e = new byte[i10];
        }
        int iPosition = byteBuffer.position();
        byteBuffer.put(this.f24733e, 0, i10).limit(i10 + iPosition).position(iPosition);
    }

    @Override // p185i1.InterfaceC6398p
    public InterfaceC6398p.c read(ByteBuffer byteBuffer) {
        m27426e();
        m27427f();
        long jM27493g = C6402t.m27493g(byteBuffer.remaining(), this.f24731c);
        int iM27491e = (int) C6402t.m27491e(jM27493g, this.f24731c);
        if (iM27491e <= 0) {
            return InterfaceC6398p.c.m27471c(0, this.f24734f);
        }
        long jM27490d = this.f24734f + C6402t.m27490d(jM27493g, this.f24732d);
        m27425d(jM27490d);
        m27430i(byteBuffer, iM27491e);
        InterfaceC6398p.c cVarM27471c = InterfaceC6398p.c.m27471c(iM27491e, this.f24734f);
        this.f24734f = jM27490d;
        return cVarM27471c;
    }

    @Override // p185i1.InterfaceC6398p
    public void start() {
        m27426e();
        if (this.f24729a.getAndSet(true)) {
            return;
        }
        this.f24734f = m27428g();
        m27429h();
    }

    @Override // p185i1.InterfaceC6398p
    public void stop() {
        m27426e();
        this.f24729a.set(false);
    }
}
