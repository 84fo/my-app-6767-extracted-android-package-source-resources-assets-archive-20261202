package p200ik;

import android.content.Context;
import bh.C1250b1;
import cl.C1667b;
import cl.C1672g;
import java.util.concurrent.atomic.AtomicBoolean;
import p079dl.C3866c;
import p294mi.C8085t;
import p340ok.C9710f;
import ph.C10051d;

/* JADX INFO: renamed from: ik.r2 */
/* JADX INFO: loaded from: classes2.dex */
public class C6590r2 {

    /* JADX INFO: renamed from: a */
    public static AtomicBoolean f25380a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public static C1667b m27948a() {
        C9710f c9710f = new C9710f();
        String strM6733H = C1250b1.m6733H();
        String strM6729F = C1250b1.m6729F();
        return new C1667b(C1250b1.m6747O(), c9710f.m38921b(strM6733H), strM6729F != null ? c9710f.m38921b(strM6729F) : "api");
    }

    /* JADX INFO: renamed from: b */
    public static void m27949b(Context context) {
        if (f25380a.compareAndSet(false, true)) {
            C1672g.m9091j(C1250b1.m6773a1());
            C1672g.m9088g(m27948a());
            C1672g.m9087f(new C8085t());
            C1672g.m9089h(new C3866c());
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m27950c(Context context) {
        C1250b1.m6793i0(context, new C10051d(context).m40136a(context));
    }
}
