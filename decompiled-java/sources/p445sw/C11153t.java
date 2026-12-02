package p445sw;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: sw.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C11153t {

    /* JADX INFO: renamed from: a */
    public static final Executor f41337a;

    /* JADX INFO: renamed from: b */
    public static final C11154u f41338b;

    /* JADX INFO: renamed from: c */
    public static final C11135c f41339c;

    static {
        String property = System.getProperty("java.vm.name");
        property.getClass();
        if (property.equals("RoboVM")) {
            f41337a = null;
            f41338b = new C11154u();
            f41339c = new C11135c();
        } else if (property.equals("Dalvik")) {
            f41337a = new ExecutorC11131a();
            f41338b = new C11154u.a();
            f41339c = new C11135c.a();
        } else {
            f41337a = null;
            f41338b = new C11154u.b();
            f41339c = new C11135c.a();
        }
    }
}
