package np;

import android.app.Application;
import android.net.Uri;
import androidx.p637lifecycle.C0678b;
import androidx.p637lifecycle.C0685d0;
import androidx.p637lifecycle.C0703l0;
import androidx.p637lifecycle.C0729y0;
import aq.C0899e0;
import aq.C0900f;
import aq.C0905h0;
import aq.C0911m;
import aq.C0917s;
import aq.C0923y;
import aq.InterfaceC0892b;
import ar.C0929e;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.Inquiry;
import com.withpersona.sdk2.inquiry.InquiryActivityBroadcastManager;
import com.withpersona.sdk2.inquiry.InquiryActivityEvent;
import com.withpersona.sdk2.inquiry.OnInquiryEventListener;
import com.withpersona.sdk2.inquiry.tracking.RealTrackingEventsLogger;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import er.C4468c;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.List;
import kp.InterfaceC7330d;
import kp.ScreenState;
import mo.InterfaceC8141k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p083dr.InterfaceC3886a;
import p087dv.C3923i0;
import p087dv.C3941r0;
import p087dv.InterfaceC3909b0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3919g0;
import p087dv.InterfaceC3922i;
import p087dv.InterfaceC3937p0;
import p113eq.AbstractC4459l;
import p113eq.C4457j;
import p113eq.PassportNfcReaderConfig;
import p140fu.C5447c;
import p143g.C5474a;
import p143g.C5482i;
import p143g.C5483j;
import p143g.InterfaceC5476c;
import p265l6.InterfaceC7468s;
import p630zp.AbstractC13894i;
import p630zp.C13892g;
import p630zp.JpMyNumberNfcReaderConfig;
import p634zt.C13933d;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: np.z */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u0000 p2\u00020\u0001:\u0002\u0080\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0015J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0015J\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\b2\b\b\u0002\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b \u0010!R$\u0010(\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0017\u0010-\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b$\u0010*\u001a\u0004\b+\u0010,R\u001a\u00103\u001a\u00020.8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001d\u00109\u001a\b\u0012\u0004\u0012\u00020\b048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R*\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010;0:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR*\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010;0:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010=\u001a\u0004\bD\u0010?\"\u0004\bE\u0010AR*\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010;0:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010=\u001a\u0004\bH\u0010?\"\u0004\bI\u0010AR*\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010;0:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010=\u001a\u0004\bL\u0010?\"\u0004\bM\u0010AR\u0017\u0010R\u001a\u00020O8\u0006¢\u0006\f\n\u0004\b7\u0010P\u001a\u0004\b<\u0010QR\u001d\u0010W\u001a\b\u0012\u0004\u0012\u00020T0S8\u0006¢\u0006\f\n\u0004\b>\u0010U\u001a\u0004\b/\u0010VR#\u0010^\u001a\b\u0012\u0004\u0012\u00020Y0X8\u0006¢\u0006\u0012\n\u0004\b+\u0010Z\u0012\u0004\b]\u0010\u0015\u001a\u0004\b[\u0010\\R#\u0010b\u001a\b\u0012\u0004\u0012\u00020_0S8\u0006¢\u0006\u0012\n\u0004\b`\u0010U\u0012\u0004\ba\u0010\u0015\u001a\u0004\bK\u0010VR&\u0010i\u001a\u000e\u0012\u0004\u0012\u00020d\u0012\u0004\u0012\u00020e0c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bL\u0010f\u001a\u0004\bg\u0010hR&\u0010l\u001a\u000e\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020\b0c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u0010f\u001a\u0004\bk\u0010hR,\u0010q\u001a\u0014\u0012\u0004\u0012\u00020m\u0012\n\u0012\b\u0012\u0004\u0012\u00020j0n0c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bo\u0010f\u001a\u0004\bp\u0010hR2\u0010s\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0r\u0012\n\u0012\b\u0012\u0004\u0012\u00020j0n0c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bk\u0010f\u001a\u0004\bG\u0010hR&\u0010u\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\b0c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bt\u0010f\u001a\u0004\bt\u0010hR.\u0010v\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0r\u0012\u0006\u0012\u0004\u0018\u00010j0c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bg\u0010f\u001a\u0004\bC\u0010hR&\u0010y\u001a\u000e\u0012\u0004\u0012\u00020w\u0012\u0004\u0012\u00020x0c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010f\u001a\u0004\bo\u0010hR&\u0010|\u001a\u000e\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020{0c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b[\u0010f\u001a\u0004\b`\u0010hR&\u0010\u007f\u001a\u000e\u0012\u0004\u0012\u00020}\u0012\u0004\u0012\u00020~0c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u0010f\u001a\u0004\b5\u0010h¨\u0006\u0081\u0001"}, m29992d2 = {"Lnp/z;", "Landroidx/lifecycle/b;", "Landroid/app/Application;", "application", "Landroidx/lifecycle/l0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/l0;)V", BuildConfig.FLAVOR, "foregrounded", BuildConfig.FLAVOR, "E", "(Z)V", "Lg/c;", "activityResultCaller", "G", "(Lg/c;)V", "B", "newValue", "I", "d", "()V", "F", "D", "C", "force", "skipBackendCall", "e", "(ZZ)V", "c", "Landroid/app/Application;", "Landroidx/lifecycle/l0;", "w", "()Landroidx/lifecycle/l0;", "Lnp/s;", "Lnp/s;", "f", "()Lnp/s;", "H", "(Lnp/s;)V", "component", BuildConfig.FLAVOR, "J", "o", "()J", "inquiryStartTimeMs", "Ler/c;", "g", "Ler/c;", "y", "()Ler/c;", "sdkFilesManager", "Ldv/p0;", "h", "Ldv/p0;", "m", "()Ldv/p0;", "forceFallbackModeFlow", "Landroidx/lifecycle/d0;", BuildConfig.FLAVOR, "i", "Landroidx/lifecycle/d0;", "n", "()Landroidx/lifecycle/d0;", "setInquiryId", "(Landroidx/lifecycle/d0;)V", "inquiryId", "j", "A", "setSessionToken", "sessionToken", "k", "r", "setLastStep", "lastStep", "l", "q", "setLastPage", "lastPage", "Lar/e;", "Lar/e;", "()Lar/e;", "dataCollector", "Ldv/b0;", "Ldr/a;", "Ldv/b0;", "()Ldv/b0;", "controllerRequestFlow", "Ldv/c0;", "Lkp/e;", "Ldv/c0;", "x", "()Ldv/c0;", "getScreenStateFlow$annotations", "screenStateFlow", "Lkp/d;", "p", "getEventFlow$annotations", "eventFlow", "Laq/h0;", "Lg/i;", "Lg/a;", "Laq/h0;", "v", "()Laq/h0;", "resolvableApiLauncher", "Landroid/net/Uri;", "t", "pictureLaunchResultLauncher", "Lg/j;", BuildConfig.FLAVOR, "s", "z", "selectFromPhotoLibraryLauncher", BuildConfig.FLAVOR, "documentsSelectResultLauncher", "u", "requestPermissionResultLauncher", "documentSelectResultLauncher", "Leq/f;", "Leq/l;", "passportNfcReaderLauncher", "Lzp/c;", "Lzp/i;", "jpMyNumberNfcReaderLauncher", "Laq/b;", BuildConfig.FLAVOR, "customTabsLauncher", "b", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8972z extends C0678b {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Application application;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C0703l0 savedStateHandle;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public InterfaceC8964s component;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final long inquiryStartTimeMs;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C4468c sdkFilesManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3937p0<Boolean> forceFallbackModeFlow;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public C0685d0<String> inquiryId;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public C0685d0<String> sessionToken;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public C0685d0<String> lastStep;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public C0685d0<String> lastPage;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final C0929e dataCollector;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3909b0<InterfaceC3886a> controllerRequestFlow;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<ScreenState> screenStateFlow;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3909b0<InterfaceC7330d> eventFlow;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final C0905h0<C5482i, C5474a> resolvableApiLauncher;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final C0905h0<Uri, Boolean> pictureLaunchResultLauncher;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final C0905h0<C5483j, List<Uri>> selectFromPhotoLibraryLauncher;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final C0905h0<String[], List<Uri>> documentsSelectResultLauncher;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final C0905h0<String, Boolean> requestPermissionResultLauncher;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final C0905h0<String[], Uri> documentSelectResultLauncher;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final C0905h0<PassportNfcReaderConfig, AbstractC4459l> passportNfcReaderLauncher;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final C0905h0<JpMyNumberNfcReaderConfig, AbstractC13894i> jpMyNumberNfcReaderLauncher;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final C0905h0<InterfaceC0892b, Integer> customTabsLauncher;

    /* JADX INFO: renamed from: np.z$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.InquiryViewModel$1", m26366f = "InquiryViewModel.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f34259t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f34260u;

        /* JADX INFO: renamed from: np.z$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.InquiryViewModel$1$1", m26366f = "InquiryViewModel.kt", m26367l = {106}, m26368m = "invokeSuspend")
        public static final class C14194a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f34262t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C8972z f34263u;

            /* JADX INFO: renamed from: np.z$a$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final class C14195a<T> implements InterfaceC3922i {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ C8972z f34264a;

                public C14195a(C8972z c8972z) {
                    this.f34264a = c8972z;
                }

                @Override // p087dv.InterfaceC3922i
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Object emit(InquiryActivityEvent inquiryActivityEvent, InterfaceC4681b<? super Unit> interfaceC4681b) {
                    if (inquiryActivityEvent instanceof InquiryActivityEvent.CancelInquiry) {
                        this.f34264a.m36738e(true, ((InquiryActivityEvent.CancelInquiry) inquiryActivityEvent).getSkipBackendCall());
                    }
                    return Unit.f28062a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C14194a(C8972z c8972z, InterfaceC4681b<? super C14194a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f34263u = c8972z;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new C14194a(this.f34263u, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((C14194a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f34262t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    InterfaceC3919g0<InquiryActivityEvent> eventFlow = InquiryActivityBroadcastManager.INSTANCE.getEventFlow();
                    C14195a c14195a = new C14195a(this.f34263u);
                    this.f34262t = 1;
                    if (eventFlow.collect(c14195a, this) == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                throw new C13933d();
            }
        }

        /* JADX INFO: renamed from: np.z$a$b */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.InquiryViewModel$1$2", m26366f = "InquiryViewModel.kt", m26367l = {114}, m26368m = "invokeSuspend")
        public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f34265t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C8972z f34266u;

            /* JADX INFO: renamed from: np.z$a$b$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final class C14196a<T> implements InterfaceC3922i {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ C8972z f34267a;

                public C14196a(C8972z c8972z) {
                    this.f34267a = c8972z;
                }

                @Override // p087dv.InterfaceC3922i
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Object emit(InterfaceC7330d interfaceC7330d, InterfaceC4681b<? super Unit> interfaceC4681b) {
                    OnInquiryEventListener onEventListener = Inquiry.INSTANCE.getOnEventListener();
                    if (onEventListener != null) {
                        onEventListener.onEvent(interfaceC7330d);
                    }
                    if (interfaceC7330d instanceof InterfaceC7330d.PageChange) {
                        InterfaceC7330d.PageChange pageChange = (InterfaceC7330d.PageChange) interfaceC7330d;
                        this.f34267a.m36751r().mo3601o(pageChange.getName());
                        this.f34267a.m36750q().mo3601o(pageChange.getPath());
                    }
                    return Unit.f28062a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C8972z c8972z, InterfaceC4681b<? super b> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f34266u = c8972z;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new b(this.f34266u, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f34265t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    InterfaceC3909b0<InterfaceC7330d> interfaceC3909b0M36745l = this.f34266u.m36745l();
                    C14196a c14196a = new C14196a(this.f34266u);
                    this.f34265t = 1;
                    if (interfaceC3909b0M36745l.collect(c14196a, this) == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                throw new C13933d();
            }
        }

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = C8972z.this.new a(interfaceC4681b);
            aVar.f34260u = obj;
            return aVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f34260u;
            C5447c.m24843e();
            if (this.f34259t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C0997k.m5804d(interfaceC1021p0, null, null, new C14194a(C8972z.this, null), 3, null);
            C0997k.m5804d(interfaceC1021p0, C0979g1.m5663c(), null, new b(C8972z.this, null), 2, null);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: np.z$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.InquiryViewModel$cancelInquiry$1", m26366f = "InquiryViewModel.kt", m26367l = {199}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f34268t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ boolean f34270v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ boolean f34271w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z10, boolean z11, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f34270v = z10;
            this.f34271w = z11;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C8972z.this.new c(this.f34270v, this.f34271w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f34268t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3909b0<InterfaceC3886a> interfaceC3909b0M36740g = C8972z.this.m36740g();
                InterfaceC3886a.CancelRequest cancelRequest = new InterfaceC3886a.CancelRequest(this.f34270v, this.f34271w);
                this.f34268t = 1;
                if (interfaceC3909b0M36740g.emit(cancelRequest, this) == objM24843e) {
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

    /* JADX INFO: renamed from: np.z$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.InquiryViewModel$logUiLifecycle$1", m26366f = "InquiryViewModel.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f34272t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ boolean f34273u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8972z f34274v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z10, C8972z c8972z, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f34273u = z10;
            this.f34274v = c8972z;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new d(this.f34273u, this.f34274v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            TrackingEventsLogger trackingEventsLoggerMo16878b;
            TrackingEventsLogger trackingEventsLoggerMo16878b2;
            C5447c.m24843e();
            if (this.f34272t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            if (this.f34273u) {
                InterfaceC8964s component = this.f34274v.getComponent();
                if (component != null && (trackingEventsLoggerMo16878b2 = component.mo16878b()) != null) {
                    TrackingEventsLogger.logForegroundEvent$default(trackingEventsLoggerMo16878b2, this.f34274v.m36751r().mo3592f(), this.f34274v.m36750q().mo3592f(), false, 4, null);
                }
            } else {
                InterfaceC8964s component2 = this.f34274v.getComponent();
                if (component2 != null && (trackingEventsLoggerMo16878b = component2.mo16878b()) != null) {
                    TrackingEventsLogger.logBackgroundEvent$default(trackingEventsLoggerMo16878b, this.f34274v.m36751r().mo3592f(), this.f34274v.m36750q().mo3592f(), false, 4, null);
                }
            }
            return Unit.f28062a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8972z(@NotNull Application application, @NotNull C0703l0 savedStateHandle) {
        long jLongValue;
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.application = application;
        this.savedStateHandle = savedStateHandle;
        Long l10 = (Long) savedStateHandle.m3690b("inquiry_start_time_ms");
        if (l10 != null) {
            jLongValue = l10.longValue();
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            savedStateHandle.m3697i("inquiry_start_time_ms", Long.valueOf(jCurrentTimeMillis));
            jLongValue = jCurrentTimeMillis;
        }
        this.inquiryStartTimeMs = jLongValue;
        this.sdkFilesManager = new C4468c(application);
        this.forceFallbackModeFlow = savedStateHandle.m3694f("force_fallback_mode", Boolean.FALSE);
        this.inquiryId = savedStateHandle.m3691c("inquiry_id", null);
        this.sessionToken = savedStateHandle.m3691c(RealTrackingEventsLogger.KEY_SESSION_TOKEN, null);
        this.lastStep = savedStateHandle.m3691c("last_step", null);
        this.lastPage = savedStateHandle.m3691c("last_page", null);
        this.dataCollector = new C0929e(savedStateHandle);
        this.controllerRequestFlow = C3923i0.m19973b(0, 0, null, 7, null);
        this.screenStateFlow = C3941r0.m20075a(new ScreenState(false, false, true, false));
        this.eventFlow = C3923i0.m19973b(0, 0, null, 7, null);
        this.resolvableApiLauncher = C0899e0.m5370b();
        this.pictureLaunchResultLauncher = C0911m.m5400h();
        this.selectFromPhotoLibraryLauncher = C0911m.m5398f();
        this.documentsSelectResultLauncher = C0911m.m5396d();
        this.requestPermissionResultLauncher = C0923y.m5422b();
        this.documentSelectResultLauncher = C0917s.m5413b();
        this.passportNfcReaderLauncher = C4457j.m21597b();
        this.jpMyNumberNfcReaderLauncher = C13892g.m52518b();
        this.customTabsLauncher = C0900f.m5373b();
        C0997k.m5804d(C0729y0.m3756a(this), C0979g1.m5661a(), null, new a(null), 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: A */
    public final C0685d0<String> m36729A() {
        return this.sessionToken;
    }

    /* JADX INFO: renamed from: B */
    public final void m36730B(@NotNull InterfaceC5476c activityResultCaller) {
        Intrinsics.checkNotNullParameter(activityResultCaller, "activityResultCaller");
        m36735G(activityResultCaller);
    }

    /* JADX INFO: renamed from: C */
    public final void m36731C() {
        m36733E(false);
    }

    /* JADX INFO: renamed from: D */
    public final void m36732D() {
        m36733E(true);
    }

    /* JADX INFO: renamed from: E */
    public final void m36733E(boolean foregrounded) {
        C0997k.m5804d(C0729y0.m3756a(this), C0979g1.m5661a(), null, new d(foregrounded, this, null), 2, null);
    }

    /* JADX INFO: renamed from: F */
    public final void m36734F() {
        InterfaceC8141k interfaceC8141kMo16879c;
        InterfaceC8964s interfaceC8964s = this.component;
        if (interfaceC8964s == null || (interfaceC8141kMo16879c = interfaceC8964s.mo16879c()) == null) {
            return;
        }
        interfaceC8141kMo16879c.mo33095a();
    }

    /* JADX INFO: renamed from: G */
    public final void m36735G(InterfaceC5476c activityResultCaller) {
        this.resolvableApiLauncher.m5388e(activityResultCaller);
        this.pictureLaunchResultLauncher.m5388e(activityResultCaller);
        this.selectFromPhotoLibraryLauncher.m5388e(activityResultCaller);
        this.documentsSelectResultLauncher.m5388e(activityResultCaller);
        this.requestPermissionResultLauncher.m5388e(activityResultCaller);
        this.documentSelectResultLauncher.m5388e(activityResultCaller);
        this.passportNfcReaderLauncher.m5388e(activityResultCaller);
        this.jpMyNumberNfcReaderLauncher.m5388e(activityResultCaller);
        this.customTabsLauncher.m5388e(activityResultCaller);
    }

    /* JADX INFO: renamed from: H */
    public final void m36736H(@Nullable InterfaceC8964s interfaceC8964s) {
        this.component = interfaceC8964s;
    }

    /* JADX INFO: renamed from: I */
    public final void m36737I(boolean newValue) {
        this.savedStateHandle.m3697i("force_fallback_mode", Boolean.valueOf(newValue));
    }

    @Override // androidx.p637lifecycle.AbstractC0727x0
    /* JADX INFO: renamed from: d */
    public void mo3755d() {
        InterfaceC7468s interfaceC7468sMo16881e;
        InterfaceC8964s interfaceC8964s = this.component;
        if (interfaceC8964s != null && (interfaceC7468sMo16881e = interfaceC8964s.mo16881e()) != null) {
            interfaceC7468sMo16881e.shutdown();
        }
        super.mo3755d();
    }

    /* JADX INFO: renamed from: e */
    public final void m36738e(boolean force, boolean skipBackendCall) {
        C0997k.m5804d(C0729y0.m3756a(this), C0979g1.m5661a(), null, new c(force, skipBackendCall, null), 2, null);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final InterfaceC8964s getComponent() {
        return this.component;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final InterfaceC3909b0<InterfaceC3886a> m36740g() {
        return this.controllerRequestFlow;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final C0905h0<InterfaceC0892b, Integer> m36741h() {
        return this.customTabsLauncher;
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final C0929e getDataCollector() {
        return this.dataCollector;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final C0905h0<String[], Uri> m36743j() {
        return this.documentSelectResultLauncher;
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final C0905h0<String[], List<Uri>> m36744k() {
        return this.documentsSelectResultLauncher;
    }

    @NotNull
    /* JADX INFO: renamed from: l */
    public final InterfaceC3909b0<InterfaceC7330d> m36745l() {
        return this.eventFlow;
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public final InterfaceC3937p0<Boolean> m36746m() {
        return this.forceFallbackModeFlow;
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public final C0685d0<String> m36747n() {
        return this.inquiryId;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final long getInquiryStartTimeMs() {
        return this.inquiryStartTimeMs;
    }

    @NotNull
    /* JADX INFO: renamed from: p */
    public final C0905h0<JpMyNumberNfcReaderConfig, AbstractC13894i> m36749p() {
        return this.jpMyNumberNfcReaderLauncher;
    }

    @NotNull
    /* JADX INFO: renamed from: q */
    public final C0685d0<String> m36750q() {
        return this.lastPage;
    }

    @NotNull
    /* JADX INFO: renamed from: r */
    public final C0685d0<String> m36751r() {
        return this.lastStep;
    }

    @NotNull
    /* JADX INFO: renamed from: s */
    public final C0905h0<PassportNfcReaderConfig, AbstractC4459l> m36752s() {
        return this.passportNfcReaderLauncher;
    }

    @NotNull
    /* JADX INFO: renamed from: t */
    public final C0905h0<Uri, Boolean> m36753t() {
        return this.pictureLaunchResultLauncher;
    }

    @NotNull
    /* JADX INFO: renamed from: u */
    public final C0905h0<String, Boolean> m36754u() {
        return this.requestPermissionResultLauncher;
    }

    @NotNull
    /* JADX INFO: renamed from: v */
    public final C0905h0<C5482i, C5474a> m36755v() {
        return this.resolvableApiLauncher;
    }

    @NotNull
    /* JADX INFO: renamed from: w, reason: from getter */
    public final C0703l0 getSavedStateHandle() {
        return this.savedStateHandle;
    }

    @NotNull
    /* JADX INFO: renamed from: x */
    public final InterfaceC3911c0<ScreenState> m36757x() {
        return this.screenStateFlow;
    }

    @NotNull
    /* JADX INFO: renamed from: y, reason: from getter */
    public final C4468c getSdkFilesManager() {
        return this.sdkFilesManager;
    }

    @NotNull
    /* JADX INFO: renamed from: z */
    public final C0905h0<C5483j, List<Uri>> m36759z() {
        return this.selectFromPhotoLibraryLauncher;
    }
}
