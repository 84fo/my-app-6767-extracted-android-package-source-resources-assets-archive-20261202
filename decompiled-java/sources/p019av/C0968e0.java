package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: av.e0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0003\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\u0007\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a3\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"T", "Lzt/n;", BuildConfig.FLAVOR, "b", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lav/n;", "caller", "c", "(Ljava/lang/Object;Lav/n;)Ljava/lang/Object;", "state", "Leu/b;", "uCont", "a", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0968e0 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <T> Object m5641a(@Nullable Object obj, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        if (!(obj instanceof C0958c0)) {
            return C13946n.m52691b(obj);
        }
        C13946n.Companion companion = C13946n.INSTANCE;
        return C13946n.m52691b(C13947o.m52700a(((C0958c0) obj).cause));
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final <T> Object m5642b(@NotNull Object obj) {
        Throwable thM52694e = C13946n.m52694e(obj);
        return thM52694e == null ? obj : new C0958c0(thM52694e, false, 2, null);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static final <T> Object m5643c(@NotNull Object obj, @NotNull InterfaceC1012n<?> interfaceC1012n) {
        Throwable thM52694e = C13946n.m52694e(obj);
        return thM52694e == null ? obj : new C0958c0(thM52694e, false, 2, null);
    }
}
