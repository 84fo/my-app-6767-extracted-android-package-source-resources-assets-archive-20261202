package cn;

import android.util.Log;
import androidx.annotation.NonNull;
import com.roblox.universalapp.messagebus.MessageBus;
import org.json.JSONObject;

/* JADX INFO: renamed from: cn.a */
/* JADX INFO: loaded from: classes2.dex */
public class C1676a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final MessageBus f7257a;

    /* JADX INFO: renamed from: cn.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C1676a f7258a = new C1676a(null);
    }

    public C1676a(MessageBus messageBus) {
        this.f7257a = messageBus == null ? MessageBus.getInstance() : messageBus;
    }

    /* JADX INFO: renamed from: c */
    public static C1676a m9114c() {
        return a.f7258a;
    }

    /* JADX INFO: renamed from: a */
    public void m9115a() {
        Log.v("RealtimeProtocol", "App Resumed");
        this.f7257a.publish(C1677b.APP_RESUME_ID, new JSONObject());
    }

    /* JADX INFO: renamed from: b */
    public void m9116b() {
        Log.v("RealtimeProtocol", "App Stopped");
        this.f7257a.publish(C1677b.APP_STOP_ID, new JSONObject());
    }
}
