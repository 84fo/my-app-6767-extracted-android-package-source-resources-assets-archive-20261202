package p176hj;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.ossearch.InterfaceC2987d;
import com.roblox.platform.http.returntypes.ossearch.SearchIndexItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p284m2.C7868e;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: hj.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u001a\u0010\r\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n0\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m29992d2 = {"Lhj/a;", "Lcom/roblox/client/ossearch/d;", "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "b", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "Lkotlin/Pair;", "Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;", "Landroid/graphics/Bitmap;", "items", "c", "(Landroid/content/Context;Ljava/util/List;)V", "item", "thumbnail", "d", "(Landroid/content/Context;Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;Landroid/graphics/Bitmap;)V", "Landroid/content/Intent;", "intent", "a", "(Landroid/content/Context;Landroid/content/Intent;)V", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6201a implements InterfaceC2987d {

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final C6201a f23650b = new C6201a();

    @Override // com.roblox.client.ossearch.InterfaceC2987d
    /* JADX INFO: renamed from: a */
    public void mo15669a(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    @Override // com.roblox.client.ossearch.InterfaceC2987d
    /* JADX INFO: renamed from: b */
    public void mo15670b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C7868e.m32344i(context);
    }

    @Override // com.roblox.client.ossearch.InterfaceC2987d
    /* JADX INFO: renamed from: c */
    public void mo15671c(@NotNull Context context, @NotNull List<Pair<SearchIndexItem, Bitmap>> items) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(items, "items");
        List<Pair<SearchIndexItem, Bitmap>> list = items;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Context context2 = context;
            arrayList.add(C6203c.m26890f((SearchIndexItem) pair.m29998a(), context2, (Bitmap) pair.m29999b(), null, null, 12, null));
            context = context2;
        }
        C7868e.m32350o(context, arrayList);
    }

    @Override // com.roblox.client.ossearch.InterfaceC2987d
    /* JADX INFO: renamed from: d */
    public void mo15672d(@NotNull Context context, @NotNull SearchIndexItem item, @Nullable Bitmap thumbnail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        C7868e.m32343h(context, C6203c.m26890f(item, context, thumbnail, null, null, 12, null));
    }
}
