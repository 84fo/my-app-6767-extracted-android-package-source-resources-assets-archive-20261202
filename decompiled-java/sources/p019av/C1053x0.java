package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: av.x0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0012\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lav/x0;", "T", "Lav/a;", "Lav/w0;", "Lkotlin/coroutines/CoroutineContext;", "parentContext", BuildConfig.FLAVOR, "active", "<init>", "(Lkotlin/coroutines/CoroutineContext;Z)V", "f", "()Ljava/lang/Object;", "y", "(Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public class C1053x0<T> extends AbstractC0947a<T> implements InterfaceC1049w0<T> {
    public C1053x0(@NotNull CoroutineContext coroutineContext, boolean z10) {
        super(coroutineContext, true, z10);
    }

    /* JADX INFO: renamed from: X0 */
    public static /* synthetic */ <T> Object m5957X0(C1053x0<T> c1053x0, InterfaceC4681b<? super T> interfaceC4681b) throws Throwable {
        Object objM5751Q = c1053x0.m5751Q(interfaceC4681b);
        C5447c.m24843e();
        return objM5751Q;
    }

    @Override // p019av.InterfaceC1049w0
    /* JADX INFO: renamed from: f */
    public T mo5953f() {
        return (T) m5766d0();
    }

    @Override // p019av.InterfaceC1049w0
    @Nullable
    /* JADX INFO: renamed from: y */
    public Object mo5954y(@NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        return m5957X0(this, interfaceC4681b);
    }
}
