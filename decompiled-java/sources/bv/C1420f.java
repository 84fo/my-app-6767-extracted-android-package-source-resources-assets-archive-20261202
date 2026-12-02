package bv;

import android.os.Handler;
import android.os.Looper;
import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0980g2;
import p019av.C1027q2;
import p019av.InterfaceC0989i1;
import p019av.InterfaceC1012n;
import p019av.InterfaceC1057y0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;

/* JADX INFO: renamed from: bv.f */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B#\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u001d\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u00112\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!H\u0096\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J#\u0010(\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0002¢\u0006\u0004\b(\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00103\u001a\u00020\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00064"}, m29992d2 = {"Lbv/f;", "Lbv/g;", "Lav/y0;", "Landroid/os/Handler;", "handler", BuildConfig.FLAVOR, "name", BuildConfig.FLAVOR, "invokeImmediately", "<init>", "(Landroid/os/Handler;Ljava/lang/String;Z)V", "(Landroid/os/Handler;Ljava/lang/String;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "N", "(Lkotlin/coroutines/CoroutineContext;)Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", BuildConfig.FLAVOR, "I", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", BuildConfig.FLAVOR, "timeMillis", "Lav/n;", "continuation", "A", "(JLav/n;)V", "Lav/i1;", "g", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lav/i1;", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "hashCode", "()I", "f0", "c", "Landroid/os/Handler;", "d", "Ljava/lang/String;", "e", "Z", "f", "Lbv/f;", "h0", "()Lbv/f;", "immediate", "kotlinx-coroutines-android"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1420f extends AbstractC1421g implements InterfaceC1057y0 {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Handler handler;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final String name;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final boolean invokeImmediately;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C1420f immediate;

    public C1420f(Handler handler, String str, boolean z10) {
        super(null);
        this.handler = handler;
        this.name = str;
        this.invokeImmediately = z10;
        this.immediate = z10 ? this : new C1420f(handler, str, true);
    }

    /* JADX INFO: renamed from: i0 */
    public static final void m7662i0(C1420f c1420f, Runnable runnable) {
        c1420f.handler.removeCallbacks(runnable);
    }

    /* JADX INFO: renamed from: k0 */
    public static final void m7663k0(InterfaceC1012n interfaceC1012n, C1420f c1420f) {
        interfaceC1012n.mo5836D(c1420f, Unit.f28062a);
    }

    /* JADX INFO: renamed from: n0 */
    public static final Unit m7664n0(C1420f c1420f, Runnable runnable, Throwable th2) {
        c1420f.handler.removeCallbacks(runnable);
        return Unit.f28062a;
    }

    @Override // p019av.InterfaceC1057y0
    /* JADX INFO: renamed from: A */
    public void mo5853A(long timeMillis, @NotNull final InterfaceC1012n<? super Unit> continuation) {
        final Runnable runnable = new Runnable() { // from class: bv.d
            @Override // java.lang.Runnable
            public final void run() {
                C1420f.m7663k0(continuation, this);
            }
        };
        if (this.handler.postDelayed(runnable, C7285d.m30412g(timeMillis, 4611686018427387903L))) {
            continuation.mo5842j(new Function1() { // from class: bv.e
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C1420f.m7664n0(this.f5920a, runnable, (Throwable) obj);
                }
            });
        } else {
            m7665f0(continuation.getContext(), runnable);
        }
    }

    @Override // p019av.AbstractC1003l0
    /* JADX INFO: renamed from: I */
    public void mo4963I(@NotNull CoroutineContext context, @NotNull Runnable block) {
        if (this.handler.post(block)) {
            return;
        }
        m7665f0(context, block);
    }

    @Override // p019av.AbstractC1003l0
    /* JADX INFO: renamed from: N */
    public boolean mo4964N(@NotNull CoroutineContext context) {
        return (this.invokeImmediately && Intrinsics.m30301c(Looper.myLooper(), this.handler.getLooper())) ? false : true;
    }

    public boolean equals(@Nullable Object other) {
        if (!(other instanceof C1420f)) {
            return false;
        }
        C1420f c1420f = (C1420f) other;
        return c1420f.handler == this.handler && c1420f.invokeImmediately == this.invokeImmediately;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m7665f0(CoroutineContext context, Runnable block) {
        C0980g2.m5667c(context, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        C0979g1.m5662b().mo4963I(context, block);
    }

    @Override // bv.AbstractC1421g, p019av.InterfaceC1057y0
    @NotNull
    /* JADX INFO: renamed from: g */
    public InterfaceC0989i1 mo5867g(long timeMillis, @NotNull final Runnable block, @NotNull CoroutineContext context) {
        if (this.handler.postDelayed(block, C7285d.m30412g(timeMillis, 4611686018427387903L))) {
            return new InterfaceC0989i1() { // from class: bv.c
                @Override // p019av.InterfaceC0989i1
                /* JADX INFO: renamed from: a */
                public final void mo5685a() {
                    C1420f.m7662i0(this.f5916a, block);
                }
            };
        }
        m7665f0(context, block);
        return C1027q2.f4424a;
    }

    @Override // p019av.AbstractC1015n2
    @NotNull
    /* JADX INFO: renamed from: h0, reason: from getter and merged with bridge method [inline-methods] */
    public C1420f mo5873Y() {
        return this.immediate;
    }

    public int hashCode() {
        return System.identityHashCode(this.handler) ^ (this.invokeImmediately ? 1231 : 1237);
    }

    @Override // p019av.AbstractC1015n2, p019av.AbstractC1003l0
    @NotNull
    /* JADX INFO: renamed from: toString */
    public String getName() {
        String strM5874b0 = m5874b0();
        if (strM5874b0 != null) {
            return strM5874b0;
        }
        String string = this.name;
        if (string == null) {
            string = this.handler.toString();
        }
        if (!this.invokeImmediately) {
            return string;
        }
        return string + ".immediate";
    }

    public /* synthetic */ C1420f(Handler handler, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(handler, (i10 & 2) != 0 ? null : str);
    }

    public C1420f(@NotNull Handler handler, @Nullable String str) {
        this(handler, str, false);
    }
}
