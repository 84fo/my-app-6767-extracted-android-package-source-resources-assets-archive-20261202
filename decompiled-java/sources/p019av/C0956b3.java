package p019av;

import org.jetbrains.annotations.NotNull;
import p157gv.ThreadLocal;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: av.b3 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"T", "Ljava/lang/ThreadLocal;", "value", "Lav/a3;", "a", "(Ljava/lang/ThreadLocal;Ljava/lang/Object;)Lav/a3;", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0956b3 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <T> InterfaceC0951a3<T> m5594a(@NotNull ThreadLocal<T> threadLocal, T t8) {
        return new ThreadLocal(t8, threadLocal);
    }
}
