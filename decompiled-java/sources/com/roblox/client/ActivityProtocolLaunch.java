package com.roblox.client;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import bh.C1308t;
import bh.C1326z;
import bi.C1336h;
import com.roblox.client.ossearch.C2984a;
import com.roblox.client.startup.ActivitySplash;
import com.roblox.client.startup.C3054a;
import com.roblox.client.startup.MainGameActivity;
import com.roblox.client.startup.StartedForEnum;
import com.roblox.protocols.externalidentity.ExternalIdentityHandler;
import com.roblox.universalapp.linking.JNIBaseUrlProtocol;
import com.roblox.universalapp.linking.JNIWebLoginProtocol;
import p200ik.C6594s2;
import p340ok.C9721q;
import p598ym.C13298g;

/* JADX INFO: loaded from: classes2.dex */
public class ActivityProtocolLaunch extends AbstractActivityC2931a {
    /* JADX INFO: renamed from: k2 */
    public static boolean m15145k2(String str) {
        for (String str2 : C1336h.m7066a().mo7374r2().split(",")) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i2 */
    public final void m15146i2(String str, boolean z10) {
        if (z10 && C1336h.m7066a().mo7188R1() && m15147j2(str) && ExternalIdentityHandler.onAppleRedirectReceived(str)) {
            ExternalIdentityHandler.bringHostToFront(this);
        } else {
            C9721q.m38948h("rbx.externallaunch", "Pioneer app: bringing the app to the foreground instead of opening the link");
            Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(270532608);
                startActivity(launchIntentForPackage);
            }
        }
        finish();
    }

    /* JADX INFO: renamed from: j2 */
    public final boolean m15147j2(String str) {
        if (str == null) {
            return false;
        }
        Uri uri = Uri.parse(str);
        return "single-sign-on".equals(uri.getHost()) && "/login".equals(uri.getPath()) && "Apple".equals(uri.getQueryParameter("idp_name"));
    }

    /* JADX INFO: renamed from: l2 */
    public void m15148l2() {
        startActivity(C1326z.m6945h().m6953i(this));
    }

    @Override // com.roblox.client.AbstractActivityC2931a, com.roblox.client.AbstractActivityC2942b, p121f4.ActivityC4929v, p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        C1308t.m6881a(intent);
        Uri data = intent.getData();
        if (data != null && "AndroidSearch".equals(data.getQueryParameter("joinAttemptOrigin"))) {
            C2984a.m15644c(data.toString());
        }
        boolean zM16094m = C3054a.m16094m();
        String dataString = intent.getDataString();
        if (C6594s2.m27952b()) {
            m15146i2(dataString, zM16094m);
            return;
        }
        String str = zM16094m ? "android_warm_intent" : "android_cold_intent";
        if (C1336h.m7066a().mo7303h1()) {
            C13298g.m50776G().m50797j(dataString, str, false);
        } else {
            C13298g.m50776G().m50795h(dataString, str, false);
        }
        if (zM16094m && C1336h.m7066a().mo7188R1() && m15147j2(dataString) && ExternalIdentityHandler.onAppleRedirectReceived(dataString)) {
            ExternalIdentityHandler.bringHostToFront(this);
            finish();
            return;
        }
        if (C1336h.m7066a().mo7174P1()) {
            C9721q.m38948h("rbx.externallaunch", "GameActivity = ON. Start new GameActivity to handle intent...");
            C13298g.m50776G().m50785D(intent);
            if (!zM16094m) {
                C1326z.m6945h().m6949d().m19657h(intent);
            }
            startActivity(MainGameActivity.m15953i2(this, StartedForEnum.PROTOCOL_LAUNCH));
            finish();
            return;
        }
        if (zM16094m) {
            C9721q.m38948h("rbx.externallaunch", "onCreate() activity on existing stack - checking to launch data");
            m15148l2();
            C13298g.m50776G().m50800m(dataString);
            if (!C1336h.m7066a().mo7098E2() || !m15145k2(dataString)) {
                C1326z.m6945h().m6951f().m15619g(true);
            }
        } else {
            C9721q.m38948h("rbx.externallaunch", "onCreate() activity is root - starting splash (regular start-up flow)");
            if (JNIBaseUrlProtocol.maybeHandleColdStartProtocolLaunch(dataString)) {
                C9721q.m38942b("rbx.externallaunch", "Base URL is switched for cold launch, cancel flag fetching for prefetch() and restart it.");
                C3054a.m16107z(getApplicationContext());
            }
            JNIWebLoginProtocol.maybeHandleColdStartProtocolLaunch(dataString);
            startActivity(ActivitySplash.m15910o2(this, StartedForEnum.PROTOCOL_LAUNCH));
            C13298g.m50776G().m50785D(intent);
            C1326z.m6945h().m6949d().m19657h(intent);
        }
        finish();
    }
}
