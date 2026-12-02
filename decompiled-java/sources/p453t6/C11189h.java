package p453t6;

import com.github.luben.zstd.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p265l6.InterfaceC7463n;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: t6.h */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0002\u0018\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ;\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u0003RV\u0010\"\u001a>\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d0\u001aj\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d`\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!R\u0016\u0010%\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010$¨\u0006&"}, m29992d2 = {"Lt6/h;", "Lt6/j;", "<init>", "()V", "Lt6/d$b;", "key", "Lt6/d$c;", "a", "(Lt6/d$b;)Lt6/d$c;", "Ll6/n;", "image", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "extras", BuildConfig.FLAVOR, "size", BuildConfig.FLAVOR, "g", "(Lt6/d$b;Ll6/n;Ljava/util/Map;J)V", BuildConfig.FLAVOR, "e", "(Lt6/d$b;)Z", "clear", "b", "c", "Ljava/util/LinkedHashMap;", "Ljava/util/ArrayList;", "Lt6/h$b;", "Lkotlin/collections/ArrayList;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "getCache$coil_core_release", "()Ljava/util/LinkedHashMap;", "cache", BuildConfig.FLAVOR, "I", "operationsSinceCleanUp", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11189h implements InterfaceC11191j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<InterfaceC11185d.Key, ArrayList<b>> cache = new LinkedHashMap<>();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int operationsSinceCleanUp;

    /* JADX INFO: renamed from: t6.h$b */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B;\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR'\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\r\u0010\u0012R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m29992d2 = {"Lt6/h$b;", BuildConfig.FLAVOR, "Ljava/lang/ref/WeakReference;", "Ll6/n;", "Lcoil3/util/WeakReference;", "image", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "extras", BuildConfig.FLAVOR, "size", "<init>", "(Ljava/lang/ref/WeakReference;Ljava/util/Map;J)V", "a", "Ljava/lang/ref/WeakReference;", "b", "()Ljava/lang/ref/WeakReference;", "Ljava/util/Map;", "()Ljava/util/Map;", "c", "J", "()J", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final WeakReference<InterfaceC7463n> image;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Map<String, Object> extras;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final long size;

        public b(@NotNull WeakReference<InterfaceC7463n> weakReference, @NotNull Map<String, ? extends Object> map, long j10) {
            this.image = weakReference;
            this.extras = map;
            this.size = j10;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Map<String, Object> m44029a() {
            return this.extras;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final WeakReference<InterfaceC7463n> m44030b() {
            return this.image;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getSize() {
            return this.size;
        }
    }

    @Override // p453t6.InterfaceC11191j
    @Nullable
    /* JADX INFO: renamed from: a */
    public InterfaceC11185d.Value mo43994a(@NotNull InterfaceC11185d.Key key) {
        ArrayList<b> arrayList = this.cache.get(key);
        InterfaceC11185d.Value value = null;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = arrayList.get(i10);
            InterfaceC7463n interfaceC7463n = bVar.m44030b().get();
            InterfaceC11185d.Value value2 = interfaceC7463n != null ? new InterfaceC11185d.Value(interfaceC7463n, bVar.m44029a()) : null;
            if (value2 != null) {
                value = value2;
                break;
            }
        }
        m44028c();
        return value;
    }

    /* JADX INFO: renamed from: b */
    public final void m44027b() {
        WeakReference<InterfaceC7463n> weakReferenceM44030b;
        this.operationsSinceCleanUp = 0;
        Iterator<ArrayList<b>> it = this.cache.values().iterator();
        while (it.hasNext()) {
            ArrayList<b> next = it.next();
            if (next.size() <= 1) {
                b bVar = (b) CollectionsKt.firstOrNull(next);
                if (((bVar == null || (weakReferenceM44030b = bVar.m44030b()) == null) ? null : weakReferenceM44030b.get()) == null) {
                    it.remove();
                }
            } else {
                int size = next.size();
                int i10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    int i12 = i11 - i10;
                    if (next.get(i12).m44030b().get() == null) {
                        next.remove(i12);
                        i10++;
                    }
                }
                if (next.isEmpty()) {
                    it.remove();
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m44028c() {
        int i10 = this.operationsSinceCleanUp;
        this.operationsSinceCleanUp = i10 + 1;
        if (i10 >= 10) {
            m44027b();
        }
    }

    @Override // p453t6.InterfaceC11191j
    public void clear() {
        this.operationsSinceCleanUp = 0;
        this.cache.clear();
    }

    @Override // p453t6.InterfaceC11191j
    /* JADX INFO: renamed from: e */
    public boolean mo43995e(@NotNull InterfaceC11185d.Key key) {
        return this.cache.remove(key) != null;
    }

    @Override // p453t6.InterfaceC11191j
    /* JADX INFO: renamed from: g */
    public void mo43996g(@NotNull InterfaceC11185d.Key key, @NotNull InterfaceC7463n image, @NotNull Map<String, ? extends Object> extras, long size) {
        LinkedHashMap<InterfaceC11185d.Key, ArrayList<b>> linkedHashMap = this.cache;
        ArrayList<b> arrayList = linkedHashMap.get(key);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            linkedHashMap.put(key, arrayList);
        }
        ArrayList<b> arrayList2 = arrayList;
        b bVar = new b(new WeakReference(image), extras, size);
        if (arrayList2.isEmpty()) {
            arrayList2.add(bVar);
        } else {
            int size2 = arrayList2.size();
            for (int i10 = 0; i10 < size2; i10++) {
                b bVar2 = arrayList2.get(i10);
                if (size >= bVar2.getSize()) {
                    if (bVar2.m44030b().get() == image) {
                        arrayList2.set(i10, bVar);
                        break;
                    } else {
                        arrayList2.add(i10, bVar);
                        break;
                    }
                }
            }
        }
        m44028c();
    }
}
