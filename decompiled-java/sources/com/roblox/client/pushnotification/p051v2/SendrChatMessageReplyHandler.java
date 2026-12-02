package com.roblox.client.pushnotification.p051v2;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.pushnotification.p051v2.SendrChatMessageReplyHandler;
import p340ok.C9721q;
import p422rj.C10743c;
import p422rj.C10749i;
import p505vj.AbstractC12118h;
import p533wi.C12596f;

/* JADX INFO: loaded from: classes2.dex */
public class SendrChatMessageReplyHandler extends AbstractC12118h {
    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m15819k(Context context, String str, String str2, String str3, String str4, boolean z10) {
        new C10749i().m42290f(context, "ChatNewMessage_" + str, str2, str3, z10);
        C9721q.m38945e("rbx.push", "Failed to send Chat Message");
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m15820l(Context context, long j10, long j11, String str, String str2, boolean z10) {
        new C10749i().m42289e(context, "ChatNewMessage_" + j10, j11, str, z10);
        C9721q.m38945e("rbx.push", "Failed to send Chat Message");
    }

    @Override // p505vj.AbstractC12118h
    /* JADX INFO: renamed from: j */
    public Intent mo15821j(Context context, Intent intent, Intent intent2) {
        intent.putExtra("EXTRA_NOTIFICATION_TYPE", "ChatNewMessage");
        intent.putExtra("EXTRA_CONVERSATION_ID", intent2.getLongExtra("EXTRA_CONVERSATION_ID", -1L));
        return intent;
    }

    @Deprecated
    /* JADX INFO: renamed from: m */
    public final void m15822m(long j10, String str) {
        C9721q.m38949i("rbx.push", "In markChatNotificationAsRead(), conversationId: " + j10 + " ,messageId: " + str);
        C12596f.m48207c(j10, null);
    }

    /* JADX INFO: renamed from: n */
    public final void m15823n(String str, String str2) {
        C9721q.m38949i("rbx.push", "In markChatNotificationAsRead(), conversationGuid: " + str + " ,messageId: " + str2);
        C12596f.m48207c(-1L, str);
    }

    @Deprecated
    /* JADX INFO: renamed from: o */
    public final void m15824o(final long j10, String str, final Context context, final long j11, final String str2) {
        C12596f.m48208d(j10, null, str, new C12596f.a() { // from class: wj.l
            @Override // p533wi.C12596f.a
            /* JADX INFO: renamed from: a */
            public final void mo48209a(String str3, boolean z10) {
                SendrChatMessageReplyHandler.m15820l(context, j11, j10, str2, str3, z10);
            }
        });
    }

    @Override // p505vj.AbstractC12118h, bh.C1321x0, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String stringExtra;
        super.onReceive(context, intent);
        if (intent == null || !"chat_message_replied".equals(intent.getAction())) {
            return;
        }
        C9721q.m38949i("rbx.push", "CMNR.onReceive() INTENT_ACTION_CHAT_MESSAGE_REPLIED");
        String stringExtra2 = intent.getStringExtra("EXTRA_MESSAGE_ID");
        long longExtra = -1;
        if (C1336h.m7066a().mo7430z2()) {
            stringExtra = intent.getStringExtra("EXTRA_CONVERSATION_ID");
        } else {
            longExtra = intent.getLongExtra("EXTRA_CONVERSATION_ID", -1L);
            stringExtra = BuildConfig.FLAVOR;
        }
        String str = stringExtra;
        String stringExtra3 = intent.getStringExtra("EXTRA_CONVERSATION_TITLE");
        String stringExtra4 = intent.getStringExtra("tag");
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.cancel(stringExtra4, stringExtra2.hashCode());
        }
        CharSequence charSequenceM42250B = C10743c.m42250B(intent);
        if (charSequenceM42250B != null) {
            if (C1336h.m7066a().mo7430z2()) {
                m15825p(str, charSequenceM42250B.toString(), context, str, stringExtra3);
                m15823n(str, stringExtra2);
            } else {
                long j10 = longExtra;
                m15824o(j10, charSequenceM42250B.toString(), context, longExtra, stringExtra3);
                m15822m(j10, stringExtra2);
            }
            m46721b("chat message replied", context, intent, true, "ChatNewMessage");
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m15825p(final String str, String str2, final Context context, final String str3, final String str4) {
        C12596f.m48208d(-1L, str, str2, new C12596f.a() { // from class: wj.k
            @Override // p533wi.C12596f.a
            /* JADX INFO: renamed from: a */
            public final void mo48209a(String str5, boolean z10) {
                SendrChatMessageReplyHandler.m15819k(context, str3, str, str4, str5, z10);
            }
        });
    }
}
