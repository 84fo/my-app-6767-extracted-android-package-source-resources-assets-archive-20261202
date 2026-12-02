package p181hs;

import android.content.Context;
import android.graphics.Bitmap;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.GovernmentIdNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputFileUpload;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.PhoneNumberSna;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.UiComponentConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.UiComponentContainerConfig;
import com.withpersona.sdk2.inquiry.p056ui.network.C3428b;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.C3390g;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.GovernmentIdNfcScanComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputAddressComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputFileUploadComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputInternationalDbComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputPhoneNumberComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.JpMyNumberNfcScanComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.MdocComponent;
import es.AbstractC4538i4;
import es.C4520g2;
import es.C4554k4;
import es.C4567m1;
import es.C4620s6;
import gs.C5997a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ls.C7686g;
import ls.C7688i;
import ls.FlowWorkflowWorker;
import ls.InterfaceC7687h;
import nr.C9019b;
import nr.InterfaceC9021d;
import nr.SilentNetworkAuthConfig;
import org.jetbrains.annotations.NotNull;
import p397qr.InterfaceC10373c;
import p397qr.InterfaceC10389e;
import p397qr.InterfaceC10417h5;
import p397qr.InterfaceC10424i5;
import p397qr.InterfaceC10431j5;
import p397qr.InterfaceC10437k4;
import p397qr.InterfaceC10466o5;
import p397qr.InterfaceC10495t;
import p397qr.InterfaceC10529x5;
import p397qr.Option;
import p397qr.PhoneNumberSnaComponent;
import p630zp.AbstractC13900o;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import sr.EnumC11094b;
import sr.GovernmentIdNfcData;

