package p087dv;

import com.github.luben.zstd.BuildConfig;
import cv.EnumC3461a;
import eu.InterfaceC4681b;
import kotlin.InterfaceC4704q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC0965d2;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: dv.e0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0096A¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00028\u00008\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m29992d2 = {"Ldv/e0;", "T", "Ldv/p0;", "Ldv/c;", "Lev/q;", "flow", "Lav/d2;", "job", "<init>", "(Ldv/p0;Lav/d2;)V", "Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "capacity", "Lcv/a;", "onBufferOverflow", "Ldv/h;", "g", "(Lkotlin/coroutines/CoroutineContext;ILcv/a;)Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "b", "Lav/d2;", "getValue", "()Ljava/lang/Object;", "value", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C3915e0<T> implements InterfaceC3937p0<T>, InterfaceC3910c<T>, InterfaceC4704q<T> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC3937p0<T> f16523a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final InterfaceC0965d2 job;

    /* JADX WARN: Multi-variable type inference failed */
    public C3915e0(@NotNull InterfaceC3937p0<? extends T> interfaceC3937p0, @Nullable InterfaceC0965d2 interfaceC0965d2) {
        this.f16523a = interfaceC3937p0;
        this.job = interfaceC0965d2;
    }

    @Override // p087dv.InterfaceC3919g0, p087dv.InterfaceC3920h
    @Nullable
    public Object collect(@NotNull InterfaceC3922i<? super T> interfaceC3922i, @NotNull InterfaceC4681b<?> interfaceC4681b) {
        return this.f16523a.collect(interfaceC3922i, interfaceC4681b);
    }

    @Override // kotlin.InterfaceC4704q
    @NotNull
    /* JADX INFO: renamed from: g */
    public InterfaceC3920h<T> mo19926g(@NotNull CoroutineContext context, int capacity, @NotNull EnumC3461a onBufferOverflow) {
        return C3941r0.m20078d(this, context, capacity, onBufferOverflow);
    }

    @Override // p087dv.InterfaceC3937p0
    public T getValue() {
        return this.f16523a.getValue();
    }
}
