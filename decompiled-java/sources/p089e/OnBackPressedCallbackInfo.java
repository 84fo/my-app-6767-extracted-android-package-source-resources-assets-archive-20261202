package p089e;

import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p357p4.AbstractC9897g;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e.n0, reason: from toString */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m29992d2 = {"Le/n0;", "Lp4/g;", "Le/m0;", "callback", "Landroidx/lifecycle/s;", "owner", "<init>", "(Le/m0;Landroidx/lifecycle/s;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Le/m0;", "getCallback", "()Le/m0;", "b", "Landroidx/lifecycle/s;", "getOwner", "()Landroidx/lifecycle/s;", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final /* data */ class OnBackPressedCallbackInfo extends AbstractC9897g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC3979m0 callback;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final InterfaceC0716s owner;

    public OnBackPressedCallbackInfo(@NotNull AbstractC3979m0 callback, @Nullable InterfaceC0716s interfaceC0716s) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        this.owner = interfaceC0716s;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnBackPressedCallbackInfo)) {
            return false;
        }
        OnBackPressedCallbackInfo onBackPressedCallbackInfo = (OnBackPressedCallbackInfo) other;
        return Intrinsics.m30301c(this.callback, onBackPressedCallbackInfo.callback) && Intrinsics.m30301c(this.owner, onBackPressedCallbackInfo.owner);
    }

    public int hashCode() {
        int iHashCode = this.callback.hashCode() * 31;
        InterfaceC0716s interfaceC0716s = this.owner;
        return iHashCode + (interfaceC0716s == null ? 0 : interfaceC0716s.hashCode());
    }

    @NotNull
    public String toString() {
        return "OnBackPressedCallbackInfo(callback=" + this.callback + ", owner=" + this.owner + ')';
    }

    public /* synthetic */ OnBackPressedCallbackInfo(AbstractC3979m0 abstractC3979m0, InterfaceC0716s interfaceC0716s, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC3979m0, (i10 & 2) != 0 ? null : interfaceC0716s);
    }
}
