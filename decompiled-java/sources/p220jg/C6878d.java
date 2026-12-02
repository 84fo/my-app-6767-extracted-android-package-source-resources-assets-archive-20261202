package p220jg;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: jg.d */
/* JADX INFO: loaded from: classes2.dex */
public class C6878d {

    /* JADX INFO: renamed from: b */
    public static volatile C6878d f27117b;

    /* JADX INFO: renamed from: a */
    public final Set<AbstractC6880f> f27118a = new HashSet();

    /* JADX INFO: renamed from: a */
    public static C6878d m28927a() {
        C6878d c6878d;
        C6878d c6878d2 = f27117b;
        if (c6878d2 != null) {
            return c6878d2;
        }
        synchronized (C6878d.class) {
            try {
                c6878d = f27117b;
                if (c6878d == null) {
                    c6878d = new C6878d();
                    f27117b = c6878d;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c6878d;
    }

    /* JADX INFO: renamed from: b */
    public Set<AbstractC6880f> m28928b() {
        Set<AbstractC6880f> setUnmodifiableSet;
        synchronized (this.f27118a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f27118a);
        }
        return setUnmodifiableSet;
    }
}
