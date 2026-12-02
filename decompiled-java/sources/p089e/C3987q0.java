package p089e;

import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e.q0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a;\u0010\t\u001a\u00020\u0006*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Le/p0;", "Landroidx/lifecycle/s;", "owner", BuildConfig.FLAVOR, "enabled", "Lkotlin/Function1;", "Le/m0;", BuildConfig.FLAVOR, "onBackPressed", "a", "(Le/p0;Landroidx/lifecycle/s;ZLkotlin/jvm/functions/Function1;)Le/m0;", "activity"}, m29993k = 2, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C3987q0 {

    /* JADX INFO: renamed from: e.q0$a */
    @Metadata(m29991d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"e/q0$a", "Le/m0;", BuildConfig.FLAVOR, "handleOnBackPressed", "()V", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class a extends AbstractC3979m0 {

        /* JADX INFO: renamed from: X */
        public final /* synthetic */ Function1<AbstractC3979m0, Unit> f16870X;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z10, Function1<? super AbstractC3979m0, Unit> function1) {
            super(z10);
            this.f16870X = function1;
        }

        @Override // p089e.AbstractC3979m0
        public void handleOnBackPressed() {
            this.f16870X.invoke(this);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final AbstractC3979m0 m20224a(@NotNull C3985p0 c3985p0, @Nullable InterfaceC0716s interfaceC0716s, boolean z10, @NotNull Function1<? super AbstractC3979m0, Unit> onBackPressed) {
        Intrinsics.checkNotNullParameter(c3985p0, "<this>");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        a aVar = new a(z10, onBackPressed);
        if (interfaceC0716s != null) {
            c3985p0.m20216d(interfaceC0716s, aVar);
            return aVar;
        }
        c3985p0.m20217e(aVar);
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ AbstractC3979m0 m20225b(C3985p0 c3985p0, InterfaceC0716s interfaceC0716s, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC0716s = null;
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return m20224a(c3985p0, interfaceC0716s, z10, function1);
    }
}
