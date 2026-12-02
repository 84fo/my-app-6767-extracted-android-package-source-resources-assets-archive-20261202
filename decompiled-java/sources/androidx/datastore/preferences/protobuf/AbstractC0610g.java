package androidx.datastore.preferences.protobuf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0610g implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b */
    public static final AbstractC0610g f2541b = new j(C0662z.f2847d);

    /* JADX INFO: renamed from: c */
    public static final f f2542c;

    /* JADX INFO: renamed from: d */
    public static final Comparator<AbstractC0610g> f2543d;

    /* JADX INFO: renamed from: a */
    public int f2544a = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$a */
    public class a extends c {

        /* JADX INFO: renamed from: a */
        public int f2545a = 0;

        /* JADX INFO: renamed from: b */
        public final int f2546b;

        public a() {
            this.f2546b = AbstractC0610g.this.size();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0610g.g
        /* JADX INFO: renamed from: c */
        public byte mo2698c() {
            int i10 = this.f2545a;
            if (i10 >= this.f2546b) {
                throw new NoSuchElementException();
            }
            this.f2545a = i10 + 1;
            return AbstractC0610g.this.mo2690i(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f2545a < this.f2546b;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$b */
    public class b implements Comparator<AbstractC0610g> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AbstractC0610g abstractC0610g, AbstractC0610g abstractC0610g2) {
            g it = abstractC0610g.iterator();
            g it2 = abstractC0610g2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompareTo = Integer.valueOf(AbstractC0610g.m2686w(it.mo2698c())).compareTo(Integer.valueOf(AbstractC0610g.m2686w(it2.mo2698c())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(abstractC0610g.size()).compareTo(Integer.valueOf(abstractC0610g2.size()));
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$c */
    public static abstract class c implements g {
        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(mo2698c());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$d */
    public static final class d implements f {
        public d() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0610g.f
        /* JADX INFO: renamed from: a */
        public byte[] mo2701a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$e */
    public static final class e extends j {

        /* JADX INFO: renamed from: f */
        public final int f2548f;

        /* JADX INFO: renamed from: g */
        public final int f2549g;

        public e(byte[] bArr, int i10, int i11) {
            super(bArr);
            AbstractC0610g.m2681d(i10, i10 + i11, bArr.length);
            this.f2548f = i10;
            this.f2549g = i11;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0610g.j
        /* JADX INFO: renamed from: E */
        public int mo2702E() {
            return this.f2548f;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0610g.j, androidx.datastore.preferences.protobuf.AbstractC0610g
        /* JADX INFO: renamed from: b */
        public byte mo2688b(int i10) {
            AbstractC0610g.m2680c(i10, size());
            return this.f2552e[this.f2548f + i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0610g.j, androidx.datastore.preferences.protobuf.AbstractC0610g
        /* JADX INFO: renamed from: h */
        public void mo2689h(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f2552e, mo2702E() + i10, bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0610g.j, androidx.datastore.preferences.protobuf.AbstractC0610g
        /* JADX INFO: renamed from: i */
        public byte mo2690i(int i10) {
            return this.f2552e[this.f2548f + i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0610g.j, androidx.datastore.preferences.protobuf.AbstractC0610g
        public int size() {
            return this.f2549g;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        byte[] mo2701a(byte[] bArr, int i10, int i11);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$g */
    public interface g extends Iterator<Byte> {
        /* JADX INFO: renamed from: c */
        byte mo2698c();
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$h */
    public static final class h {

        /* JADX INFO: renamed from: a */
        public final AbstractC0619j f2550a;

        /* JADX INFO: renamed from: b */
        public final byte[] f2551b;

        public /* synthetic */ h(int i10, a aVar) {
            this(i10);
        }

        /* JADX INFO: renamed from: a */
        public AbstractC0610g m2703a() {
            this.f2550a.m2946c();
            return new j(this.f2551b);
        }

        /* JADX INFO: renamed from: b */
        public AbstractC0619j m2704b() {
            return this.f2550a;
        }

        public h(int i10) {
            byte[] bArr = new byte[i10];
            this.f2551b = bArr;
            this.f2550a = AbstractC0619j.m2897f0(bArr);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$i */
    public static abstract class i extends AbstractC0610g {
        public /* synthetic */ i(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0610g, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }

        public i() {
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$j */
    public static class j extends i {

        /* JADX INFO: renamed from: e */
        public final byte[] f2552e;

        public j(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.f2552e = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0610g
        /* JADX INFO: renamed from: C */
        public final void mo2687C(AbstractC0607f abstractC0607f) {
            abstractC0607f.mo2631a(this.f2552e, mo2702E(), size());
        }

        /* JADX INFO: renamed from: D */
        public final boolean m2705D(AbstractC0610g abstractC0610g, int i10, int i11) {
            if (i11 > abstractC0610g.size()) {
                throw new IllegalArgumentException("Length too large: " + i11 + size());
            }
            int i12 = i10 + i11;
            if (i12 > abstractC0610g.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i10 + ", " + i11 + ", " + abstractC0610g.size());
            }
            if (!(abstractC0610g instanceof j)) {
                return abstractC0610g.mo2695t(i10, i12).equals(mo2695t(0, i11));
            }
            j jVar = (j) abstractC0610g;
            byte[] bArr = this.f2552e;
            byte[] bArr2 = jVar.f2552e;
            int iMo2702E = mo2702E() + i11;
            int iMo2702E2 = mo2702E();
            int iMo2702E3 = jVar.mo2702E() + i10;
            while (iMo2702E2 < iMo2702E) {
                if (bArr[iMo2702E2] != bArr2[iMo2702E3]) {
                    return false;
                }
                iMo2702E2++;
                iMo2702E3++;
            }
            return true;
        }

        /* JADX INFO: renamed from: E */
        public int mo2702E() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0610g
        /* JADX INFO: renamed from: b */
        public byte mo2688b(int i10) {
            return this.f2552e[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0610g
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC0610g) || size() != ((AbstractC0610g) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof j)) {
                return obj.equals(this);
            }
            j jVar = (j) obj;
            int iM2694q = m2694q();
            int iM2694q2 = jVar.m2694q();
            if (iM2694q == 0 || iM2694q2 == 0 || iM2694q == iM2694q2) {
                return m2705D(jVar, 0, size());
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0610g
        /* JADX INFO: renamed from: h */
        public void mo2689h(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f2552e, i10, bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0610g
        /* JADX INFO: renamed from: i */
        public byte mo2690i(int i10) {
            return this.f2552e[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0610g
        /* JADX INFO: renamed from: m */
        public final AbstractC0613h mo2692m() {
            return AbstractC0613h.m2722k(this.f2552e, mo2702E(), size(), true);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0610g
        /* JADX INFO: renamed from: n */
        public final int mo2693n(int i10, int i11, int i12) {
            return C0662z.m3482h(i10, this.f2552e, mo2702E() + i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0610g
        public int size() {
            return this.f2552e.length;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0610g
        /* JADX INFO: renamed from: t */
        public final AbstractC0610g mo2695t(int i10, int i11) {
            int iM2681d = AbstractC0610g.m2681d(i10, i11, size());
            return iM2681d == 0 ? AbstractC0610g.f2541b : new e(this.f2552e, mo2702E() + i10, iM2681d);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$k */
    public static final class k implements f {
        public k() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0610g.f
        /* JADX INFO: renamed from: a */
        public byte[] mo2701a(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }

        public /* synthetic */ k(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        f2542c = C0601d.m2609c() ? new k(aVar) : new d(aVar);
        f2543d = new b();
    }

    /* JADX INFO: renamed from: A */
    public static AbstractC0610g m2677A(byte[] bArr) {
        return new j(bArr);
    }

    /* JADX INFO: renamed from: B */
    public static AbstractC0610g m2678B(byte[] bArr, int i10, int i11) {
        return new e(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: c */
    public static void m2680c(int i10, int i11) {
        if (((i11 - (i10 + 1)) | i10) < 0) {
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m2681d(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i10 + " < 0");
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i10 + ", " + i11);
        }
        throw new IndexOutOfBoundsException("End index: " + i11 + " >= " + i12);
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC0610g m2682e(byte[] bArr) {
        return m2683f(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC0610g m2683f(byte[] bArr, int i10, int i11) {
        m2681d(i10, i10 + i11, bArr.length);
        return new j(f2542c.mo2701a(bArr, i10, i11));
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC0610g m2684g(String str) {
        return new j(str.getBytes(C0662z.f2845b));
    }

    /* JADX INFO: renamed from: l */
    public static h m2685l(int i10) {
        return new h(i10, null);
    }

    /* JADX INFO: renamed from: w */
    public static int m2686w(byte b10) {
        return b10 & 255;
    }

    /* JADX INFO: renamed from: C */
    public abstract void mo2687C(AbstractC0607f abstractC0607f);

    /* JADX INFO: renamed from: b */
    public abstract byte mo2688b(int i10);

    public abstract boolean equals(Object obj);

    /* JADX INFO: renamed from: h */
    public abstract void mo2689h(byte[] bArr, int i10, int i11, int i12);

    public final int hashCode() {
        int iMo2693n = this.f2544a;
        if (iMo2693n == 0) {
            int size = size();
            iMo2693n = mo2693n(size, 0, size);
            if (iMo2693n == 0) {
                iMo2693n = 1;
            }
            this.f2544a = iMo2693n;
        }
        return iMo2693n;
    }

    /* JADX INFO: renamed from: i */
    public abstract byte mo2690i(int i10);

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public g iterator() {
        return new a();
    }

    /* JADX INFO: renamed from: m */
    public abstract AbstractC0613h mo2692m();

    /* JADX INFO: renamed from: n */
    public abstract int mo2693n(int i10, int i11, int i12);

    /* JADX INFO: renamed from: q */
    public final int m2694q() {
        return this.f2544a;
    }

    public abstract int size();

    /* JADX INFO: renamed from: t */
    public abstract AbstractC0610g mo2695t(int i10, int i11);

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), m2697x());
    }

    /* JADX INFO: renamed from: v */
    public final byte[] m2696v() {
        int size = size();
        if (size == 0) {
            return C0662z.f2847d;
        }
        byte[] bArr = new byte[size];
        mo2689h(bArr, 0, 0, size);
        return bArr;
    }

    /* JADX INFO: renamed from: x */
    public final String m2697x() {
        if (size() <= 50) {
            return C0627l1.m3112a(this);
        }
        return C0627l1.m3112a(mo2695t(0, 47)) + "...";
    }
}
