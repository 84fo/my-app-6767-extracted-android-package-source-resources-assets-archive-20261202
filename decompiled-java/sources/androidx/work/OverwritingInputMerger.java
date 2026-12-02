package androidx.work;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p583y5.AbstractC13114m;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Landroidx/work/OverwritingInputMerger;", "Ly5/m;", "<init>", "()V", BuildConfig.FLAVOR, "Landroidx/work/b;", "inputs", "a", "(Ljava/util/List;)Landroidx/work/b;", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class OverwritingInputMerger extends AbstractC13114m {
    @Override // p583y5.AbstractC13114m
    @NotNull
    /* JADX INFO: renamed from: a */
    public C0838b mo4965a(@NotNull List<C0838b> inputs) {
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        C0838b.a aVar = new C0838b.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<C0838b> it = inputs.iterator();
        while (it.hasNext()) {
            linkedHashMap.putAll(it.next().m5034e());
        }
        aVar.m5043d(linkedHashMap);
        return aVar.m5040a();
    }
}
