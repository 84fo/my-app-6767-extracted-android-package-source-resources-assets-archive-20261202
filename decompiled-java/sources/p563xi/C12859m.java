package p563xi;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.RobloxApplication;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p155gk.C5940f;
import p340ok.C9724t;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;

/* JADX INFO: renamed from: xi.m */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001:\u00013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0018\u0010\u0010J\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001e\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010$\u001a\u00020#2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u001aH\u0002¢\u0006\u0004\b$\u0010%J'\u0010'\u001a\u00020\f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020#H\u0002¢\u0006\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010*R(\u00102\u001a\u00020#8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u001e\u0010,\u0012\u0004\b1\u0010\u0003\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00064"}, m29992d2 = {"Lxi/m;", "Landroidx/lifecycle/f;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "h", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", BuildConfig.FLAVOR, "name", BuildConfig.FLAVOR, "f", "(Ljava/lang/String;)V", "j", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroidx/lifecycle/s;", "owner", "onStart", "(Landroidx/lifecycle/s;)V", "d", "(Landroid/content/Context;)V", "onStop", "i", BuildConfig.FLAVOR, "Lxi/m$a;", "e", "(Landroid/content/Context;)Ljava/util/List;", "aliases", "c", "(Ljava/lang/String;Ljava/util/List;)Lxi/m$a;", "Landroid/content/pm/PackageManager;", "pm", "alias", BuildConfig.FLAVOR, "b", "(Landroid/content/pm/PackageManager;Lxi/m$a;)Z", "enabled", "k", "(Landroid/content/pm/PackageManager;Lxi/m$a;Z)V", "Lav/p0;", "Lav/p0;", "scope", "Z", "getAppInForeground$NativeShell_googleProdRelease", "()Z", "setAppInForeground$NativeShell_googleProdRelease", "(Z)V", "getAppInForeground$NativeShell_googleProdRelease$annotations", "appInForeground", "a", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12859m implements InterfaceC0690f {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C12859m f47134a = new C12859m();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC1021p0 scope = C1025q0.m5911a(C1063z2.m5969b(null, 1, null).plus(C0979g1.m5662b()));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static volatile boolean appInForeground;

    /* JADX INFO: renamed from: xi.m$a, reason: from toString */
    @Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m29992d2 = {"Lxi/m$a;", BuildConfig.FLAVOR, "Landroid/content/ComponentName;", "component", BuildConfig.FLAVOR, "manifestEnabled", "<init>", "(Landroid/content/ComponentName;Z)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/content/ComponentName;", "()Landroid/content/ComponentName;", "b", "Z", "()Z", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class Alias {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ComponentName component;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean manifestEnabled;

        public Alias(@NotNull ComponentName component, boolean z10) {
            Intrinsics.checkNotNullParameter(component, "component");
            this.component = component;
            this.manifestEnabled = z10;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final ComponentName getComponent() {
            return this.component;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getManifestEnabled() {
            return this.manifestEnabled;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Alias)) {
                return false;
            }
            Alias alias = (Alias) other;
            return Intrinsics.m30301c(this.component, alias.component) && this.manifestEnabled == alias.manifestEnabled;
        }

        public int hashCode() {
            return (this.component.hashCode() * 31) + Boolean.hashCode(this.manifestEnabled);
        }

        @NotNull
        public String toString() {
            return "Alias(component=" + this.component + ", manifestEnabled=" + this.manifestEnabled + ")";
        }
    }

    /* JADX INFO: renamed from: xi.m$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.launchericon.LauncherIconManager$onAppIconChanged$1", m26366f = "LauncherIconManager.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f47139t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Context f47140u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f47141v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, String str, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f47140u = context;
            this.f47141v = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new b(this.f47140u, this.f47141v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f47139t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C12859m c12859m = C12859m.f47134a;
            Context context = this.f47140u;
            Intrinsics.checkNotNull(context);
            c12859m.m49236j(context, this.f47141v);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: xi.m$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.launchericon.LauncherIconManager$onStart$1", m26366f = "LauncherIconManager.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f47142t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Context f47143u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f47143u = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new c(this.f47143u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f47142t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C12859m c12859m = C12859m.f47134a;
            Context context = this.f47143u;
            Intrinsics.checkNotNull(context);
            c12859m.m49232d(context);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: xi.m$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.launchericon.LauncherIconManager$onStop$1", m26366f = "LauncherIconManager.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f47144t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Context f47145u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f47145u = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new d(this.f47145u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f47144t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C12859m c12859m = C12859m.f47134a;
            Context context = this.f47145u;
            Intrinsics.checkNotNull(context);
            Context context2 = this.f47145u;
            Intrinsics.checkNotNull(context2);
            SharedPreferences sharedPreferencesM49229h = c12859m.m49229h(context2);
            String str = BuildConfig.FLAVOR;
            String string = sharedPreferencesM49229h.getString("icon_name", BuildConfig.FLAVOR);
            if (string != null) {
                str = string;
            }
            c12859m.m49235i(context, str);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final SharedPreferences m49229h(Context context) {
        return context.getSharedPreferences("launcher_icon", 0);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m49230b(PackageManager pm2, Alias alias) {
        int componentEnabledSetting = pm2.getComponentEnabledSetting(alias.getComponent());
        if (componentEnabledSetting != 0) {
            return componentEnabledSetting == 1;
        }
        return alias.getManifestEnabled();
    }

    /* JADX INFO: renamed from: c */
    public final Alias m49231c(String name, List<Alias> aliases) {
        Object obj = null;
        if (Intrinsics.m30301c(name, "Main")) {
            return null;
        }
        if (Intrinsics.m30301c(name, "Classic") && C9724t.m38981l()) {
            return null;
        }
        String str = name.length() == 0 ? "com.roblox.client.startup.LauncherAliasMain" : "com.roblox.client.startup.LauncherAlias" + name;
        for (Object obj2 : aliases) {
            if (Intrinsics.m30301c(((Alias) obj2).getComponent().getClassName(), str)) {
                obj = obj2;
                break;
            }
        }
        return (Alias) obj;
    }

    /* JADX INFO: renamed from: d */
    public final void m49232d(@NotNull Context context) {
        Object objM52691b;
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            PackageManager packageManager = context.getPackageManager();
            List<Alias> listM49233e = m49233e(context);
            if (listM49233e.isEmpty()) {
                Log.i("LauncherIconManager", "No launcher aliases declared; skipping recovery");
                return;
            }
            List<Alias> list = listM49233e;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (Alias alias : list) {
                    Intrinsics.checkNotNull(packageManager);
                    if (m49230b(packageManager, alias)) {
                        Log.i("LauncherIconManager", "A launcher alias is already enabled; recovery not needed");
                        return;
                    }
                }
            }
            Iterator<T> it = listM49233e.iterator();
            do {
                if (!it.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                next = it.next();
            } while (!Intrinsics.m30301c(((Alias) next).getComponent().getClassName(), "com.roblox.client.startup.LauncherAliasMain"));
            Log.w("LauncherIconManager", "No launcher alias enabled; re-enabling default");
            Intrinsics.checkNotNull(packageManager);
            m49237k(packageManager, (Alias) next, true);
            objM52691b = C13946n.m52691b(Unit.f28062a);
            if (C13946n.m52697h(objM52691b)) {
                C12868v.f47146a.m49256A();
            }
            Throwable thM52694e = C13946n.m52694e(objM52691b);
            if (thM52694e != null) {
                C12868v.f47146a.m49269z(thM52694e);
            }
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
    }

    /* JADX INFO: renamed from: e */
    public final List<Alias> m49233e(Context context) {
        ActivityInfo[] activityInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 513).activities;
        int i10 = 0;
        if (activityInfoArr == null) {
            activityInfoArr = new ActivityInfo[0];
        }
        ArrayList arrayList = new ArrayList();
        for (ActivityInfo activityInfo : activityInfoArr) {
            String name = activityInfo.name;
            Intrinsics.checkNotNullExpressionValue(name, "name");
            if (C7318x.m30637T(name, "com.roblox.client.startup.LauncherAlias", false, 2, null)) {
                arrayList.add(activityInfo);
            }
        }
        ArrayList arrayList2 = new ArrayList(C7222q.m30228u(arrayList, 10));
        int size = arrayList.size();
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ActivityInfo activityInfo2 = (ActivityInfo) obj;
            arrayList2.add(new Alias(new ComponentName(context, activityInfo2.name), activityInfo2.enabled));
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: f */
    public final void m49234f(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C0997k.m5804d(scope, null, null, new b(RobloxApplication.m15178f(), name, null), 3, null);
    }

    /* JADX INFO: renamed from: i */
    public final void m49235i(@NotNull Context context, @NotNull String name) {
        Object objM52691b;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            if (appInForeground) {
                return;
            }
            List<Alias> listM49233e = m49233e(context);
            if (listM49233e.isEmpty()) {
                return;
            }
            Alias aliasM49231c = m49231c(name, listM49233e);
            if (aliasM49231c == null) {
                Log.w("LauncherIconManager", "Attempted to set unsupported app icon '" + name + "'");
                return;
            }
            PackageManager packageManager = context.getPackageManager();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM49233e) {
                Intrinsics.checkNotNull(packageManager);
                if (m49230b(packageManager, (Alias) obj)) {
                    arrayList.add(obj);
                }
            }
            Log.i("LauncherIconManager", "Found " + arrayList.size() + " enabled launcher aliases before applying icon '" + name + "'");
            if (Intrinsics.m30301c(CollectionsKt.m30003B0(arrayList), aliasM49231c)) {
                Log.i("LauncherIconManager", "Target launcher alias for app icon '" + name + "' is already enabled");
                return;
            }
            if (C1336h.m7066a().mo7125I1()) {
                C5940f.a aVarM26195a = C5940f.f23041a.m26195a(context);
                C12858l.f47125a.m49227v(aVarM26195a);
                if (aVarM26195a instanceof C5940f.a.Failed) {
                    Log.w("LauncherIconManager", "Could not move shortcuts off the launcher alias; deferring the swap");
                    return;
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = arrayList.get(i10);
                i10++;
                if (!Intrinsics.m30301c((Alias) obj2, aliasM49231c)) {
                    arrayList2.add(obj2);
                }
            }
            if (!arrayList.contains(aliasM49231c)) {
                Intrinsics.checkNotNull(packageManager);
                m49237k(packageManager, aliasM49231c, true);
            }
            int size2 = arrayList2.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj3 = arrayList2.get(i11);
                i11++;
                Intrinsics.checkNotNull(packageManager);
                m49237k(packageManager, (Alias) obj3, false);
            }
            objM52691b = C13946n.m52691b(Unit.f28062a);
            if (C13946n.m52697h(objM52691b)) {
                Log.i("LauncherIconManager", "Applied app icon '" + name + "'");
                C12868v.f47146a.m49257B(name);
            }
            Throwable thM52694e = C13946n.m52694e(objM52691b);
            if (thM52694e != null) {
                C12868v.f47146a.m49268y(name, thM52694e);
            }
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m49236j(@NotNull Context context, @NotNull String name) {
        Object objM52691b;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            if (m49231c(name, m49233e(context)) == null) {
                Log.w("LauncherIconManager", "Requested unsupported app icon '" + name + "'");
                return;
            }
            SharedPreferences sharedPreferencesM49229h = m49229h(context);
            Intrinsics.checkNotNullExpressionValue(sharedPreferencesM49229h, "prefs(...)");
            SharedPreferences.Editor editorEdit = sharedPreferencesM49229h.edit();
            editorEdit.putString("icon_name", name);
            editorEdit.apply();
            objM52691b = C13946n.m52691b(Integer.valueOf(Log.i("LauncherIconManager", "Requested app icon '" + name + "' (applies on background)")));
            Throwable thM52694e = C13946n.m52694e(objM52691b);
            if (thM52694e != null) {
                C12868v.f47146a.m49268y(name, thM52694e);
            }
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m49237k(PackageManager pm2, Alias alias, boolean enabled) {
        pm2.setComponentEnabledSetting(alias.getComponent(), enabled ? 1 : 2, 1);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onCreate(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onCreate(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onDestroy(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onDestroy(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onPause(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onPause(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onResume(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onResume(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onStart(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        appInForeground = true;
        C0997k.m5804d(scope, null, null, new c(RobloxApplication.m15178f(), null), 3, null);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onStop(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        appInForeground = false;
        C0997k.m5804d(scope, null, null, new d(RobloxApplication.m15178f(), null), 3, null);
    }
}
