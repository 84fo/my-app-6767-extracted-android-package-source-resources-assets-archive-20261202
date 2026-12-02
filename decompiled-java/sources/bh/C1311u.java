package bh;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.github.luben.zstd.BuildConfig;
import com.roblox.engine.jni.NativeSettingsInterface;
import uk.C11748c;

/* JADX INFO: renamed from: bh.u */
/* JADX INFO: loaded from: classes2.dex */
public class C1311u {

    /* JADX INFO: renamed from: a */
    public static String f5638a;

    /* JADX INFO: renamed from: a */
    public static String m6882a(Context context) {
        if (f5638a == null) {
            m6885d(context);
        }
        return f5638a;
    }

    /* JADX INFO: renamed from: b */
    public static String m6883b(Context context) {
        m6884c(context);
        return NativeSettingsInterface.nativeGetDevRpcConfiguration();
    }

    /* JADX INFO: renamed from: c */
    public static void m6884c(Context context) {
        String str;
        if (NativeSettingsInterface.nativeIsDevRpcEnabled()) {
            String strM45483r = C11748c.m45475p().m45483r();
            if (TextUtils.isEmpty(strM45483r)) {
                str = BuildConfig.FLAVOR;
            } else {
                str = strM45483r + "/bundles/ip.txt";
            }
            NativeSettingsInterface.nativeConfigureDevRpc(str, m6882a(context));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m6885d(Context context) {
        f5638a = C1250b1.m6759U(context).getString("dev_rpc_ip_port_override", BuildConfig.FLAVOR);
    }

    /* JADX INFO: renamed from: e */
    public static void m6886e(Context context, String str) {
        if (str == null) {
            str = BuildConfig.FLAVOR;
        }
        f5638a = str;
        SharedPreferences.Editor editorEdit = C1250b1.m6759U(context).edit();
        editorEdit.putString("dev_rpc_ip_port_override", str);
        editorEdit.apply();
        m6884c(context);
    }
}
