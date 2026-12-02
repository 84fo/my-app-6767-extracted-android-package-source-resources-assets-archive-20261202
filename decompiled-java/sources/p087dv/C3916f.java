package p087dv;

import com.github.luben.zstd.BuildConfig;
import cv.EnumC3461a;
import cv.InterfaceC3482v;
import eu.InterfaceC4681b;
import kotlin.AbstractC4692e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: dv.f */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0012\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BO\u0012(\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0014\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0094@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R6\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, m29992d2 = {"Ldv/f;", "T", "Lev/e;", "Lkotlin/Function2;", "Lcv/v;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "block", "Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "capacity", "Lcv/a;", "onBufferOverflow", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/CoroutineContext;ILcv/a;)V", "e", "(Lkotlin/coroutines/CoroutineContext;ILcv/a;)Lev/e;", "scope", "d", "(Lcv/v;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Lkotlin/jvm/functions/Function2;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public class C3916f<T> extends AbstractC4692e<T> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function2<InterfaceC3482v<? super T>, InterfaceC4681b<? super Unit>, Object> block;

    public /* synthetic */ C3916f(Function2 function2, CoroutineContext coroutineContext, int i10, EnumC3461a enumC3461a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, (i11 & 2) != 0 ? C7242e.f28124a : coroutineContext, (i11 & 4) != 0 ? -2 : i10, (i11 & 8) != 0 ? EnumC3461a.SUSPEND : enumC3461a);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ <T> Object m19932n(C3916f<T> c3916f, InterfaceC3482v<? super T> interfaceC3482v, InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objInvoke = c3916f.block.invoke(interfaceC3482v, interfaceC4681b);
        return objInvoke == C5447c.m24843e() ? objInvoke : Unit.f28062a;
    }

    @Override // kotlin.AbstractC4692e
    @Nullable
    /* JADX INFO: renamed from: d */
    public Object mo19920d(@NotNull InterfaceC3482v<? super T> interfaceC3482v, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return m19932n(this, interfaceC3482v, interfaceC4681b);
    }

    @Override // kotlin.AbstractC4692e
    @NotNull
    /* JADX INFO: renamed from: e */
    public AbstractC4692e<T> mo19921e(@NotNull CoroutineContext context, int capacity, @NotNull EnumC3461a onBufferOverflow) {
        return new C3916f(this.block, context, capacity, onBufferOverflow);
    }

    @Override // kotlin.AbstractC4692e
    @NotNull
    public String toString() {
        return "block[" + this.block + "] -> " + super.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3916f(@NotNull Function2<? super InterfaceC3482v<? super T>, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2, @NotNull CoroutineContext coroutineContext, int i10, @NotNull EnumC3461a enumC3461a) {
        super(coroutineContext, i10, enumC3461a);
        this.block = function2;
    }
}
