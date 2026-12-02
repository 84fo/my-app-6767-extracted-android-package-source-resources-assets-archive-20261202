package p583y5;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.EnumC1029r0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p579y1.C13018c;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: y5.u */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aS\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a5\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\r*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"T", "Lkotlin/coroutines/CoroutineContext;", "context", "Lav/r0;", "start", "Lkotlin/Function2;", "Lav/p0;", "Leu/b;", BuildConfig.FLAVOR, "block", "Lpe/x;", "j", "(Lkotlin/coroutines/CoroutineContext;Lav/r0;Lkotlin/jvm/functions/Function2;)Lpe/x;", "V", "Ljava/util/concurrent/Executor;", BuildConfig.FLAVOR, "debugTag", "Lkotlin/Function0;", "f", "(Ljava/util/concurrent/Executor;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lpe/x;", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13130u {

    /* JADX INFO: renamed from: y5.u$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.work.ListenableFutureKt$launchFuture$1$2", m26366f = "ListenableFuture.kt", m26367l = {42}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f48156t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f48157u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Function2<InterfaceC1021p0, InterfaceC4681b<? super T>, Object> f48158v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C13018c.a<T> f48159w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super T>, ? extends Object> function2, C13018c.a<T> aVar, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f48158v = function2;
            this.f48159w = aVar;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f48158v, this.f48159w, interfaceC4681b);
            aVar.f48157u = obj;
            return aVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to y5.u$a for r3v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // gu.AbstractC6004a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = p140fu.C5447c.m24843e()
                int r1 = r3.f48156t
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                p634zt.C13947o.m52701b(r4)     // Catch: java.lang.Throwable -> Lf java.util.concurrent.CancellationException -> L37
                goto L2b
            Lf:
                r4 = move-exception
                goto L31
            L11:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r0)
                throw r4
            L19:
                p634zt.C13947o.m52701b(r4)
                java.lang.Object r4 = r3.f48157u
                av.p0 r4 = (p019av.InterfaceC1021p0) r4
                kotlin.jvm.functions.Function2<av.p0, eu.b<? super T>, java.lang.Object> r1 = r3.f48158v     // Catch: java.lang.Throwable -> Lf java.util.concurrent.CancellationException -> L37
                r3.f48156t = r2     // Catch: java.lang.Throwable -> Lf java.util.concurrent.CancellationException -> L37
                java.lang.Object r4 = r1.invoke(r4, r3)     // Catch: java.lang.Throwable -> Lf java.util.concurrent.CancellationException -> L37
                if (r4 != r0) goto L2b
                return r0
            L2b:
                y1.c$a<T> r0 = r3.f48159w     // Catch: java.lang.Throwable -> Lf java.util.concurrent.CancellationException -> L37
                r0.m49680c(r4)     // Catch: java.lang.Throwable -> Lf java.util.concurrent.CancellationException -> L37
                goto L3c
            L31:
                y1.c$a<T> r0 = r3.f48159w
                r0.m49683f(r4)
                goto L3c
            L37:
                y1.c$a<T> r4 = r3.f48159w
                r4.m49681d()
            L3c:
                kotlin.Unit r4 = p638kotlin.Unit.f28062a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: p583y5.C13130u.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static final <V> InterfaceFutureC10017x<V> m50171f(@NotNull final Executor executor, @NotNull final String debugTag, @NotNull final Function0<? extends V> block) {
        Intrinsics.checkNotNullParameter(executor, "<this>");
        Intrinsics.checkNotNullParameter(debugTag, "debugTag");
        Intrinsics.checkNotNullParameter(block, "block");
        InterfaceFutureC10017x<V> interfaceFutureC10017xM49677a = C13018c.m49677a(new C13018c.c() { // from class: y5.r
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C13130u.m50172g(executor, debugTag, block, aVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceFutureC10017xM49677a, "getFuture(...)");
        return interfaceFutureC10017xM49677a;
    }

    /* JADX INFO: renamed from: g */
    public static final Object m50172g(Executor executor, String str, final Function0 function0, final C13018c.a completer) {
        Intrinsics.checkNotNullParameter(completer, "completer");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        completer.m49678a(new Runnable() { // from class: y5.s
            @Override // java.lang.Runnable
            public final void run() {
                C13130u.m50173h(atomicBoolean);
            }
        }, EnumC13104h.INSTANCE);
        executor.execute(new Runnable() { // from class: y5.t
            @Override // java.lang.Runnable
            public final void run() {
                C13130u.m50174i(atomicBoolean, completer, function0);
            }
        });
        return str;
    }

    /* JADX INFO: renamed from: h */
    public static final void m50173h(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    /* JADX INFO: renamed from: i */
    public static final void m50174i(AtomicBoolean atomicBoolean, C13018c.a aVar, Function0 function0) {
        if (atomicBoolean.get()) {
            return;
        }
        try {
            aVar.m49680c(function0.invoke());
        } catch (Throwable th2) {
            aVar.m49683f(th2);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public static final <T> InterfaceFutureC10017x<T> m50175j(@NotNull final CoroutineContext context, @NotNull final EnumC1029r0 start, @NotNull final Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super T>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(block, "block");
        InterfaceFutureC10017x<T> interfaceFutureC10017xM49677a = C13018c.m49677a(new C13018c.c() { // from class: y5.p
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C13130u.m50177l(context, start, block, aVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceFutureC10017xM49677a, "getFuture(...)");
        return interfaceFutureC10017xM49677a;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ InterfaceFutureC10017x m50176k(CoroutineContext coroutineContext, EnumC1029r0 enumC1029r0, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = C7242e.f28124a;
        }
        if ((i10 & 2) != 0) {
            enumC1029r0 = EnumC1029r0.DEFAULT;
        }
        return m50175j(coroutineContext, enumC1029r0, function2);
    }

    /* JADX INFO: renamed from: l */
    public static final Object m50177l(CoroutineContext coroutineContext, EnumC1029r0 enumC1029r0, Function2 function2, C13018c.a completer) {
        Intrinsics.checkNotNullParameter(completer, "completer");
        final InterfaceC0965d2 interfaceC0965d2 = (InterfaceC0965d2) coroutineContext.get(InterfaceC0965d2.INSTANCE);
        completer.m49678a(new Runnable() { // from class: y5.q
            @Override // java.lang.Runnable
            public final void run() {
                C13130u.m50178m(interfaceC0965d2);
            }
        }, EnumC13104h.INSTANCE);
        return C0997k.m5804d(C1025q0.m5911a(coroutineContext), null, enumC1029r0, new a(function2, completer, null), 1, null);
    }

    /* JADX INFO: renamed from: m */
    public static final void m50178m(InterfaceC0965d2 interfaceC0965d2) {
        if (interfaceC0965d2 != null) {
            InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
        }
    }
}
