package p398qs;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p255kt.C7380c;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7317w;
import p638kotlin.text.Regex;

/* JADX INFO: renamed from: qs.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\b\u0007\b`\u0018\u00002\u00020\u0001J?\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ7\u0010\u000b\u001a\u0004\u0018\u00010\u0005*\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, m29992d2 = {"Lqs/c;", BuildConfig.FLAVOR, "expression", "data", "Lkotlin/Function2;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "formatFloatingPoint", "a", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/String;", "formattedArgument", "b", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Ljava/lang/String;", "operations-stdlib_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC10546c {
    @Nullable
    /* JADX INFO: renamed from: a */
    default String mo41743a(@Nullable Object expression, @Nullable Object data, @NotNull Function2<? super String, ? super Double, String> formatFloatingPoint) {
        Object objM52691b;
        Intrinsics.checkNotNullParameter(formatFloatingPoint, "formatFloatingPoint");
        List<Object> listM30855c = C7378a.m30855c(expression);
        String strValueOf = String.valueOf(CollectionsKt.firstOrNull(listM30855c));
        String strValueOf2 = String.valueOf(C7380c.m30863b(listM30855c));
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(m41744b(strValueOf, strValueOf2, formatFloatingPoint));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        if (C13946n.m52694e(objM52691b) == null) {
            return (String) objM52691b;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    default String m41744b(String str, String str2, Function2<? super String, ? super Double, String> function2) {
        Double dM30617r;
        if (!new Regex("%[\\d|.]*[f]").m30443f(str) || (dM30617r = C7317w.m30617r(str2)) == null) {
            return null;
        }
        return function2.invoke(str, Double.valueOf(dM30617r.doubleValue()));
    }
}
