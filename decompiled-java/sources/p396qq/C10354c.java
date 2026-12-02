package p396qq;

import android.content.Context;
import ar.InterfaceC0925a;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import eu.InterfaceC4681b;
import fr.InterfaceC5419a;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import hu.C6362b;
import hu.InterfaceC6361a;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import ls.InterfaceC7689j;
import mq.AbstractC8181b0;
import mq.InterfaceC8359z0;
import mv.AbstractC8399g0;
import mv.C8389b0;
import mv.C8391c0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p277ln.InterfaceC7633o;
import p368pq.C10102a;
import p428rq.C10799b;
import p445sw.C11157x;
import p568xn.EnumC12881a;
import p599yn.InterfaceC13301a;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7209j0;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;
import p638kotlin.text.StringsKt;
import sn.C11060v;
import so.InterfaceC11070a;

/* JADX INFO: renamed from: qq.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0004A+->BË\u0001\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\u000e\b\u0001\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0006\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\b\b\u0001\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\n\b\u0001\u0010\"\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010$\u001a\u00020#\u0012\b\b\u0001\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u001b\u0010+\u001a\u00020*2\n\u0010)\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b+\u0010,J\u001b\u0010-\u001a\u00020*2\n\u0010)\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\b\u0012\u0004\u0012\u00020\u00020/H\u0016¢\u0006\u0004\b0\u00101J0\u0010:\u001a\b\u0012\u0004\u0012\u00020908*\u0002022\u0006\u00104\u001a\u0002032\f\u00107\u001a\b\u0012\u0004\u0012\u00020605H\u0082@¢\u0006\u0004\b:\u0010;J!\u0010<\u001a\u000209*\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b<\u0010=R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010@R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010@R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010@R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010@R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010@R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010@R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010\"\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010@R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^¨\u0006_"}, m29992d2 = {"Lqq/c;", "Lln/o;", "Lqq/c$d;", "Lls/j;", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "sessionToken", "inquiryId", "Lmq/z0;", "selfieType", BuildConfig.FLAVOR, "Lmq/b0;", "selfies", "Lqq/a;", "service", "fromStep", "fromComponent", "fieldKeySelfie", "Lar/a;", "dataCollector", "Lso/a;", "fallbackModeManager", "Lfr/a;", "imageHelper", "webRtcObjectId", "Lsn/v;", "cameraProperties", "Lyn/a;", "cameraStatsManager", BuildConfig.FLAVOR, "startSelfieTimestamp", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "fileUploadUrl", "Lpq/a;", "directFileUploader", "Lrq/b;", "selfiePoseManager", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lmq/z0;Ljava/util/List;Lqq/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lar/a;Lso/a;Lfr/a;Ljava/lang/String;Lsn/v;Lyn/a;JLcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;Ljava/lang/String;Lpq/a;Lrq/b;)V", "otherWorker", BuildConfig.FLAVOR, "a", "(Lln/o;)Z", "c", "(Lls/j;)Z", "Ldv/h;", "run", "()Ldv/h;", "Ljava/io/File;", "Lqq/c$b;", "fileType", BuildConfig.FLAVOR, "Lmv/c0$c;", "bodyParts", "Lzt/n;", BuildConfig.FLAVOR, "y", "(Ljava/io/File;Lqq/c$b;Ljava/util/List;Leu/b;)Ljava/lang/Object;", "x", "(Lar/a;Ljava/util/List;)V", "b", "Landroid/content/Context;", "Ljava/lang/String;", "d", "e", "Lmq/z0;", "f", "Ljava/util/List;", "g", "Lqq/a;", "h", "i", "j", "k", "Lar/a;", "l", "Lso/a;", "m", "Lfr/a;", "n", "o", "Lsn/v;", "p", "Lyn/a;", "q", "J", "r", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "s", "t", "Lpq/a;", "u", "Lrq/b;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10354c implements InterfaceC7633o<d>, InterfaceC7689j<d> {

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
    public final InterfaceC8359z0 selfieType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC8181b0> selfies;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC10352a service;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final String fromStep;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String fromComponent;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String fieldKeySelfie;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0925a dataCollector;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11070a fallbackModeManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5419a imageHelper;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    public final String webRtcObjectId;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final C11060v cameraProperties;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13301a cameraStatsManager;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final long startSelfieTimestamp;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @Nullable
    public final String fileUploadUrl;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final C10102a directFileUploader;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final C10799b selfiePoseManager;

    /* JADX INFO: renamed from: qq.c$a */
    @Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0089\u0001\u0010\u0016\u001a\u00020\u00152\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\u0011\u001a\u00020\u00102\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018À\u0006\u0003"}, m29992d2 = {"Lqq/c$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "sessionToken", "inquiryId", "fromComponent", "fromStep", "Lmq/z0;", "selfieType", "fieldKeySelfie", BuildConfig.FLAVOR, "Lmq/b0;", "selfies", "webRtcObjectId", "Lsn/v;", "cameraProperties", BuildConfig.FLAVOR, "startSelfieTimestamp", "fileUploadUrl", "Lrq/b;", "selfiePoseManager", "Lqq/c;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmq/z0;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lsn/v;JLjava/lang/String;Lrq/b;)Lqq/c;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        @NotNull
        /* JADX INFO: renamed from: a */
        C10354c mo41388a(@NotNull String sessionToken, @NotNull String inquiryId, @NotNull String fromComponent, @NotNull String fromStep, @NotNull InterfaceC8359z0 selfieType, @NotNull String fieldKeySelfie, @NotNull List<? extends AbstractC8181b0> selfies, @Nullable String webRtcObjectId, @NotNull C11060v cameraProperties, long startSelfieTimestamp, @Nullable String fileUploadUrl, @NotNull C10799b selfiePoseManager);
    }

    /* JADX INFO: renamed from: qq.c$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m29992d2 = {"Lqq/c$b;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum b {
        IMAGE,
        VIDEO;


        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ InterfaceC6361a f39051d = C6362b.m27375a(m41389a());
    }

    /* JADX INFO: renamed from: qq.c$c */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"Lqq/c$c;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "<init>", "()V", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c extends RuntimeException {
        public c() {
            super("File upload returned invalid response.");
        }
    }

    /* JADX INFO: renamed from: qq.c$d */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m29992d2 = {"Lqq/c$d;", BuildConfig.FLAVOR, "<init>", "()V", "b", "a", "Lqq/c$d$a;", "Lqq/c$d$b;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class d {

        /* JADX INFO: renamed from: qq.c$d$a, reason: from toString */
        @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Lqq/c$d$a;", "Lqq/c$d;", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "cause", "<init>", "(Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "()Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class Error extends d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final InternalErrorInfo cause;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull InternalErrorInfo cause) {
                super(null);
                Intrinsics.checkNotNullParameter(cause, "cause");
                this.cause = cause;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final InternalErrorInfo getCause() {
                return this.cause;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.m30301c(this.cause, ((Error) other).cause);
            }

            public int hashCode() {
                return this.cause.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(cause=" + this.cause + ")";
            }
        }

        /* JADX INFO: renamed from: qq.c$d$b */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lqq/c$d$b;", "Lqq/c$d;", "<init>", "()V", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class b extends d {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final b f39053a = new b();

            public b() {
                super(null);
            }
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public d() {
        }
    }

    /* JADX INFO: renamed from: qq.c$e */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39054a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f39054a = iArr;
        }
    }

    /* JADX INFO: renamed from: qq.c$f */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Lqq/c$d;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.network.SubmitVerificationWorker$run$1", m26366f = "SubmitVerificationWorker.kt", m26367l = {85, 87, 167, 172, 174, 197, MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, 324, 346, 347, 349, 350}, m26368m = "invokeSuspend")
    public static final class f extends AbstractC6016m implements Function2<InterfaceC3922i<? super d>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public Object f39055A;

        /* JADX INFO: renamed from: B */
        public Object f39056B;

        /* JADX INFO: renamed from: C */
        public Object f39057C;

        /* JADX INFO: renamed from: D */
        public Object f39058D;

        /* JADX INFO: renamed from: E */
        public Object f39059E;

        /* JADX INFO: renamed from: F */
        public int f39060F;

        /* JADX INFO: renamed from: G */
        public int f39061G;

        /* JADX INFO: renamed from: H */
        public int f39062H;

        /* JADX INFO: renamed from: I */
        public int f39063I;

        /* JADX INFO: renamed from: J */
        public int f39064J;

        /* JADX INFO: renamed from: K */
        public /* synthetic */ Object f39065K;

        /* JADX INFO: renamed from: t */
        public Object f39067t;

        /* JADX INFO: renamed from: u */
        public Object f39068u;

        /* JADX INFO: renamed from: v */
        public Object f39069v;

        /* JADX INFO: renamed from: w */
        public Object f39070w;

        /* JADX INFO: renamed from: x */
        public Object f39071x;

        /* JADX INFO: renamed from: y */
        public Object f39072y;

        /* JADX INFO: renamed from: z */
        public Object f39073z;

        /* JADX INFO: renamed from: qq.c$f$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lsw/x;", BuildConfig.FLAVOR, "<anonymous>", "()Lsw/x;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.network.SubmitVerificationWorker$run$1$2", m26366f = "SubmitVerificationWorker.kt", m26367l = {326, 331}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function1<InterfaceC4681b<? super C11157x<? extends Object>>, Object> {

            /* JADX INFO: renamed from: t */
            public int f39074t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C10354c f39075u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ List<C8391c0.c> f39076v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C10354c c10354c, List<C8391c0.c> list, InterfaceC4681b<? super a> interfaceC4681b) {
                super(1, interfaceC4681b);
                this.f39075u = c10354c;
                this.f39076v = list;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f39075u, this.f39076v, interfaceC4681b);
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
                int i10 = this.f39074t;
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
                if (this.f39075u.fallbackModeManager.mo42453b()) {
                    InterfaceC11070a interfaceC11070a = this.f39075u.fallbackModeManager;
                    String str = this.f39075u.sessionToken;
                    List<C8391c0.c> list = this.f39076v;
                    this.f39074t = 1;
                    obj = interfaceC11070a.mo42452a(str, list, this);
                } else {
                    InterfaceC10352a interfaceC10352a = this.f39075u.service;
                    String str2 = this.f39075u.sessionToken;
                    String str3 = this.f39075u.inquiryId;
                    List<C8391c0.c> list2 = this.f39076v;
                    this.f39074t = 2;
                    obj = interfaceC10352a.m41361b(str2, str3, list2, this);
                }
                return objM24843e;
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC4681b<? super C11157x<? extends Object>> interfaceC4681b) {
                return ((a) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX INFO: renamed from: qq.c$f$b */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f39077a;

            /* JADX INFO: renamed from: b */
            public static final /* synthetic */ int[] f39078b;

            static {
                int[] iArr = new int[EnumC12881a.values().length];
                try {
                    iArr[EnumC12881a.Center.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC12881a.Left.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC12881a.Right.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC12881a.Up.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC12881a.Down.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f39077a = iArr;
                int[] iArr2 = new int[C11060v.b.values().length];
                try {
                    iArr2[C11060v.b.Unknown.ordinal()] = 1;
                } catch (NoSuchFieldError unused6) {
                }
                f39078b = iArr2;
            }
        }

        public f(InterfaceC4681b<? super f> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            f fVar = C10354c.this.new f(interfaceC4681b);
            fVar.f39065K = obj;
            return fVar;
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0642  */
        /* JADX WARN: Code duplicated, block: B:103:0x0645  */
        /* JADX WARN: Code duplicated, block: B:23:0x02b8  */
        /* JADX WARN: Code duplicated, block: B:25:0x02e0  */
        /* JADX WARN: Code duplicated, block: B:28:0x031a  */
        /* JADX WARN: Code duplicated, block: B:31:0x032a  */
        /* JADX WARN: Code duplicated, block: B:36:0x0379  */
        /* JADX WARN: Code duplicated, block: B:38:0x0390  */
        /* JADX WARN: Code duplicated, block: B:40:0x0393  */
        /* JADX WARN: Code duplicated, block: B:42:0x0396  */
        /* JADX WARN: Code duplicated, block: B:44:0x0399  */
        /* JADX WARN: Code duplicated, block: B:46:0x039c  */
        /* JADX WARN: Code duplicated, block: B:47:0x039f  */
        /* JADX WARN: Code duplicated, block: B:49:0x03a5  */
        /* JADX WARN: Code duplicated, block: B:50:0x03a8  */
        /* JADX WARN: Code duplicated, block: B:51:0x03ab  */
        /* JADX WARN: Code duplicated, block: B:52:0x03ae  */
        /* JADX WARN: Code duplicated, block: B:55:0x03bf  */
        /* JADX WARN: Code duplicated, block: B:57:0x03c2  */
        /* JADX WARN: Code duplicated, block: B:59:0x03c5  */
        /* JADX WARN: Code duplicated, block: B:61:0x03c8  */
        /* JADX WARN: Code duplicated, block: B:63:0x03cb  */
        /* JADX WARN: Code duplicated, block: B:64:0x03ce  */
        /* JADX WARN: Code duplicated, block: B:66:0x03d4  */
        /* JADX WARN: Code duplicated, block: B:67:0x03d7  */
        /* JADX WARN: Code duplicated, block: B:68:0x03da  */
        /* JADX WARN: Code duplicated, block: B:69:0x03dd  */
        /* JADX WARN: Code duplicated, block: B:72:0x040f  */
        /* JADX WARN: Code duplicated, block: B:73:0x0412  */
        /* JADX WARN: Code duplicated, block: B:76:0x041b  */
        /* JADX WARN: Code duplicated, block: B:81:0x049d  */
        /* JADX WARN: Code duplicated, block: B:85:0x0556  */
        /* JADX WARN: Code duplicated, block: B:88:0x056d  */
        /* JADX WARN: Code duplicated, block: B:90:0x0571  */
        /* JADX WARN: Code duplicated, block: B:93:0x05cf  */
        /* JADX WARN: Code duplicated, block: B:95:0x05d6  */
        /* JADX WARN: Code duplicated, block: B:97:0x05ea  */
        /* JADX WARN: Code duplicated, block: B:98:0x05ed  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x0648 -> B:105:0x0650). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:115:0x0723 -> B:132:0x07db). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:130:0x07d5 -> B:131:0x07d8). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gu.AbstractC6004a
        public final java.lang.Object invokeSuspend(java.lang.Object r41) {
            /*
                Method dump skipped, instruction units count: 3242
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p396qq.C10354c.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super d> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((f) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: qq.c$g */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.network.SubmitVerificationWorker", m26366f = "SubmitVerificationWorker.kt", m26367l = {367, 368}, m26368m = "uploadIfNeededAndAddFileToBody-BWLJW6A")
    public static final class g extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f39079t;

        /* JADX INFO: renamed from: u */
        public Object f39080u;

        /* JADX INFO: renamed from: v */
        public Object f39081v;

        /* JADX INFO: renamed from: w */
        public Object f39082w;

        /* JADX INFO: renamed from: x */
        public /* synthetic */ Object f39083x;

        /* JADX INFO: renamed from: z */
        public int f39085z;

        public g(InterfaceC4681b<? super g> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f39083x = obj;
            this.f39085z |= Integer.MIN_VALUE;
            Object objM41387y = C10354c.this.m41387y(null, null, null, this);
            return objM41387y == C5447c.m24843e() ? objM41387y : C13946n.m52690a(objM41387y);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C10354c(@NotNull Context context, @NotNull String sessionToken, @NotNull String inquiryId, @NotNull InterfaceC8359z0 selfieType, @NotNull List<? extends AbstractC8181b0> selfies, @NotNull InterfaceC10352a service, @NotNull String fromStep, @NotNull String fromComponent, @NotNull String fieldKeySelfie, @NotNull InterfaceC0925a dataCollector, @NotNull InterfaceC11070a fallbackModeManager, @NotNull InterfaceC5419a imageHelper, @Nullable String str, @NotNull C11060v cameraProperties, @NotNull InterfaceC13301a cameraStatsManager, long j10, @NotNull TrackingEventsLogger trackingEventsLogger, @Nullable String str2, @NotNull C10102a directFileUploader, @NotNull C10799b selfiePoseManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
        Intrinsics.checkNotNullParameter(selfieType, "selfieType");
        Intrinsics.checkNotNullParameter(selfies, "selfies");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(fromStep, "fromStep");
        Intrinsics.checkNotNullParameter(fromComponent, "fromComponent");
        Intrinsics.checkNotNullParameter(fieldKeySelfie, "fieldKeySelfie");
        Intrinsics.checkNotNullParameter(dataCollector, "dataCollector");
        Intrinsics.checkNotNullParameter(fallbackModeManager, "fallbackModeManager");
        Intrinsics.checkNotNullParameter(imageHelper, "imageHelper");
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        Intrinsics.checkNotNullParameter(cameraStatsManager, "cameraStatsManager");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        Intrinsics.checkNotNullParameter(directFileUploader, "directFileUploader");
        Intrinsics.checkNotNullParameter(selfiePoseManager, "selfiePoseManager");
        this.context = context;
        this.sessionToken = sessionToken;
        this.inquiryId = inquiryId;
        this.selfieType = selfieType;
        this.selfies = selfies;
        this.service = service;
        this.fromStep = fromStep;
        this.fromComponent = fromComponent;
        this.fieldKeySelfie = fieldKeySelfie;
        this.dataCollector = dataCollector;
        this.fallbackModeManager = fallbackModeManager;
        this.imageHelper = imageHelper;
        this.webRtcObjectId = str;
        this.cameraProperties = cameraProperties;
        this.cameraStatsManager = cameraStatsManager;
        this.startSelfieTimestamp = j10;
        this.trackingEventsLogger = trackingEventsLogger;
        this.fileUploadUrl = str2;
        this.directFileUploader = directFileUploader;
        this.selfiePoseManager = selfiePoseManager;
    }

    @Override // p277ln.InterfaceC7633o
    /* JADX INFO: renamed from: a */
    public boolean mo16662a(@NotNull InterfaceC7633o<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return (otherWorker instanceof C10354c) && Intrinsics.m30301c(this.sessionToken, ((C10354c) otherWorker).sessionToken);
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
        return (otherWorker instanceof C10354c) && Intrinsics.m30301c(this.sessionToken, ((C10354c) otherWorker).sessionToken);
    }

    @Override // p277ln.InterfaceC7633o, ls.InterfaceC7689j
    @NotNull
    public InterfaceC3920h<d> run() {
        return C3924j.m20022w(new f(null));
    }

    /* JADX INFO: renamed from: x */
    public final void m41386x(InterfaceC0925a interfaceC0925a, List<? extends AbstractC8181b0> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof AbstractC8181b0.SelfieImage) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(C7285d.m30408c(C7209j0.m30112f(C7222q.m30228u(arrayList, 10)), 16));
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            linkedHashMap.put(((AbstractC8181b0.SelfieImage) obj2).getPose(), obj2);
        }
        interfaceC0925a.mo5428c(new SelfieStepData(this.fromStep, (AbstractC8181b0) linkedHashMap.get(EnumC12881a.Center), (AbstractC8181b0) linkedHashMap.get(EnumC12881a.Left), (AbstractC8181b0) linkedHashMap.get(EnumC12881a.Right), (AbstractC8181b0) linkedHashMap.get(EnumC12881a.Up), (AbstractC8181b0) linkedHashMap.get(EnumC12881a.Down)));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:36:0x0163  */
    /* JADX WARN: Code duplicated, block: B:38:0x016c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x00cf, please report this as an issue */
    /* JADX INFO: renamed from: y */
    public final Object m41387y(File file, b bVar, List<C8391c0.c> list, InterfaceC4681b<? super C13946n<Unit>> interfaceC4681b) {
        g gVar;
        String str;
        Object obj;
        List<C8391c0.c> list2;
        b bVar2;
        File file2;
        Object objM40322a;
        List<C8391c0.c> list3;
        Throwable thM52694e;
        if (interfaceC4681b instanceof g) {
            gVar = (g) interfaceC4681b;
            int i10 = gVar.f39085z;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f39085z = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC4681b);
            }
        } else {
            gVar = new g(interfaceC4681b);
        }
        Object obj2 = gVar.f39083x;
        Object objM24843e = C5447c.m24843e();
        int i11 = gVar.f39085z;
        if (i11 == 0) {
            C13947o.m52701b(obj2);
            String str2 = this.fileUploadUrl;
            if (str2 != null && !StringsKt.m30512p0(str2) && bVar != b.VIDEO) {
                C10102a c10102a = this.directFileUploader;
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                String str3 = this.fileUploadUrl;
                gVar.f39079t = C6015l.m26378a(file);
                gVar.f39080u = C6015l.m26378a(bVar);
                gVar.f39081v = list;
                gVar.f39082w = C6015l.m26378a(file);
                gVar.f39085z = 1;
                Object objM40305i = c10102a.m40305i(absolutePath, str3, gVar);
                if (objM40305i != objM24843e) {
                    obj = objM40305i;
                    list2 = list;
                    bVar2 = bVar;
                    file2 = file;
                }
                return objM24843e;
            }
            AbstractC8399g0.Companion companion = AbstractC8399g0.INSTANCE;
            C8389b0.Companion companion2 = C8389b0.INSTANCE;
            int i12 = e.f39054a[bVar.ordinal()];
            if (i12 == 1) {
                str = "image/*";
            } else {
                if (i12 != 2) {
                    throw new C13944l();
                }
                str = "video/*";
            }
            AbstractC8399g0 abstractC8399g0M34414b = companion.m34414b(file, companion2.m34190b(str));
            C6005b.m26361a(list.add(C8391c0.c.INSTANCE.m34242c("data[attributes][fields][" + this.fieldKeySelfie + "][files][][frames][]", file.getName(), abstractC8399g0M34414b)));
            C13946n.Companion companion3 = C13946n.INSTANCE;
            return C13946n.m52691b(Unit.f28062a);
        }
        if (i11 == 1) {
            File file3 = (File) gVar.f39082w;
            List<C8391c0.c> list4 = (List) gVar.f39081v;
            b bVar3 = (b) gVar.f39080u;
            File file4 = (File) gVar.f39079t;
            C13947o.m52701b(obj2);
            file2 = file3;
            file = file4;
            obj = obj2;
            list2 = list4;
            bVar2 = bVar3;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list3 = (List) gVar.f39081v;
            C13947o.m52701b(obj2);
            objM40322a = ((C13946n) obj2).getValue();
        }
        if (C13946n.m52697h(objM40322a)) {
            C10102a.UploadResult dVar = (C10102a.UploadResult) objM40322a;
            C8391c0.c.Companion companion4 = C8391c0.c.INSTANCE;
            list3.addAll(C7220p.m30218n(companion4.m34241b("data[attributes][fields][" + this.fieldKeySelfie + "][files][][frames][][fileName]", dVar.getFileName()), companion4.m34241b("data[attributes][fields][" + this.fieldKeySelfie + "][files][][frames][][fileKey]", dVar.getFileKey()), companion4.m34241b("data[attributes][fields][" + this.fieldKeySelfie + "][files][][frames][][fileContentType]", dVar.getFileContentType()), companion4.m34241b("data[attributes][fields][" + this.fieldKeySelfie + "][files][][frames][][fileByteSize]", String.valueOf(dVar.getFileByteSize()))));
        }
        thM52694e = C13946n.m52694e(objM40322a);
        if (thM52694e != null) {
            return C13946n.m52691b(C13947o.m52700a(thM52694e));
        }
        C13946n.m52690a(objM40322a);
        C13946n.Companion companion5 = C13946n.INSTANCE;
        return C13946n.m52691b(Unit.f28062a);
        gVar.f39079t = C6015l.m26378a(file);
        gVar.f39080u = C6015l.m26378a(bVar2);
        gVar.f39081v = list2;
        gVar.f39082w = C6015l.m26378a(file2);
        gVar.f39085z = 2;
        objM40322a = ((C10102a.e) obj).m40322a(gVar);
        if (objM40322a != objM24843e) {
            list3 = list2;
            if (C13946n.m52697h(objM40322a)) {
                C10102a.UploadResult dVar2 = (C10102a.UploadResult) objM40322a;
                C8391c0.c.Companion companion6 = C8391c0.c.INSTANCE;
                list3.addAll(C7220p.m30218n(companion6.m34241b("data[attributes][fields][" + this.fieldKeySelfie + "][files][][frames][][fileName]", dVar2.getFileName()), companion6.m34241b("data[attributes][fields][" + this.fieldKeySelfie + "][files][][frames][][fileKey]", dVar2.getFileKey()), companion6.m34241b("data[attributes][fields][" + this.fieldKeySelfie + "][files][][frames][][fileContentType]", dVar2.getFileContentType()), companion6.m34241b("data[attributes][fields][" + this.fieldKeySelfie + "][files][][frames][][fileByteSize]", String.valueOf(dVar2.getFileByteSize()))));
            }
            thM52694e = C13946n.m52694e(objM40322a);
            if (thM52694e != null) {
                return C13946n.m52691b(C13947o.m52700a(thM52694e));
            }
            C13946n.m52690a(objM40322a);
            C13946n.Companion companion7 = C13946n.INSTANCE;
            return C13946n.m52691b(Unit.f28062a);
        }
        return objM24843e;
    }
}
