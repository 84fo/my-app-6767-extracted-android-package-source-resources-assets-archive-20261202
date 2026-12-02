package p157gv;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p579y1.C13017b;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: gv.q */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R!\u0010\u0016\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u00000\u0014j\b\u0012\u0004\u0012\u00028\u0000`\u00150\u00138\u0002X\u0082\u0004¨\u0006\u0017"}, m29992d2 = {"Lgv/q;", BuildConfig.FLAVOR, "E", BuildConfig.FLAVOR, "singleConsumer", "<init>", "(Z)V", BuildConfig.FLAVOR, "b", "()V", "element", "a", "(Ljava/lang/Object;)Z", "e", "()Ljava/lang/Object;", BuildConfig.FLAVOR, "c", "()I", "size", "Lkotlinx/atomicfu/AtomicRef;", "Lgv/r;", "Lkotlinx/coroutines/internal/Core;", "_cur", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public class C6049q<E> {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f23318a = AtomicReferenceFieldUpdater.newUpdater(C6049q.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile;

    public C6049q(boolean z10) {
        this._cur$volatile = new C6051r(8, z10);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m26494a(@NotNull E element) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23318a;
        while (true) {
            C6051r c6051r = (C6051r) atomicReferenceFieldUpdater.get(this);
            int iM26500a = c6051r.m26500a(element);
            if (iM26500a == 0) {
                return true;
            }
            if (iM26500a == 1) {
                C13017b.m49676a(f23318a, this, c6051r, c6051r.m26509l());
            } else if (iM26500a == 2) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m26495b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23318a;
        while (true) {
            C6051r c6051r = (C6051r) atomicReferenceFieldUpdater.get(this);
            if (c6051r.m26503d()) {
                return;
            } else {
                C13017b.m49676a(f23318a, this, c6051r, c6051r.m26509l());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m26496c() {
        return ((C6051r) f23318a.get(this)).m26506g();
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final E m26497e() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23318a;
        while (true) {
            C6051r c6051r = (C6051r) atomicReferenceFieldUpdater.get(this);
            E e10 = (E) c6051r.m26510m();
            if (e10 != C6051r.f23322h) {
                return e10;
            }
            C13017b.m49676a(f23318a, this, c6051r, c6051r.m26509l());
        }
    }
}
