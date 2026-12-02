package p297n0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: n0.k3 */
/* JADX INFO: loaded from: classes.dex */
public class C8503k3 {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC8479g3> f32497a;

    public C8503k3(List<InterfaceC8479g3> list) {
        this.f32497a = new ArrayList(list);
    }

    /* JADX INFO: renamed from: d */
    public static String m34946d(C8503k3 c8503k3) {
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC8479g3> it = c8503k3.f32497a.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getClass().getSimpleName());
        }
        return String.join(" | ", arrayList);
    }

    /* JADX INFO: renamed from: a */
    public boolean m34947a(Class<? extends InterfaceC8479g3> cls) {
        Iterator<InterfaceC8479g3> it = this.f32497a.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(it.next().getClass())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public <T extends InterfaceC8479g3> T m34948b(Class<T> cls) {
        Iterator<InterfaceC8479g3> it = this.f32497a.iterator();
        while (it.hasNext()) {
            T t8 = (T) it.next();
            if (t8.getClass() == cls) {
                return t8;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public <T extends InterfaceC8479g3> List<T> m34949c(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC8479g3 interfaceC8479g3 : this.f32497a) {
            if (cls.isAssignableFrom(interfaceC8479g3.getClass())) {
                arrayList.add(interfaceC8479g3);
            }
        }
        return arrayList;
    }
}
