package com.roblox.client.ossearch;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import com.github.luben.zstd.BuildConfig;
import com.roblox.platform.http.returntypes.ossearch.SearchIndexItem;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p176hj.C6201a;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.roblox.client.ossearch.d */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u001a\u0010\u000b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b0\u0007H&¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016À\u0006\u0003"}, m29992d2 = {"Lcom/roblox/client/ossearch/d;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "b", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "Lkotlin/Pair;", "Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;", "Landroid/graphics/Bitmap;", "items", "c", "(Landroid/content/Context;Ljava/util/List;)V", "item", "thumbnail", "d", "(Landroid/content/Context;Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;Landroid/graphics/Bitmap;)V", "Landroid/content/Intent;", "intent", "a", "(Landroid/content/Context;Landroid/content/Intent;)V", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC2987d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f11856a;

    /* JADX INFO: renamed from: com.roblox.client.ossearch.d$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, m29992d2 = {"Lcom/roblox/client/ossearch/d$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/roblox/client/ossearch/d;", "a", "(Landroid/content/Context;)Lcom/roblox/client/ossearch/d;", "b", "Lcom/roblox/client/ossearch/d;", "current", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f11856a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        public static volatile InterfaceC2987d current;

        @NotNull
        /* JADX INFO: renamed from: a */
        public final InterfaceC2987d m15678a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            InterfaceC2987d interfaceC2987d = current;
            InterfaceC2987d interfaceC2987d2 = interfaceC2987d;
            if (interfaceC2987d == null) {
                C2986c c2986c = C2986c.f11853b;
                boolean zM15676i = c2986c.m15676i(context);
                InterfaceC2987d interfaceC2987d3 = c2986c;
                if (!zM15676i) {
                    interfaceC2987d3 = C6201a.f23650b;
                }
                current = interfaceC2987d3;
                interfaceC2987d2 = interfaceC2987d3;
            }
            return interfaceC2987d2;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo15669a(@NotNull Context context, @NotNull Intent intent);

    /* JADX INFO: renamed from: b */
    void mo15670b(@NotNull Context context);

    /* JADX INFO: renamed from: c */
    void mo15671c(@NotNull Context context, @NotNull List<Pair<SearchIndexItem, Bitmap>> items);

    /* JADX INFO: renamed from: d */
    void mo15672d(@NotNull Context context, @NotNull SearchIndexItem item, @Nullable Bitmap thumbnail);
}
