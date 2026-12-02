package kotlin;

import com.github.luben.zstd.BuildConfig;
import cv.EnumC3461a;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: ev.h */
/* JADX INFO: loaded from: classes2.dex */
@p638kotlin.Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0094@¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m29992d2 = {"Lev/h;", "T", "Lev/g;", "Ldv/h;", "flow", "Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "capacity", "Lcv/a;", "onBufferOverflow", "<init>", "(Ldv/h;Lkotlin/coroutines/CoroutineContext;ILcv/a;)V", "Lev/e;", "e", "(Lkotlin/coroutines/CoroutineContext;ILcv/a;)Lev/e;", "i", "()Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "q", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C4695h<T> extends AbstractC4694g<T, T> {
    public /* synthetic */ C4695h(InterfaceC3920h interfaceC3920h, CoroutineContext coroutineContext, int i10, EnumC3461a enumC3461a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC3920h, (i11 & 2) != 0 ? C7242e.f28124a : coroutineContext, (i11 & 4) != 0 ? -3 : i10, (i11 & 8) != 0 ? EnumC3461a.SUSPEND : enumC3461a);
    }

    @Override // kotlin.AbstractC4692e
    @NotNull
    /* JADX INFO: renamed from: e */
    public AbstractC4692e<T> mo19921e(@NotNull CoroutineContext context, int capacity, @NotNull EnumC3461a onBufferOverflow) {
        return new C4695h(this.flow, context, capacity, onBufferOverflow);
    }

    @Override // kotlin.AbstractC4692e
    @NotNull
    /* JADX INFO: renamed from: i */
    public InterfaceC3920h<T> mo19929i() {
        return (InterfaceC3920h<T>) this.flow;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.AbstractC4694g
    @Nullable
    /* JADX INFO: renamed from: q */
    public Object mo22272q(@NotNull InterfaceC3922i<? super T> interfaceC3922i, @NotNull InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
        Object objCollect = this.flow.collect((InterfaceC3922i<? super S>) interfaceC3922i, interfaceC4681b);
        return objCollect == C5447c.m24843e() ? objCollect : p638kotlin.Unit.f28062a;
    }

    public C4695h(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull CoroutineContext coroutineContext, int i10, @NotNull EnumC3461a enumC3461a) {
        super(interfaceC3920h, coroutineContext, i10, enumC3461a);
    }
}
