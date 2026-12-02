package p310nj;

import android.content.Context;
import android.content.SharedPreferences;
import com.github.luben.zstd.BuildConfig;
import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nj.b0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0014\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013¨\u0006\u0015"}, m29992d2 = {"Lnj/b0;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "productKey", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;)V", BuildConfig.FLAVOR, "c", "(Ljava/lang/String;)Z", BuildConfig.FLAVOR, "b", "()Ljava/util/Set;", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "sharedPreferences", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8731b0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SharedPreferences sharedPreferences;

    public C8731b0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.sharedPreferences = context.getSharedPreferences("google_store_prefs", 0);
    }

    /* JADX INFO: renamed from: a */
    public final void m35844a(@NotNull String productKey) {
        Intrinsics.checkNotNullParameter(productKey, "productKey");
        Set<String> setM35845b = m35845b();
        setM35845b.add(productKey);
        this.sharedPreferences.edit().putStringSet("granted_product_keys", CollectionsKt.m30018Q0(setM35845b)).apply();
    }

    /* JADX INFO: renamed from: b */
    public final Set<String> m35845b() {
        Set<String> setP0;
        Set<String> stringSet = this.sharedPreferences.getStringSet("granted_product_keys", new LinkedHashSet());
        return (stringSet == null || (setP0 = CollectionsKt.m30017P0(stringSet)) == null) ? new LinkedHashSet() : setP0;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m35846c(@NotNull String productKey) {
        Intrinsics.checkNotNullParameter(productKey, "productKey");
        return m35845b().contains(productKey);
    }
}
