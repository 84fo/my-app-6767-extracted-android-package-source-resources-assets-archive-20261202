package p505vj;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import bh.C1312u0;
import bh.C1321x0;
import bh.C1326z;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.startup.ActivitySplash;
import com.roblox.client.startup.C3054a;
import com.roblox.client.startup.StartedForEnum;
import dj.C3856b;
import dj.C3862h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p261l2.C7418b;
import p294mi.C8068c;
import p294mi.C8080o;
import p294mi.C8081p;
import p340ok.C9721q;
import p340ok.C9727w;
import p422rj.C10758r;
import p422rj.C10761u;
import p422rj.C10763w;
import p422rj.C10764x;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: vj.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b&\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010JS\u0010\u0016\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0014\u001a\u00020\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\rH\u0005¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001a\u001a\u00020\b*\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001d\u001a\u00020\b*\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001f\u0010\nJ\u001f\u0010 \u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b \u0010\nJ5\u0010!\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\rH\u0004¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0004¢\u0006\u0004\b#\u0010$J#\u0010%\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H$¢\u0006\u0004\b%\u0010&¨\u0006'"}, m29992d2 = {"Lvj/a;", "Lbh/x0;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", BuildConfig.FLAVOR, "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "bundle", "g", BuildConfig.FLAVOR, "notificationType", "c", "(Ljava/lang/String;)V", "appContext", BuildConfig.FLAVOR, "openedClient", "receivedTag", "actionTaken", "d", "(Ljava/lang/String;Landroid/content/Context;Landroid/content/Intent;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", BuildConfig.FLAVOR, "notificationRequestCode", "a", "(Landroid/content/Context;I)V", "notificationTag", "b", "(Landroid/content/Context;Ljava/lang/String;I)V", "j", "i", "h", "(Ljava/lang/String;Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;)V", "f", "(Landroid/content/Intent;)Ljava/lang/String;", "k", "(Landroid/content/Intent;Landroid/content/Context;Landroid/content/Intent;)Landroid/content/Intent;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC12111a extends C1321x0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: vj.a$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0004X\u0084T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lvj/a$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "a", "(Landroid/content/Intent;Landroid/content/Context;)V", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m46715a(@NotNull Intent intent, @Nullable Context context) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (intent.getBooleanExtra("EXTRA_STACKED_NOTIFICATION", false)) {
                C9721q.m38949i("rbx.push", "marking stacked notifications as read with last id: " + intent.getStringExtra("EXTRA_NOTIFICATION_ID"));
                C8080o.m32900a(intent.getStringExtra("EXTRA_NOTIFICATION_TYPE"), intent.getStringExtra("EXTRA_CATEGORY"), intent.getStringExtra("EXTRA_NOTIFICATION_ID"));
                return;
            }
            C9721q.m38949i("rbx.push", "marking single notification as read with id: " + intent.getStringExtra("EXTRA_NOTIFICATION_ID"));
            C8081p.m32901a(context, intent.getStringExtra("EXTRA_NOTIFICATION_ID"));
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m46707e(AbstractC12111a abstractC12111a, String str, Context context, Intent intent, boolean z10, String str2, String str3, String str4, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: firePushNotificationInteractedAnalytics");
        }
        if ((i10 & 32) != 0) {
            str3 = "base";
        }
        abstractC12111a.m46711d(str, context, intent, z10, str2, str3, (i10 & 64) != 0 ? null : str4);
    }

    /* JADX INFO: renamed from: a */
    public final void m46708a(@NotNull Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        NotificationManager notificationManager = (NotificationManager) C7418b.m30991k(context, NotificationManager.class);
        if (notificationManager != null) {
            notificationManager.cancel(i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m46709b(@NotNull Context context, @Nullable String str, int i10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        NotificationManager notificationManager = (NotificationManager) C7418b.m30991k(context, NotificationManager.class);
        if (notificationManager != null) {
            notificationManager.cancel(str, i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m46710c(@Nullable String notificationType) {
        C10761u.m42345c().m42348d(notificationType).clear();
    }

    /* JADX INFO: renamed from: d */
    public final void m46711d(@Nullable String context, @Nullable Context appContext, @NotNull Intent intent, boolean openedClient, @Nullable String notificationType, @NotNull String receivedTag, @Nullable String actionTaken) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(receivedTag, "receivedTag");
        C1312u0.m6904q(context, new C10764x().m42357a(appContext, "GcmPlatform"), notificationType, intent.getStringExtra("EXTRA_NOTIFICATION_ID"), actionTaken, C9727w.m38985a(appContext), openedClient, m46712f(intent), receivedTag, C10763w.m42355a(intent));
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final String m46712f(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        String stringExtra = intent.getStringExtra("EXTRA_NOTIFICATION_VERSION");
        if (stringExtra == null || stringExtra.length() == 0) {
            stringExtra = null;
        }
        return stringExtra == null ? "0" : stringExtra;
    }

    /* JADX INFO: renamed from: g */
    public final void m46713g(@NotNull Context context, @NotNull Intent bundle) {
        Intent intentMo15784k;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (C3862h.m19727e().m19734f()) {
            C9721q.m38948h("rbx.push", "loadTheApp: ...(logged in) launch Main.");
            Intent intentM6953i = C1326z.m6945h().m6953i(context);
            Intrinsics.checkNotNullExpressionValue(intentM6953i, "getMainActivityIntent(...)");
            intentMo15784k = mo15784k(intentM6953i, context, bundle);
            intentMo15784k.setFlags(268435456);
        } else {
            C9721q.m38948h("rbx.push", "loadTheApp: ...(not logged in) launch Splash.");
            Intent intentM15910o2 = ActivitySplash.m15910o2(context, StartedForEnum.LOADED_FROM_PUSH_NOTIFICATION);
            Intrinsics.checkNotNullExpressionValue(intentM15910o2, "buildIntent(...)");
            intentMo15784k = mo15784k(intentM15910o2, context, bundle);
            intentMo15784k.setFlags(268468224);
        }
        Bundle extras = intentMo15784k.getExtras();
        if (extras != null) {
            C10758r.m42311k().m42318G(extras);
        }
        context.startActivity(intentMo15784k);
    }

    /* JADX INFO: renamed from: h */
    public final void m46714h(@Nullable String notificationType, @Nullable Context context, @NotNull Intent intent, @Nullable String actionTaken) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        m46710c(notificationType);
        C8081p.m32901a(context, intent.getStringExtra("EXTRA_NOTIFICATION_ID"));
        m46711d("actionTaken", context, intent, true, notificationType, "base2", actionTaken);
    }

    /* JADX INFO: renamed from: i */
    public void mo15782i(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String stringExtra = intent.getStringExtra("EXTRA_NOTIFICATION_TYPE");
        C9721q.m38949i("rbx.push", "notification of type " + stringExtra + " clicked");
        m46713g(context, intent);
        m46710c(stringExtra);
        INSTANCE.m46715a(intent, context);
        m46707e(this, "clicked", context, intent, true, stringExtra, null, null, 96, null);
    }

    /* JADX INFO: renamed from: j */
    public void mo15783j(@Nullable Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        String stringExtra = intent.getStringExtra("EXTRA_NOTIFICATION_TYPE");
        C9721q.m38949i("rbx.push", "cleared notifications of type: " + stringExtra);
        m46710c(stringExtra);
        m46707e(this, "dismissed", context, intent, false, stringExtra, null, null, 96, null);
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public abstract Intent mo15784k(@NotNull Intent intent, @NotNull Context context, @NotNull Intent intent2);

    @Override // bh.C1321x0, android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @Nullable Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onReceive(context, intent);
        C3856b.m19640f().m19649k(context);
        C3054a.m16100s(context);
        C8068c.m32873e(context);
        Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra("EXTRA_INTENT_ACTION_TYPE_CODE", -1)) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            mo15783j(context, intent);
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            mo15782i(context, intent);
        }
    }
}
