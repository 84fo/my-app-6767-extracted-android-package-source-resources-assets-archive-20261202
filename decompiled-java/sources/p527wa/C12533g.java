package p527wa;

import android.content.ContentResolver;
import java.util.Iterator;
import java.util.Map;
import p519w1.C12396a;

/* JADX INFO: renamed from: wa.g */
/* JADX INFO: loaded from: classes.dex */
public final class C12533g {

    /* JADX INFO: renamed from: b */
    public static final Map f45875b = new C12396a();

    /* JADX INFO: renamed from: c */
    public static final String[] f45876c = {"key", "value"};

    /* JADX INFO: renamed from: a */
    public final ContentResolver f45877a;

    /* JADX INFO: renamed from: a */
    public static synchronized void m48097a() {
        Map map = f45875b;
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            ContentResolver contentResolver = ((C12533g) it.next()).f45877a;
            throw null;
        }
        map.clear();
    }
}
