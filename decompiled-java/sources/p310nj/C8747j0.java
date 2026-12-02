package p310nj;

import com.android.billingclient.api.C1693e;
import com.github.luben.zstd.BuildConfig;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p524w7.C12462k;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nj.j0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0004¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u0006\u001a\u0011\u0010\u000f\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0006\u001a!\u0010\u0012\u001a\u0004\u0018\u00010\u0001*\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0001*\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0006\u001a\u0019\u0010\u0017\u001a\u00020\u0015*\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u0019\u001a\u00020\u0001*\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m29992d2 = {"Lw7/k;", BuildConfig.FLAVOR, "e", "(Lw7/k;)Ljava/lang/String;", "Lcom/android/billingclient/api/e;", "c", "(Lcom/android/billingclient/api/e;)Ljava/lang/String;", BuildConfig.FLAVOR, "f", "(Lcom/android/billingclient/api/e;)F", BuildConfig.FLAVOR, "priceAmountMicros", "g", "(J)F", "b", "d", BuildConfig.FLAVOR, "offerIds", "h", "(Lcom/android/billingclient/api/e;Ljava/util/Collection;)Ljava/lang/String;", "a", BuildConfig.FLAVOR, "isSubscription", "i", "(Lcom/android/billingclient/api/e;Z)Z", "j", "(Lcom/android/billingclient/api/e;Z)Ljava/lang/String;", "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8747j0 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final String m35883a(@NotNull C1693e c1693e) {
        Object next;
        Intrinsics.checkNotNullParameter(c1693e, "<this>");
        List<C1693e.e> listM9340f = c1693e.m9340f();
        if (listM9340f != null) {
            Iterator<T> it = listM9340f.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((C1693e.e) next).m9354a() != null);
            C1693e.e eVar = (C1693e.e) next;
            if (eVar != null) {
                return eVar.m9355b();
            }
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final String m35884b(@NotNull C1693e c1693e) {
        String strM9347d;
        Intrinsics.checkNotNullParameter(c1693e, "<this>");
        C1693e.b bVarM9336b = c1693e.m9336b();
        return (bVarM9336b == null || (strM9347d = bVarM9336b.m9347d()) == null) ? BuildConfig.FLAVOR : strM9347d;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final String m35885c(@NotNull C1693e c1693e) {
        String strM9344a;
        Intrinsics.checkNotNullParameter(c1693e, "<this>");
        C1693e.b bVarM9336b = c1693e.m9336b();
        return (bVarM9336b == null || (strM9344a = bVarM9336b.m9344a()) == null) ? BuildConfig.FLAVOR : strM9344a;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final String m35886d(@NotNull C1693e c1693e) {
        Intrinsics.checkNotNullParameter(c1693e, "<this>");
        List<C1693e.e> listM9340f = c1693e.m9340f();
        Intrinsics.checkNotNull(listM9340f);
        String strM9355b = ((C1693e.e) CollectionsKt.m30033d0(listM9340f)).m9355b();
        Intrinsics.checkNotNullExpressionValue(strM9355b, "getOfferToken(...)");
        return strM9355b;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final String m35887e(@NotNull C12462k c12462k) {
        Intrinsics.checkNotNullParameter(c12462k, "<this>");
        String strM48017b = c12462k.m48017b();
        if (strM48017b != null) {
            return strM48017b;
        }
        String strM48022g = c12462k.m48022g();
        Intrinsics.checkNotNullExpressionValue(strM48022g, "getPurchaseToken(...)");
        return strM48022g;
    }

    /* JADX INFO: renamed from: f */
    public static final float m35888f(@NotNull C1693e c1693e) {
        Intrinsics.checkNotNullParameter(c1693e, "<this>");
        C1693e.b bVarM9336b = c1693e.m9336b();
        if (bVarM9336b != null) {
            return m35889g(bVarM9336b.m9346c());
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: g */
    public static final float m35889g(long j10) {
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(j10);
        Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        return bigDecimalValueOf.movePointLeft(6).floatValue();
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public static final String m35890h(@NotNull C1693e c1693e, @NotNull Collection<String> offerIds) {
        List<C1693e.e> listM9340f;
        Object next;
        Intrinsics.checkNotNullParameter(c1693e, "<this>");
        Intrinsics.checkNotNullParameter(offerIds, "offerIds");
        if (offerIds.isEmpty() || (listM9340f = c1693e.m9340f()) == null) {
            return null;
        }
        Set setQ0 = CollectionsKt.m30018Q0(offerIds);
        Iterator<T> it = listM9340f.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C1693e.e eVar = (C1693e.e) next;
            if (eVar.m9354a() != null && CollectionsKt.m30026W(setQ0, eVar.m9354a())) {
                break;
            }
        }
        C1693e.e eVar2 = (C1693e.e) next;
        if (eVar2 != null) {
            return eVar2.m9355b();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m35891i(@NotNull C1693e c1693e, boolean z10) {
        Intrinsics.checkNotNullParameter(c1693e, "<this>");
        if (z10) {
            return c1693e.m9340f() != null;
        }
        return c1693e.m9336b() != null;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public static final String m35892j(@Nullable C1693e c1693e, boolean z10) {
        String str;
        if (c1693e == null) {
            return "null";
        }
        if (z10) {
            List<C1693e.e> listM9340f = c1693e.m9340f();
            str = "subscriptionOfferDetails?.size: " + (listM9340f != null ? Integer.valueOf(listM9340f.size()) : null);
        } else {
            str = "oneTimePurchaseOfferDetails: " + c1693e.m9336b();
        }
        return "ProductDetails{ productId: " + c1693e.m9338d() + ", isSubscription: " + z10 + ", " + str + " }";
    }
}
