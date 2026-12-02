package au;

import com.github.luben.zstd.BuildConfig;
import java.util.Map;
import java.util.Map.Entry;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.collections.AbstractC7202g;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: au.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b \u0018\u0000*\u0014\b\u0000\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0001*\u0004\b\u0001\u0010\u0003*\u0004\b\u0002\u0010\u00042\b\u0012\u0004\u0012\u00028\u00000\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u00020\t2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0001H&¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, m29992d2 = {"Lau/a;", BuildConfig.FLAVOR, "E", "K", "V", "Lkotlin/collections/g;", "<init>", "()V", "element", BuildConfig.FLAVOR, "b", "(Ljava/util/Map$Entry;)Z", "c", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC0939a<E extends Map.Entry<? extends K, ? extends V>, K, V> extends AbstractC7202g<E> {
    /* JADX INFO: renamed from: b */
    public final boolean m5454b(@NotNull E element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return mo5455c(element);
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo5455c(@NotNull Map.Entry<? extends K, ? extends V> element);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return m5454b((Map.Entry) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public /* bridge */ boolean mo5456d(Map.Entry<?, ?> entry) {
        return super.remove(entry);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Map.Entry) {
            return mo5456d((Map.Entry) obj);
        }
        return false;
    }
}
