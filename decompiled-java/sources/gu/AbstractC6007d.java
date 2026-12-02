package gu;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.coroutines.InterfaceC7241d;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gu.d */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\b!\u0018\u00002\u00020\u0001B#\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u0015\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR \u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m29992d2 = {"Lgu/d;", "Lgu/a;", "Leu/b;", BuildConfig.FLAVOR, "completion", "Lkotlin/coroutines/CoroutineContext;", "_context", "<init>", "(Leu/b;Lkotlin/coroutines/CoroutineContext;)V", "(Leu/b;)V", "intercepted", "()Leu/b;", BuildConfig.FLAVOR, "releaseIntercepted", "()V", "Lkotlin/coroutines/CoroutineContext;", "Leu/b;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC6007d extends AbstractC6004a {

    @Nullable
    private final CoroutineContext _context;

    @Nullable
    private transient InterfaceC4681b<Object> intercepted;

    public AbstractC6007d(@Nullable InterfaceC4681b<Object> interfaceC4681b, @Nullable CoroutineContext coroutineContext) {
        super(interfaceC4681b);
        this._context = coroutineContext;
    }

    @Override // eu.InterfaceC4681b
    @NotNull
    public CoroutineContext getContext() {
        CoroutineContext coroutineContext = this._context;
        Intrinsics.checkNotNull(coroutineContext);
        return coroutineContext;
    }

    @NotNull
    public final InterfaceC4681b<Object> intercepted() {
        InterfaceC4681b<Object> interfaceC4681bMo5816K = this.intercepted;
        if (interfaceC4681bMo5816K == null) {
            InterfaceC7241d interfaceC7241d = (InterfaceC7241d) getContext().get(InterfaceC7241d.INSTANCE);
            if (interfaceC7241d == null || (interfaceC4681bMo5816K = interfaceC7241d.mo5816K(this)) == null) {
                interfaceC4681bMo5816K = this;
            }
            this.intercepted = interfaceC4681bMo5816K;
        }
        return interfaceC4681bMo5816K;
    }

    @Override // gu.AbstractC6004a
    public void releaseIntercepted() {
        InterfaceC4681b<?> interfaceC4681b = this.intercepted;
        if (interfaceC4681b != null && interfaceC4681b != this) {
            CoroutineContext.Element element = getContext().get(InterfaceC7241d.INSTANCE);
            Intrinsics.checkNotNull(element);
            ((InterfaceC7241d) element).mo5819n(interfaceC4681b);
        }
        this.intercepted = C6006c.f23265a;
    }

    public AbstractC6007d(@Nullable InterfaceC4681b<Object> interfaceC4681b) {
        this(interfaceC4681b, interfaceC4681b != null ? interfaceC4681b.getContext() : null);
    }
}
