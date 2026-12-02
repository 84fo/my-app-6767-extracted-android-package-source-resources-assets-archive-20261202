package p151g7;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p454t7.C11200i;
import p519w1.C12397b;
import p549x2.C12774c;

/* JADX INFO: renamed from: g7.u0 */
/* JADX INFO: loaded from: classes3.dex */
public class C5757u0 {

    /* JADX INFO: renamed from: a */
    public boolean f22770a = false;

    /* JADX INFO: renamed from: b */
    public final Set<b> f22771b = new C12397b();

    /* JADX INFO: renamed from: c */
    public final Map<String, C11200i> f22772c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final Comparator<C12774c<String, Float>> f22773d = new a();

    /* JADX INFO: renamed from: g7.u0$a */
    public class a implements Comparator<C12774c<String, Float>> {
        public a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C12774c<String, Float> c12774c, C12774c<String, Float> c12774c2) {
            float fFloatValue = c12774c.f46430b.floatValue();
            float fFloatValue2 = c12774c2.f46430b.floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    }

    /* JADX INFO: renamed from: g7.u0$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void m25946a(float f10);
    }

    /* JADX INFO: renamed from: a */
    public void m25943a(String str, float f10) {
        if (this.f22770a) {
            C11200i c11200i = this.f22772c.get(str);
            if (c11200i == null) {
                c11200i = new C11200i();
                this.f22772c.put(str, c11200i);
            }
            c11200i.m44085a(f10);
            if (str.equals("__container")) {
                Iterator<b> it = this.f22771b.iterator();
                while (it.hasNext()) {
                    it.next().m25946a(f10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m25944b(boolean z10) {
        this.f22770a = z10;
    }
}
