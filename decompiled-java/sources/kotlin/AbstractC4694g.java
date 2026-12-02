package kotlin;

import com.github.luben.zstd.BuildConfig;
import cv.EnumC3461a;
import cv.InterfaceC3482v;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0993j0;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.coroutines.InterfaceC7241d;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ev.g */
/* JADX INFO: loaded from: classes2.dex */
@p638kotlin.Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B-\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH¤@¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0015\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0094@¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0017\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0096@¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ&\u0010\u001c\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e2\u0006\u0010\u001b\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001e¨\u0006\u001f"}, m29992d2 = {"Lev/g;", "S", "T", "Lev/e;", "Ldv/h;", "flow", "Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "capacity", "Lcv/a;", "onBufferOverflow", "<init>", "(Ldv/h;Lkotlin/coroutines/CoroutineContext;ILcv/a;)V", "Ldv/i;", "collector", BuildConfig.FLAVOR, "q", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "Lcv/v;", "scope", "d", "(Lcv/v;Leu/b;)Ljava/lang/Object;", "collect", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "newContext", "p", "(Ldv/i;Lkotlin/coroutines/CoroutineContext;Leu/b;)Ljava/lang/Object;", "Ldv/h;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC4694g<S, T> extends AbstractC4692e<T> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3920h<S> flow;

    /* JADX INFO: renamed from: ev.g$a */
    @p638kotlin.Metadata(m29991d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"T", "Ldv/i;", "it", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2", m26366f = "ChannelFlow.kt", m26367l = {148}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC3922i<? super T>, InterfaceC4681b<? super p638kotlin.Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f18909t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f18910u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC4694g<S, T> f18911v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC4694g<S, T> abstractC4694g, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f18911v = abstractC4694g;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<p638kotlin.Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f18911v, interfaceC4681b);
            aVar.f18910u = obj;
            return aVar;
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f18909t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3922i<? super T> interfaceC3922i = (InterfaceC3922i) this.f18910u;
                AbstractC4694g<S, T> abstractC4694g = this.f18911v;
                this.f18909t = 1;
                if (abstractC4694g.mo22272q(interfaceC3922i, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return p638kotlin.Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super T> interfaceC3922i, InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
            return ((a) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(p638kotlin.Unit.f28062a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC4694g(@NotNull InterfaceC3920h<? extends S> interfaceC3920h, @NotNull CoroutineContext coroutineContext, int i10, @NotNull EnumC3461a enumC3461a) {
        super(coroutineContext, i10, enumC3461a);
        this.flow = interfaceC3920h;
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ <S, T> Object m22269n(AbstractC4694g<S, T> abstractC4694g, InterfaceC3922i<? super T> interfaceC3922i, InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
        if (abstractC4694g.capacity == -3) {
            CoroutineContext context = interfaceC4681b.getContext();
            CoroutineContext coroutineContextM5728k = C0993j0.m5728k(context, abstractC4694g.context);
            if (Intrinsics.m30301c(coroutineContextM5728k, context)) {
                Object objMo22272q = abstractC4694g.mo22272q(interfaceC3922i, interfaceC4681b);
                return objMo22272q == C5447c.m24843e() ? objMo22272q : p638kotlin.Unit.f28062a;
            }
            InterfaceC7241d.Companion companion = InterfaceC7241d.INSTANCE;
            if (Intrinsics.m30301c(coroutineContextM5728k.get(companion), context.get(companion))) {
                Object objM22271p = abstractC4694g.m22271p(interfaceC3922i, coroutineContextM5728k, interfaceC4681b);
                return objM22271p == C5447c.m24843e() ? objM22271p : p638kotlin.Unit.f28062a;
            }
        }
        Object objCollect = super.collect(interfaceC3922i, interfaceC4681b);
        return objCollect == C5447c.m24843e() ? objCollect : p638kotlin.Unit.f28062a;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ <S, T> Object m22270o(AbstractC4694g<S, T> abstractC4694g, InterfaceC3482v<? super T> interfaceC3482v, InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
        Object objMo22272q = abstractC4694g.mo22272q(new C4713z(interfaceC3482v), interfaceC4681b);
        return objMo22272q == C5447c.m24843e() ? objMo22272q : p638kotlin.Unit.f28062a;
    }

    @Override // kotlin.AbstractC4692e, p087dv.InterfaceC3920h
    @Nullable
    public Object collect(@NotNull InterfaceC3922i<? super T> interfaceC3922i, @NotNull InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
        return m22269n(this, interfaceC3922i, interfaceC4681b);
    }

    @Override // kotlin.AbstractC4692e
    @Nullable
    /* JADX INFO: renamed from: d */
    public Object mo19920d(@NotNull InterfaceC3482v<? super T> interfaceC3482v, @NotNull InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
        return m22270o(this, interfaceC3482v, interfaceC4681b);
    }

    /* JADX INFO: renamed from: p */
    public final Object m22271p(InterfaceC3922i<? super T> interfaceC3922i, CoroutineContext coroutineContext, InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
        return C4693f.m22267d(coroutineContext, C4693f.m22268e(interfaceC3922i, interfaceC4681b.getContext()), null, new a(this, null), interfaceC4681b, 4, null);
    }

    @Nullable
    /* JADX INFO: renamed from: q */
    public abstract Object mo22272q(@NotNull InterfaceC3922i<? super T> interfaceC3922i, @NotNull InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b);

    @Override // kotlin.AbstractC4692e
    @NotNull
    public String toString() {
        return this.flow + " -> " + super.toString();
    }
}
