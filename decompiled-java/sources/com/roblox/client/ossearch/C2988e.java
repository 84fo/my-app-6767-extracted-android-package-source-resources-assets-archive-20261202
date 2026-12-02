package com.roblox.client.ossearch;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.RobloxApplication;
import com.roblox.client.ossearch.C2988e;
import cu.C3457a;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import lu.C7713c;
import lu.C7721k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p176hj.C6203c;
import p340ok.C9721q;
import p634zt.C13941i;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7214m;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.roblox.client.ossearch.e */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006*\u0001\u001c\u0018\u0000  2\u00020\u0001:\u0001\u0016B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, m29992d2 = {"Lcom/roblox/client/ossearch/e;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "thumbnailId", "Landroid/graphics/Bitmap;", "i", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "bitmap", BuildConfig.FLAVOR, "k", "(Ljava/lang/String;Landroid/graphics/Bitmap;)Z", BuildConfig.FLAVOR, "f", "()V", "Ljava/io/File;", "l", "(Ljava/lang/String;)Ljava/io/File;", BuildConfig.FLAVOR, "a", "I", "maxEntries", "b", "Ljava/io/File;", "cacheDir", "com/roblox/client/ossearch/e$b", "c", "Lcom/roblox/client/ossearch/e$b;", "lru", "d", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C2988e {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e */
    @NotNull
    public static final InterfaceC13940h<C2988e> f11859e = C13941i.m52686a(new Function0() { // from class: hj.e
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C2988e.m15686j();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int maxEntries;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final File cacheDir;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final b lru;

    /* JADX INFO: renamed from: com.roblox.client.ossearch.e$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"Lcom/roblox/client/ossearch/e$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lcom/roblox/client/ossearch/e;", "instance$delegate", "Lzt/h;", "a", "()Lcom/roblox/client/ossearch/e;", "instance", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C2988e m15691a() {
            return (C2988e) C2988e.f11859e.getValue();
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ossearch.e$b */
    @Metadata(m29991d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004J#\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0005H\u0014¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"com/roblox/client/ossearch/e$b", "Ljava/util/LinkedHashMap;", BuildConfig.FLAVOR, "Ljava/io/File;", "Lkotlin/collections/LinkedHashMap;", BuildConfig.FLAVOR, "eldest", BuildConfig.FLAVOR, "removeEldestEntry", "(Ljava/util/Map$Entry;)Z", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b extends LinkedHashMap<String, File> {
        public b(int i10) {
            super(i10, 0.75f, true);
        }

        /* JADX INFO: renamed from: a */
        public /* bridge */ boolean m15692a(String str) {
            return super.containsKey(str);
        }

        /* JADX INFO: renamed from: b */
        public /* bridge */ boolean m15693b(File file) {
            return super.containsValue(file);
        }

        /* JADX INFO: renamed from: c */
        public /* bridge */ File m15694c(String str) {
            return (File) super.get(str);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof String) {
                return m15692a((String) obj);
            }
            return false;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof File) {
                return m15693b((File) obj);
            }
            return false;
        }

        /* JADX INFO: renamed from: e */
        public /* bridge */ Set<Map.Entry<String, File>> m15695e() {
            return super.entrySet();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<String, File>> entrySet() {
            return m15695e();
        }

        /* JADX INFO: renamed from: f */
        public /* bridge */ Set<String> m15696f() {
            return super.keySet();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (obj instanceof String) {
                return m15694c((String) obj);
            }
            return null;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof String) ? obj2 : m15697i((String) obj, (File) obj2);
        }

        /* JADX INFO: renamed from: i */
        public /* bridge */ File m15697i(String str, File file) {
            return (File) super.getOrDefault(str, file);
        }

        /* JADX INFO: renamed from: k */
        public /* bridge */ int m15698k() {
            return super.size();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<String> keySet() {
            return m15696f();
        }

        /* JADX INFO: renamed from: l */
        public /* bridge */ Collection<File> m15699l() {
            return super.values();
        }

        /* JADX INFO: renamed from: o */
        public /* bridge */ File m15700o(String str) {
            return (File) super.remove(str);
        }

        /* JADX INFO: renamed from: p */
        public /* bridge */ boolean m15701p(String str, File file) {
            return super.remove(str, file);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (obj instanceof String) {
                return m15700o((String) obj);
            }
            return null;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, File> eldest) {
            Intrinsics.checkNotNullParameter(eldest, "eldest");
            if (size() <= C2988e.this.maxEntries) {
                return false;
            }
            if (eldest.getValue().delete()) {
                return true;
            }
            C9721q.m38951k("ShortcutThumbnailCache", "Failed to delete evicted thumbnail: " + ((Object) eldest.getKey()));
            return true;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return m15698k();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<File> values() {
            return m15699l();
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if ((obj instanceof String) && (obj2 instanceof File)) {
                return m15701p((String) obj, (File) obj2);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ossearch.e$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t8, T t10) {
            return C3457a.m18316a(Long.valueOf(((File) t8).lastModified()), Long.valueOf(((File) t10).lastModified()));
        }
    }

    public C2988e(@NotNull Context context) {
        List<File> listM30186f0;
        Intrinsics.checkNotNullParameter(context, "context");
        int iMax = Math.max(C6203c.m26886b(context), 0);
        this.maxEntries = iMax;
        File file = new File(context.getCacheDir(), "ossearch_thumbnails");
        file.mkdirs();
        this.cacheDir = file;
        this.lru = new b(iMax);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || (listM30186f0 = C7214m.m30186f0(fileArrListFiles, new c())) == null) {
            return;
        }
        for (File file2 : listM30186f0) {
            b bVar = this.lru;
            Intrinsics.checkNotNull(file2);
            bVar.put(C7721k.m31879q(file2), file2);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final Unit m15684g(String str, File file) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(file, "file");
        file.delete();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h */
    public static final void m15685h(Function2 function2, Object obj, Object obj2) {
        function2.invoke(obj, obj2);
    }

    /* JADX INFO: renamed from: j */
    public static final C2988e m15686j() {
        Context contextM15178f = RobloxApplication.m15178f();
        Intrinsics.checkNotNullExpressionValue(contextM15178f, "getAppContext(...)");
        return new C2988e(contextM15178f);
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m15687f() {
        b bVar = this.lru;
        final Function2 function2 = new Function2() { // from class: hj.f
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C2988e.m15684g((String) obj, (File) obj2);
            }
        };
        bVar.forEach(new BiConsumer() { // from class: hj.g
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                C2988e.m15685h(function2, obj, obj2);
            }
        });
        this.lru.clear();
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public final synchronized Bitmap m15688i(@NotNull String thumbnailId) {
        Intrinsics.checkNotNullParameter(thumbnailId, "thumbnailId");
        File file = (File) this.lru.get(thumbnailId);
        if (file == null) {
            C9721q.m38942b("ShortcutThumbnailCache", "Cache miss for thumbnail: " + thumbnailId);
            return null;
        }
        C9721q.m38942b("ShortcutThumbnailCache", "Cache hit for thumbnail: " + thumbnailId);
        return BitmapFactory.decodeFile(file.getAbsolutePath());
    }

    /* JADX INFO: renamed from: k */
    public final synchronized boolean m15689k(@NotNull String thumbnailId, @NotNull Bitmap bitmap) {
        Object objM52691b;
        try {
            Intrinsics.checkNotNullParameter(thumbnailId, "thumbnailId");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            File fileM15690l = m15690l(thumbnailId);
            try {
                C13946n.Companion companion = C13946n.INSTANCE;
                FileOutputStream fileOutputStream = new FileOutputStream(fileM15690l);
                try {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    C7713c.m31849a(fileOutputStream, null);
                    this.lru.put(thumbnailId, fileM15690l);
                    objM52691b = C13946n.m52691b(Unit.f28062a);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C7713c.m31849a(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th4));
            }
            Throwable thM52694e = C13946n.m52694e(objM52691b);
            if (thM52694e != null) {
                C9721q.m38945e("ShortcutThumbnailCache", "Failed to cache thumbnail with id " + thumbnailId + ". Error: " + thM52694e.getMessage());
            }
        } catch (Throwable th5) {
            throw th5;
        }
        return C13946n.m52697h(objM52691b);
    }

    /* JADX INFO: renamed from: l */
    public final File m15690l(String str) {
        return new File(this.cacheDir, str + ".png");
    }
}
