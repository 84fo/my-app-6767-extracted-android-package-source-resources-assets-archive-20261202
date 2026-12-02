package p157gv;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1037t0;
import p579y1.C13017b;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.C7273s;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gv.p */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\u00020\u00062\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u0004H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0004H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ \u0010\u001f\u001a\u00060\u0000j\u0002`\u00042\n\u0010\u001e\u001a\u00060\u0000j\u0002`\u0004H\u0082\u0010¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010!\u001a\u00020\u000e2\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u0004H\u0002¢\u0006\u0004\b!\u0010\"J\u0018\u0010#\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0004H\u0082\u0010¢\u0006\u0004\b#\u0010\u0017R\u0014\u0010%\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0015R\u0011\u0010\u0011\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0015\u0010)\u001a\u00060\u0000j\u0002`\u00048F¢\u0006\u0006\u001a\u0004\b(\u0010\u0017R\u0015\u0010+\u001a\u00060\u0000j\u0002`\u00048F¢\u0006\u0006\u001a\u0004\b*\u0010\u0017R\u0011\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010,8\u0002X\u0082\u0004R\u0011\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00000,8\u0002X\u0082\u0004R\u0013\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0,8\u0002X\u0082\u0004¨\u00060"}, m29992d2 = {"Lgv/p;", BuildConfig.FLAVOR, "<init>", "()V", "Lkotlinx/coroutines/internal/Node;", "node", BuildConfig.FLAVOR, "g", "(Lgv/p;)Z", BuildConfig.FLAVOR, "permissionsBitmask", "e", "(Lgv/p;I)Z", "forbiddenElementsBit", BuildConfig.FLAVOR, "h", "(I)V", "next", "f", "(Lgv/p;Lgv/p;)Z", "s", "()Z", "t", "()Lgv/p;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Lgv/y;", "u", "()Lgv/y;", "current", "j", "(Lgv/p;)Lgv/p;", "k", "(Lgv/p;)V", "i", "r", "isRemoved", "l", "()Ljava/lang/Object;", "m", "nextNode", "n", "prevNode", "Lkotlinx/atomicfu/AtomicRef;", "_next", "_prev", "_removedRef", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public class C6047p {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f23313a = AtomicReferenceFieldUpdater.newUpdater(C6047p.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f23314b = AtomicReferenceFieldUpdater.newUpdater(C6047p.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f23315c = AtomicReferenceFieldUpdater.newUpdater(C6047p.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX INFO: renamed from: e */
    public final boolean m26466e(@NotNull C6047p node, int permissionsBitmask) {
        C6047p c6047pM26475n;
        do {
            c6047pM26475n = m26475n();
            if (c6047pM26475n instanceof C6043n) {
                return (((C6043n) c6047pM26475n).forbiddenElementsBitmask & permissionsBitmask) == 0 && c6047pM26475n.m26466e(node, permissionsBitmask);
            }
        } while (!c6047pM26475n.m26467f(node, this));
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m26467f(@NotNull C6047p node, @NotNull C6047p next) {
        f23314b.set(node, this);
        f23313a.set(node, next);
        if (!C13017b.m49676a(f23313a, this, next, node)) {
            return false;
        }
        node.m26472k(next);
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m26468g(@NotNull C6047p node) {
        f23314b.set(node, this);
        f23313a.set(node, this);
        while (m26473l() == this) {
            if (C13017b.m49676a(f23313a, this, this, node)) {
                node.m26472k(this);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final void m26469h(int forbiddenElementsBit) {
        m26466e(new C6043n(forbiddenElementsBit), forbiddenElementsBit);
    }

    /* JADX INFO: renamed from: i */
    public final C6047p m26470i() {
        C6047p c6047p;
        Object obj;
        while (true) {
            C6047p c6047p2 = (C6047p) f23314b.get(this);
            c6047p = c6047p2;
            while (true) {
                C6047p c6047p3 = null;
                while (true) {
                    obj = f23313a.get(c6047p);
                    if (obj == this) {
                        if (c6047p2 != c6047p && !C13017b.m49676a(f23314b, this, c6047p2, c6047p)) {
                            break;
                        }
                        break;
                    }
                    if (mo26461r()) {
                        return null;
                    }
                    if (!(obj instanceof C6060y)) {
                        Intrinsics.m30302d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        c6047p3 = c6047p;
                        c6047p = (C6047p) obj;
                    } else {
                        if (c6047p3 != null) {
                            break;
                        }
                        c6047p = (C6047p) f23314b.get(c6047p);
                    }
                }
                if (!C13017b.m49676a(f23313a, c6047p3, c6047p, ((C6060y) obj).ref)) {
                    break;
                }
                c6047p = c6047p3;
            }
        }
        return c6047p;
    }

    /* JADX INFO: renamed from: j */
    public final C6047p m26471j(C6047p current) {
        while (current.mo26461r()) {
            current = (C6047p) f23314b.get(current);
        }
        return current;
    }

    /* JADX INFO: renamed from: k */
    public final void m26472k(C6047p next) {
        C6047p c6047p;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23314b;
        do {
            c6047p = (C6047p) atomicReferenceFieldUpdater.get(next);
            if (m26473l() != next) {
                return;
            }
        } while (!C13017b.m49676a(f23314b, next, c6047p, this));
        if (mo26461r()) {
            next.m26470i();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: l */
    public final Object m26473l() {
        return f23313a.get(this);
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public final C6047p m26474m() {
        C6047p c6047p;
        Object objM26473l = m26473l();
        C6060y c6060y = objM26473l instanceof C6060y ? (C6060y) objM26473l : null;
        if (c6060y != null && (c6047p = c6060y.ref) != null) {
            return c6047p;
        }
        Intrinsics.m30302d(objM26473l, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (C6047p) objM26473l;
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public final C6047p m26475n() {
        C6047p c6047pM26470i = m26470i();
        return c6047pM26470i == null ? m26471j((C6047p) f23314b.get(this)) : c6047pM26470i;
    }

    /* JADX INFO: renamed from: r */
    public boolean mo26461r() {
        return m26473l() instanceof C6060y;
    }

    /* JADX INFO: renamed from: s */
    public boolean m26476s() {
        return m26477t() == null;
    }

    @Nullable
    /* JADX INFO: renamed from: t */
    public final C6047p m26477t() {
        Object objM26473l;
        C6047p c6047p;
        do {
            objM26473l = m26473l();
            if (objM26473l instanceof C6060y) {
                return ((C6060y) objM26473l).ref;
            }
            if (objM26473l == this) {
                return (C6047p) objM26473l;
            }
            Intrinsics.m30302d(objM26473l, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            c6047p = (C6047p) objM26473l;
        } while (!C13017b.m49676a(f23313a, this, objM26473l, c6047p.m26478u()));
        c6047p.m26470i();
        return null;
    }

    @NotNull
    public String toString() {
        return new C7273s(this) { // from class: gv.p.a
            @Override // p575xu.InterfaceC12975i
            public Object get() {
                return C1037t0.m5934a(this.receiver);
            }
        } + '@' + C1037t0.m5935b(this);
    }

    /* JADX INFO: renamed from: u */
    public final C6060y m26478u() {
        C6060y c6060y = (C6060y) f23315c.get(this);
        if (c6060y != null) {
            return c6060y;
        }
        C6060y c6060y2 = new C6060y(this);
        f23315c.set(this, c6060y2);
        return c6060y2;
    }
}
