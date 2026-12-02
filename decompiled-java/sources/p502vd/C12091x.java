package p502vd;

import android.content.Context;
import ge.C5889h;

/* JADX INFO: renamed from: vd.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C12091x {

    /* JADX INFO: renamed from: a */
    public static InterfaceC12089w f44136a;

    /* JADX INFO: renamed from: a */
    public static synchronized InterfaceC12089w m46647a(Context context) {
        try {
            if (f44136a == null) {
                C12067n1 c12067n1 = new C12067n1(null);
                c12067n1.m46639a(C5889h.m26108a(context));
                f44136a = c12067n1.mo46640b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f44136a;
    }
}
