package p422rj;

import android.content.Context;
import org.json.JSONObject;
import p340ok.C9721q;
import p480uj.PushNotificationMetadata;

/* JADX INFO: renamed from: rj.k */
/* JADX INFO: loaded from: classes2.dex */
public class C10751k {
    /* JADX INFO: renamed from: a */
    public final String m42293a(PushNotificationMetadata pushNotificationMetadata) {
        if (pushNotificationMetadata != null) {
            return pushNotificationMetadata.getNotificationType();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final PushNotificationMetadata m42294b(JSONObject jSONObject) {
        try {
            return PushNotificationMetadata.m45394a(jSONObject);
        } catch (C10748h e10) {
            C9721q.m38944d(e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m42295c(Context context, PushNotificationMetadata pushNotificationMetadata, C10749i c10749i, C10745e c10745e, C10744d c10744d) {
        String strM42293a;
        if (pushNotificationMetadata == null || (strM42293a = m42293a(pushNotificationMetadata)) == null) {
            return;
        }
        if (c10749i != null && ("FriendRequestAccepted".equals(strM42293a) || "FriendRequestReceived".equals(strM42293a) || "PrivateMessageReceived".equals(strM42293a) || "ChatNewMessage".equals(strM42293a))) {
            c10749i.m42291g(pushNotificationMetadata, context);
            return;
        }
        if ("PushExpiryMessage".equals(strM42293a) && c10745e != null) {
            c10745e.m42271b(pushNotificationMetadata, context);
        } else {
            if (!"PushCategoryExpiryMessage".equals(strM42293a) || c10744d == null) {
                return;
            }
            c10744d.m42263b(pushNotificationMetadata, context);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m42296d(JSONObject jSONObject, Context context) {
        m42295c(context, m42294b(jSONObject), new C10749i(), new C10745e(), new C10744d());
    }
}
