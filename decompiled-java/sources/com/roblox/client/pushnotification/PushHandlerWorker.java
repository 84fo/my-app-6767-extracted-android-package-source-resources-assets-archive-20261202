package com.roblox.client.pushnotification;

import android.content.Context;
import android.os.Build;
import androidx.work.AbstractC0839c;
import androidx.work.C0838b;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import bh.C1250b1;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.google.firebase.messaging.C2879n0;
import com.roblox.client.ossearch.OSSearchIndexSyncWorker;
import com.roblox.client.pushnotification.ossettingsreporting.NotificationPushAckWorker;
import com.roblox.client.startup.C3054a;
import dj.C3856b;
import eu.InterfaceC4681b;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p235k2.C6959n;
import p340ok.C9707d0;
import p340ok.C9721q;
import p422rj.C10740a0;
import p422rj.C10758r;
import p534wj.C12598a;
import p583y5.AbstractC13121p0;
import p583y5.C13140z;
import p583y5.EnumC13101f0;
import p583y5.EnumC13108j;
import p594yi.C13274b;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7209j0;
import p638kotlin.jvm.internal.C7256f0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R(\u0010\u001d\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0012\u0010\u001f\u0012\u0004\b$\u0010\u0011\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006&"}, m29992d2 = {"Lcom/roblox/client/pushnotification/PushHandlerWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "doWork", "(Leu/b;)Ljava/lang/Object;", "Landroidx/work/b;", "notifData", BuildConfig.FLAVOR, "e", "(Landroidx/work/b;)V", "d", "()V", "c", "a", "Landroidx/work/WorkerParameters;", "Lwj/a;", "b", "Lwj/a;", "getNotificationOperator", "()Lwj/a;", "setNotificationOperator", "(Lwj/a;)V", "getNotificationOperator$annotations", "notificationOperator", "Lrj/a0;", "Lrj/a0;", "getLegacyNotificationOperator", "()Lrj/a0;", "setLegacyNotificationOperator", "(Lrj/a0;)V", "getLegacyNotificationOperator$annotations", "legacyNotificationOperator", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class PushHandlerWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final WorkerParameters parameters;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public C12598a notificationOperator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public C10740a0 legacyNotificationOperator;

    /* JADX INFO: renamed from: com.roblox.client.pushnotification.PushHandlerWorker$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\r¨\u0006\u0011"}, m29992d2 = {"Lcom/roblox/client/pushnotification/PushHandlerWorker$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "appContext", "Lcom/google/firebase/messaging/n0;", "remoteMessage", BuildConfig.FLAVOR, "a", "(Landroid/content/Context;Lcom/google/firebase/messaging/n0;)V", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", "KEY_PRIORITY", "KEY_ORIGINAL_PRIORITY", "PUSH_HANDLER_WORK_NAME", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m15769a(@NotNull Context appContext, @NotNull C2879n0 remoteMessage) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
            C13140z.a aVar = new C13140z.a(PushHandlerWorker.class);
            C7256f0 c7256f0 = new C7256f0(3);
            c7256f0.m30354a(C13951s.m52708a("priority", Integer.valueOf(remoteMessage.m15000D3())));
            c7256f0.m30354a(C13951s.m52708a("originalPriority", Integer.valueOf(remoteMessage.m14999C3())));
            Map<String, String> mapM14997A3 = remoteMessage.m14997A3();
            Intrinsics.checkNotNullExpressionValue(mapM14997A3, "getData(...)");
            ArrayList arrayList = new ArrayList(mapM14997A3.size());
            for (Map.Entry<String, String> entry : mapM14997A3.entrySet()) {
                arrayList.add(C13951s.m52708a(entry.getKey(), entry.getValue()));
            }
            c7256f0.m30355b(arrayList.toArray(new Pair[0]));
            Pair[] pairArr = (Pair[]) c7256f0.m30357d(new Pair[c7256f0.m30356c()]);
            C0838b.a aVar2 = new C0838b.a();
            for (Pair pair : pairArr) {
                aVar2.m5041b((String) pair.m30000c(), pair.m30001d());
            }
            C13140z.a aVarM50162o = aVar.m50162o(aVar2.m5040a());
            if (Build.VERSION.SDK_INT >= 31 && remoteMessage.m15000D3() == 1) {
                aVarM50162o.m50159l(EnumC13101f0.RUN_AS_NON_EXPEDITED_WORK_REQUEST);
            }
            C13140z c13140zM50151b = aVarM50162o.m50151b();
            AbstractC13121p0.Companion companion = AbstractC13121p0.INSTANCE;
            Context applicationContext = appContext.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            companion.m50143a(applicationContext).m50142g("PushHandlerWorkUniqueWork", EnumC13108j.APPEND_OR_REPLACE, c13140zM50151b);
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushHandlerWorker(@NotNull Context appContext, @NotNull WorkerParameters parameters) {
        super(appContext, parameters);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.parameters = parameters;
        this.notificationOperator = new C12598a();
        this.legacyNotificationOperator = new C10740a0();
    }

    /* JADX INFO: renamed from: b */
    public static final void m15765b(@NotNull Context context, @NotNull C2879n0 c2879n0) {
        INSTANCE.m15769a(context, c2879n0);
    }

    /* JADX INFO: renamed from: c */
    public final void m15766c() {
        C0838b c0838bM4976d = this.parameters.m4976d();
        Intrinsics.checkNotNullExpressionValue(c0838bM4976d, "getInputData(...)");
        int iM5033d = c0838bM4976d.m5033d("priority", 0);
        int iM5033d2 = c0838bM4976d.m5033d("originalPriority", 0);
        String strM5036g = c0838bM4976d.m5036g("notificationId");
        if (strM5036g != null) {
            C9707d0 c9707d0 = new C9707d0();
            String strM5036g2 = c0838bM4976d.m5036g("ack-metadata");
            String strM5036g3 = c0838bM4976d.m5036g("notificationType");
            NotificationPushAckWorker.Companion companion = NotificationPushAckWorker.INSTANCE;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            String mDeviceId = C1250b1.f5125t;
            Intrinsics.checkNotNullExpressionValue(mDeviceId, "mDeviceId");
            companion.m15809a(applicationContext, new NotificationPushAckWorker.AbstractC3015b.NotificationAckInput(mDeviceId, c9707d0.mo38907a(), strM5036g, strM5036g2, strM5036g3, iM5033d, iM5033d2));
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m15767d() {
        m15766c();
        if (C1336h.m7066a().mo7160N1()) {
            C10758r.m42304E(getApplicationContext());
        }
    }

    @Override // androidx.work.CoroutineWorker
    @Nullable
    public Object doWork(@NotNull InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) {
        Object objM52691b;
        AbstractC0839c.a aVarM5057a;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            C3856b.m19640f().m19649k(getApplicationContext());
            C3054a.m16100s(getApplicationContext());
            C0838b c0838bM4976d = this.parameters.m4976d();
            Intrinsics.checkNotNullExpressionValue(c0838bM4976d, "getInputData(...)");
            String strM5036g = c0838bM4976d.m5036g("version");
            C9721q.m38948h("MessageReceivedWorker", "NotificationVersion: " + strM5036g);
            C13274b.m50707f().m50725u(getApplicationContext());
            m15768e(c0838bM4976d);
            m15767d();
            if (C6959n.m29302g(getApplicationContext()).m29305a()) {
                if (strM5036g != null) {
                    Map<String, Object> mapM5034e = c0838bM4976d.m5034e();
                    LinkedHashMap linkedHashMap = new LinkedHashMap(C7209j0.m30112f(mapM5034e.size()));
                    for (Object obj : mapM5034e.entrySet()) {
                        Object key = ((Map.Entry) obj).getKey();
                        Object value = ((Map.Entry) obj).getValue();
                        linkedHashMap.put(key, value != null ? value.toString() : null);
                    }
                    this.notificationOperator.m48217d(getApplicationContext(), linkedHashMap);
                } else {
                    String strM5036g2 = c0838bM4976d.m5036g("message");
                    C9721q.m38948h("MessageReceivedWorker", "Message: " + strM5036g2);
                    this.legacyNotificationOperator.m42222g(getApplicationContext(), strM5036g2);
                }
            }
            objM52691b = C13946n.m52691b(Unit.f28062a);
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        Throwable thM52694e = C13946n.m52694e(objM52691b);
        if (thM52694e == null) {
            C9721q.m38948h("MessageReceivedWorker", "PushHandlerWorker completed successfully.");
            aVarM5057a = AbstractC0839c.a.m5060d();
        } else {
            C9721q.m38946f("MessageReceivedWorker", "PushHandlerWorker failed with error: " + thM52694e.getMessage(), thM52694e);
            aVarM5057a = AbstractC0839c.a.m5057a();
        }
        Intrinsics.checkNotNullExpressionValue(aVarM5057a, "fold(...)");
        return aVarM5057a;
    }

    /* JADX INFO: renamed from: e */
    public final void m15768e(C0838b notifData) {
        if (Intrinsics.m30301c(notifData.m5036g("notificationType"), "Heartbeat")) {
            OSSearchIndexSyncWorker.Companion companion = OSSearchIndexSyncWorker.INSTANCE;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            companion.m15636c(applicationContext);
        }
    }
}
