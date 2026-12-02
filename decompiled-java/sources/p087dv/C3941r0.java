package p087dv;

import com.github.luben.zstd.BuildConfig;
import cv.EnumC3461a;
import kotlin.C4707t;
import org.jetbrains.annotations.NotNull;
import p157gv.C6026e0;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: dv.r0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a=\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010\"\u0014\u0010\u0013\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, m29992d2 = {"T", "value", "Ldv/c0;", "a", "(Ljava/lang/Object;)Ldv/c0;", "Ldv/p0;", "Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "capacity", "Lcv/a;", "onBufferOverflow", "Ldv/h;", "d", "(Ldv/p0;Lkotlin/coroutines/CoroutineContext;ILcv/a;)Ldv/h;", "Lgv/e0;", "Lgv/e0;", "NONE", "b", "PENDING", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C3941r0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C6026e0 f16637a = new C6026e0("NONE");

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final C6026e0 f16638b = new C6026e0("PENDING");

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <T> InterfaceC3911c0<T> m20075a(T t8) {
        if (t8 == null) {
            t8 = (T) C4707t.f18965a;
        }
        return new C3939q0(t8);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final <T> InterfaceC3920h<T> m20078d(@NotNull InterfaceC3937p0<? extends T> interfaceC3937p0, @NotNull CoroutineContext coroutineContext, int i10, @NotNull EnumC3461a enumC3461a) {
        return (((i10 < 0 || i10 >= 2) && i10 != -2) || enumC3461a != EnumC3461a.DROP_OLDEST) ? C3923i0.m19976e(interfaceC3937p0, coroutineContext, i10, enumC3461a) : interfaceC3937p0;
    }
}
