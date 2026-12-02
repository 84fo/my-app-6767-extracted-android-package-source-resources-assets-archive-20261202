package p564xj;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import bh.C1250b1;
import bh.C1288m0;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.datastructures.NameValuePair;
import com.roblox.client.pushnotification.p051v2.model.NotificationAction;
import com.roblox.client.pushnotification.p051v2.model.PayloadNotificationChannel;
import com.roblox.client.pushnotification.p051v2.receiver.Sendr1PushNotificationReceiver;
import com.roblox.client.pushnotification.p051v2.richpushnotifications.RichPushNotificationMedia;
import com.roblox.client.startup.ActivitySplash;
import com.roblox.client.startup.StartedForEnum;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p340ok.C9717m;
import p340ok.C9721q;

/* JADX INFO: renamed from: xj.d */
/* JADX INFO: loaded from: classes2.dex */
public class C12872d implements InterfaceC12874f {

    /* JADX INFO: renamed from: A */
    public boolean f47202A;

    /* JADX INFO: renamed from: B */
    public List<NameValuePair> f47203B;

    /* JADX INFO: renamed from: C */
    public RichPushNotificationMedia f47204C;

    /* JADX INFO: renamed from: D */
    public List<NotificationAction> f47205D;

    /* JADX INFO: renamed from: a */
    public String f47206a;

    /* JADX INFO: renamed from: b */
    public String f47207b;

    /* JADX INFO: renamed from: c */
    public String f47208c;

    /* JADX INFO: renamed from: d */
    public String f47209d;

    /* JADX INFO: renamed from: e */
    public String f47210e;

    /* JADX INFO: renamed from: f */
    public String f47211f;

    /* JADX INFO: renamed from: g */
    public String f47212g;

    /* JADX INFO: renamed from: h */
    public String f47213h;

    /* JADX INFO: renamed from: i */
    public int f47214i;

    /* JADX INFO: renamed from: j */
    public String f47215j;

    /* JADX INFO: renamed from: k */
    public boolean f47216k;

    /* JADX INFO: renamed from: l */
    @Deprecated
    public long f47217l;

    /* JADX INFO: renamed from: m */
    public String f47218m;

    /* JADX INFO: renamed from: n */
    public String f47219n;

    /* JADX INFO: renamed from: o */
    public String f47220o;

    /* JADX INFO: renamed from: p */
    public String f47221p;

    /* JADX INFO: renamed from: q */
    public PayloadNotificationChannel f47222q;

    /* JADX INFO: renamed from: r */
    public boolean f47223r;

    /* JADX INFO: renamed from: s */
    public String f47224s;

    /* JADX INFO: renamed from: t */
    public int f47225t;

    /* JADX INFO: renamed from: u */
    public String f47226u;

    /* JADX INFO: renamed from: v */
    public boolean f47227v;

    /* JADX INFO: renamed from: w */
    public final Map<String, InterfaceC12874f> f47228w;

    /* JADX INFO: renamed from: x */
    public EnumC12873e f47229x;

    /* JADX INFO: renamed from: y */
    public long f47230y;

    /* JADX INFO: renamed from: z */
    public String f47231z;

