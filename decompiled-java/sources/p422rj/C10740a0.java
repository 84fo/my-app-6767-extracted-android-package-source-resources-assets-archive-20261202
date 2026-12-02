package p422rj;

import android.content.Context;
import bh.C1312u0;
import com.appsflyer.sdk_base.referrer.Payload;
import dj.C3856b;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import p294mi.C8068c;
import p340ok.C9721q;
import p340ok.C9727w;
import p480uj.PushNotificationMetadataResponse;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import tj.C11391a;

/* JADX INFO: renamed from: rj.a0 */
/* JADX INFO: loaded from: classes2.dex */
public class C10740a0 {

    /* JADX INFO: renamed from: a */
    public b f39778a = new a();

    /* JADX INFO: renamed from: rj.a0$a */
    public class a implements b {
        public a() {
        }

        @Override // p422rj.C10740a0.b
        /* JADX INFO: renamed from: a */
        public void mo42223a(PushNotificationMetadataResponse pushNotificationMetadataResponse, Context context, String str, String str2, C10751k c10751k) {
            if (pushNotificationMetadataResponse != null) {
                JSONObject metadata = pushNotificationMetadataResponse.getMetadata();
                try {
                    c10751k.m42296d(metadata, context);
                    C1312u0.m6907t("onMetadataRetrieved", str, metadata.getString(Payload.TYPE), metadata.getString("notificationId"), str2, "0", new ArrayList());
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: rj.a0$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo42223a(PushNotificationMetadataResponse pushNotificationMetadataResponse, Context context, String str, String str2, C10751k c10751k);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Unit m42216a(String str, String str2, Integer num) {
        C1312u0.m6906s((num == null || num.intValue() != 401) ? "metadataInaccessible" : "unauthenticated", str, str2);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Unit m42217b(b bVar, Context context, String str, String str2, PushNotificationMetadataResponse pushNotificationMetadataResponse) {
        bVar.mo42223a(pushNotificationMetadataResponse, context, str, str2, new C10751k());
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: c */
    public String m42218c(Context context, String str, C10764x c10764x) {
        return c10764x.m42357a(context, str);
    }

    /* JADX INFO: renamed from: d */
    public final String m42219d(Context context) {
        return C9727w.m38985a(context);
    }

    /* JADX INFO: renamed from: e */
    public final C10764x m42220e() {
        return new C10764x();
    }

    /* JADX INFO: renamed from: f */
    public void m42221f(final Context context, C11391a c11391a, final String str, String str2, String str3, final String str4, final b bVar) {
        C9721q.m38949i("rbx.push", str + " " + str2 + " " + context);
        if (str == null || str2 == null || context == null) {
            return;
        }
        c11391a.m44521d(str, str2, str3, new Function1() { // from class: rj.y
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C10740a0.m42217b(bVar, context, str, str4, (PushNotificationMetadataResponse) obj);
            }
        }, new Function1() { // from class: rj.z
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C10740a0.m42216a(str, str4, (Integer) obj);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public void m42222g(Context context, String str) {
        if (context == null || str == null) {
            return;
        }
        C10764x c10764xM42220e = m42220e();
        String strM42218c = m42218c(context, C10758r.m42311k().m42325n(context), c10764xM42220e);
        String strM42218c2 = m42218c(context, C10758r.m42311k().m42329r(context), c10764xM42220e);
        String strM42219d = m42219d(context);
        C3856b.m19640f().m19649k(context);
        C8068c.m32873e(context);
        m42221f(context, new C11391a(), strM42218c, strM42218c2, str, strM42219d, this.f39778a);
    }
}
