package p157gv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import p019av.AbstractC1003l0;
import p019av.AbstractC1009m1;
import p019av.C0954b1;
import p019av.C0961c3;
import p019av.C0968e0;
import p019av.C0991i3;
import p019av.C0993j0;
import p019av.InterfaceC0965d2;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: gv.j */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a'\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a-\u0010\u0010\u001a\u00020\u0006\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u00028\u00000\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0013\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u00060\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u0019\u001a\u00020\u00158\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017¨\u0006\u001a"}, m29992d2 = {"Lav/l0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "runnable", BuildConfig.FLAVOR, "c", "(Lav/l0;Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", BuildConfig.FLAVOR, "d", "(Lav/l0;Lkotlin/coroutines/CoroutineContext;)Z", "T", "Leu/b;", "Lzt/n;", "result", "b", "(Leu/b;Ljava/lang/Object;)V", "Lgv/i;", "e", "(Lgv/i;)Z", "Lgv/e0;", "a", "Lgv/e0;", "UNDEFINED", "REUSABLE_CLAIMED", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6035j {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C6026e0 f23293a = new C6026e0("UNDEFINED");

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final C6026e0 f23294b = new C6026e0("REUSABLE_CLAIMED");

    /* JADX INFO: renamed from: b */
    public static final <T> void m26436b(@NotNull InterfaceC4681b<? super T> interfaceC4681b, @NotNull Object obj) throws C0954b1 {
        if (!(interfaceC4681b instanceof C6033i)) {
            interfaceC4681b.resumeWith(obj);
            return;
        }
        C6033i c6033i = (C6033i) interfaceC4681b;
        Object objM5642b = C0968e0.m5642b(obj);
        if (m26438d(c6033i.dispatcher, c6033i.getContext())) {
            c6033i._state = objM5642b;
            c6033i.resumeMode = 1;
            m26437c(c6033i.dispatcher, c6033i.getContext(), c6033i);
            return;
        }
        AbstractC1009m1 abstractC1009m1M5605b = C0961c3.f4322a.m5605b();
        if (abstractC1009m1M5605b.m5829i0()) {
            c6033i._state = objM5642b;
            c6033i.resumeMode = 1;
            abstractC1009m1M5605b.m5826d0(c6033i);
            return;
        }
        abstractC1009m1M5605b.m5828f0(true);
        try {
            InterfaceC0965d2 interfaceC0965d2 = (InterfaceC0965d2) c6033i.getContext().get(InterfaceC0965d2.INSTANCE);
            if (interfaceC0965d2 == null || interfaceC0965d2.mo5574b()) {
                InterfaceC4681b<T> interfaceC4681b2 = c6033i.continuation;
                Object obj2 = c6033i.countOrElement;
                CoroutineContext context = interfaceC4681b2.getContext();
                Object objM26458i = C6040l0.m26458i(context, obj2);
                C0991i3<?> c0991i3M5730m = objM26458i != C6040l0.f23304a ? C0993j0.m5730m(interfaceC4681b2, context, objM26458i) : null;
                try {
                    c6033i.continuation.resumeWith(obj);
                    Unit unit = Unit.f28062a;
                    if (c0991i3M5730m == null || c0991i3M5730m.m5713Y0()) {
                        C6040l0.m26455f(context, objM26458i);
                    }
                } catch (Throwable th2) {
                    if (c0991i3M5730m == null || c0991i3M5730m.m5713Y0()) {
                        C6040l0.m26455f(context, objM26458i);
                    }
                    throw th2;
                }
            } else {
                CancellationException cancellationExceptionMo5618k = interfaceC0965d2.mo5618k();
                c6033i.mo5608a(objM5642b, cancellationExceptionMo5618k);
                C13946n.Companion companion = C13946n.INSTANCE;
                c6033i.resumeWith(C13946n.m52691b(C13947o.m52700a(cancellationExceptionMo5618k)));
            }
            while (abstractC1009m1M5605b.m5832s0()) {
            }
        } catch (Throwable th3) {
            try {
                c6033i.m5612h(th3);
            } finally {
                abstractC1009m1M5605b.m5824Y(true);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m26437c(@NotNull AbstractC1003l0 abstractC1003l0, @NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) throws C0954b1 {
        try {
            abstractC1003l0.mo4963I(coroutineContext, runnable);
        } catch (Throwable th2) {
            throw new C0954b1(th2, abstractC1003l0, coroutineContext);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m26438d(@NotNull AbstractC1003l0 abstractC1003l0, @NotNull CoroutineContext coroutineContext) throws C0954b1 {
        try {
            return abstractC1003l0.mo4964N(coroutineContext);
        } catch (Throwable th2) {
            throw new C0954b1(th2, abstractC1003l0, coroutineContext);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m26439e(@NotNull C6033i<? super Unit> c6033i) {
        Unit unit = Unit.f28062a;
        AbstractC1009m1 abstractC1009m1M5605b = C0961c3.f4322a.m5605b();
        if (abstractC1009m1M5605b.m5830k0()) {
            return false;
        }
        if (abstractC1009m1M5605b.m5829i0()) {
            c6033i._state = unit;
            c6033i.resumeMode = 1;
            abstractC1009m1M5605b.m5826d0(c6033i);
            return true;
        }
        abstractC1009m1M5605b.m5828f0(true);
        try {
            c6033i.run();
            do {
            } while (abstractC1009m1M5605b.m5832s0());
        } catch (Throwable th2) {
            try {
                c6033i.m5612h(th2);
            } finally {
                abstractC1009m1M5605b.m5824Y(true);
            }
        }
        return false;
    }
}
