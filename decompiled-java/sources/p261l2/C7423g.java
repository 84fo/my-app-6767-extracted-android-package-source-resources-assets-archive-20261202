package p261l2;

import android.content.Context;
import android.os.Process;
import p235k2.C6951f;
import p549x2.C12773b;

/* JADX INFO: renamed from: l2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C7423g {
    /* JADX INFO: renamed from: a */
    public static int m31016a(Context context, String str, int i10, int i11, String str2) {
        if (context.checkPermission(str, i10, i11) == -1) {
            return -1;
        }
        String strM29137c = C6951f.m29137c(str);
        if (strM29137c == null) {
            return 0;
        }
        if (str2 == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(i11);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            str2 = packagesForUid[0];
        }
        return ((Process.myUid() != i11 || !C12773b.m48572a(context.getPackageName(), str2)) ? C6951f.m29136b(context, strM29137c, str2) : C6951f.m29135a(context, i11, strM29137c, str2)) == 0 ? 0 : -2;
    }

    /* JADX INFO: renamed from: b */
    public static int m31017b(Context context, String str) {
        return m31016a(context, str, Process.myPid(), Process.myUid(), context.getPackageName());
    }
}
