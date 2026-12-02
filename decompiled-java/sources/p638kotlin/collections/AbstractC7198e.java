package p638kotlin.collections;

import com.github.luben.zstd.BuildConfig;
import java.util.AbstractCollection;
import java.util.Collection;
import p400qu.InterfaceC10550b;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: kotlin.collections.e */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"Lkotlin/collections/e;", "E", BuildConfig.FLAVOR, "Ljava/util/AbstractCollection;", "<init>", "()V", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC7198e<E> extends AbstractCollection<E> implements Collection<E>, InterfaceC10550b {
    /* JADX INFO: renamed from: a */
    public abstract int mo5566a();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return mo5566a();
    }
}
