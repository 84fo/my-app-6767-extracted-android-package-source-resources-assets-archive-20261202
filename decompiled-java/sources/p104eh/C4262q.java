package p104eh;

import android.net.Uri;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.datastructures.NameValuePair;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.LinkedBlockingQueue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p257kv.C7389g;
import p257kv.InterfaceC7383a;
import p294mi.C8075j;
import p340ok.C9718n;
import p340ok.C9721q;
import p478uh.InterfaceC11689a;
import p504vh.AnalyticEvent;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: eh.q */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001d2\u00020\u0001:\u0003/\u0015\u0017B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\f*\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ7\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u000fH\u0002¢\u0006\u0004\b\"\u0010#J-\u0010'\u001a\u00020\u00122\f\u0010$\u001a\b\u0012\u0004\u0012\u00020!0\u000f2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b'\u0010(J&\u0010)\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010$\u001a\b\u0012\u0004\u0012\u00020!0\u000fH\u0082@¢\u0006\u0004\b)\u0010*J\u001d\u0010+\u001a\u00020\f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020!0\u000fH\u0002¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010-R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020!038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, m29992d2 = {"Leh/q;", "Leh/l;", "Lav/p0;", "eventUploadScope", "Luh/a;", "analyticEventDao", "Leh/q$c;", "eventUploader", "Leh/q$b;", "config", "<init>", "(Lav/p0;Luh/a;Leh/q$c;Leh/q$b;)V", BuildConfig.FLAVOR, "evt", "ctx", BuildConfig.FLAVOR, "Lcom/roblox/client/datastructures/NameValuePair;", "params", BuildConfig.FLAVOR, "waitForFullBatch", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "b", "(Z)V", "o", "(Ljava/lang/String;)Ljava/lang/String;", "serializedEvent", "serializedParams", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "j", "(Luh/a;ZLeu/b;)Ljava/lang/Object;", "Lvh/a;", "k", "()Ljava/util/List;", "events", BuildConfig.FLAVOR, "batchSize", "n", "(Ljava/util/List;IZ)Z", "m", "(Luh/a;Ljava/util/List;Leu/b;)Ljava/lang/Object;", "l", "(Ljava/util/List;)Ljava/lang/String;", "Lav/p0;", "Luh/a;", "c", "Leh/q$c;", "d", "Leh/q$b;", "Ljava/util/concurrent/LinkedBlockingQueue;", "e", "Ljava/util/concurrent/LinkedBlockingQueue;", "eventsQueue", "Ljava/text/SimpleDateFormat;", "f", "Ljava/text/SimpleDateFormat;", "localTimeFormat", "Lkv/a;", "g", "Lkv/a;", "uploadMutex", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4262q implements InterfaceC4252l {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 eventUploadScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final InterfaceC11689a analyticEventDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final c eventUploader;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Config config;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final LinkedBlockingQueue<AnalyticEvent> eventsQueue;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final SimpleDateFormat localTimeFormat;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7383a uploadMutex;

    /* JADX INFO: renamed from: eh.q$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Leh/q$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lvh/a;", BuildConfig.FLAVOR, "a", "(Lvh/a;)Ljava/lang/String;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m20944a(@NotNull AnalyticEvent analyticEvent) {
            Intrinsics.checkNotNullParameter(analyticEvent, "<this>");
            Integer retryAttemptCount = analyticEvent.getRetryAttemptCount();
            if (retryAttemptCount != null) {
                int iIntValue = retryAttemptCount.intValue();
                StringBuilder sb2 = new StringBuilder();
                String eventName = analyticEvent.getEventName();
                if (eventName != null) {
                    sb2.append("evt=" + eventName + "Retry");
                }
                String eventContext = analyticEvent.getEventContext();
                if (eventContext != null) {
                    sb2.append("&ctx=" + eventContext);
                }
                String serializedParams = analyticEvent.getSerializedParams();
                if (serializedParams != null) {
                    sb2.append("&" + serializedParams);
                }
                sb2.append("&retryAttemptCount=" + iIntValue);
                String string = sb2.toString();
                if (string != null) {
                    return string;
                }
            }
            return analyticEvent.getSerializedEvent();
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: eh.q$b, reason: from toString */
    @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u0017\u0010\u0011R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b\u001d\u0010!R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b\"\u0010!R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b#\u0010!¨\u0006$"}, m29992d2 = {"Leh/q$b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "batchUrl", BuildConfig.FLAVOR, "batchSize", "jsonContentType", "deviceId", "advertisingId", BuildConfig.FLAVOR, "enableExperimentMonitoring", "deleteRoomDBEventsOnClientError", "updateRetryAttemptCountBeforeUpload", "useUrlEncodedStringForEventUpload", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "I", "g", "d", "e", "f", "Z", "()Z", "h", "i", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class Config {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String batchUrl;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int batchSize;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String jsonContentType;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String deviceId;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final String advertisingId;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean enableExperimentMonitoring;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean deleteRoomDBEventsOnClientError;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean updateRetryAttemptCountBeforeUpload;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final boolean useUrlEncodedStringForEventUpload;

        public Config(@NotNull String batchUrl, int i10, @NotNull String jsonContentType, @NotNull String deviceId, @Nullable String str, boolean z10, boolean z11, boolean z12, boolean z13) {
            Intrinsics.checkNotNullParameter(batchUrl, "batchUrl");
            Intrinsics.checkNotNullParameter(jsonContentType, "jsonContentType");
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            this.batchUrl = batchUrl;
            this.batchSize = i10;
            this.jsonContentType = jsonContentType;
            this.deviceId = deviceId;
            this.advertisingId = str;
            this.enableExperimentMonitoring = z10;
            this.deleteRoomDBEventsOnClientError = z11;
            this.updateRetryAttemptCountBeforeUpload = z12;
            this.useUrlEncodedStringForEventUpload = z13;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAdvertisingId() {
            return this.advertisingId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getBatchSize() {
            return this.batchSize;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getBatchUrl() {
            return this.batchUrl;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getDeleteRoomDBEventsOnClientError() {
            return this.deleteRoomDBEventsOnClientError;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getDeviceId() {
            return this.deviceId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Intrinsics.m30301c(this.batchUrl, config.batchUrl) && this.batchSize == config.batchSize && Intrinsics.m30301c(this.jsonContentType, config.jsonContentType) && Intrinsics.m30301c(this.deviceId, config.deviceId) && Intrinsics.m30301c(this.advertisingId, config.advertisingId) && this.enableExperimentMonitoring == config.enableExperimentMonitoring && this.deleteRoomDBEventsOnClientError == config.deleteRoomDBEventsOnClientError && this.updateRetryAttemptCountBeforeUpload == config.updateRetryAttemptCountBeforeUpload && this.useUrlEncodedStringForEventUpload == config.useUrlEncodedStringForEventUpload;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getEnableExperimentMonitoring() {
            return this.enableExperimentMonitoring;
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getJsonContentType() {
            return this.jsonContentType;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getUpdateRetryAttemptCountBeforeUpload() {
            return this.updateRetryAttemptCountBeforeUpload;
        }

        public int hashCode() {
            int iHashCode = ((((((this.batchUrl.hashCode() * 31) + Integer.hashCode(this.batchSize)) * 31) + this.jsonContentType.hashCode()) * 31) + this.deviceId.hashCode()) * 31;
            String str = this.advertisingId;
            return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.enableExperimentMonitoring)) * 31) + Boolean.hashCode(this.deleteRoomDBEventsOnClientError)) * 31) + Boolean.hashCode(this.updateRetryAttemptCountBeforeUpload)) * 31) + Boolean.hashCode(this.useUrlEncodedStringForEventUpload);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getUseUrlEncodedStringForEventUpload() {
            return this.useUrlEncodedStringForEventUpload;
        }

        @NotNull
        public String toString() {
            return "Config(batchUrl=" + this.batchUrl + ", batchSize=" + this.batchSize + ", jsonContentType=" + this.jsonContentType + ", deviceId=" + this.deviceId + ", advertisingId=" + this.advertisingId + ", enableExperimentMonitoring=" + this.enableExperimentMonitoring + ", deleteRoomDBEventsOnClientError=" + this.deleteRoomDBEventsOnClientError + ", updateRetryAttemptCountBeforeUpload=" + this.updateRetryAttemptCountBeforeUpload + ", useUrlEncodedStringForEventUpload=" + this.useUrlEncodedStringForEventUpload + ")";
        }
    }

    /* JADX INFO: renamed from: eh.q$c */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J(\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, m29992d2 = {"Leh/q$c;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "url", "body", "contentType", "Lmi/j;", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "counterName", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;)V", BuildConfig.FLAVOR, "value", "b", "(Ljava/lang/String;J)V", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo20928a(@NotNull String counterName);

        /* JADX INFO: renamed from: b */
        void mo20929b(@NotNull String counterName, long value);

        @Nullable
        /* JADX INFO: renamed from: c */
        Object mo20930c(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull InterfaceC4681b<? super C8075j> interfaceC4681b);
    }

    /* JADX INFO: renamed from: eh.q$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.analytics.EventUploadWorker$addEvent$1$1", m26366f = "EventUploadWorker.kt", m26367l = {115}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public final /* synthetic */ C4262q f17510A;

        /* JADX INFO: renamed from: B */
        public final /* synthetic */ boolean f17511B;

        /* JADX INFO: renamed from: t */
        public Object f17512t;

        /* JADX INFO: renamed from: u */
        public int f17513u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f17514v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ String f17515w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ String f17516x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ String f17517y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ InterfaceC11689a f17518z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, String str2, String str3, String str4, InterfaceC11689a interfaceC11689a, C4262q c4262q, boolean z10, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f17514v = str;
            this.f17515w = str2;
            this.f17516x = str3;
            this.f17517y = str4;
            this.f17518z = interfaceC11689a;
            this.f17510A = c4262q;
            this.f17511B = z10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new d(this.f17514v, this.f17515w, this.f17516x, this.f17517y, this.f17518z, this.f17510A, this.f17511B, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            AnalyticEvent analyticEvent;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f17513u;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                AnalyticEvent analyticEvent2 = new AnalyticEvent(0, this.f17514v, this.f17515w, this.f17516x, this.f17517y, null, 32, null);
                this.f17512t = analyticEvent2;
                this.f17513u = 1;
                obj = this.f17518z.mo45304d(new AnalyticEvent[]{analyticEvent2}, this);
                if (obj == objM24843e) {
                    return objM24843e;
                }
                analyticEvent = analyticEvent2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                analyticEvent = (AnalyticEvent) this.f17512t;
                C13947o.m52701b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                C6005b.m26363c(C9721q.m38948h("EventUploadJob", "Added event " + this.f17514v + " to database."));
            } else {
                C9721q.m38948h("EventUploadJob", "Failed to add event " + this.f17514v + " to database. Adding it to in-memory queue.");
                C6005b.m26361a(this.f17510A.eventsQueue.add(analyticEvent));
            }
            this.f17510A.mo20917b(this.f17511B);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: eh.q$e */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.analytics.EventUploadWorker", m26366f = "EventUploadWorker.kt", m26367l = {154, 159, 160, 167}, m26368m = "doUpload", m26369v = 1)
    public static final class e extends AbstractC6007d {

        /* JADX INFO: renamed from: B */
        public int f17520B;

        /* JADX INFO: renamed from: t */
        public Object f17521t;

        /* JADX INFO: renamed from: u */
        public Object f17522u;

        /* JADX INFO: renamed from: v */
        public boolean f17523v;

        /* JADX INFO: renamed from: w */
        public boolean f17524w;

        /* JADX INFO: renamed from: x */
        public int f17525x;

        /* JADX INFO: renamed from: y */
        public int f17526y;

        /* JADX INFO: renamed from: z */
        public /* synthetic */ Object f17527z;

        public e(InterfaceC4681b<? super e> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f17527z = obj;
            this.f17520B |= Integer.MIN_VALUE;
            return C4262q.this.m20938j(null, false, this);
        }
    }

    /* JADX INFO: renamed from: eh.q$f */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.analytics.EventUploadWorker", m26366f = "EventUploadWorker.kt", m26367l = {209, 216, 224, 229, 236, 243, 250}, m26368m = "sendUploadRequest", m26369v = 1)
    public static final class f extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public Object f17528A;

        /* JADX INFO: renamed from: B */
        public Object f17529B;

        /* JADX INFO: renamed from: C */
        public Object f17530C;

        /* JADX INFO: renamed from: D */
        public boolean f17531D;

        /* JADX INFO: renamed from: E */
        public int f17532E;

        /* JADX INFO: renamed from: F */
        public int f17533F;

        /* JADX INFO: renamed from: G */
        public int f17534G;

        /* JADX INFO: renamed from: H */
        public /* synthetic */ Object f17535H;

        /* JADX INFO: renamed from: J */
        public int f17537J;

        /* JADX INFO: renamed from: t */
        public Object f17538t;

        /* JADX INFO: renamed from: u */
        public Object f17539u;

        /* JADX INFO: renamed from: v */
        public Object f17540v;

        /* JADX INFO: renamed from: w */
        public Object f17541w;

        /* JADX INFO: renamed from: x */
        public Object f17542x;

        /* JADX INFO: renamed from: y */
        public Object f17543y;

        /* JADX INFO: renamed from: z */
        public Object f17544z;

        public f(InterfaceC4681b<? super f> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f17535H = obj;
            this.f17537J |= Integer.MIN_VALUE;
            return C4262q.this.m20941m(null, null, this);
        }
    }

    /* JADX INFO: renamed from: eh.q$g */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.analytics.EventUploadWorker$uploadEvents$1$1", m26366f = "EventUploadWorker.kt", m26367l = {143}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class g extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public final /* synthetic */ boolean f17545A;

        /* JADX INFO: renamed from: t */
        public Object f17546t;

        /* JADX INFO: renamed from: u */
        public Object f17547u;

        /* JADX INFO: renamed from: v */
        public int f17548v;

        /* JADX INFO: renamed from: w */
        public int f17549w;

        /* JADX INFO: renamed from: x */
        public int f17550x;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ InterfaceC11689a f17552z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC11689a interfaceC11689a, boolean z10, InterfaceC4681b<? super g> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f17552z = interfaceC11689a;
            this.f17545A = z10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C4262q.this.new g(this.f17552z, this.f17545A, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((g) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC7383a interfaceC7383a;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f17550x;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C4262q c4262q = C4262q.this;
                InterfaceC7383a interfaceC7383a2 = c4262q.uploadMutex;
                C4262q c4262q2 = C4262q.this;
                InterfaceC11689a interfaceC11689a = this.f17552z;
                boolean z10 = this.f17545A;
                if (InterfaceC7383a.a.m30870b(interfaceC7383a2, null, 1, null)) {
                    try {
                        this.f17546t = C6015l.m26378a(c4262q);
                        this.f17547u = interfaceC7383a2;
                        this.f17548v = 0;
                        this.f17549w = 0;
                        this.f17550x = 1;
                        if (c4262q2.m20938j(interfaceC11689a, z10, this) == objM24843e) {
                            return objM24843e;
                        }
                        interfaceC7383a = interfaceC7383a2;
                        InterfaceC7383a.a.m30871c(interfaceC7383a, null, 1, null);
                    } catch (Throwable th2) {
                        th = th2;
                        interfaceC7383a = interfaceC7383a2;
                        InterfaceC7383a.a.m30871c(interfaceC7383a, null, 1, null);
                        throw th;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC7383a = (InterfaceC7383a) this.f17547u;
                try {
                    C13947o.m52701b(obj);
                    InterfaceC7383a.a.m30871c(interfaceC7383a, null, 1, null);
                } catch (Throwable th3) {
                    th = th3;
                    InterfaceC7383a.a.m30871c(interfaceC7383a, null, 1, null);
                    throw th;
                }
            }
            return Unit.f28062a;
        }
    }

    public C4262q(@NotNull InterfaceC1021p0 eventUploadScope, @Nullable InterfaceC11689a interfaceC11689a, @NotNull c eventUploader, @NotNull Config config) {
        Intrinsics.checkNotNullParameter(eventUploadScope, "eventUploadScope");
        Intrinsics.checkNotNullParameter(eventUploader, "eventUploader");
        Intrinsics.checkNotNullParameter(config, "config");
        this.eventUploadScope = eventUploadScope;
        this.analyticEventDao = interfaceC11689a;
        this.eventUploader = eventUploader;
        this.config = config;
        this.eventsQueue = new LinkedBlockingQueue<>();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.ROOT);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Z"));
        this.localTimeFormat = simpleDateFormat;
        this.uploadMutex = C7389g.m30891b(false, 1, null);
    }

    /* JADX INFO: renamed from: i */
    public static final CharSequence m20936i(C4262q c4262q, NameValuePair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!c4262q.config.getUseUrlEncodedStringForEventUpload()) {
            return it.getName() + "=" + it.getValue();
        }
        String name = it.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String strM20943o = c4262q.m20943o(name);
        String value = it.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return strM20943o + "=" + c4262q.m20943o(value);
    }

    @Override // p104eh.InterfaceC4252l
    /* JADX INFO: renamed from: a */
    public void mo20916a(@NotNull String evt, @NotNull String ctx, @NotNull List<? extends NameValuePair> params, boolean waitForFullBatch) {
        Intrinsics.checkNotNullParameter(evt, "evt");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(params, "params");
        String str = this.localTimeFormat.format(new Date());
        String deviceId = this.config.getDeviceId();
        String str2 = ("lt=" + str + "&mdid=" + deviceId + "&idfv=" + deviceId + "&idfa=" + this.config.getAdvertisingId()) + "&" + CollectionsKt.m30042m0(params, "&", null, null, 0, null, new Function1() { // from class: eh.p
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4262q.m20936i(this.f17492a, (NameValuePair) obj);
            }
        }, 30, null);
        m20937h("evt=" + evt + "&ctx=" + ctx + "&" + str2, evt, ctx, str2, waitForFullBatch);
    }

    @Override // p104eh.InterfaceC4252l
    /* JADX INFO: renamed from: b */
    public void mo20917b(boolean waitForFullBatch) {
        InterfaceC11689a interfaceC11689a = this.analyticEventDao;
        if (interfaceC11689a == null || C0997k.m5804d(this.eventUploadScope, null, null, new g(interfaceC11689a, waitForFullBatch, null), 3, null) == null) {
            C9721q.m38945e("EventUploadJob", "Failed to upload events. Database is not available");
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m20937h(String serializedEvent, String evt, String ctx, String serializedParams, boolean waitForFullBatch) {
        InterfaceC11689a interfaceC11689a = this.analyticEventDao;
        if (interfaceC11689a == null || C0997k.m5804d(this.eventUploadScope, null, null, new d(serializedEvent, evt, ctx, serializedParams, interfaceC11689a, this, waitForFullBatch, null), 3, null) == null) {
            C9721q.m38945e("EventUploadJob", "Failed to add " + serializedEvent + ". Database is not available");
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00cd A[PHI: r2 r6 r12 r13 r14
      0x00cd: PHI (r2v8 uh.a) = (r2v3 uh.a), (r2v10 uh.a) binds: [B:27:0x00ac, B:39:0x0123] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r6v10 ??) = (r6v7 ??), (r6v21 ??) binds: [B:27:0x00ac, B:39:0x0123] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r12v6 int) = (r12v2 int), (r12v8 int) binds: [B:27:0x00ac, B:39:0x0123] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r13v5 boolean) = (r13v1 boolean), (r13v7 boolean) binds: [B:27:0x00ac, B:39:0x0123] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r14v15 java.util.List) = (r14v7 java.util.List), (r14v19 java.util.List) binds: [B:27:0x00ac, B:39:0x0123] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:35:0x0109  */
    /* JADX WARN: Code duplicated, block: B:38:0x011f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [eh.q] */
    /* JADX WARN: Type inference failed for: r6v10, types: [int] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0109 -> B:18:0x0058). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: j */
    public final java.lang.Object m20938j(p478uh.InterfaceC11689a r12, boolean r13, eu.InterfaceC4681b<? super p638kotlin.Unit> r14) {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p104eh.C4262q.m20938j(uh.a, boolean, eu.b):java.lang.Object");
    }

    /* JADX INFO: renamed from: k */
    public final List<AnalyticEvent> m20939k() {
        if (this.eventsQueue.isEmpty()) {
            return C7220p.m30215k();
        }
        ArrayList arrayList = new ArrayList();
        this.eventsQueue.drainTo(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public final String m20940l(List<AnalyticEvent> events) {
        List<AnalyticEvent> list = events;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.m20944a((AnalyticEvent) it.next()));
        }
        return C9718n.m38938c(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x050d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x050f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0512  */
    /* JADX WARN: Code duplicated, block: B:114:0x051b  */
    /* JADX WARN: Code duplicated, block: B:115:0x051e  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0407  */
    /* JADX WARN: Code duplicated, block: B:89:0x0473  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x0473 -> B:90:0x0477). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: m */
    public final java.lang.Object m20941m(p478uh.InterfaceC11689a r28, java.util.List<p504vh.AnalyticEvent> r29, eu.InterfaceC4681b<? super java.lang.Boolean> r30) {
        /*
            Method dump skipped, instruction units count: 1336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p104eh.C4262q.m20941m(uh.a, java.util.List, eu.b):java.lang.Object");
    }

    /* JADX INFO: renamed from: n */
    public final boolean m20942n(List<AnalyticEvent> events, int batchSize, boolean waitForFullBatch) {
        boolean z10 = events.size() >= batchSize || !(waitForFullBatch || events.isEmpty());
        C9721q.m38948h("EventUploadJob", "Should upload events " + z10 + ", events count " + events.size() + ", batch size " + batchSize + ", waitForFullBatch " + waitForFullBatch);
        return z10;
    }

    /* JADX INFO: renamed from: o */
    public final String m20943o(String str) {
        String strEncode = Uri.encode(str);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return strEncode;
    }
}
