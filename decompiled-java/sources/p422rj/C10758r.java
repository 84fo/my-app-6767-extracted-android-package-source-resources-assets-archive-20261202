package p422rj;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import bh.C1250b1;
import bh.C1312u0;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.RobloxApplication;
import com.roblox.client.datastructures.NameValuePair;
import com.roblox.client.pushnotification.backgroundjob.PushNotificationSettingsWorker;
import com.roblox.client.pushnotification.p051v2.model.PayloadNotificationChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mw.C8426c;
import p104eh.C4247i0;
import p235k2.C6959n;
import p340ok.C9721q;
import p480uj.EnumC11724h0;
import p480uj.PushNotificationTokenRetrieved;
import p480uj.RegisterDeviceResponse;
import p534wj.C12599b;
import p564xj.EnumC12869a;
import p564xj.EnumC12870b;
import p564xj.EnumC12871c;
import p564xj.InterfaceC12874f;
import p583y5.AbstractC13121p0;
import p593yh.C13269h;
import p598ym.C13298g;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import tj.C11391a;

/* JADX INFO: renamed from: rj.r */
/* JADX INFO: loaded from: classes2.dex */
public class C10758r {

    /* JADX INFO: renamed from: a */
    public Bundle f39812a;

    /* JADX INFO: renamed from: b */
    public d f39813b = new a();

    /* JADX INFO: renamed from: rj.r$a */
    public class a implements d {
        public a() {
        }

        @Override // p422rj.C10758r.d
        /* JADX INFO: renamed from: a */
        public void mo42338a(RegisterDeviceResponse registerDeviceResponse, Context context) {
            if (context == null || registerDeviceResponse.getPlatform() == null || C10758r.this.m42328q(context) == null) {
                return;
            }
            C10758r.this.m42319H(context, registerDeviceResponse.getPlatform(), new C10764x(), C10758r.this.m42328q(context).mo15464b());
            if (C1250b1.m6809q0()) {
                return;
            }
            C10758r.this.m42316D(context);
        }
    }

