package je;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: je.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6854b<T> implements Iterator<T> {

    /* JADX INFO: renamed from: a */
    public b f27034a = b.NOT_READY;

    /* JADX INFO: renamed from: b */
    public T f27035b;

    /* JADX INFO: renamed from: je.b$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f27036a;

        static {
            int[] iArr = new int[b.values().length];
            f27036a = iArr;
            try {
                iArr[b.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27036a[b.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: je.b$b */
    public enum b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    /* JADX INFO: renamed from: b */
    public abstract T mo28823b();

    /* JADX INFO: renamed from: d */
    public final T m28824d() {
        this.f27034a = b.DONE;
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m28825e() {
        this.f27034a = b.FAILED;
        this.f27035b = mo28823b();
        if (this.f27034a == b.DONE) {
            return false;
        }
        this.f27034a = b.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        C6866n.m28872r(this.f27034a != b.FAILED);
        int i10 = a.f27036a[this.f27034a.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 != 2) {
            return m28825e();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f27034a = b.NOT_READY;
        T t8 = (T) C6861i.m28847a(this.f27035b);
        this.f27035b = null;
        return t8;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
