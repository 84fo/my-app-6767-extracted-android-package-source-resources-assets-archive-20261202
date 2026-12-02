package p509vo;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.governmentid.network.AutoClassifyWorker;
import com.withpersona.sdk2.inquiry.network.core.ErrorResponse;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import com.withpersona.sdk2.inquiry.tracking.model.GovIdCaptureButtonType;
import com.withpersona.sdk2.inquiry.tracking.model.GovernmentIdButtonEventData;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p201ip.C6636l;
import p277ln.AbstractC7629k;
import p277ln.AbstractC7636r;
import p277ln.C7619b0;
import p277ln.C7641w;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;
import sn.C11060v;

/* JADX INFO: renamed from: vo.x3 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aU\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022&\u0010\n\u001a\"0\u0004R\u001a\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006j\u0002`\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011\u001aU\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022&\u0010\n\u001a\"0\u0004R\u001a\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006j\u0002`\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015\u001a=\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u00022\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m29992d2 = {"Lvo/d2$a;", "renderProps", "Lvo/j0$j;", "renderState", "Lln/k$a;", "Lcom/withpersona/sdk2/inquiry/governmentid/RenderContext;", "Lln/k;", "Lvo/j0;", "Lvo/d2$b;", BuildConfig.FLAVOR, "context", "Lip/l;", "videoCaptureHelper", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", BuildConfig.FLAVOR, "h", "(Lvo/d2$a;Lvo/j0$j;Lln/k$a;Lip/l;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;)V", "Lcom/withpersona/sdk2/inquiry/governmentid/network/AutoClassifyWorker$b;", "autoClassifyWorkerFactory", "j", "(Lvo/d2$a;Lvo/j0$j;Lln/k$a;Lip/l;Lcom/withpersona/sdk2/inquiry/governmentid/network/AutoClassifyWorker$b;)V", "state", BuildConfig.FLAVOR, "Lvo/m;", "captureFrames", "Lvo/f3;", "idConfigsForCountry", "backState", "Lvo/j0$b;", "g", "(Lvo/j0$j;Ljava/util/List;Ljava/util/List;Lvo/j0;)Lvo/j0$b;", "government-id_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12262x3 {
    /* JADX INFO: renamed from: g */
    public static final AbstractC12189j0.AutoClassificationManualSelect m47398g(AbstractC12189j0.j jVar, List<Frame> list, List<IdConfigForCountry> list2, AbstractC12189j0 abstractC12189j0) {
        String countryCode;
        String str;
        if (list2.size() == 1) {
            IdConfigForCountry idConfigForCountry = (IdConfigForCountry) CollectionsKt.m30033d0(list2);
            String idClassKey = idConfigForCountry.m47159g().size() == 1 ? ((IdConfig) CollectionsKt.m30033d0(idConfigForCountry.m47159g())).getIdClassKey() : null;
            countryCode = idConfigForCountry.getCountryCode();
            str = idClassKey;
        } else {
            countryCode = null;
            str = null;
        }
        return new AbstractC12189j0.AutoClassificationManualSelect(jVar.getCurrentPart(), jVar.mo47209D(), jVar.mo47208C(), jVar.getPartIndex(), abstractC12189j0, jVar.getCountryCode(), list, new C11060v(null, null, null, 0, 0, 31, null), list2, countryCode, str);
    }

    /* JADX INFO: renamed from: h */
    public static final void m47399h(@NotNull C12161d2.a renderProps, @NotNull AbstractC12189j0.j renderState, @NotNull AbstractC7629k<? super C12161d2.a, AbstractC12189j0, ? extends C12161d2.b, ? extends Object>.a context, @NotNull C6636l videoCaptureHelper, @NotNull TrackingEventsLogger trackingEventsLogger) {
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoCaptureHelper, "videoCaptureHelper");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        TrackingEventsLogger.logGovernmentIdButtonClickEvent$default(trackingEventsLogger, new GovernmentIdButtonEventData(GovIdCaptureButtonType.CONTINUE, null, 2, null), false, 2, null);
        InterfaceC12168f captureConfig = renderState.getCaptureConfig();
        if (captureConfig instanceof InterfaceC12168f.AutoClassifyConfig) {
            context.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: vo.r3
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12262x3.m47400i((AbstractC7636r.c) obj);
                }
            }, 1, null));
        } else {
            if (!(captureConfig instanceof InterfaceC12168f.IdCaptureConfig)) {
                throw new C13944l();
            }
            C12152b3.m46866W(renderState, context, renderProps, renderState.getIdForReview(), ((InterfaceC12168f.IdCaptureConfig) captureConfig).getId(), videoCaptureHelper, renderState.getCameraProperties(), (3584 & Barcode.FORMAT_ITF) != 0, (3584 & Barcode.FORMAT_QR_CODE) != 0 ? renderState.mo47208C() : null, (3584 & Barcode.FORMAT_UPC_A) != 0 ? renderState.getPartIndex() : 0, (3584 & Barcode.FORMAT_UPC_E) != 0 ? null : null, (3584 & Barcode.FORMAT_PDF417) != 0 ? renderState.getCountryCode() : null);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final Unit m47400i(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC12189j0.j jVar = objM31587c instanceof AbstractC12189j0.j ? (AbstractC12189j0.j) objM31587c : null;
        if (jVar == null) {
            return Unit.f28062a;
        }
        action.m31589e(jVar.mo47275L(true));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j */
    public static final void m47401j(@NotNull final C12161d2.a renderProps, @NotNull final AbstractC12189j0.j renderState, @NotNull final AbstractC7629k<? super C12161d2.a, AbstractC12189j0, ? extends C12161d2.b, ? extends Object>.a context, @NotNull final C6636l videoCaptureHelper, @NotNull AutoClassifyWorker.C3220b autoClassifyWorkerFactory) {
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoCaptureHelper, "videoCaptureHelper");
        Intrinsics.checkNotNullParameter(autoClassifyWorkerFactory, "autoClassifyWorkerFactory");
        C7641w.m31623l(context, autoClassifyWorkerFactory.m16788a(renderProps.getSessionToken(), renderProps.getInquiryId(), renderProps.getFromStep(), renderProps.getFromComponent(), renderState.getIdForReview(), new AutoClassifyWorker.SupplementaryData(), renderProps.getManualCaptureButtonDelayMs(), renderProps.getAutoClassificationConfig().getExtractTextFromImage()), C7252d0.m30332k(AutoClassifyWorker.class), BuildConfig.FLAVOR, new Function1() { // from class: vo.s3
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12262x3.m47402k(context, videoCaptureHelper, renderProps, renderState, (AutoClassifyWorker.InterfaceC3221c) obj);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    public static final AbstractC7636r m47402k(final AbstractC7629k.a aVar, final C6636l c6636l, final C12161d2.a aVar2, final AbstractC12189j0.j jVar, final AutoClassifyWorker.InterfaceC3221c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AutoClassifyWorker.InterfaceC3221c.a) {
            return C7619b0.m31533c(null, new Function1() { // from class: vo.t3
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12262x3.m47403l(it, aVar, c6636l, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (!(it instanceof AutoClassifyWorker.InterfaceC3221c.b)) {
            throw new C13944l();
        }
        final AutoClassifyWorker.InterfaceC3219a autoClassificationResult = ((AutoClassifyWorker.InterfaceC3221c.b) it).getAutoClassificationResult();
        if (autoClassificationResult instanceof AutoClassifyWorker.InterfaceC3219a.a) {
            return C7619b0.m31533c(null, new Function1() { // from class: vo.u3
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12262x3.m47404m(aVar, aVar2, jVar, autoClassificationResult, c6636l, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (autoClassificationResult instanceof AutoClassifyWorker.InterfaceC3219a.b) {
            return C7619b0.m31533c(null, new Function1() { // from class: vo.v3
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12262x3.m47405n(aVar2, jVar, autoClassificationResult, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (autoClassificationResult instanceof AutoClassifyWorker.InterfaceC3219a.c) {
            return C7619b0.m31533c(null, new Function1() { // from class: vo.w3
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12262x3.m47406o(aVar2, jVar, autoClassificationResult, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: l */
    public static final Unit m47403l(AutoClassifyWorker.InterfaceC3221c interfaceC3221c, AbstractC7629k.a aVar, C6636l c6636l, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        InternalErrorInfo cause = ((AutoClassifyWorker.InterfaceC3221c.a) interfaceC3221c).getCause();
        AbstractC12189j0 backState = ((AbstractC12189j0) action.m31587c()).getBackState();
        InternalErrorInfo.NetworkErrorInfo networkErrorInfo = cause instanceof InternalErrorInfo.NetworkErrorInfo ? (InternalErrorInfo.NetworkErrorInfo) cause : null;
        if (((networkErrorInfo != null ? networkErrorInfo.getResponseError() : null) instanceof ErrorResponse.Error.InconsistentTransitionError) || networkErrorInfo == null || networkErrorInfo.getCode() != 422 || backState == null) {
            C12152b3.m46873b0(aVar, new C12161d2.b.c(cause), c6636l);
        } else {
            action.m31589e(backState);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m */
    public static final Unit m47404m(AbstractC7629k.a aVar, C12161d2.a aVar2, AbstractC12189j0.j jVar, AutoClassifyWorker.InterfaceC3219a interfaceC3219a, C6636l c6636l, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC12189j0.j jVar2 = objM31587c instanceof AbstractC12189j0.j ? (AbstractC12189j0.j) objM31587c : null;
        if (jVar2 == null) {
            return Unit.f28062a;
        }
        action.m31589e(jVar2.mo47275L(false));
        AutoClassifyWorker.InterfaceC3219a.a aVar3 = (AutoClassifyWorker.InterfaceC3219a.a) interfaceC3219a;
        C12152b3.m46866W(jVar2, aVar, aVar2, jVar.getIdForReview(), aVar3.getIdConfig(), c6636l, jVar.getCameraProperties(), (3584 & Barcode.FORMAT_ITF) != 0, (3584 & Barcode.FORMAT_QR_CODE) != 0 ? jVar2.mo47208C() : aVar3.getIdConfig().m47123f(), (3584 & Barcode.FORMAT_UPC_A) != 0 ? jVar2.getPartIndex() : 0, (3584 & Barcode.FORMAT_UPC_E) != 0 ? null : null, (3584 & Barcode.FORMAT_PDF417) != 0 ? jVar2.getCountryCode() : null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n */
    public static final Unit m47405n(C12161d2.a aVar, AbstractC12189j0.j jVar, AutoClassifyWorker.InterfaceC3219a interfaceC3219a, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC12189j0.j jVar2 = objM31587c instanceof AbstractC12189j0.j ? (AbstractC12189j0.j) objM31587c : null;
        if (jVar2 == null) {
            return Unit.f28062a;
        }
        action.m31589e(aVar.getDesignVersion() == EnumC12183i.K0000 ? m47398g(jVar2, jVar.getIdForReview().mo47337j3(), ((AutoClassifyWorker.InterfaceC3219a.b) interfaceC3219a).m16786a(), C12152b3.m46906x(action, false)) : new AbstractC12189j0.AutoClassificationError(jVar2.getCurrentPart(), jVar2.mo47209D(), jVar2.mo47208C(), jVar2.getPartIndex(), C12152b3.m46906x(action, false), jVar2.getCountryCode(), jVar.getIdForReview().mo47337j3(), jVar.getCameraProperties(), ((AutoClassifyWorker.InterfaceC3219a.b) interfaceC3219a).m16786a(), null, null, EnumC12153c.IdTypeRejected, 1536, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o */
    public static final Unit m47406o(C12161d2.a aVar, AbstractC12189j0.j jVar, AutoClassifyWorker.InterfaceC3219a interfaceC3219a, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC12189j0.j jVar2 = objM31587c instanceof AbstractC12189j0.j ? (AbstractC12189j0.j) objM31587c : null;
        if (jVar2 == null) {
            return Unit.f28062a;
        }
        action.m31589e(aVar.getDesignVersion() == EnumC12183i.K0000 ? m47398g(jVar2, jVar.getIdForReview().mo47337j3(), ((AutoClassifyWorker.InterfaceC3219a.c) interfaceC3219a).m16787a(), C12152b3.m46906x(action, false)) : new AbstractC12189j0.AutoClassificationError(jVar2.getCurrentPart(), jVar2.mo47209D(), jVar2.mo47208C(), jVar2.getPartIndex(), C12152b3.m46906x(action, false), jVar2.getCountryCode(), jVar.getIdForReview().mo47337j3(), jVar.getCameraProperties(), ((AutoClassifyWorker.InterfaceC3219a.c) interfaceC3219a).m16787a(), null, null, EnumC12153c.UnableToClassify, 1536, null));
        return Unit.f28062a;
    }
}
