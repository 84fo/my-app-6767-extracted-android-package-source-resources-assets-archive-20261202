package p421ri;

import al.AbstractC0201a;
import al.C0202b;
import com.roblox.client.realtime.RealtimeService;
import org.json.JSONException;
import org.json.JSONObject;
import p015ak.C0198b;
import p340ok.C9721q;

/* JADX INFO: renamed from: ri.m */
/* JADX INFO: loaded from: classes2.dex */
public class C10735m extends C0202b {

    /* JADX INFO: renamed from: ri.m$a */
    public class a implements C0202b.a {
        @Override // al.C0202b.a
        /* JADX INFO: renamed from: a */
        public void mo674a(AbstractC0201a abstractC0201a) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("isConnected", RealtimeService.m15854d());
                jSONObject.put("sequenceNumber", RealtimeService.m15853c());
                jSONObject.put("namespaceSequenceNumbers", C0198b.m658a().m659b());
                C9721q.m38949i("rbx.signalr", "RBHybridModuleRealtime IsConnectedFunction.execute() command:" + abstractC0201a.m665f() + " callback:" + jSONObject);
                abstractC0201a.mo660a(true, jSONObject);
            } catch (JSONException e10) {
                e10.printStackTrace();
                abstractC0201a.mo660a(false, null);
            }
        }

        public a() {
        }
    }

    public C10735m() {
        super("RealTime");
        m673d("isConnected", new a());
    }
}
