package p283m1;

import android.annotation.SuppressLint;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Range;
import android.util.Rational;
import android.view.Surface;
import androidx.camera.video.internal.compat.quirk.AudioEncoderIgnoresInputTimestampQuirk;
import androidx.camera.video.internal.compat.quirk.CameraUseInconsistentTimebaseQuirk;
import androidx.camera.video.internal.compat.quirk.CodecStuckOnFlushQuirk;
import androidx.camera.video.internal.compat.quirk.EncoderNotUsePersistentInputSurfaceQuirk;
import androidx.camera.video.internal.compat.quirk.PrematureEndOfStreamVideoQuirk;
import androidx.camera.video.internal.compat.quirk.PreviewFreezeAfterHighSpeedRecordingQuirk;
import androidx.camera.video.internal.compat.quirk.SignalEosOutputBufferNotComeQuirk;
import androidx.camera.video.internal.compat.quirk.StopCodecAfterSurfaceRemovalCrashMediaServerQuirk;
import androidx.camera.video.internal.compat.quirk.VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p144g0.C5555r1;
import p160h1.C6077d;
import p160h1.InterfaceC6076c;
import p234k1.C6944c;
import p297n0.EnumC8444a4;
import p297n0.InterfaceC8443a3;
import p298n1.C8579a;
import p321o1.C9082h;
import p372q0.C10212c;
import p404r0.C10577n;
import p404r0.InterfaceC10566c;
import p446t.InterfaceC11160a;
import p549x2.C12778g;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: m1.i0 */
/* JADX INFO: loaded from: classes.dex */
public class C7817i0 implements InterfaceC7825l {

    /* JADX INFO: renamed from: H */
    public static final Range<Long> f29617H = Range.create(Long.MAX_VALUE, Long.MAX_VALUE);

    /* JADX INFO: renamed from: G */
    public Future<?> f29624G;

    /* JADX INFO: renamed from: a */
    public final String f29625a;

    /* JADX INFO: renamed from: c */
    public final boolean f29627c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC7831n f29628d;

    /* JADX INFO: renamed from: e */
    public final MediaFormat f29629e;

    /* JADX INFO: renamed from: f */
    public final MediaCodec f29630f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC7825l.b f29631g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC7809f1 f29632h;

    /* JADX INFO: renamed from: i */
    public final Executor f29633i;

    /* JADX INFO: renamed from: j */
    public final InterfaceFutureC10017x<Void> f29634j;

    /* JADX INFO: renamed from: k */
    public final C13018c.a<Void> f29635k;

    /* JADX INFO: renamed from: q */
    public final EnumC8444a4 f29641q;

    /* JADX INFO: renamed from: r */
    public final InterfaceC7836o1 f29642r;

    /* JADX INFO: renamed from: s */
    public final Rational f29643s;

    /* JADX INFO: renamed from: t */
    public final boolean f29644t;

    /* JADX INFO: renamed from: w */
    public f f29647w;

    /* JADX INFO: renamed from: b */
    public final Object f29626b = new Object();

    /* JADX INFO: renamed from: l */
    public final Queue<Integer> f29636l = new ArrayDeque();

    /* JADX INFO: renamed from: m */
    public final Queue<C13018c.a<InterfaceC7815h1>> f29637m = new ArrayDeque();

    /* JADX INFO: renamed from: n */
    public final Set<InterfaceC7815h1> f29638n = new HashSet();

    /* JADX INFO: renamed from: o */
    public final Set<C7822k> f29639o = new HashSet();

    /* JADX INFO: renamed from: p */
    public final Deque<Range<Long>> f29640p = new ArrayDeque();

    /* JADX INFO: renamed from: u */
    public InterfaceC7828m f29645u = InterfaceC7828m.f29714a;

    /* JADX INFO: renamed from: v */
    public Executor f29646v = C10212c.m40915b();

    /* JADX INFO: renamed from: x */
    public Range<Long> f29648x = f29617H;

    /* JADX INFO: renamed from: y */
    public long f29649y = 0;

    /* JADX INFO: renamed from: z */
    public boolean f29650z = false;

    /* JADX INFO: renamed from: A */
    public Long f29618A = null;

    /* JADX INFO: renamed from: B */
    public Future<?> f29619B = null;

    /* JADX INFO: renamed from: C */
    public g f29620C = null;

    /* JADX INFO: renamed from: D */
    public boolean f29621D = false;

    /* JADX INFO: renamed from: E */
    public boolean f29622E = false;

    /* JADX INFO: renamed from: F */
    public boolean f29623F = false;

    /* JADX INFO: renamed from: m1.i0$a */
    public class a implements InterfaceC10566c<InterfaceC7815h1> {

        /* JADX INFO: renamed from: m1.i0$a$a, reason: collision with other inner class name */
        public class C14145a implements InterfaceC10566c<Void> {
            public C14145a() {
            }

            @Override // p404r0.InterfaceC10566c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Void r10) {
            }

            @Override // p404r0.InterfaceC10566c
            public void onFailure(Throwable th2) {
                if (th2 instanceof MediaCodec.CodecException) {
                    C7817i0.this.m32211L((MediaCodec.CodecException) th2);
                } else {
                    C7817i0.this.m32210K(0, th2.getMessage(), th2);
                }
            }
        }

        public a() {
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(InterfaceC7815h1 interfaceC7815h1) {
            interfaceC7815h1.mo32175c(C7817i0.this.m32208I());
            interfaceC7815h1.mo32173a(true);
            interfaceC7815h1.mo32174b();
            C10577n.m41839j(interfaceC7815h1.mo32176d(), new C14145a(), C7817i0.this.f29633i);
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            C7817i0.this.m32210K(0, "Unable to acquire InputBuffer.", th2);
        }
    }

    /* JADX INFO: renamed from: m1.i0$b */
    public class b extends C7821j1 {
        public b(MediaCodec mediaCodec, int i10) {
            super(mediaCodec, i10);
        }

        @Override // p283m1.C7821j1, p283m1.InterfaceC7815h1
        /* JADX INFO: renamed from: c */
        public void mo32175c(long j10) {
            C7817i0 c7817i0 = C7817i0.this;
            if (!c7817i0.f29627c) {
                j10 = c7817i0.m32232e0(j10);
            }
            super.mo32175c(j10);
        }
    }

    /* JADX INFO: renamed from: m1.i0$c */
    public class c implements InterfaceC7836o1 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC11160a f29654a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC7836o1 f29655b;

        public c(InterfaceC11160a interfaceC11160a, InterfaceC7836o1 interfaceC7836o1) {
            this.f29654a = interfaceC11160a;
            this.f29655b = interfaceC7836o1;
        }

        @Override // p283m1.InterfaceC7836o1
        /* JADX INFO: renamed from: a */
        public long mo32239a() {
            return ((Long) this.f29654a.apply(Long.valueOf(this.f29655b.mo32239a()))).longValue();
        }

