package p118f1;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.media.MediaCodec;
import android.os.SystemClock;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import androidx.camera.video.internal.compat.quirk.HdrRepeatingRequestFailureQuirk;
import androidx.camera.video.internal.compat.quirk.SizeCannotEncodeVideoQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import p002a1.C0054c;
import p118f1.InterfaceC4773a2;
import p144g0.AbstractC5576w2;
import p144g0.C5526k0;
import p144g0.C5542o0;
import p144g0.C5555r1;
import p144g0.C5572v2;
import p144g0.InterfaceC5561t;
import p145g1.C5589a;
import p160h1.AbstractC6082i;
import p234k1.C6944c;
import p260l1.C7413m;
import p283m1.C7830m1;
import p283m1.C7851t1;
import p283m1.InterfaceC7845r1;
import p297n0.AbstractC8548t3;
import p297n0.AbstractC8549u;
import p297n0.AbstractC8551u1;
import p297n0.C8455c3;
import p297n0.C8523o3;
import p297n0.C8567x2;
import p297n0.EnumC8444a4;
import p297n0.EnumC8553u3;
import p297n0.InterfaceC8442a2;
import p297n0.InterfaceC8443a3;
import p297n0.InterfaceC8464e0;
import p297n0.InterfaceC8484h2;
import p297n0.InterfaceC8490i2;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8498j4;
import p297n0.InterfaceC8505l0;
import p297n0.InterfaceC8516n1;
import p297n0.InterfaceC8520o0;
import p297n0.InterfaceC8525p0;
import p297n0.InterfaceC8562w2;
import p298n1.C8580b;
import p321o1.C9081g;
import p353p0.C9819a0;
import p353p0.C9844z;
import p372q0.C10212c;
import p404r0.C10577n;
import p404r0.InterfaceC10566c;
import p433s0.InterfaceC10869q;
import p518w0.C12393d;
import p547x0.C12743n0;
import p547x0.C12754t;
import p547x0.C12759v0;
import p549x2.C12778g;
import p579y1.C13018c;
import p608z0.AbstractC13637f;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: f1.p1 */
/* JADX INFO: loaded from: classes.dex */
public final class C4820p1<T extends InterfaceC4773a2> extends AbstractC5576w2 {

    /* JADX INFO: renamed from: H */
    public static final e f19258H = new e();

    /* JADX INFO: renamed from: A */
    public Rect f19259A;

    /* JADX INFO: renamed from: B */
    public int f19260B;

    /* JADX INFO: renamed from: C */
    public boolean f19261C;

    /* JADX INFO: renamed from: D */
    public f f19262D;

    /* JADX INFO: renamed from: E */
    public C8523o3.c f19263E;

    /* JADX INFO: renamed from: F */
    public Map<C4842x, List<Size>> f19264F;

    /* JADX INFO: renamed from: G */
    public final InterfaceC8443a3.a<AbstractC4793g1> f19265G;

    /* JADX INFO: renamed from: s */
    public AbstractC8551u1 f19266s;

    /* JADX INFO: renamed from: t */
    public C12743n0 f19267t;

    /* JADX INFO: renamed from: u */
    public AbstractC4793g1 f19268u;

    /* JADX INFO: renamed from: v */
    public C8523o3.b f19269v;

    /* JADX INFO: renamed from: w */
    public InterfaceFutureC10017x<Void> f19270w;

    /* JADX INFO: renamed from: x */
    public C5572v2 f19271x;

    /* JADX INFO: renamed from: y */
    public InterfaceC4773a2.a f19272y;

    /* JADX INFO: renamed from: z */
    public C12759v0 f19273z;

    /* JADX INFO: renamed from: f1.p1$a */
    public class a implements InterfaceC8443a3.a<AbstractC4793g1> {
        public a() {
        }

        @Override // p297n0.InterfaceC8443a3.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo1613a(AbstractC4793g1 abstractC4793g1) {
            if (abstractC4793g1 == null) {
                throw new IllegalArgumentException("StreamInfo can't be null");
            }
            if (C4820p1.this.f19272y == InterfaceC4773a2.a.INACTIVE) {
                return;
            }
            C5555r1.m25289a("VideoCapture", "Stream info update: old: " + C4820p1.this.f19268u + " new: " + abstractC4793g1);
            C4820p1 c4820p1 = C4820p1.this;
            AbstractC4793g1 abstractC4793g2 = c4820p1.f19268u;
            c4820p1.f19268u = abstractC4793g1;
            AbstractC8548t3 abstractC8548t3 = (AbstractC8548t3) C12778g.m48587g(c4820p1.m25430g());
            if (C4820p1.this.m22791T0(abstractC4793g2.mo22714a(), abstractC4793g1.mo22714a()) || C4820p1.this.m22800k1(abstractC4793g2, abstractC4793g1)) {
                C4820p1.this.m22793V0();
                return;
            }
            if ((abstractC4793g2.mo22714a() != -1 && abstractC4793g1.mo22714a() == -1) || (abstractC4793g2.mo22714a() == -1 && abstractC4793g1.mo22714a() != -1)) {
                C4820p1 c4820p2 = C4820p1.this;
                c4820p2.m22804z0(c4820p2.f19269v, abstractC4793g1, abstractC8548t3);
                C4820p1 c4820p3 = C4820p1.this;
                c4820p3.m25425d0(C5542o0.m25279a(new Object[]{c4820p3.f19269v.m35045p()}));
                C4820p1.this.m25413L();
                return;
            }
            if (abstractC4793g2.mo22716c() != abstractC4793g1.mo22716c()) {
                C4820p1 c4820p4 = C4820p1.this;
                c4820p4.m22804z0(c4820p4.f19269v, abstractC4793g1, abstractC8548t3);
                C4820p1 c4820p5 = C4820p1.this;
                c4820p5.m25425d0(C5542o0.m25279a(new Object[]{c4820p5.f19269v.m35045p()}));
                C4820p1.this.m25415N();
            }
        }

