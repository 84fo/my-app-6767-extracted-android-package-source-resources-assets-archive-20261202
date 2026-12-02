package androidx.p637lifecycle;

import android.os.Bundle;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p095e5.C4069f;
import p095e5.InterfaceC4072i;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.k */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m29992d2 = {"Landroidx/lifecycle/k;", BuildConfig.FLAVOR, "<init>", "()V", "Le5/f;", "registry", "Landroidx/lifecycle/l;", "lifecycle", BuildConfig.FLAVOR, "key", "Landroid/os/Bundle;", "defaultArgs", "Landroidx/lifecycle/n0;", "b", "(Le5/f;Landroidx/lifecycle/l;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/n0;", "Landroidx/lifecycle/x0;", "viewModel", BuildConfig.FLAVOR, "a", "(Landroidx/lifecycle/x0;Le5/f;Landroidx/lifecycle/l;)V", "c", "(Le5/f;Landroidx/lifecycle/l;)V", "lifecycle-viewmodel-savedstate"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C0700k {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C0700k f3030a = new C0700k();

    /* JADX INFO: renamed from: androidx.lifecycle.k$a */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Landroidx/lifecycle/k$a;", "Le5/f$a;", "<init>", "()V", "Le5/i;", "owner", BuildConfig.FLAVOR, "a", "(Le5/i;)V", "lifecycle-viewmodel-savedstate"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class a implements C4069f.a {
        @Override // p095e5.C4069f.a
        /* JADX INFO: renamed from: a */
        public void mo3668a(@NotNull InterfaceC4072i owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            if (!(owner instanceof InterfaceC0683c1)) {
                throw new IllegalStateException(("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: " + owner).toString());
            }
            C0680b1 c0680b1Mo3632w = ((InterfaceC0683c1) owner).mo3632w();
            C4069f c4069fMo20176A = owner.mo20176A();
            Iterator<String> it = c0680b1Mo3632w.m3628c().iterator();
            while (it.hasNext()) {
                AbstractC0727x0 abstractC0727x0M3627b = c0680b1Mo3632w.m3627b(it.next());
                if (abstractC0727x0M3627b != null) {
                    C0700k.m3665a(abstractC0727x0M3627b, c4069fMo20176A, owner.mo3649a());
                }
            }
            if (c0680b1Mo3632w.m3628c().isEmpty()) {
                return;
            }
            c4069fMo20176A.m20401d(a.class);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.k$b */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"androidx/lifecycle/k$b", "Landroidx/lifecycle/p;", "Landroidx/lifecycle/s;", Payload.SOURCE, "Landroidx/lifecycle/l$a;", "event", BuildConfig.FLAVOR, "g", "(Landroidx/lifecycle/s;Landroidx/lifecycle/l$a;)V", "lifecycle-viewmodel-savedstate"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class b implements InterfaceC0710p {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC0702l f3031a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C4069f f3032b;

        public b(AbstractC0702l abstractC0702l, C4069f c4069f) {
            this.f3031a = abstractC0702l;
            this.f3032b = c4069f;
        }

        @Override // androidx.p637lifecycle.InterfaceC0710p
        /* JADX INFO: renamed from: g */
        public void mo3605g(InterfaceC0716s source, AbstractC0702l.a event) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event == AbstractC0702l.a.ON_START) {
                this.f3031a.mo3681d(this);
                this.f3032b.m20401d(a.class);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m3665a(@NotNull AbstractC0727x0 viewModel, @NotNull C4069f registry, @NotNull AbstractC0702l lifecycle) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        C0707n0 c0707n0 = (C0707n0) viewModel.m3754c("androidx.lifecycle.savedstate.vm.tag");
        if (c0707n0 == null || c0707n0.getIsAttached()) {
            return;
        }
        c0707n0.m3703a(registry, lifecycle);
        f3030a.m3667c(registry, lifecycle);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final C0707n0 m3666b(@NotNull C4069f registry, @NotNull AbstractC0702l lifecycle, @Nullable String key, @Nullable Bundle defaultArgs) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNull(key);
        C0707n0 c0707n0 = new C0707n0(key, C0703l0.INSTANCE.m3698a(registry.m20398a(key), defaultArgs));
        c0707n0.m3703a(registry, lifecycle);
        f3030a.m3667c(registry, lifecycle);
        return c0707n0;
    }

    /* JADX INFO: renamed from: c */
    public final void m3667c(C4069f registry, AbstractC0702l lifecycle) {
        AbstractC0702l.b state = lifecycle.getState();
        if (state == AbstractC0702l.b.INITIALIZED || state.m3688b(AbstractC0702l.b.STARTED)) {
            registry.m20401d(a.class);
        } else {
            lifecycle.mo3678a(new b(lifecycle, registry));
        }
    }
}
