package tm;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.C1061z0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: tm.d */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 .2\u00020\u0001:\u0001\u0019BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\b\u0012\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R&\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010#R\u0016\u0010&\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010%R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010%R\u0016\u0010(\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010%R\u0016\u0010)\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010%R\u0018\u0010,\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010+R\u0016\u0010-\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010%¨\u0006/"}, m29992d2 = {"Ltm/d;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "operationId", "Ltm/a;", "manager", "Lav/p0;", "scope", "Lkotlin/Function1;", BuildConfig.FLAVOR, "onDismissedWithoutRedirect", "Lkotlin/Function2;", BuildConfig.FLAVOR, "onLaunchFailed", "<init>", "(JLtm/a;Lav/p0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "browserStartUrl", "k", "(Ljava/lang/String;)V", "i", "()V", "h", "e", "j", "g", "a", "J", "f", "()J", "b", "Ltm/a;", "c", "Lav/p0;", "d", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function2;", BuildConfig.FLAVOR, "Z", "hostResumed", "tabHidden", "sessionlessLaunch", "pausedAfterSessionlessLaunch", "Lav/d2;", "Lav/d2;", "dismissGraceJob", "closed", "l", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11404d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long operationId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C11401a manager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 scope;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<Long, Unit> onDismissedWithoutRedirect;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function2<Long, String, Unit> onLaunchFailed;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean hostResumed;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean tabHidden;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean sessionlessLaunch;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean pausedAfterSessionlessLaunch;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public InterfaceC0965d2 dismissGraceJob;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean closed;

    /* JADX INFO: renamed from: tm.d$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.universalapp.externalidentity.AppleSignInSession$maybeTreatDismissAsCancel$1", m26366f = "AppleSignInSession.kt", m26367l = {67}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f41966t;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11404d.this.new b(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f41966t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                this.f41966t = 1;
                if (C1061z0.m5964b(500L, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            C11404d.this.onDismissedWithoutRedirect.invoke(C6005b.m26364d(C11404d.this.getOperationId()));
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: tm.d$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class c extends C7265k implements Function0<Unit> {
        public c(Object obj) {
            super(0, obj, C11404d.class, "onTabHidden", "onTabHidden()V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m44562d() {
            ((C11404d) this.receiver).m44560j();
        }

        @Override // p638kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m44562d();
            return Unit.f28062a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C11404d(long j10, @NotNull C11401a manager, @NotNull InterfaceC1021p0 scope, @NotNull Function1<? super Long, Unit> onDismissedWithoutRedirect, @NotNull Function2<? super Long, ? super String, Unit> onLaunchFailed) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onDismissedWithoutRedirect, "onDismissedWithoutRedirect");
        Intrinsics.checkNotNullParameter(onLaunchFailed, "onLaunchFailed");
        this.operationId = j10;
        this.manager = manager;
        this.scope = scope;
        this.onDismissedWithoutRedirect = onDismissedWithoutRedirect;
        this.onLaunchFailed = onLaunchFailed;
        this.hostResumed = true;
    }

    /* JADX INFO: renamed from: l */
    public static final Unit m44553l(C11404d c11404d, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c11404d.onLaunchFailed.invoke(Long.valueOf(c11404d.operationId), it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m */
    public static final Unit m44554m(C11404d c11404d) {
        c11404d.sessionlessLaunch = true;
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e */
    public final void m44555e() {
        this.closed = true;
        InterfaceC0965d2 interfaceC0965d2 = this.dismissGraceJob;
        if (interfaceC0965d2 != null) {
            InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
        }
        this.dismissGraceJob = null;
        this.manager.m44547c();
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getOperationId() {
        return this.operationId;
    }

    /* JADX INFO: renamed from: g */
    public final void m44557g() {
        if (!this.closed && this.tabHidden && this.hostResumed) {
            InterfaceC0965d2 interfaceC0965d2 = this.dismissGraceJob;
            if (interfaceC0965d2 == null || !interfaceC0965d2.mo5574b()) {
                this.dismissGraceJob = C0997k.m5804d(this.scope, null, null, new b(null), 3, null);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m44558h() {
        if (this.closed) {
            return;
        }
        this.hostResumed = false;
        if (this.sessionlessLaunch) {
            this.pausedAfterSessionlessLaunch = true;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m44559i() {
        if (this.closed) {
            return;
        }
        this.hostResumed = true;
        if (this.pausedAfterSessionlessLaunch) {
            this.tabHidden = true;
        }
        m44557g();
    }

    /* JADX INFO: renamed from: j */
    public final void m44560j() {
        if (this.closed) {
            return;
        }
        InterfaceC0965d2 interfaceC0965d2 = this.dismissGraceJob;
        if (interfaceC0965d2 == null || !interfaceC0965d2.mo5574b()) {
            this.tabHidden = true;
            m44557g();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m44561k(@Nullable String browserStartUrl) {
        this.manager.m44546b(browserStartUrl, new c(this), new Function1() { // from class: tm.b
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C11404d.m44553l(this.f41952a, (String) obj);
            }
        }, new Function0() { // from class: tm.c
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11404d.m44554m(this.f41953a);
            }
        });
    }
}
