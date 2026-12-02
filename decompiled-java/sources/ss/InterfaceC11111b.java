package ss;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.text.C7317w;

/* JADX INFO: renamed from: ss.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J9\u0010\u0006\u001a\u0010\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u0002\u0018\u00010\u00052\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\f\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\b\u001a\u0010\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u0002\u0018\u00010\u00052\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\f\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\tÀ\u0006\u0003"}, m29992d2 = {"Lss/b;", "Lss/a;", BuildConfig.FLAVOR, "first", "second", BuildConfig.FLAVOR, "d", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/util/List;", "h", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC11111b extends InterfaceC11110a {
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    /* JADX INFO: renamed from: d */
    default List<Comparable<?>> mo18305d(@Nullable Comparable<?> first, @Nullable Comparable<?> second) {
        boolean z10 = first instanceof Number;
        if (z10 && (second instanceof Number)) {
            return C7220p.m30218n(Double.valueOf(((Number) first).doubleValue()), Double.valueOf(((Number) second).doubleValue()));
        }
        if ((first instanceof String) && (second instanceof Number)) {
            return C7220p.m30218n(C7317w.m30617r((String) first), Double.valueOf(((Number) second).doubleValue()));
        }
        if (z10 && (second instanceof String)) {
            return C7220p.m30218n(Double.valueOf(((Number) first).doubleValue()), C7317w.m30617r((String) second));
        }
        return ((first instanceof Boolean) || (second instanceof Boolean)) ? C7220p.m30218n(mo18304b(first), mo18304b(second)) : mo18307h(first, second);
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    default List<Comparable<?>> mo18307h(@Nullable Comparable<?> first, @Nullable Comparable<?> second) {
        if (first != null && second != null && first.getClass() == second.getClass()) {
            return C7220p.m30218n(first, second);
        }
        if (first == null && second == null) {
            return C7220p.m30218n(first, second);
        }
        return null;
    }
}
