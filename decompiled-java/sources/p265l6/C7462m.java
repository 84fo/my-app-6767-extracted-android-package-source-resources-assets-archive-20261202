package p265l6;

import org.jetbrains.annotations.NotNull;
import p584y6.ImageRequest;
import p584y6.Options;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: l6.m */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"T", "Ll6/l;", "Ll6/l$c;", "key", "c", "(Ll6/l;Ll6/l$c;)Ljava/lang/Object;", "Ly6/g;", "a", "(Ly6/g;Ll6/l$c;)Ljava/lang/Object;", "Ly6/p;", "b", "(Ly6/p;Ll6/l$c;)Ljava/lang/Object;", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7462m {
    /* JADX INFO: renamed from: a */
    public static final <T> T m31119a(@NotNull ImageRequest imageRequest, @NotNull Extras.c<T> cVar) {
        T t8 = (T) imageRequest.getExtras().m31114c(cVar);
        if (t8 != null) {
            return t8;
        }
        T t10 = (T) imageRequest.getDefaults().getExtras().m31114c(cVar);
        return t10 == null ? cVar.m31118a() : t10;
    }

    /* JADX INFO: renamed from: b */
    public static final <T> T m31120b(@NotNull Options options, @NotNull Extras.c<T> cVar) {
        T t8 = (T) options.getExtras().m31114c(cVar);
        return t8 == null ? cVar.m31118a() : t8;
    }

    /* JADX INFO: renamed from: c */
    public static final <T> T m31121c(@NotNull Extras extras, @NotNull Extras.c<T> cVar) {
        T t8 = (T) extras.m31114c(cVar);
        return t8 == null ? cVar.m31118a() : t8;
    }
}
