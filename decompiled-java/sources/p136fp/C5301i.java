package p136fp;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import ir.C6663a;
import ir.C6664b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kr.EnumC7360l;
import ls.C7686g;
import ls.InterfaceC7687h;
import org.jetbrains.annotations.NotNull;
import p112ep.C4397e;
import p201ip.C6636l;
import p397qr.Option;
import p509vo.AbstractC12189j0;
import p509vo.C12161d2;
import p509vo.EnumC12153c;
import p509vo.EnumC12183i;
import p509vo.IdConfig;
import p509vo.IdConfigForCountry;
import p509vo.InterfaceC12267y3;
import p539wo.C12638a0;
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

/* JADX INFO: renamed from: fp.i */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JQ\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017JQ\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00182\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m29992d2 = {"Lfp/i;", BuildConfig.FLAVOR, "Lir/b;", "navigationStateManager", "<init>", "(Lir/b;)V", "Lvo/d2$a;", "renderProps", "Lvo/j0$a;", "renderState", "Lls/g;", "Lvo/j0;", "workflowContext", "Lip/l;", "videoCaptureHelper", "Lkotlin/Function1;", "Lvo/d2$b;", BuildConfig.FLAVOR, "onOutput", "Lkr/l;", "transition", "Lvo/y3$d;", "i", "(Lvo/d2$a;Lvo/j0$a;Lls/g;Lip/l;Lkotlin/jvm/functions/Function1;Lkr/l;)Lvo/y3$d;", "Lvo/j0$b;", "Lvo/y3;", "m", "(Lvo/d2$a;Lvo/j0$b;Lls/g;Lip/l;Lkotlin/jvm/functions/Function1;Lkr/l;)Lvo/y3;", "a", "Lir/b;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5301i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C6664b navigationStateManager;

    /* JADX INFO: renamed from: fp.i$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20898a;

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
            f20898a = iArr;
        }
    }

    public C5301i(@NotNull C6664b navigationStateManager) {
        Intrinsics.checkNotNullParameter(navigationStateManager, "navigationStateManager");
        this.navigationStateManager = navigationStateManager;
    }

    /* JADX INFO: renamed from: j */
    public static final Unit m24431j(C7686g c7686g) {
        String countryCode;
        String str;
        InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
        AbstractC12189j0.AutoClassificationError autoClassificationError = interfaceC7687hM31756i instanceof AbstractC12189j0.AutoClassificationError ? (AbstractC12189j0.AutoClassificationError) interfaceC7687hM31756i : null;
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
        c7686g.m31762p(new AbstractC12189j0.AutoClassificationManualSelect(autoClassificationError.getCurrentPart(), autoClassificationError.mo47209D(), autoClassificationError.mo47208C(), autoClassificationError.getPartIndex(), C4397e.m21381e(c7686g, true), autoClassificationError.getCountryCode(), autoClassificationError.m47217G(), new C11060v(null, null, null, 0, 0, 31, null), autoClassificationError.m47220L(), countryCode, str));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k */
    public static final Unit m24432k(C7686g c7686g, C12161d2.a aVar, C6636l c6636l, Function1 function1) {
        C4397e.m21392p(c7686g, aVar, c6636l, function1);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: l */
    public static final Unit m24433l(Function1 function1) {
        function1.invoke(C12161d2.b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n */
    public static final Unit m24434n(C7686g c7686g, C12161d2.a aVar, C6636l c6636l, Function1 function1) {
        C4397e.m21392p(c7686g, aVar, c6636l, function1);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o */
    public static final Unit m24435o(Function1 function1) {
        function1.invoke(C12161d2.b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p */
    public static final Unit m24436p(C7686g c7686g, Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
        AbstractC12189j0.AutoClassificationManualSelect autoClassificationManualSelect = interfaceC7687hM31756i instanceof AbstractC12189j0.AutoClassificationManualSelect ? (AbstractC12189j0.AutoClassificationManualSelect) interfaceC7687hM31756i : null;
        if (autoClassificationManualSelect == null) {
            return Unit.f28062a;
        }
        c7686g.m31762p(AbstractC12189j0.AutoClassificationManualSelect.m47223H(autoClassificationManualSelect, null, null, null, 0, null, null, null, null, null, it.getValue(), null, 1535, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: q */
    public static final Unit m24437q(C7686g c7686g, Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
        AbstractC12189j0.AutoClassificationManualSelect autoClassificationManualSelect = interfaceC7687hM31756i instanceof AbstractC12189j0.AutoClassificationManualSelect ? (AbstractC12189j0.AutoClassificationManualSelect) interfaceC7687hM31756i : null;
        if (autoClassificationManualSelect == null) {
            return Unit.f28062a;
        }
        c7686g.m31762p(AbstractC12189j0.AutoClassificationManualSelect.m47223H(autoClassificationManualSelect, null, null, null, 0, null, null, null, null, null, null, it.getValue(), 1023, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r */
    public static final Unit m24438r(IdConfig idConfig, AbstractC12189j0.AutoClassificationManualSelect autoClassificationManualSelect, C7686g c7686g, C12161d2.a aVar, C6636l c6636l) {
        if (idConfig == null) {
            return Unit.f28062a;
        }
        C4397e.m21395s(autoClassificationManualSelect, c7686g, aVar, null, idConfig, c6636l, autoClassificationManualSelect.getCameraProperties(), false, idConfig.m47123f(), -1, null, autoClassificationManualSelect.getSelectedCountryCode(), 1152, null);
        return Unit.f28062a;
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final InterfaceC12267y3.d m24439i(@NotNull final C12161d2.a renderProps, @NotNull AbstractC12189j0.AutoClassificationError renderState, @NotNull final C7686g<AbstractC12189j0> workflowContext, @NotNull final C6636l videoCaptureHelper, @NotNull final Function1<? super C12161d2.b, Unit> onOutput, @NotNull EnumC7360l transition) {
        String idClassRejectedTitle;
        String idClassRejectedContinueButtonText;
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(workflowContext, "workflowContext");
        Intrinsics.checkNotNullParameter(videoCaptureHelper, "videoCaptureHelper");
        Intrinsics.checkNotNullParameter(onOutput, "onOutput");
        Intrinsics.checkNotNullParameter(transition, "transition");
        EnumC12153c errorType = renderState.getErrorType();
        int[] iArr = a.f20898a;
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
        Function0 function0 = new Function0() { // from class: fp.f
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5301i.m24431j(workflowContext);
            }
        };
        Function0 function1 = new Function0() { // from class: fp.g
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5301i.m24432k(workflowContext, renderProps, videoCaptureHelper, onOutput);
            }
        };
        Function0 function2 = new Function0() { // from class: fp.h
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5301i.m24433l(onOutput);
            }
        };
        boolean zM28061c = videoCaptureHelper.m28061c(renderProps);
        String autoClassificationPageNavBarTitle = renderProps.getStrings().getAutoClassificationPageNavBarTitle();
        if (autoClassificationPageNavBarTitle == null) {
            autoClassificationPageNavBarTitle = renderProps.getStrings().getCapturePageNavBarTitle();
        }
        return new InterfaceC12267y3.d(idClassRejectedTitle, str, styles, c6663aM28161b, function0, function1, function2, zM28061c, autoClassificationPageNavBarTitle, transition);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* JADX INFO: renamed from: m */
    public final InterfaceC12267y3 m24440m(@NotNull final C12161d2.a renderProps, @NotNull final AbstractC12189j0.AutoClassificationManualSelect renderState, @NotNull final C7686g<AbstractC12189j0> workflowContext, @NotNull final C6636l videoCaptureHelper, @NotNull final Function1<? super C12161d2.b, Unit> onOutput, @NotNull EnumC7360l transition) {
        Object next;
        List<IdConfig> listM30215k;
        String idClassKey;
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(workflowContext, "workflowContext");
        Intrinsics.checkNotNullParameter(videoCaptureHelper, "videoCaptureHelper");
        Intrinsics.checkNotNullParameter(onOutput, "onOutput");
        Intrinsics.checkNotNullParameter(transition, "transition");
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
            if ((listM47081f0 == null || (idClassKey = C5304j.m24442b(listM47081f0, renderState.getSelectedCountryCode(), idConfig.getIdClassKey(), "selectPage")) == null) && (idClassKey = renderProps.getStrings().m47072V().get(idConfig.getIdClassKey())) == null) {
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
        String countryInputTitle = renderProps.getStrings().getCountryInputTitle();
        String selectedCountryCode = renderState.getSelectedCountryCode();
        String idClassInputTitle = renderProps.getStrings().getIdClassInputTitle();
        String selectedIdClass = renderState.getSelectedIdClass();
        String manualClassificationContinueButtonText = renderProps.getStrings().getManualClassificationContinueButtonText();
        boolean z10 = obj != null;
        final IdConfig idConfig2 = obj;
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        EnumC12183i designVersion = renderProps.getDesignVersion();
        String autoClassificationPageNavBarTitle = renderProps.getStrings().getAutoClassificationPageNavBarTitle();
        if (autoClassificationPageNavBarTitle == null) {
            autoClassificationPageNavBarTitle = renderProps.getStrings().getCapturePageNavBarTitle();
        }
        return new InterfaceC12267y3.a(manualClassificationTitle, unableToClassifyDocumentTitle, styles, arrayList2, selectedCountryCode, arrayList, selectedIdClass, countryInputTitle, idClassInputTitle, manualClassificationContinueButtonText, z10, c6663aM28161b, designVersion, new Function1() { // from class: fp.a
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return C5301i.m24436p(workflowContext, (Option) obj3);
            }
        }, new Function1() { // from class: fp.b
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return C5301i.m24437q(workflowContext, (Option) obj3);
            }
        }, new Function0() { // from class: fp.c
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5301i.m24438r(idConfig2, renderState, workflowContext, renderProps, videoCaptureHelper);
            }
        }, new Function0() { // from class: fp.d
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5301i.m24434n(workflowContext, renderProps, videoCaptureHelper, onOutput);
            }
        }, new Function0() { // from class: fp.e
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5301i.m24435o(onOutput);
            }
        }, autoClassificationPageNavBarTitle, transition);
    }
}
