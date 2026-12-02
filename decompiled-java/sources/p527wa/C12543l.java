package p527wa;

import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.Map;
import p519w1.C12396a;

/* JADX INFO: renamed from: wa.l */
/* JADX INFO: loaded from: classes.dex */
public final class C12543l {

    /* JADX INFO: renamed from: b */
    public static final Map f45888b = new C12396a();

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f45889a;

    /* JADX INFO: renamed from: a */
    public static synchronized void m48099a() {
        Map map = f45888b;
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            SharedPreferences sharedPreferences = ((C12543l) it.next()).f45889a;
            throw null;
        }
        map.clear();
    }
}
