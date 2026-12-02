package bh;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: bh.w */
/* JADX INFO: loaded from: classes2.dex */
public class C1317w {

    /* JADX INFO: renamed from: a */
    public static final String[] f5654a = new String[0];

    /* JADX INFO: renamed from: b */
    public static String f5655b;

    /* JADX INFO: renamed from: a */
    public static final String m6927a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        String str2 = BuildConfig.FLAVOR;
        boolean z10 = true;
        for (char c10 : charArray) {
            if (z10 && Character.isLetter(c10)) {
                str2 = str2 + Character.toUpperCase(c10);
                z10 = false;
            } else {
                if (Character.isWhitespace(c10)) {
                    z10 = true;
                }
                str2 = str2 + c10;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: b */
    public static String m6928b() {
        String str = f5655b;
        if (str != null) {
            return str;
        }
        String str2 = Build.DEVICE + "|" + Build.MODEL;
        for (String str3 : f5654a) {
            if (str3.endsWith(str2)) {
                String[] strArrSplit = str3.split("\\|");
                String str4 = strArrSplit[0];
                String str5 = strArrSplit[1];
                if (str5.startsWith(str4)) {
                    f5655b = str5;
                } else {
                    f5655b = str4 + " " + str5;
                }
                return f5655b;
            }
        }
        String str6 = Build.MANUFACTURER;
        String str7 = Build.MODEL;
        if (C1250b1.m6809q0()) {
            f5655b = m6927a(str6) + " " + str7 + Build.DEVICE;
        } else if (str7.startsWith(str6)) {
            f5655b = m6927a(str7);
        } else if (str6.equalsIgnoreCase("HTC")) {
            f5655b = "HTC " + str7;
        } else {
            f5655b = m6927a(str6) + " " + str7;
        }
        return f5655b;
    }

    /* JADX INFO: renamed from: c */
    public static String m6929c(Context context) {
        String string = Settings.Global.getString(context.getContentResolver(), "device_name");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        return "RobloxPerfTestUnknownDevice" + Build.MANUFACTURER + Build.MODEL;
    }
}
