package p109em;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.roblox.universalapp.messagebus.Callback;
import com.roblox.universalapp.messagebus.Connection;
import com.roblox.universalapp.messagebus.MessageBus;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: em.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4340c {

    /* JADX INFO: renamed from: a */
    public MessageBus f17809a;

    /* JADX INFO: renamed from: b */
    public Context f17810b;

    /* JADX INFO: renamed from: c */
    public Connection f17811c;

    /* JADX INFO: renamed from: d */
    public Connection f17812d;

    /* JADX INFO: renamed from: em.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C4340c f17813a = new C4340c(MessageBus.getInstance());
    }

    /* JADX INFO: renamed from: h */
    public static C4340c m21274h() {
        return a.f17813a;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void m21275c(JSONObject jSONObject) {
        boolean z10;
        Log.d("SMSProtocol", "onSendSMS: " + jSONObject.toString());
        try {
            String string = jSONObject.getString("address");
            String string2 = jSONObject.getString("message");
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.fromParts("smsto", string, null));
            intent.addFlags(268468224);
            intent.putExtra("sms_body", string2);
            this.f17810b.startActivity(intent);
            z10 = true;
        } catch (ActivityNotFoundException e10) {
            Log.e("SMSProtocol", "Exception while handling send SMS request: " + e10.toString());
            z10 = false;
        } catch (JSONException e11) {
            Log.e("SMSProtocol", "Exception while handling send SMS request: " + e11.toString());
            z10 = false;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("sent", z10);
            this.f17809a.publishProtocolMethodResponse("SMSProtocol", "sendSMS", jSONObject2, 0, new HashMap());
        } catch (JSONException e12) {
            Log.e("SMSProtocol", "Exception while handling send SMS request: " + e12.toString());
            this.f17809a.publishProtocolMethodResponse("SMSProtocol", "sendSMS", new JSONObject(), 13, new HashMap());
        }
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void m21276d(JSONObject jSONObject) {
        Log.d("SMSProtocol", "onSupportsSMS: " + jSONObject.toString());
        boolean zHasSystemFeature = this.f17810b.getPackageManager().hasSystemFeature("android.hardware.telephony");
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("support", zHasSystemFeature);
            this.f17809a.publishProtocolMethodResponse("SMSProtocol", "supportsSMS", jSONObject2, 0, new HashMap());
        } catch (JSONException e10) {
            Log.e("SMSProtocol", "JSON exception while handling supports sms request: " + e10.toString());
            this.f17809a.publishProtocolMethodResponse("SMSProtocol", "supportsSMS", new JSONObject(), 13, new HashMap());
        }
    }

    /* JADX INFO: renamed from: g */
    public void m21279g(Context context) {
        this.f17810b = context;
    }

    public C4340c(MessageBus messageBus) {
        this.f17809a = messageBus;
        this.f17811c = messageBus.subscribeProtocolMethodRequest("SMSProtocol", "sendSMS", new Callback() { // from class: em.a
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f17807a.m21275c(jSONObject);
            }
        });
        this.f17812d = messageBus.subscribeProtocolMethodRequest("SMSProtocol", "supportsSMS", new Callback() { // from class: em.b
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f17808a.m21276d(jSONObject);
            }
        });
    }
}
