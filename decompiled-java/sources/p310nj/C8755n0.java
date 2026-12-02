package p310nj;

import com.github.luben.zstd.BuildConfig;
import com.roblox.client.purchase.model.ProviderPayload;
import com.roblox.client.purchase.model.PurchaseVerificationResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p340ok.C9718n;
import p638kotlin.Metadata;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nj.n0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0000*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"Lnj/m0;", BuildConfig.FLAVOR, "a", "(Lnj/m0;)Ljava/lang/String;", "Lcom/roblox/client/purchase/model/PurchaseVerificationResponse;", "b", "(Lcom/roblox/client/purchase/model/PurchaseVerificationResponse;)Lnj/m0;", "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8755n0 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final String m36070a(@NotNull RobloxPurchaseInfo robloxPurchaseInfo) {
        Intrinsics.checkNotNullParameter(robloxPurchaseInfo, "<this>");
        return C9718n.m38938c(robloxPurchaseInfo);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final RobloxPurchaseInfo m36071b(@NotNull PurchaseVerificationResponse purchaseVerificationResponse) {
        String[] strArr;
        List<Long> granted_asset_ids;
        Intrinsics.checkNotNullParameter(purchaseVerificationResponse, "<this>");
        ProviderPayload providerPayload = purchaseVerificationResponse.getProviderPayload();
        if (providerPayload == null || (granted_asset_ids = providerPayload.getGranted_asset_ids()) == null) {
            strArr = null;
        } else {
            List<Long> list = granted_asset_ids;
            ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).longValue()));
            }
            strArr = (String[]) arrayList.toArray(new String[0]);
        }
        return new RobloxPurchaseInfo(strArr, null);
    }
}
