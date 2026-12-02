package p340ok;

import android.content.Context;
import android.content.SharedPreferences;
import bh.C1250b1;
import p532wh.C12588b;

/* JADX INFO: renamed from: ok.z */
/* JADX INFO: loaded from: classes2.dex */
public class C9730z {

    /* JADX INFO: renamed from: b */
    public static C9730z f36529b;

    /* JADX INFO: renamed from: a */
    public Context f36530a;

    public C9730z(Context context) {
        this.f36530a = context;
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static SharedPreferences m38990a(Context context, String str) {
        return m38991b(context, str, false);
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public static SharedPreferences m38991b(Context context, String str, boolean z10) {
        if (!z10 && C12588b.m48187a() && C1250b1.m6813s0()) {
            str = C1250b1.m6747O() + "_" + str;
            C9721q.m38942b("rbx.prefs", "Using SharedPreference file:" + str);
        }
        return context.getSharedPreferences(str, 0);
    }

    /* JADX INFO: renamed from: e */
    public static C9730z m38992e(Context context) {
        if (f36529b == null) {
            synchronized (C9730z.class) {
                try {
                    if (f36529b == null) {
                        f36529b = new C9730z(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f36529b;
    }

    /* JADX INFO: renamed from: c */
    public SharedPreferences m38993c(String str) {
        return m38994d(str, false);
    }

    /* JADX INFO: renamed from: d */
    public SharedPreferences m38994d(String str, boolean z10) {
        String strM38996g = m38996g(str, z10);
        C9721q.m38942b("rbx.prefs", "Using SharedPreference file:" + strM38996g);
        return this.f36530a.getSharedPreferences(strM38996g, 0);
    }

    /* JADX INFO: renamed from: f */
    public String m38995f() {
        return m38996g("prefs", false);
    }

    /* JADX INFO: renamed from: g */
    public String m38996g(String str, boolean z10) {
        if (z10 || !C12588b.m48187a() || !C1250b1.m6813s0()) {
            return str;
        }
        return C1250b1.m6747O() + "_" + str;
    }
}
