package cv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC0947a;
import p019av.C0970e2;
import p019av.C0995j2;
import p140fu.C5447c;
import p231jv.InterfaceC6928h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: cv.h */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u0004B-\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u00032\u000e\u0010\u000f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00028\u0000H\u0096A¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00182\u0006\u0010\u0015\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001b\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0012H\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ&\u0010\u001f\u001a\u00020\u00032\u0014\u0010\u001e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u00030\u001dH\u0096\u0001¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00028\u0000H\u0097\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00028\u0000H\u0096A¢\u0006\u0004\b#\u0010$J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0096A¢\u0006\u0004\b%\u0010$J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0096\u0001¢\u0006\u0004\b&\u0010'J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000(H\u0096\u0003¢\u0006\u0004\b)\u0010*R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048F¢\u0006\u0006\u001a\u0004\b/\u0010.R\u0014\u00103\u001a\u00020\b8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00105\u001a\u00020\b8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b4\u00102R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00028\u0000068\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b7\u00108R \u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0018068\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b:\u00108¨\u0006<"}, m29992d2 = {"Lcv/h;", "E", "Lav/a;", BuildConfig.FLAVOR, "Lcv/g;", "Lkotlin/coroutines/CoroutineContext;", "parentContext", "_channel", BuildConfig.FLAVOR, "initParentJob", "active", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcv/g;ZZ)V", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "c", "(Ljava/util/concurrent/CancellationException;)V", BuildConfig.FLAVOR, "U", "(Ljava/lang/Throwable;)V", "element", "m", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "Lcv/k;", "v", "(Ljava/lang/Object;)Ljava/lang/Object;", "G", "(Ljava/lang/Throwable;)Z", "Lkotlin/Function1;", "handler", "q", "(Lkotlin/jvm/functions/Function1;)V", "offer", "(Ljava/lang/Object;)Z", "x", "(Leu/b;)Ljava/lang/Object;", "p", "F", "()Ljava/lang/Object;", "Lcv/i;", "iterator", "()Lcv/i;", "d", "Lcv/g;", "Y0", "()Lcv/g;", "X0", "channel", "H", "()Z", "isClosedForSend", "g", "isClosedForReceive", "Ljv/h;", "A", "()Ljv/h;", "onReceive", "B", "onReceiveCatching", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public class C3468h<E> extends AbstractC0947a<Unit> implements InterfaceC3467g<E> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3467g<E> _channel;

    public C3468h(@NotNull CoroutineContext coroutineContext, @NotNull InterfaceC3467g<E> interfaceC3467g, boolean z10, boolean z11) {
        super(coroutineContext, z10, z11);
        this._channel = interfaceC3467g;
    }

    @Override // cv.InterfaceC3484x
    @NotNull
    /* JADX INFO: renamed from: A */
    public InterfaceC6928h<E> mo18366A() {
        return this._channel.mo18366A();
    }

    @Override // cv.InterfaceC3484x
    @NotNull
    /* JADX INFO: renamed from: B */
    public InterfaceC6928h<C3471k<E>> mo18368B() {
        return this._channel.mo18368B();
    }

    @Override // cv.InterfaceC3484x
    @NotNull
    /* JADX INFO: renamed from: F */
    public Object mo18373F() {
        return this._channel.mo18373F();
    }

    @Override // cv.InterfaceC3485y
    /* JADX INFO: renamed from: G */
    public boolean mo18375G(@Nullable Throwable cause) {
        return this._channel.mo18375G(cause);
    }

    @Override // cv.InterfaceC3485y
    /* JADX INFO: renamed from: H */
    public boolean mo18377H() {
        return this._channel.mo18377H();
    }

    @Override // p019av.C0995j2
    /* JADX INFO: renamed from: U */
    public void mo5758U(@NotNull Throwable cause) {
        CancellationException cancellationExceptionM5732M0 = C0995j2.m5732M0(this, cause, null, 1, null);
        this._channel.mo18408c(cancellationExceptionM5732M0);
        m5755S(cancellationExceptionM5732M0);
    }

    @NotNull
    /* JADX INFO: renamed from: X0 */
    public final InterfaceC3467g<E> m18497X0() {
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: Y0 */
    public final InterfaceC3467g<E> m18498Y0() {
        return this._channel;
    }

    @Override // p019av.C0995j2, p019av.InterfaceC0965d2
    /* JADX INFO: renamed from: c */
    public final void mo5615c(@Nullable CancellationException cause) {
        if (isCancelled()) {
            return;
        }
        if (cause == null) {
            cause = new C0970e2(mo5573X(), null, this);
        }
        mo5758U(cause);
    }

    @Override // cv.InterfaceC3484x
    /* JADX INFO: renamed from: g */
    public boolean mo18416g() {
        return this._channel.mo18416g();
    }

    @Override // cv.InterfaceC3484x
    @NotNull
    public InterfaceC3469i<E> iterator() {
        return this._channel.iterator();
    }

    @Override // cv.InterfaceC3485y
    @Nullable
    /* JADX INFO: renamed from: m */
    public Object mo18425m(E e10, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return this._channel.mo18425m(e10, interfaceC4681b);
    }

    @Override // cv.InterfaceC3485y
    public boolean offer(E element) {
        return this._channel.offer(element);
    }

    @Override // cv.InterfaceC3484x
    @Nullable
    /* JADX INFO: renamed from: p */
    public Object mo18430p(@NotNull InterfaceC4681b<? super C3471k<? extends E>> interfaceC4681b) {
        Object objMo18430p = this._channel.mo18430p(interfaceC4681b);
        C5447c.m24843e();
        return objMo18430p;
    }

    @Override // cv.InterfaceC3485y
    /* JADX INFO: renamed from: q */
    public void mo18433q(@NotNull Function1<? super Throwable, Unit> handler) {
        this._channel.mo18433q(handler);
    }

    @Override // cv.InterfaceC3485y
    @NotNull
    /* JADX INFO: renamed from: v */
    public Object mo18441v(E element) {
        return this._channel.mo18441v(element);
    }

    @Override // cv.InterfaceC3484x
    @Nullable
    /* JADX INFO: renamed from: x */
    public Object mo18445x(@NotNull InterfaceC4681b<? super E> interfaceC4681b) {
        return this._channel.mo18445x(interfaceC4681b);
    }
}
