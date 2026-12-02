package p583y5;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import p579y1.C13018c;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: y5.z0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"T", "Ljava/util/concurrent/Executor;", "Lkotlin/Function0;", "block", "Lpe/x;", "e", "(Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)Lpe/x;", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13141z0 {
    /* JADX INFO: renamed from: e */
    public static final <T> InterfaceFutureC10017x<T> m50205e(final Executor executor, final Function0<? extends T> function0) {
        InterfaceFutureC10017x<T> interfaceFutureC10017xM49677a = C13018c.m49677a(new C13018c.c() { // from class: y5.w0
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C13141z0.m50206f(executor, function0, aVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceFutureC10017xM49677a, "getFuture(...)");
        return interfaceFutureC10017xM49677a;
    }

    /* JADX INFO: renamed from: f */
    public static final Unit m50206f(Executor executor, final Function0 function0, final C13018c.a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        it.m49678a(new Runnable() { // from class: y5.x0
            @Override // java.lang.Runnable
            public final void run() {
                C13141z0.m50207g(atomicBoolean);
            }
        }, EnumC13104h.INSTANCE);
        executor.execute(new Runnable() { // from class: y5.y0
            @Override // java.lang.Runnable
            public final void run() {
                C13141z0.m50208h(atomicBoolean, it, function0);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: g */
    public static final void m50207g(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    /* JADX INFO: renamed from: h */
    public static final void m50208h(AtomicBoolean atomicBoolean, C13018c.a aVar, Function0 function0) {
        if (atomicBoolean.get()) {
            return;
        }
        try {
            aVar.m49680c(function0.invoke());
        } catch (Throwable th2) {
            aVar.m49683f(th2);
        }
    }
}
