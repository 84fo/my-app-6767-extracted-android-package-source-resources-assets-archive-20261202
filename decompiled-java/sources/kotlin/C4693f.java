package kotlin;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6004a;
import gu.C6011h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5446b;
import p140fu.C5447c;
import p157gv.C6040l0;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7260h0;

/* JADX INFO: renamed from: ev.f */
/* JADX INFO: loaded from: classes2.dex */
@p638kotlin.Metadata(m29991d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001aZ\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00028\u00012\b\b\u0002\u0010\u000e\u001a\u00020\r2\"\u0010\u0011\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000fH\u0080@¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"T", "Ldv/h;", "Lev/e;", "b", "(Ldv/h;)Lev/e;", "Ldv/i;", "Lkotlin/coroutines/CoroutineContext;", "emitContext", "e", "(Ldv/i;Lkotlin/coroutines/CoroutineContext;)Ldv/i;", "V", "newContext", "value", BuildConfig.FLAVOR, "countOrElement", "Lkotlin/Function2;", "Leu/b;", "block", "c", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C4693f {
    @NotNull
    /* JADX INFO: renamed from: b */
    public static final <T> AbstractC4692e<T> m22265b(@NotNull InterfaceC3920h<? extends T> interfaceC3920h) {
        AbstractC4692e<T> abstractC4692e = interfaceC3920h instanceof AbstractC4692e ? (AbstractC4692e) interfaceC3920h : null;
        if (abstractC4692e == null) {
            return new C4695h(interfaceC3920h, null, 0, null, 14, null);
        }
        return abstractC4692e;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static final <T, V> Object m22266c(@NotNull CoroutineContext coroutineContext, V v8, @NotNull Object obj, @NotNull Function2<? super V, ? super InterfaceC4681b<? super T>, ? extends Object> function2, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        Object objM26458i = C6040l0.m26458i(coroutineContext, obj);
        try {
            C4686a0 c4686a0 = new C4686a0(interfaceC4681b, coroutineContext);
            Object objM24842d = !(function2 instanceof AbstractC6004a) ? C5446b.m24842d(function2, v8, c4686a0) : ((Function2) C7260h0.m30364e(function2, 2)).invoke(v8, c4686a0);
            C6040l0.m26455f(coroutineContext, objM26458i);
            if (objM24842d == C5447c.m24843e()) {
                C6011h.m26375c(interfaceC4681b);
            }
            return objM24842d;
        } catch (Throwable th2) {
            C6040l0.m26455f(coroutineContext, objM26458i);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Object m22267d(CoroutineContext coroutineContext, Object obj, Object obj2, Function2 function2, InterfaceC4681b interfaceC4681b, int i10, Object obj3) {
        if ((i10 & 4) != 0) {
            obj2 = C6040l0.m26456g(coroutineContext);
        }
        return m22266c(coroutineContext, obj, obj2, function2, interfaceC4681b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static final <T> InterfaceC3922i<T> m22268e(InterfaceC3922i<? super T> interfaceC3922i, CoroutineContext coroutineContext) {
        return ((interfaceC3922i instanceof C4713z) || (interfaceC3922i instanceof C4706s)) ? interfaceC3922i : new C4690c0(interfaceC3922i, coroutineContext);
    }
}
