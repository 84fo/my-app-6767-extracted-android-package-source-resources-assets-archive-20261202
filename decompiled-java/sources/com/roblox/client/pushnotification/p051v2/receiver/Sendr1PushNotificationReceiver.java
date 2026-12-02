package com.roblox.client.pushnotification.p051v2.receiver;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import bh.C1312u0;
import bh.C1321x0;
import bh.C1326z;
import bi.C1336h;
import com.roblox.client.AbstractActivityC2931a;
import com.roblox.client.startup.ActivitySplash;
import com.roblox.client.startup.C3054a;
import com.roblox.client.startup.StartedForEnum;
import dj.C3856b;
import dj.C3862h;
import p294mi.C8068c;
import p340ok.C9721q;
import p340ok.C9727w;
import p422rj.C10758r;
import p422rj.C10763w;
import p422rj.C10764x;
import p598ym.C13298g;

/* JADX INFO: loaded from: classes2.dex */
public class Sendr1PushNotificationReceiver extends C1321x0 {

    /* JADX INFO: renamed from: com.roblox.client.pushnotification.v2.receiver.Sendr1PushNotificationReceiver$a */
    public class RunnableC3023a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f12096a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Intent f12097b;

        public RunnableC3023a(Context context, Intent intent) {
            this.f12096a = context;
            this.f12097b = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            Intent intentM15843n = Sendr1PushNotificationReceiver.this.m15843n(C1326z.m6945h().m6953i(this.f12096a), this.f12097b);
            intentM15843n.setFlags(268435456);
            Bundle extras = intentM15843n.getExtras();
            if (extras != null) {
                C10758r.m42311k().m42318G(extras);
            }
            String strM15841g = Sendr1PushNotificationReceiver.this.m15841g(this.f12097b);
            this.f12096a.startActivity(intentM15843n);
            if (C1336h.m7066a().mo7303h1()) {
                C13298g.m50776G().m50797j(strM15841g, "android_push_notification", false);
            } else {
                C13298g.m50776G().m50795h(strM15841g, "android_push_notification", false);
            }
            C13298g.m50776G().m50800m(strM15841g);
            Sendr1PushNotificationReceiver.this.m15838d(this.f12097b, strM15841g);
        }
    }

    /* JADX INFO: renamed from: i */
    private String m15833i(Intent intent) {
        return intent.getStringExtra("EXTRA_NOTIFICATION_VERSION");
    }

    /* JADX INFO: renamed from: j */
    private void m15834j(Context context, Intent intent) {
        if (C3862h.m19727e().m19734f()) {
            C9721q.m38948h("rbx.push", "loadTheApp: (v2) ...(logged in) launch Main.");
            new Handler(Looper.getMainLooper()).postDelayed(new RunnableC3023a(context, intent), AbstractActivityC2931a.f11511R == 0 ? 1000 : 0);
            return;
        }
        C9721q.m38948h("rbx.push", "loadTheApp: (v2) ...(not logged in) launch Splash.");
        Intent intentM15843n = m15843n(ActivitySplash.m15910o2(context, StartedForEnum.LOADED_FROM_PUSH_NOTIFICATION), intent);
        Bundle extras = intentM15843n.getExtras();
        if (extras != null) {
            C10758r.m42311k().m42318G(extras);
        }
        intentM15843n.setFlags(268468224);
        String strM15841g = m15841g(intent);
        context.startActivity(intentM15843n);
        if (C1336h.m7066a().mo7303h1()) {
            C13298g.m50776G().m50797j(strM15841g, "android_push_notification", false);
        } else {
            C13298g.m50776G().m50795h(strM15841g, "android_push_notification", false);
        }
        C13298g.m50776G().m50800m(strM15841g);
        m15838d(intent, strM15841g);
    }

    /* JADX INFO: renamed from: k */
    private void m15835k(Intent intent, Context context) {
    }

    /* JADX INFO: renamed from: l */
    private void m15836l(Context context, Intent intent) {
        m15834j(context, intent);
        m15835k(intent, context);
        m15839e("clicked", context, intent, true);
    }

    /* JADX INFO: renamed from: m */
    private void m15837m(Context context, Intent intent) {
        C9721q.m38949i("rbx.push", "cleared notifications of type: " + m15842h(intent));
        m15839e("dismissed", context, intent, false);
    }

    /* JADX INFO: renamed from: d */
    public final void m15838d(Intent intent, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        C1312u0.m6900m(m15842h(intent), m15840f(intent), m15833i(intent), str);
    }

    /* JADX INFO: renamed from: e */
    public final void m15839e(String str, Context context, Intent intent, boolean z10) {
        C1312u0.m6905r(str, new C10764x().m42357a(context, "GcmPlatform"), m15842h(intent), m15840f(intent), C9727w.m38985a(context), z10, m15833i(intent), "sendr1", C10763w.m42355a(intent));
    }

    /* JADX INFO: renamed from: f */
    public final String m15840f(Intent intent) {
        return intent.getStringExtra("EXTRA_NOTIFICATION_ID");
    }

    /* JADX INFO: renamed from: g */
    public final String m15841g(Intent intent) {
        return intent.getStringExtra("EXTRA_NOTIFICATION_LINK_ON_INTERACTION");
    }

    /* JADX INFO: renamed from: h */
    public final String m15842h(Intent intent) {
        return intent.getStringExtra("EXTRA_NOTIFICATION_TYPE");
    }

    /* JADX INFO: renamed from: n */
    public final Intent m15843n(Intent intent, Intent intent2) {
        intent.putExtra("EXTRA_NOTIFICATION_TYPE", intent2.getStringExtra("EXTRA_NOTIFICATION_TYPE"));
        intent.putExtra("EXTRA_NOTIFICATION_LINK_ON_INTERACTION", intent2.getStringExtra("EXTRA_NOTIFICATION_LINK_ON_INTERACTION"));
        return intent;
    }

    @Override // bh.C1321x0, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        C3856b.m19640f().m19649k(context);
        C3054a.m16100s(context);
        C8068c.m32873e(context);
        if (intent != null) {
            if (intent.getIntExtra("EXTRA_INTENT_ACTION_TYPE_CODE", -1) == 1) {
                m15837m(context, intent);
            } else if (intent.getIntExtra("EXTRA_INTENT_ACTION_TYPE_CODE", -1) == 2) {
                m15836l(context, intent);
            }
        }
    }
}
