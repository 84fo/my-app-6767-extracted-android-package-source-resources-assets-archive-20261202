package p634zt;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;
import p400qu.InterfaceC10549a;
import p638kotlin.Metadata;
import p638kotlin.collections.C7214m;
import p638kotlin.jvm.internal.C7257g;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: zt.v */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\t\b\u0087@\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aJ\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001e\u001a\u00020\u00198\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \u0088\u0001\u001e\u0092\u0001\u00020\u0019¨\u0006\""}, m29992d2 = {"Lzt/v;", BuildConfig.FLAVOR, "Lzt/u;", BuildConfig.FLAVOR, "i", "([B)Ljava/util/Iterator;", "element", BuildConfig.FLAVOR, "b", "([BB)Z", "elements", "c", "([BLjava/util/Collection;)Z", "h", "([B)Z", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "a", "[B", "getStorage$annotations", "()V", "storage", "f", "([B)I", "size", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13954v implements Collection<C13953u>, InterfaceC10549a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final byte[] storage;

    /* JADX INFO: renamed from: zt.v$a */
    @Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000f¨\u0006\u0011"}, m29992d2 = {"Lzt/v$a;", BuildConfig.FLAVOR, "Lzt/u;", BuildConfig.FLAVOR, "array", "<init>", "([B)V", BuildConfig.FLAVOR, "hasNext", "()Z", "b", "()B", "a", "[B", BuildConfig.FLAVOR, "I", "index", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements Iterator<C13953u>, InterfaceC10549a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final byte[] array;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public int index;

        public a(@NotNull byte[] array) {
            Intrinsics.checkNotNullParameter(array, "array");
            this.array = array;
        }

        /* JADX INFO: renamed from: b */
        public byte m52726b() {
            int i10 = this.index;
            byte[] bArr = this.array;
            if (i10 >= bArr.length) {
                throw new NoSuchElementException(String.valueOf(this.index));
            }
            this.index = i10 + 1;
            return C13953u.m52710b(bArr[i10]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index < this.array.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ C13953u next() {
            return C13953u.m52709a(m52726b());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m52715b(byte[] bArr, byte b) {
        return C7214m.m30157C(bArr, b);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m52716c(byte[] bArr, @NotNull Collection<C13953u> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Collection<C13953u> collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!(obj instanceof C13953u) || !C7214m.m30157C(bArr, ((C13953u) obj).getData())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m52717d(byte[] bArr, Object obj) {
        return (obj instanceof C13954v) && Intrinsics.m30301c(bArr, ((C13954v) obj).getStorage());
    }

    /* JADX INFO: renamed from: f */
    public static int m52718f(byte[] bArr) {
        return bArr.length;
    }

    /* JADX INFO: renamed from: g */
    public static int m52719g(byte[] bArr) {
        return Arrays.hashCode(bArr);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m52720h(byte[] bArr) {
        return bArr.length == 0;
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public static Iterator<C13953u> m52721i(byte[] bArr) {
        return new a(bArr);
    }

    /* JADX INFO: renamed from: j */
    public static String m52722j(byte[] bArr) {
        return "UByteArray(storage=" + Arrays.toString(bArr) + ')';
    }

    /* JADX INFO: renamed from: a */
    public boolean m52723a(byte b) {
        return m52715b(this.storage, b);
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(C13953u c13953u) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends C13953u> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C13953u) {
            return m52723a(((C13953u) obj).getData());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(@NotNull Collection<?> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return m52716c(this.storage, elements);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int size() {
        return m52718f(this.storage);
    }

    @Override // java.util.Collection
    public boolean equals(Object other) {
        return m52717d(this.storage, other);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m52719g(this.storage);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m52720h(this.storage);
    }

    @Override // java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<C13953u> iterator() {
        return m52721i(this.storage);
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final /* synthetic */ byte[] getStorage() {
        return this.storage;
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return C7257g.m30358a(this);
    }

    public String toString() {
        return m52722j(this.storage);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return (T[]) C7257g.m30359b(this, array);
    }
}
