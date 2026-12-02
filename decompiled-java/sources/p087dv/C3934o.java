package p087dv;

import com.github.luben.zstd.BuildConfig;
import cv.EnumC3461a;
import kotlin.C4695h;
import kotlin.InterfaceC4704q;
import org.jetbrains.annotations.NotNull;
import p019av.InterfaceC0965d2;
import p638kotlin.Metadata;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: dv.o */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u000e\u0010\t\u001a\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"T", "Ldv/h;", BuildConfig.FLAVOR, "capacity", "Lcv/a;", "onBufferOverflow", "a", "(Ldv/h;ILcv/a;)Ldv/h;", "e", "(Ldv/h;)Ldv/h;", "Lkotlin/coroutines/CoroutineContext;", "context", "f", "(Ldv/h;Lkotlin/coroutines/CoroutineContext;)Ldv/h;", "c", BuildConfig.FLAVOR, "d", "(Lkotlin/coroutines/CoroutineContext;)V", "kotlinx-coroutines-core"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class C3934o {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <T> InterfaceC3920h<T> m20050a(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, int i10, @NotNull EnumC3461a enumC3461a) {
        if (i10 < 0 && i10 != -2 && i10 != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i10).toString());
        }
        if (i10 == -1 && enumC3461a != EnumC3461a.SUSPEND) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i10 == -1) {
            enumC3461a = EnumC3461a.DROP_OLDEST;
            i10 = 0;
        }
        int i11 = i10;
        EnumC3461a enumC3461a2 = enumC3461a;
        if (interfaceC3920h instanceof InterfaceC4704q) {
            return InterfaceC4704q.a.m22279a((InterfaceC4704q) interfaceC3920h, null, i11, enumC3461a2, 1, null);
        }
        return new C4695h(interfaceC3920h, null, i11, enumC3461a2, 2, null);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC3920h m20051b(InterfaceC3920h interfaceC3920h, int i10, EnumC3461a enumC3461a, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -2;
        }
        if ((i11 & 2) != 0) {
            enumC3461a = EnumC3461a.SUSPEND;
        }
        return C3924j.m20001b(interfaceC3920h, i10, enumC3461a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* JADX INFO: renamed from: c */
    public static final <T> InterfaceC3920h<T> m20052c(@NotNull InterfaceC3920h<? extends T> interfaceC3920h) {
        return interfaceC3920h instanceof InterfaceC3910c ? interfaceC3920h : new C3912d(interfaceC3920h);
    }

    /* JADX INFO: renamed from: d */
    public static final void m20053d(CoroutineContext coroutineContext) {
        if (coroutineContext.get(InterfaceC0965d2.INSTANCE) == null) {
            return;
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + coroutineContext).toString());
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final <T> InterfaceC3920h<T> m20054e(@NotNull InterfaceC3920h<? extends T> interfaceC3920h) {
        return m20051b(interfaceC3920h, -1, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* JADX INFO: renamed from: f */
    public static final <T> InterfaceC3920h<T> m20055f(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull CoroutineContext coroutineContext) {
        m20053d(coroutineContext);
        if (Intrinsics.m30301c(coroutineContext, C7242e.f28124a)) {
            return interfaceC3920h;
        }
        if (interfaceC3920h instanceof InterfaceC4704q) {
            return InterfaceC4704q.a.m22279a((InterfaceC4704q) interfaceC3920h, coroutineContext, 0, null, 6, null);
        }
        return new C4695h(interfaceC3920h, coroutineContext, 0, null, 12, null);
    }
}
