package p087dv;

import com.github.luben.zstd.BuildConfig;
import cv.EnumC3461a;
import cv.InterfaceC3482v;
import cv.InterfaceC3484x;
import eu.InterfaceC4681b;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.AbstractC4692e;
import kotlin.C4713z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: dv.e */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B;\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0094@¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0015\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001e\u0010\u001e\u001a\u00020\u00162\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0016H\u0002¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010%R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010&R\u000b\u0010(\u001a\u00020'8\u0002X\u0082\u0004¨\u0006)"}, m29992d2 = {"Ldv/e;", "T", "Lev/e;", "Lcv/x;", "channel", BuildConfig.FLAVOR, "consume", "Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "capacity", "Lcv/a;", "onBufferOverflow", "<init>", "(Lcv/x;ZLkotlin/coroutines/CoroutineContext;ILcv/a;)V", "e", "(Lkotlin/coroutines/CoroutineContext;ILcv/a;)Lev/e;", "Ldv/h;", "i", "()Ldv/h;", "Lcv/v;", "scope", BuildConfig.FLAVOR, "d", "(Lcv/v;Leu/b;)Ljava/lang/Object;", "Lav/p0;", "m", "(Lav/p0;)Lcv/x;", "Ldv/i;", "collector", "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "b", "()Ljava/lang/String;", "o", "()V", "Lcv/x;", "Z", "Lkotlinx/atomicfu/AtomicBoolean;", "consumed", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C3914e<T> extends AbstractC4692e<T> {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f16520f = AtomicIntegerFieldUpdater.newUpdater(C3914e.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3484x<T> channel;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final boolean consume;

    public /* synthetic */ C3914e(InterfaceC3484x interfaceC3484x, boolean z10, CoroutineContext coroutineContext, int i10, EnumC3461a enumC3461a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC3484x, z10, (i11 & 4) != 0 ? C7242e.f28124a : coroutineContext, (i11 & 8) != 0 ? -3 : i10, (i11 & 16) != 0 ? EnumC3461a.SUSPEND : enumC3461a);
    }

    @Override // kotlin.AbstractC4692e
    @NotNull
    /* JADX INFO: renamed from: b */
    public String mo19928b() {
        return "channel=" + this.channel;
    }

    @Override // kotlin.AbstractC4692e, p087dv.InterfaceC3920h
    @Nullable
    public Object collect(@NotNull InterfaceC3922i<? super T> interfaceC3922i, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        if (this.capacity != -3) {
            Object objCollect = super.collect(interfaceC3922i, interfaceC4681b);
            return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
        }
        m19931o();
        Object objM20037c = C3928l.m20037c(interfaceC3922i, this.channel, this.consume, interfaceC4681b);
        return objM20037c == C5447c.m24843e() ? objM20037c : Unit.f28062a;
    }

    @Override // kotlin.AbstractC4692e
    @Nullable
    /* JADX INFO: renamed from: d */
    public Object mo19920d(@NotNull InterfaceC3482v<? super T> interfaceC3482v, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM20037c = C3928l.m20037c(new C4713z(interfaceC3482v), this.channel, this.consume, interfaceC4681b);
        return objM20037c == C5447c.m24843e() ? objM20037c : Unit.f28062a;
    }

    @Override // kotlin.AbstractC4692e
    @NotNull
    /* JADX INFO: renamed from: e */
    public AbstractC4692e<T> mo19921e(@NotNull CoroutineContext context, int capacity, @NotNull EnumC3461a onBufferOverflow) {
        return new C3914e(this.channel, this.consume, context, capacity, onBufferOverflow);
    }

    @Override // kotlin.AbstractC4692e
    @NotNull
    /* JADX INFO: renamed from: i */
    public InterfaceC3920h<T> mo19929i() {
        return new C3914e(this.channel, this.consume, null, 0, null, 28, null);
    }

    @Override // kotlin.AbstractC4692e
    @NotNull
    /* JADX INFO: renamed from: m */
    public InterfaceC3484x<T> mo19930m(@NotNull InterfaceC1021p0 scope) {
        m19931o();
        return this.capacity == -3 ? this.channel : super.mo19930m(scope);
    }

    /* JADX INFO: renamed from: o */
    public final void m19931o() {
        if (this.consume && f16520f.getAndSet(this, 1) == 1) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3914e(@NotNull InterfaceC3484x<? extends T> interfaceC3484x, boolean z10, @NotNull CoroutineContext coroutineContext, int i10, @NotNull EnumC3461a enumC3461a) {
        super(coroutineContext, i10, enumC3461a);
        this.channel = interfaceC3484x;
        this.consume = z10;
    }
}
