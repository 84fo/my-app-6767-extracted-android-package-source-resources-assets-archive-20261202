package p422rj;

import android.content.Context;
import org.json.JSONException;
import p480uj.PushExpiryMessageNotification;
import p480uj.PushNotificationMetadata;

/* JADX INFO: renamed from: rj.e */
/* JADX INFO: loaded from: classes2.dex */
public class C10745e {
    /* JADX INFO: renamed from: a */
    public void m42270a(Context context, InterfaceC10750j interfaceC10750j, String str) {
        if (interfaceC10750j != null) {
            interfaceC10750j.mo42225a(context, str);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m42271b(PushNotificationMetadata pushNotificationMetadata, Context context) {
        PushExpiryMessageNotification pushExpiryMessageNotificationM42272c = m42272c(pushNotificationMetadata);
        if (pushExpiryMessageNotificationM42272c != null) {
            String strM42275f = m42275f(pushExpiryMessageNotificationM42272c);
            String strM42274e = m42274e(pushExpiryMessageNotificationM42272c);
            if (strM42275f == null || strM42274e == null) {
                return;
            }
            m42270a(context, m42273d(strM42275f), strM42274e);
        }
    }

    /* JADX INFO: renamed from: c */
    public PushExpiryMessageNotification m42272c(PushNotificationMetadata pushNotificationMetadata) {
        try {
            return new PushExpiryMessageNotification(pushNotificationMetadata);
        } catch (JSONException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC10750j m42273d(String str) {
        return C10761u.m42345c().m42348d(str);
    }

    /* JADX INFO: renamed from: e */
    public final String m42274e(PushExpiryMessageNotification pushExpiryMessageNotification) {
        if (pushExpiryMessageNotification != null) {
            return pushExpiryMessageNotification.getRevokedNotificationId();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final String m42275f(PushExpiryMessageNotification pushExpiryMessageNotification) {
        if (pushExpiryMessageNotification != null) {
            return pushExpiryMessageNotification.getRevokedNotificationType();
        }
        return null;
    }
}
