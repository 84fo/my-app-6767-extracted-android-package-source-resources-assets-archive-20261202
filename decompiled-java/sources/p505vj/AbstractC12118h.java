package p505vj;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import bh.C1312u0;
import bh.C1321x0;
import bh.C1326z;
import com.roblox.client.startup.ActivitySplash;
import com.roblox.client.startup.C3054a;
import com.roblox.client.startup.StartedForEnum;
import dj.C3856b;
import dj.C3862h;
import p294mi.C8068c;
import p294mi.C8080o;
import p294mi.C8081p;
import p340ok.C9721q;
import p340ok.C9727w;
import p422rj.C10758r;
import p422rj.C10761u;
import p422rj.C10763w;
import p422rj.C10764x;

/* JADX INFO: renamed from: vj.h */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12118h extends C1321x0 {
    /* JADX INFO: renamed from: e */
    public static void m46717e(Context context, String str) {
        new C8081p();
        C8081p.m32901a(context, str);
    }

    /* JADX INFO: renamed from: f */
    public static void m46718f(String str, String str2, String str3) {
        new C8080o();
        C8080o.m32900a(str, str2, str3);
    }

    /* JADX INFO: renamed from: g */
    public static void m46719g(Intent intent, Context context) {
        if (intent.getBooleanExtra("EXTRA_STACKED_NOTIFICATION", false)) {
            C9721q.m38949i("rbx.push", "marking stacked notifications as read with last id: " + intent.getStringExtra("EXTRA_NOTIFICATION_ID"));
            m46718f(intent.getStringExtra("EXTRA_NOTIFICATION_TYPE"), intent.getStringExtra("EXTRA_CATEGORY"), intent.getStringExtra("EXTRA_NOTIFICATION_ID"));
            return;
        }
        C9721q.m38949i("rbx.push", "marking single notification as read with id: " + intent.getStringExtra("EXTRA_NOTIFICATION_ID"));
        m46717e(context, intent.getStringExtra("EXTRA_NOTIFICATION_ID"));
    }

    /* JADX INFO: renamed from: a */
    public void m46720a(String str) {
        C10761u.m42345c().m42348d(str).clear();
    }

    /* JADX INFO: renamed from: b */
    public void m46721b(String str, Context context, Intent intent, boolean z10, String str2) {
        C1312u0.m6905r(str, new C10764x().m42357a(context, "GcmPlatform"), str2, intent.getStringExtra("EXTRA_NOTIFICATION_ID"), C9727w.m38985a(context), z10, m46722c(intent), "base", C10763w.m42355a(intent));
    }

    /* JADX INFO: renamed from: c */
    public String m46722c(Intent intent) {
        String stringExtra = intent.getStringExtra("EXTRA_NOTIFICATION_VERSION");
        return (stringExtra == null || stringExtra.isEmpty()) ? "0" : stringExtra;
    }

    /* JADX INFO: renamed from: d */
    public void m46723d(Context context, Intent intent) {
        Intent intentMo15821j;
        if (C3862h.m19727e().m19734f()) {
            C9721q.m38948h("rbx.push", "loadTheApp: ...(logged in) launch Main.");
            intentMo15821j = mo15821j(context, C1326z.m6945h().m6953i(context), intent);
            intentMo15821j.setFlags(268435456);
        } else {
            C9721q.m38948h("rbx.push", "loadTheApp: ...(not logged in) launch Splash.");
            intentMo15821j = mo15821j(context, ActivitySplash.m15910o2(context, StartedForEnum.LOADED_FROM_PUSH_NOTIFICATION), intent);
            intentMo15821j.setFlags(268468224);
        }
        Bundle extras = intentMo15821j.getExtras();
        if (extras != null) {
            C10758r.m42311k().m42318G(extras);
        }
        context.startActivity(intentMo15821j);
    }

    /* JADX INFO: renamed from: h */
    public void m46724h(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("EXTRA_NOTIFICATION_TYPE");
        C9721q.m38949i("rbx.push", "notification of type " + stringExtra + " clicked");
        m46723d(context, intent);
        m46720a(stringExtra);
        m46719g(intent, context);
        m46721b("clicked", context, intent, true, stringExtra);
    }

    /* JADX INFO: renamed from: i */
    public void m46725i(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("EXTRA_NOTIFICATION_TYPE");
        C9721q.m38949i("rbx.push", "cleared notifications of type: " + stringExtra);
        m46720a(stringExtra);
        m46721b("dismissed", context, intent, false, stringExtra);
    }

    /* JADX INFO: renamed from: j */
    public abstract Intent mo15821j(Context context, Intent intent, Intent intent2);

    @Override // bh.C1321x0, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        C3856b.m19640f().m19649k(context);
        C3054a.m16100s(context);
        C8068c.m32873e(context);
        if (intent != null) {
            if (intent.getIntExtra("EXTRA_INTENT_ACTION_TYPE_CODE", -1) == 1) {
                m46725i(context, intent);
            } else if (intent.getIntExtra("EXTRA_INTENT_ACTION_TYPE_CODE", -1) == 2) {
                m46724h(context, intent);
            }
        }
    }
}
