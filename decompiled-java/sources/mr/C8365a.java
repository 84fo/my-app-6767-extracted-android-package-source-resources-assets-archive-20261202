package mr;

import android.view.View;
import androidx.core.view.C0359a;
import androidx.core.view.C0400o0;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p580y2.C13038p;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mr.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"Landroid/view/View;", BuildConfig.FLAVOR, "role", BuildConfig.FLAVOR, "a", "(Landroid/view/View;I)V", "shared_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8365a {

    /* JADX INFO: renamed from: mr.a$a */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"mr/a$a", "Landroidx/core/view/a;", "Landroid/view/View;", "host", "Ly2/p;", "info", BuildConfig.FLAVOR, "g", "(Landroid/view/View;Ly2/p;)V", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a extends C0359a {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ View f31640d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f31641e;

        public a(View view, int i10) {
            this.f31640d = view;
            this.f31641e = i10;
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: g */
        public void mo2041g(View host, C13038p info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.mo2041g(host, info);
            info.m49724E0(this.f31640d.getContext().getString(this.f31641e));
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m34049a(@NotNull View view, int i10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        C0400o0.m2283m0(view, new a(view, i10));
    }
}
