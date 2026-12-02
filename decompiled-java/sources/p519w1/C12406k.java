package p519w1;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p548x1.C12768a;
import p638kotlin.Metadata;
import p638kotlin.collections.C7212l;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w1.k */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u000bJ\u0017\u0010\u0016\u001a\u00020\u00032\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u000fJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u001e8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001fR\u0016\u0010#\u001a\u00020!8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u001e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0$8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u0016\u0010*\u001a\u00020\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, m29992d2 = {"Lw1/k;", "E", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "initialCapacity", "<init>", "(I)V", "c", "()Lw1/k;", "key", "e", "(I)Ljava/lang/Object;", "value", BuildConfig.FLAVOR, "k", "(ILjava/lang/Object;)V", "l", "()I", "index", "i", "(I)I", "o", "f", "(Ljava/lang/Object;)I", "b", "()V", "a", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "Z", "garbage", BuildConfig.FLAVOR, "[I", "keys", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "[Ljava/lang/Object;", "values", "d", "I", "size", "collection"}, m29993k = 1, m29994mv = {1, 9, 0}, m29996xi = 48)
public class C12406k<E> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public /* synthetic */ boolean garbage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public /* synthetic */ int[] keys;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public /* synthetic */ Object[] values;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public /* synthetic */ int size;

    public C12406k() {
        this(0, 1, null);
    }

    /* JADX INFO: renamed from: a */
    public void m47909a(int key, E value) {
        int i10 = this.size;
        if (i10 != 0 && key <= this.keys[i10 - 1]) {
            m47915k(key, value);
            return;
        }
        if (this.garbage && i10 >= this.keys.length) {
            C12407l.m47921d(this);
        }
        int i11 = this.size;
        if (i11 >= this.keys.length) {
            int iM48563e = C12768a.m48563e(i11 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.keys, iM48563e);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iM48563e);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.values = objArrCopyOf;
        }
        this.keys[i11] = key;
        this.values[i11] = value;
        this.size = i11 + 1;
    }

    /* JADX INFO: renamed from: b */
    public void m47910b() {
        int i10 = this.size;
        Object[] objArr = this.values;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.size = 0;
        this.garbage = false;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C12406k<E> clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.m30302d(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        C12406k<E> c12406k = (C12406k) objClone;
        c12406k.keys = (int[]) this.keys.clone();
        c12406k.values = (Object[]) this.values.clone();
        return c12406k;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public E m47912e(int key) {
        return (E) C12407l.m47920c(this, key);
    }

    /* JADX INFO: renamed from: f */
    public int m47913f(E value) {
        if (this.garbage) {
            C12407l.m47921d(this);
        }
        int i10 = this.size;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.values[i11] == value) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: i */
    public int m47914i(int index) {
        if (this.garbage) {
            C12407l.m47921d(this);
        }
        return this.keys[index];
    }

    /* JADX INFO: renamed from: k */
    public void m47915k(int key, E value) {
        int iM48559a = C12768a.m48559a(this.keys, this.size, key);
        if (iM48559a >= 0) {
            this.values[iM48559a] = value;
            return;
        }
        int i10 = ~iM48559a;
        if (i10 < this.size && this.values[i10] == C12407l.f45626a) {
            this.keys[i10] = key;
            this.values[i10] = value;
            return;
        }
        if (this.garbage && this.size >= this.keys.length) {
            C12407l.m47921d(this);
            i10 = ~C12768a.m48559a(this.keys, this.size, key);
        }
        int i11 = this.size;
        if (i11 >= this.keys.length) {
            int iM48563e = C12768a.m48563e(i11 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.keys, iM48563e);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iM48563e);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.values = objArrCopyOf;
        }
        int i12 = this.size;
        if (i12 - i10 != 0) {
            int[] iArr = this.keys;
            int i13 = i10 + 1;
            C7212l.m30135g(iArr, iArr, i13, i10, i12);
            Object[] objArr = this.values;
            C7212l.m30137i(objArr, objArr, i13, i10, this.size);
        }
        this.keys[i10] = key;
        this.values[i10] = value;
        this.size++;
    }

    /* JADX INFO: renamed from: l */
    public int m47916l() {
        if (this.garbage) {
            C12407l.m47921d(this);
        }
        return this.size;
    }

    /* JADX INFO: renamed from: o */
    public E m47917o(int index) {
        if (this.garbage) {
            C12407l.m47921d(this);
        }
        Object[] objArr = this.values;
        if (index < objArr.length) {
            return (E) objArr[index];
        }
        C12400e c12400e = C12400e.f45601a;
        throw new ArrayIndexOutOfBoundsException();
    }

    @NotNull
    public String toString() {
        if (m47916l() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.size * 28);
        sb2.append('{');
        int i10 = this.size;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(m47914i(i11));
            sb2.append('=');
            E eM47917o = m47917o(i11);
            if (eM47917o != this) {
                sb2.append(eM47917o);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C12406k(int i10) {
        if (i10 == 0) {
            this.keys = C12768a.f46425a;
            this.values = C12768a.f46427c;
        } else {
            int iM48563e = C12768a.m48563e(i10);
            this.keys = new int[iM48563e];
            this.values = new Object[iM48563e];
        }
    }

    public /* synthetic */ C12406k(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
