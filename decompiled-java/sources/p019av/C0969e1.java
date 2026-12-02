package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import p157gv.C6033i;
import p157gv.C6035j;
import p157gv.C6040l0;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: av.e1 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\u000b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000e\"\u0018\u0010\u0011\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0018\u0010\u0013\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, m29992d2 = {"T", "Lav/d1;", BuildConfig.FLAVOR, "mode", BuildConfig.FLAVOR, "a", "(Lav/d1;I)V", "Leu/b;", "delegate", BuildConfig.FLAVOR, "undispatched", "d", "(Lav/d1;Leu/b;Z)V", "e", "(Lav/d1;)V", "b", "(I)Z", "isCancellableMode", "c", "isReusableMode", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0969e1 {
    /* JADX INFO: renamed from: a */
    public static final <T> void m5644a(@NotNull AbstractC0964d1<? super T> abstractC0964d1, int i10) {
        InterfaceC4681b<? super T> interfaceC4681bMo5609e = abstractC0964d1.mo5609e();
        boolean z10 = i10 == 4;
        if (z10 || !(interfaceC4681bMo5609e instanceof C6033i) || m5645b(i10) != m5645b(abstractC0964d1.resumeMode)) {
            m5647d(abstractC0964d1, interfaceC4681bMo5609e, z10);
            return;
        }
        C6033i c6033i = (C6033i) interfaceC4681bMo5609e;
        AbstractC1003l0 abstractC1003l0 = c6033i.dispatcher;
        CoroutineContext context = c6033i.getContext();
        if (C6035j.m26438d(abstractC1003l0, context)) {
            C6035j.m26437c(abstractC1003l0, context, abstractC0964d1);
        } else {
            m5648e(abstractC0964d1);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m5645b(int i10) {
        return i10 == 1 || i10 == 2;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m5646c(int i10) {
        return i10 == 2;
    }

    /* JADX INFO: renamed from: d */
    public static final <T> void m5647d(@NotNull AbstractC0964d1<? super T> abstractC0964d1, @NotNull InterfaceC4681b<? super T> interfaceC4681b, boolean z10) {
        Object objMo5611g;
        Object objMo5613k = abstractC0964d1.mo5613k();
        Throwable thMo5610f = abstractC0964d1.mo5610f(objMo5613k);
        if (thMo5610f != null) {
            C13946n.Companion companion = C13946n.INSTANCE;
            objMo5611g = C13947o.m52700a(thMo5610f);
        } else {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objMo5611g = abstractC0964d1.mo5611g(objMo5613k);
        }
        Object objM52691b = C13946n.m52691b(objMo5611g);
        if (!z10) {
            interfaceC4681b.resumeWith(objM52691b);
            return;
        }
        Intrinsics.m30302d(interfaceC4681b, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C6033i c6033i = (C6033i) interfaceC4681b;
        InterfaceC4681b<T> interfaceC4681b2 = c6033i.continuation;
        Object obj = c6033i.countOrElement;
        CoroutineContext context = interfaceC4681b2.getContext();
        Object objM26458i = C6040l0.m26458i(context, obj);
        C0991i3<?> c0991i3M5730m = objM26458i != C6040l0.f23304a ? C0993j0.m5730m(interfaceC4681b2, context, objM26458i) : null;
        try {
            c6033i.continuation.resumeWith(objM52691b);
            Unit unit = Unit.f28062a;
        } finally {
            if (c0991i3M5730m == null || c0991i3M5730m.m5713Y0()) {
                C6040l0.m26455f(context, objM26458i);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m5648e(AbstractC0964d1<?> abstractC0964d1) {
        AbstractC1009m1 abstractC1009m1M5605b = C0961c3.f4322a.m5605b();
        if (abstractC1009m1M5605b.m5829i0()) {
            abstractC1009m1M5605b.m5826d0(abstractC0964d1);
            return;
        }
        abstractC1009m1M5605b.m5828f0(true);
        try {
            m5647d(abstractC0964d1, abstractC0964d1.mo5609e(), true);
            do {
            } while (abstractC1009m1M5605b.m5832s0());
        } catch (Throwable th2) {
            try {
                abstractC0964d1.m5612h(th2);
            } finally {
                abstractC1009m1M5605b.m5824Y(true);
            }
        }
    }
}
