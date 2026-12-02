package p148g4;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import com.github.luben.zstd.BuildConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p121f4.AbstractC4908k0;
import p121f4.ComponentCallbacksC4919q;
import p638kotlin.Metadata;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.C7223q0;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g4.c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001:\u00033\u001a'B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0018\u0010\u000eJ\u0019\u0010\u001a\u001a\u00020\u00192\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010%\u001a\u00020$2\u0006\u0010 \u001a\u00020\u00192\u000e\u0010\"\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040!2\u000e\u0010#\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001c0!H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,R\"\u00102\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00064"}, m29992d2 = {"Lg4/c;", BuildConfig.FLAVOR, "<init>", "()V", "Lf4/q;", "fragment", BuildConfig.FLAVOR, "previousFragmentId", BuildConfig.FLAVOR, "f", "(Lf4/q;Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "container", "g", "(Lf4/q;Landroid/view/ViewGroup;)V", "expectedParentFragment", BuildConfig.FLAVOR, "containerId", "l", "(Lf4/q;Lf4/q;I)V", "j", "(Lf4/q;)V", "h", "i", "k", "Lg4/c$c;", "b", "(Lf4/q;)Lg4/c$c;", "Lg4/j;", "violation", "e", "(Lg4/j;)V", "policy", "Ljava/lang/Class;", "fragmentClass", "violationClass", BuildConfig.FLAVOR, "n", "(Lg4/c$c;Ljava/lang/Class;Ljava/lang/Class;)Z", "c", "(Lg4/c$c;Lg4/j;)V", "Ljava/lang/Runnable;", "runnable", "m", "(Lf4/q;Ljava/lang/Runnable;)V", "Lg4/c$c;", "getDefaultPolicy", "()Lg4/c$c;", "setDefaultPolicy", "(Lg4/c$c;)V", "defaultPolicy", "a", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C5628c {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C5628c f22374a = new C5628c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static c defaultPolicy = c.f22387d;

    /* JADX INFO: renamed from: g4.c$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m29992d2 = {"Lg4/c$a;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "e", "f", "g", "h", "i", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public enum a {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_WRONG_NESTED_HIERARCHY,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    /* JADX INFO: renamed from: g4.c$b */
    @Metadata(m29991d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, m29992d2 = {"Lg4/c$b;", BuildConfig.FLAVOR, "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public interface b {
    }

    /* JADX INFO: renamed from: g4.c$c */
    @Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u00142\u00020\u0001:\u0001\u000fBC\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012 \u0010\f\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n0\t0\u0007¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R4\u0010\u0016\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n0\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, m29992d2 = {"Lg4/c$c;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lg4/c$a;", "flags", "Lg4/c$b;", "listener", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Ljava/lang/Class;", "Lg4/j;", "allowedViolations", "<init>", "(Ljava/util/Set;Lg4/c$b;Ljava/util/Map;)V", "a", "Ljava/util/Set;", "()Ljava/util/Set;", "b", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "mAllowedViolations", "Lg4/c$b;", "()Lg4/c$b;", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: d */
        @NotNull
        public static final c f22387d = new c(C7223q0.m30231d(), null, C7211k0.m30117j());

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Set<a> flags;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Map<String, Set<Class<? extends AbstractC5635j>>> mAllowedViolations;

        /* JADX WARN: Multi-variable type inference failed */
        public c(@NotNull Set<? extends a> flags, @Nullable b bVar, @NotNull Map<String, ? extends Set<Class<? extends AbstractC5635j>>> allowedViolations) {
            Intrinsics.checkNotNullParameter(flags, "flags");
            Intrinsics.checkNotNullParameter(allowedViolations, "allowedViolations");
            this.flags = flags;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ? extends Set<Class<? extends AbstractC5635j>>> entry : allowedViolations.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            this.mAllowedViolations = linkedHashMap;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Set<a> m25519a() {
            return this.flags;
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final b m25520b() {
            return null;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final Map<String, Set<Class<? extends AbstractC5635j>>> m25521c() {
            return this.mAllowedViolations;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m25505d(String str, AbstractC5635j violation) {
        Intrinsics.checkNotNullParameter(violation, "$violation");
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, violation);
        throw violation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static final void m25506f(@NotNull ComponentCallbacksC4919q fragment, @NotNull String previousFragmentId) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(previousFragmentId, "previousFragmentId");
        C5626a c5626a = new C5626a(fragment, previousFragmentId);
        C5628c c5628c = f22374a;
        c5628c.m25515e(c5626a);
        c cVarM25513b = c5628c.m25513b(fragment);
        if (cVarM25513b.m25519a().contains(a.DETECT_FRAGMENT_REUSE) && c5628c.m25517n(cVarM25513b, fragment.getClass(), c5626a.getClass())) {
            c5628c.m25514c(cVarM25513b, c5626a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static final void m25507g(@NotNull ComponentCallbacksC4919q fragment, @Nullable ViewGroup container) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C5629d c5629d = new C5629d(fragment, container);
        C5628c c5628c = f22374a;
        c5628c.m25515e(c5629d);
        c cVarM25513b = c5628c.m25513b(fragment);
        if (cVarM25513b.m25519a().contains(a.DETECT_FRAGMENT_TAG_USAGE) && c5628c.m25517n(cVarM25513b, fragment.getClass(), c5629d.getClass())) {
            c5628c.m25514c(cVarM25513b, c5629d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static final void m25508h(@NotNull ComponentCallbacksC4919q fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C5630e c5630e = new C5630e(fragment);
        C5628c c5628c = f22374a;
        c5628c.m25515e(c5630e);
        c cVarM25513b = c5628c.m25513b(fragment);
        if (cVarM25513b.m25519a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && c5628c.m25517n(cVarM25513b, fragment.getClass(), c5630e.getClass())) {
            c5628c.m25514c(cVarM25513b, c5630e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public static final void m25509i(@NotNull ComponentCallbacksC4919q fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C5631f c5631f = new C5631f(fragment);
        C5628c c5628c = f22374a;
        c5628c.m25515e(c5631f);
        c cVarM25513b = c5628c.m25513b(fragment);
        if (cVarM25513b.m25519a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && c5628c.m25517n(cVarM25513b, fragment.getClass(), c5631f.getClass())) {
            c5628c.m25514c(cVarM25513b, c5631f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public static final void m25510j(@NotNull ComponentCallbacksC4919q fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C5633h c5633h = new C5633h(fragment);
        C5628c c5628c = f22374a;
        c5628c.m25515e(c5633h);
        c cVarM25513b = c5628c.m25513b(fragment);
        if (cVarM25513b.m25519a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && c5628c.m25517n(cVarM25513b, fragment.getClass(), c5633h.getClass())) {
            c5628c.m25514c(cVarM25513b, c5633h);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public static final void m25511k(@NotNull ComponentCallbacksC4919q fragment, @NotNull ViewGroup container) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(container, "container");
        C5636k c5636k = new C5636k(fragment, container);
        C5628c c5628c = f22374a;
        c5628c.m25515e(c5636k);
        c cVarM25513b = c5628c.m25513b(fragment);
        if (cVarM25513b.m25519a().contains(a.DETECT_WRONG_FRAGMENT_CONTAINER) && c5628c.m25517n(cVarM25513b, fragment.getClass(), c5636k.getClass())) {
            c5628c.m25514c(cVarM25513b, c5636k);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public static final void m25512l(@NotNull ComponentCallbacksC4919q fragment, @NotNull ComponentCallbacksC4919q expectedParentFragment, int containerId) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(expectedParentFragment, "expectedParentFragment");
        C5637l c5637l = new C5637l(fragment, expectedParentFragment, containerId);
        C5628c c5628c = f22374a;
        c5628c.m25515e(c5637l);
        c cVarM25513b = c5628c.m25513b(fragment);
        if (cVarM25513b.m25519a().contains(a.DETECT_WRONG_NESTED_HIERARCHY) && c5628c.m25517n(cVarM25513b, fragment.getClass(), c5637l.getClass())) {
            c5628c.m25514c(cVarM25513b, c5637l);
        }
    }

    /* JADX INFO: renamed from: b */
    public final c m25513b(ComponentCallbacksC4919q fragment) {
        while (fragment != null) {
            if (fragment.m23517p0()) {
                AbstractC4908k0 abstractC4908k0M23455L = fragment.m23455L();
                Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23455L, "declaringFragment.parentFragmentManager");
                if (abstractC4908k0M23455L.m23274G0() != null) {
                    c cVarM23274G0 = abstractC4908k0M23455L.m23274G0();
                    Intrinsics.checkNotNull(cVarM23274G0);
                    return cVarM23274G0;
                }
            }
            fragment = fragment.m23452J();
        }
        return defaultPolicy;
    }

    /* JADX INFO: renamed from: c */
    public final void m25514c(c policy, final AbstractC5635j violation) {
        ComponentCallbacksC4919q componentCallbacksC4919qM25522a = violation.getFragment();
        final String name = componentCallbacksC4919qM25522a.getClass().getName();
        if (policy.m25519a().contains(a.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in " + name, violation);
        }
        policy.m25520b();
        if (policy.m25519a().contains(a.PENALTY_DEATH)) {
            m25516m(componentCallbacksC4919qM25522a, new Runnable() { // from class: g4.b
                @Override // java.lang.Runnable
                public final void run() {
                    C5628c.m25505d(name, violation);
                }
            });
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m25515e(AbstractC5635j violation) {
        if (AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "StrictMode violation in " + violation.getFragment().getClass().getName(), violation);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m25516m(ComponentCallbacksC4919q fragment, Runnable runnable) {
        if (!fragment.m23517p0()) {
            runnable.run();
            return;
        }
        Handler handler = fragment.m23455L().m23261A0().getHandler();
        if (Intrinsics.m30301c(handler.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m25517n(c policy, Class<? extends ComponentCallbacksC4919q> fragmentClass, Class<? extends AbstractC5635j> violationClass) {
        Set<Class<? extends AbstractC5635j>> set = policy.m25521c().get(fragmentClass.getName());
        if (set == null) {
            return true;
        }
        if (Intrinsics.m30301c(violationClass.getSuperclass(), AbstractC5635j.class) || !CollectionsKt.m30026W(set, violationClass.getSuperclass())) {
            return !set.contains(violationClass);
        }
        return false;
    }
}
