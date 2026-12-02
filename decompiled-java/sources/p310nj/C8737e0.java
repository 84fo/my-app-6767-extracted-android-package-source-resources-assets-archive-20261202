package p310nj;

import bi.C1336h;
import com.android.billingclient.api.C1693e;
import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p524w7.C12462k;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: nj.e0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00008\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0010\u001a\u0013\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\b\u001a\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\b\u001a\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001d\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001d\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001d\u001a!\u0010\u001f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001f\u0010 \"\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"\"!\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0003\"\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\"\"!\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010%\u001a\u0004\b)\u0010\u0003¨\u0006+"}, m29992d2 = {BuildConfig.FLAVOR, BuildConfig.FLAVOR, "e", "()Ljava/util/List;", "f", "productId", BuildConfig.FLAVOR, "m", "(Ljava/lang/String;)Z", "l", "Lw7/k;", "purchase", "o", "(Lw7/k;)Z", "n", "Lcom/android/billingclient/api/e;", "Lcom/android/billingclient/api/e$e;", "d", "(Lcom/android/billingclient/api/e;)Lcom/android/billingclient/api/e$e;", "Lcom/android/billingclient/api/e$c;", "c", "(Lcom/android/billingclient/api/e$e;)Lcom/android/billingclient/api/e$c;", "productDetails", "isSubscriptionPurchase", "i", "(Lcom/android/billingclient/api/e;Z)Ljava/lang/String;", "g", BuildConfig.FLAVOR, "h", "(Lcom/android/billingclient/api/e;Z)J", "currentProductId", "p", "(Ljava/lang/String;Ljava/lang/String;)Z", "a", "Ljava/util/List;", "IN_APP_PRODUCT_LIST", "b", "Lzt/h;", "j", "serverInAppProductList", "SUBSCRIPTION_PRODUCT_LIST", "k", "serverSubscriptionProductList", "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8737e0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final List<String> f33326a = C7220p.m30218n("com.roblox.client.robux40", "com.roblox.robloxmobile.premium80robux", "com.roblox.robloxmobile.premium160robux", "com.roblox.robloxmobile.premium240robux", "com.roblox.robloxmobile.premium320robux", "com.roblox.robloxmobile.premium400robux", "com.roblox.robloxmobile.premium800robux", "com.roblox.robloxmobile.premium1700robux", "com.roblox.robloxmobile.premium4500robux", "com.roblox.robloxmobile.premium10000robux", "com.roblox.robloxmobile.premium88subscribed", "com.roblox.robloxmobile.premium175subscribed", "com.roblox.robloxmobile.premium265subscribed", "com.roblox.robloxmobile.premium350subscribed", "com.roblox.robloxmobile.premium440subscribed2", "com.roblox.robloxmobile.premium880subscribed", "com.roblox.robloxmobile.premium1870subscribed", "com.roblox.robloxmobile.premium4950subscribed", "com.roblox.robloxmobile.premium11000subscribed");

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final InterfaceC13940h f33327b = C13941i.m52686a(new Function0() { // from class: nj.c0
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C8737e0.m35872q();
        }
    });

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final List<String> f33328c = C7220p.m30218n("com.roblox.robloxmobile.robloxpremium450", "com.roblox.robloxmobile.robloxpremium1000", "com.roblox.robloxmobile.robloxpremium2200");

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final InterfaceC13940h f33329d = C13941i.m52686a(new Function0() { // from class: nj.d0
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C8737e0.m35873r();
        }
    });

    /* JADX INFO: renamed from: c */
    public static final C1693e.c m35858c(C1693e.e eVar) {
        List<C1693e.c> listM9353a = eVar.m9356c().m9353a();
        Intrinsics.checkNotNullExpressionValue(listM9353a, "getPricingPhaseList(...)");
        Object objD0 = CollectionsKt.m30033d0(listM9353a);
        Intrinsics.checkNotNullExpressionValue(objD0, "first(...)");
        return (C1693e.c) objD0;
    }

    /* JADX INFO: renamed from: d */
    public static final C1693e.e m35859d(C1693e c1693e) {
        List<C1693e.e> listM9340f = c1693e.m9340f();
        Intrinsics.checkNotNull(listM9340f);
        Object objD0 = CollectionsKt.m30033d0(listM9340f);
        Intrinsics.checkNotNullExpressionValue(objD0, "first(...)");
        return (C1693e.e) objD0;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final List<String> m35860e() {
        return m35865j();
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static final List<String> m35861f() {
        return m35866k();
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static final String m35862g(@NotNull C1693e productDetails, boolean z10) {
        Intrinsics.checkNotNullParameter(productDetails, "productDetails");
        if (z10) {
            String strM9350a = m35858c(m35859d(productDetails)).m9350a();
            Intrinsics.checkNotNull(strM9350a);
            return strM9350a;
        }
        C1693e.b bVarM9336b = productDetails.m9336b();
        Intrinsics.checkNotNull(bVarM9336b);
        String strM9344a = bVarM9336b.m9344a();
        Intrinsics.checkNotNull(strM9344a);
        return strM9344a;
    }

    /* JADX INFO: renamed from: h */
    public static final long m35863h(@NotNull C1693e productDetails, boolean z10) {
        Intrinsics.checkNotNullParameter(productDetails, "productDetails");
        if (z10) {
            return m35858c(m35859d(productDetails)).m9351b();
        }
        C1693e.b bVarM9336b = productDetails.m9336b();
        Intrinsics.checkNotNull(bVarM9336b);
        return bVarM9336b.m9346c();
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public static final String m35864i(@NotNull C1693e productDetails, boolean z10) {
        Intrinsics.checkNotNullParameter(productDetails, "productDetails");
        if (z10) {
            String strM9352c = m35858c(m35859d(productDetails)).m9352c();
            Intrinsics.checkNotNull(strM9352c);
            return strM9352c;
        }
        C1693e.b bVarM9336b = productDetails.m9336b();
        Intrinsics.checkNotNull(bVarM9336b);
        String strM9347d = bVarM9336b.m9347d();
        Intrinsics.checkNotNull(strM9347d);
        return strM9347d;
    }

    /* JADX INFO: renamed from: j */
    public static final List<String> m35865j() {
        return (List) f33327b.getValue();
    }

    /* JADX INFO: renamed from: k */
    public static final List<String> m35866k() {
        return (List) f33329d.getValue();
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m35867l(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        return StringsKt.split$default(productId, new String[]{"."}, false, 0, 6, null).contains("nonconsumable");
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m35868m(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        return StringsKt.split$default(productId, new String[]{"."}, false, 0, 6, null).contains("playpoints");
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m35869n(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        return m35861f().contains(productId);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX INFO: renamed from: o */
    public static final boolean m35870o(@NotNull C12462k purchase) {
        boolean z10;
        Intrinsics.checkNotNullParameter(purchase, "purchase");
        String strM35834k = C8730b.m35834k(purchase);
        if (m35860e().contains(strM35834k)) {
            z10 = true;
        } else {
            Intrinsics.checkNotNull(strM35834k);
            if (m35868m(strM35834k)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        Intrinsics.checkNotNull(strM35834k);
        return m35869n(strM35834k) || !z10;
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m35871p(@Nullable String str, @Nullable String str2) {
        if (str2 == null || str == null) {
            return false;
        }
        return Intrinsics.m30301c(str2, str);
    }

    /* JADX INFO: renamed from: q */
    public static final List m35872q() {
        String strMo7203T3 = C1336h.m7066a().mo7203T3();
        return (strMo7203T3 == null || strMo7203T3.length() == 0) ? f33326a : StringsKt.split$default(strMo7203T3, new String[]{","}, false, 0, 6, null);
    }

    /* JADX INFO: renamed from: r */
    public static final List m35873r() {
        String strMo7138K0 = C1336h.m7066a().mo7138K0();
        return (strMo7138K0 == null || strMo7138K0.length() == 0) ? f33328c : StringsKt.split$default(strMo7138K0, new String[]{","}, false, 0, 6, null);
    }
}
