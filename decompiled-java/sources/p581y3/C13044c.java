package p581y3;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7209j0;
import p638kotlin.collections.C7214m;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;

/* JADX INFO: renamed from: y3.c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B-\b\u0000\u0012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\fJ&\u0010\u0010\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J,\u0010\u0016\u001a\u00020\n\"\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0015\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0018\u001a\u00020\n2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0018\u0010\u0017J)\u0010\u001c\u001a\u00020\n2\u001a\u0010\u001b\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u001a0\u0019\"\u0006\u0012\u0002\b\u00030\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u001e\u0010\u0011J\u001a\u0010 \u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R*\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010(\u001a\u0004\b)\u0010\u0014R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010+¨\u0006-"}, m29992d2 = {"Ly3/c;", "Ly3/f;", BuildConfig.FLAVOR, "Ly3/f$a;", BuildConfig.FLAVOR, "preferencesMap", BuildConfig.FLAVOR, "startFrozen", "<init>", "(Ljava/util/Map;Z)V", BuildConfig.FLAVOR, "e", "()V", "f", "T", "key", "b", "(Ly3/f$a;)Ljava/lang/Object;", BuildConfig.FLAVOR, "a", "()Ljava/util/Map;", "value", "i", "(Ly3/f$a;Ljava/lang/Object;)V", "j", BuildConfig.FLAVOR, "Ly3/f$b;", "pairs", "g", "([Ly3/f$b;)V", "h", "other", "equals", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Ljava/util/Map;", "getPreferencesMap$datastore_preferences_core_release", "Ly3/b;", "Ly3/b;", "frozen", "datastore-preferences-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C13044c extends AbstractC13047f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<AbstractC13047f.a<?>, Object> preferencesMap;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C13043b frozen;

    /* JADX INFO: renamed from: y3.c$a */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\u0010\u0003\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m29992d2 = {BuildConfig.FLAVOR, "Ly3/f$a;", BuildConfig.FLAVOR, "entry", BuildConfig.FLAVOR, "b", "(Ljava/util/Map$Entry;)Ljava/lang/CharSequence;"}, m29993k = 3, m29994mv = {1, 8, 0})
    public static final class a extends AbstractC7267m implements Function1<Map.Entry<AbstractC13047f.a<?>, Object>, CharSequence> {

        /* JADX INFO: renamed from: i */
        public static final a f47788i = new a();

        public a() {
            super(1);
        }

        @Override // p638kotlin.jvm.functions.Function1
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(@NotNull Map.Entry<AbstractC13047f.a<?>, Object> entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            Object value = entry.getValue();
            return "  " + entry.getKey().getName() + " = " + (value instanceof byte[] ? C7214m.m30180Z((byte[]) value, ", ", "[", "]", 0, null, null, 56, null) : String.valueOf(entry.getValue()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C13044c() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    @Override // p581y3.AbstractC13047f
    @NotNull
    /* JADX INFO: renamed from: a */
    public Map<AbstractC13047f.a<?>, Object> mo49833a() {
        Pair pair;
        Set<Map.Entry<AbstractC13047f.a<?>, Object>> setEntrySet = this.preferencesMap.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C7285d.m30408c(C7209j0.m30112f(C7222q.m30228u(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
                pair = new Pair(key, bArrCopyOf);
            } else {
                pair = new Pair(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(pair.m30000c(), pair.m30001d());
        }
        return C13042a.m49830b(linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p581y3.AbstractC13047f
    @Nullable
    /* JADX INFO: renamed from: b */
    public <T> T mo49834b(@NotNull AbstractC13047f.a<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t8 = (T) this.preferencesMap.get(key);
        if (!(t8 instanceof byte[])) {
            return t8;
        }
        byte[] bArr = (byte[]) t8;
        T t10 = (T) Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(t10, "copyOf(this, size)");
        return t10;
    }

    /* JADX INFO: renamed from: e */
    public final void m49835e() {
        if (this.frozen.m49831a()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    public boolean equals(@Nullable Object other) {
        boolean zM30301c;
        if (!(other instanceof C13044c)) {
            return false;
        }
        C13044c c13044c = (C13044c) other;
        Map<AbstractC13047f.a<?>, Object> map = c13044c.preferencesMap;
        if (map == this.preferencesMap) {
            return true;
        }
        if (map.size() != this.preferencesMap.size()) {
            return false;
        }
        Map<AbstractC13047f.a<?>, Object> map2 = c13044c.preferencesMap;
        if (map2.isEmpty()) {
            return true;
        }
        for (Map.Entry<AbstractC13047f.a<?>, Object> entry : map2.entrySet()) {
            Object obj = this.preferencesMap.get(entry.getKey());
            if (obj != null) {
                Object value = entry.getValue();
                if (!(value instanceof byte[])) {
                    zM30301c = Intrinsics.m30301c(value, obj);
                } else if ((obj instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj)) {
                    zM30301c = true;
                } else {
                    zM30301c = false;
                }
            } else {
                zM30301c = false;
            }
            if (!zM30301c) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m49836f() {
        this.frozen.m49832b(true);
    }

    /* JADX INFO: renamed from: g */
    public final void m49837g(@NotNull AbstractC13047f.b<?>... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        m49835e();
        for (AbstractC13047f.b<?> bVar : pairs) {
            m49840j(bVar.m49849a(), bVar.m49850b());
        }
    }

    /* JADX INFO: renamed from: h */
    public final <T> T m49838h(@NotNull AbstractC13047f.a<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        m49835e();
        return (T) this.preferencesMap.remove(key);
    }

    public int hashCode() {
        Iterator<T> it = this.preferencesMap.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final <T> void m49839i(@NotNull AbstractC13047f.a<T> key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        m49840j(key, value);
    }

    /* JADX INFO: renamed from: j */
    public final void m49840j(@NotNull AbstractC13047f.a<?> key, @Nullable Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        m49835e();
        if (value == null) {
            m49838h(key);
            return;
        }
        if (value instanceof Set) {
            this.preferencesMap.put(key, C13042a.m49829a((Set) value));
            return;
        }
        if (!(value instanceof byte[])) {
            this.preferencesMap.put(key, value);
            return;
        }
        Map<AbstractC13047f.a<?>, Object> map = this.preferencesMap;
        byte[] bArr = (byte[]) value;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
        map.put(key, bArrCopyOf);
    }

    @NotNull
    public String toString() {
        return CollectionsKt.m30042m0(this.preferencesMap.entrySet(), ",\n", "{\n", "\n}", 0, null, a.f47788i, 24, null);
    }

    public /* synthetic */ C13044c(Map map, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new LinkedHashMap() : map, (i10 & 2) != 0 ? true : z10);
    }

    public C13044c(@NotNull Map<AbstractC13047f.a<?>, Object> preferencesMap, boolean z10) {
        Intrinsics.checkNotNullParameter(preferencesMap, "preferencesMap");
        this.preferencesMap = preferencesMap;
        this.frozen = new C13043b(z10);
    }
}
