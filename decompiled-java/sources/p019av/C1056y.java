package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: av.y */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\r8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m29992d2 = {"Lav/y;", "T", "Lav/j2;", "Lav/x;", "Lav/d2;", "parent", "<init>", "(Lav/d2;)V", "f", "()Ljava/lang/Object;", "y", "(Leu/b;)Ljava/lang/Object;", "value", BuildConfig.FLAVOR, "s", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "exception", "r", "(Ljava/lang/Throwable;)Z", "h0", "()Z", "onCancelComplete", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1056y<T> extends C0995j2 implements InterfaceC1052x<T> {
    public C1056y(@Nullable InterfaceC0965d2 interfaceC0965d2) {
        super(true);
        m5774q0(interfaceC0965d2);
    }

    @Override // p019av.InterfaceC1049w0
    /* JADX INFO: renamed from: f */
    public T mo5953f() {
        return (T) m5766d0();
    }

    @Override // p019av.C0995j2
    /* JADX INFO: renamed from: h0 */
    public boolean mo5658h0() {
        return true;
    }

    @Override // p019av.InterfaceC1052x
    /* JADX INFO: renamed from: r */
    public boolean mo5955r(@NotNull Throwable exception) {
        return m5781w0(new C0958c0(exception, false, 2, null));
    }

    @Override // p019av.InterfaceC1052x
    /* JADX INFO: renamed from: s */
    public boolean mo5956s(T value) {
        return m5781w0(value);
    }

    @Override // p019av.InterfaceC1049w0
    @Nullable
    /* JADX INFO: renamed from: y */
    public Object mo5954y(@NotNull InterfaceC4681b<? super T> interfaceC4681b) throws Throwable {
        Object objM5751Q = m5751Q(interfaceC4681b);
        C5447c.m24843e();
        return objM5751Q;
    }
}