        @Override // p283m1.InterfaceC7836o1
        /* JADX INFO: renamed from: b */
        public long mo32240b() {
            return ((Long) this.f29654a.apply(Long.valueOf(this.f29655b.mo32240b()))).longValue();
        }
    }

    /* JADX INFO: renamed from: m1.i0$d */
    public static class d {
        /* JADX INFO: renamed from: a */
        public static Surface m32241a() {
            return MediaCodec.createPersistentInputSurface();
        }

        /* JADX INFO: renamed from: b */
        public static void m32242b(MediaCodec mediaCodec, Surface surface) {
            mediaCodec.setInputSurface(surface);
        }
    }

    /* JADX INFO: renamed from: m1.i0$e */
    public class e implements InterfaceC7825l.a {

        /* JADX INFO: renamed from: a */
        public final Map<InterfaceC8443a3.a<? super InterfaceC6076c.a>, Executor> f29656a = new LinkedHashMap();

        /* JADX INFO: renamed from: b */
        public InterfaceC6076c.a f29657b = InterfaceC6076c.a.INACTIVE;

        /* JADX INFO: renamed from: c */
        public final List<InterfaceFutureC10017x<InterfaceC7815h1>> f29658c = new ArrayList();

        public e() {
        }

        /* JADX INFO: renamed from: h */
        public static /* synthetic */ Object m32245h(final e eVar, final C13018c.a aVar) {
            C7817i0.this.f29633i.execute(new Runnable() { // from class: m1.q0
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.m49680c(this.f29725a.f29657b);
                }
            });
            return "fetchData";
        }

        /* JADX INFO: renamed from: i */
        public static /* synthetic */ void m32246i(e eVar, final InterfaceC8443a3.a aVar, Executor executor) {
            eVar.f29656a.put((InterfaceC8443a3.a) C12778g.m48587g(aVar), (Executor) C12778g.m48587g(executor));
            final InterfaceC6076c.a aVar2 = eVar.f29657b;
            executor.execute(new Runnable() { // from class: m1.r0
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.mo1613a(aVar2);
                }
            });
        }

        /* JADX INFO: renamed from: m */
        public static /* synthetic */ Object m32250m(final e eVar, final C13018c.a aVar) {
            C7817i0.this.f29633i.execute(new Runnable() { // from class: m1.s0
                @Override // java.lang.Runnable
                public final void run() {
                    C7817i0.e.m32251n(this.f29741a, aVar);
                }
            });
            return "acquireBuffer";
        }

        /* JADX INFO: renamed from: n */
        public static /* synthetic */ void m32251n(final e eVar, C13018c.a aVar) {
            InterfaceC6076c.a aVar2 = eVar.f29657b;
            if (aVar2 == InterfaceC6076c.a.ACTIVE) {
                final InterfaceFutureC10017x<InterfaceC7815h1> interfaceFutureC10017xM32205F = C7817i0.this.m32205F();
                C10577n.m41849t(interfaceFutureC10017xM32205F, aVar);
                aVar.m49678a(new Runnable() { // from class: m1.j0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f29692a.m32256p(interfaceFutureC10017xM32205F);
                    }
                }, C10212c.m40915b());
                eVar.f29658c.add(interfaceFutureC10017xM32205F);
                interfaceFutureC10017xM32205F.mo39979a(new Runnable() { // from class: m1.k0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f29709a.f29658c.remove(interfaceFutureC10017xM32205F);
                    }
                }, C7817i0.this.f29633i);
                return;
            }
            if (aVar2 == InterfaceC6076c.a.INACTIVE) {
                aVar.m49683f(new IllegalStateException("BufferProvider is not active."));
                return;
            }
            aVar.m49683f(new IllegalStateException("Unknown state: " + eVar.f29657b));
        }

        @Override // p297n0.InterfaceC8443a3
        /* JADX INFO: renamed from: b */
        public InterfaceFutureC10017x<InterfaceC6076c.a> mo32253b() {
            return C13018c.m49677a(new C13018c.c() { // from class: m1.m0
                @Override // p579y1.C13018c.c
                /* JADX INFO: renamed from: a */
                public final Object mo18588a(C13018c.a aVar) {
                    return C7817i0.e.m32245h(this.f29715a, aVar);
                }
            });
        }

        @Override // p297n0.InterfaceC8443a3
        /* JADX INFO: renamed from: c */
        public void mo32254c(final Executor executor, final InterfaceC8443a3.a<? super InterfaceC6076c.a> aVar) {
            C7817i0.this.f29633i.execute(new Runnable() { // from class: m1.l0
                @Override // java.lang.Runnable
                public final void run() {
                    C7817i0.e.m32246i(this.f29711a, aVar, executor);
                }
            });
        }

        @Override // p297n0.InterfaceC8443a3
        /* JADX INFO: renamed from: d */
        public void mo32255d(final InterfaceC8443a3.a<? super InterfaceC6076c.a> aVar) {
            C7817i0.this.f29633i.execute(new Runnable() { // from class: m1.o0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f29719a.f29656a.remove(C12778g.m48587g(aVar));
                }
            });
        }

        @Override // p160h1.InterfaceC6076c
        /* JADX INFO: renamed from: e */
        public InterfaceFutureC10017x<InterfaceC7815h1> mo26586e() {
            return C13018c.m49677a(new C13018c.c() { // from class: m1.p0
                @Override // p579y1.C13018c.c
                /* JADX INFO: renamed from: a */
                public final Object mo18588a(C13018c.a aVar) {
                    return C7817i0.e.m32250m(this.f29722a, aVar);
                }
            });
        }

        /* JADX INFO: renamed from: p */
        public final void m32256p(InterfaceFutureC10017x<InterfaceC7815h1> interfaceFutureC10017x) {
            if (interfaceFutureC10017x.cancel(true)) {
                return;
            }
            C12778g.m48589i(interfaceFutureC10017x.isDone());
            try {
                interfaceFutureC10017x.get().cancel();
            } catch (InterruptedException | CancellationException | ExecutionException e10) {
                C5555r1.m25300l(C7817i0.this.f29625a, "Unable to cancel the input buffer: " + e10);
            }
        }

        /* JADX INFO: renamed from: q */
        public void m32257q(boolean z10) {
            final InterfaceC6076c.a aVar = z10 ? InterfaceC6076c.a.ACTIVE : InterfaceC6076c.a.INACTIVE;
            if (this.f29657b == aVar) {
                return;
            }
            this.f29657b = aVar;
            if (aVar == InterfaceC6076c.a.INACTIVE) {
                Iterator<InterfaceFutureC10017x<InterfaceC7815h1>> it = this.f29658c.iterator();
                while (it.hasNext()) {
                    it.next().cancel(true);
                }
                this.f29658c.clear();
            }
            for (final Map.Entry<InterfaceC8443a3.a<? super InterfaceC6076c.a>, Executor> entry : this.f29656a.entrySet()) {
                try {
                    entry.getValue().execute(new Runnable() { // from class: m1.n0
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((InterfaceC8443a3.a) entry.getKey()).mo1613a(aVar);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    C5555r1.m25292d(C7817i0.this.f29625a, "Unable to post to the supplied executor.", e10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: m1.i0$f */
    public enum f {
        CONFIGURED,
        STARTED,
        PAUSED,
        STOPPING,
        PENDING_START,
        PENDING_START_PAUSED,
        PENDING_RELEASE,
        ERROR,
        RELEASED
    }

    /* JADX INFO: renamed from: m1.i0$g */
    public class g extends MediaCodec.Callback {

        /* JADX INFO: renamed from: a */
        public final C9082h f29670a;

        /* JADX INFO: renamed from: b */
        public boolean f29671b;

        /* JADX INFO: renamed from: c */
        public boolean f29672c = false;

        /* JADX INFO: renamed from: d */
        public boolean f29673d = false;

        /* JADX INFO: renamed from: e */
        public boolean f29674e = false;

        /* JADX INFO: renamed from: f */
        public long f29675f = 0;

        /* JADX INFO: renamed from: g */
        public long f29676g = 0;

        /* JADX INFO: renamed from: h */
        public boolean f29677h = false;

        /* JADX INFO: renamed from: i */
        public boolean f29678i = false;

        /* JADX INFO: renamed from: j */
        public boolean f29679j = false;

        /* JADX INFO: renamed from: k */
        public boolean f29680k;

        /* JADX INFO: renamed from: m1.i0$g$a */
        public class a implements InterfaceC10566c<Void> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C7822k f29682a;

            public a(C7822k c7822k) {
                this.f29682a = c7822k;
            }

            @Override // p404r0.InterfaceC10566c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Void r10) {
                C7817i0.this.f29639o.remove(this.f29682a);
            }

            @Override // p404r0.InterfaceC10566c
            public void onFailure(Throwable th2) {
                C7817i0.this.f29639o.remove(this.f29682a);
                if (th2 instanceof MediaCodec.CodecException) {
                    C7817i0.this.m32211L((MediaCodec.CodecException) th2);
                } else {
                    C7817i0.this.m32210K(0, th2.getMessage(), th2);
                }
            }
        }

        public g() {
            this.f29671b = true;
            boolean z10 = C7817i0.this.f29627c;
            this.f29680k = z10;
            if (z10) {
                this.f29670a = new C9082h(C7817i0.this.f29642r, C7817i0.this.f29641q, (CameraUseInconsistentTimebaseQuirk) C6944c.m29107b(CameraUseInconsistentTimebaseQuirk.class));
            } else {
                this.f29670a = null;
            }
            CodecStuckOnFlushQuirk codecStuckOnFlushQuirk = (CodecStuckOnFlushQuirk) C6944c.m29107b(CodecStuckOnFlushQuirk.class);
            if (codecStuckOnFlushQuirk == null || !codecStuckOnFlushQuirk.m1523h(C7817i0.this.f29629e.getString("mime"))) {
                return;
            }
            this.f29671b = false;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ MediaFormat m32259a(MediaFormat mediaFormat) {
            return mediaFormat;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m32260b(g gVar, Executor executor, final InterfaceC7828m interfaceC7828m) {
            if (C7817i0.this.f29647w == f.ERROR) {
                return;
            }
            try {
                Objects.requireNonNull(interfaceC7828m);
                executor.execute(new Runnable() { // from class: m1.t0
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC7828m.mo22914a();
                    }
                });
            } catch (RejectedExecutionException e10) {
                C5555r1.m25292d(C7817i0.this.f29625a, "Unable to post to the supplied executor.", e10);
            }
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ void m32263e(g gVar, MediaCodec.BufferInfo bufferInfo, MediaCodec mediaCodec, int i10) {
            C7817i0 c7817i0;
            final InterfaceC7828m interfaceC7828m;
            Executor executor;
            if (gVar.f29679j) {
                C5555r1.m25300l(C7817i0.this.f29625a, "Receives frame after codec is reset.");
                return;
            }
            switch (C7817i0.this.f29647w) {
                case CONFIGURED:
                case ERROR:
                case RELEASED:
                    return;
                case STARTED:
                case PAUSED:
                case STOPPING:
                case PENDING_START:
                case PENDING_START_PAUSED:
                case PENDING_RELEASE:
                    synchronized (C7817i0.this.f29626b) {
                        c7817i0 = C7817i0.this;
                        interfaceC7828m = c7817i0.f29645u;
                        executor = c7817i0.f29646v;
                        break;
                    }
                    if (c7817i0.f29627c && c7817i0.m32215S()) {
                        bufferInfo.presentationTimeUs = C7817i0.this.m32232e0(bufferInfo.presentationTimeUs);
                    }
                    if (!gVar.f29672c) {
                        gVar.f29672c = true;
                        try {
                            Objects.requireNonNull(interfaceC7828m);
                            executor.execute(new Runnable() { // from class: m1.z0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    interfaceC7828m.mo22917e();
                                }
                            });
                        } catch (RejectedExecutionException e10) {
                            C5555r1.m25292d(C7817i0.this.f29625a, "Unable to post to the supplied executor.", e10);
                        }
                        break;
                    }
                    if (!gVar.m32267i(bufferInfo)) {
                        try {
                            C7817i0.this.f29630f.releaseOutputBuffer(i10, false);
                        } catch (MediaCodec.CodecException e11) {
                            C7817i0.this.m32211L(e11);
                            return;
                        }
                        break;
                    } else {
                        if (!gVar.f29673d) {
                            gVar.f29673d = true;
                            C5555r1.m25289a(C7817i0.this.f29625a, "data timestampUs = " + bufferInfo.presentationTimeUs + ", data timebase = " + C7817i0.this.f29641q + ", current system uptimeMs = " + SystemClock.uptimeMillis() + ", current system realtimeMs = " + SystemClock.elapsedRealtime());
                        }
                        MediaCodec.BufferInfo bufferInfoM32271m = gVar.m32271m(bufferInfo);
                        gVar.f29676g = bufferInfoM32271m.presentationTimeUs;
                        try {
                            gVar.m32272n(new C7822k(mediaCodec, i10, bufferInfoM32271m), interfaceC7828m, executor);
                        } catch (MediaCodec.CodecException e12) {
                            C7817i0.this.m32211L(e12);
                            return;
                        }
                        break;
                    }
                    if (!gVar.f29674e && gVar.m32268j(bufferInfo)) {
                        gVar.m32270l();
                    }
                    if (gVar.f29680k) {
                        gVar.f29680k = false;
                        return;
                    }
                    return;
                default:
                    throw new IllegalStateException("Unknown state: " + C7817i0.this.f29647w);
            }
        }

        /* JADX INFO: renamed from: f */
        public static /* synthetic */ void m32264f(g gVar, final MediaFormat mediaFormat) {
            final InterfaceC7828m interfaceC7828m;
            Executor executor;
            if (gVar.f29679j) {
                C5555r1.m25300l(C7817i0.this.f29625a, "Receives onOutputFormatChanged after codec is reset.");
                return;
            }
            switch (C7817i0.this.f29647w) {
                case CONFIGURED:
                case ERROR:
                case RELEASED:
                    return;
                case STARTED:
                case PAUSED:
                case STOPPING:
                case PENDING_START:
                case PENDING_START_PAUSED:
                case PENDING_RELEASE:
                    C7817i0 c7817i0 = C7817i0.this;
                    if (c7817i0.f29627c && c7817i0.m32215S()) {
                        mediaFormat.setInteger("time-lapse-enable", 1);
                        mediaFormat.setInteger("time-lapse-fps", ((AbstractC7839p1) C7817i0.this.f29628d).mo32143f());
                    }
                    synchronized (C7817i0.this.f29626b) {
                        C7817i0 c7817i1 = C7817i0.this;
                        interfaceC7828m = c7817i1.f29645u;
                        executor = c7817i1.f29646v;
                        break;
                    }
                    try {
                        executor.execute(new Runnable() { // from class: m1.a1
                            @Override // java.lang.Runnable
                            public final void run() {
                                interfaceC7828m.mo22918f(new InterfaceC7827l1() { // from class: m1.d1
                                    @Override // p283m1.InterfaceC7827l1
                                    /* JADX INFO: renamed from: a */
                                    public final MediaFormat mo32162a() {
                                        return C7817i0.g.m32259a(mediaFormat);
                                    }
                                });
                            }
                        });
                        return;
                    } catch (RejectedExecutionException e10) {
                        C5555r1.m25292d(C7817i0.this.f29625a, "Unable to post to the supplied executor.", e10);
                        return;
                    }
                default:
                    throw new IllegalStateException("Unknown state: " + C7817i0.this.f29647w);
            }
        }

        /* JADX INFO: renamed from: g */
        public static /* synthetic */ void m32265g(g gVar, int i10) {
            if (gVar.f29679j) {
                C5555r1.m25300l(C7817i0.this.f29625a, "Receives input frame after codec is reset.");
                return;
            }
            switch (C7817i0.this.f29647w) {
                case CONFIGURED:
                case ERROR:
                case RELEASED:
                    return;
                case STARTED:
                case PAUSED:
                case STOPPING:
                case PENDING_START:
                case PENDING_START_PAUSED:
                case PENDING_RELEASE:
                    C7817i0.this.f29636l.offer(Integer.valueOf(i10));
                    C7817i0.this.m32216T();
                    return;
                default:
                    throw new IllegalStateException("Unknown state: " + C7817i0.this.f29647w);
            }
        }

        /* JADX INFO: renamed from: h */
        public static /* synthetic */ void m32266h(g gVar, MediaCodec.CodecException codecException) {
            switch (C7817i0.this.f29647w) {
                case CONFIGURED:
                case ERROR:
                case RELEASED:
                    return;
                case STARTED:
                case PAUSED:
                case STOPPING:
                case PENDING_START:
                case PENDING_START_PAUSED:
                case PENDING_RELEASE:
                    C7817i0.this.m32211L(codecException);
                    return;
                default:
                    throw new IllegalStateException("Unknown state: " + C7817i0.this.f29647w);
            }
        }

        /* JADX INFO: renamed from: i */
        public final boolean m32267i(MediaCodec.BufferInfo bufferInfo) {
            if (this.f29674e) {
                C5555r1.m25289a(C7817i0.this.f29625a, "Drop buffer by already reach end of stream.");
                return false;
            }
            if (bufferInfo.size <= 0) {
                C5555r1.m25289a(C7817i0.this.f29625a, "Drop buffer by invalid buffer size.");
                return false;
            }
            if ((bufferInfo.flags & 2) != 0) {
                C5555r1.m25289a(C7817i0.this.f29625a, "Drop buffer by codec config.");
                return false;
            }
            C9082h c9082h = this.f29670a;
            if (c9082h != null) {
                bufferInfo.presentationTimeUs = c9082h.m37126b(bufferInfo.presentationTimeUs);
            }
            long j10 = bufferInfo.presentationTimeUs;
            if (j10 <= this.f29675f) {
                C5555r1.m25289a(C7817i0.this.f29625a, "Drop buffer by out of order buffer from MediaCodec.");
                return false;
            }
            this.f29675f = j10;
            if (!C7817i0.this.f29648x.contains(Long.valueOf(j10))) {
                C5555r1.m25289a(C7817i0.this.f29625a, "Drop buffer by not in start-stop range.");
                C7817i0 c7817i0 = C7817i0.this;
                if (c7817i0.f29650z && bufferInfo.presentationTimeUs >= ((Long) c7817i0.f29648x.getUpper()).longValue()) {
                    Future<?> future = C7817i0.this.f29619B;
                    if (future != null) {
                        future.cancel(true);
                    }
                    C7817i0.this.f29618A = Long.valueOf(bufferInfo.presentationTimeUs);
                    C7817i0.this.m32224a0();
                    C7817i0.this.f29650z = false;
                }
                return false;
            }
            if (m32275q(bufferInfo)) {
                C5555r1.m25289a(C7817i0.this.f29625a, "Drop buffer by pause.");
                return false;
            }
            if (C7817i0.this.m32209J(bufferInfo) <= this.f29676g) {
                C5555r1.m25289a(C7817i0.this.f29625a, "Drop buffer by adjusted time is less than the last sent time.");
                if (C7817i0.this.f29627c && C7817i0.m32184Q(bufferInfo)) {
                    this.f29678i = true;
                }
                return false;
            }
            if (!this.f29673d && !this.f29678i && C7817i0.this.f29627c) {
                this.f29678i = true;
            }
            if (this.f29678i) {
                if (!C7817i0.m32184Q(bufferInfo)) {
                    C5555r1.m25289a(C7817i0.this.f29625a, "Drop buffer by not a key frame.");
                    C7817i0.this.m32219W();
                    return false;
                }
                this.f29678i = false;
            }
            return true;
        }

        /* JADX INFO: renamed from: j */
        public final boolean m32268j(MediaCodec.BufferInfo bufferInfo) {
            if (!C7817i0.m32183N(bufferInfo) || m32273o()) {
                return this.f29671b && m32269k(bufferInfo);
            }
            return true;
        }

        /* JADX INFO: renamed from: k */
        public final boolean m32269k(MediaCodec.BufferInfo bufferInfo) {
            C7817i0 c7817i0 = C7817i0.this;
            return c7817i0.f29623F && bufferInfo.presentationTimeUs > ((Long) c7817i0.f29648x.getUpper()).longValue();
        }

        /* JADX INFO: renamed from: l */
        public void m32270l() {
            C7817i0 c7817i0;
            final InterfaceC7828m interfaceC7828m;
            final Executor executor;
            C5555r1.m25289a(C7817i0.this.f29625a, "reachEndData");
            if (this.f29674e) {
                return;
            }
            this.f29674e = true;
            if (C7817i0.this.f29624G != null) {
                C7817i0.this.f29624G.cancel(false);
                C7817i0.this.f29624G = null;
            }
            synchronized (C7817i0.this.f29626b) {
                c7817i0 = C7817i0.this;
                interfaceC7828m = c7817i0.f29645u;
                executor = c7817i0.f29646v;
            }
            c7817i0.m32230d0(new Runnable() { // from class: m1.b1
                @Override // java.lang.Runnable
                public final void run() {
                    C7817i0.g.m32260b(this.f29557a, executor, interfaceC7828m);
                }
            });
        }

        /* JADX INFO: renamed from: m */
        public final MediaCodec.BufferInfo m32271m(MediaCodec.BufferInfo bufferInfo) {
            long jM32209J = C7817i0.this.m32209J(bufferInfo);
            if (bufferInfo.presentationTimeUs == jM32209J) {
                return bufferInfo;
            }
            C12778g.m48589i(jM32209J > this.f29676g);
            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
            bufferInfo2.set(bufferInfo.offset, bufferInfo.size, jM32209J, bufferInfo.flags);
            return bufferInfo2;
        }

        /* JADX INFO: renamed from: n */
        public final void m32272n(final C7822k c7822k, final InterfaceC7828m interfaceC7828m, Executor executor) {
            C7817i0.this.f29639o.add(c7822k);
            C10577n.m41839j(c7822k.m32285b(), new a(c7822k), C7817i0.this.f29633i);
            try {
                executor.execute(new Runnable() { // from class: m1.c1
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC7828m.mo22915b(c7822k);
                    }
                });
            } catch (RejectedExecutionException e10) {
                C5555r1.m25292d(C7817i0.this.f29625a, "Unable to post to the supplied executor.", e10);
                c7822k.close();
            }
        }

        /* JADX INFO: renamed from: o */
        public final boolean m32273o() {
            return this.f29680k && C6944c.m29107b(PrematureEndOfStreamVideoQuirk.class) != null;
        }

        @Override // android.media.MediaCodec.Callback
        public void onError(MediaCodec mediaCodec, final MediaCodec.CodecException codecException) {
            C7817i0.this.f29633i.execute(new Runnable() { // from class: m1.x0
                @Override // java.lang.Runnable
                public final void run() {
                    C7817i0.g.m32266h(this.f29764a, codecException);
                }
            });
        }

        @Override // android.media.MediaCodec.Callback
        public void onInputBufferAvailable(MediaCodec mediaCodec, final int i10) {
            C7817i0.this.f29633i.execute(new Runnable() { // from class: m1.v0
                @Override // java.lang.Runnable
                public final void run() {
                    C7817i0.g.m32265g(this.f29755a, i10);
                }
            });
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputBufferAvailable(final MediaCodec mediaCodec, final int i10, final MediaCodec.BufferInfo bufferInfo) {
            C7817i0.this.f29633i.execute(new Runnable() { // from class: m1.w0
                @Override // java.lang.Runnable
                public final void run() {
                    C7817i0.g.m32263e(this.f29759a, bufferInfo, mediaCodec, i10);
                }
            });
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputFormatChanged(MediaCodec mediaCodec, final MediaFormat mediaFormat) {
            C5555r1.m25289a(C7817i0.this.f29625a, "onOutputFormatChanged: mediaFormat = " + mediaFormat + ", CSD data = " + C6077d.m26591d(mediaFormat));
            C7817i0.this.f29633i.execute(new Runnable() { // from class: m1.y0
                @Override // java.lang.Runnable
                public final void run() {
                    C7817i0.g.m32264f(this.f29767a, mediaFormat);
                }
            });
        }

        /* JADX INFO: renamed from: p */
        public void m32274p() {
            this.f29679j = true;
        }

        /* JADX INFO: renamed from: q */
        public final boolean m32275q(MediaCodec.BufferInfo bufferInfo) {
            Executor executor;
            final InterfaceC7828m interfaceC7828m;
            C7817i0.this.m32235g0(bufferInfo.presentationTimeUs);
            boolean zM32214P = C7817i0.this.m32214P(bufferInfo.presentationTimeUs);
            boolean z10 = this.f29677h;
            if (!z10 && zM32214P) {
                C5555r1.m25289a(C7817i0.this.f29625a, "Switch to pause state");
                this.f29677h = true;
                synchronized (C7817i0.this.f29626b) {
                    C7817i0 c7817i0 = C7817i0.this;
                    executor = c7817i0.f29646v;
                    interfaceC7828m = c7817i0.f29645u;
                }
                Objects.requireNonNull(interfaceC7828m);
                executor.execute(new Runnable() { // from class: m1.u0
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC7828m.m32287d();
                    }
                });
                C7817i0 c7817i1 = C7817i0.this;
                if (c7817i1.f29647w == f.PAUSED && ((c7817i1.f29627c || C6944c.m29107b(AudioEncoderIgnoresInputTimestampQuirk.class) == null) && (!C7817i0.this.f29627c || C6944c.m29107b(VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk.class) == null))) {
                    InterfaceC7825l.b bVar = C7817i0.this.f29631g;
                    if (bVar instanceof e) {
                        ((e) bVar).m32257q(false);
                    }
                    C7817i0.this.m32221Y(true);
                }
                C7817i0.this.f29618A = Long.valueOf(bufferInfo.presentationTimeUs);
                C7817i0 c7817i2 = C7817i0.this;
                if (c7817i2.f29650z) {
                    Future<?> future = c7817i2.f29619B;
                    if (future != null) {
                        future.cancel(true);
                    }
                    C7817i0.this.m32224a0();
                    C7817i0.this.f29650z = false;
                }
            } else if (z10 && !zM32214P) {
                C5555r1.m25289a(C7817i0.this.f29625a, "Switch to resume state");
                this.f29677h = false;
                if (C7817i0.this.f29627c && !C7817i0.m32184Q(bufferInfo)) {
                    this.f29678i = true;
                }
            }
            return this.f29677h;
        }
    }

    /* JADX INFO: renamed from: m1.i0$h */
    public class h implements InterfaceC7825l.c {

        /* JADX INFO: renamed from: b */
        public Surface f29685b;

        /* JADX INFO: renamed from: d */
        public InterfaceC7825l.c.a f29687d;

        /* JADX INFO: renamed from: e */
        public Executor f29688e;

        /* JADX INFO: renamed from: a */
        public final Object f29684a = new Object();

        /* JADX INFO: renamed from: c */
        public final Set<Surface> f29686c = new HashSet();

        public h() {
        }

        @Override // p283m1.InterfaceC7825l.c
        /* JADX INFO: renamed from: a */
        public void mo32278a(Executor executor, InterfaceC7825l.c.a aVar) {
            Surface surface;
            synchronized (this.f29684a) {
                this.f29687d = (InterfaceC7825l.c.a) C12778g.m48587g(aVar);
                this.f29688e = (Executor) C12778g.m48587g(executor);
                surface = this.f29685b;
            }
            if (surface != null) {
                m32279c(executor, aVar, surface);
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m32279c(Executor executor, final InterfaceC7825l.c.a aVar, final Surface surface) {
            try {
                executor.execute(new Runnable() { // from class: m1.e1
                    @Override // java.lang.Runnable
                    public final void run() {
                        aVar.mo22719a(surface);
                    }
                });
            } catch (RejectedExecutionException e10) {
                C5555r1.m25292d(C7817i0.this.f29625a, "Unable to post to the supplied executor.", e10);
            }
        }

        /* JADX INFO: renamed from: d */
        public void m32280d() {
            Surface surface;
            HashSet hashSet;
            synchronized (this.f29684a) {
                surface = this.f29685b;
                this.f29685b = null;
                hashSet = new HashSet(this.f29686c);
                this.f29686c.clear();
            }
            if (surface != null) {
                surface.release();
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((Surface) it.next()).release();
            }
        }

        @SuppressLint({"NewApi"})
        /* JADX INFO: renamed from: e */
        public void m32281e() {
            Surface surfaceCreateInputSurface;
            InterfaceC7825l.c.a aVar;
            Executor executor;
            EncoderNotUsePersistentInputSurfaceQuirk encoderNotUsePersistentInputSurfaceQuirk = (EncoderNotUsePersistentInputSurfaceQuirk) C6944c.m29107b(EncoderNotUsePersistentInputSurfaceQuirk.class);
            synchronized (this.f29684a) {
                try {
                    if (encoderNotUsePersistentInputSurfaceQuirk == null) {
                        if (this.f29685b == null) {
                            surfaceCreateInputSurface = d.m32241a();
                            this.f29685b = surfaceCreateInputSurface;
                        } else {
                            surfaceCreateInputSurface = null;
                        }
                        d.m32242b(C7817i0.this.f29630f, this.f29685b);
                    } else {
                        Surface surface = this.f29685b;
                        if (surface != null) {
                            this.f29686c.add(surface);
                        }
                        surfaceCreateInputSurface = C7817i0.this.f29630f.createInputSurface();
                        this.f29685b = surfaceCreateInputSurface;
                    }
                    aVar = this.f29687d;
                    executor = this.f29688e;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (surfaceCreateInputSurface == null || aVar == null || executor == null) {
                return;
            }
            m32279c(executor, aVar, surfaceCreateInputSurface);
        }
    }

    public C7817i0(Executor executor, InterfaceC7831n interfaceC7831n, int i10) throws C7824k1 {
        boolean z10 = false;
        C12778g.m48587g(executor);
        this.f29628d = (InterfaceC7831n) C12778g.m48587g(interfaceC7831n);
        MediaCodec mediaCodecM35281b = C8579a.m35281b(interfaceC7831n);
        this.f29630f = mediaCodecM35281b;
        MediaCodecInfo codecInfo = mediaCodecM35281b.getCodecInfo();
        this.f29633i = C10212c.m40920g(executor);
        MediaFormat mediaFormatMo32125a = interfaceC7831n.mo32125a();
        this.f29629e = mediaFormatMo32125a;
        EnumC8444a4 enumC8444a4Mo32127c = interfaceC7831n.mo32127c();
        this.f29641q = enumC8444a4Mo32127c;
        this.f29642r = m32186f0(new C7833n1(), new InterfaceC11160a() { // from class: m1.d0
            @Override // p446t.InterfaceC11160a
            public final Object apply(Object obj) {
                return Long.valueOf(this.f29597a.m32232e0(((Long) obj).longValue()));
            }
        });
        if (interfaceC7831n instanceof AbstractC7792a) {
            AbstractC7792a abstractC7792a = (AbstractC7792a) interfaceC7831n;
            this.f29625a = "AudioEncoder";
            this.f29627c = false;
            this.f29631g = new e();
            this.f29632h = new C7795b(codecInfo, interfaceC7831n.mo32126b());
            this.f29643s = new Rational(abstractC7792a.mo32129f(), abstractC7792a.mo32131h());
        } else {
            if (!(interfaceC7831n instanceof AbstractC7839p1)) {
                throw new C7824k1("Unknown encoder config type");
            }
            AbstractC7839p1 abstractC7839p1 = (AbstractC7839p1) interfaceC7831n;
            this.f29625a = "VideoEncoder";
            this.f29627c = true;
            this.f29631g = new h();
            C7851t1 c7851t1 = new C7851t1(codecInfo, interfaceC7831n.mo32126b());
            m32207H(c7851t1, mediaFormatMo32125a);
            this.f29632h = c7851t1;
            this.f29643s = new Rational(abstractC7839p1.mo32143f(), abstractC7839p1.mo32146i());
        }
        C5555r1.m25289a(this.f29625a, "mInputTimebase = " + enumC8444a4Mo32127c);
        C5555r1.m25289a(this.f29625a, "mMediaFormat = " + mediaFormatMo32125a);
        C5555r1.m25289a(this.f29625a, "mCaptureToEncodeFrameRateRatio = " + this.f29643s);
        try {
            m32220X();
            final AtomicReference atomicReference = new AtomicReference();
            this.f29634j = C10577n.m41848s(C13018c.m49677a(new C13018c.c() { // from class: m1.e0
                @Override // p579y1.C13018c.c
                /* JADX INFO: renamed from: a */
                public final Object mo18588a(C13018c.a aVar) {
                    return C7817i0.m32200v(atomicReference, aVar);
                }
            }));
            this.f29635k = (C13018c.a) C12778g.m48587g((C13018c.a) atomicReference.get());
            if (this.f29627c && i10 == 1 && C6944c.m29107b(PreviewFreezeAfterHighSpeedRecordingQuirk.class) != null) {
                z10 = true;
            }
            this.f29644t = z10;
            m32222Z(f.CONFIGURED);
        } catch (MediaCodec.CodecException e10) {
            throw new C7824k1(e10);
        }
    }

    /* JADX INFO: renamed from: N */
    public static boolean m32183N(MediaCodec.BufferInfo bufferInfo) {
        return (bufferInfo.flags & 4) != 0;
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m32184Q(MediaCodec.BufferInfo bufferInfo) {
        return (bufferInfo.flags & 1) != 0;
    }

    /* JADX INFO: renamed from: R */
    public static boolean m32185R(Rational rational) {
        return rational != null && rational.getDenominator() == rational.getNumerator();
    }

    /* JADX INFO: renamed from: f0 */
    public static InterfaceC7836o1 m32186f0(InterfaceC7836o1 interfaceC7836o1, InterfaceC11160a<Long, Long> interfaceC11160a) {
        return new c(interfaceC11160a, interfaceC7836o1);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m32187i(C7817i0 c7817i0) {
        if (c7817i0.f29650z) {
            C5555r1.m25300l(c7817i0.f29625a, "The data didn't reach the expected timestamp before timeout, stop the codec.");
            c7817i0.f29618A = null;
            c7817i0.m32224a0();
            c7817i0.f29650z = false;
        }
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m32189k(C7817i0 c7817i0) {
        int iOrdinal = c7817i0.f29647w.ordinal();
        if (iOrdinal == 1) {
            c7817i0.m32219W();
        } else if (iOrdinal == 6 || iOrdinal == 8) {
            throw new IllegalStateException("Encoder is released");
        }
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m32191m(C7817i0 c7817i0, long j10) {
        switch (c7817i0.f29647w) {
            case CONFIGURED:
            case PAUSED:
            case STOPPING:
            case PENDING_START_PAUSED:
            case ERROR:
                return;
            case STARTED:
                C5555r1.m25289a(c7817i0.f29625a, "Pause on " + C6077d.m26593f(j10));
                c7817i0.f29640p.addLast(Range.create(Long.valueOf(j10), Long.MAX_VALUE));
                c7817i0.m32222Z(f.PAUSED);
                return;
            case PENDING_START:
                c7817i0.m32222Z(f.PENDING_START_PAUSED);
                return;
            case PENDING_RELEASE:
            case RELEASED:
                throw new IllegalStateException("Encoder is released");
            default:
                throw new IllegalStateException("Unknown state: " + c7817i0.f29647w);
        }
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m32192n(Executor executor, final g gVar) {
        Objects.requireNonNull(gVar);
        executor.execute(new Runnable() { // from class: m1.c0
            @Override // java.lang.Runnable
            public final void run() {
                gVar.m32270l();
            }
        });
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m32195q(C7817i0 c7817i0) {
        c7817i0.f29622E = true;
        if (c7817i0.f29621D) {
            if (!c7817i0.f29644t) {
                C5555r1.m25289a(c7817i0.f29625a, "mMediaCodec.stop()");
                c7817i0.f29630f.stop();
            }
            c7817i0.m32220X();
        }
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m32197s(final C7817i0 c7817i0, long j10, long j11) {
        switch (c7817i0.f29647w) {
            case CONFIGURED:
            case STOPPING:
            case ERROR:
                return;
            case STARTED:
            case PAUSED:
                f fVar = c7817i0.f29647w;
                c7817i0.m32222Z(f.STOPPING);
                Long l10 = (Long) c7817i0.f29648x.getLower();
                long jLongValue = l10.longValue();
                if (jLongValue == Long.MAX_VALUE) {
                    throw new AssertionError("There should be a \"start\" before \"stop\"");
                }
                if (j10 == -1) {
                    j10 = j11;
                } else if (j10 < jLongValue) {
                    C5555r1.m25300l(c7817i0.f29625a, "The expected stop time is less than the start time. Use current time as stop time.");
                    j10 = j11;
                }
                if (j10 < jLongValue) {
                    throw new AssertionError("The start time should be before the stop time.");
                }
                c7817i0.f29648x = Range.create(l10, Long.valueOf(j10));
                C5555r1.m25289a(c7817i0.f29625a, "Stop on " + C6077d.m26593f(j10));
                if (fVar == f.PAUSED && c7817i0.f29618A != null) {
                    c7817i0.m32224a0();
                    return;
                } else {
                    c7817i0.f29650z = true;
                    c7817i0.f29619B = C10212c.m40918e().schedule(new Runnable() { // from class: m1.v
                        @Override // java.lang.Runnable
                        public final void run() {
                            C7817i0 c7817i1 = this.f29754a;
                            c7817i1.f29633i.execute(new Runnable() { // from class: m1.x
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C7817i0.m32187i(c7817i1);
                                }
                            });
                        }
                    }, 1000L, TimeUnit.MILLISECONDS);
                    return;
                }
            case PENDING_START:
            case PENDING_START_PAUSED:
                c7817i0.m32222Z(f.CONFIGURED);
                return;
            case PENDING_RELEASE:
            case RELEASED:
                throw new IllegalStateException("Encoder is released");
            default:
                throw new IllegalStateException("Unknown state: " + c7817i0.f29647w);
        }
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m32198t(C7817i0 c7817i0, long j10) {
        switch (c7817i0.f29647w) {
            case CONFIGURED:
                c7817i0.f29618A = null;
                C5555r1.m25289a(c7817i0.f29625a, "Start on " + C6077d.m26593f(j10));
                try {
                    if (c7817i0.f29621D) {
                        c7817i0.m32220X();
                    }
                    c7817i0.f29648x = Range.create(Long.valueOf(j10), Long.MAX_VALUE);
                    C5555r1.m25289a(c7817i0.f29625a, "mMediaCodec.start()");
                    c7817i0.f29630f.start();
                    InterfaceC7825l.b bVar = c7817i0.f29631g;
                    if (bVar instanceof e) {
                        ((e) bVar).m32257q(true);
                    }
                    c7817i0.m32222Z(f.STARTED);
                    return;
                } catch (MediaCodec.CodecException e10) {
                    c7817i0.m32211L(e10);
                    return;
                }
            case STARTED:
            case PENDING_START:
            case ERROR:
                return;
            case PAUSED:
                c7817i0.f29618A = null;
                Range<Long> rangeRemoveLast = c7817i0.f29640p.removeLast();
                C12778g.m48590j(rangeRemoveLast != null && ((Long) rangeRemoveLast.getUpper()).longValue() == Long.MAX_VALUE, "There should be a \"pause\" before \"resume\"");
                Long l10 = (Long) rangeRemoveLast.getLower();
                long jLongValue = l10.longValue();
                c7817i0.f29640p.addLast(Range.create(l10, Long.valueOf(j10)));
                C5555r1.m25289a(c7817i0.f29625a, "Resume on " + C6077d.m26593f(j10) + "\nPaused duration = " + C6077d.m26593f(j10 - jLongValue));
                if ((c7817i0.f29627c || C6944c.m29107b(AudioEncoderIgnoresInputTimestampQuirk.class) == null) && (!c7817i0.f29627c || C6944c.m29107b(VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk.class) == null)) {
                    c7817i0.m32221Y(false);
                    InterfaceC7825l.b bVar2 = c7817i0.f29631g;
                    if (bVar2 instanceof e) {
                        ((e) bVar2).m32257q(true);
                    }
                }
                if (c7817i0.f29627c) {
                    c7817i0.m32219W();
                }
                c7817i0.m32222Z(f.STARTED);
                return;
            case STOPPING:
            case PENDING_START_PAUSED:
                c7817i0.m32222Z(f.PENDING_START);
                return;
            case PENDING_RELEASE:
            case RELEASED:
                throw new IllegalStateException("Encoder is released");
            default:
                throw new IllegalStateException("Unknown state: " + c7817i0.f29647w);
        }
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ Object m32200v(AtomicReference atomicReference, C13018c.a aVar) {
        atomicReference.set(aVar);
        return "mReleasedFuture";
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m32202x(C7817i0 c7817i0, List list, Runnable runnable) {
        if (c7817i0.f29647w != f.ERROR) {
            if (!list.isEmpty()) {
                C5555r1.m25289a(c7817i0.f29625a, "encoded data and input buffers are returned");
            }
            if (!(c7817i0.f29631g instanceof h) || c7817i0.f29622E || c7817i0.m32213O()) {
                C5555r1.m25289a(c7817i0.f29625a, "mMediaCodec.stop()");
                c7817i0.f29630f.stop();
            } else {
                if (c7817i0.f29644t) {
                    C5555r1.m25289a(c7817i0.f29625a, "mMediaCodec.stop()");
                    c7817i0.f29630f.stop();
                } else {
                    C5555r1.m25289a(c7817i0.f29625a, "mMediaCodec.flush()");
                    c7817i0.f29630f.flush();
                }
                c7817i0.f29621D = true;
            }
        }
        if (runnable != null) {
            runnable.run();
        }
        c7817i0.m32212M();
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m32203y(C7817i0 c7817i0) {
        switch (c7817i0.f29647w) {
            case CONFIGURED:
            case STARTED:
            case PAUSED:
            case ERROR:
                c7817i0.m32218V();
                return;
            case STOPPING:
            case PENDING_START:
            case PENDING_START_PAUSED:
                c7817i0.m32222Z(f.PENDING_RELEASE);
                return;
            case PENDING_RELEASE:
            case RELEASED:
                return;
            default:
                throw new IllegalStateException("Unknown state: " + c7817i0.f29647w);
        }
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ Object m32204z(AtomicReference atomicReference, C13018c.a aVar) {
        atomicReference.set(aVar);
        return "acquireInputBuffer";
    }

    /* JADX INFO: renamed from: F */
    public InterfaceFutureC10017x<InterfaceC7815h1> m32205F() {
        switch (this.f29647w) {
            case CONFIGURED:
                return C10577n.m41843n(new IllegalStateException("Encoder is not started yet."));
            case STARTED:
            case PAUSED:
            case STOPPING:
            case PENDING_START:
            case PENDING_START_PAUSED:
            case PENDING_RELEASE:
                final AtomicReference atomicReference = new AtomicReference();
                InterfaceFutureC10017x<InterfaceC7815h1> interfaceFutureC10017xM49677a = C13018c.m49677a(new C13018c.c() { // from class: m1.a0
                    @Override // p579y1.C13018c.c
                    /* JADX INFO: renamed from: a */
                    public final Object mo18588a(C13018c.a aVar) {
                        return C7817i0.m32204z(atomicReference, aVar);
                    }
                });
                final C13018c.a<InterfaceC7815h1> aVar = (C13018c.a) C12778g.m48587g((C13018c.a) atomicReference.get());
                this.f29637m.offer(aVar);
                aVar.m49678a(new Runnable() { // from class: m1.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f29555a.f29637m.remove(aVar);
                    }
                }, this.f29633i);
                m32216T();
                return interfaceFutureC10017xM49677a;
            case ERROR:
                return C10577n.m41843n(new IllegalStateException("Encoder is in error state."));
            case RELEASED:
                return C10577n.m41843n(new IllegalStateException("Encoder is released."));
            default:
                throw new IllegalStateException("Unknown state: " + this.f29647w);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m32206G() {
        if (C6944c.m29107b(SignalEosOutputBufferNotComeQuirk.class) != null) {
            final g gVar = this.f29620C;
            final Executor executor = this.f29633i;
            Future<?> future = this.f29624G;
            if (future != null) {
                future.cancel(false);
            }
            this.f29624G = C10212c.m40918e().schedule(new Runnable() { // from class: m1.z
                @Override // java.lang.Runnable
                public final void run() {
                    C7817i0.m32192n(executor, gVar);
                }
            }, 1000L, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m32207H(InterfaceC7845r1 interfaceC7845r1, MediaFormat mediaFormat) {
        C12778g.m48589i(this.f29627c);
        if (mediaFormat.containsKey("bitrate")) {
            int integer = mediaFormat.getInteger("bitrate");
            int iIntValue = ((Integer) interfaceC7845r1.mo32293g().clamp(Integer.valueOf(integer))).intValue();
            if (integer != iIntValue) {
                mediaFormat.setInteger("bitrate", iIntValue);
                C5555r1.m25289a(this.f29625a, "updated bitrate from " + integer + " to " + iIntValue);
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public long m32208I() {
        return this.f29642r.mo32240b();
    }

    /* JADX INFO: renamed from: J */
    public long m32209J(MediaCodec.BufferInfo bufferInfo) {
        long j10 = this.f29649y;
        return j10 > 0 ? bufferInfo.presentationTimeUs - j10 : bufferInfo.presentationTimeUs;
    }

    /* JADX INFO: renamed from: K */
    public void m32210K(final int i10, final String str, final Throwable th2) {
        switch (this.f29647w) {
            case CONFIGURED:
                m32217U(i10, str, th2);
                m32220X();
                break;
            case STARTED:
            case PAUSED:
            case STOPPING:
            case PENDING_START:
            case PENDING_START_PAUSED:
            case PENDING_RELEASE:
                m32222Z(f.ERROR);
                m32230d0(new Runnable() { // from class: m1.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f29732a.m32217U(i10, str, th2);
                    }
                });
                break;
            case ERROR:
                C5555r1.m25301m(this.f29625a, "Get more than one error: " + str + "(" + i10 + ")", th2);
                break;
        }
    }

    /* JADX INFO: renamed from: L */
    public void m32211L(MediaCodec.CodecException codecException) {
        m32210K(1, codecException.getMessage(), codecException);
    }

    /* JADX INFO: renamed from: M */
    public void m32212M() {
        f fVar = this.f29647w;
        if (fVar == f.PENDING_RELEASE) {
            m32218V();
            return;
        }
        if (!this.f29621D) {
            m32220X();
        }
        m32222Z(f.CONFIGURED);
        if (fVar == f.PENDING_START || fVar == f.PENDING_START_PAUSED) {
            start();
            if (fVar == f.PENDING_START_PAUSED) {
                pause();
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public final boolean m32213O() {
        return C6944c.m29107b(StopCodecAfterSurfaceRemovalCrashMediaServerQuirk.class) != null;
    }

    /* JADX INFO: renamed from: P */
    public boolean m32214P(long j10) {
        for (Range<Long> range : this.f29640p) {
            if (range.contains(Long.valueOf(j10))) {
                return true;
            }
            if (j10 < ((Long) range.getLower()).longValue()) {
                break;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m32215S() {
        return !m32185R(this.f29643s);
    }

    /* JADX INFO: renamed from: T */
    public void m32216T() {
        while (!this.f29637m.isEmpty() && !this.f29636l.isEmpty()) {
            C13018c.a aVarPoll = this.f29637m.poll();
            Objects.requireNonNull(aVarPoll);
            Integer numPoll = this.f29636l.poll();
            Objects.requireNonNull(numPoll);
            try {
                final b bVar = new b(this.f29630f, numPoll.intValue());
                if (aVarPoll.m49680c(bVar)) {
                    this.f29638n.add(bVar);
                    bVar.mo32176d().mo39979a(new Runnable() { // from class: m1.w
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f29757a.f29638n.remove(bVar);
                        }
                    }, this.f29633i);
                } else {
                    bVar.cancel();
                }
            } catch (MediaCodec.CodecException e10) {
                m32211L(e10);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: U */
    public void m32217U(final int i10, final String str, final Throwable th2) {
        final InterfaceC7828m interfaceC7828m;
        Executor executor;
        synchronized (this.f29626b) {
            interfaceC7828m = this.f29645u;
            executor = this.f29646v;
        }
        try {
            executor.execute(new Runnable() { // from class: m1.t
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC7828m.mo22916c(new C7813h(i10, str, th2));
                }
            });
        } catch (RejectedExecutionException e10) {
            C5555r1.m25292d(this.f29625a, "Unable to post to the supplied executor.", e10);
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m32218V() {
        C5555r1.m25289a(this.f29625a, "releaseInternal");
        if (this.f29621D) {
            if (!this.f29644t) {
                C5555r1.m25289a(this.f29625a, "mMediaCodec.stop()");
                this.f29630f.stop();
            }
            this.f29621D = false;
        }
        C5555r1.m25289a(this.f29625a, "mMediaCodec.release()");
        this.f29630f.release();
        InterfaceC7825l.b bVar = this.f29631g;
        if (bVar instanceof h) {
            ((h) bVar).m32280d();
        }
        m32222Z(f.RELEASED);
        this.f29635k.m49680c(null);
    }

    /* JADX INFO: renamed from: W */
    public void m32219W() {
        Bundle bundle = new Bundle();
        bundle.putInt("request-sync", 0);
        C5555r1.m25289a(this.f29625a, "mMediaCodec.setParameters - requestKeyFrameToMediaCodec");
        this.f29630f.setParameters(bundle);
    }

    /* JADX INFO: renamed from: X */
    public final void m32220X() {
        this.f29648x = f29617H;
        this.f29649y = 0L;
        this.f29640p.clear();
        this.f29636l.clear();
        Iterator<C13018c.a<InterfaceC7815h1>> it = this.f29637m.iterator();
        while (it.hasNext()) {
            it.next().m49681d();
        }
        this.f29637m.clear();
        C5555r1.m25289a(this.f29625a, "mMediaCodec.reset()");
        this.f29630f.reset();
        this.f29621D = false;
        this.f29622E = false;
        this.f29623F = false;
        this.f29650z = false;
        Future<?> future = this.f29619B;
        if (future != null) {
            future.cancel(true);
            this.f29619B = null;
        }
        Future<?> future2 = this.f29624G;
        if (future2 != null) {
            future2.cancel(false);
            this.f29624G = null;
        }
        g gVar = this.f29620C;
        if (gVar != null) {
            gVar.m32274p();
        }
        this.f29620C = new g();
        C5555r1.m25289a(this.f29625a, "mMediaCodec.setCallback()");
        this.f29630f.setCallback(this.f29620C);
        C5555r1.m25289a(this.f29625a, "mMediaCodec.configure()");
        this.f29630f.configure(this.f29629e, (Surface) null, (MediaCrypto) null, 1);
        InterfaceC7825l.b bVar = this.f29631g;
        if (bVar instanceof h) {
            ((h) bVar).m32281e();
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m32221Y(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putInt("drop-input-frames", z10 ? 1 : 0);
        C5555r1.m25289a(this.f29625a, "mMediaCodec.setParameters - setMediaCodecPaused: " + z10);
        this.f29630f.setParameters(bundle);
    }

    /* JADX INFO: renamed from: Z */
    public final void m32222Z(f fVar) {
        if (this.f29647w == fVar) {
            return;
        }
        C5555r1.m25289a(this.f29625a, "Transitioning encoder internal state: " + this.f29647w + " --> " + fVar);
        this.f29647w = fVar;
    }

    @Override // p283m1.InterfaceC7825l
    /* JADX INFO: renamed from: a */
    public void mo32223a() {
        this.f29633i.execute(new Runnable() { // from class: m1.g0
            @Override // java.lang.Runnable
            public final void run() {
                C7817i0.m32203y(this.f29612a);
            }
        });
    }

    /* JADX INFO: renamed from: a0 */
    public void m32224a0() {
        C5555r1.m25289a(this.f29625a, "signalCodecStop");
        InterfaceC7825l.b bVar = this.f29631g;
        if (bVar instanceof e) {
            ((e) bVar).m32257q(false);
            ArrayList arrayList = new ArrayList();
            Iterator<InterfaceC7815h1> it = this.f29638n.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().mo32176d());
            }
            C10577n.m41852w(arrayList).mo39979a(new Runnable() { // from class: m1.y
                @Override // java.lang.Runnable
                public final void run() {
                    this.f29766a.m32226b0();
                }
            }, this.f29633i);
            return;
        }
        if (bVar instanceof h) {
            try {
                m32206G();
                C5555r1.m25289a(this.f29625a, "mMediaCodec.signalEndOfInputStream()");
                this.f29630f.signalEndOfInputStream();
                this.f29623F = true;
            } catch (MediaCodec.CodecException e10) {
                m32211L(e10);
            }
        }
    }

    @Override // p283m1.InterfaceC7825l
    /* JADX INFO: renamed from: b */
    public InterfaceC7825l.b mo32225b() {
        return this.f29631g;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m32226b0() {
        C5555r1.m25289a(this.f29625a, "signalEndOfInputStream");
        C10577n.m41839j(m32205F(), new a(), this.f29633i);
    }

    @Override // p283m1.InterfaceC7825l
    /* JADX INFO: renamed from: c */
    public void mo32227c(InterfaceC7828m interfaceC7828m, Executor executor) {
        synchronized (this.f29626b) {
            this.f29645u = interfaceC7828m;
            this.f29646v = executor;
        }
    }

    /* JADX INFO: renamed from: c0 */
    public void m32228c0() {
        C5555r1.m25289a(this.f29625a, "signalSourceStopped");
        this.f29633i.execute(new Runnable() { // from class: m1.h0
            @Override // java.lang.Runnable
            public final void run() {
                C7817i0.m32195q(this.f29616a);
            }
        });
    }

    @Override // p283m1.InterfaceC7825l
    /* JADX INFO: renamed from: d */
    public void mo32229d(final long j10) {
        final long jM32208I = m32208I();
        this.f29633i.execute(new Runnable() { // from class: m1.s
            @Override // java.lang.Runnable
            public final void run() {
                C7817i0.m32197s(this.f29738a, j10, jM32208I);
            }
        });
    }

    /* JADX INFO: renamed from: d0 */
    public void m32230d0(final Runnable runnable) {
        C5555r1.m25289a(this.f29625a, "stopMediaCodec");
        final ArrayList arrayList = new ArrayList();
        Iterator<C7822k> it = this.f29639o.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().m32285b());
        }
        Iterator<InterfaceC7815h1> it2 = this.f29638n.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().mo32176d());
        }
        if (!arrayList.isEmpty()) {
            C5555r1.m25289a(this.f29625a, "Waiting for resources to return. encoded data = " + this.f29639o.size() + ", input buffers = " + this.f29638n.size());
        }
        C10577n.m41852w(arrayList).mo39979a(new Runnable() { // from class: m1.u
            @Override // java.lang.Runnable
            public final void run() {
                C7817i0.m32202x(this.f29750a, arrayList, runnable);
            }
        }, this.f29633i);
    }

    @Override // p283m1.InterfaceC7825l
    /* JADX INFO: renamed from: e */
    public InterfaceC7809f1 mo32231e() {
        return this.f29632h;
    }

    /* JADX INFO: renamed from: e0 */
    public final long m32232e0(long j10) {
        return m32215S() ? Math.round(j10 * this.f29643s.doubleValue()) : j10;
    }

    @Override // p283m1.InterfaceC7825l
    /* JADX INFO: renamed from: f */
    public InterfaceFutureC10017x<Void> mo32233f() {
        return this.f29634j;
    }

    @Override // p283m1.InterfaceC7825l
    /* JADX INFO: renamed from: g */
    public void mo32234g() {
        this.f29633i.execute(new Runnable() { // from class: m1.p
            @Override // java.lang.Runnable
            public final void run() {
                C7817i0.m32189k(this.f29721a);
            }
        });
    }

    /* JADX INFO: renamed from: g0 */
    public void m32235g0(long j10) {
        while (!this.f29640p.isEmpty()) {
            Range<Long> first = this.f29640p.getFirst();
            if (j10 <= ((Long) first.getUpper()).longValue()) {
                return;
            }
            this.f29640p.removeFirst();
            this.f29649y += ((Long) first.getUpper()).longValue() - ((Long) first.getLower()).longValue();
            C5555r1.m25289a(this.f29625a, "Total paused duration = " + C6077d.m26593f(this.f29649y));
        }
    }

    @Override // p283m1.InterfaceC7825l
    /* JADX INFO: renamed from: h */
    public int mo32236h() {
        if (this.f29629e.containsKey("bitrate")) {
            return this.f29629e.getInteger("bitrate");
        }
        return 0;
    }

    @Override // p283m1.InterfaceC7825l
    public void pause() {
        final long jM32208I = m32208I();
        this.f29633i.execute(new Runnable() { // from class: m1.f0
            @Override // java.lang.Runnable
            public final void run() {
                C7817i0.m32191m(this.f29606a, jM32208I);
            }
        });
    }

    @Override // p283m1.InterfaceC7825l
    public void start() {
        final long jM32208I = m32208I();
        this.f29633i.execute(new Runnable() { // from class: m1.q
            @Override // java.lang.Runnable
            public final void run() {
                C7817i0.m32198t(this.f29723a, jM32208I);
            }
        });
    }
}
