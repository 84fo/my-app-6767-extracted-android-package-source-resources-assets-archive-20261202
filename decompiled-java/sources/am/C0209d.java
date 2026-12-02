package am;

import com.github.luben.zstd.BuildConfig;
import com.roblox.protocols.systemdialogplatforminterface.generated.ISystemDialogCallback;
import com.roblox.protocols.systemdialogplatforminterface.generated.SystemDialogContext;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.UnaryOperator;
import org.jetbrains.annotations.NotNull;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p340ok.C9721q;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: am.d */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\nJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m29992d2 = {"Lam/d;", "Lcom/roblox/protocols/systemdialogplatforminterface/generated/ISystemDialogCallback;", "Lav/p0;", "coroutineScope", "<init>", "(Lav/p0;)V", "Lcom/roblox/protocols/systemdialogplatforminterface/generated/SystemDialogContext;", "context", BuildConfig.FLAVOR, "onOpened", "(Lcom/roblox/protocols/systemdialogplatforminterface/generated/SystemDialogContext;)V", "onClosed", "onOkClicked", "onCancelClicked", "Ljava/lang/Runnable;", "work", "g", "(Ljava/lang/Runnable;)V", "a", "Lav/p0;", BuildConfig.FLAVOR, "b", "Ljava/lang/String;", "TAG", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/CountDownLatch;", "c", "Ljava/util/concurrent/atomic/AtomicReference;", "latch", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C0209d extends ISystemDialogCallback {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 coroutineScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AtomicReference<CountDownLatch> latch;

    /* JADX INFO: renamed from: am.d$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.protocols.systemdialog.DeferredWorkSystemDialogObserver$waitIfBlockedAndDeferWork$1", m26366f = "DeferredWorkSystemDialogObserver.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f650t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Runnable f652v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Runnable runnable, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f652v = runnable;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C0209d.this.new a(this.f652v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f650t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            try {
                CountDownLatch countDownLatch = (CountDownLatch) C0209d.this.latch.get();
                if (countDownLatch != null) {
                    countDownLatch.await();
                }
            } catch (InterruptedException e10) {
                C9721q.m38946f(C0209d.this.TAG, "Await for blockage calls failed.", e10);
            }
            this.f652v.run();
            C0209d.this.latch.set(null);
            return Unit.f28062a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0209d() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: e */
    public static final CountDownLatch m692e(CountDownLatch countDownLatch) {
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
        return countDownLatch;
    }

    /* JADX INFO: renamed from: f */
    public static final CountDownLatch m693f(CountDownLatch countDownLatch) {
        return countDownLatch == null ? new CountDownLatch(1) : countDownLatch;
    }

    /* JADX INFO: renamed from: g */
    public final void m694g(@NotNull Runnable work) {
        Intrinsics.checkNotNullParameter(work, "work");
        C0997k.m5804d(this.coroutineScope, null, null, new a(work, null), 3, null);
    }

    @Override // com.roblox.protocols.systemdialogplatforminterface.generated.ISystemDialogCallback
    public void onCancelClicked(@NotNull SystemDialogContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.roblox.protocols.systemdialogplatforminterface.generated.ISystemDialogCallback
    public void onClosed(@NotNull SystemDialogContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getId() < 0) {
            return;
        }
        this.latch.getAndUpdate(new UnaryOperator() { // from class: am.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return C0209d.m692e((CountDownLatch) obj);
            }
        });
    }

    @Override // com.roblox.protocols.systemdialogplatforminterface.generated.ISystemDialogCallback
    public void onOkClicked(@NotNull SystemDialogContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.roblox.protocols.systemdialogplatforminterface.generated.ISystemDialogCallback
    public void onOpened(@NotNull SystemDialogContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getId() < 0) {
            return;
        }
        this.latch.getAndUpdate(new UnaryOperator() { // from class: am.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return C0209d.m693f((CountDownLatch) obj);
            }
        });
    }

    public C0209d(@NotNull InterfaceC1021p0 coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.coroutineScope = coroutineScope;
        this.TAG = "rbx.DeferredWorkSystemDialogObserver";
        this.latch = new AtomicReference<>(null);
    }

    public /* synthetic */ C0209d(InterfaceC1021p0 interfaceC1021p0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? C1025q0.m5911a(C0979g1.m5661a()) : interfaceC1021p0);
    }
}
