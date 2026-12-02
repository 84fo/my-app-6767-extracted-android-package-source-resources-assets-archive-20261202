package ke;

import java.util.NoSuchElementException;
import je.C6866n;

/* JADX INFO: renamed from: ke.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7112b<T> extends AbstractC7159y0<T> {

    /* JADX INFO: renamed from: a */
    public b f27862a = b.NOT_READY;

    /* JADX INFO: renamed from: b */
    public T f27863b;

    /* JADX INFO: renamed from: ke.b$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f27864a;

        static {
            int[] iArr = new int[b.values().length];
            f27864a = iArr;
            try {
                iArr[b.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27864a[b.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: ke.b$b */
    public enum b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    /* JADX INFO: renamed from: b */
    public abstract T mo29638b();

    /* JADX INFO: renamed from: d */
    public final T m29639d() {
        this.f27862a = b.DONE;
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m29640e() {
        this.f27862a = b.FAILED;
        this.f27863b = mo29638b();
        if (this.f27862a == b.DONE) {
            return false;
        }
        this.f27862a = b.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        C6866n.m28872r(this.f27862a != b.FAILED);
        int i10 = a.f27864a[this.f27862a.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 != 2) {
            return m29640e();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f27862a = b.NOT_READY;
        T t8 = (T) C7131k0.m29768a(this.f27863b);
        this.f27863b = null;
        return t8;
    }
}
