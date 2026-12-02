package p087dv;

import com.github.luben.zstd.BuildConfig;
import cv.EnumC3461a;
import cv.InterfaceC3482v;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import kotlin.AbstractC4692e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: dv.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BO\u0012(\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0012\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0094@¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0015\u0010\u0016R6\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m29992d2 = {"Ldv/b;", "T", "Ldv/f;", "Lkotlin/Function2;", "Lcv/v;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "block", "Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "capacity", "Lcv/a;", "onBufferOverflow", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/CoroutineContext;ILcv/a;)V", "scope", "d", "(Lcv/v;Leu/b;)Ljava/lang/Object;", "Lev/e;", "e", "(Lkotlin/coroutines/CoroutineContext;ILcv/a;)Lev/e;", "Lkotlin/jvm/functions/Function2;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C3908b<T> extends C3916f<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function2<InterfaceC3482v<? super T>, InterfaceC4681b<? super Unit>, Object> block;

    /* JADX INFO: renamed from: dv.b$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.CallbackFlowBuilder", m26366f = "Builders.kt", m26367l = {330}, m26368m = "collectTo")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f16509t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f16510u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C3908b<T> f16511v;

        /* JADX INFO: renamed from: w */
        public int f16512w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3908b<T> c3908b, InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
            this.f16511v = c3908b;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f16510u = obj;
            this.f16512w |= Integer.MIN_VALUE;
            return this.f16511v.mo19920d(null, this);
        }
    }

    public /* synthetic */ C3908b(Function2 function2, CoroutineContext coroutineContext, int i10, EnumC3461a enumC3461a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, (i11 & 2) != 0 ? C7242e.f28124a : coroutineContext, (i11 & 4) != 0 ? -2 : i10, (i11 & 8) != 0 ? EnumC3461a.SUSPEND : enumC3461a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p087dv.C3916f, kotlin.AbstractC4692e
    @Nullable
    /* JADX INFO: renamed from: d */
    public Object mo19920d(@NotNull InterfaceC3482v<? super T> interfaceC3482v, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        a aVar;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f16512w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16512w = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, interfaceC4681b);
            }
        } else {
            aVar = new a(this, interfaceC4681b);
        }
        Object obj = aVar.f16510u;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f16512w;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            aVar.f16509t = interfaceC3482v;
            aVar.f16512w = 1;
            if (super.mo19920d(interfaceC3482v, aVar) == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC3482v = (InterfaceC3482v) aVar.f16509t;
            C13947o.m52701b(obj);
        }
        if (interfaceC3482v.mo18377H()) {
            return Unit.f28062a;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    @Override // p087dv.C3916f, kotlin.AbstractC4692e
    @NotNull
    /* JADX INFO: renamed from: e */
    public AbstractC4692e<T> mo19921e(@NotNull CoroutineContext context, int capacity, @NotNull EnumC3461a onBufferOverflow) {
        return new C3908b(this.block, context, capacity, onBufferOverflow);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3908b(@NotNull Function2<? super InterfaceC3482v<? super T>, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2, @NotNull CoroutineContext coroutineContext, int i10, @NotNull EnumC3461a enumC3461a) {
        super(function2, coroutineContext, i10, enumC3461a);
        this.block = function2;
    }
}
