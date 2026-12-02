package com.withpersona.sdk2.inquiry.tracking;

import android.content.Context;
import androidx.work.AbstractC0839c;
import androidx.work.C0838b;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.appsflyer.sdk_base.referrer.Payload;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.network.core.NetworkStateManager;
import com.withpersona.sdk2.inquiry.tracking.model.CameraInfoEventData;
import com.withpersona.sdk2.inquiry.tracking.model.DebugLogEventData;
import com.withpersona.sdk2.inquiry.tracking.model.GovernmentIdButtonEventData;
import com.withpersona.sdk2.inquiry.tracking.model.GovernmentIdStateEventData;
import com.withpersona.sdk2.inquiry.tracking.model.InquiryConfigData;
import com.withpersona.sdk2.inquiry.tracking.model.InquiryEndEventData;
import com.withpersona.sdk2.inquiry.tracking.model.InquiryEndReason;
import com.withpersona.sdk2.inquiry.tracking.model.InquiryStartEventData;
import com.withpersona.sdk2.inquiry.tracking.model.IntegrationEventData;
import com.withpersona.sdk2.inquiry.tracking.model.NfcErrorEventData;
import com.withpersona.sdk2.inquiry.tracking.model.NfcScanEventData;
import com.withpersona.sdk2.inquiry.tracking.model.PermissionTrackingEventData;
import com.withpersona.sdk2.inquiry.tracking.model.SelfieCaptureButtonEventData;
import com.withpersona.sdk2.inquiry.tracking.model.SelfieCaptureStateEventData;
import com.withpersona.sdk2.inquiry.tracking.model.SelfiePoseDetectEventData;
import com.withpersona.sdk2.inquiry.tracking.model.SelfiePoseEventData;
import com.withpersona.sdk2.inquiry.tracking.model.TrackingEvent;
import com.withpersona.sdk2.inquiry.tracking.model.TrackingUiEvent;
import com.withpersona.sdk2.inquiry.tracking.model.UiStepButtonEventData;
import com.withpersona.sdk2.inquiry.tracking.model.UiStepButtonType;
import com.withpersona.sdk2.inquiry.tracking.model.VideoErrorEventData;
import com.withpersona.sdk2.inquiry.tracking.model.VideoIceCompleteEventData;
import com.withpersona.sdk2.inquiry.tracking.model.VideoStartEventData;
import com.withpersona.sdk2.inquiry.tracking.model.VideoStopEventData;
import com.withpersona.sdk2.inquiry.tracking.model.VideoStopRequestEventData;
import com.withpersona.sdk2.inquiry.tracking.network.EncryptedTrackingEventsRequest;
import com.withpersona.sdk2.inquiry.tracking.network.PublicKeyResponse;
import com.withpersona.sdk2.inquiry.tracking.network.TrackingEventsService;
import com.withpersona.sdk2.inquiry.tracking.network.TrackingEventsServiceComponentManager;
import er.C4468c;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import hn.AbstractC6234h;
import hn.C6227a0;
import hn.C6249w;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import lu.C7719i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p571xq.C12940m;
import p583y5.AbstractC13121p0;
import p583y5.C13096d;
import p583y5.C13140z;
import p583y5.EnumC13108j;
import p583y5.EnumC13136x;
import p634zt.C13927a;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import to.C11427c;
import to.C11430e;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u0094\u00012\u00020\u0001:\u0006\u0095\u0001\u0094\u0001\u0096\u0001BS\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u001dH\u0082@¢\u0006\u0004\b \u0010\u0018J\u000f\u0010!\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u00020\u001d2\b\u0010&\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b'\u0010%J\u0017\u0010)\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u001bH\u0016¢\u0006\u0004\b)\u0010*J)\u0010-\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u000e2\b\u0010,\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b-\u0010.J+\u0010/\u001a\u00020\u001d2\b\u0010+\u001a\u0004\u0018\u00010\u000e2\b\u0010,\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b/\u0010.J+\u00100\u001a\u00020\u001d2\b\u0010+\u001a\u0004\u0018\u00010\u000e2\b\u0010,\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b0\u0010.J+\u00103\u001a\u00020\u001d2\b\u0010+\u001a\u0004\u0018\u00010\u000e2\b\u00102\u001a\u0004\u0018\u0001012\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b3\u00104J3\u00107\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u000e2\b\u00105\u001a\u0004\u0018\u00010\u000e2\b\u00106\u001a\u0004\u0018\u0001012\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b7\u00108JQ\u0010>\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u000e2\b\u00105\u001a\u0004\u0018\u00010\u000e2\b\u00109\u001a\u0004\u0018\u00010\u000e2\b\u0010:\u001a\u0004\u0018\u0001012\b\u0010;\u001a\u0004\u0018\u0001012\b\u0010=\u001a\u0004\u0018\u00010<2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010@\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b@\u0010AJ=\u0010D\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u000e2\b\u00105\u001a\u0004\u0018\u00010\u000e2\b\u0010B\u001a\u0004\u0018\u00010\u000e2\b\u0010C\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bD\u0010EJ\u001f\u0010H\u001a\u00020\u001d2\u0006\u0010G\u001a\u00020F2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bH\u0010IJ\u001f\u0010L\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020J2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bL\u0010MJ\u001f\u0010O\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020N2\u0006\u0010\u001c\u001a\u00020\u001bH\u0017¢\u0006\u0004\bO\u0010PJ\u001f\u0010R\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020Q2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bR\u0010SJ\u001f\u0010U\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020T2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bU\u0010VJ\u001f\u0010X\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020W2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bX\u0010YJ\u001f\u0010\\\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020Z2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\\\u0010]J1\u0010c\u001a\u00020\u001d2\u0006\u0010_\u001a\u00020^2\u0006\u0010a\u001a\u00020`2\b\u0010b\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bc\u0010dJ\u001f\u0010f\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bf\u0010gJ3\u0010k\u001a\u00020\u001d2\u0006\u0010i\u001a\u00020h2\b\u0010j\u001a\u0004\u0018\u00010\u000e2\b\u0010+\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bk\u0010lJ\u001f\u0010n\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020m2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bn\u0010oJ\u001f\u0010q\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020p2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bq\u0010rJ\u001f\u0010t\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020s2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bt\u0010uJ-\u0010y\u001a\u00020\u001d2\u0006\u0010v\u001a\u00020\u000e2\f\u0010x\u001a\b\u0012\u0004\u0012\u00020\u000e0w2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\by\u0010zJ\u001f\u0010|\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020{2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b|\u0010}R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010~R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u007fR\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0080\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0081\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0082\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u0083\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u0084\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010\u0085\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010\u0086\u0001R\u0018\u0010\u0088\u0001\u001a\u00030\u0087\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0017\u0010\u008d\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u0084\u0001R\u0019\u0010#\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b#\u0010\u0084\u0001R\u0017\u0010&\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b&\u0010\u0084\u0001R\u0019\u0010\u008e\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001b\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0017\u0010\u0092\u0001\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001¨\u0006\u0097\u0001"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/RealTrackingEventsLogger;", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "Landroid/content/Context;", "context", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsCache;", "cache", "Lhn/w;", "moshi", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingMetadataProvider;", "metadataProvider", "Ler/c;", "sdkFilesManager", "Lto/e;", "featureFlagManager", com.github.luben.zstd.BuildConfig.FLAVOR, "trackingEventServerEndpoint", "Lav/p0;", "coroutineScope", "Lcom/withpersona/sdk2/inquiry/network/core/NetworkStateManager;", "networkStateManager", "<init>", "(Landroid/content/Context;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsCache;Lhn/w;Lcom/withpersona/sdk2/inquiry/tracking/TrackingMetadataProvider;Ler/c;Lto/e;Ljava/lang/String;Lav/p0;Lcom/withpersona/sdk2/inquiry/network/core/NetworkStateManager;)V", "Lcom/withpersona/sdk2/inquiry/tracking/network/PublicKeyResponse;", "fetchPublicKey", "(Leu/b;)Ljava/lang/Object;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "event", com.github.luben.zstd.BuildConfig.FLAVOR, "force", com.github.luben.zstd.BuildConfig.FLAVOR, "logEvent", "(Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;Z)V", "flush", "nowToIso8601Utc", "()Ljava/lang/String;", "sessionToken", "setSessionToken", "(Ljava/lang/String;)V", "trackingEventsUrl", "setTrackingEventsUrl", "enabled", "setIsEnabled", "(Z)V", "stepName", "pageName", "logInquiryPageViewEvent", "(Ljava/lang/String;Ljava/lang/String;Z)V", "logForegroundEvent", "logBackgroundEvent", com.github.luben.zstd.BuildConfig.FLAVOR, "numCandidates", "logWebRtcIceCompleteEvent", "(Ljava/lang/String;Ljava/lang/Integer;Z)V", "videoCaptureMethod", "attempt", "logVideoStartEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Z)V", "assetId", "elapsedTime", "chunksLength", com.github.luben.zstd.BuildConfig.FLAVOR, "blobSize", "logVideoStopEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Z)V", "logVideoStopRequestEvent", "(Ljava/lang/String;Z)V", "errorName", "errorReason", "logVideoErrorEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/withpersona/sdk2/inquiry/tracking/model/PermissionTrackingEventData;", "permissionData", "logPermissionEvent", "(Lcom/withpersona/sdk2/inquiry/tracking/model/PermissionTrackingEventData;Z)V", "Lcom/withpersona/sdk2/inquiry/tracking/model/SelfieCaptureButtonEventData;", "data", "logSelfieCaptureButtonClickedEvent", "(Lcom/withpersona/sdk2/inquiry/tracking/model/SelfieCaptureButtonEventData;Z)V", "Lcom/withpersona/sdk2/inquiry/tracking/model/SelfiePoseEventData;", "logSelfiePoseCaptureEvent", "(Lcom/withpersona/sdk2/inquiry/tracking/model/SelfiePoseEventData;Z)V", "Lcom/withpersona/sdk2/inquiry/tracking/model/SelfieCaptureStateEventData;", "logSelfieCaptureStateEvent", "(Lcom/withpersona/sdk2/inquiry/tracking/model/SelfieCaptureStateEventData;Z)V", "Lcom/withpersona/sdk2/inquiry/tracking/model/GovernmentIdButtonEventData;", "logGovernmentIdButtonClickEvent", "(Lcom/withpersona/sdk2/inquiry/tracking/model/GovernmentIdButtonEventData;Z)V", "Lcom/withpersona/sdk2/inquiry/tracking/model/GovernmentIdStateEventData;", "logGovernmentIdStateEvent", "(Lcom/withpersona/sdk2/inquiry/tracking/model/GovernmentIdStateEventData;Z)V", "Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryConfigData;", "config", "logInquiryStartEvent", "(Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryConfigData;Z)V", "Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryEndReason;", "reason", com.github.luben.zstd.BuildConfig.FLAVOR, "durationMs", "errorDescription", "logInquiryEndEvent", "(Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryEndReason;JLjava/lang/String;Z)V", "Lcom/withpersona/sdk2/inquiry/tracking/model/IntegrationEventData;", "logIntegrationEvent", "(Lcom/withpersona/sdk2/inquiry/tracking/model/IntegrationEventData;Z)V", "Lcom/withpersona/sdk2/inquiry/tracking/model/UiStepButtonType;", Payload.TYPE, "buttonName", "logUiStepButtonEvent", "(Lcom/withpersona/sdk2/inquiry/tracking/model/UiStepButtonType;Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/withpersona/sdk2/inquiry/tracking/model/CameraInfoEventData;", "logCameraInfoEvent", "(Lcom/withpersona/sdk2/inquiry/tracking/model/CameraInfoEventData;Z)V", "Lcom/withpersona/sdk2/inquiry/tracking/model/NfcScanEventData;", "logNfcScanEvent", "(Lcom/withpersona/sdk2/inquiry/tracking/model/NfcScanEventData;Z)V", "Lcom/withpersona/sdk2/inquiry/tracking/model/NfcErrorEventData;", "logNfcErrorEvent", "(Lcom/withpersona/sdk2/inquiry/tracking/model/NfcErrorEventData;Z)V", "category", "Lkotlin/Function0;", "message", "logDebugLogEvent", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Z)V", "Lcom/withpersona/sdk2/inquiry/tracking/model/SelfiePoseDetectEventData;", "logSelfiePoseDetect", "(Lcom/withpersona/sdk2/inquiry/tracking/model/SelfiePoseDetectEventData;Z)V", "Landroid/content/Context;", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsCache;", "Lhn/w;", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingMetadataProvider;", "Ler/c;", "Lto/e;", "Ljava/lang/String;", "Lav/p0;", "Lcom/withpersona/sdk2/inquiry/network/core/NetworkStateManager;", "Ly5/p0;", "workManager", "Ly5/p0;", "Ljava/text/SimpleDateFormat;", "iso8601Formatter", "Ljava/text/SimpleDateFormat;", "id", "isEnabled", "Z", "cachedPublicKeyResponse", "Lcom/withpersona/sdk2/inquiry/tracking/network/PublicKeyResponse;", "isDebugMode", "()Z", "Companion", "Factory", "TrackingEventsWorker", "tracking-events_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class RealTrackingEventsLogger implements TrackingEventsLogger {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int DEFAULT_MEMORY_THRESHOLD = 10;

    @NotNull
    public static final String KEY_ENCRYPTED_REQUEST_FILE = "encrypted_request_file";

    @NotNull
    public static final String KEY_FLUSH_TOKEN = "flush_token";

    @NotNull
    public static final String KEY_SERVER_ENDPOINT = "server_endpoint";

    @NotNull
    public static final String KEY_SESSION_TOKEN = "session_token";

    @NotNull
    public static final String WORK_NAME_PREFIX = "tracking_events_work_";

    @Nullable
    private static AbstractC6234h<List<TrackingEvent>> trackingEventsJsonAdapter;

    @NotNull
    private final TrackingEventsCache cache;

    @Nullable
    private volatile PublicKeyResponse cachedPublicKeyResponse;

    @NotNull
    private final Context context;

    @NotNull
    private final InterfaceC1021p0 coroutineScope;

    @NotNull
    private final C11430e featureFlagManager;

    @NotNull
    private final String id;
    private volatile boolean isEnabled;

    @NotNull
    private final SimpleDateFormat iso8601Formatter;

    @NotNull
    private final TrackingMetadataProvider metadataProvider;

    @NotNull
    private final C6249w moshi;

    @NotNull
    private final NetworkStateManager networkStateManager;

    @NotNull
    private final C4468c sdkFilesManager;

    @Nullable
    private volatile String sessionToken;

    @NotNull
    private final String trackingEventServerEndpoint;

    @NotNull
    private volatile String trackingEventsUrl;

    @NotNull
    private final AbstractC13121p0 workManager;

    @Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0082@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR$\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/RealTrackingEventsLogger$Companion;", com.github.luben.zstd.BuildConfig.FLAVOR, "<init>", "()V", com.github.luben.zstd.BuildConfig.FLAVOR, "json", "Lcom/withpersona/sdk2/inquiry/tracking/network/PublicKeyResponse;", "publicKeyResponse", "Lcom/withpersona/sdk2/inquiry/tracking/network/EncryptedTrackingEventsRequest;", "createTrackingEventsRequest", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/network/PublicKeyResponse;Leu/b;)Ljava/lang/Object;", com.github.luben.zstd.BuildConfig.FLAVOR, "DEFAULT_MEMORY_THRESHOLD", "I", "KEY_SESSION_TOKEN", "Ljava/lang/String;", "KEY_SERVER_ENDPOINT", "KEY_ENCRYPTED_REQUEST_FILE", "KEY_FLUSH_TOKEN", "WORK_NAME_PREFIX", "Lhn/h;", com.github.luben.zstd.BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent;", "trackingEventsJsonAdapter", "Lhn/h;", "tracking-events_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x00b3, code lost:
        
            if (r10 == r1) goto L32;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object createTrackingEventsRequest(String str, PublicKeyResponse publicKeyResponse, InterfaceC4681b<? super EncryptedTrackingEventsRequest> interfaceC4681b) {
            RealTrackingEventsLogger$Companion$createTrackingEventsRequest$1 realTrackingEventsLogger$Companion$createTrackingEventsRequest$1;
            String str2;
            String str3;
            if (interfaceC4681b instanceof RealTrackingEventsLogger$Companion$createTrackingEventsRequest$1) {
                realTrackingEventsLogger$Companion$createTrackingEventsRequest$1 = (RealTrackingEventsLogger$Companion$createTrackingEventsRequest$1) interfaceC4681b;
                int i10 = realTrackingEventsLogger$Companion$createTrackingEventsRequest$1.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    realTrackingEventsLogger$Companion$createTrackingEventsRequest$1.label = i10 - Integer.MIN_VALUE;
                } else {
                    realTrackingEventsLogger$Companion$createTrackingEventsRequest$1 = new RealTrackingEventsLogger$Companion$createTrackingEventsRequest$1(this, interfaceC4681b);
                }
            } else {
                realTrackingEventsLogger$Companion$createTrackingEventsRequest$1 = new RealTrackingEventsLogger$Companion$createTrackingEventsRequest$1(this, interfaceC4681b);
            }
            Object objObfuscatePayload = realTrackingEventsLogger$Companion$createTrackingEventsRequest$1.result;
            Object objM24843e = C5447c.m24843e();
            int i11 = realTrackingEventsLogger$Companion$createTrackingEventsRequest$1.label;
            if (i11 != 0) {
                if (i11 == 1) {
                    publicKeyResponse = (PublicKeyResponse) realTrackingEventsLogger$Companion$createTrackingEventsRequest$1.L$1;
                    C13947o.m52701b(objObfuscatePayload);
                    ObfuscationResult obfuscationResult = (ObfuscationResult) objObfuscatePayload;
                    return new EncryptedTrackingEventsRequest(publicKeyResponse.getVersion(), obfuscationResult.getEncryptedKey(), obfuscationResult.getEncryptedPayload());
                }
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) realTrackingEventsLogger$Companion$createTrackingEventsRequest$1.L$5;
                str3 = (String) realTrackingEventsLogger$Companion$createTrackingEventsRequest$1.L$4;
                C13947o.m52701b(objObfuscatePayload);
                return new EncryptedTrackingEventsRequest(str3, str2, (String) objObfuscatePayload);
            }
            C13947o.m52701b(objObfuscatePayload);
            String str4 = "{\"events\": " + str + "}";
            AbstractC6234h abstractC6234h = RealTrackingEventsLogger.trackingEventsJsonAdapter;
            List list = abstractC6234h != null ? (List) abstractC6234h.fromJson(str) : null;
            if (list == null || list.isEmpty()) {
                return null;
            }
            if (publicKeyResponse != null) {
                String publicKey = publicKeyResponse.getPublicKey();
                realTrackingEventsLogger$Companion$createTrackingEventsRequest$1.L$0 = C6015l.m26378a(str);
                realTrackingEventsLogger$Companion$createTrackingEventsRequest$1.L$1 = publicKeyResponse;
                realTrackingEventsLogger$Companion$createTrackingEventsRequest$1.L$2 = C6015l.m26378a(str4);
                realTrackingEventsLogger$Companion$createTrackingEventsRequest$1.L$3 = C6015l.m26378a(list);
                realTrackingEventsLogger$Companion$createTrackingEventsRequest$1.label = 1;
                objObfuscatePayload = TrackingEventUtilsKt.obfuscatePayload(str4, publicKey, realTrackingEventsLogger$Companion$createTrackingEventsRequest$1);
            } else {
                realTrackingEventsLogger$Companion$createTrackingEventsRequest$1.L$0 = C6015l.m26378a(str);
                realTrackingEventsLogger$Companion$createTrackingEventsRequest$1.L$1 = C6015l.m26378a(publicKeyResponse);
                realTrackingEventsLogger$Companion$createTrackingEventsRequest$1.L$2 = C6015l.m26378a(str4);
                realTrackingEventsLogger$Companion$createTrackingEventsRequest$1.L$3 = C6015l.m26378a(list);
                str2 = com.github.luben.zstd.BuildConfig.FLAVOR;
                realTrackingEventsLogger$Companion$createTrackingEventsRequest$1.L$4 = com.github.luben.zstd.BuildConfig.FLAVOR;
                realTrackingEventsLogger$Companion$createTrackingEventsRequest$1.L$5 = com.github.luben.zstd.BuildConfig.FLAVOR;
                realTrackingEventsLogger$Companion$createTrackingEventsRequest$1.label = 2;
                objObfuscatePayload = TrackingEventUtilsKt.obfuscatePayload(str4, realTrackingEventsLogger$Companion$createTrackingEventsRequest$1);
                if (objObfuscatePayload != objM24843e) {
                    str3 = com.github.luben.zstd.BuildConfig.FLAVOR;
                    return new EncryptedTrackingEventsRequest(str3, str2, (String) objObfuscatePayload);
                }
            }
            return objM24843e;
        }

        private Companion() {
        }
    }

    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/RealTrackingEventsLogger$Factory;", com.github.luben.zstd.BuildConfig.FLAVOR, "create", "Lcom/withpersona/sdk2/inquiry/tracking/RealTrackingEventsLogger;", "trackingEventServerEndpoint", com.github.luben.zstd.BuildConfig.FLAVOR, "tracking-events_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface Factory {
        @NotNull
        RealTrackingEventsLogger create(@NotNull String trackingEventServerEndpoint);
    }

    @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/RealTrackingEventsLogger$TrackingEventsWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "doWork", "(Leu/b;)Ljava/lang/Object;", "Landroid/content/Context;", "tracking-events_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class TrackingEventsWorker extends CoroutineWorker {

        @NotNull
        private final Context context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TrackingEventsWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
            super(context, workerParameters);
            context.getClass();
            workerParameters.getClass();
            this.context = context;
        }

        /* JADX WARN: Code duplicated, block: B:107:0x02f0 A[Catch: Exception -> 0x00ab, all -> 0x0398, TryCatch #6 {Exception -> 0x00ab, blocks: (B:18:0x00a0, B:105:0x02ea, B:107:0x02f0, B:113:0x033c, B:108:0x02ff, B:111:0x031e, B:112:0x0334), top: B:180:0x00a0 }] */
        /* JADX WARN: Code duplicated, block: B:108:0x02ff A[Catch: Exception -> 0x00ab, all -> 0x0398, TryCatch #6 {Exception -> 0x00ab, blocks: (B:18:0x00a0, B:105:0x02ea, B:107:0x02f0, B:113:0x033c, B:108:0x02ff, B:111:0x031e, B:112:0x0334), top: B:180:0x00a0 }] */
        /* JADX WARN: Code duplicated, block: B:111:0x031e A[Catch: Exception -> 0x00ab, all -> 0x0398, LOOP:1: B:109:0x031b->B:111:0x031e, LOOP_END, TryCatch #6 {Exception -> 0x00ab, blocks: (B:18:0x00a0, B:105:0x02ea, B:107:0x02f0, B:113:0x033c, B:108:0x02ff, B:111:0x031e, B:112:0x0334), top: B:180:0x00a0 }] */
        /* JADX WARN: Code duplicated, block: B:115:0x0341  */
        /* JADX WARN: Code duplicated, block: B:120:0x0354  */
        /* JADX WARN: Code duplicated, block: B:121:0x0356  */
        /* JADX WARN: Code duplicated, block: B:144:0x03bf  */
        /* JADX WARN: Code duplicated, block: B:147:0x03da A[Catch: all -> 0x0398, LOOP:0: B:146:0x03d8->B:147:0x03da, LOOP_END, TryCatch #8 {all -> 0x0398, blocks: (B:18:0x00a0, B:105:0x02ea, B:107:0x02f0, B:113:0x033c, B:108:0x02ff, B:111:0x031e, B:112:0x0334, B:142:0x03b9, B:145:0x03c1, B:147:0x03da, B:148:0x03ec), top: B:180:0x00a0 }] */
        /* JADX WARN: Code duplicated, block: B:150:0x03f9  */
        /* JADX WARN: Code duplicated, block: B:152:0x0402  */
        /* JADX WARN: Code duplicated, block: B:155:0x040c  */
        /* JADX WARN: Code duplicated, block: B:156:0x040e  */
        /* JADX WARN: Code duplicated, block: B:163:0x0443  */
        /* JADX WARN: Code duplicated, block: B:165:0x044c  */
        /* JADX WARN: Code duplicated, block: B:168:0x0456  */
        /* JADX WARN: Code duplicated, block: B:169:0x0458  */
        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
        /* JADX WARN: Code restructure failed: missing block: B:123:0x0393, code lost:
        
            if (r1.onFlushFinished(r9, r5, r2) == r3) goto L189;
         */
        /* JADX WARN: Code restructure failed: missing block: B:171:0x047a, code lost:
        
            if (r1.onFlushFinished(r4, r5, r2) == r3) goto L172;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x016e, code lost:
        
            if (r2 == r3) goto L189;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x01ab, code lost:
        
            if (r2 == r3) goto L189;
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x01e8, code lost:
        
            if (r2 == r3) goto L189;
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:0x0233, code lost:
        
            if (r2 == r3) goto L177;
         */
        /* JADX WARN: Code restructure failed: missing block: B:98:0x02a7, code lost:
        
            if (r2 == r3) goto L177;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v20, types: [com.withpersona.sdk2.inquiry.tracking.network.TrackingEventsService] */
        /* JADX WARN: Type inference failed for: r19v1 */
        /* JADX WARN: Type inference failed for: r1v15, types: [com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache] */
        /* JADX WARN: Type inference failed for: r1v2, types: [com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache] */
        /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v2, types: [com.withpersona.sdk2.inquiry.tracking.RealTrackingEventsLogger$TrackingEventsWorker$doWork$1, eu.b] */
        /* JADX WARN: Type inference failed for: r2v23 */
        /* JADX WARN: Type inference failed for: r2v24, types: [com.withpersona.sdk2.inquiry.tracking.RealTrackingEventsLogger$TrackingEventsWorker$doWork$1, eu.b] */
        /* JADX WARN: Type inference failed for: r2v25 */
        /* JADX WARN: Type inference failed for: r2v26 */
        /* JADX WARN: Type inference failed for: r2v27 */
        /* JADX WARN: Type inference failed for: r2v28, types: [com.withpersona.sdk2.inquiry.tracking.RealTrackingEventsLogger$TrackingEventsWorker$doWork$1, eu.b] */
        /* JADX WARN: Type inference failed for: r2v29 */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v30 */
        /* JADX WARN: Type inference failed for: r2v4 */
        /* JADX WARN: Type inference failed for: r2v40 */
        /* JADX WARN: Type inference failed for: r2v41 */
        /* JADX WARN: Type inference failed for: r2v42 */
        /* JADX WARN: Type inference failed for: r2v43 */
        /* JADX WARN: Type inference failed for: r2v44 */
        /* JADX WARN: Type inference failed for: r2v45 */
        /* JADX WARN: Type inference failed for: r2v46 */
        /* JADX WARN: Type inference failed for: r2v47 */
        /* JADX WARN: Type inference failed for: r2v48 */
        /* JADX WARN: Type inference failed for: r2v49 */
        /* JADX WARN: Type inference failed for: r2v50 */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v1 */
        /* JADX WARN: Type inference failed for: r4v34 */
        /* JADX WARN: Type inference failed for: r4v36, types: [java.lang.Object, java.lang.String] */
        /* JADX WARN: Type inference failed for: r4v37 */
        /* JADX WARN: Type inference failed for: r4v38 */
        /* JADX WARN: Type inference failed for: r4v39 */
        /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, java.lang.String] */
        /* JADX WARN: Type inference failed for: r4v41 */
        /* JADX WARN: Type inference failed for: r4v43 */
        /* JADX WARN: Type inference failed for: r4v45 */
        /* JADX WARN: Type inference failed for: r4v67 */
        /* JADX WARN: Type inference failed for: r4v68 */
        /* JADX WARN: Type inference failed for: r4v69 */
        /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v11, types: [com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache] */
        /* JADX WARN: Type inference failed for: r5v13, types: [com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache] */
        /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v21 */
        /* JADX WARN: Type inference failed for: r5v22 */
        /* JADX WARN: Type inference failed for: r5v23 */
        /* JADX WARN: Type inference failed for: r5v24, types: [boolean] */
        /* JADX WARN: Type inference failed for: r5v25 */
        /* JADX WARN: Type inference failed for: r5v27 */
        /* JADX WARN: Type inference failed for: r5v28 */
        /* JADX WARN: Type inference failed for: r5v29 */
        /* JADX WARN: Type inference failed for: r5v30 */
        /* JADX WARN: Type inference failed for: r5v31 */
        /* JADX WARN: Type inference failed for: r5v4, types: [com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache] */
        /* JADX WARN: Type inference failed for: r5v5 */
        /* JADX WARN: Type inference failed for: r5v7, types: [com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache] */
        /* JADX WARN: Type inference failed for: r5v9, types: [com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache] */
        /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r6v1 */
        /* JADX WARN: Type inference failed for: r6v10 */
        /* JADX WARN: Type inference failed for: r6v11 */
        /* JADX WARN: Type inference failed for: r6v17 */
        /* JADX WARN: Type inference failed for: r6v2 */
        /* JADX WARN: Type inference failed for: r6v21 */
        /* JADX WARN: Type inference failed for: r6v24 */
        /* JADX WARN: Type inference failed for: r6v25, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v29, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v34, types: [com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache] */
        /* JADX WARN: Type inference failed for: r6v37 */
        /* JADX WARN: Type inference failed for: r6v38 */
        /* JADX WARN: Type inference failed for: r6v46, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v47 */
        /* JADX WARN: Type inference failed for: r6v48 */
        /* JADX WARN: Type inference failed for: r6v49 */
        /* JADX WARN: Type inference failed for: r9v0 */
        /* JADX WARN: Type inference failed for: r9v18 */
        /* JADX WARN: Type inference failed for: r9v19 */
        /* JADX WARN: Type inference failed for: r9v21 */
        /* JADX WARN: Type inference failed for: r9v24, types: [java.lang.Object, java.lang.String] */
        /* JADX WARN: Type inference failed for: r9v25 */
        /* JADX WARN: Type inference failed for: r9v26, types: [java.lang.Object, java.lang.String] */
        /* JADX WARN: Type inference failed for: r9v28, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r9v29 */
        /* JADX WARN: Type inference failed for: r9v3 */
        @Override // androidx.work.CoroutineWorker
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object doWork(@NotNull InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) throws Throwable {
            ?? OnFlushFinished;
            ?? M5036g;
            int i10;
            File file;
            ?? r10;
            String strM5036g;
            String strM5036g2;
            String strM5036g3;
            int i11;
            int i12;
            AbstractC6234h abstractC6234hM27071c;
            EncryptedTrackingEventsRequest encryptedTrackingEventsRequest;
            Object objM52839sendEvents0E7RQCE$tracking_events_release;
            ?? r11;
            ?? r12;
            boolean z10;
            String message;
            Pair[] pairArr;
            C0838b.a aVar;
            int i13;
            C0838b c0838bM5040a;
            AbstractC0839c.a aVarM5058b;
            ?? companion;
            boolean z11;
            Throwable thM52694e;
            Pair[] pairArr2;
            C0838b.a aVar2;
            int i14;
            AbstractC0839c.a aVarM5058b2;
            if (interfaceC4681b instanceof RealTrackingEventsLogger$TrackingEventsWorker$doWork$1) {
                RealTrackingEventsLogger$TrackingEventsWorker$doWork$1 realTrackingEventsLogger$TrackingEventsWorker$doWork$1 = (RealTrackingEventsLogger$TrackingEventsWorker$doWork$1) interfaceC4681b;
                int i15 = realTrackingEventsLogger$TrackingEventsWorker$doWork$1.label;
                if ((i15 & Integer.MIN_VALUE) != 0) {
                    realTrackingEventsLogger$TrackingEventsWorker$doWork$1.label = i15 - Integer.MIN_VALUE;
                    OnFlushFinished = realTrackingEventsLogger$TrackingEventsWorker$doWork$1;
                } else {
                    OnFlushFinished = new RealTrackingEventsLogger$TrackingEventsWorker$doWork$1(this, interfaceC4681b);
                }
            } else {
                OnFlushFinished = new RealTrackingEventsLogger$TrackingEventsWorker$doWork$1(this, interfaceC4681b);
            }
            Object obj = OnFlushFinished.result;
            Object objM24843e = C5447c.m24843e();
            ?? companion2 = "error_stacktrace";
            ?? M26378a = "error_message";
            switch (OnFlushFinished.label) {
                case 0:
                    C13947o.m52701b(obj);
                    try {
                        M5036g = getInputData().m5036g(RealTrackingEventsLogger.KEY_FLUSH_TOKEN);
                        if (M5036g == 0) {
                            AbstractC0839c.a aVarM5057a = AbstractC0839c.a.m5057a();
                            aVarM5057a.getClass();
                            return aVarM5057a;
                        }
                        try {
                            strM5036g = getInputData().m5036g(RealTrackingEventsLogger.KEY_SESSION_TOKEN);
                            if (strM5036g == null) {
                                AbstractC0839c.a aVarM5057a2 = AbstractC0839c.a.m5057a();
                                aVarM5057a2.getClass();
                                companion2 = TrackingEventsCache.INSTANCE.getInstance();
                                if (companion2 != 0) {
                                    M26378a = C6015l.m26378a(M5036g);
                                    OnFlushFinished.L$0 = M26378a;
                                    OnFlushFinished.L$1 = aVarM5057a2;
                                    OnFlushFinished.I$0 = 0;
                                    OnFlushFinished.label = 2;
                                    OnFlushFinished = companion2.onFlushFinished(M5036g, false, OnFlushFinished);
                                    break;
                                }
                                return aVarM5057a2;
                            }
                            strM5036g2 = getInputData().m5036g(RealTrackingEventsLogger.KEY_SERVER_ENDPOINT);
                            if (strM5036g2 == null) {
                                AbstractC0839c.a aVarM5057a3 = AbstractC0839c.a.m5057a();
                                aVarM5057a3.getClass();
                                companion2 = TrackingEventsCache.INSTANCE.getInstance();
                                if (companion2 != 0) {
                                    OnFlushFinished.L$0 = C6015l.m26378a(M5036g);
                                    OnFlushFinished.L$1 = C6015l.m26378a(strM5036g);
                                    OnFlushFinished.L$2 = aVarM5057a3;
                                    OnFlushFinished.I$0 = 0;
                                    M26378a = 3;
                                    OnFlushFinished.label = 3;
                                    OnFlushFinished = companion2.onFlushFinished(M5036g, false, OnFlushFinished);
                                    break;
                                }
                                return aVarM5057a3;
                            }
                            strM5036g3 = getInputData().m5036g(RealTrackingEventsLogger.KEY_ENCRYPTED_REQUEST_FILE);
                            if (strM5036g3 == null) {
                                AbstractC0839c.a aVarM5057a4 = AbstractC0839c.a.m5057a();
                                aVarM5057a4.getClass();
                                companion2 = TrackingEventsCache.INSTANCE.getInstance();
                                if (companion2 != 0) {
                                    OnFlushFinished.L$0 = C6015l.m26378a(M5036g);
                                    OnFlushFinished.L$1 = C6015l.m26378a(strM5036g);
                                    OnFlushFinished.L$2 = C6015l.m26378a(strM5036g2);
                                    OnFlushFinished.L$3 = aVarM5057a4;
                                    OnFlushFinished.I$0 = 0;
                                    M26378a = 4;
                                    OnFlushFinished.label = 4;
                                    OnFlushFinished = companion2.onFlushFinished(M5036g, false, OnFlushFinished);
                                    break;
                                }
                                return aVarM5057a4;
                            }
                            file = new File(strM5036g3);
                            try {
                                try {
                                    try {
                                        if (!file.exists()) {
                                            AbstractC0839c.a aVarM5057a5 = AbstractC0839c.a.m5057a();
                                            aVarM5057a5.getClass();
                                            file.delete();
                                            ?? companion3 = TrackingEventsCache.INSTANCE.getInstance();
                                            if (companion3 != 0) {
                                                OnFlushFinished.L$0 = C6015l.m26378a(M5036g);
                                                OnFlushFinished.L$1 = C6015l.m26378a(file);
                                                OnFlushFinished.L$2 = C6015l.m26378a(strM5036g);
                                                OnFlushFinished.L$3 = C6015l.m26378a(strM5036g2);
                                                OnFlushFinished.L$4 = C6015l.m26378a(strM5036g3);
                                                OnFlushFinished.L$5 = aVarM5057a5;
                                                OnFlushFinished.I$0 = 0;
                                                M26378a = 5;
                                                OnFlushFinished.label = 5;
                                                Object objOnFlushFinished = companion3.onFlushFinished(M5036g, false, OnFlushFinished);
                                                OnFlushFinished = objOnFlushFinished;
                                                companion2 = companion3;
                                                break;
                                            }
                                            return aVarM5057a5;
                                        }
                                        abstractC6234hM27071c = new C6249w.b().m27080d().m27071c(EncryptedTrackingEventsRequest.class);
                                        try {
                                            encryptedTrackingEventsRequest = (EncryptedTrackingEventsRequest) abstractC6234hM27071c.fromJson(C7719i.m31871i(file, null, 1, null));
                                        } catch (Exception unused) {
                                            encryptedTrackingEventsRequest = null;
                                        }
                                        if (encryptedTrackingEventsRequest == null) {
                                            AbstractC0839c.a aVarM5057a6 = AbstractC0839c.a.m5057a();
                                            aVarM5057a6.getClass();
                                            file.delete();
                                            ?? companion4 = TrackingEventsCache.INSTANCE.getInstance();
                                            if (companion4 != 0) {
                                                OnFlushFinished.L$0 = C6015l.m26378a(M5036g);
                                                OnFlushFinished.L$1 = C6015l.m26378a(file);
                                                OnFlushFinished.L$2 = C6015l.m26378a(strM5036g);
                                                OnFlushFinished.L$3 = C6015l.m26378a(strM5036g2);
                                                OnFlushFinished.L$4 = C6015l.m26378a(strM5036g3);
                                                OnFlushFinished.L$5 = C6015l.m26378a(abstractC6234hM27071c);
                                                OnFlushFinished.L$6 = C6015l.m26378a(encryptedTrackingEventsRequest);
                                                OnFlushFinished.L$7 = aVarM5057a6;
                                                OnFlushFinished.I$0 = 0;
                                                M26378a = 6;
                                                OnFlushFinished.label = 6;
                                                Object objOnFlushFinished2 = companion4.onFlushFinished(M5036g, false, OnFlushFinished);
                                                OnFlushFinished = objOnFlushFinished2;
                                                companion2 = companion4;
                                                break;
                                            }
                                            return aVarM5057a6;
                                        }
                                        try {
                                            ?? TrackingEventsService = TrackingEventsServiceComponentManager.INSTANCE.getInstance(this.context, strM5036g2).trackingEventsService();
                                            OnFlushFinished.L$0 = M5036g;
                                            OnFlushFinished.L$1 = file;
                                            OnFlushFinished.L$2 = C6015l.m26378a(strM5036g);
                                            OnFlushFinished.L$3 = C6015l.m26378a(strM5036g2);
                                            OnFlushFinished.L$4 = C6015l.m26378a(strM5036g3);
                                            OnFlushFinished.L$5 = C6015l.m26378a(abstractC6234hM27071c);
                                            OnFlushFinished.L$6 = C6015l.m26378a(encryptedTrackingEventsRequest);
                                            OnFlushFinished.I$0 = 1;
                                            OnFlushFinished.label = 7;
                                            objM52839sendEvents0E7RQCE$tracking_events_release = TrackingEventsService.m52839sendEvents0E7RQCE$tracking_events_release(strM5036g, encryptedTrackingEventsRequest, OnFlushFinished);
                                            if (objM52839sendEvents0E7RQCE$tracking_events_release != objM24843e) {
                                                r10 = M5036g;
                                                i10 = 1;
                                                thM52694e = C13946n.m52694e(objM52839sendEvents0E7RQCE$tracking_events_release);
                                                if (thM52694e == null) {
                                                    aVarM5058b2 = AbstractC0839c.a.m5060d();
                                                } else {
                                                    pairArr2 = new Pair[]{C13951s.m52708a("error_message", thM52694e.getMessage()), C13951s.m52708a("error_stacktrace", C13927a.m52661b(thM52694e))};
                                                    aVar2 = new C0838b.a();
                                                    for (i14 = 0; i14 < 2; i14++) {
                                                        Pair pair = pairArr2[i14];
                                                        aVar2.m5041b((String) pair.m30000c(), pair.m30001d());
                                                    }
                                                    aVarM5058b2 = AbstractC0839c.a.m5058b(aVar2.m5040a());
                                                }
                                                aVarM5058b2.getClass();
                                                if (file != null) {
                                                    C6005b.m26361a(file.delete());
                                                }
                                                if (r10 != 0 && (r1 = TrackingEventsCache.INSTANCE.getInstance()) != 0) {
                                                    if (i10 != 0) {
                                                        companion2 = 1;
                                                    } else {
                                                        companion2 = 0;
                                                    }
                                                    OnFlushFinished.L$0 = C6015l.m26378a(r10);
                                                    OnFlushFinished.L$1 = C6015l.m26378a(file);
                                                    OnFlushFinished.L$2 = C6015l.m26378a(strM5036g);
                                                    OnFlushFinished.L$3 = C6015l.m26378a(strM5036g2);
                                                    OnFlushFinished.L$4 = C6015l.m26378a(strM5036g3);
                                                    OnFlushFinished.L$5 = C6015l.m26378a(abstractC6234hM27071c);
                                                    OnFlushFinished.L$6 = C6015l.m26378a(encryptedTrackingEventsRequest);
                                                    M26378a = C6015l.m26378a(objM52839sendEvents0E7RQCE$tracking_events_release);
                                                    OnFlushFinished.L$7 = M26378a;
                                                    OnFlushFinished.L$8 = aVarM5058b2;
                                                    OnFlushFinished.I$0 = i10;
                                                    M5036g = 8;
                                                    OnFlushFinished.label = 8;
                                                    break;
                                                }
                                                return aVarM5058b2;
                                            }
                                        } catch (Exception e10) {
                                            e = e10;
                                            i11 = 1;
                                            OnFlushFinished = OnFlushFinished;
                                            companion2 = companion2;
                                            M26378a = M26378a;
                                            int i16 = i11;
                                            r10 = M5036g;
                                            i10 = i16;
                                            message = e.getMessage();
                                            if (message == null) {
                                                message = "Unknown error";
                                            }
                                            pairArr = new Pair[]{C13951s.m52708a(M26378a, message), C13951s.m52708a(companion2, C13927a.m52661b(e))};
                                            aVar = new C0838b.a();
                                            for (i13 = 0; i13 < 2; i13++) {
                                                Pair pair2 = pairArr[i13];
                                                aVar.m5041b((String) pair2.m30000c(), pair2.m30001d());
                                            }
                                            c0838bM5040a = aVar.m5040a();
                                            aVarM5058b = AbstractC0839c.a.m5058b(c0838bM5040a);
                                            aVarM5058b.getClass();
                                            if (file != null) {
                                                C6005b.m26361a(file.delete());
                                            }
                                            if (r10 != 0) {
                                                if (i10 != 0) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                OnFlushFinished.L$0 = C6015l.m26378a(r10);
                                                OnFlushFinished.L$1 = C6015l.m26378a(file);
                                                OnFlushFinished.L$2 = C6015l.m26378a(e);
                                                OnFlushFinished.L$3 = C6015l.m26378a(c0838bM5040a);
                                                OnFlushFinished.L$4 = aVarM5058b;
                                                OnFlushFinished.L$5 = null;
                                                OnFlushFinished.L$6 = null;
                                                OnFlushFinished.I$0 = i10;
                                                OnFlushFinished.label = 9;
                                                if (companion.onFlushFinished(r10, z11, OnFlushFinished) == objM24843e) {
                                                }
                                            }
                                            return aVarM5058b;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            i12 = 1;
                                            r12 = OnFlushFinished;
                                            r11 = M5036g;
                                            if (file != null) {
                                                C6005b.m26361a(file.delete());
                                            }
                                            if (r11 != 0) {
                                                if (i12 != 0) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                r12.L$0 = C6015l.m26378a(r11);
                                                r12.L$1 = C6015l.m26378a(file);
                                                r12.L$2 = th;
                                                r12.L$3 = null;
                                                r12.L$4 = null;
                                                r12.L$5 = null;
                                                r12.L$6 = null;
                                                r12.I$0 = i12;
                                                r12.label = 10;
                                                break;
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e11) {
                                        e = e11;
                                        i11 = 0;
                                        OnFlushFinished = OnFlushFinished;
                                        companion2 = companion2;
                                        M26378a = M26378a;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    i12 = 0;
                                    r12 = OnFlushFinished;
                                    r11 = M5036g;
                                }
                            } catch (Exception e12) {
                                e = e12;
                                i11 = 0;
                                OnFlushFinished = OnFlushFinished;
                                companion2 = companion2;
                                M26378a = M26378a;
                            } catch (Throwable th4) {
                                th = th4;
                                i12 = 0;
                                r12 = OnFlushFinished;
                                r11 = M5036g;
                                if (file != null) {
                                    C6005b.m26361a(file.delete());
                                }
                                if (r11 != 0) {
                                    if (i12 != 0) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    r12.L$0 = C6015l.m26378a(r11);
                                    r12.L$1 = C6015l.m26378a(file);
                                    r12.L$2 = th;
                                    r12.L$3 = null;
                                    r12.L$4 = null;
                                    r12.L$5 = null;
                                    r12.L$6 = null;
                                    r12.I$0 = i12;
                                    r12.label = 10;
                                    break;
                                }
                                throw th;
                            }
                            break;
                            break;
                        } catch (Exception e13) {
                            e = e13;
                            r10 = M5036g;
                            i10 = 0;
                            file = null;
                        } catch (Throwable th5) {
                            th = th5;
                            file = null;
                            i12 = 0;
                            r12 = OnFlushFinished;
                            r11 = M5036g;
                            if (file != null) {
                                C6005b.m26361a(file.delete());
                            }
                            if (r11 != 0) {
                                if (i12 != 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                r12.L$0 = C6015l.m26378a(r11);
                                r12.L$1 = C6015l.m26378a(file);
                                r12.L$2 = th;
                                r12.L$3 = null;
                                r12.L$4 = null;
                                r12.L$5 = null;
                                r12.L$6 = null;
                                r12.I$0 = i12;
                                r12.label = 10;
                                break;
                            }
                            throw th;
                        }
                        return objM24843e;
                    } catch (Exception e14) {
                        e = e14;
                        i10 = 0;
                        file = null;
                        r10 = 0;
                    } catch (Throwable th6) {
                        th = th6;
                        M5036g = 0;
                        file = null;
                        i12 = 0;
                        r12 = OnFlushFinished;
                        r11 = M5036g;
                        if (file != null) {
                            C6005b.m26361a(file.delete());
                        }
                        if (r11 != 0) {
                            if (i12 != 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            r12.L$0 = C6015l.m26378a(r11);
                            r12.L$1 = C6015l.m26378a(file);
                            r12.L$2 = th;
                            r12.L$3 = null;
                            r12.L$4 = null;
                            r12.L$5 = null;
                            r12.L$6 = null;
                            r12.I$0 = i12;
                            r12.label = 10;
                            break;
                        }
                        throw th;
                    }
                    message = e.getMessage();
                    if (message == null) {
                        message = "Unknown error";
                    }
                    pairArr = new Pair[]{C13951s.m52708a(M26378a, message), C13951s.m52708a(companion2, C13927a.m52661b(e))};
                    aVar = new C0838b.a();
                    while (i13 < 2) {
                        Pair pair3 = pairArr[i13];
                        aVar.m5041b((String) pair3.m30000c(), pair3.m30001d());
                    }
                    c0838bM5040a = aVar.m5040a();
                    aVarM5058b = AbstractC0839c.a.m5058b(c0838bM5040a);
                    aVarM5058b.getClass();
                    if (file != null) {
                        C6005b.m26361a(file.delete());
                    }
                    if (r10 != 0 && (companion = TrackingEventsCache.INSTANCE.getInstance()) != 0) {
                        if (i10 != 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        OnFlushFinished.L$0 = C6015l.m26378a(r10);
                        OnFlushFinished.L$1 = C6015l.m26378a(file);
                        OnFlushFinished.L$2 = C6015l.m26378a(e);
                        OnFlushFinished.L$3 = C6015l.m26378a(c0838bM5040a);
                        OnFlushFinished.L$4 = aVarM5058b;
                        OnFlushFinished.L$5 = null;
                        OnFlushFinished.L$6 = null;
                        OnFlushFinished.I$0 = i10;
                        OnFlushFinished.label = 9;
                        if (companion.onFlushFinished(r10, z11, OnFlushFinished) == objM24843e) {
                            return objM24843e;
                        }
                    }
                    return aVarM5058b;
                case 1:
                    AbstractC0839c.a aVar3 = (AbstractC0839c.a) OnFlushFinished.L$0;
                    C13947o.m52701b(obj);
                    return aVar3;
                case 2:
                    AbstractC0839c.a aVar4 = (AbstractC0839c.a) OnFlushFinished.L$1;
                    C13947o.m52701b(obj);
                    return aVar4;
                case 3:
                    AbstractC0839c.a aVar5 = (AbstractC0839c.a) OnFlushFinished.L$2;
                    C13947o.m52701b(obj);
                    return aVar5;
                case 4:
                    AbstractC0839c.a aVar6 = (AbstractC0839c.a) OnFlushFinished.L$3;
                    C13947o.m52701b(obj);
                    return aVar6;
                case 5:
                    AbstractC0839c.a aVar7 = (AbstractC0839c.a) OnFlushFinished.L$5;
                    C13947o.m52701b(obj);
                    return aVar7;
                case 6:
                    AbstractC0839c.a aVar8 = (AbstractC0839c.a) OnFlushFinished.L$7;
                    C13947o.m52701b(obj);
                    return aVar8;
                case 7:
                    i10 = OnFlushFinished.I$0;
                    encryptedTrackingEventsRequest = (EncryptedTrackingEventsRequest) OnFlushFinished.L$6;
                    abstractC6234hM27071c = (AbstractC6234h) OnFlushFinished.L$5;
                    strM5036g3 = (String) OnFlushFinished.L$4;
                    strM5036g2 = (String) OnFlushFinished.L$3;
                    strM5036g = (String) OnFlushFinished.L$2;
                    file = (File) OnFlushFinished.L$1;
                    r10 = (String) OnFlushFinished.L$0;
                    try {
                        try {
                            C13947o.m52701b(obj);
                            objM52839sendEvents0E7RQCE$tracking_events_release = ((C13946n) obj).getValue();
                            r10 = r10;
                            thM52694e = C13946n.m52694e(objM52839sendEvents0E7RQCE$tracking_events_release);
                            if (thM52694e == null) {
                                aVarM5058b2 = AbstractC0839c.a.m5060d();
                            } else {
                                pairArr2 = new Pair[]{C13951s.m52708a("error_message", thM52694e.getMessage()), C13951s.m52708a("error_stacktrace", C13927a.m52661b(thM52694e))};
                                aVar2 = new C0838b.a();
                                while (i14 < 2) {
                                    Pair pair4 = pairArr2[i14];
                                    aVar2.m5041b((String) pair4.m30000c(), pair4.m30001d());
                                }
                                aVarM5058b2 = AbstractC0839c.a.m5058b(aVar2.m5040a());
                            }
                            aVarM5058b2.getClass();
                            if (file != null) {
                                C6005b.m26361a(file.delete());
                            }
                            if (r10 != 0) {
                                if (i10 != 0) {
                                    companion2 = 1;
                                } else {
                                    companion2 = 0;
                                }
                                OnFlushFinished.L$0 = C6015l.m26378a(r10);
                                OnFlushFinished.L$1 = C6015l.m26378a(file);
                                OnFlushFinished.L$2 = C6015l.m26378a(strM5036g);
                                OnFlushFinished.L$3 = C6015l.m26378a(strM5036g2);
                                OnFlushFinished.L$4 = C6015l.m26378a(strM5036g3);
                                OnFlushFinished.L$5 = C6015l.m26378a(abstractC6234hM27071c);
                                OnFlushFinished.L$6 = C6015l.m26378a(encryptedTrackingEventsRequest);
                                M26378a = C6015l.m26378a(objM52839sendEvents0E7RQCE$tracking_events_release);
                                OnFlushFinished.L$7 = M26378a;
                                OnFlushFinished.L$8 = aVarM5058b2;
                                OnFlushFinished.I$0 = i10;
                                M5036g = 8;
                                OnFlushFinished.label = 8;
                                break;
                            }
                            return aVarM5058b2;
                        } catch (Exception e15) {
                            e = e15;
                            message = e.getMessage();
                            if (message == null) {
                                message = "Unknown error";
                            }
                            pairArr = new Pair[]{C13951s.m52708a(M26378a, message), C13951s.m52708a(companion2, C13927a.m52661b(e))};
                            aVar = new C0838b.a();
                            while (i13 < 2) {
                                Pair pair5 = pairArr[i13];
                                aVar.m5041b((String) pair5.m30000c(), pair5.m30001d());
                            }
                            c0838bM5040a = aVar.m5040a();
                            aVarM5058b = AbstractC0839c.a.m5058b(c0838bM5040a);
                            aVarM5058b.getClass();
                            if (file != null) {
                                C6005b.m26361a(file.delete());
                            }
                            if (r10 != 0) {
                                if (i10 != 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                OnFlushFinished.L$0 = C6015l.m26378a(r10);
                                OnFlushFinished.L$1 = C6015l.m26378a(file);
                                OnFlushFinished.L$2 = C6015l.m26378a(e);
                                OnFlushFinished.L$3 = C6015l.m26378a(c0838bM5040a);
                                OnFlushFinished.L$4 = aVarM5058b;
                                OnFlushFinished.L$5 = null;
                                OnFlushFinished.L$6 = null;
                                OnFlushFinished.I$0 = i10;
                                OnFlushFinished.label = 9;
                                if (companion.onFlushFinished(r10, z11, OnFlushFinished) == objM24843e) {
                                }
                            }
                            return aVarM5058b;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        ?? r19 = r10;
                        i12 = i10;
                        r11 = r19;
                        r12 = OnFlushFinished;
                        if (file != null) {
                            C6005b.m26361a(file.delete());
                        }
                        if (r11 != 0 && (r1 = TrackingEventsCache.INSTANCE.getInstance()) != 0) {
                            if (i12 != 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            r12.L$0 = C6015l.m26378a(r11);
                            r12.L$1 = C6015l.m26378a(file);
                            r12.L$2 = th;
                            r12.L$3 = null;
                            r12.L$4 = null;
                            r12.L$5 = null;
                            r12.L$6 = null;
                            r12.I$0 = i12;
                            r12.label = 10;
                            break;
                        }
                        throw th;
                    }
                case 8:
                    AbstractC0839c.a aVar9 = (AbstractC0839c.a) OnFlushFinished.L$8;
                    C13947o.m52701b(obj);
                    return aVar9;
                case 9:
                    AbstractC0839c.a aVar10 = (AbstractC0839c.a) OnFlushFinished.L$4;
                    C13947o.m52701b(obj);
                    return aVar10;
                case 10:
                    Throwable th8 = (Throwable) OnFlushFinished.L$2;
                    C13947o.m52701b(obj);
                    throw th8;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.tracking.RealTrackingEventsLogger$fetchPublicKey$1 */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.tracking.RealTrackingEventsLogger", m26366f = "RealTrackingEventsLogger.kt", m26367l = {255}, m26368m = "fetchPublicKey")
    public static final class C33931 extends AbstractC6007d {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C33931(InterfaceC4681b<? super C33931> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RealTrackingEventsLogger.this.fetchPublicKey(this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.tracking.RealTrackingEventsLogger$flush$1 */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.tracking.RealTrackingEventsLogger", m26366f = "RealTrackingEventsLogger.kt", m26367l = {570, 573, 583, 585, 587, 616}, m26368m = "flush")
    public static final class C33941 extends AbstractC6007d {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public C33941(InterfaceC4681b<? super C33941> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RealTrackingEventsLogger.this.flush(this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.tracking.RealTrackingEventsLogger$logEvent$1 */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", com.github.luben.zstd.BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.tracking.RealTrackingEventsLogger$logEvent$1", m26366f = "RealTrackingEventsLogger.kt", m26367l = {549, 551, 553, 555}, m26368m = "invokeSuspend")
    public static final class C33951 extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {
        final /* synthetic */ TrackingEvent $event;
        final /* synthetic */ boolean $force;
        int I$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C33951(TrackingEvent trackingEvent, boolean z10, InterfaceC4681b<? super C33951> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.$event = trackingEvent;
            this.$force = z10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return RealTrackingEventsLogger.this.new C33951(this.$event, this.$force, interfaceC4681b);
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0071 A[Catch: Exception -> 0x007e, TRY_LEAVE, TryCatch #0 {Exception -> 0x007e, blocks: (B:11:0x001d, B:31:0x0065, B:35:0x0071, B:12:0x0021, B:13:0x0025, B:21:0x0045, B:23:0x0049, B:26:0x0054, B:28:0x005c, B:16:0x002c, B:18:0x0034), top: B:41:0x000a }] */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x007b, code lost:
        
            if (r1.flush(r7) == r0) goto L37;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            int iIntValue;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.label;
            try {
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 == 3) {
                                C13947o.m52701b(obj);
                                iIntValue = ((Number) obj).intValue();
                                if (iIntValue >= 10) {
                                    RealTrackingEventsLogger realTrackingEventsLogger = RealTrackingEventsLogger.this;
                                    this.I$0 = iIntValue;
                                    this.label = 4;
                                }
                            } else if (i10 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }
                        C13947o.m52701b(obj);
                    } else {
                        C13947o.m52701b(obj);
                    }
                    return Unit.f28062a;
                }
                C13947o.m52701b(obj);
                TrackingEventsCache companion = TrackingEventsCache.INSTANCE.getInstance();
                if (companion != null) {
                    String str = RealTrackingEventsLogger.this.id;
                    TrackingEvent trackingEvent = this.$event;
                    this.label = 1;
                    if (companion.add(str, trackingEvent, this) == objM24843e) {
                    }
                    return objM24843e;
                }
                if (this.$force) {
                    RealTrackingEventsLogger realTrackingEventsLogger2 = RealTrackingEventsLogger.this;
                    this.label = 2;
                    if (realTrackingEventsLogger2.flush(this) == objM24843e) {
                    }
                    return Unit.f28062a;
                }
                TrackingEventsCache companion2 = TrackingEventsCache.INSTANCE.getInstance();
                if (companion2 == null) {
                    iIntValue = 0;
                    if (iIntValue >= 10) {
                        RealTrackingEventsLogger realTrackingEventsLogger3 = RealTrackingEventsLogger.this;
                        this.I$0 = iIntValue;
                        this.label = 4;
                    }
                    return Unit.f28062a;
                }
                this.label = 3;
                obj = companion2.currentCount(this);
                if (obj != objM24843e) {
                    iIntValue = ((Number) obj).intValue();
                    if (iIntValue >= 10) {
                        RealTrackingEventsLogger realTrackingEventsLogger4 = RealTrackingEventsLogger.this;
                        this.I$0 = iIntValue;
                        this.label = 4;
                    }
                    return Unit.f28062a;
                }
                return objM24843e;
            } catch (Exception unused) {
            }
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C33951) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public RealTrackingEventsLogger(@NotNull Context context, @NotNull TrackingEventsCache trackingEventsCache, @NotNull C6249w c6249w, @NotNull TrackingMetadataProvider trackingMetadataProvider, @NotNull C4468c c4468c, @NotNull C11430e c11430e, @NotNull String str, @NotNull InterfaceC1021p0 interfaceC1021p0, @NotNull NetworkStateManager networkStateManager) {
        context.getClass();
        trackingEventsCache.getClass();
        c6249w.getClass();
        trackingMetadataProvider.getClass();
        c4468c.getClass();
        c11430e.getClass();
        str.getClass();
        interfaceC1021p0.getClass();
        networkStateManager.getClass();
        this.context = context;
        this.cache = trackingEventsCache;
        this.moshi = c6249w;
        this.metadataProvider = trackingMetadataProvider;
        this.sdkFilesManager = c4468c;
        this.featureFlagManager = c11430e;
        this.trackingEventServerEndpoint = str;
        this.coroutineScope = interfaceC1021p0;
        this.networkStateManager = networkStateManager;
        this.workManager = AbstractC13121p0.INSTANCE.m50143a(context);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.ROOT);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        this.iso8601Formatter = simpleDateFormat;
        this.id = AbstractC3402a.m18136a();
        this.trackingEventsUrl = str;
        trackingEventsJsonAdapter = c6249w.m27072d(C6227a0.m26931j(List.class, TrackingEvent.class));
        TrackingEventsCache.INSTANCE.setInstance(trackingEventsCache);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchPublicKey(InterfaceC4681b<? super PublicKeyResponse> interfaceC4681b) {
        C33931 c33931;
        Object objM52838getPublicKeygIAlus$tracking_events_release;
        if (interfaceC4681b instanceof C33931) {
            c33931 = (C33931) interfaceC4681b;
            int i10 = c33931.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c33931.label = i10 - Integer.MIN_VALUE;
            } else {
                c33931 = new C33931(interfaceC4681b);
            }
        } else {
            c33931 = new C33931(interfaceC4681b);
        }
        Object obj = c33931.result;
        Object objM24843e = C5447c.m24843e();
        int i11 = c33931.label;
        try {
            if (i11 == 0) {
                C13947o.m52701b(obj);
                PublicKeyResponse publicKeyResponse = this.cachedPublicKeyResponse;
                if (publicKeyResponse != null) {
                    return publicKeyResponse;
                }
                String str = this.sessionToken;
                if (str == null) {
                    return null;
                }
                TrackingEventsService trackingEventsService = TrackingEventsServiceComponentManager.INSTANCE.getInstance(this.context, this.trackingEventsUrl).trackingEventsService();
                c33931.L$0 = C6015l.m26378a(str);
                c33931.label = 1;
                objM52838getPublicKeygIAlus$tracking_events_release = trackingEventsService.m52838getPublicKeygIAlus$tracking_events_release(str, c33931);
                if (objM52838getPublicKeygIAlus$tracking_events_release == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                objM52838getPublicKeygIAlus$tracking_events_release = ((C13946n) obj).getValue();
            }
            if (C13946n.m52696g(objM52838getPublicKeygIAlus$tracking_events_release)) {
                objM52838getPublicKeygIAlus$tracking_events_release = null;
            }
            PublicKeyResponse publicKeyResponse2 = (PublicKeyResponse) objM52838getPublicKeygIAlus$tracking_events_release;
            if (publicKeyResponse2 != null) {
                this.cachedPublicKeyResponse = publicKeyResponse2;
                return publicKeyResponse2;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x015e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0135  */
    /* JADX WARN: Code duplicated, block: B:51:0x0171 A[Catch: Exception -> 0x017a, TryCatch #1 {Exception -> 0x017a, blocks: (B:49:0x015e, B:51:0x0171, B:55:0x017e), top: B:100:0x015e }] */
    /* JADX WARN: Code duplicated, block: B:54:0x017d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0195  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d9 A[Catch: Exception -> 0x0215, TRY_LEAVE, TryCatch #6 {Exception -> 0x0215, blocks: (B:69:0x01d5, B:71:0x01d9, B:79:0x0218), top: B:110:0x01d5 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0210  */
    /* JADX WARN: Code duplicated, block: B:79:0x0218 A[Catch: Exception -> 0x0215, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x0215, blocks: (B:69:0x01d5, B:71:0x01d9, B:79:0x0218), top: B:110:0x01d5 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x0273 A[Catch: Exception -> 0x02c5, LOOP:0: B:81:0x0271->B:82:0x0273, LOOP_END, TryCatch #5 {Exception -> 0x02c5, blocks: (B:80:0x0220, B:82:0x0273, B:83:0x0285), top: B:108:0x0220 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x02d6  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0157, code lost:
    
        if (r11.onFlushFinished(r0, true, r2) == r3) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0311, code lost:
    
        if (r8.onFlushFinished(r7, false, r2) == r3) goto L95;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object flush(InterfaceC4681b<? super Unit> interfaceC4681b) {
        C33941 c33941;
        String str;
        TrackingEventsCache trackingEventsCache;
        String str2;
        String str3;
        TrackingEventFlushSession trackingEventFlushSession;
        String str4;
        File fileM21648d;
        String str5;
        TrackingEventsCache trackingEventsCache2;
        TrackingEventFlushSession trackingEventFlushSession2;
        C13096d c13096dM50087a;
        AbstractC6234h<List<TrackingEvent>> abstractC6234h;
        String json;
        Object objFetchPublicKey;
        C13096d c13096d;
        TrackingEventsCache trackingEventsCache3;
        String str6;
        TrackingEventFlushSession trackingEventFlushSession3;
        PublicKeyResponse publicKeyResponse;
        String str7;
        Object objCreateTrackingEventsRequest;
        PublicKeyResponse publicKeyResponse2;
        String str8;
        C13096d c13096d2;
        String str9;
        EncryptedTrackingEventsRequest encryptedTrackingEventsRequest;
        Pair[] pairArr;
        C0838b.a aVar;
        int i10;
        String token;
        if (interfaceC4681b instanceof C33941) {
            c33941 = (C33941) interfaceC4681b;
            int i11 = c33941.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c33941.label = i11 - Integer.MIN_VALUE;
            } else {
                c33941 = new C33941(interfaceC4681b);
            }
        } else {
            c33941 = new C33941(interfaceC4681b);
        }
        Object obj = c33941.result;
        Object objM24843e = C5447c.m24843e();
        switch (c33941.label) {
            case 0:
                C13947o.m52701b(obj);
                TrackingEventsCache companion = TrackingEventsCache.INSTANCE.getInstance();
                if (companion != null && (str = this.sessionToken) != null) {
                    String str10 = this.trackingEventsUrl;
                    String str11 = this.id;
                    c33941.L$0 = companion;
                    c33941.L$1 = str;
                    c33941.L$2 = str10;
                    c33941.label = 1;
                    Object objBeginFlush = companion.beginFlush(str11, c33941);
                    if (objBeginFlush != objM24843e) {
                        trackingEventsCache = companion;
                        obj = objBeginFlush;
                        str2 = str;
                        str3 = str10;
                        trackingEventFlushSession = (TrackingEventFlushSession) obj;
                        if (!trackingEventFlushSession.getTrackingEvents().isEmpty()) {
                            try {
                                c13096dM50087a = new C13096d.a().m50088b(EnumC13136x.CONNECTED).m50087a();
                                abstractC6234h = trackingEventsJsonAdapter;
                                if (abstractC6234h != null) {
                                    json = abstractC6234h.toJson(trackingEventFlushSession.getTrackingEvents());
                                } else {
                                    json = null;
                                }
                                c33941.L$0 = trackingEventsCache;
                                c33941.L$1 = str2;
                                c33941.L$2 = str3;
                                c33941.L$3 = trackingEventFlushSession;
                                c33941.L$4 = c13096dM50087a;
                                c33941.L$5 = json;
                                c33941.label = 3;
                                objFetchPublicKey = fetchPublicKey(c33941);
                                if (objFetchPublicKey != objM24843e) {
                                    c13096d = c13096dM50087a;
                                    obj = objFetchPublicKey;
                                    trackingEventsCache3 = trackingEventsCache;
                                    str6 = str3;
                                    trackingEventFlushSession3 = trackingEventFlushSession;
                                    try {
                                        publicKeyResponse = (PublicKeyResponse) obj;
                                        Companion companion2 = INSTANCE;
                                        if (json == null) {
                                            str7 = com.github.luben.zstd.BuildConfig.FLAVOR;
                                        } else {
                                            str7 = json;
                                        }
                                        c33941.L$0 = trackingEventsCache3;
                                        c33941.L$1 = str2;
                                        c33941.L$2 = str6;
                                        c33941.L$3 = trackingEventFlushSession3;
                                        c33941.L$4 = c13096d;
                                        c33941.L$5 = C6015l.m26378a(json);
                                        c33941.L$6 = C6015l.m26378a(publicKeyResponse);
                                        c33941.label = 4;
                                        objCreateTrackingEventsRequest = companion2.createTrackingEventsRequest(str7, publicKeyResponse, c33941);
                                        if (objCreateTrackingEventsRequest != objM24843e) {
                                            TrackingEventFlushSession trackingEventFlushSession4 = trackingEventFlushSession3;
                                            publicKeyResponse2 = publicKeyResponse;
                                            obj = objCreateTrackingEventsRequest;
                                            str5 = str2;
                                            str8 = json;
                                            trackingEventsCache2 = trackingEventsCache3;
                                            c13096d2 = c13096d;
                                            str9 = str6;
                                            trackingEventFlushSession2 = trackingEventFlushSession4;
                                            try {
                                                encryptedTrackingEventsRequest = (EncryptedTrackingEventsRequest) obj;
                                                if (encryptedTrackingEventsRequest != null) {
                                                    fileM21648d = this.sdkFilesManager.m21648d("json");
                                                    try {
                                                        String json2 = new C6249w.b().m27080d().m27071c(EncryptedTrackingEventsRequest.class).toJson(encryptedTrackingEventsRequest);
                                                        json2.getClass();
                                                        C7719i.m31873k(fileM21648d, json2, null, 2, null);
                                                        C13140z.a aVarM50158k = new C13140z.a(TrackingEventsWorker.class).m50158k(c13096d2);
                                                        pairArr = new Pair[]{C13951s.m52708a(KEY_SERVER_ENDPOINT, str9), C13951s.m52708a(KEY_SESSION_TOKEN, str5), C13951s.m52708a(KEY_ENCRYPTED_REQUEST_FILE, fileM21648d.getAbsolutePath()), C13951s.m52708a(KEY_FLUSH_TOKEN, trackingEventFlushSession2.getToken())};
                                                        aVar = new C0838b.a();
                                                        for (i10 = 0; i10 < 4; i10++) {
                                                            Pair pair = pairArr[i10];
                                                            aVar.m5041b((String) pair.m30000c(), pair.m30001d());
                                                        }
                                                        C13140z c13140zM50151b = aVarM50158k.m50162o(aVar.m5040a()).m50151b();
                                                        AbstractC13121p0 abstractC13121p0 = this.workManager;
                                                        String strM49525b = C12940m.m49525b(str5);
                                                        String name = fileM21648d.getName();
                                                        name.getClass();
                                                        abstractC13121p0.m50142g(WORK_NAME_PREFIX + strM49525b + "_" + C12940m.m49525b(name), EnumC13108j.REPLACE, c13140zM50151b);
                                                        break;
                                                    } catch (Exception e10) {
                                                        e = e10;
                                                        str4 = str9;
                                                        if (fileM21648d != null) {
                                                            C6005b.m26361a(fileM21648d.delete());
                                                        }
                                                        String token2 = trackingEventFlushSession2.getToken();
                                                        c33941.L$0 = C6015l.m26378a(trackingEventsCache2);
                                                        c33941.L$1 = C6015l.m26378a(str5);
                                                        c33941.L$2 = C6015l.m26378a(str4);
                                                        c33941.L$3 = C6015l.m26378a(fileM21648d);
                                                        c33941.L$4 = C6015l.m26378a(trackingEventFlushSession2);
                                                        c33941.L$5 = C6015l.m26378a(e);
                                                        c33941.L$6 = null;
                                                        c33941.L$7 = null;
                                                        c33941.label = 6;
                                                        break;
                                                    }
                                                    return Unit.f28062a;
                                                }
                                                token = trackingEventFlushSession2.getToken();
                                                c33941.L$0 = trackingEventsCache2;
                                                c33941.L$1 = C6015l.m26378a(str5);
                                                c33941.L$2 = C6015l.m26378a(str9);
                                                c33941.L$3 = trackingEventFlushSession2;
                                                c33941.L$4 = C6015l.m26378a(c13096d2);
                                                c33941.L$5 = C6015l.m26378a(str8);
                                                c33941.L$6 = C6015l.m26378a(publicKeyResponse2);
                                                c33941.L$7 = C6015l.m26378a(encryptedTrackingEventsRequest);
                                                c33941.label = 5;
                                                if (trackingEventsCache2.onFlushFinished(token, false, c33941) != objM24843e) {
                                                    trackingEventFlushSession3 = trackingEventFlushSession2;
                                                    str4 = str9;
                                                    return Unit.f28062a;
                                                }
                                            } catch (Exception e11) {
                                                e = e11;
                                                fileM21648d = null;
                                            }
                                        }
                                    } catch (Exception e12) {
                                        e = e12;
                                        str5 = str2;
                                        str4 = str6;
                                        trackingEventsCache2 = trackingEventsCache3;
                                        trackingEventFlushSession2 = trackingEventFlushSession3;
                                        fileM21648d = null;
                                        if (fileM21648d != null) {
                                            C6005b.m26361a(fileM21648d.delete());
                                        }
                                        String token3 = trackingEventFlushSession2.getToken();
                                        c33941.L$0 = C6015l.m26378a(trackingEventsCache2);
                                        c33941.L$1 = C6015l.m26378a(str5);
                                        c33941.L$2 = C6015l.m26378a(str4);
                                        c33941.L$3 = C6015l.m26378a(fileM21648d);
                                        c33941.L$4 = C6015l.m26378a(trackingEventFlushSession2);
                                        c33941.L$5 = C6015l.m26378a(e);
                                        c33941.L$6 = null;
                                        c33941.L$7 = null;
                                        c33941.label = 6;
                                        break;
                                    }
                                }
                            } catch (Exception e13) {
                                e = e13;
                                str4 = str3;
                                fileM21648d = null;
                                str5 = str2;
                                trackingEventsCache2 = trackingEventsCache;
                                trackingEventFlushSession2 = trackingEventFlushSession;
                                if (fileM21648d != null) {
                                    C6005b.m26361a(fileM21648d.delete());
                                }
                                String token4 = trackingEventFlushSession2.getToken();
                                c33941.L$0 = C6015l.m26378a(trackingEventsCache2);
                                c33941.L$1 = C6015l.m26378a(str5);
                                c33941.L$2 = C6015l.m26378a(str4);
                                c33941.L$3 = C6015l.m26378a(fileM21648d);
                                c33941.L$4 = C6015l.m26378a(trackingEventFlushSession2);
                                c33941.L$5 = C6015l.m26378a(e);
                                c33941.L$6 = null;
                                c33941.L$7 = null;
                                c33941.label = 6;
                                break;
                            }
                        } else {
                            String token5 = trackingEventFlushSession.getToken();
                            c33941.L$0 = C6015l.m26378a(trackingEventsCache);
                            c33941.L$1 = C6015l.m26378a(str2);
                            c33941.L$2 = C6015l.m26378a(str3);
                            c33941.L$3 = C6015l.m26378a(trackingEventFlushSession);
                            c33941.label = 2;
                            break;
                        }
                    }
                    return objM24843e;
                }
                return Unit.f28062a;
            case 1:
                str3 = (String) c33941.L$2;
                str2 = (String) c33941.L$1;
                trackingEventsCache = (TrackingEventsCache) c33941.L$0;
                C13947o.m52701b(obj);
                trackingEventFlushSession = (TrackingEventFlushSession) obj;
                if (!trackingEventFlushSession.getTrackingEvents().isEmpty()) {
                    String token6 = trackingEventFlushSession.getToken();
                    c33941.L$0 = C6015l.m26378a(trackingEventsCache);
                    c33941.L$1 = C6015l.m26378a(str2);
                    c33941.L$2 = C6015l.m26378a(str3);
                    c33941.L$3 = C6015l.m26378a(trackingEventFlushSession);
                    c33941.label = 2;
                    break;
                } else {
                    c13096dM50087a = new C13096d.a().m50088b(EnumC13136x.CONNECTED).m50087a();
                    abstractC6234h = trackingEventsJsonAdapter;
                    if (abstractC6234h != null) {
                        json = abstractC6234h.toJson(trackingEventFlushSession.getTrackingEvents());
                    } else {
                        json = null;
                    }
                    c33941.L$0 = trackingEventsCache;
                    c33941.L$1 = str2;
                    c33941.L$2 = str3;
                    c33941.L$3 = trackingEventFlushSession;
                    c33941.L$4 = c13096dM50087a;
                    c33941.L$5 = json;
                    c33941.label = 3;
                    objFetchPublicKey = fetchPublicKey(c33941);
                    if (objFetchPublicKey != objM24843e) {
                        c13096d = c13096dM50087a;
                        obj = objFetchPublicKey;
                        trackingEventsCache3 = trackingEventsCache;
                        str6 = str3;
                        trackingEventFlushSession3 = trackingEventFlushSession;
                        publicKeyResponse = (PublicKeyResponse) obj;
                        Companion companion3 = INSTANCE;
                        if (json == null) {
                            str7 = com.github.luben.zstd.BuildConfig.FLAVOR;
                        } else {
                            str7 = json;
                        }
                        c33941.L$0 = trackingEventsCache3;
                        c33941.L$1 = str2;
                        c33941.L$2 = str6;
                        c33941.L$3 = trackingEventFlushSession3;
                        c33941.L$4 = c13096d;
                        c33941.L$5 = C6015l.m26378a(json);
                        c33941.L$6 = C6015l.m26378a(publicKeyResponse);
                        c33941.label = 4;
                        objCreateTrackingEventsRequest = companion3.createTrackingEventsRequest(str7, publicKeyResponse, c33941);
                        if (objCreateTrackingEventsRequest != objM24843e) {
                            TrackingEventFlushSession trackingEventFlushSession5 = trackingEventFlushSession3;
                            publicKeyResponse2 = publicKeyResponse;
                            obj = objCreateTrackingEventsRequest;
                            str5 = str2;
                            str8 = json;
                            trackingEventsCache2 = trackingEventsCache3;
                            c13096d2 = c13096d;
                            str9 = str6;
                            trackingEventFlushSession2 = trackingEventFlushSession5;
                            encryptedTrackingEventsRequest = (EncryptedTrackingEventsRequest) obj;
                            if (encryptedTrackingEventsRequest != null) {
                                fileM21648d = this.sdkFilesManager.m21648d("json");
                                String json3 = new C6249w.b().m27080d().m27071c(EncryptedTrackingEventsRequest.class).toJson(encryptedTrackingEventsRequest);
                                json3.getClass();
                                C7719i.m31873k(fileM21648d, json3, null, 2, null);
                                C13140z.a aVarM50158k2 = new C13140z.a(TrackingEventsWorker.class).m50158k(c13096d2);
                                pairArr = new Pair[]{C13951s.m52708a(KEY_SERVER_ENDPOINT, str9), C13951s.m52708a(KEY_SESSION_TOKEN, str5), C13951s.m52708a(KEY_ENCRYPTED_REQUEST_FILE, fileM21648d.getAbsolutePath()), C13951s.m52708a(KEY_FLUSH_TOKEN, trackingEventFlushSession2.getToken())};
                                aVar = new C0838b.a();
                                while (i10 < 4) {
                                    Pair pair2 = pairArr[i10];
                                    aVar.m5041b((String) pair2.m30000c(), pair2.m30001d());
                                }
                                C13140z c13140zM50151b2 = aVarM50158k2.m50162o(aVar.m5040a()).m50151b();
                                AbstractC13121p0 abstractC13121p1 = this.workManager;
                                String strM49525b2 = C12940m.m49525b(str5);
                                String name2 = fileM21648d.getName();
                                name2.getClass();
                                abstractC13121p1.m50142g(WORK_NAME_PREFIX + strM49525b2 + "_" + C12940m.m49525b(name2), EnumC13108j.REPLACE, c13140zM50151b2);
                                return Unit.f28062a;
                            }
                            token = trackingEventFlushSession2.getToken();
                            c33941.L$0 = trackingEventsCache2;
                            c33941.L$1 = C6015l.m26378a(str5);
                            c33941.L$2 = C6015l.m26378a(str9);
                            c33941.L$3 = trackingEventFlushSession2;
                            c33941.L$4 = C6015l.m26378a(c13096d2);
                            c33941.L$5 = C6015l.m26378a(str8);
                            c33941.L$6 = C6015l.m26378a(publicKeyResponse2);
                            c33941.L$7 = C6015l.m26378a(encryptedTrackingEventsRequest);
                            c33941.label = 5;
                            if (trackingEventsCache2.onFlushFinished(token, false, c33941) != objM24843e) {
                                trackingEventFlushSession3 = trackingEventFlushSession2;
                                str4 = str9;
                                return Unit.f28062a;
                            }
                        }
                    }
                }
                return objM24843e;
            case 2:
                C13947o.m52701b(obj);
                return Unit.f28062a;
            case 3:
                String str12 = (String) c33941.L$5;
                C13096d c13096d3 = (C13096d) c33941.L$4;
                TrackingEventFlushSession trackingEventFlushSession6 = (TrackingEventFlushSession) c33941.L$3;
                str6 = (String) c33941.L$2;
                String str13 = (String) c33941.L$1;
                trackingEventsCache3 = (TrackingEventsCache) c33941.L$0;
                try {
                    C13947o.m52701b(obj);
                    json = str12;
                    trackingEventFlushSession3 = trackingEventFlushSession6;
                    str2 = str13;
                    c13096d = c13096d3;
                    publicKeyResponse = (PublicKeyResponse) obj;
                    Companion companion4 = INSTANCE;
                    if (json == null) {
                        str7 = com.github.luben.zstd.BuildConfig.FLAVOR;
                    } else {
                        str7 = json;
                    }
                    c33941.L$0 = trackingEventsCache3;
                    c33941.L$1 = str2;
                    c33941.L$2 = str6;
                    c33941.L$3 = trackingEventFlushSession3;
                    c33941.L$4 = c13096d;
                    c33941.L$5 = C6015l.m26378a(json);
                    c33941.L$6 = C6015l.m26378a(publicKeyResponse);
                    c33941.label = 4;
                    objCreateTrackingEventsRequest = companion4.createTrackingEventsRequest(str7, publicKeyResponse, c33941);
                    if (objCreateTrackingEventsRequest != objM24843e) {
                        TrackingEventFlushSession trackingEventFlushSession7 = trackingEventFlushSession3;
                        publicKeyResponse2 = publicKeyResponse;
                        obj = objCreateTrackingEventsRequest;
                        str5 = str2;
                        str8 = json;
                        trackingEventsCache2 = trackingEventsCache3;
                        c13096d2 = c13096d;
                        str9 = str6;
                        trackingEventFlushSession2 = trackingEventFlushSession7;
                        encryptedTrackingEventsRequest = (EncryptedTrackingEventsRequest) obj;
                        if (encryptedTrackingEventsRequest != null) {
                            fileM21648d = this.sdkFilesManager.m21648d("json");
                            String json4 = new C6249w.b().m27080d().m27071c(EncryptedTrackingEventsRequest.class).toJson(encryptedTrackingEventsRequest);
                            json4.getClass();
                            C7719i.m31873k(fileM21648d, json4, null, 2, null);
                            C13140z.a aVarM50158k3 = new C13140z.a(TrackingEventsWorker.class).m50158k(c13096d2);
                            pairArr = new Pair[]{C13951s.m52708a(KEY_SERVER_ENDPOINT, str9), C13951s.m52708a(KEY_SESSION_TOKEN, str5), C13951s.m52708a(KEY_ENCRYPTED_REQUEST_FILE, fileM21648d.getAbsolutePath()), C13951s.m52708a(KEY_FLUSH_TOKEN, trackingEventFlushSession2.getToken())};
                            aVar = new C0838b.a();
                            while (i10 < 4) {
                                Pair pair3 = pairArr[i10];
                                aVar.m5041b((String) pair3.m30000c(), pair3.m30001d());
                            }
                            C13140z c13140zM50151b3 = aVarM50158k3.m50162o(aVar.m5040a()).m50151b();
                            AbstractC13121p0 abstractC13121p2 = this.workManager;
                            String strM49525b3 = C12940m.m49525b(str5);
                            String name3 = fileM21648d.getName();
                            name3.getClass();
                            abstractC13121p2.m50142g(WORK_NAME_PREFIX + strM49525b3 + "_" + C12940m.m49525b(name3), EnumC13108j.REPLACE, c13140zM50151b3);
                            return Unit.f28062a;
                        }
                        token = trackingEventFlushSession2.getToken();
                        c33941.L$0 = trackingEventsCache2;
                        c33941.L$1 = C6015l.m26378a(str5);
                        c33941.L$2 = C6015l.m26378a(str9);
                        c33941.L$3 = trackingEventFlushSession2;
                        c33941.L$4 = C6015l.m26378a(c13096d2);
                        c33941.L$5 = C6015l.m26378a(str8);
                        c33941.L$6 = C6015l.m26378a(publicKeyResponse2);
                        c33941.L$7 = C6015l.m26378a(encryptedTrackingEventsRequest);
                        c33941.label = 5;
                        if (trackingEventsCache2.onFlushFinished(token, false, c33941) != objM24843e) {
                            trackingEventFlushSession3 = trackingEventFlushSession2;
                            str4 = str9;
                            return Unit.f28062a;
                        }
                    }
                } catch (Exception e14) {
                    e = e14;
                    trackingEventFlushSession3 = trackingEventFlushSession6;
                    str4 = str6;
                    str5 = str13;
                    trackingEventsCache2 = trackingEventsCache3;
                    trackingEventFlushSession2 = trackingEventFlushSession3;
                    fileM21648d = null;
                    if (fileM21648d != null) {
                        C6005b.m26361a(fileM21648d.delete());
                    }
                    String token7 = trackingEventFlushSession2.getToken();
                    c33941.L$0 = C6015l.m26378a(trackingEventsCache2);
                    c33941.L$1 = C6015l.m26378a(str5);
                    c33941.L$2 = C6015l.m26378a(str4);
                    c33941.L$3 = C6015l.m26378a(fileM21648d);
                    c33941.L$4 = C6015l.m26378a(trackingEventFlushSession2);
                    c33941.L$5 = C6015l.m26378a(e);
                    c33941.L$6 = null;
                    c33941.L$7 = null;
                    c33941.label = 6;
                    break;
                }
                return objM24843e;
            case 4:
                publicKeyResponse2 = (PublicKeyResponse) c33941.L$6;
                String str14 = (String) c33941.L$5;
                C13096d c13096d4 = (C13096d) c33941.L$4;
                trackingEventFlushSession2 = (TrackingEventFlushSession) c33941.L$3;
                str9 = (String) c33941.L$2;
                String str15 = (String) c33941.L$1;
                TrackingEventsCache trackingEventsCache4 = (TrackingEventsCache) c33941.L$0;
                try {
                    C13947o.m52701b(obj);
                    str5 = str15;
                    c13096d2 = c13096d4;
                    str8 = str14;
                    trackingEventsCache2 = trackingEventsCache4;
                    encryptedTrackingEventsRequest = (EncryptedTrackingEventsRequest) obj;
                    if (encryptedTrackingEventsRequest != null) {
                        token = trackingEventFlushSession2.getToken();
                        c33941.L$0 = trackingEventsCache2;
                        c33941.L$1 = C6015l.m26378a(str5);
                        c33941.L$2 = C6015l.m26378a(str9);
                        c33941.L$3 = trackingEventFlushSession2;
                        c33941.L$4 = C6015l.m26378a(c13096d2);
                        c33941.L$5 = C6015l.m26378a(str8);
                        c33941.L$6 = C6015l.m26378a(publicKeyResponse2);
                        c33941.L$7 = C6015l.m26378a(encryptedTrackingEventsRequest);
                        c33941.label = 5;
                        if (trackingEventsCache2.onFlushFinished(token, false, c33941) != objM24843e) {
                            trackingEventFlushSession3 = trackingEventFlushSession2;
                            str4 = str9;
                            return Unit.f28062a;
                        }
                        return objM24843e;
                    }
                    fileM21648d = this.sdkFilesManager.m21648d("json");
                    String json5 = new C6249w.b().m27080d().m27071c(EncryptedTrackingEventsRequest.class).toJson(encryptedTrackingEventsRequest);
                    json5.getClass();
                    C7719i.m31873k(fileM21648d, json5, null, 2, null);
                    C13140z.a aVarM50158k4 = new C13140z.a(TrackingEventsWorker.class).m50158k(c13096d2);
                    pairArr = new Pair[]{C13951s.m52708a(KEY_SERVER_ENDPOINT, str9), C13951s.m52708a(KEY_SESSION_TOKEN, str5), C13951s.m52708a(KEY_ENCRYPTED_REQUEST_FILE, fileM21648d.getAbsolutePath()), C13951s.m52708a(KEY_FLUSH_TOKEN, trackingEventFlushSession2.getToken())};
                    aVar = new C0838b.a();
                    while (i10 < 4) {
                        Pair pair4 = pairArr[i10];
                        aVar.m5041b((String) pair4.m30000c(), pair4.m30001d());
                    }
                    C13140z c13140zM50151b4 = aVarM50158k4.m50162o(aVar.m5040a()).m50151b();
                    AbstractC13121p0 abstractC13121p3 = this.workManager;
                    String strM49525b4 = C12940m.m49525b(str5);
                    String name4 = fileM21648d.getName();
                    name4.getClass();
                    abstractC13121p3.m50142g(WORK_NAME_PREFIX + strM49525b4 + "_" + C12940m.m49525b(name4), EnumC13108j.REPLACE, c13140zM50151b4);
                    return Unit.f28062a;
                } catch (Exception e15) {
                    e = e15;
                    trackingEventFlushSession3 = trackingEventFlushSession2;
                    str4 = str9;
                    str5 = str15;
                    trackingEventsCache2 = trackingEventsCache4;
                    trackingEventFlushSession2 = trackingEventFlushSession3;
                    fileM21648d = null;
                    if (fileM21648d != null) {
                        C6005b.m26361a(fileM21648d.delete());
                    }
                    String token8 = trackingEventFlushSession2.getToken();
                    c33941.L$0 = C6015l.m26378a(trackingEventsCache2);
                    c33941.L$1 = C6015l.m26378a(str5);
                    c33941.L$2 = C6015l.m26378a(str4);
                    c33941.L$3 = C6015l.m26378a(fileM21648d);
                    c33941.L$4 = C6015l.m26378a(trackingEventFlushSession2);
                    c33941.L$5 = C6015l.m26378a(e);
                    c33941.L$6 = null;
                    c33941.L$7 = null;
                    c33941.label = 6;
                }
                break;
            case 5:
                trackingEventFlushSession3 = (TrackingEventFlushSession) c33941.L$3;
                str4 = (String) c33941.L$2;
                str5 = (String) c33941.L$1;
                trackingEventsCache2 = (TrackingEventsCache) c33941.L$0;
                try {
                    C13947o.m52701b(obj);
                    return Unit.f28062a;
                } catch (Exception e16) {
                    e = e16;
                    trackingEventFlushSession2 = trackingEventFlushSession3;
                    fileM21648d = null;
                    if (fileM21648d != null) {
                        C6005b.m26361a(fileM21648d.delete());
                    }
                    String token9 = trackingEventFlushSession2.getToken();
                    c33941.L$0 = C6015l.m26378a(trackingEventsCache2);
                    c33941.L$1 = C6015l.m26378a(str5);
                    c33941.L$2 = C6015l.m26378a(str4);
                    c33941.L$3 = C6015l.m26378a(fileM21648d);
                    c33941.L$4 = C6015l.m26378a(trackingEventFlushSession2);
                    c33941.L$5 = C6015l.m26378a(e);
                    c33941.L$6 = null;
                    c33941.L$7 = null;
                    c33941.label = 6;
                }
                break;
            case 6:
                C13947o.m52701b(obj);
                return Unit.f28062a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final boolean isDebugMode() {
        return this.featureFlagManager.m44600a(C11427c.f42034a);
    }

    private final void logEvent(TrackingEvent event, boolean force) {
        if (this.isEnabled) {
            C0997k.m5804d(this.coroutineScope, null, null, new C33951(event, force, null), 3, null);
        }
    }

    private final String nowToIso8601Utc() {
        String str = this.iso8601Formatter.format(new Date());
        str.getClass();
        return str;
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logBackgroundEvent(@Nullable String stepName, @Nullable String pageName, boolean force) {
        logEvent(new TrackingEvent.InquiryBackgroundEvent(AbstractC3402a.m18136a(), new TrackingUiEvent(pageName, stepName, this.metadataProvider.collect()), nowToIso8601Utc()), force);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logCameraInfoEvent(@NotNull CameraInfoEventData data, boolean force) {
        data.getClass();
        logEvent(new TrackingEvent.InquiryCameraInfoEvent(AbstractC3402a.m18136a(), CameraInfoEventData.copy$default(data, null, null, null, null, null, null, this.metadataProvider.collect(), 63, null), nowToIso8601Utc()), force);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logDebugLogEvent(@NotNull String category, @NotNull Function0<String> message, boolean force) {
        category.getClass();
        message.getClass();
        if (isDebugMode()) {
            logEvent(new TrackingEvent.InquiryDebugLogEvent(AbstractC3402a.m18136a(), new DebugLogEventData(category, message.invoke(), this.metadataProvider.collect()), nowToIso8601Utc()), force);
        }
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logForegroundEvent(@Nullable String stepName, @Nullable String pageName, boolean force) {
        logEvent(new TrackingEvent.InquiryForegroundEvent(AbstractC3402a.m18136a(), new TrackingUiEvent(pageName, stepName, this.metadataProvider.collect()), nowToIso8601Utc()), force);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logGovernmentIdButtonClickEvent(@NotNull GovernmentIdButtonEventData data, boolean force) {
        data.getClass();
        logEvent(new TrackingEvent.InquiryGovernmentIdButtonEvent(AbstractC3402a.m18136a(), GovernmentIdButtonEventData.copy$default(data, null, this.metadataProvider.collect(), 1, null), nowToIso8601Utc()), force);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logGovernmentIdStateEvent(@NotNull GovernmentIdStateEventData data, boolean force) {
        data.getClass();
        logEvent(new TrackingEvent.InquiryGovernmentIdStateEvent(AbstractC3402a.m18136a(), GovernmentIdStateEventData.copy$default(data, null, null, null, this.metadataProvider.collect(), 7, null), nowToIso8601Utc()), force);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logInquiryEndEvent(@NotNull InquiryEndReason reason, long durationMs, @Nullable String errorDescription, boolean force) {
        reason.getClass();
        logEvent(new TrackingEvent.InquiryEndEvent(AbstractC3402a.m18136a(), new InquiryEndEventData(reason, Long.valueOf(durationMs), errorDescription, this.metadataProvider.collect()), nowToIso8601Utc()), true);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logInquiryPageViewEvent(@NotNull String stepName, @Nullable String pageName, boolean force) {
        stepName.getClass();
        logEvent(new TrackingEvent.PageViewTrackingEvent(AbstractC3402a.m18136a(), new TrackingUiEvent(pageName, stepName, this.metadataProvider.collect()), nowToIso8601Utc()), force);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logInquiryStartEvent(@NotNull InquiryConfigData config, boolean force) {
        config.getClass();
        logEvent(new TrackingEvent.InquiryStartEvent(AbstractC3402a.m18136a(), new InquiryStartEventData(config.copy((32751 & 1) != 0 ? config.templateId : null, (32751 & 2) != 0 ? config.templateVersion : null, (32751 & 4) != 0 ? config.environment : null, (32751 & 8) != 0 ? config.environmentId : null, (32751 & 16) != 0 ? config.organizationId : this.networkStateManager.getOrganizationId(), (32751 & 32) != 0 ? config.uiFramework : null, (32751 & 64) != 0 ? config.themeSetId : null, (32751 & Barcode.FORMAT_ITF) != 0 ? config.hasAccountId : null, (32751 & Barcode.FORMAT_QR_CODE) != 0 ? config.hasFields : null, (32751 & Barcode.FORMAT_UPC_A) != 0 ? config.hasInquiryId : null, (32751 & Barcode.FORMAT_UPC_E) != 0 ? config.hasOneTimeLinkCode : null, (32751 & Barcode.FORMAT_PDF417) != 0 ? config.hasRedirectUri : null, (32751 & Barcode.FORMAT_AZTEC) != 0 ? config.hasReferenceId : null, (32751 & 8192) != 0 ? config.hasSessionToken : null, (32751 & 16384) != 0 ? config.hasTheme : null), this.metadataProvider.collect()), nowToIso8601Utc()), force);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logIntegrationEvent(@NotNull IntegrationEventData data, boolean force) {
        data.getClass();
        logEvent(new TrackingEvent.InquiryIntegrationEvent(AbstractC3402a.m18136a(), IntegrationEventData.copy$default(data, null, null, null, this.metadataProvider.collect(), 7, null), nowToIso8601Utc()), force);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logNfcErrorEvent(@NotNull NfcErrorEventData data, boolean force) {
        data.getClass();
        logEvent(new TrackingEvent.InquiryNfcErrorEvent(AbstractC3402a.m18136a(), NfcErrorEventData.copy$default(data, null, null, null, null, null, null, null, null, this.metadataProvider.collect(), 255, null), nowToIso8601Utc()), force);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logNfcScanEvent(@NotNull NfcScanEventData data, boolean force) {
        data.getClass();
        logEvent(new TrackingEvent.InquiryNfcScanEvent(AbstractC3402a.m18136a(), NfcScanEventData.copy$default(data, null, null, null, null, null, null, this.metadataProvider.collect(), 63, null), nowToIso8601Utc()), force);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logPermissionEvent(@NotNull PermissionTrackingEventData permissionData, boolean force) {
        permissionData.getClass();
        logEvent(new TrackingEvent.InquiryPermissionEvent(AbstractC3402a.m18136a(), PermissionTrackingEventData.copy$default(permissionData, null, null, this.metadataProvider.collect(), 3, null), nowToIso8601Utc()), force);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logSelfieCaptureButtonClickedEvent(@NotNull SelfieCaptureButtonEventData data, boolean force) {
        data.getClass();
        logEvent(new TrackingEvent.InquirySelfieClickEvent(AbstractC3402a.m18136a(), SelfieCaptureButtonEventData.copy$default(data, null, this.metadataProvider.collect(), 1, null), nowToIso8601Utc()), force);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logSelfieCaptureStateEvent(@NotNull SelfieCaptureStateEventData data, boolean force) {
        data.getClass();
        logEvent(new TrackingEvent.InquirySelfieCaptureStateEvent(AbstractC3402a.m18136a(), SelfieCaptureStateEventData.copy$default(data, null, null, null, this.metadataProvider.collect(), 7, null), nowToIso8601Utc()), force);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logSelfiePoseCaptureEvent(@NotNull SelfiePoseEventData data, boolean force) {
        data.getClass();
        logEvent(new TrackingEvent.InquirySelfiePoseEvent(AbstractC3402a.m18136a(), SelfiePoseEventData.copy$default(data, null, null, this.metadataProvider.collect(), 3, null), nowToIso8601Utc()), force);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logSelfiePoseDetect(@NotNull SelfiePoseDetectEventData data, boolean force) {
        data.getClass();
        logEvent(new TrackingEvent.InquirySelfiePoseDetectEvent(AbstractC3402a.m18136a(), SelfiePoseDetectEventData.copy$default(data, null, null, 0.0f, 0.0f, 0.0f, this.metadataProvider.collect(), 31, null), nowToIso8601Utc()), force);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logUiStepButtonEvent(@NotNull UiStepButtonType type, @Nullable String buttonName, @Nullable String stepName, boolean force) {
        type.getClass();
        logEvent(new TrackingEvent.InquiryUiStepButtonEvent(AbstractC3402a.m18136a(), new UiStepButtonEventData(type, buttonName, stepName, this.metadataProvider.collect()), nowToIso8601Utc()), force);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logVideoErrorEvent(@NotNull String stepName, @Nullable String videoCaptureMethod, @Nullable String errorName, @Nullable String errorReason, boolean force) {
        stepName.getClass();
        logEvent(new TrackingEvent.InquiryVideoErrorEvent(AbstractC3402a.m18136a(), new VideoErrorEventData(stepName, null, videoCaptureMethod, errorName, errorReason, this.metadataProvider.collect(), 2, null), nowToIso8601Utc()), force);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logVideoStartEvent(@NotNull String stepName, @Nullable String videoCaptureMethod, @Nullable Integer attempt, boolean force) {
        stepName.getClass();
        logEvent(new TrackingEvent.InquiryVideoStartEvent(AbstractC3402a.m18136a(), new VideoStartEventData(stepName, null, videoCaptureMethod, attempt, this.metadataProvider.collect(), 2, null), nowToIso8601Utc()), force);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logVideoStopEvent(@NotNull String stepName, @Nullable String videoCaptureMethod, @Nullable String assetId, @Nullable Integer elapsedTime, @Nullable Integer chunksLength, @Nullable Double blobSize, boolean force) {
        stepName.getClass();
        logEvent(new TrackingEvent.InquiryVideoStopEvent(AbstractC3402a.m18136a(), new VideoStopEventData(stepName, null, videoCaptureMethod, assetId, elapsedTime, chunksLength, blobSize, this.metadataProvider.collect(), 2, null), nowToIso8601Utc()), force);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logVideoStopRequestEvent(@NotNull String stepName, boolean force) {
        stepName.getClass();
        logEvent(new TrackingEvent.InquiryVideoStopRequestEvent(AbstractC3402a.m18136a(), new VideoStopRequestEventData(stepName, null, null, this.metadataProvider.collect(), 6, null), nowToIso8601Utc()), force);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void logWebRtcIceCompleteEvent(@Nullable String stepName, @Nullable Integer numCandidates, boolean force) {
        logEvent(new TrackingEvent.InquiryVideoIceCompleteEvent(AbstractC3402a.m18136a(), new VideoIceCompleteEventData(stepName, null, null, numCandidates, this.metadataProvider.collect(), 6, null), nowToIso8601Utc()), force);
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void setIsEnabled(boolean enabled) {
        if (this.isEnabled == enabled) {
            return;
        }
        this.isEnabled = enabled;
        if (this.isEnabled) {
            return;
        }
        this.cachedPublicKeyResponse = null;
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void setSessionToken(@NotNull String sessionToken) {
        sessionToken.getClass();
        this.sessionToken = sessionToken;
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger
    public void setTrackingEventsUrl(@Nullable String trackingEventsUrl) {
        if (trackingEventsUrl != null) {
            this.trackingEventsUrl = trackingEventsUrl;
        }
    }
}
