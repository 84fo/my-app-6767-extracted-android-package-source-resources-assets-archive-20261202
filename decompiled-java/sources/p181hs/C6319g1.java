package p181hs;

import android.content.Context;
import androidx.p637lifecycle.C0703l0;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.GovernmentIdNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.JpMyNumberNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.UiComponentConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.p056ui.network.ComponentParam;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.C3390g;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.CreatePersonaSheetComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.GovernmentIdNfcScanComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputAddressComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.JpMyNumberNfcScanComponent;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import com.withpersona.sdk2.inquiry.tracking.model.UiStepButtonType;
import es.AbstractC4538i4;
import es.C4520g2;
import es.C4567m1;
import es.C4570m4;
import es.C4583o1;
import es.C4620s6;
import es.C4660x6;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import hr.EnumC6292a;
import hr.EnumC6296e;
import ir.C6663a;
import ir.C6664b;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ls.AbstractC7683d;
import ls.C7686g;
import ls.InterfaceC7687h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.C0997k;
import p019av.C1061z0;
import p019av.InterfaceC1021p0;
import p083dr.AbstractC3894i;
import p083dr.C3888c;
import p087dv.C3924j;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p113eq.AbstractC4459l;
import p113eq.C4463p;
import p113eq.EnumC4450c;
import p113eq.MrzKey;
import p113eq.PassportNfcStrings;
import p137fq.C5382n1;
import p137fq.EnumC5381n0;
import p137fq.EnumC5397s1;
import p140fu.C5447c;
import p180hq.C6286i;
import p226jq.C6910g;
import p253kq.C7334c;
import p369pu.InterfaceC10125n;
import p397qr.C10388d6;
import p397qr.C10481r;
import p397qr.InterfaceC10381d;
import p397qr.InterfaceC10405g0;
import p397qr.InterfaceC10418i;
import p397qr.InterfaceC10505u2;
import p397qr.InterfaceC10529x5;
import p397qr.InterfaceC10536y5;
import p571xq.C12928g;
import p630zp.AbstractC13894i;
import p630zp.C13902q;
import p630zp.C13905t;
import p630zp.C13906u;
import p630zp.JpMyNumberNfcStrings;
import p630zp.JpMyNumberNfcValidOperation;
import p634zt.C13933d;
import p634zt.C13944l;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import p638kotlin.text.StringsKt;
import sr.C11100h;
import sr.C11103k;
import sr.GovernmentIdNfcData;
import to.C11430e;
import to.C11445t;

