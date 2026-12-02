package es;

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
import gs.C5997a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import nr.C9019b;
import nr.InterfaceC9021d;
import nr.SilentNetworkAuthConfig;
import org.jetbrains.annotations.NotNull;
import p087dv.InterfaceC3920h;
import p277ln.AbstractC7629k;
import p277ln.AbstractC7636r;
import p277ln.C7619b0;
import p277ln.C7641w;
import p277ln.InterfaceC7633o;
import p277ln.TypedWorker;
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
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.reflect.KTypeProjection;
import sr.EnumC11094b;
import sr.GovernmentIdNfcData;

/* JADX INFO: renamed from: es.k1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J?\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJM\u0010)\u001a\u00020(2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2&\u0010'\u001a\"0\"R\u001a\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00010$j\u0002`#2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, m29992d2 = {"Les/k1;", BuildConfig.FLAVOR, "Landroid/content/Context;", "applicationContext", "Lcom/withpersona/sdk2/inquiry/ui/network/b$a;", "addressAutocompleteWorker", "Lgs/a$a;", "addressDetailsWorker", "Lnr/b$a;", "silentNetworkAuthWorker", "Les/k4$a;", "fileSelectWorkerFactory", "<init>", "(Landroid/content/Context;Lcom/withpersona/sdk2/inquiry/ui/network/b$a;Lgs/a$a;Lnr/b$a;Les/k4$a;)V", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/UiComponentConfig;", "configs", BuildConfig.FLAVOR, "name", "k0", "(Ljava/util/List;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/UiComponentConfig;", BuildConfig.FLAVOR, "isFieldBlank", "Les/g2;", "componentErrors", "Lqr/x5;", "component", "subComponentName", "l0", "(ZLjava/util/List;Lqr/x5;Ljava/lang/String;)Ljava/util/List;", "Les/s6$b;", "renderProps", "Les/i4$a;", "renderState", "Lln/k$a;", "Lcom/withpersona/sdk2/inquiry/ui/RenderContext;", "Lln/k;", "Les/i4;", "Les/s6$c;", "context", BuildConfig.FLAVOR, "n0", "(Les/s6$b;Les/i4$a;Lln/k$a;Lqr/x5;)V", "a", "Landroid/content/Context;", "b", "Lcom/withpersona/sdk2/inquiry/ui/network/b$a;", "c", "Lgs/a$a;", "d", "Lnr/b$a;", "e", "Les/k4$a;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4551k1 {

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

    public C4551k1(@NotNull Context applicationContext, @NotNull C3428b.a addressAutocompleteWorker, @NotNull C5997a.a addressDetailsWorker, @NotNull C9019b.a silentNetworkAuthWorker, @NotNull C4554k4.a fileSelectWorkerFactory) {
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

    /* JADX INFO: renamed from: A0 */
    public static final AbstractC7636r m21847A0(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final C3428b.b response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return C7619b0.m31533c(null, new Function1() { // from class: es.m0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21849B0(response, displaying, interfaceC10529x5, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: B0 */
    public static final Unit m21849B0(C3428b.b bVar, AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        if (bVar instanceof C3428b.b.C14025b) {
            action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InputAddressComponent) interfaceC10529x5).m17870U(((C3428b.b.C14025b) bVar).m18253a()).m17869T(null)), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262142, null));
        } else if (!(bVar instanceof C3428b.b.a)) {
            throw new C13944l();
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: C0 */
    public static final AbstractC7636r m21851C0(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final C4551k1 c4551k1, final List newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        return C7619b0.m31533c(null, new Function1() { // from class: es.c1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21853D0(displaying, interfaceC10529x5, newText, c4551k1, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: D0 */
    public static final Unit m21853D0(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, List list, C4551k1 c4551k1, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InputPhoneNumberComponent) interfaceC10529x5).m17969u((Option) CollectionsKt.firstOrNull(list))), null, m21933m0(c4551k1, list.isEmpty(), displaying.m21820x(), interfaceC10529x5, null, 8, null), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: E0 */
    public static final AbstractC7636r m21855E0(final InterfaceC10529x5 interfaceC10529x5, final AbstractC4538i4.Displaying displaying, final C5997a.b response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response instanceof C5997a.b.C14104b) {
            return C7619b0.m31533c(null, new Function1() { // from class: es.o0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21857F0(interfaceC10529x5, response, displaying, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (response instanceof C5997a.b.a) {
            return C7619b0.m31533c(null, new Function1() { // from class: es.p0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21859G0(response, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: F0 */
    public static final Unit m21857F0(InterfaceC10529x5 interfaceC10529x5, C5997a.b bVar, AbstractC4538i4.Displaying displaying, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Boolean bool = Boolean.FALSE;
        C5997a.b.C14104b c14104b = (C5997a.b.C14104b) bVar;
        InputAddressComponent inputAddressComponentMo17881q = ((InputAddressComponent) interfaceC10529x5).mo17879o(bool).mo17881q(c14104b.getResult().getAddressStreet1());
        String addressStreet2 = c14104b.getResult().getAddressStreet2();
        if (addressStreet2 == null) {
            addressStreet2 = BuildConfig.FLAVOR;
        }
        InputAddressComponent inputAddressComponentM17868S = inputAddressComponentMo17881q.mo17875j(addressStreet2).mo17876k(c14104b.getResult().getAddressCity()).mo17883s(c14104b.getResult().getAddressSubdivision()).mo17880p(c14104b.getResult().getAddressPostalCode()).m17871V(null).m17868S(bool);
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, inputAddressComponentM17868S), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262142, null));
        inputAddressComponentM17868S.getTextControllerForAddressStreet1().mo36195c(inputAddressComponentM17868S.getStreet1());
        inputAddressComponentM17868S.getTextControllerForAddressStreet2().mo36195c(inputAddressComponentM17868S.getStreet2());
        inputAddressComponentM17868S.getTextControllerForAddressCity().mo36195c(inputAddressComponentM17868S.getCity());
        inputAddressComponentM17868S.getTextControllerForAddressSubdivision().mo36195c(inputAddressComponentM17868S.getSubdivision());
        inputAddressComponentM17868S.getTextControllerForAddressPostalCode().mo36195c(inputAddressComponentM17868S.getPostalCode());
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: G0 */
    public static final Unit m21859G0(C5997a.b bVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(new C4620s6.c.d("Couldn't load address.", ((C5997a.b.a) bVar).getCause()));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: H0 */
    public static final AbstractC7636r m21861H0(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final boolean z10) {
        return C7619b0.m31533c(null, new Function1() { // from class: es.e1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21863I0(displaying, interfaceC10529x5, z10, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: I0 */
    public static final Unit m21863I0(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, boolean z10, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10417h5) interfaceC10529x5).mo17894a(z10)), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262142, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: J0 */
    public static final AbstractC7636r m21865J0(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final C4551k1 c4551k1, final Number number) {
        return C7619b0.m31533c(null, new Function1() { // from class: es.z0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21867K0(displaying, interfaceC10529x5, number, c4551k1, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: K0 */
    public static final Unit m21867K0(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, Number number, C4551k1 c4551k1, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10424i5) interfaceC10529x5).mo17920a(number)), null, m21933m0(c4551k1, number == null, displaying.m21820x(), interfaceC10529x5, null, 8, null), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: L0 */
    public static final AbstractC7636r m21869L0(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final Bitmap bitmap) {
        return C7619b0.m31533c(null, new Function1() { // from class: es.t0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21871M0(displaying, interfaceC10529x5, bitmap, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: M0 */
    public static final Unit m21871M0(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, Bitmap bitmap, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10389e) interfaceC10529x5).mo17829f(bitmap)), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262142, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: N0 */
    public static final AbstractC7636r m21873N0(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final C4551k1 c4551k1, final String str) {
        return C7619b0.m31533c(null, new Function1() { // from class: es.v0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21875O0(displaying, interfaceC10529x5, str, c4551k1, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: O0 */
    public static final Unit m21875O0(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, String str, C4551k1 c4551k1, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10495t) interfaceC10529x5).mo17930a(str)), null, m21933m0(c4551k1, str == null || str.length() == 0, displaying.m21820x(), interfaceC10529x5, null, 8, null), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: P0 */
    public static final AbstractC7636r m21877P0(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final C4551k1 c4551k1, final String newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        return C7619b0.m31533c(null, new Function1() { // from class: es.g0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21879Q0(displaying, interfaceC10529x5, newValue, c4551k1, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: Q0 */
    public static final Unit m21879Q0(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, String str, C4551k1 c4551k1, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((GovernmentIdNfcScanComponent) interfaceC10529x5).m17847q(str)), null, c4551k1.m21972l0(str.length() == 0, displaying.m21820x(), interfaceC10529x5, GovernmentIdNfcScan.cardAccessNumberName), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: R0 */
    public static final AbstractC7636r m21881R0(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final C4551k1 c4551k1, final String newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        return C7619b0.m31533c(null, new Function1() { // from class: es.k0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21883S0(displaying, interfaceC10529x5, newValue, c4551k1, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: S0 */
    public static final Unit m21883S0(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, String str, C4551k1 c4551k1, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((GovernmentIdNfcScanComponent) interfaceC10529x5).m17849s(str)), null, c4551k1.m21972l0(str.length() == 0, displaying.m21820x(), interfaceC10529x5, GovernmentIdNfcScan.documentNumberName), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: T0 */
    public static final AbstractC7636r m21885T0(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final C4551k1 c4551k1, final String str) {
        return C7619b0.m31533c(null, new Function1() { // from class: es.c0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21887U0(displaying, interfaceC10529x5, str, c4551k1, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: U0 */
    public static final Unit m21887U0(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, String str, C4551k1 c4551k1, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((GovernmentIdNfcScanComponent) interfaceC10529x5).m17848r(str)), null, c4551k1.m21972l0(str == null || str.length() == 0, displaying.m21820x(), interfaceC10529x5, GovernmentIdNfcScan.dateOfBirthName), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: V0 */
    public static final AbstractC7636r m21889V0(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final C4551k1 c4551k1, final String str) {
        return C7619b0.m31533c(null, new Function1() { // from class: es.n0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21891W0(displaying, interfaceC10529x5, str, c4551k1, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: W0 */
    public static final Unit m21891W0(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, String str, C4551k1 c4551k1, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((GovernmentIdNfcScanComponent) interfaceC10529x5).m17850t(str)), null, c4551k1.m21972l0(str == null || str.length() == 0, displaying.m21820x(), interfaceC10529x5, GovernmentIdNfcScan.expirationDateName), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: X0 */
    public static final AbstractC7636r m21893X0(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final GovernmentIdNfcData governmentIdNfcData) {
        return C7619b0.m31533c(null, new Function1() { // from class: es.i0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21895Y0(displaying, interfaceC10529x5, governmentIdNfcData, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: Y0 */
    public static final Unit m21895Y0(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, GovernmentIdNfcData governmentIdNfcData, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((GovernmentIdNfcScanComponent) interfaceC10529x5).m17851u(governmentIdNfcData)), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262142, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Z0 */
    public static final AbstractC7636r m21897Z0(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final C4551k1 c4551k1, final List selectedOptions) {
        Intrinsics.checkNotNullParameter(selectedOptions, "selectedOptions");
        return C7619b0.m31533c(null, new Function1() { // from class: es.y0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21900a1(displaying, interfaceC10529x5, selectedOptions, c4551k1, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: a1 */
    public static final Unit m21900a1(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, List list, C4551k1 c4551k1, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10437k4) interfaceC10529x5).mo18070k(list)), null, m21933m0(c4551k1, list.isEmpty(), displaying.m21820x(), interfaceC10529x5, null, 8, null), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: b1 */
    public static final AbstractC7636r m21903b1(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final C4551k1 c4551k1, final List newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        return C7619b0.m31533c(null, new Function1() { // from class: es.e0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21906c1(displaying, interfaceC10529x5, newText, c4551k1, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: c1 */
    public static final Unit m21906c1(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, List list, C4551k1 c4551k1, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InputInternationalDbComponent) interfaceC10529x5).m18040z((Option) CollectionsKt.firstOrNull(list))), null, m21933m0(c4551k1, list.isEmpty(), displaying.m21820x(), interfaceC10529x5, null, 8, null), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: d1 */
    public static final AbstractC7636r m21909d1(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final C4551k1 c4551k1, final List newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        return C7619b0.m31533c(null, new Function1() { // from class: es.y
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21912e1(displaying, interfaceC10529x5, newText, c4551k1, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: e1 */
    public static final Unit m21912e1(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, List list, C4551k1 c4551k1, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InputInternationalDbComponent) interfaceC10529x5).m18021B((Option) CollectionsKt.firstOrNull(list))), null, m21933m0(c4551k1, list.isEmpty(), displaying.m21820x(), interfaceC10529x5, null, 8, null), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: f1 */
    public static final AbstractC7636r m21915f1(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final C4551k1 c4551k1, final String newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        return C7619b0.m31533c(null, new Function1() { // from class: es.j0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21918g1(displaying, interfaceC10529x5, newText, c4551k1, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: g1 */
    public static final Unit m21918g1(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, String str, C4551k1 c4551k1, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InputInternationalDbComponent) interfaceC10529x5).m18022C(str)), null, m21933m0(c4551k1, str.length() == 0, displaying.m21820x(), interfaceC10529x5, null, 8, null), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h1 */
    public static final AbstractC7636r m21921h1(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final AbstractC13900o abstractC13900o) {
        return C7619b0.m31533c(null, new Function1() { // from class: es.l0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21924i1(displaying, interfaceC10529x5, abstractC13900o, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: i1 */
    public static final Unit m21924i1(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, AbstractC13900o abstractC13900o, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((JpMyNumberNfcScanComponent) interfaceC10529x5).m18004l(abstractC13900o)), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262142, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j1 */
    public static final AbstractC7636r m21927j1(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final String newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        return C7619b0.m31533c(null, new Function1() { // from class: es.u0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21929k1(displaying, interfaceC10529x5, newValue, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: k1 */
    public static final Unit m21929k1(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, String str, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((MdocComponent) interfaceC10529x5).m18095p(str)), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262142, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: l1 */
    public static final AbstractC7636r m21931l1(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final String newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        return C7619b0.m31533c(null, new Function1() { // from class: es.b1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21934m1(displaying, interfaceC10529x5, newValue, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: m0 */
    public static /* synthetic */ List m21933m0(C4551k1 c4551k1, boolean z10, List list, InterfaceC10529x5 interfaceC10529x5, String str, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str = null;
        }
        return c4551k1.m21972l0(z10, list, interfaceC10529x5, str);
    }

    /* JADX INFO: renamed from: m1 */
    public static final Unit m21934m1(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, String str, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        MdocComponent mdocComponent = (MdocComponent) interfaceC10529x5;
        action.m31589e(C4567m1.m21990b(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, mdocComponent.m18096q(str)), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262142, null), mdocComponent.getSuccessfulMdocRetrievalTransitionComponentName()));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n1 */
    public static final AbstractC7636r m21936n1(final InterfaceC10529x5 interfaceC10529x5, final AbstractC4538i4.Displaying displaying, InterfaceC9021d.b output) {
        final PhoneNumberSnaComponent phoneNumberSnaComponentM41624l;
        Intrinsics.checkNotNullParameter(output, "output");
        if (output instanceof InterfaceC9021d.b.C14198b) {
            phoneNumberSnaComponentM41624l = ((PhoneNumberSnaComponent) interfaceC10529x5).m41624l(((InterfaceC9021d.b.C14198b) output).m36913a(), null, null);
        } else {
            if (!(output instanceof InterfaceC9021d.b.Error)) {
                throw new C13944l();
            }
            InterfaceC9021d.b.Error error = (InterfaceC9021d.b.Error) output;
            phoneNumberSnaComponentM41624l = ((PhoneNumberSnaComponent) interfaceC10529x5).m41624l(null, error.getErrorName(), error.getErrorMessage());
        }
        return C7619b0.m31533c(null, new Function1() { // from class: es.w0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21939o1(displaying, interfaceC10529x5, phoneNumberSnaComponentM41624l, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: o0 */
    public static final AbstractC7636r m21938o0(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final C4551k1 c4551k1, final String newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        return C7619b0.m31533c(null, new Function1() { // from class: es.a1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21941p0(displaying, interfaceC10529x5, newText, c4551k1, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: o1 */
    public static final Unit m21939o1(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, PhoneNumberSnaComponent phoneNumberSnaComponent, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, phoneNumberSnaComponent), null, null, null, null, null, null, new AbstractC4538i4.Displaying.AutoSubmit(phoneNumberSnaComponent, 0, null), null, false, false, null, null, null, false, 0, null, 0, 262014, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p0 */
    public static final Unit m21941p0(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, String str, C4551k1 c4551k1, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10431j5) interfaceC10529x5).mo17911a(str)), null, m21933m0(c4551k1, str.length() == 0, displaying.m21820x(), interfaceC10529x5, null, 8, null), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p1 */
    public static final AbstractC7636r m21942p1(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C7619b0.m31533c(null, new Function1() { // from class: es.f1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21945q1(displaying, interfaceC10529x5, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: q0 */
    public static final AbstractC7636r m21944q0(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final C4551k1 c4551k1, final String newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        return C7619b0.m31533c(null, new Function1() { // from class: es.q0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21947r0(displaying, interfaceC10529x5, newText, c4551k1, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: q1 */
    public static final Unit m21945q1(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, ((InputFileUploadComponent) interfaceC10529x5).getName(), displaying.getFilePickRequestId() + 1, 65535, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r0 */
    public static final Unit m21947r0(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, String str, C4551k1 c4551k1, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10373c) interfaceC10529x5).mo17881q(str).m17869T(str)), null, c4551k1.m21972l0(str.length() == 0, displaying.m21820x(), interfaceC10529x5, "street_1"), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r1 */
    public static final AbstractC7636r m21948r1(final InterfaceC10529x5 interfaceC10529x5, final AbstractC4538i4.Displaying displaying, C4554k4.b output) {
        Intrinsics.checkNotNullParameter(output, "output");
        if (output instanceof C4554k4.b.Success) {
            final InputFileUploadComponent inputFileUploadComponentM17942l = ((InputFileUploadComponent) interfaceC10529x5).m17942l(((C4554k4.b.Success) output).m21984a());
            return C7619b0.m31533c(null, new Function1() { // from class: es.a0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21951s1(displaying, interfaceC10529x5, inputFileUploadComponentM17942l, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if ((output instanceof C4554k4.b.a) || (output instanceof C4554k4.b.C14068b)) {
            return C7619b0.m31533c(null, new Function1() { // from class: es.b0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21954t1(displaying, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: s0 */
    public static final AbstractC7636r m21950s0(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final C4551k1 c4551k1, final String newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        return C7619b0.m31533c(null, new Function1() { // from class: es.z
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21953t0(displaying, interfaceC10529x5, newText, c4551k1, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: s1 */
    public static final Unit m21951s1(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, InputFileUploadComponent inputFileUploadComponent, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, inputFileUploadComponent), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 196606, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: t0 */
    public static final Unit m21953t0(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, String str, C4551k1 c4551k1, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10373c) interfaceC10529x5).mo17875j(str)), null, c4551k1.m21972l0(str.length() == 0, displaying.m21820x(), interfaceC10529x5, "street_2"), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: t1 */
    public static final Unit m21954t1(AbstractC4538i4.Displaying displaying, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 196607, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: u0 */
    public static final AbstractC7636r m21956u0(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final C4551k1 c4551k1, final String newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        return C7619b0.m31533c(null, new Function1() { // from class: es.f0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21959v0(displaying, interfaceC10529x5, newText, c4551k1, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: u1 */
    public static final AbstractC7636r m21957u1(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final C4551k1 c4551k1, final Set stringSet) {
        Intrinsics.checkNotNullParameter(stringSet, "stringSet");
        return C7619b0.m31533c(null, new Function1() { // from class: es.x
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21960v1(displaying, interfaceC10529x5, stringSet, c4551k1, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: v0 */
    public static final Unit m21959v0(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, String str, C4551k1 c4551k1, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10373c) interfaceC10529x5).mo17876k(str)), null, c4551k1.m21972l0(str.length() == 0, displaying.m21820x(), interfaceC10529x5, "city"), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: v1 */
    public static final Unit m21960v1(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, Set set, C4551k1 c4551k1, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10466o5) interfaceC10529x5).mo17902a(set)), null, m21933m0(c4551k1, set.isEmpty(), displaying.m21820x(), interfaceC10529x5, null, 8, null), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: w0 */
    public static final AbstractC7636r m21962w0(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final C4551k1 c4551k1, final String newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        return C7619b0.m31533c(null, new Function1() { // from class: es.x0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21965x0(displaying, interfaceC10529x5, newText, c4551k1, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: w1 */
    public static final AbstractC7636r m21963w1(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final boolean z10) {
        return C7619b0.m31533c(null, new Function1() { // from class: es.r0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21966x1(displaying, interfaceC10529x5, z10, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: x0 */
    public static final Unit m21965x0(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, String str, C4551k1 c4551k1, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10373c) interfaceC10529x5).mo17883s(str)), null, c4551k1.m21972l0(str.length() == 0, displaying.m21820x(), interfaceC10529x5, "subdivision"), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: x1 */
    public static final Unit m21966x1(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, boolean z10, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10373c) interfaceC10529x5).mo17879o(Boolean.valueOf(z10))), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262142, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: y0 */
    public static final AbstractC7636r m21968y0(final AbstractC4538i4.Displaying displaying, final InterfaceC10529x5 interfaceC10529x5, final C4551k1 c4551k1, final String newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        return C7619b0.m31533c(null, new Function1() { // from class: es.d0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4551k1.m21970z0(displaying, interfaceC10529x5, newText, c4551k1, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: z0 */
    public static final Unit m21970z0(AbstractC4538i4.Displaying displaying, InterfaceC10529x5 interfaceC10529x5, String str, C4551k1 c4551k1, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), interfaceC10529x5, ((InterfaceC10373c) interfaceC10529x5).mo17880p(str)), null, c4551k1.m21972l0(str.length() == 0, displaying.m21820x(), interfaceC10529x5, "postal_code"), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262138, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k0 */
    public final UiComponentConfig m21971k0(List<? extends UiComponentConfig> configs, String name) {
        UiComponentConfig uiComponentConfigM21971k0;
        if (configs == null) {
            return null;
        }
        for (UiComponentConfig uiComponentConfig : configs) {
            if (Intrinsics.m30301c(uiComponentConfig.getName(), name)) {
                return uiComponentConfig;
            }
            if ((uiComponentConfig instanceof UiComponentContainerConfig) && (uiComponentConfigM21971k0 = m21971k0(((UiComponentContainerConfig) uiComponentConfig).getChildren(), name)) != null) {
                return uiComponentConfigM21971k0;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l0 */
    public final List<C4520g2> m21972l0(boolean isFieldBlank, List<C4520g2> componentErrors, InterfaceC10529x5 component, String subComponentName) {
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

    /* JADX INFO: renamed from: n0 */
    public final void m21973n0(@NotNull C4620s6.Input renderProps, @NotNull final AbstractC4538i4.Displaying renderState, @NotNull AbstractC7629k<? super C4620s6.Input, AbstractC4538i4, ? extends C4620s6.c, ? extends Object>.a context, @NotNull final InterfaceC10529x5 component) {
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
        if (component instanceof InterfaceC10431j5) {
            TypedWorker typedWorker = new TypedWorker(C7252d0.m30332k(String.class), ((InterfaceC10431j5) component).getTextController().mo36193a());
            String name = component.getName();
            Function1 function1 = new Function1() { // from class: es.a
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21938o0(renderState, component, this, (String) obj);
                }
            };
            KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
            C7641w.m31623l(context, typedWorker, C7252d0.m30333l(InterfaceC7633o.class, companion.m30425a(C7252d0.m30332k(String.class))), name, function1);
            if (component instanceof InputPhoneNumberComponent) {
                InputPhoneNumberComponent inputPhoneNumberComponent = (InputPhoneNumberComponent) component;
                C7641w.m31623l(context, new TypedWorker(C7252d0.m30333l(List.class, companion.m30425a(C7252d0.m30332k(Option.class))), inputPhoneNumberComponent.getCountryCodeOptionsController().m43738a()), C7252d0.m30333l(InterfaceC7633o.class, companion.m30425a(C7252d0.m30333l(List.class, companion.m30425a(C7252d0.m30332k(Option.class))))), inputPhoneNumberComponent.getName() + ":country", new Function1() { // from class: es.c
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C4551k1.m21851C0(renderState, component, this, (List) obj);
                    }
                });
                return;
            }
            return;
        }
        if (component instanceof InterfaceC10437k4) {
            InterfaceC3920h<List<Option>> interfaceC3920hM43738a = ((InterfaceC10437k4) component).getSelectedOptionsController().m43738a();
            KTypeProjection.Companion companion2 = KTypeProjection.INSTANCE;
            C7641w.m31623l(context, new TypedWorker(C7252d0.m30333l(List.class, companion2.m30425a(C7252d0.m30332k(Option.class))), interfaceC3920hM43738a), C7252d0.m30333l(InterfaceC7633o.class, companion2.m30425a(C7252d0.m30333l(List.class, companion2.m30425a(C7252d0.m30332k(Option.class))))), component.getName(), new Function1() { // from class: es.o
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21897Z0(renderState, component, this, (List) obj);
                }
            });
            return;
        }
        if (component instanceof InterfaceC10466o5) {
            InterfaceC3920h<Set<String>> interfaceC3920hM43741a = ((InterfaceC10466o5) component).getStringSetController().m43741a();
            KTypeProjection.Companion companion3 = KTypeProjection.INSTANCE;
            C7641w.m31623l(context, new TypedWorker(C7252d0.m30333l(Set.class, companion3.m30425a(C7252d0.m30332k(String.class))), interfaceC3920hM43741a), C7252d0.m30333l(InterfaceC7633o.class, companion3.m30425a(C7252d0.m30333l(Set.class, companion3.m30425a(C7252d0.m30332k(String.class))))), component.getName(), new Function1() { // from class: es.p
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21957u1(renderState, component, this, (Set) obj);
                }
            });
            return;
        }
        boolean z10 = component instanceof InterfaceC10373c;
        Class cls = Boolean.TYPE;
        if (z10) {
            TypedWorker typedWorker2 = new TypedWorker(C7252d0.m30332k(cls), ((InterfaceC10373c) component).getIsAddressFieldCollapsed().m43747a());
            String str = component.getName() + "UpdateCollapsedState";
            Function1 function2 = new Function1() { // from class: es.q
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21963w1(renderState, component, ((Boolean) obj).booleanValue());
                }
            };
            KTypeProjection.Companion companion4 = KTypeProjection.INSTANCE;
            C7641w.m31623l(context, typedWorker2, C7252d0.m30333l(InterfaceC7633o.class, companion4.m30425a(C7252d0.m30332k(cls))), str, function2);
            InterfaceC10373c interfaceC10373c = (InterfaceC10373c) component;
            C7641w.m31623l(context, new TypedWorker(C7252d0.m30332k(String.class), interfaceC10373c.getTextControllerForAddressStreet1().mo36193a()), C7252d0.m30333l(InterfaceC7633o.class, companion4.m30425a(C7252d0.m30332k(String.class))), component.getName() + "UpdateAddressStreet1", new Function1() { // from class: es.r
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21944q0(renderState, component, this, (String) obj);
                }
            });
            C7641w.m31623l(context, new TypedWorker(C7252d0.m30332k(String.class), interfaceC10373c.getTextControllerForAddressStreet2().mo36193a()), C7252d0.m30333l(InterfaceC7633o.class, companion4.m30425a(C7252d0.m30332k(String.class))), component.getName() + "UpdateAddressStreet2", new Function1() { // from class: es.s
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21950s0(renderState, component, this, (String) obj);
                }
            });
            C7641w.m31623l(context, new TypedWorker(C7252d0.m30332k(String.class), interfaceC10373c.getTextControllerForAddressCity().mo36193a()), C7252d0.m30333l(InterfaceC7633o.class, companion4.m30425a(C7252d0.m30332k(String.class))), component.getName() + "UpdateAddressCity", new Function1() { // from class: es.t
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21956u0(renderState, component, this, (String) obj);
                }
            });
            C7641w.m31623l(context, new TypedWorker(C7252d0.m30332k(String.class), interfaceC10373c.getTextControllerForAddressSubdivision().mo36193a()), C7252d0.m30333l(InterfaceC7633o.class, companion4.m30425a(C7252d0.m30332k(String.class))), component.getName() + "UpdateAddressSubdivision", new Function1() { // from class: es.u
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21962w0(renderState, component, this, (String) obj);
                }
            });
            C7641w.m31623l(context, new TypedWorker(C7252d0.m30332k(String.class), interfaceC10373c.getTextControllerForAddressPostalCode().mo36193a()), C7252d0.m30333l(InterfaceC7633o.class, companion4.m30425a(C7252d0.m30332k(String.class))), component.getName() + "UpdateAddressPostalCode", new Function1() { // from class: es.v
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21968y0(renderState, component, this, (String) obj);
                }
            });
            if (component instanceof InputAddressComponent) {
                InputAddressComponent inputAddressComponent = (InputAddressComponent) component;
                if (inputAddressComponent.getAutocompleteMethod() == EnumC11094b.Server) {
                    String searchQuery = inputAddressComponent.getSearchQuery();
                    if (searchQuery != null) {
                        C7641w.m31623l(context, this.addressAutocompleteWorker.m18252a(renderProps.getSessionToken(), component, searchQuery), C7252d0.m30332k(C3428b.class), inputAddressComponent.getName(), new Function1() { // from class: es.l
                            @Override // p638kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C4551k1.m21847A0(renderState, component, (C3428b.b) obj);
                            }
                        });
                        Unit unit = Unit.f28062a;
                    }
                    String selectedSearchResultId = inputAddressComponent.getSelectedSearchResultId();
                    if (selectedSearchResultId != null) {
                        C7641w.m31623l(context, this.addressDetailsWorker.m26339a(renderProps.getSessionToken(), selectedSearchResultId), C7252d0.m30332k(C5997a.class), BuildConfig.FLAVOR, new Function1() { // from class: es.w
                            @Override // p638kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C4551k1.m21855E0(component, renderState, (C5997a.b) obj);
                            }
                        });
                        Unit unit2 = Unit.f28062a;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (component instanceof InterfaceC10417h5) {
            C7641w.m31623l(context, new TypedWorker(C7252d0.m30332k(cls), ((InterfaceC10417h5) component).getTwoStateViewController().m43747a()), C7252d0.m30333l(InterfaceC7633o.class, KTypeProjection.INSTANCE.m30425a(C7252d0.m30332k(cls))), component.getName(), new Function1() { // from class: es.h0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21861H0(renderState, component, ((Boolean) obj).booleanValue());
                }
            });
            return;
        }
        if (component instanceof InterfaceC10424i5) {
            C7641w.m31623l(context, new TypedWorker(C7252d0.m30326e(Number.class), ((InterfaceC10424i5) component).getNumberController().m43733a()), C7252d0.m30333l(InterfaceC7633o.class, KTypeProjection.INSTANCE.m30425a(C7252d0.m30326e(Number.class))), component.getName(), new Function1() { // from class: es.s0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21865J0(renderState, component, this, (Number) obj);
                }
            });
            return;
        }
        if (component instanceof InterfaceC10389e) {
            C7641w.m31623l(context, new TypedWorker(C7252d0.m30326e(Bitmap.class), ((InterfaceC10389e) component).getBitmapController().m43682a()), C7252d0.m30333l(InterfaceC7633o.class, KTypeProjection.INSTANCE.m30425a(C7252d0.m30326e(Bitmap.class))), component.getName(), new Function1() { // from class: es.d1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21869L0(renderState, component, (Bitmap) obj);
                }
            });
            return;
        }
        if (component instanceof InterfaceC10495t) {
            C7641w.m31623l(context, new TypedWorker(C7252d0.m30326e(String.class), ((InterfaceC10495t) component).getDateController().m43707e()), C7252d0.m30333l(InterfaceC7633o.class, KTypeProjection.INSTANCE.m30425a(C7252d0.m30326e(String.class))), component.getName(), new Function1() { // from class: es.g1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21873N0(renderState, component, this, (String) obj);
                }
            });
            return;
        }
        if (component instanceof GovernmentIdNfcScanComponent) {
            GovernmentIdNfcScanComponent governmentIdNfcScanComponent = (GovernmentIdNfcScanComponent) component;
            TypedWorker typedWorker3 = new TypedWorker(C7252d0.m30332k(String.class), governmentIdNfcScanComponent.getCardAccessNumberController().mo36193a());
            String str2 = governmentIdNfcScanComponent.getName() + "UpdateCardAccessNumber";
            Function1 function3 = new Function1() { // from class: es.h1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21877P0(renderState, component, this, (String) obj);
                }
            };
            KTypeProjection.Companion companion5 = KTypeProjection.INSTANCE;
            C7641w.m31623l(context, typedWorker3, C7252d0.m30333l(InterfaceC7633o.class, companion5.m30425a(C7252d0.m30332k(String.class))), str2, function3);
            C7641w.m31623l(context, new TypedWorker(C7252d0.m30332k(String.class), governmentIdNfcScanComponent.getDocumentNumberController().mo36193a()), C7252d0.m30333l(InterfaceC7633o.class, companion5.m30425a(C7252d0.m30332k(String.class))), governmentIdNfcScanComponent.getName() + "UpdateDocumentNumber", new Function1() { // from class: es.i1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21881R0(renderState, component, this, (String) obj);
                }
            });
            C7641w.m31623l(context, new TypedWorker(C7252d0.m30326e(String.class), governmentIdNfcScanComponent.getDateOfBirthController().m43707e()), C7252d0.m30333l(InterfaceC7633o.class, companion5.m30425a(C7252d0.m30326e(String.class))), governmentIdNfcScanComponent.getName() + "UpdateDateOfBirth", new Function1() { // from class: es.j1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21885T0(renderState, component, this, (String) obj);
                }
            });
            C7641w.m31623l(context, new TypedWorker(C7252d0.m30326e(String.class), governmentIdNfcScanComponent.getExpirationDateController().m43707e()), C7252d0.m30333l(InterfaceC7633o.class, companion5.m30425a(C7252d0.m30326e(String.class))), governmentIdNfcScanComponent.getName() + "UpdateExpirationDate", new Function1() { // from class: es.b
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21889V0(renderState, component, this, (String) obj);
                }
            });
            C7641w.m31623l(context, new TypedWorker(C7252d0.m30326e(GovernmentIdNfcData.class), governmentIdNfcScanComponent.getNfcDataController().m43727a()), C7252d0.m30333l(InterfaceC7633o.class, companion5.m30425a(C7252d0.m30326e(GovernmentIdNfcData.class))), governmentIdNfcScanComponent.getName(), new Function1() { // from class: es.d
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21893X0(renderState, component, (GovernmentIdNfcData) obj);
                }
            });
            return;
        }
        if (component instanceof InputInternationalDbComponent) {
            InputInternationalDbComponent inputInternationalDbComponent = (InputInternationalDbComponent) component;
            InterfaceC3920h<List<Option>> interfaceC3920hM43738a2 = inputInternationalDbComponent.getCountryOptionsController().m43738a();
            KTypeProjection.Companion companion6 = KTypeProjection.INSTANCE;
            C7641w.m31623l(context, new TypedWorker(C7252d0.m30333l(List.class, companion6.m30425a(C7252d0.m30332k(Option.class))), interfaceC3920hM43738a2), C7252d0.m30333l(InterfaceC7633o.class, companion6.m30425a(C7252d0.m30333l(List.class, companion6.m30425a(C7252d0.m30332k(Option.class))))), inputInternationalDbComponent.getName() + ":country", new Function1() { // from class: es.e
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21903b1(renderState, component, this, (List) obj);
                }
            });
            C7641w.m31623l(context, new TypedWorker(C7252d0.m30333l(List.class, companion6.m30425a(C7252d0.m30332k(Option.class))), inputInternationalDbComponent.getIdTypeOptionsController().m43738a()), C7252d0.m30333l(InterfaceC7633o.class, companion6.m30425a(C7252d0.m30333l(List.class, companion6.m30425a(C7252d0.m30332k(Option.class))))), inputInternationalDbComponent.getName() + ":idType", new Function1() { // from class: es.f
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21909d1(renderState, component, this, (List) obj);
                }
            });
            C7641w.m31623l(context, new TypedWorker(C7252d0.m30332k(String.class), inputInternationalDbComponent.getIdValueController().mo36193a()), C7252d0.m30333l(InterfaceC7633o.class, companion6.m30425a(C7252d0.m30332k(String.class))), inputInternationalDbComponent.getName() + ":idValue", new Function1() { // from class: es.g
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21915f1(renderState, component, this, (String) obj);
                }
            });
            return;
        }
        if (component instanceof JpMyNumberNfcScanComponent) {
            JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent = (JpMyNumberNfcScanComponent) component;
            C7641w.m31623l(context, new TypedWorker(C7252d0.m30326e(AbstractC13900o.class), jpMyNumberNfcScanComponent.getScanResultController().m43730a()), C7252d0.m30333l(InterfaceC7633o.class, KTypeProjection.INSTANCE.m30425a(C7252d0.m30326e(AbstractC13900o.class))), jpMyNumberNfcScanComponent.getName() + ":scanResult", new Function1() { // from class: es.h
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21921h1(renderState, component, (AbstractC13900o) obj);
                }
            });
            return;
        }
        if (component instanceof MdocComponent) {
            MdocComponent mdocComponent = (MdocComponent) component;
            TypedWorker typedWorker4 = new TypedWorker(C7252d0.m30332k(String.class), mdocComponent.getErrorTextController().mo36193a());
            String str3 = mdocComponent.getName() + ":error";
            Function1 function4 = new Function1() { // from class: es.i
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21927j1(renderState, component, (String) obj);
                }
            };
            KTypeProjection.Companion companion7 = KTypeProjection.INSTANCE;
            C7641w.m31623l(context, typedWorker4, C7252d0.m30333l(InterfaceC7633o.class, companion7.m30425a(C7252d0.m30332k(String.class))), str3, function4);
            C7641w.m31623l(context, new TypedWorker(C7252d0.m30332k(String.class), mdocComponent.getMdocDataController().mo36193a()), C7252d0.m30333l(InterfaceC7633o.class, companion7.m30425a(C7252d0.m30332k(String.class))), mdocComponent.getName() + ":data", new Function1() { // from class: es.j
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21931l1(renderState, component, (String) obj);
                }
            });
            return;
        }
        if (component instanceof PhoneNumberSnaComponent) {
            PhoneNumberSnaComponent phoneNumberSnaComponent = (PhoneNumberSnaComponent) component;
            PhoneNumberSna.Attributes attributes3 = phoneNumberSnaComponent.getConfig().getAttributes();
            C7641w.m31623l(context, this.silentNetworkAuthWorker.m36904a(this.applicationContext, new SilentNetworkAuthConfig((attributes3 == null || (checkUrl = attributes3.getCheckUrl()) == null) ? BuildConfig.FLAVOR : checkUrl, 0, 0L, 6, null), attributes3 != null ? attributes3.getTimeoutSeconds() : 10), C7252d0.m30332k(C9019b.class), phoneNumberSnaComponent.getName(), new Function1() { // from class: es.k
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21936n1(component, renderState, (InterfaceC9021d.b) obj);
                }
            });
            return;
        }
        if (component instanceof InputFileUploadComponent) {
            InputFileUploadComponent inputFileUploadComponent = (InputFileUploadComponent) component;
            C7641w.m31623l(context, new TypedWorker(C7252d0.m30332k(Unit.class), inputFileUploadComponent.getFileUploadController().m41734a()), C7252d0.m30333l(InterfaceC7633o.class, KTypeProjection.INSTANCE.m30425a(C7252d0.m30332k(Unit.class))), inputFileUploadComponent.getName() + "_pick_request", new Function1() { // from class: es.m
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4551k1.m21942p1(renderState, component, (Unit) obj);
                }
            });
            if (Intrinsics.m30301c(renderState.getFilePickComponentName(), inputFileUploadComponent.getName())) {
                UiComponentConfig uiComponentConfigM21971k0 = m21971k0(renderProps.getComponents(), inputFileUploadComponent.getName());
                InputFileUpload inputFileUpload = uiComponentConfigM21971k0 instanceof InputFileUpload ? (InputFileUpload) uiComponentConfigM21971k0 : null;
                int iIntValue = 1;
                if (inputFileUpload == null || (attributes2 = inputFileUpload.getAttributes()) == null || (allowedFileTypes = attributes2.getAllowedFileTypes()) == null || (strArr = (String[]) allowedFileTypes.toArray(new String[0])) == null) {
                    strArr = new String[]{"*/*"};
                }
                if (inputFileUpload != null && (attributes = inputFileUpload.getAttributes()) != null && (fileUploadLimit = attributes.getFileUploadLimit()) != null) {
                    iIntValue = fileUploadLimit.intValue();
                }
                C7641w.m31623l(context, this.fileSelectWorkerFactory.m21981b(inputFileUploadComponent.getName() + "_" + renderState.getFilePickRequestId(), strArr, iIntValue), C7252d0.m30332k(C4554k4.class), BuildConfig.FLAVOR, new Function1() { // from class: es.n
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C4551k1.m21948r1(component, renderState, (C4554k4.b) obj);
                    }
                });
            }
        }
    }
}
