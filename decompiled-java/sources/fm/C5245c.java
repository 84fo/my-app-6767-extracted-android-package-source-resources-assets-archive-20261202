package fm;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import bi.C1336h;
import com.roblox.universalapp.messagebus.MessageBus;
import com.roblox.universalapp.messagebus.RequestHandler;
import com.roblox.universalapp.messagebus.Response;
import org.json.JSONException;
import org.json.JSONObject;
import p016an.C0213a;

/* JADX INFO: renamed from: fm.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5245c {

    /* JADX INFO: renamed from: a */
    public MessageBus f20762a;

    /* JADX INFO: renamed from: b */
    public C5258p f20763b;

    /* JADX INFO: renamed from: fm.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static C5245c f20764a = new C5245c(MessageBus.getInstance());
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Response m24302a(JSONObject jSONObject) {
        Response response = new Response();
        try {
            response.params.put(C0213a.m711q(), true);
            return response;
        } catch (JSONException e10) {
            Log.e("AccountProtocol", "Exception while handling DeviceIntegrityAvailable request: " + e10.toString());
            return response;
        }
    }

    /* JADX INFO: renamed from: d */
    public static C5245c m24304d() {
        return a.f20764a;
    }

    /* JADX INFO: renamed from: c */
    public void m24305c(Context context) {
        if (C1336h.m7066a().mo7155M3()) {
            this.f20763b.m24328h((Application) context.getApplicationContext());
        }
    }

    public C5245c(MessageBus messageBus) {
        this.f20762a = messageBus;
        messageBus.setRequestHandler(C0213a.m709o(), C0213a.m699e(), new RequestHandler() { // from class: fm.a
            @Override // com.roblox.universalapp.messagebus.RequestHandler
            public final Response run(JSONObject jSONObject) {
                return C5245c.m24302a(jSONObject);
            }
        });
        messageBus.setRequestHandler(C0213a.m709o(), C0213a.m705k(), new RequestHandler() { // from class: fm.b
            @Override // com.roblox.universalapp.messagebus.RequestHandler
            public final Response run(JSONObject jSONObject) {
                return C5252j.m24312j().m24313e(jSONObject);
            }
        });
        if (C1336h.m7066a().mo7155M3()) {
            this.f20763b = new C5258p(messageBus);
        }
    }
}
