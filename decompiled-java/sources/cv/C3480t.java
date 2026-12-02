package cv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6011h;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0993j0;
import p019av.C1020p;
import p019av.EnumC1029r0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1012n;
import p019av.InterfaceC1021p0;
import p140fu.C5446b;
import p140fu.C5447c;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: cv.t */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a(\u0010\u0004\u001a\u00020\u0002*\u0006\u0012\u0002\b\u00030\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005\u001a_\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\u0004\b\u0000\u0010\u0006*\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2*\b\u0001\u0010\u0003\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0093\u0001\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\u0004\b\u0000\u0010\u0006*\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u001e\b\u0002\u0010\u0019\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0016j\u0004\u0018\u0001`\u00182*\b\u0001\u0010\u0003\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\fH\u0000¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m29992d2 = {"Lcv/v;", "Lkotlin/Function0;", BuildConfig.FLAVOR, "block", "a", "(Lcv/v;Lkotlin/jvm/functions/Function0;Leu/b;)Ljava/lang/Object;", "E", "Lav/p0;", "Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "capacity", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, "Lcv/x;", "c", "(Lav/p0;Lkotlin/coroutines/CoroutineContext;ILkotlin/jvm/functions/Function2;)Lcv/x;", "Lcv/a;", "onBufferOverflow", "Lav/r0;", "start", "Lkotlin/Function1;", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CompletionHandler;", "onCompletion", "b", "(Lav/p0;Lkotlin/coroutines/CoroutineContext;ILcv/a;Lav/r0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)Lcv/x;", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C3480t {

    /* JADX INFO: renamed from: cv.t$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.channels.ProduceKt", m26366f = "Produce.kt", m26367l = {302}, m26368m = "awaitClose")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f15124t;

        /* JADX INFO: renamed from: u */
        public Object f15125u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f15126v;

        /* JADX INFO: renamed from: w */
        public int f15127w;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f15126v = obj;
            this.f15127w |= Integer.MIN_VALUE;
            return C3480t.m18537a(null, null, this);
        }
    }

    /* JADX INFO: renamed from: cv.t$b */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class b implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC1012n<Unit> f15128a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC1012n<? super Unit> interfaceC1012n) {
            this.f15128a = interfaceC1012n;
        }

        /* JADX INFO: renamed from: a */
        public final void m18542a(Throwable th2) {
            InterfaceC1012n<Unit> interfaceC1012n = this.f15128a;
            C13946n.Companion companion = C13946n.INSTANCE;
            interfaceC1012n.resumeWith(C13946n.m52691b(Unit.f28062a));
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
            m18542a(th2);
            return Unit.f28062a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final Object m18537a(@NotNull InterfaceC3482v<?> interfaceC3482v, @NotNull Function0<Unit> function0, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        a aVar;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f15127w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f15127w = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object obj = aVar.f15126v;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f15127w;
        try {
            if (i11 == 0) {
                C13947o.m52701b(obj);
                if (aVar.getContext().get(InterfaceC0965d2.INSTANCE) != interfaceC3482v) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                }
                aVar.f15124t = interfaceC3482v;
                aVar.f15125u = function0;
                aVar.f15127w = 1;
                C1020p c1020p = new C1020p(C5446b.m24841c(aVar), 1);
                c1020p.m5884G();
                interfaceC3482v.mo18433q(new b(c1020p));
                Object objM5908y = c1020p.m5908y();
                if (objM5908y == C5447c.m24843e()) {
                    C6011h.m26375c(aVar);
                }
                if (objM5908y == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function0 = (Function0) aVar.f15125u;
                C13947o.m52701b(obj);
            }
            function0.invoke();
            return Unit.f28062a;
        } catch (Throwable th2) {
            function0.invoke();
            throw th2;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final <E> InterfaceC3484x<E> m18538b(@NotNull InterfaceC1021p0 interfaceC1021p0, @NotNull CoroutineContext coroutineContext, int i10, @NotNull EnumC3461a enumC3461a, @NotNull EnumC1029r0 enumC1029r0, @Nullable Function1<? super Throwable, Unit> function1, @NotNull Function2<? super InterfaceC3482v<? super E>, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2) {
        C3481u c3481u = new C3481u(C0993j0.m5727j(interfaceC1021p0, coroutineContext), C3470j.m18500b(i10, enumC3461a, null, 4, null));
        if (function1 != null) {
            c3481u.mo5619o(function1);
        }
        c3481u.m5572W0(enumC1029r0, c3481u, function2);
        return c3481u;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final <E> InterfaceC3484x<E> m18539c(@NotNull InterfaceC1021p0 interfaceC1021p0, @NotNull CoroutineContext coroutineContext, int i10, @NotNull Function2<? super InterfaceC3482v<? super E>, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2) {
        return m18538b(interfaceC1021p0, coroutineContext, i10, EnumC3461a.SUSPEND, EnumC1029r0.DEFAULT, null, function2);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ InterfaceC3484x m18540d(InterfaceC1021p0 interfaceC1021p0, CoroutineContext coroutineContext, int i10, EnumC3461a enumC3461a, EnumC1029r0 enumC1029r0, Function1 function1, Function2 function2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            coroutineContext = C7242e.f28124a;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            enumC3461a = EnumC3461a.SUSPEND;
        }
        if ((i11 & 8) != 0) {
            enumC1029r0 = EnumC1029r0.DEFAULT;
        }
        if ((i11 & 16) != 0) {
            function1 = null;
        }
        Function1 function3 = function1;
        return m18538b(interfaceC1021p0, coroutineContext, i10, enumC3461a, enumC1029r0, function3, function2);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ InterfaceC3484x m18541e(InterfaceC1021p0 interfaceC1021p0, CoroutineContext coroutineContext, int i10, Function2 function2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            coroutineContext = C7242e.f28124a;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return m18539c(interfaceC1021p0, coroutineContext, i10, function2);
    }
}
