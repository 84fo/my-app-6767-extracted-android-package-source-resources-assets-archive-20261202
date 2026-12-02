package p031bl;

import mw.C8426c;

/* JADX INFO: renamed from: bl.b */
/* JADX INFO: loaded from: classes2.dex */
public class C1344b {

    /* JADX INFO: renamed from: a */
    public static C8426c f5754a;

    /* JADX INFO: renamed from: a */
    public static C8426c m7474a() {
        if (f5754a == null) {
            synchronized (C1344b.class) {
                try {
                    if (f5754a == null) {
                        f5754a = C8426c.m34651b().m34668a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f5754a;
    }
}
