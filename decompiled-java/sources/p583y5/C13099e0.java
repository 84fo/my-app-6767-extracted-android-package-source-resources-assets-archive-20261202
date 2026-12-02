package p583y5;

import androidx.p637lifecycle.C0685d0;
import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import p579y1.C13018c;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: y5.e0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Ly5/l0;", "tracer", BuildConfig.FLAVOR, "label", "Ljava/util/concurrent/Executor;", "executor", "Lkotlin/Function0;", BuildConfig.FLAVOR, "block", "Ly5/a0;", "c", "(Ly5/l0;Ljava/lang/String;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)Ly5/a0;", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13099e0 {
    @NotNull
    /* JADX INFO: renamed from: c */
    public static final InterfaceC13091a0 m50097c(@NotNull final InterfaceC13113l0 tracer, @NotNull final String label, @NotNull final Executor executor, @NotNull final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(tracer, "tracer");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(block, "block");
        final C0685d0 c0685d0 = new C0685d0(InterfaceC13091a0.f48037b);
        InterfaceFutureC10017x interfaceFutureC10017xM49677a = C13018c.m49677a(new C13018c.c() { // from class: y5.c0
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C13099e0.m50098d(executor, tracer, label, block, c0685d0, aVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceFutureC10017xM49677a, "getFuture(...)");
        return new C13093b0(c0685d0, interfaceFutureC10017xM49677a);
    }

    /* JADX INFO: renamed from: d */
    public static final Unit m50098d(Executor executor, final InterfaceC13113l0 interfaceC13113l0, final String str, final Function0 function0, final C0685d0 c0685d0, final C13018c.a completer) {
        Intrinsics.checkNotNullParameter(completer, "completer");
        executor.execute(new Runnable() { // from class: y5.d0
            @Override // java.lang.Runnable
            public final void run() {
                C13099e0.m50099e(interfaceC13113l0, str, function0, c0685d0, completer);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e */
    public static final void m50099e(InterfaceC13113l0 interfaceC13113l0, String str, Function0 function0, C0685d0 c0685d0, C13018c.a aVar) {
        boolean zIsEnabled = interfaceC13113l0.isEnabled();
        if (zIsEnabled) {
            try {
                interfaceC13113l0.mo50072a(str);
            } catch (Throwable th2) {
                if (zIsEnabled) {
                    interfaceC13113l0.mo50075d();
                }
                throw th2;
            }
        }
        try {
            function0.invoke();
            InterfaceC13091a0.b.c cVar = InterfaceC13091a0.f48036a;
            c0685d0.mo3599m(cVar);
            aVar.m49680c(cVar);
        } catch (Throwable th3) {
            c0685d0.mo3599m(new InterfaceC13091a0.b.a(th3));
            aVar.m49683f(th3);
        }
        Unit unit = Unit.f28062a;
        if (zIsEnabled) {
            interfaceC13113l0.mo50075d();
        }
    }
}
