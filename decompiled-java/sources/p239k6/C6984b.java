package p239k6;

import android.net.Uri;
import backtraceio.library.logger.BacktraceLogger;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: k6.b */
/* JADX INFO: loaded from: classes.dex */
public class C6984b {

    /* JADX INFO: renamed from: e */
    public static final transient String f27608e = "b";

    /* JADX INFO: renamed from: a */
    public final String f27609a = "json";

    /* JADX INFO: renamed from: b */
    public String f27610b;

    /* JADX INFO: renamed from: c */
    public String f27611c;

    /* JADX INFO: renamed from: d */
    public Uri f27612d;

    public C6984b(String str, String str2) {
        this.f27610b = str;
        this.f27611c = str2;
    }

    /* JADX INFO: renamed from: a */
    public final Uri m29403a() {
        return this.f27612d;
    }

    /* JADX INFO: renamed from: b */
    public final String m29404b() {
        return this.f27610b;
    }

    /* JADX INFO: renamed from: c */
    public Uri m29405c() {
        String strReplace;
        String string = m29408f().toString();
        if (string.contains("format=json")) {
            strReplace = string.replace("format=json", "format=minidump");
        } else {
            if (!string.contains("/json")) {
                return null;
            }
            strReplace = string.replace("/json", "/minidump");
        }
        return Uri.parse(strReplace);
    }

    /* JADX INFO: renamed from: d */
    public final Uri m29406d() {
        String strM29404b = m29404b();
        return Uri.parse(String.format("%s%spost?format=%s&token=%s", strM29404b, strM29404b.endsWith("/") ? BuildConfig.FLAVOR : "/", "json", m29407e()));
    }

    /* JADX INFO: renamed from: e */
    public String m29407e() {
        String str = this.f27611c;
        if (str != null) {
            return str;
        }
        String string = m29408f().toString();
        int iLastIndexOf = string.lastIndexOf("/");
        if (string.contains("submit.backtrace.io")) {
            int i10 = iLastIndexOf - 64;
            if (i10 < 0) {
                return null;
            }
            return string.substring(i10, iLastIndexOf);
        }
        int iIndexOf = string.indexOf("token=");
        if (iIndexOf == -1) {
            return null;
        }
        return string.substring(iIndexOf + 6, iIndexOf + 70);
    }

    /* JADX INFO: renamed from: f */
    public Uri m29408f() {
        Uri uriM29403a = m29403a();
        return uriM29403a != null ? uriM29403a : m29406d();
    }

    /* JADX INFO: renamed from: g */
    public String m29409g() {
        String string = m29408f().toString();
        if (string.startsWith("https://submit.backtrace.io/")) {
            int iIndexOf = string.indexOf(47, 28);
            if (iIndexOf != -1) {
                return string.substring(28, iIndexOf);
            }
            BacktraceLogger.m6446w(f27608e, "Missed universe in server URL: " + string);
            return null;
        }
        if (string.indexOf("backtrace.io") != -1) {
            Uri uri = Uri.parse(string);
            return uri.getHost().substring(0, uri.getHost().indexOf("."));
        }
        BacktraceLogger.m6446w(f27608e, "Missed universe in server URL: " + string);
        return null;
    }
}
