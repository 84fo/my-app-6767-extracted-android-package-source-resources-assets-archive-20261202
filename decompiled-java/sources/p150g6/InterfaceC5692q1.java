package p150g6;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g6.q1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0003"}, m29992d2 = {"Lg6/q1;", BuildConfig.FLAVOR, "Lg6/p1;", "workTag", BuildConfig.FLAVOR, "c", "(Lg6/p1;)V", BuildConfig.FLAVOR, "id", "b", "(Ljava/lang/String;)V", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;)Ljava/util/List;", BuildConfig.FLAVOR, "tags", "d", "(Ljava/lang/String;Ljava/util/Set;)V", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public interface InterfaceC5692q1 {
    @NotNull
    /* JADX INFO: renamed from: a */
    List<String> mo25700a(@NotNull String id2);

    /* JADX INFO: renamed from: b */
    void mo25701b(@NotNull String id2);

    /* JADX INFO: renamed from: c */
    void mo25702c(@NotNull C5689p1 workTag);

    /* JADX INFO: renamed from: d */
    default void m25703d(@NotNull String id2, @NotNull Set<String> tags) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Iterator<T> it = tags.iterator();
        while (it.hasNext()) {
            mo25702c(new C5689p1((String) it.next(), id2));
        }
    }
}
