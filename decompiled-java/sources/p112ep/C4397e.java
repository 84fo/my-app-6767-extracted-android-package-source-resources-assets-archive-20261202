package p112ep;

import android.content.Context;
import android.os.Parcelable;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.governmentid.network.AutoClassifyWorker;
import com.withpersona.sdk2.inquiry.network.core.ErrorResponse;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import com.withpersona.sdk2.inquiry.tracking.model.GovIdCaptureButtonType;
import com.withpersona.sdk2.inquiry.tracking.model.GovernmentIdButtonEventData;
import java.util.ArrayList;
import java.util.List;
import ls.C7686g;
import ls.InterfaceC7687h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p081dp.GovernmentIdRequestArguments;
import p137fq.C5415y1;
import p137fq.EnumC5381n0;
import p201ip.C6636l;
import p201ip.EnumC6648x;
import p509vo.AbstractC12187i3;
import p509vo.AbstractC12189j0;
import p509vo.C12152b3;
import p509vo.C12161d2;
import p509vo.EnabledIdClass;
import p509vo.EnumC12153c;
import p509vo.EnumC12182h3;
import p509vo.EnumC12183i;
import p509vo.Frame;
import p509vo.IdConfig;
import p509vo.IdConfigForCountry;
import p509vo.InterfaceC12168f;
import p509vo.InterfaceC12208n;
import p571xq.C12928g;
import p628zn.EnumC13875a;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import sn.AbstractC11037k;
import sn.C11009a1;
import sn.C11023f0;
import sn.C11036j1;
import sn.C11049p0;
import sn.C11057t0;
import sn.C11060v;
import sn.C11061v0;
import sn.C11069z0;

