package p582y4;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6011h;
import gu.InterfaceC6009f;
import java.util.concurrent.RejectedExecutionException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0956b3;
import p019av.C0987i;
import p019av.C1020p;
import p019av.InterfaceC1012n;
import p019av.InterfaceC1021p0;
import p140fu.C5446b;
import p140fu.C5447c;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.coroutines.InterfaceC7241d;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y4.x */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a8\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0080@¢\u0006\u0004\b\u0006\u0010\u0007\u001a>\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\bH\u0082@¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\u0010\u001a\u00020\u000f*\u00020\u00012\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a8\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0080@¢\u0006\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, m29992d2 = {"R", "Ly4/u;", "Lkotlin/Function1;", "Leu/b;", BuildConfig.FLAVOR, "block", "e", "(Ly4/u;Lkotlin/jvm/functions/Function1;Leu/b;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lav/p0;", "transactionBlock", "d", "(Ly4/u;Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "Lkotlin/coroutines/d;", "dispatcher", "Lkotlin/coroutines/CoroutineContext;", "c", "(Ly4/u;Lkotlin/coroutines/d;)Lkotlin/coroutines/CoroutineContext;", "b", "room-runtime"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "androidx/room/RoomDatabaseKt")
public final /* synthetic */ class C13087x {

    /* JADX INFO: renamed from: y4.x$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC1012n<R> f48019a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC13084u f48020b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Function2<InterfaceC1021p0, InterfaceC4681b<? super R>, Object> f48021c;

        /* JADX INFO: renamed from: y4.x$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
        @InterfaceC6009f(m26365c = "androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1", m26366f = "RoomDatabase.android.kt", m26367l = {2087}, m26368m = "invokeSuspend")
        public static final class C14278a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f48022t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f48023u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ AbstractC13084u f48024v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ InterfaceC1012n<R> f48025w;

            /* JADX INFO: renamed from: x */
            public final /* synthetic */ Function2<InterfaceC1021p0, InterfaceC4681b<? super R>, Object> f48026x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C14278a(AbstractC13084u abstractC13084u, InterfaceC1012n<? super R> interfaceC1012n, Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super R>, ? extends Object> function2, InterfaceC4681b<? super C14278a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f48024v = abstractC13084u;
                this.f48025w = interfaceC1012n;
                this.f48026x = function2;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                C14278a c14278a = new C14278a(this.f48024v, this.f48025w, this.f48026x, interfaceC4681b);
                c14278a.f48023u = obj;
                return c14278a;
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((C14278a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                InterfaceC4681b interfaceC4681b;
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f48022t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    CoroutineContext.Element element = ((InterfaceC1021p0) this.f48023u).getCoroutineContext().get(InterfaceC7241d.INSTANCE);
                    Intrinsics.checkNotNull(element);
                    CoroutineContext coroutineContextM50060c = C13087x.m50060c(this.f48024v, (InterfaceC7241d) element);
                    InterfaceC4681b interfaceC4681b2 = this.f48025w;
                    C13946n.Companion companion = C13946n.INSTANCE;
                    Function2<InterfaceC1021p0, InterfaceC4681b<? super R>, Object> function2 = this.f48026x;
                    this.f48023u = interfaceC4681b2;
                    this.f48022t = 1;
                    obj = C0987i.m5707g(coroutineContextM50060c, function2, this);
                    if (obj == objM24843e) {
                        return objM24843e;
                    }
                    interfaceC4681b = interfaceC4681b2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC4681b = (InterfaceC4681b) this.f48023u;
                    C13947o.m52701b(obj);
                }
                interfaceC4681b.resumeWith(C13946n.m52691b(obj));
                return Unit.f28062a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC1012n<? super R> interfaceC1012n, AbstractC13084u abstractC13084u, Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super R>, ? extends Object> function2) {
            this.f48019a = interfaceC1012n;
            this.f48020b = abstractC13084u;
            this.f48021c = function2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                C0987i.m5705e(this.f48019a.getContext().minusKey(InterfaceC7241d.INSTANCE), new C14278a(this.f48020b, this.f48019a, this.f48021c, null));
            } catch (Throwable th2) {
                this.f48019a.mo5844t(th2);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: y4.x$b */
    @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m29992d2 = {"R", "Lav/p0;", "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1", m26366f = "RoomDatabase.android.kt", m26367l = {2058}, m26368m = "invokeSuspend")
    public static final class b<R> extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super R>, Object> {

        /* JADX INFO: renamed from: t */
        public int f48027t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f48028u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Function1<InterfaceC4681b<? super R>, Object> f48029v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super InterfaceC4681b<? super R>, ? extends Object> function1, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f48029v = function1;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            b bVar = new b(this.f48029v, interfaceC4681b);
            bVar.f48028u = obj;
            return bVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super R> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f48027t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            if (((InterfaceC1021p0) this.f48028u).getCoroutineContext().get(C13057c0.INSTANCE) == null) {
                throw new IllegalStateException("Expected a TransactionElement in the CoroutineContext but none was found.");
            }
            Function1<InterfaceC4681b<? super R>, Object> function1 = this.f48029v;
            this.f48027t = 1;
            Object objInvoke = function1.invoke(this);
            return objInvoke == objM24843e ? objM24843e : objInvoke;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final <R> Object m50059b(@NotNull AbstractC13084u abstractC13084u, @NotNull Function1<? super InterfaceC4681b<? super R>, ? extends Object> function1, @NotNull InterfaceC4681b<? super R> interfaceC4681b) {
        if ((!abstractC13084u.m49996F() || !abstractC13084u.m50003M() || !abstractC13084u.m49997G()) && interfaceC4681b.getContext().get(C13088y.f48030a) != null) {
            return C13085v.m50054e(abstractC13084u, function1, interfaceC4681b);
        }
        return function1.invoke(interfaceC4681b);
    }

    /* JADX INFO: renamed from: c */
    public static final CoroutineContext m50060c(AbstractC13084u abstractC13084u, InterfaceC7241d interfaceC7241d) {
        CoroutineContext coroutineContextPlus = interfaceC7241d.plus(new C13057c0(interfaceC7241d));
        return coroutineContextPlus.plus(C0956b3.m5594a(abstractC13084u.m49992B(), coroutineContextPlus));
    }

    /* JADX INFO: renamed from: d */
    public static final <R> Object m50061d(AbstractC13084u abstractC13084u, Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super R>, ? extends Object> function2, InterfaceC4681b<? super R> interfaceC4681b) {
        C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
        c1020p.m5884G();
        try {
            abstractC13084u.m49994D().execute(new a(c1020p, abstractC13084u, function2));
        } catch (RejectedExecutionException e10) {
            c1020p.mo5844t(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e10));
        }
        Object objM5908y = c1020p.m5908y();
        if (objM5908y == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5908y;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public static final <R> Object m50062e(@NotNull AbstractC13084u abstractC13084u, @NotNull Function1<? super InterfaceC4681b<? super R>, ? extends Object> function1, @NotNull InterfaceC4681b<? super R> interfaceC4681b) {
        b bVar = new b(function1, null);
        C13057c0 c13057c0 = (C13057c0) interfaceC4681b.getContext().get(C13057c0.INSTANCE);
        InterfaceC7241d transactionDispatcher = c13057c0 != null ? c13057c0.getTransactionDispatcher() : null;
        return transactionDispatcher != null ? C0987i.m5707g(transactionDispatcher, bVar, interfaceC4681b) : m50061d(abstractC13084u, bVar, interfaceC4681b);
    }
}
