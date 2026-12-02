package com.google.crypto.tink.shaded.protobuf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2785h implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b */
    public static final AbstractC2785h f10925b = new j(C2765a0.f10869d);

    /* JADX INFO: renamed from: c */
    public static final f f10926c;

    /* JADX INFO: renamed from: d */
    public static final Comparator<AbstractC2785h> f10927d;

    /* JADX INFO: renamed from: a */
    public int f10928a = 0;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$a */
    public class a extends c {

        /* JADX INFO: renamed from: a */
        public int f10929a = 0;

        /* JADX INFO: renamed from: b */
        public final int f10930b;

        public a() {
            this.f10930b = AbstractC2785h.this.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2785h.g
        /* JADX INFO: renamed from: c */
        public byte mo13928c() {
            int i10 = this.f10929a;
            if (i10 >= this.f10930b) {
                throw new NoSuchElementException();
            }
            this.f10929a = i10 + 1;
            return AbstractC2785h.this.mo13920i(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f10929a < this.f10930b;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$b */
    public class b implements Comparator<AbstractC2785h> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AbstractC2785h abstractC2785h, AbstractC2785h abstractC2785h2) {
            g it = abstractC2785h.iterator();
            g it2 = abstractC2785h2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompareTo = Integer.valueOf(AbstractC2785h.m13916w(it.mo13928c())).compareTo(Integer.valueOf(AbstractC2785h.m13916w(it2.mo13928c())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(abstractC2785h.size()).compareTo(Integer.valueOf(abstractC2785h2.size()));
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$c */
    public static abstract class c implements g {
        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(mo13928c());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$d */
    public static final class d implements f {
        public d() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2785h.f
        /* JADX INFO: renamed from: a */
        public byte[] mo13931a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$e */
    public static final class e extends j {

        /* JADX INFO: renamed from: f */
        public final int f10932f;

        /* JADX INFO: renamed from: g */
        public final int f10933g;

        public e(byte[] bArr, int i10, int i11) {
            super(bArr);
            AbstractC2785h.m13911d(i10, i10 + i11, bArr.length);
            this.f10932f = i10;
            this.f10933g = i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2785h.j
        /* JADX INFO: renamed from: E */
        public int mo13932E() {
            return this.f10932f;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2785h.j, com.google.crypto.tink.shaded.protobuf.AbstractC2785h
        /* JADX INFO: renamed from: b */
        public byte mo13918b(int i10) {
            AbstractC2785h.m13910c(i10, size());
            return this.f10936e[this.f10932f + i10];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2785h.j, com.google.crypto.tink.shaded.protobuf.AbstractC2785h
        /* JADX INFO: renamed from: h */
        public void mo13919h(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f10936e, mo13932E() + i10, bArr, i11, i12);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2785h.j, com.google.crypto.tink.shaded.protobuf.AbstractC2785h
        /* JADX INFO: renamed from: i */
        public byte mo13920i(int i10) {
            return this.f10936e[this.f10932f + i10];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2785h.j, com.google.crypto.tink.shaded.protobuf.AbstractC2785h
        public int size() {
            return this.f10933g;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        byte[] mo13931a(byte[] bArr, int i10, int i11);
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$g */
    public interface g extends Iterator<Byte> {
        /* JADX INFO: renamed from: c */
        byte mo13928c();
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$h */
    public static final class h {

        /* JADX INFO: renamed from: a */
        public final AbstractC2794k f10934a;

        /* JADX INFO: renamed from: b */
        public final byte[] f10935b;

        public /* synthetic */ h(int i10, a aVar) {
            this(i10);
        }

        /* JADX INFO: renamed from: a */
        public AbstractC2785h m13933a() {
            this.f10934a.m14186c();
            return new j(this.f10935b);
        }

        /* JADX INFO: renamed from: b */
        public AbstractC2794k m13934b() {
            return this.f10934a;
        }

        public h(int i10) {
            byte[] bArr = new byte[i10];
            this.f10935b = bArr;
            this.f10934a = AbstractC2794k.m14144f0(bArr);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$i */
    public static abstract class i extends AbstractC2785h {
        public /* synthetic */ i(a aVar) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2785h, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }

        public i() {
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$j */
    public static class j extends i {

        /* JADX INFO: renamed from: e */
        public final byte[] f10936e;

        public j(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.f10936e = bArr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2785h
        /* JADX INFO: renamed from: C */
        public final void mo13917C(AbstractC2782g abstractC2782g) {
            abstractC2782g.mo13893a(this.f10936e, mo13932E(), size());
        }

        /* JADX INFO: renamed from: D */
        public final boolean m13935D(AbstractC2785h abstractC2785h, int i10, int i11) {
            if (i11 > abstractC2785h.size()) {
                throw new IllegalArgumentException("Length too large: " + i11 + size());
            }
            int i12 = i10 + i11;
            if (i12 > abstractC2785h.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i10 + ", " + i11 + ", " + abstractC2785h.size());
            }
            if (!(abstractC2785h instanceof j)) {
                return abstractC2785h.mo13925t(i10, i12).equals(mo13925t(0, i11));
            }
            j jVar = (j) abstractC2785h;
            byte[] bArr = this.f10936e;
            byte[] bArr2 = jVar.f10936e;
            int iMo13932E = mo13932E() + i11;
            int iMo13932E2 = mo13932E();
            int iMo13932E3 = jVar.mo13932E() + i10;
            while (iMo13932E2 < iMo13932E) {
                if (bArr[iMo13932E2] != bArr2[iMo13932E3]) {
                    return false;
                }
                iMo13932E2++;
                iMo13932E3++;
            }
            return true;
        }

        /* JADX INFO: renamed from: E */
        public int mo13932E() {
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2785h
        /* JADX INFO: renamed from: b */
        public byte mo13918b(int i10) {
            return this.f10936e[i10];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2785h
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC2785h) || size() != ((AbstractC2785h) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof j)) {
                return obj.equals(this);
            }
            j jVar = (j) obj;
            int iM13924q = m13924q();
            int iM13924q2 = jVar.m13924q();
            if (iM13924q == 0 || iM13924q2 == 0 || iM13924q == iM13924q2) {
                return m13935D(jVar, 0, size());
            }
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2785h
        /* JADX INFO: renamed from: h */
        public void mo13919h(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f10936e, i10, bArr, i11, i12);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2785h
        /* JADX INFO: renamed from: i */
        public byte mo13920i(int i10) {
            return this.f10936e[i10];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2785h
        /* JADX INFO: renamed from: m */
        public final AbstractC2788i mo13922m() {
            return AbstractC2788i.m13944k(this.f10936e, mo13932E(), size(), true);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2785h
        /* JADX INFO: renamed from: n */
        public final int mo13923n(int i10, int i11, int i12) {
            return C2765a0.m13743h(i10, this.f10936e, mo13932E() + i11, i12);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2785h
        public int size() {
            return this.f10936e.length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2785h
        /* JADX INFO: renamed from: t */
        public final AbstractC2785h mo13925t(int i10, int i11) {
            int iM13911d = AbstractC2785h.m13911d(i10, i11, size());
            return iM13911d == 0 ? AbstractC2785h.f10925b : new e(this.f10936e, mo13932E() + i10, iM13911d);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$k */
    public static final class k implements f {
        public k() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2785h.f
        /* JADX INFO: renamed from: a */
        public byte[] mo13931a(byte[] bArr, int i10, int i11) {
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
        f10926c = C2773d.m13775c() ? new k(aVar) : new d(aVar);
        f10927d = new b();
    }

    /* JADX INFO: renamed from: A */
    public static AbstractC2785h m13907A(byte[] bArr) {
        return new j(bArr);
    }

    /* JADX INFO: renamed from: B */
    public static AbstractC2785h m13908B(byte[] bArr, int i10, int i11) {
        return new e(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: c */
    public static void m13910c(int i10, int i11) {
        if (((i11 - (i10 + 1)) | i10) < 0) {
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m13911d(int i10, int i11, int i12) {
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
    public static AbstractC2785h m13912e(byte[] bArr) {
        return m13913f(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC2785h m13913f(byte[] bArr, int i10, int i11) {
        m13911d(i10, i10 + i11, bArr.length);
        return new j(f10926c.mo13931a(bArr, i10, i11));
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC2785h m13914g(String str) {
        return new j(str.getBytes(C2765a0.f10867b));
    }

    /* JADX INFO: renamed from: l */
    public static h m13915l(int i10) {
        return new h(i10, null);
    }

    /* JADX INFO: renamed from: w */
    public static int m13916w(byte b10) {
        return b10 & 255;
    }

    /* JADX INFO: renamed from: C */
    public abstract void mo13917C(AbstractC2782g abstractC2782g);

    /* JADX INFO: renamed from: b */
    public abstract byte mo13918b(int i10);

    public abstract boolean equals(Object obj);

    /* JADX INFO: renamed from: h */
    public abstract void mo13919h(byte[] bArr, int i10, int i11, int i12);

    public final int hashCode() {
        int iMo13923n = this.f10928a;
        if (iMo13923n == 0) {
            int size = size();
            iMo13923n = mo13923n(size, 0, size);
            if (iMo13923n == 0) {
                iMo13923n = 1;
            }
            this.f10928a = iMo13923n;
        }
        return iMo13923n;
    }

    /* JADX INFO: renamed from: i */
    public abstract byte mo13920i(int i10);

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public g iterator() {
        return new a();
    }

    /* JADX INFO: renamed from: m */
    public abstract AbstractC2788i mo13922m();

    /* JADX INFO: renamed from: n */
    public abstract int mo13923n(int i10, int i11, int i12);

    /* JADX INFO: renamed from: q */
    public final int m13924q() {
        return this.f10928a;
    }

    public abstract int size();

    /* JADX INFO: renamed from: t */
    public abstract AbstractC2785h mo13925t(int i10, int i11);

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), m13927x());
    }

    /* JADX INFO: renamed from: v */
    public final byte[] m13926v() {
        int size = size();
        if (size == 0) {
            return C2765a0.f10869d;
        }
        byte[] bArr = new byte[size];
        mo13919h(bArr, 0, 0, size);
        return bArr;
    }

    /* JADX INFO: renamed from: x */
    public final String m13927x() {
        if (size() <= 50) {
            return C2799l1.m14313a(this);
        }
        return C2799l1.m14313a(mo13925t(0, 47)) + "...";
    }
}
