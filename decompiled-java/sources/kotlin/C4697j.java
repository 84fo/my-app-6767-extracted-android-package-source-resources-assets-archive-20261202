package kotlin;

import com.github.luben.zstd.BuildConfig;
import cv.C3480t;
import cv.EnumC3461a;
import cv.InterfaceC3482v;
import cv.InterfaceC3484x;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p087dv.InterfaceC3920h;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: ev.j */
/* JADX INFO: loaded from: classes2.dex */
@p638kotlin.Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B9\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0017\u001a\u00020\u00162\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0094@¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m29992d2 = {"Lev/j;", "T", "Lev/e;", BuildConfig.FLAVOR, "Ldv/h;", "flows", "Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "capacity", "Lcv/a;", "onBufferOverflow", "<init>", "(Ljava/lang/Iterable;Lkotlin/coroutines/CoroutineContext;ILcv/a;)V", "e", "(Lkotlin/coroutines/CoroutineContext;ILcv/a;)Lev/e;", "Lav/p0;", "scope", "Lcv/x;", "m", "(Lav/p0;)Lcv/x;", "Lcv/v;", BuildConfig.FLAVOR, "d", "(Lcv/v;Leu/b;)Ljava/lang/Object;", "Ljava/lang/Iterable;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C4697j<T> extends AbstractC4692e<T> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Iterable<InterfaceC3920h<T>> flows;

    /* JADX INFO: renamed from: ev.j$a */
    @p638kotlin.Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge$collectTo$2$1", m26366f = "Merge.kt", m26367l = {92}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super p638kotlin.Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f18932t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ InterfaceC3920h<T> f18933u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C4713z<T> f18934v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC3920h<? extends T> interfaceC3920h, C4713z<T> c4713z, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f18933u = interfaceC3920h;
            this.f18934v = c4713z;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<p638kotlin.Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new a(this.f18933u, this.f18934v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(p638kotlin.Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f18932t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3920h<T> interfaceC3920h = this.f18933u;
                C4713z<T> c4713z = this.f18934v;
                this.f18932t = 1;
                if (interfaceC3920h.collect(c4713z, this) == objM24843e) {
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
    }

    public /* synthetic */ C4697j(Iterable iterable, CoroutineContext coroutineContext, int i10, EnumC3461a enumC3461a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(iterable, (i11 & 2) != 0 ? C7242e.f28124a : coroutineContext, (i11 & 4) != 0 ? -2 : i10, (i11 & 8) != 0 ? EnumC3461a.SUSPEND : enumC3461a);
    }

    @Override // kotlin.AbstractC4692e
    @Nullable
    /* JADX INFO: renamed from: d */
    public Object mo19920d(@NotNull InterfaceC3482v<? super T> interfaceC3482v, @NotNull InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
        C4713z c4713z = new C4713z(interfaceC3482v);
        Iterator<InterfaceC3920h<T>> it = this.flows.iterator();
        while (it.hasNext()) {
            C0997k.m5804d(interfaceC3482v, null, null, new a(it.next(), c4713z, null), 3, null);
        }
        return p638kotlin.Unit.f28062a;
    }

    @Override // kotlin.AbstractC4692e
    @NotNull
    /* JADX INFO: renamed from: e */
    public AbstractC4692e<T> mo19921e(@NotNull CoroutineContext context, int capacity, @NotNull EnumC3461a onBufferOverflow) {
        return new C4697j(this.flows, context, capacity, onBufferOverflow);
    }

    @Override // kotlin.AbstractC4692e
    @NotNull
    /* JADX INFO: renamed from: m */
    public InterfaceC3484x<T> mo19930m(@NotNull InterfaceC1021p0 scope) {
        return C3480t.m18539c(scope, this.context, this.capacity, m22261j());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4697j(@NotNull Iterable<? extends InterfaceC3920h<? extends T>> iterable, @NotNull CoroutineContext coroutineContext, int i10, @NotNull EnumC3461a enumC3461a) {
        super(coroutineContext, i10, enumC3461a);
        this.flows = iterable;
    }
}
