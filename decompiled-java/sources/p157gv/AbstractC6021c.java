package p157gv;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p157gv.AbstractC6021c;
import p579y1.C13017b;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gv.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\fR\u0013\u0010\u0012\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\u0003\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000eR\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u0004\u0018\u00018\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011R\u0014\u0010\u001e\u001a\u00028\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0011R\u0013\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001f8\u0002X\u0082\u0004R\u0013\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001f8\u0002X\u0082\u0004¨\u0006\""}, m29992d2 = {"Lgv/c;", "N", BuildConfig.FLAVOR, "prev", "<init>", "(Lgv/c;)V", "value", BuildConfig.FLAVOR, "o", "(Lgv/c;)Z", BuildConfig.FLAVOR, "b", "()V", "m", "()Z", "n", "f", "()Lgv/c;", "next", "l", "isTail", "h", "k", "isRemoved", "g", "()Ljava/lang/Object;", "nextOrClosed", "c", "aliveSegmentLeft", "e", "aliveSegmentRight", "Lkotlinx/atomicfu/AtomicRef;", "_next", "_prev", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC6021c<N extends AbstractC6021c<N>> {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f23278a = AtomicReferenceFieldUpdater.newUpdater(AbstractC6021c.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f23279b = AtomicReferenceFieldUpdater.newUpdater(AbstractC6021c.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public AbstractC6021c(@Nullable N n10) {
        this._prev$volatile = n10;
    }

    /* JADX INFO: renamed from: b */
    public final void m26391b() {
        f23279b.set(this, null);
    }

    /* JADX INFO: renamed from: c */
    public final N m26392c() {
        N n10 = (N) m26396h();
        while (n10 != null && n10.mo26384k()) {
            n10 = (N) f23279b.get(n10);
        }
        return n10;
    }

    /* JADX INFO: renamed from: e */
    public final N m26393e() {
        AbstractC6021c abstractC6021cM26394f;
        N n10 = (N) m26394f();
        Intrinsics.checkNotNull(n10);
        while (n10.mo26384k() && (abstractC6021cM26394f = n10.m26394f()) != null) {
            n10 = (N) abstractC6021cM26394f;
        }
        return n10;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final N m26394f() {
        Object objM26395g = m26395g();
        if (objM26395g == C6019b.f23275a) {
            return null;
        }
        return (N) objM26395g;
    }

    /* JADX INFO: renamed from: g */
    public final Object m26395g() {
        return f23278a.get(this);
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public final N m26396h() {
        return (N) f23279b.get(this);
    }

    /* JADX INFO: renamed from: k */
    public abstract boolean mo26384k();

    /* JADX INFO: renamed from: l */
    public final boolean m26397l() {
        return m26394f() == null;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m26398m() {
        return C13017b.m49676a(f23278a, this, null, C6019b.f23275a);
    }

    /* JADX INFO: renamed from: n */
    public final void m26399n() {
        Object obj;
        if (m26397l()) {
            return;
        }
        while (true) {
            AbstractC6021c abstractC6021cM26392c = m26392c();
            AbstractC6021c abstractC6021cM26393e = m26393e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23279b;
            do {
                obj = atomicReferenceFieldUpdater.get(abstractC6021cM26393e);
            } while (!C13017b.m49676a(atomicReferenceFieldUpdater, abstractC6021cM26393e, obj, ((AbstractC6021c) obj) == null ? null : abstractC6021cM26392c));
            if (abstractC6021cM26392c != null) {
                f23278a.set(abstractC6021cM26392c, abstractC6021cM26393e);
            }
            if (!abstractC6021cM26393e.mo26384k() || abstractC6021cM26393e.m26397l()) {
                if (abstractC6021cM26392c == null || !abstractC6021cM26392c.mo26384k()) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m26400o(@NotNull N value) {
        return C13017b.m49676a(f23278a, this, null, value);
    }
}
