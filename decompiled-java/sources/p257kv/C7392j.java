package p257kv;

import com.github.luben.zstd.BuildConfig;
import cv.C3472l;
import eu.InterfaceC4681b;
import gu.C6011h;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1020p;
import p019av.C1028r;
import p019av.InterfaceC1001k3;
import p019av.InterfaceC1012n;
import p140fu.C5446b;
import p140fu.C5447c;
import p157gv.AbstractC6020b0;
import p157gv.C6019b;
import p157gv.C6022c0;
import p231jv.InterfaceC6932l;
import p369pu.InterfaceC10125n;
import p579y1.C13017b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kv.j */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u0010*\u00020\u0001H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0018\u0010\tJ\u001d\u0010\u001a\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0019H\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR,\u0010#\u001a\u001a\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00070\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0011\u0010$\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b!\u0010\u000bR\u0011\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004R\u000b\u0010)\u001a\u00020(8\u0002X\u0082\u0004R\u0011\u0010*\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004R\u000b\u0010+\u001a\u00020(8\u0002X\u0082\u0004R\u000b\u0010-\u001a\u00020,8\u0002X\u0082\u0004¨\u0006."}, m29992d2 = {"Lkv/j;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "permits", "acquiredPermits", "<init>", "(II)V", BuildConfig.FLAVOR, "j", "(Leu/b;)Ljava/lang/Object;", "m", "()I", "l", "()V", "Lav/k3;", "waiter", BuildConfig.FLAVOR, "k", "(Lav/k3;)Z", "v", "()Z", "u", "(Ljava/lang/Object;)Z", "t", "c", "Lav/n;", "i", "(Lav/n;)V", "a", "I", "Lkotlin/Function3;", BuildConfig.FLAVOR, "Lkotlin/coroutines/CoroutineContext;", "b", "Lpu/n;", "onCancellationRelease", "availablePermits", "Lkotlinx/atomicfu/AtomicRef;", "Lkv/m;", "head", "Lkotlinx/atomicfu/AtomicLong;", "deqIdx", "tail", "enqIdx", "Lkotlinx/atomicfu/AtomicInt;", "_availablePermits", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public class C7392j {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f28459c = AtomicReferenceFieldUpdater.newUpdater(C7392j.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicLongFieldUpdater f28460d = AtomicLongFieldUpdater.newUpdater(C7392j.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f28461e = AtomicReferenceFieldUpdater.newUpdater(C7392j.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f28462f = AtomicLongFieldUpdater.newUpdater(C7392j.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f28463g = AtomicIntegerFieldUpdater.newUpdater(C7392j.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int permits;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC10125n<Throwable, Unit, CoroutineContext, Unit> onCancellationRelease;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    /* JADX INFO: renamed from: kv.j$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public /* synthetic */ class a extends C7265k implements Function2<Long, C7395m, C7395m> {

        /* JADX INFO: renamed from: a */
        public static final a f28466a = new a();

        public a() {
            super(2, C7394l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        /* JADX INFO: renamed from: d */
        public final C7395m m30915d(long j10, C7395m c7395m) {
            return C7394l.m30926j(j10, c7395m);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ C7395m invoke(Long l10, C7395m c7395m) {
            return m30915d(l10.longValue(), c7395m);
        }
    }

    /* JADX INFO: renamed from: kv.j$b */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public /* synthetic */ class b extends C7265k implements Function2<Long, C7395m, C7395m> {

        /* JADX INFO: renamed from: a */
        public static final b f28467a = new b();

        public b() {
            super(2, C7394l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        /* JADX INFO: renamed from: d */
        public final C7395m m30916d(long j10, C7395m c7395m) {
            return C7394l.m30926j(j10, c7395m);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ C7395m invoke(Long l10, C7395m c7395m) {
            return m30916d(l10.longValue(), c7395m);
        }
    }

    public C7392j(int i10, int i11) {
        this.permits = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i10).toString());
        }
        if (i11 < 0 || i11 > i10) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i10).toString());
        }
        C7395m c7395m = new C7395m(0L, null, 2);
        this.head$volatile = c7395m;
        this.tail$volatile = c7395m;
        this._availablePermits$volatile = i10 - i11;
        this.onCancellationRelease = new InterfaceC10125n() { // from class: kv.i
            @Override // p369pu.InterfaceC10125n
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C7392j.m30903s(this.f28458a, (Throwable) obj, (Unit) obj2, (CoroutineContext) obj3);
            }
        };
    }

    /* JADX INFO: renamed from: s */
    public static final Unit m30903s(C7392j c7392j, Throwable th2, Unit unit, CoroutineContext coroutineContext) {
        c7392j.m30904a();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: a */
    public final void m30904a() {
        do {
            int andIncrement = f28463g.getAndIncrement(this);
            if (andIncrement >= this.permits) {
                m30910l();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.permits).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!m30914v());
    }

    /* JADX INFO: renamed from: b */
    public final int m30905b() {
        return Math.max(f28463g.get(this), 0);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final Object m30906c(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM30908j;
        return (m30911m() <= 0 && (objM30908j = m30908j(interfaceC4681b)) == C5447c.m24843e()) ? objM30908j : Unit.f28062a;
    }

    /* JADX INFO: renamed from: i */
    public final void m30907i(@NotNull InterfaceC1012n<? super Unit> waiter) {
        while (m30911m() <= 0) {
            Intrinsics.m30302d(waiter, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (m30909k((InterfaceC1001k3) waiter)) {
                return;
            }
        }
        waiter.mo5835C(Unit.f28062a, this.onCancellationRelease);
    }

    /* JADX INFO: renamed from: j */
    public final Object m30908j(InterfaceC4681b<? super Unit> interfaceC4681b) {
        C1020p c1020pM5926b = C1028r.m5926b(C5446b.m24841c(interfaceC4681b));
        try {
            if (!m30909k(c1020pM5926b)) {
                m30907i(c1020pM5926b);
            }
            Object objM5908y = c1020pM5926b.m5908y();
            if (objM5908y == C5447c.m24843e()) {
                C6011h.m26375c(interfaceC4681b);
            }
            return objM5908y == C5447c.m24843e() ? objM5908y : Unit.f28062a;
        } catch (Throwable th2) {
            c1020pM5926b.m5891Q();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m30909k(InterfaceC1001k3 waiter) {
        Object objM26382c;
        C7395m c7395m = (C7395m) f28461e.get(this);
        long andIncrement = f28462f.getAndIncrement(this);
        a aVar = a.f28466a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f28461e;
        long j10 = andIncrement / ((long) C7394l.f28473f);
        loop0: while (true) {
            objM26382c = C6019b.m26382c(c7395m, j10, aVar);
            if (!C6022c0.m26403c(objM26382c)) {
                AbstractC6020b0 abstractC6020b0M26402b = C6022c0.m26402b(objM26382c);
                while (true) {
                    AbstractC6020b0 abstractC6020b0 = (AbstractC6020b0) atomicReferenceFieldUpdater.get(this);
                    if (abstractC6020b0.id >= abstractC6020b0M26402b.id) {
                        break loop0;
                    }
                    if (!abstractC6020b0M26402b.m26387u()) {
                        break;
                    }
                    if (C13017b.m49676a(atomicReferenceFieldUpdater, this, abstractC6020b0, abstractC6020b0M26402b)) {
                        if (!abstractC6020b0.m26385p()) {
                            break loop0;
                        }
                        abstractC6020b0.m26399n();
                        break loop0;
                    }
                    if (abstractC6020b0M26402b.m26385p()) {
                        abstractC6020b0M26402b.m26399n();
                    }
                }
            } else {
                break;
            }
        }
        C7395m c7395m2 = (C7395m) C6022c0.m26402b(objM26382c);
        int i10 = (int) (andIncrement % ((long) C7394l.f28473f));
        if (C3472l.m18515a(c7395m2.getF28474e(), i10, null, waiter)) {
            waiter.mo5814c(c7395m2, i10);
            return true;
        }
        if (!C3472l.m18515a(c7395m2.getF28474e(), i10, C7394l.f28469b, C7394l.f28470c)) {
            return false;
        }
        if (waiter instanceof InterfaceC1012n) {
            Intrinsics.m30302d(waiter, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((InterfaceC1012n) waiter).mo5835C(Unit.f28062a, this.onCancellationRelease);
        } else {
            if (!(waiter instanceof InterfaceC6932l)) {
                throw new IllegalStateException(("unexpected: " + waiter).toString());
            }
            ((InterfaceC6932l) waiter).mo29059e(Unit.f28062a);
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public final void m30910l() {
        int i10;
        do {
            i10 = f28463g.get(this);
            if (i10 <= this.permits) {
                return;
            }
        } while (!f28463g.compareAndSet(this, i10, this.permits));
    }

    /* JADX INFO: renamed from: m */
    public final int m30911m() {
        int andDecrement;
        do {
            andDecrement = f28463g.getAndDecrement(this);
        } while (andDecrement > this.permits);
        return andDecrement;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m30912t() {
        while (true) {
            int i10 = f28463g.get(this);
            if (i10 > this.permits) {
                m30910l();
            } else {
                if (i10 <= 0) {
                    return false;
                }
                if (f28463g.compareAndSet(this, i10, i10 - 1)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final boolean m30913u(Object obj) {
        if (!(obj instanceof InterfaceC1012n)) {
            if (obj instanceof InterfaceC6932l) {
                return ((InterfaceC6932l) obj).mo29060f(this, Unit.f28062a);
            }
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        Intrinsics.m30302d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        InterfaceC1012n interfaceC1012n = (InterfaceC1012n) obj;
        Object objMo5837J = interfaceC1012n.mo5837J(Unit.f28062a, null, this.onCancellationRelease);
        if (objMo5837J == null) {
            return false;
        }
        interfaceC1012n.mo5838L(objMo5837J);
        return true;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m30914v() {
        Object objM26382c;
        C7395m c7395m = (C7395m) f28459c.get(this);
        long andIncrement = f28460d.getAndIncrement(this);
        long j10 = andIncrement / ((long) C7394l.f28473f);
        b bVar = b.f28467a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f28459c;
        loop0: while (true) {
            objM26382c = C6019b.m26382c(c7395m, j10, bVar);
            if (C6022c0.m26403c(objM26382c)) {
                break;
            }
            AbstractC6020b0 abstractC6020b0M26402b = C6022c0.m26402b(objM26382c);
            while (true) {
                AbstractC6020b0 abstractC6020b0 = (AbstractC6020b0) atomicReferenceFieldUpdater.get(this);
                if (abstractC6020b0.id >= abstractC6020b0M26402b.id) {
                    break loop0;
                }
                if (!abstractC6020b0M26402b.m26387u()) {
                    break;
                }
                if (C13017b.m49676a(atomicReferenceFieldUpdater, this, abstractC6020b0, abstractC6020b0M26402b)) {
                    if (!abstractC6020b0.m26385p()) {
                        break loop0;
                    }
                    abstractC6020b0.m26399n();
                    break loop0;
                }
                if (abstractC6020b0M26402b.m26385p()) {
                    abstractC6020b0M26402b.m26399n();
                }
            }
        }
        C7395m c7395m2 = (C7395m) C6022c0.m26402b(objM26382c);
        c7395m2.m26391b();
        if (c7395m2.id > j10) {
            return false;
        }
        int i10 = (int) (andIncrement % ((long) C7394l.f28473f));
        Object andSet = c7395m2.getF28474e().getAndSet(i10, C7394l.f28469b);
        if (andSet != null) {
            if (andSet == C7394l.f28472e) {
                return false;
            }
            return m30913u(andSet);
        }
        int i11 = C7394l.f28468a;
        for (int i12 = 0; i12 < i11; i12++) {
            if (c7395m2.getF28474e().get(i10) == C7394l.f28470c) {
                return true;
            }
        }
        return !C3472l.m18515a(c7395m2.getF28474e(), i10, C7394l.f28469b, C7394l.f28471d);
    }
}
