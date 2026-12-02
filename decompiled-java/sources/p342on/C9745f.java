package p342on;

import android.os.Bundle;
import android.view.View;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0710p;
import androidx.p637lifecycle.InterfaceC0716s;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p095e5.C4069f;
import p095e5.C4076m;
import p095e5.InterfaceC4072i;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7225r0;
import p638kotlin.collections.C7229u;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: on.f */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000W\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u000b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001-\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0003J\u001d\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\b2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 R$\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001b\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00160!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010#R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00065"}, m29992d2 = {"Lon/f;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "key", "Le5/i;", "parentOwner", BuildConfig.FLAVOR, "f", "(Ljava/lang/String;Le5/i;)V", "g", "Landroid/view/View;", "view", "h", "(Landroid/view/View;Ljava/lang/String;)V", "m", "(Ljava/lang/String;)V", BuildConfig.FLAVOR, "keysToKeep", "j", "(Ljava/util/Collection;)V", "Lon/a;", "child", "n", "(Lon/a;)V", "l", "Landroid/os/Bundle;", "o", "()Landroid/os/Bundle;", "restoredState", "k", "(Landroid/os/Bundle;)V", BuildConfig.FLAVOR, "a", "Ljava/util/Map;", "states", "b", "Le5/i;", "parentRegistryOwner", "c", "Ljava/lang/String;", "parentKey", "d", "children", "on/f$a", "e", "Lon/f$a;", "lifecycleObserver", BuildConfig.FLAVOR, "i", "()Z", "isRestored", "wf1-core-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C9745f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public Map<String, Bundle> states;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public InterfaceC4072i parentRegistryOwner;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public String parentKey;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<String, C9740a> children = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final a lifecycleObserver = new a();

    /* JADX INFO: renamed from: on.f$a */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"on/f$a", "Landroidx/lifecycle/p;", "Landroidx/lifecycle/s;", Payload.SOURCE, "Landroidx/lifecycle/l$a;", "event", BuildConfig.FLAVOR, "g", "(Landroidx/lifecycle/s;Landroidx/lifecycle/l$a;)V", "wf1-core-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class a implements InterfaceC0710p {
        public a() {
        }

        @Override // androidx.p637lifecycle.InterfaceC0710p
        /* JADX INFO: renamed from: g */
        public void mo3605g(@NotNull InterfaceC0716s source, @NotNull AbstractC0702l.a event) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event != AbstractC0702l.a.ON_CREATE) {
                throw new IllegalStateException(Intrinsics.m30310l("Expected to receive ON_CREATE event before anything else, but got ", event).toString());
            }
            if (C9745f.this.m39058i()) {
                throw new IllegalStateException("Expected not to be observing lifecycle after restoration.");
            }
            source.mo3649a().mo3681d(this);
            C9745f c9745f = C9745f.this;
            InterfaceC4072i interfaceC4072i = c9745f.parentRegistryOwner;
            Intrinsics.checkNotNull(interfaceC4072i);
            C4069f c4069fMo20176A = interfaceC4072i.mo20176A();
            String str = C9745f.this.parentKey;
            Intrinsics.checkNotNull(str);
            c9745f.m39060k(c4069fMo20176A.m20398a(str));
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m39055f(@NotNull String key, @NotNull InterfaceC4072i parentOwner) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(parentOwner, "parentOwner");
        m39056g();
        this.parentRegistryOwner = parentOwner;
        this.parentKey = key;
        if (m39058i()) {
            return;
        }
        C4069f c4069fMo20176A = parentOwner.mo20176A();
        Intrinsics.checkNotNullExpressionValue(c4069fMo20176A, "parentOwner.savedStateRegistry");
        AbstractC0702l abstractC0702lMo3649a = parentOwner.mo3649a();
        Intrinsics.checkNotNullExpressionValue(abstractC0702lMo3649a, "parentOwner.lifecycle");
        try {
            c4069fMo20176A.m20400c(key, new C4069f.b() { // from class: on.e
                @Override // p095e5.C4069f.b
                /* JADX INFO: renamed from: a */
                public final Bundle mo3717a() {
                    return this.f36570a.m39064o();
                }
            });
            abstractC0702lMo3649a.mo3678a(this.lifecycleObserver);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("Error registering SavedStateProvider: key \"" + key + "\" is already in use on parent SavedStateRegistryOwner " + parentOwner + ".\nThis is most easily remedied by giving your container Screen rendering a unique Compatible.compatibilityKey, perhaps by wrapping it with Named.", e10);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m39056g() {
        AbstractC0702l abstractC0702lMo3649a;
        C4069f c4069fMo20176A;
        InterfaceC4072i interfaceC4072i = this.parentRegistryOwner;
        if (interfaceC4072i != null && (c4069fMo20176A = interfaceC4072i.mo20176A()) != null) {
            String str = this.parentKey;
            Intrinsics.checkNotNull(str);
            c4069fMo20176A.m20402e(str);
        }
        InterfaceC4072i interfaceC4072i2 = this.parentRegistryOwner;
        if (interfaceC4072i2 != null && (abstractC0702lMo3649a = interfaceC4072i2.mo3649a()) != null) {
            abstractC0702lMo3649a.mo3681d(this.lifecycleObserver);
        }
        this.parentRegistryOwner = null;
        this.parentKey = null;
    }

    /* JADX INFO: renamed from: h */
    public final void m39057h(@NotNull View view, @NotNull String key) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC0716s interfaceC0716sM3641a = androidx.p637lifecycle.View.m3641a(view);
        if (interfaceC0716sM3641a == null) {
            throw new IllegalArgumentException(("Expected " + view + '(' + key + ") to have a ViewTreeLifecycleOwner. Use WorkflowLifecycleOwner to fix that.").toString());
        }
        C9740a c9740a = new C9740a(key, interfaceC0716sM3641a);
        if (this.children.put(key, c9740a) != null) {
            throw new IllegalArgumentException(key + " is already in use, it cannot be used to register " + view);
        }
        InterfaceC4072i interfaceC4072iM20418a = C4076m.m20418a(view);
        if (interfaceC4072iM20418a == null) {
            C4076m.m20419b(view, c9740a);
            m39061l(c9740a);
        } else {
            throw new IllegalArgumentException(view + " already has ViewTreeSavedStateRegistryOwner: " + interfaceC4072iM20418a);
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m39058i() {
        return this.states != null;
    }

    /* JADX INFO: renamed from: j */
    public final void m39059j(@NotNull Collection<String> keysToKeep) {
        Intrinsics.checkNotNullParameter(keysToKeep, "keysToKeep");
        Collection<String> collection = keysToKeep;
        Iterator it = C7225r0.m30235h(this.children.keySet(), collection).iterator();
        while (it.hasNext()) {
            this.children.remove((String) it.next());
        }
        Map<String, Bundle> map = this.states;
        if (map == null) {
            return;
        }
        C7229u.m30247E(map.keySet(), C7225r0.m30235h(map.keySet(), collection));
    }

    /* JADX INFO: renamed from: k */
    public final void m39060k(Bundle restoredState) {
        Set<String> setKeySet;
        if (this.states != null) {
            throw new IllegalStateException("Expected performRestore to be called only once.");
        }
        this.states = new LinkedHashMap();
        if (restoredState != null && (setKeySet = restoredState.keySet()) != null) {
            for (String str : setKeySet) {
                Map<String, Bundle> map = this.states;
                Intrinsics.checkNotNull(map);
                Bundle bundle = restoredState.getBundle(str);
                Intrinsics.checkNotNull(bundle);
                Pair pairM52708a = C13951s.m52708a(str, bundle);
                map.put((String) pairM52708a.m30000c(), (Bundle) pairM52708a.m30001d());
            }
        }
        for (C9740a c9740a : this.children.values()) {
            if (c9740a.mo3649a().getState() == AbstractC0702l.b.INITIALIZED) {
                m39061l(c9740a);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m39061l(C9740a child) {
        Map<String, Bundle> map = this.states;
        if (map == null) {
            return;
        }
        child.getController().m20406d(map.remove(child.getKey()));
    }

    /* JADX INFO: renamed from: m */
    public final void m39062m(@NotNull String key) {
        Unit unit;
        Intrinsics.checkNotNullParameter(key, "key");
        C9740a c9740aRemove = this.children.remove(key);
        if (c9740aRemove == null) {
            unit = null;
        } else {
            m39063n(c9740aRemove);
            unit = Unit.f28062a;
        }
        if (unit == null) {
            throw new IllegalArgumentException(Intrinsics.m30310l("No such child: ", key));
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m39063n(C9740a child) {
        Map<String, Bundle> map = this.states;
        if (map == null) {
            return;
        }
        Bundle bundle = new Bundle();
        child.getController().m20407e(bundle);
        Pair pairM52708a = C13951s.m52708a(child.getKey(), bundle);
        map.put((String) pairM52708a.m30000c(), (Bundle) pairM52708a.m30001d());
    }

    /* JADX INFO: renamed from: o */
    public final Bundle m39064o() {
        Bundle bundle = new Bundle();
        Map<String, Bundle> map = this.states;
        if (map != null) {
            Iterator<T> it = this.children.values().iterator();
            while (it.hasNext()) {
                m39063n((C9740a) it.next());
            }
            for (Map.Entry<String, Bundle> entry : map.entrySet()) {
                bundle.putBundle(entry.getKey(), entry.getValue());
            }
        }
        return bundle;
    }
}
