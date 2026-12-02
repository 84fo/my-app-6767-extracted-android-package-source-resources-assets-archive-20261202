package p104eh;

import android.content.Context;
import android.content.SharedPreferences;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import p340ok.C9721q;
import p340ok.C9730z;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: eh.h */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Leh/h;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "a", "(Landroid/content/Context;)V", "Lorg/json/JSONObject;", "json", "b", "(Lorg/json/JSONObject;Landroid/content/Context;)V", "Leh/i;", "c", "(Landroid/content/Context;)Leh/i;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4244h {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C4244h f17443a = new C4244h();

    /* JADX INFO: renamed from: a */
    public static final void m20875a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferencesM38993c = C9730z.m38992e(context).m38993c("backtrace_init_cache");
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesM38993c, "get(...)");
        SharedPreferences.Editor editorEdit = sharedPreferencesM38993c.edit();
        editorEdit.putString("upload_url", C1336h.m7066a().mo7184Q4());
        editorEdit.putString("upload_token", C1336h.m7066a().mo7091D2());
        editorEdit.putInt("anr_maximum_timeout", C1336h.m7066a().mo7418x4());
        editorEdit.putInt("crash_upload_percentage", C1336h.m7066a().mo7306h4());
        editorEdit.putInt("anr_upload_percentage", C1336h.m7066a().mo7179Q());
        editorEdit.apply();
        C9721q.m38942b("rbx.backtrace", "Persisted Backtrace init values to cache");
    }

    /* JADX INFO: renamed from: b */
    public static final void m20876b(@NotNull JSONObject json, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferencesM38993c = C9730z.m38992e(context).m38993c("backtrace_init_cache");
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesM38993c, "get(...)");
        SharedPreferences.Editor editorEdit = sharedPreferencesM38993c.edit();
        editorEdit.putString("upload_url", json.optString("JavaCrashUploadToBacktraceUrl", C1336h.m7066a().mo7184Q4()));
        editorEdit.putString("upload_token", json.optString("JavaCrashUploadToBacktraceToken", C1336h.m7066a().mo7091D2()));
        editorEdit.putInt("anr_maximum_timeout", json.optInt("JavaANRMaximumTimeout", C1336h.m7066a().mo7418x4()));
        editorEdit.putInt("crash_upload_percentage", json.optInt("JavaCrashUploadToBacktracePercentage", C1336h.m7066a().mo7306h4()));
        editorEdit.putInt("anr_upload_percentage", json.optInt("JavaANRUploadToBacktracePercentage", C1336h.m7066a().mo7179Q()));
        editorEdit.apply();
        C9721q.m38942b("rbx.backtrace", "Persisted Backtrace init values from fetch JSON");
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final BacktraceInitValues m20877c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferencesM38993c = C9730z.m38992e(context).m38993c("backtrace_init_cache");
        String string = sharedPreferencesM38993c.getString("upload_url", C1336h.m7066a().mo7184Q4());
        Intrinsics.checkNotNull(string);
        String string2 = sharedPreferencesM38993c.getString("upload_token", C1336h.m7066a().mo7091D2());
        Intrinsics.checkNotNull(string2);
        BacktraceInitValues backtraceInitValues = new BacktraceInitValues(string, string2, sharedPreferencesM38993c.getInt("anr_maximum_timeout", C1336h.m7066a().mo7418x4()), sharedPreferencesM38993c.getInt("crash_upload_percentage", C1336h.m7066a().mo7306h4()), sharedPreferencesM38993c.getInt("anr_upload_percentage", C1336h.m7066a().mo7179Q()));
        Intrinsics.checkNotNull(sharedPreferencesM38993c);
        SharedPreferences.Editor editorEdit = sharedPreferencesM38993c.edit();
        editorEdit.clear();
        editorEdit.commit();
        C9721q.m38942b("rbx.backtrace", "Read and burned Backtrace init values from cache");
        return backtraceInitValues;
    }
}
