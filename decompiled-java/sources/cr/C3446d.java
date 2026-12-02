package cr;

import androidx.p637lifecycle.AbstractC0675a;
import androidx.p637lifecycle.AbstractC0727x0;
import androidx.p637lifecycle.C0703l0;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p095e5.InterfaceC4072i;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cr.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0010\u001a\u00028\u0001\"\b\b\u0001\u0010\u0002*\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Lcr/d;", "Landroidx/lifecycle/x0;", "T", "Landroidx/lifecycle/a;", "Le5/i;", "savedStateRegistryOwner", "Lkotlin/Function1;", "Landroidx/lifecycle/l0;", "create", "<init>", "(Le5/i;Lkotlin/jvm/functions/Function1;)V", BuildConfig.FLAVOR, "key", "Ljava/lang/Class;", "modelClass", "handle", "f", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/l0;)Landroidx/lifecycle/x0;", "e", "Lkotlin/jvm/functions/Function1;", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3446d<T extends AbstractC0727x0> extends AbstractC0675a {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<C0703l0, T> create;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C3446d(@NotNull InterfaceC4072i savedStateRegistryOwner, @NotNull Function1<? super C0703l0, ? extends T> create) {
        super(savedStateRegistryOwner, null);
        Intrinsics.checkNotNullParameter(savedStateRegistryOwner, "savedStateRegistryOwner");
        Intrinsics.checkNotNullParameter(create, "create");
        this.create = create;
    }

    @Override // androidx.p637lifecycle.AbstractC0675a
    @NotNull
    /* JADX INFO: renamed from: f */
    public <T extends AbstractC0727x0> T mo3587f(@NotNull String key, @NotNull Class<T> modelClass, @NotNull C0703l0 handle) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(handle, "handle");
        T tInvoke = this.create.invoke(handle);
        Intrinsics.m30302d(tInvoke, "null cannot be cast to non-null type T of com.withpersona.sdk2.inquiry.shared.di.Factory.create");
        return tInvoke;
    }
}
