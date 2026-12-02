package p335of;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: of.s */
/* JADX INFO: loaded from: classes2.dex */
public class C9663s extends C9664t {

    /* JADX INFO: renamed from: a */
    public final List<C9643c<?>> f36326a;

    public C9663s(List<C9643c<?>> list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.f36326a = list;
    }
}
