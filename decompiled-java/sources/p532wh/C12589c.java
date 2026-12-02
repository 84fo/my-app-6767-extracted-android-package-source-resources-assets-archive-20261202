package p532wh;

import android.content.Context;
import android.content.SharedPreferences;
import bh.C1250b1;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.engine.jni.dev.DevBranchAndCommitInterface;

/* JADX INFO: renamed from: wh.c */
/* JADX INFO: loaded from: classes2.dex */
public class C12589c {

    /* JADX INFO: renamed from: a */
    public static String f46005a;

    /* JADX INFO: renamed from: b */
    public static String f46006b;

    /* JADX INFO: renamed from: a */
    public static String m48188a(Context context) {
        if (f46005a == null) {
            f46005a = C1250b1.m6759U(context).getString("dev_branch", BuildConfig.FLAVOR);
        }
        return f46005a;
    }

    /* JADX INFO: renamed from: b */
    public static String m48189b(Context context) {
        if (f46006b == null) {
            f46006b = C1250b1.m6759U(context).getString("dev_commit", BuildConfig.FLAVOR);
        }
        return f46006b;
    }

    /* JADX INFO: renamed from: c */
    public static void m48190c(Context context) {
        String strM48188a = m48188a(context);
        if (strM48188a.isEmpty()) {
            return;
        }
        DevBranchAndCommitInterface.nativeSetDevBranchCommitAndTrigger(strM48188a, m48189b(context));
    }

    /* JADX INFO: renamed from: d */
    public static void m48191d(Context context, String str, String str2) {
        boolean z10;
        boolean z11 = true;
        if (m48188a(context).equals(str)) {
            z10 = false;
        } else {
            m48192e(context, str);
            z10 = true;
        }
        if (m48189b(context).equals(str2)) {
            z11 = z10;
        } else {
            m48193f(context, str2);
        }
        if (z11 && C1336h.m7066a().mo7232X4()) {
            m48190c(context);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m48192e(Context context, String str) {
        if (str.equals(f46005a)) {
            return;
        }
        f46005a = str;
        SharedPreferences.Editor editorEdit = C1250b1.m6759U(context).edit();
        editorEdit.putString("dev_branch", str);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: f */
    public static void m48193f(Context context, String str) {
        if (str.equals(f46006b)) {
            return;
        }
        f46006b = str;
        SharedPreferences.Editor editorEdit = C1250b1.m6759U(context).edit();
        editorEdit.putString("dev_commit", str);
        editorEdit.apply();
    }
}