    public C12872d(Map<String, String> map) {
        String str;
        this.f47204C = RichPushNotificationMedia.INSTANCE.m15845b();
        this.f47205D = Collections.EMPTY_LIST;
        this.f47206a = map.get("version");
        this.f47207b = map.get("notificationType");
        this.f47208c = map.get("notificationId");
        this.f47209d = map.get("body");
        this.f47210e = map.get(Title.type);
        this.f47211f = map.get("iconUrl");
        this.f47212g = map.get("tag");
        this.f47213h = map.get("sound");
        this.f47214i = C9717m.m38935a(map.get("badge"), 1);
        this.f47215j = map.get("linkOnInteraction");
        this.f47220o = map.get("importanceChannel");
        this.f47221p = map.get("channelId");
        if (C1336h.m7066a().mo7214V0() && (str = map.get("channel")) != null) {
            this.f47222q = PayloadNotificationChannel.fromJson(str);
        }
        this.f47224s = map.get("groupId");
        if (C1336h.m7066a().mo7400v0()) {
            this.f47223r = Boolean.parseBoolean(map.get("doNotDisturbEnabled"));
        }
        this.f47225t = C9717m.m38935a(map.get("visibility"), 1);
        this.f47203B = new ArrayList();
        for (String str2 : map.keySet()) {
            if (str2.startsWith("ClientEventField.")) {
                this.f47203B.add(new NameValuePair(str2, map.get(str2)));
            }
        }
        this.f47226u = map.get("notificationTypeData");
        this.f47227v = "CallReceived".equals(this.f47207b);
        if (C1250b1.m6809q0()) {
            this.f47228w = new HashMap();
        } else {
            this.f47228w = m49294G(map.get("states"));
        }
        try {
            Map<String, String> mapM49293F = m49293F(map.get("parameters"));
            if (mapM49293F.containsKey("IsChatReplyEnabled")) {
                this.f47216k = Boolean.parseBoolean(mapM49293F.get("IsChatReplyEnabled"));
            }
            if (mapM49293F.containsKey("ConversationId")) {
                if (C1336h.m7066a().mo7430z2()) {
                    this.f47218m = mapM49293F.get("ConversationId");
                } else {
                    this.f47217l = Long.parseLong(mapM49293F.get("ConversationId"));
                }
            }
            if (mapM49293F.containsKey("MessageId")) {
                this.f47219n = mapM49293F.get("MessageId");
            }
        } catch (Exception unused) {
            this.f47216k = false;
            C9721q.m38948h("PushNotification", "Could not build notification reply payload");
        }
        try {
            if (map.containsKey("media")) {
                this.f47204C = RichPushNotificationMedia.INSTANCE.m15844a(map.get("media"));
            }
        } catch (Exception e10) {
            C9721q.m38948h("PushNotification", "Could not build rich push notification data from payload. Exception: " + e10);
        }
        String str3 = map.get("actions");
        if (str3 != null) {
            this.f47205D = NotificationAction.getListFromJson(str3);
        }
        try {
            this.f47229x = EnumC12873e.valueOf(map.get("thumbnailType"));
            this.f47230y = Long.parseLong(map.get("thumbnailId"));
            this.f47231z = map.get("thumbnailDefaultUrl");
        } catch (Exception e11) {
            this.f47229x = EnumC12873e.none;
            this.f47230y = 0L;
            C9721q.m38948h("PushNotification", "Could not build thumbnail data from payload. Exception : " + e11);
        }
        try {
            Map<String, String> mapM49293F2 = m49293F(map.get("parameters"));
            if (mapM49293F2.containsKey("IsForegroundDisabled")) {
                this.f47202A = Boolean.parseBoolean(mapM49293F2.get("IsForegroundDisabled"));
            } else {
                this.f47202A = false;
            }
        } catch (Exception unused2) {
            this.f47202A = false;
            C9721q.m38948h("PushNotification", "Could not build notification isForegroundPushDisabled payload");
        }
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: A */
    public String mo49288A() {
        return this.f47219n;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: B */
    public String mo49289B() {
        return this.f47231z;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: C */
    public long mo49290C() {
        return this.f47230y;
    }

    /* JADX INFO: renamed from: D */
    public String m49291D() {
        return this.f47220o;
    }

    /* JADX INFO: renamed from: E */
    public String m49292E() {
        return this.f47215j;
    }

    /* JADX INFO: renamed from: F */
    public final Map<String, String> m49293F(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.getString(next));
                }
            } catch (JSONException e10) {
                C9721q.m38946f("PushNotification", "Push notification param parse exception.", e10);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: G */
    public final Map<String, InterfaceC12874f> m49294G(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    HashMap map2 = new HashMap();
                    String next = itKeys.next();
                    JSONObject jSONObject2 = new JSONObject(jSONObject.getString(next));
                    Iterator<String> itKeys2 = jSONObject2.keys();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        String string = jSONObject2.getString(next2);
                        if ("notificationId".equals(next2) || "tag".equals(next2) || "notificationType".equals(next2)) {
                            string = String.format("%s-%s", string, next);
                        }
                        map2.put(next2, string);
                    }
                    map.put(next, new C12872d(map2));
                }
            } catch (JSONException e10) {
                C9721q.m38946f("PushNotification", "Push notification states parse exception.", e10);
            }
        }
        return map;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: a */
    public String mo49295a() {
        return this.f47212g;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: b */
    public List<NameValuePair> mo49296b() {
        return this.f47203B;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: c */
    public String mo49297c() {
        return this.f47207b;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: d */
    public int mo49298d() {
        if (TextUtils.isEmpty(this.f47219n)) {
            return 3;
        }
        return this.f47219n.hashCode();
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: e */
    public boolean mo49299e() {
        return this.f47227v;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: f */
    public int mo49300f() {
        return this.f47214i;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: g */
    public PendingIntent mo49301g(Context context) {
        Intent intent = new Intent("push_notification_opened");
        intent.setClass(context, ActivitySplash.class);
        if (C1336h.m7066a().mo7416x2()) {
            Uri.Builder builderAppendPath = new Uri.Builder().scheme("roblox").authority("push").appendPath(String.valueOf(mo49298d()));
            String id2 = getId();
            String strM49292E = BuildConfig.FLAVOR;
            Uri.Builder builderAppendQueryParameter = builderAppendPath.appendQueryParameter("notificationId", id2 == null ? BuildConfig.FLAVOR : getId()).appendQueryParameter("messageId", mo49288A() == null ? BuildConfig.FLAVOR : mo49288A());
            if (m49292E() != null) {
                strM49292E = m49292E();
            }
            intent.setData(builderAppendQueryParameter.appendQueryParameter("link", strM49292E).build());
        }
        intent.putExtra("STARTED_FOR_INTENT_KEY", StartedForEnum.LOADED_FROM_PUSH_NOTIFICATION);
        intent.putExtra("EXTRA_NOTIFICATION_ID", getId());
        intent.putExtra("EXTRA_INTENT_ACTION_TYPE_CODE", 2);
        intent.putExtra("EXTRA_NOTIFICATION_TYPE", mo49297c());
        intent.putExtra("EXTRA_NOTIFICATION_LINK_ON_INTERACTION", m49292E());
        intent.putExtra("EXTRA_NOTIFICATION_VERSION", mo49309o());
        intent.putExtra("EXTRA_NOTIFICATION_LOGGING_FIELDS", mo49302h());
        return PendingIntent.getActivity(context, mo49298d(), intent, 301989888);
    }

    @Override // p564xj.InterfaceC12874f
    public String getBody() {
        return this.f47209d;
    }

    @Override // p564xj.InterfaceC12874f
    public String getGroupId() {
        return this.f47224s;
    }

    @Override // p564xj.InterfaceC12874f
    public String getId() {
        return this.f47208c;
    }

    @Override // p564xj.InterfaceC12874f
    public String getTitle() {
        return this.f47210e;
    }

    @Override // p564xj.InterfaceC12874f
    public int getVisibility() {
        return this.f47225t;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: h */
    public Bundle mo49302h() {
        Bundle bundle = new Bundle();
        for (NameValuePair nameValuePair : this.f47203B) {
            bundle.putString(nameValuePair.getName(), nameValuePair.getValue());
        }
        return bundle;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: i */
    public int mo49303i(Context context) {
        String str = this.f47211f;
        if (str == null) {
            return C1288m0.f5220j;
        }
        str.getClass();
        return C1288m0.f5220j;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: j */
    public boolean mo49304j() {
        return this.f47216k;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: k */
    public boolean mo49305k() {
        return this.f47202A;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: l */
    public PayloadNotificationChannel mo49306l() {
        return this.f47222q;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: m */
    public String mo49307m() {
        return "CallReceived".equals(this.f47207b) ? "channel_calls" : m49291D();
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: n */
    public PendingIntent mo49308n(Context context) {
        Intent intent = new Intent("push_notification_cleared");
        intent.setClass(context, Sendr1PushNotificationReceiver.class);
        intent.putExtra("EXTRA_NOTIFICATION_TYPE", mo49297c());
        intent.putExtra("EXTRA_NOTIFICATION_ID", getId());
        intent.putExtra("EXTRA_INTENT_ACTION_TYPE_CODE", 1);
        intent.putExtra("EXTRA_NOTIFICATION_LINK_ON_INTERACTION", m49292E());
        intent.putExtra("EXTRA_NOTIFICATION_VERSION", mo49309o());
        intent.putExtra("EXTRA_NOTIFICATION_LOGGING_FIELDS", mo49302h());
        return PendingIntent.getBroadcast(context, mo49298d(), intent, 301989888);
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: o */
    public String mo49309o() {
        return this.f47206a;
    }

    @Override // p564xj.InterfaceC12874f
    @Deprecated
    /* JADX INFO: renamed from: p */
    public long mo49310p() {
        return this.f47217l;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: q */
    public EnumC12873e mo49311q() {
        return this.f47229x;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: r */
    public String mo49312r() {
        return this.f47226u;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: s */
    public String mo49313s() {
        return this.f47221p;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: t */
    public int mo49314t() {
        String str = this.f47220o;
        if (str == null) {
            return 0;
        }
        str.getClass();
        switch (str) {
            case "channel_medium":
                return -1;
            case "channel_urgent":
                return 1;
            case "channel_minimum":
                return -2;
            default:
                return 0;
        }
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: u */
    public List<NotificationAction> mo49315u() {
        return this.f47205D;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: v */
    public RichPushNotificationMedia mo49316v() {
        return this.f47204C;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: w */
    public boolean mo49317w() {
        return this.f47223r;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: x */
    public Uri mo49318x(Context context) {
        if (TextUtils.isEmpty(this.f47213h)) {
            return mo49299e() ? Settings.System.DEFAULT_RINGTONE_URI : Settings.System.DEFAULT_NOTIFICATION_URI;
        }
        this.f47213h.getClass();
        return null;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: y */
    public Map<String, InterfaceC12874f> mo49319y() {
        return this.f47228w;
    }

    @Override // p564xj.InterfaceC12874f
    /* JADX INFO: renamed from: z */
    public String mo49320z() {
        return this.f47218m;
    }
}
