package p408r4;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1049w0;
import p579y1.C13018c;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.Intrinsics;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: r4.b */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"T", "Lav/w0;", BuildConfig.FLAVOR, "tag", "Lpe/x;", "b", "(Lav/w0;Ljava/lang/Object;)Lpe/x;", "ads-adservices-java_release"}, m29993k = 2, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C10586b {

    /* JADX INFO: renamed from: r4.b$a */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"T", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "a", "(Ljava/lang/Throwable;)V"}, m29993k = 3, m29994mv = {1, 8, 0})
    public static final class a extends AbstractC7267m implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C13018c.a<T> f39543i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC1049w0<T> f39544j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C13018c.a<T> aVar, InterfaceC1049w0<? extends T> interfaceC1049w0) {
            super(1);
            this.f39543i = aVar;
            this.f39544j = interfaceC1049w0;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX INFO: renamed from: a */
        public final void m41874a(Throwable th2) {
            if (th2 == null) {
                this.f39543i.m49680c((T) this.f39544j.mo5953f());
            } else if (th2 instanceof CancellationException) {
                this.f39543i.m49681d();
            } else {
                this.f39543i.m49683f(th2);
            }
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
            m41874a(th2);
            return Unit.f28062a;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final <T> InterfaceFutureC10017x<T> m41871b(@NotNull final InterfaceC1049w0<? extends T> interfaceC1049w0, @Nullable final Object obj) {
        Intrinsics.checkNotNullParameter(interfaceC1049w0, "<this>");
        InterfaceFutureC10017x<T> interfaceFutureC10017xM49677a = C13018c.m49677a(new C13018c.c() { // from class: r4.a
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C10586b.m41873d(interfaceC1049w0, obj, aVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceFutureC10017xM49677a, "getFuture { completer ->…      }\n        tag\n    }");
        return interfaceFutureC10017xM49677a;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ InterfaceFutureC10017x m41872c(InterfaceC1049w0 interfaceC1049w0, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = "Deferred.asListenableFuture";
        }
        return m41871b(interfaceC1049w0, obj);
    }

    /* JADX INFO: renamed from: d */
    public static final Object m41873d(InterfaceC1049w0 this_asListenableFuture, Object obj, C13018c.a completer) {
        Intrinsics.checkNotNullParameter(this_asListenableFuture, "$this_asListenableFuture");
        Intrinsics.checkNotNullParameter(completer, "completer");
        this_asListenableFuture.mo5619o(new a(completer, this_asListenableFuture));
        return obj;
    }
}
