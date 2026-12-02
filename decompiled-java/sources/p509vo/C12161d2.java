package p509vo;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.governmentid.network.AutoClassifyWorker;
import com.withpersona.sdk2.inquiry.governmentid.video_capture.VideoCaptureConfig;
import com.withpersona.sdk2.inquiry.network.core.GenericFileUploadErrorResponse;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.network.dto.PendingPageTextPosition;
import com.withpersona.sdk2.inquiry.network.dto.government_id.CaptureOptionNativeMobile;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import com.withpersona.sdk2.inquiry.tracking.model.GovIdCaptureButtonType;
import com.withpersona.sdk2.inquiry.tracking.model.GovIdCaptureState;
import com.withpersona.sdk2.inquiry.tracking.model.GovernmentIdButtonEventData;
import com.withpersona.sdk2.inquiry.tracking.model.GovernmentIdStateEventData;
import eu.InterfaceC4681b;
import gr.C5995b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import ir.C6663a;
import ir.C6664b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kr.C7361m;
import kr.EnumC7360l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1021p0;
import p032bp.C1380a;
import p081dp.C3882f;
import p081dp.EnumC3881e;
import p083dr.AbstractC3894i;
import p083dr.C3888c;
import p083dr.InterfaceC3893h;
import p115ew.C4728h;
import p137fq.C5415y1;
import p140fu.C5447c;
import p201ip.C6634j;
import p201ip.C6636l;
import p201ip.C6646v;
import p201ip.EnumC6648x;
import p226jq.C6910g;
import p265l6.InterfaceC7468s;
import p277ln.AbstractC7629k;
import p277ln.AbstractC7636r;
import p277ln.C7641w;
import p277ln.C7644z;
import p277ln.InterfaceC7626h;
import p277ln.Snapshot;
import p313nn.C8804m;
import p313nn.C8809r;
import p346or.C9766b;
import p426rn.AlertContainerScreen;
import p539wo.C12637a;
import p539wo.C12655o;
import p571xq.C12928g;
import p575xu.InterfaceC12969c;
import p599yn.InterfaceC13301a;
import p600yo.C13343t0;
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
import p638kotlin.jvm.internal.C7245a;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import sn.C11042m;
import sn.C11060v;

