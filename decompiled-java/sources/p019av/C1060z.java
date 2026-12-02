package p019av;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p634zt.C13946n;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: av.z */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a+\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"T", "Lav/x;", "Lzt/n;", "result", BuildConfig.FLAVOR, "d", "(Lav/x;Ljava/lang/Object;)Z", "Lav/d2;", "parent", "a", "(Lav/d2;)Lav/x;", "value", "b", "(Ljava/lang/Object;)Lav/x;", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1060z {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <T> InterfaceC1052x<T> m5959a(@Nullable InterfaceC0965d2 interfaceC0965d2) {
        return new C1056y(interfaceC0965d2);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final <T> InterfaceC1052x<T> m5960b(T t8) {
        C1056y c1056y = new C1056y(null);
        c1056y.mo5956s(t8);
        return c1056y;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ InterfaceC1052x m5961c(InterfaceC0965d2 interfaceC0965d2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC0965d2 = null;
        }
        return m5959a(interfaceC0965d2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final <T> boolean m5962d(@NotNull InterfaceC1052x<T> interfaceC1052x, @NotNull Object obj) {
        Throwable thM52694e = C13946n.m52694e(obj);
        return thM52694e == null ? interfaceC1052x.mo5956s(obj) : interfaceC1052x.mo5955r(thM52694e);
    }
}
