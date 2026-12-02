package p331ob;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.fb */
/* JADX INFO: loaded from: classes.dex */
public final class C9300fb {
    /* JADX INFO: renamed from: a */
    public static String m37742a(Context context, String str, String str2) {
        C9177s.m37507l(context);
        Resources resources = context.getResources();
        if (TextUtils.isEmpty(str2)) {
            str2 = C9262d7.m37701a(context);
        }
        return C9262d7.m37702b("google_app_id", resources, str2);
    }

    /* JADX INFO: renamed from: b */
    public static String m37743b(String str, String[] strArr, String[] strArr2) {
        C9177s.m37507l(strArr);
        C9177s.m37507l(strArr2);
        int iMin = Math.min(strArr.length, strArr2.length);
        for (int i10 = 0; i10 < iMin; i10++) {
            String str2 = strArr[i10];
            if ((str == null && str2 == null) || (str != null && str.equals(str2))) {
                return strArr2[i10];
            }
        }
        return null;
    }
}