/* JADX INFO: renamed from: ep.e */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\n\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\u000e\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a;\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001aO\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u001a\u0010\u001b\u001aM\u0010%\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00112\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001d2\u0006\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b%\u0010&\u001a\u008b\u0001\u00105\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00012\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,2\b\b\u0002\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u001d2\b\b\u0002\u00101\u001a\u0002002\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u00104\u001a\u0004\u0018\u000102H\u0000¢\u0006\u0004\b5\u00106\u001aG\u0010:\u001a\u0012\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\b0\u0006j\u0002`9*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u00107\u001a\u00020\f2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0000¢\u0006\u0004\b:\u0010;\u001a5\u0010?\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020<2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010>\u001a\u00020\fH\u0000¢\u0006\u0004\b?\u0010@\u001a-\u0010E\u001a\u000202*\u00020A2\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u0002022\b\u00104\u001a\u0004\u0018\u000102H\u0000¢\u0006\u0004\bE\u0010F\u001a-\u0010G\u001a\u000202*\u00020A2\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u0002022\b\u00104\u001a\u0004\u0018\u000102H\u0000¢\u0006\u0004\bG\u0010F\u001a-\u0010H\u001a\u000202*\u00020A2\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u0002022\b\u00104\u001a\u0004\u0018\u000102H\u0000¢\u0006\u0004\bH\u0010F\u001a-\u0010I\u001a\u000202*\u00020A2\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u0002022\b\u00104\u001a\u0004\u0018\u000102H\u0000¢\u0006\u0004\bI\u0010F\u001a\u001b\u0010J\u001a\u000202*\u00020A2\u0006\u0010C\u001a\u00020BH\u0000¢\u0006\u0004\bJ\u0010K\u001a\u001b\u0010L\u001a\u000202*\u00020A2\u0006\u0010C\u001a\u00020BH\u0000¢\u0006\u0004\bL\u0010K\u001a\u0019\u0010N\u001a\b\u0012\u0004\u0012\u00020M0\u001d*\u00020\u0002H\u0000¢\u0006\u0004\bN\u0010O¨\u0006P"}, m29992d2 = {"Lls/g;", "Lvo/j0;", "Lvo/d2$a;", "props", "Lip/l;", "videoCaptureHelper", "Lkotlin/Function1;", "Lvo/d2$b;", BuildConfig.FLAVOR, "onOutput", "p", "(Lls/g;Lvo/d2$a;Lip/l;Lkotlin/jvm/functions/Function1;)V", BuildConfig.FLAVOR, "addCurrentState", "e", "(Lls/g;Z)Lvo/j0;", "renderProps", "Lvo/j0$j;", "renderState", "context", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "u", "(Lvo/d2$a;Lvo/j0$j;Lls/g;Lip/l;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;)V", "Lcom/withpersona/sdk2/inquiry/governmentid/network/AutoClassifyWorker$b;", "autoClassifyWorkerFactory", "v", "(Lvo/d2$a;Lvo/j0$j;Lls/g;Lip/l;Lcom/withpersona/sdk2/inquiry/governmentid/network/AutoClassifyWorker$b;Lkotlin/jvm/functions/Function1;)V", "state", BuildConfig.FLAVOR, "Lvo/m;", "captureFrames", "Lvo/f3;", "idConfigsForCountry", "Lvo/c;", "errorType", "backState", "d", "(Lvo/d2$a;Lvo/j0$j;Ljava/util/List;Ljava/util/List;Lvo/c;Lvo/j0;)Lvo/j0;", "workflowContext", "Lvo/n;", "acceptedId", "Lvo/d3;", "id", "Lsn/v;", "cameraProperties", "Lvo/i3;", "parts", BuildConfig.FLAVOR, "currentPartIndex", BuildConfig.FLAVOR, "webRtcObjectId", "countryCode", "r", "(Lvo/j0;Lls/g;Lvo/d2$a;Lvo/n;Lvo/d3;Lip/l;Lsn/v;ZLjava/util/List;ILjava/lang/String;Ljava/lang/String;)V", "inRecoverableState", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/governmentid/CameraErrorHandler;", "f", "(Lls/g;ZLkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "Landroid/content/Context;", "renderContext", "useVideoCapture", "q", "(Landroid/content/Context;Lls/g;Lvo/d2$a;Z)V", "Lvo/d2$a$b;", "Lvo/d3$e;", "side", "selectedId", "j", "(Lvo/d2$a$b;Lvo/d3$e;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "i", "l", "k", "o", "(Lvo/d2$a$b;Lvo/d3$e;)Ljava/lang/String;", "n", "Lvo/l;", "m", "(Lvo/d2$a;)Ljava/util/List;", "government-id_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4397e {
    /* JADX INFO: renamed from: d */
    public static final AbstractC12189j0 m21380d(C12161d2.a aVar, AbstractC12189j0.j jVar, List<Frame> list, List<IdConfigForCountry> list2, EnumC12153c enumC12153c, AbstractC12189j0 abstractC12189j0) {
        String countryCode;
        String str;
        if (aVar.getDesignVersion() != EnumC12183i.K0000) {
            return new AbstractC12189j0.AutoClassificationError(jVar.getCurrentPart(), jVar.mo47209D(), jVar.mo47208C(), jVar.getPartIndex(), abstractC12189j0, jVar.getCountryCode(), list, jVar.getCameraProperties(), list2, null, null, enumC12153c, 1536, null);
        }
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

    @Nullable
    /* JADX INFO: renamed from: e */
    public static final AbstractC12189j0 m21381e(@NotNull C7686g<AbstractC12189j0> c7686g, boolean z10) {
        Intrinsics.checkNotNullParameter(c7686g, "<this>");
        if (z10) {
            return (AbstractC12189j0) c7686g.m31756i();
        }
        AbstractC12189j0 abstractC12189j0 = (AbstractC12189j0) c7686g.m31756i();
        if (abstractC12189j0 != null) {
            return abstractC12189j0.getBackState();
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static final Function1<Throwable, Unit> m21382f(@NotNull final C7686g<AbstractC12189j0> c7686g, final boolean z10, @NotNull final Function1<? super C12161d2.b, Unit> onOutput) {
        Intrinsics.checkNotNullParameter(c7686g, "<this>");
        Intrinsics.checkNotNullParameter(onOutput, "onOutput");
        return new Function1() { // from class: ep.d
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4397e.m21384h(onOutput, z10, c7686g, (Throwable) obj);
            }
        };
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Function1 m21383g(C7686g c7686g, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return m21382f(c7686g, z10, function1);
    }

    /* JADX INFO: renamed from: h */
    public static final Unit m21384h(Function1 function1, boolean z10, C7686g c7686g, Throwable cameraError) {
        Intrinsics.checkNotNullParameter(cameraError, "cameraError");
        if (!(cameraError instanceof AbstractC11037k)) {
            function1.invoke(new C12161d2.b.c(new InternalErrorInfo.CameraErrorInfo("Unexpected camera error with type " + cameraError.getClass().getCanonicalName())));
            return Unit.f28062a;
        }
        AbstractC11037k abstractC11037k = (AbstractC11037k) cameraError;
        if (!(abstractC11037k instanceof C11057t0)) {
            if (abstractC11037k instanceof C11061v0) {
                function1.invoke(new C12161d2.b.c(new InternalErrorInfo.CameraErrorInfo("Unable to find a camera that satisfies the requirements for the selfie flow.")));
            } else if (abstractC11037k instanceof C11049p0) {
                function1.invoke(new C12161d2.b.c(new InternalErrorInfo.CameraErrorInfo("Audio recording permission is required but was not granted.")));
            } else {
                if (abstractC11037k instanceof C11009a1) {
                    if (z10) {
                        AbstractC12189j0 abstractC12189j0 = (AbstractC12189j0) c7686g.m31756i();
                        if (abstractC12189j0 != null) {
                            abstractC12189j0.mo47212v();
                        }
                        AbstractC12189j0 abstractC12189j1 = (AbstractC12189j0) c7686g.m31756i();
                        c7686g.m31762p(new AbstractC12189j0.RestartStep(null, null, null, null, 0, abstractC12189j1 != null ? abstractC12189j1.getCountryCode() : null, null, null, 223, null));
                    } else {
                        function1.invoke(new C12161d2.b.c(new InternalErrorInfo.CameraErrorInfo("Recording too long.")));
                    }
                } else if (abstractC11037k instanceof C11069z0) {
                    if (z10) {
                        AbstractC12189j0 abstractC12189j2 = (AbstractC12189j0) c7686g.m31756i();
                        if (abstractC12189j2 != null) {
                            abstractC12189j2.mo47212v();
                        }
                        if (!((C11069z0) cameraError).getIsClosedDueToBadCameraConfiguration()) {
                            AbstractC12189j0 abstractC12189j3 = (AbstractC12189j0) c7686g.m31756i();
                            c7686g.m31762p(new AbstractC12189j0.RestartStep(null, null, null, null, 0, abstractC12189j3 != null ? abstractC12189j3.getCountryCode() : null, null, null, 223, null));
                        }
                    } else {
                        function1.invoke(new C12161d2.b.c(new InternalErrorInfo.CameraErrorInfo("Recording interrupted.")));
                    }
                } else if (abstractC11037k instanceof C11023f0) {
                    function1.invoke(new C12161d2.b.c(new InternalErrorInfo.CameraErrorInfo("Unable to save video capture to device.")));
                } else {
                    if (!(abstractC11037k instanceof C11036j1)) {
                        throw new C13944l();
                    }
                    function1.invoke(new C12161d2.b.c(new InternalErrorInfo.CameraErrorInfo("Unsupported device.")));
                }
            }
        }
        return Unit.f28062a;
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public static final String m21385i(@NotNull C12161d2.a.Strings bVar, @NotNull IdConfig.e side, @NotNull String selectedId, @Nullable String str) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(selectedId, "selectedId");
        String strM47323a = bVar.getChooseCaptureMethodBody().m47323a(str, selectedId, side);
        return strM47323a == null ? BuildConfig.FLAVOR : strM47323a;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public static final String m21386j(@NotNull C12161d2.a.Strings bVar, @NotNull IdConfig.e side, @NotNull String selectedId, @Nullable String str) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(selectedId, "selectedId");
        String strM47323a = bVar.getChooseCaptureMethodTitle().m47323a(str, selectedId, side);
        return strM47323a == null ? BuildConfig.FLAVOR : strM47323a;
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public static final String m21387k(@NotNull C12161d2.a.Strings bVar, @NotNull IdConfig.e side, @NotNull String selectedId, @Nullable String str) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(selectedId, "selectedId");
        String strM47323a = bVar.getConfirmCapture().m47323a(str, selectedId, side);
        return strM47323a == null ? BuildConfig.FLAVOR : strM47323a;
    }

    @NotNull
    /* JADX INFO: renamed from: l */
    public static final String m21388l(@NotNull C12161d2.a.Strings bVar, @NotNull IdConfig.e side, @NotNull String selectedId, @Nullable String str) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(selectedId, "selectedId");
        String strM47323a = bVar.getConfirmCaptureTitle().m47323a(str, selectedId, side);
        return strM47323a == null ? BuildConfig.FLAVOR : strM47323a;
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public static final List<EnabledIdClass> m21389m(@NotNull C12161d2.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        List<IdConfig> listM47035o = aVar.m47035o();
        ArrayList arrayList = new ArrayList(C7222q.m30228u(listM47035o, 10));
        for (IdConfig idConfig : listM47035o) {
            EnumC12182h3 icon = idConfig.getIcon();
            String idClassKey = aVar.getStrings().m47072V().get(idConfig.getIdClassKey());
            if (idClassKey == null) {
                idClassKey = idConfig.getIdClassKey();
            }
            arrayList.add(new EnabledIdClass(icon, idConfig, idClassKey));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public static final String m21390n(@NotNull C12161d2.a.Strings bVar, @NotNull IdConfig.e side) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(side, "side");
        String str = bVar.m47108w0().get(side);
        return str == null ? BuildConfig.FLAVOR : str;
    }

    @NotNull
    /* JADX INFO: renamed from: o */
    public static final String m21391o(@NotNull C12161d2.a.Strings bVar, @NotNull IdConfig.e side) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(side, "side");
        String str = bVar.m47050B0().get(side);
        return str == null ? BuildConfig.FLAVOR : str;
    }

    /* JADX INFO: renamed from: p */
    public static final void m21392p(@NotNull C7686g<AbstractC12189j0> c7686g, @NotNull C12161d2.a props, @Nullable C6636l c6636l, @NotNull Function1<? super C12161d2.b, Unit> onOutput) {
        Intrinsics.checkNotNullParameter(c7686g, "<this>");
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(onOutput, "onOutput");
        AbstractC12189j0 abstractC12189j0 = (AbstractC12189j0) c7686g.m31756i();
        AbstractC12189j0 backState = abstractC12189j0 != null ? abstractC12189j0.getBackState() : null;
        if (c6636l != null) {
            c6636l.m28059a();
        }
        if (backState != null) {
            backState.m47210F(true);
            c7686g.m31762p(backState);
        } else if (props.getBackStepEnabled()) {
            onOutput.invoke(C12161d2.b.a.f44461a);
        } else {
            onOutput.invoke(C12161d2.b.C14250b.f44462a);
        }
    }

    /* JADX INFO: renamed from: q */
    public static final void m21393q(@NotNull Context context, @NotNull C7686g<AbstractC12189j0> renderContext, @NotNull C12161d2.a renderProps, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(renderContext, "renderContext");
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        EnumC5381n0 enumC5381n0 = EnumC5381n0.Camera;
        List listM30220p = C7220p.m30220p(enumC5381n0);
        if (z10 && C12928g.m49501f(context)) {
            listM30220p.add(EnumC5381n0.RecordAudio);
        }
        List<EnumC5381n0> listM24787a = C5415y1.m24787a(context, listM30220p);
        if (listM24787a.isEmpty()) {
            return;
        }
        AbstractC12189j0 abstractC12189j0 = (AbstractC12189j0) renderContext.m31756i();
        if (abstractC12189j0 instanceof AbstractC12189j0.WaitForAutocapture) {
            renderContext.m31762p(AbstractC12189j0.WaitForAutocapture.m47304L((AbstractC12189j0.WaitForAutocapture) abstractC12189j0, null, null, null, null, null, 0, null, null, null, null, listM24787a.contains(enumC5381n0), listM24787a.contains(EnumC5381n0.RecordAudio), null, null, null, 29695, null));
        } else if (abstractC12189j0 != null) {
            abstractC12189j0.mo47212v();
            renderContext.m31762p(new AbstractC12189j0.RestartStep(null, null, null, null, 0, abstractC12189j0.getCountryCode(), null, null, 223, null));
        }
    }

    /* JADX INFO: renamed from: r */
    public static final void m21394r(@NotNull AbstractC12189j0 renderState, @NotNull final C7686g<AbstractC12189j0> workflowContext, @NotNull C12161d2.a renderProps, @Nullable InterfaceC12208n interfaceC12208n, @NotNull IdConfig id2, @NotNull final C6636l videoCaptureHelper, @NotNull C11060v cameraProperties, boolean z10, @NotNull List<? extends AbstractC12187i3> parts, int i10, @Nullable String str, @Nullable String str2) {
        Parcelable submit;
        int i11 = i10;
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(workflowContext, "workflowContext");
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(videoCaptureHelper, "videoCaptureHelper");
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        Intrinsics.checkNotNullParameter(parts, "parts");
        EnumC13875a enumC13875aM28063e = videoCaptureHelper.m28063e(renderProps);
        AbstractC12189j0 abstractC12189j0 = (AbstractC12189j0) workflowContext.m31756i();
        if (abstractC12189j0 != null && abstractC12189j0.getClass() == renderState.getClass()) {
            List<InterfaceC12208n> listX0 = interfaceC12208n != null ? CollectionsKt.m30053x0(abstractC12189j0.mo47209D(), interfaceC12208n) : abstractC12189j0.mo47209D();
            if (i11 != parts.size()) {
                i11++;
            }
            AbstractC12187i3 abstractC12187i3 = (AbstractC12187i3) CollectionsKt.m30035f0(parts, i11);
            if (!(abstractC12187i3 instanceof AbstractC12187i3.SideIdPart)) {
                List<InterfaceC12208n> list = listX0;
                int i12 = i11;
                if (abstractC12187i3 != null) {
                    throw new C13944l();
                }
                if (enumC13875aM28063e != EnumC13875a.Stream || (abstractC12189j0 instanceof AbstractC12189j0.f) || (abstractC12189j0 instanceof AbstractC12189j0.ReviewSelectedImage)) {
                    submit = (enumC13875aM28063e != EnumC13875a.Upload || (abstractC12189j0 instanceof AbstractC12189j0.FinalizeLocalVideoCapture) || (abstractC12189j0 instanceof AbstractC12189j0.ReviewSelectedImage)) ? new AbstractC12189j0.Submit(id2, list, null, parts, i12, m21381e(workflowContext, z10), str2, new GovernmentIdRequestArguments(list, renderProps.getFieldKeyDocument(), renderProps.getFieldKeyIdClass()), str, cameraProperties, false, 1028, null) : new AbstractC12189j0.FinalizeLocalVideoCapture(id2, list, (AbstractC12187i3) CollectionsKt.m30044o0(parts), parts, i12, m21381e(workflowContext, z10), str2, new GovernmentIdRequestArguments(list, renderProps.getFieldKeyDocument(), renderProps.getFieldKeyIdClass()), 0L, false, 768, null);
                } else {
                    submit = new AbstractC12189j0.f((AbstractC12187i3) CollectionsKt.m30044o0(parts), list, parts, i12, m21381e(workflowContext, z10), str2, id2, cameraProperties);
                }
            } else if (!renderProps.m47041u() || videoCaptureHelper.m28061c(renderProps)) {
                int i13 = i11;
                AbstractC12187i3.SideIdPart sideIdPart = (AbstractC12187i3.SideIdPart) abstractC12187i3;
                submit = new AbstractC12189j0.WaitForAutocapture(sideIdPart, listX0, new InterfaceC12168f.IdCaptureConfig(id2), C12152b3.m46858O(renderProps, sideIdPart.getSide()), parts, i13, m21381e(workflowContext, z10), videoCaptureHelper.m28062d() ? EnumC6648x.Connected : EnumC6648x.Disconnected, renderProps.getVideoCaptureConfig().getWebRtcJwt(), null, false, false, str2, null, new Function0() { // from class: ep.b
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C4397e.m21396t(workflowContext, videoCaptureHelper);
                    }
                }, 11776, null);
            } else {
                submit = new AbstractC12189j0.ChooseCaptureMethod((AbstractC12187i3.SideIdPart) abstractC12187i3, listX0, parts, i11, str2, new InterfaceC12168f.IdCaptureConfig(id2), false, m21381e(workflowContext, z10), null, 320, null);
            }
            workflowContext.m31762p(submit);
        }
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m21395s(AbstractC12189j0 abstractC12189j0, C7686g c7686g, C12161d2.a aVar, InterfaceC12208n interfaceC12208n, IdConfig idConfig, C6636l c6636l, C11060v c11060v, boolean z10, List list, int i10, String str, String str2, int i11, Object obj) {
        m21394r(abstractC12189j0, c7686g, aVar, interfaceC12208n, idConfig, c6636l, c11060v, (i11 & Barcode.FORMAT_ITF) != 0 ? true : z10, (i11 & Barcode.FORMAT_QR_CODE) != 0 ? abstractC12189j0.mo47208C() : list, (i11 & Barcode.FORMAT_UPC_A) != 0 ? abstractC12189j0.getPartIndex() : i10, (i11 & Barcode.FORMAT_UPC_E) != 0 ? null : str, (i11 & Barcode.FORMAT_PDF417) != 0 ? abstractC12189j0.getCountryCode() : str2);
    }

    /* JADX INFO: renamed from: t */
    public static final Unit m21396t(C7686g c7686g, C6636l c6636l) {
        InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
        AbstractC12189j0.WaitForAutocapture waitForAutocapture = interfaceC7687hM31756i instanceof AbstractC12189j0.WaitForAutocapture ? (AbstractC12189j0.WaitForAutocapture) interfaceC7687hM31756i : null;
        if (waitForAutocapture != null) {
            c7686g.m31762p(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture, null, null, null, null, null, 0, null, c6636l.m28062d() ? EnumC6648x.Connected : EnumC6648x.Disconnected, null, null, false, false, null, null, null, 32639, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: u */
    public static final void m21397u(@NotNull C12161d2.a renderProps, @NotNull AbstractC12189j0.j renderState, @NotNull C7686g<AbstractC12189j0> context, @NotNull C6636l videoCaptureHelper, @NotNull TrackingEventsLogger trackingEventsLogger) {
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoCaptureHelper, "videoCaptureHelper");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        TrackingEventsLogger.logGovernmentIdButtonClickEvent$default(trackingEventsLogger, new GovernmentIdButtonEventData(GovIdCaptureButtonType.CONTINUE, null, 2, null), false, 2, null);
        InterfaceC12168f captureConfig = renderState.getCaptureConfig();
        if (!(captureConfig instanceof InterfaceC12168f.AutoClassifyConfig)) {
            if (!(captureConfig instanceof InterfaceC12168f.IdCaptureConfig)) {
                throw new C13944l();
            }
            m21395s(renderState, context, renderProps, renderState.getIdForReview(), ((InterfaceC12168f.IdCaptureConfig) captureConfig).getId(), videoCaptureHelper, renderState.getCameraProperties(), false, null, 0, null, null, 3968, null);
        } else {
            InterfaceC7687h interfaceC7687hM31756i = context.m31756i();
            AbstractC12189j0.j jVar = interfaceC7687hM31756i instanceof AbstractC12189j0.j ? (AbstractC12189j0.j) interfaceC7687hM31756i : null;
            if (jVar == null) {
                return;
            }
            context.m31762p(jVar.mo47275L(true));
        }
    }

    /* JADX INFO: renamed from: v */
    public static final void m21398v(@NotNull final C12161d2.a renderProps, @NotNull final AbstractC12189j0.j renderState, @NotNull final C7686g<AbstractC12189j0> context, @NotNull final C6636l videoCaptureHelper, @NotNull AutoClassifyWorker.C3220b autoClassifyWorkerFactory, @NotNull final Function1<? super C12161d2.b, Unit> onOutput) {
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoCaptureHelper, "videoCaptureHelper");
        Intrinsics.checkNotNullParameter(autoClassifyWorkerFactory, "autoClassifyWorkerFactory");
        Intrinsics.checkNotNullParameter(onOutput, "onOutput");
        context.m31760n(autoClassifyWorkerFactory.m16788a(renderProps.getSessionToken(), renderProps.getInquiryId(), renderProps.getFromStep(), renderProps.getFromComponent(), renderState.getIdForReview(), new AutoClassifyWorker.SupplementaryData(), renderProps.getManualCaptureButtonDelayMs(), renderProps.getAutoClassificationConfig().getExtractTextFromImage()), new Function1() { // from class: ep.c
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4397e.m21399w(context, onOutput, renderProps, renderState, videoCaptureHelper, (AutoClassifyWorker.InterfaceC3221c) obj);
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public static final Unit m21399w(C7686g c7686g, Function1 function1, C12161d2.a aVar, AbstractC12189j0.j jVar, C6636l c6636l, AutoClassifyWorker.InterfaceC3221c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AutoClassifyWorker.InterfaceC3221c.a) {
            InternalErrorInfo cause = ((AutoClassifyWorker.InterfaceC3221c.a) it).getCause();
            AbstractC12189j0 abstractC12189j0 = (AbstractC12189j0) c7686g.m31756i();
            AbstractC12189j0 backState = abstractC12189j0 != null ? abstractC12189j0.getBackState() : null;
            InternalErrorInfo.NetworkErrorInfo networkErrorInfo = cause instanceof InternalErrorInfo.NetworkErrorInfo ? (InternalErrorInfo.NetworkErrorInfo) cause : null;
            if (((networkErrorInfo != null ? networkErrorInfo.getResponseError() : null) instanceof ErrorResponse.Error.InconsistentTransitionError) || networkErrorInfo == null || networkErrorInfo.getCode() != 422 || backState == null) {
                function1.invoke(new C12161d2.b.c(cause));
            } else {
                c7686g.m31762p(backState);
            }
        } else {
            if (!(it instanceof AutoClassifyWorker.InterfaceC3221c.b)) {
                throw new C13944l();
            }
            AutoClassifyWorker.InterfaceC3219a autoClassificationResult = ((AutoClassifyWorker.InterfaceC3221c.b) it).getAutoClassificationResult();
            if (autoClassificationResult instanceof AutoClassifyWorker.InterfaceC3219a.a) {
                InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
                AbstractC12189j0.j jVar2 = interfaceC7687hM31756i instanceof AbstractC12189j0.j ? (AbstractC12189j0.j) interfaceC7687hM31756i : null;
                if (jVar2 == null) {
                    return Unit.f28062a;
                }
                c7686g.m31762p(jVar2.mo47275L(false));
                AutoClassifyWorker.InterfaceC3219a.a aVar2 = (AutoClassifyWorker.InterfaceC3219a.a) autoClassificationResult;
                m21395s(jVar2, c7686g, aVar, jVar.getIdForReview(), aVar2.getIdConfig(), c6636l, jVar.getCameraProperties(), false, aVar2.getIdConfig().m47123f(), 0, null, null, 3200, null);
            } else if (autoClassificationResult instanceof AutoClassifyWorker.InterfaceC3219a.b) {
                InterfaceC7687h interfaceC7687hM31756i2 = c7686g.m31756i();
                AbstractC12189j0.j jVar3 = interfaceC7687hM31756i2 instanceof AbstractC12189j0.j ? (AbstractC12189j0.j) interfaceC7687hM31756i2 : null;
                if (jVar3 == null) {
                    return Unit.f28062a;
                }
                c7686g.m31762p(m21380d(aVar, jVar3, jVar.getIdForReview().mo47337j3(), ((AutoClassifyWorker.InterfaceC3219a.b) autoClassificationResult).m16786a(), EnumC12153c.IdTypeRejected, m21381e(c7686g, false)));
            } else {
                if (!(autoClassificationResult instanceof AutoClassifyWorker.InterfaceC3219a.c)) {
                    throw new C13944l();
                }
                InterfaceC7687h interfaceC7687hM31756i3 = c7686g.m31756i();
                AbstractC12189j0.j jVar4 = interfaceC7687hM31756i3 instanceof AbstractC12189j0.j ? (AbstractC12189j0.j) interfaceC7687hM31756i3 : null;
                if (jVar4 == null) {
                    return Unit.f28062a;
                }
                c7686g.m31762p(m21380d(aVar, jVar4, jVar.getIdForReview().mo47337j3(), ((AutoClassifyWorker.InterfaceC3219a.c) autoClassificationResult).m16787a(), EnumC12153c.UnableToClassify, m21381e(c7686g, false)));
            }
        }
        return Unit.f28062a;
    }
}
