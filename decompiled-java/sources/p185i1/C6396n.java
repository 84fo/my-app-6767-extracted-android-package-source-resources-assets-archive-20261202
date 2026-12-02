package p185i1;

import android.content.Context;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p144g0.C5555r1;
import p160h1.InterfaceC6076c;
import p283m1.InterfaceC7815h1;
import p297n0.InterfaceC8443a3;
import p372q0.C10212c;
import p404r0.C10577n;
import p404r0.InterfaceC10566c;
import p549x2.C12778g;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: i1.n */
/* JADX INFO: loaded from: classes.dex */
public final class C6396n {

    /* JADX INFO: renamed from: a */
    public final Executor f24752a;

    /* JADX INFO: renamed from: b */
    public final AtomicReference<Boolean> f24753b;

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f24754c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC6398p f24755d;

    /* JADX INFO: renamed from: e */
    public final C6387e0 f24756e;

    /* JADX INFO: renamed from: f */
    public final long f24757f;

    /* JADX INFO: renamed from: g */
    public e f24758g;

    /* JADX INFO: renamed from: h */
    public InterfaceC6076c.a f24759h;

    /* JADX INFO: renamed from: i */
    public boolean f24760i;

    /* JADX INFO: renamed from: j */
    public Executor f24761j;

    /* JADX INFO: renamed from: k */
    public c f24762k;

    /* JADX INFO: renamed from: l */
    public InterfaceC6076c<? extends InterfaceC7815h1> f24763l;

    /* JADX INFO: renamed from: m */
    public InterfaceC10566c<InterfaceC7815h1> f24764m;

    /* JADX INFO: renamed from: n */
    public InterfaceC8443a3.a<InterfaceC6076c.a> f24765n;

    /* JADX INFO: renamed from: o */
    public boolean f24766o;

    /* JADX INFO: renamed from: p */
    public long f24767p;

    /* JADX INFO: renamed from: q */
    public boolean f24768q;

    /* JADX INFO: renamed from: r */
    public boolean f24769r;

    /* JADX INFO: renamed from: s */
    public byte[] f24770s;

    /* JADX INFO: renamed from: t */
    public double f24771t;

    /* JADX INFO: renamed from: u */
    public long f24772u;

    /* JADX INFO: renamed from: v */
    public final int f24773v;

    /* JADX INFO: renamed from: w */
    public final int f24774w;

    /* JADX INFO: renamed from: i1.n$a */
    public class a implements InterfaceC8443a3.a<InterfaceC6076c.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC6076c f24775a;

        public a(InterfaceC6076c interfaceC6076c) {
            this.f24775a = interfaceC6076c;
        }

