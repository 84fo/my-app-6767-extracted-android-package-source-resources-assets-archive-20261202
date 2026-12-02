package eg;

import ag.InterfaceC0177b;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import androidx.annotation.NonNull;
import backtraceio.library.services.BacktraceMetrics;
import bg.C1236i;
import com.github.luben.zstd.BuildConfig;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;
import p329o9.C9177s;
import p457tb.C11296m;
import p501v9.C11995a;
import p501v9.C12005k;
import p591yf.InterfaceC13252i;

/* JADX INFO: renamed from: eg.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4226c {

    /* JADX INFO: renamed from: d */
    public static final Pattern f17357d = Pattern.compile("[0-9]+s");

    /* JADX INFO: renamed from: e */
    public static final Charset f17358e = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public final Context f17359a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0177b<InterfaceC13252i> f17360b;

    /* JADX INFO: renamed from: c */
    public final C4228e f17361c = new C4228e();

    public C4226c(@NonNull Context context, @NonNull InterfaceC0177b<InterfaceC13252i> interfaceC0177b) {
        this.f17359a = context;
        this.f17360b = interfaceC0177b;
    }

    /* JADX INFO: renamed from: a */
    public static String m20774a(String str, @NonNull String str2, @NonNull String str3) {
        String str4;
        if (TextUtils.isEmpty(str)) {
            str4 = BuildConfig.FLAVOR;
        } else {
            str4 = ", " + str;
        }
        return String.format("Firebase options used while communicating with Firebase server APIs: %s, %s%s", str2, str3, str4);
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m20775b(String str, @NonNull String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fid", str);
            jSONObject.put("appId", str2);
            jSONObject.put("authVersion", "FIS_v2");
            jSONObject.put("sdkVersion", "a:19.0.1");
            return jSONObject;
        } catch (JSONException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static JSONObject m20776c() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkVersion", "a:19.0.1");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("installation", jSONObject);
            return jSONObject2;
        } catch (JSONException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m20777h(JSONObject jSONObject) {
        return jSONObject.toString().getBytes("UTF-8");
    }

    /* JADX INFO: renamed from: i */
    public static boolean m20778i(int i10) {
        return i10 >= 200 && i10 < 300;
    }

    /* JADX INFO: renamed from: j */
    public static void m20779j() {
        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
    }

    /* JADX INFO: renamed from: k */
    public static void m20780k(HttpURLConnection httpURLConnection, String str, @NonNull String str2, @NonNull String str3) {
        String strM20782o = m20782o(httpURLConnection);
        if (TextUtils.isEmpty(strM20782o)) {
            return;
        }
        Log.w("Firebase-Installations", strM20782o);
        Log.w("Firebase-Installations", m20774a(str, str2, str3));
    }

    /* JADX INFO: renamed from: m */
    public static long m20781m(String str) {
        C9177s.m37497b(f17357d.matcher(str).matches(), "Invalid Expiration Timestamp.");
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return Long.parseLong(str.substring(0, str.length() - 1));
    }

    /* JADX INFO: renamed from: o */
    public static String m20782o(HttpURLConnection httpURLConnection) {
        InputStream errorStream = httpURLConnection.getErrorStream();
        if (errorStream == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, f17358e));
        try {
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb2.append(line);
                    sb2.append('\n');
                    return null;
                }
                String str = String.format("Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]", Integer.valueOf(httpURLConnection.getResponseCode()), httpURLConnection.getResponseMessage(), sb2);
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                return str;
            } catch (IOException unused2) {
            }
        } catch (IOException unused3) {
            bufferedReader.close();
            return null;
        } catch (Throwable th2) {
            try {
                bufferedReader.close();
            } catch (IOException unused4) {
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m20783s(URLConnection uRLConnection, byte[] bArr) throws IOException {
        OutputStream outputStream = uRLConnection.getOutputStream();
        if (outputStream == null) {
            throw new IOException("Cannot send request to FIS servers. No OutputStream available.");
        }
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        try {
            gZIPOutputStream.write(bArr);
        } finally {
            try {
                gZIPOutputStream.close();
                outputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public AbstractC4227d m20784d(@NonNull String str, String str2, @NonNull String str3, @NonNull String str4, String str5) {
        AbstractC4227d abstractC4227dM20789n;
        if (!this.f17361c.m20798b()) {
            throw new C1236i("Firebase Installations Service is unavailable. Please try again later.", C1236i.a.UNAVAILABLE);
        }
        URL urlM20787g = m20787g(String.format("projects/%s/installations", str3));
        for (int i10 = 0; i10 <= 1; i10++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionM20788l = m20788l(urlM20787g, str);
            try {
                try {
                    httpURLConnectionM20788l.setRequestMethod("POST");
                    httpURLConnectionM20788l.setDoOutput(true);
                    if (str5 != null) {
                        httpURLConnectionM20788l.addRequestProperty("x-goog-fis-android-iid-migration-auth", str5);
                    }
                    m20791q(httpURLConnectionM20788l, str2, str4);
                    int responseCode = httpURLConnectionM20788l.getResponseCode();
                    this.f17361c.m20800f(responseCode);
                    if (m20778i(responseCode)) {
                        abstractC4227dM20789n = m20789n(httpURLConnectionM20788l);
                    } else {
                        m20780k(httpURLConnectionM20788l, str4, str, str3);
                        if (responseCode == 429) {
                            throw new C1236i("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", C1236i.a.TOO_MANY_REQUESTS);
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            m20779j();
                            abstractC4227dM20789n = AbstractC4227d.m20793a().mo20765e(AbstractC4227d.b.BAD_CONFIG).mo20761a();
                        }
                        httpURLConnectionM20788l.disconnect();
                        TrafficStats.clearThreadStatsTag();
                    }
                    httpURLConnectionM20788l.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    return abstractC4227dM20789n;
                } catch (IOException | AssertionError unused) {
                }
            } catch (Throwable th2) {
                httpURLConnectionM20788l.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th2;
            }
        }
        throw new C1236i("Firebase Installations Service is unavailable. Please try again later.", C1236i.a.UNAVAILABLE);
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public AbstractC4229f m20785e(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) {
        AbstractC4229f abstractC4229fM20790p;
        if (!this.f17361c.m20798b()) {
            throw new C1236i("Firebase Installations Service is unavailable. Please try again later.", C1236i.a.UNAVAILABLE);
        }
        URL urlM20787g = m20787g(String.format("projects/%s/installations/%s/authTokens:generate", str3, str2));
        for (int i10 = 0; i10 <= 1; i10++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionM20788l = m20788l(urlM20787g, str);
            try {
                try {
                    httpURLConnectionM20788l.setRequestMethod("POST");
                    httpURLConnectionM20788l.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    httpURLConnectionM20788l.setDoOutput(true);
                    m20792r(httpURLConnectionM20788l);
                    int responseCode = httpURLConnectionM20788l.getResponseCode();
                    this.f17361c.m20800f(responseCode);
                    if (m20778i(responseCode)) {
                        abstractC4229fM20790p = m20790p(httpURLConnectionM20788l);
                    } else {
                        m20780k(httpURLConnectionM20788l, null, str, str3);
                        if (responseCode == 401 || responseCode == 404) {
                            abstractC4229fM20790p = AbstractC4229f.m20801a().mo20771b(AbstractC4229f.b.AUTH_ERROR).mo20770a();
                        } else {
                            if (responseCode == 429) {
                                throw new C1236i("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", C1236i.a.TOO_MANY_REQUESTS);
                            }
                            if (responseCode < 500 || responseCode >= 600) {
                                m20779j();
                                abstractC4229fM20790p = AbstractC4229f.m20801a().mo20771b(AbstractC4229f.b.BAD_CONFIG).mo20770a();
                            }
                            httpURLConnectionM20788l.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    }
                    httpURLConnectionM20788l.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    return abstractC4229fM20790p;
                } catch (Throwable th2) {
                    httpURLConnectionM20788l.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th2;
                }
            } catch (IOException | AssertionError unused) {
            }
        }
        throw new C1236i("Firebase Installations Service is unavailable. Please try again later.", C1236i.a.UNAVAILABLE);
    }

    /* JADX INFO: renamed from: f */
    public final String m20786f() {
        try {
            Context context = this.f17359a;
            byte[] bArrM46526a = C11995a.m46526a(context, context.getPackageName());
            if (bArrM46526a != null) {
                return C12005k.m46551b(bArrM46526a, false);
            }
            Log.e("ContentValues", "Could not get fingerprint hash for package: " + this.f17359a.getPackageName());
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("ContentValues", "No such package: " + this.f17359a.getPackageName(), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final URL m20787g(String str) throws C1236i {
        try {
            return new URL(String.format("https://%s/%s/%s", "firebaseinstallations.googleapis.com", "v1", str));
        } catch (MalformedURLException e10) {
            throw new C1236i(e10.getMessage(), C1236i.a.UNAVAILABLE);
        }
    }

    /* JADX INFO: renamed from: l */
    public final HttpURLConnection m20788l(URL url, String str) throws C1236i {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(BacktraceMetrics.defaultTimeBetweenRetriesMs);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setReadTimeout(BacktraceMetrics.defaultTimeBetweenRetriesMs);
            httpURLConnection.addRequestProperty("Content-Type", "application/json");
            httpURLConnection.addRequestProperty("Accept", "application/json");
            httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
            httpURLConnection.addRequestProperty("Cache-Control", "no-cache");
            httpURLConnection.addRequestProperty("X-Android-Package", this.f17359a.getPackageName());
            InterfaceC13252i interfaceC13252i = this.f17360b.get();
            if (interfaceC13252i != null) {
                try {
                    httpURLConnection.addRequestProperty("x-firebase-client", (String) C11296m.m44267a(interfaceC13252i.mo50665a()));
                } catch (InterruptedException e10) {
                    Thread.currentThread().interrupt();
                    Log.w("ContentValues", "Failed to get heartbeats header", e10);
                } catch (ExecutionException e11) {
                    Log.w("ContentValues", "Failed to get heartbeats header", e11);
                }
            }
            httpURLConnection.addRequestProperty("X-Android-Cert", m20786f());
            httpURLConnection.addRequestProperty("x-goog-api-key", str);
            return httpURLConnection;
        } catch (IOException unused) {
            throw new C1236i("Firebase Installations Service is unavailable. Please try again later.", C1236i.a.UNAVAILABLE);
        }
    }

    /* JADX INFO: renamed from: n */
    public final AbstractC4227d m20789n(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f17358e));
        AbstractC4229f.a aVarM20801a = AbstractC4229f.m20801a();
        AbstractC4227d.a aVarM20793a = AbstractC4227d.m20793a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("name")) {
                aVarM20793a.mo20766f(jsonReader.nextString());
            } else if (strNextName.equals("fid")) {
                aVarM20793a.mo20763c(jsonReader.nextString());
            } else if (strNextName.equals("refreshToken")) {
                aVarM20793a.mo20764d(jsonReader.nextString());
            } else if (strNextName.equals("authToken")) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    if (strNextName2.equals("token")) {
                        aVarM20801a.mo20772c(jsonReader.nextString());
                    } else if (strNextName2.equals("expiresIn")) {
                        aVarM20801a.mo20773d(m20781m(jsonReader.nextString()));
                    } else {
                        jsonReader.skipValue();
                    }
                }
                aVarM20793a.mo20762b(aVarM20801a.mo20770a());
                jsonReader.endObject();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return aVarM20793a.mo20765e(AbstractC4227d.b.OK).mo20761a();
    }

    /* JADX INFO: renamed from: p */
    public final AbstractC4229f m20790p(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f17358e));
        AbstractC4229f.a aVarM20801a = AbstractC4229f.m20801a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("token")) {
                aVarM20801a.mo20772c(jsonReader.nextString());
            } else if (strNextName.equals("expiresIn")) {
                aVarM20801a.mo20773d(m20781m(jsonReader.nextString()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return aVarM20801a.mo20771b(AbstractC4229f.b.OK).mo20770a();
    }

    /* JADX INFO: renamed from: q */
    public final void m20791q(HttpURLConnection httpURLConnection, String str, @NonNull String str2) throws IOException {
        m20783s(httpURLConnection, m20777h(m20775b(str, str2)));
    }

    /* JADX INFO: renamed from: r */
    public final void m20792r(HttpURLConnection httpURLConnection) throws IOException {
        m20783s(httpURLConnection, m20777h(m20776c()));
    }
}
