package p422rj;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import bh.C1288m0;
import bh.C1303r0;
import bi.C1336h;
import com.roblox.client.pushnotification.notificationreceivers.ChatMessageNotificationReceiver;
import java.util.ArrayList;
import java.util.List;
import p235k2.C6956k;
import p235k2.C6965t;
import p480uj.C11709a;
import p480uj.C11732m;

/* JADX INFO: renamed from: rj.c */
/* JADX INFO: loaded from: classes2.dex */
public class C10743c extends AbstractC10741b<C11732m> {

    /* JADX INFO: renamed from: c */
    public static String f39804c = "key_reply_message";

    /* JADX INFO: renamed from: b */
    public long f39805b;

    public C10743c(long j10) {
        this.f39805b = j10;
    }

    /* JADX INFO: renamed from: B */
    public static CharSequence m42250B(Intent intent) {
        Bundle bundleM29364j = C6965t.m29364j(intent);
        if (bundleM29364j != null) {
            return bundleM29364j.getCharSequence(f39804c);
        }
        return null;
    }

    /* JADX INFO: renamed from: A */
    public final String m42251A() {
        C11732m c11732mM42235m = m42235m();
        if (c11732mM42235m != null) {
            return m42260y(c11732mM42235m);
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public final PendingIntent m42252C(C11732m c11732m, Context context) {
        if (c11732m == null) {
            return null;
        }
        Intent intent = new Intent(context, (Class<?>) ChatMessageNotificationReceiver.class);
        intent.setAction("chat_message_replied");
        if (C1336h.m7066a().mo7430z2()) {
            intent.putExtra("EXTRA_CONVERSATION_ID", c11732m.getConversationGuid());
        } else {
            intent.putExtra("EXTRA_CONVERSATION_ID", c11732m.getConversationId());
        }
        intent.putExtra("EXTRA_CATEGORY", c11732m.getCategory());
        intent.putExtra("EXTRA_CONVERSATION_TITLE", c11732m.getConversationTitle());
        intent.putExtra("EXTRA_NOTIFICATION_ID", c11732m.getNotificationId());
        intent.putExtra("EXTRA_MESSAGE_ID", c11732m.getMessageId());
        return PendingIntent.getBroadcast(context, (int) c11732m.getConversationId(), intent, 301989888);
    }

    @Override // p480uj.C11741v.a
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public boolean mo42258b(C11732m c11732m, C11732m c11732m2) {
        return c11732m.getMessageId() == c11732m2.getMessageId();
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public Intent mo42243u(Intent intent, C11732m c11732m) {
        intent.putExtra("EXTRA_CONVERSATION_ID", this.f39805b);
        intent.putExtra("EXTRA_CATEGORY", c11732m.getCategory());
        return intent;
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public Intent mo42244v(Intent intent, C11732m c11732m) {
        intent.putExtra("EXTRA_CONVERSATION_ID", this.f39805b);
        intent.putExtra("EXTRA_CATEGORY", c11732m.getCategory());
        return intent;
    }

    @Override // p422rj.AbstractC10741b, p422rj.InterfaceC10750j
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void mo42226c(Context context, C11732m c11732m) {
        this.f39780a.m45460g("FAILURE_NOTIFICATION_ID");
        super.mo42226c(context, c11732m);
    }

    /* JADX INFO: renamed from: H */
    public final C6956k.f m42257H(Context context, C6956k.f fVar, String str, boolean z10) {
        String str2 = String.format(context.getString(C1303r0.f5420R0), str);
        if (z10) {
            str2 = String.format(context.getString(C1303r0.f5418Q0), str);
        }
        fVar.m29208m(str2);
        fVar.m29216u(null);
        fVar.m29209n(context.getString(C1303r0.f5416P0));
        fVar.m29191E(new C6956k.d().m29184h(str2));
        return fVar;
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: h */
    public C6956k.f mo42230h(Context context, boolean z10, Bitmap bitmap) {
        C6956k.f fVarMo42230h = super.mo42230h(context, z10, bitmap);
        C11732m c11732mM42235m = m42235m();
        if (c11732mM42235m instanceof C11709a) {
            return m42257H(context, fVarMo42230h, c11732mM42235m.getConversationTitle(), ((C11709a) c11732mM42235m).getIsChatMessageModerated());
        }
        fVarMo42230h.m29208m(m42251A());
        return m42259x(context, fVarMo42230h);
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: k */
    public String mo42233k(int i10) {
        return i10 == 2 ? "chat_message_received" : "chat_message_cleared";
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: l */
    public Class<?> mo42234l() {
        return ChatMessageNotificationReceiver.class;
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: n */
    public String mo42236n(Context context) {
        return m42261z(this.f39780a.m45456c());
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: o */
    public int mo42237o() {
        return (int) this.f39805b;
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: p */
    public String mo42238p(Context context) {
        return m42235m().getConversationTitle();
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: q */
    public String mo42239q() {
        return "ChatNewMessage";
    }

    @Override // p422rj.AbstractC10741b
    /* JADX INFO: renamed from: r */
    public long mo42240r() {
        return ((C11732m) this.f39780a.m45455b(0)).getSenderId();
    }

    /* JADX INFO: renamed from: x */
    public final C6956k.f m42259x(Context context, C6956k.f fVar) {
        String string = context.getString(C1303r0.f5413O0);
        fVar.m29198b(new C6956k.a.C14120a(C1288m0.f5212b, string, m42252C(m42235m(), context)).m29168a(new C6965t.d(f39804c).m29378b(string).m29377a()).m29171d(true).m29169b());
        return fVar;
    }

    /* JADX INFO: renamed from: y */
    public final String m42260y(C11732m c11732m) {
        if (c11732m.getConversationType().equals("OneToOneConversation")) {
            return c11732m.getMessageContent();
        }
        return c11732m.getSenderName() + ": " + c11732m.getMessageContent();
    }

    /* JADX INFO: renamed from: z */
    public final String m42261z(List<C11732m> list) {
        ArrayList arrayList = new ArrayList(list);
        String strM42260y = null;
        if (arrayList.size() > 0) {
            for (int i10 = r5 - 1; i10 >= 0; i10--) {
                C11732m c11732m = (C11732m) arrayList.get(i10);
                if (!(c11732m instanceof C11709a)) {
                    strM42260y = strM42260y == null ? m42260y(c11732m) : m42260y(c11732m) + "\n" + strM42260y;
                }
            }
        }
        return strM42260y;
    }
}
