package androidx.p637lifecycle;

import android.os.Bundle;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p095e5.C4066c;
import p095e5.C4069f;
import p095e5.C4073j;
import p467u2.C11581d;
import p634zt.C13941i;
import p634zt.C13951s;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7211k0;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.r0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00060\bj\u0002`\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0019\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001f"}, m29992d2 = {"Landroidx/lifecycle/r0;", "Le5/f$b;", "Le5/f;", "savedStateRegistry", "Landroidx/lifecycle/c1;", "viewModelStoreOwner", "<init>", "(Le5/f;Landroidx/lifecycle/c1;)V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "a", "()Landroid/os/Bundle;", BuildConfig.FLAVOR, "e", "()V", BuildConfig.FLAVOR, "key", "c", "(Ljava/lang/String;)Landroid/os/Bundle;", "Le5/f;", BuildConfig.FLAVOR, "b", "Z", "restored", "Landroid/os/Bundle;", "restoredState", "Landroidx/lifecycle/s0;", "d", "Lzt/h;", "()Landroidx/lifecycle/s0;", "viewModel", "lifecycle-viewmodel-savedstate"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C0715r0 implements C4069f.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C4069f savedStateRegistry;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean restored;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Bundle restoredState;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h viewModel;

    public C0715r0(@NotNull C4069f savedStateRegistry, @NotNull final InterfaceC0683c1 viewModelStoreOwner) {
        Intrinsics.checkNotNullParameter(savedStateRegistry, "savedStateRegistry");
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        this.savedStateRegistry = savedStateRegistry;
        this.viewModel = C13941i.m52686a(new Function0() { // from class: androidx.lifecycle.q0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C0715r0.m3716f(viewModelStoreOwner);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public static final C0717s0 m3716f(InterfaceC0683c1 interfaceC0683c1) {
        return C0709o0.m3711e(interfaceC0683c1);
    }

    @Override // p095e5.C4069f.b
    @NotNull
    /* JADX INFO: renamed from: a */
    public Bundle mo3717a() {
        Pair[] pairArr;
        Map mapM30117j = C7211k0.m30117j();
        if (mapM30117j.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapM30117j.size());
            for (Map.Entry entry : mapM30117j.entrySet()) {
                arrayList.add(C13951s.m52708a((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleM44978a = C11581d.m44978a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        Bundle bundleM20411a = C4073j.m20411a(bundleM44978a);
        Bundle bundle = this.restoredState;
        if (bundle != null) {
            C4073j.m20412b(bundleM20411a, bundle);
        }
        for (Map.Entry<String, C0703l0> entry2 : m3719d().m3721e().entrySet()) {
            String key = entry2.getKey();
            Bundle bundleMo3717a = entry2.getValue().m3696h().mo3717a();
            if (!C4066c.m20394f(C4066c.m20389a(bundleMo3717a))) {
                C4073j.m20413c(bundleM20411a, key, bundleMo3717a);
            }
        }
        this.restored = false;
        return bundleM44978a;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final Bundle m3718c(@NotNull String key) {
        Pair[] pairArr;
        Intrinsics.checkNotNullParameter(key, "key");
        m3720e();
        Bundle bundle = this.restoredState;
        if (bundle == null || !C4066c.m20390b(C4066c.m20389a(bundle), key)) {
            return null;
        }
        Bundle bundleM20392d = C4066c.m20392d(C4066c.m20389a(bundle), key);
        if (bundleM20392d == null) {
            Map mapM30117j = C7211k0.m30117j();
            if (mapM30117j.isEmpty()) {
                pairArr = new Pair[0];
            } else {
                ArrayList arrayList = new ArrayList(mapM30117j.size());
                for (Map.Entry entry : mapM30117j.entrySet()) {
                    arrayList.add(C13951s.m52708a((String) entry.getKey(), entry.getValue()));
                }
                pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
            }
            bundleM20392d = C11581d.m44978a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
            C4073j.m20411a(bundleM20392d);
        }
        C4073j.m20415e(C4073j.m20411a(bundle), key);
        if (C4066c.m20394f(C4066c.m20389a(bundle))) {
            this.restoredState = null;
        }
        return bundleM20392d;
    }

    /* JADX INFO: renamed from: d */
    public final C0717s0 m3719d() {
        return (C0717s0) this.viewModel.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final void m3720e() {
        Pair[] pairArr;
        if (this.restored) {
            return;
        }
        Bundle bundleM20398a = this.savedStateRegistry.m20398a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Map mapM30117j = C7211k0.m30117j();
        if (mapM30117j.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapM30117j.size());
            for (Map.Entry entry : mapM30117j.entrySet()) {
                arrayList.add(C13951s.m52708a((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleM44978a = C11581d.m44978a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        Bundle bundleM20411a = C4073j.m20411a(bundleM44978a);
        Bundle bundle = this.restoredState;
        if (bundle != null) {
            C4073j.m20412b(bundleM20411a, bundle);
        }
        if (bundleM20398a != null) {
            C4073j.m20412b(bundleM20411a, bundleM20398a);
        }
        this.restoredState = bundleM44978a;
        this.restored = true;
        m3719d();
    }
}
