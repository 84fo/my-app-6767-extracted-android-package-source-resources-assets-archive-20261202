package androidx.work;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C0985h2;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p579y1.C13020e;
import p583y5.C13110k;
import p583y5.C13130u;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import pe.InterfaceFutureC10017x;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001:\u0001\"B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH¦@¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\rJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\u0018\u0010\u000bJ\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR \u0010\u001d\u001a\u00020\u001c8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b!\u0010\u001a\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, m29992d2 = {"Landroidx/work/CoroutineWorker;", "Landroidx/work/c;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lpe/x;", "Landroidx/work/c$a;", "startWork", "()Lpe/x;", "doWork", "(Leu/b;)Ljava/lang/Object;", "Ly5/k;", "getForegroundInfo", "Landroidx/work/b;", "data", BuildConfig.FLAVOR, "setProgress", "(Landroidx/work/b;Leu/b;)Ljava/lang/Object;", "foregroundInfo", "setForeground", "(Ly5/k;Leu/b;)Ljava/lang/Object;", "getForegroundInfoAsync", "onStopped", "()V", "Landroidx/work/WorkerParameters;", "Lav/l0;", "coroutineContext", "Lav/l0;", "getCoroutineContext", "()Lav/l0;", "getCoroutineContext$annotations", "a", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class CoroutineWorker extends AbstractC0839c {

    @NotNull
    private final AbstractC1003l0 coroutineContext;

    @NotNull
    private final WorkerParameters params;

    /* JADX INFO: renamed from: androidx.work.CoroutineWorker$a */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m29992d2 = {"Landroidx/work/CoroutineWorker$a;", "Lav/l0;", "<init>", "()V", "Lkotlin/coroutines/CoroutineContext;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", BuildConfig.FLAVOR, "I", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", BuildConfig.FLAVOR, "N", "(Lkotlin/coroutines/CoroutineContext;)Z", "d", "Lav/l0;", "getDispatcher", "()Lav/l0;", "dispatcher", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class C0833a extends AbstractC1003l0 {

        /* JADX INFO: renamed from: c */
        @NotNull
        public static final C0833a f3809c = new C0833a();

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final AbstractC1003l0 dispatcher = C0979g1.m5661a();

        @Override // p019av.AbstractC1003l0
        /* JADX INFO: renamed from: I */
        public void mo4963I(@NotNull CoroutineContext context, @NotNull Runnable block) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(block, "block");
            dispatcher.mo4963I(context, block);
        }

        @Override // p019av.AbstractC1003l0
        /* JADX INFO: renamed from: N */
        public boolean mo4964N(@NotNull CoroutineContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return dispatcher.mo4964N(context);
        }
    }

    /* JADX INFO: renamed from: androidx.work.CoroutineWorker$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Ly5/k;", "<anonymous>", "(Lav/p0;)Ly5/k;"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.work.CoroutineWorker$getForegroundInfoAsync$1", m26366f = "CoroutineWorker.kt", m26367l = {121}, m26368m = "invokeSuspend")
    public static final class C0834b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super C13110k>, Object> {

        /* JADX INFO: renamed from: t */
        public int f3811t;

        public C0834b(InterfaceC4681b<? super C0834b> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return CoroutineWorker.this.new C0834b(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13110k> interfaceC4681b) {
            return ((C0834b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f3811t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            CoroutineWorker coroutineWorker = CoroutineWorker.this;
            this.f3811t = 1;
            Object foregroundInfo = coroutineWorker.getForegroundInfo(this);
            return foregroundInfo == objM24843e ? objM24843e : foregroundInfo;
        }
    }

    /* JADX INFO: renamed from: androidx.work.CoroutineWorker$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Landroidx/work/c$a;", "<anonymous>", "(Lav/p0;)Landroidx/work/c$a;"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.work.CoroutineWorker$startWork$1", m26366f = "CoroutineWorker.kt", m26367l = {67}, m26368m = "invokeSuspend")
    public static final class C0835c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super AbstractC0839c.a>, Object> {

        /* JADX INFO: renamed from: t */
        public int f3813t;

        public C0835c(InterfaceC4681b<? super C0835c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return CoroutineWorker.this.new C0835c(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) {
            return ((C0835c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f3813t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            CoroutineWorker coroutineWorker = CoroutineWorker.this;
            this.f3813t = 1;
            Object objDoWork = coroutineWorker.doWork(this);
            return objDoWork == objM24843e ? objM24843e : objDoWork;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(@NotNull Context appContext, @NotNull WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
        this.coroutineContext = C0833a.f3809c;
    }

    public static /* synthetic */ void getCoroutineContext$annotations() {
    }

    public static /* synthetic */ Object getForegroundInfo$suspendImpl(CoroutineWorker coroutineWorker, InterfaceC4681b<? super C13110k> interfaceC4681b) {
        throw new IllegalStateException("Not implemented");
    }

    @Nullable
    public abstract Object doWork(@NotNull InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b);

    @NotNull
    public AbstractC1003l0 getCoroutineContext() {
        return this.coroutineContext;
    }

    @Nullable
    public Object getForegroundInfo(@NotNull InterfaceC4681b<? super C13110k> interfaceC4681b) {
        return getForegroundInfo$suspendImpl(this, interfaceC4681b);
    }

    @Override // androidx.work.AbstractC0839c
    @NotNull
    public final InterfaceFutureC10017x<C13110k> getForegroundInfoAsync() {
        return C13130u.m50176k(getCoroutineContext().plus(C0985h2.m5687b(null, 1, null)), null, new C0834b(null), 2, null);
    }

    @Override // androidx.work.AbstractC0839c
    public final void onStopped() {
        super.onStopped();
    }

    @Nullable
    public final Object setForeground(@NotNull C13110k c13110k, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) throws Throwable {
        InterfaceFutureC10017x<Void> foregroundAsync = setForegroundAsync(c13110k);
        Intrinsics.checkNotNullExpressionValue(foregroundAsync, "setForegroundAsync(...)");
        Object objM49688b = C13020e.m49688b(foregroundAsync, interfaceC4681b);
        return objM49688b == C5447c.m24843e() ? objM49688b : Unit.f28062a;
    }

    @Nullable
    public final Object setProgress(@NotNull C0838b c0838b, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) throws Throwable {
        InterfaceFutureC10017x<Void> progressAsync = setProgressAsync(c0838b);
        Intrinsics.checkNotNullExpressionValue(progressAsync, "setProgressAsync(...)");
        Object objM49688b = C13020e.m49688b(progressAsync, interfaceC4681b);
        return objM49688b == C5447c.m24843e() ? objM49688b : Unit.f28062a;
    }

    @Override // androidx.work.AbstractC0839c
    @NotNull
    public final InterfaceFutureC10017x<AbstractC0839c.a> startWork() {
        CoroutineContext coroutineContext = !Intrinsics.m30301c(getCoroutineContext(), C0833a.f3809c) ? getCoroutineContext() : this.params.m4984l();
        Intrinsics.checkNotNull(coroutineContext);
        return C13130u.m50176k(coroutineContext.plus(C0985h2.m5687b(null, 1, null)), null, new C0835c(null), 2, null);
    }
}
