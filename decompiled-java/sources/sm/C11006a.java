package sm;

import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.FileProvider;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.universalapp.messagebus.Callback;
import com.roblox.universalapp.messagebus.Connection;
import com.roblox.universalapp.messagebus.MessageBus;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Text;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
import p016an.C0215c;
import p204j.ActivityC6690b;

/* JADX INFO: renamed from: sm.a */
/* JADX INFO: loaded from: classes2.dex */
public class C11006a {

    /* JADX INFO: renamed from: a */
    public MessageBus f40672a;

    /* JADX INFO: renamed from: b */
    public Connection f40673b = null;

    /* JADX INFO: renamed from: c */
    public Connection f40674c = null;

    /* JADX INFO: renamed from: d */
    public Connection f40675d = null;

    /* JADX INFO: renamed from: e */
    public Connection f40676e = null;

    /* JADX INFO: renamed from: f */
    public Connection f40677f = null;

    /* JADX INFO: renamed from: g */
    public boolean f40678g = false;

    /* JADX INFO: renamed from: h */
    public String f40679h;

    /* JADX INFO: renamed from: sm.a$a */
    public class a implements Callback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC6690b f40680a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Intent f40681b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f40682c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ g f40683d;

        public a(ActivityC6690b activityC6690b, Intent intent, int i10, g gVar) {
            this.f40680a = activityC6690b;
            this.f40681b = intent;
            this.f40682c = i10;
            this.f40683d = gVar;
        }

