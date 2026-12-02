package p180hq;

import android.os.Bundle;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p121f4.AbstractC4908k0;
import p121f4.InterfaceC4918p0;
import p137fq.C5382n1;
import p467u2.C11580c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: hq.m */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0013B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m29992d2 = {"Lhq/m;", BuildConfig.FLAVOR, "<init>", "()V", "Lf4/k0;", "fragmentManager", BuildConfig.FLAVOR, "viewId", "Landroidx/lifecycle/s;", "lifecycleOwner", BuildConfig.FLAVOR, "d", "(Lf4/k0;ILandroidx/lifecycle/s;)V", BuildConfig.FLAVOR, "requestId", "Lfq/n1$c;", "props", "c", "(Ljava/lang/String;Lfq/n1$c;)V", "a", "Lf4/k0;", "b", "Ljava/lang/Integer;", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6290m {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public AbstractC4908k0 fragmentManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Integer viewId;

    /* JADX INFO: renamed from: hq.m$b */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"hq/m$b", "Landroidx/lifecycle/f;", "Landroidx/lifecycle/s;", "owner", BuildConfig.FLAVOR, "onDestroy", "(Landroidx/lifecycle/s;)V", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements InterfaceC0690f {
        public b() {
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onCreate(InterfaceC0716s interfaceC0716s) {
            super.onCreate(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onDestroy(InterfaceC0716s owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            super.onDestroy(owner);
            C6290m.this.fragmentManager = null;
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onPause(InterfaceC0716s interfaceC0716s) {
            super.onPause(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onResume(InterfaceC0716s interfaceC0716s) {
            super.onResume(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onStart(InterfaceC0716s interfaceC0716s) {
            super.onStart(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onStop(InterfaceC0716s interfaceC0716s) {
            super.onStop(interfaceC0716s);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m27197e(String requestKey, Bundle result) {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(result, "result");
        C6280c.d dVar = (C6280c.d) C11580c.m44976a(result, "pi2_result", C6280c.d.class);
        if (dVar != null) {
            new C6282e().m27178b(dVar);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m27198c(@NotNull String requestId, @NotNull C5382n1.Props props) {
        Integer num;
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(props, "props");
        AbstractC4908k0 abstractC4908k0 = this.fragmentManager;
        if (abstractC4908k0 == null || (num = this.viewId) == null) {
            return;
        }
        C6280c.INSTANCE.m27161a(abstractC4908k0, num.intValue(), requestId, props);
    }

    /* JADX INFO: renamed from: d */
    public final void m27199d(@NotNull AbstractC4908k0 fragmentManager, int viewId, @NotNull InterfaceC0716s lifecycleOwner) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.fragmentManager = fragmentManager;
        this.viewId = Integer.valueOf(viewId);
        fragmentManager.m23356t1("pi2_permission_request_request", lifecycleOwner, new InterfaceC4918p0() { // from class: hq.l
            @Override // p121f4.InterfaceC4918p0
            /* JADX INFO: renamed from: a */
            public final void mo23384a(String str, Bundle bundle) {
                C6290m.m27197e(str, bundle);
            }
        });
        lifecycleOwner.mo3649a().mo3678a(new b());
    }
}
