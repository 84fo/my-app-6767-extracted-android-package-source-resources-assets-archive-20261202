package p519w1;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p548x1.C12768a;
import p548x1.C12771d;
import p638kotlin.Metadata;
import p638kotlin.collections.C7212l;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w1.j */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0018\u0010\b\u001a\u0014\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00028\u0001\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0007J\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u0001H\u0001¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\u001a\u0010\u0018\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00028\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001a\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00028\u00012\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010!\u001a\u00028\u00012\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010$J!\u0010%\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b%\u0010\u001cJ'\u0010&\u001a\u00020\n2\u0016\u0010\b\u001a\u0012\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00028\u00010\u0000H\u0016¢\u0006\u0004\b&\u0010\tJ!\u0010'\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b'\u0010\u001cJ\u0019\u0010(\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b(\u0010\u0019J\u001f\u0010(\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00028\u00012\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b*\u0010\u001fJ!\u0010+\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b+\u0010\u001cJ'\u0010+\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010,\u001a\u00028\u00012\u0006\u0010-\u001a\u00028\u0001H\u0016¢\u0006\u0004\b+\u0010.J\u000f\u0010/\u001a\u00020\u0004H\u0016¢\u0006\u0004\b/\u00100J\u001a\u00102\u001a\u00020\u00102\b\u00101\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b2\u0010\u0012J\u000f\u00103\u001a\u00020\u0004H\u0016¢\u0006\u0004\b3\u00100J\u000f\u00105\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u001f\u00108\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u00107\u001a\u00020\u0004H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0004H\u0002¢\u0006\u0004\b:\u00100R\u0016\u0010=\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010<R\u001e\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010?R\u0016\u0010/\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010A¨\u0006B"}, m29992d2 = {"Lw1/j;", "K", "V", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "capacity", "<init>", "(I)V", "map", "(Lw1/j;)V", BuildConfig.FLAVOR, "clear", "()V", "minimumCapacity", "b", "key", BuildConfig.FLAVOR, "containsKey", "(Ljava/lang/Object;)Z", "d", "(Ljava/lang/Object;)I", "value", "a", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "defaultValue", "getOrDefault", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "index", "f", "(I)Ljava/lang/Object;", "j", "i", "(ILjava/lang/Object;)Ljava/lang/Object;", "isEmpty", "()Z", "put", "g", "putIfAbsent", "remove", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "h", "replace", "oldValue", "newValue", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "size", "()I", "other", "equals", "hashCode", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "hash", "c", "(Ljava/lang/Object;I)I", "e", BuildConfig.FLAVOR, "[I", "hashes", BuildConfig.FLAVOR, "[Ljava/lang/Object;", "array", "I", "collection"}, m29993k = 1, m29994mv = {1, 9, 0}, m29996xi = 48)
public class C12405j<K, V> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public int[] hashes;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public Object[] array;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int size;

    public C12405j() {
        this(0, 1, null);
    }

    /* JADX INFO: renamed from: a */
    public final int m47899a(V value) {
        int i10 = this.size * 2;
        Object[] objArr = this.array;
        if (value == null) {
            for (int i11 = 1; i11 < i10; i11 += 2) {
                if (objArr[i11] == null) {
                    return i11 >> 1;
                }
            }
            return -1;
        }
        for (int i12 = 1; i12 < i10; i12 += 2) {
            if (Intrinsics.m30301c(value, objArr[i12])) {
                return i12 >> 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public void m47900b(int minimumCapacity) {
        int i10 = this.size;
        int[] iArr = this.hashes;
        if (iArr.length < minimumCapacity) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, minimumCapacity);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.hashes = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.array, minimumCapacity * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.array = objArrCopyOf;
        }
        if (this.size != i10) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m47901c(K key, int hash) {
        int i10 = this.size;
        if (i10 == 0) {
            return -1;
        }
        int iM48559a = C12768a.m48559a(this.hashes, i10, hash);
        if (iM48559a < 0 || Intrinsics.m30301c(key, this.array[iM48559a << 1])) {
            return iM48559a;
        }
        int i11 = iM48559a + 1;
        while (i11 < i10 && this.hashes[i11] == hash) {
            if (Intrinsics.m30301c(key, this.array[i11 << 1])) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iM48559a - 1; i12 >= 0 && this.hashes[i12] == hash; i12--) {
            if (Intrinsics.m30301c(key, this.array[i12 << 1])) {
                return i12;
            }
        }
        return ~i11;
    }

    public void clear() {
        if (this.size > 0) {
            this.hashes = C12768a.f46425a;
            this.array = C12768a.f46427c;
            this.size = 0;
        }
        if (this.size > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(K key) {
        return m47902d(key) >= 0;
    }

    public boolean containsValue(V value) {
        return m47899a(value) >= 0;
    }

    /* JADX INFO: renamed from: d */
    public int m47902d(K key) {
        return key == null ? m47903e() : m47901c(key, key.hashCode());
    }

    /* JADX INFO: renamed from: e */
    public final int m47903e() {
        int i10 = this.size;
        if (i10 == 0) {
            return -1;
        }
        int iM48559a = C12768a.m48559a(this.hashes, i10, 0);
        if (iM48559a < 0 || this.array[iM48559a << 1] == null) {
            return iM48559a;
        }
        int i11 = iM48559a + 1;
        while (i11 < i10 && this.hashes[i11] == 0) {
            if (this.array[i11 << 1] == null) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iM48559a - 1; i12 >= 0 && this.hashes[i12] == 0; i12--) {
            if (this.array[i12 << 1] == null) {
                return i12;
            }
        }
        return ~i11;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        try {
            if (other instanceof C12405j) {
                if (getSize() != ((C12405j) other).getSize()) {
                    return false;
                }
                C12405j c12405j = (C12405j) other;
                int i10 = this.size;
                for (int i11 = 0; i11 < i10; i11++) {
                    K kM47904f = m47904f(i11);
                    V vM47908j = m47908j(i11);
                    Object obj = c12405j.get(kM47904f);
                    if (vM47908j == null) {
                        if (obj != null || !c12405j.containsKey(kM47904f)) {
                            return false;
                        }
                    } else if (!Intrinsics.m30301c(vM47908j, obj)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(other instanceof Map) || getSize() != ((Map) other).size()) {
                return false;
            }
            int i12 = this.size;
            for (int i13 = 0; i13 < i12; i13++) {
                K kM47904f2 = m47904f(i13);
                V vM47908j2 = m47908j(i13);
                Object obj2 = ((Map) other).get(kM47904f2);
                if (vM47908j2 == null) {
                    if (obj2 != null || !((Map) other).containsKey(kM47904f2)) {
                        return false;
                    }
                } else if (!Intrinsics.m30301c(vM47908j2, obj2)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public K m47904f(int index) {
        boolean z10 = false;
        if (index >= 0 && index < this.size) {
            z10 = true;
        }
        if (!z10) {
            C12771d.m48570a("Expected index to be within 0..size()-1, but was " + index);
        }
        return (K) this.array[index << 1];
    }

    /* JADX INFO: renamed from: g */
    public void m47905g(@NotNull C12405j<? extends K, ? extends V> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        int i10 = map.size;
        m47900b(this.size + i10);
        if (this.size != 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                put(map.m47904f(i11), map.m47908j(i11));
            }
        } else if (i10 > 0) {
            C7212l.m30135g(map.hashes, this.hashes, 0, 0, i10);
            C7212l.m30137i(map.array, this.array, 0, 0, i10 << 1);
            this.size = i10;
        }
    }

    @Nullable
    public V get(K key) {
        int iM47902d = m47902d(key);
        if (iM47902d >= 0) {
            return (V) this.array[(iM47902d << 1) + 1];
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V getOrDefault(@Nullable Object key, V defaultValue) {
        int iM47902d = m47902d(key);
        return iM47902d >= 0 ? (V) this.array[(iM47902d << 1) + 1] : defaultValue;
    }

    /* JADX INFO: renamed from: h */
    public V m47906h(int index) {
        if (!(index >= 0 && index < this.size)) {
            C12771d.m48570a("Expected index to be within 0..size()-1, but was " + index);
        }
        Object[] objArr = this.array;
        int i10 = index << 1;
        V v8 = (V) objArr[i10 + 1];
        int i11 = this.size;
        if (i11 <= 1) {
            clear();
            return v8;
        }
        int i12 = i11 - 1;
        int[] iArr = this.hashes;
        if (iArr.length <= 8 || i11 >= iArr.length / 3) {
            if (index < i12) {
                int i13 = index + 1;
                C7212l.m30135g(iArr, iArr, index, i13, i11);
                Object[] objArr2 = this.array;
                C7212l.m30137i(objArr2, objArr2, i10, i13 << 1, i11 << 1);
            }
            Object[] objArr3 = this.array;
            int i14 = i12 << 1;
            objArr3[i14] = null;
            objArr3[i14 + 1] = null;
        } else {
            int i15 = i11 > 8 ? i11 + (i11 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i15);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.hashes = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.array, i15 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.array = objArrCopyOf;
            if (i11 != this.size) {
                throw new ConcurrentModificationException();
            }
            if (index > 0) {
                C7212l.m30135g(iArr, this.hashes, 0, 0, index);
                C7212l.m30137i(objArr, this.array, 0, 0, i10);
            }
            if (index < i12) {
                int i16 = index + 1;
                C7212l.m30135g(iArr, this.hashes, index, i16, i11);
                C7212l.m30137i(objArr, this.array, i10, i16 << 1, i11 << 1);
            }
        }
        if (i11 != this.size) {
            throw new ConcurrentModificationException();
        }
        this.size = i12;
        return v8;
    }

    public int hashCode() {
        int[] iArr = this.hashes;
        Object[] objArr = this.array;
        int i10 = this.size;
        int i11 = 1;
        int i12 = 0;
        int iHashCode = 0;
        while (i12 < i10) {
            Object obj = objArr[i11];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i12];
            i12++;
            i11 += 2;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public V m47907i(int index, V value) {
        boolean z10 = false;
        if (index >= 0 && index < this.size) {
            z10 = true;
        }
        if (!z10) {
            C12771d.m48570a("Expected index to be within 0..size()-1, but was " + index);
        }
        int i10 = (index << 1) + 1;
        Object[] objArr = this.array;
        V v8 = (V) objArr[i10];
        objArr[i10] = value;
        return v8;
    }

    public boolean isEmpty() {
        return this.size <= 0;
    }

    /* JADX INFO: renamed from: j */
    public V m47908j(int index) {
        boolean z10 = false;
        if (index >= 0 && index < this.size) {
            z10 = true;
        }
        if (!z10) {
            C12771d.m48570a("Expected index to be within 0..size()-1, but was " + index);
        }
        return (V) this.array[(index << 1) + 1];
    }

    @Nullable
    public V put(K key, V value) {
        int i10 = this.size;
        int iHashCode = key != null ? key.hashCode() : 0;
        int iM47901c = key != null ? m47901c(key, iHashCode) : m47903e();
        if (iM47901c >= 0) {
            int i11 = (iM47901c << 1) + 1;
            Object[] objArr = this.array;
            V v8 = (V) objArr[i11];
            objArr[i11] = value;
            return v8;
        }
        int i12 = ~iM47901c;
        int[] iArr = this.hashes;
        if (i10 >= iArr.length) {
            int i13 = 8;
            if (i10 >= 8) {
                i13 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i13 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i13);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.hashes = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.array, i13 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.array = objArrCopyOf;
            if (i10 != this.size) {
                throw new ConcurrentModificationException();
            }
        }
        if (i12 < i10) {
            int[] iArr2 = this.hashes;
            int i14 = i12 + 1;
            C7212l.m30135g(iArr2, iArr2, i14, i12, i10);
            Object[] objArr2 = this.array;
            C7212l.m30137i(objArr2, objArr2, i14 << 1, i12 << 1, this.size << 1);
        }
        int i15 = this.size;
        if (i10 == i15) {
            int[] iArr3 = this.hashes;
            if (i12 < iArr3.length) {
                iArr3[i12] = iHashCode;
                Object[] objArr3 = this.array;
                int i16 = i12 << 1;
                objArr3[i16] = key;
                objArr3[i16 + 1] = value;
                this.size = i15 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Nullable
    public V putIfAbsent(K key, V value) {
        V v8 = get(key);
        return v8 == null ? put(key, value) : v8;
    }

    @Nullable
    public V remove(K key) {
        int iM47902d = m47902d(key);
        if (iM47902d >= 0) {
            return m47906h(iM47902d);
        }
        return null;
    }

    @Nullable
    public V replace(K key, V value) {
        int iM47902d = m47902d(key);
        if (iM47902d >= 0) {
            return m47907i(iM47902d, value);
        }
        return null;
    }

    /* JADX INFO: renamed from: size, reason: from getter */
    public int getSize() {
        return this.size;
    }

    @NotNull
    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.size * 28);
        sb2.append('{');
        int i10 = this.size;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            K kM47904f = m47904f(i11);
            if (kM47904f != sb2) {
                sb2.append(kM47904f);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            V vM47908j = m47908j(i11);
            if (vM47908j != sb2) {
                sb2.append(vM47908j);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C12405j(int i10) {
        this.hashes = i10 == 0 ? C12768a.f46425a : new int[i10];
        this.array = i10 == 0 ? C12768a.f46427c : new Object[i10 << 1];
    }

    public boolean remove(K key, V value) {
        int iM47902d = m47902d(key);
        if (iM47902d < 0 || !Intrinsics.m30301c(value, m47908j(iM47902d))) {
            return false;
        }
        m47906h(iM47902d);
        return true;
    }

    public boolean replace(K key, V oldValue, V newValue) {
        int iM47902d = m47902d(key);
        if (iM47902d < 0 || !Intrinsics.m30301c(oldValue, m47908j(iM47902d))) {
            return false;
        }
        m47907i(iM47902d, newValue);
        return true;
    }

    public /* synthetic */ C12405j(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }

    public C12405j(@Nullable C12405j<? extends K, ? extends V> c12405j) {
        this(0, 1, null);
        if (c12405j != null) {
            m47905g(c12405j);
        }
    }
}
