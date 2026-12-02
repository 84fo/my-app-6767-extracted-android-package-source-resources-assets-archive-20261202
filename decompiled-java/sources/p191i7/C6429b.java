package p191i7;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p454t7.C11204m;

/* JADX INFO: renamed from: i7.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6429b {

    /* JADX INFO: renamed from: a */
    public final List<C6448u> f24893a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public void m27556a(C6448u c6448u) {
        this.f24893a.add(c6448u);
    }

    /* JADX INFO: renamed from: b */
    public void m27557b(Path path) {
        for (int size = this.f24893a.size() - 1; size >= 0; size--) {
            C11204m.m44116b(path, this.f24893a.get(size));
        }
    }
}
