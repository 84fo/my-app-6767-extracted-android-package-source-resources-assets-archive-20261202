package com.roblox.client.pushnotification.ossettingsreporting;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.work.AbstractC0839c;
import androidx.work.C0838b;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import cl.C1667b;
import cl.C1672g;
import com.github.luben.zstd.BuildConfig;
import com.roblox.platform.http.interfaces.NotificationAckInterface;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import mv.AbstractC8403i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p200ik.C6590r2;
import p250kl.PushReceiveAckPostBody;
import p340ok.C9721q;
import p445sw.C11146m;
import p575xu.InterfaceC12978l;
import p583y5.AbstractC13121p0;
import p583y5.C13096d;
import p583y5.C13140z;
import p583y5.EnumC13108j;
import p583y5.EnumC13136x;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7207i0;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.C7214m;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7275u;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0003\u0011\r\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m29992d2 = {"Lcom/roblox/client/pushnotification/ossettingsreporting/NotificationPushAckWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "doWork", "(Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "e", "b", "(Ljava/lang/Throwable;)Landroidx/work/c$a;", "a", "Landroidx/work/WorkerParameters;", "NotificationPushAckParams", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class NotificationPushAckWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final WorkerParameters workerParams;

    @Keep
    @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0013\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u0004\u0018\u00010\u00048FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b\u000b\u0010\f*\u0004\b\t\u0010\nR#\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e8FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011*\u0004\b\u000f\u0010\nR#\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e8FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b\u0014\u0010\u0011*\u0004\b\u0013\u0010\nR#\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e8FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b\u0017\u0010\u0011*\u0004\b\u0016\u0010\nR\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00048FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b\u001a\u0010\f*\u0004\b\u0019\u0010\nR\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u00048FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b\u001d\u0010\f*\u0004\b\u001c\u0010\nR\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u00048FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b \u0010\f*\u0004\b\u001f\u0010\nR\u0013\u0010!\u001a\u0004\u0018\u00010\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0013\u0010%\u001a\u0004\u0018\u00010\"8F¢\u0006\u0006\u001a\u0004\b&\u0010$R\u0013\u0010'\u001a\u0004\u0018\u00010(8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0013\u0010+\u001a\u0004\u0018\u00010(8F¢\u0006\u0006\u001a\u0004\b,\u0010*¨\u0006-"}, m29992d2 = {"Lcom/roblox/client/pushnotification/ossettingsreporting/NotificationPushAckWorker$NotificationPushAckParams;", BuildConfig.FLAVOR, "data", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "<init>", "(Ljava/util/Map;)V", "delegate", "deviceId", "getDeviceId$delegate", "(Lcom/roblox/client/pushnotification/ossettingsreporting/NotificationPushAckWorker$NotificationPushAckParams;)Ljava/lang/Object;", "getDeviceId", "()Ljava/lang/String;", "channelNames", BuildConfig.FLAVOR, "getChannelNames$delegate", "getChannelNames", "()[Ljava/lang/String;", "channelEnabledValues", "getChannelEnabledValues$delegate", "getChannelEnabledValues", "changedChannels", "getChangedChannels$delegate", "getChangedChannels", "notificationId", "getNotificationId$delegate", "getNotificationId", "metadata", "getMetadata$delegate", "getMetadata", "notificationType", "getNotificationType$delegate", "getNotificationType", "userId", BuildConfig.FLAVOR, "getUserId", "()Ljava/lang/Long;", "receivedTime", "getReceivedTime", "priority", BuildConfig.FLAVOR, "getPriority", "()Ljava/lang/Integer;", "originalPriority", "getOriginalPriority", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class NotificationPushAckParams {
        static final /* synthetic */ InterfaceC12978l<Object>[] $$delegatedProperties = {C7252d0.m30328g(new C7275u(NotificationPushAckParams.class, "deviceId", "getDeviceId()Ljava/lang/String;", 0)), C7252d0.m30328g(new C7275u(NotificationPushAckParams.class, "channelNames", "getChannelNames()[Ljava/lang/String;", 0)), C7252d0.m30328g(new C7275u(NotificationPushAckParams.class, "channelEnabledValues", "getChannelEnabledValues()[Ljava/lang/String;", 0)), C7252d0.m30328g(new C7275u(NotificationPushAckParams.class, "changedChannels", "getChangedChannels()[Ljava/lang/String;", 0)), C7252d0.m30328g(new C7275u(NotificationPushAckParams.class, "notificationId", "getNotificationId()Ljava/lang/String;", 0)), C7252d0.m30328g(new C7275u(NotificationPushAckParams.class, "metadata", "getMetadata()Ljava/lang/String;", 0)), C7252d0.m30328g(new C7275u(NotificationPushAckParams.class, "notificationType", "getNotificationType()Ljava/lang/String;", 0))};

        @NotNull
        private final Map<String, Object> delegate;

        public NotificationPushAckParams(@NotNull Map<String, ? extends Object> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.delegate = C7207i0.m30105b(data, new Function1() { // from class: com.roblox.client.pushnotification.ossettingsreporting.a
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NotificationPushAckWorker.NotificationPushAckParams.delegate$lambda$0((String) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object delegate$lambda$0(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return null;
        }

        @Nullable
        public final String[] getChangedChannels() {
            return (String[]) C7207i0.m30104a(this.delegate, $$delegatedProperties[3].getName());
        }

        @Nullable
        public final String[] getChannelEnabledValues() {
            return (String[]) C7207i0.m30104a(this.delegate, $$delegatedProperties[2].getName());
        }

        @Nullable
        public final String[] getChannelNames() {
            return (String[]) C7207i0.m30104a(this.delegate, $$delegatedProperties[1].getName());
        }

        @Nullable
        public final String getDeviceId() {
            return (String) C7207i0.m30104a(this.delegate, $$delegatedProperties[0].getName());
        }

        @Nullable
        public final String getMetadata() {
            return (String) C7207i0.m30104a(this.delegate, $$delegatedProperties[5].getName());
        }

        @Nullable
        public final String getNotificationId() {
            return (String) C7207i0.m30104a(this.delegate, $$delegatedProperties[4].getName());
        }

        @Nullable
        public final String getNotificationType() {
            return (String) C7207i0.m30104a(this.delegate, $$delegatedProperties[6].getName());
        }

        @Nullable
        public final Integer getOriginalPriority() {
            Object obj = this.delegate.get("originalPriority");
            Number number = obj instanceof Number ? (Number) obj : null;
            if (number != null) {
                return Integer.valueOf(number.intValue());
            }
            return null;
        }

        @Nullable
        public final Integer getPriority() {
            Object obj = this.delegate.get("priority");
            Number number = obj instanceof Number ? (Number) obj : null;
            if (number != null) {
                return Integer.valueOf(number.intValue());
            }
            return null;
        }

        @Nullable
        public final Long getReceivedTime() {
            Object obj = this.delegate.get("receivedTime");
            Number number = obj instanceof Number ? (Number) obj : null;
            if (number != null) {
                return Long.valueOf(number.longValue());
            }
            return null;
        }

        @Nullable
        public final Long getUserId() {
            Object obj = this.delegate.get("userId");
            Number number = obj instanceof Number ? (Number) obj : null;
            if (number != null) {
                return Long.valueOf(number.longValue());
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.pushnotification.ossettingsreporting.NotificationPushAckWorker$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m29992d2 = {"Lcom/roblox/client/pushnotification/ossettingsreporting/NotificationPushAckWorker$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "appContext", "Lcom/roblox/client/pushnotification/ossettingsreporting/NotificationPushAckWorker$b$b;", "input", BuildConfig.FLAVOR, "b", "(Landroid/content/Context;Lcom/roblox/client/pushnotification/ossettingsreporting/NotificationPushAckWorker$b$b;)V", "Lcom/roblox/client/pushnotification/ossettingsreporting/NotificationPushAckWorker$b$a;", "a", "(Landroid/content/Context;Lcom/roblox/client/pushnotification/ossettingsreporting/NotificationPushAckWorker$b$a;)V", BuildConfig.FLAVOR, "MAX_RETRY_COUNT", "I", BuildConfig.FLAVOR, "SETTINGS_CHANGE_WORK_NAME", "Ljava/lang/String;", "ACK_CALL_WORK_NAME", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m15809a(@NotNull Context appContext, @NotNull AbstractC3015b.NotificationAckInput input) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(input, "input");
            C9721q.m38948h("NotificationOSSettingChangeReportingWorker", "Scheduling Push Ack Work");
            C13140z c13140zM50151b = new C13140z.a(NotificationPushAckWorker.class).m50158k(new C13096d.a().m50088b(EnumC13136x.CONNECTED).m50087a()).m50162o(input.m15811a()).m50151b();
            AbstractC13121p0.Companion companion = AbstractC13121p0.INSTANCE;
            Context applicationContext = appContext.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            companion.m50143a(applicationContext).m50142g("NotificationPushAckWorkUniqueWork", EnumC13108j.APPEND_OR_REPLACE, c13140zM50151b);
        }

        /* JADX INFO: renamed from: b */
        public final void m15810b(@NotNull Context appContext, @NotNull AbstractC3015b.SettingChangeInput input) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(input, "input");
            C9721q.m38948h("NotificationOSSettingChangeReportingWorker", "Scheduling OS Notification Setting Change Reporting Work");
            C13140z c13140zM50151b = new C13140z.a(NotificationPushAckWorker.class).m50158k(new C13096d.a().m50088b(EnumC13136x.CONNECTED).m50087a()).m50162o(input.m15812a()).m50151b();
            AbstractC13121p0.Companion companion = AbstractC13121p0.INSTANCE;
            Context applicationContext = appContext.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            companion.m50143a(applicationContext).m50142g("NotificationOSSettingChangeReportingWorkerUniqueWork", EnumC13108j.REPLACE, c13140zM50151b);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.pushnotification.ossettingsreporting.NotificationPushAckWorker$b */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m29992d2 = {"Lcom/roblox/client/pushnotification/ossettingsreporting/NotificationPushAckWorker$b;", BuildConfig.FLAVOR, "<init>", "()V", "b", "a", "Lcom/roblox/client/pushnotification/ossettingsreporting/NotificationPushAckWorker$b$a;", "Lcom/roblox/client/pushnotification/ossettingsreporting/NotificationPushAckWorker$b$b;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class AbstractC3015b {

        /* JADX INFO: renamed from: com.roblox.client.pushnotification.ossettingsreporting.NotificationPushAckWorker$b$a, reason: from toString */
        @Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u0012R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0014R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b*\u0010\u0014¨\u0006+"}, m29992d2 = {"Lcom/roblox/client/pushnotification/ossettingsreporting/NotificationPushAckWorker$b$a;", "Lcom/roblox/client/pushnotification/ossettingsreporting/NotificationPushAckWorker$b;", BuildConfig.FLAVOR, "deviceId", BuildConfig.FLAVOR, "receivedTime", "notificationId", "metadataString", "notificationType", BuildConfig.FLAVOR, "priority", "originalPriority", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "Landroidx/work/b;", "a", "()Landroidx/work/b;", "toString", "()Ljava/lang/String;", "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDeviceId", "b", "J", "getReceivedTime", "()J", "c", "getNotificationId", "d", "getMetadataString", "e", "getNotificationType", "f", "I", "getPriority", "g", "getOriginalPriority", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class NotificationAckInput extends AbstractC3015b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String deviceId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final long receivedTime;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            public final String notificationId;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            @Nullable
            public final String metadataString;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            @Nullable
            public final String notificationType;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            public final int priority;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            public final int originalPriority;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NotificationAckInput(@NotNull String deviceId, long j10, @NotNull String notificationId, @Nullable String str, @Nullable String str2, int i10, int i11) {
                super(null);
                Intrinsics.checkNotNullParameter(deviceId, "deviceId");
                Intrinsics.checkNotNullParameter(notificationId, "notificationId");
                this.deviceId = deviceId;
                this.receivedTime = j10;
                this.notificationId = notificationId;
                this.metadataString = str;
                this.notificationType = str2;
                this.priority = i10;
                this.originalPriority = i11;
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public C0838b m15811a() {
                Pair[] pairArr = {C13951s.m52708a("deviceId", this.deviceId), C13951s.m52708a("receivedTime", Long.valueOf(this.receivedTime)), C13951s.m52708a("notificationId", this.notificationId), C13951s.m52708a("metadata", this.metadataString), C13951s.m52708a("notificationType", this.notificationType), C13951s.m52708a("priority", Integer.valueOf(this.priority)), C13951s.m52708a("originalPriority", Integer.valueOf(this.originalPriority))};
                C0838b.a aVar = new C0838b.a();
                for (int i10 = 0; i10 < 7; i10++) {
                    Pair pair = pairArr[i10];
                    aVar.m5041b((String) pair.m30000c(), pair.m30001d());
                }
                return aVar.m5040a();
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NotificationAckInput)) {
                    return false;
                }
                NotificationAckInput notificationAckInput = (NotificationAckInput) other;
                return Intrinsics.m30301c(this.deviceId, notificationAckInput.deviceId) && this.receivedTime == notificationAckInput.receivedTime && Intrinsics.m30301c(this.notificationId, notificationAckInput.notificationId) && Intrinsics.m30301c(this.metadataString, notificationAckInput.metadataString) && Intrinsics.m30301c(this.notificationType, notificationAckInput.notificationType) && this.priority == notificationAckInput.priority && this.originalPriority == notificationAckInput.originalPriority;
            }

            public int hashCode() {
                int iHashCode = ((((this.deviceId.hashCode() * 31) + Long.hashCode(this.receivedTime)) * 31) + this.notificationId.hashCode()) * 31;
                String str = this.metadataString;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.notificationType;
                return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.priority)) * 31) + Integer.hashCode(this.originalPriority);
            }

            @NotNull
            public String toString() {
                return "NotificationAckInput(deviceId=" + this.deviceId + ", receivedTime=" + this.receivedTime + ", notificationId=" + this.notificationId + ", metadataString=" + this.metadataString + ", notificationType=" + this.notificationType + ", priority=" + this.priority + ", originalPriority=" + this.originalPriority + ")";
            }
        }

        /* JADX INFO: renamed from: com.roblox.client.pushnotification.ossettingsreporting.NotificationPushAckWorker$b$b, reason: from toString */
        @Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, m29992d2 = {"Lcom/roblox/client/pushnotification/ossettingsreporting/NotificationPushAckWorker$b$b;", "Lcom/roblox/client/pushnotification/ossettingsreporting/NotificationPushAckWorker$b;", BuildConfig.FLAVOR, "deviceId", BuildConfig.FLAVOR, "userId", BuildConfig.FLAVOR, "channels", BuildConfig.FLAVOR, "changedChannels", "<init>", "(Ljava/lang/String;JLjava/util/Map;Ljava/util/List;)V", "Landroidx/work/b;", "a", "()Landroidx/work/b;", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDeviceId", "b", "J", "getUserId", "()J", "c", "Ljava/util/Map;", "getChannels", "()Ljava/util/Map;", "d", "Ljava/util/List;", "getChangedChannels", "()Ljava/util/List;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class SettingChangeInput extends AbstractC3015b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String deviceId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final long userId;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            public final Map<String, String> channels;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            @NotNull
            public final List<String> changedChannels;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SettingChangeInput(@NotNull String deviceId, long j10, @NotNull Map<String, String> channels, @NotNull List<String> changedChannels) {
                super(null);
                Intrinsics.checkNotNullParameter(deviceId, "deviceId");
                Intrinsics.checkNotNullParameter(channels, "channels");
                Intrinsics.checkNotNullParameter(changedChannels, "changedChannels");
                this.deviceId = deviceId;
                this.userId = j10;
                this.channels = channels;
                this.changedChannels = changedChannels;
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public C0838b m15812a() {
                Pair[] pairArr = {C13951s.m52708a("deviceId", this.deviceId), C13951s.m52708a("userId", Long.valueOf(this.userId)), C13951s.m52708a("channelNames", this.channels.keySet().toArray(new String[0])), C13951s.m52708a("channelEnabledValues", this.channels.values().toArray(new String[0])), C13951s.m52708a("changedChannels", this.changedChannels.toArray(new String[0]))};
                C0838b.a aVar = new C0838b.a();
                for (int i10 = 0; i10 < 5; i10++) {
                    Pair pair = pairArr[i10];
                    aVar.m5041b((String) pair.m30000c(), pair.m30001d());
                }
                return aVar.m5040a();
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SettingChangeInput)) {
                    return false;
                }
                SettingChangeInput settingChangeInput = (SettingChangeInput) other;
                return Intrinsics.m30301c(this.deviceId, settingChangeInput.deviceId) && this.userId == settingChangeInput.userId && Intrinsics.m30301c(this.channels, settingChangeInput.channels) && Intrinsics.m30301c(this.changedChannels, settingChangeInput.changedChannels);
            }

            public int hashCode() {
                return (((((this.deviceId.hashCode() * 31) + Long.hashCode(this.userId)) * 31) + this.channels.hashCode()) * 31) + this.changedChannels.hashCode();
            }

            @NotNull
            public String toString() {
                return "SettingChangeInput(deviceId=" + this.deviceId + ", userId=" + this.userId + ", channels=" + this.channels + ", changedChannels=" + this.changedChannels + ")";
            }
        }

        public /* synthetic */ AbstractC3015b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC3015b() {
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.pushnotification.ossettingsreporting.NotificationPushAckWorker$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.ossettingsreporting.NotificationPushAckWorker", m26366f = "NotificationPushAckWorker.kt", m26367l = {74}, m26368m = "doWork", m26369v = 1)
    public static final class C3016c extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public /* synthetic */ Object f12083A;

        /* JADX INFO: renamed from: C */
        public int f12085C;

        /* JADX INFO: renamed from: t */
        public Object f12086t;

        /* JADX INFO: renamed from: u */
        public Object f12087u;

        /* JADX INFO: renamed from: v */
        public Object f12088v;

        /* JADX INFO: renamed from: w */
        public Object f12089w;

        /* JADX INFO: renamed from: x */
        public Object f12090x;

        /* JADX INFO: renamed from: y */
        public int f12091y;

        /* JADX INFO: renamed from: z */
        public int f12092z;

        public C3016c(InterfaceC4681b<? super C3016c> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12083A = obj;
            this.f12085C |= Integer.MIN_VALUE;
            return NotificationPushAckWorker.this.doWork(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationPushAckWorker(@NotNull Context appContext, @NotNull WorkerParameters workerParams) {
        super(appContext, workerParams);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        this.workerParams = workerParams;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC0839c.a m15807b(Throwable e10) {
        if (!(e10 instanceof C11146m)) {
            if (e10 instanceof IOException) {
                AbstractC0839c.a aVarM5059c = AbstractC0839c.a.m5059c();
                Intrinsics.checkNotNullExpressionValue(aVarM5059c, "retry(...)");
                return aVarM5059c;
            }
            AbstractC0839c.a aVarM5057a = AbstractC0839c.a.m5057a();
            Intrinsics.checkNotNullExpressionValue(aVarM5057a, "failure(...)");
            return aVarM5057a;
        }
        int iM43857a = ((C11146m) e10).m43857a();
        if ((500 > iM43857a || iM43857a >= 600) && iM43857a != 429) {
            AbstractC0839c.a aVarM5057a2 = AbstractC0839c.a.m5057a();
            Intrinsics.checkNotNull(aVarM5057a2);
            return aVarM5057a2;
        }
        AbstractC0839c.a aVarM5059c2 = AbstractC0839c.a.m5059c();
        Intrinsics.checkNotNull(aVarM5059c2);
        return aVarM5059c2;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // androidx.work.CoroutineWorker
    @Nullable
    public Object doWork(@NotNull InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) {
        C3016c c3016c;
        Object objM52691b;
        String str;
        Map mapM30128u;
        if (interfaceC4681b instanceof C3016c) {
            c3016c = (C3016c) interfaceC4681b;
            int i10 = c3016c.f12085C;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3016c.f12085C = i10 - Integer.MIN_VALUE;
            } else {
                c3016c = new C3016c(interfaceC4681b);
            }
        } else {
            c3016c = new C3016c(interfaceC4681b);
        }
        Object objPushReceiveAck = c3016c.f12083A;
        Object objM24843e = C5447c.m24843e();
        int i11 = c3016c.f12085C;
        try {
            if (i11 == 0) {
                C13947o.m52701b(objPushReceiveAck);
                if (this.workerParams.m4979g() > 5) {
                    AbstractC0839c.a aVarM5057a = AbstractC0839c.a.m5057a();
                    Intrinsics.checkNotNullExpressionValue(aVarM5057a, "failure(...)");
                    return aVarM5057a;
                }
                NotificationPushAckParams notificationPushAckParams = new NotificationPushAckParams(this.workerParams.m4976d().m5034e());
                String deviceId = notificationPushAckParams.getDeviceId();
                if (deviceId == null) {
                    C9721q.m38945e("NotificationOSSettingChangeReportingWorker", "Device ID is missing in input data");
                    AbstractC0839c.a aVarM5057a2 = AbstractC0839c.a.m5057a();
                    Intrinsics.checkNotNullExpressionValue(aVarM5057a2, "failure(...)");
                    return aVarM5057a2;
                }
                Long userId = notificationPushAckParams.getUserId();
                long jLongValue = userId != null ? userId.longValue() : -1L;
                String[] channelEnabledValues = notificationPushAckParams.getChannelEnabledValues();
                if (channelEnabledValues == null) {
                    mapM30128u = null;
                } else {
                    String[] channelNames = notificationPushAckParams.getChannelNames();
                    List listM30194n0 = channelNames != null ? C7214m.m30194n0(channelNames, channelEnabledValues) : null;
                    if (listM30194n0 != null) {
                        mapM30128u = C7211k0.m30128u(listM30194n0);
                    } else {
                        mapM30128u = null;
                    }
                }
                String[] changedChannels = notificationPushAckParams.getChangedChannels();
                PushReceiveAckPostBody pushReceiveAckPostBody = new PushReceiveAckPostBody(notificationPushAckParams.getNotificationId(), notificationPushAckParams.getMetadata(), notificationPushAckParams.getReceivedTime(), deviceId, "AndroidNative", jLongValue, notificationPushAckParams.getNotificationType(), notificationPushAckParams.getPriority(), notificationPushAckParams.getOriginalPriority(), mapM30128u, changedChannels != null ? C7214m.m30190j0(changedChannels) : null);
                C6590r2.m27949b(getApplicationContext());
                C1667b c1667bM9084c = C1672g.m9084c();
                NotificationAckInterface notificationAckInterfaceMo9078e = C1672g.m9085d().mo9078e(c1667bM9084c);
                C13946n.Companion companion = C13946n.INSTANCE;
                c3016c.f12086t = C6015l.m26378a(notificationPushAckParams);
                c3016c.f12087u = C6015l.m26378a(notificationAckInterfaceMo9078e);
                c3016c.f12088v = C6015l.m26378a(notificationPushAckParams);
                c3016c.f12089w = C6015l.m26378a(c1667bM9084c);
                c3016c.f12090x = C6015l.m26378a(pushReceiveAckPostBody);
                c3016c.f12091y = 0;
                c3016c.f12092z = 0;
                c3016c.f12085C = 1;
                objPushReceiveAck = notificationAckInterfaceMo9078e.pushReceiveAck(pushReceiveAckPostBody, c3016c);
                if (objPushReceiveAck == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(objPushReceiveAck);
            }
            objM52691b = C13946n.m52691b((AbstractC8403i0) objPushReceiveAck);
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        Throwable thM52694e = C13946n.m52694e(objM52691b);
        if (thM52694e != null) {
            if (thM52694e instanceof C11146m) {
                C11146m c11146m = (C11146m) thM52694e;
                str = "HTTP " + c11146m.m43857a() + ": " + c11146m.m43858c();
            } else if (thM52694e instanceof IOException) {
                str = "Network error: " + thM52694e.getMessage();
            } else {
                str = "Unexpected error: " + thM52694e.getMessage();
            }
            C9721q.m38946f("NotificationOSSettingChangeReportingWorker", str, thM52694e);
        }
        Throwable thM52694e2 = C13946n.m52694e(objM52691b);
        if (thM52694e2 != null) {
            return m15807b(thM52694e2);
        }
        AbstractC0839c.a aVarM5060d = AbstractC0839c.a.m5060d();
        Intrinsics.checkNotNullExpressionValue(aVarM5060d, "success(...)");
        return aVarM5060d;
    }
}
