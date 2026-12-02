package p099e9;

import android.content.Context;
import com.google.android.gms.common.api.Status;
import java.util.Iterator;
import p268l9.AbstractC7487h;
import p268l9.AbstractC7490k;
import p268l9.C7491l;
import p291m9.C7921f;
import p413r9.C10638a;

/* JADX INFO: renamed from: e9.o */
/* JADX INFO: loaded from: classes.dex */
public final class C4114o {

    /* JADX INFO: renamed from: a */
    public static final C10638a f17120a = new C10638a("GoogleSignInCommon", new String[0]);

    /* JADX INFO: renamed from: a */
    public static AbstractC7490k m20485a(AbstractC7487h abstractC7487h, Context context, boolean z10) {
        f17120a.m42019a("Revoking access", new Object[0]);
        String strM20474e = C4102c.m20469b(context).m20474e();
        m20487c(context);
        return z10 ? RunnableC4105f.m20481a(strM20474e) : abstractC7487h.mo31226a(new C4112m(abstractC7487h));
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC7490k m20486b(AbstractC7487h abstractC7487h, Context context, boolean z10) {
        f17120a.m42019a("Signing out", new Object[0]);
        m20487c(context);
        return z10 ? C7491l.m31232b(Status.f7975k, abstractC7487h) : abstractC7487h.mo31226a(new C4110k(abstractC7487h));
    }

    /* JADX INFO: renamed from: c */
    public static void m20487c(Context context) {
        C4115p.m20488a(context).m20490b();
        Iterator<AbstractC7487h> it = AbstractC7487h.m31225b().iterator();
        while (it.hasNext()) {
            it.next().m31229e();
        }
        C7921f.m32444a();
    }
}
