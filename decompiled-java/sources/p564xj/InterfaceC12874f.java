package p564xj;

import android.app.PendingIntent;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.roblox.client.datastructures.NameValuePair;
import com.roblox.client.pushnotification.p051v2.model.NotificationAction;
import com.roblox.client.pushnotification.p051v2.model.PayloadNotificationChannel;
import com.roblox.client.pushnotification.p051v2.richpushnotifications.RichPushNotificationMedia;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: xj.f */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC12874f {
    /* JADX INFO: renamed from: A */
    String mo49288A();

    /* JADX INFO: renamed from: B */
    String mo49289B();

    /* JADX INFO: renamed from: C */
    long mo49290C();

    /* JADX INFO: renamed from: a */
    String mo49295a();

    /* JADX INFO: renamed from: b */
    List<NameValuePair> mo49296b();

    /* JADX INFO: renamed from: c */
    String mo49297c();

    /* JADX INFO: renamed from: d */
    int mo49298d();

    /* JADX INFO: renamed from: e */
    boolean mo49299e();

    /* JADX INFO: renamed from: f */
    int mo49300f();

    /* JADX INFO: renamed from: g */
    PendingIntent mo49301g(Context context);

    String getBody();

    String getGroupId();

    String getId();

    String getTitle();

    int getVisibility();

    /* JADX INFO: renamed from: h */
    Bundle mo49302h();

    /* JADX INFO: renamed from: i */
    int mo49303i(Context context);

    /* JADX INFO: renamed from: j */
    boolean mo49304j();

    /* JADX INFO: renamed from: k */
    boolean mo49305k();

    /* JADX INFO: renamed from: l */
    PayloadNotificationChannel mo49306l();

    /* JADX INFO: renamed from: m */
    String mo49307m();

    /* JADX INFO: renamed from: n */
    PendingIntent mo49308n(Context context);

    /* JADX INFO: renamed from: o */
    String mo49309o();

    /* JADX INFO: renamed from: p */
    long mo49310p();

    /* JADX INFO: renamed from: q */
    EnumC12873e mo49311q();

    /* JADX INFO: renamed from: r */
    String mo49312r();

    /* JADX INFO: renamed from: s */
    String mo49313s();

    /* JADX INFO: renamed from: t */
    int mo49314t();

    /* JADX INFO: renamed from: u */
    List<NotificationAction> mo49315u();

    /* JADX INFO: renamed from: v */
    RichPushNotificationMedia mo49316v();

    /* JADX INFO: renamed from: w */
    boolean mo49317w();

    /* JADX INFO: renamed from: x */
    Uri mo49318x(Context context);

    /* JADX INFO: renamed from: y */
    Map<String, InterfaceC12874f> mo49319y();

    /* JADX INFO: renamed from: z */
    String mo49320z();
}
