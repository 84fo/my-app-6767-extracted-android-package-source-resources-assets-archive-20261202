package gb;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: gb.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5785b {

    /* JADX INFO: renamed from: a */
    public final Object f22827a;

    /* JADX INFO: renamed from: b */
    public final HashMap f22828b;

    /* JADX INFO: renamed from: a */
    public abstract void m25980a(String str, int i10);

    /* JADX INFO: renamed from: b */
    public final void m25981b() {
        synchronized (this.f22827a) {
            try {
                HashMap map = this.f22828b;
                for (Map.Entry entry : map.entrySet()) {
                    m25980a((String) entry.getKey(), ((AtomicInteger) entry.getValue()).get());
                }
                map.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