/* JADX INFO: renamed from: hs.e0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ?\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001c\u001a\u0004\u0018\u00010\u00192\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00102\u0006\u0010\u001b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJG\u0010)\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, m29992d2 = {"Lhs/e0;", BuildConfig.FLAVOR, "Landroid/content/Context;", "applicationContext", "Lcom/withpersona/sdk2/inquiry/ui/network/b$a;", "addressAutocompleteWorker", "Lgs/a$a;", "addressDetailsWorker", "Lnr/b$a;", "silentNetworkAuthWorker", "Les/k4$a;", "fileSelectWorkerFactory", "<init>", "(Landroid/content/Context;Lcom/withpersona/sdk2/inquiry/ui/network/b$a;Lgs/a$a;Lnr/b$a;Les/k4$a;)V", BuildConfig.FLAVOR, "isFieldBlank", BuildConfig.FLAVOR, "Les/g2;", "componentErrors", "Lqr/x5;", "component", BuildConfig.FLAVOR, "subComponentName", "F", "(ZLjava/util/List;Lqr/x5;Ljava/lang/String;)Ljava/util/List;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/UiComponentConfig;", "configs", "name", "E", "(Ljava/util/List;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/UiComponentConfig;", "Les/s6$b;", "renderProps", "Les/i4$a;", "renderState", "Lls/g;", "Les/i4;", "context", "Lkotlin/Function1;", "Les/s6$c;", BuildConfig.FLAVOR, "setOutput", "H", "(Les/s6$b;Les/i4$a;Lls/g;Lqr/x5;Lkotlin/jvm/functions/Function1;)V", "a", "Landroid/content/Context;", "b", "Lcom/withpersona/sdk2/inquiry/ui/network/b$a;", "c", "Lgs/a$a;", "d", "Lnr/b$a;", "e", "Les/k4$a;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6312e0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C3428b.a addressAutocompleteWorker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C5997a.a addressDetailsWorker;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C9019b.a silentNetworkAuthWorker;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C4554k4.a fileSelectWorkerFactory;

    public C6312e0(@NotNull Context applicationContext, @NotNull C3428b.a addressAutocompleteWorker, @NotNull C5997a.a addressDetailsWorker, @NotNull C9019b.a silentNetworkAuthWorker, @NotNull C4554k4.a fileSelectWorkerFactory) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(addressAutocompleteWorker, "addressAutocompleteWorker");
        Intrinsics.checkNotNullParameter(addressDetailsWorker, "addressDetailsWorker");
        Intrinsics.checkNotNullParameter(silentNetworkAuthWorker, "silentNetworkAuthWorker");
        Intrinsics.checkNotNullParameter(fileSelectWorkerFactory, "fileSelectWorkerFactory");
        this.applicationContext = applicationContext;
        this.addressAutocompleteWorker = addressAutocompleteWorker;
        this.addressDetailsWorker = addressDetailsWorker;
        this.silentNetworkAuthWorker = silentNetworkAuthWorker;
        this.fileSelectWorkerFactory = fileSelectWorkerFactory;
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ List m27228G(C6312e0 c6312e0, boolean z10, List list, InterfaceC10529x5 interfaceC10529x5, String str, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str = null;
        }
        return c6312e0.m27286F(z10, list, interfaceC10529x5, str);
    }

    /* JADX INFO: renamed from: I */
    public static final Unit m27229I(C7686g c7686g, AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, C6312e0 c6312e0, String newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10431j5) interfaceC10529x5).mo17911a(newText)), null, m27228G(c6312e0, newText.length() == 0, displaying.m21820x(), interfaceC10529x5, null, 8, null), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: J */
    public static final Unit m27230J(C7686g c7686g, AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, C6312e0 c6312e0, List newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InputPhoneNumberComponent) interfaceC10529x5).m17969u((Option) CollectionsKt.firstOrNull(newText))), null, m27228G(c6312e0, newText.isEmpty(), displaying.m21820x(), interfaceC10529x5, null, 8, null), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: K */
    public static final Unit m27231K(C7686g c7686g, InterfaceC10529x5 interfaceC10529x5, Object obj) {
        InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
        AbstractC4538i4.Displaying displaying = interfaceC7687hM31756i instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) interfaceC7687hM31756i : null;
        if (displaying == null) {
            return Unit.f28062a;
        }
        InterfaceC10529x5 interfaceC10529x5M18106g = C3390g.m18106g(displaying.getComponents(), ((InputAddressComponent) interfaceC10529x5).getName());
        InputAddressComponent inputAddressComponent = interfaceC10529x5M18106g instanceof InputAddressComponent ? (InputAddressComponent) interfaceC10529x5M18106g : null;
        if (inputAddressComponent == null) {
            return Unit.f28062a;
        }
        if (obj instanceof C3428b.b.C14025b) {
            c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), inputAddressComponent, inputAddressComponent.m17870U(((C3428b.b.C14025b) obj).m18253a()).m17869T(null).m17871V(null)), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262142, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: L */
    public static final Unit m27232L(C7686g c7686g, InterfaceC10529x5 interfaceC10529x5, Function1 function1, C5997a.b response) {
        Intrinsics.checkNotNullParameter(response, "response");
        InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
        AbstractC4538i4.Displaying displaying = interfaceC7687hM31756i instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) interfaceC7687hM31756i : null;
        if (displaying == null) {
            return Unit.f28062a;
        }
        InterfaceC10529x5 interfaceC10529x5M18106g = C3390g.m18106g(displaying.getComponents(), ((InputAddressComponent) interfaceC10529x5).getName());
        InputAddressComponent inputAddressComponent = interfaceC10529x5M18106g instanceof InputAddressComponent ? (InputAddressComponent) interfaceC10529x5M18106g : null;
        if (inputAddressComponent == null) {
            return Unit.f28062a;
        }
        if (response instanceof C5997a.b.C14104b) {
            Boolean bool = Boolean.FALSE;
            C5997a.b.C14104b c14104b = (C5997a.b.C14104b) response;
            InputAddressComponent inputAddressComponentMo17881q = inputAddressComponent.mo17879o(bool).mo17881q(c14104b.getResult().getAddressStreet1());
            String addressStreet2 = c14104b.getResult().getAddressStreet2();
            if (addressStreet2 == null) {
                addressStreet2 = BuildConfig.FLAVOR;
            }
            InputAddressComponent inputAddressComponentM17868S = inputAddressComponentMo17881q.mo17875j(addressStreet2).mo17876k(c14104b.getResult().getAddressCity()).mo17883s(c14104b.getResult().getAddressSubdivision()).mo17880p(c14104b.getResult().getAddressPostalCode()).m17869T(null).m17871V(null).m17868S(bool);
            c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), inputAddressComponent, inputAddressComponentM17868S), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262142, null));
            inputAddressComponentM17868S.getTextControllerForAddressStreet1().mo36195c(inputAddressComponentM17868S.getStreet1());
            inputAddressComponentM17868S.getTextControllerForAddressStreet2().mo36195c(inputAddressComponentM17868S.getStreet2());
            inputAddressComponentM17868S.getTextControllerForAddressCity().mo36195c(inputAddressComponentM17868S.getCity());
            inputAddressComponentM17868S.getTextControllerForAddressSubdivision().mo36195c(inputAddressComponentM17868S.getSubdivision());
            inputAddressComponentM17868S.getTextControllerForAddressPostalCode().mo36195c(inputAddressComponentM17868S.getPostalCode());
        } else {
            if (!(response instanceof C5997a.b.a)) {
                throw new C13944l();
            }
            function1.invoke(new C4620s6.c.d("Couldn't load address.", ((C5997a.b.a) response).getCause()));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: M */
    public static final Unit m27233M(C7686g c7686g, AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, boolean z10) {
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10417h5) interfaceC10529x5).mo17894a(z10)), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262142, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: N */
    public static final Unit m27234N(C7686g c7686g, AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, C6312e0 c6312e0, List selectedOptions) {
        Intrinsics.checkNotNullParameter(selectedOptions, "selectedOptions");
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10437k4) interfaceC10529x5).mo18070k(selectedOptions)), null, m27228G(c6312e0, selectedOptions.isEmpty(), displaying.m21820x(), interfaceC10529x5, null, 8, null), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: O */
    public static final Unit m27235O(C7686g c7686g, AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, C6312e0 c6312e0, Number number) {
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10424i5) interfaceC10529x5).mo17920a(number)), null, m27228G(c6312e0, number == null, displaying.m21820x(), interfaceC10529x5, null, 8, null), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: P */
    public static final Unit m27236P(C7686g c7686g, AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, Bitmap bitmap) {
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10389e) interfaceC10529x5).mo17829f(bitmap)), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262142, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Q */
    public static final Unit m27237Q(C7686g c7686g, AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, C6312e0 c6312e0, String str) {
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10495t) interfaceC10529x5).mo17930a(str)), null, m27228G(c6312e0, str == null || str.length() == 0, displaying.m21820x(), interfaceC10529x5, null, 8, null), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: R */
    public static final Unit m27238R(C7686g c7686g, AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, C6312e0 c6312e0, String newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((GovernmentIdNfcScanComponent) interfaceC10529x5).m17847q(newValue)), null, c6312e0.m27286F(newValue.length() == 0, displaying.m21820x(), interfaceC10529x5, GovernmentIdNfcScan.cardAccessNumberName), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: S */
    public static final Unit m27239S(C7686g c7686g, AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, C6312e0 c6312e0, String newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((GovernmentIdNfcScanComponent) interfaceC10529x5).m17849s(newValue)), null, c6312e0.m27286F(newValue.length() == 0, displaying.m21820x(), interfaceC10529x5, GovernmentIdNfcScan.documentNumberName), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: T */
    public static final Unit m27240T(C7686g c7686g, AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, C6312e0 c6312e0, String str) {
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((GovernmentIdNfcScanComponent) interfaceC10529x5).m17848r(str)), null, c6312e0.m27286F(str == null || str.length() == 0, displaying.m21820x(), interfaceC10529x5, GovernmentIdNfcScan.dateOfBirthName), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: U */
    public static final Unit m27241U(C7686g c7686g, AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, C6312e0 c6312e0, String str) {
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((GovernmentIdNfcScanComponent) interfaceC10529x5).m17850t(str)), null, c6312e0.m27286F(str == null || str.length() == 0, displaying.m21820x(), interfaceC10529x5, GovernmentIdNfcScan.expirationDateName), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: V */
    public static final Unit m27242V(C7686g c7686g, AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, GovernmentIdNfcData governmentIdNfcData) {
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((GovernmentIdNfcScanComponent) interfaceC10529x5).m17851u(governmentIdNfcData)), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262142, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: W */
    public static final Unit m27243W(C7686g c7686g, AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, C6312e0 c6312e0, List newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InputInternationalDbComponent) interfaceC10529x5).m18040z((Option) CollectionsKt.firstOrNull(newText))), null, m27228G(c6312e0, newText.isEmpty(), displaying.m21820x(), interfaceC10529x5, null, 8, null), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: X */
    public static final Unit m27244X(C7686g c7686g, AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, C6312e0 c6312e0, List newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InputInternationalDbComponent) interfaceC10529x5).m18021B((Option) CollectionsKt.firstOrNull(newText))), null, m27228G(c6312e0, newText.isEmpty(), displaying.m21820x(), interfaceC10529x5, null, 8, null), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Y */
    public static final Unit m27245Y(C7686g c7686g, AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, C6312e0 c6312e0, Set stringSet) {
        Intrinsics.checkNotNullParameter(stringSet, "stringSet");
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10466o5) interfaceC10529x5).mo17902a(stringSet)), null, m27228G(c6312e0, stringSet.isEmpty(), displaying.m21820x(), interfaceC10529x5, null, 8, null), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Z */
    public static final Unit m27246Z(C7686g c7686g, AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, C6312e0 c6312e0, String newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InputInternationalDbComponent) interfaceC10529x5).m18022C(newText)), null, m27228G(c6312e0, newText.length() == 0, displaying.m21820x(), interfaceC10529x5, null, 8, null), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: a0 */
    public static final Unit m27248a0(C7686g c7686g, AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, AbstractC13900o abstractC13900o) {
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((JpMyNumberNfcScanComponent) interfaceC10529x5).m18004l(abstractC13900o)), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262142, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: b0 */
    public static final Unit m27250b0(C7686g c7686g, AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, String newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((MdocComponent) interfaceC10529x5).m18095p(newValue)), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262142, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: c0 */
    public static final Unit m27252c0(C7686g c7686g, AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, String newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        MdocComponent mdocComponent = (MdocComponent) interfaceC10529x5;
        c7686g.m31762p(C4567m1.m21990b(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, mdocComponent.m18096q(newValue)), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262142, null), mdocComponent.getSuccessfulMdocRetrievalTransitionComponentName()));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: d0 */
    public static final Unit m27254d0(InterfaceC10529x5 interfaceC10529x5, C7686g c7686g, AbstractC4538i4.Displaying displaying, Object obj) {
        PhoneNumberSnaComponent phoneNumberSnaComponentM41624l;
        if (obj instanceof InterfaceC9021d.b.C14198b) {
            phoneNumberSnaComponentM41624l = ((PhoneNumberSnaComponent) interfaceC10529x5).m41624l(((InterfaceC9021d.b.C14198b) obj).m36913a(), null, null);
        } else {
            if (!(obj instanceof InterfaceC9021d.b.Error)) {
                return Unit.f28062a;
            }
            InterfaceC9021d.b.Error error = (InterfaceC9021d.b.Error) obj;
            phoneNumberSnaComponentM41624l = ((PhoneNumberSnaComponent) interfaceC10529x5).m41624l(null, error.getErrorName(), error.getErrorMessage());
        }
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, phoneNumberSnaComponentM41624l), null, null, null, null, null, null, new AbstractC4538i4.Displaying.AutoSubmit(phoneNumberSnaComponentM41624l, 0, null), null, false, false, null, null, null, false, 0, null, 0, 262014, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e0 */
    public static final Unit m27256e0(C7686g c7686g, AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, ((InputFileUploadComponent) interfaceC10529x5).getName(), displaying.getFilePickRequestId() + 1, 65535, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: f0 */
    public static final Unit m27258f0(InterfaceC10529x5 interfaceC10529x5, C7686g c7686g, AbstractC4538i4.Displaying displaying, C4554k4.b output) {
        Intrinsics.checkNotNullParameter(output, "output");
        if (output instanceof C4554k4.b.Success) {
            c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InputFileUploadComponent) interfaceC10529x5).m17942l(((C4554k4.b.Success) output).m21984a())), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 196606, null));
        } else {
            if (!(output instanceof C4554k4.b.a) && !(output instanceof C4554k4.b.C14068b)) {
                throw new C13944l();
            }
            c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 196607, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: g0 */
    public static final Unit m27260g0(C7686g c7686g, InterfaceC10529x5 interfaceC10529x5, boolean z10) {
        InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
        AbstractC4538i4.Displaying displaying = interfaceC7687hM31756i instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) interfaceC7687hM31756i : null;
        if (displaying == null) {
            return Unit.f28062a;
        }
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10373c) interfaceC10529x5).mo17879o(Boolean.valueOf(z10))), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262142, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h0 */
    public static final Unit m27262h0(C7686g c7686g, InterfaceC10529x5 interfaceC10529x5, C6312e0 c6312e0, String newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
        AbstractC4538i4.Displaying displaying = interfaceC7687hM31756i instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) interfaceC7687hM31756i : null;
        if (displaying == null) {
            return Unit.f28062a;
        }
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10373c) interfaceC10529x5).mo17881q(newText).m17869T(newText)), null, c6312e0.m27286F(newText.length() == 0, displaying.m21820x(), interfaceC10529x5, "street_1"), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: i0 */
    public static final Unit m27264i0(C7686g c7686g, InterfaceC10529x5 interfaceC10529x5, C6312e0 c6312e0, String newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
        AbstractC4538i4.Displaying displaying = interfaceC7687hM31756i instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) interfaceC7687hM31756i : null;
        if (displaying == null) {
            return Unit.f28062a;
        }
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10373c) interfaceC10529x5).mo17875j(newText)), null, c6312e0.m27286F(newText.length() == 0, displaying.m21820x(), interfaceC10529x5, "street_2"), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j0 */
    public static final Unit m27266j0(C7686g c7686g, InterfaceC10529x5 interfaceC10529x5, C6312e0 c6312e0, String newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
        AbstractC4538i4.Displaying displaying = interfaceC7687hM31756i instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) interfaceC7687hM31756i : null;
        if (displaying == null) {
            return Unit.f28062a;
        }
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10373c) interfaceC10529x5).mo17876k(newText)), null, c6312e0.m27286F(newText.length() == 0, displaying.m21820x(), interfaceC10529x5, "city"), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k0 */
    public static final Unit m27268k0(C7686g c7686g, InterfaceC10529x5 interfaceC10529x5, C6312e0 c6312e0, String newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
        AbstractC4538i4.Displaying displaying = interfaceC7687hM31756i instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) interfaceC7687hM31756i : null;
        if (displaying == null) {
            return Unit.f28062a;
        }
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10373c) interfaceC10529x5).mo17883s(newText)), null, c6312e0.m27286F(newText.length() == 0, displaying.m21820x(), interfaceC10529x5, "subdivision"), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: l0 */
    public static final Unit m27270l0(C7686g c7686g, InterfaceC10529x5 interfaceC10529x5, C6312e0 c6312e0, String newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
        AbstractC4538i4.Displaying displaying = interfaceC7687hM31756i instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) interfaceC7687hM31756i : null;
        if (displaying == null) {
            return Unit.f28062a;
        }
        c7686g.m31762p(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10373c) interfaceC10529x5).mo17880p(newText)), null, c6312e0.m27286F(newText.length() == 0, displaying.m21820x(), interfaceC10529x5, "postal_code"), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: E */
    public final UiComponentConfig m27285E(List<? extends UiComponentConfig> configs, String name) {
        UiComponentConfig uiComponentConfigM27285E;
        if (configs == null) {
            return null;
        }
        for (UiComponentConfig uiComponentConfig : configs) {
            if (Intrinsics.m30301c(uiComponentConfig.getName(), name)) {
                return uiComponentConfig;
            }
            if ((uiComponentConfig instanceof UiComponentContainerConfig) && (uiComponentConfigM27285E = m27285E(((UiComponentContainerConfig) uiComponentConfig).getChildren(), name)) != null) {
                return uiComponentConfigM27285E;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: F */
    public final List<C4520g2> m27286F(boolean isFieldBlank, List<C4520g2> componentErrors, InterfaceC10529x5 component, String subComponentName) {
        Object next;
        List<C4520g2> list = componentErrors;
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.m30301c(((C4520g2) next).getName(), component.getName()));
        C4520g2 c4520g2 = (C4520g2) next;
        if (isFieldBlank) {
            return componentErrors;
        }
        UiComponentError uiComponentErrorM21668a = c4520g2 != null ? c4520g2.m21668a(component.getLastValueUpdateTs()) : null;
        if (uiComponentErrorM21668a instanceof UiComponentError.UiGovernmentIdNfcScanComponentError) {
            UiComponentError.UiGovernmentIdNfcScanComponentError uiGovernmentIdNfcScanComponentError = (UiComponentError.UiGovernmentIdNfcScanComponentError) uiComponentErrorM21668a;
            Map<String, String> message = uiGovernmentIdNfcScanComponentError.getMessage();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : message.entrySet()) {
                if (!Intrinsics.m30301c(entry.getKey(), subComponentName)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            uiGovernmentIdNfcScanComponentError.setMessage(linkedHashMap);
            return componentErrors;
        }
        if (!(uiComponentErrorM21668a instanceof UiComponentError.UiInputAddressComponentError)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!Intrinsics.m30301c(((C4520g2) obj).getName(), component.getName())) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        UiComponentError.UiInputAddressComponentError uiInputAddressComponentError = (UiComponentError.UiInputAddressComponentError) uiComponentErrorM21668a;
        Map<String, String> message2 = uiInputAddressComponentError.getMessage();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, String> entry2 : message2.entrySet()) {
            if (!Intrinsics.m30301c(entry2.getKey(), subComponentName)) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        uiInputAddressComponentError.setMessage(linkedHashMap2);
        return componentErrors;
    }

    /* JADX INFO: renamed from: H */
    public final void m27287H(@NotNull C4620s6.Input renderProps, @NotNull final AbstractC4538i4.Displaying renderState, @NotNull final C7686g<AbstractC4538i4> context, @NotNull final InterfaceC10529x5 component, @NotNull final Function1<? super C4620s6.c, Unit> setOutput) {
        String[] strArr;
        InputFileUpload.Attributes attributes;
        Integer fileUploadLimit;
        InputFileUpload.Attributes attributes2;
        List<String> allowedFileTypes;
        String checkUrl;
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(setOutput, "setOutput");
        if (component instanceof InterfaceC10431j5) {
            context.m31760n(new FlowWorkflowWorker(component.getName(), ((InterfaceC10431j5) component).getTextController().mo36193a()), new Function1() { // from class: hs.a
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27229I(context, renderState, component, this, (String) obj);
                }
            });
            if (component instanceof InputPhoneNumberComponent) {
                InputPhoneNumberComponent inputPhoneNumberComponent = (InputPhoneNumberComponent) component;
                context.m31760n(new FlowWorkflowWorker(inputPhoneNumberComponent.getName() + ":country", inputPhoneNumberComponent.getCountryCodeOptionsController().m43738a()), new Function1() { // from class: hs.c
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C6312e0.m27230J(context, renderState, component, this, (List) obj);
                    }
                });
                return;
            }
            return;
        }
        if (component instanceof InterfaceC10437k4) {
            context.m31760n(new FlowWorkflowWorker(component.getName(), ((InterfaceC10437k4) component).getSelectedOptionsController().m43738a()), new Function1() { // from class: hs.o
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27234N(context, renderState, component, this, (List) obj);
                }
            });
            return;
        }
        if (component instanceof InterfaceC10466o5) {
            context.m31760n(new FlowWorkflowWorker(component.getName(), ((InterfaceC10466o5) component).getStringSetController().m43741a()), new Function1() { // from class: hs.p
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27245Y(context, renderState, component, this, (Set) obj);
                }
            });
            return;
        }
        if (component instanceof InterfaceC10373c) {
            context.m31760n(new FlowWorkflowWorker(component.getName() + "UpdateCollapsedState", ((InterfaceC10373c) component).getIsAddressFieldCollapsed().m43747a()), new Function1() { // from class: hs.q
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27260g0(context, component, ((Boolean) obj).booleanValue());
                }
            });
            InterfaceC10373c interfaceC10373c = (InterfaceC10373c) component;
            context.m31760n(new FlowWorkflowWorker(component.getName() + "UpdateAddressStreet1", interfaceC10373c.getTextControllerForAddressStreet1().mo36193a()), new Function1() { // from class: hs.r
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27262h0(context, component, this, (String) obj);
                }
            });
            context.m31760n(new FlowWorkflowWorker(component.getName() + "UpdateAddressStreet2", interfaceC10373c.getTextControllerForAddressStreet2().mo36193a()), new Function1() { // from class: hs.s
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27264i0(context, component, this, (String) obj);
                }
            });
            context.m31760n(new FlowWorkflowWorker(component.getName() + "UpdateAddressCity", interfaceC10373c.getTextControllerForAddressCity().mo36193a()), new Function1() { // from class: hs.t
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27266j0(context, component, this, (String) obj);
                }
            });
            context.m31760n(new FlowWorkflowWorker(component.getName() + "UpdateAddressSubdivision", interfaceC10373c.getTextControllerForAddressSubdivision().mo36193a()), new Function1() { // from class: hs.u
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27268k0(context, component, this, (String) obj);
                }
            });
            context.m31760n(new FlowWorkflowWorker(component.getName() + "UpdateAddressPostalCode", interfaceC10373c.getTextControllerForAddressPostalCode().mo36193a()), new Function1() { // from class: hs.v
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27270l0(context, component, this, (String) obj);
                }
            });
            if (component instanceof InputAddressComponent) {
                InputAddressComponent inputAddressComponent = (InputAddressComponent) component;
                if (inputAddressComponent.getAutocompleteMethod() == EnumC11094b.Server) {
                    String searchQuery = inputAddressComponent.getSearchQuery();
                    if (searchQuery != null) {
                        context.m31760n(C7688i.m31768a(this.addressAutocompleteWorker.m18252a(renderProps.getSessionToken(), component, searchQuery), "autocomplete_" + inputAddressComponent.getName()), new Function1() { // from class: hs.l
                            @Override // p638kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C6312e0.m27231K(context, component, obj);
                            }
                        });
                    }
                    String selectedSearchResultId = inputAddressComponent.getSelectedSearchResultId();
                    if (selectedSearchResultId != null) {
                        context.m31760n(this.addressDetailsWorker.m26339a(renderProps.getSessionToken(), selectedSearchResultId), new Function1() { // from class: hs.w
                            @Override // p638kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C6312e0.m27232L(context, component, setOutput, (C5997a.b) obj);
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (component instanceof InterfaceC10417h5) {
            context.m31760n(new FlowWorkflowWorker(component.getName(), ((InterfaceC10417h5) component).getTwoStateViewController().m43747a()), new Function1() { // from class: hs.x
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27233M(context, renderState, component, ((Boolean) obj).booleanValue());
                }
            });
            return;
        }
        if (component instanceof InterfaceC10424i5) {
            context.m31760n(new FlowWorkflowWorker(component.getName(), ((InterfaceC10424i5) component).getNumberController().m43733a()), new Function1() { // from class: hs.y
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27235O(context, renderState, component, this, (Number) obj);
                }
            });
            return;
        }
        if (component instanceof InterfaceC10389e) {
            context.m31760n(new FlowWorkflowWorker(component.getName(), ((InterfaceC10389e) component).getBitmapController().m43682a()), new Function1() { // from class: hs.z
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27236P(context, renderState, component, (Bitmap) obj);
                }
            });
            return;
        }
        if (component instanceof InterfaceC10495t) {
            context.m31760n(new FlowWorkflowWorker(component.getName(), ((InterfaceC10495t) component).getDateController().m43707e()), new Function1() { // from class: hs.a0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27237Q(context, renderState, component, this, (String) obj);
                }
            });
            return;
        }
        if (component instanceof GovernmentIdNfcScanComponent) {
            GovernmentIdNfcScanComponent governmentIdNfcScanComponent = (GovernmentIdNfcScanComponent) component;
            context.m31760n(new FlowWorkflowWorker(governmentIdNfcScanComponent.getName() + "UpdateCardAccessNumber", governmentIdNfcScanComponent.getCardAccessNumberController().mo36193a()), new Function1() { // from class: hs.b0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27238R(context, renderState, component, this, (String) obj);
                }
            });
            context.m31760n(new FlowWorkflowWorker(governmentIdNfcScanComponent.getName() + "UpdateDocumentNumber", governmentIdNfcScanComponent.getDocumentNumberController().mo36193a()), new Function1() { // from class: hs.c0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27239S(context, renderState, component, this, (String) obj);
                }
            });
            context.m31760n(new FlowWorkflowWorker(governmentIdNfcScanComponent.getName() + "UpdateDateOfBirth", governmentIdNfcScanComponent.getDateOfBirthController().m43707e()), new Function1() { // from class: hs.d0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27240T(context, renderState, component, this, (String) obj);
                }
            });
            context.m31760n(new FlowWorkflowWorker(governmentIdNfcScanComponent.getName() + "UpdateExpirationDate", governmentIdNfcScanComponent.getExpirationDateController().m43707e()), new Function1() { // from class: hs.b
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27241U(context, renderState, component, this, (String) obj);
                }
            });
            context.m31760n(new FlowWorkflowWorker(governmentIdNfcScanComponent.getName(), governmentIdNfcScanComponent.getNfcDataController().m43727a()), new Function1() { // from class: hs.d
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27242V(context, renderState, component, (GovernmentIdNfcData) obj);
                }
            });
            return;
        }
        if (component instanceof InputInternationalDbComponent) {
            InputInternationalDbComponent inputInternationalDbComponent = (InputInternationalDbComponent) component;
            context.m31760n(new FlowWorkflowWorker(inputInternationalDbComponent.getName() + ":country", inputInternationalDbComponent.getCountryOptionsController().m43738a()), new Function1() { // from class: hs.e
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27243W(context, renderState, component, this, (List) obj);
                }
            });
            context.m31760n(new FlowWorkflowWorker(inputInternationalDbComponent.getName() + ":idType", inputInternationalDbComponent.getIdTypeOptionsController().m43738a()), new Function1() { // from class: hs.f
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27244X(context, renderState, component, this, (List) obj);
                }
            });
            context.m31760n(new FlowWorkflowWorker(inputInternationalDbComponent.getName() + ":idValue", inputInternationalDbComponent.getIdValueController().mo36193a()), new Function1() { // from class: hs.g
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27246Z(context, renderState, component, this, (String) obj);
                }
            });
            return;
        }
        if (component instanceof JpMyNumberNfcScanComponent) {
            JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent = (JpMyNumberNfcScanComponent) component;
            context.m31760n(new FlowWorkflowWorker(jpMyNumberNfcScanComponent.getName() + ":scanResult", jpMyNumberNfcScanComponent.getScanResultController().m43730a()), new Function1() { // from class: hs.h
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27248a0(context, renderState, component, (AbstractC13900o) obj);
                }
            });
            return;
        }
        if (component instanceof MdocComponent) {
            MdocComponent mdocComponent = (MdocComponent) component;
            context.m31760n(new FlowWorkflowWorker(mdocComponent.getName() + ":error", mdocComponent.getErrorTextController().mo36193a()), new Function1() { // from class: hs.i
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27250b0(context, renderState, component, (String) obj);
                }
            });
            context.m31760n(new FlowWorkflowWorker(mdocComponent.getName() + ":data", mdocComponent.getMdocDataController().mo36193a()), new Function1() { // from class: hs.j
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27252c0(context, renderState, component, (String) obj);
                }
            });
            return;
        }
        if (component instanceof PhoneNumberSnaComponent) {
            PhoneNumberSnaComponent phoneNumberSnaComponent = (PhoneNumberSnaComponent) component;
            PhoneNumberSna.Attributes attributes3 = phoneNumberSnaComponent.getConfig().getAttributes();
            if (attributes3 == null || (checkUrl = attributes3.getCheckUrl()) == null) {
                checkUrl = BuildConfig.FLAVOR;
            }
            context.m31760n(C7688i.m31768a(this.silentNetworkAuthWorker.m36904a(this.applicationContext, new SilentNetworkAuthConfig(checkUrl, 0, 0L, 6, null), attributes3 != null ? attributes3.getTimeoutSeconds() : 10), phoneNumberSnaComponent.getName()), new Function1() { // from class: hs.k
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27254d0(component, context, renderState, obj);
                }
            });
            return;
        }
        if (component instanceof InputFileUploadComponent) {
            InputFileUploadComponent inputFileUploadComponent = (InputFileUploadComponent) component;
            context.m31760n(new FlowWorkflowWorker(inputFileUploadComponent.getName() + "_pick_request", inputFileUploadComponent.getFileUploadController().m41734a()), new Function1() { // from class: hs.m
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6312e0.m27256e0(context, renderState, component, (Unit) obj);
                }
            });
            if (Intrinsics.m30301c(renderState.getFilePickComponentName(), inputFileUploadComponent.getName())) {
                UiComponentConfig uiComponentConfigM27285E = m27285E(renderProps.getComponents(), inputFileUploadComponent.getName());
                InputFileUpload inputFileUpload = uiComponentConfigM27285E instanceof InputFileUpload ? (InputFileUpload) uiComponentConfigM27285E : null;
                int iIntValue = 1;
                if (inputFileUpload == null || (attributes2 = inputFileUpload.getAttributes()) == null || (allowedFileTypes = attributes2.getAllowedFileTypes()) == null || (strArr = (String[]) allowedFileTypes.toArray(new String[0])) == null) {
                    strArr = new String[]{"*/*"};
                }
                if (inputFileUpload != null && (attributes = inputFileUpload.getAttributes()) != null && (fileUploadLimit = attributes.getFileUploadLimit()) != null) {
                    iIntValue = fileUploadLimit.intValue();
                }
                context.m31760n(this.fileSelectWorkerFactory.m21981b(inputFileUploadComponent.getName() + "_" + renderState.getFilePickRequestId(), strArr, iIntValue), new Function1() { // from class: hs.n
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C6312e0.m27258f0(component, context, renderState, (C4554k4.b) obj);
                    }
                });
            }
        }
    }
}