        @Override // p297n0.InterfaceC8443a3.a
        public void onError(Throwable th2) {
            C5555r1.m25301m("VideoCapture", "Receive onError from StreamState observer", th2);
        }
    }

    /* JADX INFO: renamed from: f1.p1$b */
    public class b extends AbstractC8549u {

        /* JADX INFO: renamed from: a */
        public boolean f19275a = true;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AtomicBoolean f19276b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C13018c.a f19277c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C8523o3.b f19278d;

        public b(AtomicBoolean atomicBoolean, C13018c.a aVar, C8523o3.b bVar) {
            this.f19276b = atomicBoolean;
            this.f19277c = aVar;
            this.f19278d = bVar;
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ void m22806e(b bVar, C8523o3.b bVar2) {
            bVar.getClass();
            bVar2.m35048t(bVar);
        }

        @Override // p297n0.AbstractC8549u
        /* JADX INFO: renamed from: b */
        public void mo1467b(int i10, InterfaceC8464e0 interfaceC8464e0) {
            Object objM35278d;
            super.mo1467b(i10, interfaceC8464e0);
            if (this.f19275a) {
                this.f19275a = false;
                C5555r1.m25289a("VideoCapture", "cameraCaptureResult timestampNs = " + interfaceC8464e0.getTimestamp() + ", current system uptimeMs = " + SystemClock.uptimeMillis() + ", current system realtimeMs = " + SystemClock.elapsedRealtime());
            }
            if (this.f19276b.get() || (objM35278d = interfaceC8464e0.mo6187c().m35278d("androidx.camera.video.VideoCapture.streamUpdate")) == null || ((Integer) objM35278d).intValue() != this.f19277c.hashCode() || !this.f19277c.m49680c(null) || this.f19276b.getAndSet(true)) {
                return;
            }
            ScheduledExecutorService scheduledExecutorServiceM40918e = C10212c.m40918e();
            final C8523o3.b bVar = this.f19278d;
            scheduledExecutorServiceM40918e.execute(new Runnable() { // from class: f1.q1
                @Override // java.lang.Runnable
                public final void run() {
                    C4820p1.b.m22806e(this.f19294a, bVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: f1.p1$c */
    public class c implements InterfaceC10566c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceFutureC10017x f19280a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f19281b;

        public c(InterfaceFutureC10017x interfaceFutureC10017x, boolean z10) {
            this.f19280a = interfaceFutureC10017x;
            this.f19281b = z10;
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            InterfaceFutureC10017x<Void> interfaceFutureC10017x = this.f19280a;
            C4820p1 c4820p1 = C4820p1.this;
            if (interfaceFutureC10017x != c4820p1.f19270w || c4820p1.f19272y == InterfaceC4773a2.a.INACTIVE) {
                return;
            }
            c4820p1.m22796b1(this.f19281b ? InterfaceC4773a2.a.ACTIVE_STREAMING : InterfaceC4773a2.a.ACTIVE_NON_STREAMING);
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            if (th2 instanceof CancellationException) {
                return;
            }
            C5555r1.m25292d("VideoCapture", "Surface update completed with unexpected exception", th2);
        }
    }

    /* JADX INFO: renamed from: f1.p1$d */
    public static final class d<T extends InterfaceC4773a2> implements InterfaceC8492i4.b<C4820p1<T>, C5589a<T>, d<T>>, InterfaceC8490i2.a<d<T>> {

        /* JADX INFO: renamed from: a */
        public final C8567x2 f19283a;

        public d(T t8) {
            this(m22808g(t8));
        }

        /* JADX INFO: renamed from: g */
        public static <T extends InterfaceC4773a2> C8567x2 m22808g(T t8) {
            C8567x2 c8567x2M35219k0 = C8567x2.m35219k0();
            c8567x2M35219k0.mo35187G(C5589a.f21885Q, t8);
            return c8567x2M35219k0;
        }

        /* JADX INFO: renamed from: h */
        public static d<? extends InterfaceC4773a2> m22809h(InterfaceC8516n1 interfaceC8516n1) {
            return new d<>(C8567x2.m35220l0(interfaceC8516n1));
        }

        @Override // p144g0.InterfaceC5530l0
        /* JADX INFO: renamed from: a */
        public InterfaceC8562w2 mo6136a() {
            return this.f19283a;
        }

        /* JADX INFO: renamed from: f */
        public C4820p1<T> m22813f() {
            return new C4820p1<>(mo6140e());
        }

        @Override // p297n0.InterfaceC8492i4.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public C5589a<T> mo6140e() {
            return new C5589a<>(C8455c3.m34736j0(this.f19283a));
        }

        /* JADX INFO: renamed from: j */
        public d<T> m22815j(InterfaceC8498j4.b bVar) {
            mo6136a().mo35187G(InterfaceC8492i4.f32464G, bVar);
            return this;
        }

        /* JADX INFO: renamed from: k */
        public d<T> m22816k(C5526k0 c5526k0) {
            mo6136a().mo35187G(InterfaceC8484h2.f32427l, c5526k0);
            return this;
        }

        /* JADX INFO: renamed from: l */
        public d<T> m22817l(int i10) {
            mo6136a().mo35187G(InterfaceC8490i2.f32447p, Integer.valueOf(i10));
            return this;
        }

        @Override // p297n0.InterfaceC8490i2.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public d<T> mo22810b(C0054c c0054c) {
            mo6136a().mo35187G(InterfaceC8490i2.f32452u, c0054c);
            return this;
        }

        /* JADX INFO: renamed from: n */
        public d<T> m22819n(EnumC8553u3 enumC8553u3) {
            mo6136a().mo35187G(InterfaceC8492i4.f32468K, enumC8553u3);
            return this;
        }

        /* JADX INFO: renamed from: o */
        public d<T> m22820o(int i10) {
            mo6136a().mo35187G(InterfaceC8492i4.f32458A, Integer.valueOf(i10));
            return this;
        }

        /* JADX INFO: renamed from: p */
        public d<T> m22821p(Class<C4820p1<T>> cls) {
            mo6136a().mo35187G(InterfaceC10869q.f40280N, cls);
            if (mo6136a().mo34744h(InterfaceC10869q.f40279M, null) == null) {
                m22823r(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        /* JADX INFO: renamed from: q */
        public d<T> m22822q(Range<Integer> range) {
            mo6136a().mo35187G(InterfaceC8492i4.f32460C, range);
            return this;
        }

        /* JADX INFO: renamed from: r */
        public d<T> m22823r(String str) {
            mo6136a().mo35187G(InterfaceC10869q.f40279M, str);
            return this;
        }

        @Override // p297n0.InterfaceC8490i2.a
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public d<T> mo22812d(Size size) {
            throw new UnsupportedOperationException("setTargetResolution is not supported.");
        }

        @Override // p297n0.InterfaceC8490i2.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public d<T> mo22811c(int i10) {
            mo6136a().mo35187G(InterfaceC8490i2.f32445n, Integer.valueOf(i10));
            return this;
        }

        /* JADX INFO: renamed from: u */
        public d<T> m22826u(InterfaceC7845r1.a aVar) {
            mo6136a().mo35187G(C5589a.f21886R, aVar);
            return this;
        }

        public d(C8567x2 c8567x2) {
            this.f19283a = c8567x2;
            if (!c8567x2.mo34737a(C5589a.f21885Q)) {
                throw new IllegalArgumentException("VideoOutput is required");
            }
            Class cls = (Class) c8567x2.mo34744h(InterfaceC10869q.f40280N, null);
            if (cls == null || cls.equals(C4820p1.class)) {
                m22815j(InterfaceC8498j4.b.VIDEO_CAPTURE);
                m22821p(C4820p1.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* JADX INFO: renamed from: f1.p1$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public static final EnumC8553u3 f19284a;

        /* JADX INFO: renamed from: b */
        public static final InterfaceC4773a2 f19285b;

        /* JADX INFO: renamed from: c */
        public static final C5589a<?> f19286c;

        /* JADX INFO: renamed from: d */
        public static final InterfaceC7845r1.a f19287d;

        /* JADX INFO: renamed from: e */
        public static final Range<Integer> f19288e;

        /* JADX INFO: renamed from: f */
        public static final Range<Integer> f19289f;

        /* JADX INFO: renamed from: g */
        public static final C5526k0 f19290g;

        static {
            EnumC8553u3 enumC8553u3 = EnumC8553u3.VIDEO_RECORD;
            f19284a = enumC8553u3;
            InterfaceC4773a2 interfaceC4773a2 = new InterfaceC4773a2() { // from class: f1.r1
                @Override // p118f1.InterfaceC4773a2
                /* JADX INFO: renamed from: a */
                public final void mo22636a(C5572v2 c5572v2) {
                    c5572v2.m25392z();
                }
            };
            f19285b = interfaceC4773a2;
            InterfaceC7845r1.a aVar = C7851t1.f29748d;
            f19287d = aVar;
            f19288e = new Range<>(30, 30);
            f19289f = new Range<>(120, 120);
            C5526k0 c5526k0 = C5526k0.f21669d;
            f19290g = c5526k0;
            f19286c = new d(interfaceC4773a2).m22820o(5).m22819n(enumC8553u3).m22826u(aVar).m22816k(c5526k0).mo6140e();
        }

        /* JADX INFO: renamed from: a */
        public C5589a<?> m22827a() {
            return f19286c;
        }
    }

    /* JADX INFO: renamed from: f1.p1$f */
    public static class f implements InterfaceC8443a3.a<Boolean> {

        /* JADX INFO: renamed from: a */
        public InterfaceC8505l0 f19291a;

        /* JADX INFO: renamed from: b */
        public boolean f19292b = false;

        public f(InterfaceC8505l0 interfaceC8505l0) {
            this.f19291a = interfaceC8505l0;
        }

        /* JADX INFO: renamed from: b */
        public void m22828b() {
            C12778g.m48590j(C9844z.m39375d(), "SourceStreamRequirementObserver can be closed from main thread only");
            C5555r1.m25289a("VideoCapture", "SourceStreamRequirementObserver#close: mIsSourceStreamRequired = " + this.f19292b);
            if (this.f19291a == null) {
                C5555r1.m25289a("VideoCapture", "SourceStreamRequirementObserver#close: Already closed!");
            } else {
                m22830d(false);
                this.f19291a = null;
            }
        }

        @Override // p297n0.InterfaceC8443a3.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo1613a(Boolean bool) {
            C12778g.m48590j(C9844z.m39375d(), "SourceStreamRequirementObserver can be updated from main thread only");
            m22830d(Boolean.TRUE.equals(bool));
        }

        /* JADX INFO: renamed from: d */
        public final void m22830d(boolean z10) {
            if (this.f19292b == z10) {
                return;
            }
            this.f19292b = z10;
            InterfaceC8505l0 interfaceC8505l0 = this.f19291a;
            if (interfaceC8505l0 == null) {
                C5555r1.m25289a("VideoCapture", "SourceStreamRequirementObserver#isSourceStreamRequired: Received new data despite being closed already");
            } else if (z10) {
                interfaceC8505l0.mo34730k();
            } else {
                interfaceC8505l0.mo34726d();
            }
        }

        @Override // p297n0.InterfaceC8443a3.a
        public void onError(Throwable th2) {
            C5555r1.m25301m("VideoCapture", "SourceStreamRequirementObserver#onError", th2);
        }
    }

    public C4820p1(C5589a<T> c5589a) {
        super(c5589a);
        this.f19268u = AbstractC4793g1.f19193a;
        this.f19269v = new C8523o3.b();
        this.f19270w = null;
        this.f19272y = InterfaceC4773a2.a.INACTIVE;
        this.f19261C = false;
        this.f19264F = Collections.EMPTY_MAP;
        this.f19265G = new a();
    }

    /* JADX INFO: renamed from: B0 */
    private void m22745B0() {
        C9844z.m39373b();
        C8523o3.c cVar = this.f19263E;
        if (cVar != null) {
            cVar.m35055b();
            this.f19263E = null;
        }
        AbstractC8551u1 abstractC8551u1 = this.f19266s;
        if (abstractC8551u1 != null) {
            abstractC8551u1.mo35144d();
            this.f19266s = null;
        }
        C12759v0 c12759v0 = this.f19273z;
        if (c12759v0 != null) {
            c12759v0.m48522f();
            this.f19273z = null;
        }
        C12743n0 c12743n0 = this.f19267t;
        if (c12743n0 != null) {
            c12743n0.m48463i();
            this.f19267t = null;
        }
        this.f19259A = null;
        this.f19271x = null;
        this.f19268u = AbstractC4793g1.f19193a;
        this.f19260B = 0;
        this.f19261C = false;
    }

    /* JADX INFO: renamed from: F0 */
    public static <T> T m22746F0(InterfaceC8443a3<T> interfaceC8443a3, T t8) {
        InterfaceFutureC10017x<T> interfaceFutureC10017xMo32253b = interfaceC8443a3.mo32253b();
        if (!interfaceFutureC10017xMo32253b.isDone()) {
            return t8;
        }
        try {
            return interfaceFutureC10017xMo32253b.get();
        } catch (InterruptedException | ExecutionException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: G0 */
    public static LinkedHashMap<C4842x, List<Size>> m22747G0(InterfaceC7845r1.a aVar, AbstractC4827s abstractC4827s, C5526k0 c5526k0, InterfaceC4796h1 interfaceC4796h1, LinkedHashMap<C4842x, List<Size>> linkedHashMap, Map<C4842x, Size> map) {
        AbstractC6082i abstractC6082iMo22675b;
        InterfaceC7845r1 interfaceC7845r1M22748H0;
        if (linkedHashMap.isEmpty()) {
            return new LinkedHashMap<>();
        }
        LinkedHashMap<C4842x, List<Size>> linkedHashMap2 = new LinkedHashMap<>();
        for (Map.Entry<C4842x, List<Size>> entry : linkedHashMap.entrySet()) {
            ArrayList arrayList = new ArrayList(entry.getValue());
            Iterator<Size> it = arrayList.iterator();
            while (it.hasNext()) {
                Size next = it.next();
                if (!map.containsValue(next) && (abstractC6082iMo22675b = interfaceC4796h1.mo22675b(next, c5526k0)) != null && (interfaceC7845r1M22748H0 = m22748H0(aVar, abstractC6082iMo22675b, c5526k0, abstractC4827s)) != null && !interfaceC7845r1M22748H0.m32299e(next.getWidth(), next.getHeight())) {
                    it.remove();
                }
            }
            if (!arrayList.isEmpty()) {
                linkedHashMap2.put(entry.getKey(), arrayList);
            }
        }
        return linkedHashMap2;
    }

    /* JADX INFO: renamed from: H0 */
    public static InterfaceC7845r1 m22748H0(InterfaceC7845r1.a aVar, AbstractC6082i abstractC6082i, C5526k0 c5526k0, AbstractC4827s abstractC4827s) {
        InterfaceC7845r1 interfaceC7845r1M22751Y0;
        int iM47850b;
        if (c5526k0.m25247e()) {
            return m22751Y0(aVar, abstractC6082i, abstractC4827s, c5526k0);
        }
        InterfaceC7845r1 interfaceC7845r1 = null;
        int i10 = Integer.MIN_VALUE;
        for (InterfaceC8442a2.c cVar : abstractC6082i.mo26570b()) {
            if (C8580b.m35288f(cVar, c5526k0) && (interfaceC7845r1M22751Y0 = m22751Y0(aVar, abstractC6082i, abstractC4827s, new C5526k0(C8580b.m35290h(cVar.mo34707g()), C8580b.m35289g(cVar.mo34702b())))) != null && (iM47850b = C12393d.m47850b(((Integer) interfaceC7845r1M22751Y0.mo32295i().getUpper()).intValue(), ((Integer) interfaceC7845r1M22751Y0.mo32296j().getUpper()).intValue())) > i10) {
                interfaceC7845r1 = interfaceC7845r1M22751Y0;
                i10 = iM47850b;
            }
        }
        return interfaceC7845r1;
    }

    /* JADX INFO: renamed from: W0 */
    public static Range<Integer> m22749W0(AbstractC8548t3 abstractC8548t3) {
        Range<Integer> rangeMo35106c = abstractC8548t3.mo35106c();
        if (Objects.equals(rangeMo35106c, AbstractC8548t3.f32666a)) {
            return abstractC8548t3.mo35110g() == 1 ? e.f19289f : e.f19288e;
        }
        return rangeMo35106c;
    }

    /* JADX INFO: renamed from: X0 */
    public static EnumC8444a4 m22750X0(InterfaceC8525p0 interfaceC8525p0, C12759v0 c12759v0) {
        return (c12759v0 == null && interfaceC8525p0.mo6153q()) ? EnumC8444a4.UPTIME : interfaceC8525p0.mo6150k().mo34770t();
    }

    /* JADX INFO: renamed from: Y0 */
    public static InterfaceC7845r1 m22751Y0(InterfaceC7845r1.a aVar, AbstractC6082i abstractC6082i, AbstractC4827s abstractC4827s, C5526k0 c5526k0) {
        InterfaceC7845r1 interfaceC7845r1Mo32300a = aVar.mo32300a(C7413m.m30974e(abstractC4827s, c5526k0, abstractC6082i).mo30955a());
        if (interfaceC7845r1Mo32300a != null) {
            return C9081g.m37123l(interfaceC7845r1Mo32300a, abstractC6082i != null ? abstractC6082i.mo26574k().m34711k() : null);
        }
        C5555r1.m25300l("VideoCapture", "Can't find videoEncoderInfo");
        return null;
    }

    /* JADX INFO: renamed from: Z0 */
    private void m22752Z0() {
        InterfaceC8525p0 interfaceC8525p0M25432i = m25432i();
        C12743n0 c12743n0 = this.f19267t;
        if (interfaceC8525p0M25432i == null || c12743n0 == null) {
            return;
        }
        int iM22780I0 = m22780I0(interfaceC8525p0M25432i);
        this.f19260B = iM22780I0;
        c12743n0.m48480z(iM22780I0, m25428f());
    }

    /* JADX INFO: renamed from: f1 */
    public static boolean m22753f1(Rect rect, Size size) {
        return (size.getWidth() == rect.width() && size.getHeight() == rect.height()) ? false : true;
    }

    /* JADX INFO: renamed from: g1 */
    public static boolean m22755g1(InterfaceC8525p0 interfaceC8525p0, C5526k0 c5526k0) {
        HdrRepeatingRequestFailureQuirk hdrRepeatingRequestFailureQuirk = (HdrRepeatingRequestFailureQuirk) C6944c.m29107b(HdrRepeatingRequestFailureQuirk.class);
        return interfaceC8525p0.mo6153q() && hdrRepeatingRequestFailureQuirk != null && hdrRepeatingRequestFailureQuirk.m1544i(c5526k0);
    }

    /* JADX INFO: renamed from: h1 */
    public static <T extends InterfaceC4773a2> boolean m22757h1(InterfaceC8525p0 interfaceC8525p0, C5589a<T> c5589a) {
        return interfaceC8525p0.mo6153q() && c5589a.m25494j0();
    }

    /* JADX INFO: renamed from: i0 */
    public static /* synthetic */ int m22758i0(Rect rect, Size size, Size size2) {
        return (Math.abs(size.getWidth() - rect.width()) + Math.abs(size.getHeight() - rect.height())) - (Math.abs(size2.getWidth() - rect.width()) + Math.abs(size2.getHeight() - rect.height()));
    }

    /* JADX INFO: renamed from: i1 */
    public static boolean m22759i1(InterfaceC8525p0 interfaceC8525p0) {
        if (interfaceC8525p0.mo6153q()) {
            return SurfaceProcessingQuirk.m1506e(C6944c.m29108c()) || SurfaceProcessingQuirk.m1506e(interfaceC8525p0.mo6150k().mo34763l());
        }
        return false;
    }

    /* JADX INFO: renamed from: j0 */
    public static /* synthetic */ void m22760j0(C4820p1 c4820p1, AbstractC8551u1 abstractC8551u1) {
        if (abstractC8551u1 == c4820p1.f19266s) {
            c4820p1.m22745B0();
        }
    }

    /* JADX INFO: renamed from: j1 */
    private boolean m22761j1(InterfaceC8525p0 interfaceC8525p0) {
        return interfaceC8525p0.mo6153q() && m25409H(interfaceC8525p0);
    }

    /* JADX INFO: renamed from: l0 */
    public static /* synthetic */ void m22763l0(AtomicBoolean atomicBoolean, C8523o3.b bVar, AbstractC8549u abstractC8549u) {
        C12778g.m48590j(C9844z.m39375d(), "Surface update cancellation should only occur on main thread.");
        atomicBoolean.set(true);
        bVar.m35048t(abstractC8549u);
    }

    /* JADX INFO: renamed from: m0 */
    public static /* synthetic */ Object m22764m0(C4820p1 c4820p1, final C8523o3.b bVar, C13018c.a aVar) {
        c4820p1.getClass();
        bVar.m35044o("androidx.camera.video.VideoCapture.streamUpdate", Integer.valueOf(aVar.hashCode()));
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final b bVar2 = new b(atomicBoolean, aVar, bVar);
        aVar.m49678a(new Runnable() { // from class: f1.n1
            @Override // java.lang.Runnable
            public final void run() {
                C4820p1.m22763l0(atomicBoolean, bVar, bVar2);
            }
        }, C10212c.m40915b());
        bVar.m35039j(bVar2);
        return String.format("%s[0x%x]", "androidx.camera.video.VideoCapture.streamUpdate", Integer.valueOf(aVar.hashCode()));
    }

    /* JADX INFO: renamed from: m1 */
    public static <T extends InterfaceC4773a2> C4820p1<T> m22765m1(T t8) {
        return new d((InterfaceC4773a2) C12778g.m48587g(t8)).m22813f();
    }

    /* JADX INFO: renamed from: r0 */
    public static void m22770r0(Set<Size> set, int i10, int i11, Size size, InterfaceC7845r1 interfaceC7845r1) {
        if (i10 > size.getWidth() || i11 > size.getHeight()) {
            return;
        }
        try {
            set.add(new Size(i10, ((Integer) interfaceC7845r1.mo32294h(i10).clamp(Integer.valueOf(i11))).intValue()));
        } catch (IllegalArgumentException e10) {
            C5555r1.m25301m("VideoCapture", "No supportedHeights for width: " + i10, e10);
        }
        try {
            set.add(new Size(((Integer) interfaceC7845r1.mo32289b(i11).clamp(Integer.valueOf(i10))).intValue(), i11));
        } catch (IllegalArgumentException e11) {
            C5555r1.m25301m("VideoCapture", "No supportedWidths for height: " + i11, e11);
        }
    }

    /* JADX INFO: renamed from: s0 */
    public static Rect m22771s0(Rect rect, int i10, boolean z10, InterfaceC7845r1 interfaceC7845r1) {
        SizeCannotEncodeVideoQuirk sizeCannotEncodeVideoQuirk = (SizeCannotEncodeVideoQuirk) C6944c.m29107b(SizeCannotEncodeVideoQuirk.class);
        if (sizeCannotEncodeVideoQuirk == null) {
            return rect;
        }
        if (!z10) {
            i10 = 0;
        }
        return sizeCannotEncodeVideoQuirk.m1579g(rect, i10, interfaceC7845r1);
    }

    /* JADX INFO: renamed from: t0 */
    public static Rect m22772t0(final Rect rect, Size size, InterfaceC7845r1 interfaceC7845r1) {
        C5555r1.m25289a("VideoCapture", String.format("Adjust cropRect %s by width/height alignment %d/%d and supported widths %s / supported heights %s", C9819a0.m39251n(rect), Integer.valueOf(interfaceC7845r1.mo32292f()), Integer.valueOf(interfaceC7845r1.mo32290c()), interfaceC7845r1.mo32295i(), interfaceC7845r1.mo32296j()));
        if ((!interfaceC7845r1.mo32295i().contains(Integer.valueOf(rect.width())) || !interfaceC7845r1.mo32296j().contains(Integer.valueOf(rect.height()))) && interfaceC7845r1.mo32288a() && interfaceC7845r1.mo32296j().contains(Integer.valueOf(rect.width())) && interfaceC7845r1.mo32295i().contains(Integer.valueOf(rect.height()))) {
            interfaceC7845r1 = new C7830m1(interfaceC7845r1);
        }
        int iMo32292f = interfaceC7845r1.mo32292f();
        int iMo32290c = interfaceC7845r1.mo32290c();
        Range<Integer> rangeMo32295i = interfaceC7845r1.mo32295i();
        Range<Integer> rangeMo32296j = interfaceC7845r1.mo32296j();
        int iM22774x0 = m22774x0(rect.width(), iMo32292f, rangeMo32295i);
        int iM22775y0 = m22775y0(rect.width(), iMo32292f, rangeMo32295i);
        int iM22774x1 = m22774x0(rect.height(), iMo32290c, rangeMo32296j);
        int iM22775y1 = m22775y0(rect.height(), iMo32290c, rangeMo32296j);
        HashSet hashSet = new HashSet();
        m22770r0(hashSet, iM22774x0, iM22774x1, size, interfaceC7845r1);
        m22770r0(hashSet, iM22774x0, iM22775y1, size, interfaceC7845r1);
        m22770r0(hashSet, iM22775y0, iM22774x1, size, interfaceC7845r1);
        m22770r0(hashSet, iM22775y0, iM22775y1, size, interfaceC7845r1);
        if (hashSet.isEmpty()) {
            C5555r1.m25300l("VideoCapture", "Can't find valid cropped size");
            return rect;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        C5555r1.m25289a("VideoCapture", "candidatesList = " + arrayList);
        Collections.sort(arrayList, new Comparator() { // from class: f1.o1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C4820p1.m22758i0(rect, (Size) obj, (Size) obj2);
            }
        });
        C5555r1.m25289a("VideoCapture", "sorted candidatesList = " + arrayList);
        Size size2 = (Size) arrayList.get(0);
        int width = size2.getWidth();
        int height = size2.getHeight();
        if (width == rect.width() && height == rect.height()) {
            C5555r1.m25289a("VideoCapture", "No need to adjust cropRect because crop size is valid.");
            return rect;
        }
        C12778g.m48589i(width % 2 == 0 && height % 2 == 0 && width <= size.getWidth() && height <= size.getHeight());
        Rect rect2 = new Rect(rect);
        if (width != rect.width()) {
            int iMax = Math.max(0, rect.centerX() - (width / 2));
            rect2.left = iMax;
            int i10 = iMax + width;
            rect2.right = i10;
            if (i10 > size.getWidth()) {
                int width2 = size.getWidth();
                rect2.right = width2;
                rect2.left = width2 - width;
            }
        }
        if (height != rect.height()) {
            int iMax2 = Math.max(0, rect.centerY() - (height / 2));
            rect2.top = iMax2;
            int i11 = iMax2 + height;
            rect2.bottom = i11;
            if (i11 > size.getHeight()) {
                int height2 = size.getHeight();
                rect2.bottom = height2;
                rect2.top = height2 - height;
            }
        }
        C5555r1.m25289a("VideoCapture", String.format("Adjust cropRect from %s to %s", C9819a0.m39251n(rect), C9819a0.m39251n(rect2)));
        return rect2;
    }

    /* JADX INFO: renamed from: w0 */
    public static int m22773w0(boolean z10, int i10, int i11, Range<Integer> range) {
        int i12 = i10 % i11;
        if (i12 != 0) {
            i10 = z10 ? i10 - i12 : i10 + (i11 - i12);
        }
        return ((Integer) range.clamp(Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: x0 */
    public static int m22774x0(int i10, int i11, Range<Integer> range) {
        return m22773w0(true, i10, i11, range);
    }

    /* JADX INFO: renamed from: y0 */
    public static int m22775y0(int i10, int i11, Range<Integer> range) {
        return m22773w0(false, i10, i11, range);
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: A */
    public Set<C5526k0> mo6106A(InterfaceC8520o0 interfaceC8520o0) {
        return m22789R0(interfaceC8520o0, 0).mo22676c();
    }

    /* JADX INFO: renamed from: A0 */
    public final Rect m22776A0(Size size, InterfaceC7845r1 interfaceC7845r1) {
        Rect rectM25406E = m25406E() != null ? m25406E() : new Rect(0, 0, size.getWidth(), size.getHeight());
        return (interfaceC7845r1 == null || interfaceC7845r1.m32299e(rectM25406E.width(), rectM25406E.height())) ? rectM25406E : m22772t0(rectM25406E, size, interfaceC7845r1);
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: B */
    public Set<Integer> mo6107B() {
        HashSet hashSet = new HashSet();
        hashSet.add(2);
        return hashSet;
    }

    /* JADX INFO: renamed from: C0 */
    public final C12759v0 m22777C0(InterfaceC8525p0 interfaceC8525p0, C5589a<T> c5589a, int i10, Rect rect, Size size, C5526k0 c5526k0) {
        if (!m22790S0(interfaceC8525p0, c5589a, i10, rect, size, c5526k0)) {
            return null;
        }
        C5555r1.m25289a("VideoCapture", "Surface processing is enabled.");
        InterfaceC8525p0 interfaceC8525p0M25432i = m25432i();
        Objects.requireNonNull(interfaceC8525p0M25432i);
        return new C12759v0(interfaceC8525p0M25432i, m25436n() != null ? m25436n().m25267a() : C12754t.a.m48514a(c5526k0));
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: D */
    public InterfaceC8492i4.b<?, ?, ?> mo6110D(InterfaceC8516n1 interfaceC8516n1) {
        return d.m22809h(interfaceC8516n1);
    }

    /* JADX INFO: renamed from: D0 */
    public final LinkedHashMap<C4842x, List<Size>> m22778D0(InterfaceC8520o0 interfaceC8520o0, AbstractC4827s abstractC4827s, C5526k0 c5526k0, InterfaceC4796h1 interfaceC4796h1, int i10, Range<Integer> range, InterfaceC7845r1.a aVar, List<C4842x> list) {
        int iMo22662b = abstractC4827s.mo22705d().mo22662b();
        Map<C4842x, Size> mapM22633h = C4771a0.m22633h(interfaceC4796h1, c5526k0);
        C4848z c4848z = new C4848z(m22787P0(interfaceC8520o0, i10, range), mapM22633h);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C4842x c4842x : list) {
            linkedHashMap.put(c4842x, c4848z.m23001g(c4842x, iMo22662b));
        }
        return m22747G0(aVar, abstractC4827s, c5526k0, interfaceC4796h1, linkedHashMap, mapM22633h);
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: E0 */
    public final C8523o3.b m22779E0(final C5589a<T> c5589a, AbstractC8548t3 abstractC8548t3) {
        final C4820p1<T> c4820p1 = this;
        C9844z.m39373b();
        final InterfaceC8525p0 interfaceC8525p0 = (InterfaceC8525p0) C12778g.m48587g(c4820p1.m25432i());
        Size sizeMo35109f = abstractC8548t3.mo35109f();
        Runnable runnable = new Runnable() { // from class: f1.j1
            @Override // java.lang.Runnable
            public final void run() {
                this.f19210a.m25413L();
            }
        };
        Range<Integer> rangeM22749W0 = m22749W0(abstractC8548t3);
        AbstractC4827s abstractC4827sM22781J0 = c4820p1.m22781J0();
        Objects.requireNonNull(abstractC4827sM22781J0);
        int iMo35110g = abstractC8548t3.mo35110g();
        InterfaceC4796h1 interfaceC4796h1M22789R0 = c4820p1.m22789R0(interfaceC8525p0.mo18611d(), iMo35110g);
        C5526k0 c5526k0Mo35105b = abstractC8548t3.mo35105b();
        InterfaceC7845r1 interfaceC7845r1M22751Y0 = m22751Y0(c5589a.m25492h0(), interfaceC4796h1M22789R0.mo22675b(sizeMo35109f, c5526k0Mo35105b), abstractC4827sM22781J0, c5526k0Mo35105b);
        c4820p1.f19260B = c4820p1.m22780I0(interfaceC8525p0);
        Rect rectM22776A0 = c4820p1.m22776A0(sizeMo35109f, interfaceC7845r1M22751Y0);
        Rect rectM22802u0 = c4820p1.m22802u0(rectM22776A0, c4820p1.f19260B);
        c4820p1.f19259A = rectM22802u0;
        Size sizeM22803v0 = c4820p1.m22803v0(sizeMo35109f, rectM22776A0, rectM22802u0);
        if (c4820p1.m22799e1()) {
            c4820p1.f19261C = true;
        }
        Rect rect = c4820p1.f19259A;
        Rect rectM22771s0 = m22771s0(rect, c4820p1.f19260B, c4820p1.m22790S0(interfaceC8525p0, c5589a, iMo35110g, rect, sizeMo35109f, c5526k0Mo35105b), interfaceC7845r1M22751Y0);
        c4820p1.f19259A = rectM22771s0;
        c4820p1.f19273z = c4820p1.m22777C0(interfaceC8525p0, c5589a, iMo35110g, rectM22771s0, sizeMo35109f, c5526k0Mo35105b);
        final boolean z10 = (interfaceC8525p0.mo6153q() && c4820p1.f19273z == null) ? false : true;
        final EnumC8444a4 enumC8444a4M22750X0 = m22750X0(interfaceC8525p0, c4820p1.f19273z);
        C5555r1.m25289a("VideoCapture", "camera timebase = " + interfaceC8525p0.mo6150k().mo34770t() + ", processing timebase = " + enumC8444a4M22750X0);
        AbstractC8548t3 abstractC8548t3Mo35113a = abstractC8548t3.mo35112i().mo35118f(sizeM22803v0).mo35115c(rangeM22749W0).mo35113a();
        C12778g.m48589i(c4820p1.f19267t == null);
        C12743n0 c12743n0 = new C12743n0(2, 34, abstractC8548t3Mo35113a, c4820p1.m25447y(), interfaceC8525p0.mo6153q(), c4820p1.f19259A, c4820p1.f19260B, c4820p1.m25428f(), c4820p1.m22761j1(interfaceC8525p0));
        c4820p1.f19267t = c12743n0;
        c12743n0.m48459e(runnable);
        if (c4820p1.f19273z != null) {
            AbstractC13637f abstractC13637fM51910j = AbstractC13637f.m51910j(c4820p1.f19267t);
            final C12743n0 c12743n1 = c4820p1.f19273z.m48526j(C12759v0.b.m48529c(c4820p1.f19267t, Collections.singletonList(abstractC13637fM51910j))).get(abstractC13637fM51910j);
            Objects.requireNonNull(c12743n1);
            c4820p1 = this;
            c12743n1.m48459e(new Runnable() { // from class: f1.k1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f19217a.m22792U0(c12743n1, interfaceC8525p0, c5589a, enumC8444a4M22750X0, z10);
                }
            });
            c4820p1.f19271x = c12743n1.m48465k(interfaceC8525p0);
            final AbstractC8551u1 abstractC8551u1M48469o = c4820p1.f19267t.m48469o();
            c4820p1.f19266s = abstractC8551u1M48469o;
            abstractC8551u1M48469o.m35151k().mo39979a(new Runnable() { // from class: f1.l1
                @Override // java.lang.Runnable
                public final void run() {
                    C4820p1.m22760j0(this.f19227a, abstractC8551u1M48469o);
                }
            }, C10212c.m40918e());
        } else {
            C5572v2 c5572v2M48465k = c4820p1.f19267t.m48465k(interfaceC8525p0);
            c4820p1.f19271x = c5572v2M48465k;
            c4820p1.f19266s = c5572v2M48465k.m25380n();
        }
        c5589a.m25493i0().mo22637b(c4820p1.f19271x, enumC8444a4M22750X0, z10);
        c4820p1.m22752Z0();
        c4820p1.f19266s.m35155p(MediaCodec.class);
        C8523o3.b bVarM35026r = C8523o3.b.m35026r(c5589a, abstractC8548t3.mo35109f());
        bVarM35026r.m35027A(iMo35110g);
        c4820p1.m25421b(bVarM35026r, abstractC8548t3);
        bVarM35026r.m35029C(c5589a.m34928x());
        C8523o3.c cVar = c4820p1.f19263E;
        if (cVar != null) {
            cVar.m35055b();
        }
        C8523o3.c cVar2 = new C8523o3.c(new C8523o3.d() { // from class: f1.m1
            @Override // p297n0.C8523o3.d
            /* JADX INFO: renamed from: a */
            public final void mo6096a(C8523o3 c8523o3, C8523o3.g gVar) {
                this.f19233a.m22793V0();
            }
        });
        c4820p1.f19263E = cVar2;
        bVarM35026r.m35049u(cVar2);
        if (abstractC8548t3.mo35107d() != null) {
            bVarM35026r.m35036g(abstractC8548t3.mo35107d());
        }
        return bVarM35026r;
    }

    /* JADX INFO: renamed from: I0 */
    public final int m22780I0(InterfaceC8525p0 interfaceC8525p0) {
        boolean zM25409H = m25409H(interfaceC8525p0);
        int iM25443u = m25443u(interfaceC8525p0, zM25409H);
        if (!m22799e1()) {
            return iM25443u;
        }
        C5572v2.h hVarMo22715b = this.f19268u.mo22715b();
        Objects.requireNonNull(hVarMo22715b);
        int iMo25238b = hVarMo22715b.mo25238b();
        if (zM25409H != hVarMo22715b.mo25242f()) {
            iMo25238b = -iMo25238b;
        }
        return C9819a0.m39260w(iM25443u - iMo25238b);
    }

    /* JADX INFO: renamed from: J0 */
    public final AbstractC4827s m22781J0() {
        return (AbstractC4827s) m22746F0(m22783L0().mo22638c(), null);
    }

    /* JADX INFO: renamed from: K0 */
    public final AbstractC4827s m22782K0() {
        AbstractC4827s abstractC4827sM22781J0 = m22781J0();
        if (abstractC4827sM22781J0 != null) {
            return abstractC4827sM22781J0;
        }
        throw new IllegalArgumentException("MediaSpec can't be null");
    }

    /* JADX INFO: renamed from: L0 */
    public T m22783L0() {
        return (T) ((C5589a) m25435l()).m25493i0();
    }

    /* JADX INFO: renamed from: M0 */
    public final List<C4842x> m22784M0(List<C4842x> list, C4771a0 c4771a0) {
        List<C4842x> listM22635f = c4771a0.m22635f(list);
        C5555r1.m25289a("VideoCapture", "Found selectedQualities " + listM22635f + " by " + c4771a0);
        if (listM22635f.isEmpty()) {
            throw new IllegalArgumentException("Unable to find selected quality");
        }
        return listM22635f;
    }

    /* JADX INFO: renamed from: N0 */
    public final int m22785N0(C5589a<T> c5589a) {
        return c5589a.m34925o(0);
    }

    /* JADX INFO: renamed from: O0 */
    public final List<C4842x> m22786O0(C5526k0 c5526k0, InterfaceC4796h1 interfaceC4796h1, int i10) {
        List<C4842x> listMo22678e = interfaceC4796h1.mo22678e(c5526k0);
        C5555r1.m25289a("VideoCapture", "supportedQualities = " + listMo22678e);
        if (listMo22678e.isEmpty() && i10 == 1) {
            throw new IllegalArgumentException("No supported quality on the device for high-speed capture.");
        }
        return listMo22678e;
    }

    /* JADX INFO: renamed from: P0 */
    public final List<Size> m22787P0(InterfaceC8520o0 interfaceC8520o0, int i10, Range<Integer> range) {
        if (i10 == 1) {
            return AbstractC8548t3.f32666a.equals(range) ? interfaceC8520o0.mo34773y() : interfaceC8520o0.mo34768r(range);
        }
        return interfaceC8520o0.mo34764m(m25438p());
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: Q */
    public InterfaceC8492i4<?> mo6116Q(InterfaceC8520o0 interfaceC8520o0, InterfaceC8492i4.b<?, ?, ?> bVar) {
        m22801l1(interfaceC8520o0, bVar);
        return bVar.mo6140e();
    }

    /* JADX INFO: renamed from: Q0 */
    public final Range<Integer> m22788Q0(C5589a<T> c5589a) {
        Range<Integer> rangeM34929z = c5589a.m34929z(AbstractC8548t3.f32666a);
        Objects.requireNonNull(rangeM34929z);
        return rangeM34929z;
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: R */
    public void mo6117R() {
        super.mo6117R();
        C5555r1.m25289a("VideoCapture", "VideoCapture#onStateAttached: cameraID = " + m25434k());
        if (m25430g() == null || this.f19271x != null) {
            return;
        }
        AbstractC8548t3 abstractC8548t3 = (AbstractC8548t3) C12778g.m48587g(m25430g());
        this.f19268u = (AbstractC4793g1) m22746F0(m22783L0().mo22640e(), AbstractC4793g1.f19193a);
        C8523o3.b bVarM22779E0 = m22779E0((C5589a) m25435l(), abstractC8548t3);
        this.f19269v = bVarM22779E0;
        m22804z0(bVarM22779E0, this.f19268u, abstractC8548t3);
        m25425d0(C5542o0.m25279a(new Object[]{this.f19269v.m35045p()}));
        m25411J();
        m22783L0().mo22640e().mo32254c(C10212c.m40918e(), this.f19265G);
        f fVar = this.f19262D;
        if (fVar != null) {
            fVar.m22828b();
        }
        this.f19262D = new f(m25433j());
        m22783L0().mo22642g().mo32254c(C10212c.m40918e(), this.f19262D);
        m22796b1(InterfaceC4773a2.a.ACTIVE_NON_STREAMING);
    }

    /* JADX INFO: renamed from: R0 */
    public final InterfaceC4796h1 m22789R0(InterfaceC5561t interfaceC5561t, int i10) {
        return m22783L0().mo22641f(interfaceC5561t, i10);
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: S */
    public void mo6118S() {
        C5555r1.m25289a("VideoCapture", "VideoCapture#onStateDetached");
        C12778g.m48590j(C9844z.m39375d(), "VideoCapture can only be detached on the main thread.");
        if (this.f19262D != null) {
            m22783L0().mo22642g().mo32255d(this.f19262D);
            this.f19262D.m22828b();
            this.f19262D = null;
        }
        m22796b1(InterfaceC4773a2.a.INACTIVE);
        m22783L0().mo22640e().mo32255d(this.f19265G);
        InterfaceFutureC10017x<Void> interfaceFutureC10017x = this.f19270w;
        if (interfaceFutureC10017x != null && interfaceFutureC10017x.cancel(false)) {
            C5555r1.m25289a("VideoCapture", "VideoCapture is detached from the camera. Surface update cancelled.");
        }
        m22745B0();
    }

    /* JADX INFO: renamed from: S0 */
    public final boolean m22790S0(InterfaceC8525p0 interfaceC8525p0, C5589a<?> c5589a, int i10, Rect rect, Size size, C5526k0 c5526k0) {
        if (i10 == 1) {
            return false;
        }
        return m25436n() != null || m22757h1(interfaceC8525p0, c5589a) || m22759i1(interfaceC8525p0) || m22755g1(interfaceC8525p0, c5526k0) || m22753f1(rect, size) || m22761j1(interfaceC8525p0) || m22799e1();
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: T */
    public AbstractC8548t3 mo6119T(InterfaceC8516n1 interfaceC8516n1) {
        this.f19269v.m35036g(interfaceC8516n1);
        m25425d0(C5542o0.m25279a(new Object[]{this.f19269v.m35045p()}));
        AbstractC8548t3 abstractC8548t3M25430g = m25430g();
        Objects.requireNonNull(abstractC8548t3M25430g);
        return abstractC8548t3M25430g.mo35112i().mo35116d(interfaceC8516n1).mo35113a();
    }

    /* JADX INFO: renamed from: T0 */
    public boolean m22791T0(int i10, int i11) {
        Set<Integer> set = AbstractC4793g1.f19194b;
        return (set.contains(Integer.valueOf(i10)) || set.contains(Integer.valueOf(i11)) || i10 == i11) ? false : true;
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: U */
    public AbstractC8548t3 mo6120U(AbstractC8548t3 abstractC8548t3, AbstractC8548t3 abstractC8548t4) {
        C5555r1.m25289a("VideoCapture", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + abstractC8548t3 + ", secondaryStreamSpec " + abstractC8548t4);
        List<Size> listM34900N = ((C5589a) m25435l()).m34900N(null);
        if (listM34900N != null && !listM34900N.contains(abstractC8548t3.mo35109f())) {
            C5555r1.m25300l("VideoCapture", "suggested resolution " + abstractC8548t3.mo35109f() + " is not in custom ordered resolutions " + listM34900N);
        }
        return abstractC8548t3;
    }

    /* JADX INFO: renamed from: U0 */
    public final void m22792U0(C12743n0 c12743n0, InterfaceC8525p0 interfaceC8525p0, C5589a<T> c5589a, EnumC8444a4 enumC8444a4, boolean z10) {
        if (interfaceC8525p0 == m25432i()) {
            this.f19271x = c12743n0.m48465k(interfaceC8525p0);
            c5589a.m25493i0().mo22637b(this.f19271x, enumC8444a4, z10);
            m22752Z0();
        }
    }

    /* JADX INFO: renamed from: V0 */
    public void m22793V0() {
        if (m25432i() == null) {
            return;
        }
        m22745B0();
        C8523o3.b bVarM22779E0 = m22779E0((C5589a) m25435l(), (AbstractC8548t3) C12778g.m48587g(m25430g()));
        this.f19269v = bVarM22779E0;
        m22804z0(bVarM22779E0, this.f19268u, m25430g());
        m25425d0(C5542o0.m25279a(new Object[]{this.f19269v.m35045p()}));
        m25413L();
    }

    /* JADX INFO: renamed from: a1 */
    public final void m22794a1(InterfaceC8492i4.b<?, ?, ?> bVar, LinkedHashMap<C4842x, List<Size>> linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        Iterator<List<Size>> it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next());
        }
        C5555r1.m25289a("VideoCapture", "Set custom ordered resolutions = " + arrayList);
        bVar.mo6136a().mo35187G(InterfaceC8490i2.f32453v, arrayList);
        this.f19264F = linkedHashMap;
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: b0 */
    public void mo22795b0(Rect rect) {
        super.mo22795b0(rect);
        m22752Z0();
    }

    /* JADX INFO: renamed from: b1 */
    public void m22796b1(InterfaceC4773a2.a aVar) {
        if (aVar != this.f19272y) {
            this.f19272y = aVar;
            m22783L0().mo22639d(aVar);
        }
    }

    /* JADX INFO: renamed from: c1 */
    public void m22797c1(int i10) {
        if (m25420a0(i10)) {
            m22752Z0();
        }
    }

    /* JADX INFO: renamed from: d1 */
    public final void m22798d1(final C8523o3.b bVar, boolean z10) {
        InterfaceFutureC10017x<Void> interfaceFutureC10017x = this.f19270w;
        if (interfaceFutureC10017x != null && interfaceFutureC10017x.cancel(false)) {
            C5555r1.m25289a("VideoCapture", "A newer surface update is requested. Previous surface update cancelled.");
        }
        InterfaceFutureC10017x<Void> interfaceFutureC10017xM49677a = C13018c.m49677a(new C13018c.c() { // from class: f1.i1
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C4820p1.m22764m0(this.f19204a, bVar, aVar);
            }
        });
        this.f19270w = interfaceFutureC10017xM49677a;
        C10577n.m41839j(interfaceFutureC10017xM49677a, new c(interfaceFutureC10017xM49677a, z10), C10212c.m40918e());
    }

    /* JADX INFO: renamed from: e1 */
    public final boolean m22799e1() {
        return this.f19268u.mo22715b() != null;
    }

    /* JADX INFO: renamed from: k1 */
    public boolean m22800k1(AbstractC4793g1 abstractC4793g1, AbstractC4793g1 abstractC4793g2) {
        return this.f19261C && abstractC4793g1.mo22715b() != null && abstractC4793g2.mo22715b() == null;
    }

    /* JADX INFO: renamed from: l1 */
    public final void m22801l1(InterfaceC8520o0 interfaceC8520o0, InterfaceC8492i4.b<?, ?, ?> bVar) {
        AbstractC4827s abstractC4827sM22782K0 = m22782K0();
        C4771a0 c4771a0Mo22665e = abstractC4827sM22782K0.mo22705d().mo22665e();
        C5589a<T> c5589a = (C5589a) bVar.mo6140e();
        if (c5589a.mo34737a(InterfaceC8490i2.f32453v)) {
            C12778g.m48582b(c4771a0Mo22665e == AbstractC4781c2.f19153b, "Custom ordered resolutions and QualitySelector can't both be set");
            return;
        }
        C5526k0 c5526k0M34857M = c5589a.m34857M();
        int iM22785N0 = m22785N0(c5589a);
        Range<Integer> rangeM22788Q0 = m22788Q0(c5589a);
        InterfaceC4796h1 interfaceC4796h1M22789R0 = m22789R0(interfaceC8520o0, iM22785N0);
        C5555r1.m25289a("VideoCapture", "Update custom order resolutions: requestedDynamicRange = " + c5526k0M34857M + ", sessionType = " + iM22785N0 + ", targetFrameRate = " + rangeM22788Q0);
        List<C4842x> listM22786O0 = m22786O0(c5526k0M34857M, interfaceC4796h1M22789R0, iM22785N0);
        if (listM22786O0.isEmpty()) {
            C5555r1.m25300l("VideoCapture", "Can't find any supported quality on the device.");
        } else {
            m22794a1(bVar, m22778D0(interfaceC8520o0, abstractC4827sM22782K0, c5526k0M34857M, interfaceC4796h1M22789R0, iM22785N0, rangeM22788Q0, c5589a.m25492h0(), m22784M0(listM22786O0, c4771a0Mo22665e)));
        }
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: m */
    public InterfaceC8492i4<?> mo6125m(boolean z10, InterfaceC8498j4 interfaceC8498j4) {
        e eVar = f19258H;
        InterfaceC8516n1 interfaceC8516n1Mo34942a = interfaceC8498j4.mo34942a(eVar.m22827a().mo34921X(), 1);
        if (z10) {
            interfaceC8516n1Mo34942a = InterfaceC8516n1.m35002L(interfaceC8516n1Mo34942a, eVar.m22827a());
        }
        if (interfaceC8516n1Mo34942a == null) {
            return null;
        }
        return mo6110D(interfaceC8516n1Mo34942a).mo6140e();
    }

    public String toString() {
        return "VideoCapture:" + m25440r();
    }

    /* JADX INFO: renamed from: u0 */
    public final Rect m22802u0(Rect rect, int i10) {
        return m22799e1() ? C9819a0.m39255r(C9819a0.m39243f(((C5572v2.h) C12778g.m48587g(this.f19268u.mo22715b())).mo25237a(), i10)) : rect;
    }

    /* JADX INFO: renamed from: v0 */
    public final Size m22803v0(Size size, Rect rect, Rect rect2) {
        if (!m22799e1() || rect2.equals(rect)) {
            return size;
        }
        float fHeight = rect2.height() / rect.height();
        return new Size((int) Math.ceil(size.getWidth() * fHeight), (int) Math.ceil(size.getHeight() * fHeight));
    }

    /* JADX INFO: renamed from: z0 */
    public void m22804z0(C8523o3.b bVar, AbstractC4793g1 abstractC4793g1, AbstractC8548t3 abstractC8548t3) {
        AbstractC8551u1 abstractC8551u1;
        boolean z10 = abstractC4793g1.mo22714a() == -1;
        boolean z11 = abstractC4793g1.mo22716c() == AbstractC4793g1.a.ACTIVE;
        if (z10 && z11) {
            throw new IllegalStateException("Unexpected stream state, stream is error but active");
        }
        bVar.m35046q();
        C5526k0 c5526k0Mo35105b = abstractC8548t3.mo35105b();
        if (!z10 && (abstractC8551u1 = this.f19266s) != null) {
            if (z11) {
                bVar.m35043n(abstractC8551u1, c5526k0Mo35105b, null, -1);
            } else {
                bVar.m35038i(abstractC8551u1, c5526k0Mo35105b);
            }
        }
        m22798d1(bVar, z11);
    }
}
