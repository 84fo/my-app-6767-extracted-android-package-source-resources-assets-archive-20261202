package com.roblox.client.pushnotification.backgroundjob;

import android.content.Context;
import androidx.work.AbstractC0839c;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.datastructures.NameValuePair;
import dj.C3856b;
import dj.C3862h;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p104eh.C4258o;
import p340ok.C9721q;
import p422rj.C10758r;
import p583y5.AbstractC13121p0;
import p583y5.C13103g0;
import p583y5.EnumC13106i;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, m29992d2 = {"Lcom/roblox/client/pushnotification/backgroundjob/PushNotificationSettingsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "d", "()Landroidx/work/c$a;", BuildConfig.FLAVOR, "i", "()V", "a", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class PushNotificationSettingsWorker extends Worker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b */
    public static final Duration f12002b = Duration.ofHours(12);

    /* JADX INFO: renamed from: com.roblox.client.pushnotification.backgroundjob.PushNotificationSettingsWorker$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bR\u001c\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\n0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, m29992d2 = {"Lcom/roblox/client/pushnotification/backgroundjob/PushNotificationSettingsWorker$a;", BuildConfig.FLAVOR, "<init>", "()V", "Ly5/p0;", "workManager", BuildConfig.FLAVOR, "b", "(Ly5/p0;)V", "a", "Ljava/time/Duration;", "kotlin.jvm.PlatformType", "INTERVAL", "Ljava/time/Duration;", BuildConfig.FLAVOR, "PUSH_BACKGROUND_JOB_TAG", "Ljava/lang/String;", "PUSH_BACKGROUND_JOB_NAME", "TAG", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m15775a(@NotNull AbstractC13121p0 workManager) {
            Intrinsics.checkNotNullParameter(workManager, "workManager");
            C9721q.m38948h("rbx.push", "Cancelling background notification job.");
            workManager.mo50137b("PushNotificationSettingsBackgroundReporter");
        }

        /* JADX INFO: renamed from: b */
        public final void m15776b(@NotNull AbstractC13121p0 workManager) {
            Intrinsics.checkNotNullParameter(workManager, "workManager");
            C9721q.m38948h("rbx.push", "Scheduling periodic background notification job every " + PushNotificationSettingsWorker.f12002b + ".");
            Duration duration = PushNotificationSettingsWorker.f12002b;
            Intrinsics.checkNotNullExpressionValue(duration, "access$getINTERVAL$cp(...)");
            workManager.mo50140e("PushNotificationSettingsBackgroundReporter", EnumC13106i.UPDATE, new C13103g0.a(PushNotificationSettingsWorker.class, duration).m50163p("PushNotificationSettingsBackgroundReporterTag").m50151b());
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushNotificationSettingsWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
    }

    @Override // androidx.work.Worker
    @NotNull
    /* JADX INFO: renamed from: d */
    public AbstractC0839c.a mo4971d() {
        C9721q.m38942b("rbx.push", "Initializing dependencies.");
        C3856b.m19640f().m19649k(getApplicationContext());
        C9721q.m38942b("rbx.push", "Logging current notification settings.");
        m15774i();
        AbstractC0839c.a aVarM5060d = AbstractC0839c.a.m5060d();
        Intrinsics.checkNotNullExpressionValue(aVarM5060d, "success(...)");
        return aVarM5060d;
    }

    /* JADX INFO: renamed from: i */
    public final void m15774i() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new NameValuePair("recipient_user_id", String.valueOf(C3862h.m19727e().m19735g())));
        arrayList.add(new NameValuePair("platformType", "AndroidNative"));
        arrayList.add(new NameValuePair("context", "backgroundTask"));
        List<NameValuePair> listM42312l = C10758r.m42312l();
        Intrinsics.checkNotNullExpressionValue(listM42312l, "getNotificationSettings(...)");
        arrayList.addAll(listM42312l);
        C4258o.m20920c("androidNotificationsSettings", "backgroundTask", arrayList, false);
    }
}
