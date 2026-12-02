package bh;

import android.content.Context;
import bi.C1336h;
import com.appsflyer.sdk_base.referrer.Payload;
import com.roblox.client.datastructures.NameValuePair;
import com.roblox.client.pushnotification.p051v2.richpushnotifications.RichPushNotificationMedia;
import com.roblox.engine.jni.NativeReportingInterface;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import p104eh.C4245h0;
import p104eh.C4250k;
import p104eh.C4258o;
import p311nk.C8770c;
import p340ok.C9721q;
import p340ok.C9724t;
import p422rj.C10758r;
import p564xj.InterfaceC12874f;

/* JADX INFO: renamed from: bh.u0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1312u0 {

    /* JADX INFO: renamed from: a */
    public static String f5639a;

    /* JADX INFO: renamed from: A */
    public static void m6887A() {
        C4250k.m20893q().m20909s();
    }

    /* JADX INFO: renamed from: a */
    public static List<NameValuePair> m6888a(String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new NameValuePair("notificationType", str));
        arrayList.add(new NameValuePair("notificationId", str2));
        arrayList.add(new NameValuePair("version", str3));
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static void m6889b(Context context, String str) {
        C4250k.m20893q().m20895c(str, C1336h.m7066a().mo7327k4() ? C9724t.m38973d(context) : -1L);
    }

    /* JADX INFO: renamed from: c */
    public static void m6890c(String str, String str2, String str3, String str4) {
        C4250k.m20893q().m20896d(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: d */
    public static void m6891d(String str, String str2) {
        C4250k.m20893q().m20897e(str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m6892e(String str, String str2, String str3) {
        C4250k.m20893q().m20898f(str, str2, str3);
    }

    /* JADX INFO: renamed from: f */
    public static void m6893f(String str, String str2, String str3) {
        C4250k.m20893q().m20899g(str, str2, str3);
    }

    /* JADX INFO: renamed from: g */
    public static void m6894g(String str, String str2, int i10, int i11) {
        C4250k.m20893q().m20900h(str, str2, i10, i11);
    }

    /* JADX INFO: renamed from: h */
    public static void m6895h(String str, String str2) {
        m6896i(str, str2, null);
    }

    /* JADX INFO: renamed from: i */
    public static void m6896i(String str, String str2, List<NameValuePair> list) {
        C4250k.m20893q().m20901i(str, str2, list);
    }

    /* JADX INFO: renamed from: j */
    public static void m6897j(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new NameValuePair(Payload.TYPE, str2));
        m6896i(str, "logout", arrayList);
    }

    /* JADX INFO: renamed from: k */
    public static void m6898k(String str) {
        C4258o.m20920c("androidNotificationsSettings", str, new ArrayList(C10758r.m42312l()), false);
    }

    /* JADX INFO: renamed from: l */
    public static void m6899l(String str, boolean z10) {
        C4250k.m20893q().m20902j(str, z10);
    }

    /* JADX INFO: renamed from: m */
    public static void m6900m(String str, String str2, String str3, String str4) {
        List<NameValuePair> listM6888a = m6888a(str, str2, str3);
        listM6888a.add(new NameValuePair("notificationUrl", str4));
        m6896i("pushNotificationAction", "deepLink", listM6888a);
        m6887A();
    }

    /* JADX INFO: renamed from: n */
    public static void m6901n(String str, String str2, InterfaceC12874f interfaceC12874f, Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new NameValuePair(Title.type, interfaceC12874f.getTitle()));
        arrayList.add(new NameValuePair("badge", Integer.toString(interfaceC12874f.mo49300f())));
        if (interfaceC12874f.mo49316v() != null) {
            RichPushNotificationMedia richPushNotificationMediaMo49316v = interfaceC12874f.mo49316v();
            arrayList.add(new NameValuePair("primaryIcon", richPushNotificationMediaMo49316v.getPrimaryImage() != null ? richPushNotificationMediaMo49316v.getPrimaryImage().toString() : null));
            arrayList.add(new NameValuePair("secondaryIcon", richPushNotificationMediaMo49316v.getSecondaryImage() != null ? richPushNotificationMediaMo49316v.getSecondaryImage().toString() : null));
        }
        arrayList.add(new NameValuePair("notificationType", interfaceC12874f.mo49297c()));
        arrayList.add(new NameValuePair("notificationId", interfaceC12874f.getId()));
        arrayList.add(new NameValuePair("version", interfaceC12874f.mo49309o()));
        arrayList.add(new NameValuePair("groupId", interfaceC12874f.getGroupId()));
        arrayList.add(new NameValuePair("channelId", interfaceC12874f.mo49313s()));
        arrayList.add(new NameValuePair("recipient", Long.toString(C8770c.m36077c().m36086j())));
        arrayList.add(new NameValuePair("platformType", "AndroidNative"));
        arrayList.add(new NameValuePair("extraParams", map != null ? new JSONObject(map).toString() : null));
        arrayList.addAll(interfaceC12874f.mo49296b());
        arrayList.addAll(C10758r.m42312l());
        C4258o.m20920c(str2, str, arrayList, false);
    }

    /* JADX INFO: renamed from: o */
    public static void m6902o(InterfaceC12874f interfaceC12874f, Map<String, String> map) {
        m6901n("imageAttachment", "pushNotificationExtensionPrimaryImageAttachment", interfaceC12874f, map);
    }

    /* JADX INFO: renamed from: p */
    public static void m6903p(InterfaceC12874f interfaceC12874f, Map<String, String> map) {
        m6901n("imageAttachment", "pushNotificationExtensionSecondaryImageAttachment", interfaceC12874f, map);
    }

    /* JADX INFO: renamed from: q */
    public static void m6904q(String str, String str2, String str3, String str4, String str5, String str6, boolean z10, String str7, String str8, List<NameValuePair> list) {
        List<NameValuePair> listM6888a = m6888a(str3, str4, str7);
        listM6888a.add(new NameValuePair("actionTaken", str5));
        listM6888a.add(new NameValuePair("clientState", str6));
        listM6888a.add(new NameValuePair("openedClient", z10 ? "true" : "false"));
        listM6888a.add(new NameValuePair("platformType", str2));
        listM6888a.addAll(list);
        listM6888a.addAll(C10758r.m42312l());
        ArrayList arrayList = new ArrayList(listM6888a);
        for (Map.Entry<String, String> entry : NativeReportingInterface.getPushNotificationSessionInfo(str).entrySet()) {
            arrayList.add(new NameValuePair(entry.getKey(), entry.getValue()));
        }
        NativeReportingInterface.pushNotificationInteracted("pushNotificationInteracted", str, listM6888a);
        C4258o.m20920c("pushNotificationInteractedV2", str, arrayList, false);
    }

    /* JADX INFO: renamed from: r */
    public static void m6905r(String str, String str2, String str3, String str4, String str5, boolean z10, String str6, String str7, List<NameValuePair> list) {
        m6904q(str, str2, str3, str4, null, str5, z10, str6, str7, list);
    }

    /* JADX INFO: renamed from: s */
    public static void m6906s(String str, String str2, String str3) {
        m6907t(str, str2, null, null, str3, "0", new ArrayList());
    }

    /* JADX INFO: renamed from: t */
    public static void m6907t(String str, String str2, String str3, String str4, String str5, String str6, List<NameValuePair> list) {
        List<NameValuePair> listM6888a = m6888a(str3, str4, str6);
        listM6888a.add(new NameValuePair("clientState", str5));
        listM6888a.add(new NameValuePair("platformType", str2));
        listM6888a.addAll(list);
        listM6888a.addAll(C10758r.m42312l());
        if (C1336h.m7066a().mo7262b6()) {
            return;
        }
        C4258o.m20920c("pushNotificationReceived", str, listM6888a, false);
        if (!C1336h.m7066a().mo7077B2() || str4 == null) {
            return;
        }
        C4245h0.m20878a(str4);
    }

    /* JADX INFO: renamed from: u */
    public static void m6908u(String str, InterfaceC12874f interfaceC12874f, Map<String, String> map) {
        m6901n(str, "pushNotificationReceivedExtension", interfaceC12874f, map);
    }

    /* JADX INFO: renamed from: v */
    public static void m6909v(String str) {
        String str2;
        if (str == null || str.equalsIgnoreCase("splash") || (str2 = f5639a) == null || !str2.equalsIgnoreCase(str)) {
            C9721q.m38942b("rbx.eventstream", "fireScreenLoaded() " + str);
            f5639a = str;
            C4250k.m20893q().m20903k(str);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m6910w(String str, String str2) {
        C4250k.m20893q().m20904l(str, str2);
        m6887A();
    }

    /* JADX INFO: renamed from: x */
    public static void m6911x(String str, String str2) {
        C4250k.m20893q().m20905m(str, str2);
        m6887A();
    }

    /* JADX INFO: renamed from: y */
    public static void m6912y(String str) {
        C4250k.m20893q().m20906n(str);
    }

    /* JADX INFO: renamed from: z */
    public static void m6913z() {
        C4250k.m20893q().m20907o();
    }
}
