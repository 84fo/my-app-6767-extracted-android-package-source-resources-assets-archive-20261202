package androidx.p637lifecycle;

import android.os.Bundle;
import com.github.luben.zstd.BuildConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3924j;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3937p0;
import p095e5.C4066c;
import p095e5.C4069f;
import p209j4.C6729b;
import p209j4.C6730c;
import p638kotlin.Metadata;
import p638kotlin.collections.C7225r0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.l0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0002\u001a&B\u001f\b\u0017\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0017¢\u0006\u0004\b\u0005\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001a\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\f\u001a\u00020\u0003H\u0087\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ(\u0010\u001e\u001a\u00020\u001d\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\f\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00018\u0000H\u0087\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ3\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010!\u001a\u00020 2\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\"\u0010#R$\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010*¨\u0006,"}, m29992d2 = {"Landroidx/lifecycle/l0;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "initialState", "<init>", "(Ljava/util/Map;)V", "()V", "Le5/f$b;", "h", "()Le5/f$b;", "T", "key", "initialValue", "Landroidx/lifecycle/d0;", "c", "(Ljava/lang/String;Ljava/lang/Object;)Landroidx/lifecycle/d0;", "Ldv/p0;", "f", "(Ljava/lang/String;Ljava/lang/Object;)Ldv/p0;", "Ldv/c0;", "e", "(Ljava/lang/String;Ljava/lang/Object;)Ldv/c0;", BuildConfig.FLAVOR, "g", "()Ljava/util/Set;", "b", "(Ljava/lang/String;)Ljava/lang/Object;", "value", BuildConfig.FLAVOR, "i", "(Ljava/lang/String;Ljava/lang/Object;)V", BuildConfig.FLAVOR, "hasInitialValue", "d", "(Ljava/lang/String;ZLjava/lang/Object;)Landroidx/lifecycle/d0;", BuildConfig.FLAVOR, "Landroidx/lifecycle/l0$b;", "a", "Ljava/util/Map;", "liveDatas", "Lj4/b;", "Lj4/b;", "impl", "lifecycle-viewmodel-savedstate"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C0703l0 {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<String, b<?>> liveDatas;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public C6729b impl;

    /* JADX INFO: renamed from: androidx.lifecycle.l0$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\t\u001a\u00020\b2\u000e\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00052\u000e\u0010\u0007\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Landroidx/lifecycle/l0$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "restoredState", "defaultState", "Landroidx/lifecycle/l0;", "a", "(Landroid/os/Bundle;Landroid/os/Bundle;)Landroidx/lifecycle/l0;", "value", BuildConfig.FLAVOR, "b", "(Ljava/lang/Object;)Z", "lifecycle-viewmodel-savedstate"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C0703l0 m3698a(@Nullable Bundle restoredState, @Nullable Bundle defaultState) {
            if (restoredState == null) {
                restoredState = defaultState;
            }
            if (restoredState == null) {
                return new C0703l0();
            }
            ClassLoader classLoader = C0703l0.class.getClassLoader();
            Intrinsics.checkNotNull(classLoader);
            restoredState.setClassLoader(classLoader);
            return new C0703l0(C4066c.m20395g(C4066c.m20389a(restoredState)));
        }

        /* JADX INFO: renamed from: b */
        public final boolean m3699b(@Nullable Object value) {
            return C6730c.m28575a(value);
        }

        public Companion() {
        }
    }

    public C0703l0(@NotNull Map<String, ? extends Object> initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.liveDatas = new LinkedHashMap();
        this.impl = new C6729b(initialState);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final <T> T m3690b(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) this.impl.m28566b(key);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final <T> C0685d0<T> m3691c(@NotNull String key, T initialValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return m3692d(key, true, initialValue);
    }

    /* JADX INFO: renamed from: d */
    public final <T> C0685d0<T> m3692d(String key, boolean hasInitialValue, T initialValue) {
        b<?> bVar;
        if (this.impl.m28567c().containsKey(key)) {
            throw new IllegalArgumentException(C0711p0.m3713b(key).toString());
        }
        Map<String, b<?>> map = this.liveDatas;
        b<?> bVar2 = map.get(key);
        if (bVar2 == null) {
            if (this.impl.m28569e().containsKey(key)) {
                bVar = new b<>(this, key, this.impl.m28569e().get(key));
            } else if (hasInitialValue) {
                this.impl.m28569e().put(key, initialValue);
                bVar = new b<>(this, key, initialValue);
            } else {
                bVar = new b<>(this, key);
            }
            bVar2 = bVar;
            map.put(key, bVar2);
        }
        return bVar2;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final <T> InterfaceC3911c0<T> m3693e(@NotNull String key, T initialValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.liveDatas.containsKey(key)) {
            throw new IllegalArgumentException(C0711p0.m3713b(key).toString());
        }
        return this.impl.m28568d(key, initialValue);
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final <T> InterfaceC3937p0<T> m3694f(@NotNull String key, T initialValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.impl.m28567c().containsKey(key) ? C3924j.m20000a(this.impl.m28568d(key, initialValue)) : this.impl.m28571g(key, initialValue);
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final Set<String> m3695g() {
        return C7225r0.m30236i(this.impl.m28572h(), this.liveDatas.keySet());
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final C4069f.b m3696h() {
        return this.impl.getSavedStateProvider();
    }

    /* JADX INFO: renamed from: i */
    public final <T> void m3697i(@NotNull String key, @Nullable T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (INSTANCE.m3699b(value)) {
            b<?> bVar = this.liveDatas.get(key);
            b<?> bVar2 = bVar instanceof C0685d0 ? bVar : null;
            if (bVar2 != null) {
                bVar2.mo3601o(value);
            }
            this.impl.m28574k(key, value);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Can't put value with type ");
        Intrinsics.checkNotNull(value);
        sb2.append(value.getClass());
        sb2.append(" into saved state");
        throw new IllegalArgumentException(sb2.toString().toString());
    }

    /* JADX INFO: renamed from: androidx.lifecycle.l0$b */
    @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B#\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Landroidx/lifecycle/l0$b;", "T", "Landroidx/lifecycle/d0;", "Landroidx/lifecycle/l0;", "handle", BuildConfig.FLAVOR, "key", "value", "<init>", "(Landroidx/lifecycle/l0;Ljava/lang/String;Ljava/lang/Object;)V", "(Landroidx/lifecycle/l0;Ljava/lang/String;)V", BuildConfig.FLAVOR, "o", "(Ljava/lang/Object;)V", "l", "Ljava/lang/String;", "m", "Landroidx/lifecycle/l0;", "lifecycle-viewmodel-savedstate"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class b<T> extends C0685d0<T> {

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @NotNull
        public String key;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        @Nullable
        public C0703l0 handle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@Nullable C0703l0 c0703l0, @NotNull String key, T t8) {
            super(t8);
            Intrinsics.checkNotNullParameter(key, "key");
            this.key = key;
            this.handle = c0703l0;
        }

        @Override // androidx.p637lifecycle.C0685d0, androidx.p637lifecycle.AbstractC0676a0
        /* JADX INFO: renamed from: o */
        public void mo3601o(T value) {
            C6729b c6729b;
            C0703l0 c0703l0 = this.handle;
            if (c0703l0 != null && (c6729b = c0703l0.impl) != null) {
                c6729b.m28574k(this.key, value);
            }
            super.mo3601o(value);
        }

        public b(@Nullable C0703l0 c0703l0, @NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.key = key;
            this.handle = c0703l0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0703l0() {
        this.liveDatas = new LinkedHashMap();
        this.impl = new C6729b(null, 1, 0 == true ? 1 : 0);
    }
}
