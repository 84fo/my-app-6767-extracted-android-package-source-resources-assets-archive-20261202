package p019av;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p369pu.InterfaceC10125n;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: av.b0, reason: from toString */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0082\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BW\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\"\b\u0002\u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\t2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013Jh\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\"\b\u0002\u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010 R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R.\u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010 R\u0016\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0011\u0010(\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b#\u0010'¨\u0006)"}, m29992d2 = {"Lav/b0;", "R", BuildConfig.FLAVOR, "result", "Lav/m;", "cancelHandler", "Lkotlin/Function3;", BuildConfig.FLAVOR, "Lkotlin/coroutines/CoroutineContext;", BuildConfig.FLAVOR, "onCancellation", "idempotentResume", "cancelCause", "<init>", "(Ljava/lang/Object;Lav/m;Lpu/n;Ljava/lang/Object;Ljava/lang/Throwable;)V", "Lav/p;", "cont", "cause", "d", "(Lav/p;Ljava/lang/Throwable;)V", "a", "(Ljava/lang/Object;Lav/m;Lpu/n;Ljava/lang/Object;Ljava/lang/Throwable;)Lav/b0;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "b", "Lav/m;", "c", "Lpu/n;", "e", "Ljava/lang/Throwable;", "()Z", "cancelled", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final /* data */ class CompletedContinuation<R> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final R result;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final InterfaceC1007m cancelHandler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final InterfaceC10125n<Throwable, R, CoroutineContext, Unit> onCancellation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final Object idempotentResume;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final Throwable cancelCause;

    /* JADX WARN: Multi-variable type inference failed */
    public CompletedContinuation(R r10, @Nullable InterfaceC1007m interfaceC1007m, @Nullable InterfaceC10125n<? super Throwable, ? super R, ? super CoroutineContext, Unit> interfaceC10125n, @Nullable Object obj, @Nullable Throwable th2) {
        this.result = r10;
        this.cancelHandler = interfaceC1007m;
        this.onCancellation = interfaceC10125n;
        this.idempotentResume = obj;
        this.cancelCause = th2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ CompletedContinuation m5587b(CompletedContinuation completedContinuation, Object obj, InterfaceC1007m interfaceC1007m, InterfaceC10125n interfaceC10125n, Object obj2, Throwable th2, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = completedContinuation.result;
        }
        if ((i10 & 2) != 0) {
            interfaceC1007m = completedContinuation.cancelHandler;
        }
        if ((i10 & 4) != 0) {
            interfaceC10125n = completedContinuation.onCancellation;
        }
        if ((i10 & 8) != 0) {
            obj2 = completedContinuation.idempotentResume;
        }
        if ((i10 & 16) != 0) {
            th2 = completedContinuation.cancelCause;
        }
        Throwable th3 = th2;
        InterfaceC10125n interfaceC10125n2 = interfaceC10125n;
        return completedContinuation.m5588a(obj, interfaceC1007m, interfaceC10125n2, obj2, th3);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final CompletedContinuation<R> m5588a(R result, @Nullable InterfaceC1007m cancelHandler, @Nullable InterfaceC10125n<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation, @Nullable Object idempotentResume, @Nullable Throwable cancelCause) {
        return new CompletedContinuation<>(result, cancelHandler, onCancellation, idempotentResume, cancelCause);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5589c() {
        return this.cancelCause != null;
    }

    /* JADX INFO: renamed from: d */
    public final void m5590d(@NotNull C1020p<?> cont, @NotNull Throwable cause) {
        InterfaceC1007m interfaceC1007m = this.cancelHandler;
        if (interfaceC1007m != null) {
            cont.m5900o(interfaceC1007m, cause);
        }
        InterfaceC10125n<Throwable, R, CoroutineContext, Unit> interfaceC10125n = this.onCancellation;
        if (interfaceC10125n != null) {
            cont.m5901p(interfaceC10125n, cause, this.result);
        }
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompletedContinuation)) {
            return false;
        }
        CompletedContinuation completedContinuation = (CompletedContinuation) other;
        return Intrinsics.m30301c(this.result, completedContinuation.result) && Intrinsics.m30301c(this.cancelHandler, completedContinuation.cancelHandler) && Intrinsics.m30301c(this.onCancellation, completedContinuation.onCancellation) && Intrinsics.m30301c(this.idempotentResume, completedContinuation.idempotentResume) && Intrinsics.m30301c(this.cancelCause, completedContinuation.cancelCause);
    }

    public int hashCode() {
        R r10 = this.result;
        int iHashCode = (r10 == null ? 0 : r10.hashCode()) * 31;
        InterfaceC1007m interfaceC1007m = this.cancelHandler;
        int iHashCode2 = (iHashCode + (interfaceC1007m == null ? 0 : interfaceC1007m.hashCode())) * 31;
        InterfaceC10125n<Throwable, R, CoroutineContext, Unit> interfaceC10125n = this.onCancellation;
        int iHashCode3 = (iHashCode2 + (interfaceC10125n == null ? 0 : interfaceC10125n.hashCode())) * 31;
        Object obj = this.idempotentResume;
        int iHashCode4 = (iHashCode3 + (obj == null ? 0 : obj.hashCode())) * 31;
        Throwable th2 = this.cancelCause;
        return iHashCode4 + (th2 != null ? th2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CompletedContinuation(result=" + this.result + ", cancelHandler=" + this.cancelHandler + ", onCancellation=" + this.onCancellation + ", idempotentResume=" + this.idempotentResume + ", cancelCause=" + this.cancelCause + ')';
    }

    public /* synthetic */ CompletedContinuation(Object obj, InterfaceC1007m interfaceC1007m, InterfaceC10125n interfaceC10125n, Object obj2, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i10 & 2) != 0 ? null : interfaceC1007m, (i10 & 4) != 0 ? null : interfaceC10125n, (i10 & 8) != 0 ? null : obj2, (i10 & 16) != 0 ? null : th2);
    }
}
