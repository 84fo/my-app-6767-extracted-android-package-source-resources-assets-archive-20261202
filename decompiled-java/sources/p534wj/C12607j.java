package p534wj;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import bh.C1248b;
import bh.C1250b1;
import bh.C1282k0;
import bh.C1288m0;
import bh.C1303r0;
import bh.C1312u0;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.IncomingCallActivity;
import com.roblox.client.pushnotification.actions.NotificationActionBroadcastReceiver;
import com.roblox.client.pushnotification.p051v2.CallActionReceiver;
import com.roblox.client.pushnotification.p051v2.SendrChatMessageReplyHandler;
import com.roblox.client.pushnotification.p051v2.model.NotificationAction;
import com.roblox.client.pushnotification.p051v2.richpushnotifications.Options;
import com.roblox.client.pushnotification.p051v2.richpushnotifications.RichPushNotificationMedia;
import com.roblox.client.startup.ActivitySplash;
import com.roblox.client.startup.C3054a;
import com.roblox.client.startup.StartedForEnum;
import com.roblox.protocols.calling.CallingHandler;
import java.util.AbstractMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import org.json.JSONException;
import org.json.JSONObject;
import p200ik.C6560k0;
import p200ik.InterfaceC6536e0;
import p235k2.C6956k;
import p235k2.C6959n;
import p235k2.C6963r;
import p235k2.C6965t;
import p276lm.C7615g;
import p340ok.C9721q;
import p422rj.C10742b0;
import p422rj.C10754n;
import p422rj.C10758r;
import p564xj.EnumC12870b;
import p564xj.EnumC12873e;
import p564xj.InterfaceC12874f;
import p595yj.C13281a;
import p595yj.C13282b;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: wj.j */
/* JADX INFO: loaded from: classes2.dex */
public class C12607j implements InterfaceC12600c {

    /* JADX INFO: renamed from: wj.j$a */
    public class a implements InterfaceC6536e0 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f46072a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6956k.f f46073b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC12874f f46074c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C6560k0 f46075d;

        public a(Context context, C6956k.f fVar, InterfaceC12874f interfaceC12874f, C6560k0 c6560k0) {
            this.f46072a = context;
            this.f46073b = fVar;
            this.f46074c = interfaceC12874f;
            this.f46075d = c6560k0;
        }

        @Override // p200ik.InterfaceC6536e0
        /* JADX INFO: renamed from: a */
        public void mo27886a() {
            C12607j.this.m48242q(this.f46072a, this.f46073b, this.f46074c);
            this.f46075d.m27929R(this);
        }

