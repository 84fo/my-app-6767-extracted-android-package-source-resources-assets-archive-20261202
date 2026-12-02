package p422rj;

import android.content.Context;
import android.content.SharedPreferences;
import p340ok.C9730z;

/* JADX INFO: renamed from: rj.x */
/* JADX INFO: loaded from: classes2.dex */
public class C10764x {
    /* JADX INFO: renamed from: a */
    public String m42357a(Context context, String str) {
        return m42359c(context).getString(str, null);
    }

    /* JADX INFO: renamed from: b */
    public boolean m42358b(Context context, String str) {
        return m42359c(context).getBoolean(str, false);
    }

    /* JADX INFO: renamed from: c */
    public final SharedPreferences m42359c(Context context) {
        return C9730z.m38990a(context, "NotificationPreferences");
    }

    /* JADX INFO: renamed from: d */
    public final SharedPreferences.Editor m42360d(Context context) {
        return m42359c(context).edit();
    }

    /* JADX INFO: renamed from: e */
    public boolean m42361e(Context context, String str) {
        return m42359c(context).contains(str);
    }

    /* JADX INFO: renamed from: f */
    public void m42362f(Context context, String str, boolean z10) {
        SharedPreferences.Editor editorM42360d = m42360d(context);
        editorM42360d.putBoolean(str, z10);
        editorM42360d.commit();
    }

    /* JADX INFO: renamed from: g */
    public void m42363g(Context context, String str, String str2) {
        SharedPreferences.Editor editorM42360d = m42360d(context);
        editorM42360d.putString(str, str2);
        editorM42360d.commit();
    }
}
