package p257kv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.C6011h;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C1020p;
import p019av.C1028r;
import p019av.C1037t0;
import p019av.InterfaceC1001k3;
import p019av.InterfaceC1012n;
import p140fu.C5446b;
import p140fu.C5447c;
import p157gv.AbstractC6020b0;
import p231jv.InterfaceC6932l;
import p369pu.InterfaceC10125n;
import p579y1.C13017b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: kv.f */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\u0001$B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0082@¢\u0006\u0004\b\u0016\u0010\u000bJ\u0019\u0010\u0017\u001a\u00020\u00132\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0015RR\u0010\u001f\u001a@\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\t0\u00180\u0018j\u0002`\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0013\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070#8\u0002X\u0082\u0004¨\u0006%"}, m29992d2 = {"Lkv/f;", "Lkv/j;", "Lkv/a;", BuildConfig.FLAVOR, "locked", "<init>", "(Z)V", BuildConfig.FLAVOR, "owner", BuildConfig.FLAVOR, "d", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "e", "(Ljava/lang/Object;)Z", "f", "(Ljava/lang/Object;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "A", "(Ljava/lang/Object;)I", "D", "G", "Lkotlin/Function3;", "Ljv/l;", BuildConfig.FLAVOR, "Lkotlin/coroutines/CoroutineContext;", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "h", "Lpu/n;", "onSelectCancellationUnlockConstructor", "B", "()Z", "isLocked", "Lkotlinx/atomicfu/AtomicRef;", "a", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public class C7388f extends C7392j implements InterfaceC7383a {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f28451i = AtomicReferenceFieldUpdater.newUpdater(C7388f.class, Object.class, "owner$volatile");

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC10125n<InterfaceC6932l<?>, Object, Object, InterfaceC10125n<Throwable, Object, CoroutineContext, Unit>> onSelectCancellationUnlockConstructor;
    private volatile /* synthetic */ Object owner$volatile;

    /* JADX INFO: renamed from: kv.f$a */
    @Metadata(m29991d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJO\u0010\u0011\u001a\u0004\u0018\u00010\u0006\"\b\b\u0000\u0010\n*\u00020\u00022\u0006\u0010\u000b\u001a\u00028\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u00062 \u0010\u0010\u001a\u001c\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012JC\u0010\u0013\u001a\u00020\u0002\"\b\b\u0000\u0010\n*\u00020\u00022\u0006\u0010\u000b\u001a\u00028\u00002 \u0010\u0010\u001a\u001c\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u000eH\u0097\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0006H\u0097\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eH\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ*\u0010\"\u001a\u00020\u00022\u0018\u0010!\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00020\u001fj\u0002` H\u0096\u0001¢\u0006\u0004\b\"\u0010#J$\u0010(\u001a\u00020\u00022\n\u0010%\u001a\u0006\u0012\u0002\b\u00030$2\u0006\u0010'\u001a\u00020&H\u0096\u0001¢\u0006\u0004\b(\u0010)J\u001c\u0010+\u001a\u00020\u0002*\u00020*2\u0006\u0010\u000b\u001a\u00020\u0002H\u0097\u0001¢\u0006\u0004\b+\u0010,J\u001c\u0010-\u001a\u00020\u0002*\u00020*2\u0006\u0010\u0015\u001a\u00020\u000eH\u0097\u0001¢\u0006\u0004\b-\u0010.J\u001e\u00101\u001a\u00020\u00022\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00020/H\u0096\u0001¢\u0006\u0004\b1\u0010\u001aR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u00020\u001c8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b4\u00106R\u0014\u00109\u001a\u00020\u001c8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b8\u00106R\u0014\u0010<\u001a\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, m29992d2 = {"Lkv/f$a;", "Lav/n;", BuildConfig.FLAVOR, "Lav/k3;", "Lav/p;", "cont", BuildConfig.FLAVOR, "owner", "<init>", "(Lkv/f;Lav/p;Ljava/lang/Object;)V", "R", "value", "idempotent", "Lkotlin/Function3;", BuildConfig.FLAVOR, "Lkotlin/coroutines/CoroutineContext;", "onCancellation", "k", "(Lkotlin/Unit;Ljava/lang/Object;Lpu/n;)Ljava/lang/Object;", "f", "(Lkotlin/Unit;Lpu/n;)V", "exception", "l", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "token", "L", "(Ljava/lang/Object;)V", "cause", BuildConfig.FLAVOR, "t", "(Ljava/lang/Throwable;)Z", "Lkotlin/Function1;", "Lkotlinx/coroutines/CompletionHandler;", "handler", "j", "(Lkotlin/jvm/functions/Function1;)V", "Lgv/b0;", "segment", BuildConfig.FLAVOR, "index", "c", "(Lgv/b0;I)V", "Lav/l0;", "h", "(Lav/l0;Lkotlin/Unit;)V", "i", "(Lav/l0;Ljava/lang/Throwable;)V", "Lzt/n;", "result", "resumeWith", "a", "Lav/p;", "b", "Ljava/lang/Object;", "()Z", "isActive", "d", "isCompleted", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public final class a implements InterfaceC1012n<Unit>, InterfaceC1001k3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C1020p<Unit> cont;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        public final Object owner;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@Nullable C1020p<? super Unit> c1020p, Object obj) {
            this.cont = c1020p;
            this.owner = obj;
        }

        /* JADX INFO: renamed from: g */
        public static final Unit m30885g(C7388f c7388f, a aVar, Throwable th2) {
            c7388f.mo223f(aVar.owner);
            return Unit.f28062a;
        }

        /* JADX INFO: renamed from: m */
        public static final Unit m30886m(C7388f c7388f, a aVar, Throwable th2, Unit unit, CoroutineContext coroutineContext) {
            C7388f.m30878z().set(c7388f, aVar.owner);
            c7388f.mo223f(aVar.owner);
            return Unit.f28062a;
        }

        @Override // p019av.InterfaceC1012n
        /* JADX INFO: renamed from: L */
        public void mo5838L(@NotNull Object token) {
            this.cont.mo5838L(token);
        }

        @Override // p019av.InterfaceC1012n
        /* JADX INFO: renamed from: b */
        public boolean mo5839b() {
            return this.cont.mo5839b();
        }

        @Override // p019av.InterfaceC1001k3
        /* JADX INFO: renamed from: c */
        public void mo5814c(@NotNull AbstractC6020b0<?> segment, int index) {
            this.cont.mo5814c(segment, index);
        }

        @Override // p019av.InterfaceC1012n
        /* JADX INFO: renamed from: d */
        public boolean mo5840d() {
            return this.cont.mo5840d();
        }

        @Override // p019av.InterfaceC1012n
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public <R extends Unit> void mo5835C(@NotNull R value, @Nullable InterfaceC10125n<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation) {
            C7388f.m30878z().set(C7388f.this, this.owner);
            C1020p<Unit> c1020p = this.cont;
            final C7388f c7388f = C7388f.this;
            c1020p.m5893S(value, new Function1() { // from class: kv.e
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C7388f.a.m30885g(c7388f, this, (Throwable) obj);
                }
            });
        }

        @Override // eu.InterfaceC4681b
        @NotNull
        public CoroutineContext getContext() {
            return this.cont.getContext();
        }

        @Override // p019av.InterfaceC1012n
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo5836D(@NotNull AbstractC1003l0 abstractC1003l0, @NotNull Unit unit) {
            this.cont.mo5836D(abstractC1003l0, unit);
        }

        @Override // p019av.InterfaceC1012n
        /* JADX INFO: renamed from: i */
        public void mo5841i(@NotNull AbstractC1003l0 abstractC1003l0, @NotNull Throwable th2) {
            this.cont.mo5841i(abstractC1003l0, th2);
        }

        @Override // p019av.InterfaceC1012n
        /* JADX INFO: renamed from: j */
        public void mo5842j(@NotNull Function1<? super Throwable, Unit> handler) {
            this.cont.mo5842j(handler);
        }

        @Override // p019av.InterfaceC1012n
        @Nullable
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public <R extends Unit> Object mo5837J(@NotNull R value, @Nullable Object idempotent, @Nullable InterfaceC10125n<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation) {
            final C7388f c7388f = C7388f.this;
            Object objMo5837J = this.cont.mo5837J(value, idempotent, new InterfaceC10125n() { // from class: kv.d
                @Override // p369pu.InterfaceC10125n
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return C7388f.a.m30886m(c7388f, this, (Throwable) obj, (Unit) obj2, (CoroutineContext) obj3);
                }
            });
            if (objMo5837J != null) {
                C7388f.m30878z().set(C7388f.this, this.owner);
            }
            return objMo5837J;
        }

        @Override // p019av.InterfaceC1012n
        @Nullable
        /* JADX INFO: renamed from: l */
        public Object mo5843l(@NotNull Throwable exception) {
            return this.cont.mo5843l(exception);
        }

        @Override // eu.InterfaceC4681b
        public void resumeWith(@NotNull Object result) {
            this.cont.resumeWith(result);
        }

        @Override // p019av.InterfaceC1012n
        /* JADX INFO: renamed from: t */
        public boolean mo5844t(@Nullable Throwable cause) {
            return this.cont.mo5844t(cause);
        }
    }

    public C7388f(boolean z10) {
        super(1, z10 ? 1 : 0);
        this.owner$volatile = z10 ? null : C7389g.f28456a;
        this.onSelectCancellationUnlockConstructor = new InterfaceC10125n() { // from class: kv.b
            @Override // p369pu.InterfaceC10125n
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C7388f.m30873E(this.f28444a, (InterfaceC6932l) obj, obj2, obj3);
            }
        };
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ Object m30872C(C7388f c7388f, Object obj, InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM30881D;
        return (!c7388f.mo222e(obj) && (objM30881D = c7388f.m30881D(obj, interfaceC4681b)) == C5447c.m24843e()) ? objM30881D : Unit.f28062a;
    }

    /* JADX INFO: renamed from: E */
    public static final InterfaceC10125n m30873E(final C7388f c7388f, InterfaceC6932l interfaceC6932l, final Object obj, Object obj2) {
        return new InterfaceC10125n() { // from class: kv.c
            @Override // p369pu.InterfaceC10125n
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return C7388f.m30874F(this.f28445a, obj, (Throwable) obj3, obj4, (CoroutineContext) obj5);
            }
        };
    }

    /* JADX INFO: renamed from: F */
    public static final Unit m30874F(C7388f c7388f, Object obj, Throwable th2, Object obj2, CoroutineContext coroutineContext) {
        c7388f.mo223f(obj);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: z */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m30878z() {
        return f28451i;
    }

    /* JADX INFO: renamed from: A */
    public final int m30879A(Object owner) {
        while (m30880B()) {
            Object obj = f28451i.get(this);
            if (obj != C7389g.f28456a) {
                return obj == owner ? 1 : 2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: B */
    public boolean m30880B() {
        return m30905b() == 0;
    }

    /* JADX INFO: renamed from: D */
    public final Object m30881D(Object obj, InterfaceC4681b<? super Unit> interfaceC4681b) {
        C1020p c1020pM5926b = C1028r.m5926b(C5446b.m24841c(interfaceC4681b));
        try {
            m30907i(new a(c1020pM5926b, obj));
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

    /* JADX INFO: renamed from: G */
    public final int m30882G(Object owner) {
        while (!m30912t()) {
            if (owner == null) {
                return 1;
            }
            int iM30879A = m30879A(owner);
            if (iM30879A == 1) {
                return 2;
            }
            if (iM30879A == 2) {
                return 1;
            }
        }
        f28451i.set(this, owner);
        return 0;
    }

    @Override // p257kv.InterfaceC7383a
    @Nullable
    /* JADX INFO: renamed from: d */
    public Object mo221d(@Nullable Object obj, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return m30872C(this, obj, interfaceC4681b);
    }

    @Override // p257kv.InterfaceC7383a
    /* JADX INFO: renamed from: e */
    public boolean mo222e(@Nullable Object owner) {
        int iM30882G = m30882G(owner);
        if (iM30882G == 0) {
            return true;
        }
        if (iM30882G == 1) {
            return false;
        }
        if (iM30882G != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + owner).toString());
    }

    @Override // p257kv.InterfaceC7383a
    /* JADX INFO: renamed from: f */
    public void mo223f(@Nullable Object owner) {
        while (m30880B()) {
            Object obj = f28451i.get(this);
            if (obj != C7389g.f28456a) {
                if (obj != owner && owner != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj + ", but " + owner + " is expected").toString());
                }
                if (C13017b.m49676a(f28451i, this, obj, C7389g.f28456a)) {
                    m30904a();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    @NotNull
    public String toString() {
        return "Mutex@" + C1037t0.m5935b(this) + "[isLocked=" + m30880B() + ",owner=" + f28451i.get(this) + ']';
    }
}