/* JADX INFO: renamed from: hs.g1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b%\u0018\u0000 l2\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001:\u0002mRB\u0087\u0001\b\u0007\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\b\b\u0001\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J \u0010(\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u0003H\u0082@¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020'2\u0006\u0010&\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u0003H\u0002¢\u0006\u0004\b-\u0010.J'\u00101\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020*2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u001f\u00103\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020*H\u0002¢\u0006\u0004\b3\u00104J-\u00109\u001a\u00020'*\b\u0012\u0004\u0012\u000206052\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020'07H\u0002¢\u0006\u0004\b9\u0010:J'\u0010>\u001a\u00020'2\u0006\u0010;\u001a\u0002062\u0006\u0010=\u001a\u00020<2\u0006\u0010&\u001a\u00020*H\u0002¢\u0006\u0004\b>\u0010?J\u001f\u0010B\u001a\u00020'2\u0006\u0010A\u001a\u00020@2\u0006\u0010&\u001a\u00020*H\u0002¢\u0006\u0004\bB\u0010CJ\u001f\u0010E\u001a\u00020'2\u0006\u0010A\u001a\u00020D2\u0006\u0010&\u001a\u00020*H\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020<2\u0006\u0010A\u001a\u00020DH\u0002¢\u0006\u0004\bG\u0010HJ'\u0010K\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020*2\u0006\u0010J\u001a\u00020IH\u0002¢\u0006\u0004\bK\u0010LJ\u0015\u0010N\u001a\u00020\u00032\u0006\u0010M\u001a\u00020\u0002¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020'¢\u0006\u0004\bP\u0010QR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010k¨\u0006n"}, m29992d2 = {"Lhs/g1;", "Lls/d;", "Les/s6$b;", "Les/i4;", "Les/s6$c;", "Les/s6$d;", "initialProps", "Landroidx/lifecycle/l0;", "savedStateHandle", "Landroid/content/Context;", "applicationContext", "Leq/p$a;", "nfcScanWorkerFactory", "Lzp/u$a;", "scanJpMyNumberNfcWorkerFactory", "Lkq/c;", "sandboxFlags", "Les/o1$a;", "createReusablePersonaWorkerFactory", "Les/x6$a;", "verifyReusablePersonaWorkerFactory", "Lir/b;", "navigationStateManager", "Lhs/e0;", "componentWorkHelper", "Ldr/c;", "externalEventLogger", "Lto/e;", "featureFlagManager", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "Lhq/i$a;", "permissionRequestWorkerFactory", "Lav/p0;", "coroutineScope", "<init>", "(Les/s6$b;Landroidx/lifecycle/l0;Landroid/content/Context;Leq/p$a;Lzp/u$a;Lkq/c;Les/o1$a;Les/x6$a;Lir/b;Lhs/e0;Ldr/c;Lto/e;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;Lhq/i$a;Lav/p0;)V", "renderProps", "renderState", BuildConfig.FLAVOR, "S", "(Les/s6$b;Les/i4;Leu/b;)Ljava/lang/Object;", "Les/i4$a;", "m0", "(Les/i4$a;)V", "k0", "(Les/s6$b;Les/i4;)V", "Les/i4$a$d;", "nfcScan", "p0", "(Les/s6$b;Les/i4$a;Les/i4$a$d;)V", "P", "(Les/s6$b;Les/i4$a;)V", BuildConfig.FLAVOR, "Lqr/x5;", "Lkotlin/Function1;", "action", "n0", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "tappedUiComponent", BuildConfig.FLAVOR, "isTappedComponentVisible", "w0", "(Lqr/x5;ZLes/i4$a;)V", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/GovernmentIdNfcScanComponent;", "component", "O", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/GovernmentIdNfcScanComponent;Les/i4$a;)V", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/JpMyNumberNfcScanComponent;", "N", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/JpMyNumberNfcScanComponent;Les/i4$a;)V", "j0", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/JpMyNumberNfcScanComponent;)Z", "Les/i4$a$c;", "jpMyNumberNfcScan", "s0", "(Les/s6$b;Les/i4$a;Les/i4$a$c;)V", "props", "M", "(Les/s6$b;)Les/i4;", "l0", "()V", "e", "Landroidx/lifecycle/l0;", "f", "Landroid/content/Context;", "g", "Leq/p$a;", "h", "Lzp/u$a;", "i", "Lkq/c;", "j", "Les/o1$a;", "k", "Les/x6$a;", "l", "Lir/b;", "m", "Lhs/e0;", "n", "Ldr/c;", "o", "Lto/e;", "p", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "q", "Lhq/i$a;", "r", "d", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6319g1 extends AbstractC7683d<C4620s6.Input, AbstractC4538i4, C4620s6.c, C4620s6.d> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C0703l0 savedStateHandle;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C4463p.a nfcScanWorkerFactory;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C13906u.a scanJpMyNumberNfcWorkerFactory;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C7334c sandboxFlags;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C4583o1.a createReusablePersonaWorkerFactory;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C4660x6.a verifyReusablePersonaWorkerFactory;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C6664b navigationStateManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final C6312e0 componentWorkHelper;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final C3888c externalEventLogger;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final C11430e featureFlagManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final C6286i.a permissionRequestWorkerFactory;

    /* JADX INFO: renamed from: hs.g1$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.ui.state.UiStepStateManager$1$1", m26366f = "UiStepStateManager.kt", m26367l = {132}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f24087t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC4538i4 f24089v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC4538i4 abstractC4538i4, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f24089v = abstractC4538i4;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C6319g1.this.new a(this.f24089v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f24087t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C6319g1 c6319g1 = C6319g1.this;
                C4620s6.Input value = c6319g1.m31740b().getValue();
                AbstractC4538i4 abstractC4538i4 = this.f24089v;
                this.f24087t = 1;
                if (c6319g1.m27352S(value, abstractC4538i4, this) == objM24843e) {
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

    /* JADX INFO: renamed from: hs.g1$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.ui.state.UiStepStateManager$2", m26366f = "UiStepStateManager.kt", m26367l = {136}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f24090t;

        /* JADX INFO: renamed from: hs.g1$b$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C6319g1 f24092a;

            public a(C6319g1 c6319g1) {
                this.f24092a = c6319g1;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(C4620s6.Input input, InterfaceC4681b<? super Unit> interfaceC4681b) {
                Object objM27352S;
                C6319g1 c6319g1 = this.f24092a;
                AbstractC4538i4 abstractC4538i4 = (AbstractC4538i4) c6319g1.m31742d().m31756i();
                return (abstractC4538i4 != null && (objM27352S = c6319g1.m27352S(input, abstractC4538i4, interfaceC4681b)) == C5447c.m24843e()) ? objM27352S : Unit.f28062a;
            }
        }

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C6319g1.this.new b(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f24090t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3911c0<C4620s6.Input> interfaceC3911c0M31740b = C6319g1.this.m31740b();
                a aVar = new a(C6319g1.this);
                this.f24090t = 1;
                if (interfaceC3911c0M31740b.collect(aVar, this) == objM24843e) {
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

    /* JADX INFO: renamed from: hs.g1$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.ui.state.UiStepStateManager$3", m26366f = "UiStepStateManager.kt", m26367l = {144}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f24093t;

        /* JADX INFO: renamed from: hs.g1$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C6319g1 f24095a;

            public a(C6319g1 c6319g1) {
                this.f24095a = c6319g1;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC4681b<? super Unit> interfaceC4681b) {
                AbstractC4538i4 abstractC4538i4 = (AbstractC4538i4) this.f24095a.m31742d().m31756i();
                if (abstractC4538i4 == null) {
                    return Unit.f28062a;
                }
                C6319g1 c6319g1 = this.f24095a;
                c6319g1.m27354k0(c6319g1.m31740b().getValue(), abstractC4538i4);
                return Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: hs.g1$c$b */
        @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m29992d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class b implements InterfaceC3920h<String> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3920h f24096a;

            /* JADX INFO: renamed from: hs.g1$c$b$a */
            @Metadata(m29991d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"T", "R", "value", BuildConfig.FLAVOR, "emit", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "<anonymous>"}, m29993k = 3, m29994mv = {2, 2, 0})
            public static final class a<T> implements InterfaceC3922i {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC3922i f24097a;

                /* JADX INFO: renamed from: hs.g1$c$b$a$a, reason: collision with other inner class name */
                @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
                @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.ui.state.UiStepStateManager$3$invokeSuspend$$inlined$map$1$2", m26366f = "UiStepStateManager.kt", m26367l = {223}, m26368m = "emit")
                public static final class C14109a extends AbstractC6007d {

                    /* JADX INFO: renamed from: A */
                    public int f24098A;

                    /* JADX INFO: renamed from: t */
                    public /* synthetic */ Object f24099t;

                    /* JADX INFO: renamed from: u */
                    public int f24100u;

                    /* JADX INFO: renamed from: v */
                    public Object f24101v;

                    /* JADX INFO: renamed from: x */
                    public Object f24103x;

                    /* JADX INFO: renamed from: y */
                    public Object f24104y;

                    /* JADX INFO: renamed from: z */
                    public Object f24105z;

                    public C14109a(InterfaceC4681b interfaceC4681b) {
                        super(interfaceC4681b);
                    }

                    @Override // gu.AbstractC6004a
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f24099t = obj;
                        this.f24100u |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC3922i interfaceC3922i) {
                    this.f24097a = interfaceC3922i;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p087dv.InterfaceC3922i
                @Nullable
                public final Object emit(Object obj, @NotNull InterfaceC4681b interfaceC4681b) {
                    C14109a c14109a;
                    if (interfaceC4681b instanceof C14109a) {
                        c14109a = (C14109a) interfaceC4681b;
                        int i10 = c14109a.f24100u;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c14109a.f24100u = i10 - Integer.MIN_VALUE;
                        } else {
                            c14109a = new C14109a(interfaceC4681b);
                        }
                    } else {
                        c14109a = new C14109a(interfaceC4681b);
                    }
                    Object obj2 = c14109a.f24099t;
                    Object objM24843e = C5447c.m24843e();
                    int i11 = c14109a.f24100u;
                    if (i11 == 0) {
                        C13947o.m52701b(obj2);
                        InterfaceC3922i interfaceC3922i = this.f24097a;
                        String stepName = ((C4620s6.Input) obj).getStepName();
                        c14109a.f24101v = C6015l.m26378a(obj);
                        c14109a.f24103x = C6015l.m26378a(c14109a);
                        c14109a.f24104y = C6015l.m26378a(obj);
                        c14109a.f24105z = C6015l.m26378a(interfaceC3922i);
                        c14109a.f24098A = 0;
                        c14109a.f24100u = 1;
                        if (interfaceC3922i.emit(stepName, c14109a) == objM24843e) {
                            return objM24843e;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj2);
                    }
                    return Unit.f28062a;
                }
            }

            public b(InterfaceC3920h interfaceC3920h) {
                this.f24096a = interfaceC3920h;
            }

            @Override // p087dv.InterfaceC3920h
            @Nullable
            public Object collect(@NotNull InterfaceC3922i<? super String> interfaceC3922i, @NotNull InterfaceC4681b interfaceC4681b) {
                Object objCollect = this.f24096a.collect(new a(interfaceC3922i), interfaceC4681b);
                return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
            }
        }

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C6319g1.this.new c(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f24093t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3920h interfaceC3920hM20012m = C3924j.m20012m(new b(C6319g1.this.m31740b()));
                a aVar = new a(C6319g1.this);
                this.f24093t = 1;
                if (interfaceC3920hM20012m.collect(aVar, this) == objM24843e) {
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

    /* JADX INFO: renamed from: hs.g1$e */
    @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\ba\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, m29992d2 = {"Lhs/g1$e;", BuildConfig.FLAVOR, "Les/s6$b;", "initialProps", "Landroidx/lifecycle/l0;", "savedStateHandle", "Lhs/g1;", "a", "(Les/s6$b;Landroidx/lifecycle/l0;)Lhs/g1;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface e {
        @NotNull
        /* JADX INFO: renamed from: a */
        C6319g1 mo27363a(@NotNull C4620s6.Input initialProps, @NotNull C0703l0 savedStateHandle);
    }

    /* JADX INFO: renamed from: hs.g1$f */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class f {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f24106a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f24107b;

        static {
            int[] iArr = new int[EnumC5397s1.values().length];
            try {
                iArr[EnumC5397s1.PermissionGranted.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5397s1.PermissionRejected.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC5397s1.SettingsLaunched.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f24106a = iArr;
            int[] iArr2 = new int[GovernmentIdNfcScan.DataGroupTypes.values().length];
            try {
                iArr2[GovernmentIdNfcScan.DataGroupTypes.Dg1.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[GovernmentIdNfcScan.DataGroupTypes.Dg2.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[GovernmentIdNfcScan.DataGroupTypes.Dg14.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[GovernmentIdNfcScan.DataGroupTypes.Sod.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            f24107b = iArr2;
        }
    }

    /* JADX INFO: renamed from: hs.g1$g */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class g implements Function1<InterfaceC10405g0, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final g f24108a = new g();

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(InterfaceC10405g0 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: hs.g1$h */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class h extends C7265k implements Function1<C4620s6.c, Unit> {
        public h(Object obj) {
            super(1, obj, C6319g1.class, "setOutput", "setOutput(Ljava/lang/Object;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m27365d(C4620s6.c p8) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            ((C6319g1) this.receiver).m31743e(p8);
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C4620s6.c cVar) {
            m27365d(cVar);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: hs.g1$i */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.ui.state.UiStepStateManager$handleState$5$1", m26366f = "UiStepStateManager.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class i extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f24109t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC4538i4 f24111v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ InterfaceC10418i f24112w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(AbstractC4538i4 abstractC4538i4, InterfaceC10418i interfaceC10418i, InterfaceC4681b<? super i> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f24111v = abstractC4538i4;
            this.f24112w = interfaceC10418i;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C6319g1.this.new i(this.f24111v, this.f24112w, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            String strM30631N;
            C5447c.m24843e();
            if (this.f24109t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C6319g1 c6319g1 = C6319g1.this;
            AbstractC4538i4.Displaying displaying = (AbstractC4538i4.Displaying) this.f24111v;
            InterfaceC10418i interfaceC10418i = this.f24112w;
            Integer autoSubmitIntervalSeconds = interfaceC10418i.getAutoSubmitIntervalSeconds();
            Intrinsics.checkNotNull(autoSubmitIntervalSeconds);
            int iIntValue = autoSubmitIntervalSeconds.intValue();
            String autoSubmitCountdownText = this.f24112w.getAutoSubmitCountdownText();
            if (autoSubmitCountdownText != null) {
                Integer autoSubmitIntervalSeconds2 = this.f24112w.getAutoSubmitIntervalSeconds();
                Intrinsics.checkNotNull(autoSubmitIntervalSeconds2);
                strM30631N = C7318x.m30631N(autoSubmitCountdownText, "{time}", String.valueOf(autoSubmitIntervalSeconds2.intValue()), false, 4, null);
            } else {
                strM30631N = null;
            }
            c6319g1.m31744f(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, new AbstractC4538i4.Displaying.AutoSubmit(interfaceC10418i, iIntValue, strM30631N), null, false, false, null, null, null, false, 0, null, 0, 262015, null));
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((i) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: hs.g1$j */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.ui.state.UiStepStateManager$handleState$6$1", m26366f = "UiStepStateManager.kt", m26367l = {296}, m26368m = "invokeSuspend")
    public static final class j extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f24113t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ AbstractC4538i4.Displaying.AutoSubmit f24114u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C6319g1 f24115v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ AbstractC4538i4 f24116w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(AbstractC4538i4.Displaying.AutoSubmit autoSubmit, C6319g1 c6319g1, AbstractC4538i4 abstractC4538i4, InterfaceC4681b<? super j> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f24114u = autoSubmit;
            this.f24115v = c6319g1;
            this.f24116w = abstractC4538i4;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return new j(this.f24114u, this.f24115v, this.f24116w, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f24113t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                this.f24113t = 1;
                if (C1061z0.m5964b(1000L, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            int countdown = this.f24114u.getCountdown() - 1;
            C6319g1 c6319g1 = this.f24115v;
            AbstractC4538i4.Displaying displaying = (AbstractC4538i4.Displaying) this.f24116w;
            InterfaceC10381d component = this.f24114u.getComponent();
            String autoSubmitCountdownText = this.f24114u.getComponent().getAutoSubmitCountdownText();
            c6319g1.m31744f(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, new AbstractC4538i4.Displaying.AutoSubmit(component, countdown, autoSubmitCountdownText != null ? C7318x.m30631N(autoSubmitCountdownText, "{time}", String.valueOf(countdown), false, 4, null) : null), null, false, false, null, null, null, false, 0, null, 0, 262015, null));
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((j) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: hs.g1$k */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.ui.state.UiStepStateManager$handleState$7", m26366f = "UiStepStateManager.kt", m26367l = {456}, m26368m = "invokeSuspend")
    public static final class k extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f24117t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C4620s6.d.a f24119v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C4620s6.d.a aVar, InterfaceC4681b<? super k> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f24119v = aVar;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C6319g1.this.new k(this.f24119v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((k) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f24117t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3911c0<C4620s6.d> interfaceC3911c0M31741c = C6319g1.this.m31741c();
                C4620s6.d.a aVar = this.f24119v;
                this.f24117t = 1;
                if (interfaceC3911c0M31741c.emit(aVar, this) == objM24843e) {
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

    /* JADX INFO: renamed from: hs.g1$l */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.ui.state.UiStepStateManager$runGovIdNfcWork$1", m26366f = "UiStepStateManager.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class l extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public final /* synthetic */ AbstractC4538i4.Displaying f24120A;

        /* JADX INFO: renamed from: t */
        public int f24121t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ GovernmentIdNfcScan.Attributes f24122u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C6319g1 f24123v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ String f24124w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ Date f24125x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ Date f24126y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ AbstractC4538i4.Displaying.NfcScan f24127z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(GovernmentIdNfcScan.Attributes attributes, C6319g1 c6319g1, String str, Date date, Date date2, AbstractC4538i4.Displaying.NfcScan nfcScan, AbstractC4538i4.Displaying displaying, InterfaceC4681b<? super l> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f24122u = attributes;
            this.f24123v = c6319g1;
            this.f24124w = str;
            this.f24125x = date;
            this.f24126y = date2;
            this.f24127z = nfcScan;
            this.f24120A = displaying;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return new l(this.f24122u, this.f24123v, this.f24124w, this.f24125x, this.f24126y, this.f24127z, this.f24120A, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            String string;
            C5447c.m24843e();
            if (this.f24121t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            GovernmentIdNfcScan.Attributes attributes = this.f24122u;
            if (attributes == null || (string = attributes.getRequiredText()) == null) {
                string = this.f24123v.applicationContext.getString(C6910g.f27235F);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            if (StringsKt.m30512p0(this.f24124w)) {
                linkedHashMap.put(GovernmentIdNfcScan.documentNumberName, string);
            }
            if (this.f24125x == null) {
                linkedHashMap.put(GovernmentIdNfcScan.dateOfBirthName, string);
            }
            if (this.f24126y == null) {
                linkedHashMap.put(GovernmentIdNfcScan.expirationDateName, string);
            }
            this.f24123v.m31744f(AbstractC4538i4.Displaying.m21805v(this.f24120A, null, null, C7218o.m30201d(new C4520g2(new UiComponentError.UiGovernmentIdNfcScanComponentError(this.f24127z.getComponent().getName(), null, linkedHashMap, 2, null), 0L, 2, null)), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262107, null));
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((l) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6319g1(@NotNull C4620s6.Input initialProps, @NotNull C0703l0 savedStateHandle, @NotNull Context applicationContext, @NotNull C4463p.a nfcScanWorkerFactory, @NotNull C13906u.a scanJpMyNumberNfcWorkerFactory, @NotNull C7334c sandboxFlags, @NotNull C4583o1.a createReusablePersonaWorkerFactory, @NotNull C4660x6.a verifyReusablePersonaWorkerFactory, @NotNull C6664b navigationStateManager, @NotNull C6312e0 componentWorkHelper, @NotNull C3888c externalEventLogger, @NotNull C11430e featureFlagManager, @NotNull TrackingEventsLogger trackingEventsLogger, @NotNull C6286i.a permissionRequestWorkerFactory, @NotNull final InterfaceC1021p0 coroutineScope) {
        super(initialProps, savedStateHandle, coroutineScope);
        Intrinsics.checkNotNullParameter(initialProps, "initialProps");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(nfcScanWorkerFactory, "nfcScanWorkerFactory");
        Intrinsics.checkNotNullParameter(scanJpMyNumberNfcWorkerFactory, "scanJpMyNumberNfcWorkerFactory");
        Intrinsics.checkNotNullParameter(sandboxFlags, "sandboxFlags");
        Intrinsics.checkNotNullParameter(createReusablePersonaWorkerFactory, "createReusablePersonaWorkerFactory");
        Intrinsics.checkNotNullParameter(verifyReusablePersonaWorkerFactory, "verifyReusablePersonaWorkerFactory");
        Intrinsics.checkNotNullParameter(navigationStateManager, "navigationStateManager");
        Intrinsics.checkNotNullParameter(componentWorkHelper, "componentWorkHelper");
        Intrinsics.checkNotNullParameter(externalEventLogger, "externalEventLogger");
        Intrinsics.checkNotNullParameter(featureFlagManager, "featureFlagManager");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        Intrinsics.checkNotNullParameter(permissionRequestWorkerFactory, "permissionRequestWorkerFactory");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.savedStateHandle = savedStateHandle;
        this.applicationContext = applicationContext;
        this.nfcScanWorkerFactory = nfcScanWorkerFactory;
        this.scanJpMyNumberNfcWorkerFactory = scanJpMyNumberNfcWorkerFactory;
        this.sandboxFlags = sandboxFlags;
        this.createReusablePersonaWorkerFactory = createReusablePersonaWorkerFactory;
        this.verifyReusablePersonaWorkerFactory = verifyReusablePersonaWorkerFactory;
        this.navigationStateManager = navigationStateManager;
        this.componentWorkHelper = componentWorkHelper;
        this.externalEventLogger = externalEventLogger;
        this.featureFlagManager = featureFlagManager;
        this.trackingEventsLogger = trackingEventsLogger;
        this.permissionRequestWorkerFactory = permissionRequestWorkerFactory;
        if (m31742d().m31756i() == null) {
            m31744f(m27348M(m31740b().getValue()));
        }
        m31742d().m31761o(new Function1() { // from class: hs.g0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6319g1.m27297G(coroutineScope, this, (AbstractC4538i4) obj);
            }
        });
        C0997k.m5804d(coroutineScope, C0979g1.m5664d(), null, new b(null), 2, null);
        C0997k.m5804d(coroutineScope, C0979g1.m5664d(), null, new c(null), 2, null);
    }

    /* JADX INFO: renamed from: G */
    public static final Unit m27297G(InterfaceC1021p0 interfaceC1021p0, C6319g1 c6319g1, AbstractC4538i4 abstractC4538i4) {
        if (abstractC4538i4 == null) {
            return Unit.f28062a;
        }
        C0997k.m5804d(interfaceC1021p0, C0979g1.m5664d(), null, c6319g1.new a(abstractC4538i4, null), 2, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Q */
    public static final Unit m27303Q(AbstractC4538i4.b bVar, C6319g1 c6319g1, AbstractC4538i4.Displaying displaying, C4583o1.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AbstractC4538i4.b.CreateReusablePersona createReusablePersona = (AbstractC4538i4.b.CreateReusablePersona) bVar;
        if (createReusablePersona.getCreatePersonaSheetComponent().getAutoCompleteOnDismiss()) {
            c6319g1.m31743e(C4620s6.c.C14070c.f18633a);
            return Unit.f28062a;
        }
        if (Intrinsics.m30301c(it, C4583o1.b.a.f18507a)) {
            c6319g1.m31744f(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), createReusablePersona.getCreatePersonaSheetComponent(), CreatePersonaSheetComponent.m18007f(createReusablePersona.getCreatePersonaSheetComponent(), null, null, null, false, true, false, false, null, 0L, 463, null)), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 261886, null));
        } else {
            if (!(it instanceof C4583o1.b.Error)) {
                throw new C13944l();
            }
            c6319g1.m31744f(((C4583o1.b.Error) it).getErrorInfo() instanceof InternalErrorInfo.NetworkErrorInfo ? AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, c6319g1.applicationContext.getString(C6910g.f27231B), null, null, null, null, false, false, null, null, null, false, 0, null, 0, 261871, null) : AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), createReusablePersona.getCreatePersonaSheetComponent(), CreatePersonaSheetComponent.m18007f(createReusablePersona.getCreatePersonaSheetComponent(), null, null, null, false, true, false, false, null, 0L, 463, null)), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 261886, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: R */
    public static final Unit m27304R(C6319g1 c6319g1, AbstractC4538i4.Displaying displaying, C4660x6.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m30301c(it, C4660x6.b.a.f18830a)) {
            c6319g1.m31744f(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 261887, null));
            c6319g1.m31743e(new C4620s6.c.FinishedWithTransition(true));
        } else {
            if (!(it instanceof C4660x6.b.Error)) {
                throw new C13944l();
            }
            c6319g1.m31744f(((C4660x6.b.Error) it).getErrorInfo() instanceof InternalErrorInfo.NetworkErrorInfo ? AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, c6319g1.applicationContext.getString(C6910g.f27231B), null, null, null, null, false, false, null, null, null, false, 0, null, 0, 261871, null) : AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 261887, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: T */
    public static final Unit m27305T(C6319g1 c6319g1, AbstractC4538i4 abstractC4538i4, C4620s6.Input input) {
        TrackingEventsLogger.logUiStepButtonEvent$default(c6319g1.trackingEventsLogger, UiStepButtonType.Cancel, null, ((AbstractC4538i4.Displaying) abstractC4538i4).getStepName(), false, 10, null);
        c6319g1.m31743e(input.getFinalStep() ? C4620s6.c.C14070c.f18633a : C4620s6.c.b.f18632a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: U */
    public static final Unit m27306U(C6319g1 c6319g1, AbstractC4538i4 abstractC4538i4, GovernmentIdNfcScanComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        c6319g1.m27350O(component, (AbstractC4538i4.Displaying) abstractC4538i4);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: V */
    public static final Unit m27307V(C6319g1 c6319g1, AbstractC4538i4 abstractC4538i4, JpMyNumberNfcScanComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        c6319g1.m27349N(component, (AbstractC4538i4.Displaying) abstractC4538i4);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: W */
    public static final Unit m27308W(InterfaceC10405g0 interfaceC10405g0, C6319g1 c6319g1, AbstractC4538i4 abstractC4538i4) {
        if (interfaceC10405g0 != null && (interfaceC10405g0 instanceof GovernmentIdNfcScanComponent)) {
            c6319g1.m27350O((GovernmentIdNfcScanComponent) interfaceC10405g0, (AbstractC4538i4.Displaying) abstractC4538i4);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: X */
    public static final Unit m27309X(InterfaceC10405g0 interfaceC10405g0, C6319g1 c6319g1, AbstractC4538i4 abstractC4538i4) {
        String unableToScanTransitionComponentName;
        if (interfaceC10405g0 != null && (interfaceC10405g0 instanceof GovernmentIdNfcScanComponent)) {
            GovernmentIdNfcScanComponent governmentIdNfcScanComponent = (GovernmentIdNfcScanComponent) interfaceC10405g0;
            GovernmentIdNfcScan.Attributes attributes = governmentIdNfcScanComponent.getConfig().getAttributes();
            if (attributes != null && (unableToScanTransitionComponentName = attributes.getUnableToScanTransitionComponentName()) != null && (!StringsKt.m30512p0(unableToScanTransitionComponentName))) {
                AbstractC4538i4.Displaying displaying = (AbstractC4538i4.Displaying) abstractC4538i4;
                c6319g1.m27360w0(interfaceC10405g0, true, displaying);
                AbstractC4538i4.Displaying displayingM21805v = AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 245759, null);
                GovernmentIdNfcScan.Attributes attributes2 = governmentIdNfcScanComponent.getConfig().getAttributes();
                c6319g1.m31744f(C4567m1.m21990b(displayingM21805v, attributes2 != null ? attributes2.getUnableToScanTransitionComponentName() : null));
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Y */
    public static final Unit m27310Y(C6319g1 c6319g1, AbstractC4538i4 abstractC4538i4, C10388d6 component, Map componentParams) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(componentParams, "componentParams");
        AbstractC4538i4.Displaying displaying = (AbstractC4538i4.Displaying) abstractC4538i4;
        c6319g1.m27360w0(component, true, displaying);
        c6319g1.m31744f(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, new AbstractC4538i4.b.VerifyReusablePersona(component, componentParams), false, false, null, null, null, false, 0, null, 0, 261887, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Z */
    public static final Unit m27311Z(C6319g1 c6319g1) {
        c6319g1.m31743e(C4620s6.c.a.f18631a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: a0 */
    public static final Unit m27312a0(C6319g1 c6319g1, AbstractC4538i4 abstractC4538i4, InputAddressComponent component, String addressId) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        AbstractC4538i4.Displaying displaying = (AbstractC4538i4.Displaying) abstractC4538i4;
        c6319g1.m31744f(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), component, component.m17871V(addressId).m17868S(Boolean.TRUE)), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262142, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: b0 */
    public static final Unit m27313b0(C6319g1 c6319g1, AbstractC4538i4 abstractC4538i4) {
        c6319g1.m31744f(AbstractC4538i4.Displaying.m21805v((AbstractC4538i4.Displaying) abstractC4538i4, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262127, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: c0 */
    public static final Unit m27314c0(C6319g1 c6319g1, C4620s6.Input input, AbstractC4538i4 abstractC4538i4, InterfaceC10529x5 component) {
        Intrinsics.checkNotNullParameter(component, "component");
        c6319g1.componentWorkHelper.m27287H(input, (AbstractC4538i4.Displaying) abstractC4538i4, c6319g1.m31742d(), component, new h(c6319g1));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: d0 */
    public static final Unit m27315d0(C6319g1 c6319g1, AbstractC4538i4 abstractC4538i4, CreatePersonaSheetComponent createReusablePersonaComponent, InterfaceC10529x5 buttonClicked) {
        Intrinsics.checkNotNullParameter(createReusablePersonaComponent, "createReusablePersonaComponent");
        Intrinsics.checkNotNullParameter(buttonClicked, "buttonClicked");
        AbstractC4538i4.Displaying displaying = (AbstractC4538i4.Displaying) abstractC4538i4;
        List<InterfaceC10529x5> components = displaying.getComponents();
        InterfaceC10418i interfaceC10418i = buttonClicked instanceof InterfaceC10418i ? (InterfaceC10418i) buttonClicked : null;
        if (interfaceC10418i != null) {
            interfaceC10418i.mo17838b(true);
        }
        Unit unit = Unit.f28062a;
        c6319g1.m31744f(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(components, createReusablePersonaComponent, C10481r.m41671b(createReusablePersonaComponent, buttonClicked, buttonClicked)), null, null, null, null, null, null, null, new AbstractC4538i4.b.CreateReusablePersona(createReusablePersonaComponent), false, false, null, null, null, false, 0, null, 0, 261886, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e0 */
    public static final Unit m27316e0(C6319g1 c6319g1, AbstractC4538i4 abstractC4538i4) {
        c6319g1.m31744f(AbstractC4538i4.Displaying.m21805v((AbstractC4538i4.Displaying) abstractC4538i4, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 245759, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: f0 */
    public static final Unit m27317f0(C6319g1 c6319g1, boolean z10, AbstractC4538i4 abstractC4538i4, C6286i.b it) {
        AbstractC4538i4.Displaying displaying;
        Intrinsics.checkNotNullParameter(it, "it");
        int i10 = f.f24106a[it.getPermissionState().getResult().ordinal()];
        if (i10 == 1) {
            InterfaceC7687h interfaceC7687hM31756i = c6319g1.m31742d().m31756i();
            displaying = interfaceC7687hM31756i instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) interfaceC7687hM31756i : null;
            if (displaying == null) {
                return Unit.f28062a;
            }
            c6319g1.m27356m0(displaying);
        } else if (i10 != 2) {
            if (i10 != 3) {
                throw new C13944l();
            }
            c6319g1.m31744f(AbstractC4538i4.Displaying.m21805v((AbstractC4538i4.Displaying) abstractC4538i4, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 261119, null));
        } else if (z10) {
            InterfaceC7687h interfaceC7687hM31756i2 = c6319g1.m31742d().m31756i();
            displaying = interfaceC7687hM31756i2 instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) interfaceC7687hM31756i2 : null;
            if (displaying == null) {
                return Unit.f28062a;
            }
            c6319g1.m27356m0(displaying);
        } else {
            c6319g1.m31744f(AbstractC4538i4.Displaying.m21805v((AbstractC4538i4.Displaying) abstractC4538i4, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 261119, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: g0 */
    public static final boolean m27319g0(InterfaceC10418i component) {
        Intrinsics.checkNotNullParameter(component, "component");
        return component.getAutoSubmitIntervalSeconds() != null;
    }

    /* JADX INFO: renamed from: h0 */
    public static final Unit m27321h0(C6319g1 c6319g1, AbstractC4538i4 abstractC4538i4, C4620s6.Input input, InterfaceC10529x5 uiComponent, boolean z10, Map componentParams) {
        Intrinsics.checkNotNullParameter(uiComponent, "uiComponent");
        Intrinsics.checkNotNullParameter(componentParams, "componentParams");
        UiStepButtonType uiStepButtonTypeM21994a = C4570m4.m21994a(uiComponent);
        if (uiStepButtonTypeM21994a != null) {
            TrackingEventsLogger.logUiStepButtonEvent$default(c6319g1.trackingEventsLogger, uiStepButtonTypeM21994a, uiComponent.getName(), ((AbstractC4538i4.Displaying) abstractC4538i4).getStepName(), false, 8, null);
        }
        AbstractC4538i4.Displaying displaying = (AbstractC4538i4.Displaying) abstractC4538i4;
        c6319g1.m27360w0(uiComponent, z10, displaying);
        if (input.getInquirySessionConfig().getGpsCollectionRequirement() == EnumC6292a.NONE || displaying.getHasRequestedGpsPermissions()) {
            InterfaceC7687h interfaceC7687hM31756i = c6319g1.m31742d().m31756i();
            AbstractC4538i4.Displaying displaying2 = interfaceC7687hM31756i instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) interfaceC7687hM31756i : null;
            if (displaying2 == null) {
                return Unit.f28062a;
            }
            AbstractC4538i4.Displaying displayingM21805v = AbstractC4538i4.Displaying.m21805v(displaying2, null, null, null, null, null, null, null, null, null, false, false, componentParams, uiComponent, null, false, 0, null, 0, 255999, null);
            c6319g1.m31744f(displayingM21805v);
            c6319g1.m27356m0(displayingM21805v);
        } else {
            c6319g1.m31744f(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, true, componentParams, uiComponent, null, false, 0, null, 0, 254975, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: i0 */
    public static final Unit m27323i0(C6319g1 c6319g1, AbstractC4538i4 abstractC4538i4) {
        TrackingEventsLogger.logUiStepButtonEvent$default(c6319g1.trackingEventsLogger, UiStepButtonType.Complete, null, ((AbstractC4538i4.Displaying) abstractC4538i4).getStepName(), false, 10, null);
        c6319g1.m31743e(C4620s6.c.C14070c.f18633a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o0 */
    public static final Unit m27330o0(Function1 function1, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: q0 */
    public static final Unit m27333q0(C6319g1 c6319g1, AbstractC4538i4.Displaying displaying, final AbstractC4538i4.Displaying.NfcScan nfcScan, GovernmentIdNfcScanComponent governmentIdNfcScanComponent, AbstractC4459l output) {
        String scanDocumentError;
        Intrinsics.checkNotNullParameter(output, "output");
        if (Intrinsics.m30301c(output, AbstractC4459l.a.f18088a)) {
            c6319g1.m31744f(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262111, null));
        } else if (output instanceof AbstractC4459l.b) {
            String name = nfcScan.getComponent().getName();
            GovernmentIdNfcScan.Attributes attributes = governmentIdNfcScanComponent.getConfig().getAttributes();
            if (attributes == null || (scanDocumentError = attributes.getScanDocumentError()) == null) {
                scanDocumentError = BuildConfig.FLAVOR;
            }
            c6319g1.m31744f(AbstractC4538i4.Displaying.m21805v(displaying, null, null, C7218o.m30201d(new C4520g2(new UiComponentError.UiInputComponentError(name, BuildConfig.FLAVOR, scanDocumentError), 0L, 2, null)), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262107, null));
        } else if (output instanceof AbstractC4459l.f) {
            InterfaceC7687h interfaceC7687hM31756i = c6319g1.m31742d().m31756i();
            AbstractC4538i4.Displaying displaying2 = interfaceC7687hM31756i instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) interfaceC7687hM31756i : null;
            if (displaying2 == null) {
                return Unit.f28062a;
            }
            GovernmentIdNfcScanComponent governmentIdNfcScanComponent2 = (GovernmentIdNfcScanComponent) C11100h.m43712a(displaying2.getComponents(), C7252d0.m30323b(GovernmentIdNfcScanComponent.class), new Function1() { // from class: hs.x0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C6319g1.m27335r0(nfcScan, (GovernmentIdNfcScanComponent) obj));
                }
            });
            if (governmentIdNfcScanComponent2 == null) {
                return Unit.f28062a;
            }
            AbstractC4459l.f fVar = (AbstractC4459l.f) output;
            governmentIdNfcScanComponent2.getNfcDataController().m43729c(new GovernmentIdNfcData(fVar.getDg1Uri(), fVar.getDg2Uri(), fVar.getSodUri(), fVar.getChipAuthenticationStatus()));
            c6319g1.m31744f(C4567m1.m21990b(displaying, fVar.getSubmitButtonComponentName()));
        } else if (output instanceof AbstractC4459l.e) {
            c6319g1.m31744f(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, false, null, null, null, true, 0, null, 0, 245727, null));
        } else {
            if (!(output instanceof AbstractC4459l.ReenterDetails)) {
                throw new C13944l();
            }
            c6319g1.m31744f(C4567m1.m21990b(displaying, ((AbstractC4459l.ReenterDetails) output).getButtonComponentName()));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r0 */
    public static final boolean m27335r0(AbstractC4538i4.Displaying.NfcScan nfcScan, GovernmentIdNfcScanComponent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m30301c(it.getName(), nfcScan.getComponent().getName());
    }

    /* JADX INFO: renamed from: t0 */
    public static final Unit m27338t0(C6319g1 c6319g1, AbstractC4538i4.Displaying displaying, final JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent, AbstractC13894i output) {
        AbstractC4538i4.Displaying displaying2;
        C11103k c11103kM18002j;
        C11103k c11103kM18002j2;
        Intrinsics.checkNotNullParameter(output, "output");
        if (output instanceof AbstractC13894i.c) {
            InterfaceC7687h interfaceC7687hM31756i = c6319g1.m31742d().m31756i();
            displaying2 = interfaceC7687hM31756i instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) interfaceC7687hM31756i : null;
            if (displaying2 == null) {
                return Unit.f28062a;
            }
            JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent2 = (JpMyNumberNfcScanComponent) C11100h.m43712a(displaying2.getComponents(), C7252d0.m30323b(JpMyNumberNfcScanComponent.class), new Function1() { // from class: hs.v0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C6319g1.m27340u0(jpMyNumberNfcScanComponent, (JpMyNumberNfcScanComponent) obj));
                }
            });
            if (jpMyNumberNfcScanComponent2 != null && (c11103kM18002j2 = jpMyNumberNfcScanComponent2.getScanResultController()) != null) {
                c11103kM18002j2.m43732c(((AbstractC13894i.c) output).getResult());
            }
            c6319g1.m31744f(C4567m1.m21990b(displaying, ((AbstractC13894i.c) output).getTransitionComponentName()));
        } else if (output instanceof AbstractC13894i.b) {
            InterfaceC7687h interfaceC7687hM31756i2 = c6319g1.m31742d().m31756i();
            displaying2 = interfaceC7687hM31756i2 instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) interfaceC7687hM31756i2 : null;
            if (displaying2 == null) {
                return Unit.f28062a;
            }
            JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent3 = (JpMyNumberNfcScanComponent) C11100h.m43712a(displaying2.getComponents(), C7252d0.m30323b(JpMyNumberNfcScanComponent.class), new Function1() { // from class: hs.w0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C6319g1.m27342v0(jpMyNumberNfcScanComponent, (JpMyNumberNfcScanComponent) obj));
                }
            });
            if (jpMyNumberNfcScanComponent3 != null && (c11103kM18002j = jpMyNumberNfcScanComponent3.getScanResultController()) != null) {
                c11103kM18002j.m43732c(((AbstractC13894i.b) output).getResult());
            }
            String transitionComponentName = ((AbstractC13894i.b) output).getTransitionComponentName();
            if (transitionComponentName == null || transitionComponentName.length() == 0) {
                c6319g1.m31744f(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262079, null));
            } else {
                c6319g1.m31744f(C4567m1.m21990b(displaying, transitionComponentName));
            }
        } else {
            if (!Intrinsics.m30301c(output, AbstractC13894i.a.f50419a)) {
                throw new C13944l();
            }
            c6319g1.m31744f(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262079, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: u0 */
    public static final boolean m27340u0(JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent, JpMyNumberNfcScanComponent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m30301c(it.getName(), jpMyNumberNfcScanComponent.getName());
    }

    /* JADX INFO: renamed from: v0 */
    public static final boolean m27342v0(JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent, JpMyNumberNfcScanComponent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m30301c(it.getName(), jpMyNumberNfcScanComponent.getName());
    }

    /* JADX INFO: renamed from: x0 */
    public static final Unit m27345x0(boolean z10, InterfaceC10529x5 interfaceC10529x5, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof InterfaceC10505u2) {
            ((InterfaceC10505u2) it).mo17838b(z10 ? Intrinsics.m30301c(it.getName(), interfaceC10529x5.getName()) : true);
        }
        return Unit.f28062a;
    }

    @NotNull
    /* JADX INFO: renamed from: M */
    public final AbstractC4538i4 m27348M(@NotNull C4620s6.Input props) {
        List<InterfaceC10529x5> listM30215k;
        Intrinsics.checkNotNullParameter(props, "props");
        List<UiComponentConfig> components = props.getComponents();
        if (components == null || (listM30215k = C3390g.m18108i(components)) == null) {
            listM30215k = C7220p.m30215k();
        }
        if (!this.featureFlagManager.m44600a(C11445t.f42060a)) {
            listM30215k = C4567m1.m21992d(listM30215k);
        }
        List<InterfaceC10529x5> list = listM30215k;
        String stepName = props.getStepName();
        StepStyles.UiStepStyle styles = props.getStyles();
        List<C4520g2> listM22156s = props.m22156s();
        if (listM22156s == null) {
            listM22156s = C7220p.m30215k();
        }
        return new AbstractC4538i4.Displaying(list, stepName, listM22156s, styles, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262128, null);
    }

    /* JADX INFO: renamed from: N */
    public final void m27349N(JpMyNumberNfcScanComponent component, AbstractC4538i4.Displaying renderState) {
        String enableNfcPrompt;
        if (component.getValidOperation() == null) {
            return;
        }
        if (!m27353j0(component)) {
            m27360w0(component, true, renderState);
            m31744f(AbstractC4538i4.Displaying.m21805v(renderState, null, null, C7220p.m30215k(), null, null, null, new AbstractC4538i4.Displaying.JpMyNumberNfcScan(component), null, null, false, false, null, null, null, false, 0, null, 0, 262075, null));
            return;
        }
        String name = component.getName();
        JpMyNumberNfcScan.Attributes attributes = component.getConfig().getAttributes();
        if (attributes == null || (enableNfcPrompt = attributes.getEnableNfcPrompt()) == null) {
            enableNfcPrompt = BuildConfig.FLAVOR;
        }
        m31744f(AbstractC4538i4.Displaying.m21805v(renderState, null, null, C7218o.m30201d(new C4520g2(new UiComponentError.UiInputComponentError(name, BuildConfig.FLAVOR, enableNfcPrompt), 0L, 2, null)), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262139, null));
    }

    /* JADX INFO: renamed from: O */
    public final void m27350O(GovernmentIdNfcScanComponent component, AbstractC4538i4.Displaying renderState) {
        m27360w0(component, true, renderState);
        m31744f(AbstractC4538i4.Displaying.m21805v(renderState, null, null, null, null, null, new AbstractC4538i4.Displaying.NfcScan(component), null, null, null, false, false, null, null, null, false, renderState.getNfcScanAttemptCount() + 1, null, 0, 212959, null));
    }

    /* JADX INFO: renamed from: P */
    public final void m27351P(C4620s6.Input renderProps, final AbstractC4538i4.Displaying renderState) {
        final AbstractC4538i4.b pendingAction = renderState.getPendingAction();
        if (pendingAction instanceof AbstractC4538i4.b.CreateReusablePersona) {
            C7686g<AbstractC4538i4> c7686gM31742d = m31742d();
            C4583o1.a aVar = this.createReusablePersonaWorkerFactory;
            String sessionToken = renderProps.getSessionToken();
            String inquiryId = renderProps.getInquiryId();
            AbstractC4538i4.b.CreateReusablePersona createReusablePersona = (AbstractC4538i4.b.CreateReusablePersona) pendingAction;
            String url = createReusablePersona.getCreatePersonaSheetComponent().getUrl();
            if (url == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            c7686gM31742d.m31760n(aVar.mo22004a(sessionToken, inquiryId, url, createReusablePersona.getCreatePersonaSheetComponent().getName()), new Function1() { // from class: hs.s0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6319g1.m27303Q(pendingAction, this, renderState, (C4583o1.b) obj);
                }
            });
            return;
        }
        if (!(pendingAction instanceof AbstractC4538i4.b.VerifyReusablePersona)) {
            if (pendingAction != null) {
                throw new C13944l();
            }
            return;
        }
        C7686g<AbstractC4538i4> c7686gM31742d2 = m31742d();
        C4660x6.a aVar2 = this.verifyReusablePersonaWorkerFactory;
        String sessionToken2 = renderProps.getSessionToken();
        String inquiryId2 = renderProps.getInquiryId();
        AbstractC4538i4.b.VerifyReusablePersona verifyReusablePersona = (AbstractC4538i4.b.VerifyReusablePersona) pendingAction;
        String url2 = verifyReusablePersona.getVerifyPersonaButtonComponent().getUrl();
        if (url2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        c7686gM31742d2.m31760n(aVar2.mo22227a(sessionToken2, inquiryId2, url2, verifyReusablePersona.getVerifyPersonaButtonComponent().getName(), verifyReusablePersona.m21839a()), new Function1() { // from class: hs.t0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6319g1.m27304R(this.f24214a, renderState, (C4660x6.b) obj);
            }
        });
    }

    /* JADX INFO: renamed from: S */
    public final Object m27352S(final C4620s6.Input input, final AbstractC4538i4 abstractC4538i4, InterfaceC4681b<? super Unit> interfaceC4681b) {
        boolean z10;
        C4620s6.d.a.AutoSubmit autoSubmit;
        if (input.getIsRestoringState()) {
            return Unit.f28062a;
        }
        if (!(abstractC4538i4 instanceof AbstractC4538i4.Displaying)) {
            throw new C13944l();
        }
        AbstractC4538i4.Displaying displaying = (AbstractC4538i4.Displaying) abstractC4538i4;
        m27351P(input, displaying);
        final InterfaceC10405g0 interfaceC10405g0 = (InterfaceC10405g0) C11100h.m43712a(displaying.getComponents(), C7252d0.m30323b(InterfaceC10405g0.class), g.f24108a);
        this.navigationStateManager.m28162c(input.getBackStepEnabled(), input.getCancelButtonEnabled(), displaying.getPendingAction() == null && !input.getIsSubmitting(), interfaceC10405g0 != null && interfaceC10405g0.isEnabled());
        m27357n0(displaying.getComponents(), new Function1() { // from class: hs.r0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6319g1.m27314c0(this.f24202a, input, abstractC4538i4, (InterfaceC10529x5) obj);
            }
        });
        if (displaying.getNfcScan() != null) {
            m27358p0(input, displaying, displaying.getNfcScan());
        }
        if (displaying.getJpMyNumberNfcScan() != null) {
            m27359s0(input, displaying, displaying.getJpMyNumberNfcScan());
        }
        EnumC5381n0 enumC5381n0 = input.getInquirySessionConfig().getGpsPrecisionRequirement() == EnumC6296e.ROUGH ? EnumC5381n0.RoughLocation : EnumC5381n0.PreciseLocation;
        final boolean z11 = input.getInquirySessionConfig().getGpsCollectionRequirement() == EnumC6292a.OPTIONAL;
        if (displaying.getIsRequestingGpsPermissions()) {
            C7686g<AbstractC4538i4> c7686gM31742d = m31742d();
            C6286i.a aVar = this.permissionRequestWorkerFactory;
            String gpsPermissionsTitle = input.getGpsPermissionsTitle();
            if (gpsPermissionsTitle == null) {
                gpsPermissionsTitle = BuildConfig.FLAVOR;
            }
            String gpsPermissionsRationale = input.getGpsPermissionsRationale();
            if (gpsPermissionsRationale == null) {
                gpsPermissionsRationale = "Gps permission are required to verify your identity";
            }
            Context context = this.applicationContext;
            String string = context.getString(C6910g.f27261c0, C12928g.m49497b(context));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String gpsFeatureModalPositiveButton = input.getGpsFeatureModalPositiveButton();
            if (gpsFeatureModalPositiveButton == null) {
                gpsFeatureModalPositiveButton = this.applicationContext.getString(C6910g.f27233D);
                Intrinsics.checkNotNullExpressionValue(gpsFeatureModalPositiveButton, "getString(...)");
            }
            String gpsPermissionsModalNegativeButton = input.getGpsPermissionsModalNegativeButton();
            if (gpsPermissionsModalNegativeButton == null) {
                gpsPermissionsModalNegativeButton = this.applicationContext.getString(C6910g.f27233D);
                Intrinsics.checkNotNullExpressionValue(gpsPermissionsModalNegativeButton, "getString(...)");
            }
            c7686gM31742d.m31760n(aVar.mo27187a(new C5382n1.Props(enumC5381n0, z11, gpsPermissionsTitle, gpsPermissionsRationale, string, gpsFeatureModalPositiveButton, gpsPermissionsModalNegativeButton, input.getGpsFeatureTitle(), input.getGpsFeatureRationale(), input.getGpsPermissionsModalNegativeButton(), input.getStyles())), new Function1() { // from class: hs.e1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6319g1.m27317f0(this.f24055a, z11, abstractC4538i4, (C6286i.b) obj);
                }
            });
        } else {
            displaying = displaying;
        }
        String error = displaying.getError();
        if (error == null && input.getTransitionError() != null) {
            error = this.applicationContext.getString(C6910g.f27231B);
        }
        String str = error;
        if (displaying.getAutoSubmit() == null) {
            InterfaceC10418i interfaceC10418i = (InterfaceC10418i) C11100h.m43712a(displaying.getComponents(), C7252d0.m30323b(InterfaceC10418i.class), new Function1() { // from class: hs.f1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C6319g1.m27319g0((InterfaceC10418i) obj));
                }
            });
            if (interfaceC10418i != null) {
                m31742d().m31759m("begin_countdown", new i(abstractC4538i4, interfaceC10418i, null));
            }
        }
        AbstractC4538i4.Displaying.AutoSubmit autoSubmit2 = displaying.getAutoSubmit();
        if (autoSubmit2 != null) {
            z10 = true;
            if (autoSubmit2.getCountdown() >= 1) {
                m31742d().m31759m("countdown_" + autoSubmit2.getCountdown(), new j(autoSubmit2, this, abstractC4538i4, null));
            }
        } else {
            z10 = true;
        }
        List<InterfaceC10529x5> components = displaying.getComponents();
        List<UiComponentConfig> components2 = input.getComponents();
        List<C4520g2> listM21820x = displaying.m21820x();
        List<C4520g2> listM22156s = input.m22156s();
        if (listM22156s == null) {
            listM22156s = C7220p.m30215k();
        }
        List listW0 = CollectionsKt.m30052w0(listM21820x, listM22156s);
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        String navBarTitle = input.getNavBarTitle();
        if (input.getIsSubmitting() || displaying.getAutoSubmit() == null) {
            autoSubmit = null;
        } else {
            autoSubmit = new C4620s6.d.a.AutoSubmit(displaying.getAutoSubmit().getComponent(), displaying.getAutoSubmit().getCountdownText(), displaying.getAutoSubmit().getCountdown() <= 0 ? z10 : false);
        }
        Object objM5707g = C0987i.m5707g(C0979g1.m5663c(), new k(new C4620s6.d.a(components, components2, listW0, c6663aM28161b, navBarTitle, new InterfaceC10125n() { // from class: hs.h0
            @Override // p369pu.InterfaceC10125n
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C6319g1.m27321h0(this.f24131a, abstractC4538i4, input, (InterfaceC10529x5) obj, ((Boolean) obj2).booleanValue(), (Map) obj3);
            }
        }, new Function0() { // from class: hs.i0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C6319g1.m27323i0(this.f24150a, abstractC4538i4);
            }
        }, new Function0() { // from class: hs.j0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C6319g1.m27305T(this.f24156a, abstractC4538i4, input);
            }
        }, new Function1() { // from class: hs.k0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6319g1.m27306U(this.f24162a, abstractC4538i4, (GovernmentIdNfcScanComponent) obj);
            }
        }, new Function1() { // from class: hs.l0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6319g1.m27307V(this.f24166a, abstractC4538i4, (JpMyNumberNfcScanComponent) obj);
            }
        }, new Function0() { // from class: hs.m0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C6319g1.m27308W(interfaceC10405g0, this, abstractC4538i4);
            }
        }, new Function0() { // from class: hs.n0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C6319g1.m27309X(interfaceC10405g0, this, abstractC4538i4);
            }
        }, new Function2() { // from class: hs.y0
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C6319g1.m27310Y(this.f24236a, abstractC4538i4, (C10388d6) obj, (Map) obj2);
            }
        }, autoSubmit, new Function0() { // from class: hs.z0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C6319g1.m27311Z(this.f24241a);
            }
        }, new Function2() { // from class: hs.a1
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C6319g1.m27312a0(this.f24015a, abstractC4538i4, (InputAddressComponent) obj, (String) obj2);
            }
        }, (displaying.getPendingAction() != null || input.getIsSubmitting()) ? z10 : false, displaying.getStyles(), str, new Function0() { // from class: hs.b1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C6319g1.m27313b0(this.f24025a, abstractC4538i4);
            }
        }, new Function2() { // from class: hs.c1
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C6319g1.m27315d0(this.f24035a, abstractC4538i4, (CreatePersonaSheetComponent) obj, (InterfaceC10529x5) obj2);
            }
        }, interfaceC10405g0 != null ? interfaceC10405g0.mo17845o1(displaying.getNfcScanAttemptCount()) : null, displaying.getShowHelpBottomSheet(), new Function0() { // from class: hs.d1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C6319g1.m27316e0(this.f24044a, abstractC4538i4);
            }
        }), null), interfaceC4681b);
        return objM5707g == C5447c.m24843e() ? objM5707g : Unit.f28062a;
    }

    /* JADX INFO: renamed from: j0 */
    public final boolean m27353j0(JpMyNumberNfcScanComponent component) {
        List<String> listM52586d;
        if (!this.sandboxFlags.m30754c()) {
            return !C13902q.f50467a.m52582c(this.applicationContext);
        }
        JpMyNumberNfcScan.Attributes attributes = component.getConfig().getAttributes();
        boolean zM30301c = attributes != null ? Intrinsics.m30301c(attributes.getPreferVendorMocks(), Boolean.TRUE) : false;
        JpMyNumberNfcValidOperation jpMyNumberNfcValidOperationM18003k = component.getValidOperation();
        return !zM30301c && C13905t.f50476a.m52588a((jpMyNumberNfcValidOperationM18003k == null || (listM52586d = jpMyNumberNfcValidOperationM18003k.m52586d()) == null) ? null : (String) CollectionsKt.firstOrNull(listM52586d));
    }

    /* JADX INFO: renamed from: k0 */
    public final void m27354k0(C4620s6.Input renderProps, AbstractC4538i4 renderState) {
        AbstractC3894i dVar;
        if (!(renderState instanceof AbstractC4538i4.Displaying)) {
            throw new C13944l();
        }
        AbstractC4538i4.Displaying displaying = (AbstractC4538i4.Displaying) renderState;
        if (displaying.getPendingAction() != null) {
            AbstractC4538i4.b pendingAction = displaying.getPendingAction();
            if (pendingAction instanceof AbstractC4538i4.b.CreateReusablePersona) {
                dVar = new AbstractC3894i.a(renderProps.getStepName());
            } else {
                if (!(pendingAction instanceof AbstractC4538i4.b.VerifyReusablePersona)) {
                    throw new C13944l();
                }
                dVar = new AbstractC3894i.g(renderProps.getStepName());
            }
        } else {
            dVar = displaying.getNfcScan() != null ? new AbstractC3894i.d(renderProps.getStepName()) : new AbstractC3894i.f(renderProps.getStepName());
        }
        this.externalEventLogger.m19866c(dVar);
        this.trackingEventsLogger.logInquiryPageViewEvent(dVar.getStepName(), dVar.toString(), false);
    }

    /* JADX INFO: renamed from: l0 */
    public final void m27355l0() {
    }

    /* JADX INFO: renamed from: m0 */
    public final void m27356m0(AbstractC4538i4.Displaying renderState) {
        InterfaceC10529x5 triggeringComponent = renderState.getTriggeringComponent();
        Map<String, ComponentParam> mapM21821y = renderState.m21821y();
        if (triggeringComponent == null || mapM21821y == null) {
            return;
        }
        m31743e(new C4620s6.c.FinishedWithoutTransition(triggeringComponent, mapM21821y, renderState.getStepName()));
    }

    /* JADX INFO: renamed from: n0 */
    public final void m27357n0(List<? extends InterfaceC10529x5> list, final Function1<? super InterfaceC10529x5, Unit> function1) {
        for (InterfaceC10529x5 interfaceC10529x5 : list) {
            if (interfaceC10529x5 instanceof InterfaceC10536y5) {
                m27357n0(((InterfaceC10536y5) interfaceC10529x5).getChildren(), new Function1() { // from class: hs.u0
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C6319g1.m27330o0(function1, (InterfaceC10529x5) obj);
                    }
                });
            } else {
                function1.invoke(interfaceC10529x5);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:91:0x0145 A[PHI: r12
      0x0145: PHI (r12v11 java.lang.String) = (r12v3 java.lang.String), (r12v12 java.lang.String) binds: [B:95:0x0150, B:89:0x0142] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: p0 */
    public final void m27358p0(C4620s6.Input renderProps, final AbstractC4538i4.Displaying renderState, final AbstractC4538i4.Displaying.NfcScan nfcScan) {
        List<? extends EnumC4450c> listM30218n;
        String scanDocumentError;
        String str;
        String incorrectIdDetailsTransitionComponentName;
        String unableToScanTransitionComponentName;
        String successfulScanTransitionComponentName;
        String rescanDocumentPrompt;
        String scanDocumentPromptTitle;
        String errorModalReenterIdDetailsButtonText;
        String errorModalTroubleshootingTipsButtonText;
        String errorModalTryAgainButtonText;
        String errorModalGenericErrorText;
        String errorModalGenericErrorTitle;
        String errorModalIncorrectIdDetailsText;
        String errorModalIncorrectIdDetailsTitle;
        String errorModalLostConnectionText;
        String errorModalLostConnectionTitle;
        String errorModalChipNotDetectedText;
        String errorModalChipNotDetectedTitle;
        String scanDocumentError2;
        String authenticationErrorPrompt;
        String enableNfcPrompt;
        String scanDocumentSuccess;
        String scanDocumentSuccessTitle;
        String authenticatingTitle;
        String readingTitle;
        String reading;
        String authenticating;
        String scanDocumentPrompt;
        String scanDocumentPromptTitle2;
        List<GovernmentIdNfcScan.DataGroupTypes> enabledDataGroups;
        EnumC4450c enumC4450c;
        final GovernmentIdNfcScanComponent component = nfcScan.getComponent();
        String strMo36194b = component.getCardAccessNumberController().mo36194b();
        String strMo36194b2 = component.getDocumentNumberController().mo36194b();
        Date dateM43704b = component.getDateOfBirthController().m43704b();
        Date dateM43704b2 = component.getExpirationDateController().m43704b();
        GovernmentIdNfcScan.Attributes attributes = component.getConfig().getAttributes();
        if (StringsKt.m30512p0(strMo36194b2) || dateM43704b == null || dateM43704b2 == null) {
            m31742d().m31759m("client_side_nfc_form_validation", new l(attributes, this, strMo36194b2, dateM43704b, dateM43704b2, nfcScan, renderState, null));
            return;
        }
        MrzKey mrzKey = new MrzKey(strMo36194b2, dateM43704b2, dateM43704b);
        if (attributes == null || (enabledDataGroups = attributes.getEnabledDataGroups()) == null) {
            listM30218n = C7220p.m30218n(EnumC4450c.Dg1, EnumC4450c.Dg2, EnumC4450c.Sod);
        } else {
            listM30218n = new ArrayList<>();
            Iterator<T> it = enabledDataGroups.iterator();
            while (it.hasNext()) {
                int i10 = f.f24107b[((GovernmentIdNfcScan.DataGroupTypes) it.next()).ordinal()];
                if (i10 == 1) {
                    enumC4450c = EnumC4450c.Dg1;
                } else if (i10 == 2) {
                    enumC4450c = EnumC4450c.Dg2;
                } else if (i10 != 3) {
                    enumC4450c = i10 != 4 ? null : EnumC4450c.Sod;
                } else {
                    enumC4450c = EnumC4450c.Dg14;
                }
                if (enumC4450c != null) {
                    listM30218n.add(enumC4450c);
                }
            }
        }
        C7686g<AbstractC4538i4> c7686gM31742d = m31742d();
        C4463p.a aVar = this.nfcScanWorkerFactory;
        String str2 = (attributes == null || (scanDocumentPromptTitle2 = attributes.getScanDocumentPromptTitle()) == null) ? BuildConfig.FLAVOR : scanDocumentPromptTitle2;
        String str3 = (attributes == null || (scanDocumentPrompt = attributes.getScanDocumentPrompt()) == null) ? BuildConfig.FLAVOR : scanDocumentPrompt;
        String str4 = (attributes == null || (authenticating = attributes.getAuthenticating()) == null) ? BuildConfig.FLAVOR : authenticating;
        String str5 = (attributes == null || (reading = attributes.getReading()) == null) ? BuildConfig.FLAVOR : reading;
        String str6 = (attributes == null || (readingTitle = attributes.getReadingTitle()) == null) ? BuildConfig.FLAVOR : readingTitle;
        String str7 = (attributes == null || (authenticatingTitle = attributes.getAuthenticatingTitle()) == null) ? BuildConfig.FLAVOR : authenticatingTitle;
        String string = this.applicationContext.getString(C6910g.f27232C);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str8 = (attributes == null || (scanDocumentSuccessTitle = attributes.getScanDocumentSuccessTitle()) == null) ? BuildConfig.FLAVOR : scanDocumentSuccessTitle;
        String str9 = (attributes == null || (scanDocumentSuccess = attributes.getScanDocumentSuccess()) == null) ? BuildConfig.FLAVOR : scanDocumentSuccess;
        String str10 = (attributes == null || (enableNfcPrompt = attributes.getEnableNfcPrompt()) == null) ? BuildConfig.FLAVOR : enableNfcPrompt;
        String string2 = this.applicationContext.getString(C6910g.f27233D);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = this.applicationContext.getString(C6910g.f27232C);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        if (attributes == null || (scanDocumentError = attributes.getConnectionLostPrompt()) == null) {
            scanDocumentError = attributes != null ? attributes.getScanDocumentError() : null;
            if (scanDocumentError == null) {
                str = BuildConfig.FLAVOR;
            } else {
                str = scanDocumentError;
            }
        } else {
            str = scanDocumentError;
        }
        String string4 = this.applicationContext.getString(C6910g.f27235F);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String str11 = (attributes == null || (authenticationErrorPrompt = attributes.getAuthenticationErrorPrompt()) == null) ? BuildConfig.FLAVOR : authenticationErrorPrompt;
        String string5 = this.applicationContext.getString(C6910g.f27235F);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String str12 = (attributes == null || (scanDocumentError2 = attributes.getScanDocumentError()) == null) ? BuildConfig.FLAVOR : scanDocumentError2;
        String string6 = this.applicationContext.getString(C6910g.f27235F);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        c7686gM31742d.m31760n(aVar.mo21635a(strMo36194b, mrzKey, new PassportNfcStrings(str2, str3, str4, str7, str5, str6, string, str8, str9, str10, string2, string3, str, string4, str11, string5, str12, string6, (attributes == null || (errorModalChipNotDetectedTitle = attributes.getErrorModalChipNotDetectedTitle()) == null) ? BuildConfig.FLAVOR : errorModalChipNotDetectedTitle, (attributes == null || (errorModalChipNotDetectedText = attributes.getErrorModalChipNotDetectedText()) == null) ? BuildConfig.FLAVOR : errorModalChipNotDetectedText, (attributes == null || (errorModalLostConnectionTitle = attributes.getErrorModalLostConnectionTitle()) == null) ? BuildConfig.FLAVOR : errorModalLostConnectionTitle, (attributes == null || (errorModalLostConnectionText = attributes.getErrorModalLostConnectionText()) == null) ? BuildConfig.FLAVOR : errorModalLostConnectionText, (attributes == null || (errorModalIncorrectIdDetailsTitle = attributes.getErrorModalIncorrectIdDetailsTitle()) == null) ? BuildConfig.FLAVOR : errorModalIncorrectIdDetailsTitle, (attributes == null || (errorModalIncorrectIdDetailsText = attributes.getErrorModalIncorrectIdDetailsText()) == null) ? BuildConfig.FLAVOR : errorModalIncorrectIdDetailsText, (attributes == null || (errorModalGenericErrorTitle = attributes.getErrorModalGenericErrorTitle()) == null) ? BuildConfig.FLAVOR : errorModalGenericErrorTitle, (attributes == null || (errorModalGenericErrorText = attributes.getErrorModalGenericErrorText()) == null) ? BuildConfig.FLAVOR : errorModalGenericErrorText, (attributes == null || (errorModalTryAgainButtonText = attributes.getErrorModalTryAgainButtonText()) == null) ? BuildConfig.FLAVOR : errorModalTryAgainButtonText, (attributes == null || (errorModalTroubleshootingTipsButtonText = attributes.getErrorModalTroubleshootingTipsButtonText()) == null) ? BuildConfig.FLAVOR : errorModalTroubleshootingTipsButtonText, (attributes == null || (errorModalReenterIdDetailsButtonText = attributes.getErrorModalReenterIdDetailsButtonText()) == null) ? BuildConfig.FLAVOR : errorModalReenterIdDetailsButtonText, (attributes == null || (scanDocumentPromptTitle = attributes.getScanDocumentPromptTitle()) == null) ? BuildConfig.FLAVOR : scanDocumentPromptTitle, (attributes == null || (rescanDocumentPrompt = attributes.getRescanDocumentPrompt()) == null) ? BuildConfig.FLAVOR : rescanDocumentPrompt, (attributes == null || (successfulScanTransitionComponentName = attributes.getSuccessfulScanTransitionComponentName()) == null) ? BuildConfig.FLAVOR : successfulScanTransitionComponentName, (attributes == null || (unableToScanTransitionComponentName = attributes.getUnableToScanTransitionComponentName()) == null) ? BuildConfig.FLAVOR : unableToScanTransitionComponentName, (attributes == null || (incorrectIdDetailsTransitionComponentName = attributes.getIncorrectIdDetailsTransitionComponentName()) == null) ? BuildConfig.FLAVOR : incorrectIdDetailsTransitionComponentName), listM30218n, renderProps.getStyles(), null, component.getConfig().getStyles()), new Function1() { // from class: hs.o0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6319g1.m27333q0(this.f24184a, renderState, nfcScan, component, (AbstractC4459l) obj);
            }
        });
    }

    /* JADX INFO: renamed from: s0 */
    public final void m27359s0(C4620s6.Input renderProps, final AbstractC4538i4.Displaying renderState, AbstractC4538i4.Displaying.JpMyNumberNfcScan jpMyNumberNfcScan) {
        Boolean preferVendorMocks;
        final JpMyNumberNfcScanComponent component = jpMyNumberNfcScan.getComponent();
        JpMyNumberNfcValidOperation jpMyNumberNfcValidOperationM18003k = component.getValidOperation();
        if (jpMyNumberNfcValidOperationM18003k == null) {
            return;
        }
        JpMyNumberNfcScan.Attributes attributes = component.getConfig().getAttributes();
        m31742d().m31760n(this.scanJpMyNumberNfcWorkerFactory.mo52600a(jpMyNumberNfcValidOperationM18003k, JpMyNumberNfcStrings.INSTANCE.m52577a(attributes), attributes != null ? attributes.getTransitionComponents() : null, component.getConfig().getStyles(), renderProps.getStyles(), null, (attributes == null || (preferVendorMocks = attributes.getPreferVendorMocks()) == null) ? false : preferVendorMocks.booleanValue()), new Function1() { // from class: hs.p0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6319g1.m27338t0(this.f24192a, renderState, component, (AbstractC13894i) obj);
            }
        });
    }

    /* JADX INFO: renamed from: w0 */
    public final void m27360w0(final InterfaceC10529x5 tappedUiComponent, final boolean isTappedComponentVisible, AbstractC4538i4.Displaying renderState) {
        m27357n0(renderState.getComponents(), new Function1() { // from class: hs.q0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6319g1.m27345x0(isTappedComponentVisible, tappedUiComponent, (InterfaceC10529x5) obj);
            }
        });
    }
}
