package p365pj;

import com.github.luben.zstd.BuildConfig;
import com.roblox.client.purchase.model.ProviderPayload;
import com.roblox.client.purchase.model.PurchaseVerificationResponse;
import org.jetbrains.annotations.NotNull;
import p272lg.C7563u;
import p340ok.C9718n;
import p340ok.C9721q;
import p638kotlin.Metadata;
import p638kotlin.collections.C7214m;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: pj.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\t\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\b¨\u0006\n"}, m29992d2 = {BuildConfig.FLAVOR, "Lcom/roblox/client/purchase/model/PurchaseVerificationResponse;", "a", "(Ljava/lang/String;)Lcom/roblox/client/purchase/model/PurchaseVerificationResponse;", BuildConfig.FLAVOR, "Lcom/roblox/client/purchase/model/ProviderPayload;", "b", "([J)Lcom/roblox/client/purchase/model/ProviderPayload;", "Lcom/roblox/client/purchase/model/PurchaseVerificationResponse;", "EMPTY_PURCHASE_VERIFICATION_RESPONSE", "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10056a {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final PurchaseVerificationResponse f37817a = new PurchaseVerificationResponse(null, 1, null);

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final PurchaseVerificationResponse m40142a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            PurchaseVerificationResponse purchaseVerificationResponse = (PurchaseVerificationResponse) C9718n.m38936a(str, PurchaseVerificationResponse.class);
            return purchaseVerificationResponse == null ? f37817a : purchaseVerificationResponse;
        } catch (C7563u unused) {
            C9721q.m38945e("rbx.purchaseflow", "Unable to parse response " + str);
            return f37817a;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final ProviderPayload m40143b(@NotNull long[] jArr) {
        Intrinsics.checkNotNullParameter(jArr, "<this>");
        return new ProviderPayload(C7214m.m30189i0(jArr));
    }
}
