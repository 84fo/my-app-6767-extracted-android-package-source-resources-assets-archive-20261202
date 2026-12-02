package p095e5;

import android.os.Bundle;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0710p;
import androidx.p637lifecycle.InterfaceC0716s;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p467u2.C11581d;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e5.b */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0002\u0012\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Le5/b;", "Landroidx/lifecycle/p;", "Le5/i;", "owner", "<init>", "(Le5/i;)V", "Landroidx/lifecycle/s;", Payload.SOURCE, "Landroidx/lifecycle/l$a;", "event", BuildConfig.FLAVOR, "g", "(Landroidx/lifecycle/s;Landroidx/lifecycle/l$a;)V", BuildConfig.FLAVOR, "className", "a", "(Ljava/lang/String;)V", "Le5/i;", "b", "savedstate"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C4065b implements InterfaceC0710p {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4072i owner;

    /* JADX INFO: renamed from: e5.b$b */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010¨\u0006\u0012"}, m29992d2 = {"Le5/b$b;", "Le5/f$b;", "Le5/f;", "registry", "<init>", "(Le5/f;)V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "a", "()Landroid/os/Bundle;", BuildConfig.FLAVOR, "className", BuildConfig.FLAVOR, "b", "(Ljava/lang/String;)V", BuildConfig.FLAVOR, "Ljava/util/Set;", "classes", "savedstate"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class b implements C4069f.b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Set<String> classes;

        public b(@NotNull C4069f registry) {
            Intrinsics.checkNotNullParameter(registry, "registry");
            this.classes = new LinkedHashSet();
            registry.m20400c("androidx.savedstate.Restarter", this);
        }

        @Override // p095e5.C4069f.b
        @NotNull
        /* JADX INFO: renamed from: a */
        public Bundle mo3717a() {
            Pair[] pairArr;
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
            C4073j.m20414d(C4073j.m20411a(bundleM44978a), "classes_to_restore", CollectionsKt.m30014M0(this.classes));
            return bundleM44978a;
        }

        /* JADX INFO: renamed from: b */
        public final void m20388b(@NotNull String className) {
            Intrinsics.checkNotNullParameter(className, "className");
            this.classes.add(className);
        }
    }

    public C4065b(@NotNull InterfaceC4072i owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.owner = owner;
    }

    /* JADX INFO: renamed from: a */
    public final void m20387a(String className) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(className, false, C4065b.class.getClassLoader()).asSubclass(C4069f.a.class);
            Intrinsics.checkNotNull(clsAsSubclass);
            try {
                Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                try {
                    Object objNewInstance = declaredConstructor.newInstance(null);
                    Intrinsics.checkNotNull(objNewInstance);
                    ((C4069f.a) objNewInstance).mo3668a(this.owner);
                } catch (Exception e10) {
                    throw new RuntimeException("Failed to instantiate " + className, e10);
                }
            } catch (NoSuchMethodException e11) {
                throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e11);
            }
        } catch (ClassNotFoundException e12) {
            throw new RuntimeException("Class " + className + " wasn't found", e12);
        }
    }

    @Override // androidx.p637lifecycle.InterfaceC0710p
    /* JADX INFO: renamed from: g */
    public void mo3605g(@NotNull InterfaceC0716s source, @NotNull AbstractC0702l.a event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event != AbstractC0702l.a.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        source.mo3649a().mo3681d(this);
        Bundle bundleM20398a = this.owner.mo20176A().m20398a("androidx.savedstate.Restarter");
        if (bundleM20398a == null) {
            return;
        }
        List<String> listM20393e = C4066c.m20393e(C4066c.m20389a(bundleM20398a), "classes_to_restore");
        if (listM20393e == null) {
            throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        Iterator<String> it = listM20393e.iterator();
        while (it.hasNext()) {
            m20387a(it.next());
        }
    }
}
