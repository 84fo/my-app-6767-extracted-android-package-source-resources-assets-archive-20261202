package p471u6;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u6.n, reason: from toString */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0002\u0019\u000bB#\b\u0002\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00040\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R&\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m29992d2 = {"Lu6/n;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "data", "<init>", "(Ljava/util/Map;)V", "key", "c", "(Ljava/lang/String;)Ljava/lang/String;", "b", "()Ljava/util/Map;", "Lu6/n$a;", "d", "()Lu6/n$a;", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/util/Map;", "coil-network-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class NetworkHeaders {

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final NetworkHeaders f42760c = new a().m45205b();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, List<String>> data;

    public /* synthetic */ NetworkHeaders(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Map<String, List<String>> m45201b() {
        return this.data;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m45202c(@NotNull String key) {
        Map<String, List<String>> map = this.data;
        String lowerCase = key.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List<String> list = map.get(lowerCase);
        if (list != null) {
            return (String) CollectionsKt.m30045p0(list);
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final a m45203d() {
        return new a(this);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NetworkHeaders) && Intrinsics.m30301c(this.data, ((NetworkHeaders) other).data);
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "NetworkHeaders(data=" + this.data + ')';
    }

    /* JADX INFO: renamed from: u6.n$a */
    @Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J \u0010\n\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u000e\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u000bJ\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012R&\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015¨\u0006\u0017"}, m29992d2 = {"Lu6/n$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lu6/n;", "headers", "(Lu6/n;)V", BuildConfig.FLAVOR, "key", "value", "c", "(Ljava/lang/String;Ljava/lang/String;)Lu6/n$a;", BuildConfig.FLAVOR, "values", "d", "(Ljava/lang/String;Ljava/util/List;)Lu6/n$a;", "a", "b", "()Lu6/n;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Ljava/util/Map;", "data", "coil-network-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Map<String, List<String>> data;

        public a() {
            this.data = new LinkedHashMap();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m45204a(@NotNull String key, @NotNull String value) {
            Map<String, List<String>> map = this.data;
            String lowerCase = key.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            List<String> arrayList = map.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                map.put(lowerCase, arrayList);
            }
            arrayList.add(value);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final NetworkHeaders m45205b() {
            return new NetworkHeaders(C7211k0.m30130w(this.data), null);
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final a m45206c(@NotNull String key, @NotNull String value) {
            Map<String, List<String>> map = this.data;
            String lowerCase = key.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            map.put(lowerCase, C7220p.m30220p(value));
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final a m45207d(@NotNull String key, @NotNull List<String> values) {
            Map<String, List<String>> map = this.data;
            String lowerCase = key.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            map.put(lowerCase, CollectionsKt.m30016O0(values));
            return this;
        }

        public a(@NotNull NetworkHeaders networkHeaders) {
            Map map = networkHeaders.data;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), CollectionsKt.m30016O0((Collection) entry.getValue()));
            }
            this.data = linkedHashMap;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NetworkHeaders(Map<String, ? extends List<String>> map) {
        this.data = map;
    }
}
