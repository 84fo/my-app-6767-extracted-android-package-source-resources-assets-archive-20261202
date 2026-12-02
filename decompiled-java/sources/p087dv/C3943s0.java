package p087dv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.C6011h;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC4691d;
import kotlin.C4689c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1020p;
import p140fu.C5446b;
import p140fu.C5447c;
import p157gv.C6023d;
import p354p1.C9880t;
import p634zt.C13946n;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: dv.s0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u0004J\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u0018\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0014`\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m29992d2 = {"Ldv/s0;", "Lev/d;", "Ldv/q0;", "<init>", "()V", "flow", BuildConfig.FLAVOR, "d", "(Ldv/q0;)Z", BuildConfig.FLAVOR, "Leu/b;", BuildConfig.FLAVOR, "f", "(Ldv/q0;)[Leu/b;", "g", "h", "()Z", "e", "(Leu/b;)Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicReference;", BuildConfig.FLAVOR, "Lkotlinx/coroutines/internal/WorkaroundAtomicReference;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "_state", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C3943s0 extends AbstractC4691d<C3939q0<?>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AtomicReference<Object> _state = new AtomicReference<>(null);

    @Override // kotlin.AbstractC4691d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo20026a(@NotNull C3939q0<?> flow) {
        if (C6023d.m26404a(this._state) != null) {
            return false;
        }
        C6023d.m26405b(this._state, C3941r0.f16637a);
        return true;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final Object m20081e(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
        c1020p.m5884G();
        if (!C9880t.m39450a(this._state, C3941r0.f16637a, c1020p)) {
            C13946n.Companion companion = C13946n.INSTANCE;
            c1020p.resumeWith(C13946n.m52691b(Unit.f28062a));
        }
        Object objM5908y = c1020p.m5908y();
        if (objM5908y == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5908y == C5447c.m24843e() ? objM5908y : Unit.f28062a;
    }

    @Override // kotlin.AbstractC4691d
    @NotNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public InterfaceC4681b<Unit>[] mo20027b(@NotNull C3939q0<?> flow) {
        C6023d.m26405b(this._state, null);
        return C4689c.f18891a;
    }

    /* JADX INFO: renamed from: g */
    public final void m20083g() {
        AtomicReference<Object> atomicReference = this._state;
        while (true) {
            Object objM26404a = C6023d.m26404a(atomicReference);
            if (objM26404a == null || objM26404a == C3941r0.f16638b) {
                return;
            }
            if (objM26404a == C3941r0.f16637a) {
                if (C9880t.m39450a(this._state, objM26404a, C3941r0.f16638b)) {
                    return;
                }
            } else if (C9880t.m39450a(this._state, objM26404a, C3941r0.f16637a)) {
                C13946n.Companion companion = C13946n.INSTANCE;
                ((C1020p) objM26404a).resumeWith(C13946n.m52691b(Unit.f28062a));
                return;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m20084h() {
        Object andSet = this._state.getAndSet(C3941r0.f16637a);
        Intrinsics.checkNotNull(andSet);
        return andSet == C3941r0.f16638b;
    }
}
