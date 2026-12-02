package p081dp;

import android.content.Context;
import ar.InterfaceC0925a;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.governmentid.network.InterfaceC3224b;
import com.withpersona.sdk2.inquiry.network.core.ErrorResponse;
import com.withpersona.sdk2.inquiry.network.core.GenericFileUploadErrorResponse;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.core.NetworkCallResult;
import com.withpersona.sdk2.inquiry.network.core.NetworkUtilsKt;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import com.withpersona.sdk2.inquiry.tracking.model.GovIdCaptureState;
import com.withpersona.sdk2.inquiry.tracking.model.GovernmentIdStateEventData;
import eu.InterfaceC4681b;
import fr.InterfaceC5419a;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import hn.C6249w;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ls.InterfaceC7689j;
import mv.AbstractC8399g0;
import mv.AbstractC8403i0;
import mv.C8389b0;
import mv.C8391c0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p277ln.InterfaceC7633o;
import p445sw.C11157x;
import p509vo.Frame;
import p509vo.InterfaceC12208n;
import p599yn.InterfaceC13301a;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7229u;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import sn.C11060v;
import so.InterfaceC11070a;

/* JADX INFO: renamed from: dp.f */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0002. B\u008b\u0001\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010 \u001a\u00020\u001f2\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b \u0010!J\u001b\u0010\"\u001a\u00020\u001f2\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020$H\u0016¢\u0006\u0004\b%\u0010&J0\u0010,\u001a\b\u0012\u0004\u0012\u00020+0**\u00020\r2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00100R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00100R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00100R\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00100R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00100R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010C¨\u0006D"}, m29992d2 = {"Ldp/f;", "Lln/o;", "Ldp/f$b;", "Lls/j;", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "sessionToken", "inquiryId", "fromStep", "fromComponent", "Lcom/withpersona/sdk2/inquiry/governmentid/network/b;", "service", "Ldp/c;", "governmentIdRequestArguments", "Lar/a;", "dataCollector", "Lso/a;", "fallbackModeManager", "Lfr/a;", "imageHelper", "webRtcObjectId", "Lsn/v;", "cameraProperties", "Lyn/a;", "cameraStatsManager", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/governmentid/network/b;Ldp/c;Lar/a;Lso/a;Lfr/a;Ljava/lang/String;Lsn/v;Lyn/a;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;)V", "otherWorker", BuildConfig.FLAVOR, "a", "(Lln/o;)Z", "c", "(Lls/j;)Z", "Ldv/h;", "run", "()Ldv/h;", BuildConfig.FLAVOR, "Lmv/c0$c;", "body", "Lzt/n;", BuildConfig.FLAVOR, "o", "(Ldp/c;Ljava/util/List;Lsn/v;Leu/b;)Ljava/lang/Object;", "b", "Landroid/content/Context;", "Ljava/lang/String;", "d", "e", "f", "g", "Lcom/withpersona/sdk2/inquiry/governmentid/network/b;", "h", "Ldp/c;", "i", "Lar/a;", "j", "Lso/a;", "k", "Lfr/a;", "l", "m", "Lsn/v;", "n", "Lyn/a;", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3882f implements InterfaceC7633o<b>, InterfaceC7689j<b> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String sessionToken;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String inquiryId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String fromStep;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String fromComponent;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3224b service;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public final GovernmentIdRequestArguments governmentIdRequestArguments;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0925a dataCollector;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11070a fallbackModeManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5419a imageHelper;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public final String webRtcObjectId;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final C11060v cameraProperties;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13301a cameraStatsManager;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: dp.f$a */
    @Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001JW\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, m29992d2 = {"Ldp/f$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "sessionToken", "inquiryId", "fromComponent", "fromStep", "Ldp/c;", "governmentIdRequestArguments", "webRtcObjectId", "Lsn/v;", "cameraProperties", "Ldp/f;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ldp/c;Ljava/lang/String;Lsn/v;)Ldp/f;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        @NotNull
        /* JADX INFO: renamed from: a */
        C3882f mo19853a(@NotNull String sessionToken, @NotNull String inquiryId, @NotNull String fromComponent, @NotNull String fromStep, @Nullable GovernmentIdRequestArguments governmentIdRequestArguments, @Nullable String webRtcObjectId, @NotNull C11060v cameraProperties);
    }

    /* JADX INFO: renamed from: dp.f$b */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m29992d2 = {"Ldp/f$b;", BuildConfig.FLAVOR, "<init>", "()V", "c", "b", "a", "Ldp/f$b$a;", "Ldp/f$b$b;", "Ldp/f$b$c;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class b {

        /* JADX INFO: renamed from: dp.f$b$a */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m29992d2 = {"Ldp/f$b$a;", "Ldp/f$b;", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "cause", "<init>", "(Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;)V", "a", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "()Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final InternalErrorInfo cause;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull InternalErrorInfo cause) {
                super(null);
                Intrinsics.checkNotNullParameter(cause, "cause");
                this.cause = cause;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final InternalErrorInfo getCause() {
                return this.cause;
            }
        }

        /* JADX INFO: renamed from: dp.f$b$b, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m29992d2 = {"Ldp/f$b$b;", "Ldp/f$b;", "Lcom/withpersona/sdk2/inquiry/network/core/GenericFileUploadErrorResponse$DocumentErrorResponse;", "cause", "<init>", "(Lcom/withpersona/sdk2/inquiry/network/core/GenericFileUploadErrorResponse$DocumentErrorResponse;)V", "a", "Lcom/withpersona/sdk2/inquiry/network/core/GenericFileUploadErrorResponse$DocumentErrorResponse;", "()Lcom/withpersona/sdk2/inquiry/network/core/GenericFileUploadErrorResponse$DocumentErrorResponse;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14038b extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final GenericFileUploadErrorResponse.DocumentErrorResponse cause;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C14038b(@NotNull GenericFileUploadErrorResponse.DocumentErrorResponse cause) {
                super(null);
                Intrinsics.checkNotNullParameter(cause, "cause");
                this.cause = cause;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final GenericFileUploadErrorResponse.DocumentErrorResponse getCause() {
                return this.cause;
            }
        }

        /* JADX INFO: renamed from: dp.f$b$c */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Ldp/f$b$c;", "Ldp/f$b;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class c extends b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final c f16339a = new c();

            public c() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof c);
            }

            public int hashCode() {
                return 1775834809;
            }

            @NotNull
            public String toString() {
                return "Success";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: dp.f$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16340a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f16341b;

        static {
            int[] iArr = new int[C11060v.b.values().length];
            try {
                iArr[C11060v.b.Unknown.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f16340a = iArr;
            int[] iArr2 = new int[InterfaceC12208n.d.values().length];
            try {
                iArr2[InterfaceC12208n.d.FRONT.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[InterfaceC12208n.d.BACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[InterfaceC12208n.d.FRONT_AND_BACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            f16341b = iArr2;
        }
    }

    /* JADX INFO: renamed from: dp.f$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.network.SubmitVerificationWorker", m26366f = "SubmitVerificationWorker.kt", m26367l = {235}, m26368m = "addToForm-BWLJW6A")
    public static final class d extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public Object f16342A;

        /* JADX INFO: renamed from: B */
        public Object f16343B;

        /* JADX INFO: renamed from: C */
        public Object f16344C;

        /* JADX INFO: renamed from: D */
        public Object f16345D;

        /* JADX INFO: renamed from: E */
        public int f16346E;

        /* JADX INFO: renamed from: F */
        public int f16347F;

        /* JADX INFO: renamed from: G */
        public int f16348G;

        /* JADX INFO: renamed from: H */
        public int f16349H;

        /* JADX INFO: renamed from: I */
        public /* synthetic */ Object f16350I;

        /* JADX INFO: renamed from: K */
        public int f16352K;

        /* JADX INFO: renamed from: t */
        public Object f16353t;

        /* JADX INFO: renamed from: u */
        public Object f16354u;

        /* JADX INFO: renamed from: v */
        public Object f16355v;

        /* JADX INFO: renamed from: w */
        public Object f16356w;

        /* JADX INFO: renamed from: x */
        public Object f16357x;

        /* JADX INFO: renamed from: y */
        public Object f16358y;

        /* JADX INFO: renamed from: z */
        public Object f16359z;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f16350I = obj;
            this.f16352K |= Integer.MIN_VALUE;
            Object objM19852o = C3882f.this.m19852o(null, null, null, this);
            return objM19852o == C5447c.m24843e() ? objM19852o : C13946n.m52690a(objM19852o);
        }
    }

    /* JADX INFO: renamed from: dp.f$e */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Ldp/f$b;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.network.SubmitVerificationWorker$run$1", m26366f = "SubmitVerificationWorker.kt", m26367l = {79, 81, 85, 107, 125, 127, 134}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<InterfaceC3922i<? super b>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public /* synthetic */ Object f16360A;

        /* JADX INFO: renamed from: t */
        public Object f16362t;

        /* JADX INFO: renamed from: u */
        public Object f16363u;

        /* JADX INFO: renamed from: v */
        public Object f16364v;

        /* JADX INFO: renamed from: w */
        public Object f16365w;

        /* JADX INFO: renamed from: x */
        public int f16366x;

        /* JADX INFO: renamed from: y */
        public int f16367y;

        /* JADX INFO: renamed from: z */
        public int f16368z;

        /* JADX INFO: renamed from: dp.f$e$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lsw/x;", BuildConfig.FLAVOR, "<anonymous>", "()Lsw/x;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.network.SubmitVerificationWorker$run$1$2", m26366f = "SubmitVerificationWorker.kt", m26367l = {87, 92}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function1<InterfaceC4681b<? super C11157x<? extends Object>>, Object> {

            /* JADX INFO: renamed from: t */
            public int f16369t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C3882f f16370u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ List<C8391c0.c> f16371v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C3882f c3882f, List<C8391c0.c> list, InterfaceC4681b<? super a> interfaceC4681b) {
                super(1, interfaceC4681b);
                this.f16370u = c3882f;
                this.f16371v = list;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f16370u, this.f16371v, interfaceC4681b);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
            
                if (r6 == r0) goto L19;
             */
            /* JADX WARN: Code restructure failed: missing block: B:18:0x0061, code lost:
            
                if (r6 == r0) goto L19;
             */
            @Override // gu.AbstractC6004a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f16369t;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C13947o.m52701b(obj);
                        return (C11157x) obj;
                    }
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return (C11157x) obj;
                }
                C13947o.m52701b(obj);
                if (this.f16370u.fallbackModeManager.mo42453b()) {
                    InterfaceC11070a interfaceC11070a = this.f16370u.fallbackModeManager;
                    String str = this.f16370u.sessionToken;
                    List<C8391c0.c> list = this.f16371v;
                    this.f16369t = 1;
                    obj = interfaceC11070a.mo42452a(str, list, this);
                } else {
                    InterfaceC3224b interfaceC3224b = this.f16370u.service;
                    String str2 = this.f16370u.sessionToken;
                    String str3 = this.f16370u.inquiryId;
                    List<C8391c0.c> list2 = this.f16371v;
                    this.f16369t = 2;
                    obj = interfaceC3224b.m16800b(str2, str3, list2, this);
                }
                return objM24843e;
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC4681b<? super C11157x<? extends Object>> interfaceC4681b) {
                return ((a) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        public e(InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            e eVar = C3882f.this.new e(interfaceC4681b);
            eVar.f16360A = obj;
            return eVar;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0041 A[PHI: r2 r14
          0x0041: PHI (r2v11 java.util.List) = (r2v5 java.util.List), (r2v15 java.util.List) binds: [B:27:0x0117, B:9:0x003a] A[DONT_GENERATE, DONT_INLINE]
          0x0041: PHI (r14v17 java.lang.Object) = (r14v10 java.lang.Object), (r14v0 java.lang.Object) binds: [B:27:0x0117, B:9:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:20:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:25:0x00fe  */
        /* JADX WARN: Code duplicated, block: B:31:0x0124  */
        /* JADX WARN: Code duplicated, block: B:33:0x0135  */
        /* JADX WARN: Code duplicated, block: B:40:0x014d  */
        /* JADX WARN: Code duplicated, block: B:43:0x0163 A[LOOP:1: B:41:0x015d->B:43:0x0163, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:49:0x019b  */
        /* JADX WARN: Code duplicated, block: B:51:0x01a8  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x00f7, code lost:
        
            if (r0.emit(r14, r13) == r1) goto L66;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x021b, code lost:
        
            if (r0.emit(r6, r13) == r1) goto L66;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x0252, code lost:
        
            if (r0.emit(r6, r13) == r1) goto L66;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x0279, code lost:
        
            if (r0.emit(r4, r13) == r1) goto L66;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            List listM30220p;
            Object objM19852o;
            Throwable thM52694e;
            List list;
            NetworkCallResult networkCallResult;
            C3882f c3882f;
            b.c cVar;
            GovernmentIdRequestArguments governmentIdRequestArguments;
            List<InterfaceC12208n> listM19829g;
            Iterator<T> it;
            Iterator<T> it2;
            InternalErrorInfo.NetworkErrorInfo networkErrorInfo;
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f16360A;
            Object objM24843e = C5447c.m24843e();
            GenericFileUploadErrorResponse genericFileUploadErrorResponse = null;
            switch (this.f16368z) {
                case 0:
                    C13947o.m52701b(obj);
                    TrackingEventsLogger.logGovernmentIdStateEvent$default(C3882f.this.trackingEventsLogger, new GovernmentIdStateEventData(GovIdCaptureState.SUBMITTING, null, null, null, 12, null), false, 2, null);
                    C8391c0.c.Companion companion = C8391c0.c.INSTANCE;
                    listM30220p = C7220p.m30220p(companion.m34241b("data[id]", C3882f.this.inquiryId), companion.m34241b("data[type]", "inquiry"), companion.m34241b("meta[from_component]", C3882f.this.fromComponent), companion.m34241b("meta[from_step]", C3882f.this.fromStep));
                    GovernmentIdRequestArguments governmentIdRequestArguments2 = C3882f.this.governmentIdRequestArguments;
                    if (governmentIdRequestArguments2 != null) {
                        C3882f c3882f2 = C3882f.this;
                        C11060v c11060v = c3882f2.cameraProperties;
                        this.f16360A = interfaceC3922i;
                        this.f16362t = listM30220p;
                        this.f16368z = 1;
                        objM19852o = c3882f2.m19852o(governmentIdRequestArguments2, listM30220p, c11060v, this);
                        if (objM19852o != objM24843e) {
                            thM52694e = C13946n.m52694e(objM19852o);
                            if (thM52694e != null) {
                                b.a aVar = new b.a(new InternalErrorInfo.UnknownErrorInfo("Error adding data to form."));
                                this.f16360A = C6015l.m26378a(interfaceC3922i);
                                this.f16362t = C6015l.m26378a(listM30220p);
                                this.f16363u = C6015l.m26378a(thM52694e);
                                this.f16366x = 0;
                                this.f16368z = 2;
                            } else {
                                C13946n.m52690a(objM19852o);
                                a aVar2 = new a(C3882f.this, listM30220p, null);
                                this.f16360A = interfaceC3922i;
                                this.f16362t = C6015l.m26378a(listM30220p);
                                this.f16368z = 3;
                                obj = NetworkUtilsKt.enqueueVerificationRequestWithRetry(aVar2, this);
                                if (obj != objM24843e) {
                                    list = listM30220p;
                                    networkCallResult = (NetworkCallResult) obj;
                                    c3882f = C3882f.this;
                                    if (networkCallResult instanceof NetworkCallResult.Success) {
                                        Object response = ((NetworkCallResult.Success) networkCallResult).getResponse();
                                        if (!c3882f.dataCollector.getIsActive() && (governmentIdRequestArguments = c3882f.governmentIdRequestArguments) != null && (listM19829g = governmentIdRequestArguments.m19829g()) != null) {
                                            it = listM19829g.iterator();
                                            while (it.hasNext()) {
                                                it2 = ((InterfaceC12208n) it.next()).mo47337j3().iterator();
                                                while (it2.hasNext()) {
                                                    new File(((Frame) it2.next()).getAbsoluteFilePath()).delete();
                                                }
                                            }
                                        }
                                        cVar = b.c.f16339a;
                                        this.f16360A = interfaceC3922i;
                                        this.f16362t = C6015l.m26378a(list);
                                        this.f16363u = networkCallResult;
                                        this.f16364v = C6015l.m26378a(response);
                                        this.f16366x = 0;
                                        this.f16367y = 0;
                                        this.f16368z = 4;
                                        if (interfaceC3922i.emit(cVar, this) != objM24843e) {
                                        }
                                    }
                                    if (networkCallResult instanceof NetworkCallResult.Failure) {
                                        networkErrorInfo = ((NetworkCallResult.Failure) networkCallResult).getNetworkErrorInfo();
                                        if (!networkErrorInfo.isRecoverable() && (networkErrorInfo.getResponseError() instanceof ErrorResponse.Error.UnknownError)) {
                                            ErrorResponse.Error responseError = networkErrorInfo.getResponseError();
                                            Intrinsics.m30302d(responseError, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.core.ErrorResponse.Error.UnknownError");
                                            AbstractC8403i0 errorBody = ((ErrorResponse.Error.UnknownError) responseError).getErrorBody();
                                            if (errorBody != null) {
                                                try {
                                                    genericFileUploadErrorResponse = (GenericFileUploadErrorResponse) new C6249w.b().m27077a(GenericFileUploadErrorResponse.Companion.getAdapter()).m27080d().m27071c(GenericFileUploadErrorResponse.class).fromJson(errorBody.getSource());
                                                } catch (Exception unused) {
                                                }
                                            }
                                            if (genericFileUploadErrorResponse == null) {
                                                b.C14038b c14038b = new b.C14038b(new GenericFileUploadErrorResponse.DocumentErrorResponse.UnknownError(null, null, null, 7, null));
                                                this.f16360A = C6015l.m26378a(interfaceC3922i);
                                                this.f16362t = C6015l.m26378a(list);
                                                this.f16363u = networkCallResult;
                                                this.f16364v = C6015l.m26378a(networkErrorInfo);
                                                this.f16365w = C6015l.m26378a(genericFileUploadErrorResponse);
                                                this.f16366x = 0;
                                                this.f16367y = 0;
                                                this.f16368z = 6;
                                            } else {
                                                b.C14038b c14038b2 = new b.C14038b(genericFileUploadErrorResponse.getErrors().get(0));
                                                this.f16360A = C6015l.m26378a(interfaceC3922i);
                                                this.f16362t = C6015l.m26378a(list);
                                                this.f16363u = networkCallResult;
                                                this.f16364v = C6015l.m26378a(networkErrorInfo);
                                                this.f16365w = C6015l.m26378a(genericFileUploadErrorResponse);
                                                this.f16366x = 0;
                                                this.f16367y = 0;
                                                this.f16368z = 5;
                                            }
                                        } else {
                                            b.a aVar3 = new b.a(networkErrorInfo);
                                            this.f16360A = C6015l.m26378a(interfaceC3922i);
                                            this.f16362t = C6015l.m26378a(list);
                                            this.f16363u = networkCallResult;
                                            this.f16364v = C6015l.m26378a(networkErrorInfo);
                                            this.f16366x = 0;
                                            this.f16367y = 0;
                                            this.f16368z = 7;
                                        }
                                        break;
                                    }
                                    return Unit.f28062a;
                                }
                            }
                        }
                        break;
                    } else {
                        a aVar4 = new a(C3882f.this, listM30220p, null);
                        this.f16360A = interfaceC3922i;
                        this.f16362t = C6015l.m26378a(listM30220p);
                        this.f16368z = 3;
                        obj = NetworkUtilsKt.enqueueVerificationRequestWithRetry(aVar4, this);
                        if (obj != objM24843e) {
                            list = listM30220p;
                            networkCallResult = (NetworkCallResult) obj;
                            c3882f = C3882f.this;
                            if (networkCallResult instanceof NetworkCallResult.Success) {
                                Object response2 = ((NetworkCallResult.Success) networkCallResult).getResponse();
                                if (!c3882f.dataCollector.getIsActive()) {
                                    it = listM19829g.iterator();
                                    while (it.hasNext()) {
                                        it2 = ((InterfaceC12208n) it.next()).mo47337j3().iterator();
                                        while (it2.hasNext()) {
                                            new File(((Frame) it2.next()).getAbsoluteFilePath()).delete();
                                        }
                                    }
                                }
                                cVar = b.c.f16339a;
                                this.f16360A = interfaceC3922i;
                                this.f16362t = C6015l.m26378a(list);
                                this.f16363u = networkCallResult;
                                this.f16364v = C6015l.m26378a(response2);
                                this.f16366x = 0;
                                this.f16367y = 0;
                                this.f16368z = 4;
                                if (interfaceC3922i.emit(cVar, this) != objM24843e) {
                                }
                            }
                            if (networkCallResult instanceof NetworkCallResult.Failure) {
                                networkErrorInfo = ((NetworkCallResult.Failure) networkCallResult).getNetworkErrorInfo();
                                if (!networkErrorInfo.isRecoverable()) {
                                }
                                b.a aVar5 = new b.a(networkErrorInfo);
                                this.f16360A = C6015l.m26378a(interfaceC3922i);
                                this.f16362t = C6015l.m26378a(list);
                                this.f16363u = networkCallResult;
                                this.f16364v = C6015l.m26378a(networkErrorInfo);
                                this.f16366x = 0;
                                this.f16367y = 0;
                                this.f16368z = 7;
                                break;
                            }
                            return Unit.f28062a;
                        }
                    }
                    return objM24843e;
                case 1:
                    listM30220p = (List) this.f16362t;
                    C13947o.m52701b(obj);
                    objM19852o = ((C13946n) obj).getValue();
                    thM52694e = C13946n.m52694e(objM19852o);
                    if (thM52694e != null) {
                        b.a aVar6 = new b.a(new InternalErrorInfo.UnknownErrorInfo("Error adding data to form."));
                        this.f16360A = C6015l.m26378a(interfaceC3922i);
                        this.f16362t = C6015l.m26378a(listM30220p);
                        this.f16363u = C6015l.m26378a(thM52694e);
                        this.f16366x = 0;
                        this.f16368z = 2;
                        break;
                    } else {
                        C13946n.m52690a(objM19852o);
                        a aVar7 = new a(C3882f.this, listM30220p, null);
                        this.f16360A = interfaceC3922i;
                        this.f16362t = C6015l.m26378a(listM30220p);
                        this.f16368z = 3;
                        obj = NetworkUtilsKt.enqueueVerificationRequestWithRetry(aVar7, this);
                        if (obj != objM24843e) {
                            list = listM30220p;
                            networkCallResult = (NetworkCallResult) obj;
                            c3882f = C3882f.this;
                            if (networkCallResult instanceof NetworkCallResult.Success) {
                                Object response3 = ((NetworkCallResult.Success) networkCallResult).getResponse();
                                if (!c3882f.dataCollector.getIsActive()) {
                                    it = listM19829g.iterator();
                                    while (it.hasNext()) {
                                        it2 = ((InterfaceC12208n) it.next()).mo47337j3().iterator();
                                        while (it2.hasNext()) {
                                            new File(((Frame) it2.next()).getAbsoluteFilePath()).delete();
                                        }
                                    }
                                }
                                cVar = b.c.f16339a;
                                this.f16360A = interfaceC3922i;
                                this.f16362t = C6015l.m26378a(list);
                                this.f16363u = networkCallResult;
                                this.f16364v = C6015l.m26378a(response3);
                                this.f16366x = 0;
                                this.f16367y = 0;
                                this.f16368z = 4;
                                if (interfaceC3922i.emit(cVar, this) != objM24843e) {
                                }
                            }
                            if (networkCallResult instanceof NetworkCallResult.Failure) {
                                networkErrorInfo = ((NetworkCallResult.Failure) networkCallResult).getNetworkErrorInfo();
                                if (!networkErrorInfo.isRecoverable()) {
                                }
                                b.a aVar8 = new b.a(networkErrorInfo);
                                this.f16360A = C6015l.m26378a(interfaceC3922i);
                                this.f16362t = C6015l.m26378a(list);
                                this.f16363u = networkCallResult;
                                this.f16364v = C6015l.m26378a(networkErrorInfo);
                                this.f16366x = 0;
                                this.f16367y = 0;
                                this.f16368z = 7;
                                break;
                            }
                            return Unit.f28062a;
                        }
                    }
                    return objM24843e;
                case 2:
                    C13947o.m52701b(obj);
                    return Unit.f28062a;
                case 3:
                    listM30220p = (List) this.f16362t;
                    C13947o.m52701b(obj);
                    list = listM30220p;
                    networkCallResult = (NetworkCallResult) obj;
                    c3882f = C3882f.this;
                    if (networkCallResult instanceof NetworkCallResult.Success) {
                        Object response4 = ((NetworkCallResult.Success) networkCallResult).getResponse();
                        if (!c3882f.dataCollector.getIsActive()) {
                            it = listM19829g.iterator();
                            while (it.hasNext()) {
                                it2 = ((InterfaceC12208n) it.next()).mo47337j3().iterator();
                                while (it2.hasNext()) {
                                    new File(((Frame) it2.next()).getAbsoluteFilePath()).delete();
                                }
                            }
                        }
                        cVar = b.c.f16339a;
                        this.f16360A = interfaceC3922i;
                        this.f16362t = C6015l.m26378a(list);
                        this.f16363u = networkCallResult;
                        this.f16364v = C6015l.m26378a(response4);
                        this.f16366x = 0;
                        this.f16367y = 0;
                        this.f16368z = 4;
                        if (interfaceC3922i.emit(cVar, this) != objM24843e) {
                        }
                        return objM24843e;
                    }
                    if (networkCallResult instanceof NetworkCallResult.Failure) {
                        networkErrorInfo = ((NetworkCallResult.Failure) networkCallResult).getNetworkErrorInfo();
                        if (!networkErrorInfo.isRecoverable()) {
                        }
                        b.a aVar9 = new b.a(networkErrorInfo);
                        this.f16360A = C6015l.m26378a(interfaceC3922i);
                        this.f16362t = C6015l.m26378a(list);
                        this.f16363u = networkCallResult;
                        this.f16364v = C6015l.m26378a(networkErrorInfo);
                        this.f16366x = 0;
                        this.f16367y = 0;
                        this.f16368z = 7;
                        break;
                    }
                    return Unit.f28062a;
                case 4:
                    networkCallResult = (NetworkCallResult) this.f16363u;
                    list = (List) this.f16362t;
                    C13947o.m52701b(obj);
                    if (networkCallResult instanceof NetworkCallResult.Failure) {
                        networkErrorInfo = ((NetworkCallResult.Failure) networkCallResult).getNetworkErrorInfo();
                        if (!networkErrorInfo.isRecoverable()) {
                        }
                        b.a aVar10 = new b.a(networkErrorInfo);
                        this.f16360A = C6015l.m26378a(interfaceC3922i);
                        this.f16362t = C6015l.m26378a(list);
                        this.f16363u = networkCallResult;
                        this.f16364v = C6015l.m26378a(networkErrorInfo);
                        this.f16366x = 0;
                        this.f16367y = 0;
                        this.f16368z = 7;
                        break;
                    }
                    return Unit.f28062a;
                case 5:
                case 6:
                case 7:
                    C13947o.m52701b(obj);
                    return Unit.f28062a;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super b> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((e) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C3882f(@NotNull Context context, @NotNull String sessionToken, @NotNull String inquiryId, @NotNull String fromStep, @NotNull String fromComponent, @NotNull InterfaceC3224b service, @Nullable GovernmentIdRequestArguments governmentIdRequestArguments, @NotNull InterfaceC0925a dataCollector, @NotNull InterfaceC11070a fallbackModeManager, @NotNull InterfaceC5419a imageHelper, @Nullable String str, @NotNull C11060v cameraProperties, @NotNull InterfaceC13301a cameraStatsManager, @NotNull TrackingEventsLogger trackingEventsLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
        Intrinsics.checkNotNullParameter(fromStep, "fromStep");
        Intrinsics.checkNotNullParameter(fromComponent, "fromComponent");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(dataCollector, "dataCollector");
        Intrinsics.checkNotNullParameter(fallbackModeManager, "fallbackModeManager");
        Intrinsics.checkNotNullParameter(imageHelper, "imageHelper");
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        Intrinsics.checkNotNullParameter(cameraStatsManager, "cameraStatsManager");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        this.context = context;
        this.sessionToken = sessionToken;
        this.inquiryId = inquiryId;
        this.fromStep = fromStep;
        this.fromComponent = fromComponent;
        this.service = service;
        this.governmentIdRequestArguments = governmentIdRequestArguments;
        this.dataCollector = dataCollector;
        this.fallbackModeManager = fallbackModeManager;
        this.imageHelper = imageHelper;
        this.webRtcObjectId = str;
        this.cameraProperties = cameraProperties;
        this.cameraStatsManager = cameraStatsManager;
        this.trackingEventsLogger = trackingEventsLogger;
    }

    /* JADX INFO: renamed from: p */
    public static final List<C8391c0.c> m19851p(GovernmentIdRequestArguments governmentIdRequestArguments, List<Frame> list) {
        ArrayList arrayList = new ArrayList();
        for (Frame frame : list) {
            C7229u.m30254z(arrayList, C7218o.m30201d(C8391c0.c.INSTANCE.m34242c("data[attributes][fields][" + governmentIdRequestArguments.getFieldKeyDocument() + "][files][][frames][]", new File(frame.getAbsoluteFilePath()).getName(), AbstractC8399g0.INSTANCE.m34414b(new File(frame.getAbsoluteFilePath()), C8389b0.INSTANCE.m34190b(frame.getMimeType())))));
        }
        return arrayList;
    }

    @Override // p277ln.InterfaceC7633o
    /* JADX INFO: renamed from: a */
    public boolean mo16662a(@NotNull InterfaceC7633o<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return (otherWorker instanceof C3882f) && Intrinsics.m30301c(this.sessionToken, ((C3882f) otherWorker).sessionToken);
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: b */
    public boolean mo16663b(@NotNull InterfaceC7689j<?> interfaceC7689j) {
        return super.mo16663b(interfaceC7689j);
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: c */
    public boolean mo16664c(@NotNull InterfaceC7689j<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return (otherWorker instanceof C3882f) && Intrinsics.m30301c(this.sessionToken, ((C3882f) otherWorker).sessionToken);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x031d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0347  */
    /* JADX WARN: Code duplicated, block: B:51:0x0366  */
    /* JADX WARN: Code duplicated, block: B:53:0x03b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:60:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:62:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:64:0x0410  */
    /* JADX WARN: Code duplicated, block: B:66:0x0413  */
    /* JADX WARN: Code duplicated, block: B:68:0x0416  */
    /* JADX WARN: Code duplicated, block: B:69:0x0419  */
    /* JADX WARN: Code duplicated, block: B:71:0x041f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0422  */
    /* JADX WARN: Code duplicated, block: B:75:0x0477  */
    /* JADX WARN: Code duplicated, block: B:77:0x0480  */
    /* JADX WARN: Code duplicated, block: B:79:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:83:0x050a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x031d -> B:47:0x033f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x03b4 -> B:12:0x008c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x03d5 -> B:61:0x03e1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: o */
    public final java.lang.Object m19852o(p081dp.GovernmentIdRequestArguments r31, java.util.List<mv.C8391c0.c> r32, sn.C11060v r33, eu.InterfaceC4681b<? super p634zt.C13946n<p638kotlin.Unit>> r34) {
        /*
            Method dump skipped, instruction units count: 1488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p081dp.C3882f.m19852o(dp.c, java.util.List, sn.v, eu.b):java.lang.Object");
    }

    @Override // p277ln.InterfaceC7633o, ls.InterfaceC7689j
    @NotNull
    public InterfaceC3920h<b> run() {
        return C3924j.m20022w(new e(null));
    }
}
