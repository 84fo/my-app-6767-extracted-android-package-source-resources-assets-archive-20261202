package p057cp;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import ls.InterfaceC7689j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p277ln.InterfaceC7633o;
import p509vo.IdConfig;
import p634zt.C13933d;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;
import sn.C11029h0;
import sn.ImageLightCondition;
import sn.InterfaceC11063w0;

/* JADX INFO: renamed from: cp.a, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u0000 )2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003:\u0003\u000e\u0010$B#\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00020\r2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\r2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, m29992d2 = {"Lcp/a;", "Lln/o;", "Lcp/d;", "Lls/j;", "Landroid/content/Context;", "context", "Lsn/h0;", "governmentIdFeed", "Lvo/d3$e;", "side", "<init>", "(Landroid/content/Context;Lsn/h0;Lvo/d3$e;)V", "otherWorker", BuildConfig.FLAVOR, "a", "(Lln/o;)Z", "c", "(Lls/j;)Z", "Ldv/h;", "run", "()Ldv/h;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "Lsn/w0;", "it", "Lcp/a$c;", "f", "(Lsn/w0;)Lcp/a$c;", "b", "Landroid/content/Context;", "Lsn/h0;", "d", "Lvo/d3$e;", "e", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final /* data */ class GovernmentIdHintWorker implements InterfaceC7633o<InterfaceC3433d>, InterfaceC7689j<InterfaceC3433d> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final C11029h0 governmentIdFeed;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final IdConfig.e side;

    /* JADX INFO: renamed from: cp.a$b */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, m29992d2 = {"Lcp/a$b;", BuildConfig.FLAVOR, "Lvo/d3$e;", "side", "Lcp/a;", "a", "(Lvo/d3$e;)Lcp/a;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface b {
        @NotNull
        /* JADX INFO: renamed from: a */
        GovernmentIdHintWorker mo18266a(@NotNull IdConfig.e side);
    }

    /* JADX INFO: renamed from: cp.a$c, reason: from toString */
    @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m29992d2 = {"Lcp/a$c;", BuildConfig.FLAVOR, "Lcp/d;", "hint", BuildConfig.FLAVOR, "minDurationMs", "<init>", "(Lcp/d;J)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Lcp/d;", "()Lcp/d;", "b", "J", "()J", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class HintEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC3433d hint;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long minDurationMs;

        public HintEvent(@NotNull InterfaceC3433d hint, long j10) {
            Intrinsics.checkNotNullParameter(hint, "hint");
            this.hint = hint;
            this.minDurationMs = j10;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final InterfaceC3433d getHint() {
            return this.hint;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getMinDurationMs() {
            return this.minDurationMs;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HintEvent)) {
                return false;
            }
            HintEvent hintEvent = (HintEvent) other;
            return Intrinsics.m30301c(this.hint, hintEvent.hint) && this.minDurationMs == hintEvent.minDurationMs;
        }

        public int hashCode() {
            return (this.hint.hashCode() * 31) + Long.hashCode(this.minDurationMs);
        }

        @NotNull
        public String toString() {
            return "HintEvent(hint=" + this.hint + ", minDurationMs=" + this.minDurationMs + ")";
        }
    }

    /* JADX INFO: renamed from: cp.a$d */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Lcp/d;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.live_hint.GovernmentIdHintWorker$run$1", m26366f = "GovernmentIdHintWorker.kt", m26367l = {98}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC3922i<? super InterfaceC3433d>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f15004t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f15005u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC3920h<HintEvent> f15006v;

        /* JADX INFO: renamed from: cp.a$d$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3922i<InterfaceC3433d> f15007a;

            /* JADX INFO: renamed from: cp.a$d$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.live_hint.GovernmentIdHintWorker$run$1$1", m26366f = "GovernmentIdHintWorker.kt", m26367l = {99, MlKitException.MODEL_INCOMPATIBLE_WITH_TFLITE}, m26368m = "emit")
            public static final class C14026a extends AbstractC6007d {

                /* JADX INFO: renamed from: t */
                public Object f15008t;

                /* JADX INFO: renamed from: u */
                public /* synthetic */ Object f15009u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ a<T> f15010v;

                /* JADX INFO: renamed from: w */
                public int f15011w;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C14026a(a<? super T> aVar, InterfaceC4681b<? super C14026a> interfaceC4681b) {
                    super(interfaceC4681b);
                    this.f15010v = aVar;
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    this.f15009u = obj;
                    this.f15011w |= Integer.MIN_VALUE;
                    return this.f15010v.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC3922i<? super InterfaceC3433d> interfaceC3922i) {
                this.f15007a = interfaceC3922i;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:27:0x0073, code lost:
            
                if (p019av.C1061z0.m5964b(r4, r0) == r1) goto L28;
             */
            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(HintEvent hintEvent, InterfaceC4681b<? super Unit> interfaceC4681b) {
                C14026a c14026a;
                if (interfaceC4681b instanceof C14026a) {
                    c14026a = (C14026a) interfaceC4681b;
                    int i10 = c14026a.f15011w;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c14026a.f15011w = i10 - Integer.MIN_VALUE;
                    } else {
                        c14026a = new C14026a(this, interfaceC4681b);
                    }
                } else {
                    c14026a = new C14026a(this, interfaceC4681b);
                }
                Object obj = c14026a.f15009u;
                Object objM24843e = C5447c.m24843e();
                int i11 = c14026a.f15011w;
                if (i11 == 0) {
                    C13947o.m52701b(obj);
                    InterfaceC3922i<InterfaceC3433d> interfaceC3922i = this.f15007a;
                    InterfaceC3433d hint = hintEvent != null ? hintEvent.getHint() : null;
                    c14026a.f15008t = hintEvent;
                    c14026a.f15011w = 1;
                    if (interfaceC3922i.emit(hint, c14026a) != objM24843e) {
                    }
                    return objM24843e;
                }
                if (i11 == 1) {
                    hintEvent = (HintEvent) c14026a.f15008t;
                    C13947o.m52701b(obj);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                return Unit.f28062a;
                long jM30409d = C7285d.m30409d(hintEvent != null ? hintEvent.getMinDurationMs() : 0L, 33L);
                c14026a.f15008t = C6015l.m26378a(hintEvent);
                c14026a.f15011w = 2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC3920h<HintEvent> interfaceC3920h, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f15006v = interfaceC3920h;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            d dVar = new d(this.f15006v, interfaceC4681b);
            dVar.f15005u = obj;
            return dVar;
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f15005u;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f15004t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3920h interfaceC3920hM20010k = C3924j.m20010k(this.f15006v);
                a aVar = new a(interfaceC3922i);
                this.f15005u = C6015l.m26378a(interfaceC3922i);
                this.f15004t = 1;
                if (interfaceC3920hM20010k.collect(aVar, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super InterfaceC3433d> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: cp.a$e */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Lcp/a$c;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.live_hint.GovernmentIdHintWorker$run$hintFlow$1", m26366f = "GovernmentIdHintWorker.kt", m26367l = {82}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<InterfaceC3922i<? super HintEvent>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f15012t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f15013u;

        /* JADX INFO: renamed from: cp.a$e$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3922i<HintEvent> f15015a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ GovernmentIdHintWorker f15016b;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC3922i<? super HintEvent> interfaceC3922i, GovernmentIdHintWorker governmentIdHintWorker) {
                this.f15015a = interfaceC3922i;
                this.f15016b = governmentIdHintWorker;
            }

            @Override // p087dv.InterfaceC3922i
            public final Object emit(Object obj, InterfaceC4681b<? super Unit> interfaceC4681b) {
                Object value = ((C13946n) obj).getValue();
                InterfaceC3922i<HintEvent> interfaceC3922i = this.f15015a;
                GovernmentIdHintWorker governmentIdHintWorker = this.f15016b;
                if (C13946n.m52694e(value) == null) {
                    Object objEmit = interfaceC3922i.emit(governmentIdHintWorker.m18265f((InterfaceC11063w0) value), interfaceC4681b);
                    if (objEmit == C5447c.m24843e()) {
                        return objEmit;
                    }
                } else {
                    Object objEmit2 = interfaceC3922i.emit(null, interfaceC4681b);
                    if (objEmit2 == C5447c.m24843e()) {
                        return objEmit2;
                    }
                }
                return Unit.f28062a;
            }
        }

        public e(InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            e eVar = GovernmentIdHintWorker.this.new e(interfaceC4681b);
            eVar.f15013u = obj;
            return eVar;
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f15013u;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f15012t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C11029h0 c11029h0 = GovernmentIdHintWorker.this.governmentIdFeed;
                a aVar = new a(interfaceC3922i, GovernmentIdHintWorker.this);
                this.f15013u = C6015l.m26378a(interfaceC3922i);
                this.f15012t = 1;
                if (c11029h0.collect(aVar, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            throw new C13933d();
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super HintEvent> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((e) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public GovernmentIdHintWorker(@NotNull Context context, @NotNull C11029h0 governmentIdFeed, @NotNull IdConfig.e side) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(governmentIdFeed, "governmentIdFeed");
        Intrinsics.checkNotNullParameter(side, "side");
        this.context = context;
        this.governmentIdFeed = governmentIdFeed;
        this.side = side;
    }

    @Override // p277ln.InterfaceC7633o
    /* JADX INFO: renamed from: a */
    public boolean mo16662a(@NotNull InterfaceC7633o<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return (otherWorker instanceof GovernmentIdHintWorker) && ((GovernmentIdHintWorker) otherWorker).side == this.side;
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: b */
    public boolean mo16663b(@NotNull InterfaceC7689j<?> interfaceC7689j) {
        return super.mo16663b(interfaceC7689j);
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: c */
    public boolean mo16664c(@NotNull InterfaceC7689j<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return (otherWorker instanceof GovernmentIdHintWorker) && ((GovernmentIdHintWorker) otherWorker).side == this.side;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GovernmentIdHintWorker)) {
            return false;
        }
        GovernmentIdHintWorker governmentIdHintWorker = (GovernmentIdHintWorker) other;
        return Intrinsics.m30301c(this.context, governmentIdHintWorker.context) && Intrinsics.m30301c(this.governmentIdFeed, governmentIdHintWorker.governmentIdFeed) && this.side == governmentIdHintWorker.side;
    }

    /* JADX INFO: renamed from: f */
    public final HintEvent m18265f(InterfaceC11063w0 it) {
        if (it instanceof InterfaceC11063w0.ParsedIdSide) {
            return new HintEvent(C3434e.f15020a, 1000L);
        }
        ImageLightCondition imageLightCondition = it.getImageLightCondition();
        if (imageLightCondition == null) {
            return null;
        }
        boolean z10 = imageLightCondition.getRmsContrast() < 0.2d || imageLightCondition.getLowHighContrast() < 0.2d;
        boolean z11 = imageLightCondition.getRmsContrast() > 0.3d && imageLightCondition.getLowHighContrast() > 0.5d;
        if ((imageLightCondition.getLuminosity() >= 0.34d || z11) && (imageLightCondition.getLuminosity() >= 0.45d || !z10)) {
            return null;
        }
        return new HintEvent(C3435f.f15021a, 1000L);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.governmentIdFeed.hashCode()) * 31) + this.side.hashCode();
    }

    @Override // p277ln.InterfaceC7633o, ls.InterfaceC7689j
    @NotNull
    public InterfaceC3920h<InterfaceC3433d> run() {
        return C3924j.m20012m(C3924j.m20022w(new d(C3924j.m20022w(new e(null)), null)));
    }

    @NotNull
    public String toString() {
        return "GovernmentIdHintWorker(context=" + this.context + ", governmentIdFeed=" + this.governmentIdFeed + ", side=" + this.side + ")";
    }
}
