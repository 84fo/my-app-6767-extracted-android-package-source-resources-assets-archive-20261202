package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import p157gv.C6033i;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: av.t0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0007\u001a\u00020\u0001*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\"\u0018\u0010\t\u001a\u00020\u0001*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, m29992d2 = {"Leu/b;", BuildConfig.FLAVOR, "c", "(Leu/b;)Ljava/lang/String;", BuildConfig.FLAVOR, "b", "(Ljava/lang/Object;)Ljava/lang/String;", "hexAddress", "a", "classSimpleName", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1037t0 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final String m5934a(@NotNull Object obj) {
        return obj.getClass().getSimpleName();
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final String m5935b(@NotNull Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final String m5936c(@NotNull InterfaceC4681b<?> interfaceC4681b) {
        Object objM52691b;
        if (interfaceC4681b instanceof C6033i) {
            return ((C6033i) interfaceC4681b).toString();
        }
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(interfaceC4681b + '@' + m5935b(interfaceC4681b));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        if (C13946n.m52694e(objM52691b) != null) {
            objM52691b = interfaceC4681b.getClass().getName() + '@' + m5935b(interfaceC4681b);
        }
        return (String) objM52691b;
    }
}
