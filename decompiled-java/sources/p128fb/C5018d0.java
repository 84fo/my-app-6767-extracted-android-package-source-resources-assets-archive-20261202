package p128fb;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: fb.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5018d0 {
    /* JADX INFO: renamed from: a */
    public static final Appendable m23882a(Appendable appendable, Iterator it, C5024e0 c5024e0, String str) throws IOException {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            appendable.append(C5024e0.m23888d(entry.getKey()));
            appendable.append(" : ");
            appendable.append(C5024e0.m23888d(entry.getValue()));
            while (it.hasNext()) {
                appendable.append(c5024e0.f20244a);
                Map.Entry entry2 = (Map.Entry) it.next();
                appendable.append(C5024e0.m23888d(entry2.getKey()));
                appendable.append(" : ");
                appendable.append(C5024e0.m23888d(entry2.getValue()));
            }
        }
        return appendable;
    }
}
