package p638kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: kotlin.jvm.internal.f0 */
/* JADX INFO: loaded from: classes2.dex */
public class C7256f0 {

    /* JADX INFO: renamed from: a */
    public final ArrayList<Object> f28163a;

    public C7256f0(int i10) {
        this.f28163a = new ArrayList<>(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m30354a(Object obj) {
        this.f28163a.add(obj);
    }

    /* JADX INFO: renamed from: b */
    public void m30355b(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                ArrayList<Object> arrayList = this.f28163a;
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(this.f28163a, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            this.f28163a.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                this.f28163a.add(it.next());
            }
            return;
        }
        if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                this.f28163a.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    /* JADX INFO: renamed from: c */
    public int m30356c() {
        return this.f28163a.size();
    }

    /* JADX INFO: renamed from: d */
    public Object[] m30357d(Object[] objArr) {
        return this.f28163a.toArray(objArr);
    }
}
