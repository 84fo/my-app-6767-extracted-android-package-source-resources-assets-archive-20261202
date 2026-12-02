package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import p261l2.C7418b;

/* JADX INFO: renamed from: com.google.firebase.messaging.v0 */
/* JADX INFO: loaded from: classes2.dex */
public class C2895v0 {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f11403a;

    /* JADX INFO: renamed from: com.google.firebase.messaging.v0$a */
    public static class a {

        /* JADX INFO: renamed from: d */
        public static final long f11404d = TimeUnit.DAYS.toMillis(7);

        /* JADX INFO: renamed from: a */
        public final String f11405a;

        /* JADX INFO: renamed from: b */
        public final String f11406b;

        /* JADX INFO: renamed from: c */
        public final long f11407c;

        public a(String str, String str2, long j10) {
            this.f11405a = str;
            this.f11406b = str2;
            this.f11407c = j10;
        }

        /* JADX INFO: renamed from: a */
        public static String m15030a(String str, String str2, long j10) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("token", str);
                jSONObject.put("appVersion", str2);
                jSONObject.put("timestamp", j10);
                return jSONObject.toString();
            } catch (JSONException e10) {
                Log.w("FirebaseMessaging", "Failed to encode token: " + e10);
                return null;
            }
        }

        /* JADX INFO: renamed from: c */
        public static a m15031c(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (!str.startsWith("{")) {
                return new a(str, null, 0L);
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new a(jSONObject.getString("token"), jSONObject.getString("appVersion"), jSONObject.getLong("timestamp"));
            } catch (JSONException e10) {
                Log.w("FirebaseMessaging", "Failed to parse token: " + e10);
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m15032b(String str) {
            return System.currentTimeMillis() > this.f11407c + f11404d || !str.equals(this.f11406b);
        }
    }

    public C2895v0(Context context) {
        this.f11403a = context.getSharedPreferences("com.google.android.gms.appid", 0);
        m15024a(context, "com.google.android.gms.appid-no-backup");
    }

    /* JADX INFO: renamed from: a */
    public final void m15024a(Context context, String str) {
        File file = new File(C7418b.m30990j(context), str);
        if (file.exists()) {
            return;
        }
        try {
            if (!file.createNewFile() || m15028e()) {
                return;
            }
            Log.i("FirebaseMessaging", "App restored, clearing state");
            m15026c();
        } catch (IOException e10) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e10.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m15025b(String str, String str2) {
        return str + "|T|" + str2 + "|*";
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m15026c() {
        this.f11403a.edit().clear().commit();
    }

    /* JADX INFO: renamed from: d */
    public synchronized a m15027d(String str, String str2) {
        return a.m15031c(this.f11403a.getString(m15025b(str, str2), null));
    }

    /* JADX INFO: renamed from: e */
    public synchronized boolean m15028e() {
        return this.f11403a.getAll().isEmpty();
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m15029f(String str, String str2, String str3, String str4) {
        String strM15030a = a.m15030a(str3, str4, System.currentTimeMillis());
        if (strM15030a == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f11403a.edit();
        editorEdit.putString(m15025b(str, str2), strM15030a);
        editorEdit.commit();
    }
}
