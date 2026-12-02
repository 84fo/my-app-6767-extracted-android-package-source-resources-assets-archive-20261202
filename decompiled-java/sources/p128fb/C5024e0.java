package p128fb;

import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: renamed from: fb.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5024e0 {

    /* JADX INFO: renamed from: a */
    public final String f20244a = ",\n  ";

    public C5024e0(String str) {
    }

    /* JADX INFO: renamed from: a */
    public static C5024e0 m23886a(String str) {
        return new C5024e0(",\n  ");
    }

    /* JADX INFO: renamed from: d */
    public static final CharSequence m23888d(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    /* JADX INFO: renamed from: c */
    public final StringBuilder m23889c(StringBuilder sb2, Iterator it) {
        try {
            if (it.hasNext()) {
                sb2.append(m23888d(it.next()));
                while (it.hasNext()) {
                    sb2.append((CharSequence) this.f20244a);
                    sb2.append(m23888d(it.next()));
                }
            }
            return sb2;
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }
}
