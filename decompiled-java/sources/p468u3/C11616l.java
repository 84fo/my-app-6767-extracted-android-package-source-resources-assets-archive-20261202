package p468u3;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3920h;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u3.l */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bR&\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\t8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u0012\u0004\b\f\u0010\u0004R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000eR\u001d\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m29992d2 = {"Lu3/l;", "T", BuildConfig.FLAVOR, "<init>", "()V", "Lu3/d0;", "newState", "c", "(Lu3/d0;)Lu3/d0;", "Ldv/c0;", "a", "Ldv/c0;", "getCachedValue$annotations", "cachedValue", "()Lu3/d0;", "currentState", "Ldv/h;", "b", "()Ldv/h;", "flow", "datastore-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C11616l<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<AbstractC11601d0<T>> cachedValue;

    public C11616l() {
        C11609h0 c11609h0 = C11609h0.f42461b;
        Intrinsics.m30302d(c11609h0, "null cannot be cast to non-null type androidx.datastore.core.State<T of androidx.datastore.core.DataStoreInMemoryCache>");
        this.cachedValue = C3941r0.m20075a(c11609h0);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final AbstractC11601d0<T> m45100a() {
        return this.cachedValue.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final InterfaceC3920h<AbstractC11601d0<T>> m45101b() {
        return this.cachedValue;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    @NotNull
    /* JADX INFO: renamed from: c */
    public final AbstractC11601d0<T> m45102c(@NotNull AbstractC11601d0<T> newState) {
        AbstractC11601d0<T> value;
        AbstractC11601d0<T> abstractC11601d0;
        Intrinsics.checkNotNullParameter(newState, "newState");
        InterfaceC3911c0<AbstractC11601d0<T>> interfaceC3911c0 = this.cachedValue;
        do {
            value = interfaceC3911c0.getValue();
            abstractC11601d0 = value;
            if (abstractC11601d0 instanceof C11628x ? true : Intrinsics.m30301c(abstractC11601d0, C11609h0.f42461b)) {
                abstractC11601d0 = newState;
            } else if (abstractC11601d0 instanceof C11604f) {
                if (newState.getVersion() > abstractC11601d0.getVersion()) {
                    abstractC11601d0 = newState;
                }
            } else if (!(abstractC11601d0 instanceof C11622r)) {
                throw new C13944l();
            }
        } while (!interfaceC3911c0.mo19925h(value, abstractC11601d0));
        return abstractC11601d0;
    }
}
