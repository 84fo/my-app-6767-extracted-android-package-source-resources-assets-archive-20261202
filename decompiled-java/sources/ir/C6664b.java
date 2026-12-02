package ir;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import kp.ScreenState;
import org.jetbrains.annotations.NotNull;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p083dr.InterfaceC3890e;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import to.C11430e;
import to.C11451z;

/* JADX INFO: renamed from: ir.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001fR\u0016\u0010!\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0016\u0010\u000e\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001fR*\u0010%\u001a\u00020\n2\u0006\u0010#\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010&\"\u0004\b\u001e\u0010'R\u0011\u0010)\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010(¨\u0006*"}, m29992d2 = {"Lir/b;", BuildConfig.FLAVOR, "Ldr/e;", "externalInquiryController", "Lto/e;", "featureFlagManager", "Lav/p0;", "coroutineScope", "<init>", "(Ldr/e;Lto/e;Lav/p0;)V", BuildConfig.FLAVOR, "shouldShowBackButton", "shouldShowCancelButton", "isEnabled", "shouldShowHelpButton", BuildConfig.FLAVOR, "c", "(ZZZZ)V", "f", "()V", "a", "Ldr/e;", "b", "Lto/e;", "Lav/p0;", "Ldv/c0;", "Lir/a;", "d", "Ldv/c0;", "navigationStateFlow", "e", "Z", "g", "isNavigationEnabled", "h", "value", "i", "isTransitioningBack", "()Z", "(Z)V", "()Lir/a;", "navigationState", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6664b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3890e externalInquiryController;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C11430e featureFlagManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 coroutineScope;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<C6663a> navigationStateFlow;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean shouldShowBackButton;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean shouldShowCancelButton;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isNavigationEnabled;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean shouldShowHelpButton;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean isTransitioningBack;

    /* JADX INFO: renamed from: ir.b$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.shared.navigation.NavigationStateManager$updateScreenState$1", m26366f = "NavigationStateManager.kt", m26367l = {79}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f25589t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C6663a f25591v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6663a c6663a, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f25591v = c6663a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C6664b.this.new a(this.f25591v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f25589t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3911c0<ScreenState> interfaceC3911c0Mo17067b = C6664b.this.externalInquiryController.mo17067b();
                ScreenState screenState = new ScreenState(this.f25591v.getShowBackButton(), this.f25591v.getShowCancelButton(), this.f25591v.getIsNavigationEnabled(), this.f25591v.getShowHelpButton());
                this.f25589t = 1;
                if (interfaceC3911c0Mo17067b.emit(screenState, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    public C6664b(@NotNull InterfaceC3890e externalInquiryController, @NotNull C11430e featureFlagManager, @NotNull InterfaceC1021p0 coroutineScope) {
        Intrinsics.checkNotNullParameter(externalInquiryController, "externalInquiryController");
        Intrinsics.checkNotNullParameter(featureFlagManager, "featureFlagManager");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.externalInquiryController = externalInquiryController;
        this.featureFlagManager = featureFlagManager;
        this.coroutineScope = coroutineScope;
        this.navigationStateFlow = C3941r0.m20075a(new C6663a(true, true, externalInquiryController.mo17069d(), true, true, true));
        this.isNavigationEnabled = true;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m28160d(C6664b c6664b, boolean z10, boolean z11, boolean z12, boolean z13, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z12 = true;
        }
        if ((i10 & 8) != 0) {
            z13 = false;
        }
        c6664b.m28162c(z10, z11, z12, z13);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C6663a m28161b() {
        return this.navigationStateFlow.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final void m28162c(boolean shouldShowBackButton, boolean shouldShowCancelButton, boolean isEnabled, boolean shouldShowHelpButton) {
        this.shouldShowBackButton = shouldShowBackButton;
        this.shouldShowCancelButton = shouldShowCancelButton;
        this.isNavigationEnabled = isEnabled;
        this.shouldShowHelpButton = shouldShowHelpButton && this.featureFlagManager.m44603d(C11451z.f42078a);
        m28164f();
    }

    /* JADX INFO: renamed from: e */
    public final void m28163e(boolean z10) {
        this.isTransitioningBack = z10;
        m28164f();
    }

    /* JADX INFO: renamed from: f */
    public final void m28164f() {
        C6663a c6663a = new C6663a(this.shouldShowBackButton, this.shouldShowCancelButton, this.externalInquiryController.mo17069d(), this.externalInquiryController.mo17070e(), this.isNavigationEnabled && !this.isTransitioningBack, this.shouldShowHelpButton);
        if (Intrinsics.m30301c(this.navigationStateFlow.getValue(), c6663a)) {
            return;
        }
        this.navigationStateFlow.setValue(c6663a);
        C0997k.m5804d(this.coroutineScope, null, null, new a(c6663a, null), 3, null);
    }
}
