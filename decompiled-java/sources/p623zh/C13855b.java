package p623zh;

import android.content.Context;
import bh.C1303r0;

/* JADX INFO: renamed from: zh.b */
/* JADX INFO: loaded from: classes2.dex */
public class C13855b {
    /* JADX INFO: renamed from: a */
    public static String m52451a(Context context, String str) {
        if (context == null) {
            return null;
        }
        str.getClass();
        switch (str) {
            case "SETTINGS_TAG":
                return context.getString(C1303r0.f5403L);
            case "FRIENDS_TAG":
                return context.getString(C1303r0.f5376C);
            case "MESSAGES_TAG":
                return context.getString(C1303r0.f5385F);
            case "CATALOG_TAG":
                return context.getString(C1303r0.f5370A);
            default:
                return null;
        }
    }
}