/* JADX INFO: renamed from: vo.d2 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00012\u00020\u0005:\u0002VXBy\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#JC\u0010(\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u00032\"\u0010'\u001a\u001e0&R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\b(\u0010)J;\u0010,\u001a\u00020+2\"\u0010'\u001a\u001e0&R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00012\u0006\u0010*\u001a\u00020\u0004H\u0002¢\u0006\u0004\b,\u0010-J-\u00101\u001a\u00020+2\u001c\u00100\u001a\u00180.R\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040/H\u0002¢\u0006\u0004\b1\u00102J\u001b\u00104\u001a\u000203*\u00020\u00052\u0006\u0010%\u001a\u00020\u0003H\u0002¢\u0006\u0004\b4\u00105J!\u00109\u001a\b\u0012\u0004\u0012\u00020\u000508*\u00020\u00052\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b9\u0010:J\u0013\u0010<\u001a\u00020;*\u00020\u0003H\u0002¢\u0006\u0004\b<\u0010=J\u0015\u0010>\u001a\u0004\u0018\u000106*\u00020\u0003H\u0002¢\u0006\u0004\b>\u0010?J-\u0010E\u001a\u000206*\u00020@2\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u0002062\b\u0010D\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\bE\u0010FJ-\u0010G\u001a\u000206*\u00020@2\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u0002062\b\u0010D\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\bG\u0010FJ-\u0010H\u001a\u000206*\u00020@2\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u0002062\b\u0010D\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\bH\u0010FJ\u001b\u0010I\u001a\u000206*\u00020@2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bI\u0010JJ\u001b\u0010K\u001a\u000206*\u00020@2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bK\u0010JJ\u0017\u0010M\u001a\u00020;2\u0006\u0010L\u001a\u00020\u0003H\u0002¢\u0006\u0004\bM\u0010=J!\u0010Q\u001a\u00020\u00032\u0006\u0010N\u001a\u00020\u00022\b\u0010P\u001a\u0004\u0018\u00010OH\u0016¢\u0006\u0004\bQ\u0010RJC\u0010S\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u00032\"\u0010'\u001a\u001e0&R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0016¢\u0006\u0004\bS\u0010)J\u0019\u0010T\u001a\u0004\u0018\u00010O2\u0006\u0010L\u001a\u00020\u0003H\u0016¢\u0006\u0004\bT\u0010UR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010u\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR \u0010y\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010x¨\u0006z"}, m29992d2 = {"Lvo/d2;", "Lln/k;", "Lvo/d2$a;", "Lvo/j0;", "Lvo/d2$b;", BuildConfig.FLAVOR, "Landroid/content/Context;", "applicationContext", "Ll6/s;", "imageLoader", "Ldp/f$a;", "submitVerificationWorkerFactory", "Lvo/j;", "documentSelectWorker", "Lip/j;", "localVideoCaptureRenderer", "Lip/v;", "webRtcRenderer", "Lyo/t0;", "captureRenderer", "Lcom/withpersona/sdk2/inquiry/governmentid/network/AutoClassifyWorker$b;", "autoClassifyWorkerFactory", "Lwo/o;", "autoClassificationRenderer", "Lyn/a;", "cameraStatsManager", "Lir/b;", "navigationStateManager", "Ldr/c;", "externalEventLogger", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "Lgr/b;", "themeManager", "<init>", "(Landroid/content/Context;Ll6/s;Ldp/f$a;Lvo/j;Lip/j;Lip/v;Lyo/t0;Lcom/withpersona/sdk2/inquiry/governmentid/network/AutoClassifyWorker$b;Lwo/o;Lyn/a;Lir/b;Ldr/c;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;Lgr/b;)V", "renderProps", "renderState", "Lln/k$a;", "context", "j0", "(Lvo/d2$a;Lvo/j0;Lln/k$a;)Ljava/lang/Object;", "output", BuildConfig.FLAVOR, "b1", "(Lln/k$a;Lvo/d2$b;)V", "Lln/r$c;", "Lln/r;", "updater", "c1", "(Lln/r$c;)V", "Lkr/m;", "f1", "(Ljava/lang/Object;Lvo/j0;)Lkr/m;", BuildConfig.FLAVOR, "name", "Lnn/m;", "h0", "(Ljava/lang/Object;Ljava/lang/String;)Lnn/m;", BuildConfig.FLAVOR, "e1", "(Lvo/j0;)Z", "e0", "(Lvo/j0;)Ljava/lang/String;", "Lvo/d2$a$b;", "Lvo/d3$e;", "side", "selectedId", "countryCode", "a0", "(Lvo/d2$a$b;Lvo/d3$e;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Z", "b0", "d0", "(Lvo/d2$a$b;Lvo/d3$e;)Ljava/lang/String;", "c0", "state", "g0", "props", "Lln/i;", "snapshot", "f0", "(Lvo/d2$a;Lln/i;)Lvo/j0;", "i0", "d1", "(Lvo/j0;)Lln/i;", "a", "Landroid/content/Context;", "b", "Ll6/s;", "c", "Ldp/f$a;", "d", "Lvo/j;", "e", "Lip/j;", "f", "Lip/v;", "g", "Lyo/t0;", "h", "Lcom/withpersona/sdk2/inquiry/governmentid/network/AutoClassifyWorker$b;", "i", "Lwo/o;", "j", "Lyn/a;", "k", "Lir/b;", "l", "Ldr/c;", "m", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "n", "Lgr/b;", "Lip/l;", "o", "Lip/l;", "videoCaptureHelper", "Lxu/c;", "p", "Lxu/c;", "previousStateClass", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12161d2 extends AbstractC7629k<a, AbstractC12189j0, b, Object> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7468s imageLoader;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C3882f.a submitVerificationWorkerFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C12188j documentSelectWorker;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C6634j localVideoCaptureRenderer;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C6646v webRtcRenderer;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C13343t0 captureRenderer;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AutoClassifyWorker.C3220b autoClassifyWorkerFactory;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C12655o autoClassificationRenderer;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13301a cameraStatsManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C6664b navigationStateManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C3888c externalEventLogger;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final C5995b themeManager;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final C6636l videoCaptureHelper;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public InterfaceC12969c<? extends AbstractC12189j0> previousStateClass;

    /* JADX INFO: renamed from: vo.d2$a */
    @Metadata(m29991d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\bF\b\u0007\u0018\u00002\u00020\u0001:\u0001>B\u008f\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010 \u001a\u00020\u000b\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u0012\u0006\u0010)\u001a\u00020\u000b\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010,\u001a\u00020+\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0014¢\u0006\u0004\b2\u00103J\u001d\u00108\u001a\u0002072\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u0014¢\u0006\u0004\b8\u00109R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b>\u0010;\u001a\u0004\b?\u0010=R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bD\u0010;\u001a\u0004\bE\u0010=R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bF\u0010;\u001a\u0004\bG\u0010=R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bH\u0010;\u001a\u0004\bI\u0010=R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bJ\u0010LR\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bM\u0010K\u001a\u0004\bN\u0010LR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00058\u0006¢\u0006\f\n\u0004\bN\u0010A\u001a\u0004\bO\u0010CR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b?\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u00103R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bZ\u0010;\u001a\u0004\b[\u0010=R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bO\u0010;\u001a\u0004\b\\\u0010=R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bB\u0010]\u001a\u0004\b^\u0010_R\u0017\u0010\u001a\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b[\u0010K\u001a\u0004\b`\u0010LR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\\\u0010a\u001a\u0004\bb\u0010cR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\bI\u0010h\u001a\u0004\b:\u0010iR\u0017\u0010 \u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bG\u0010K\u001a\u0004\b \u0010LR\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bH\u0010lR\u0017\u0010$\u001a\u00020#8\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR\u0017\u0010&\u001a\u00020%8\u0006¢\u0006\f\n\u0004\bY\u0010q\u001a\u0004\br\u0010sR\u0019\u0010(\u001a\u0004\u0018\u00010'8\u0006¢\u0006\f\n\u0004\bE\u0010t\u001a\u0004\bu\u0010vR\u0017\u0010)\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b^\u0010K\u001a\u0004\bw\u0010LR\u0019\u0010*\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\br\u0010a\u001a\u0004\bm\u0010cR\u0017\u0010,\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b<\u0010x\u001a\u0004\bW\u0010yR\u0019\u0010-\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bo\u0010;\u001a\u0004\bd\u0010=R\u0019\u0010/\u001a\u0004\u0018\u00010.8\u0006¢\u0006\f\n\u0004\b`\u0010z\u001a\u0004\bS\u0010{R\u0011\u0010|\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bj\u0010L¨\u0006}"}, m29992d2 = {"Lvo/d2$a;", "Landroid/os/Parcelable;", BuildConfig.FLAVOR, "sessionToken", "countryCode", BuildConfig.FLAVOR, "Lvo/d3;", "enabledIdClasses", "inquiryId", "fromStep", "fromComponent", BuildConfig.FLAVOR, "backStepEnabled", "cancelButtonEnabled", "Lcom/withpersona/sdk2/inquiry/network/dto/government_id/CaptureOptionNativeMobile;", "enabledCaptureOptionsNativeMobile", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;", "styles", "Lvo/d2$a$b;", "strings", BuildConfig.FLAVOR, "imageCaptureCount", "fieldKeyDocument", "fieldKeyIdClass", BuildConfig.FLAVOR, "manualCaptureButtonDelayMs", "shouldSkipReviewScreen", "theme", "Lcom/withpersona/sdk2/inquiry/governmentid/video_capture/VideoCaptureConfig;", "videoCaptureConfig", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$GovernmentId$AssetConfig;", "assetConfig", "isEnabled", "Lwo/a;", "autoClassificationConfig", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$Axis;", "reviewCaptureButtonsAxis", "Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;", "pendingPageTextVerticalPosition", "Lbp/a;", "digitalIdConfig", "staticCaptureTipsEnabled", "holographicTorchEnabledDurationMs", "Lvo/i;", "designVersion", "flowWatermarkText", "Lor/b;", "customPendingPage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/List;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;Lvo/d2$a$b;ILjava/lang/String;Ljava/lang/String;JZLjava/lang/Integer;Lcom/withpersona/sdk2/inquiry/governmentid/video_capture/VideoCaptureConfig;Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$GovernmentId$AssetConfig;ZLwo/a;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$Axis;Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;Lbp/a;ZLjava/lang/Integer;Lvo/i;Ljava/lang/String;Lor/b;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Ljava/lang/String;", "A", "()Ljava/lang/String;", "b", "j", "c", "Ljava/util/List;", "o", "()Ljava/util/List;", "d", "x", "e", "t", "f", "s", "g", "Z", "()Z", "h", "i", "n", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;", "G", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;", "k", "Lvo/d2$a$b;", "F", "()Lvo/d2$a$b;", "l", "I", "w", "m", "p", "q", "J", "y", "()J", "C", "Ljava/lang/Integer;", "getTheme", "()Ljava/lang/Integer;", "r", "Lcom/withpersona/sdk2/inquiry/governmentid/video_capture/VideoCaptureConfig;", "H", "()Lcom/withpersona/sdk2/inquiry/governmentid/video_capture/VideoCaptureConfig;", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$GovernmentId$AssetConfig;", "()Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$GovernmentId$AssetConfig;", "u", "Lwo/a;", "()Lwo/a;", "v", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$Axis;", "B", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$Axis;", "Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;", "z", "()Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;", "Lbp/a;", "getDigitalIdConfig", "()Lbp/a;", "D", "Lvo/i;", "()Lvo/i;", "Lor/b;", "()Lor/b;", "hasMultipleCaptureOptions", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<a> CREATOR = new C14248a();

        /* JADX INFO: renamed from: A, reason: from kotlin metadata */
        @NotNull
        public final EnumC12183i designVersion;

        /* JADX INFO: renamed from: B, reason: from kotlin metadata */
        @Nullable
        public final String flowWatermarkText;

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        @Nullable
        public final C9766b customPendingPage;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String sessionToken;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        public final String countryCode;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final List<IdConfig> enabledIdClasses;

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
        public final boolean backStepEnabled;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean cancelButtonEnabled;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final List<CaptureOptionNativeMobile> enabledCaptureOptionsNativeMobile;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @Nullable
        public final StepStyles.GovernmentIdStepStyle styles;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final Strings strings;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final int imageCaptureCount;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        @NotNull
        public final String fieldKeyDocument;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        @NotNull
        public final String fieldKeyIdClass;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final long manualCaptureButtonDelayMs;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public final boolean shouldSkipReviewScreen;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        @Nullable
        public final Integer theme;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        @NotNull
        public final VideoCaptureConfig videoCaptureConfig;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        @NotNull
        public final NextStep.GovernmentId.AssetConfig assetConfig;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        public final boolean isEnabled;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        @NotNull
        public final C12637a autoClassificationConfig;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata */
        @NotNull
        public final StyleElements.Axis reviewCaptureButtonsAxis;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata */
        @NotNull
        public final PendingPageTextPosition pendingPageTextVerticalPosition;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata */
        @Nullable
        public final C1380a digitalIdConfig;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata */
        public final boolean staticCaptureTipsEnabled;

        /* JADX INFO: renamed from: z, reason: from kotlin metadata */
        @Nullable
        public final Integer holographicTorchEnabledDurationMs;

        /* JADX INFO: renamed from: vo.d2$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14248a implements Parcelable.Creator<a> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final a createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                int i10 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(IdConfig.CREATOR.createFromParcel(parcel));
                }
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                boolean z10 = true;
                if (parcel.readInt() == 0) {
                    z10 = false;
                }
                boolean z11 = parcel.readInt() != 0;
                int i12 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i12);
                for (int i13 = 0; i13 != i12; i13++) {
                    arrayList2.add(CaptureOptionNativeMobile.valueOf(parcel.readString()));
                }
                return new a(string, string2, arrayList, string3, string4, string5, z10, z11, arrayList2, (StepStyles.GovernmentIdStepStyle) parcel.readParcelable(a.class.getClassLoader()), Strings.CREATOR.createFromParcel(parcel), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt() != 0 ? z10 : false, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), VideoCaptureConfig.CREATOR.createFromParcel(parcel), (NextStep.GovernmentId.AssetConfig) parcel.readParcelable(r19.getClassLoader()), parcel.readInt() != 0, C12637a.CREATOR.createFromParcel(parcel), StyleElements.Axis.valueOf(parcel.readString()), PendingPageTextPosition.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : C1380a.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, EnumC12183i.valueOf(parcel.readString()), parcel.readString(), (C9766b) parcel.readParcelable(a.class.getClassLoader()));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final a[] newArray(int i10) {
                return new a[i10];
            }
        }

        /* JADX INFO: renamed from: vo.d2$a$b, reason: from toString */
        @Metadata(m29991d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b_\b\u0087\b\u0018\u00002\u00020\u0001B\u0095\u0005\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u000e\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u000e\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u000e\u0012\u0006\u0010\u001d\u001a\u00020\u000e\u0012\u0006\u0010\u001e\u001a\u00020\u0002\u0012\u0006\u0010\u001f\u001a\u00020\u0002\u0012\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00020\u001a\u0012\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00020\u001a\u0012\u0006\u0010#\u001a\u00020\u0002\u0012\u0006\u0010$\u001a\u00020\u0002\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010,\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010-\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010.\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010/\u001a\u0004\u0018\u00010\u0002\u0012\b\u00100\u001a\u0004\u0018\u00010\u0002\u0012\b\u00101\u001a\u0004\u0018\u00010\u0002\u0012\b\u00102\u001a\u0004\u0018\u00010\u0002\u0012\b\u00103\u001a\u0004\u0018\u00010\u0002\u0012\b\u00104\u001a\u0004\u0018\u00010\u0002\u0012\b\u00105\u001a\u0004\u0018\u00010\u0002\u0012\b\u00106\u001a\u0004\u0018\u00010\u0002\u0012\b\u00107\u001a\u0004\u0018\u00010\u0002\u0012\b\u00108\u001a\u0004\u0018\u00010\u0002\u0012\b\u00109\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010:\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010;\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010<\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010=\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010>\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010?\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010@\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010A\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010B\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010C\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010D\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010E\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010F\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010I\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010G¢\u0006\u0004\bJ\u0010KJ\r\u0010M\u001a\u00020L¢\u0006\u0004\bM\u0010NJ\u001d\u0010S\u001a\u00020R2\u0006\u0010P\u001a\u00020O2\u0006\u0010Q\u001a\u00020L¢\u0006\u0004\bS\u0010TJ\u0010\u0010U\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bU\u0010VJ\u0010\u0010W\u001a\u00020LHÖ\u0001¢\u0006\u0004\bW\u0010NJ\u001a\u0010[\u001a\u00020Z2\b\u0010Y\u001a\u0004\u0018\u00010XHÖ\u0003¢\u0006\u0004\b[\u0010\\R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010VR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b`\u0010^\u001a\u0004\ba\u0010VR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bb\u0010^\u001a\u0004\bc\u0010VR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bd\u0010^\u001a\u0004\be\u0010VR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bf\u0010^\u001a\u0004\bg\u0010VR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bh\u0010^\u001a\u0004\bi\u0010VR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bj\u0010^\u001a\u0004\bk\u0010VR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bl\u0010^\u001a\u0004\bm\u0010VR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bn\u0010^\u001a\u0004\bo\u0010VR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bp\u0010^\u001a\u0004\bq\u0010VR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\br\u0010^\u001a\u0004\bh\u0010VR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR\u0017\u0010\u0010\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bw\u0010t\u001a\u0004\bx\u0010vR\u0017\u0010\u0011\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\by\u0010t\u001a\u0004\bz\u0010vR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b{\u0010^\u001a\u0004\b|\u0010VR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b}\u0010t\u001a\u0004\b~\u0010vR\u0018\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\r\n\u0004\b\u007f\u0010^\u001a\u0005\b\u0080\u0001\u0010VR\u0018\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\r\n\u0005\b\u0081\u0001\u0010^\u001a\u0004\by\u0010VR\u0018\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\r\n\u0005\b\u0080\u0001\u0010^\u001a\u0004\bs\u0010VR\u0018\u0010\u0017\u001a\u00020\u000e8\u0006¢\u0006\r\n\u0004\bi\u0010t\u001a\u0005\b\u0082\u0001\u0010vR\u0018\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\r\n\u0004\bx\u0010^\u001a\u0005\b\u0083\u0001\u0010VR\u0018\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\r\n\u0004\bu\u0010^\u001a\u0005\b\u0084\u0001\u0010VR&\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001a8\u0006¢\u0006\u000f\n\u0005\b|\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0018\u0010\u001c\u001a\u00020\u000e8\u0006¢\u0006\r\n\u0004\bk\u0010t\u001a\u0005\b\u0088\u0001\u0010vR\u0018\u0010\u001d\u001a\u00020\u000e8\u0006¢\u0006\r\n\u0004\bc\u0010t\u001a\u0005\b\u0089\u0001\u0010vR\u0019\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010^\u001a\u0005\b\u008a\u0001\u0010VR\u0019\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010^\u001a\u0005\b\u008c\u0001\u0010VR'\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00020\u001a8\u0006¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u0085\u0001\u001a\u0006\b\u008d\u0001\u0010\u0087\u0001R'\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00020\u001a8\u0006¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0085\u0001\u001a\u0006\b\u008e\u0001\u0010\u0087\u0001R\u0019\u0010#\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010^\u001a\u0005\b\u008f\u0001\u0010VR\u0019\u0010$\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010^\u001a\u0005\b\u0091\u0001\u0010VR\u001a\u0010%\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\r\n\u0004\b~\u0010^\u001a\u0005\b\u0081\u0001\u0010VR\u001a\u0010&\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\r\n\u0005\b\u0082\u0001\u0010^\u001a\u0004\b\u007f\u0010VR\u001a\u0010'\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\r\n\u0005\b\u0092\u0001\u0010^\u001a\u0004\b{\u0010VR\u001a\u0010(\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\r\n\u0005\b\u0093\u0001\u0010^\u001a\u0004\b}\u0010VR\u001b\u0010)\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0094\u0001\u0010^\u001a\u0005\b\u0095\u0001\u0010VR\u001b\u0010*\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0096\u0001\u0010^\u001a\u0005\b\u0097\u0001\u0010VR\u001b\u0010+\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010^\u001a\u0005\b\u0099\u0001\u0010VR\u001b\u0010,\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u009a\u0001\u0010^\u001a\u0005\b\u009b\u0001\u0010VR\u001b\u0010-\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u009c\u0001\u0010^\u001a\u0005\b\u0098\u0001\u0010VR\u001b\u0010.\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u009d\u0001\u0010^\u001a\u0005\b\u009a\u0001\u0010VR\u001b\u0010/\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u009e\u0001\u0010^\u001a\u0005\b\u0094\u0001\u0010VR\u001a\u00100\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\r\n\u0005\b\u009f\u0001\u0010^\u001a\u0004\br\u0010VR\u001a\u00101\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\r\n\u0005\b \u0001\u0010^\u001a\u0004\bp\u0010VR\u001a\u00102\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\r\n\u0005\b¡\u0001\u0010^\u001a\u0004\bn\u0010VR\u001a\u00103\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\r\n\u0005\b¢\u0001\u0010^\u001a\u0004\bj\u0010VR\u001b\u00104\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b£\u0001\u0010^\u001a\u0005\b¤\u0001\u0010VR\u001b\u00105\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010^\u001a\u0005\b¥\u0001\u0010VR\u001b\u00106\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b¦\u0001\u0010^\u001a\u0005\b§\u0001\u0010VR\u001b\u00107\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b§\u0001\u0010^\u001a\u0005\b¦\u0001\u0010VR\u001b\u00108\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b¥\u0001\u0010^\u001a\u0005\b \u0001\u0010VR\u001b\u00109\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b¤\u0001\u0010^\u001a\u0005\b\u009e\u0001\u0010VR\u001a\u0010:\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\r\n\u0004\be\u0010^\u001a\u0005\b\u009d\u0001\u0010VR\u001b\u0010;\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b¨\u0001\u0010^\u001a\u0005\b\u009c\u0001\u0010VR\u001b\u0010<\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b©\u0001\u0010^\u001a\u0005\bª\u0001\u0010VR\u001b\u0010=\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b«\u0001\u0010^\u001a\u0005\b¬\u0001\u0010VR\u001b\u0010>\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u00ad\u0001\u0010^\u001a\u0005\b®\u0001\u0010VR\u001b\u0010?\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b¯\u0001\u0010^\u001a\u0005\b°\u0001\u0010VR\u001b\u0010@\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b±\u0001\u0010^\u001a\u0005\b£\u0001\u0010VR\u001b\u0010A\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b²\u0001\u0010^\u001a\u0005\b¢\u0001\u0010VR\u001b\u0010B\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b³\u0001\u0010^\u001a\u0005\b\u0092\u0001\u0010VR\u001b\u0010C\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b´\u0001\u0010^\u001a\u0005\b¡\u0001\u0010VR\u001b\u0010D\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bµ\u0001\u0010^\u001a\u0005\b´\u0001\u0010VR\u001b\u0010E\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0099\u0001\u0010^\u001a\u0005\b±\u0001\u0010VR\u001a\u0010F\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\r\n\u0005\b\u009b\u0001\u0010^\u001a\u0004\b]\u0010VR#\u0010I\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010G8\u0006¢\u0006\u0010\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¯\u0001\u0010¸\u0001¨\u0006¹\u0001"}, m29992d2 = {"Lvo/d2$a$b;", "Landroid/os/Parcelable;", BuildConfig.FLAVOR, Title.type, "prompt", "choose", "instructionsDisclaimer", "selectPageNavBarTitle", "capturePageNavBarTitle", "checkPageNavBarTitle", "pendingPageNavBarTitle", "requestPageNavBarTitle", "reviewUploadPageNavBarTitle", "autoClassificationPageNavBarTitle", "Lvo/k3;", "captureScreenTitle", "captureScreenDescription", "scanInstructions", "capturing", "confirmCapture", "captureDisclaimer", "buttonSubmit", "buttonRetake", "confirmCaptureTitle", "processingTitle", "processingDescription", BuildConfig.FLAVOR, "idClassToName", "chooseCaptureMethodTitle", "chooseCaptureMethodBody", "chooseCaptureMethodCameraButton", "chooseCaptureMethodUploadButton", "Lvo/d3$e;", "reviewSelectedImageTitle", "reviewSelectedImageBody", "reviewSelectedImageConfirmButton", "reviewSelectedImageChooseAnotherButton", "cameraPermissionsTitle", "cameraPermissionsPrompt", "cameraPermissionsAllowButtonText", "cameraPermissionsCancelButtonText", "microphonePermissionsTitle", "microphonePermissionsPrompt", "microphonePermissionsAllowButtonText", "microphonePermissionsCancelButtonText", "hintHoldStill", "hintLowLight", "helpButtonText", "barcodeHelpModalTitle", "barcodeHelpModalPrompt", "barcodeHelpModalHints", "barcodeHelpModalContinueButtonText", "idFrontHelpModalTitle", "idFrontHelpModalPrompt", "idFrontHelpModalHints", "idFrontHelpModalContinueButtonText", "idBackHelpModalTitle", "idBackHelpModalPrompt", "idBackHelpModalHints", "idBackHelpModalContinueButtonText", "staticCaptureTipsTitle", "staticCaptureTipsSubtext", "unableToClassifyDocumentTitle", "unableToClassifyDocumentContinueButtonText", "idClassRejectedTitle", "idClassRejectedContinueButtonText", "countryInputTitle", "idClassInputTitle", "manualClassificationTitle", "manualClassificationContinueButtonText", "autoClassificationCaptureTipText", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$GovernmentId$LocalizationOverride;", "localizationOverrides", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvo/k3;Lvo/k3;Lvo/k3;Ljava/lang/String;Lvo/k3;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvo/k3;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lvo/k3;Lvo/k3;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getTitle", "b", "u0", "c", "y", "d", "a0", "e", "H0", "f", "t", "g", "x", "h", "q0", "i", "v0", "j", "C0", "k", "l", "Lvo/k3;", "v", "()Lvo/k3;", "m", "u", "n", "D0", "o", "w", "p", "F", "q", "s", "r", "G", "t0", "r0", "Ljava/util/Map;", "V", "()Ljava/util/Map;", "C", "z", "B", "A", "D", "B0", "w0", "y0", "E", "x0", "H", "I", "J", "p0", "K", "o0", "L", "l0", "M", "m0", "N", "O", "P", "Q", "R", "S", "T", "U", "Z", "Y", "W", "X", "b0", "c0", "L0", "d0", "J0", "e0", "b1", "f0", "N0", "g0", "h0", "i0", "j0", "k0", "n0", "Ljava/util/List;", "()Ljava/util/List;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class Strings implements Parcelable {

            @NotNull
            public static final Parcelable.Creator<Strings> CREATOR = new C14249a();

            /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
            @NotNull
            public final String chooseCaptureMethodUploadButton;

            /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
            @NotNull
            public final Map<IdConfig.e, String> reviewSelectedImageTitle;

            /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
            @NotNull
            public final Map<IdConfig.e, String> reviewSelectedImageBody;

            /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
            @NotNull
            public final String reviewSelectedImageConfirmButton;

            /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
            @NotNull
            public final String reviewSelectedImageChooseAnotherButton;

            /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
            @Nullable
            public final String cameraPermissionsTitle;

            /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
            @Nullable
            public final String cameraPermissionsPrompt;

            /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
            @Nullable
            public final String cameraPermissionsAllowButtonText;

            /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
            @Nullable
            public final String cameraPermissionsCancelButtonText;

            /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
            @Nullable
            public final String microphonePermissionsTitle;

            /* JADX INFO: renamed from: K, reason: from kotlin metadata and from toString */
            @Nullable
            public final String microphonePermissionsPrompt;

            /* JADX INFO: renamed from: L, reason: from kotlin metadata and from toString */
            @Nullable
            public final String microphonePermissionsAllowButtonText;

            /* JADX INFO: renamed from: M, reason: from kotlin metadata and from toString */
            @Nullable
            public final String microphonePermissionsCancelButtonText;

            /* JADX INFO: renamed from: N, reason: from kotlin metadata and from toString */
            @Nullable
            public final String hintHoldStill;

            /* JADX INFO: renamed from: O, reason: from kotlin metadata and from toString */
            @Nullable
            public final String hintLowLight;

            /* JADX INFO: renamed from: P, reason: from kotlin metadata and from toString */
            @Nullable
            public final String helpButtonText;

            /* JADX INFO: renamed from: Q, reason: from kotlin metadata and from toString */
            @Nullable
            public final String barcodeHelpModalTitle;

            /* JADX INFO: renamed from: R, reason: from kotlin metadata and from toString */
            @Nullable
            public final String barcodeHelpModalPrompt;

            /* JADX INFO: renamed from: S, reason: from kotlin metadata and from toString */
            @Nullable
            public final String barcodeHelpModalHints;

            /* JADX INFO: renamed from: T, reason: from kotlin metadata and from toString */
            @Nullable
            public final String barcodeHelpModalContinueButtonText;

            /* JADX INFO: renamed from: U, reason: from kotlin metadata and from toString */
            @Nullable
            public final String idFrontHelpModalTitle;

            /* JADX INFO: renamed from: V, reason: from kotlin metadata and from toString */
            @Nullable
            public final String idFrontHelpModalPrompt;

            /* JADX INFO: renamed from: W, reason: from kotlin metadata and from toString */
            @Nullable
            public final String idFrontHelpModalHints;

            /* JADX INFO: renamed from: X, reason: from kotlin metadata and from toString */
            @Nullable
            public final String idFrontHelpModalContinueButtonText;

            /* JADX INFO: renamed from: Y, reason: from kotlin metadata and from toString */
            @Nullable
            public final String idBackHelpModalTitle;

            /* JADX INFO: renamed from: Z, reason: from kotlin metadata and from toString */
            @Nullable
            public final String idBackHelpModalPrompt;

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String title;

            /* JADX INFO: renamed from: a0, reason: from kotlin metadata and from toString */
            @Nullable
            public final String idBackHelpModalHints;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String prompt;

            /* JADX INFO: renamed from: b0, reason: from kotlin metadata and from toString */
            @Nullable
            public final String idBackHelpModalContinueButtonText;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            public final String choose;

            /* JADX INFO: renamed from: c0, reason: from kotlin metadata and from toString */
            @Nullable
            public final String staticCaptureTipsTitle;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            @NotNull
            public final String instructionsDisclaimer;

            /* JADX INFO: renamed from: d0, reason: from kotlin metadata and from toString */
            @Nullable
            public final String staticCaptureTipsSubtext;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            @Nullable
            public final String selectPageNavBarTitle;

            /* JADX INFO: renamed from: e0, reason: from kotlin metadata and from toString */
            @Nullable
            public final String unableToClassifyDocumentTitle;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            @Nullable
            public final String capturePageNavBarTitle;

            /* JADX INFO: renamed from: f0, reason: from kotlin metadata and from toString */
            @Nullable
            public final String unableToClassifyDocumentContinueButtonText;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            @Nullable
            public final String checkPageNavBarTitle;

            /* JADX INFO: renamed from: g0, reason: from kotlin metadata and from toString */
            @Nullable
            public final String idClassRejectedTitle;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
            @Nullable
            public final String pendingPageNavBarTitle;

            /* JADX INFO: renamed from: h0, reason: from kotlin metadata and from toString */
            @Nullable
            public final String idClassRejectedContinueButtonText;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
            @Nullable
            public final String requestPageNavBarTitle;

            /* JADX INFO: renamed from: i0, reason: from kotlin metadata and from toString */
            @Nullable
            public final String countryInputTitle;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
            @Nullable
            public final String reviewUploadPageNavBarTitle;

            /* JADX INFO: renamed from: j0, reason: from kotlin metadata and from toString */
            @Nullable
            public final String idClassInputTitle;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
            @Nullable
            public final String autoClassificationPageNavBarTitle;

            /* JADX INFO: renamed from: k0, reason: from kotlin metadata and from toString */
            @Nullable
            public final String manualClassificationTitle;

            /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
            @NotNull
            public final OverridableText captureScreenTitle;

            /* JADX INFO: renamed from: l0, reason: from kotlin metadata and from toString */
            @Nullable
            public final String manualClassificationContinueButtonText;

            /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
            @NotNull
            public final OverridableText captureScreenDescription;

            /* JADX INFO: renamed from: m0, reason: from kotlin metadata and from toString */
            @Nullable
            public final String autoClassificationCaptureTipText;

            /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
            @NotNull
            public final OverridableText scanInstructions;

            /* JADX INFO: renamed from: n0, reason: from kotlin metadata and from toString */
            @Nullable
            public final List<NextStep.GovernmentId.LocalizationOverride> localizationOverrides;

            /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
            @NotNull
            public final String capturing;

            /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
            @NotNull
            public final OverridableText confirmCapture;

            /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
            @NotNull
            public final String captureDisclaimer;

            /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
            @NotNull
            public final String buttonSubmit;

            /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
            @NotNull
            public final String buttonRetake;

            /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
            @NotNull
            public final OverridableText confirmCaptureTitle;

            /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
            @NotNull
            public final String processingTitle;

            /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
            @NotNull
            public final String processingDescription;

            /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
            @NotNull
            public final Map<String, String> idClassToName;

            /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
            @NotNull
            public final OverridableText chooseCaptureMethodTitle;

            /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
            @NotNull
            public final OverridableText chooseCaptureMethodBody;

            /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
            @NotNull
            public final String chooseCaptureMethodCameraButton;

            /* JADX INFO: renamed from: vo.d2$a$b$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final class C14249a implements Parcelable.Creator<Strings> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Strings createFromParcel(Parcel parcel) {
                    ArrayList arrayList;
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    String string = parcel.readString();
                    String string2 = parcel.readString();
                    String string3 = parcel.readString();
                    String string4 = parcel.readString();
                    String string5 = parcel.readString();
                    String string6 = parcel.readString();
                    String string7 = parcel.readString();
                    String string8 = parcel.readString();
                    String string9 = parcel.readString();
                    String string10 = parcel.readString();
                    String string11 = parcel.readString();
                    Parcelable.Creator<OverridableText> creator = OverridableText.CREATOR;
                    OverridableText overridableTextCreateFromParcel = creator.createFromParcel(parcel);
                    OverridableText overridableTextCreateFromParcel2 = creator.createFromParcel(parcel);
                    OverridableText overridableTextCreateFromParcel3 = creator.createFromParcel(parcel);
                    String string12 = parcel.readString();
                    OverridableText overridableTextCreateFromParcel4 = creator.createFromParcel(parcel);
                    String string13 = parcel.readString();
                    String string14 = parcel.readString();
                    String string15 = parcel.readString();
                    OverridableText overridableTextCreateFromParcel5 = creator.createFromParcel(parcel);
                    String string16 = parcel.readString();
                    String string17 = parcel.readString();
                    int i10 = parcel.readInt();
                    LinkedHashMap linkedHashMap = new LinkedHashMap(i10);
                    int i11 = 0;
                    while (i11 != i10) {
                        linkedHashMap.put(parcel.readString(), parcel.readString());
                        i11++;
                        i10 = i10;
                    }
                    Parcelable.Creator<OverridableText> creator2 = OverridableText.CREATOR;
                    OverridableText overridableTextCreateFromParcel6 = creator2.createFromParcel(parcel);
                    OverridableText overridableTextCreateFromParcel7 = creator2.createFromParcel(parcel);
                    String string18 = parcel.readString();
                    String string19 = parcel.readString();
                    int i12 = parcel.readInt();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(i12);
                    int i13 = 0;
                    while (i13 != i12) {
                        linkedHashMap2.put(IdConfig.e.valueOf(parcel.readString()), parcel.readString());
                        i13++;
                        i12 = i12;
                    }
                    int i14 = parcel.readInt();
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(i14);
                    int i15 = 0;
                    while (i15 != i14) {
                        linkedHashMap3.put(IdConfig.e.valueOf(parcel.readString()), parcel.readString());
                        i15++;
                        i14 = i14;
                    }
                    String string20 = parcel.readString();
                    String string21 = parcel.readString();
                    String string22 = parcel.readString();
                    String string23 = parcel.readString();
                    String string24 = parcel.readString();
                    String string25 = parcel.readString();
                    String string26 = parcel.readString();
                    String string27 = parcel.readString();
                    String string28 = parcel.readString();
                    String string29 = parcel.readString();
                    String string30 = parcel.readString();
                    String string31 = parcel.readString();
                    String string32 = parcel.readString();
                    String string33 = parcel.readString();
                    String string34 = parcel.readString();
                    String string35 = parcel.readString();
                    String string36 = parcel.readString();
                    String string37 = parcel.readString();
                    String string38 = parcel.readString();
                    String string39 = parcel.readString();
                    String string40 = parcel.readString();
                    String string41 = parcel.readString();
                    String string42 = parcel.readString();
                    String string43 = parcel.readString();
                    String string44 = parcel.readString();
                    String string45 = parcel.readString();
                    String string46 = parcel.readString();
                    String string47 = parcel.readString();
                    String string48 = parcel.readString();
                    String string49 = parcel.readString();
                    String string50 = parcel.readString();
                    String string51 = parcel.readString();
                    String string52 = parcel.readString();
                    String string53 = parcel.readString();
                    String string54 = parcel.readString();
                    String string55 = parcel.readString();
                    if (parcel.readInt() == 0) {
                        arrayList = null;
                    } else {
                        int i16 = parcel.readInt();
                        ArrayList arrayList2 = new ArrayList(i16);
                        int i17 = 0;
                        while (i17 != i16) {
                            arrayList2.add(parcel.readParcelable(Strings.class.getClassLoader()));
                            i17++;
                            i16 = i16;
                        }
                        arrayList = arrayList2;
                    }
                    return new Strings(string, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, overridableTextCreateFromParcel, overridableTextCreateFromParcel2, overridableTextCreateFromParcel3, string12, overridableTextCreateFromParcel4, string13, string14, string15, overridableTextCreateFromParcel5, string16, string17, linkedHashMap, overridableTextCreateFromParcel6, overridableTextCreateFromParcel7, string18, string19, linkedHashMap2, linkedHashMap3, string20, string21, string22, string23, string24, string25, string26, string27, string28, string29, string30, string31, string32, string33, string34, string35, string36, string37, string38, string39, string40, string41, string42, string43, string44, string45, string46, string47, string48, string49, string50, string51, string52, string53, string54, string55, arrayList);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Strings[] newArray(int i10) {
                    return new Strings[i10];
                }
            }

            public Strings(@NotNull String title, @NotNull String prompt, @NotNull String choose, @NotNull String instructionsDisclaimer, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @NotNull OverridableText captureScreenTitle, @NotNull OverridableText captureScreenDescription, @NotNull OverridableText scanInstructions, @NotNull String capturing, @NotNull OverridableText confirmCapture, @NotNull String captureDisclaimer, @NotNull String buttonSubmit, @NotNull String buttonRetake, @NotNull OverridableText confirmCaptureTitle, @NotNull String processingTitle, @NotNull String processingDescription, @NotNull Map<String, String> idClassToName, @NotNull OverridableText chooseCaptureMethodTitle, @NotNull OverridableText chooseCaptureMethodBody, @NotNull String chooseCaptureMethodCameraButton, @NotNull String chooseCaptureMethodUploadButton, @NotNull Map<IdConfig.e, String> reviewSelectedImageTitle, @NotNull Map<IdConfig.e, String> reviewSelectedImageBody, @NotNull String reviewSelectedImageConfirmButton, @NotNull String reviewSelectedImageChooseAnotherButton, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable String str19, @Nullable String str20, @Nullable String str21, @Nullable String str22, @Nullable String str23, @Nullable String str24, @Nullable String str25, @Nullable String str26, @Nullable String str27, @Nullable String str28, @Nullable String str29, @Nullable String str30, @Nullable String str31, @Nullable String str32, @Nullable String str33, @Nullable String str34, @Nullable String str35, @Nullable String str36, @Nullable String str37, @Nullable String str38, @Nullable String str39, @Nullable String str40, @Nullable String str41, @Nullable List<NextStep.GovernmentId.LocalizationOverride> list) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(prompt, "prompt");
                Intrinsics.checkNotNullParameter(choose, "choose");
                Intrinsics.checkNotNullParameter(instructionsDisclaimer, "instructionsDisclaimer");
                Intrinsics.checkNotNullParameter(captureScreenTitle, "captureScreenTitle");
                Intrinsics.checkNotNullParameter(captureScreenDescription, "captureScreenDescription");
                Intrinsics.checkNotNullParameter(scanInstructions, "scanInstructions");
                Intrinsics.checkNotNullParameter(capturing, "capturing");
                Intrinsics.checkNotNullParameter(confirmCapture, "confirmCapture");
                Intrinsics.checkNotNullParameter(captureDisclaimer, "captureDisclaimer");
                Intrinsics.checkNotNullParameter(buttonSubmit, "buttonSubmit");
                Intrinsics.checkNotNullParameter(buttonRetake, "buttonRetake");
                Intrinsics.checkNotNullParameter(confirmCaptureTitle, "confirmCaptureTitle");
                Intrinsics.checkNotNullParameter(processingTitle, "processingTitle");
                Intrinsics.checkNotNullParameter(processingDescription, "processingDescription");
                Intrinsics.checkNotNullParameter(idClassToName, "idClassToName");
                Intrinsics.checkNotNullParameter(chooseCaptureMethodTitle, "chooseCaptureMethodTitle");
                Intrinsics.checkNotNullParameter(chooseCaptureMethodBody, "chooseCaptureMethodBody");
                Intrinsics.checkNotNullParameter(chooseCaptureMethodCameraButton, "chooseCaptureMethodCameraButton");
                Intrinsics.checkNotNullParameter(chooseCaptureMethodUploadButton, "chooseCaptureMethodUploadButton");
                Intrinsics.checkNotNullParameter(reviewSelectedImageTitle, "reviewSelectedImageTitle");
                Intrinsics.checkNotNullParameter(reviewSelectedImageBody, "reviewSelectedImageBody");
                Intrinsics.checkNotNullParameter(reviewSelectedImageConfirmButton, "reviewSelectedImageConfirmButton");
                Intrinsics.checkNotNullParameter(reviewSelectedImageChooseAnotherButton, "reviewSelectedImageChooseAnotherButton");
                this.title = title;
                this.prompt = prompt;
                this.choose = choose;
                this.instructionsDisclaimer = instructionsDisclaimer;
                this.selectPageNavBarTitle = str;
                this.capturePageNavBarTitle = str2;
                this.checkPageNavBarTitle = str3;
                this.pendingPageNavBarTitle = str4;
                this.requestPageNavBarTitle = str5;
                this.reviewUploadPageNavBarTitle = str6;
                this.autoClassificationPageNavBarTitle = str7;
                this.captureScreenTitle = captureScreenTitle;
                this.captureScreenDescription = captureScreenDescription;
                this.scanInstructions = scanInstructions;
                this.capturing = capturing;
                this.confirmCapture = confirmCapture;
                this.captureDisclaimer = captureDisclaimer;
                this.buttonSubmit = buttonSubmit;
                this.buttonRetake = buttonRetake;
                this.confirmCaptureTitle = confirmCaptureTitle;
                this.processingTitle = processingTitle;
                this.processingDescription = processingDescription;
                this.idClassToName = idClassToName;
                this.chooseCaptureMethodTitle = chooseCaptureMethodTitle;
                this.chooseCaptureMethodBody = chooseCaptureMethodBody;
                this.chooseCaptureMethodCameraButton = chooseCaptureMethodCameraButton;
                this.chooseCaptureMethodUploadButton = chooseCaptureMethodUploadButton;
                this.reviewSelectedImageTitle = reviewSelectedImageTitle;
                this.reviewSelectedImageBody = reviewSelectedImageBody;
                this.reviewSelectedImageConfirmButton = reviewSelectedImageConfirmButton;
                this.reviewSelectedImageChooseAnotherButton = reviewSelectedImageChooseAnotherButton;
                this.cameraPermissionsTitle = str8;
                this.cameraPermissionsPrompt = str9;
                this.cameraPermissionsAllowButtonText = str10;
                this.cameraPermissionsCancelButtonText = str11;
                this.microphonePermissionsTitle = str12;
                this.microphonePermissionsPrompt = str13;
                this.microphonePermissionsAllowButtonText = str14;
                this.microphonePermissionsCancelButtonText = str15;
                this.hintHoldStill = str16;
                this.hintLowLight = str17;
                this.helpButtonText = str18;
                this.barcodeHelpModalTitle = str19;
                this.barcodeHelpModalPrompt = str20;
                this.barcodeHelpModalHints = str21;
                this.barcodeHelpModalContinueButtonText = str22;
                this.idFrontHelpModalTitle = str23;
                this.idFrontHelpModalPrompt = str24;
                this.idFrontHelpModalHints = str25;
                this.idFrontHelpModalContinueButtonText = str26;
                this.idBackHelpModalTitle = str27;
                this.idBackHelpModalPrompt = str28;
                this.idBackHelpModalHints = str29;
                this.idBackHelpModalContinueButtonText = str30;
                this.staticCaptureTipsTitle = str31;
                this.staticCaptureTipsSubtext = str32;
                this.unableToClassifyDocumentTitle = str33;
                this.unableToClassifyDocumentContinueButtonText = str34;
                this.idClassRejectedTitle = str35;
                this.idClassRejectedContinueButtonText = str36;
                this.countryInputTitle = str37;
                this.idClassInputTitle = str38;
                this.manualClassificationTitle = str39;
                this.manualClassificationContinueButtonText = str40;
                this.autoClassificationCaptureTipText = str41;
                this.localizationOverrides = list;
            }

            @NotNull
            /* JADX INFO: renamed from: B, reason: from getter */
            public final String getChooseCaptureMethodCameraButton() {
                return this.chooseCaptureMethodCameraButton;
            }

            @NotNull
            /* JADX INFO: renamed from: B0 */
            public final Map<IdConfig.e, String> m47050B0() {
                return this.reviewSelectedImageTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: C, reason: from getter */
            public final OverridableText getChooseCaptureMethodTitle() {
                return this.chooseCaptureMethodTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: C0, reason: from getter */
            public final String getReviewUploadPageNavBarTitle() {
                return this.reviewUploadPageNavBarTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: D, reason: from getter */
            public final String getChooseCaptureMethodUploadButton() {
                return this.chooseCaptureMethodUploadButton;
            }

            @NotNull
            /* JADX INFO: renamed from: D0, reason: from getter */
            public final OverridableText getScanInstructions() {
                return this.scanInstructions;
            }

            @NotNull
            /* JADX INFO: renamed from: F, reason: from getter */
            public final OverridableText getConfirmCapture() {
                return this.confirmCapture;
            }

            @NotNull
            /* JADX INFO: renamed from: G, reason: from getter */
            public final OverridableText getConfirmCaptureTitle() {
                return this.confirmCaptureTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: H, reason: from getter */
            public final String getCountryInputTitle() {
                return this.countryInputTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: H0, reason: from getter */
            public final String getSelectPageNavBarTitle() {
                return this.selectPageNavBarTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: J, reason: from getter */
            public final String getHelpButtonText() {
                return this.helpButtonText;
            }

            @Nullable
            /* JADX INFO: renamed from: J0, reason: from getter */
            public final String getStaticCaptureTipsSubtext() {
                return this.staticCaptureTipsSubtext;
            }

            @Nullable
            /* JADX INFO: renamed from: L, reason: from getter */
            public final String getHintHoldStill() {
                return this.hintHoldStill;
            }

            @Nullable
            /* JADX INFO: renamed from: L0, reason: from getter */
            public final String getStaticCaptureTipsTitle() {
                return this.staticCaptureTipsTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: M, reason: from getter */
            public final String getHintLowLight() {
                return this.hintLowLight;
            }

            @Nullable
            /* JADX INFO: renamed from: N, reason: from getter */
            public final String getIdBackHelpModalContinueButtonText() {
                return this.idBackHelpModalContinueButtonText;
            }

            @Nullable
            /* JADX INFO: renamed from: N0, reason: from getter */
            public final String getUnableToClassifyDocumentContinueButtonText() {
                return this.unableToClassifyDocumentContinueButtonText;
            }

            @Nullable
            /* JADX INFO: renamed from: O, reason: from getter */
            public final String getIdBackHelpModalHints() {
                return this.idBackHelpModalHints;
            }

            @Nullable
            /* JADX INFO: renamed from: P, reason: from getter */
            public final String getIdBackHelpModalPrompt() {
                return this.idBackHelpModalPrompt;
            }

            @Nullable
            /* JADX INFO: renamed from: R, reason: from getter */
            public final String getIdBackHelpModalTitle() {
                return this.idBackHelpModalTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: S, reason: from getter */
            public final String getIdClassInputTitle() {
                return this.idClassInputTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: T, reason: from getter */
            public final String getIdClassRejectedContinueButtonText() {
                return this.idClassRejectedContinueButtonText;
            }

            @Nullable
            /* JADX INFO: renamed from: U, reason: from getter */
            public final String getIdClassRejectedTitle() {
                return this.idClassRejectedTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: V */
            public final Map<String, String> m47072V() {
                return this.idClassToName;
            }

            @Nullable
            /* JADX INFO: renamed from: W, reason: from getter */
            public final String getIdFrontHelpModalContinueButtonText() {
                return this.idFrontHelpModalContinueButtonText;
            }

            @Nullable
            /* JADX INFO: renamed from: X, reason: from getter */
            public final String getIdFrontHelpModalHints() {
                return this.idFrontHelpModalHints;
            }

            @Nullable
            /* JADX INFO: renamed from: Y, reason: from getter */
            public final String getIdFrontHelpModalPrompt() {
                return this.idFrontHelpModalPrompt;
            }

            @Nullable
            /* JADX INFO: renamed from: Z, reason: from getter */
            public final String getIdFrontHelpModalTitle() {
                return this.idFrontHelpModalTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getAutoClassificationCaptureTipText() {
                return this.autoClassificationCaptureTipText;
            }

            @NotNull
            /* JADX INFO: renamed from: a0, reason: from getter */
            public final String getInstructionsDisclaimer() {
                return this.instructionsDisclaimer;
            }

            @Nullable
            /* JADX INFO: renamed from: b1, reason: from getter */
            public final String getUnableToClassifyDocumentTitle() {
                return this.unableToClassifyDocumentTitle;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Strings)) {
                    return false;
                }
                Strings strings = (Strings) other;
                return Intrinsics.m30301c(this.title, strings.title) && Intrinsics.m30301c(this.prompt, strings.prompt) && Intrinsics.m30301c(this.choose, strings.choose) && Intrinsics.m30301c(this.instructionsDisclaimer, strings.instructionsDisclaimer) && Intrinsics.m30301c(this.selectPageNavBarTitle, strings.selectPageNavBarTitle) && Intrinsics.m30301c(this.capturePageNavBarTitle, strings.capturePageNavBarTitle) && Intrinsics.m30301c(this.checkPageNavBarTitle, strings.checkPageNavBarTitle) && Intrinsics.m30301c(this.pendingPageNavBarTitle, strings.pendingPageNavBarTitle) && Intrinsics.m30301c(this.requestPageNavBarTitle, strings.requestPageNavBarTitle) && Intrinsics.m30301c(this.reviewUploadPageNavBarTitle, strings.reviewUploadPageNavBarTitle) && Intrinsics.m30301c(this.autoClassificationPageNavBarTitle, strings.autoClassificationPageNavBarTitle) && Intrinsics.m30301c(this.captureScreenTitle, strings.captureScreenTitle) && Intrinsics.m30301c(this.captureScreenDescription, strings.captureScreenDescription) && Intrinsics.m30301c(this.scanInstructions, strings.scanInstructions) && Intrinsics.m30301c(this.capturing, strings.capturing) && Intrinsics.m30301c(this.confirmCapture, strings.confirmCapture) && Intrinsics.m30301c(this.captureDisclaimer, strings.captureDisclaimer) && Intrinsics.m30301c(this.buttonSubmit, strings.buttonSubmit) && Intrinsics.m30301c(this.buttonRetake, strings.buttonRetake) && Intrinsics.m30301c(this.confirmCaptureTitle, strings.confirmCaptureTitle) && Intrinsics.m30301c(this.processingTitle, strings.processingTitle) && Intrinsics.m30301c(this.processingDescription, strings.processingDescription) && Intrinsics.m30301c(this.idClassToName, strings.idClassToName) && Intrinsics.m30301c(this.chooseCaptureMethodTitle, strings.chooseCaptureMethodTitle) && Intrinsics.m30301c(this.chooseCaptureMethodBody, strings.chooseCaptureMethodBody) && Intrinsics.m30301c(this.chooseCaptureMethodCameraButton, strings.chooseCaptureMethodCameraButton) && Intrinsics.m30301c(this.chooseCaptureMethodUploadButton, strings.chooseCaptureMethodUploadButton) && Intrinsics.m30301c(this.reviewSelectedImageTitle, strings.reviewSelectedImageTitle) && Intrinsics.m30301c(this.reviewSelectedImageBody, strings.reviewSelectedImageBody) && Intrinsics.m30301c(this.reviewSelectedImageConfirmButton, strings.reviewSelectedImageConfirmButton) && Intrinsics.m30301c(this.reviewSelectedImageChooseAnotherButton, strings.reviewSelectedImageChooseAnotherButton) && Intrinsics.m30301c(this.cameraPermissionsTitle, strings.cameraPermissionsTitle) && Intrinsics.m30301c(this.cameraPermissionsPrompt, strings.cameraPermissionsPrompt) && Intrinsics.m30301c(this.cameraPermissionsAllowButtonText, strings.cameraPermissionsAllowButtonText) && Intrinsics.m30301c(this.cameraPermissionsCancelButtonText, strings.cameraPermissionsCancelButtonText) && Intrinsics.m30301c(this.microphonePermissionsTitle, strings.microphonePermissionsTitle) && Intrinsics.m30301c(this.microphonePermissionsPrompt, strings.microphonePermissionsPrompt) && Intrinsics.m30301c(this.microphonePermissionsAllowButtonText, strings.microphonePermissionsAllowButtonText) && Intrinsics.m30301c(this.microphonePermissionsCancelButtonText, strings.microphonePermissionsCancelButtonText) && Intrinsics.m30301c(this.hintHoldStill, strings.hintHoldStill) && Intrinsics.m30301c(this.hintLowLight, strings.hintLowLight) && Intrinsics.m30301c(this.helpButtonText, strings.helpButtonText) && Intrinsics.m30301c(this.barcodeHelpModalTitle, strings.barcodeHelpModalTitle) && Intrinsics.m30301c(this.barcodeHelpModalPrompt, strings.barcodeHelpModalPrompt) && Intrinsics.m30301c(this.barcodeHelpModalHints, strings.barcodeHelpModalHints) && Intrinsics.m30301c(this.barcodeHelpModalContinueButtonText, strings.barcodeHelpModalContinueButtonText) && Intrinsics.m30301c(this.idFrontHelpModalTitle, strings.idFrontHelpModalTitle) && Intrinsics.m30301c(this.idFrontHelpModalPrompt, strings.idFrontHelpModalPrompt) && Intrinsics.m30301c(this.idFrontHelpModalHints, strings.idFrontHelpModalHints) && Intrinsics.m30301c(this.idFrontHelpModalContinueButtonText, strings.idFrontHelpModalContinueButtonText) && Intrinsics.m30301c(this.idBackHelpModalTitle, strings.idBackHelpModalTitle) && Intrinsics.m30301c(this.idBackHelpModalPrompt, strings.idBackHelpModalPrompt) && Intrinsics.m30301c(this.idBackHelpModalHints, strings.idBackHelpModalHints) && Intrinsics.m30301c(this.idBackHelpModalContinueButtonText, strings.idBackHelpModalContinueButtonText) && Intrinsics.m30301c(this.staticCaptureTipsTitle, strings.staticCaptureTipsTitle) && Intrinsics.m30301c(this.staticCaptureTipsSubtext, strings.staticCaptureTipsSubtext) && Intrinsics.m30301c(this.unableToClassifyDocumentTitle, strings.unableToClassifyDocumentTitle) && Intrinsics.m30301c(this.unableToClassifyDocumentContinueButtonText, strings.unableToClassifyDocumentContinueButtonText) && Intrinsics.m30301c(this.idClassRejectedTitle, strings.idClassRejectedTitle) && Intrinsics.m30301c(this.idClassRejectedContinueButtonText, strings.idClassRejectedContinueButtonText) && Intrinsics.m30301c(this.countryInputTitle, strings.countryInputTitle) && Intrinsics.m30301c(this.idClassInputTitle, strings.idClassInputTitle) && Intrinsics.m30301c(this.manualClassificationTitle, strings.manualClassificationTitle) && Intrinsics.m30301c(this.manualClassificationContinueButtonText, strings.manualClassificationContinueButtonText) && Intrinsics.m30301c(this.autoClassificationCaptureTipText, strings.autoClassificationCaptureTipText) && Intrinsics.m30301c(this.localizationOverrides, strings.localizationOverrides);
            }

            @Nullable
            /* JADX INFO: renamed from: f, reason: from getter */
            public final String getAutoClassificationPageNavBarTitle() {
                return this.autoClassificationPageNavBarTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: f0 */
            public final List<NextStep.GovernmentId.LocalizationOverride> m47081f0() {
                return this.localizationOverrides;
            }

            @Nullable
            /* JADX INFO: renamed from: g, reason: from getter */
            public final String getBarcodeHelpModalContinueButtonText() {
                return this.barcodeHelpModalContinueButtonText;
            }

            @Nullable
            /* JADX INFO: renamed from: g0, reason: from getter */
            public final String getManualClassificationContinueButtonText() {
                return this.manualClassificationContinueButtonText;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                int iHashCode = ((((((this.title.hashCode() * 31) + this.prompt.hashCode()) * 31) + this.choose.hashCode()) * 31) + this.instructionsDisclaimer.hashCode()) * 31;
                String str = this.selectPageNavBarTitle;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.capturePageNavBarTitle;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.checkPageNavBarTitle;
                int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.pendingPageNavBarTitle;
                int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.requestPageNavBarTitle;
                int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.reviewUploadPageNavBarTitle;
                int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
                String str7 = this.autoClassificationPageNavBarTitle;
                int iHashCode8 = (((((((((((((((((((((((((((((((((((((((((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.captureScreenTitle.hashCode()) * 31) + this.captureScreenDescription.hashCode()) * 31) + this.scanInstructions.hashCode()) * 31) + this.capturing.hashCode()) * 31) + this.confirmCapture.hashCode()) * 31) + this.captureDisclaimer.hashCode()) * 31) + this.buttonSubmit.hashCode()) * 31) + this.buttonRetake.hashCode()) * 31) + this.confirmCaptureTitle.hashCode()) * 31) + this.processingTitle.hashCode()) * 31) + this.processingDescription.hashCode()) * 31) + this.idClassToName.hashCode()) * 31) + this.chooseCaptureMethodTitle.hashCode()) * 31) + this.chooseCaptureMethodBody.hashCode()) * 31) + this.chooseCaptureMethodCameraButton.hashCode()) * 31) + this.chooseCaptureMethodUploadButton.hashCode()) * 31) + this.reviewSelectedImageTitle.hashCode()) * 31) + this.reviewSelectedImageBody.hashCode()) * 31) + this.reviewSelectedImageConfirmButton.hashCode()) * 31) + this.reviewSelectedImageChooseAnotherButton.hashCode()) * 31;
                String str8 = this.cameraPermissionsTitle;
                int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
                String str9 = this.cameraPermissionsPrompt;
                int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
                String str10 = this.cameraPermissionsAllowButtonText;
                int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
                String str11 = this.cameraPermissionsCancelButtonText;
                int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
                String str12 = this.microphonePermissionsTitle;
                int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
                String str13 = this.microphonePermissionsPrompt;
                int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
                String str14 = this.microphonePermissionsAllowButtonText;
                int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
                String str15 = this.microphonePermissionsCancelButtonText;
                int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
                String str16 = this.hintHoldStill;
                int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
                String str17 = this.hintLowLight;
                int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
                String str18 = this.helpButtonText;
                int iHashCode19 = (iHashCode18 + (str18 == null ? 0 : str18.hashCode())) * 31;
                String str19 = this.barcodeHelpModalTitle;
                int iHashCode20 = (iHashCode19 + (str19 == null ? 0 : str19.hashCode())) * 31;
                String str20 = this.barcodeHelpModalPrompt;
                int iHashCode21 = (iHashCode20 + (str20 == null ? 0 : str20.hashCode())) * 31;
                String str21 = this.barcodeHelpModalHints;
                int iHashCode22 = (iHashCode21 + (str21 == null ? 0 : str21.hashCode())) * 31;
                String str22 = this.barcodeHelpModalContinueButtonText;
                int iHashCode23 = (iHashCode22 + (str22 == null ? 0 : str22.hashCode())) * 31;
                String str23 = this.idFrontHelpModalTitle;
                int iHashCode24 = (iHashCode23 + (str23 == null ? 0 : str23.hashCode())) * 31;
                String str24 = this.idFrontHelpModalPrompt;
                int iHashCode25 = (iHashCode24 + (str24 == null ? 0 : str24.hashCode())) * 31;
                String str25 = this.idFrontHelpModalHints;
                int iHashCode26 = (iHashCode25 + (str25 == null ? 0 : str25.hashCode())) * 31;
                String str26 = this.idFrontHelpModalContinueButtonText;
                int iHashCode27 = (iHashCode26 + (str26 == null ? 0 : str26.hashCode())) * 31;
                String str27 = this.idBackHelpModalTitle;
                int iHashCode28 = (iHashCode27 + (str27 == null ? 0 : str27.hashCode())) * 31;
                String str28 = this.idBackHelpModalPrompt;
                int iHashCode29 = (iHashCode28 + (str28 == null ? 0 : str28.hashCode())) * 31;
                String str29 = this.idBackHelpModalHints;
                int iHashCode30 = (iHashCode29 + (str29 == null ? 0 : str29.hashCode())) * 31;
                String str30 = this.idBackHelpModalContinueButtonText;
                int iHashCode31 = (iHashCode30 + (str30 == null ? 0 : str30.hashCode())) * 31;
                String str31 = this.staticCaptureTipsTitle;
                int iHashCode32 = (iHashCode31 + (str31 == null ? 0 : str31.hashCode())) * 31;
                String str32 = this.staticCaptureTipsSubtext;
                int iHashCode33 = (iHashCode32 + (str32 == null ? 0 : str32.hashCode())) * 31;
                String str33 = this.unableToClassifyDocumentTitle;
                int iHashCode34 = (iHashCode33 + (str33 == null ? 0 : str33.hashCode())) * 31;
                String str34 = this.unableToClassifyDocumentContinueButtonText;
                int iHashCode35 = (iHashCode34 + (str34 == null ? 0 : str34.hashCode())) * 31;
                String str35 = this.idClassRejectedTitle;
                int iHashCode36 = (iHashCode35 + (str35 == null ? 0 : str35.hashCode())) * 31;
                String str36 = this.idClassRejectedContinueButtonText;
                int iHashCode37 = (iHashCode36 + (str36 == null ? 0 : str36.hashCode())) * 31;
                String str37 = this.countryInputTitle;
                int iHashCode38 = (iHashCode37 + (str37 == null ? 0 : str37.hashCode())) * 31;
                String str38 = this.idClassInputTitle;
                int iHashCode39 = (iHashCode38 + (str38 == null ? 0 : str38.hashCode())) * 31;
                String str39 = this.manualClassificationTitle;
                int iHashCode40 = (iHashCode39 + (str39 == null ? 0 : str39.hashCode())) * 31;
                String str40 = this.manualClassificationContinueButtonText;
                int iHashCode41 = (iHashCode40 + (str40 == null ? 0 : str40.hashCode())) * 31;
                String str41 = this.autoClassificationCaptureTipText;
                int iHashCode42 = (iHashCode41 + (str41 == null ? 0 : str41.hashCode())) * 31;
                List<NextStep.GovernmentId.LocalizationOverride> list = this.localizationOverrides;
                return iHashCode42 + (list != null ? list.hashCode() : 0);
            }

            @Nullable
            /* JADX INFO: renamed from: i, reason: from getter */
            public final String getBarcodeHelpModalHints() {
                return this.barcodeHelpModalHints;
            }

            @Nullable
            /* JADX INFO: renamed from: j, reason: from getter */
            public final String getBarcodeHelpModalPrompt() {
                return this.barcodeHelpModalPrompt;
            }

            @Nullable
            /* JADX INFO: renamed from: j0, reason: from getter */
            public final String getManualClassificationTitle() {
                return this.manualClassificationTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: k, reason: from getter */
            public final String getBarcodeHelpModalTitle() {
                return this.barcodeHelpModalTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: l, reason: from getter */
            public final String getButtonRetake() {
                return this.buttonRetake;
            }

            @Nullable
            /* JADX INFO: renamed from: l0, reason: from getter */
            public final String getMicrophonePermissionsAllowButtonText() {
                return this.microphonePermissionsAllowButtonText;
            }

            @Nullable
            /* JADX INFO: renamed from: m0, reason: from getter */
            public final String getMicrophonePermissionsCancelButtonText() {
                return this.microphonePermissionsCancelButtonText;
            }

            @NotNull
            /* JADX INFO: renamed from: n, reason: from getter */
            public final String getButtonSubmit() {
                return this.buttonSubmit;
            }

            @Nullable
            /* JADX INFO: renamed from: o, reason: from getter */
            public final String getCameraPermissionsAllowButtonText() {
                return this.cameraPermissionsAllowButtonText;
            }

            @Nullable
            /* JADX INFO: renamed from: o0, reason: from getter */
            public final String getMicrophonePermissionsPrompt() {
                return this.microphonePermissionsPrompt;
            }

            @Nullable
            /* JADX INFO: renamed from: p, reason: from getter */
            public final String getCameraPermissionsCancelButtonText() {
                return this.cameraPermissionsCancelButtonText;
            }

            @Nullable
            /* JADX INFO: renamed from: p0, reason: from getter */
            public final String getMicrophonePermissionsTitle() {
                return this.microphonePermissionsTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: q, reason: from getter */
            public final String getCameraPermissionsPrompt() {
                return this.cameraPermissionsPrompt;
            }

            @Nullable
            /* JADX INFO: renamed from: q0, reason: from getter */
            public final String getPendingPageNavBarTitle() {
                return this.pendingPageNavBarTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: r, reason: from getter */
            public final String getCameraPermissionsTitle() {
                return this.cameraPermissionsTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: r0, reason: from getter */
            public final String getProcessingDescription() {
                return this.processingDescription;
            }

            @NotNull
            /* JADX INFO: renamed from: s, reason: from getter */
            public final String getCaptureDisclaimer() {
                return this.captureDisclaimer;
            }

            @Nullable
            /* JADX INFO: renamed from: t, reason: from getter */
            public final String getCapturePageNavBarTitle() {
                return this.capturePageNavBarTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: t0, reason: from getter */
            public final String getProcessingTitle() {
                return this.processingTitle;
            }

            @NotNull
            public String toString() {
                return "Strings(title=" + this.title + ", prompt=" + this.prompt + ", choose=" + this.choose + ", instructionsDisclaimer=" + this.instructionsDisclaimer + ", selectPageNavBarTitle=" + this.selectPageNavBarTitle + ", capturePageNavBarTitle=" + this.capturePageNavBarTitle + ", checkPageNavBarTitle=" + this.checkPageNavBarTitle + ", pendingPageNavBarTitle=" + this.pendingPageNavBarTitle + ", requestPageNavBarTitle=" + this.requestPageNavBarTitle + ", reviewUploadPageNavBarTitle=" + this.reviewUploadPageNavBarTitle + ", autoClassificationPageNavBarTitle=" + this.autoClassificationPageNavBarTitle + ", captureScreenTitle=" + this.captureScreenTitle + ", captureScreenDescription=" + this.captureScreenDescription + ", scanInstructions=" + this.scanInstructions + ", capturing=" + this.capturing + ", confirmCapture=" + this.confirmCapture + ", captureDisclaimer=" + this.captureDisclaimer + ", buttonSubmit=" + this.buttonSubmit + ", buttonRetake=" + this.buttonRetake + ", confirmCaptureTitle=" + this.confirmCaptureTitle + ", processingTitle=" + this.processingTitle + ", processingDescription=" + this.processingDescription + ", idClassToName=" + this.idClassToName + ", chooseCaptureMethodTitle=" + this.chooseCaptureMethodTitle + ", chooseCaptureMethodBody=" + this.chooseCaptureMethodBody + ", chooseCaptureMethodCameraButton=" + this.chooseCaptureMethodCameraButton + ", chooseCaptureMethodUploadButton=" + this.chooseCaptureMethodUploadButton + ", reviewSelectedImageTitle=" + this.reviewSelectedImageTitle + ", reviewSelectedImageBody=" + this.reviewSelectedImageBody + ", reviewSelectedImageConfirmButton=" + this.reviewSelectedImageConfirmButton + ", reviewSelectedImageChooseAnotherButton=" + this.reviewSelectedImageChooseAnotherButton + ", cameraPermissionsTitle=" + this.cameraPermissionsTitle + ", cameraPermissionsPrompt=" + this.cameraPermissionsPrompt + ", cameraPermissionsAllowButtonText=" + this.cameraPermissionsAllowButtonText + ", cameraPermissionsCancelButtonText=" + this.cameraPermissionsCancelButtonText + ", microphonePermissionsTitle=" + this.microphonePermissionsTitle + ", microphonePermissionsPrompt=" + this.microphonePermissionsPrompt + ", microphonePermissionsAllowButtonText=" + this.microphonePermissionsAllowButtonText + ", microphonePermissionsCancelButtonText=" + this.microphonePermissionsCancelButtonText + ", hintHoldStill=" + this.hintHoldStill + ", hintLowLight=" + this.hintLowLight + ", helpButtonText=" + this.helpButtonText + ", barcodeHelpModalTitle=" + this.barcodeHelpModalTitle + ", barcodeHelpModalPrompt=" + this.barcodeHelpModalPrompt + ", barcodeHelpModalHints=" + this.barcodeHelpModalHints + ", barcodeHelpModalContinueButtonText=" + this.barcodeHelpModalContinueButtonText + ", idFrontHelpModalTitle=" + this.idFrontHelpModalTitle + ", idFrontHelpModalPrompt=" + this.idFrontHelpModalPrompt + ", idFrontHelpModalHints=" + this.idFrontHelpModalHints + ", idFrontHelpModalContinueButtonText=" + this.idFrontHelpModalContinueButtonText + ", idBackHelpModalTitle=" + this.idBackHelpModalTitle + ", idBackHelpModalPrompt=" + this.idBackHelpModalPrompt + ", idBackHelpModalHints=" + this.idBackHelpModalHints + ", idBackHelpModalContinueButtonText=" + this.idBackHelpModalContinueButtonText + ", staticCaptureTipsTitle=" + this.staticCaptureTipsTitle + ", staticCaptureTipsSubtext=" + this.staticCaptureTipsSubtext + ", unableToClassifyDocumentTitle=" + this.unableToClassifyDocumentTitle + ", unableToClassifyDocumentContinueButtonText=" + this.unableToClassifyDocumentContinueButtonText + ", idClassRejectedTitle=" + this.idClassRejectedTitle + ", idClassRejectedContinueButtonText=" + this.idClassRejectedContinueButtonText + ", countryInputTitle=" + this.countryInputTitle + ", idClassInputTitle=" + this.idClassInputTitle + ", manualClassificationTitle=" + this.manualClassificationTitle + ", manualClassificationContinueButtonText=" + this.manualClassificationContinueButtonText + ", autoClassificationCaptureTipText=" + this.autoClassificationCaptureTipText + ", localizationOverrides=" + this.localizationOverrides + ")";
            }

            @NotNull
            /* JADX INFO: renamed from: u, reason: from getter */
            public final OverridableText getCaptureScreenDescription() {
                return this.captureScreenDescription;
            }

            @NotNull
            /* JADX INFO: renamed from: u0, reason: from getter */
            public final String getPrompt() {
                return this.prompt;
            }

            @NotNull
            /* JADX INFO: renamed from: v, reason: from getter */
            public final OverridableText getCaptureScreenTitle() {
                return this.captureScreenTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: v0, reason: from getter */
            public final String getRequestPageNavBarTitle() {
                return this.requestPageNavBarTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: w, reason: from getter */
            public final String getCapturing() {
                return this.capturing;
            }

            @NotNull
            /* JADX INFO: renamed from: w0 */
            public final Map<IdConfig.e, String> m47108w0() {
                return this.reviewSelectedImageBody;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.title);
                dest.writeString(this.prompt);
                dest.writeString(this.choose);
                dest.writeString(this.instructionsDisclaimer);
                dest.writeString(this.selectPageNavBarTitle);
                dest.writeString(this.capturePageNavBarTitle);
                dest.writeString(this.checkPageNavBarTitle);
                dest.writeString(this.pendingPageNavBarTitle);
                dest.writeString(this.requestPageNavBarTitle);
                dest.writeString(this.reviewUploadPageNavBarTitle);
                dest.writeString(this.autoClassificationPageNavBarTitle);
                this.captureScreenTitle.writeToParcel(dest, flags);
                this.captureScreenDescription.writeToParcel(dest, flags);
                this.scanInstructions.writeToParcel(dest, flags);
                dest.writeString(this.capturing);
                this.confirmCapture.writeToParcel(dest, flags);
                dest.writeString(this.captureDisclaimer);
                dest.writeString(this.buttonSubmit);
                dest.writeString(this.buttonRetake);
                this.confirmCaptureTitle.writeToParcel(dest, flags);
                dest.writeString(this.processingTitle);
                dest.writeString(this.processingDescription);
                Map<String, String> map = this.idClassToName;
                dest.writeInt(map.size());
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    dest.writeString(entry.getKey());
                    dest.writeString(entry.getValue());
                }
                this.chooseCaptureMethodTitle.writeToParcel(dest, flags);
                this.chooseCaptureMethodBody.writeToParcel(dest, flags);
                dest.writeString(this.chooseCaptureMethodCameraButton);
                dest.writeString(this.chooseCaptureMethodUploadButton);
                Map<IdConfig.e, String> map2 = this.reviewSelectedImageTitle;
                dest.writeInt(map2.size());
                for (Map.Entry<IdConfig.e, String> entry2 : map2.entrySet()) {
                    dest.writeString(entry2.getKey().name());
                    dest.writeString(entry2.getValue());
                }
                Map<IdConfig.e, String> map3 = this.reviewSelectedImageBody;
                dest.writeInt(map3.size());
                for (Map.Entry<IdConfig.e, String> entry3 : map3.entrySet()) {
                    dest.writeString(entry3.getKey().name());
                    dest.writeString(entry3.getValue());
                }
                dest.writeString(this.reviewSelectedImageConfirmButton);
                dest.writeString(this.reviewSelectedImageChooseAnotherButton);
                dest.writeString(this.cameraPermissionsTitle);
                dest.writeString(this.cameraPermissionsPrompt);
                dest.writeString(this.cameraPermissionsAllowButtonText);
                dest.writeString(this.cameraPermissionsCancelButtonText);
                dest.writeString(this.microphonePermissionsTitle);
                dest.writeString(this.microphonePermissionsPrompt);
                dest.writeString(this.microphonePermissionsAllowButtonText);
                dest.writeString(this.microphonePermissionsCancelButtonText);
                dest.writeString(this.hintHoldStill);
                dest.writeString(this.hintLowLight);
                dest.writeString(this.helpButtonText);
                dest.writeString(this.barcodeHelpModalTitle);
                dest.writeString(this.barcodeHelpModalPrompt);
                dest.writeString(this.barcodeHelpModalHints);
                dest.writeString(this.barcodeHelpModalContinueButtonText);
                dest.writeString(this.idFrontHelpModalTitle);
                dest.writeString(this.idFrontHelpModalPrompt);
                dest.writeString(this.idFrontHelpModalHints);
                dest.writeString(this.idFrontHelpModalContinueButtonText);
                dest.writeString(this.idBackHelpModalTitle);
                dest.writeString(this.idBackHelpModalPrompt);
                dest.writeString(this.idBackHelpModalHints);
                dest.writeString(this.idBackHelpModalContinueButtonText);
                dest.writeString(this.staticCaptureTipsTitle);
                dest.writeString(this.staticCaptureTipsSubtext);
                dest.writeString(this.unableToClassifyDocumentTitle);
                dest.writeString(this.unableToClassifyDocumentContinueButtonText);
                dest.writeString(this.idClassRejectedTitle);
                dest.writeString(this.idClassRejectedContinueButtonText);
                dest.writeString(this.countryInputTitle);
                dest.writeString(this.idClassInputTitle);
                dest.writeString(this.manualClassificationTitle);
                dest.writeString(this.manualClassificationContinueButtonText);
                dest.writeString(this.autoClassificationCaptureTipText);
                List<NextStep.GovernmentId.LocalizationOverride> list = this.localizationOverrides;
                if (list == null) {
                    dest.writeInt(0);
                    return;
                }
                dest.writeInt(1);
                dest.writeInt(list.size());
                Iterator<NextStep.GovernmentId.LocalizationOverride> it = list.iterator();
                while (it.hasNext()) {
                    dest.writeParcelable(it.next(), flags);
                }
            }

            @Nullable
            /* JADX INFO: renamed from: x, reason: from getter */
            public final String getCheckPageNavBarTitle() {
                return this.checkPageNavBarTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: x0, reason: from getter */
            public final String getReviewSelectedImageChooseAnotherButton() {
                return this.reviewSelectedImageChooseAnotherButton;
            }

            @NotNull
            /* JADX INFO: renamed from: y, reason: from getter */
            public final String getChoose() {
                return this.choose;
            }

            @NotNull
            /* JADX INFO: renamed from: y0, reason: from getter */
            public final String getReviewSelectedImageConfirmButton() {
                return this.reviewSelectedImageConfirmButton;
            }

            @NotNull
            /* JADX INFO: renamed from: z, reason: from getter */
            public final OverridableText getChooseCaptureMethodBody() {
                return this.chooseCaptureMethodBody;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull String sessionToken, @Nullable String str, @NotNull List<IdConfig> enabledIdClasses, @NotNull String inquiryId, @NotNull String fromStep, @NotNull String fromComponent, boolean z10, boolean z11, @NotNull List<? extends CaptureOptionNativeMobile> enabledCaptureOptionsNativeMobile, @Nullable StepStyles.GovernmentIdStepStyle governmentIdStepStyle, @NotNull Strings strings, int i10, @NotNull String fieldKeyDocument, @NotNull String fieldKeyIdClass, long j10, boolean z12, @Nullable Integer num, @NotNull VideoCaptureConfig videoCaptureConfig, @NotNull NextStep.GovernmentId.AssetConfig assetConfig, boolean z13, @NotNull C12637a autoClassificationConfig, @NotNull StyleElements.Axis reviewCaptureButtonsAxis, @NotNull PendingPageTextPosition pendingPageTextVerticalPosition, @Nullable C1380a c1380a, boolean z14, @Nullable Integer num2, @NotNull EnumC12183i designVersion, @Nullable String str2, @Nullable C9766b c9766b) {
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(enabledIdClasses, "enabledIdClasses");
            Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
            Intrinsics.checkNotNullParameter(fromStep, "fromStep");
            Intrinsics.checkNotNullParameter(fromComponent, "fromComponent");
            Intrinsics.checkNotNullParameter(enabledCaptureOptionsNativeMobile, "enabledCaptureOptionsNativeMobile");
            Intrinsics.checkNotNullParameter(strings, "strings");
            Intrinsics.checkNotNullParameter(fieldKeyDocument, "fieldKeyDocument");
            Intrinsics.checkNotNullParameter(fieldKeyIdClass, "fieldKeyIdClass");
            Intrinsics.checkNotNullParameter(videoCaptureConfig, "videoCaptureConfig");
            Intrinsics.checkNotNullParameter(assetConfig, "assetConfig");
            Intrinsics.checkNotNullParameter(autoClassificationConfig, "autoClassificationConfig");
            Intrinsics.checkNotNullParameter(reviewCaptureButtonsAxis, "reviewCaptureButtonsAxis");
            Intrinsics.checkNotNullParameter(pendingPageTextVerticalPosition, "pendingPageTextVerticalPosition");
            Intrinsics.checkNotNullParameter(designVersion, "designVersion");
            this.sessionToken = sessionToken;
            this.countryCode = str;
            this.enabledIdClasses = enabledIdClasses;
            this.inquiryId = inquiryId;
            this.fromStep = fromStep;
            this.fromComponent = fromComponent;
            this.backStepEnabled = z10;
            this.cancelButtonEnabled = z11;
            this.enabledCaptureOptionsNativeMobile = enabledCaptureOptionsNativeMobile;
            this.styles = governmentIdStepStyle;
            this.strings = strings;
            this.imageCaptureCount = i10;
            this.fieldKeyDocument = fieldKeyDocument;
            this.fieldKeyIdClass = fieldKeyIdClass;
            this.manualCaptureButtonDelayMs = j10;
            this.shouldSkipReviewScreen = z12;
            this.theme = num;
            this.videoCaptureConfig = videoCaptureConfig;
            this.assetConfig = assetConfig;
            this.isEnabled = z13;
            this.autoClassificationConfig = autoClassificationConfig;
            this.reviewCaptureButtonsAxis = reviewCaptureButtonsAxis;
            this.pendingPageTextVerticalPosition = pendingPageTextVerticalPosition;
            this.digitalIdConfig = c1380a;
            this.staticCaptureTipsEnabled = z14;
            this.holographicTorchEnabledDurationMs = num2;
            this.designVersion = designVersion;
            this.flowWatermarkText = str2;
            this.customPendingPage = c9766b;
        }

        @NotNull
        /* JADX INFO: renamed from: A, reason: from getter */
        public final String getSessionToken() {
            return this.sessionToken;
        }

        @NotNull
        /* JADX INFO: renamed from: B, reason: from getter */
        public final StyleElements.Axis getReviewCaptureButtonsAxis() {
            return this.reviewCaptureButtonsAxis;
        }

        /* JADX INFO: renamed from: C, reason: from getter */
        public final boolean getShouldSkipReviewScreen() {
            return this.shouldSkipReviewScreen;
        }

        /* JADX INFO: renamed from: D, reason: from getter */
        public final boolean getStaticCaptureTipsEnabled() {
            return this.staticCaptureTipsEnabled;
        }

        @NotNull
        /* JADX INFO: renamed from: F, reason: from getter */
        public final Strings getStrings() {
            return this.strings;
        }

        @Nullable
        /* JADX INFO: renamed from: G, reason: from getter */
        public final StepStyles.GovernmentIdStepStyle getStyles() {
            return this.styles;
        }

        @NotNull
        /* JADX INFO: renamed from: H, reason: from getter */
        public final VideoCaptureConfig getVideoCaptureConfig() {
            return this.videoCaptureConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final NextStep.GovernmentId.AssetConfig getAssetConfig() {
            return this.assetConfig;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final C12637a getAutoClassificationConfig() {
            return this.autoClassificationConfig;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getBackStepEnabled() {
            return this.backStepEnabled;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getCancelButtonEnabled() {
            return this.cancelButtonEnabled;
        }

        /* JADX INFO: renamed from: isEnabled, reason: from getter */
        public final boolean getIsEnabled() {
            return this.isEnabled;
        }

        @Nullable
        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getCountryCode() {
            return this.countryCode;
        }

        @Nullable
        /* JADX INFO: renamed from: k, reason: from getter */
        public final C9766b getCustomPendingPage() {
            return this.customPendingPage;
        }

        @NotNull
        /* JADX INFO: renamed from: l, reason: from getter */
        public final EnumC12183i getDesignVersion() {
            return this.designVersion;
        }

        @NotNull
        /* JADX INFO: renamed from: n */
        public final List<CaptureOptionNativeMobile> m47034n() {
            return this.enabledCaptureOptionsNativeMobile;
        }

        @NotNull
        /* JADX INFO: renamed from: o */
        public final List<IdConfig> m47035o() {
            return this.enabledIdClasses;
        }

        @NotNull
        /* JADX INFO: renamed from: p, reason: from getter */
        public final String getFieldKeyDocument() {
            return this.fieldKeyDocument;
        }

        @NotNull
        /* JADX INFO: renamed from: q, reason: from getter */
        public final String getFieldKeyIdClass() {
            return this.fieldKeyIdClass;
        }

        @Nullable
        /* JADX INFO: renamed from: r, reason: from getter */
        public final String getFlowWatermarkText() {
            return this.flowWatermarkText;
        }

        @NotNull
        /* JADX INFO: renamed from: s, reason: from getter */
        public final String getFromComponent() {
            return this.fromComponent;
        }

        @NotNull
        /* JADX INFO: renamed from: t, reason: from getter */
        public final String getFromStep() {
            return this.fromStep;
        }

        /* JADX INFO: renamed from: u */
        public final boolean m47041u() {
            return this.enabledCaptureOptionsNativeMobile.size() > 1;
        }

        @Nullable
        /* JADX INFO: renamed from: v, reason: from getter */
        public final Integer getHolographicTorchEnabledDurationMs() {
            return this.holographicTorchEnabledDurationMs;
        }

        /* JADX INFO: renamed from: w, reason: from getter */
        public final int getImageCaptureCount() {
            return this.imageCaptureCount;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.sessionToken);
            dest.writeString(this.countryCode);
            List<IdConfig> list = this.enabledIdClasses;
            dest.writeInt(list.size());
            Iterator<IdConfig> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
            dest.writeString(this.inquiryId);
            dest.writeString(this.fromStep);
            dest.writeString(this.fromComponent);
            dest.writeInt(this.backStepEnabled ? 1 : 0);
            dest.writeInt(this.cancelButtonEnabled ? 1 : 0);
            List<CaptureOptionNativeMobile> list2 = this.enabledCaptureOptionsNativeMobile;
            dest.writeInt(list2.size());
            Iterator<CaptureOptionNativeMobile> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeString(it2.next().name());
            }
            dest.writeParcelable(this.styles, flags);
            this.strings.writeToParcel(dest, flags);
            dest.writeInt(this.imageCaptureCount);
            dest.writeString(this.fieldKeyDocument);
            dest.writeString(this.fieldKeyIdClass);
            dest.writeLong(this.manualCaptureButtonDelayMs);
            dest.writeInt(this.shouldSkipReviewScreen ? 1 : 0);
            Integer num = this.theme;
            if (num == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(num.intValue());
            }
            this.videoCaptureConfig.writeToParcel(dest, flags);
            dest.writeParcelable(this.assetConfig, flags);
            dest.writeInt(this.isEnabled ? 1 : 0);
            this.autoClassificationConfig.writeToParcel(dest, flags);
            dest.writeString(this.reviewCaptureButtonsAxis.name());
            dest.writeString(this.pendingPageTextVerticalPosition.name());
            C1380a c1380a = this.digitalIdConfig;
            if (c1380a == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                c1380a.writeToParcel(dest, flags);
            }
            dest.writeInt(this.staticCaptureTipsEnabled ? 1 : 0);
            Integer num2 = this.holographicTorchEnabledDurationMs;
            if (num2 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(num2.intValue());
            }
            dest.writeString(this.designVersion.name());
            dest.writeString(this.flowWatermarkText);
            dest.writeParcelable(this.customPendingPage, flags);
        }

        @NotNull
        /* JADX INFO: renamed from: x, reason: from getter */
        public final String getInquiryId() {
            return this.inquiryId;
        }

        /* JADX INFO: renamed from: y, reason: from getter */
        public final long getManualCaptureButtonDelayMs() {
            return this.manualCaptureButtonDelayMs;
        }

        @NotNull
        /* JADX INFO: renamed from: z, reason: from getter */
        public final PendingPageTextPosition getPendingPageTextVerticalPosition() {
            return this.pendingPageTextVerticalPosition;
        }
    }

    /* JADX INFO: renamed from: vo.d2$b */
    @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m29992d2 = {"Lvo/d2$b;", BuildConfig.FLAVOR, "<init>", "()V", "b", "d", "a", "c", "Lvo/d2$b$a;", "Lvo/d2$b$b;", "Lvo/d2$b$c;", "Lvo/d2$b$d;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class b {

        /* JADX INFO: renamed from: vo.d2$b$a */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lvo/d2$b$a;", "Lvo/d2$b;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class a extends b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final a f44461a = new a();

            public a() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return 1411335115;
            }

            @NotNull
            public String toString() {
                return "Back";
            }
        }

        /* JADX INFO: renamed from: vo.d2$b$b, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lvo/d2$b$b;", "Lvo/d2$b;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class C14250b extends b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final C14250b f44462a = new C14250b();

            public C14250b() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof C14250b);
            }

            public int hashCode() {
                return 1649914237;
            }

            @NotNull
            public String toString() {
                return "Canceled";
            }
        }

        /* JADX INFO: renamed from: vo.d2$b$c */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m29992d2 = {"Lvo/d2$b$c;", "Lvo/d2$b;", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "cause", "<init>", "(Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;)V", "a", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "()Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final InternalErrorInfo cause;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull InternalErrorInfo cause) {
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

        /* JADX INFO: renamed from: vo.d2$b$d */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lvo/d2$b$d;", "Lvo/d2$b;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class d extends b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final d f44464a = new d();

            public d() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof d);
            }

            public int hashCode() {
                return 1099427158;
            }

            @NotNull
            public String toString() {
                return "Finished";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: vo.d2$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f44465a;

        static {
            int[] iArr = new int[IdConfig.e.values().length];
            try {
                iArr[IdConfig.e.Front.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IdConfig.e.Back.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IdConfig.e.FrontOrBack.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IdConfig.e.BarcodePdf417.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IdConfig.e.PassportSignature.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f44465a = iArr;
        }
    }

    /* JADX INFO: renamed from: vo.d2$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.GovernmentIdWorkflow$render$2", m26366f = "GovernmentIdWorkflow.kt", m26367l = {157}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f44466t;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C12161d2.this.new d(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f44466t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C11042m c11042m = C11042m.f40865a;
                Context context = C12161d2.this.applicationContext;
                this.f44466t = 1;
                if (c11042m.m43493b(context, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            C12161d2.this.videoCaptureHelper.m28059a();
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: vo.d2$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.GovernmentIdWorkflow$render$3", m26366f = "GovernmentIdWorkflow.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f44468t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ AbstractC7629k<a, AbstractC12189j0, b, Object>.a f44469u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C12161d2 f44470v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(AbstractC7629k<? super a, AbstractC12189j0, ? extends b, ? extends Object>.a aVar, C12161d2 c12161d2, InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f44469u = aVar;
            this.f44470v = c12161d2;
        }

        /* JADX INFO: renamed from: p */
        public static final Unit m47118p(C12161d2 c12161d2, AbstractC7636r.c cVar) {
            c12161d2.m47009c1(cVar);
            return Unit.f28062a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new e(this.f44469u, this.f44470v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f44468t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            InterfaceC7626h<AbstractC7636r<? super a, AbstractC12189j0, ? extends b>> interfaceC7626hMo31523d = this.f44469u.mo31523d();
            final C12161d2 c12161d2 = this.f44470v;
            interfaceC7626hMo31523d.mo21498a(C7644z.m31632d(c12161d2, null, new Function1() { // from class: vo.e2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C12161d2.e.m47118p(c12161d2, (AbstractC7636r.c) obj2);
                }
            }, 1, null));
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: vo.d2$f */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.GovernmentIdWorkflow$renderScreen$1", m26366f = "GovernmentIdWorkflow.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class f extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f44471t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ a f44472u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC12189j0 f44473v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C12161d2 f44474w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ AbstractC7629k<a, AbstractC12189j0, b, Object>.a f44475x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(a aVar, AbstractC12189j0 abstractC12189j0, C12161d2 c12161d2, AbstractC7629k<? super a, AbstractC12189j0, ? extends b, ? extends Object>.a aVar2, InterfaceC4681b<? super f> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f44472u = aVar;
            this.f44473v = abstractC12189j0;
            this.f44474w = c12161d2;
            this.f44475x = aVar2;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new f(this.f44472u, this.f44473v, this.f44474w, this.f44475x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((f) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f44471t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            if (this.f44472u.m47035o().size() == 1) {
                AbstractC12189j0 abstractC12189j0 = this.f44473v;
                C12161d2 c12161d2 = this.f44474w;
                AbstractC7629k<a, AbstractC12189j0, b, Object>.a aVar = this.f44475x;
                a aVar2 = this.f44472u;
                C12161d2.m46967Z0(abstractC12189j0, c12161d2, aVar, aVar2, (IdConfig) CollectionsKt.m30033d0(aVar2.m47035o()), false);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: vo.d2$g */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.GovernmentIdWorkflow$renderScreen$24", m26366f = "GovernmentIdWorkflow.kt", m26367l = {774}, m26368m = "invokeSuspend")
    public static final class g extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f44476t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC7629k<a, AbstractC12189j0, b, Object>.a f44478v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ AbstractC12189j0 f44479w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(AbstractC7629k<? super a, AbstractC12189j0, ? extends b, ? extends Object>.a aVar, AbstractC12189j0 abstractC12189j0, InterfaceC4681b<? super g> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f44478v = aVar;
            this.f44479w = abstractC12189j0;
        }

        /* JADX INFO: renamed from: p */
        public static final Unit m47120p(AbstractC12189j0 abstractC12189j0, AbstractC7636r.c cVar) {
            cVar.m31589e(abstractC12189j0);
            return Unit.f28062a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C12161d2.this.new g(this.f44478v, this.f44479w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((g) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f44476t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C11042m c11042m = C11042m.f40865a;
                Context context = C12161d2.this.applicationContext;
                this.f44476t = 1;
                if (c11042m.m43493b(context, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            C12161d2.this.videoCaptureHelper.m28059a();
            InterfaceC7626h<AbstractC7636r<? super a, AbstractC12189j0, ? extends b>> interfaceC7626hMo31523d = this.f44478v.mo31523d();
            C12161d2 c12161d2 = C12161d2.this;
            final AbstractC12189j0 abstractC12189j0 = this.f44479w;
            interfaceC7626hMo31523d.mo21498a(C7644z.m31632d(c12161d2, null, new Function1() { // from class: vo.f2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C12161d2.g.m47120p(abstractC12189j0, (AbstractC7636r.c) obj2);
                }
            }, 1, null));
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: vo.d2$h */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class h extends C7245a implements Function1<IdConfig, Unit> {

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ AbstractC12189j0 f44480h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C12161d2 f44481i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AbstractC7629k<a, AbstractC12189j0, b, Object>.a f44482j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ a f44483k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(AbstractC12189j0 abstractC12189j0, C12161d2 c12161d2, AbstractC7629k<? super a, AbstractC12189j0, ? extends b, ? extends Object>.a aVar, a aVar2) {
            super(1, Intrinsics.C7244a.class, "selectIdClass", "renderScreen$selectIdClass(Lcom/withpersona/sdk2/inquiry/governmentid/GovernmentIdState;Lcom/withpersona/sdk2/inquiry/governmentid/GovernmentIdWorkflow;Lcom/squareup/workflow1/StatefulWorkflow$RenderContext;Lcom/withpersona/sdk2/inquiry/governmentid/GovernmentIdWorkflow$Input;Lcom/withpersona/sdk2/inquiry/governmentid/IdConfig;Z)V", 0);
            this.f44480h = abstractC12189j0;
            this.f44481i = c12161d2;
            this.f44482j = aVar;
            this.f44483k = aVar2;
        }

        /* JADX INFO: renamed from: a */
        public final void m47121a(IdConfig p8) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            C12161d2.m46968a1(this.f44480h, this.f44481i, this.f44482j, this.f44483k, p8, false, 32, null);
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IdConfig idConfig) {
            m47121a(idConfig);
            return Unit.f28062a;
        }
    }

    public C12161d2(@NotNull Context applicationContext, @NotNull InterfaceC7468s imageLoader, @NotNull C3882f.a submitVerificationWorkerFactory, @NotNull C12188j documentSelectWorker, @NotNull C6634j localVideoCaptureRenderer, @NotNull C6646v webRtcRenderer, @NotNull C13343t0 captureRenderer, @NotNull AutoClassifyWorker.C3220b autoClassifyWorkerFactory, @NotNull C12655o autoClassificationRenderer, @NotNull InterfaceC13301a cameraStatsManager, @NotNull C6664b navigationStateManager, @NotNull C3888c externalEventLogger, @NotNull TrackingEventsLogger trackingEventsLogger, @NotNull C5995b themeManager) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        Intrinsics.checkNotNullParameter(submitVerificationWorkerFactory, "submitVerificationWorkerFactory");
        Intrinsics.checkNotNullParameter(documentSelectWorker, "documentSelectWorker");
        Intrinsics.checkNotNullParameter(localVideoCaptureRenderer, "localVideoCaptureRenderer");
        Intrinsics.checkNotNullParameter(webRtcRenderer, "webRtcRenderer");
        Intrinsics.checkNotNullParameter(captureRenderer, "captureRenderer");
        Intrinsics.checkNotNullParameter(autoClassifyWorkerFactory, "autoClassifyWorkerFactory");
        Intrinsics.checkNotNullParameter(autoClassificationRenderer, "autoClassificationRenderer");
        Intrinsics.checkNotNullParameter(cameraStatsManager, "cameraStatsManager");
        Intrinsics.checkNotNullParameter(navigationStateManager, "navigationStateManager");
        Intrinsics.checkNotNullParameter(externalEventLogger, "externalEventLogger");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        Intrinsics.checkNotNullParameter(themeManager, "themeManager");
        this.applicationContext = applicationContext;
        this.imageLoader = imageLoader;
        this.submitVerificationWorkerFactory = submitVerificationWorkerFactory;
        this.documentSelectWorker = documentSelectWorker;
        this.localVideoCaptureRenderer = localVideoCaptureRenderer;
        this.webRtcRenderer = webRtcRenderer;
        this.captureRenderer = captureRenderer;
        this.autoClassifyWorkerFactory = autoClassifyWorkerFactory;
        this.autoClassificationRenderer = autoClassificationRenderer;
        this.cameraStatsManager = cameraStatsManager;
        this.navigationStateManager = navigationStateManager;
        this.externalEventLogger = externalEventLogger;
        this.trackingEventsLogger = trackingEventsLogger;
        this.themeManager = themeManager;
        this.videoCaptureHelper = new C6636l(null, 1, null);
    }

    /* JADX INFO: renamed from: A0 */
    public static final Unit m46918A0(final C12161d2 c12161d2, final AbstractC7629k.a aVar, final AbstractC12189j0 abstractC12189j0, final a aVar2, final InterfaceC12168f interfaceC12168f) {
        TrackingEventsLogger.logGovernmentIdButtonClickEvent$default(c12161d2.trackingEventsLogger, new GovernmentIdButtonEventData(GovIdCaptureButtonType.RETAKE_PHOTO, null, 2, null), false, 2, null);
        aVar.mo31523d().mo21498a(C7644z.m31632d(c12161d2, null, new Function1() { // from class: vo.d1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12161d2.m46920B0(abstractC12189j0, aVar2, interfaceC12168f, aVar, c12161d2, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: B0 */
    public static final Unit m46920B0(AbstractC12189j0 abstractC12189j0, a aVar, InterfaceC12168f interfaceC12168f, final AbstractC7629k.a aVar2, final C12161d2 c12161d2, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC12189j0 abstractC12189j1 = objM31587c instanceof AbstractC12189j0 ? (AbstractC12189j0) objM31587c : null;
        if (abstractC12189j1 == null) {
            return Unit.f28062a;
        }
        AbstractC12189j0.ReviewCapturedImage reviewCapturedImage = (AbstractC12189j0.ReviewCapturedImage) abstractC12189j0;
        AbstractC12189j0.WaitForAutocapture waitForAutocapture = new AbstractC12189j0.WaitForAutocapture(reviewCapturedImage.getCurrentPart(), ((AbstractC12189j0) action.m31587c()).mo47209D(), interfaceC12168f, C12152b3.m46858O((a) action.m31586b(), reviewCapturedImage.getCurrentPart().getSide()), abstractC12189j1.mo47208C(), abstractC12189j1.getPartIndex(), C12152b3.m46906x(action, false), EnumC6648x.Disconnected, aVar.getVideoCaptureConfig().getWebRtcJwt(), null, false, false, reviewCapturedImage.getCountryCode(), null, new Function0() { // from class: vo.r1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12161d2.m46922C0(aVar2, c12161d2);
            }
        }, 11776, null);
        waitForAutocapture.m47210F(true);
        action.m31589e(waitForAutocapture);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: C0 */
    public static final Unit m46922C0(AbstractC7629k.a aVar, final C12161d2 c12161d2) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c12161d2, null, new Function1() { // from class: vo.v1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12161d2.m46924D0(this.f44969a, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: D0 */
    public static final Unit m46924D0(C12161d2 c12161d2, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC12189j0.WaitForAutocapture waitForAutocapture = objM31587c instanceof AbstractC12189j0.WaitForAutocapture ? (AbstractC12189j0.WaitForAutocapture) objM31587c : null;
        if (waitForAutocapture != null) {
            action.m31589e(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture, null, null, null, null, null, 0, null, c12161d2.videoCaptureHelper.m28062d() ? EnumC6648x.Connected : EnumC6648x.Disconnected, null, null, false, false, null, null, null, 32639, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: E0 */
    public static final Unit m46926E0(InterfaceC7626h interfaceC7626h) {
        interfaceC7626h.mo21498a(b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: F0 */
    public static final Unit m46928F0(AbstractC7629k.a aVar, C12161d2 c12161d2, final AbstractC12189j0 abstractC12189j0) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c12161d2, null, new Function1() { // from class: vo.o1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12161d2.m46930G0(abstractC12189j0, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: G0 */
    public static final Unit m46930G0(AbstractC12189j0 abstractC12189j0, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC12189j0.ReviewCapturedImage.m47271N((AbstractC12189j0.ReviewCapturedImage) abstractC12189j0, null, null, null, null, null, 0, null, null, null, false, null, 1791, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: H0 */
    public static final Unit m46932H0(a aVar, AbstractC12189j0 abstractC12189j0, AbstractC7629k.a aVar2, C12161d2 c12161d2) {
        C12262x3.m47399h(aVar, (AbstractC12189j0.j) abstractC12189j0, aVar2, c12161d2.videoCaptureHelper, c12161d2.trackingEventsLogger);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: I0 */
    public static final Unit m46934I0(AbstractC7629k.a aVar, C12161d2 c12161d2) {
        C12152b3.m46862S(aVar, c12161d2.videoCaptureHelper);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: J0 */
    public static final Unit m46936J0(AbstractC7629k.a aVar, C12161d2 c12161d2) {
        C12152b3.m46862S(aVar, c12161d2.videoCaptureHelper);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: K0 */
    public static final Unit m46938K0(AbstractC7629k.a aVar) {
        C12152b3.m46904v(aVar);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: L0 */
    public static final Unit m46940L0(AbstractC7629k.a aVar, C12161d2 c12161d2, final AbstractC12189j0 abstractC12189j0) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c12161d2, null, new Function1() { // from class: vo.e1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12161d2.m46942M0(abstractC12189j0, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: M0 */
    public static final Unit m46942M0(AbstractC12189j0 abstractC12189j0, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC12189j0.ReviewSelectedImage.m47282N((AbstractC12189j0.ReviewSelectedImage) abstractC12189j0, null, null, null, null, null, null, 0, null, null, null, false, null, 3583, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: N0 */
    public static final Unit m46944N0(AbstractC7629k.a aVar, C12161d2 c12161d2) {
        C12152b3.m46862S(aVar, c12161d2.videoCaptureHelper);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: O0 */
    public static final AbstractC7636r m46946O0(final C12161d2 c12161d2, final AbstractC7629k.a aVar, final C3882f.b it) {
        final String string;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C3882f.b.c) {
            return C7644z.m31632d(c12161d2, null, new Function1() { // from class: vo.g1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12161d2.m46948P0(this.f44519a, aVar, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (!(it instanceof C3882f.b.C14038b)) {
            if (it instanceof C3882f.b.a) {
                return C7644z.m31632d(c12161d2, null, new Function1() { // from class: vo.i1
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C12161d2.m46952R0(it, c12161d2, aVar, (AbstractC7636r.c) obj);
                    }
                }, 1, null);
            }
            throw new C13944l();
        }
        C3882f.b.C14038b c14038b = (C3882f.b.C14038b) it;
        if (c14038b.getCause() instanceof GenericFileUploadErrorResponse.DocumentErrorResponse.GovernmentIdDimensionSizeError) {
            string = c12161d2.applicationContext.getString(C6910g.f27278t, Integer.valueOf(((GenericFileUploadErrorResponse.DocumentErrorResponse.GovernmentIdDimensionSizeError) c14038b.getCause()).getDetails().getMinDimensionSize()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            string = c12161d2.applicationContext.getString(C6910g.f27279u);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        return C7644z.m31632d(c12161d2, null, new Function1() { // from class: vo.h1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12161d2.m46950Q0(string, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: P0 */
    public static final Unit m46948P0(C12161d2 c12161d2, AbstractC7629k.a aVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        c12161d2.m47007b1(aVar, b.d.f44464a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Q0 */
    public static final Unit m46950Q0(String str, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        AbstractC12189j0 backState = ((AbstractC12189j0) action.m31587c()).getBackState();
        if (backState != null) {
            action.m31589e(backState.m47211u(str));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: R0 */
    public static final Unit m46952R0(C3882f.b bVar, C12161d2 c12161d2, AbstractC7629k.a aVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        AbstractC12189j0 backState = ((AbstractC12189j0) action.m31587c()).getBackState();
        C3882f.b.a aVar2 = (C3882f.b.a) bVar;
        if ((aVar2.getCause() instanceof InternalErrorInfo.NetworkErrorInfo) && ((InternalErrorInfo.NetworkErrorInfo) aVar2.getCause()).isRecoverable() && backState != null) {
            String string = c12161d2.applicationContext.getString(C6910g.f27231B);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            action.m31589e(backState.m47211u(string));
        } else {
            c12161d2.m47007b1(aVar, new b.c(aVar2.getCause()));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: S0 */
    public static final Unit m46954S0(C12161d2 c12161d2, AbstractC7629k.a aVar) {
        c12161d2.m47007b1(aVar, b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: T0 */
    public static final Unit m46956T0(C12161d2 c12161d2, AbstractC7629k.a aVar) {
        c12161d2.m47007b1(aVar, b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: U0 */
    public static final Unit m46958U0(AbstractC7629k.a aVar) {
        C12152b3.m46904v(aVar);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: V0 */
    public static final Unit m46960V0(AbstractC7629k.a aVar, C12161d2 c12161d2, final AbstractC12189j0 abstractC12189j0) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c12161d2, null, new Function1() { // from class: vo.q1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12161d2.m46962W0(abstractC12189j0, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: W0 */
    public static final Unit m46962W0(AbstractC12189j0 abstractC12189j0, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC12189j0.ShowInstructions.m47289H((AbstractC12189j0.ShowInstructions) abstractC12189j0, null, null, null, null, 0, null, null, null, 127, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: X0 */
    public static final AbstractC7636r<a, AbstractC12189j0, b> m46964X0(AbstractC12187i3.SideIdPart sideIdPart, final AbstractC12189j0 abstractC12189j0, C12161d2 c12161d2, String str, final String str2) {
        final InterfaceC12208n.GovernmentIdImage governmentIdImage = new InterfaceC12208n.GovernmentIdImage(C7218o.m30201d(new Frame(str, null, 2, null)), C12152b3.m46879e0(sideIdPart.getSide()), C12173g.m47163b(((AbstractC12189j0.ChooseCaptureMethod) abstractC12189j0).getCaptureConfig()), InterfaceC12208n.a.f44739c, null, null, 32, null);
        return C7644z.m31632d(c12161d2, null, new Function1() { // from class: vo.s1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12161d2.m46966Y0(abstractC12189j0, governmentIdImage, str2, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: Y0 */
    public static final Unit m46966Y0(AbstractC12189j0 abstractC12189j0, InterfaceC12208n.GovernmentIdImage governmentIdImage, String str, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC12189j0.ChooseCaptureMethod chooseCaptureMethod = objM31587c instanceof AbstractC12189j0.ChooseCaptureMethod ? (AbstractC12189j0.ChooseCaptureMethod) objM31587c : null;
        if (chooseCaptureMethod == null) {
            return Unit.f28062a;
        }
        AbstractC12189j0.ChooseCaptureMethod chooseCaptureMethod2 = chooseCaptureMethod;
        AbstractC12189j0.ChooseCaptureMethod chooseCaptureMethod3 = (AbstractC12189j0.ChooseCaptureMethod) abstractC12189j0;
        action.m31589e(new AbstractC12189j0.ReviewSelectedImage(chooseCaptureMethod3.getCurrentPart(), chooseCaptureMethod3.mo47209D(), chooseCaptureMethod3.getCaptureConfig(), governmentIdImage, str, chooseCaptureMethod2.mo47208C(), chooseCaptureMethod2.getPartIndex(), C12152b3.m46907y(action, false, 1, null), null, null, false, chooseCaptureMethod3.getCountryCode(), 1792, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Z0 */
    public static final void m46967Z0(AbstractC12189j0 abstractC12189j0, C12161d2 c12161d2, AbstractC7629k<? super a, AbstractC12189j0, ? extends b, ? extends Object>.a aVar, a aVar2, IdConfig idConfig, boolean z10) {
        AbstractC12189j0.ShowInstructions showInstructions = (AbstractC12189j0.ShowInstructions) abstractC12189j0;
        C12152b3.m46866W(showInstructions, aVar, aVar2, null, idConfig, c12161d2.videoCaptureHelper, new C11060v(null, null, null, 0, 0, 31, null), (3584 & Barcode.FORMAT_ITF) != 0 ? true : z10, (3584 & Barcode.FORMAT_QR_CODE) != 0 ? showInstructions.mo47208C() : idConfig.m47123f(), (3584 & Barcode.FORMAT_UPC_A) != 0 ? showInstructions.getPartIndex() : 0, (3584 & Barcode.FORMAT_UPC_E) != 0 ? null : null, (3584 & Barcode.FORMAT_PDF417) != 0 ? showInstructions.getCountryCode() : null);
    }

    /* JADX INFO: renamed from: a1 */
    public static /* synthetic */ void m46968a1(AbstractC12189j0 abstractC12189j0, C12161d2 c12161d2, AbstractC7629k.a aVar, a aVar2, IdConfig idConfig, boolean z10, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            z10 = true;
        }
        m46967Z0(abstractC12189j0, c12161d2, aVar, aVar2, idConfig, z10);
    }

    /* JADX INFO: renamed from: k0 */
    public static final AbstractC7636r m46973k0(final C12161d2 c12161d2, AbstractC12187i3.SideIdPart sideIdPart, final AbstractC12189j0 abstractC12189j0, final AbstractC7629k.a aVar, final C12188j.a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C12188j.a.c) {
            C12188j.a.c cVar = (C12188j.a.c) it;
            return m46964X0(sideIdPart, abstractC12189j0, c12161d2, cVar.getAbsoluteFilePath(), cVar.getFileName());
        }
        if (Intrinsics.m30301c(it, C12188j.a.C14254a.f44547a)) {
            return C7644z.m31632d(c12161d2, null, new Function1() { // from class: vo.k1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12161d2.m46977m0(abstractC12189j0, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (it instanceof C12188j.a.b) {
            return C7644z.m31632d(c12161d2, null, new Function1() { // from class: vo.m1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12161d2.m46975l0(this.f44722a, aVar, it, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: l0 */
    public static final Unit m46975l0(C12161d2 c12161d2, AbstractC7629k.a aVar, C12188j.a aVar2, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        c12161d2.m47007b1(aVar, new b.c(((C12188j.a.b) aVar2).getCause()));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m0 */
    public static final Unit m46977m0(AbstractC12189j0 abstractC12189j0, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC12189j0.ChooseCaptureMethod.m47232H((AbstractC12189j0.ChooseCaptureMethod) abstractC12189j0, null, null, null, 0, null, null, false, null, null, 447, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n0 */
    public static final Unit m46979n0(final AbstractC7629k.a aVar, final C12161d2 c12161d2, final AbstractC12189j0 abstractC12189j0, final a aVar2) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c12161d2, null, new Function1() { // from class: vo.f1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12161d2.m46981o0(abstractC12189j0, aVar2, aVar, c12161d2, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o0 */
    public static final Unit m46981o0(AbstractC12189j0 abstractC12189j0, a aVar, final AbstractC7629k.a aVar2, final C12161d2 c12161d2, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC12189j0.ChooseCaptureMethod chooseCaptureMethod = objM31587c instanceof AbstractC12189j0.ChooseCaptureMethod ? (AbstractC12189j0.ChooseCaptureMethod) objM31587c : null;
        if (chooseCaptureMethod == null) {
            return Unit.f28062a;
        }
        AbstractC12189j0.ChooseCaptureMethod chooseCaptureMethod2 = (AbstractC12189j0.ChooseCaptureMethod) abstractC12189j0;
        action.m31589e(new AbstractC12189j0.WaitForAutocapture(chooseCaptureMethod2.getCurrentPart(), chooseCaptureMethod2.mo47209D(), chooseCaptureMethod2.getCaptureConfig(), C12152b3.m46858O(aVar, chooseCaptureMethod2.getCurrentPart().getSide()), chooseCaptureMethod.mo47208C(), chooseCaptureMethod.getPartIndex(), C12152b3.m46907y(action, false, 1, null), EnumC6648x.Disconnected, aVar.getVideoCaptureConfig().getWebRtcJwt(), null, false, false, chooseCaptureMethod2.getCountryCode(), null, new Function0() { // from class: vo.t1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12161d2.m46983p0(aVar2, c12161d2);
            }
        }, 11776, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p0 */
    public static final Unit m46983p0(AbstractC7629k.a aVar, final C12161d2 c12161d2) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c12161d2, null, new Function1() { // from class: vo.u1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12161d2.m46985q0(this.f44945a, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: q0 */
    public static final Unit m46985q0(C12161d2 c12161d2, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC12189j0.WaitForAutocapture waitForAutocapture = objM31587c instanceof AbstractC12189j0.WaitForAutocapture ? (AbstractC12189j0.WaitForAutocapture) objM31587c : null;
        if (waitForAutocapture != null) {
            action.m31589e(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture, null, null, null, null, null, 0, null, c12161d2.videoCaptureHelper.m28062d() ? EnumC6648x.Connected : EnumC6648x.Disconnected, null, null, false, false, null, null, null, 32639, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r0 */
    public static final Unit m46987r0(AbstractC7629k.a aVar, final C12161d2 c12161d2, final AbstractC12189j0 abstractC12189j0) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c12161d2, null, new Function1() { // from class: vo.n1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12161d2.m46989s0(this.f44759a, abstractC12189j0, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: s0 */
    public static final Unit m46989s0(C12161d2 c12161d2, AbstractC12189j0 abstractC12189j0, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        c12161d2.documentSelectWorker.m47203g();
        action.m31589e(AbstractC12189j0.ChooseCaptureMethod.m47232H((AbstractC12189j0.ChooseCaptureMethod) abstractC12189j0, null, null, null, 0, null, null, true, null, null, 447, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: t0 */
    public static final Unit m46991t0(AbstractC7629k.a aVar, C12161d2 c12161d2) {
        C12152b3.m46862S(aVar, c12161d2.videoCaptureHelper);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: u0 */
    public static final Unit m46993u0(AbstractC7629k.a aVar) {
        C12152b3.m46904v(aVar);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: v0 */
    public static final void m46995v0(final AbstractC7629k.a aVar, final C12161d2 c12161d2, final b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        aVar.mo31523d().mo21498a(C7644z.m31632d(c12161d2, null, new Function1() { // from class: vo.p1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12161d2.m46997w0(this.f44904a, aVar, it, (AbstractC7636r.c) obj);
            }
        }, 1, null));
    }

    /* JADX INFO: renamed from: w0 */
    public static final Unit m46997w0(C12161d2 c12161d2, AbstractC7629k.a aVar, b bVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        c12161d2.m47007b1(aVar, bVar);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: x0 */
    public static final Unit m46999x0(AbstractC7629k.a aVar, C12161d2 c12161d2, final AbstractC12189j0 abstractC12189j0) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c12161d2, null, new Function1() { // from class: vo.j1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12161d2.m47001y0(abstractC12189j0, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: y0 */
    public static final Unit m47001y0(AbstractC12189j0 abstractC12189j0, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC12189j0.ChooseCaptureMethod.m47232H((AbstractC12189j0.ChooseCaptureMethod) abstractC12189j0, null, null, null, 0, null, null, false, null, null, 255, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: z0 */
    public static final Unit m47003z0(a aVar, AbstractC12189j0 abstractC12189j0, AbstractC7629k.a aVar2, C12161d2 c12161d2) {
        C12262x3.m47399h(aVar, (AbstractC12189j0.j) abstractC12189j0, aVar2, c12161d2.videoCaptureHelper, c12161d2.trackingEventsLogger);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Z */
    public final String m47004Z(a.Strings strings, IdConfig.e eVar, String str, String str2) {
        String strM47323a = strings.getChooseCaptureMethodBody().m47323a(str2, str, eVar);
        if (strM47323a != null) {
            return strM47323a;
        }
        String string = this.applicationContext.getString(C6910g.f27276r);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX INFO: renamed from: a0 */
    public final String m47005a0(a.Strings strings, IdConfig.e eVar, String str, String str2) {
        String strM47323a = strings.getChooseCaptureMethodTitle().m47323a(str2, str, eVar);
        if (strM47323a != null) {
            return strM47323a;
        }
        String string = this.applicationContext.getString(C6910g.f27277s);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX INFO: renamed from: b0 */
    public final String m47006b0(a.Strings strings, IdConfig.e eVar, String str, String str2) {
        String strM47323a = strings.getConfirmCaptureTitle().m47323a(str2, str, eVar);
        return strM47323a == null ? BuildConfig.FLAVOR : strM47323a;
    }

    /* JADX INFO: renamed from: b1 */
    public final void m47007b1(AbstractC7629k<? super a, AbstractC12189j0, ? extends b, ? extends Object>.a context, b output) {
        C12152b3.m46873b0(context, output, this.videoCaptureHelper);
    }

    /* JADX INFO: renamed from: c0 */
    public final String m47008c0(a.Strings strings, IdConfig.e eVar) {
        String str = strings.m47108w0().get(eVar);
        if (str != null) {
            return str;
        }
        String string = this.applicationContext.getString(C6910g.f27280v);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX INFO: renamed from: c1 */
    public final void m47009c1(AbstractC7636r<? super a, AbstractC12189j0, ? extends b>.c updater) {
        updater.m31588d(new b.c(new InternalErrorInfo.WebRtcIntegrationErrorInfo("WebRTC is listed as the preferred or only capture method, but it has not been configured for this project.")));
    }

    /* JADX INFO: renamed from: d0 */
    public final String m47010d0(a.Strings strings, IdConfig.e eVar) {
        String str = strings.m47050B0().get(eVar);
        if (str != null) {
            return str;
        }
        String string = this.applicationContext.getString(C6910g.f27281w);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p277ln.AbstractC7629k
    @Nullable
    /* JADX INFO: renamed from: d1, reason: merged with bridge method [inline-methods] */
    public Snapshot mo22137g(@NotNull AbstractC12189j0 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (m47016g0(state)) {
            return null;
        }
        return C8809r.m36191a(state);
    }

    /* JADX INFO: renamed from: e0 */
    public final String m47012e0(AbstractC12189j0 abstractC12189j0) {
        if ((abstractC12189j0 instanceof AbstractC12189j0.CountdownToCapture) || (abstractC12189j0 instanceof AbstractC12189j0.ReviewCapturedImage) || (abstractC12189j0 instanceof AbstractC12189j0.WaitForAutocapture) || (abstractC12189j0 instanceof AbstractC12189j0.FinalizeLocalVideoCapture) || (abstractC12189j0 instanceof AbstractC12189j0.f) || (abstractC12189j0 instanceof AbstractC12189j0.HolographicTorchDelay)) {
            return "camera_screen";
        }
        if ((abstractC12189j0 instanceof AbstractC12189j0.ChooseCaptureMethod) || (abstractC12189j0 instanceof AbstractC12189j0.ReviewSelectedImage) || (abstractC12189j0 instanceof AbstractC12189j0.ShowInstructions) || (abstractC12189j0 instanceof AbstractC12189j0.Submit) || (abstractC12189j0 instanceof AbstractC12189j0.AutoClassificationError) || (abstractC12189j0 instanceof AbstractC12189j0.AutoClassificationManualSelect) || (abstractC12189j0 instanceof AbstractC12189j0.RestartStep)) {
            return null;
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: e1 */
    public final boolean m47013e1(AbstractC12189j0 abstractC12189j0) {
        if ((abstractC12189j0 instanceof AbstractC12189j0.CountdownToCapture) || (abstractC12189j0 instanceof AbstractC12189j0.f) || (abstractC12189j0 instanceof AbstractC12189j0.WaitForAutocapture) || (abstractC12189j0 instanceof AbstractC12189j0.FinalizeLocalVideoCapture) || (abstractC12189j0 instanceof AbstractC12189j0.HolographicTorchDelay)) {
            return true;
        }
        if ((abstractC12189j0 instanceof AbstractC12189j0.ChooseCaptureMethod) || (abstractC12189j0 instanceof AbstractC12189j0.ReviewSelectedImage) || (abstractC12189j0 instanceof AbstractC12189j0.ShowInstructions) || (abstractC12189j0 instanceof AbstractC12189j0.Submit) || (abstractC12189j0 instanceof AbstractC12189j0.ReviewCapturedImage) || (abstractC12189j0 instanceof AbstractC12189j0.AutoClassificationError) || (abstractC12189j0 instanceof AbstractC12189j0.AutoClassificationManualSelect) || (abstractC12189j0 instanceof AbstractC12189j0.RestartStep)) {
            return false;
        }
        throw new C13944l();
    }

    @Override // p277ln.AbstractC7629k
    @NotNull
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public AbstractC12189j0 mo22135d(@NotNull a props, @Nullable Snapshot snapshot) {
        Intrinsics.checkNotNullParameter(props, "props");
        AbstractC12189j0 abstractC12189j0 = null;
        Parcelable parcelable = null;
        if (snapshot != null) {
            C4728h c4728hM31556b = snapshot.m31556b();
            if (c4728hM31556b.m22450I() <= 0) {
                c4728hM31556b = null;
            }
            if (c4728hM31556b != null) {
                Parcel parcelObtain = Parcel.obtain();
                Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain()");
                byte[] bArrMo22455O = c4728hM31556b.mo22455O();
                parcelObtain.unmarshall(bArrMo22455O, 0, bArrMo22455O.length);
                parcelObtain.setDataPosition(0);
                Parcelable parcelable2 = parcelObtain.readParcelable(Snapshot.class.getClassLoader());
                Intrinsics.checkNotNull(parcelable2);
                Intrinsics.checkNotNullExpressionValue(parcelable2, "parcel.readParcelable<T>…class.java.classLoader)!!");
                parcelObtain.recycle();
                parcelable = parcelable2;
            }
            abstractC12189j0 = (AbstractC12189j0) parcelable;
        }
        if (abstractC12189j0 != null) {
            return abstractC12189j0;
        }
        if (props.getAutoClassificationConfig().getIsEnabled() && !this.videoCaptureHelper.m28061c(props)) {
            if (props.m47041u()) {
                return new AbstractC12189j0.ChooseCaptureMethod(new AbstractC12187i3.SideIdPart(IdConfig.e.Front), C7220p.m30215k(), C7220p.m30215k(), 0, props.getCountryCode(), new InterfaceC12168f.AutoClassifyConfig(props.getAutoClassificationConfig()), false, null, null, 320, null);
            }
            return new AbstractC12189j0.WaitForAutocapture(new AbstractC12187i3.SideIdPart(IdConfig.e.Front), C7220p.m30215k(), new InterfaceC12168f.AutoClassifyConfig(props.getAutoClassificationConfig()), props.getDesignVersion() == EnumC12183i.K0000 ? InterfaceC12267y3.b.a.Hidden : InterfaceC12267y3.b.a.Enabled, C7220p.m30215k(), 0, null, EnumC6648x.Disconnected, props.getVideoCaptureConfig().getWebRtcJwt(), null, false, false, props.getCountryCode(), null, null, 28160, null);
        }
        return new AbstractC12189j0.ShowInstructions(null, null, null, null, 0, props.getCountryCode(), null, null, 223, null);
    }

    /* JADX INFO: renamed from: f1 */
    public final C7361m m47015f1(Object obj, AbstractC12189j0 abstractC12189j0) {
        return new C7361m(obj, abstractC12189j0.getDidGoBack() ? EnumC7360l.SLIDE_OUT : EnumC7360l.SLIDE_IN);
    }

    /* JADX INFO: renamed from: g0 */
    public final boolean m47016g0(AbstractC12189j0 state) {
        while (state != null) {
            if ((state instanceof AbstractC12189j0.AutoClassificationError) || (state instanceof AbstractC12189j0.AutoClassificationManualSelect)) {
                return true;
            }
            state = state.getBackState();
        }
        return false;
    }

    /* JADX INFO: renamed from: h0 */
    public final C8804m<Object> m47017h0(Object obj, String str) {
        return new C8804m<>(obj, str);
    }

    @Override // p277ln.AbstractC7629k
    @NotNull
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public Object mo22136f(@NotNull a renderProps, @NotNull AbstractC12189j0 renderState, @NotNull AbstractC7629k<? super a, AbstractC12189j0, ? extends b, ? extends Object>.a context) {
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM47019j0 = m47019j0(renderProps, renderState, context);
        String strM47012e0 = m47012e0(renderState);
        if (strM47012e0 != null) {
            objM47019j0 = m47017h0(objM47019j0, strM47012e0);
        }
        if (!m47013e1(renderState)) {
            context.mo31521b("close_camera", new d(null));
        }
        if (!this.videoCaptureHelper.m28064f(renderProps) && C12928g.m49500e(this.applicationContext)) {
            context.mo31521b("output_webrtc_error", new e(context, this, null));
        }
        return m47015f1(objM47019j0, renderState);
    }

    /* JADX WARN: Code duplicated, block: B:76:0x025e  */
    /* JADX INFO: renamed from: j0 */
    public final Object m47019j0(final a renderProps, final AbstractC12189j0 renderState, final AbstractC7629k<? super a, AbstractC12189j0, ? extends b, ? extends Object>.a context) {
        InterfaceC3893h takePhoto;
        RemoteImage idFrontPictograph;
        RemoteImage remoteImage;
        int i10;
        InterfaceC12969c<? extends AbstractC12189j0> interfaceC12969cM30323b = C7252d0.m30323b(renderState.getClass());
        final InterfaceC7626h<? super b> interfaceC7626h = new InterfaceC7626h() { // from class: vo.p0
            @Override // p277ln.InterfaceC7626h
            /* JADX INFO: renamed from: a */
            public final void mo21498a(Object obj) {
                C12161d2.m46995v0(context, this, (C12161d2.b) obj);
            }
        };
        C6664b.m28160d(this.navigationStateManager, renderProps.getBackStepEnabled(), renderProps.getCancelButtonEnabled(), renderProps.getIsEnabled() && !(renderState instanceof AbstractC12189j0.Submit), false, 8, null);
        boolean z10 = renderState instanceof AbstractC12189j0.AutoClassificationError;
        if (z10) {
            takePhoto = InterfaceC3893h.a.f16396a;
        } else if (renderState instanceof AbstractC12189j0.AutoClassificationManualSelect) {
            takePhoto = InterfaceC3893h.b.f16397a;
        } else if (renderState instanceof AbstractC12189j0.ShowInstructions) {
            takePhoto = InterfaceC3893h.h.f16403a;
        } else if (renderState instanceof AbstractC12189j0.ChooseCaptureMethod) {
            takePhoto = new InterfaceC3893h.Prompt(((AbstractC12189j0.ChooseCaptureMethod) renderState).getPartIndex());
        } else if ((renderState instanceof AbstractC12189j0.WaitForAutocapture) || (renderState instanceof AbstractC12189j0.CountdownToCapture) || (renderState instanceof AbstractC12189j0.FinalizeLocalVideoCapture) || (renderState instanceof AbstractC12189j0.f) || (renderState instanceof AbstractC12189j0.HolographicTorchDelay)) {
            takePhoto = new InterfaceC3893h.TakePhoto(renderState.getPartIndex());
        } else if (renderState instanceof AbstractC12189j0.ReviewCapturedImage) {
            takePhoto = new InterfaceC3893h.Check(((AbstractC12189j0.ReviewCapturedImage) renderState).getPartIndex());
        } else if (renderState instanceof AbstractC12189j0.ReviewSelectedImage) {
            takePhoto = new InterfaceC3893h.CheckUpload(((AbstractC12189j0.ReviewSelectedImage) renderState).getPartIndex());
        } else if (renderState instanceof AbstractC12189j0.Submit) {
            takePhoto = InterfaceC3893h.e.f16400a;
        } else {
            if (!(renderState instanceof AbstractC12189j0.RestartStep)) {
                throw new C13944l();
            }
            takePhoto = InterfaceC3893h.g.f16402a;
        }
        this.externalEventLogger.m19866c(new AbstractC3894i.c(renderProps.getFromStep(), takePhoto));
        if (!Intrinsics.m30301c(this.previousStateClass, interfaceC12969cM30323b)) {
            TrackingEventsLogger.logInquiryPageViewEvent$default(this.trackingEventsLogger, renderProps.getFromStep(), takePhoto.toString(), false, 4, null);
            if (Intrinsics.m30301c(interfaceC12969cM30323b, C7252d0.m30323b(AbstractC12189j0.WaitForAutocapture.class))) {
                TrackingEventsLogger trackingEventsLogger = this.trackingEventsLogger;
                GovIdCaptureState govIdCaptureState = GovIdCaptureState.LOADING;
                IdConfig.e eVarM46860Q = C12152b3.m46860Q(renderState.getCurrentPart());
                TrackingEventsLogger.logGovernmentIdStateEvent$default(trackingEventsLogger, new GovernmentIdStateEventData(govIdCaptureState, null, eVarM46860Q != null ? C12152b3.m46877d0(eVarM46860Q) : null, null, 8, null), false, 2, null);
            }
            this.previousStateClass = interfaceC12969cM30323b;
        }
        if (renderState instanceof AbstractC12189j0.ShowInstructions) {
            context.mo31521b("check_if_single_id_class", new f(renderProps, renderState, this, context, null));
            String title = renderProps.getStrings().getTitle();
            String prompt = renderProps.getStrings().getPrompt();
            String choose = renderProps.getStrings().getChoose();
            String instructionsDisclaimer = renderProps.getStrings().getInstructionsDisclaimer();
            List<EnabledIdClass> listM46857N = C12152b3.m46857N(renderProps);
            h hVar = new h(renderState, this, context, renderProps);
            NextStep.GovernmentId.AssetConfig.SelectPage selectPage = renderProps.getAssetConfig().getSelectPage();
            StepStyles.GovernmentIdStepStyle styles = renderProps.getStyles();
            return new InterfaceC12267y3.e(title, prompt, choose, instructionsDisclaimer, listM46857N, this.navigationStateManager.m28161b(), hVar, styles, selectPage, renderProps.getIsEnabled(), new Function0() { // from class: vo.r0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C12161d2.m46944N0(context, this);
                }
            }, new Function0() { // from class: vo.u0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C12161d2.m46958U0(context);
                }
            }, ((AbstractC12189j0.ShowInstructions) renderState).getError(), new Function0() { // from class: vo.v0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C12161d2.m46960V0(context, this, renderState);
                }
            }, this.themeManager.m26331a().getIconStyle(), renderProps.getStrings().getSelectPageNavBarTitle(), null, 65536, null);
        }
        if (renderState instanceof AbstractC12189j0.ChooseCaptureMethod) {
            AbstractC12189j0.ChooseCaptureMethod chooseCaptureMethod = (AbstractC12189j0.ChooseCaptureMethod) renderState;
            final AbstractC12187i3.SideIdPart currentPart = chooseCaptureMethod.getCurrentPart();
            if (chooseCaptureMethod.getChoosingDocumentToUpload()) {
                C7641w.m31623l(context, this.documentSelectWorker, C7252d0.m30332k(C12188j.class), BuildConfig.FLAVOR, new Function1() { // from class: vo.w0
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C12161d2.m46973k0(this.f44982a, currentPart, renderState, context, (C12188j.a) obj);
                    }
                });
            }
            NextStep.GovernmentId.AssetConfig.PromptPage promptPage = renderProps.getAssetConfig().getPromptPage();
            List<CaptureOptionNativeMobile> listM47034n = renderProps.m47034n();
            String strM47005a0 = m47005a0(renderProps.getStrings(), currentPart.getSide(), C12173g.m47163b(chooseCaptureMethod.getCaptureConfig()), chooseCaptureMethod.getCountryCode());
            String strM47004Z = m47004Z(renderProps.getStrings(), currentPart.getSide(), C12173g.m47163b(chooseCaptureMethod.getCaptureConfig()), chooseCaptureMethod.getCountryCode());
            String chooseCaptureMethodCameraButton = renderProps.getStrings().getChooseCaptureMethodCameraButton();
            String chooseCaptureMethodUploadButton = renderProps.getStrings().getChooseCaptureMethodUploadButton();
            C6663a c6663aM28161b = this.navigationStateManager.m28161b();
            Function0 function0 = new Function0() { // from class: vo.x0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C12161d2.m46979n0(context, this, renderState, renderProps);
                }
            };
            Function0 function1 = new Function0() { // from class: vo.y0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C12161d2.m46987r0(context, this, renderState);
                }
            };
            Function0 function2 = new Function0() { // from class: vo.z0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C12161d2.m46991t0(context, this);
                }
            };
            Function0 function3 = new Function0() { // from class: vo.b1
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C12161d2.m46993u0(context);
                }
            };
            String error = chooseCaptureMethod.getError();
            Function0 function4 = new Function0() { // from class: vo.c1
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C12161d2.m46999x0(context, this, renderState);
                }
            };
            StepStyles.GovernmentIdStepStyle styles2 = renderProps.getStyles();
            IdConfig.e side = chooseCaptureMethod.getCurrentPart().getSide();
            int[] iArr = c.f44465a;
            int i11 = iArr[side.ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 != 5) {
                                throw new C13944l();
                            }
                            if (promptPage != null) {
                                idFrontPictograph = promptPage.getPassportSignaturePictograph();
                                remoteImage = idFrontPictograph;
                            }
                        } else if (promptPage != null) {
                            idFrontPictograph = promptPage.getBarcodePdf417Pictograph();
                            remoteImage = idFrontPictograph;
                        }
                    }
                    remoteImage = null;
                } else if (promptPage != null) {
                    idFrontPictograph = promptPage.getIdBackPictograph();
                    remoteImage = idFrontPictograph;
                } else {
                    remoteImage = null;
                }
            } else if (C12173g.m47162a(chooseCaptureMethod.getCaptureConfig()) == EnumC3881e.Passport) {
                if (promptPage != null) {
                    idFrontPictograph = promptPage.getPassportFrontPictograph();
                    remoteImage = idFrontPictograph;
                } else {
                    remoteImage = null;
                }
            } else if (promptPage != null) {
                idFrontPictograph = promptPage.getIdFrontPictograph();
                remoteImage = idFrontPictograph;
            } else {
                remoteImage = null;
            }
            int i12 = iArr[chooseCaptureMethod.getCurrentPart().getSide().ordinal()];
            if (i12 != 1) {
                i10 = (i12 == 2 || i12 == 4) ? C12222p3.f44911d : C12222p3.f44912e;
            } else {
                i10 = C12173g.m47162a(chooseCaptureMethod.getCaptureConfig()) == EnumC3881e.Passport ? C12222p3.f44913f : C12222p3.f44912e;
            }
            int i13 = i10;
            String requestPageNavBarTitle = renderProps.getStrings().getRequestPageNavBarTitle();
            if (requestPageNavBarTitle == null) {
                requestPageNavBarTitle = renderProps.getStrings().getCapturePageNavBarTitle();
            }
            return new InterfaceC12267y3.c(listM47034n, strM47005a0, strM47004Z, chooseCaptureMethodCameraButton, chooseCaptureMethodUploadButton, c6663aM28161b, function0, function1, function2, function3, error, function4, styles2, remoteImage, i13, requestPageNavBarTitle, null, 65536, null);
        }
        if (renderState instanceof AbstractC12189j0.WaitForAutocapture) {
            return this.captureRenderer.m50921n0(renderProps, (AbstractC12189j0.WaitForAutocapture) renderState, context, this.videoCaptureHelper, interfaceC7626h);
        }
        if (renderState instanceof AbstractC12189j0.CountdownToCapture) {
            return this.captureRenderer.m50919Y(renderProps, (AbstractC12189j0.CountdownToCapture) renderState, context, this.videoCaptureHelper, interfaceC7626h);
        }
        if (renderState instanceof AbstractC12189j0.ReviewCapturedImage) {
            AbstractC12189j0.ReviewCapturedImage reviewCapturedImage = (AbstractC12189j0.ReviewCapturedImage) renderState;
            TrackingEventsLogger.logGovernmentIdStateEvent$default(this.trackingEventsLogger, new GovernmentIdStateEventData(GovIdCaptureState.CONFIRMING, null, C12152b3.m46877d0(reviewCapturedImage.getCurrentPart().getSide()), null, 8, null), false, 2, null);
            final InterfaceC12168f captureConfig = reviewCapturedImage.getCaptureConfig();
            IdConfig.IdSideConfig idSideConfigM47165d = C12173g.m47165d(captureConfig, reviewCapturedImage.getCurrentPart().getSide());
            Frame frame = (Frame) CollectionsKt.m30033d0(reviewCapturedImage.getIdForReview().mo47337j3());
            if (reviewCapturedImage.getSubmittingForAutoClassification()) {
                C12262x3.m47401j(renderProps, (AbstractC12189j0.j) renderState, context, this.videoCaptureHelper, this.autoClassifyWorkerFactory);
            }
            return new AlertContainerScreen(C5415y1.m24789c(new InterfaceC12267y3.i(this.imageLoader, C12152b3.m46856M(renderProps.getStrings(), reviewCapturedImage.getCurrentPart().getSide(), C12173g.m47163b(reviewCapturedImage.getCaptureConfig()), reviewCapturedImage.getCountryCode()), renderProps.getStrings().getCaptureDisclaimer(), idSideConfigM47165d.getOverlay(), frame.getAbsoluteFilePath(), reviewCapturedImage.getCurrentPart().getSide(), C12173g.m47162a(captureConfig), this.navigationStateManager.m28161b(), new Function0() { // from class: vo.a1
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C12161d2.m47003z0(renderProps, renderState, context, this);
                }
            }, renderProps.getStrings().getButtonSubmit(), new Function0() { // from class: vo.l1
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C12161d2.m46918A0(this.f44712a, context, renderState, renderProps, captureConfig);
                }
            }, renderProps.getStrings().getButtonRetake(), m47006b0(renderProps.getStrings(), reviewCapturedImage.getCurrentPart().getSide(), C12173g.m47163b(reviewCapturedImage.getCaptureConfig()), reviewCapturedImage.getCountryCode()), new Function0() { // from class: vo.w1
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C12161d2.m46926E0(interfaceC7626h);
                }
            }, renderProps.getStyles(), reviewCapturedImage.getError(), new Function0() { // from class: vo.x1
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C12161d2.m46928F0(context, this, renderState);
                }
            }, renderProps.getAssetConfig().getCapturePage(), renderProps.getIsEnabled() && !reviewCapturedImage.getSubmittingForAutoClassification(), reviewCapturedImage.getSubmittingForAutoClassification(), renderProps.getReviewCaptureButtonsAxis(), renderProps.getDesignVersion(), false, renderProps.getStrings().getCheckPageNavBarTitle(), null, 20971520, null)), null, 2, null);
        }
        if (!(renderState instanceof AbstractC12189j0.ReviewSelectedImage)) {
            if (renderState instanceof AbstractC12189j0.Submit) {
                AbstractC12189j0.Submit submit = (AbstractC12189j0.Submit) renderState;
                C7641w.m31623l(context, this.submitVerificationWorkerFactory.mo19853a(renderProps.getSessionToken(), renderProps.getInquiryId(), renderProps.getFromComponent(), renderProps.getFromStep(), submit.getGovernmentIdRequestArguments(), submit.getWebRtcObjectId(), submit.getCameraProperties()), C7252d0.m30332k(C3882f.class), BuildConfig.FLAVOR, new Function1() { // from class: vo.q0
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C12161d2.m46946O0(this.f44915a, context, (C3882f.b) obj);
                    }
                });
                C6664b.m28160d(this.navigationStateManager, false, false, false, false, 12, null);
                return new InterfaceC12267y3.k(renderProps.getStrings().getProcessingTitle(), renderProps.getStrings().getProcessingDescription(), renderProps.getStyles(), renderProps.getAssetConfig().getPendingPage(), this.navigationStateManager.m28161b(), new Function0() { // from class: vo.s0
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C12161d2.m46954S0(this.f44925a, context);
                    }
                }, new Function0() { // from class: vo.t0
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C12161d2.m46956T0(this.f44935a, context);
                    }
                }, renderProps.getPendingPageTextVerticalPosition(), false, renderProps.getStrings().getPendingPageNavBarTitle(), null, 1280, null);
            }
            if (renderState instanceof AbstractC12189j0.FinalizeLocalVideoCapture) {
                return this.localVideoCaptureRenderer.m28053i(renderProps, (AbstractC12189j0.FinalizeLocalVideoCapture) renderState, context, this.videoCaptureHelper);
            }
            if (renderState instanceof AbstractC12189j0.f) {
                return this.webRtcRenderer.m28083j(renderProps, (AbstractC12189j0.f) renderState, context, this.videoCaptureHelper);
            }
            if (renderState instanceof AbstractC12189j0.HolographicTorchDelay) {
                return this.captureRenderer.m50920j0(renderProps, (AbstractC12189j0.HolographicTorchDelay) renderState, context, this.videoCaptureHelper, interfaceC7626h);
            }
            if (z10) {
                return this.autoClassificationRenderer.m48343n(renderProps, (AbstractC12189j0.AutoClassificationError) renderState, context, this.videoCaptureHelper);
            }
            if (renderState instanceof AbstractC12189j0.AutoClassificationManualSelect) {
                return this.autoClassificationRenderer.m48344t(renderProps, (AbstractC12189j0.AutoClassificationManualSelect) renderState, context, this.videoCaptureHelper);
            }
            if (!(renderState instanceof AbstractC12189j0.RestartStep)) {
                throw new C13944l();
            }
            context.mo31521b("restart_step", new g(context, mo22135d(renderProps, null), null));
            return new InterfaceC12267y3.h(null, 1, null);
        }
        AbstractC12189j0.ReviewSelectedImage reviewSelectedImage = (AbstractC12189j0.ReviewSelectedImage) renderState;
        TrackingEventsLogger.logGovernmentIdStateEvent$default(this.trackingEventsLogger, new GovernmentIdStateEventData(GovIdCaptureState.CONFIRMING, null, C12152b3.m46877d0(reviewSelectedImage.getCurrentPart().getSide()), null, 8, null), false, 2, null);
        AbstractC12187i3.SideIdPart currentPart2 = reviewSelectedImage.getCurrentPart();
        if (reviewSelectedImage.getSubmittingForAutoClassification()) {
            C12262x3.m47401j(renderProps, (AbstractC12189j0.j) renderState, context, this.videoCaptureHelper, this.autoClassifyWorkerFactory);
        }
        InterfaceC7468s interfaceC7468s = this.imageLoader;
        String strM47010d0 = m47010d0(renderProps.getStrings(), currentPart2.getSide());
        String strM47008c0 = m47008c0(renderProps.getStrings(), currentPart2.getSide());
        String reviewSelectedImageConfirmButton = renderProps.getStrings().getReviewSelectedImageConfirmButton();
        String reviewSelectedImageChooseAnotherButton = renderProps.getStrings().getReviewSelectedImageChooseAnotherButton();
        String absoluteFilePath = ((Frame) CollectionsKt.m30033d0(reviewSelectedImage.getIdForReview().mo47337j3())).getAbsoluteFilePath();
        String mimeType = ((Frame) CollectionsKt.m30033d0(reviewSelectedImage.getIdForReview().mo47337j3())).getMimeType();
        String fileName = reviewSelectedImage.getFileName();
        C6663a c6663aM28161b2 = this.navigationStateManager.m28161b();
        String error2 = reviewSelectedImage.getError();
        boolean submittingForAutoClassification = reviewSelectedImage.getSubmittingForAutoClassification();
        StepStyles.GovernmentIdStepStyle styles3 = renderProps.getStyles();
        String reviewUploadPageNavBarTitle = renderProps.getStrings().getReviewUploadPageNavBarTitle();
        if (reviewUploadPageNavBarTitle == null) {
            reviewUploadPageNavBarTitle = renderProps.getStrings().getCapturePageNavBarTitle();
        }
        return new InterfaceC12267y3.j(interfaceC7468s, strM47010d0, strM47008c0, reviewSelectedImageConfirmButton, reviewSelectedImageChooseAnotherButton, absoluteFilePath, mimeType, fileName, c6663aM28161b2, new Function0() { // from class: vo.y1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12161d2.m46932H0(renderProps, renderState, context, this);
            }
        }, new Function0() { // from class: vo.z1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12161d2.m46934I0(context, this);
            }
        }, new Function0() { // from class: vo.a2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12161d2.m46936J0(context, this);
            }
        }, new Function0() { // from class: vo.b2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12161d2.m46938K0(context);
            }
        }, error2, new Function0() { // from class: vo.c2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12161d2.m46940L0(context, this, renderState);
            }
        }, styles3, submittingForAutoClassification, reviewUploadPageNavBarTitle, null, 262144, null);
    }
}
