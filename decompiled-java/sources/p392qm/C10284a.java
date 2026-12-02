package p392qm;

import android.util.Log;
import com.roblox.universalapp.experience.JNIExperienceProtocol;
import com.roblox.universalapp.messagebus.Callback;
import com.roblox.universalapp.messagebus.Connection;
import com.roblox.universalapp.messagebus.MessageBus;
import org.json.JSONObject;

/* JADX INFO: renamed from: qm.a */
/* JADX INFO: loaded from: classes2.dex */
public class C10284a {

    /* JADX INFO: renamed from: a */
    public MessageBus f38865a;

    /* JADX INFO: renamed from: b */
    public Connection f38866b;

    /* JADX INFO: renamed from: qm.a$a */
    public class a implements Callback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ b f38867a;

        public a(b bVar) {
            this.f38867a = bVar;
        }

        @Override // com.roblox.universalapp.messagebus.Callback
        public void run(JSONObject jSONObject) {
            this.f38867a.mo6859a(jSONObject);
        }
    }

    /* JADX INFO: renamed from: qm.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo6859a(JSONObject jSONObject);
    }

    /* JADX INFO: renamed from: qm.a$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public static final C10284a f38869a = new C10284a();
    }

    /* JADX INFO: renamed from: a */
    public static C10284a m41190a() {
        return c.f38869a;
    }

    /* JADX INFO: renamed from: b */
    public void m41191b(b bVar) {
        if (this.f38866b != null) {
            Log.w("ExperienceProtocol", "Attempted to set ExperienceProtocol java callback, but one is already set.");
        } else {
            this.f38866b = this.f38865a.subscribe(JNIExperienceProtocol.getLaunchId(), new a(bVar));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m41192c() {
        Connection connection = this.f38866b;
        if (connection == null) {
            Log.w("ExperienceProtocol", "Attempted to disconnect ExperienceProtocol java callback, but one is not connected.");
        } else {
            connection.disconnect();
            this.f38866b = null;
        }
    }

    public C10284a() {
        this.f38865a = MessageBus.getInstance();
        this.f38866b = null;
    }
}
