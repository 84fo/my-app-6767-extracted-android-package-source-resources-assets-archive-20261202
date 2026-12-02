package p539wo;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import ir.C6663a;
import ir.C6664b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p201ip.C6636l;
import p277ln.AbstractC7629k;
import p277ln.AbstractC7636r;
import p277ln.C7619b0;
import p397qr.Option;
import p509vo.AbstractC12189j0;
import p509vo.C12152b3;
import p509vo.C12161d2;
import p509vo.EnumC12153c;
import p509vo.EnumC12183i;
import p509vo.IdConfig;
import p509vo.IdConfigForCountry;
import p509vo.InterfaceC12267y3;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import sn.C11060v;

/* JADX INFO: renamed from: wo.o */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JM\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2&\u0010\u000f\u001a\"0\nR\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\fj\u0002`\u000b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014JM\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00152&\u0010\u000f\u001a\"0\nR\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\fj\u0002`\u000b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m29992d2 = {"Lwo/o;", BuildConfig.FLAVOR, "Lir/b;", "navigationStateManager", "<init>", "(Lir/b;)V", "Lvo/d2$a;", "renderProps", "Lvo/j0$a;", "renderState", "Lln/k$a;", "Lcom/withpersona/sdk2/inquiry/governmentid/RenderContext;", "Lln/k;", "Lvo/j0;", "Lvo/d2$b;", "context", "Lip/l;", "videoCaptureHelper", "Lvo/y3$d;", "n", "(Lvo/d2$a;Lvo/j0$a;Lln/k$a;Lip/l;)Lvo/y3$d;", "Lvo/j0$b;", "Lvo/y3;", "t", "(Lvo/d2$a;Lvo/j0$b;Lln/k$a;Lip/l;)Lvo/y3;", "a", "Lir/b;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12655o {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C6664b navigationStateManager;

    /* JADX INFO: renamed from: wo.o$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f46166a;

        static {
            int[] iArr = new int[EnumC12153c.values().length];
            try {
                iArr[EnumC12153c.IdTypeRejected.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC12153c.UnableToClassify.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f46166a = iArr;
        }
    }

    public C12655o(@NotNull C6664b navigationStateManager) {
        Intrinsics.checkNotNullParameter(navigationStateManager, "navigationStateManager");
        this.navigationStateManager = navigationStateManager;
    }

    /* JADX INFO: renamed from: A */
    public static final Unit m48317A(AbstractC7629k.a aVar) {
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: wo.d
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12655o.m48318B((AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: B */
    public static final Unit m48318B(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(C12161d2.b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o */
    public static final Unit m48332o(AbstractC7629k.a aVar) {
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: wo.m
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12655o.m48333p((AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p */
    public static final Unit m48333p(AbstractC7636r.c action) {
        String countryCode;
        String str;
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC12189j0.AutoClassificationError autoClassificationError = objM31587c instanceof AbstractC12189j0.AutoClassificationError ? (AbstractC12189j0.AutoClassificationError) objM31587c : null;
        if (autoClassificationError == null) {
            return Unit.f28062a;
        }
        if (autoClassificationError.m47220L().size() == 1) {
            IdConfigForCountry idConfigForCountry = (IdConfigForCountry) CollectionsKt.m30033d0(autoClassificationError.m47220L());
            String idClassKey = idConfigForCountry.m47159g().size() == 1 ? ((IdConfig) CollectionsKt.m30033d0(idConfigForCountry.m47159g())).getIdClassKey() : null;
            countryCode = idConfigForCountry.getCountryCode();
            str = idClassKey;
        } else {
            countryCode = null;
            str = null;
        }
        action.m31589e(new AbstractC12189j0.AutoClassificationManualSelect(autoClassificationError.getCurrentPart(), autoClassificationError.mo47209D(), autoClassificationError.mo47208C(), autoClassificationError.getPartIndex(), C12152b3.m46906x(action, true), autoClassificationError.getCountryCode(), autoClassificationError.m47217G(), new C11060v(null, null, null, 0, 0, 31, null), autoClassificationError.m47220L(), countryCode, str));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: q */
    public static final Unit m48334q(AbstractC7629k.a aVar, C6636l c6636l) {
        C12152b3.m46862S(aVar, c6636l);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r */
    public static final Unit m48335r(AbstractC7629k.a aVar) {
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: wo.n
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12655o.m48336s((AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: s */
    public static final Unit m48336s(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(C12161d2.b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: u */
    public static final Unit m48337u(AbstractC7629k.a aVar, final Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: wo.e
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12655o.m48338v(it, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: v */
    public static final Unit m48338v(Option option, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC12189j0.AutoClassificationManualSelect autoClassificationManualSelect = objM31587c instanceof AbstractC12189j0.AutoClassificationManualSelect ? (AbstractC12189j0.AutoClassificationManualSelect) objM31587c : null;
        if (autoClassificationManualSelect == null) {
            return Unit.f28062a;
        }
        action.m31589e(AbstractC12189j0.AutoClassificationManualSelect.m47223H(autoClassificationManualSelect, null, null, null, 0, null, null, null, null, null, option.getValue(), null, 1535, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: w */
    public static final Unit m48339w(AbstractC7629k.a aVar, final Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: wo.c
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12655o.m48340x(it, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: x */
    public static final Unit m48340x(Option option, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC12189j0.AutoClassificationManualSelect autoClassificationManualSelect = objM31587c instanceof AbstractC12189j0.AutoClassificationManualSelect ? (AbstractC12189j0.AutoClassificationManualSelect) objM31587c : null;
        if (autoClassificationManualSelect == null) {
            return Unit.f28062a;
        }
        action.m31589e(AbstractC12189j0.AutoClassificationManualSelect.m47223H(autoClassificationManualSelect, null, null, null, 0, null, null, null, null, null, null, option.getValue(), 1023, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: y */
    public static final Unit m48341y(IdConfig idConfig, AbstractC12189j0.AutoClassificationManualSelect autoClassificationManualSelect, AbstractC7629k.a aVar, C12161d2.a aVar2, C6636l c6636l) {
        if (idConfig == null) {
            return Unit.f28062a;
        }
        C12152b3.m46866W(autoClassificationManualSelect, aVar, aVar2, null, idConfig, c6636l, autoClassificationManualSelect.getCameraProperties(), (3584 & Barcode.FORMAT_ITF) != 0, (3584 & Barcode.FORMAT_QR_CODE) != 0 ? autoClassificationManualSelect.mo47208C() : idConfig.m47123f(), (3584 & Barcode.FORMAT_UPC_A) != 0 ? autoClassificationManualSelect.getPartIndex() : -1, (3584 & Barcode.FORMAT_UPC_E) != 0 ? null : null, (3584 & Barcode.FORMAT_PDF417) != 0 ? autoClassificationManualSelect.getCountryCode() : autoClassificationManualSelect.getSelectedCountryCode());
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: z */
    public static final Unit m48342z(AbstractC7629k.a aVar, C6636l c6636l) {
        C12152b3.m46862S(aVar, c6636l);
        return Unit.f28062a;
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public final InterfaceC12267y3.d m48343n(@NotNull C12161d2.a renderProps, @NotNull AbstractC12189j0.AutoClassificationError renderState, @NotNull final AbstractC7629k<? super C12161d2.a, AbstractC12189j0, ? extends C12161d2.b, ? extends Object>.a context, @NotNull final C6636l videoCaptureHelper) {
        String idClassRejectedTitle;
        String idClassRejectedContinueButtonText;
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoCaptureHelper, "videoCaptureHelper");
        EnumC12153c errorType = renderState.getErrorType();
        int[] iArr = a.f46166a;
        int i10 = iArr[errorType.ordinal()];
        if (i10 == 1) {
            idClassRejectedTitle = renderProps.getStrings().getIdClassRejectedTitle();
        } else {
            if (i10 != 2) {
                throw new C13944l();
            }
            idClassRejectedTitle = renderProps.getStrings().getUnableToClassifyDocumentTitle();
        }
        int i11 = iArr[renderState.getErrorType().ordinal()];
        if (i11 == 1) {
            idClassRejectedContinueButtonText = renderProps.getStrings().getIdClassRejectedContinueButtonText();
        } else {
            if (i11 != 2) {
                throw new C13944l();
            }
            idClassRejectedContinueButtonText = renderProps.getStrings().getUnableToClassifyDocumentContinueButtonText();
        }
        String str = idClassRejectedContinueButtonText;
        StepStyles.GovernmentIdStepStyle styles = renderProps.getStyles();
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        Function0 function0 = new Function0() { // from class: wo.b
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12655o.m48332o(context);
            }
        };
        Function0 function1 = new Function0() { // from class: wo.f
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12655o.m48334q(context, videoCaptureHelper);
            }
        };
        Function0 function2 = new Function0() { // from class: wo.g
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12655o.m48335r(context);
            }
        };
        String autoClassificationPageNavBarTitle = renderProps.getStrings().getAutoClassificationPageNavBarTitle();
        if (autoClassificationPageNavBarTitle == null) {
            autoClassificationPageNavBarTitle = renderProps.getStrings().getCapturePageNavBarTitle();
        }
        return new InterfaceC12267y3.d(idClassRejectedTitle, str, styles, c6663aM28161b, function0, function1, function2, false, autoClassificationPageNavBarTitle, null, 640, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* JADX INFO: renamed from: t */
    public final InterfaceC12267y3 m48344t(@NotNull final C12161d2.a renderProps, @NotNull final AbstractC12189j0.AutoClassificationManualSelect renderState, @NotNull final AbstractC7629k<? super C12161d2.a, AbstractC12189j0, ? extends C12161d2.b, ? extends Object>.a context, @NotNull final C6636l videoCaptureHelper) {
        Object next;
        List<IdConfig> listM30215k;
        String idClassKey;
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoCaptureHelper, "videoCaptureHelper");
        Object obj = null;
        if (renderState.getSelectedCountryCode() == null) {
            listM30215k = C7220p.m30215k();
        } else {
            Iterator<T> it = renderState.m47226L().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m30301c(((IdConfigForCountry) next).getCountryCode(), renderState.getSelectedCountryCode()));
            IdConfigForCountry idConfigForCountry = (IdConfigForCountry) next;
            if (idConfigForCountry == null || (listM30215k = idConfigForCountry.m47159g()) == null) {
                listM30215k = C7220p.m30215k();
            }
        }
        List<IdConfig> list = listM30215k;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
        for (IdConfig idConfig : list) {
            List<NextStep.GovernmentId.LocalizationOverride> listM47081f0 = renderProps.getStrings().m47081f0();
            if ((listM47081f0 == null || (idClassKey = C12656p.m48346b(listM47081f0, renderState.getSelectedCountryCode(), idConfig.getIdClassKey(), "selectPage")) == null) && (idClassKey = renderProps.getStrings().m47072V().get(idConfig.getIdClassKey())) == null) {
                idClassKey = idConfig.getIdClassKey();
            }
            arrayList.add(new Option(idClassKey, idConfig.getIdClassKey(), null, 4, null));
        }
        if (renderState.getSelectedIdClass() != null) {
            for (Object obj2 : list) {
                if (Intrinsics.m30301c(((IdConfig) obj2).getIdClassKey(), renderState.getSelectedIdClass())) {
                    obj = obj2;
                    break;
                }
            }
            obj = (IdConfig) obj;
        }
        String manualClassificationTitle = renderProps.getStrings().getManualClassificationTitle();
        String unableToClassifyDocumentTitle = renderProps.getStrings().getUnableToClassifyDocumentTitle();
        StepStyles.GovernmentIdStepStyle styles = renderProps.getStyles();
        List<IdConfigForCountry> listM47226L = renderState.m47226L();
        ArrayList arrayList2 = new ArrayList(C7222q.m30228u(listM47226L, 10));
        for (IdConfigForCountry idConfigForCountry2 : listM47226L) {
            arrayList2.add(new InterfaceC12267y3.a.CountryOption(idConfigForCountry2.getCountryCode(), idConfigForCountry2.getCountryName(), C12638a0.m48309a(idConfigForCountry2.getCountryCode())));
        }
        String selectedCountryCode = renderState.getSelectedCountryCode();
        String selectedIdClass = renderState.getSelectedIdClass();
        String countryInputTitle = renderProps.getStrings().getCountryInputTitle();
        String idClassInputTitle = renderProps.getStrings().getIdClassInputTitle();
        String manualClassificationContinueButtonText = renderProps.getStrings().getManualClassificationContinueButtonText();
        boolean z10 = obj != null;
        final IdConfig idConfig2 = obj;
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        EnumC12183i designVersion = renderProps.getDesignVersion();
        Function1 function1 = new Function1() { // from class: wo.h
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return C12655o.m48337u(context, (Option) obj3);
            }
        };
        Function1 function2 = new Function1() { // from class: wo.i
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return C12655o.m48339w(context, (Option) obj3);
            }
        };
        Function0 function0 = new Function0() { // from class: wo.j
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12655o.m48341y(idConfig2, renderState, context, renderProps, videoCaptureHelper);
            }
        };
        Function0 function3 = new Function0() { // from class: wo.k
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12655o.m48342z(context, videoCaptureHelper);
            }
        };
        Function0 function4 = new Function0() { // from class: wo.l
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12655o.m48317A(context);
            }
        };
        String autoClassificationPageNavBarTitle = renderProps.getStrings().getAutoClassificationPageNavBarTitle();
        if (autoClassificationPageNavBarTitle == null) {
            autoClassificationPageNavBarTitle = renderProps.getStrings().getCapturePageNavBarTitle();
        }
        return new InterfaceC12267y3.a(manualClassificationTitle, unableToClassifyDocumentTitle, styles, arrayList2, selectedCountryCode, arrayList, selectedIdClass, countryInputTitle, idClassInputTitle, manualClassificationContinueButtonText, z10, c6663aM28161b, designVersion, function1, function2, function0, function3, function4, autoClassificationPageNavBarTitle, null, 524288, null);
    }
}
