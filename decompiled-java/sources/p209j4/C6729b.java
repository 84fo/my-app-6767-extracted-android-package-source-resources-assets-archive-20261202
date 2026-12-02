package p209j4;

import android.os.Bundle;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3924j;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3922i;
import p087dv.InterfaceC3937p0;
import p095e5.C4069f;
import p095e5.C4073j;
import p467u2.C11581d;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.C7225r0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j4.b */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0013\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\b\u001a\u00020\u0003H\u0087\u0002¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0017\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u00072\u0006\u0010\b\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00018\u0000H\u0087\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\b\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0019\u0010\u0014R%\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR \u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020 0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR(\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001cR+\u0010$\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r0\u001a8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u0017\u0010(\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b\u001d\u0010%\u001a\u0004\b&\u0010'¨\u0006)"}, m29992d2 = {"Lj4/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "initialState", "<init>", "(Ljava/util/Map;)V", "T", "key", "initialValue", "Ldv/p0;", "g", "(Ljava/lang/String;Ljava/lang/Object;)Ldv/p0;", "Ldv/c0;", "d", "(Ljava/lang/String;Ljava/lang/Object;)Ldv/c0;", BuildConfig.FLAVOR, "h", "()Ljava/util/Set;", "b", "(Ljava/lang/String;)Ljava/lang/Object;", "value", BuildConfig.FLAVOR, "k", "(Ljava/lang/String;Ljava/lang/Object;)V", "i", BuildConfig.FLAVOR, "a", "Ljava/util/Map;", "e", "()Ljava/util/Map;", "regular", "Le5/f$b;", "providers", "c", "flows", "mutableFlows", "Le5/f$b;", "f", "()Le5/f$b;", "savedStateProvider", "lifecycle-viewmodel-savedstate"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C6729b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> regular;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<String, C4069f.b> providers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<String, InterfaceC3911c0<Object>> flows;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<String, InterfaceC3911c0<Object>> mutableFlows;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C4069f.b savedStateProvider;

    public C6729b(@NotNull Map<String, ? extends Object> initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.regular = C7211k0.m30132y(initialState);
        this.providers = new LinkedHashMap();
        this.flows = new LinkedHashMap();
        this.mutableFlows = new LinkedHashMap();
        this.savedStateProvider = new C4069f.b() { // from class: j4.a
            @Override // p095e5.C4069f.b
            /* JADX INFO: renamed from: a */
            public final Bundle mo3717a() {
                return C6729b.m28565j(this.f26003a);
            }
        };
    }

    /* JADX INFO: renamed from: j */
    public static final Bundle m28565j(C6729b c6729b) {
        Pair[] pairArr;
        for (Map.Entry entry : C7211k0.m30130w(c6729b.mutableFlows).entrySet()) {
            c6729b.m28574k((String) entry.getKey(), ((InterfaceC3911c0) entry.getValue()).getValue());
        }
        for (Map.Entry entry2 : C7211k0.m30130w(c6729b.providers).entrySet()) {
            c6729b.m28574k((String) entry2.getKey(), ((C4069f.b) entry2.getValue()).mo3717a());
        }
        Map<String, Object> map = c6729b.regular;
        if (map.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, Object> entry3 : map.entrySet()) {
                arrayList.add(C13951s.m52708a(entry3.getKey(), entry3.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleM44978a = C11581d.m44978a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        C4073j.m20411a(bundleM44978a);
        return bundleM44978a;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final <T> T m28566b(@NotNull String key) {
        T t8;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            InterfaceC3911c0<Object> interfaceC3911c0 = this.mutableFlows.get(key);
            if (interfaceC3911c0 != null && (t8 = (T) interfaceC3911c0.getValue()) != null) {
                return t8;
            }
            return (T) this.regular.get(key);
        } catch (ClassCastException unused) {
            m28573i(key);
            return null;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final Map<String, InterfaceC3911c0<Object>> m28567c() {
        return this.mutableFlows;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final <T> InterfaceC3911c0<T> m28568d(@NotNull String key, T initialValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, InterfaceC3911c0<Object>> map = this.mutableFlows;
        InterfaceC3922i interfaceC3922iM20075a = map.get(key);
        if (interfaceC3922iM20075a == null) {
            if (!this.regular.containsKey(key)) {
                this.regular.put(key, initialValue);
            }
            interfaceC3922iM20075a = C3941r0.m20075a(this.regular.get(key));
            map.put(key, (InterfaceC3911c0<Object>) interfaceC3922iM20075a);
        }
        InterfaceC3911c0<T> interfaceC3911c0 = (InterfaceC3911c0) interfaceC3922iM20075a;
        Intrinsics.m30302d(interfaceC3911c0, "null cannot be cast to non-null type kotlinx.coroutines.flow.MutableStateFlow<T of androidx.lifecycle.internal.SavedStateHandleImpl.getMutableStateFlow>");
        return interfaceC3911c0;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final Map<String, Object> m28569e() {
        return this.regular;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final C4069f.b getSavedStateProvider() {
        return this.savedStateProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final <T> InterfaceC3937p0<T> m28571g(@NotNull String key, T initialValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, InterfaceC3911c0<Object>> map = this.flows;
        InterfaceC3911c0<Object> interfaceC3911c0M20075a = map.get(key);
        if (interfaceC3911c0M20075a == null) {
            if (!this.regular.containsKey(key)) {
                this.regular.put(key, initialValue);
            }
            interfaceC3911c0M20075a = C3941r0.m20075a(this.regular.get(key));
            map.put(key, interfaceC3911c0M20075a);
        }
        InterfaceC3937p0<T> interfaceC3937p0M20000a = C3924j.m20000a(interfaceC3911c0M20075a);
        Intrinsics.m30302d(interfaceC3937p0M20000a, "null cannot be cast to non-null type kotlinx.coroutines.flow.StateFlow<T of androidx.lifecycle.internal.SavedStateHandleImpl.getStateFlow>");
        return interfaceC3937p0M20000a;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final Set<String> m28572h() {
        return C7225r0.m30236i(this.regular.keySet(), this.providers.keySet());
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public final <T> T m28573i(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t8 = (T) this.regular.remove(key);
        this.flows.remove(key);
        this.mutableFlows.remove(key);
        return t8;
    }

    /* JADX INFO: renamed from: k */
    public final <T> void m28574k(@NotNull String key, @Nullable T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.regular.put(key, value);
        InterfaceC3911c0<Object> interfaceC3911c0 = this.flows.get(key);
        if (interfaceC3911c0 != null) {
            interfaceC3911c0.setValue(value);
        }
        InterfaceC3911c0<Object> interfaceC3911c1 = this.mutableFlows.get(key);
        if (interfaceC3911c1 != null) {
            interfaceC3911c1.setValue(value);
        }
    }

    public /* synthetic */ C6729b(Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? C7211k0.m30117j() : map);
    }
}
