package com.roblox.client.pushnotification.actions;

import android.content.Context;
import android.content.Intent;
import bh.C1312u0;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p235k2.C6959n;
import p340ok.C9727w;
import p422rj.C10763w;
import p422rj.C10764x;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import sj.C10997b;

/* JADX INFO: renamed from: com.roblox.client.pushnotification.actions.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"Lcom/roblox/client/pushnotification/actions/a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", BuildConfig.FLAVOR, "openedClient", BuildConfig.FLAVOR, "a", "(Landroid/content/Context;Landroid/content/Intent;Z)V", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3003a {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C3003a f12000a = new C3003a();

    /* JADX INFO: renamed from: a */
    public static final void m15772a(@NotNull Context context, @NotNull Intent intent, boolean openedClient) {
        Context context2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String stringExtra = intent.getStringExtra("extra-notification-tag");
        if (stringExtra == null) {
            return;
        }
        int intExtra = intent.getIntExtra("extra-notification-request-code", -1);
        C6959n c6959nM29302g = C6959n.m29302g(context);
        Intrinsics.checkNotNullExpressionValue(c6959nM29302g, "from(...)");
        c6959nM29302g.m29307c(stringExtra, intExtra);
        String stringExtra2 = intent.getStringExtra("extra-notification-group-id");
        if (stringExtra2 != null && stringExtra2.length() != 0) {
            C10997b.m43313b(context, stringExtra2, stringExtra, intExtra, c6959nM29302g);
        }
        String stringExtra3 = intent.getStringExtra("EXTRA_NOTIFICATION_ID");
        String str = stringExtra3 == null ? BuildConfig.FLAVOR : stringExtra3;
        String stringExtra4 = intent.getStringExtra("extra-action-id");
        String stringExtra5 = intent.getStringExtra("extra-action-url");
        String str2 = (stringExtra5 == null || stringExtra5.length() <= 0) ? null : stringExtra5;
        if (stringExtra4 == null || str2 == null) {
            context2 = context;
        } else {
            String stringExtra6 = intent.getStringExtra("extra-action-body");
            context2 = context;
            NotificationActionEndpointWorker.INSTANCE.m15771a(context2, stringExtra4, str, str2, stringExtra6 == null ? BuildConfig.FLAVOR : stringExtra6);
        }
        C1312u0.m6904q("actionTaken", new C10764x().m42357a(context2, "GcmPlatform"), intent.getStringExtra("EXTRA_NOTIFICATION_TYPE"), str, stringExtra4, C9727w.m38985a(context2), openedClient, intent.getStringExtra("EXTRA_NOTIFICATION_VERSION"), "sendr1", C10763w.m42355a(intent));
    }
}
