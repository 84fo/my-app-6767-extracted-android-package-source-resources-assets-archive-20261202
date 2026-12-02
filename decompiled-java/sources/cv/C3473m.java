package cv;

import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1001k3;
import p157gv.AbstractC6020b0;
import p157gv.C6059x;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cv.m */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\u0002B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0017\u0010\u0012J!\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u0010J+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010 \u001a\u0004\u0018\u00010\u00162\u0006\u0010\f\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b \u0010!J)\u0010&\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010)\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u001c¢\u0006\u0004\b)\u0010*J!\u0010\u0001\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0001\u0010\u0010R\u001c\u0010-\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068F¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0013\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0016038\u0002X\u0082\u0004¨\u00065"}, m29992d2 = {"Lcv/m;", "E", "Lgv/b0;", BuildConfig.FLAVOR, "id", "prev", "Lcv/e;", "channel", BuildConfig.FLAVOR, "pointers", "<init>", "(JLcv/m;Lcv/e;I)V", "index", "element", BuildConfig.FLAVOR, "G", "(ILjava/lang/Object;)V", "A", "(I)Ljava/lang/Object;", "D", "w", "(I)V", BuildConfig.FLAVOR, "B", "value", "F", "from", "to", BuildConfig.FLAVOR, "v", "(ILjava/lang/Object;Ljava/lang/Object;)Z", "update", "x", "(ILjava/lang/Object;)Ljava/lang/Object;", BuildConfig.FLAVOR, "cause", "Lkotlin/coroutines/CoroutineContext;", "context", "s", "(ILjava/lang/Throwable;Lkotlin/coroutines/CoroutineContext;)V", "receiver", "C", "(IZ)V", "e", "Lcv/e;", "_channel", "y", "()Lcv/e;", "r", "()I", "numberOfSlots", "Lkotlinx/atomicfu/AtomicArray;", "data", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C3473m<E> extends AbstractC6020b0<C3473m<E>> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public final C3465e<E> _channel;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AtomicReferenceArray f15117f;

    public C3473m(long j10, @Nullable C3473m<E> c3473m, @Nullable C3465e<E> c3465e, int i10) {
        super(j10, c3473m, i10);
        this._channel = c3465e;
        this.f15117f = new AtomicReferenceArray(C3466f.f15089b * 2);
    }

    /* JADX INFO: renamed from: A */
    public final E m18516A(int index) {
        return (E) getF15117f().get(index * 2);
    }

    @Nullable
    /* JADX INFO: renamed from: B */
    public final Object m18517B(int index) {
        return getF15117f().get((index * 2) + 1);
    }

    /* JADX INFO: renamed from: C */
    public final void m18518C(int index, boolean receiver) {
        if (receiver) {
            m18528y().m18444w1((this.id * ((long) C3466f.f15089b)) + ((long) index));
        }
        m26386t();
    }

    /* JADX INFO: renamed from: D */
    public final E m18519D(int index) {
        E eM18516A = m18516A(index);
        m18526w(index);
        return eM18516A;
    }

    /* JADX INFO: renamed from: E */
    public final void m18520E(int index, Object value) {
        getF15117f().set(index * 2, value);
    }

    /* JADX INFO: renamed from: F */
    public final void m18521F(int index, @Nullable Object value) {
        getF15117f().set((index * 2) + 1, value);
    }

    /* JADX INFO: renamed from: G */
    public final void m18522G(int index, E element) {
        m18520E(index, element);
    }

    @Override // p157gv.AbstractC6020b0
    /* JADX INFO: renamed from: r */
    public int mo18523r() {
        return C3466f.f15089b;
    }

    @Override // p157gv.AbstractC6020b0
    /* JADX INFO: renamed from: s */
    public void mo18524s(int index, @Nullable Throwable cause, @NotNull CoroutineContext context) throws IllegalAccessException, InvocationTargetException {
        Function1<E, Unit> function1;
        Function1<E, Unit> function2;
        int i10 = C3466f.f15089b;
        boolean z10 = index >= i10;
        if (z10) {
            index -= i10;
        }
        E eM18516A = m18516A(index);
        while (true) {
            Object objM18517B = m18517B(index);
            if ((objM18517B instanceof InterfaceC1001k3) || (objM18517B instanceof WaiterEB)) {
                if (m18525v(index, objM18517B, z10 ? C3466f.f15097j : C3466f.f15098k)) {
                    m18526w(index);
                    m18518C(index, !z10);
                    if (!z10 || (function1 = m18528y().onUndeliveredElement) == null) {
                        return;
                    }
                    C6059x.m26524a(function1, eM18516A, context);
                    return;
                }
            } else {
                if (objM18517B == C3466f.f15097j || objM18517B == C3466f.f15098k) {
                    break;
                }
                if (objM18517B != C3466f.f15094g && objM18517B != C3466f.f15093f) {
                    if (objM18517B == C3466f.f15096i || objM18517B == C3466f.f15091d || objM18517B == C3466f.m18493z()) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objM18517B).toString());
                }
            }
        }
        m18526w(index);
        if (!z10 || (function2 = m18528y().onUndeliveredElement) == null) {
            return;
        }
        C6059x.m26524a(function2, eM18516A, context);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m18525v(int index, @Nullable Object from, @Nullable Object to2) {
        return C3472l.m18515a(getF15117f(), (index * 2) + 1, from, to2);
    }

    /* JADX INFO: renamed from: w */
    public final void m18526w(int index) {
        m18520E(index, null);
    }

    @Nullable
    /* JADX INFO: renamed from: x */
    public final Object m18527x(int index, @Nullable Object update) {
        return getF15117f().getAndSet((index * 2) + 1, update);
    }

    @NotNull
    /* JADX INFO: renamed from: y */
    public final C3465e<E> m18528y() {
        C3465e<E> c3465e = this._channel;
        Intrinsics.checkNotNull(c3465e);
        return c3465e;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final /* synthetic */ AtomicReferenceArray getF15117f() {
        return this.f15117f;
    }
}