        @Override // com.roblox.universalapp.messagebus.Callback
        public void run(JSONObject jSONObject) {
            try {
                C11006a.m43339i(this.f40680a, jSONObject.getString(Text.type), jSONObject.getString("context"), this.f40681b, this.f40682c, this.f40683d);
            } catch (JSONException unused) {
                Log.e("ContentSharingProtocol", "Error parsing share text data.");
            }
        }
    }

    /* JADX INFO: renamed from: sm.a$b */
    public class b implements Callback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC6690b f40685a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Intent f40686b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f40687c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ g f40688d;

        public b(ActivityC6690b activityC6690b, Intent intent, int i10, g gVar) {
            this.f40685a = activityC6690b;
            this.f40686b = intent;
            this.f40687c = i10;
            this.f40688d = gVar;
        }

        @Override // com.roblox.universalapp.messagebus.Callback
        public void run(JSONObject jSONObject) {
            try {
                C11006a.m43339i(this.f40685a, jSONObject.getString("url"), jSONObject.getString("context"), this.f40686b, this.f40687c, this.f40688d);
            } catch (JSONException unused) {
                Log.e("ContentSharingProtocol", "Error parsing share url data.");
            }
        }
    }

    /* JADX INFO: renamed from: sm.a$c */
    public class c implements Callback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC6690b f40690a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Intent f40691b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f40692c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ g f40693d;

        public c(ActivityC6690b activityC6690b, Intent intent, int i10, g gVar) {
            this.f40690a = activityC6690b;
            this.f40691b = intent;
            this.f40692c = i10;
            this.f40693d = gVar;
        }

        @Override // com.roblox.universalapp.messagebus.Callback
        public void run(JSONObject jSONObject) {
            try {
                C11006a.m43338h(this.f40690a, jSONObject.getString("image"), jSONObject.optString("url"), jSONObject.optString("context"), this.f40691b, this.f40692c, this.f40693d);
            } catch (JSONException unused) {
                Log.e("ContentSharingProtocol", "Error parsing share image data.");
            }
        }
    }

    /* JADX INFO: renamed from: sm.a$d */
    public class d implements Callback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC6690b f40695a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Intent f40696b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f40697c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ g f40698d;

        public d(ActivityC6690b activityC6690b, Intent intent, int i10, g gVar) {
            this.f40695a = activityC6690b;
            this.f40696b = intent;
            this.f40697c = i10;
            this.f40698d = gVar;
        }

        @Override // com.roblox.universalapp.messagebus.Callback
        public void run(JSONObject jSONObject) {
            try {
                String string = jSONObject.getString("video");
                String strOptString = jSONObject.optString("url");
                String strOptString2 = jSONObject.optString("context");
                if (C1336h.m7066a().mo7298g3()) {
                    C11006a.this.f40679h = string;
                }
                C11006a.m43340j(this.f40695a, string, strOptString, strOptString2, this.f40696b, this.f40697c, this.f40698d);
            } catch (JSONException unused) {
                Log.e("ContentSharingProtocol", "Error parsing share video data.");
            }
        }
    }

    /* JADX INFO: renamed from: sm.a$e */
    public class e implements Callback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ClipboardManager f40700a;

        public e(ClipboardManager clipboardManager) {
            this.f40700a = clipboardManager;
        }

        @Override // com.roblox.universalapp.messagebus.Callback
        public void run(JSONObject jSONObject) {
            String strOptString = jSONObject.optString(Text.type, BuildConfig.FLAVOR);
            if (strOptString.isEmpty()) {
                Log.e("ContentSharingProtocol", "Error: setClipboardText received null content value for clipboard.");
            } else {
                this.f40700a.setPrimaryClip(ClipData.newPlainText("label", strOptString));
            }
        }
    }

    /* JADX INFO: renamed from: sm.a$f */
    public static class f {

        /* JADX INFO: renamed from: a */
        public static final C11006a f40702a = new C11006a(null);
    }

    /* JADX INFO: renamed from: sm.a$g */
    public interface g {
        /* JADX INFO: renamed from: a */
        void mo6860a(String str, String str2);
    }

    public C11006a(MessageBus messageBus) {
        this.f40672a = messageBus == null ? MessageBus.getInstance() : messageBus;
    }

    /* JADX INFO: renamed from: b */
    public static Uri m43333b(ActivityC6690b activityC6690b, String str) {
        try {
            return FileProvider.getUriForFile(activityC6690b, activityC6690b.getPackageName() + ".fileprovider", new File(str));
        } catch (IllegalArgumentException e10) {
            Log.e("ContentSharingProtocol", "File outside declared FileProvider paths, falling back: " + str, e10);
            return m43334c(activityC6690b, str);
        }
    }

    /* JADX INFO: renamed from: c */
    public static Uri m43334c(ActivityC6690b activityC6690b, String str) {
        File filesDir = activityC6690b.getFilesDir();
        File parentFile = filesDir != null ? filesDir.getParentFile() : null;
        File parentFile2 = parentFile != null ? parentFile.getParentFile() : null;
        String absolutePath = parentFile2 != null ? parentFile2.getAbsolutePath() : BuildConfig.FLAVOR;
        if (!absolutePath.endsWith("/")) {
            absolutePath = absolutePath + "/";
        }
        return Uri.parse(str.replace(absolutePath, "content://"));
    }

    /* JADX INFO: renamed from: d */
    public static int m43335d(int i10) {
        return Build.VERSION.SDK_INT >= 31 ? i10 | 33554432 : i10;
    }

    /* JADX INFO: renamed from: f */
    public static void m43336f(ActivityC6690b activityC6690b, Intent intent, Intent intent2, int i10) {
        activityC6690b.startActivityForResult(Intent.createChooser(intent, null, PendingIntent.getBroadcast(activityC6690b, 0, intent2, m43335d(134217728)).getIntentSender()), i10);
    }

    /* JADX INFO: renamed from: g */
    public static void m43337g(ActivityC6690b activityC6690b, String str, String str2, String str3, String str4, Intent intent, int i10, g gVar) {
        if (gVar != null) {
            gVar.mo6860a(str4, str3);
        }
        boolean zMo7329l = C1336h.m7066a().mo7329l();
        Uri uriM43333b = zMo7329l ? m43333b(activityC6690b, str) : m43334c(activityC6690b, str);
        Intent intent2 = new Intent("android.intent.action.SEND");
        intent2.setDataAndType(uriM43333b, str2);
        intent2.putExtra("android.intent.extra.STREAM", uriM43333b);
        intent2.addFlags(1);
        if (!TextUtils.isEmpty(str3)) {
            intent2.putExtra("android.intent.extra.TEXT", str3);
            if (zMo7329l && "content".equals(uriM43333b.getScheme())) {
                intent2.setClipData(ClipData.newUri(activityC6690b.getContentResolver(), "shared", uriM43333b));
            }
        }
        m43336f(activityC6690b, intent2, intent, i10);
    }

    /* JADX INFO: renamed from: h */
    public static void m43338h(ActivityC6690b activityC6690b, String str, String str2, String str3, Intent intent, int i10, g gVar) {
        m43337g(activityC6690b, str, "image/*", str2, str3, intent, i10, gVar);
    }

    /* JADX INFO: renamed from: i */
    public static void m43339i(ActivityC6690b activityC6690b, String str, String str2, Intent intent, int i10, g gVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (gVar != null) {
            gVar.mo6860a(str2, BuildConfig.FLAVOR);
        }
        Intent intent2 = new Intent("android.intent.action.SEND");
        intent2.setType("text/plain");
        intent2.putExtra("android.intent.extra.TEXT", str);
        m43336f(activityC6690b, intent2, intent, i10);
    }

    /* JADX INFO: renamed from: j */
    public static void m43340j(ActivityC6690b activityC6690b, String str, String str2, String str3, Intent intent, int i10, g gVar) {
        m43337g(activityC6690b, str, "video/*", str2, str3, intent, i10, gVar);
    }

    /* JADX INFO: renamed from: k */
    public static C11006a m43341k() {
        return f.f40702a;
    }

    /* JADX INFO: renamed from: e */
    public void m43342e(Intent intent) {
        if (C1336h.m7066a().mo7298g3() && this.f40679h != null) {
            File file = new File(this.f40679h);
            try {
                if (file.exists()) {
                    Log.i("ContentSharingProtocol", "Deleted video file: " + file.delete() + " — " + this.f40679h);
                } else {
                    Log.w("ContentSharingProtocol", "Video file not found: " + this.f40679h);
                }
            } catch (Exception e10) {
                Log.e("ContentSharingProtocol", "Error while deleting video file: " + this.f40679h, e10);
            } finally {
                this.f40679h = null;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public synchronized void m43343l(ActivityC6690b activityC6690b, Intent intent, int i10, g gVar) {
        Throwable th2;
        try {
            try {
                if (this.f40678g) {
                    try {
                        Log.w("ContentSharingProtocol", "Attempted to set ExternalContentSharingProtocol callback, but one is already set.");
                        return;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } else {
                    this.f40678g = true;
                    try {
                        this.f40674c = this.f40672a.subscribe(C0215c.m741b(), new a(activityC6690b, intent, i10, gVar));
                        this.f40675d = this.f40672a.subscribe(C0215c.m742c(), new b(activityC6690b, intent, i10, gVar));
                        this.f40673b = this.f40672a.subscribe(C0215c.m740a(), new c(activityC6690b, intent, i10, gVar));
                        this.f40676e = this.f40672a.subscribe(C0215c.m743d(), new d(activityC6690b, intent, i10, gVar));
                        this.f40677f = this.f40672a.subscribe("ExternalContentSharing.setClipboardText", new e((ClipboardManager) activityC6690b.getSystemService("clipboard")));
                        return;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
        }
        th2 = th;
        throw th2;
    }

    /* JADX INFO: renamed from: m */
    public synchronized void m43344m() {
        if (!this.f40678g) {
            Log.w("ContentSharingProtocol", "Attempted to disconnect ExternalContentSharingProtocol callback, but one is not connected.");
            return;
        }
        this.f40673b.disconnect();
        this.f40673b = null;
        this.f40674c.disconnect();
        this.f40674c = null;
        this.f40675d.disconnect();
        this.f40675d = null;
        this.f40676e.disconnect();
        this.f40676e = null;
        this.f40677f.disconnect();
        this.f40677f = null;
        this.f40678g = false;
    }
}
