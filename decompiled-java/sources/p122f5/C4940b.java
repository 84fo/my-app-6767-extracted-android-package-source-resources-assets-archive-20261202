package p122f5;

import android.os.Bundle;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0710p;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p095e5.C4066c;
import p095e5.C4069f;
import p095e5.C4073j;
import p095e5.InterfaceC4072i;
import p467u2.C11581d;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7211k0;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f5.b */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00052\u000e\u0010\u0019\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u00020\u00052\n\u0010\u001c\u001a\u00060\u000bj\u0002`\fH\u0001¢\u0006\u0004\b\u001d\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010%R \u0010)\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001e\u0010/\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010.R$\u00102\u001a\u00020*2\u0006\u00100\u001a\u00020*8G@BX\u0086\u000e¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u00103R\"\u00106\u001a\u00020*8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010,\u001a\u0004\b+\u00103\"\u0004\b4\u00105¨\u00067"}, m29992d2 = {"Lf5/b;", BuildConfig.FLAVOR, "Le5/i;", "owner", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onAttach", "<init>", "(Le5/i;Lkotlin/jvm/functions/Function0;)V", BuildConfig.FLAVOR, "key", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "c", "(Ljava/lang/String;)Landroid/os/Bundle;", "Le5/f$b;", "provider", "j", "(Ljava/lang/String;Le5/f$b;)V", "d", "(Ljava/lang/String;)Le5/f$b;", "k", "(Ljava/lang/String;)V", "f", "()V", "savedState", "h", "(Landroid/os/Bundle;)V", "outBundle", "i", "a", "Le5/i;", "b", "Lkotlin/jvm/functions/Function0;", "getOnAttach$savedstate", "()Lkotlin/jvm/functions/Function0;", "Lf5/c;", "Lf5/c;", "lock", BuildConfig.FLAVOR, "Ljava/util/Map;", "keyToProviders", BuildConfig.FLAVOR, "e", "Z", "attached", "Landroid/os/Bundle;", "restoredState", "value", "g", "isRestored", "()Z", "setAllowingSavingState$savedstate", "(Z)V", "isAllowingSavingState", "savedstate"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C4940b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4072i owner;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onAttach;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C4941c lock;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<String, C4069f.b> keyToProviders;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean attached;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Bundle restoredState;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isRestored;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean isAllowingSavingState;

    public C4940b(@NotNull InterfaceC4072i owner, @NotNull Function0<Unit> onAttach) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(onAttach, "onAttach");
        this.owner = owner;
        this.onAttach = onAttach;
        this.lock = new C4941c();
        this.keyToProviders = new LinkedHashMap();
        this.isAllowingSavingState = true;
    }

    /* JADX INFO: renamed from: g */
    public static final void m23696g(C4940b c4940b, InterfaceC0716s interfaceC0716s, AbstractC0702l.a event) {
        Intrinsics.checkNotNullParameter(interfaceC0716s, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == AbstractC0702l.a.ON_START) {
            c4940b.isAllowingSavingState = true;
        } else if (event == AbstractC0702l.a.ON_STOP) {
            c4940b.isAllowingSavingState = false;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final Bundle m23697c(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.isRestored) {
            throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle bundle = this.restoredState;
        if (bundle == null) {
            return null;
        }
        Bundle bundleM20389a = C4066c.m20389a(bundle);
        Bundle bundleM20391c = C4066c.m20390b(bundleM20389a, key) ? C4066c.m20391c(bundleM20389a, key) : null;
        C4073j.m20415e(C4073j.m20411a(bundle), key);
        if (C4066c.m20394f(C4066c.m20389a(bundle))) {
            this.restoredState = null;
        }
        return bundleM20391c;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final C4069f.b m23698d(@NotNull String key) {
        C4069f.b bVar;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.lock) {
            Iterator it = this.keyToProviders.entrySet().iterator();
            do {
                bVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                C4069f.b bVar2 = (C4069f.b) entry.getValue();
                if (Intrinsics.m30301c(str, key)) {
                    bVar = bVar2;
                }
            } while (bVar == null);
        }
        return bVar;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsAllowingSavingState() {
        return this.isAllowingSavingState;
    }

    /* JADX INFO: renamed from: f */
    public final void m23700f() {
        if (this.owner.mo3649a().getState() != AbstractC0702l.b.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        if (this.attached) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        this.onAttach.invoke();
        this.owner.mo3649a().mo3678a(new InterfaceC0710p() { // from class: f5.a
            @Override // androidx.p637lifecycle.InterfaceC0710p
            /* JADX INFO: renamed from: g */
            public final void mo3605g(InterfaceC0716s interfaceC0716s, AbstractC0702l.a aVar) {
                C4940b.m23696g(this.f20103a, interfaceC0716s, aVar);
            }
        });
        this.attached = true;
    }

    /* JADX INFO: renamed from: h */
    public final void m23701h(@Nullable Bundle savedState) {
        if (!this.attached) {
            m23700f();
        }
        if (this.owner.mo3649a().getState().m3688b(AbstractC0702l.b.STARTED)) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + this.owner.mo3649a().getState()).toString());
        }
        if (this.isRestored) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        Bundle bundleM20391c = null;
        if (savedState != null) {
            Bundle bundleM20389a = C4066c.m20389a(savedState);
            if (C4066c.m20390b(bundleM20389a, "androidx.lifecycle.BundlableSavedStateRegistry.key")) {
                bundleM20391c = C4066c.m20391c(bundleM20389a, "androidx.lifecycle.BundlableSavedStateRegistry.key");
            }
        }
        this.restoredState = bundleM20391c;
        this.isRestored = true;
    }

    /* JADX INFO: renamed from: i */
    public final void m23702i(@NotNull Bundle outBundle) {
        Pair[] pairArr;
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        Map mapM30117j = C7211k0.m30117j();
        if (mapM30117j.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapM30117j.size());
            for (Map.Entry entry : mapM30117j.entrySet()) {
                arrayList.add(C13951s.m52708a((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleM44978a = C11581d.m44978a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        Bundle bundleM20411a = C4073j.m20411a(bundleM44978a);
        Bundle bundle = this.restoredState;
        if (bundle != null) {
            C4073j.m20412b(bundleM20411a, bundle);
        }
        synchronized (this.lock) {
            try {
                for (Map.Entry entry2 : this.keyToProviders.entrySet()) {
                    C4073j.m20413c(bundleM20411a, (String) entry2.getKey(), ((C4069f.b) entry2.getValue()).mo3717a());
                }
                Unit unit = Unit.f28062a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (C4066c.m20394f(C4066c.m20389a(bundleM44978a))) {
            return;
        }
        C4073j.m20413c(C4073j.m20411a(outBundle), "androidx.lifecycle.BundlableSavedStateRegistry.key", bundleM44978a);
    }

    /* JADX INFO: renamed from: j */
    public final void m23703j(@NotNull String key, @NotNull C4069f.b provider) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(provider, "provider");
        synchronized (this.lock) {
            if (this.keyToProviders.containsKey(key)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            this.keyToProviders.put(key, provider);
            Unit unit = Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m23704k(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.lock) {
        }
    }
}