        @Override // p200ik.InterfaceC6536e0
        /* JADX INFO: renamed from: b */
        public void mo27887b() {
            this.f46075d.m27929R(this);
        }
    }

    /* JADX INFO: renamed from: wj.j$b */
    public class b implements C7615g.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f46077a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f46078b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f46079c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f46080d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Notification f46081e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ boolean f46082f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC12874f f46083g;

        public b(String str, Context context, String str2, int i10, Notification notification, boolean z10, InterfaceC12874f interfaceC12874f) {
            this.f46077a = str;
            this.f46078b = context;
            this.f46079c = str2;
            this.f46080d = i10;
            this.f46081e = notification;
            this.f46082f = z10;
            this.f46083g = interfaceC12874f;
        }

        @Override // p276lm.C7615g.a
        /* JADX INFO: renamed from: C */
        public void mo15153C(String str, boolean z10) {
            if (this.f46077a.equals(str) && z10) {
                C6959n.m29302g(this.f46078b).m29316n(this.f46079c, this.f46080d, this.f46081e);
            }
        }

        @Override // p276lm.C7615g.a
        /* JADX INFO: renamed from: U */
        public void mo15157U(String str) {
            if (this.f46077a.equals(str)) {
                C6959n.m29302g(this.f46078b).m29307c(this.f46079c, this.f46080d);
                C7615g.m31501x().m31518w(this);
            }
        }

        @Override // p276lm.C7615g.a
        /* JADX INFO: renamed from: m0 */
        public void mo15158m0(String str) {
            if (this.f46077a.equals(str)) {
                C6959n.m29302g(this.f46078b).m29307c(this.f46079c, this.f46080d);
                C7615g.m31501x().m31518w(this);
            }
        }

        @Override // p276lm.C7615g.a
        /* JADX INFO: renamed from: o */
        public void mo15159o(String str, String str2, String str3, String str4, String str5, String str6) {
        }

        @Override // p276lm.C7615g.a
        /* JADX INFO: renamed from: p */
        public void mo15160p(String str, String str2, String str3, String str4, String str5, String str6) {
        }

        @Override // p276lm.C7615g.a
        /* JADX INFO: renamed from: u */
        public void mo15161u(String str, String str2) {
            String str3;
            if (this.f46077a.equals(str)) {
                C6959n c6959nM29302g = C6959n.m29302g(this.f46078b);
                c6959nM29302g.m29307c(this.f46079c, this.f46080d);
                if ("Miss".equals(str2)) {
                    str3 = "missed";
                } else {
                    str3 = (!"Suppress".equals(str2) || this.f46082f) ? null : "voice not enabled";
                }
                InterfaceC12874f interfaceC12874f = this.f46083g.mo49319y().get(str3);
                if (interfaceC12874f != null && c6959nM29302g.m29305a()) {
                    c6959nM29302g.m29316n(interfaceC12874f.mo49295a(), interfaceC12874f.mo49298d(), C12607j.this.m48238k(this.f46078b, interfaceC12874f).m29200d());
                }
                C7615g.m31501x().m31518w(this);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Unit m48227b(InterfaceC12874f interfaceC12874f, Throwable th2) {
        C1312u0.m6902o(interfaceC12874f, C1248b.m6718a(new Map.Entry[]{new AbstractMap.SimpleEntry("notificationImageAttachmentError", th2.toString())}));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Unit m48228c(InterfaceC12874f interfaceC12874f, Throwable th2) {
        C1312u0.m6903p(interfaceC12874f, C1248b.m6718a(new Map.Entry[]{new AbstractMap.SimpleEntry("notificationImageAttachmentError", th2.toString())}));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Unit m48230e(C6956k.c cVar, InterfaceC12874f interfaceC12874f, Bitmap bitmap) {
        cVar.m29178i(bitmap);
        C1312u0.m6903p(interfaceC12874f, C1248b.m6718a(new Map.Entry[]{new AbstractMap.SimpleEntry("notificationImageAttachmentError", BuildConfig.FLAVOR)}));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Unit m48231f(RichPushNotificationMedia richPushNotificationMedia, C6956k.c cVar, C6956k.f fVar, InterfaceC12874f interfaceC12874f, Bitmap bitmap) {
        Options options = richPushNotificationMedia.getOptions();
        if (options != null && options.getHidePrimaryImageInExpandedView()) {
            cVar.m29177h(null);
        }
        fVar.m29216u(bitmap);
        C1312u0.m6902o(interfaceC12874f, C1248b.m6718a(new Map.Entry[]{new AbstractMap.SimpleEntry("notificationImageAttachmentError", BuildConfig.FLAVOR)}));
        return Unit.f28062a;
    }

    @NonNull
    /* JADX INFO: renamed from: m */
    public static Intent m48235m(Context context, InterfaceC12874f interfaceC12874f, NotificationAction notificationAction) {
        Intent intent = new Intent(context, (Class<?>) NotificationActionBroadcastReceiver.class);
        intent.setData(Uri.parse("roblox://action/" + interfaceC12874f.mo49295a() + "/" + notificationAction.getId()));
        intent.putExtra("extra-action-id", notificationAction.getId());
        intent.putExtra("extra-action-url", notificationAction.getPostUrl());
        intent.putExtra("extra-action-body", notificationAction.getPostPayload());
        intent.putExtra("extra-notification-request-code", interfaceC12874f.mo49298d());
        intent.putExtra("extra-notification-tag", interfaceC12874f.mo49295a());
        intent.putExtra("extra-notification-group-id", interfaceC12874f.getGroupId());
        intent.putExtra("EXTRA_NOTIFICATION_ID", interfaceC12874f.getId());
        intent.putExtra("EXTRA_NOTIFICATION_TYPE", interfaceC12874f.mo49297c());
        intent.putExtra("EXTRA_NOTIFICATION_VERSION", interfaceC12874f.mo49309o());
        intent.putExtra("EXTRA_NOTIFICATION_LOGGING_FIELDS", interfaceC12874f.mo49302h());
        return intent;
    }

    @NonNull
    /* JADX INFO: renamed from: n */
    public static Intent m48236n(Context context, InterfaceC12874f interfaceC12874f, NotificationAction notificationAction) {
        Intent intent = new Intent("push_notification_opened");
        intent.setClass(context, ActivitySplash.class);
        intent.setData(Uri.parse(notificationAction.getDeeplink()));
        intent.putExtra("STARTED_FOR_INTENT_KEY", StartedForEnum.LOADED_FROM_PUSH_NOTIFICATION);
        intent.putExtra("EXTRA_NOTIFICATION_ID", interfaceC12874f.getId());
        intent.putExtra("EXTRA_INTENT_ACTION_TYPE_CODE", 3);
        intent.putExtra("EXTRA_NOTIFICATION_TYPE", interfaceC12874f.mo49297c());
        intent.putExtra("EXTRA_NOTIFICATION_LINK_ON_INTERACTION", notificationAction.getDeeplink());
        intent.putExtra("EXTRA_NOTIFICATION_VERSION", interfaceC12874f.mo49309o());
        intent.putExtra("EXTRA_NOTIFICATION_LOGGING_FIELDS", interfaceC12874f.mo49302h());
        intent.putExtra("extra-notification-tag", interfaceC12874f.mo49295a());
        intent.putExtra("extra-notification-request-code", interfaceC12874f.mo49298d());
        intent.putExtra("extra-notification-group-id", interfaceC12874f.getGroupId());
        if (notificationAction.getPostUrl() != null) {
            intent.putExtra("extra-action-id", notificationAction.getId());
            intent.putExtra("extra-action-url", notificationAction.getPostUrl());
            intent.putExtra("extra-action-body", notificationAction.getPostPayload());
        }
        return intent;
    }

    @Override // p534wj.InterfaceC12600c
    /* JADX INFO: renamed from: a */
    public void mo48226a(final Context context, final InterfaceC12874f interfaceC12874f) {
        if (context == null || interfaceC12874f == null) {
            return;
        }
        if (C1336h.m7066a().mo7197S4() && "Heartbeat".equals(interfaceC12874f.mo49297c())) {
            return;
        }
        if (!C1336h.m7066a().mo7400v0() || m48246u(context, interfaceC12874f)) {
            if (CallingHandler.isCallingEnabled() && "VoiceCallReceived".equals(interfaceC12874f.mo49297c())) {
                if (C1250b1.m6809q0()) {
                    return;
                }
                CallingHandler.onIncomingCallPush(context, interfaceC12874f.mo49312r(), interfaceC12874f.getTitle());
                return;
            }
            final C6956k.f fVarM48238k = m48238k(context, interfaceC12874f);
            if (!C1250b1.m6809q0() && "CallReceived".equals(interfaceC12874f.mo49297c())) {
                if (C3054a.m16094m()) {
                    m48242q(context, fVarM48238k, interfaceC12874f);
                    return;
                }
                C6560k0 c6560k0M27911s = C6560k0.m27911s(context.getApplicationContext());
                c6560k0M27911s.m27922K(new a(context, fVarM48238k, interfaceC12874f, c6560k0M27911s));
                c6560k0M27911s.m27926O();
                return;
            }
            final RichPushNotificationMedia richPushNotificationMediaMo49316v = interfaceC12874f.mo49316v();
            if (richPushNotificationMediaMo49316v != null) {
                C13282b.f48598a.m50754c(context, richPushNotificationMediaMo49316v.getPrimaryImage(), richPushNotificationMediaMo49316v.getSecondaryImage(), 5000L, new Function1() { // from class: wj.d
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return this.f46055a.m48243r(richPushNotificationMediaMo49316v, fVarM48238k, interfaceC12874f, context, (C13281a) obj);
                    }
                });
                return;
            }
            Consumer<Bitmap> consumer = new Consumer() { // from class: wj.e
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f46060a.m48244s(fVarM48238k, context, interfaceC12874f, (Bitmap) obj);
                }
            };
            if (interfaceC12874f.mo49311q() == EnumC12873e.user) {
                C10742b0.f39781a.m42248c(context, interfaceC12874f.mo49290C(), consumer);
            } else {
                C10742b0.f39781a.m42247b(context, interfaceC12874f.mo49289B(), consumer);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m48237j(Context context, InterfaceC12874f interfaceC12874f, C6956k.f fVar) {
        for (NotificationAction notificationAction : interfaceC12874f.mo49315u()) {
            int iHash = Objects.hash(Integer.valueOf(interfaceC12874f.mo49298d()), notificationAction.getId());
            boolean zIsEmpty = TextUtils.isEmpty(notificationAction.getDeeplink());
            boolean z10 = !zIsEmpty;
            C6956k.a.C14120a c14120a = new C6956k.a.C14120a(0, notificationAction.getLabel(), !zIsEmpty ? PendingIntent.getActivity(context, iHash, m48236n(context, interfaceC12874f, notificationAction), 201326592) : PendingIntent.getBroadcast(context, iHash, m48235m(context, interfaceC12874f, notificationAction), 201326592));
            c14120a.m29172e(notificationAction.getRequireUnlock());
            c14120a.m29173f(z10);
            fVar.m29198b(c14120a.m29169b());
        }
    }

    /* JADX INFO: renamed from: k */
    public final C6956k.f m48238k(Context context, InterfaceC12874f interfaceC12874f) {
        C6956k.f fVar = new C6956k.f(context, m48240o(context, interfaceC12874f));
        fVar.m29207l(interfaceC12874f.mo49301g(context));
        fVar.m29211p(interfaceC12874f.mo49308n(context));
        fVar.m29187A(interfaceC12874f.mo49314t());
        fVar.m29195I(interfaceC12874f.getVisibility());
        fVar.m29189C(interfaceC12874f.mo49303i(context));
        fVar.m29209n(interfaceC12874f.getTitle());
        fVar.m29208m(interfaceC12874f.getBody());
        fVar.m29202g(true);
        fVar.m29219x(interfaceC12874f.mo49300f());
        fVar.m29190D(interfaceC12874f.mo49318x(context));
        fVar.m29220y(interfaceC12874f.mo49299e());
        m48237j(context, interfaceC12874f, fVar);
        fVar.m29214s(interfaceC12874f.getGroupId());
        if (interfaceC12874f.mo49304j()) {
            String string = context.getString(C1303r0.f5413O0);
            fVar.m29198b(new C6956k.a.C14120a(C1288m0.f5212b, string, m48241p(context, interfaceC12874f)).m29168a(new C6965t.d("key_reply_message").m29378b(string).m29377a()).m29171d(true).m29169b());
        }
        fVar.m29191E(new C6956k.d().m29184h(interfaceC12874f.getBody()));
        return fVar;
    }

    /* JADX INFO: renamed from: l */
    public final Intent m48239l(Context context, InterfaceC12874f interfaceC12874f, long j10, String str, String str2, String str3) {
        String str4;
        if (str2 != null) {
            str4 = String.format(Locale.ROOT, "roblox://placeId=%d&reservedServerAccessCode=%s&callId=%s", Long.valueOf(j10), str2, str3);
        } else {
            str4 = str != null ? String.format(Locale.ROOT, "roblox://placeId=%d&gameInstanceId=%s&callId=%s", Long.valueOf(j10), str, str3) : String.format(Locale.ROOT, "roblox://placeId=%d&callId=%s", Long.valueOf(j10), str3);
        }
        Intent intent = new Intent("push_notification_action");
        intent.setClass(context, ActivitySplash.class);
        intent.setData(Uri.parse(str4));
        intent.putExtra("STARTED_FOR_INTENT_KEY", StartedForEnum.LOADED_FROM_PUSH_NOTIFICATION);
        intent.putExtra("EXTRA_NOTIFICATION_ID", interfaceC12874f.getId());
        intent.putExtra("EXTRA_INTENT_ACTION_TYPE_CODE", 3);
        intent.putExtra("EXTRA_NOTIFICATION_TYPE", interfaceC12874f.mo49297c());
        intent.putExtra("EXTRA_NOTIFICATION_LINK_ON_INTERACTION", str4);
        intent.putExtra("EXTRA_NOTIFICATION_VERSION", interfaceC12874f.mo49309o());
        intent.putExtra("EXTRA_NOTIFICATION_LOGGING_FIELDS", interfaceC12874f.mo49302h());
        return intent;
    }

    /* JADX INFO: renamed from: o */
    public final String m48240o(Context context, InterfaceC12874f interfaceC12874f) {
        return (C1336h.m7066a().mo7400v0() && interfaceC12874f.mo49317w()) ? EnumC12870b.f47181x.getId() : C10758r.m42311k().m42315C(context, interfaceC12874f);
    }

    /* JADX INFO: renamed from: p */
    public final PendingIntent m48241p(Context context, InterfaceC12874f interfaceC12874f) {
        Intent intent = new Intent(context, (Class<?>) SendrChatMessageReplyHandler.class);
        intent.setAction("chat_message_replied");
        if (C1336h.m7066a().mo7430z2()) {
            intent.putExtra("EXTRA_CONVERSATION_ID", interfaceC12874f.mo49320z());
        } else {
            intent.putExtra("EXTRA_CONVERSATION_ID", interfaceC12874f.mo49310p());
        }
        intent.putExtra("tag", interfaceC12874f.mo49295a());
        intent.putExtra("EXTRA_MESSAGE_ID", interfaceC12874f.mo49288A());
        intent.putExtra("EXTRA_CONVERSATION_TITLE", interfaceC12874f.getTitle());
        intent.putExtra("EXTRA_NOTIFICATION_ID", interfaceC12874f.getId());
        intent.putExtra("EXTRA_NOTIFICATION_VERSION", interfaceC12874f.mo49309o());
        intent.putExtra("EXTRA_NOTIFICATION_LOGGING_FIELDS", interfaceC12874f.mo49302h());
        return PendingIntent.getBroadcast(context, interfaceC12874f.mo49298d(), intent, 301989888);
    }

    /* JADX INFO: renamed from: q */
    public final void m48242q(Context context, C6956k.f fVar, InterfaceC12874f interfaceC12874f) {
        String str;
        String str2;
        String str3;
        int i10;
        int i11;
        Context context2;
        String str4;
        long j10;
        Intent intentM15815b;
        PendingIntent broadcast;
        if (!C1336h.m7066a().mo7299g4()) {
            C9721q.m38948h("Sendr1PushNotificationHandler", "EnableAndroidCallPushNotification=false, dropping incoming call push.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(interfaceC12874f.mo49312r());
            String string = jSONObject.getString("CallId");
            String string2 = jSONObject.getString("InstanceId");
            String string3 = jSONObject.getString("ReservedServerAccessCode");
            long j11 = jSONObject.getLong("CallerId");
            String string4 = jSONObject.getString("CallerCombinedName");
            long j12 = jSONObject.getLong("CalleeId");
            String string5 = jSONObject.getString("CalleeCombinedName");
            long j13 = jSONObject.getLong("PlaceId");
            long j14 = jSONObject.getLong("CreatedUtc");
            boolean z10 = jSONObject.getBoolean("IsCalleeMicEnabled");
            String strMo49295a = interfaceC12874f.mo49295a();
            int iMo49298d = interfaceC12874f.mo49298d();
            Intent intentM15814a = CallActionReceiver.m15814a(context, string, strMo49295a, iMo49298d);
            PendingIntent broadcast2 = PendingIntent.getBroadcast(context, iMo49298d, intentM15814a, 201326592);
            if (z10) {
                str3 = strMo49295a;
                i11 = 201326592;
                i10 = iMo49298d;
                context2 = context;
                intentM15815b = m48239l(context2, interfaceC12874f, j13, string2, string3, string);
                str = string2;
                str2 = string3;
                str4 = string;
                j10 = j13;
                broadcast = PendingIntent.getActivity(context2, i10, intentM15815b, 201326592);
            } else {
                str = string2;
                str2 = string3;
                str3 = strMo49295a;
                i10 = iMo49298d;
                i11 = 201326592;
                context2 = context;
                str4 = string;
                j10 = j13;
                intentM15815b = CallActionReceiver.m15815b(context2, str4, str3, i10);
                broadcast = PendingIntent.getBroadcast(context2, i10, intentM15815b, 201326592);
            }
            PendingIntent pendingIntent = broadcast;
            Intent intent = intentM15815b;
            Context context3 = context2;
            PendingIntent activity = PendingIntent.getActivity(context3, i10, IncomingCallActivity.m15152H1(context3, intent, intentM15814a, j11, string4, z10), i11);
            fVar.m29191E(C6956k.g.m29226h(new C6963r.c().m29359f(string4).m29354a(), broadcast2, pendingIntent).m29233o(context3.getResources().getColor(C1282k0.f5184c)).m29234p(context3.getResources().getColor(C1282k0.f5185d)));
            fVar.m29207l(activity);
            fVar.m29213r(activity, true);
            fVar.m29194H(C10754n.f39808b);
            Notification notificationM29200d = fVar.m29200d();
            if (interfaceC12874f.mo49299e()) {
                notificationM29200d.flags |= 36;
            }
            C7615g.m31501x().m31502g(new b(str3, context, str3, i10, notificationM29200d, z10, interfaceC12874f));
            C7615g.m31501x().m31516u(str4, j11, string4, j12, string5, j10, str, str2, j14, z10, interfaceC12874f.getId());
        } catch (JSONException e10) {
            C9721q.m38946f("Sendr1PushNotificationHandler", "Call receive notification parse exception.", e10);
        }
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Unit m48243r(final RichPushNotificationMedia richPushNotificationMedia, final C6956k.f fVar, final InterfaceC12874f interfaceC12874f, Context context, C13281a c13281a) {
        final C6956k.c cVar = new C6956k.c();
        c13281a.m50751b(new Function1() { // from class: wj.f
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12607j.m48231f(richPushNotificationMedia, cVar, fVar, interfaceC12874f, (Bitmap) obj);
            }
        }, new Function1() { // from class: wj.g
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12607j.m48227b(interfaceC12874f, (Throwable) obj);
            }
        });
        c13281a.m50750a(new Function1() { // from class: wj.h
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12607j.m48230e(cVar, interfaceC12874f, (Bitmap) obj);
            }
        }, new Function1() { // from class: wj.i
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12607j.m48228c(interfaceC12874f, (Throwable) obj);
            }
        });
        fVar.m29191E(cVar);
        C6959n.m29302g(context).m29316n(interfaceC12874f.mo49295a(), interfaceC12874f.mo49298d(), fVar.m29200d());
        m48245t(context, interfaceC12874f.getGroupId(), m48240o(context, interfaceC12874f), interfaceC12874f);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ void m48244s(C6956k.f fVar, Context context, InterfaceC12874f interfaceC12874f, Bitmap bitmap) {
        if (bitmap != null) {
            fVar.m29216u(bitmap);
        }
        C6959n.m29302g(context).m29316n(interfaceC12874f.mo49295a(), interfaceC12874f.mo49298d(), fVar.m29200d());
        m48245t(context, interfaceC12874f.getGroupId(), m48240o(context, interfaceC12874f), interfaceC12874f);
    }

    /* JADX INFO: renamed from: t */
    public final void m48245t(Context context, String str, String str2, InterfaceC12874f interfaceC12874f) {
        NotificationManager notificationManager;
        StatusBarNotification[] activeNotifications;
        if (TextUtils.isEmpty(str) || (notificationManager = (NotificationManager) context.getSystemService("notification")) == null || (activeNotifications = notificationManager.getActiveNotifications()) == null) {
            return;
        }
        C6956k.h hVar = new C6956k.h();
        int i10 = 0;
        for (StatusBarNotification statusBarNotification : activeNotifications) {
            Notification notification = statusBarNotification.getNotification();
            if (notification != null && str.equals(C6956k.m29155b(notification)) && !C6956k.m29156c(notification) && (i10 = i10 + 1) <= 2) {
                CharSequence charSequence = notification.extras.getCharSequence("android.title");
                hVar.m29249h(charSequence != null ? charSequence.toString() : BuildConfig.FLAVOR);
            }
        }
        C6959n c6959nM29302g = C6959n.m29302g(context);
        String str3 = "summary_" + str;
        if (i10 < 1) {
            c6959nM29302g.m29307c(str3, 0);
            return;
        }
        String string = context.getString(C1303r0.f5430W0, String.valueOf(i10));
        String string2 = context.getString(C1303r0.f5428V0, String.valueOf(i10));
        hVar.m29250i(string);
        c6959nM29302g.m29316n(str3, 0, new C6956k.f(context, str2).m29189C(interfaceC12874f.mo49303i(context)).m29209n(string).m29208m(string2).m29214s(str).m29215t(true).m29191E(hVar).m29200d());
    }

    /* JADX INFO: renamed from: u */
    public final boolean m48246u(Context context, InterfaceC12874f interfaceC12874f) {
        if (!interfaceC12874f.mo49317w()) {
            return true;
        }
        NotificationChannel notificationChannelM29311i = C6959n.m29302g(context).m29311i(C10758r.m42311k().m42315C(context, interfaceC12874f));
        return notificationChannelM29311i == null || notificationChannelM29311i.getImportance() > 0;
    }
}
