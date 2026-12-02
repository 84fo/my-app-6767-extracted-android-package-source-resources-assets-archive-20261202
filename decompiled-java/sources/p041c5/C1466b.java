package p041c5;

import android.os.SystemClock;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.C1061z0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p164h5.InterfaceC6099c;
import p164h5.InterfaceC6100d;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c5.b */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0002%#B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u001cJ\u001b\u0010 \u001a\u00020\f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u001e¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u001e\u0010+\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010,R\u0014\u0010/\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010.R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00101R\u0016\u00105\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00104R$\u0010:\u001a\u0004\u0018\u00010\u00158\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b6\u0010\u001a\"\u0004\b8\u00109R\u0016\u0010=\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010?R\u0011\u0010C\u001a\u00020;8F¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006D"}, m29992d2 = {"Lc5/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "timeoutAmount", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "Lc5/b$b;", "watch", "<init>", "(JLjava/util/concurrent/TimeUnit;Lc5/b$b;)V", "Lh5/d;", "delegateOpenHelper", BuildConfig.FLAVOR, "l", "(Lh5/d;)V", "Lav/p0;", "coroutineScope", "k", "(Lav/p0;)V", "V", "Lkotlin/Function1;", "Lh5/c;", "block", "h", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "j", "()Lh5/c;", "g", "()V", "f", "Lkotlin/Function0;", "onAutoClose", "n", "(Lkotlin/jvm/functions/Function0;)V", "e", "a", "Lc5/b$b;", "b", "Lh5/d;", "c", "Lav/p0;", "d", "Lkotlin/jvm/functions/Function0;", "onAutoCloseCallback", "Ljava/lang/Object;", "lock", "J", "autoCloseTimeoutInMs", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "referenceCount", "Ljava/util/concurrent/atomic/AtomicLong;", "Ljava/util/concurrent/atomic/AtomicLong;", "lastDecrementRefCountTimeStamp", "i", "Lh5/c;", "setDelegateDatabase$room_runtime", "(Lh5/c;)V", "delegateDatabase", BuildConfig.FLAVOR, "Z", "manuallyClosed", "Lav/d2;", "Lav/d2;", "autoCloseJob", "m", "()Z", "isActive", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1466b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final b watch;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public InterfaceC6100d delegateOpenHelper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public InterfaceC1021p0 coroutineScope;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onAutoCloseCallback;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Object lock;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final long autoCloseTimeoutInMs;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AtomicInteger referenceCount;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public AtomicLong lastDecrementRefCountTimeStamp;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public InterfaceC6099c delegateDatabase;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean manuallyClosed;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public InterfaceC0965d2 autoCloseJob;

    /* JADX INFO: renamed from: c5.b$b */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, m29992d2 = {"Lc5/b$b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "a", "()J", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public interface b {
        /* JADX INFO: renamed from: a */
        long mo8048a();
    }

    /* JADX INFO: renamed from: c5.b$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.room.support.AutoCloser$decrementCountAndScheduleClose$2", m26366f = "AutoCloser.android.kt", m26367l = {167}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f6227t;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C1466b.this.new c(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f6227t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                long j10 = C1466b.this.autoCloseTimeoutInMs;
                this.f6227t = 1;
                if (C1061z0.m5964b(j10, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            C1466b.this.m8053e();
            return Unit.f28062a;
        }
    }

    public C1466b(long j10, @NotNull TimeUnit timeUnit, @NotNull b watch) {
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        Intrinsics.checkNotNullParameter(watch, "watch");
        this.watch = watch;
        this.lock = new Object();
        this.autoCloseTimeoutInMs = timeUnit.toMillis(j10);
        this.referenceCount = new AtomicInteger(0);
        this.lastDecrementRefCountTimeStamp = new AtomicLong(watch.mo8048a());
    }

    /* JADX INFO: renamed from: b */
    public static final long m8050b() {
        return SystemClock.uptimeMillis();
    }

    /* JADX INFO: renamed from: e */
    public final void m8053e() {
        synchronized (this.lock) {
            try {
                if (this.watch.mo8048a() - this.lastDecrementRefCountTimeStamp.get() < this.autoCloseTimeoutInMs) {
                    return;
                }
                if (this.referenceCount.get() != 0) {
                    return;
                }
                Function0<Unit> function0 = this.onAutoCloseCallback;
                if (function0 == null) {
                    throw new IllegalStateException("onAutoCloseCallback is null but it should  have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
                function0.invoke();
                InterfaceC6099c interfaceC6099c = this.delegateDatabase;
                if (interfaceC6099c != null && interfaceC6099c.isOpen()) {
                    interfaceC6099c.close();
                }
                this.delegateDatabase = null;
                Unit unit = Unit.f28062a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m8054f() {
        synchronized (this.lock) {
            try {
                this.manuallyClosed = true;
                InterfaceC0965d2 interfaceC0965d2 = this.autoCloseJob;
                if (interfaceC0965d2 != null) {
                    InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
                }
                this.autoCloseJob = null;
                InterfaceC6099c interfaceC6099c = this.delegateDatabase;
                if (interfaceC6099c != null) {
                    interfaceC6099c.close();
                }
                this.delegateDatabase = null;
                Unit unit = Unit.f28062a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m8055g() {
        InterfaceC1021p0 interfaceC1021p0;
        int iDecrementAndGet = this.referenceCount.decrementAndGet();
        if (iDecrementAndGet < 0) {
            throw new IllegalStateException("Unbalanced reference count.");
        }
        this.lastDecrementRefCountTimeStamp.set(this.watch.mo8048a());
        if (iDecrementAndGet == 0) {
            InterfaceC1021p0 interfaceC1021p1 = this.coroutineScope;
            if (interfaceC1021p1 == null) {
                Intrinsics.m30319u("coroutineScope");
                interfaceC1021p0 = null;
            } else {
                interfaceC1021p0 = interfaceC1021p1;
            }
            this.autoCloseJob = C0997k.m5804d(interfaceC1021p0, null, null, new c(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: h */
    public final <V> V m8056h(@NotNull Function1<? super InterfaceC6099c, ? extends V> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return block.invoke(m8058j());
        } finally {
            m8055g();
        }
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final InterfaceC6099c getDelegateDatabase() {
        return this.delegateDatabase;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final InterfaceC6099c m8058j() {
        InterfaceC0965d2 interfaceC0965d2 = this.autoCloseJob;
        InterfaceC6100d interfaceC6100d = null;
        if (interfaceC0965d2 != null) {
            InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
        }
        this.autoCloseJob = null;
        this.referenceCount.incrementAndGet();
        if (this.manuallyClosed) {
            throw new IllegalStateException("Attempting to open already closed database.");
        }
        synchronized (this.lock) {
            InterfaceC6099c interfaceC6099c = this.delegateDatabase;
            if (interfaceC6099c != null && interfaceC6099c.isOpen()) {
                return interfaceC6099c;
            }
            InterfaceC6100d interfaceC6100d2 = this.delegateOpenHelper;
            if (interfaceC6100d2 == null) {
                Intrinsics.m30319u("delegateOpenHelper");
            } else {
                interfaceC6100d = interfaceC6100d2;
            }
            InterfaceC6099c interfaceC6099cMo8065w2 = interfaceC6100d.mo8065w2();
            this.delegateDatabase = interfaceC6099cMo8065w2;
            return interfaceC6099cMo8065w2;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m8059k(@NotNull InterfaceC1021p0 coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.coroutineScope = coroutineScope;
    }

    /* JADX INFO: renamed from: l */
    public final void m8060l(@NotNull InterfaceC6100d delegateOpenHelper) {
        Intrinsics.checkNotNullParameter(delegateOpenHelper, "delegateOpenHelper");
        if (delegateOpenHelper instanceof C1471g) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.delegateOpenHelper = delegateOpenHelper;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m8061m() {
        return !this.manuallyClosed;
    }

    /* JADX INFO: renamed from: n */
    public final void m8062n(@NotNull Function0<Unit> onAutoClose) {
        Intrinsics.checkNotNullParameter(onAutoClose, "onAutoClose");
        this.onAutoCloseCallback = onAutoClose;
    }

    public /* synthetic */ C1466b(long j10, TimeUnit timeUnit, b bVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, timeUnit, (i10 & 4) != 0 ? new b() { // from class: c5.a
            @Override // p041c5.C1466b.b
            /* JADX INFO: renamed from: a */
            public final long mo8048a() {
                return C1466b.m8050b();
            }
        } : bVar);
    }
}
