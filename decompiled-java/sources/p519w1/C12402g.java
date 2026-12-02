package p519w1;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p548x1.C12768a;
import p548x1.C12771d;
import p638kotlin.Metadata;
import p638kotlin.collections.C7212l;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w1.g */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0006J\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020\u001d8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b \u0010%R\u0016\u0010)\u001a\u00020'8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u001e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0*8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010,R\u0016\u00100\u001a\u00020\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, m29992d2 = {"Lw1/g;", "E", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "initialCapacity", "<init>", "(I)V", "b", "()Lw1/g;", BuildConfig.FLAVOR, "key", "e", "(J)Ljava/lang/Object;", BuildConfig.FLAVOR, "l", "(J)V", "index", "o", "value", "k", "(JLjava/lang/Object;)V", "p", "()I", "i", "(I)J", "q", "(I)Ljava/lang/Object;", "f", "(J)I", BuildConfig.FLAVOR, "c", "(J)Z", "a", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Z", "garbage", BuildConfig.FLAVOR, "[J", "keys", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "[Ljava/lang/Object;", "values", "d", "I", "size", "collection"}, m29993k = 1, m29994mv = {1, 9, 0}, m29996xi = 48)
public class C12402g<E> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public /* synthetic */ boolean garbage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public /* synthetic */ long[] keys;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public /* synthetic */ Object[] values;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public /* synthetic */ int size;

    public C12402g() {
        this(0, 1, null);
    }

    /* JADX INFO: renamed from: a */
    public void m47878a() {
        int i10 = this.size;
        Object[] objArr = this.values;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.size = 0;
        this.garbage = false;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C12402g<E> clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.m30302d(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        C12402g<E> c12402g = (C12402g) objClone;
        c12402g.keys = (long[]) this.keys.clone();
        c12402g.values = (Object[]) this.values.clone();
        return c12402g;
    }

    /* JADX INFO: renamed from: c */
    public boolean m47880c(long key) {
        return m47882f(key) >= 0;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public E m47881e(long key) {
        int iM48560b = C12768a.m48560b(this.keys, this.size, key);
        if (iM48560b < 0 || this.values[iM48560b] == C12403h.f45609a) {
            return null;
        }
        return (E) this.values[iM48560b];
    }

    /* JADX INFO: renamed from: f */
    public int m47882f(long key) {
        if (this.garbage) {
            int i10 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != C12403h.f45609a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.garbage = false;
            this.size = i11;
        }
        return C12768a.m48560b(this.keys, this.size, key);
    }

    /* JADX INFO: renamed from: i */
    public long m47883i(int index) {
        if (!(index >= 0 && index < this.size)) {
            C12771d.m48570a("Expected index to be within 0..size()-1, but was " + index);
        }
        if (this.garbage) {
            int i10 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != C12403h.f45609a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.garbage = false;
            this.size = i11;
        }
        return this.keys[index];
    }

    /* JADX INFO: renamed from: k */
    public void m47884k(long key, E value) {
        int iM48560b = C12768a.m48560b(this.keys, this.size, key);
        if (iM48560b >= 0) {
            this.values[iM48560b] = value;
            return;
        }
        int i10 = ~iM48560b;
        if (i10 < this.size && this.values[i10] == C12403h.f45609a) {
            this.keys[i10] = key;
            this.values[i10] = value;
            return;
        }
        if (this.garbage) {
            int i11 = this.size;
            long[] jArr = this.keys;
            if (i11 >= jArr.length) {
                Object[] objArr = this.values;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    Object obj = objArr[i13];
                    if (obj != C12403h.f45609a) {
                        if (i13 != i12) {
                            jArr[i12] = jArr[i13];
                            objArr[i12] = obj;
                            objArr[i13] = null;
                        }
                        i12++;
                    }
                }
                this.garbage = false;
                this.size = i12;
                i10 = ~C12768a.m48560b(this.keys, i12, key);
            }
        }
        int i14 = this.size;
        if (i14 >= this.keys.length) {
            int iM48564f = C12768a.m48564f(i14 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.keys, iM48564f);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
            this.keys = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iM48564f);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.values = objArrCopyOf;
        }
        int i15 = this.size;
        if (i15 - i10 != 0) {
            long[] jArr2 = this.keys;
            int i16 = i10 + 1;
            C7212l.m30136h(jArr2, jArr2, i16, i10, i15);
            Object[] objArr2 = this.values;
            C7212l.m30137i(objArr2, objArr2, i16, i10, this.size);
        }
        this.keys[i10] = key;
        this.values[i10] = value;
        this.size++;
    }

    /* JADX INFO: renamed from: l */
    public void m47885l(long key) {
        int iM48560b = C12768a.m48560b(this.keys, this.size, key);
        if (iM48560b < 0 || this.values[iM48560b] == C12403h.f45609a) {
            return;
        }
        this.values[iM48560b] = C12403h.f45609a;
        this.garbage = true;
    }

    /* JADX INFO: renamed from: o */
    public void m47886o(int index) {
        if (this.values[index] != C12403h.f45609a) {
            this.values[index] = C12403h.f45609a;
            this.garbage = true;
        }
    }

    /* JADX INFO: renamed from: p */
    public int m47887p() {
        if (this.garbage) {
            int i10 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != C12403h.f45609a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.garbage = false;
            this.size = i11;
        }
        return this.size;
    }

    /* JADX INFO: renamed from: q */
    public E m47888q(int index) {
        if (!(index >= 0 && index < this.size)) {
            C12771d.m48570a("Expected index to be within 0..size()-1, but was " + index);
        }
        if (this.garbage) {
            int i10 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != C12403h.f45609a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.garbage = false;
            this.size = i11;
        }
        return (E) this.values[index];
    }

    @NotNull
    public String toString() {
        if (m47887p() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.size * 28);
        sb2.append('{');
        int i10 = this.size;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(m47883i(i11));
            sb2.append('=');
            E eM47888q = m47888q(i11);
            if (eM47888q != sb2) {
                sb2.append(eM47888q);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C12402g(int i10) {
        if (i10 == 0) {
            this.keys = C12768a.f46426b;
            this.values = C12768a.f46427c;
        } else {
            int iM48564f = C12768a.m48564f(i10);
            this.keys = new long[iM48564f];
            this.values = new Object[iM48564f];
        }
    }

    public /* synthetic */ C12402g(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
