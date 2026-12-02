package com.roblox.client.ossearch;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.ossearch.C2986c;
import com.roblox.platform.http.returntypes.ossearch.SearchIndexItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p176hj.C6203c;
import p284m2.C7866c;
import p284m2.C7868e;
import p340ok.C9724t;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7209j0;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;

/* JADX INFO: renamed from: com.roblox.client.ossearch.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u001a\u0010\u0010\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r0\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ(\u0010\u001e\u001a\u0013\u0012\u0004\u0012\u00020\u001c\u0012\t\u0012\u00070\u001c¢\u0006\u0002\b\u001d0\u001b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ9\u0010\"\u001a\u00020!*\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u001cH\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010(R\u0018\u0010$\u001a\u00020\u001c*\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006,"}, m29992d2 = {"Lcom/roblox/client/ossearch/c;", "Lcom/roblox/client/ossearch/d;", "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "i", "(Landroid/content/Context;)Z", BuildConfig.FLAVOR, "b", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "Lkotlin/Pair;", "Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;", "Landroid/graphics/Bitmap;", "items", "c", "(Landroid/content/Context;Ljava/util/List;)V", "item", "thumbnail", "d", "(Landroid/content/Context;Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;Landroid/graphics/Bitmap;)V", "Landroid/content/Intent;", "intent", "a", "(Landroid/content/Context;Landroid/content/Intent;)V", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lkotlin/jvm/internal/EnhancedNullability;", "f", "(Landroid/content/Context;)Ljava/util/Map;", "currentIds", "Lm2/c;", "j", "(Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;Landroid/content/Context;Landroid/graphics/Bitmap;Ljava/util/Map;)Lm2/c;", "experienceId", "g", "(Ljava/lang/String;)Ljava/lang/String;", BuildConfig.FLAVOR, "Ljava/lang/Object;", "lock", "h", "(Lm2/c;)Ljava/lang/String;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C2986c implements InterfaceC2987d {

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final C2986c f11853b = new C2986c();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Object lock = new Object();

    /* JADX INFO: renamed from: k */
    public static final Unit m15668k(Context context, SearchIndexItem searchIndexItem, Intent toShortcut) {
        Intrinsics.checkNotNullParameter(toShortcut, "$this$toShortcut");
        toShortcut.setClass(context, ActivityOSSearchShortcut.class);
        toShortcut.putExtra("com.roblox.client.ossearch.EXPERIENCE_ID", searchIndexItem.getId());
        toShortcut.putExtra("com.roblox.client.ossearch.THUMBNAIL_CACHE_KEY", searchIndexItem.getThumbnailCacheKey());
        return Unit.f28062a;
    }

    @Override // com.roblox.client.ossearch.InterfaceC2987d
    /* JADX INFO: renamed from: a */
    public void mo15669a(@NotNull Context context, @NotNull Intent intent) {
        Object next;
        Bitmap bitmapM15688i;
        C7866c c7866c;
        C2986c c2986c;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String stringExtra = intent.getStringExtra("com.roblox.client.ossearch.EXPERIENCE_ID");
        if (stringExtra == null) {
            return;
        }
        synchronized (lock) {
            try {
                List<C7866c> listM32341f = C7868e.m32341f(context, 2);
                Intrinsics.checkNotNullExpressionValue(listM32341f, "getShortcuts(...)");
                Iterator<T> it = listM32341f.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    c7866c = (C7866c) next;
                    c2986c = f11853b;
                    Intrinsics.checkNotNull(c7866c);
                } while (!Intrinsics.m30301c(c2986c.m15675h(c7866c), stringExtra));
                C7866c c7866c2 = (C7866c) next;
                if (c7866c2 == null) {
                    return;
                }
                String stringExtra2 = c7866c2.m32314g().getStringExtra("com.roblox.client.ossearch.THUMBNAIL_CACHE_KEY");
                if (stringExtra2 == null || (bitmapM15688i = C2988e.INSTANCE.m15691a().m15688i(stringExtra2)) == null) {
                    return;
                }
                C7866c c7866cM32321a = new C7866c.b(context, f11853b.m15674g(stringExtra)).m32328h(c7866c2.m32317m()).m32327g(c7866c2.m32316l()).m32324d(c7866c2.m32314g()).m32326f(true).m32323c(IconCompat.m1930b(bitmapM15688i)).m32321a();
                Intrinsics.checkNotNullExpressionValue(c7866cM32321a, "build(...)");
                C7868e.m32346k(context, C7218o.m30201d(c7866c2.m32313f()));
                C7868e.m32343h(context, c7866cM32321a);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.roblox.client.ossearch.InterfaceC2987d
    /* JADX INFO: renamed from: b */
    public void mo15670b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.roblox.client.ossearch.InterfaceC2987d
    /* JADX INFO: renamed from: c */
    public void mo15671c(@NotNull Context context, @NotNull List<Pair<SearchIndexItem, Bitmap>> items) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(items, "items");
        synchronized (lock) {
            try {
                Map<String, String> mapM15673f = f11853b.m15673f(context);
                List<Pair<SearchIndexItem, Bitmap>> list = items;
                ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    arrayList.add(f11853b.m15677j((SearchIndexItem) pair.m29998a(), context, (Bitmap) pair.m29999b(), mapM15673f));
                }
                C7868e.m32350o(context, arrayList);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.roblox.client.ossearch.InterfaceC2987d
    /* JADX INFO: renamed from: d */
    public void mo15672d(@NotNull Context context, @NotNull SearchIndexItem item, @Nullable Bitmap thumbnail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        synchronized (lock) {
            C2986c c2986c = f11853b;
            C7868e.m32343h(context, c2986c.m15677j(item, context, thumbnail, c2986c.m15673f(context)));
        }
    }

    /* JADX INFO: renamed from: f */
    public final Map<String, String> m15673f(Context context) {
        List<C7866c> listM32341f = C7868e.m32341f(context, 2);
        Intrinsics.checkNotNullExpressionValue(listM32341f, "getShortcuts(...)");
        List<C7866c> list = listM32341f;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C7285d.m30408c(C7209j0.m30112f(C7222q.m30228u(list, 10)), 16));
        for (C7866c c7866c : list) {
            C2986c c2986c = f11853b;
            Intrinsics.checkNotNull(c7866c);
            Pair pairM52708a = C13951s.m52708a(c2986c.m15675h(c7866c), c7866c.m32313f());
            linkedHashMap.put(pairM52708a.m30000c(), pairM52708a.m30001d());
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: g */
    public final String m15674g(String experienceId) {
        return experienceId + ":pixel:" + UUID.randomUUID();
    }

    /* JADX INFO: renamed from: h */
    public final String m15675h(C7866c c7866c) {
        String stringExtra = c7866c.m32314g().getStringExtra("com.roblox.client.ossearch.EXPERIENCE_ID");
        if (stringExtra != null) {
            return stringExtra;
        }
        String strM32313f = c7866c.m32313f();
        Intrinsics.checkNotNullExpressionValue(strM32313f, "getId(...)");
        return strM32313f;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m15676i(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT < 30 || !C1336h.m7066a().mo7168O2()) {
            return false;
        }
        Intent intentAddCategory = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME");
        Intrinsics.checkNotNullExpressionValue(intentAddCategory, "addCategory(...)");
        return Intrinsics.m30301c(C9724t.m38972c(context, intentAddCategory), "com.google.android.apps.nexuslauncher");
    }

    /* JADX INFO: renamed from: j */
    public final C7866c m15677j(final SearchIndexItem searchIndexItem, final Context context, Bitmap bitmap, Map<String, String> map) {
        String strM15674g = map.get(searchIndexItem.getId());
        if (strM15674g == null) {
            strM15674g = m15674g(searchIndexItem.getId());
        }
        return C6203c.m26889e(searchIndexItem, context, bitmap, strM15674g, new Function1() { // from class: hj.d
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C2986c.m15668k(context, searchIndexItem, (Intent) obj);
            }
        });
    }
}