    /* JADX INFO: renamed from: rj.r$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final C10758r f39815a = new C10758r();
    }

    /* JADX INFO: renamed from: rj.r$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo42303a();
    }

    /* JADX INFO: renamed from: rj.r$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo42338a(RegisterDeviceResponse registerDeviceResponse, Context context);
    }

    /* JADX INFO: renamed from: E */
    public static void m42304E(Context context) {
        if (C1250b1.m6809q0()) {
            return;
        }
        PushNotificationSettingsWorker.INSTANCE.m15776b(AbstractC13121p0.m50134h(context));
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Unit m42305a(d dVar, Context context, RegisterDeviceResponse registerDeviceResponse) {
        dVar.mo42338a(registerDeviceResponse, context);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Unit m42306b() {
        C8426c.m34652d().m34659j(new C13269h("PushNotificationRegistrationFailed"));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: f */
    public static void m42310f(Context context, EnumC12870b enumC12870b) {
        C6959n c6959nM29302g = C6959n.m29302g(context);
        NotificationChannel notificationChannel = new NotificationChannel(enumC12870b.getId(), context.getApplicationContext().getApplicationContext().getString(enumC12870b.getNameId()), enumC12870b.getImportance());
        if (C1336h.m7066a().mo7400v0()) {
            if (enumC12870b.getGroup() != null) {
                notificationChannel.setGroup(enumC12870b.getGroup().getId());
            }
            if (enumC12870b.getDescription() != null) {
                notificationChannel.setDescription(context.getApplicationContext().getString(enumC12870b.getDescription().intValue()));
            }
        }
        if (!enumC12870b.getUseDefaultChannelAttributes()) {
            notificationChannel.setSound(enumC12870b.getRingtoneUri(), enumC12870b.getRingtoneAttributes());
            notificationChannel.setVibrationPattern(enumC12870b.getVibrationPattern());
        }
        c6959nM29302g.m29308d(notificationChannel);
    }

    /* JADX INFO: renamed from: k */
    public static C10758r m42311k() {
        return b.f39815a;
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public static List<NameValuePair> m42312l() {
        ArrayList arrayList = new ArrayList();
        Context contextM15178f = RobloxApplication.m15178f();
        if (contextM15178f != null) {
            HashMap map = new HashMap(C4247i0.m20885a(contextM15178f));
            map.put("channel_settings", C4247i0.m20887d(contextM15178f));
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new NameValuePair((String) entry.getKey(), (String) entry.getValue()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: A */
    public void m42313A(Context context, boolean z10, InterfaceC10759s interfaceC10759s) {
        if (interfaceC10759s != null) {
            interfaceC10759s.mo15466d(context, z10);
        }
    }

    /* JADX INFO: renamed from: B */
    public void m42314B(Context context, boolean z10, C11391a c11391a, C10764x c10764x, d dVar, c cVar) {
        if (!z10) {
            c11391a.m44518a(cVar);
            return;
        }
        InterfaceC10759s interfaceC10759sM42328q = m42328q(context);
        if (interfaceC10759sM42328q == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            m42337z(context, true);
            return;
        }
        String strMo15465c = interfaceC10759sM42328q.mo15465c();
        String strM42324m = m42324m(null, context, c10764x, strMo15465c);
        if (strM42324m == null || strMo15465c == null) {
            return;
        }
        m42317F(context, strM42324m, null, true, c11391a, dVar);
    }

    /* JADX INFO: renamed from: C */
    public String m42315C(Context context, InterfaceC12874f interfaceC12874f) {
        EnumC12870b next;
        PayloadNotificationChannel payloadNotificationChannelMo49306l;
        if (C1336h.m7066a().mo7214V0() && (payloadNotificationChannelMo49306l = interfaceC12874f.mo49306l()) != null) {
            try {
                return C12599b.m48218d(context, payloadNotificationChannelMo49306l);
            } catch (RuntimeException e10) {
                C9721q.m38946f("rbx.push", "Failed to register payload notification channel", e10);
            }
        }
        C6959n c6959nM29302g = C6959n.m29302g(context);
        String strMo49313s = interfaceC12874f.mo49313s();
        String strM48219g = C12599b.m48219g(c6959nM29302g.m29314l(), strMo49313s);
        if (strM48219g != null) {
            c6959nM29302g.m29310f(strMo49313s);
            return strM48219g;
        }
        if (c6959nM29302g.m29311i(strMo49313s) != null) {
            return strMo49313s;
        }
        Iterator<EnumC12870b> it = EnumC12870b.m49275c().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!next.getId().equals(strMo49313s));
        if (next == null) {
            return C1336h.m7066a().mo7400v0() ? EnumC12870b.f47165A.getId() : interfaceC12874f.mo49307m();
        }
        m42310f(context, next);
        return next.getId();
    }

    /* JADX INFO: renamed from: D */
    public final void m42316D(Context context) {
        PushNotificationSettingsWorker.INSTANCE.m15776b(AbstractC13121p0.m50134h(context));
    }

    /* JADX INFO: renamed from: F */
    public void m42317F(final Context context, String str, String str2, boolean z10, C11391a c11391a, final d dVar) {
        if (c11391a == null || str == null || dVar == null) {
            return;
        }
        c11391a.m44523f(str, str2, z10, new Function1() { // from class: rj.o
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C10758r.m42305a(dVar, context, (RegisterDeviceResponse) obj);
            }
        }, new Function0() { // from class: rj.p
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10758r.m42306b();
            }
        });
    }

    /* JADX INFO: renamed from: G */
    public void m42318G(Bundle bundle) {
        this.f39812a = bundle;
    }

    /* JADX INFO: renamed from: H */
    public void m42319H(Context context, String str, C10764x c10764x, String str2) {
        if (str2 == null || c10764x == null) {
            return;
        }
        C9721q.m38942b("rbx.push", str2 + " " + str);
        c10764x.m42363g(context, str2, str);
    }

    /* JADX INFO: renamed from: g */
    public final void m42320g(Context context, EnumC12870b enumC12870b) {
        C6959n.m29302g(context).m29310f(enumC12870b.getId());
    }

    /* JADX INFO: renamed from: h */
    public final void m42321h(Context context) {
        C6959n c6959nM29302g = C6959n.m29302g(context);
        Iterator<String> it = m42323j().iterator();
        while (it.hasNext()) {
            c6959nM29302g.m29310f(it.next());
        }
    }

    /* JADX INFO: renamed from: i */
    public Bundle m42322i() {
        Bundle bundle = this.f39812a;
        if (bundle != null) {
            this.f39812a = null;
        }
        return bundle;
    }

    /* JADX INFO: renamed from: j */
    public final List<String> m42323j() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("channel_games");
        if (C1250b1.m6809q0()) {
            arrayList.add("channel_calls");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public final String m42324m(String str, Context context, C10764x c10764x, String str2) {
        if (c10764x == null || str2 == null) {
            return null;
        }
        String strM42357a = c10764x.m42357a(context, str2);
        if (strM42357a == null || !strM42357a.equals(str)) {
            return strM42357a;
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public String m42325n(Context context) {
        InterfaceC10759s interfaceC10759sM42328q = m42328q(context);
        if (interfaceC10759sM42328q != null) {
            return interfaceC10759sM42328q.mo15464b();
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public EnumC11724h0 m42326o(Context context) {
        InterfaceC10759s interfaceC10759sM42328q = m42328q(context);
        return interfaceC10759sM42328q != null ? interfaceC10759sM42328q.mo15463a() : EnumC11724h0.NONE;
    }

    /* JADX INFO: renamed from: p */
    public String m42327p(Context context, String str, C10764x c10764x, String str2) {
        String strM42324m = m42324m(str, context, c10764x, str2);
        m42319H(context, str, c10764x, str2);
        return strM42324m;
    }

    /* JADX INFO: renamed from: q */
    public final InterfaceC10759s m42328q(Context context) {
        return C10760t.m42340g().m42342h(context);
    }

    /* JADX INFO: renamed from: r */
    public String m42329r(Context context) {
        InterfaceC10759s interfaceC10759sM42328q = m42328q(context);
        if (interfaceC10759sM42328q != null) {
            return interfaceC10759sM42328q.mo15465c();
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public void m42330s(final Context context) {
        Context context2;
        C10764x c10764x = new C10764x();
        boolean zM29305a = C6959n.m29302g(context).m29305a();
        C9721q.m38948h("rbx.push", "AndroidNotifState: " + zM29305a);
        if (c10764x.m42361e(context, "AndroidNotifStatePrefKey") && zM29305a == c10764x.m42358b(context, "AndroidNotifStatePrefKey")) {
            context2 = context;
        } else {
            C9721q.m38948h("rbx.push", "Different value. Reporting new state: " + zM29305a);
            c10764x.m42362f(context, "AndroidNotifStatePrefKey", zM29305a);
            C1312u0.m6899l("osSettings", zM29305a);
            context2 = context;
            m42314B(context2, zM29305a, new C11391a(), c10764x, this.f39813b, new c() { // from class: rj.q
                @Override // p422rj.C10758r.c
                /* JADX INFO: renamed from: a */
                public final void mo42303a() {
                    PushNotificationSettingsWorker.INSTANCE.m15775a(AbstractC13121p0.m50134h(context));
                }
            });
        }
        m42304E(context2);
    }

    /* JADX INFO: renamed from: t */
    public boolean m42331t(@NonNull Bundle bundle) {
        String string = bundle.getString("EXTRA_NOTIFICATION_TYPE", BuildConfig.FLAVOR);
        String string2 = bundle.getString("EXTRA_NOTIFICATION_VERSION", BuildConfig.FLAVOR);
        String string3 = bundle.getString("EXTRA_NOTIFICATION_ID", BuildConfig.FLAVOR);
        if (string2.isEmpty()) {
            return false;
        }
        C9721q.m38942b("rbx.push", "... Will handle this Push bundle using Linking protocol.");
        String string4 = bundle.getString("EXTRA_NOTIFICATION_LINK_ON_INTERACTION", BuildConfig.FLAVOR);
        if (C1336h.m7066a().mo7303h1()) {
            C13298g.m50776G().m50797j(string4, "android_push_notification", false);
        } else {
            C13298g.m50776G().m50795h(string4, "android_push_notification", false);
        }
        C13298g.m50776G().m50800m(string4);
        C1312u0.m6900m(string, string3, string2, string4);
        return true;
    }

    /* JADX INFO: renamed from: u */
    public boolean m42332u() {
        return this.f39812a != null;
    }

    /* JADX INFO: renamed from: v */
    public final void m42333v(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager == null) {
            return;
        }
        for (EnumC12871c enumC12871c : EnumC12871c.m49286b()) {
            notificationManager.createNotificationChannelGroup(new NotificationChannelGroup(enumC12871c.getId(), context.getApplicationContext().getString(enumC12871c.getNameId())));
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m42334w(Context context) {
        C6959n c6959nM29302g = C6959n.m29302g(context);
        for (EnumC12869a enumC12869a : EnumC12869a.m49271b()) {
            if (c6959nM29302g.m29311i(enumC12869a.getId()) == null) {
                c6959nM29302g.m29308d(new NotificationChannel(enumC12869a.getId(), context.getString(enumC12869a.getNameId()), enumC12869a.getImportance()));
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public void m42335x(Context context) {
        if (C1336h.m7066a().mo7400v0()) {
            m42333v(context);
        } else {
            m42334w(context);
        }
        C6959n c6959nM29302g = C6959n.m29302g(context);
        List<NotificationChannel> listM29314l = c6959nM29302g.m29314l();
        for (EnumC12870b enumC12870b : EnumC12870b.m49275c()) {
            if (C12599b.m48219g(listM29314l, enumC12870b.getId()) != null) {
                c6959nM29302g.m29310f(enumC12870b.getId());
            } else if (enumC12870b.getIsFlagEnabled()) {
                m42310f(context, enumC12870b);
            } else {
                m42320g(context, enumC12870b);
            }
        }
        m42321h(context);
    }

    /* JADX INFO: renamed from: y */
    public void m42336y(Context context, PushNotificationTokenRetrieved pushNotificationTokenRetrieved) {
        C9721q.m38942b("rbx.push", pushNotificationTokenRetrieved.getToken());
        C10764x c10764x = new C10764x();
        InterfaceC10759s interfaceC10759sM42328q = m42328q(context);
        if (interfaceC10759sM42328q != null) {
            String strMo15465c = interfaceC10759sM42328q.mo15465c();
            String token = pushNotificationTokenRetrieved.getToken();
            m42317F(context, token, m42327p(context, token, c10764x, strMo15465c), pushNotificationTokenRetrieved.getIsAuthorizePushForUser(), new C11391a(), this.f39813b);
        }
    }

    /* JADX INFO: renamed from: z */
    public void m42337z(Context context, boolean z10) {
        if (context != null) {
            m42313A(context, z10, m42328q(context));
        }
    }
}