        @Override // p297n0.InterfaceC8443a3.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo1613a(InterfaceC6076c.a aVar) {
            Objects.requireNonNull(aVar);
            if (C6396n.this.f24763l == this.f24775a) {
                C5555r1.m25289a("AudioSource", "Receive BufferProvider state change: " + C6396n.this.f24759h + " to " + aVar);
                C6396n c6396n = C6396n.this;
                if (c6396n.f24759h != aVar) {
                    c6396n.f24759h = aVar;
                    c6396n.m27453H();
                }
            }
        }

        @Override // p297n0.InterfaceC8443a3.a
        public void onError(Throwable th2) {
            C6396n c6396n = C6396n.this;
            if (c6396n.f24763l == this.f24775a) {
                c6396n.m27457r(th2);
            }
        }
    }

    /* JADX INFO: renamed from: i1.n$b */
    public class b implements InterfaceC10566c<InterfaceC7815h1> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC6076c f24777a;

        public b(InterfaceC6076c interfaceC6076c) {
            this.f24777a = interfaceC6076c;
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(InterfaceC7815h1 interfaceC7815h1) {
            C6396n c6396n = C6396n.this;
            if (!c6396n.f24760i || c6396n.f24763l != this.f24777a) {
                interfaceC7815h1.cancel();
                return;
            }
            if (c6396n.f24766o && c6396n.m27455p()) {
                C6396n.this.m27464y();
            }
            InterfaceC6398p interfaceC6398pM27454m = C6396n.this.m27454m();
            ByteBuffer byteBufferMo32177v = interfaceC7815h1.mo32177v();
            InterfaceC6398p.c cVar = interfaceC6398pM27454m.read(byteBufferMo32177v);
            if (cVar.mo27472a() > 0) {
                C6396n c6396n2 = C6396n.this;
                if (c6396n2.f24769r) {
                    c6396n2.m27460u(byteBufferMo32177v, cVar.mo27472a());
                }
                if (C6396n.this.f24761j != null) {
                    long jMo27473b = cVar.mo27473b();
                    C6396n c6396n3 = C6396n.this;
                    if (jMo27473b - c6396n3.f24772u >= 200) {
                        c6396n3.f24772u = cVar.mo27473b();
                        C6396n.this.m27461v(byteBufferMo32177v);
                    }
                }
                byteBufferMo32177v.limit(byteBufferMo32177v.position() + cVar.mo27472a());
                interfaceC7815h1.mo32175c(TimeUnit.NANOSECONDS.toMicros(cVar.mo27473b()));
                interfaceC7815h1.mo32174b();
            } else {
                C5555r1.m25300l("AudioSource", "Unable to read data from AudioStream.");
                interfaceC7815h1.cancel();
            }
            C6396n.this.m27465z();
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            if (C6396n.this.f24763l != this.f24777a) {
                return;
            }
            C5555r1.m25289a("AudioSource", "Unable to get input buffer, the BufferProvider could be transitioning to INACTIVE state.");
            if (th2 instanceof IllegalStateException) {
                return;
            }
            C6396n.this.m27457r(th2);
        }
    }

    /* JADX INFO: renamed from: i1.n$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo22919a(boolean z10);

        /* JADX INFO: renamed from: b */
        void mo22920b(double d10);

        /* JADX INFO: renamed from: c */
        default void m27468c(boolean z10) {
        }

        void onError(Throwable th2);
    }

    /* JADX INFO: renamed from: i1.n$d */
    public class d implements InterfaceC6398p.a {
        public d() {
        }

        @Override // p185i1.InterfaceC6398p.a
        /* JADX INFO: renamed from: a */
        public void mo27469a(boolean z10) {
            C6396n c6396n = C6396n.this;
            c6396n.f24768q = z10;
            if (c6396n.f24758g == e.STARTED) {
                c6396n.m27458s();
            }
        }
    }

    /* JADX INFO: renamed from: i1.n$e */
    public enum e {
        CONFIGURED,
        STARTED,
        RELEASED
    }

    public C6396n(AbstractC6378a abstractC6378a, Executor executor, Context context) {
        this(abstractC6378a, executor, context, new InterfaceC6399q() { // from class: i1.h
            @Override // p185i1.InterfaceC6399q
            /* JADX INFO: renamed from: a */
            public final InterfaceC6398p mo27431a(AbstractC6378a abstractC6378a2, Context context2) {
                return new C6401s(abstractC6378a2, context2);
            }
        }, 3000L);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m27432a(final C6396n c6396n, final C13018c.a aVar) {
        c6396n.f24752a.execute(new Runnable() { // from class: i1.k
            @Override // java.lang.Runnable
            public final void run() {
                C6396n.m27437f(this.f24745a, aVar);
            }
        });
        return "AudioSource-release";
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m27433b(C6396n c6396n, Executor executor, c cVar) {
        int iOrdinal = c6396n.f24758g.ordinal();
        if (iOrdinal == 0) {
            c6396n.f24761j = executor;
            c6396n.f24762k = cVar;
        } else if (iOrdinal == 1 || iOrdinal == 2) {
            throw new AssertionError("The audio recording callback must be registered before the audio source is started.");
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m27435d(C6396n c6396n, InterfaceC6076c interfaceC6076c) {
        int iOrdinal = c6396n.f24758g.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2) {
                throw new AssertionError("AudioSource is released");
            }
        } else if (c6396n.f24763l != interfaceC6076c) {
            c6396n.m27463x(interfaceC6076c);
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m27436e(C6396n c6396n, boolean z10) {
        int iOrdinal = c6396n.f24758g.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2) {
                throw new AssertionError("AudioSource is released");
            }
        } else {
            if (c6396n.f24769r == z10) {
                return;
            }
            c6396n.f24769r = z10;
            if (c6396n.f24758g == e.STARTED) {
                c6396n.m27458s();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m27437f(C6396n c6396n, C13018c.a aVar) {
        c6396n.getClass();
        try {
            int iOrdinal = c6396n.f24758g.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                c6396n.m27463x(null);
                c6396n.f24756e.mo27416a();
                c6396n.f24755d.mo27416a();
                c6396n.m27452G();
                c6396n.m27448C(e.RELEASED);
            }
            aVar.m49680c(null);
        } catch (Throwable th2) {
            aVar.m49683f(th2);
        }
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m27438g(C6396n c6396n) {
        int iOrdinal = c6396n.f24758g.ordinal();
        if (iOrdinal == 1) {
            c6396n.m27448C(e.CONFIGURED);
            c6396n.m27453H();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            C5555r1.m25300l("AudioSource", "AudioSource is released. Calling stop() is a no-op.");
        }
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m27442k(C6396n c6396n, boolean z10) {
        int iOrdinal = c6396n.f24758g.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 2) {
                throw new AssertionError("AudioSource is released");
            }
            return;
        }
        c6396n.f24753b.set(null);
        c6396n.f24754c.set(false);
        c6396n.m27448C(e.STARTED);
        c6396n.m27456q(z10);
        c6396n.m27453H();
    }

    /* JADX INFO: renamed from: l */
    public static InterfaceC6076c.a m27443l(InterfaceC6076c<? extends InterfaceC7815h1> interfaceC6076c) {
        try {
            InterfaceFutureC10017x<? extends InterfaceC7815h1> interfaceFutureC10017xMo32253b = interfaceC6076c.mo32253b();
            if (interfaceFutureC10017xMo32253b.isDone()) {
                return (InterfaceC6076c.a) interfaceFutureC10017xMo32253b.get();
            }
        } catch (InterruptedException | ExecutionException unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static long m27444n() {
        return System.nanoTime();
    }

    /* JADX INFO: renamed from: o */
    public static boolean m27445o(int i10, int i11, int i12) {
        return C6401s.m27482n(i10, i11, i12);
    }

    /* JADX INFO: renamed from: A */
    public void m27446A(final Executor executor, final c cVar) {
        this.f24752a.execute(new Runnable() { // from class: i1.l
            @Override // java.lang.Runnable
            public final void run() {
                C6396n.m27433b(this.f24747a, executor, cVar);
            }
        });
    }

    /* JADX INFO: renamed from: B */
    public void m27447B(final InterfaceC6076c<? extends InterfaceC7815h1> interfaceC6076c) {
        this.f24752a.execute(new Runnable() { // from class: i1.g
            @Override // java.lang.Runnable
            public final void run() {
                C6396n.m27435d(this.f24739a, interfaceC6076c);
            }
        });
    }

    /* JADX INFO: renamed from: C */
    public void m27448C(e eVar) {
        C5555r1.m25289a("AudioSource", "Transitioning internal state: " + this.f24758g + " --> " + eVar);
        this.f24758g = eVar;
    }

    /* JADX INFO: renamed from: D */
    public void m27449D(final boolean z10) {
        this.f24752a.execute(new Runnable() { // from class: i1.f
            @Override // java.lang.Runnable
            public final void run() {
                C6396n.m27442k(this.f24737a, z10);
            }
        });
    }

    /* JADX INFO: renamed from: E */
    public final void m27450E() {
        if (this.f24760i) {
            return;
        }
        try {
            C5555r1.m25289a("AudioSource", "startSendingAudio");
            this.f24755d.start();
            this.f24766o = false;
        } catch (InterfaceC6398p.b e10) {
            C5555r1.m25301m("AudioSource", "Failed to start AudioStream", e10);
            this.f24766o = true;
            this.f24756e.start();
            this.f24767p = m27444n();
            m27458s();
        }
        this.f24760i = true;
        m27465z();
    }

    /* JADX INFO: renamed from: F */
    public void m27451F() {
        this.f24752a.execute(new Runnable() { // from class: i1.b
            @Override // java.lang.Runnable
            public final void run() {
                C6396n.m27438g(this.f24705a);
            }
        });
    }

    /* JADX INFO: renamed from: G */
    public final void m27452G() {
        if (this.f24760i) {
            this.f24760i = false;
            C5555r1.m25289a("AudioSource", "stopSendingAudio");
            this.f24755d.stop();
        }
    }

    /* JADX INFO: renamed from: H */
    public void m27453H() {
        if (this.f24758g != e.STARTED) {
            m27452G();
            return;
        }
        boolean z10 = this.f24759h == InterfaceC6076c.a.ACTIVE;
        m27459t(!z10);
        if (z10) {
            m27450E();
        } else {
            m27452G();
        }
    }

    /* JADX INFO: renamed from: m */
    public InterfaceC6398p m27454m() {
        return this.f24766o ? this.f24756e : this.f24755d;
    }

    /* JADX INFO: renamed from: p */
    public boolean m27455p() {
        C12778g.m48589i(this.f24767p > 0);
        return m27444n() - this.f24767p >= this.f24757f;
    }

    /* JADX INFO: renamed from: q */
    public void m27456q(final boolean z10) {
        this.f24752a.execute(new Runnable() { // from class: i1.i
            @Override // java.lang.Runnable
            public final void run() {
                C6396n.m27436e(this.f24741a, z10);
            }
        });
    }

    /* JADX INFO: renamed from: r */
    public void m27457r(final Throwable th2) {
        Executor executor = this.f24761j;
        final c cVar = this.f24762k;
        if (executor == null || cVar == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: i1.d
            @Override // java.lang.Runnable
            public final void run() {
                cVar.onError(th2);
            }
        });
    }

    /* JADX INFO: renamed from: s */
    public void m27458s() {
        Executor executor = this.f24761j;
        final c cVar = this.f24762k;
        if (executor == null || cVar == null) {
            return;
        }
        final boolean z10 = this.f24769r || this.f24766o || this.f24768q;
        if (Objects.equals(this.f24753b.getAndSet(Boolean.valueOf(z10)), Boolean.valueOf(z10))) {
            return;
        }
        executor.execute(new Runnable() { // from class: i1.j
            @Override // java.lang.Runnable
            public final void run() {
                cVar.mo22919a(z10);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public void m27459t(final boolean z10) {
        Executor executor = this.f24761j;
        final c cVar = this.f24762k;
        if (executor == null || cVar == null || this.f24754c.getAndSet(z10) == z10) {
            return;
        }
        executor.execute(new Runnable() { // from class: i1.c
            @Override // java.lang.Runnable
            public final void run() {
                cVar.m27468c(z10);
            }
        });
    }

    /* JADX INFO: renamed from: u */
    public void m27460u(ByteBuffer byteBuffer, int i10) {
        byte[] bArr = this.f24770s;
        if (bArr == null || bArr.length < i10) {
            this.f24770s = new byte[i10];
        }
        int iPosition = byteBuffer.position();
        byteBuffer.put(this.f24770s, 0, i10);
        byteBuffer.limit(byteBuffer.position()).position(iPosition);
    }

    /* JADX INFO: renamed from: v */
    public void m27461v(ByteBuffer byteBuffer) {
        Executor executor = this.f24761j;
        final c cVar = this.f24762k;
        if (this.f24773v == 2) {
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            double dMax = 0.0d;
            while (shortBufferAsShortBuffer.hasRemaining()) {
                dMax = Math.max(dMax, Math.abs((int) shortBufferAsShortBuffer.get()));
            }
            this.f24771t = dMax / 32767.0d;
            if (executor == null || cVar == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: i1.m
                @Override // java.lang.Runnable
                public final void run() {
                    cVar.mo22920b(this.f24750a.f24771t);
                }
            });
        }
    }

    /* JADX INFO: renamed from: w */
    public InterfaceFutureC10017x<Void> m27462w() {
        return C13018c.m49677a(new C13018c.c() { // from class: i1.e
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C6396n.m27432a(this.f24728a, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: x */
    public final void m27463x(InterfaceC6076c<? extends InterfaceC7815h1> interfaceC6076c) {
        InterfaceC6076c<? extends InterfaceC7815h1> interfaceC6076c2 = this.f24763l;
        if (interfaceC6076c2 != null) {
            InterfaceC8443a3.a<InterfaceC6076c.a> aVar = this.f24765n;
            Objects.requireNonNull(aVar);
            interfaceC6076c2.mo32255d(aVar);
            this.f24763l = null;
            this.f24765n = null;
            this.f24764m = null;
            this.f24759h = InterfaceC6076c.a.INACTIVE;
            m27453H();
        }
        if (interfaceC6076c != null) {
            this.f24763l = interfaceC6076c;
            this.f24765n = new a(interfaceC6076c);
            this.f24764m = new b(interfaceC6076c);
            InterfaceC6076c.a aVarM27443l = m27443l(interfaceC6076c);
            if (aVarM27443l != null) {
                this.f24759h = aVarM27443l;
                m27453H();
            }
            this.f24763l.mo32254c(this.f24752a, this.f24765n);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m27464y() {
        C12778g.m48589i(this.f24766o);
        try {
            this.f24755d.start();
            C5555r1.m25289a("AudioSource", "Retry start AudioStream succeed");
            this.f24756e.stop();
            this.f24766o = false;
        } catch (InterfaceC6398p.b e10) {
            C5555r1.m25301m("AudioSource", "Retry start AudioStream failed", e10);
            this.f24767p = m27444n();
        }
    }

    /* JADX INFO: renamed from: z */
    public void m27465z() {
        InterfaceC6076c<? extends InterfaceC7815h1> interfaceC6076c = this.f24763l;
        Objects.requireNonNull(interfaceC6076c);
        InterfaceFutureC10017x<? extends InterfaceC7815h1> interfaceFutureC10017xMo26586e = interfaceC6076c.mo26586e();
        InterfaceC10566c<InterfaceC7815h1> interfaceC10566c = this.f24764m;
        Objects.requireNonNull(interfaceC10566c);
        C10577n.m41839j(interfaceFutureC10017xMo26586e, interfaceC10566c, this.f24752a);
    }

    public C6396n(AbstractC6378a abstractC6378a, Executor executor, Context context, InterfaceC6399q interfaceC6399q, long j10) throws C6397o {
        this.f24753b = new AtomicReference<>(null);
        this.f24754c = new AtomicBoolean(false);
        this.f24758g = e.CONFIGURED;
        this.f24759h = InterfaceC6076c.a.INACTIVE;
        this.f24772u = 0L;
        Executor executorM40920g = C10212c.m40920g(executor);
        this.f24752a = executorM40920g;
        this.f24757f = TimeUnit.MILLISECONDS.toNanos(j10);
        try {
            C6383c0 c6383c0 = new C6383c0(interfaceC6399q.mo27431a(abstractC6378a, context), abstractC6378a);
            this.f24755d = c6383c0;
            c6383c0.mo27417b(new d(), executorM40920g);
            this.f24756e = new C6387e0(abstractC6378a);
            this.f24773v = abstractC6378a.mo27395b();
            this.f24774w = abstractC6378a.mo27396c();
        } catch (InterfaceC6398p.b | IllegalArgumentException e10) {
            throw new C6397o("Unable to create AudioStream", e10);
        }
    }
}
