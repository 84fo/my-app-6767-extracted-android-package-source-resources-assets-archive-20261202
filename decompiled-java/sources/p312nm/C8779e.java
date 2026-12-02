package p312nm;

import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import com.roblox.universalapp.messagebus.Callback;
import com.roblox.universalapp.messagebus.Connection;
import com.roblox.universalapp.messagebus.MessageBus;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p019av.C0979g1;
import p019av.C1046v1;

/* JADX INFO: renamed from: nm.e */
/* JADX INFO: loaded from: classes2.dex */
public class C8779e {

    /* JADX INFO: renamed from: a */
    public MessageBus f33488a;

    /* JADX INFO: renamed from: b */
    public Context f33489b;

    /* JADX INFO: renamed from: c */
    public ArrayList<Connection> f33490c;

    /* JADX INFO: renamed from: nm.e$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C8779e f33491a = new C8779e(MessageBus.getInstance());
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ JSONObject m36107c(Long l10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("firstname", BuildConfig.FLAVOR);
            jSONObject.put("lastname", BuildConfig.FLAVOR);
            jSONObject.put("phonenumber", new JSONArray());
            return jSONObject;
        } catch (JSONException e10) {
            Log.e("ContactsProtocol", "JSON exception while creating new contact object", e10);
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: m */
    public static C8779e m36109m() {
        return a.f33491a;
    }

    /* JADX INFO: renamed from: e */
    public JSONArray m36110e() {
        String string;
        if (this.f33489b == null) {
            return new JSONArray();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Cursor cursorQuery = this.f33489b.getContentResolver().query(ContactsContract.Data.CONTENT_URI, new String[]{"contact_id", "mimetype", "data1", "data2", "data3"}, "mimetype IN (?, ?)", new String[]{"vnd.android.cursor.item/phone_v2", "vnd.android.cursor.item/name"}, "contact_id ASC");
        if (cursorQuery != null) {
            try {
                int columnIndex = cursorQuery.getColumnIndex("contact_id");
                int columnIndex2 = cursorQuery.getColumnIndex("mimetype");
                int columnIndex3 = cursorQuery.getColumnIndex("data1");
                int columnIndex4 = cursorQuery.getColumnIndex("data2");
                int columnIndex5 = cursorQuery.getColumnIndex("data3");
                while (cursorQuery.moveToNext()) {
                    JSONObject jSONObject = (JSONObject) linkedHashMap.computeIfAbsent(Long.valueOf(cursorQuery.getLong(columnIndex)), new Function() { // from class: nm.d
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return C8779e.m36107c((Long) obj);
                        }
                    });
                    String string2 = cursorQuery.getString(columnIndex2);
                    int iHashCode = string2.hashCode();
                    if (iHashCode != -1079224304) {
                        if (iHashCode == 684173810 && string2.equals("vnd.android.cursor.item/phone_v2") && (string = cursorQuery.getString(columnIndex3)) != null) {
                            jSONObject.getJSONArray("phonenumber").put(string);
                        }
                    } else if (string2.equals("vnd.android.cursor.item/name")) {
                        String string3 = cursorQuery.getString(columnIndex4);
                        String string4 = cursorQuery.getString(columnIndex5);
                        if (string3 != null) {
                            jSONObject.put("firstname", string3);
                        }
                        if (string4 != null) {
                            jSONObject.put("lastname", string4);
                        }
                    }
                }
            } catch (Throwable th2) {
                try {
                    cursorQuery.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        JSONArray jSONArray = new JSONArray();
        for (JSONObject jSONObject2 : linkedHashMap.values()) {
            if (jSONObject2.getJSONArray("phonenumber").length() > 0) {
                jSONArray.put(jSONObject2);
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: f */
    public final String m36111f() {
        Context context = this.f33489b;
        return context == null ? BuildConfig.FLAVOR : context.getResources().getConfiguration().getLocales().get(0).getCountry();
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ void m36114i() {
        JSONArray jSONArray;
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONArray = m36110e();
            } catch (SecurityException e10) {
                Log.e("ContactsProtocol", "Permission denied while enumerating contacts", e10);
                jSONArray = new JSONArray();
            }
            if (jSONArray.length() > 0) {
                jSONObject.put("countryCode", m36111f());
                jSONObject.put("contacts", jSONArray);
            }
            this.f33488a.publishProtocolMethodResponse("ContactsProtocol", "getContacts", jSONObject, 0, new HashMap());
        } catch (JSONException e11) {
            Log.e("ContactsProtocol", "JSON exception while handling get contacts request", e11);
            this.f33488a.publishProtocolMethodResponse("ContactsProtocol", "getContacts", new JSONObject(), 13, new HashMap());
        }
    }

    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void m36112g(JSONObject jSONObject) {
        Log.d("ContactsProtocol", "onGetContacts: " + jSONObject.toString());
        C1046v1.m5950a(C0979g1.m5662b()).execute(new Runnable() { // from class: nm.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f33487a.m36114i();
            }
        });
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void m36113h(JSONObject jSONObject) {
        Log.d("ContactsProtocol", "onSupportsContacts: " + jSONObject.toString());
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("support", true);
            this.f33488a.publishProtocolMethodResponse("ContactsProtocol", "SupportsContacts", jSONObject2, 0, new HashMap());
        } catch (JSONException e10) {
            Log.e("ContactsProtocol", "JSON exception while handling supports contacts request: " + e10.toString());
            this.f33488a.publishProtocolMethodResponse("ContactsProtocol", "SupportsContacts", new JSONObject(), 13, new HashMap());
        }
    }

    /* JADX INFO: renamed from: l */
    public void m36117l(Context context) {
        this.f33489b = context;
    }

    public C8779e(MessageBus messageBus) {
        ArrayList<Connection> arrayList = new ArrayList<>();
        this.f33490c = arrayList;
        this.f33488a = messageBus;
        arrayList.add(messageBus.subscribeProtocolMethodRequest("ContactsProtocol", "getContacts", new Callback() { // from class: nm.a
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f33485a.m36112g(jSONObject);
            }
        }));
        this.f33490c.add(messageBus.subscribeProtocolMethodRequest("ContactsProtocol", "SupportsContacts", new Callback() { // from class: nm.b
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f33486a.m36113h(jSONObject);
            }
        }));
    }
}
