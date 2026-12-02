package p019av;

import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: av.a2 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a.\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0007\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"T", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlin/Function0;", "block", "b", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function0;Leu/b;)Ljava/lang/Object;", "coroutineContext", "d", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0950a2 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: av.a2$a */
    @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m29992d2 = {"T", "Lav/p0;", "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.InterruptibleKt$runInterruptible$2", m26366f = "Interruptible.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class a<T> extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super T>, Object> {

        /* JADX INFO: renamed from: t */
        public int f4307t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f4308u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Function0<T> f4309v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function0<? extends T> function0, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f4309v = function0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f4309v, interfaceC4681b);
            aVar.f4308u = obj;
            return aVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super T> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f4307t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return C0950a2.m5582d(((InterfaceC1021p0) this.f4308u).getCoroutineContext(), this.f4309v);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final <T> Object m5580b(@NotNull CoroutineContext coroutineContext, @NotNull Function0<? extends T> function0, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        return C0987i.m5707g(coroutineContext, new a(function0, null), interfaceC4681b);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m5581c(CoroutineContext coroutineContext, Function0 function0, InterfaceC4681b interfaceC4681b, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = C7242e.f28124a;
        }
        return m5580b(coroutineContext, function0, interfaceC4681b);
    }

    /* JADX INFO: renamed from: d */
    public static final <T> T m5582d(CoroutineContext coroutineContext, Function0<? extends T> function0) throws Throwable {
        try {
            C0966d3 c0966d3 = new C0966d3();
            c0966d3.m5628C(C0980g2.m5674j(coroutineContext));
            try {
                return function0.invoke();
            } finally {
                c0966d3.m5629z();
            }
        } catch (InterruptedException e10) {
            throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e10);
        }
    }
}
