package p502vd;

import android.content.Context;
import ge.C5889h;

/* JADX INFO: renamed from: vd.s1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C12082s1 {

    /* JADX INFO: renamed from: a */
    public static C12061l1 f44127a;

    /* JADX INFO: renamed from: a */
    public static synchronized C12061l1 m46643a(Context context) {
        try {
            if (f44127a == null) {
                C12055j1 c12055j1 = new C12055j1(null);
                c12055j1.m46621a(C5889h.m26108a(context));
                f44127a = c12055j1.mo46622b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f44127a;
    }
}
