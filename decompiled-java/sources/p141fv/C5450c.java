package p141fv;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;
import org.jetbrains.annotations.NotNull;
import p019av.C1030r1;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1049w0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: fv.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\b\u001a\u00020\u0007*\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"T", "Lav/w0;", "Ljava/util/concurrent/CompletableFuture;", "c", "(Lav/w0;)Ljava/util/concurrent/CompletableFuture;", "Lav/d2;", "future", BuildConfig.FLAVOR, "e", "(Lav/d2;Ljava/util/concurrent/CompletableFuture;)V", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C5450c {

    /* JADX INFO: renamed from: fv.c$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a implements Function2 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC0965d2 f21360a;

        public a(InterfaceC0965d2 interfaceC0965d2) {
            this.f21360a = interfaceC0965d2;
        }

        /* JADX INFO: renamed from: a */
        public final void m24850a(Object obj, Throwable th2) {
            InterfaceC0965d2 interfaceC0965d2 = this.f21360a;
            CancellationException cancellationExceptionM5931a = null;
            if (th2 != null) {
                cancellationExceptionM5931a = th2 instanceof CancellationException ? (CancellationException) th2 : null;
                if (cancellationExceptionM5931a == null) {
                    cancellationExceptionM5931a = C1030r1.m5931a("CompletableFuture was completed exceptionally", th2);
                }
            }
            interfaceC0965d2.mo5615c(cancellationExceptionM5931a);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m24850a(obj, (Throwable) obj2);
            return Unit.f28062a;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final <T> CompletableFuture<T> m24846c(@NotNull final InterfaceC1049w0<? extends T> interfaceC1049w0) {
        final CompletableFuture<T> completableFuture = new CompletableFuture<>();
        m24848e(interfaceC1049w0, completableFuture);
        interfaceC1049w0.mo5619o(new Function1() { // from class: fv.a
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5450c.m24847d(completableFuture, interfaceC1049w0, (Throwable) obj);
            }
        });
        return completableFuture;
    }

    /* JADX INFO: renamed from: d */
    public static final Unit m24847d(CompletableFuture completableFuture, InterfaceC1049w0 interfaceC1049w0, Throwable th2) {
        try {
            completableFuture.complete(interfaceC1049w0.mo5953f());
        } catch (Throwable th3) {
            completableFuture.completeExceptionally(th3);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e */
    public static final void m24848e(InterfaceC0965d2 interfaceC0965d2, CompletableFuture<?> completableFuture) {
        final a aVar = new a(interfaceC0965d2);
        completableFuture.handle(new BiFunction() { // from class: fv.b
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return C5450c.m24849f(aVar, obj, (Throwable) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public static final Unit m24849f(Function2 function2, Object obj, Throwable th2) {
        return (Unit) function2.invoke(obj, th2);
    }
}
