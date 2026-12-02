package je;

import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: renamed from: je.g */
/* JADX INFO: loaded from: classes2.dex */
public class C6859g {

    /* JADX INFO: renamed from: a */
    public final String f27045a;

    public C6859g(String str) {
        this.f27045a = (String) C6866n.m28866l(str);
    }

    /* JADX INFO: renamed from: d */
    public static C6859g m28836d(String str) {
        return new C6859g(str);
    }

    /* JADX INFO: renamed from: a */
    public <A extends Appendable> A m28837a(A a10, Iterator<? extends Object> it) throws IOException {
        C6866n.m28866l(a10);
        if (it.hasNext()) {
            a10.append(m28840e(it.next()));
            while (it.hasNext()) {
                a10.append(this.f27045a);
                a10.append(m28840e(it.next()));
            }
        }
        return a10;
    }

    /* JADX INFO: renamed from: b */
    public final StringBuilder m28838b(StringBuilder sb2, Iterable<? extends Object> iterable) {
        return m28839c(sb2, iterable.iterator());
    }

    /* JADX INFO: renamed from: c */
    public final StringBuilder m28839c(StringBuilder sb2, Iterator<? extends Object> it) {
        try {
            m28837a(sb2, it);
            return sb2;
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public CharSequence m28840e(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }
}
