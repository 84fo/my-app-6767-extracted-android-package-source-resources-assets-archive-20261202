package cv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p157gv.C6054s0;
import p157gv.C6059x;
import p634zt.C13927a;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7252d0;

/* JADX INFO: renamed from: cv.s */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\"\b\u0002\u0010\n\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m29992d2 = {"Lcv/s;", "E", "Lcv/e;", BuildConfig.FLAVOR, "capacity", "Lcv/a;", "onBufferOverflow", "Lkotlin/Function1;", BuildConfig.FLAVOR, "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILcv/a;Lkotlin/jvm/functions/Function1;)V", "element", "m", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "Lcv/k;", "v", "(Ljava/lang/Object;)Ljava/lang/Object;", BuildConfig.FLAVOR, "isSendOp", "z1", "(Ljava/lang/Object;Z)Ljava/lang/Object;", "y1", "I", "n", "Lcv/a;", "C0", "()Z", "isConflatedDropOldest", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public class C3479s<E> extends C3465e<E> {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final int capacity;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final EnumC3461a onBufferOverflow;

    public C3479s(int i10, @NotNull EnumC3461a enumC3461a, @Nullable Function1<? super E, Unit> function1) {
        super(i10, function1);
        this.capacity = i10;
        this.onBufferOverflow = enumC3461a;
        if (enumC3461a == EnumC3461a.SUSPEND) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + C7252d0.m30323b(C3465e.class).mo30348h() + " instead").toString());
        }
        if (i10 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i10 + " was specified").toString());
    }

    /* JADX INFO: renamed from: x1 */
    public static /* synthetic */ <E> Object m18534x1(C3479s<E> c3479s, E e10, InterfaceC4681b<? super Unit> interfaceC4681b) throws Throwable {
        C6054s0 c6054s0M26526c;
        Object objM18536z1 = c3479s.m18536z1(e10, true);
        if (!(objM18536z1 instanceof C3471k.Closed)) {
            return Unit.f28062a;
        }
        C3471k.m18505e(objM18536z1);
        Function1<E, Unit> function1 = c3479s.onUndeliveredElement;
        if (function1 == null || (c6054s0M26526c = C6059x.m26526c(function1, e10, null, 2, null)) == null) {
            throw c3479s.m18431p0();
        }
        C13927a.m52660a(c6054s0M26526c, c3479s.m18431p0());
        throw c6054s0M26526c;
    }

    @Override // cv.C3465e
    /* JADX INFO: renamed from: C0 */
    public boolean mo18370C0() {
        return this.onBufferOverflow == EnumC3461a.DROP_OLDEST;
    }

    @Override // cv.C3465e, cv.InterfaceC3485y
    @Nullable
    /* JADX INFO: renamed from: m */
    public Object mo18425m(E e10, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return m18534x1(this, e10, interfaceC4681b);
    }

    @Override // cv.C3465e, cv.InterfaceC3485y
    @NotNull
    /* JADX INFO: renamed from: v */
    public Object mo18441v(E element) {
        return m18536z1(element, false);
    }

    /* JADX INFO: renamed from: y1 */
    public final Object m18535y1(E element, boolean isSendOp) {
        Function1<E, Unit> function1;
        C6054s0 c6054s0M26526c;
        Object objMo18441v = super.mo18441v(element);
        if (C3471k.m18509i(objMo18441v) || C3471k.m18508h(objMo18441v)) {
            return objMo18441v;
        }
        if (!isSendOp || (function1 = this.onUndeliveredElement) == null || (c6054s0M26526c = C6059x.m26526c(function1, element, null, 2, null)) == null) {
            return C3471k.INSTANCE.m18514c(Unit.f28062a);
        }
        throw c6054s0M26526c;
    }

    /* JADX INFO: renamed from: z1 */
    public final Object m18536z1(E element, boolean isSendOp) {
        return this.onBufferOverflow == EnumC3461a.DROP_LATEST ? m18535y1(element, isSendOp) : m18427n1(element);
    }
}
