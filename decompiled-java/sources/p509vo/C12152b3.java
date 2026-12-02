package p509vo;

import android.content.Context;
import android.os.Parcelable;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.tracking.model.GovIdCaptureSide;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p057cp.C3434e;
import p057cp.C3435f;
import p057cp.InterfaceC3433d;
import p058cq.C3438c;
import p081dp.GovernmentIdRequestArguments;
import p137fq.C5382n1;
import p137fq.C5415y1;
import p137fq.EnumC5381n0;
import p137fq.EnumC5397s1;
import p201ip.C6636l;
import p201ip.EnumC6648x;
import p226jq.C6910g;
import p277ln.AbstractC7629k;
import p277ln.AbstractC7636r;
import p277ln.C7619b0;
import p571xq.C12928g;
import p628zn.EnumC13875a;
import p629zo.BottomSheetCaptureTipsViewModel;
import p629zo.InterfaceC13884i;
import p629zo.StaticCaptureTipsViewModel;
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

/* JADX INFO: renamed from: vo.b3 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a=\u0010\n\u001a\u00020\t*\"0\u0000R\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0002j\u0002`\u00012\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a3\u0010\f\u001a\u00020\t*\"0\u0000R\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0002j\u0002`\u0001H\u0000¢\u0006\u0004\b\f\u0010\r\u001ag\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0016*\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2&\u0010\u0010\u001a\"0\u0000R\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0002j\u0002`\u00012\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001ae\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0016*\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2&\u0010\u0010\u001a\"0\u0000R\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0002j\u0002`\u00012\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u0018\u001aM\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\t0\u001bj\u0002`\u001d*\"0\u0000R\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0002j\u0002`\u00012\b\b\u0002\u0010\u001a\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a1\u0010#\u001a\u0004\u0018\u00010\u0004*\u00140 R\u0010\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0002\b\u00030!2\b\b\u0002\u0010\"\u001a\u00020\u0012H\u0000¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010(\u001a\u00020'2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b(\u0010)\u001a¥\u0001\u00109\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u00042&\u0010\u0010\u001a\"0\u0000R\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0002j\u0002`\u00012\u0006\u0010\u0011\u001a\u00020\u00032\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010.\u001a\u00020-2\u0006\u0010\b\u001a\u00020\u00072\u0006\u00100\u001a\u00020/2\b\b\u0002\u0010\"\u001a\u00020\u00122\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u000202012\b\b\u0002\u00105\u001a\u0002042\n\b\u0002\u00107\u001a\u0004\u0018\u0001062\n\b\u0002\u00108\u001a\u0004\u0018\u000106H\u0000¢\u0006\u0004\b9\u0010:\u001aO\u0010<\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2&\u0010\u0010\u001a\"0\u0000R\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0002j\u0002`\u00012\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u0012H\u0000¢\u0006\u0004\b<\u0010=\u001a\u0013\u0010?\u001a\u00020>*\u00020%H\u0000¢\u0006\u0004\b?\u0010@\u001a\u0013\u0010B\u001a\u00020A*\u00020%H\u0000¢\u0006\u0004\bB\u0010C\u001a5\u0010H\u001a\u000206*\u00020D2\u0006\u0010E\u001a\u00020%2\u0006\u0010F\u001a\u0002062\b\u00108\u001a\u0004\u0018\u0001062\u0006\u0010G\u001a\u00020\u0012H\u0000¢\u0006\u0004\bH\u0010I\u001a-\u0010J\u001a\u000206*\u00020D2\u0006\u0010E\u001a\u00020%2\u0006\u0010F\u001a\u0002062\b\u00108\u001a\u0004\u0018\u000106H\u0000¢\u0006\u0004\bJ\u0010K\u001a-\u0010L\u001a\u000206*\u00020D2\u0006\u0010E\u001a\u00020%2\u0006\u0010F\u001a\u0002062\b\u00108\u001a\u0004\u0018\u000106H\u0000¢\u0006\u0004\bL\u0010K\u001a-\u0010M\u001a\u000206*\u00020D2\u0006\u0010E\u001a\u00020%2\u0006\u0010F\u001a\u0002062\b\u00108\u001a\u0004\u0018\u000106H\u0000¢\u0006\u0004\bM\u0010K\u001a\u001f\u0010P\u001a\u0004\u0018\u000106*\u00020D2\b\u0010O\u001a\u0004\u0018\u00010NH\u0000¢\u0006\u0004\bP\u0010Q\u001a\u001d\u0010S\u001a\u0004\u0018\u00010R*\u00020\u00032\u0006\u0010E\u001a\u00020%H\u0000¢\u0006\u0004\bS\u0010T\u001a\u0019\u0010V\u001a\b\u0012\u0004\u0012\u00020U01*\u00020\u0003H\u0000¢\u0006\u0004\bV\u0010W\u001aG\u0010Y\u001a\u00020\t2&\u0010\u000f\u001a\"0\u0000R\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0002j\u0002`\u00012\u0006\u0010X\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\bY\u0010Z\"\u001a\u0010]\u001a\u0004\u0018\u00010%*\u0002028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\¨\u0006^"}, m29992d2 = {"Lln/k$a;", "Lcom/withpersona/sdk2/inquiry/governmentid/RenderContext;", "Lln/k;", "Lvo/d2$a;", "Lvo/j0;", "Lvo/d2$b;", BuildConfig.FLAVOR, "Lip/l;", "videoCaptureHelper", BuildConfig.FLAVOR, "S", "(Lln/k$a;Lip/l;)V", "v", "(Lln/k$a;)V", "Landroid/content/Context;", "context", "renderContext", "renderProps", BuildConfig.FLAVOR, "checkPermissions", "Lfq/n1;", "permissionRequestWorkflow", "Lcq/c;", "j0", "(Ljava/lang/Object;Landroid/content/Context;Lln/k$a;Lvo/d2$a;ZLfq/n1;)Lcq/c;", "f0", "inRecoverableState", "Lkotlin/Function1;", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/governmentid/CameraErrorHandler;", "z", "(Lln/k$a;Z)Lkotlin/jvm/functions/Function1;", "Lln/r$c;", "Lln/r;", "addCurrentState", "x", "(Lln/r$c;Z)Lvo/j0;", "Lvo/d3$e;", "currentSide", "Lvo/y3$b$a;", "O", "(Lvo/d2$a;Lvo/d3$e;)Lvo/y3$b$a;", "renderState", "Lvo/n;", "acceptedId", "Lvo/d3;", "id", "Lsn/v;", "cameraProperties", BuildConfig.FLAVOR, "Lvo/i3;", "parts", BuildConfig.FLAVOR, "currentPartIndex", BuildConfig.FLAVOR, "webRtcObjectId", "countryCode", "W", "(Lvo/j0;Lln/k$a;Lvo/d2$a;Lvo/n;Lvo/d3;Lip/l;Lsn/v;ZLjava/util/List;ILjava/lang/String;Ljava/lang/String;)V", "useVideoCapture", "U", "(Landroid/content/Context;Lln/k$a;Lvo/d2$a;Z)V", "Lvo/n$d;", "e0", "(Lvo/d3$e;)Lvo/n$d;", "Lcom/withpersona/sdk2/inquiry/tracking/model/GovIdCaptureSide;", "d0", "(Lvo/d3$e;)Lcom/withpersona/sdk2/inquiry/tracking/model/GovIdCaptureSide;", "Lvo/d2$a$b;", "side", "selectedId", "isAutoClassification", "P", "(Lvo/d2$a$b;Lvo/d3$e;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "K", "(Lvo/d2$a$b;Lvo/d3$e;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "J", "M", "Lcp/d;", "hint", "R", "(Lvo/d2$a$b;Lcp/d;)Ljava/lang/String;", "Lzo/i;", "L", "(Lvo/d2$a;Lvo/d3$e;)Lzo/i;", "Lvo/l;", "N", "(Lvo/d2$a;)Ljava/util/List;", "output", "b0", "(Lln/k$a;Lvo/d2$b;Lip/l;)V", "Q", "(Lvo/i3;)Lvo/d3$e;", "sideOrNull", "government-id_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12152b3 {

    /* JADX INFO: renamed from: vo.b3$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f44312a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f44313b;

        static {
            int[] iArr = new int[EnumC5397s1.values().length];
            try {
                iArr[EnumC5397s1.PermissionGranted.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5397s1.SettingsLaunched.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC5397s1.PermissionRejected.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f44312a = iArr;
            int[] iArr2 = new int[IdConfig.e.values().length];
            try {
                iArr2[IdConfig.e.Front.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[IdConfig.e.Back.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[IdConfig.e.FrontOrBack.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[IdConfig.e.BarcodePdf417.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[IdConfig.e.PassportSignature.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            f44313b = iArr2;
        }
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ Function1 m46844A(AbstractC7629k.a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return m46908z(aVar, z10);
    }

    /* JADX INFO: renamed from: B */
    public static final Unit m46845B(AbstractC7629k.a aVar, final boolean z10, final Throwable cameraError) {
        Intrinsics.checkNotNullParameter(cameraError, "cameraError");
        if (!(cameraError instanceof AbstractC11037k)) {
            aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: vo.i2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12152b3.m46851H(cameraError, (AbstractC7636r.c) obj);
                }
            }, 1, null));
            return Unit.f28062a;
        }
        AbstractC11037k abstractC11037k = (AbstractC11037k) cameraError;
        if (!(abstractC11037k instanceof C11057t0)) {
            if (abstractC11037k instanceof C11061v0) {
                aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: vo.j2
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C12152b3.m46852I((AbstractC7636r.c) obj);
                    }
                }, 1, null));
            } else if (abstractC11037k instanceof C11049p0) {
                aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: vo.k2
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C12152b3.m46846C((AbstractC7636r.c) obj);
                    }
                }, 1, null));
            } else if (abstractC11037k instanceof C11009a1) {
                aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: vo.l2
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C12152b3.m46847D(z10, (AbstractC7636r.c) obj);
                    }
                }, 1, null));
            } else if (abstractC11037k instanceof C11023f0) {
                aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: vo.m2
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C12152b3.m46848E((AbstractC7636r.c) obj);
                    }
                }, 1, null));
            } else if (abstractC11037k instanceof C11036j1) {
                aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: vo.n2
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C12152b3.m46849F((AbstractC7636r.c) obj);
                    }
                }, 1, null));
            } else {
                if (!(abstractC11037k instanceof C11069z0)) {
                    throw new C13944l();
                }
                aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: vo.o2
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C12152b3.m46850G(z10, cameraError, (AbstractC7636r.c) obj);
                    }
                }, 1, null));
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: C */
    public static final Unit m46846C(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(new C12161d2.b.c(new InternalErrorInfo.CameraErrorInfo("Audio recording permission is required but was not granted.")));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: D */
    public static final Unit m46847D(boolean z10, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        if (z10) {
            ((AbstractC12189j0) action.m31587c()).mo47212v();
            action.m31589e(new AbstractC12189j0.RestartStep(null, null, null, null, 0, ((AbstractC12189j0) action.m31587c()).getCountryCode(), null, null, 223, null));
        } else {
            action.m31588d(new C12161d2.b.c(new InternalErrorInfo.CameraErrorInfo("Recording too long.")));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: E */
    public static final Unit m46848E(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(new C12161d2.b.c(new InternalErrorInfo.CameraErrorInfo("Unable to save video capture to device.")));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: F */
    public static final Unit m46849F(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(new C12161d2.b.c(new InternalErrorInfo.CameraErrorInfo("Unsupported device.")));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: G */
    public static final Unit m46850G(boolean z10, Throwable th2, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        if (z10) {
            ((AbstractC12189j0) action.m31587c()).mo47212v();
            if (!((C11069z0) th2).getIsClosedDueToBadCameraConfiguration()) {
                action.m31589e(new AbstractC12189j0.RestartStep(null, null, null, null, 0, ((AbstractC12189j0) action.m31587c()).getCountryCode(), null, null, 223, null));
            }
        } else {
            action.m31588d(new C12161d2.b.c(new InternalErrorInfo.CameraErrorInfo("Recording interrupted.")));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: H */
    public static final Unit m46851H(Throwable th2, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(new C12161d2.b.c(new InternalErrorInfo.CameraErrorInfo("Unexpected camera error with type " + th2.getClass().getCanonicalName())));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: I */
    public static final Unit m46852I(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(new C12161d2.b.c(new InternalErrorInfo.CameraErrorInfo("Unable to find a camera that satisfies the requirements for the selfie flow.")));
        return Unit.f28062a;
    }

    @NotNull
    /* JADX INFO: renamed from: J */
    public static final String m46853J(@NotNull C12161d2.a.Strings strings, @NotNull IdConfig.e side, @NotNull String selectedId, @Nullable String str) {
        Intrinsics.checkNotNullParameter(strings, "<this>");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(selectedId, "selectedId");
        String strM47323a = strings.getCaptureScreenDescription().m47323a(str, selectedId, side);
        return strM47323a == null ? BuildConfig.FLAVOR : strM47323a;
    }

    @NotNull
    /* JADX INFO: renamed from: K */
    public static final String m46854K(@NotNull C12161d2.a.Strings strings, @NotNull IdConfig.e side, @NotNull String selectedId, @Nullable String str) {
        Intrinsics.checkNotNullParameter(strings, "<this>");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(selectedId, "selectedId");
        String strM47323a = strings.getCaptureScreenTitle().m47323a(str, selectedId, side);
        return strM47323a == null ? BuildConfig.FLAVOR : strM47323a;
    }

    @Nullable
    /* JADX INFO: renamed from: L */
    public static final InterfaceC13884i m46855L(@NotNull C12161d2.a aVar, @NotNull IdConfig.e side) {
        String idFrontHelpModalTitle;
        String idFrontHelpModalPrompt;
        String idFrontHelpModalHints;
        String idFrontHelpModalContinueButtonText;
        String idBackHelpModalTitle;
        String idBackHelpModalPrompt;
        String idBackHelpModalHints;
        String idBackHelpModalContinueButtonText;
        String barcodeHelpModalTitle;
        String barcodeHelpModalPrompt;
        String barcodeHelpModalHints;
        String barcodeHelpModalContinueButtonText;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(side, "side");
        if (aVar.getStaticCaptureTipsEnabled()) {
            return new StaticCaptureTipsViewModel(aVar.getStrings().getStaticCaptureTipsTitle(), aVar.getStrings().getStaticCaptureTipsSubtext(), aVar.getAssetConfig().getCapturePage());
        }
        int i10 = a.f44313b[side.ordinal()];
        if (i10 == 1) {
            String helpButtonText = aVar.getStrings().getHelpButtonText();
            if (helpButtonText == null || (idFrontHelpModalTitle = aVar.getStrings().getIdFrontHelpModalTitle()) == null || (idFrontHelpModalPrompt = aVar.getStrings().getIdFrontHelpModalPrompt()) == null || (idFrontHelpModalHints = aVar.getStrings().getIdFrontHelpModalHints()) == null || (idFrontHelpModalContinueButtonText = aVar.getStrings().getIdFrontHelpModalContinueButtonText()) == null) {
                return null;
            }
            return new BottomSheetCaptureTipsViewModel(helpButtonText, idFrontHelpModalTitle, idFrontHelpModalPrompt, idFrontHelpModalHints, idFrontHelpModalContinueButtonText, side);
        }
        if (i10 == 2) {
            String helpButtonText2 = aVar.getStrings().getHelpButtonText();
            if (helpButtonText2 == null || (idBackHelpModalTitle = aVar.getStrings().getIdBackHelpModalTitle()) == null || (idBackHelpModalPrompt = aVar.getStrings().getIdBackHelpModalPrompt()) == null || (idBackHelpModalHints = aVar.getStrings().getIdBackHelpModalHints()) == null || (idBackHelpModalContinueButtonText = aVar.getStrings().getIdBackHelpModalContinueButtonText()) == null) {
                return null;
            }
            return new BottomSheetCaptureTipsViewModel(helpButtonText2, idBackHelpModalTitle, idBackHelpModalPrompt, idBackHelpModalHints, idBackHelpModalContinueButtonText, side);
        }
        if (i10 == 3) {
            return null;
        }
        if (i10 != 4) {
            if (i10 == 5) {
                return null;
            }
            throw new C13944l();
        }
        String helpButtonText3 = aVar.getStrings().getHelpButtonText();
        if (helpButtonText3 == null || (barcodeHelpModalTitle = aVar.getStrings().getBarcodeHelpModalTitle()) == null || (barcodeHelpModalPrompt = aVar.getStrings().getBarcodeHelpModalPrompt()) == null || (barcodeHelpModalHints = aVar.getStrings().getBarcodeHelpModalHints()) == null || (barcodeHelpModalContinueButtonText = aVar.getStrings().getBarcodeHelpModalContinueButtonText()) == null) {
            return null;
        }
        return new BottomSheetCaptureTipsViewModel(helpButtonText3, barcodeHelpModalTitle, barcodeHelpModalPrompt, barcodeHelpModalHints, barcodeHelpModalContinueButtonText, side);
    }

    @NotNull
    /* JADX INFO: renamed from: M */
    public static final String m46856M(@NotNull C12161d2.a.Strings strings, @NotNull IdConfig.e side, @NotNull String selectedId, @Nullable String str) {
        Intrinsics.checkNotNullParameter(strings, "<this>");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(selectedId, "selectedId");
        String strM47323a = strings.getConfirmCapture().m47323a(str, selectedId, side);
        return strM47323a == null ? BuildConfig.FLAVOR : strM47323a;
    }

    @NotNull
    /* JADX INFO: renamed from: N */
    public static final List<EnabledIdClass> m46857N(@NotNull C12161d2.a aVar) {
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
    /* JADX INFO: renamed from: O */
    public static final InterfaceC12267y3.b.a m46858O(@NotNull C12161d2.a renderProps, @NotNull IdConfig.e currentSide) {
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(currentSide, "currentSide");
        if (currentSide == IdConfig.e.PassportSignature) {
            return InterfaceC12267y3.b.a.Enabled;
        }
        return (Intrinsics.m30301c(renderProps.getCountryCode(), "US") || currentSide != IdConfig.e.Back) ? InterfaceC12267y3.b.a.Hidden : InterfaceC12267y3.b.a.Enabled;
    }

    @NotNull
    /* JADX INFO: renamed from: P */
    public static final String m46859P(@NotNull C12161d2.a.Strings strings, @NotNull IdConfig.e side, @NotNull String selectedId, @Nullable String str, boolean z10) {
        Intrinsics.checkNotNullParameter(strings, "<this>");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(selectedId, "selectedId");
        if (z10 && strings.getAutoClassificationCaptureTipText() != null) {
            return strings.getAutoClassificationCaptureTipText();
        }
        String strM47323a = strings.getScanInstructions().m47323a(str, selectedId, side);
        return strM47323a == null ? BuildConfig.FLAVOR : strM47323a;
    }

    @Nullable
    /* JADX INFO: renamed from: Q */
    public static final IdConfig.e m46860Q(@NotNull AbstractC12187i3 abstractC12187i3) {
        Intrinsics.checkNotNullParameter(abstractC12187i3, "<this>");
        AbstractC12187i3.SideIdPart sideIdPart = abstractC12187i3 instanceof AbstractC12187i3.SideIdPart ? (AbstractC12187i3.SideIdPart) abstractC12187i3 : null;
        if (sideIdPart != null) {
            return sideIdPart.getSide();
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: R */
    public static final String m46861R(@NotNull C12161d2.a.Strings strings, @Nullable InterfaceC3433d interfaceC3433d) {
        Intrinsics.checkNotNullParameter(strings, "<this>");
        if (Intrinsics.m30301c(interfaceC3433d, C3434e.f15020a)) {
            return strings.getHintHoldStill();
        }
        if (Intrinsics.m30301c(interfaceC3433d, C3435f.f15021a)) {
            return strings.getHintLowLight();
        }
        if (interfaceC3433d == null) {
            return null;
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: S */
    public static final void m46862S(@NotNull AbstractC7629k<? super C12161d2.a, AbstractC12189j0, ? extends C12161d2.b, ? extends Object>.a aVar, @Nullable final C6636l c6636l) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: vo.t2
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12152b3.m46863T(c6636l, (AbstractC7636r.c) obj);
            }
        }, 1, null));
    }

    /* JADX INFO: renamed from: T */
    public static final Unit m46863T(C6636l c6636l, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        AbstractC12189j0 backState = ((AbstractC12189j0) action.m31587c()).getBackState();
        if (c6636l != null) {
            c6636l.m28059a();
        }
        if (backState != null) {
            backState.m47210F(true);
            action.m31589e(backState);
        } else if (((C12161d2.a) action.m31586b()).getBackStepEnabled()) {
            action.m31588d(C12161d2.b.a.f44461a);
        } else {
            action.m31588d(C12161d2.b.C14250b.f44462a);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: U */
    public static final void m46864U(@NotNull Context context, @NotNull AbstractC7629k<? super C12161d2.a, AbstractC12189j0, ? extends C12161d2.b, ? extends Object>.a renderContext, @NotNull C12161d2.a renderProps, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(renderContext, "renderContext");
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        List listM30220p = C7220p.m30220p(EnumC5381n0.Camera);
        if (z10 && C12928g.m49501f(context)) {
            listM30220p.add(EnumC5381n0.RecordAudio);
        }
        final List<EnumC5381n0> listM24787a = C5415y1.m24787a(context, listM30220p);
        if (listM24787a.isEmpty()) {
            return;
        }
        renderContext.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: vo.v2
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12152b3.m46865V(listM24787a, (AbstractC7636r.c) obj);
            }
        }, 1, null));
    }

    /* JADX INFO: renamed from: V */
    public static final Unit m46865V(List list, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        AbstractC12189j0 abstractC12189j0 = (AbstractC12189j0) action.m31587c();
        if (abstractC12189j0 instanceof AbstractC12189j0.WaitForAutocapture) {
            action.m31589e(AbstractC12189j0.WaitForAutocapture.m47304L((AbstractC12189j0.WaitForAutocapture) abstractC12189j0, null, null, null, null, null, 0, null, null, null, null, list.contains(EnumC5381n0.Camera), list.contains(EnumC5381n0.RecordAudio), null, null, null, 29695, null));
        } else {
            ((AbstractC12189j0) action.m31587c()).mo47212v();
            action.m31589e(new AbstractC12189j0.RestartStep(null, null, null, null, 0, abstractC12189j0.getCountryCode(), null, null, 223, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: W */
    public static final void m46866W(@NotNull final AbstractC12189j0 renderState, @NotNull final AbstractC7629k<? super C12161d2.a, AbstractC12189j0, ? extends C12161d2.b, ? extends Object>.a renderContext, @NotNull final C12161d2.a renderProps, @Nullable final InterfaceC12208n interfaceC12208n, @NotNull final IdConfig id2, @NotNull final C6636l videoCaptureHelper, @NotNull final C11060v cameraProperties, final boolean z10, @NotNull final List<? extends AbstractC12187i3> parts, final int i10, @Nullable final String str, @Nullable final String str2) {
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(renderContext, "renderContext");
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(videoCaptureHelper, "videoCaptureHelper");
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        Intrinsics.checkNotNullParameter(parts, "parts");
        final EnumC13875a enumC13875aM28063e = videoCaptureHelper.m28063e(renderProps);
        renderContext.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: vo.u2
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12152b3.m46868Y(renderState, interfaceC12208n, i10, parts, renderProps, videoCaptureHelper, id2, z10, str2, enumC13875aM28063e, cameraProperties, str, renderContext, (AbstractC7636r.c) obj);
            }
        }, 1, null));
    }

    /* JADX INFO: renamed from: Y */
    public static final Unit m46868Y(AbstractC12189j0 abstractC12189j0, InterfaceC12208n interfaceC12208n, int i10, List list, C12161d2.a aVar, final C6636l c6636l, IdConfig idConfig, boolean z10, String str, EnumC13875a enumC13875a, C11060v c11060v, String str2, final AbstractC7629k.a aVar2, AbstractC7636r.c action) {
        Parcelable submit;
        Parcelable waitForAutocapture;
        Intrinsics.checkNotNullParameter(action, "$this$action");
        if (action.m31587c().getClass() != abstractC12189j0.getClass()) {
            return Unit.f28062a;
        }
        List<InterfaceC12208n> listX0 = interfaceC12208n != null ? CollectionsKt.m30053x0(((AbstractC12189j0) action.m31587c()).mo47209D(), interfaceC12208n) : ((AbstractC12189j0) action.m31587c()).mo47209D();
        int i11 = i10 == list.size() ? i10 : i10 + 1;
        AbstractC12187i3 abstractC12187i3 = (AbstractC12187i3) CollectionsKt.m30035f0(list, i11);
        if (abstractC12187i3 instanceof AbstractC12187i3.SideIdPart) {
            if (!aVar.m47041u() || c6636l.m28062d()) {
                AbstractC12187i3.SideIdPart sideIdPart = (AbstractC12187i3.SideIdPart) abstractC12187i3;
                waitForAutocapture = new AbstractC12189j0.WaitForAutocapture(sideIdPart, listX0, new InterfaceC12168f.IdCaptureConfig(idConfig), m46858O((C12161d2.a) action.m31586b(), sideIdPart.getSide()), list, i11, m46906x(action, z10), c6636l.m28062d() ? EnumC6648x.Connected : EnumC6648x.Disconnected, aVar.getVideoCaptureConfig().getWebRtcJwt(), null, false, false, str, null, new Function0() { // from class: vo.x2
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C12152b3.m46869Z(aVar2, c6636l);
                    }
                }, 11776, null);
            } else {
                waitForAutocapture = new AbstractC12189j0.ChooseCaptureMethod((AbstractC12187i3.SideIdPart) abstractC12187i3, listX0, list, i11, str, new InterfaceC12168f.IdCaptureConfig(idConfig), false, m46906x(action, z10), null, 320, null);
            }
        } else {
            if (abstractC12187i3 != null) {
                throw new C13944l();
            }
            if (enumC13875a != EnumC13875a.Stream || (action.m31587c() instanceof AbstractC12189j0.f) || (action.m31587c() instanceof AbstractC12189j0.ReviewSelectedImage)) {
                submit = (enumC13875a != EnumC13875a.Upload || (action.m31587c() instanceof AbstractC12189j0.FinalizeLocalVideoCapture) || (action.m31587c() instanceof AbstractC12189j0.ReviewSelectedImage)) ? new AbstractC12189j0.Submit(idConfig, listX0, null, list, i11, m46906x(action, z10), str, new GovernmentIdRequestArguments(listX0, aVar.getFieldKeyDocument(), aVar.getFieldKeyIdClass()), str2, c11060v, false, 1028, null) : new AbstractC12189j0.FinalizeLocalVideoCapture(idConfig, listX0, (AbstractC12187i3) CollectionsKt.m30044o0(list), list, i11, m46906x(action, z10), str, new GovernmentIdRequestArguments(listX0, aVar.getFieldKeyDocument(), aVar.getFieldKeyIdClass()), 0L, false, 768, null);
            } else {
                submit = new AbstractC12189j0.f((AbstractC12187i3) CollectionsKt.m30044o0(list), listX0, list, i11, m46906x(action, z10), str, idConfig, c11060v);
            }
            waitForAutocapture = submit;
        }
        action.m31589e(waitForAutocapture);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Z */
    public static final Unit m46869Z(AbstractC7629k.a aVar, final C6636l c6636l) {
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: vo.p2
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12152b3.m46871a0(c6636l, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: a0 */
    public static final Unit m46871a0(C6636l c6636l, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC12189j0.WaitForAutocapture waitForAutocapture = objM31587c instanceof AbstractC12189j0.WaitForAutocapture ? (AbstractC12189j0.WaitForAutocapture) objM31587c : null;
        if (waitForAutocapture != null) {
            action.m31589e(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture, null, null, null, null, null, 0, null, c6636l.m28062d() ? EnumC6648x.Connected : EnumC6648x.Disconnected, null, null, false, false, null, null, null, 32639, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: b0 */
    public static final void m46873b0(@NotNull AbstractC7629k<? super C12161d2.a, AbstractC12189j0, ? extends C12161d2.b, ? extends Object>.a context, @NotNull final C12161d2.b output, @NotNull C6636l videoCaptureHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(videoCaptureHelper, "videoCaptureHelper");
        if ((output instanceof C12161d2.b.d) || (output instanceof C12161d2.b.a) || (output instanceof C12161d2.b.c) || (output instanceof C12161d2.b.C14250b)) {
            videoCaptureHelper.m28059a();
        }
        context.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: vo.g2
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12152b3.m46875c0(output, (AbstractC7636r.c) obj);
            }
        }, 1, null));
    }

    /* JADX INFO: renamed from: c0 */
    public static final Unit m46875c0(C12161d2.b bVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(bVar);
        return Unit.f28062a;
    }

    @NotNull
    /* JADX INFO: renamed from: d0 */
    public static final GovIdCaptureSide m46877d0(@NotNull IdConfig.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        int i10 = a.f44313b[eVar.ordinal()];
        if (i10 == 1) {
            return GovIdCaptureSide.Front;
        }
        if (i10 == 2) {
            return GovIdCaptureSide.Back;
        }
        if (i10 == 3) {
            return GovIdCaptureSide.FrontOrBack;
        }
        if (i10 == 4) {
            return GovIdCaptureSide.BarcodePdf417;
        }
        if (i10 == 5) {
            return GovIdCaptureSide.PassportSignature;
        }
        throw new C13944l();
    }

    @NotNull
    /* JADX INFO: renamed from: e0 */
    public static final InterfaceC12208n.d m46879e0(@NotNull IdConfig.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        int i10 = a.f44313b[eVar.ordinal()];
        if (i10 == 1) {
            return InterfaceC12208n.d.FRONT;
        }
        if (i10 == 2) {
            return InterfaceC12208n.d.BACK;
        }
        if (i10 == 3) {
            return InterfaceC12208n.d.FRONT;
        }
        if (i10 != 4 && i10 != 5) {
            throw new C13944l();
        }
        return InterfaceC12208n.d.BACK;
    }

    @NotNull
    /* JADX INFO: renamed from: f0 */
    public static final C3438c<Object, Object> m46881f0(@NotNull Object obj, @NotNull Context context, @NotNull final AbstractC7629k<? super C12161d2.a, AbstractC12189j0, ? extends C12161d2.b, ? extends Object>.a renderContext, @NotNull C12161d2.a renderProps, boolean z10, @NotNull C5382n1 permissionRequestWorkflow) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(renderContext, "renderContext");
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(permissionRequestWorkflow, "permissionRequestWorkflow");
        EnumC5381n0 enumC5381n0 = EnumC5381n0.RecordAudio;
        String microphonePermissionsTitle = renderProps.getStrings().getMicrophonePermissionsTitle();
        if (microphonePermissionsTitle == null) {
            microphonePermissionsTitle = BuildConfig.FLAVOR;
        }
        String str = microphonePermissionsTitle;
        String microphonePermissionsPrompt = renderProps.getStrings().getMicrophonePermissionsPrompt();
        if (microphonePermissionsPrompt == null) {
            microphonePermissionsPrompt = context.getString(C6910g.f27248S);
            Intrinsics.checkNotNullExpressionValue(microphonePermissionsPrompt, "getString(...)");
        }
        String str2 = microphonePermissionsPrompt;
        String string = context.getString(C6910g.f27247R, C12928g.m49497b(context));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return C5415y1.m24790d(obj, renderContext, z10, enumC5381n0, (3592 & 8) != 0 ? false : false, str, str2, string, renderProps.getStrings().getMicrophonePermissionsAllowButtonText(), renderProps.getStrings().getMicrophonePermissionsCancelButtonText(), (3592 & Barcode.FORMAT_UPC_A) != 0 ? null : null, (3592 & Barcode.FORMAT_UPC_E) != 0 ? null : null, (3592 & Barcode.FORMAT_PDF417) != 0 ? null : null, permissionRequestWorkflow, renderProps.getStyles(), (3592 & 16384) != 0 ? BuildConfig.FLAVOR : "video_capture_mic_permission_request", new Function1() { // from class: vo.y2
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return C12152b3.m46883g0(renderContext, (C5382n1.Output) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: g0 */
    public static final AbstractC7636r m46883g0(final AbstractC7629k.a aVar, final C5382n1.Output it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C7619b0.m31533c(null, new Function1() { // from class: vo.a3
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12152b3.m46885h0(it, aVar, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: h0 */
    public static final Unit m46885h0(C5382n1.Output output, AbstractC7629k.a aVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        int i10 = a.f44312a[output.getPermissionState().getResult().ordinal()];
        if (i10 == 1 || i10 == 2) {
            aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: vo.q2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12152b3.m46887i0((AbstractC7636r.c) obj);
                }
            }, 1, null));
        } else {
            if (i10 != 3) {
                throw new C13944l();
            }
            m46862S(aVar, null);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: i0 */
    public static final Unit m46887i0(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Parcelable parcelable = (AbstractC12189j0) action.m31587c();
        if (parcelable instanceof InterfaceC12148b) {
            action.m31589e(((InterfaceC12148b) parcelable).mo46840q(false));
        }
        return Unit.f28062a;
    }

    @NotNull
    /* JADX INFO: renamed from: j0 */
    public static final C3438c<Object, Object> m46889j0(@NotNull Object obj, @NotNull Context context, @NotNull final AbstractC7629k<? super C12161d2.a, AbstractC12189j0, ? extends C12161d2.b, ? extends Object>.a renderContext, @NotNull C12161d2.a renderProps, boolean z10, @NotNull C5382n1 permissionRequestWorkflow) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(renderContext, "renderContext");
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(permissionRequestWorkflow, "permissionRequestWorkflow");
        EnumC5381n0 enumC5381n0 = EnumC5381n0.Camera;
        String cameraPermissionsTitle = renderProps.getStrings().getCameraPermissionsTitle();
        if (cameraPermissionsTitle == null) {
            cameraPermissionsTitle = BuildConfig.FLAVOR;
        }
        String str = cameraPermissionsTitle;
        String cameraPermissionsPrompt = renderProps.getStrings().getCameraPermissionsPrompt();
        if (cameraPermissionsPrompt == null) {
            cameraPermissionsPrompt = context.getString(C6910g.f27275q);
            Intrinsics.checkNotNullExpressionValue(cameraPermissionsPrompt, "getString(...)");
        }
        String str2 = cameraPermissionsPrompt;
        String string = context.getString(C6910g.f27274p, C12928g.m49497b(context));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return C5415y1.m24790d(obj, renderContext, z10, enumC5381n0, (3592 & 8) != 0 ? false : false, str, str2, string, renderProps.getStrings().getCameraPermissionsAllowButtonText(), renderProps.getStrings().getCameraPermissionsCancelButtonText(), (3592 & Barcode.FORMAT_UPC_A) != 0 ? null : null, (3592 & Barcode.FORMAT_UPC_E) != 0 ? null : null, (3592 & Barcode.FORMAT_PDF417) != 0 ? null : null, permissionRequestWorkflow, renderProps.getStyles(), (3592 & 16384) != 0 ? BuildConfig.FLAVOR : null, new Function1() { // from class: vo.w2
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return C12152b3.m46891k0(renderContext, (C5382n1.Output) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: k0 */
    public static final AbstractC7636r m46891k0(final AbstractC7629k.a aVar, final C5382n1.Output it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C7619b0.m31533c(null, new Function1() { // from class: vo.h2
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12152b3.m46893l0(it, aVar, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: l0 */
    public static final Unit m46893l0(C5382n1.Output output, AbstractC7629k.a aVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        int i10 = a.f44312a[output.getPermissionState().getResult().ordinal()];
        if (i10 == 1 || i10 == 2) {
            aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: vo.s2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12152b3.m46895m0((AbstractC7636r.c) obj);
                }
            }, 1, null));
        } else {
            if (i10 != 3) {
                throw new C13944l();
            }
            m46862S(aVar, null);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m0 */
    public static final Unit m46895m0(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Parcelable parcelable = (AbstractC12189j0) action.m31587c();
        if (parcelable instanceof InterfaceC12163e) {
            action.m31589e(((InterfaceC12163e) parcelable).mo47150r(false));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: v */
    public static final void m46904v(@NotNull AbstractC7629k<? super C12161d2.a, AbstractC12189j0, ? extends C12161d2.b, ? extends Object>.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: vo.r2
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12152b3.m46905w((AbstractC7636r.c) obj);
            }
        }, 1, null));
    }

    /* JADX INFO: renamed from: w */
    public static final Unit m46905w(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(C12161d2.b.C14250b.f44462a);
        return Unit.f28062a;
    }

    @Nullable
    /* JADX INFO: renamed from: x */
    public static final AbstractC12189j0 m46906x(@NotNull AbstractC7636r<?, AbstractC12189j0, ?>.c cVar, boolean z10) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return z10 ? cVar.m31587c() : cVar.m31587c().getBackState();
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ AbstractC12189j0 m46907y(AbstractC7636r.c cVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return m46906x(cVar, z10);
    }

    @NotNull
    /* JADX INFO: renamed from: z */
    public static final Function1<Throwable, Unit> m46908z(@NotNull final AbstractC7629k<? super C12161d2.a, AbstractC12189j0, ? extends C12161d2.b, ? extends Object>.a aVar, final boolean z10) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return new Function1() { // from class: vo.z2
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12152b3.m46845B(aVar, z10, (Throwable) obj);
            }
        };
    }
}
