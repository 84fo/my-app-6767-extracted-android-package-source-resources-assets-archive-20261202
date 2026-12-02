package p310nj;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p524w7.C12462k;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nj.l0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"Lnj/l0;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Lw7/k;", "purchases", BuildConfig.FLAVOR, "b", "(Ljava/util/List;)Ljava/lang/String;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8751l0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C8751l0 f33367a = new C8751l0();

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final String m35894b(@NotNull List<? extends C12462k> purchases) {
        Intrinsics.checkNotNullParameter(purchases, "purchases");
        return CollectionsKt.m30042m0(purchases, "; ", null, null, 0, null, new Function1() { // from class: nj.k0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8751l0.m35895c((C12462k) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: renamed from: c */
    public static final CharSequence m35895c(C12462k it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String strM35834k = C8730b.m35834k(it);
        return strM35834k != null ? strM35834k : BuildConfig.FLAVOR;
    }
}
