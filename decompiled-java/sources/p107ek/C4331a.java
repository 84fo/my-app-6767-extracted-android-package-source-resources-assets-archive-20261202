package p107ek;

import android.content.Context;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import p340ok.C9721q;

/* JADX INFO: renamed from: ek.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4331a {

    /* JADX INFO: renamed from: a */
    public Context f17793a;

    public C4331a(Context context) {
        this.f17793a = context;
    }

    /* JADX INFO: renamed from: a */
    public String m21246a() {
        try {
            String strM21253h = m21253h();
            if (strM21253h == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strM21253h);
            JSONObject jSONObject2 = new JSONObject();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject.getString(next));
            }
            return jSONObject2.toString();
        } catch (JSONException e10) {
            C9721q.m38946f("rbx.settings.local", "Failed to construct overridePayload", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m21247b() {
        File fileM21252g = m21252g();
        if (fileM21252g.exists()) {
            C9721q.m38942b("rbx.settings.local", "saveLocalSettings: file: " + fileM21252g.getName() + ", DeletedOK = " + fileM21252g.delete());
        }
    }

    /* JADX INFO: renamed from: c */
    public String m21248c() {
        return m21250e("FStringAuthCookie");
    }

    /* JADX INFO: renamed from: d */
    public final File m21249d() {
        return new File("/data/local/tmp/ClientAppSettings.json");
    }

    /* JADX INFO: renamed from: e */
    public final String m21250e(String str) {
        try {
            String strM21253h = m21253h();
            if (strM21253h == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strM21253h);
            if (jSONObject.has(str)) {
                return jSONObject.getString(str);
            }
            C9721q.m38951k("rbx.settings.local", "getFlagValueFromSettings: '" + str + "' key not found in settings");
            return null;
        } catch (JSONException e10) {
            C9721q.m38946f("rbx.settings.local", "getFlagValueFromSettings: Failed to parse JSON", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public final File m21251f() {
        return this.f17793a.getApplicationContext().getFilesDir();
    }

    /* JADX INFO: renamed from: g */
    public final File m21252g() {
        return new File(m21251f(), "exe/ClientSettings/ClientAppSettings.json");
    }

    /* JADX INFO: renamed from: h */
    public String m21253h() {
        try {
            return new JSONObject(m21254i(m21249d())).toString();
        } catch (JSONException unused) {
            C9721q.m38945e("rbx.settings.local", "Failed to read external JSON");
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public final String m21254i(File file) {
        StringBuilder sb2 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
                sb2.append('\n');
            }
            bufferedReader.close();
        } catch (IOException e10) {
            C9721q.m38945e("rbx.settings.local", "Exception caught when readLocalSettings: file: " + file.getName() + ": " + e10);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: j */
    public String m21255j() {
        File fileM21252g = m21252g();
        if (fileM21252g.exists()) {
            return m21254i(fileM21252g);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public void m21256k(String str) {
        if (TextUtils.isEmpty(str)) {
            m21247b();
            C9721q.m38944d("Clear the existing settings.");
            return;
        }
        try {
            String string = new JSONObject(str).toString();
            File file = new File(m21251f(), "exe/ClientSettings/");
            if (!file.exists() && !file.mkdirs()) {
                C9721q.m38945e("rbx.settings.local", "Failed to create the directory to hold Local settings.");
                return;
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(m21252g());
                fileOutputStream.write(string.getBytes());
                fileOutputStream.close();
            } catch (IOException e10) {
                C9721q.m38945e("rbx.settings.local", "File writing failed: " + e10.toString());
            }
        } catch (JSONException unused) {
            C9721q.m38944d("The input is not a valid JSON string");
        }
    }
}
