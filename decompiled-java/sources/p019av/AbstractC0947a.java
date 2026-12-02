package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: av.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u0005B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0004¢\u0006\u0004\b\u001b\u0010\u0010J\u001b\u0010\u001e\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c¢\u0006\u0004\b\u001e\u0010\u0010J\u0019\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001f\u0010\u0010J\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0011H\u0000¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0016H\u0010¢\u0006\u0004\b#\u0010\u0018JG\u0010*\u001a\u00020\u000e\"\u0004\b\u0001\u0010$2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00028\u00012\"\u0010)\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00190(¢\u0006\u0004\b*\u0010+R\u001d\u00102\u001a\u00020\u00068\u0006¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u00101\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010/R\u0014\u00107\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068"}, m29992d2 = {"Lav/a;", "T", "Lav/j2;", "Lav/d2;", "Leu/b;", "Lav/p0;", "Lkotlin/coroutines/CoroutineContext;", "parentContext", BuildConfig.FLAVOR, "initParentJob", "active", "<init>", "(Lkotlin/coroutines/CoroutineContext;ZZ)V", "value", BuildConfig.FLAVOR, "V0", "(Ljava/lang/Object;)V", BuildConfig.FLAVOR, "cause", "handled", "U0", "(Ljava/lang/Throwable;Z)V", BuildConfig.FLAVOR, "X", "()Ljava/lang/String;", BuildConfig.FLAVOR, "state", "D0", "Lzt/n;", "result", "resumeWith", "T0", "exception", "p0", "(Ljava/lang/Throwable;)V", "y0", "R", "Lav/r0;", "start", "receiver", "Lkotlin/Function2;", "block", "W0", "(Lav/r0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "c", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "getContext$annotations", "()V", "context", "I", "coroutineContext", "b", "()Z", "isActive", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC0947a<T> extends C0995j2 implements InterfaceC0965d2, InterfaceC4681b<T>, InterfaceC1021p0 {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext context;

    public AbstractC0947a(@NotNull CoroutineContext coroutineContext, boolean z10, boolean z11) {
        super(z11);
        if (z10) {
            m5774q0((InterfaceC0965d2) coroutineContext.get(InterfaceC0965d2.INSTANCE));
        }
        this.context = coroutineContext.plus(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p019av.C0995j2
    /* JADX INFO: renamed from: D0 */
    public final void mo5568D0(@Nullable Object state) {
        if (!(state instanceof C0958c0)) {
            mo5571V0(state);
        } else {
            C0958c0 c0958c0 = (C0958c0) state;
            mo5570U0(c0958c0.cause, c0958c0.m5597a());
        }
    }

    @Override // p019av.InterfaceC1021p0
    @NotNull
    /* JADX INFO: renamed from: I, reason: from getter */
    public CoroutineContext getCoroutineContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: T0 */
    public void mo5569T0(@Nullable Object state) {
        mo5602P(state);
    }

    /* JADX INFO: renamed from: U0 */
    public void mo5570U0(@NotNull Throwable cause, boolean handled) {
    }

    /* JADX INFO: renamed from: V0 */
    public void mo5571V0(T value) {
    }

    /* JADX INFO: renamed from: W0 */
    public final <R> void m5572W0(@NotNull EnumC1029r0 start, R receiver, @NotNull Function2<? super R, ? super InterfaceC4681b<? super T>, ? extends Object> block) {
        start.m5929b(block, receiver, this);
    }

    @Override // p019av.C0995j2
    @NotNull
    /* JADX INFO: renamed from: X */
    public String mo5573X() {
        return C1037t0.m5934a(this) + " was cancelled";
    }

    @Override // p019av.C0995j2, p019av.InterfaceC0965d2
    /* JADX INFO: renamed from: b */
    public boolean mo5574b() {
        return super.mo5574b();
    }

    @Override // eu.InterfaceC4681b
    @NotNull
    public final CoroutineContext getContext() {
        return this.context;
    }

    @Override // p019av.C0995j2
    /* JADX INFO: renamed from: p0 */
    public final void mo5575p0(@NotNull Throwable exception) {
        C1013n0.m5846a(this.context, exception);
    }

    @Override // eu.InterfaceC4681b
    public final void resumeWith(@NotNull Object result) {
        Object objM5782x0 = m5782x0(C0968e0.m5642b(result));
        if (objM5782x0 == C1000k2.f4384b) {
            return;
        }
        mo5569T0(objM5782x0);
    }

    @Override // p019av.C0995j2
    @NotNull
    /* JADX INFO: renamed from: y0 */
    public String mo5576y0() {
        String strM5724g = C0993j0.m5724g(this.context);
        if (strM5724g == null) {
            return super.mo5576y0();
        }
        return '\"' + strM5724g + "\":" + super.mo5576y0();
    }
}
