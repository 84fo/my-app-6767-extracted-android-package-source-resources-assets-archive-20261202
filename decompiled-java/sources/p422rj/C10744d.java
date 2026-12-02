package p422rj;

import android.content.Context;
import org.json.JSONException;
import p340ok.C9711g;
import p480uj.PushCategoryExpireMessageNotification;
import p480uj.PushNotificationMetadata;

/* JADX INFO: renamed from: rj.d */
/* JADX INFO: loaded from: classes2.dex */
public class C10744d {
    /* JADX INFO: renamed from: a */
    public final long m42262a(String str) {
        return C9711g.m38924a(str);
    }

    /* JADX INFO: renamed from: b */
    public void m42263b(PushNotificationMetadata pushNotificationMetadata, Context context) {
        PushCategoryExpireMessageNotification pushCategoryExpireMessageNotificationM42264c = m42264c(pushNotificationMetadata);
        if (pushCategoryExpireMessageNotificationM42264c != null) {
            String strM42268g = m42268g(pushCategoryExpireMessageNotificationM42264c);
            String strM42267f = m42267f(pushCategoryExpireMessageNotificationM42264c);
            if (strM42267f == null || strM42268g == null) {
                return;
            }
            long jM42262a = m42262a(strM42267f);
            switch (strM42268g) {
                case "FriendRequestAccepted":
                case "PrivateMessageReceived":
                case "FriendRequestReceived":
                    m42269h(m42266e(strM42268g), context, jM42262a);
                    break;
                case "ChatNewMessage":
                    m42269h(m42265d(pushCategoryExpireMessageNotificationM42264c.getCategory()), context, jM42262a);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public PushCategoryExpireMessageNotification m42264c(PushNotificationMetadata pushNotificationMetadata) {
        try {
            return new PushCategoryExpireMessageNotification(pushNotificationMetadata);
        } catch (JSONException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC10750j m42265d(String str) {
        return C10761u.m42345c().m42347b(str);
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC10750j m42266e(String str) {
        return C10761u.m42345c().m42348d(str);
    }

    /* JADX INFO: renamed from: f */
    public final String m42267f(PushCategoryExpireMessageNotification pushCategoryExpireMessageNotification) {
        if (pushCategoryExpireMessageNotification != null) {
            return pushCategoryExpireMessageNotification.getRevokedUpToDate();
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final String m42268g(PushCategoryExpireMessageNotification pushCategoryExpireMessageNotification) {
        if (pushCategoryExpireMessageNotification != null) {
            return pushCategoryExpireMessageNotification.getRevokedNotificationType();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public void m42269h(InterfaceC10750j interfaceC10750j, Context context, long j10) {
        if (interfaceC10750j != null) {
            interfaceC10750j.mo42227d(context, j10);
        }
    }
}
