package p422rj;

import android.content.Context;
import p340ok.C9721q;
import p480uj.C11709a;
import p480uj.C11732m;
import p480uj.FriendRequestAcceptedNotification;
import p480uj.FriendRequestReceivedNotification;
import p480uj.InterfaceC11728j0;
import p480uj.PrivateMessageNotification;
import p480uj.PushNotificationMetadata;

/* JADX INFO: renamed from: rj.i */
/* JADX INFO: loaded from: classes2.dex */
public class C10749i {
    /* JADX INFO: renamed from: a */
    public final C11732m m42285a(PushNotificationMetadata pushNotificationMetadata) {
        try {
            return new C11732m(pushNotificationMetadata);
        } catch (C10748h e10) {
            C9721q.m38944d(e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC10750j m42286b(PushNotificationMetadata pushNotificationMetadata, InterfaceC11728j0 interfaceC11728j0) {
        String notificationType;
        if (pushNotificationMetadata == null || (notificationType = pushNotificationMetadata.getNotificationType()) == null) {
            return null;
        }
        if ("FriendRequestAccepted".equals(notificationType) || "FriendRequestReceived".equals(notificationType) || "PrivateMessageReceived".equals(notificationType)) {
            return C10761u.m42345c().m42348d(notificationType);
        }
        if (interfaceC11728j0 == null || !"ChatNewMessage".equals(notificationType)) {
            return null;
        }
        return m42288d((C11732m) interfaceC11728j0);
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC11728j0 m42287c(PushNotificationMetadata pushNotificationMetadata) {
        String notificationType;
        if (pushNotificationMetadata == null || (notificationType = pushNotificationMetadata.getNotificationType()) == null) {
            return null;
        }
        try {
            if ("FriendRequestAccepted".equals(notificationType)) {
                return new FriendRequestAcceptedNotification(pushNotificationMetadata);
            }
            if ("FriendRequestReceived".equals(notificationType)) {
                return new FriendRequestReceivedNotification(pushNotificationMetadata);
            }
            if ("PrivateMessageReceived".equals(notificationType)) {
                return new PrivateMessageNotification(pushNotificationMetadata);
            }
            if ("ChatNewMessage".equals(notificationType)) {
                return m42285a(pushNotificationMetadata);
            }
            return null;
        } catch (C10748h e10) {
            C9721q.m38944d(e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC10750j m42288d(C11732m c11732m) {
        return C10761u.m42345c().m42349e(c11732m.getCategory(), c11732m.getConversationId());
    }

    @Deprecated
    /* JADX INFO: renamed from: e */
    public void m42289e(Context context, String str, long j10, String str2, boolean z10) {
        C11709a c11709a = new C11709a(str, j10, str2, z10);
        m42292h(c11709a, context, m42288d(c11709a));
    }

    /* JADX INFO: renamed from: f */
    public void m42290f(Context context, String str, String str2, String str3, boolean z10) {
        C11709a c11709a = new C11709a(str, str2, str3, z10);
        m42292h(c11709a, context, m42288d(c11709a));
    }

    /* JADX INFO: renamed from: g */
    public void m42291g(PushNotificationMetadata pushNotificationMetadata, Context context) {
        InterfaceC11728j0 interfaceC11728j0M42287c = m42287c(pushNotificationMetadata);
        m42292h(interfaceC11728j0M42287c, context, m42286b(pushNotificationMetadata, interfaceC11728j0M42287c));
    }

    /* JADX INFO: renamed from: h */
    public void m42292h(InterfaceC11728j0 interfaceC11728j0, Context context, InterfaceC10750j interfaceC10750j) {
        if (interfaceC11728j0 == null || interfaceC10750j == null) {
            return;
        }
        interfaceC10750j.mo42226c(context, interfaceC11728j0);
    }
}
