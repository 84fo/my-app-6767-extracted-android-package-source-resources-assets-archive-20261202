package p157gv;

import com.github.luben.zstd.BuildConfig;
import java.lang.Comparable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p157gv.InterfaceC6050q0;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gv.p0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000*\u0012\b\u0000\u0010\u0003*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0004j\u0002`\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00018\u0000H\u0001¢\u0006\u0004\b\u000f\u0010\tJ\u0017\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00028\u0000H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0010H\u0082\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0010H\u0082\u0010¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR$\u0010$\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00108F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010\u0018R\u0011\u0010'\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u000b\u0010)\u001a\u00020(8\u0002X\u0082\u0004¨\u0006*"}, m29992d2 = {"Lgv/p0;", "Lgv/q0;", BuildConfig.FLAVOR, "T", BuildConfig.FLAVOR, "Lkotlinx/coroutines/internal/SynchronizedObject;", "<init>", "()V", "f", "()Lgv/q0;", "j", "node", BuildConfig.FLAVOR, "h", "(Lgv/q0;)Z", "b", BuildConfig.FLAVOR, "index", "i", "(I)Lgv/q0;", BuildConfig.FLAVOR, "a", "(Lgv/q0;)V", "m", "(I)V", "l", BuildConfig.FLAVOR, "g", "()[Lgv/q0;", "n", "(II)V", "[Lgv/q0;", "value", "c", "()I", "k", "size", "e", "()Z", "isEmpty", "Lkotlinx/atomicfu/AtomicInt;", "_size", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public class C6048p0<T extends InterfaceC6050q0 & Comparable<? super T>> {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f23316b = AtomicIntegerFieldUpdater.newUpdater(C6048p0.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    @Nullable
    public T[] a;

    /* JADX INFO: renamed from: a */
    public final void m26480a(@NotNull T node) {
        node.mo5869d(this);
        InterfaceC6050q0[] interfaceC6050q0ArrM26485g = m26485g();
        int iM26482c = m26482c();
        m26489k(iM26482c + 1);
        interfaceC6050q0ArrM26485g[iM26482c] = node;
        node.setIndex(iM26482c);
        m26491m(iM26482c);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final T m26481b() {
        T[] tArr = this.a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final int m26482c() {
        return f23316b.get(this);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m26483e() {
        return m26482c() == 0;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final T m26484f() {
        T t8;
        synchronized (this) {
            t8 = (T) m26481b();
        }
        return t8;
    }

    /* JADX INFO: renamed from: g */
    public final T[] m26485g() {
        T[] tArr = this.a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new InterfaceC6050q0[4];
            this.a = tArr2;
            return tArr2;
        }
        if (m26482c() < tArr.length) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, m26482c() * 2);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        T[] tArr3 = (T[]) ((InterfaceC6050q0[]) objArrCopyOf);
        this.a = tArr3;
        return tArr3;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m26486h(@NotNull T node) {
        boolean z10;
        synchronized (this) {
            if (node.mo5868b() == null) {
                z10 = false;
            } else {
                m26487i(node.getIndex());
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    @NotNull
    /* JADX INFO: renamed from: i */
    public final T m26487i(int index) {
        T[] tArr = this.a;
        Intrinsics.checkNotNull(tArr);
        m26489k(m26482c() - 1);
        if (index < m26482c()) {
            m26492n(index, m26482c());
            int i10 = (index - 1) / 2;
            if (index > 0) {
                T t8 = tArr[index];
                Intrinsics.checkNotNull(t8);
                T t10 = tArr[i10];
                Intrinsics.checkNotNull(t10);
                if (((Comparable) t8).compareTo(t10) < 0) {
                    m26492n(index, i10);
                    m26491m(i10);
                } else {
                    m26490l(index);
                }
            } else {
                m26490l(index);
            }
        }
        T t11 = tArr[m26482c()];
        Intrinsics.checkNotNull(t11);
        t11.mo5869d(null);
        t11.setIndex(-1);
        tArr[m26482c()] = null;
        return t11;
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public final T m26488j() {
        T t8;
        synchronized (this) {
            t8 = m26482c() > 0 ? (T) m26487i(0) : null;
        }
        return t8;
    }

    /* JADX INFO: renamed from: k */
    public final void m26489k(int i10) {
        f23316b.set(this, i10);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    /* JADX INFO: renamed from: l */
    public final void m26490l(int i10) {
        while (true) {
            int i11 = i10 * 2;
            int i12 = i11 + 1;
            if (i12 >= m26482c()) {
                return;
            }
            T[] tArr = this.a;
            Intrinsics.checkNotNull(tArr);
            int i13 = i11 + 2;
            if (i13 < m26482c()) {
                T t8 = tArr[i13];
                Intrinsics.checkNotNull(t8);
                T t10 = tArr[i12];
                Intrinsics.checkNotNull(t10);
                if (((Comparable) t8).compareTo(t10) >= 0) {
                    i13 = i12;
                }
            } else {
                i13 = i12;
            }
            T t11 = tArr[i10];
            Intrinsics.checkNotNull(t11);
            T t12 = tArr[i13];
            Intrinsics.checkNotNull(t12);
            if (((Comparable) t11).compareTo(t12) <= 0) {
                return;
            }
            m26492n(i10, i13);
            i10 = i13;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m26491m(int i10) {
        while (i10 > 0) {
            T[] tArr = this.a;
            Intrinsics.checkNotNull(tArr);
            int i11 = (i10 - 1) / 2;
            T t8 = tArr[i11];
            Intrinsics.checkNotNull(t8);
            T t10 = tArr[i10];
            Intrinsics.checkNotNull(t10);
            if (((Comparable) t8).compareTo(t10) <= 0) {
                return;
            }
            m26492n(i10, i11);
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m26492n(int i10, int j10) {
        T[] tArr = this.a;
        Intrinsics.checkNotNull(tArr);
        T t8 = tArr[j10];
        Intrinsics.checkNotNull(t8);
        T t10 = tArr[i10];
        Intrinsics.checkNotNull(t10);
        tArr[i10] = t8;
        tArr[j10] = t10;
        t8.setIndex(i10);
        t10.setIndex(j10);
    }
}
