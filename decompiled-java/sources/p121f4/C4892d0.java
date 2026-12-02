package p121f4;

import android.os.Bundle;
import android.view.View;
import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f4.d0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ'\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0011J'\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0011J/\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\fJ\u001d\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\fJ\u001d\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0007\u0010\fJ\u001d\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\fJ%\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u0011J\u001d\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\fJ\u001d\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\fJ\u001d\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010#¨\u0006%"}, m29992d2 = {"Lf4/d0;", BuildConfig.FLAVOR, "Lf4/k0;", "fragmentManager", "<init>", "(Lf4/k0;)V", "Lf4/q;", "f", BuildConfig.FLAVOR, "onlyRecursive", BuildConfig.FLAVOR, "g", "(Lf4/q;Z)V", "b", "Landroid/os/Bundle;", "savedInstanceState", "h", "(Lf4/q;Landroid/os/Bundle;Z)V", "c", "a", "Landroid/view/View;", "v", "m", "(Lf4/q;Landroid/view/View;Landroid/os/Bundle;Z)V", "k", "i", "l", "outState", "j", "n", "d", "e", "Lf4/k0;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lf4/d0$a;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "lifecycleCallbacks", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C4892d0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4908k0 fragmentManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<a> lifecycleCallbacks;

    /* JADX INFO: renamed from: f4.d0$a */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m29992d2 = {"Lf4/d0$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "a", "Z", "b", "()Z", "recursive", "Lf4/k0$l;", "callback", "Lf4/k0$l;", "()Lf4/k0$l;", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean recursive;

        @NotNull
        /* JADX INFO: renamed from: a */
        public final AbstractC4908k0.l m23187a() {
            return null;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getRecursive() {
            return this.recursive;
        }
    }

    public C4892d0(@NotNull AbstractC4908k0 fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.fragmentManager = fragmentManager;
        this.lifecycleCallbacks = new CopyOnWriteArrayList<>();
    }

    /* JADX INFO: renamed from: a */
    public final void m23173a(@NotNull ComponentCallbacksC4919q f10, @Nullable Bundle savedInstanceState, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f10, "f");
        ComponentCallbacksC4919q componentCallbacksC4919qM23268D0 = this.fragmentManager.m23268D0();
        if (componentCallbacksC4919qM23268D0 != null) {
            AbstractC4908k0 abstractC4908k0M23455L = componentCallbacksC4919qM23268D0.m23455L();
            Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23455L, "parent.getParentFragmentManager()");
            abstractC4908k0M23455L.m23266C0().m23173a(f10, savedInstanceState, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.m23187a();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m23174b(@NotNull ComponentCallbacksC4919q f10, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f10, "f");
        this.fragmentManager.m23261A0().getContext();
        ComponentCallbacksC4919q componentCallbacksC4919qM23268D0 = this.fragmentManager.m23268D0();
        if (componentCallbacksC4919qM23268D0 != null) {
            AbstractC4908k0 abstractC4908k0M23455L = componentCallbacksC4919qM23268D0.m23455L();
            Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23455L, "parent.getParentFragmentManager()");
            abstractC4908k0M23455L.m23266C0().m23174b(f10, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.m23187a();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m23175c(@NotNull ComponentCallbacksC4919q f10, @Nullable Bundle savedInstanceState, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f10, "f");
        ComponentCallbacksC4919q componentCallbacksC4919qM23268D0 = this.fragmentManager.m23268D0();
        if (componentCallbacksC4919qM23268D0 != null) {
            AbstractC4908k0 abstractC4908k0M23455L = componentCallbacksC4919qM23268D0.m23455L();
            Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23455L, "parent.getParentFragmentManager()");
            abstractC4908k0M23455L.m23266C0().m23175c(f10, savedInstanceState, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.m23187a();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m23176d(@NotNull ComponentCallbacksC4919q f10, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f10, "f");
        ComponentCallbacksC4919q componentCallbacksC4919qM23268D0 = this.fragmentManager.m23268D0();
        if (componentCallbacksC4919qM23268D0 != null) {
            AbstractC4908k0 abstractC4908k0M23455L = componentCallbacksC4919qM23268D0.m23455L();
            Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23455L, "parent.getParentFragmentManager()");
            abstractC4908k0M23455L.m23266C0().m23176d(f10, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.m23187a();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m23177e(@NotNull ComponentCallbacksC4919q f10, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f10, "f");
        ComponentCallbacksC4919q componentCallbacksC4919qM23268D0 = this.fragmentManager.m23268D0();
        if (componentCallbacksC4919qM23268D0 != null) {
            AbstractC4908k0 abstractC4908k0M23455L = componentCallbacksC4919qM23268D0.m23455L();
            Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23455L, "parent.getParentFragmentManager()");
            abstractC4908k0M23455L.m23266C0().m23177e(f10, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.m23187a();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m23178f(@NotNull ComponentCallbacksC4919q f10, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f10, "f");
        ComponentCallbacksC4919q componentCallbacksC4919qM23268D0 = this.fragmentManager.m23268D0();
        if (componentCallbacksC4919qM23268D0 != null) {
            AbstractC4908k0 abstractC4908k0M23455L = componentCallbacksC4919qM23268D0.m23455L();
            Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23455L, "parent.getParentFragmentManager()");
            abstractC4908k0M23455L.m23266C0().m23178f(f10, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.m23187a();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m23179g(@NotNull ComponentCallbacksC4919q f10, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f10, "f");
        this.fragmentManager.m23261A0().getContext();
        ComponentCallbacksC4919q componentCallbacksC4919qM23268D0 = this.fragmentManager.m23268D0();
        if (componentCallbacksC4919qM23268D0 != null) {
            AbstractC4908k0 abstractC4908k0M23455L = componentCallbacksC4919qM23268D0.m23455L();
            Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23455L, "parent.getParentFragmentManager()");
            abstractC4908k0M23455L.m23266C0().m23179g(f10, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.m23187a();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m23180h(@NotNull ComponentCallbacksC4919q f10, @Nullable Bundle savedInstanceState, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f10, "f");
        ComponentCallbacksC4919q componentCallbacksC4919qM23268D0 = this.fragmentManager.m23268D0();
        if (componentCallbacksC4919qM23268D0 != null) {
            AbstractC4908k0 abstractC4908k0M23455L = componentCallbacksC4919qM23268D0.m23455L();
            Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23455L, "parent.getParentFragmentManager()");
            abstractC4908k0M23455L.m23266C0().m23180h(f10, savedInstanceState, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.m23187a();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m23181i(@NotNull ComponentCallbacksC4919q f10, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f10, "f");
        ComponentCallbacksC4919q componentCallbacksC4919qM23268D0 = this.fragmentManager.m23268D0();
        if (componentCallbacksC4919qM23268D0 != null) {
            AbstractC4908k0 abstractC4908k0M23455L = componentCallbacksC4919qM23268D0.m23455L();
            Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23455L, "parent.getParentFragmentManager()");
            abstractC4908k0M23455L.m23266C0().m23181i(f10, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.m23187a();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m23182j(@NotNull ComponentCallbacksC4919q f10, @NotNull Bundle outState, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f10, "f");
        Intrinsics.checkNotNullParameter(outState, "outState");
        ComponentCallbacksC4919q componentCallbacksC4919qM23268D0 = this.fragmentManager.m23268D0();
        if (componentCallbacksC4919qM23268D0 != null) {
            AbstractC4908k0 abstractC4908k0M23455L = componentCallbacksC4919qM23268D0.m23455L();
            Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23455L, "parent.getParentFragmentManager()");
            abstractC4908k0M23455L.m23266C0().m23182j(f10, outState, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.m23187a();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m23183k(@NotNull ComponentCallbacksC4919q f10, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f10, "f");
        ComponentCallbacksC4919q componentCallbacksC4919qM23268D0 = this.fragmentManager.m23268D0();
        if (componentCallbacksC4919qM23268D0 != null) {
            AbstractC4908k0 abstractC4908k0M23455L = componentCallbacksC4919qM23268D0.m23455L();
            Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23455L, "parent.getParentFragmentManager()");
            abstractC4908k0M23455L.m23266C0().m23183k(f10, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.m23187a();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m23184l(@NotNull ComponentCallbacksC4919q f10, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f10, "f");
        ComponentCallbacksC4919q componentCallbacksC4919qM23268D0 = this.fragmentManager.m23268D0();
        if (componentCallbacksC4919qM23268D0 != null) {
            AbstractC4908k0 abstractC4908k0M23455L = componentCallbacksC4919qM23268D0.m23455L();
            Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23455L, "parent.getParentFragmentManager()");
            abstractC4908k0M23455L.m23266C0().m23184l(f10, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.m23187a();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m23185m(@NotNull ComponentCallbacksC4919q f10, @NotNull View v8, @Nullable Bundle savedInstanceState, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f10, "f");
        Intrinsics.checkNotNullParameter(v8, "v");
        ComponentCallbacksC4919q componentCallbacksC4919qM23268D0 = this.fragmentManager.m23268D0();
        if (componentCallbacksC4919qM23268D0 != null) {
            AbstractC4908k0 abstractC4908k0M23455L = componentCallbacksC4919qM23268D0.m23455L();
            Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23455L, "parent.getParentFragmentManager()");
            abstractC4908k0M23455L.m23266C0().m23185m(f10, v8, savedInstanceState, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.m23187a();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m23186n(@NotNull ComponentCallbacksC4919q f10, boolean onlyRecursive) {
        Intrinsics.checkNotNullParameter(f10, "f");
        ComponentCallbacksC4919q componentCallbacksC4919qM23268D0 = this.fragmentManager.m23268D0();
        if (componentCallbacksC4919qM23268D0 != null) {
            AbstractC4908k0 abstractC4908k0M23455L = componentCallbacksC4919qM23268D0.m23455L();
            Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23455L, "parent.getParentFragmentManager()");
            abstractC4908k0M23455L.m23266C0().m23186n(f10, true);
        }
        for (a aVar : this.lifecycleCallbacks) {
            if (!onlyRecursive || aVar.getRecursive()) {
                aVar.m23187a();
                throw null;
            }
        }
    }
}
