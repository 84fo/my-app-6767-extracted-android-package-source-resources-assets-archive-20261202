package p118f1;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.location.Location;
import android.media.MediaMuxer;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.camera.video.internal.compat.quirk.DeactivateEncoderSurfaceBeforeStopEncoderQuirk;
import androidx.camera.video.internal.compat.quirk.EncoderNotUsePersistentInputSurfaceQuirk;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p144g0.C5526k0;
import p144g0.C5555r1;
import p144g0.C5572v2;
import p144g0.InterfaceC5561t;
import p160h1.AbstractC6082i;
import p160h1.C6077d;
import p160h1.C6080g;
import p160h1.InterfaceC6079f;
import p185i1.AbstractC6378a;
import p185i1.C6396n;
import p185i1.C6397o;
import p206j1.C6714c;
import p234k1.C6944c;
import p260l1.AbstractC7405e;
import p260l1.C7402b;
import p260l1.C7413m;
import p283m1.AbstractC7839p1;
import p283m1.C7810g;
import p283m1.C7813h;
import p283m1.C7817i0;
import p283m1.C7824k1;
import p283m1.C7851t1;
import p283m1.InterfaceC7816i;
import p283m1.InterfaceC7825l;
import p283m1.InterfaceC7827l1;
import p283m1.InterfaceC7828m;
import p283m1.InterfaceC7831n;
import p283m1.InterfaceC7834o;
import p283m1.InterfaceC7845r1;
import p297n0.AbstractC8543s3;
import p297n0.C8572y2;
import p297n0.EnumC8444a4;
import p297n0.InterfaceC8443a3;
import p297n0.InterfaceC8520o0;
import p298n1.C8582d;
import p298n1.C8583e;
import p321o1.C9075a;
import p353p0.C9822d;
import p372q0.C10212c;
import p404r0.C10577n;
import p404r0.InterfaceC10566c;
import p518w0.C12390a;
import p518w0.InterfaceC12392c;
import p549x2.C12778g;
import p549x2.InterfaceC12772a;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: f1.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4825r0 implements InterfaceC4773a2 {

    /* JADX INFO: renamed from: A0 */
    public static long f19298A0;

    /* JADX INFO: renamed from: q0 */
    public static final Set<l> f19299q0 = Collections.unmodifiableSet(EnumSet.of(l.PENDING_RECORDING, l.PENDING_PAUSED));

    /* JADX INFO: renamed from: r0 */
    public static final Set<l> f19300r0 = Collections.unmodifiableSet(EnumSet.of(l.CONFIGURING, l.IDLING, l.RESETTING, l.STOPPING, l.ERROR));

    /* JADX INFO: renamed from: s0 */
    public static final C4771a0 f19301s0;

    /* JADX INFO: renamed from: t0 */
    public static final AbstractC4781c2 f19302t0;

    /* JADX INFO: renamed from: u0 */
    public static final AbstractC4827s f19303u0;

    /* JADX INFO: renamed from: v0 */
    public static final Exception f19304v0;

    /* JADX INFO: renamed from: w0 */
    public static final InterfaceC7834o f19305w0;

    /* JADX INFO: renamed from: x0 */
    public static final InterfaceC6079f.a f19306x0;

    /* JADX INFO: renamed from: y0 */
    public static final Executor f19307y0;

    /* JADX INFO: renamed from: z0 */
    public static int f19308z0;

    /* JADX INFO: renamed from: A */
    public Integer f19309A;

    /* JADX INFO: renamed from: B */
    public C5572v2 f19310B;

    /* JADX INFO: renamed from: C */
    public EnumC8444a4 f19311C;

    /* JADX INFO: renamed from: D */
    public Surface f19312D;

    /* JADX INFO: renamed from: E */
    public Surface f19313E;

    /* JADX INFO: renamed from: F */
    public MediaMuxer f19314F;

    /* JADX INFO: renamed from: G */
    public final C8572y2<AbstractC4827s> f19315G;

    /* JADX INFO: renamed from: H */
    public C6396n f19316H;

    /* JADX INFO: renamed from: I */
    public InterfaceC7825l f19317I;

    /* JADX INFO: renamed from: J */
    public InterfaceC7827l1 f19318J;

    /* JADX INFO: renamed from: K */
    public InterfaceC7825l f19319K;

    /* JADX INFO: renamed from: L */
    public InterfaceC7827l1 f19320L;

    /* JADX INFO: renamed from: M */
    public h f19321M;

    /* JADX INFO: renamed from: N */
    public Uri f19322N;

    /* JADX INFO: renamed from: O */
    public long f19323O;

    /* JADX INFO: renamed from: P */
    public long f19324P;

    /* JADX INFO: renamed from: Q */
    public long f19325Q;

    /* JADX INFO: renamed from: R */
    public long f19326R;

    /* JADX INFO: renamed from: S */
    public int f19327S;

    /* JADX INFO: renamed from: T */
    public long f19328T;

    /* JADX INFO: renamed from: U */
    public long f19329U;

    /* JADX INFO: renamed from: V */
    public long f19330V;

    /* JADX INFO: renamed from: W */
    public long f19331W;

    /* JADX INFO: renamed from: X */
    public long f19332X;

    /* JADX INFO: renamed from: Y */
    public int f19333Y;

    /* JADX INFO: renamed from: Z */
    public Throwable f19334Z;

    /* JADX INFO: renamed from: a */
    public final C8572y2<AbstractC4793g1> f19335a;

    /* JADX INFO: renamed from: a0 */
    public InterfaceC7816i f19336a0;

    /* JADX INFO: renamed from: b */
    public final C8572y2<Boolean> f19337b;

    /* JADX INFO: renamed from: b0 */
    public final InterfaceC12392c<InterfaceC7816i> f19338b0;

    /* JADX INFO: renamed from: c */
    public final Executor f19339c;

    /* JADX INFO: renamed from: c0 */
    public Throwable f19340c0;

    /* JADX INFO: renamed from: d */
    public final Executor f19341d;

    /* JADX INFO: renamed from: d0 */
    public boolean f19342d0;

    /* JADX INFO: renamed from: e */
    public final Executor f19343e;

    /* JADX INFO: renamed from: e0 */
    public InterfaceC4773a2.a f19344e0;

    /* JADX INFO: renamed from: f */
    public final InterfaceC7834o f19345f;

    /* JADX INFO: renamed from: f0 */
    public ScheduledFuture<?> f19346f0;

    /* JADX INFO: renamed from: g */
    public final InterfaceC7834o f19347g;

    /* JADX INFO: renamed from: g0 */
    public boolean f19348g0;

    /* JADX INFO: renamed from: h */
    public final InterfaceC6079f.a f19349h;

    /* JADX INFO: renamed from: h0 */
    public C4850z1 f19350h0;

    /* JADX INFO: renamed from: i */
    public final Object f19351i = new Object();

    /* JADX INFO: renamed from: i0 */
    public AbstractC7839p1 f19352i0;

    /* JADX INFO: renamed from: j */
    public final boolean f19353j;

    /* JADX INFO: renamed from: j0 */
    public C4850z1 f19354j0;

    /* JADX INFO: renamed from: k */
    public final int f19355k;

    /* JADX INFO: renamed from: k0 */
    public double f19356k0;

    /* JADX INFO: renamed from: l */
    public final long f19357l;

    /* JADX INFO: renamed from: l0 */
    public boolean f19358l0;

    /* JADX INFO: renamed from: m */
    public final C8572y2<Range<Integer>> f19359m;

    /* JADX INFO: renamed from: m0 */
    public k f19360m0;

    /* JADX INFO: renamed from: n */
    public l f19361n;

    /* JADX INFO: renamed from: n0 */
    public InterfaceC6079f f19362n0;

    /* JADX INFO: renamed from: o */
    public l f19363o;

    /* JADX INFO: renamed from: o0 */
    public long f19364o0;

    /* JADX INFO: renamed from: p */
    public int f19365p;

    /* JADX INFO: renamed from: p0 */
    public boolean f19366p0;

    /* JADX INFO: renamed from: q */
    public j f19367q;

    /* JADX INFO: renamed from: r */
    public j f19368r;

    /* JADX INFO: renamed from: s */
    public long f19369s;

    /* JADX INFO: renamed from: t */
    public j f19370t;

    /* JADX INFO: renamed from: u */
    public boolean f19371u;

    /* JADX INFO: renamed from: v */
    public C5572v2.h f19372v;

    /* JADX INFO: renamed from: w */
    public C5572v2.h f19373w;

    /* JADX INFO: renamed from: x */
    public AbstractC6082i f19374x;

    /* JADX INFO: renamed from: y */
    public final List<InterfaceFutureC10017x<Void>> f19375y;

    /* JADX INFO: renamed from: z */
    public Integer f19376z;

    /* JADX INFO: renamed from: f1.r0$a */
    public class a implements InterfaceC10566c<InterfaceC7825l> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4850z1 f19377a;

        public a(C4850z1 c4850z1) {
            this.f19377a = c4850z1;
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(InterfaceC7825l interfaceC7825l) {
            InterfaceC7825l interfaceC7825l2;
            C5555r1.m25289a("Recorder", "VideoEncoder can be released: " + interfaceC7825l);
            if (interfaceC7825l == null) {
                return;
            }
            ScheduledFuture<?> scheduledFuture = C4825r0.this.f19346f0;
            if (scheduledFuture != null && scheduledFuture.cancel(false) && (interfaceC7825l2 = C4825r0.this.f19317I) != null && interfaceC7825l2 == interfaceC7825l) {
                C4825r0.m22839T(interfaceC7825l2);
            }
            C4825r0 c4825r0 = C4825r0.this;
            c4825r0.f19354j0 = this.f19377a;
            c4825r0.m22901o0(null);
            C4825r0 c4825r1 = C4825r0.this;
            c4825r1.m22894g0(4, null, c4825r1.m22880Q());
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            C5555r1.m25289a("Recorder", "Error in ReadyToReleaseFuture: " + th2);
        }
    }

    /* JADX INFO: renamed from: f1.r0$b */
    public class b implements InterfaceC10566c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C6396n f19379a;

        public b(C6396n c6396n) {
            this.f19379a = c6396n;
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            C5555r1.m25289a("Recorder", String.format("Released audio source successfully: 0x%x", Integer.valueOf(this.f19379a.hashCode())));
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            C5555r1.m25289a("Recorder", String.format("An error occurred while attempting to release audio source: 0x%x", Integer.valueOf(this.f19379a.hashCode())));
        }
    }

    /* JADX INFO: renamed from: f1.r0$c */
    public class c implements InterfaceC7828m {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C13018c.a f19381b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ j f19382c;

        public c(C13018c.a aVar, j jVar) {
            this.f19381b = aVar;
            this.f19382c = jVar;
        }

        @Override // p283m1.InterfaceC7828m
        /* JADX INFO: renamed from: a */
        public void mo22914a() {
            this.f19381b.m49680c(null);
        }

        @Override // p283m1.InterfaceC7828m
        /* JADX INFO: renamed from: b */
        public void mo22915b(InterfaceC7816i interfaceC7816i) {
            boolean z10;
            C4825r0 c4825r0 = C4825r0.this;
            if (c4825r0.f19314F != null) {
                try {
                    c4825r0.m22871G0(interfaceC7816i, this.f19382c);
                    if (interfaceC7816i != null) {
                        interfaceC7816i.close();
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    if (interfaceC7816i != null) {
                        try {
                            interfaceC7816i.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
            if (c4825r0.f19371u) {
                C5555r1.m25289a("Recorder", "Drop video data since recording is stopping.");
                interfaceC7816i.close();
                return;
            }
            InterfaceC7816i interfaceC7816i2 = c4825r0.f19336a0;
            if (interfaceC7816i2 != null) {
                interfaceC7816i2.close();
                C4825r0.this.f19336a0 = null;
                z10 = true;
            } else {
                z10 = false;
            }
            if (!interfaceC7816i.mo32172v0()) {
                if (z10) {
                    C5555r1.m25289a("Recorder", "Dropped cached keyframe since we have new video data and have not yet received audio data.");
                }
                C5555r1.m25289a("Recorder", "Dropped video data since muxer has not yet started and data is not a keyframe.");
                C4825r0.this.f19317I.mo32234g();
                interfaceC7816i.close();
                return;
            }
            C4825r0 c4825r1 = C4825r0.this;
            c4825r1.f19336a0 = interfaceC7816i;
            if (!c4825r1.m22878O() || !C4825r0.this.f19338b0.isEmpty()) {
                C5555r1.m25289a("Recorder", "Received video keyframe. Starting muxer...");
                C4825r0.this.m22904r0(this.f19382c);
            } else if (z10) {
                C5555r1.m25289a("Recorder", "Replaced cached video keyframe with newer keyframe.");
            } else {
                C5555r1.m25289a("Recorder", "Cached video keyframe while we wait for first audio sample before starting muxer.");
            }
        }

        @Override // p283m1.InterfaceC7828m
        /* JADX INFO: renamed from: c */
        public void mo22916c(C7813h c7813h) {
            this.f19381b.m49683f(c7813h);
        }

        @Override // p283m1.InterfaceC7828m
        /* JADX INFO: renamed from: e */
        public void mo22917e() {
        }

        @Override // p283m1.InterfaceC7828m
        /* JADX INFO: renamed from: f */
        public void mo22918f(InterfaceC7827l1 interfaceC7827l1) {
            C4825r0.this.f19318J = interfaceC7827l1;
        }
    }

    /* JADX INFO: renamed from: f1.r0$d */
    public class d implements C6396n.c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC12772a f19384a;

        public d(InterfaceC12772a interfaceC12772a) {
            this.f19384a = interfaceC12772a;
        }

        @Override // p185i1.C6396n.c
        /* JADX INFO: renamed from: a */
        public void mo22919a(boolean z10) {
            C4825r0 c4825r0 = C4825r0.this;
            if (c4825r0.f19342d0 != z10) {
                c4825r0.f19342d0 = z10;
                c4825r0.m22865D0(true);
            } else {
                C5555r1.m25300l("Recorder", "Audio source silenced transitions to the same state " + z10);
            }
        }

        @Override // p185i1.C6396n.c
        /* JADX INFO: renamed from: b */
        public void mo22920b(double d10) {
            C4825r0.this.f19356k0 = d10;
        }

        @Override // p185i1.C6396n.c
        public void onError(Throwable th2) {
            C5555r1.m25292d("Recorder", "Error occurred after audio source started.", th2);
            if (th2 instanceof C6397o) {
                this.f19384a.accept(th2);
            }
        }
    }

    /* JADX INFO: renamed from: f1.r0$e */
    public class e implements InterfaceC7828m {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C13018c.a f19386b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC12772a f19387c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ j f19388d;

        public e(C13018c.a aVar, InterfaceC12772a interfaceC12772a, j jVar) {
            this.f19386b = aVar;
            this.f19387c = interfaceC12772a;
            this.f19388d = jVar;
        }

        @Override // p283m1.InterfaceC7828m
        /* JADX INFO: renamed from: a */
        public void mo22914a() {
            this.f19386b.m49680c(null);
        }

        @Override // p283m1.InterfaceC7828m
        /* JADX INFO: renamed from: b */
        public void mo22915b(InterfaceC7816i interfaceC7816i) {
            C4825r0 c4825r0 = C4825r0.this;
            if (c4825r0.f19321M == h.DISABLED) {
                interfaceC7816i.close();
                throw new AssertionError("Audio is not enabled but audio encoded data is being produced.");
            }
            if (c4825r0.f19314F == null) {
                if (c4825r0.f19371u) {
                    C5555r1.m25289a("Recorder", "Drop audio data since recording is stopping.");
                } else {
                    c4825r0.f19338b0.mo47831b(new C7810g(interfaceC7816i));
                    if (C4825r0.this.f19336a0 != null) {
                        C5555r1.m25289a("Recorder", "Received audio data. Starting muxer...");
                        C4825r0.this.m22904r0(this.f19388d);
                    } else {
                        C5555r1.m25289a("Recorder", "Cached audio data while we wait for video keyframe before starting muxer.");
                    }
                }
                interfaceC7816i.close();
                return;
            }
            try {
                c4825r0.m22869F0(interfaceC7816i, this.f19388d);
                if (interfaceC7816i != null) {
                    interfaceC7816i.close();
                }
            } catch (Throwable th2) {
                if (interfaceC7816i != null) {
                    try {
                        interfaceC7816i.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }

        @Override // p283m1.InterfaceC7828m
        /* JADX INFO: renamed from: c */
        public void mo22916c(C7813h c7813h) {
            if (C4825r0.this.f19340c0 == null) {
                this.f19387c.accept(c7813h);
            }
        }

        @Override // p283m1.InterfaceC7828m
        /* JADX INFO: renamed from: e */
        public void mo22917e() {
        }

        @Override // p283m1.InterfaceC7828m
        /* JADX INFO: renamed from: f */
        public void mo22918f(InterfaceC7827l1 interfaceC7827l1) {
            C4825r0.this.f19320L = interfaceC7827l1;
        }
    }

    /* JADX INFO: renamed from: f1.r0$f */
    public class f implements InterfaceC10566c<List<Void>> {
        public f() {
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<Void> list) {
            C5555r1.m25289a("Recorder", "Encodings end successfully.");
            C4825r0 c4825r0 = C4825r0.this;
            c4825r0.m22870G(c4825r0.f19333Y, c4825r0.f19334Z);
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            C12778g.m48590j(C4825r0.this.f19370t != null, "In-progress recording shouldn't be null");
            if (C4825r0.this.f19370t.mo22732z()) {
                return;
            }
            C5555r1.m25289a("Recorder", "Encodings end with error: " + th2);
            C4825r0 c4825r0 = C4825r0.this;
            c4825r0.m22870G(c4825r0.f19314F == null ? 8 : 6, th2);
        }
    }

    /* JADX INFO: renamed from: f1.r0$g */
    public class g implements InterfaceC8443a3.a<Boolean> {
        public g() {
        }

        @Override // p297n0.InterfaceC8443a3.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo1613a(Boolean bool) {
            C4825r0.this.f19337b.m35266k(bool);
        }

        @Override // p297n0.InterfaceC8443a3.a
        public void onError(Throwable th2) {
            C4825r0.this.f19337b.m35265j(th2);
        }
    }

    /* JADX INFO: renamed from: f1.r0$h */
    public enum h {
        INITIALIZING,
        IDLING,
        DISABLED,
        ENABLED,
        ERROR_ENCODER,
        ERROR_SOURCE
    }

    /* JADX INFO: renamed from: f1.r0$i */
    public static final class i {

        /* JADX INFO: renamed from: a */
        public final AbstractC4827s.a f19399a;

        /* JADX INFO: renamed from: b */
        public int f19400b = 0;

        /* JADX INFO: renamed from: c */
        public Executor f19401c = null;

        /* JADX INFO: renamed from: d */
        public InterfaceC7834o f19402d;

        /* JADX INFO: renamed from: e */
        public InterfaceC7834o f19403e;

        /* JADX INFO: renamed from: f */
        public InterfaceC6079f.a f19404f;

        /* JADX INFO: renamed from: g */
        public long f19405g;

        public i() {
            InterfaceC7834o interfaceC7834o = C4825r0.f19305w0;
            this.f19402d = interfaceC7834o;
            this.f19403e = interfaceC7834o;
            this.f19404f = C4825r0.f19306x0;
            this.f19405g = -1L;
            this.f19399a = AbstractC4827s.m22966a();
        }

        /* JADX INFO: renamed from: c */
        public C4825r0 m22926c() {
            return new C4825r0(this.f19401c, this.f19399a.mo22707a(), this.f19400b, this.f19402d, this.f19403e, this.f19404f, this.f19405g);
        }

        /* JADX INFO: renamed from: d */
        public i m22927d(final int i10) {
            this.f19399a.m22971b(new InterfaceC12772a() { // from class: f1.s0
                @Override // p549x2.InterfaceC12772a
                public final void accept(Object obj) {
                    ((AbstractC4781c2.a) obj).mo22668b(i10);
                }
            });
            return this;
        }

        /* JADX INFO: renamed from: e */
        public i m22928e(Executor executor) {
            C12778g.m48588h(executor, "The specified executor can't be null.");
            this.f19401c = executor;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public i m22929f(final C4771a0 c4771a0) {
            C12778g.m48588h(c4771a0, "The specified quality selector can't be null.");
            this.f19399a.m22971b(new InterfaceC12772a() { // from class: f1.t0
                @Override // p549x2.InterfaceC12772a
                public final void accept(Object obj) {
                    ((AbstractC4781c2.a) obj).mo22671e(c4771a0);
                }
            });
            return this;
        }
    }

    /* JADX INFO: renamed from: f1.r0$j */
    public static abstract class j implements AutoCloseable {

        /* JADX INFO: renamed from: a */
        public final C9822d f19406a = C9822d.m39269b();

        /* JADX INFO: renamed from: b */
        public final AtomicBoolean f19407b = new AtomicBoolean(false);

        /* JADX INFO: renamed from: c */
        public final AtomicReference<d> f19408c = new AtomicReference<>(null);

        /* JADX INFO: renamed from: d */
        public final AtomicReference<c> f19409d = new AtomicReference<>(null);

        /* JADX INFO: renamed from: e */
        public final AtomicReference<InterfaceC12772a<Uri>> f19410e = new AtomicReference<>(new InterfaceC12772a() { // from class: f1.z0
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                C4825r0.j.m22931b((Uri) obj);
            }
        });

        /* JADX INFO: renamed from: f */
        public final AtomicBoolean f19411f = new AtomicBoolean(false);

        /* JADX INFO: renamed from: g */
        public final C8572y2<Boolean> f19412g = C8572y2.m35264l(Boolean.FALSE);

        /* JADX INFO: renamed from: f1.r0$j$a */
        public class a implements c {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Context f19413a;

            public a(Context context) {
                this.f19413a = context;
            }

            @Override // p118f1.C4825r0.j.c
            /* JADX INFO: renamed from: a */
            public C6396n mo22949a(AbstractC6378a abstractC6378a, Executor executor) {
                return new C6396n(abstractC6378a, executor, this.f19413a);
            }
        }

        /* JADX INFO: renamed from: f1.r0$j$b */
        public class b implements c {
            public b() {
            }

            @Override // p118f1.C4825r0.j.c
            /* JADX INFO: renamed from: a */
            public C6396n mo22949a(AbstractC6378a abstractC6378a, Executor executor) {
                return new C6396n(abstractC6378a, executor, null);
            }
        }

        /* JADX INFO: renamed from: f1.r0$j$c */
        public interface c {
            /* JADX INFO: renamed from: a */
            C6396n mo22949a(AbstractC6378a abstractC6378a, Executor executor);
        }

        /* JADX INFO: renamed from: f1.r0$j$d */
        public interface d {
            /* JADX INFO: renamed from: a */
            MediaMuxer mo22950a(int i10, InterfaceC12772a<Uri> interfaceC12772a);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m22930a(String str, Uri uri) {
            if (uri == null) {
                C5555r1.m25291c("Recorder", String.format("File scanning operation failed [path: %s]", str));
            } else {
                C5555r1.m25289a("Recorder", String.format("File scan completed successfully [path: %s, URI: %s]", str, uri));
            }
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m22931b(Uri uri) {
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m22932c(C4830t c4830t, Context context, Uri uri) throws Throwable {
            if (uri.equals(Uri.EMPTY)) {
                return;
            }
            String strM35294b = C8582d.m35294b(c4830t.m22973e(), uri, "_data");
            if (strM35294b != null) {
                MediaScannerConnection.scanFile(context, new String[]{strM35294b}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: f1.a1
                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                    public final void onScanCompleted(String str, Uri uri2) {
                        C4825r0.j.m22930a(str, uri2);
                    }
                });
                return;
            }
            C5555r1.m25289a("Recorder", "Skipping media scanner scan. Unable to retrieve file path from URI: " + uri);
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m22933d(C4830t c4830t, Uri uri) {
            if (uri.equals(Uri.EMPTY)) {
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("is_pending", (Integer) 0);
            c4830t.m22973e().update(uri, contentValues, null, null);
        }

        /* JADX INFO: renamed from: f */
        public static /* synthetic */ MediaMuxer m22935f(AbstractC4833u abstractC4833u, ParcelFileDescriptor parcelFileDescriptor, int i10, InterfaceC12772a interfaceC12772a) throws IOException {
            MediaMuxer mediaMuxerM28551a;
            Uri uriInsert = Uri.EMPTY;
            if (abstractC4833u instanceof C4824r) {
                File fileM22832d = ((C4824r) abstractC4833u).m22832d();
                if (!C8582d.m35293a(fileM22832d)) {
                    C5555r1.m25300l("Recorder", "Failed to create folder for " + fileM22832d.getAbsolutePath());
                }
                mediaMuxerM28551a = new MediaMuxer(fileM22832d.getAbsolutePath(), i10);
                uriInsert = Uri.fromFile(fileM22832d);
            } else if (abstractC4833u instanceof C4821q) {
                mediaMuxerM28551a = C6714c.m28551a(parcelFileDescriptor.getFileDescriptor(), i10);
            } else {
                if (!(abstractC4833u instanceof C4830t)) {
                    throw new AssertionError("Invalid output options type: " + abstractC4833u.getClass().getSimpleName());
                }
                C4830t c4830t = (C4830t) abstractC4833u;
                ContentValues contentValues = new ContentValues(c4830t.m22974f());
                if (Build.VERSION.SDK_INT >= 29) {
                    contentValues.put("is_pending", (Integer) 1);
                }
                try {
                    uriInsert = c4830t.m22973e().insert(c4830t.m22972d(), contentValues);
                    if (uriInsert == null) {
                        throw new IOException("Unable to create MediaStore entry.");
                    }
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = c4830t.m22973e().openFileDescriptor(uriInsert, "rw");
                    mediaMuxerM28551a = C6714c.m28551a(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), i10);
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (RuntimeException e10) {
                    throw new IOException("Unable to create MediaStore entry by " + e10, e10);
                }
            }
            interfaceC12772a.accept(uriInsert);
            return mediaMuxerM28551a;
        }

        /* JADX INFO: renamed from: g */
        public static /* synthetic */ void m22936g(ParcelFileDescriptor parcelFileDescriptor, Uri uri) {
            try {
                parcelFileDescriptor.close();
            } catch (IOException e10) {
                C5555r1.m25292d("Recorder", "Failed to close dup'd ParcelFileDescriptor", e10);
            }
        }

        /* JADX INFO: renamed from: m */
        public static j m22937m(C4839w c4839w, long j10) {
            C4803k c4803k = new C4803k(c4839w.getOutputOptions(), c4839w.getListenerExecutor(), c4839w.m22981b(), c4839w.getIsAudioEnabled(), c4839w.getIsPersistent(), j10);
            c4803k.m22938A(c4839w.getIsAudioInitialMuted());
            return c4803k;
        }

        /* JADX INFO: renamed from: A */
        public void m22938A(boolean z10) {
            this.f19411f.set(z10);
        }

        /* JADX INFO: renamed from: E */
        public C6396n m22939E(AbstractC6378a abstractC6378a, Executor executor) {
            if (!mo22731u()) {
                throw new AssertionError("Recording does not have audio enabled. Unable to create audio source for recording " + this);
            }
            c andSet = this.f19409d.getAndSet(null);
            if (andSet != null) {
                return andSet.mo22949a(abstractC6378a, executor);
            }
            throw new AssertionError("One-time audio source creation has already occurred for recording " + this);
        }

        /* JADX INFO: renamed from: I */
        public MediaMuxer m22940I(int i10, InterfaceC12772a<Uri> interfaceC12772a) throws IOException {
            if (!this.f19407b.get()) {
                throw new AssertionError("Recording " + this + " has not been initialized");
            }
            d andSet = this.f19408c.getAndSet(null);
            if (andSet == null) {
                throw new AssertionError("One-time media muxer creation has already occurred for recording " + this);
            }
            try {
                return andSet.mo22950a(i10, interfaceC12772a);
            } catch (RuntimeException e10) {
                throw new IOException("Failed to create MediaMuxer by " + e10, e10);
            }
        }

        /* JADX INFO: renamed from: K */
        public final void m22941K(AbstractC4777b2 abstractC4777b2) {
            if ((abstractC4777b2 instanceof AbstractC4777b2.d) || (abstractC4777b2 instanceof AbstractC4777b2.c)) {
                this.f19412g.m35266k(Boolean.TRUE);
            } else if ((abstractC4777b2 instanceof AbstractC4777b2.b) || (abstractC4777b2 instanceof AbstractC4777b2.a)) {
                this.f19412g.m35266k(Boolean.FALSE);
            }
        }

        /* JADX INFO: renamed from: L */
        public void m22942L(AbstractC4777b2 abstractC4777b2) {
            m22943N(abstractC4777b2, true);
        }

        /* JADX INFO: renamed from: N */
        public void m22943N(final AbstractC4777b2 abstractC4777b2, boolean z10) {
            if (!Objects.equals(abstractC4777b2.m22655c(), mo22729p())) {
                throw new AssertionError("Attempted to update event listener with event from incorrect recording [Recording: " + abstractC4777b2.m22655c() + ", Expected: " + mo22729p() + "]");
            }
            if (z10) {
                String str = "Sending VideoRecordEvent " + abstractC4777b2.getClass().getSimpleName();
                if (abstractC4777b2 instanceof AbstractC4777b2.a) {
                    AbstractC4777b2.a aVar = (AbstractC4777b2.a) abstractC4777b2;
                    if (aVar.m22659k()) {
                        str = str + String.format(" [error: %s]", AbstractC4777b2.a.m22656h(aVar.m22658j()));
                    }
                }
                C5555r1.m25289a("Recorder", str);
            }
            m22941K(abstractC4777b2);
            if (mo22727n() == null || mo22728o() == null) {
                return;
            }
            try {
                mo22727n().execute(new Runnable() { // from class: f1.y0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f19473a.mo22728o().accept(abstractC4777b2);
                    }
                });
            } catch (RejectedExecutionException e10) {
                C5555r1.m25292d("Recorder", "The callback executor is invalid.", e10);
            }
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            m22944h(Uri.EMPTY);
        }

        public void finalize() throws Throwable {
            try {
                this.f19406a.m39272d();
                InterfaceC12772a<Uri> andSet = this.f19410e.getAndSet(null);
                if (andSet != null) {
                    m22945k(andSet, Uri.EMPTY);
                }
            } finally {
                super.finalize();
            }
        }

        /* JADX INFO: renamed from: h */
        public void m22944h(Uri uri) {
            if (this.f19407b.get()) {
                m22945k(this.f19410e.getAndSet(null), uri);
            }
        }

        /* JADX INFO: renamed from: k */
        public final void m22945k(InterfaceC12772a<Uri> interfaceC12772a, Uri uri) {
            if (interfaceC12772a != null) {
                this.f19406a.m39270a();
                interfaceC12772a.accept(uri);
            } else {
                throw new AssertionError("Recording " + this + " has already been finalized");
            }
        }

        /* JADX INFO: renamed from: n */
        public abstract Executor mo22727n();

        /* JADX INFO: renamed from: o */
        public abstract InterfaceC12772a<AbstractC4777b2> mo22728o();

        /* JADX INFO: renamed from: p */
        public abstract AbstractC4833u mo22729p();

        /* JADX INFO: renamed from: r */
        public abstract long mo22730r();

        /* JADX INFO: renamed from: s */
        public AbstractC8543s3<Boolean> m22946s() {
            return this.f19412g;
        }

        /* JADX INFO: renamed from: u */
        public abstract boolean mo22731u();

        /* JADX INFO: renamed from: w */
        public void m22947w(final Context context) {
            if (this.f19407b.getAndSet(true)) {
                throw new AssertionError("Recording " + this + " has already been initialized");
            }
            final AbstractC4833u abstractC4833uMo22729p = mo22729p();
            boolean z10 = abstractC4833uMo22729p instanceof C4821q;
            InterfaceC12772a<Uri> interfaceC12772a = null;
            final ParcelFileDescriptor parcelFileDescriptorDup = z10 ? ((C4821q) abstractC4833uMo22729p).m22831d().dup() : null;
            this.f19406a.m39271c("finalizeRecording");
            this.f19408c.set(new d() { // from class: f1.u0
                @Override // p118f1.C4825r0.j.d
                /* JADX INFO: renamed from: a */
                public final MediaMuxer mo22950a(int i10, InterfaceC12772a interfaceC12772a2) {
                    return C4825r0.j.m22935f(abstractC4833uMo22729p, parcelFileDescriptorDup, i10, interfaceC12772a2);
                }
            });
            if (mo22731u()) {
                if (Build.VERSION.SDK_INT >= 31) {
                    this.f19409d.set(new a(context));
                } else {
                    this.f19409d.set(new b());
                }
            }
            if (abstractC4833uMo22729p instanceof C4830t) {
                final C4830t c4830t = (C4830t) abstractC4833uMo22729p;
                interfaceC12772a = Build.VERSION.SDK_INT >= 29 ? new InterfaceC12772a() { // from class: f1.v0
                    @Override // p549x2.InterfaceC12772a
                    public final void accept(Object obj) {
                        C4825r0.j.m22933d(c4830t, (Uri) obj);
                    }
                } : new InterfaceC12772a() { // from class: f1.w0
                    @Override // p549x2.InterfaceC12772a
                    public final void accept(Object obj) throws Throwable {
                        C4825r0.j.m22932c(c4830t, context, (Uri) obj);
                    }
                };
            } else if (z10) {
                interfaceC12772a = new InterfaceC12772a() { // from class: f1.x0
                    @Override // p549x2.InterfaceC12772a
                    public final void accept(Object obj) {
                        C4825r0.j.m22936g(parcelFileDescriptorDup, (Uri) obj);
                    }
                };
            }
            if (interfaceC12772a != null) {
                this.f19410e.set(interfaceC12772a);
            }
        }

        /* JADX INFO: renamed from: y */
        public boolean m22948y() {
            return this.f19411f.get();
        }

        /* JADX INFO: renamed from: z */
        public abstract boolean mo22732z();
    }

    /* JADX INFO: renamed from: f1.r0$k */
    public class k {

        /* JADX INFO: renamed from: a */
        public final C5572v2 f19416a;

        /* JADX INFO: renamed from: b */
        public final EnumC8444a4 f19417b;

        /* JADX INFO: renamed from: c */
        public final int f19418c;

        /* JADX INFO: renamed from: d */
        public boolean f19419d = false;

        /* JADX INFO: renamed from: e */
        public int f19420e = 0;

        /* JADX INFO: renamed from: f */
        public ScheduledFuture<?> f19421f = null;

        /* JADX INFO: renamed from: f1.r0$k$a */
        public class a implements InterfaceC10566c<InterfaceC7825l> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C4850z1 f19423a;

            public a(C4850z1 c4850z1) {
                this.f19423a = c4850z1;
            }

            /* JADX INFO: renamed from: a */
            public static /* synthetic */ void m22963a(a aVar) {
                if (k.this.f19419d) {
                    return;
                }
                C5555r1.m25289a("Recorder", "Retry setupVideo #" + k.this.f19420e);
                k kVar = k.this;
                kVar.m22961k(kVar.f19416a, k.this.f19417b);
            }

            @Override // p404r0.InterfaceC10566c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(InterfaceC7825l interfaceC7825l) {
                C5555r1.m25289a("Recorder", "VideoEncoder is created. " + interfaceC7825l);
                if (interfaceC7825l == null) {
                    return;
                }
                C12778g.m48589i(C4825r0.this.f19350h0 == this.f19423a);
                C12778g.m48589i(C4825r0.this.f19317I == null);
                C4825r0.this.m22889b0(this.f19423a);
                C4825r0.this.m22882U();
            }

            @Override // p404r0.InterfaceC10566c
            public void onFailure(Throwable th2) {
                C5555r1.m25301m("Recorder", "VideoEncoder Setup error: " + th2, th2);
                if (k.this.f19420e >= k.this.f19418c) {
                    C4825r0.this.m22883V(th2);
                    return;
                }
                k.m22957g(k.this);
                k.this.f19421f = C4825r0.m22845l0(new Runnable() { // from class: f1.c1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4825r0.k.a.m22963a(this.f19151a);
                    }
                }, C4825r0.this.f19343e, C4825r0.f19298A0, TimeUnit.MILLISECONDS);
            }
        }

        public k(C5572v2 c5572v2, EnumC8444a4 enumC8444a4, boolean z10, int i10) {
            this.f19416a = c5572v2;
            this.f19417b = enumC8444a4;
            C4825r0.this.f19366p0 = z10;
            this.f19418c = i10;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m22951a(k kVar, C5572v2 c5572v2, EnumC8444a4 enumC8444a4) {
            kVar.getClass();
            if (c5572v2.m25388v() || (C4825r0.this.f19350h0.m23017n(c5572v2) && !C4825r0.this.m22880Q())) {
                C5555r1.m25300l("Recorder", "Ignore the SurfaceRequest " + c5572v2 + " isServiced: " + c5572v2.m25388v() + " VideoEncoderSession: " + C4825r0.this.f19350h0 + " has been configured with a persistent in-progress recording.");
                return;
            }
            InterfaceC7834o interfaceC7834o = C4825r0.this.f19345f;
            C4825r0 c4825r0 = C4825r0.this;
            C4850z1 c4850z1 = new C4850z1(interfaceC7834o, c4825r0.f19343e, c4825r0.f19341d);
            C4825r0 c4825r1 = C4825r0.this;
            AbstractC4827s abstractC4827s = (AbstractC4827s) c4825r1.m22875K(c4825r1.f19315G);
            C5526k0 c5526k0M25381o = c5572v2.m25381o();
            AbstractC7839p1 abstractC7839p1M30976g = C7413m.m30976g(C7413m.m30973d(C7413m.m30974e(abstractC4827s, c5526k0M25381o, C4825r0.this.f19374x), enumC8444a4, abstractC4827s.mo22705d(), c5572v2.m25383q(), c5526k0M25381o, c5572v2.m25382p()), C4825r0.this.f19366p0);
            C4825r0.this.f19352i0 = abstractC7839p1M30976g;
            InterfaceFutureC10017x<InterfaceC7825l> interfaceFutureC10017xM23012i = c4850z1.m23012i(c5572v2, abstractC7839p1M30976g);
            C4825r0.this.f19350h0 = c4850z1;
            C10577n.m41839j(interfaceFutureC10017xM23012i, kVar.new a(c4850z1), C4825r0.this.f19343e);
        }

        /* JADX INFO: renamed from: g */
        public static /* synthetic */ int m22957g(k kVar) {
            int i10 = kVar.f19420e;
            kVar.f19420e = i10 + 1;
            return i10;
        }

        /* JADX INFO: renamed from: j */
        public void m22960j() {
            if (this.f19419d) {
                return;
            }
            this.f19419d = true;
            ScheduledFuture<?> scheduledFuture = this.f19421f;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.f19421f = null;
            }
        }

        /* JADX INFO: renamed from: k */
        public final void m22961k(final C5572v2 c5572v2, final EnumC8444a4 enumC8444a4) {
            C4825r0.this.m22898k0().mo39979a(new Runnable() { // from class: f1.b1
                @Override // java.lang.Runnable
                public final void run() {
                    C4825r0.k.m22951a(this.f19128a, c5572v2, enumC8444a4);
                }
            }, C4825r0.this.f19343e);
        }

        /* JADX INFO: renamed from: l */
        public void m22962l() {
            m22961k(this.f19416a, this.f19417b);
        }
    }

    /* JADX INFO: renamed from: f1.r0$l */
    public enum l {
        CONFIGURING,
        PENDING_RECORDING,
        PENDING_PAUSED,
        IDLING,
        RECORDING,
        PAUSED,
        STOPPING,
        RESETTING,
        ERROR
    }

    static {
        C4771a0 c4771a0 = AbstractC4781c2.f19153b;
        f19301s0 = c4771a0;
        AbstractC4781c2 abstractC4781c2Mo22667a = AbstractC4781c2.m22661a().mo22671e(c4771a0).mo22668b(-1).mo22667a();
        f19302t0 = abstractC4781c2Mo22667a;
        f19303u0 = AbstractC4827s.m22966a().mo22710e(-1).mo22711f(abstractC4781c2Mo22667a).mo22707a();
        f19304v0 = new RuntimeException("The video frame producer became inactive before any data was received.");
        f19305w0 = new InterfaceC7834o() { // from class: f1.j0
            @Override // p283m1.InterfaceC7834o
            /* JADX INFO: renamed from: a */
            public final InterfaceC7825l mo22726a(Executor executor, InterfaceC7831n interfaceC7831n, int i10) {
                return new C7817i0(executor, interfaceC7831n, i10);
            }
        };
        f19306x0 = new InterfaceC6079f.a() { // from class: f1.k0
            @Override // p160h1.InterfaceC6079f.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC6079f mo22733a(AbstractC4833u abstractC4833u) {
                return new C6080g(abstractC4833u);
            }
        };
        f19307y0 = C10212c.m40920g(C10212c.m40917d());
        f19308z0 = 3;
        f19298A0 = 1000L;
    }

    public C4825r0(Executor executor, AbstractC4827s abstractC4827s, int i10, InterfaceC7834o interfaceC7834o, InterfaceC7834o interfaceC7834o2, InterfaceC6079f.a aVar, long j10) {
        this.f19353j = C6944c.m29107b(EncoderNotUsePersistentInputSurfaceQuirk.class) != null;
        this.f19359m = C8572y2.m35264l(null);
        this.f19361n = l.CONFIGURING;
        this.f19363o = null;
        this.f19365p = 0;
        this.f19367q = null;
        this.f19368r = null;
        this.f19369s = 0L;
        this.f19370t = null;
        this.f19371u = false;
        this.f19372v = null;
        this.f19373w = null;
        this.f19374x = null;
        this.f19375y = new ArrayList();
        this.f19376z = null;
        this.f19309A = null;
        this.f19312D = null;
        this.f19313E = null;
        this.f19314F = null;
        this.f19316H = null;
        this.f19317I = null;
        this.f19318J = null;
        this.f19319K = null;
        this.f19320L = null;
        this.f19321M = h.INITIALIZING;
        this.f19322N = Uri.EMPTY;
        this.f19323O = 0L;
        this.f19324P = 0L;
        this.f19325Q = 0L;
        this.f19326R = Long.MAX_VALUE;
        this.f19327S = 0;
        this.f19328T = Long.MAX_VALUE;
        this.f19329U = Long.MAX_VALUE;
        this.f19330V = Long.MAX_VALUE;
        this.f19331W = 0L;
        this.f19332X = 0L;
        this.f19333Y = 1;
        this.f19334Z = null;
        this.f19336a0 = null;
        this.f19338b0 = new C12390a(60);
        this.f19340c0 = null;
        this.f19342d0 = false;
        this.f19344e0 = InterfaceC4773a2.a.INACTIVE;
        this.f19346f0 = null;
        this.f19348g0 = false;
        this.f19352i0 = null;
        this.f19354j0 = null;
        this.f19356k0 = 0.0d;
        this.f19358l0 = false;
        this.f19360m0 = null;
        this.f19362n0 = null;
        this.f19364o0 = Long.MAX_VALUE;
        this.f19366p0 = false;
        this.f19339c = executor;
        executor = executor == null ? C10212c.m40917d() : executor;
        this.f19341d = executor;
        Executor executorM40920g = C10212c.m40920g(executor);
        this.f19343e = executorM40920g;
        this.f19315G = C8572y2.m35264l(m22866E(abstractC4827s));
        this.f19355k = i10;
        this.f19335a = C8572y2.m35264l(AbstractC4793g1.m22712d(this.f19365p, m22877N(this.f19361n)));
        this.f19337b = C8572y2.m35264l(Boolean.FALSE);
        this.f19345f = interfaceC7834o;
        this.f19347g = interfaceC7834o2;
        this.f19349h = aVar;
        this.f19350h0 = new C4850z1(interfaceC7834o, executorM40920g, executor);
        j10 = j10 == -1 ? 52428800L : j10;
        this.f19357l = j10;
        C5555r1.m25289a("Recorder", "mRequiredFreeStorageBytes = " + C8583e.m35295a(j10));
    }

    /* JADX INFO: renamed from: L */
    public static InterfaceC4796h1 m22837L(int i10, InterfaceC5561t interfaceC5561t, int i11) {
        return new C4784d1(i11, (InterfaceC8520o0) interfaceC5561t, i10, C7851t1.f29748d);
    }

    /* JADX INFO: renamed from: R */
    public static boolean m22838R(C4787e1 c4787e1, j jVar) {
        return jVar != null && c4787e1.m22686d() == jVar.mo22730r();
    }

    /* JADX INFO: renamed from: T */
    public static void m22839T(InterfaceC7825l interfaceC7825l) {
        if (interfaceC7825l instanceof C7817i0) {
            ((C7817i0) interfaceC7825l).m32228c0();
        }
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m22841i(InterfaceC7825l interfaceC7825l) {
        C5555r1.m25289a("Recorder", "The source didn't become non-streaming before timeout. Waited 1000ms");
        if (C6944c.m29107b(DeactivateEncoderSurfaceBeforeStopEncoderQuirk.class) != null) {
            m22839T(interfaceC7825l);
        }
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m22842j(C4825r0 c4825r0, C13018c.a aVar, Throwable th2) {
        if (c4825r0.f19340c0 == null) {
            if (th2 instanceof C7813h) {
                c4825r0.m22899m0(h.ERROR_ENCODER);
            } else {
                c4825r0.m22899m0(h.ERROR_SOURCE);
            }
            c4825r0.f19340c0 = th2;
            c4825r0.m22865D0(true);
            aVar.m49680c(null);
        }
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m22844l(C4825r0 c4825r0) {
        C5572v2 c5572v2 = c4825r0.f19310B;
        if (c5572v2 == null) {
            throw new AssertionError("surface request is required to retry initialization.");
        }
        c4825r0.m22868F(c5572v2, c4825r0.f19311C, false);
    }

    /* JADX INFO: renamed from: l0 */
    public static ScheduledFuture<?> m22845l0(final Runnable runnable, final Executor executor, long j10, TimeUnit timeUnit) {
        return C10212c.m40918e().schedule(new Runnable() { // from class: f1.f0
            @Override // java.lang.Runnable
            public final void run() {
                executor.execute(runnable);
            }
        }, j10, timeUnit);
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ Object m22849p(C4825r0 c4825r0, j jVar, C13018c.a aVar) {
        c4825r0.f19317I.mo32227c(c4825r0.new c(aVar, jVar), c4825r0.f19343e);
        return "videoEncodingFuture";
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ Object m22850q(final C4825r0 c4825r0, j jVar, final C13018c.a aVar) {
        c4825r0.getClass();
        InterfaceC12772a interfaceC12772a = new InterfaceC12772a() { // from class: f1.g0
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                C4825r0.m22842j(this.f19191a, aVar, (Throwable) obj);
            }
        };
        c4825r0.f19316H.m27446A(c4825r0.f19343e, c4825r0.new d(interfaceC12772a));
        c4825r0.f19319K.mo32227c(c4825r0.new e(aVar, interfaceC12772a, jVar), c4825r0.f19343e);
        return "audioEncodingFuture";
    }

    /* JADX INFO: renamed from: z0 */
    public static int m22860z0(AbstractC6082i abstractC6082i, int i10) {
        if (abstractC6082i != null) {
            int iMo26571e = abstractC6082i.mo26571e();
            if (iMo26571e == 1) {
                return 2;
            }
            if (iMo26571e == 2) {
                return 0;
            }
            if (iMo26571e == 9) {
                return 1;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m22861A0() {
        C4850z1 c4850z1 = this.f19354j0;
        if (c4850z1 == null) {
            m22898k0();
            return;
        }
        C12778g.m48589i(c4850z1.m23016m() == this.f19317I);
        C5555r1.m25289a("Recorder", "Releasing video encoder: " + this.f19317I);
        this.f19354j0.m23021r();
        this.f19354j0 = null;
        this.f19317I = null;
        this.f19318J = null;
        m22901o0(null);
    }

    /* JADX INFO: renamed from: B0 */
    public void m22862B0() {
        boolean z10;
        j jVarM22881S;
        int i10;
        Throwable th2;
        synchronized (this.f19351i) {
            try {
                C5555r1.m25289a("Recorder", "tryServicePendingRecording on state: " + this.f19361n);
                int iOrdinal = this.f19361n.ordinal();
                boolean z11 = true;
                z10 = false;
                i10 = 0;
                jVarM22881S = null;
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                    }
                    th2 = jVarM22881S;
                } else {
                    z11 = false;
                }
                if (this.f19344e0 == InterfaceC4773a2.a.INACTIVE) {
                    jVarM22881S = this.f19368r;
                    this.f19368r = null;
                    m22897j0();
                    i10 = 4;
                    z10 = z11;
                    th2 = f19304v0;
                } else {
                    if (this.f19367q != null || this.f19348g0) {
                        C5555r1.m25300l("Recorder", "PendingRecording is not handled, active recording = " + this.f19367q + ", need reset flag = " + this.f19348g0);
                    } else if (this.f19317I != null) {
                        i10 = 0;
                        z10 = z11;
                        th2 = null;
                        jVarM22881S = m22881S(this.f19361n);
                        jVarM22881S = null;
                    }
                    z10 = z11;
                    th2 = jVarM22881S;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (jVarM22881S != null) {
            m22909w0(jVarM22881S, z10);
        } else if (jVarM22881S != null) {
            m22872H(jVarM22881S, i10, th2);
        }
    }

    /* JADX INFO: renamed from: C0 */
    public final void m22863C0(final j jVar, boolean z10) {
        if (!this.f19375y.isEmpty()) {
            InterfaceFutureC10017x interfaceFutureC10017xM41840k = C10577n.m41840k(this.f19375y);
            if (!interfaceFutureC10017xM41840k.isDone()) {
                interfaceFutureC10017xM41840k.cancel(true);
            }
            this.f19375y.clear();
        }
        this.f19375y.add(C13018c.m49677a(new C13018c.c() { // from class: f1.d0
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C4825r0.m22849p(this.f19158a, jVar, aVar);
            }
        }));
        if (m22878O() && !z10) {
            this.f19375y.add(C13018c.m49677a(new C13018c.c() { // from class: f1.e0
                @Override // p579y1.C13018c.c
                /* JADX INFO: renamed from: a */
                public final Object mo18588a(C13018c.a aVar) {
                    return C4825r0.m22850q(this.f19167a, jVar, aVar);
                }
            }));
        }
        C10577n.m41839j(C10577n.m41840k(this.f19375y), new f(), C10212c.m40915b());
    }

    /* JADX INFO: renamed from: D */
    public final void m22864D() {
        while (!this.f19338b0.isEmpty()) {
            this.f19338b0.mo47830a();
        }
    }

    /* JADX INFO: renamed from: D0 */
    public void m22865D0(boolean z10) {
        j jVar = this.f19370t;
        if (jVar != null) {
            jVar.m22943N(AbstractC4777b2.m22654g(jVar.mo22729p(), m22874J()), z10);
        }
    }

    /* JADX INFO: renamed from: E */
    public final AbstractC4827s m22866E(AbstractC4827s abstractC4827s) {
        AbstractC4827s.a aVarMo22706i = abstractC4827s.mo22706i();
        if (abstractC4827s.mo22705d().mo22662b() == -1) {
            aVarMo22706i.m22971b(new InterfaceC12772a() { // from class: f1.i0
                @Override // p549x2.InterfaceC12772a
                public final void accept(Object obj) {
                    ((AbstractC4781c2.a) obj).mo22668b(C4825r0.f19302t0.mo22662b());
                }
            });
        }
        return aVarMo22706i.mo22707a();
    }

    /* JADX INFO: renamed from: E0 */
    public final void m22867E0(l lVar) {
        if (!f19299q0.contains(this.f19361n)) {
            throw new AssertionError("Can only updated non-pending state from a pending state, but state is " + this.f19361n);
        }
        if (!f19300r0.contains(lVar)) {
            throw new AssertionError("Invalid state transition. State is not a valid non-pending state while in a pending state: " + lVar);
        }
        if (this.f19363o != lVar) {
            this.f19363o = lVar;
            this.f19335a.m35266k(AbstractC4793g1.m22713e(this.f19365p, m22877N(lVar), this.f19372v));
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m22868F(C5572v2 c5572v2, EnumC8444a4 enumC8444a4, boolean z10) {
        if (c5572v2.m25388v()) {
            C5555r1.m25300l("Recorder", "Ignore the SurfaceRequest since it is already served.");
            return;
        }
        c5572v2.m25390x(this.f19343e, new C5572v2.i() { // from class: f1.o0
            @Override // p144g0.C5572v2.i
            /* JADX INFO: renamed from: a */
            public final void mo22742a(C5572v2.h hVar) {
                this.f19251a.f19373w = hVar;
            }
        });
        Size sizeM25383q = c5572v2.m25383q();
        C5526k0 c5526k0M25381o = c5572v2.m25381o();
        InterfaceC4796h1 interfaceC4796h1Mo22641f = mo22641f(c5572v2.m25379m().mo18611d(), c5572v2.m25384r());
        C4842x c4842xMo22674a = interfaceC4796h1Mo22641f.mo22674a(sizeM25383q, c5526k0M25381o);
        C5555r1.m25289a("Recorder", "Using supported quality of " + c4842xMo22674a + " for surface size " + sizeM25383q);
        if (c4842xMo22674a != C4842x.f19465g) {
            AbstractC6082i abstractC6082iMo22677d = interfaceC4796h1Mo22641f.mo22677d(c4842xMo22674a, c5526k0M25381o);
            this.f19374x = abstractC6082iMo22677d;
            if (abstractC6082iMo22677d == null) {
                throw new AssertionError("Camera advertised available quality but did not produce EncoderProfiles  for advertised quality.");
            }
        }
        C5555r1.m25289a("Recorder", "mResolvedEncoderProfiles = " + this.f19374x);
        k kVar = this.f19360m0;
        if (kVar != null) {
            kVar.m22960j();
        }
        k kVar2 = new k(c5572v2, enumC8444a4, this.f19366p0, z10 ? f19308z0 : 0);
        this.f19360m0 = kVar2;
        kVar2.m22962l();
    }

    /* JADX INFO: renamed from: F0 */
    public void m22869F0(InterfaceC7816i interfaceC7816i, j jVar) throws Throwable {
        long size = this.f19323O + interfaceC7816i.size();
        long j10 = this.f19331W;
        if (j10 != 0 && size > j10) {
            C5555r1.m25289a("Recorder", String.format("Reach file size limit %d > %d", Long.valueOf(size), Long.valueOf(this.f19331W)));
            m22884W(jVar, 2, null);
            return;
        }
        long jMo32169d1 = interfaceC7816i.mo32169d1();
        long j11 = this.f19328T;
        if (j11 == Long.MAX_VALUE) {
            this.f19328T = jMo32169d1;
            C5555r1.m25289a("Recorder", String.format("First audio time: %d (%s)", Long.valueOf(jMo32169d1), C6077d.m26593f(this.f19328T)));
        } else {
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            long nanos = timeUnit.toNanos(jMo32169d1 - Math.min(this.f19326R, j11));
            C12778g.m48590j(this.f19330V != Long.MAX_VALUE, "There should be a previous data for adjusting the duration.");
            long nanos2 = nanos + timeUnit.toNanos(jMo32169d1 - this.f19330V);
            long j12 = this.f19332X;
            if (j12 != 0 && nanos2 > j12) {
                C5555r1.m25289a("Recorder", String.format("Audio data reaches duration limit %d > %d", Long.valueOf(nanos2), Long.valueOf(this.f19332X)));
                m22884W(jVar, 9, null);
                return;
            }
        }
        try {
            this.f19314F.writeSampleData(this.f19376z.intValue(), interfaceC7816i.mo32171v(), interfaceC7816i.mo32170o0());
            this.f19323O = size;
            this.f19324P += interfaceC7816i.size();
            this.f19330V = jMo32169d1;
        } catch (IllegalStateException e10) {
            m22884W(jVar, ((InterfaceC6079f) C12778g.m48587g(this.f19362n0)).mo26596a() < this.f19357l ? 3 : 1, e10);
        }
    }

    /* JADX INFO: renamed from: G */
    public void m22870G(int i10, Throwable th2) {
        if (this.f19370t == null) {
            throw new AssertionError("Attempted to finalize in-progress recording, but no recording is in progress.");
        }
        MediaMuxer mediaMuxer = this.f19314F;
        if (mediaMuxer != null) {
            try {
                mediaMuxer.stop();
                this.f19314F.release();
            } catch (IllegalStateException e10) {
                C5555r1.m25292d("Recorder", "MediaMuxer failed to stop or release with error: " + e10.getMessage(), e10);
                if (i10 == 0) {
                    if (((InterfaceC6079f) C12778g.m48587g(this.f19362n0)).mo26596a() < this.f19357l) {
                        i10 = 3;
                    } else {
                        i10 = this.f19324P == 0 ? 8 : 1;
                    }
                }
            }
            this.f19314F = null;
        } else if (i10 == 0) {
            i10 = 8;
        }
        this.f19370t.m22944h(this.f19322N);
        AbstractC4833u abstractC4833uMo22729p = this.f19370t.mo22729p();
        AbstractC4790f1 abstractC4790f1M22874J = m22874J();
        AbstractC4836v abstractC4836vM22978b = AbstractC4836v.m22978b(this.f19322N);
        this.f19370t.m22942L(i10 == 0 ? AbstractC4777b2.m22649a(abstractC4833uMo22729p, abstractC4790f1M22874J, abstractC4836vM22978b) : AbstractC4777b2.m22650b(abstractC4833uMo22729p, abstractC4790f1M22874J, abstractC4836vM22978b, i10, th2));
        j jVar = this.f19370t;
        this.f19370t = null;
        this.f19371u = false;
        this.f19376z = null;
        this.f19309A = null;
        this.f19375y.clear();
        this.f19322N = Uri.EMPTY;
        this.f19323O = 0L;
        this.f19324P = 0L;
        this.f19325Q = 0L;
        this.f19326R = Long.MAX_VALUE;
        this.f19328T = Long.MAX_VALUE;
        this.f19329U = Long.MAX_VALUE;
        this.f19330V = Long.MAX_VALUE;
        this.f19333Y = 1;
        this.f19334Z = null;
        this.f19340c0 = null;
        this.f19356k0 = 0.0d;
        this.f19362n0 = null;
        this.f19364o0 = Long.MAX_VALUE;
        m22864D();
        m22900n0(null);
        int iOrdinal = this.f19321M.ordinal();
        if (iOrdinal == 2 || iOrdinal == 3) {
            m22899m0(h.IDLING);
            this.f19316H.m27451F();
        } else if (iOrdinal == 4 || iOrdinal == 5) {
            m22899m0(h.INITIALIZING);
        }
        m22885X(jVar);
    }

    /* JADX INFO: renamed from: G0 */
    public void m22871G0(InterfaceC7816i interfaceC7816i, j jVar) throws Throwable {
        if (this.f19309A == null) {
            throw new AssertionError("Video data comes before the track is added to MediaMuxer.");
        }
        long size = this.f19323O + interfaceC7816i.size();
        long j10 = this.f19331W;
        long nanos = 0;
        if (j10 != 0 && size > j10) {
            C5555r1.m25289a("Recorder", String.format("Reach file size limit %d > %d", Long.valueOf(size), Long.valueOf(this.f19331W)));
            m22884W(jVar, 2, null);
            return;
        }
        long jMo32169d1 = interfaceC7816i.mo32169d1();
        long j11 = this.f19326R;
        if (j11 == Long.MAX_VALUE) {
            this.f19326R = jMo32169d1;
            C5555r1.m25289a("Recorder", String.format("First video time: %d (%s)", Long.valueOf(jMo32169d1), C6077d.m26593f(this.f19326R)));
        } else {
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            nanos = timeUnit.toNanos(jMo32169d1 - Math.min(j11, this.f19328T));
            C12778g.m48590j(this.f19329U != Long.MAX_VALUE, "There should be a previous data for adjusting the duration.");
            long nanos2 = timeUnit.toNanos(jMo32169d1 - this.f19329U) + nanos;
            long j12 = this.f19332X;
            if (j12 != 0 && nanos2 > j12) {
                C5555r1.m25289a("Recorder", String.format("Video data reaches duration limit %d > %d", Long.valueOf(nanos2), Long.valueOf(this.f19332X)));
                m22884W(jVar, 9, null);
                return;
            }
        }
        try {
            this.f19314F.writeSampleData(this.f19309A.intValue(), interfaceC7816i.mo32171v(), interfaceC7816i.mo32170o0());
            this.f19323O = size;
            this.f19325Q = nanos;
            this.f19329U = jMo32169d1;
            m22865D0(interfaceC7816i.mo32172v0());
            if (size > this.f19364o0) {
                long jMo26596a = ((InterfaceC6079f) C12778g.m48587g(this.f19362n0)).mo26596a();
                C5555r1.m25289a("Recorder", "availableBytes = " + C8583e.m35295a(jMo26596a));
                long j13 = this.f19357l;
                if (jMo26596a < j13) {
                    m22884W(jVar, 3, new IOException(String.format("Insufficient storage space. The available storage (%d bytes) is below the required threshold of %d bytes.", Long.valueOf(jMo26596a), Long.valueOf(this.f19357l))));
                } else {
                    this.f19364o0 = jMo26596a - j13;
                }
            }
        } catch (IllegalStateException e10) {
            m22884W(jVar, ((InterfaceC6079f) C12778g.m48587g(this.f19362n0)).mo26596a() < this.f19357l ? 3 : 1, e10);
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m22872H(j jVar, int i10, Throwable th2) {
        Uri uri = Uri.EMPTY;
        jVar.m22944h(uri);
        jVar.m22942L(AbstractC4777b2.m22650b(jVar.mo22729p(), AbstractC4790f1.m22699d(0L, 0L, AbstractC4774b.m22644e(1, this.f19340c0, 0.0d, 0L)), AbstractC4836v.m22978b(uri), i10, th2));
    }

    /* JADX INFO: renamed from: I */
    public final List<InterfaceC7816i> m22873I(long j10) {
        ArrayList arrayList = new ArrayList();
        while (!this.f19338b0.isEmpty()) {
            InterfaceC7816i interfaceC7816iMo47830a = this.f19338b0.mo47830a();
            if (interfaceC7816iMo47830a.mo32169d1() >= j10) {
                arrayList.add(interfaceC7816iMo47830a);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: J */
    public AbstractC4790f1 m22874J() {
        return AbstractC4790f1.m22699d(this.f19325Q, this.f19323O, AbstractC4774b.m22644e(m22876M(this.f19321M), this.f19340c0, this.f19356k0, this.f19324P));
    }

    /* JADX INFO: renamed from: K */
    public <T> T m22875K(AbstractC8543s3<T> abstractC8543s3) {
        try {
            return abstractC8543s3.mo32253b().get();
        } catch (InterruptedException | ExecutionException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: M */
    public final int m22876M(h hVar) {
        int iOrdinal = hVar.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return 1;
        }
        if (iOrdinal == 3) {
            j jVar = this.f19370t;
            if (jVar == null || !jVar.m22948y()) {
                return this.f19342d0 ? 2 : 0;
            }
            return 5;
        }
        if (iOrdinal == 4) {
            return 3;
        }
        if (iOrdinal == 5) {
            return 4;
        }
        throw new AssertionError("Invalid internal audio state: " + hVar);
    }

    /* JADX INFO: renamed from: N */
    public final AbstractC4793g1.a m22877N(l lVar) {
        return (lVar == l.RECORDING || (lVar == l.STOPPING && ((DeactivateEncoderSurfaceBeforeStopEncoderQuirk) C6944c.m29107b(DeactivateEncoderSurfaceBeforeStopEncoderQuirk.class)) == null)) ? AbstractC4793g1.a.ACTIVE : AbstractC4793g1.a.INACTIVE;
    }

    /* JADX INFO: renamed from: O */
    public boolean m22878O() {
        return this.f19321M == h.ENABLED;
    }

    /* JADX INFO: renamed from: P */
    public boolean m22879P() {
        return ((AbstractC4827s) m22875K(this.f19315G)).mo22703b().mo22619c() != 0;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m22880Q() {
        j jVar = this.f19370t;
        return jVar != null && jVar.mo22732z();
    }

    /* JADX INFO: renamed from: S */
    public final j m22881S(l lVar) {
        boolean z10;
        if (lVar == l.PENDING_PAUSED) {
            z10 = true;
        } else {
            if (lVar != l.PENDING_RECORDING) {
                throw new AssertionError("makePendingRecordingActiveLocked() can only be called from a pending state.");
            }
            z10 = false;
        }
        if (this.f19367q != null) {
            throw new AssertionError("Cannot make pending recording active because another recording is already active.");
        }
        j jVar = this.f19368r;
        if (jVar == null) {
            throw new AssertionError("Pending recording should exist when in a PENDING state.");
        }
        this.f19367q = jVar;
        jVar.m22946s().mo32254c(C10212c.m40915b(), new g());
        this.f19368r = null;
        if (z10) {
            m22902p0(l.PAUSED);
            return jVar;
        }
        m22902p0(l.RECORDING);
        return jVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0061 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:4:0x0003, B:5:0x000c, B:32:0x0089, B:7:0x0011, B:10:0x001d, B:13:0x0023, B:14:0x002a, B:17:0x002e, B:18:0x003c, B:19:0x0054, B:22:0x0058, B:26:0x0061, B:28:0x0067, B:29:0x0073, B:30:0x007f), top: B:48:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0067 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:4:0x0003, B:5:0x000c, B:32:0x0089, B:7:0x0011, B:10:0x001d, B:13:0x0023, B:14:0x002a, B:17:0x002e, B:18:0x003c, B:19:0x0054, B:22:0x0058, B:26:0x0061, B:28:0x0067, B:29:0x0073, B:30:0x007f), top: B:48:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0073 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:4:0x0003, B:5:0x000c, B:32:0x0089, B:7:0x0011, B:10:0x001d, B:13:0x0023, B:14:0x002a, B:17:0x002e, B:18:0x003c, B:19:0x0054, B:22:0x0058, B:26:0x0061, B:28:0x0067, B:29:0x0073, B:30:0x007f), top: B:48:0x0003 }] */
    /* JADX INFO: renamed from: U */
    public void m22882U() {
        j jVarM22881S;
        boolean z10;
        Exception exc;
        int i10;
        int i11;
        j jVar;
        synchronized (this.f19351i) {
            try {
                jVarM22881S = null;
                switch (this.f19361n) {
                    case CONFIGURING:
                        m22902p0(l.IDLING);
                        jVar = null;
                        exc = null;
                        z10 = false;
                        i10 = 0;
                        i11 = i10;
                        break;
                    case PENDING_RECORDING:
                        z10 = false;
                        if (this.f19367q != null) {
                            jVar = null;
                            exc = null;
                            i10 = 0;
                            i11 = i10;
                        } else if (this.f19344e0 == InterfaceC4773a2.a.INACTIVE) {
                            jVar = this.f19368r;
                            this.f19368r = null;
                            m22897j0();
                            exc = f19304v0;
                            i10 = 4;
                            i11 = 0;
                        } else {
                            exc = null;
                            i10 = 0;
                            i11 = 0;
                            jVarM22881S = m22881S(this.f19361n);
                            jVar = null;
                        }
                        break;
                    case PENDING_PAUSED:
                        z10 = true;
                        if (this.f19367q != null) {
                            jVar = null;
                            exc = null;
                            i10 = 0;
                            i11 = i10;
                        } else if (this.f19344e0 == InterfaceC4773a2.a.INACTIVE) {
                            jVar = this.f19368r;
                            this.f19368r = null;
                            m22897j0();
                            exc = f19304v0;
                            i10 = 4;
                            i11 = 0;
                        } else {
                            exc = null;
                            i10 = 0;
                            i11 = 0;
                            jVarM22881S = m22881S(this.f19361n);
                            jVar = null;
                        }
                        break;
                    case IDLING:
                    case RESETTING:
                        throw new AssertionError("Incorrectly invoke onConfigured() in state " + this.f19361n);
                    case RECORDING:
                        z10 = false;
                        C12778g.m48590j(m22880Q(), "Unexpectedly invoke onConfigured() when there's a non-persistent in-progress recording");
                        i11 = 1;
                        jVar = null;
                        exc = null;
                        i10 = 0;
                        break;
                    case PAUSED:
                        z10 = true;
                        C12778g.m48590j(m22880Q(), "Unexpectedly invoke onConfigured() when there's a non-persistent in-progress recording");
                        i11 = 1;
                        jVar = null;
                        exc = null;
                        i10 = 0;
                        break;
                    case STOPPING:
                        if (!this.f19353j) {
                            throw new AssertionError("Unexpectedly invoke onConfigured() in a STOPPING state when it's not waiting for a new surface.");
                        }
                        jVar = null;
                        exc = null;
                        z10 = false;
                        i10 = 0;
                        i11 = i10;
                        break;
                        break;
                    case ERROR:
                        C5555r1.m25291c("Recorder", "onConfigured() was invoked when the Recorder had encountered error");
                        jVar = null;
                        exc = null;
                        z10 = false;
                        i10 = 0;
                        i11 = i10;
                        break;
                    default:
                        jVar = null;
                        exc = null;
                        z10 = false;
                        i10 = 0;
                        i11 = i10;
                        break;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (i11 == 0) {
            if (jVarM22881S != null) {
                m22909w0(jVarM22881S, z10);
                return;
            } else {
                if (jVar != null) {
                    m22872H(jVar, i10, exc);
                    return;
                }
                return;
            }
        }
        m22863C0(this.f19370t, true);
        this.f19317I.start();
        if (this.f19358l0) {
            j jVar2 = this.f19370t;
            jVar2.m22942L(AbstractC4777b2.m22652e(jVar2.mo22729p(), m22874J()));
            this.f19358l0 = false;
        }
        if (z10) {
            this.f19317I.pause();
        }
    }

    /* JADX INFO: renamed from: V */
    public void m22883V(Throwable th2) {
        j jVar;
        synchronized (this.f19351i) {
            try {
                jVar = null;
                switch (this.f19361n) {
                    case PENDING_RECORDING:
                    case PENDING_PAUSED:
                        j jVar2 = this.f19368r;
                        this.f19368r = null;
                        jVar = jVar2;
                    case CONFIGURING:
                        m22903q0(-1);
                        m22902p0(l.ERROR);
                        break;
                    case IDLING:
                    case RECORDING:
                    case PAUSED:
                    case STOPPING:
                    case RESETTING:
                        throw new AssertionError("Encountered encoder setup error while in unexpected state " + this.f19361n + ": " + th2);
                    default:
                        break;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (jVar != null) {
            m22872H(jVar, 7, th2);
        }
    }

    /* JADX INFO: renamed from: W */
    public void m22884W(j jVar, int i10, Throwable th2) throws Throwable {
        Throwable th3;
        if (jVar != this.f19370t) {
            throw new AssertionError("Internal error occurred on recording that is not the current in-progress recording.");
        }
        synchronized (this.f19351i) {
            try {
                try {
                    boolean z10 = false;
                    switch (this.f19361n) {
                        case CONFIGURING:
                        case IDLING:
                        case ERROR:
                            throw new AssertionError("In-progress recording error occurred while in unexpected state: " + this.f19361n);
                        case RECORDING:
                        case PAUSED:
                            try {
                                m22902p0(l.STOPPING);
                                z10 = true;
                                break;
                            } catch (Throwable th4) {
                                th3 = th4;
                                throw th3;
                            }
                        case PENDING_RECORDING:
                        case PENDING_PAUSED:
                        case STOPPING:
                        case RESETTING:
                            if (jVar != this.f19367q) {
                                throw new AssertionError("Internal error occurred for recording but it is not the active recording.");
                            }
                        default:
                            if (z10) {
                                m22911y0(jVar, -1L, i10, th2);
                                return;
                            }
                            return;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    th3 = th;
                    throw th3;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0074 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0019, B:46:0x00b4, B:11:0x0025, B:13:0x0029, B:15:0x002f, B:21:0x003a, B:23:0x0045, B:26:0x0052, B:27:0x006a, B:30:0x006e, B:32:0x0074, B:33:0x0084, B:35:0x0088, B:37:0x008e, B:41:0x0096, B:42:0x009f, B:44:0x00a3, B:63:0x00dd, B:64:0x00e4), top: B:67:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0084 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0019, B:46:0x00b4, B:11:0x0025, B:13:0x0029, B:15:0x002f, B:21:0x003a, B:23:0x0045, B:26:0x0052, B:27:0x006a, B:30:0x006e, B:32:0x0074, B:33:0x0084, B:35:0x0088, B:37:0x008e, B:41:0x0096, B:42:0x009f, B:44:0x00a3, B:63:0x00dd, B:64:0x00e4), top: B:67:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0088 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0019, B:46:0x00b4, B:11:0x0025, B:13:0x0029, B:15:0x002f, B:21:0x003a, B:23:0x0045, B:26:0x0052, B:27:0x006a, B:30:0x006e, B:32:0x0074, B:33:0x0084, B:35:0x0088, B:37:0x008e, B:41:0x0096, B:42:0x009f, B:44:0x00a3, B:63:0x00dd, B:64:0x00e4), top: B:67:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0095  */
    /* JADX WARN: Code duplicated, block: B:42:0x009f A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0019, B:46:0x00b4, B:11:0x0025, B:13:0x0029, B:15:0x002f, B:21:0x003a, B:23:0x0045, B:26:0x0052, B:27:0x006a, B:30:0x006e, B:32:0x0074, B:33:0x0084, B:35:0x0088, B:37:0x008e, B:41:0x0096, B:42:0x009f, B:44:0x00a3, B:63:0x00dd, B:64:0x00e4), top: B:67:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a3 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0019, B:46:0x00b4, B:11:0x0025, B:13:0x0029, B:15:0x002f, B:21:0x003a, B:23:0x0045, B:26:0x0052, B:27:0x006a, B:30:0x006e, B:32:0x0074, B:33:0x0084, B:35:0x0088, B:37:0x008e, B:41:0x0096, B:42:0x009f, B:44:0x00a3, B:63:0x00dd, B:64:0x00e4), top: B:67:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [f1.r0$j] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r8v0, types: [f1.r0] */
    /* JADX INFO: renamed from: X */
    public final void m22885X(j jVar) {
        j jVarM22881S;
        boolean z10;
        Object obj;
        Exception exc;
        int i10;
        int i11;
        int i12;
        C5572v2 c5572v2;
        ?? r10;
        synchronized (this.f19351i) {
            try {
                j jVar2 = this.f19367q;
                if (jVar2 != jVar) {
                    throw new AssertionError("Active recording did not match finalized recording on finalize.");
                }
                jVar2.m22946s().m35122f();
                jVarM22881S = null;
                exc = null;
                jVarM22881S = null;
                jVarM22881S = null;
                jVarM22881S = null;
                this.f19367q = null;
                int i13 = 1;
                switch (this.f19361n.ordinal()) {
                    case 1:
                        z10 = false;
                        if (this.f19344e0 == InterfaceC4773a2.a.INACTIVE) {
                            j jVar3 = this.f19368r;
                            this.f19368r = null;
                            m22902p0(l.CONFIGURING);
                            exc = f19304v0;
                            i11 = 0;
                            i12 = 4;
                            i10 = 0;
                            r10 = jVar3;
                        } else {
                            if (this.f19353j) {
                                this.f19313E = null;
                                c5572v2 = this.f19310B;
                                if (c5572v2 != null || c5572v2.m25388v()) {
                                    i13 = 0;
                                }
                                m22867E0(l.CONFIGURING);
                                i10 = i13;
                                i11 = 0;
                                i12 = i11;
                            } else if (this.f19317I != null) {
                                exc = null;
                                i10 = 0;
                                i11 = 0;
                                i12 = 0;
                                jVarM22881S = m22881S(this.f19361n);
                            } else {
                                obj = null;
                                exc = null;
                                i10 = 0;
                                i11 = i10;
                                i12 = i11;
                                r10 = obj;
                            }
                            r10 = exc;
                        }
                        break;
                    case 2:
                        z10 = true;
                        if (this.f19344e0 == InterfaceC4773a2.a.INACTIVE) {
                            j jVar4 = this.f19368r;
                            this.f19368r = null;
                            m22902p0(l.CONFIGURING);
                            exc = f19304v0;
                            i11 = 0;
                            i12 = 4;
                            i10 = 0;
                            r10 = jVar4;
                        } else {
                            if (this.f19353j) {
                                this.f19313E = null;
                                c5572v2 = this.f19310B;
                                if (c5572v2 != null) {
                                    i13 = 0;
                                } else {
                                    i13 = 0;
                                }
                                m22867E0(l.CONFIGURING);
                                i10 = i13;
                                i11 = 0;
                                i12 = i11;
                            } else if (this.f19317I != null) {
                                exc = null;
                                i10 = 0;
                                i11 = 0;
                                i12 = 0;
                                jVarM22881S = m22881S(this.f19361n);
                            } else {
                                obj = null;
                                exc = null;
                                i10 = 0;
                                i11 = i10;
                                i12 = i11;
                                r10 = obj;
                            }
                            r10 = exc;
                        }
                        break;
                    case 3:
                        throw new AssertionError("Unexpected state on finalize of recording: " + this.f19361n);
                    case 4:
                    case 5:
                    case 6:
                        if (!this.f19353j) {
                            m22902p0(l.IDLING);
                            obj = null;
                            exc = null;
                            z10 = false;
                            i10 = 0;
                            i11 = i10;
                            i12 = i11;
                            r10 = obj;
                        } else {
                            this.f19313E = null;
                            C5572v2 c5572v3 = this.f19310B;
                            if (c5572v3 == null || c5572v3.m25388v()) {
                                i13 = 0;
                            }
                            m22902p0(l.CONFIGURING);
                            i10 = i13;
                            z10 = false;
                            i11 = 0;
                            i12 = i11;
                            r10 = exc;
                        }
                        break;
                    case 7:
                        exc = null;
                        i11 = 1;
                        z10 = false;
                        i10 = 0;
                        i12 = 0;
                        r10 = exc;
                        break;
                    default:
                        obj = null;
                        exc = null;
                        z10 = false;
                        i10 = 0;
                        i11 = i10;
                        i12 = i11;
                        r10 = obj;
                        break;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (i10 != 0) {
            m22868F(this.f19310B, this.f19311C, false);
            return;
        }
        if (i11 != 0) {
            m22895h0();
            return;
        }
        if (jVarM22881S != null) {
            if (this.f19353j) {
                throw new AssertionError("Attempt to start a pending recording while the Recorder is waiting for a new surface request.");
            }
            m22909w0(jVarM22881S, z10);
        } else if (r10 != 0) {
            m22872H(r10, i12, exc);
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m22886Y() {
        boolean z10;
        C5572v2 c5572v2;
        synchronized (this.f19351i) {
            try {
                switch (this.f19361n.ordinal()) {
                    case 1:
                    case 2:
                        m22867E0(l.CONFIGURING);
                        z10 = true;
                        break;
                    case 4:
                    case 5:
                    case 8:
                        if (m22880Q()) {
                            z10 = false;
                            break;
                        }
                    case 3:
                    case 6:
                    case 7:
                        m22902p0(l.CONFIGURING);
                        z10 = true;
                        break;
                    default:
                        z10 = true;
                        break;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f19348g0 = false;
        if (!z10 || (c5572v2 = this.f19310B) == null || c5572v2.m25388v()) {
            return;
        }
        m22868F(this.f19310B, this.f19311C, false);
    }

    /* JADX INFO: renamed from: Z */
    public void m22887Z(InterfaceC4773a2.a aVar) throws Throwable {
        ScheduledFuture<?> scheduledFuture;
        InterfaceC7825l interfaceC7825l;
        InterfaceC4773a2.a aVar2 = this.f19344e0;
        this.f19344e0 = aVar;
        if (aVar2 == aVar) {
            C5555r1.m25289a("Recorder", "Video source transitions to the same state: " + aVar);
            return;
        }
        C5555r1.m25289a("Recorder", "Video source has transitioned to state: " + aVar);
        if (aVar != InterfaceC4773a2.a.INACTIVE) {
            if (aVar != InterfaceC4773a2.a.ACTIVE_NON_STREAMING || (scheduledFuture = this.f19346f0) == null || !scheduledFuture.cancel(false) || (interfaceC7825l = this.f19317I) == null) {
                return;
            }
            m22839T(interfaceC7825l);
            return;
        }
        if (this.f19313E == null) {
            k kVar = this.f19360m0;
            if (kVar != null) {
                kVar.m22960j();
                this.f19360m0 = null;
            }
            m22894g0(4, null, false);
            return;
        }
        this.f19348g0 = true;
        j jVar = this.f19370t;
        if (jVar == null || jVar.mo22732z()) {
            return;
        }
        m22884W(this.f19370t, 4, null);
    }

    @Override // p118f1.InterfaceC4773a2
    /* JADX INFO: renamed from: a */
    public void mo22636a(C5572v2 c5572v2) {
        mo22637b(c5572v2, EnumC8444a4.UPTIME, false);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m22888a0(C5572v2 c5572v2, EnumC8444a4 enumC8444a4, boolean z10) {
        C5572v2 c5572v3 = this.f19310B;
        if (c5572v3 != null && !c5572v3.m25388v()) {
            this.f19310B.m25392z();
        }
        this.f19366p0 = z10;
        this.f19310B = c5572v2;
        this.f19311C = enumC8444a4;
        m22868F(c5572v2, enumC8444a4, true);
    }

    @Override // p118f1.InterfaceC4773a2
    /* JADX INFO: renamed from: b */
    public void mo22637b(final C5572v2 c5572v2, final EnumC8444a4 enumC8444a4, final boolean z10) {
        synchronized (this.f19351i) {
            try {
                C5555r1.m25289a("Recorder", "Surface is requested in state: " + this.f19361n + ", Current surface: " + this.f19365p);
                if (this.f19361n == l.ERROR) {
                    m22902p0(l.CONFIGURING);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f19343e.execute(new Runnable() { // from class: f1.p0
            @Override // java.lang.Runnable
            public final void run() {
                this.f19254a.m22888a0(c5572v2, enumC8444a4, z10);
            }
        });
    }

    /* JADX INFO: renamed from: b0 */
    public void m22889b0(C4850z1 c4850z1) {
        InterfaceC7825l interfaceC7825l = (InterfaceC7825l) C12778g.m48587g(c4850z1.m23016m());
        this.f19317I = interfaceC7825l;
        this.f19359m.m35266k(((InterfaceC7845r1) interfaceC7825l.mo32231e()).mo32293g());
        this.f19327S = this.f19317I.mo32236h();
        Surface surfaceM23014k = c4850z1.m23014k();
        this.f19313E = surfaceM23014k;
        m22901o0(surfaceM23014k);
        c4850z1.m23019p(this.f19343e, new InterfaceC7825l.c.a() { // from class: f1.h0
            @Override // p283m1.InterfaceC7825l.c.a
            /* JADX INFO: renamed from: a */
            public final void mo22719a(Surface surface) {
                this.f19200a.m22901o0(surface);
            }
        });
        C10577n.m41839j(c4850z1.m23015l(), new a(c4850z1), this.f19343e);
    }

    @Override // p118f1.InterfaceC4773a2
    /* JADX INFO: renamed from: c */
    public InterfaceC8443a3<AbstractC4827s> mo22638c() {
        return this.f19315G;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m22890c0(j jVar) {
        if (this.f19370t != jVar || this.f19371u) {
            return;
        }
        if (m22878O()) {
            this.f19319K.pause();
        }
        this.f19317I.pause();
        j jVar2 = this.f19370t;
        jVar2.m22942L(AbstractC4777b2.m22651d(jVar2.mo22729p(), m22874J()));
    }

    @Override // p118f1.InterfaceC4773a2
    /* JADX INFO: renamed from: d */
    public void mo22639d(final InterfaceC4773a2.a aVar) {
        this.f19343e.execute(new Runnable() { // from class: f1.n0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f19242a.m22887Z(aVar);
            }
        });
    }

    /* JADX INFO: renamed from: d0 */
    public C4839w m22891d0(Context context, C4824r c4824r) {
        return m22892e0(context, c4824r);
    }

    @Override // p118f1.InterfaceC4773a2
    /* JADX INFO: renamed from: e */
    public InterfaceC8443a3<AbstractC4793g1> mo22640e() {
        return this.f19335a;
    }

    /* JADX INFO: renamed from: e0 */
    public final C4839w m22892e0(Context context, AbstractC4833u abstractC4833u) {
        C12778g.m48588h(abstractC4833u, "The OutputOptions cannot be null.");
        return new C4839w(context, this, abstractC4833u);
    }

    @Override // p118f1.InterfaceC4773a2
    /* JADX INFO: renamed from: f */
    public InterfaceC4796h1 mo22641f(InterfaceC5561t interfaceC5561t, int i10) {
        return m22837L(i10 == 1 ? 2 : 1, interfaceC5561t, this.f19355k);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m22893f0() {
        C6396n c6396n = this.f19316H;
        if (c6396n == null) {
            throw new AssertionError("Cannot release null audio source.");
        }
        this.f19316H = null;
        C5555r1.m25289a("Recorder", String.format("Releasing audio source: 0x%x", Integer.valueOf(c6396n.hashCode())));
        C10577n.m41839j(c6396n.m27462w(), new b(c6396n), C10212c.m40915b());
    }

    @Override // p118f1.InterfaceC4773a2
    /* JADX INFO: renamed from: g */
    public InterfaceC8443a3<Boolean> mo22642g() {
        return this.f19337b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: g0 */
    public void m22894g0(int i10, Throwable th2, boolean z10) {
        boolean z11;
        boolean z12;
        synchronized (this.f19351i) {
            try {
                z11 = true;
                z12 = false;
                switch (this.f19361n) {
                    case CONFIGURING:
                    case IDLING:
                    case ERROR:
                        break;
                    case PENDING_RECORDING:
                    case PENDING_PAUSED:
                        m22867E0(l.RESETTING);
                        break;
                    case RECORDING:
                    case PAUSED:
                        C12778g.m48590j(this.f19370t != null, "In-progress recording shouldn't be null when in state " + this.f19361n);
                        if (this.f19367q != this.f19370t) {
                            throw new AssertionError("In-progress recording does not match the active recording. Unable to reset encoder.");
                        }
                        if (!m22880Q()) {
                            m22902p0(l.RESETTING);
                            z12 = true;
                            z11 = false;
                        }
                        break;
                        break;
                    case STOPPING:
                        m22902p0(l.RESETTING);
                        z11 = false;
                        break;
                    case RESETTING:
                    default:
                        z11 = false;
                        break;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (!z11) {
            if (z12) {
                m22911y0(this.f19370t, -1L, i10, th2);
            }
        } else if (z10) {
            m22896i0();
        } else {
            m22895h0();
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m22895h0() {
        if (this.f19319K != null) {
            C5555r1.m25289a("Recorder", "Releasing audio encoder.");
            this.f19319K.mo32223a();
            this.f19319K = null;
            this.f19320L = null;
        }
        if (this.f19316H != null) {
            m22893f0();
        }
        m22899m0(h.INITIALIZING);
        m22896i0();
    }

    /* JADX INFO: renamed from: i0 */
    public final void m22896i0() {
        if (this.f19317I != null) {
            C5555r1.m25289a("Recorder", "Releasing video encoder.");
            m22861A0();
        }
        m22886Y();
    }

    /* JADX INFO: renamed from: j0 */
    public final void m22897j0() {
        if (f19299q0.contains(this.f19361n)) {
            m22902p0(this.f19363o);
            return;
        }
        throw new AssertionError("Cannot restore non-pending state when in state " + this.f19361n);
    }

    /* JADX INFO: renamed from: k0 */
    public final InterfaceFutureC10017x<Void> m22898k0() {
        C5555r1.m25289a("Recorder", "Try to safely release video encoder: " + this.f19317I);
        return this.f19350h0.m23020q();
    }

    /* JADX INFO: renamed from: m0 */
    public void m22899m0(h hVar) {
        C5555r1.m25289a("Recorder", "Transitioning audio state: " + this.f19321M + " --> " + hVar);
        this.f19321M = hVar;
    }

    /* JADX INFO: renamed from: n0 */
    public void m22900n0(C5572v2.h hVar) {
        C5555r1.m25289a("Recorder", "Update stream transformation info: " + hVar);
        this.f19372v = hVar;
        synchronized (this.f19351i) {
            this.f19335a.m35266k(AbstractC4793g1.m22713e(this.f19365p, m22877N(this.f19361n), hVar));
        }
    }

    /* JADX INFO: renamed from: o0 */
    public void m22901o0(Surface surface) {
        int iHashCode;
        if (this.f19312D == surface) {
            return;
        }
        this.f19312D = surface;
        synchronized (this.f19351i) {
            if (surface != null) {
                try {
                    iHashCode = surface.hashCode();
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                iHashCode = 0;
            }
            m22903q0(iHashCode);
        }
    }

    /* JADX INFO: renamed from: p0 */
    public void m22902p0(l lVar) {
        if (this.f19361n == lVar) {
            throw new AssertionError("Attempted to transition to state " + lVar + ", but Recorder is already in state " + lVar);
        }
        C5555r1.m25289a("Recorder", "Transitioning Recorder internal state: " + this.f19361n + " --> " + lVar);
        Set<l> set = f19299q0;
        AbstractC4793g1.a aVarM22877N = null;
        if (set.contains(lVar)) {
            if (!set.contains(this.f19361n)) {
                if (!f19300r0.contains(this.f19361n)) {
                    throw new AssertionError("Invalid state transition. Should not be transitioning to a PENDING state from state " + this.f19361n);
                }
                l lVar2 = this.f19361n;
                this.f19363o = lVar2;
                aVarM22877N = m22877N(lVar2);
            }
        } else if (this.f19363o != null) {
            this.f19363o = null;
        }
        this.f19361n = lVar;
        if (aVarM22877N == null) {
            aVarM22877N = m22877N(lVar);
        }
        this.f19335a.m35266k(AbstractC4793g1.m22713e(this.f19365p, aVarM22877N, this.f19372v));
    }

    /* JADX INFO: renamed from: q0 */
    public final void m22903q0(int i10) {
        if (this.f19365p == i10) {
            return;
        }
        C5555r1.m25289a("Recorder", "Transitioning streamId: " + this.f19365p + " --> " + i10);
        this.f19365p = i10;
        this.f19335a.m35266k(AbstractC4793g1.m22713e(i10, m22877N(this.f19361n), this.f19372v));
    }

    /* JADX INFO: renamed from: r0 */
    public void m22904r0(j jVar) {
        if (this.f19314F != null) {
            throw new AssertionError("Unable to set up media muxer when one already exists.");
        }
        if (m22878O() && this.f19338b0.isEmpty()) {
            throw new AssertionError("Audio is enabled but no audio sample is ready. Cannot start media muxer.");
        }
        InterfaceC7816i interfaceC7816i = this.f19336a0;
        if (interfaceC7816i == null) {
            throw new AssertionError("Media muxer cannot be started without an encoded video frame.");
        }
        try {
            this.f19336a0 = null;
            List<InterfaceC7816i> listM22873I = m22873I(interfaceC7816i.mo32169d1());
            long size = interfaceC7816i.size();
            Iterator<InterfaceC7816i> it = listM22873I.iterator();
            while (it.hasNext()) {
                size += it.next().size();
            }
            long j10 = this.f19331W;
            if (j10 != 0 && size > j10) {
                C5555r1.m25289a("Recorder", String.format("Initial data exceeds file size limit %d > %d", Long.valueOf(size), Long.valueOf(this.f19331W)));
                m22884W(jVar, 2, null);
                interfaceC7816i.close();
                return;
            }
            int i10 = 3;
            try {
                AbstractC4827s abstractC4827s = (AbstractC4827s) m22875K(this.f19315G);
                MediaMuxer mediaMuxerM22940I = jVar.m22940I(abstractC4827s.mo22704c() == -1 ? m22860z0(this.f19374x, AbstractC4827s.m22969g(f19303u0.mo22704c())) : AbstractC4827s.m22969g(abstractC4827s.mo22704c()), new InterfaceC12772a() { // from class: f1.b0
                    @Override // p549x2.InterfaceC12772a
                    public final void accept(Object obj) {
                        this.f19127a.f19322N = (Uri) obj;
                    }
                });
                C5572v2.h hVar = this.f19373w;
                if (hVar != null) {
                    m22900n0(hVar);
                    mediaMuxerM22940I.setOrientationHint(hVar.mo25238b());
                }
                Location locationM22977c = jVar.mo22729p().m22977c();
                if (locationM22977c != null) {
                    try {
                        Pair<Double, Double> pairM37099a = C9075a.m37099a(locationM22977c.getLatitude(), locationM22977c.getLongitude());
                        mediaMuxerM22940I.setLocation((float) ((Double) pairM37099a.first).doubleValue(), (float) ((Double) pairM37099a.second).doubleValue());
                    } catch (IllegalArgumentException e10) {
                        mediaMuxerM22940I.release();
                        m22884W(jVar, 5, e10);
                        interfaceC7816i.close();
                        return;
                    }
                }
                this.f19309A = Integer.valueOf(mediaMuxerM22940I.addTrack(this.f19318J.mo32162a()));
                if (m22878O()) {
                    this.f19376z = Integer.valueOf(mediaMuxerM22940I.addTrack(this.f19320L.mo32162a()));
                }
                try {
                    mediaMuxerM22940I.start();
                    this.f19314F = mediaMuxerM22940I;
                    m22871G0(interfaceC7816i, jVar);
                    Iterator<InterfaceC7816i> it2 = listM22873I.iterator();
                    while (it2.hasNext()) {
                        m22869F0(it2.next(), jVar);
                    }
                    interfaceC7816i.close();
                } catch (IllegalStateException e11) {
                    if (((InterfaceC6079f) C12778g.m48587g(this.f19362n0)).mo26596a() >= this.f19357l) {
                        i10 = 1;
                    }
                    m22884W(jVar, i10, e11);
                    interfaceC7816i.close();
                }
            } catch (IOException e12) {
                if (!C8583e.m35299e(e12)) {
                    i10 = 5;
                }
                m22884W(jVar, i10, e12);
                interfaceC7816i.close();
            }
        } catch (Throwable th2) {
            if (interfaceC7816i != null) {
                try {
                    interfaceC7816i.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final void m22905s0(j jVar) {
        AbstractC4827s abstractC4827s = (AbstractC4827s) m22875K(this.f19315G);
        AbstractC7405e abstractC7405eM30940c = C7402b.m30940c(abstractC4827s, this.f19374x);
        EnumC8444a4 enumC8444a4 = EnumC8444a4.UPTIME;
        AbstractC7839p1 abstractC7839p1 = (AbstractC7839p1) C12778g.m48587g(this.f19352i0);
        AbstractC6378a abstractC6378aM30941d = C7402b.m30941d(abstractC7405eM30940c, abstractC4827s.mo22703b(), abstractC7839p1.mo32143f() != abstractC7839p1.mo32146i() ? new Rational(abstractC7839p1.mo32143f(), abstractC7839p1.mo32146i()) : null);
        if (this.f19316H != null) {
            m22893f0();
        }
        C6396n c6396nM22906t0 = m22906t0(jVar, abstractC6378aM30941d);
        this.f19316H = c6396nM22906t0;
        C5555r1.m25289a("Recorder", String.format("Set up new audio source: 0x%x", Integer.valueOf(c6396nM22906t0.hashCode())));
        InterfaceC7825l interfaceC7825lMo22726a = this.f19347g.mo22726a(this.f19341d, C7402b.m30939b(abstractC7405eM30940c, enumC8444a4, abstractC6378aM30941d, abstractC4827s.mo22703b()), ((C5572v2) C12778g.m48587g(this.f19310B)).m25384r());
        this.f19319K = interfaceC7825lMo22726a;
        InterfaceC7825l.b bVarMo32225b = interfaceC7825lMo22726a.mo32225b();
        if (!(bVarMo32225b instanceof InterfaceC7825l.a)) {
            throw new AssertionError("The EncoderInput of audio isn't a ByteBufferInput.");
        }
        this.f19316H.m27447B((InterfaceC7825l.a) bVarMo32225b);
    }

    /* JADX INFO: renamed from: t0 */
    public final C6396n m22906t0(j jVar, AbstractC6378a abstractC6378a) {
        return jVar.m22939E(abstractC6378a, f19307y0);
    }

    /* JADX INFO: renamed from: u0 */
    public C4787e1 m22907u0(C4839w c4839w) {
        long j10;
        j jVar;
        int i10;
        j jVar2;
        C12778g.m48588h(c4839w, "The given PendingRecording cannot be null.");
        synchronized (this.f19351i) {
            try {
                j10 = this.f19369s + 1;
                this.f19369s = j10;
                jVar = null;
                i10 = 0;
                switch (this.f19361n) {
                    case CONFIGURING:
                    case IDLING:
                    case STOPPING:
                    case RESETTING:
                    case ERROR:
                        l lVar = this.f19361n;
                        l lVar2 = l.IDLING;
                        if (lVar == lVar2) {
                            C12778g.m48590j(this.f19367q == null && this.f19368r == null, "Expected recorder to be idle but a recording is either pending or in progress.");
                        }
                        try {
                            j jVarM22937m = j.m22937m(c4839w, j10);
                            jVarM22937m.m22947w(c4839w.getApplicationContext());
                            this.f19368r = jVarM22937m;
                            l lVar3 = this.f19361n;
                            if (lVar3 == lVar2) {
                                m22902p0(l.PENDING_RECORDING);
                                this.f19343e.execute(new Runnable() { // from class: f1.l0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f19226a.m22862B0();
                                    }
                                });
                            } else if (lVar3 == l.ERROR) {
                                m22902p0(l.PENDING_RECORDING);
                                this.f19343e.execute(new Runnable() { // from class: f1.m0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C4825r0.m22844l(this.f19232a);
                                    }
                                });
                            } else {
                                m22902p0(l.PENDING_RECORDING);
                            }
                            e = null;
                        } catch (IOException e10) {
                            e = e10;
                            i10 = 5;
                        }
                        break;
                    case PENDING_RECORDING:
                    case PENDING_PAUSED:
                        jVar2 = (j) C12778g.m48587g(this.f19368r);
                        jVar = jVar2;
                        e = null;
                        break;
                    case RECORDING:
                    case PAUSED:
                        jVar2 = this.f19367q;
                        jVar = jVar2;
                        e = null;
                        break;
                    default:
                        e = null;
                        break;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (jVar != null) {
            throw new IllegalStateException("A recording is already in progress. Previous recordings must be stopped before a new recording can be started.");
        }
        if (i10 == 0) {
            return C4787e1.m22684b(c4839w, j10);
        }
        C5555r1.m25291c("Recorder", "Recording was started when the Recorder had encountered error " + e);
        m22872H(j.m22937m(c4839w, j10), i10, e);
        return C4787e1.m22683a(c4839w, j10);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0137  */
    /* JADX WARN: Code duplicated, block: B:54:0x013a  */
    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: v0 */
    public final void m22908v0(j jVar) {
        h hVar;
        if (this.f19370t != null) {
            throw new AssertionError("Attempted to start a new recording while another was in progress.");
        }
        this.f19370t = jVar;
        InterfaceC6079f interfaceC6079fMo22733a = this.f19349h.mo22733a(jVar.mo22729p());
        this.f19362n0 = interfaceC6079fMo22733a;
        long jMo26596a = interfaceC6079fMo22733a.mo26596a();
        C5555r1.m25289a("Recorder", "availableBytes = " + C8583e.m35295a(jMo26596a));
        long j10 = this.f19357l;
        if (jMo26596a < j10) {
            m22870G(3, new IOException(String.format("Insufficient storage space. The available storage (%d bytes) is below the required threshold of %d bytes.", Long.valueOf(jMo26596a), Long.valueOf(this.f19357l))));
            return;
        }
        this.f19364o0 = jMo26596a - j10;
        if (jVar.mo22729p().m22976b() > 0) {
            this.f19331W = Math.round(jVar.mo22729p().m22976b() * 0.95d);
            C5555r1.m25289a("Recorder", "File size limit in bytes: " + this.f19331W);
        } else {
            this.f19331W = 0L;
        }
        if (jVar.mo22729p().m22975a() > 0) {
            this.f19332X = TimeUnit.MILLISECONDS.toNanos(jVar.mo22729p().m22975a());
            C5555r1.m25289a("Recorder", "Duration limit in nanoseconds: " + this.f19332X);
        } else {
            this.f19332X = 0L;
        }
        int iOrdinal = this.f19321M.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                m22899m0(jVar.mo22731u() ? h.ENABLED : h.DISABLED);
            } else if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5) {
                throw new AssertionError("Incorrectly invoke startInternal in audio state " + this.f19321M);
            }
        } else if (jVar.mo22731u()) {
            if (!m22879P()) {
                throw new AssertionError("The Recorder doesn't support recording with audio");
            }
            try {
                if (!this.f19370t.mo22732z() || this.f19319K == null) {
                    m22905s0(jVar);
                }
                m22899m0(h.ENABLED);
            } catch (C6397o e10) {
                e = e10;
                C5555r1.m25292d("Recorder", "Unable to create audio resource with error: ", e);
                if (e instanceof C7824k1) {
                    hVar = h.ERROR_ENCODER;
                } else {
                    hVar = h.ERROR_SOURCE;
                }
                m22899m0(hVar);
                this.f19340c0 = e;
            } catch (C7824k1 e11) {
                e = e11;
                C5555r1.m25292d("Recorder", "Unable to create audio resource with error: ", e);
                if (e instanceof C7824k1) {
                    hVar = h.ERROR_ENCODER;
                } else {
                    hVar = h.ERROR_SOURCE;
                }
                m22899m0(hVar);
                this.f19340c0 = e;
            }
        }
        m22863C0(jVar, false);
        if (m22878O()) {
            this.f19316H.m27449D(jVar.m22948y());
            this.f19319K.start();
        }
        this.f19317I.start();
        j jVar2 = this.f19370t;
        jVar2.m22942L(AbstractC4777b2.m22653f(jVar2.mo22729p(), m22874J()));
    }

    /* JADX INFO: renamed from: w0 */
    public final void m22909w0(j jVar, boolean z10) {
        m22908v0(jVar);
        if (z10) {
            m22890c0(jVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0088  */
    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: x0 */
    public void m22910x0(C4787e1 c4787e1, int i10, Throwable th2) throws Throwable {
        Throwable th3;
        final int i11;
        final Throwable th4;
        synchronized (this.f19351i) {
            try {
                try {
                    if (!m22838R(c4787e1, this.f19368r)) {
                        try {
                            if (!m22838R(c4787e1, this.f19367q)) {
                                C5555r1.m25289a("Recorder", "stop() called on a recording that is no longer active: " + c4787e1.m22685c());
                                return;
                            }
                        } catch (Throwable th5) {
                            th3 = th5;
                            throw th3;
                        }
                    }
                    j jVar = null;
                    switch (this.f19361n) {
                        case CONFIGURING:
                        case IDLING:
                            throw new IllegalStateException("Calling stop() while idling or initializing is invalid.");
                        case PENDING_RECORDING:
                        case PENDING_PAUSED:
                            i11 = i10;
                            th4 = th2;
                            C12778g.m48589i(m22838R(c4787e1, this.f19368r));
                            j jVar2 = this.f19368r;
                            this.f19368r = null;
                            m22897j0();
                            jVar = jVar2;
                            if (jVar != null) {
                                if (i11 == 10) {
                                    C5555r1.m25291c("Recorder", "Recording was stopped due to recording being garbage collected before any valid data has been produced.");
                                }
                                m22872H(jVar, 8, new RuntimeException("Recording was stopped before any data could be produced.", th4));
                                return;
                            }
                            return;
                        case RECORDING:
                        case PAUSED:
                            m22902p0(l.STOPPING);
                            final long micros = TimeUnit.NANOSECONDS.toMicros(System.nanoTime());
                            final j jVar3 = this.f19367q;
                            i11 = i10;
                            th4 = th2;
                            this.f19343e.execute(new Runnable() { // from class: f1.c0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f19146a.m22911y0(jVar3, micros, i11, th4);
                                }
                            });
                            if (jVar != null) {
                                if (i11 == 10) {
                                    C5555r1.m25291c("Recorder", "Recording was stopped due to recording being garbage collected before any valid data has been produced.");
                                }
                                m22872H(jVar, 8, new RuntimeException("Recording was stopped before any data could be produced.", th4));
                                return;
                            }
                            return;
                        case STOPPING:
                        case RESETTING:
                            C12778g.m48589i(m22838R(c4787e1, this.f19367q));
                        default:
                            i11 = i10;
                            th4 = th2;
                            if (jVar != null) {
                                if (i11 == 10) {
                                    C5555r1.m25291c("Recorder", "Recording was stopped due to recording being garbage collected before any valid data has been produced.");
                                }
                                m22872H(jVar, 8, new RuntimeException("Recording was stopped before any data could be produced.", th4));
                                return;
                            }
                            return;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    th3 = th;
                    throw th3;
                }
            } catch (Throwable th7) {
                th = th7;
                th3 = th;
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: y0 */
    public void m22911y0(j jVar, long j10, int i10, Throwable th2) {
        if (this.f19370t != jVar || this.f19371u) {
            return;
        }
        this.f19371u = true;
        this.f19333Y = i10;
        this.f19334Z = th2;
        if (m22878O()) {
            m22864D();
            this.f19319K.mo32229d(j10);
        }
        InterfaceC7816i interfaceC7816i = this.f19336a0;
        if (interfaceC7816i != null) {
            interfaceC7816i.close();
            this.f19336a0 = null;
        }
        if (this.f19344e0 != InterfaceC4773a2.a.ACTIVE_NON_STREAMING) {
            final InterfaceC7825l interfaceC7825l = this.f19317I;
            this.f19346f0 = m22845l0(new Runnable() { // from class: f1.q0
                @Override // java.lang.Runnable
                public final void run() {
                    C4825r0.m22841i(interfaceC7825l);
                }
            }, this.f19343e, 1000L, TimeUnit.MILLISECONDS);
        } else {
            m22839T(this.f19317I);
        }
        this.f19317I.mo32229d(j10);
    }
}
