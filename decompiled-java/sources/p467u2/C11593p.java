package p467u2;

import android.content.Context;
import android.os.UserManager;

/* JADX INFO: renamed from: u2.p */
/* JADX INFO: loaded from: classes.dex */
public class C11593p {

    /* JADX INFO: renamed from: u2.p$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static boolean m45007a(Context context) {
            return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m45006a(Context context) {
        return a.m45007a(context);
    }
}
