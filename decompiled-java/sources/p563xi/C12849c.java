package p563xi;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.roblox.client.RobloxApplication;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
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
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: xi.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00152\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010%J\u001b\u0010'\u001a\u00020\u0006*\u00020\u00192\u0006\u0010&\u001a\u00020\u001bH\u0002¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u00020\u0006*\u00020\u00192\u0006\u0010&\u001a\u00020\u001bH\u0002¢\u0006\u0004\b)\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R(\u00103\u001a\u00020\n8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010.\u0012\u0004\b2\u0010\u0003\u001a\u0004\b/\u00100\"\u0004\b1\u0010\r¨\u00064"}, m29992d2 = {"Lxi/c;", "Landroidx/lifecycle/f;", "<init>", "()V", "Landroidx/lifecycle/s;", "owner", BuildConfig.FLAVOR, "onStop", "(Landroidx/lifecycle/s;)V", "onStart", BuildConfig.FLAVOR, "active", "j", "(Z)V", "Landroid/content/Context;", "context", "i", "(Landroid/content/Context;)Z", "classicThemeEnabled", "l", "(Landroid/content/Context;Z)V", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "k", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "Landroid/content/pm/PackageManager;", "pm", "Landroid/content/ComponentName;", "alias", "c", "(Landroid/content/pm/PackageManager;Landroid/content/ComponentName;)Z", "h", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "setting", "manifestDefaultEnabled", "e", "(IZ)Z", "component", "f", "(Landroid/content/pm/PackageManager;Landroid/content/ComponentName;)V", "d", "Lav/p0;", "b", "Lav/p0;", "scope", "Z", "getAppInForeground$NativeShell_googleProdRelease", "()Z", "setAppInForeground$NativeShell_googleProdRelease", "getAppInForeground$NativeShell_googleProdRelease$annotations", "appInForeground", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12849c implements InterfaceC0690f {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C12849c f47115a = new C12849c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC1021p0 scope = C1025q0.m5911a(C1063z2.m5969b(null, 1, null).plus(C0979g1.m5662b()));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static volatile boolean appInForeground;

    /* JADX INFO: renamed from: xi.c$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.launchericon.ClassicLauncherIconManager$onClassicThemeActiveChanged$1", m26366f = "ClassicLauncherIconManager.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f47118t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Context f47119u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ boolean f47120v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, boolean z10, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f47119u = context;
            this.f47120v = z10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new a(this.f47119u, this.f47120v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f47118t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C12849c c12849c = C12849c.f47115a;
            Context context = this.f47119u;
            Intrinsics.checkNotNull(context);
            SharedPreferences sharedPreferencesM49196k = c12849c.m49196k(context);
            Intrinsics.checkNotNullExpressionValue(sharedPreferencesM49196k, "access$prefs(...)");
            boolean z10 = this.f47120v;
            SharedPreferences.Editor editorEdit = sharedPreferencesM49196k.edit();
            editorEdit.putBoolean("classic_active", z10);
            editorEdit.apply();
            Log.i("ClassicLauncherIcon", "Classic Theme active = " + this.f47120v + " (applies on next background)");
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: xi.c$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.launchericon.ClassicLauncherIconManager$onStart$1", m26366f = "ClassicLauncherIconManager.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f47121t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Context f47122u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f47122u = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new b(this.f47122u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f47121t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C12849c c12849c = C12849c.f47115a;
            Context context = this.f47122u;
            Intrinsics.checkNotNull(context);
            c12849c.m49193h(context);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: xi.c$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.launchericon.ClassicLauncherIconManager$onStop$1", m26366f = "ClassicLauncherIconManager.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f47123t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Context f47124u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f47124u = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new c(this.f47124u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f47123t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C12849c c12849c = C12849c.f47115a;
            Context context = this.f47124u;
            Intrinsics.checkNotNull(context);
            Context context2 = this.f47124u;
            Intrinsics.checkNotNull(context2);
            c12849c.m49197l(context, c12849c.m49194i(context2));
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m49189c(PackageManager pm2, ComponentName alias) {
        Object objM52691b;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(pm2.getActivityInfo(alias, Barcode.FORMAT_UPC_A));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        return C13946n.m52697h(objM52691b);
    }

    /* JADX INFO: renamed from: d */
    public final void m49190d(PackageManager packageManager, ComponentName componentName) {
        packageManager.setComponentEnabledSetting(componentName, 2, 1);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m49191e(int setting, boolean manifestDefaultEnabled) {
        if (setting == 1) {
            return true;
        }
        if (setting != 2) {
            return manifestDefaultEnabled;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m49192f(PackageManager packageManager, ComponentName componentName) {
        packageManager.setComponentEnabledSetting(componentName, 1, 1);
    }

    /* JADX INFO: renamed from: h */
    public final void m49193h(Context context) {
        PackageManager packageManager = context.getPackageManager();
        ComponentName componentName = new ComponentName(context, "com.roblox.client.startup.LauncherAliasMain");
        ComponentName componentName2 = new ComponentName(context, "com.roblox.client.startup.LauncherAliasClassic");
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            boolean zM49191e = m49191e(packageManager.getComponentEnabledSetting(componentName), true);
            boolean zM49191e2 = m49191e(packageManager.getComponentEnabledSetting(componentName2), false);
            if (!zM49191e && !zM49191e2) {
                Log.w("ClassicLauncherIcon", "No launcher alias enabled; re-enabling default");
                Intrinsics.checkNotNull(packageManager);
                m49192f(packageManager, componentName);
            }
            C13946n.m52691b(Unit.f28062a);
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            C13946n.m52691b(C13947o.m52700a(th2));
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m49194i(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return !C9724t.m38981l() && C1336h.m7066a().mo7242Z0() && m49196k(context).getBoolean("classic_active", false);
    }

    /* JADX INFO: renamed from: j */
    public final void m49195j(boolean active) {
        C0997k.m5804d(scope, null, null, new a(RobloxApplication.m15178f(), active, null), 3, null);
    }

    /* JADX INFO: renamed from: k */
    public final SharedPreferences m49196k(Context context) {
        return context.getSharedPreferences("classic_launcher_icon", 0);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00a1  */
    /* JADX INFO: renamed from: l */
    public final void m49197l(@NotNull Context context, boolean classicThemeEnabled) {
        Object objM52691b;
        Object objM52691b2;
        boolean z10;
        Object objM52691b3;
        Intrinsics.checkNotNullParameter(context, "context");
        PackageManager packageManager = context.getPackageManager();
        ComponentName componentName = new ComponentName(context, "com.roblox.client.startup.LauncherAliasMain");
        ComponentName componentName2 = new ComponentName(context, "com.roblox.client.startup.LauncherAliasClassic");
        ComponentName componentName3 = new ComponentName(context, "com.roblox.client.startup.LauncherAliasHalloween2026");
        boolean z11 = false;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13951s.m52708a(Boolean.valueOf(m49191e(packageManager.getComponentEnabledSetting(componentName), true)), Boolean.valueOf(m49191e(packageManager.getComponentEnabledSetting(componentName2), false))));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        if (C13946n.m52694e(objM52691b) == null) {
            Pair pair = (Pair) objM52691b;
            boolean zBooleanValue = ((Boolean) pair.m29998a()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) pair.m29999b()).booleanValue();
            if (C1336h.m7066a().mo7223W2()) {
                try {
                    objM52691b2 = C13946n.m52691b(Boolean.valueOf(m49191e(packageManager.getComponentEnabledSetting(componentName3), false)));
                } catch (Throwable th3) {
                    C13946n.Companion companion3 = C13946n.INSTANCE;
                    objM52691b2 = C13946n.m52691b(C13947o.m52700a(th3));
                }
                if (C13946n.m52694e(objM52691b2) != null) {
                    return;
                }
                if (((Boolean) objM52691b2).booleanValue()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (zBooleanValue == (!classicThemeEnabled) && zBooleanValue2 == classicThemeEnabled) {
                z11 = true;
            }
            if (C1336h.m7066a().mo7223W2()) {
                if (z11 && !z10) {
                    return;
                }
            } else if (zBooleanValue == (!classicThemeEnabled) && zBooleanValue2 == classicThemeEnabled) {
                return;
            }
            if (appInForeground) {
                Log.i("ClassicLauncherIcon", "App returned to foreground before the swap; deferring to the next background");
                return;
            }
            Intrinsics.checkNotNull(packageManager);
            if (m49189c(packageManager, componentName2)) {
                if (C1336h.m7066a().mo7125I1()) {
                    C5940f.a aVarM26195a = C5940f.f23041a.m26195a(context);
                    C12858l.f47125a.m49227v(aVarM26195a);
                    if (aVarM26195a instanceof C5940f.a.Failed) {
                        Log.w("ClassicLauncherIcon", "Could not move shortcuts off the launcher alias; deferring the swap");
                        return;
                    }
                }
                try {
                    if (C1336h.m7066a().mo7223W2()) {
                        if (!z11) {
                            if (classicThemeEnabled) {
                                m49192f(packageManager, componentName2);
                                m49190d(packageManager, componentName);
                            } else {
                                m49192f(packageManager, componentName);
                                m49190d(packageManager, componentName2);
                            }
                        }
                        if (z10) {
                            m49190d(packageManager, componentName3);
                        }
                    } else if (classicThemeEnabled) {
                        m49192f(packageManager, componentName2);
                        m49190d(packageManager, componentName);
                    } else {
                        m49192f(packageManager, componentName);
                        m49190d(packageManager, componentName2);
                    }
                    objM52691b3 = C13946n.m52691b(Unit.f28062a);
                } catch (Throwable th4) {
                    C13946n.Companion companion4 = C13946n.INSTANCE;
                    objM52691b3 = C13946n.m52691b(C13947o.m52700a(th4));
                }
                if (C13946n.m52697h(objM52691b3)) {
                    Log.i("ClassicLauncherIcon", "Launcher icon set to " + (classicThemeEnabled ? "classic" : "default"));
                    C12858l.f47125a.m49225t(classicThemeEnabled);
                }
                Throwable thM52694e = C13946n.m52694e(objM52691b3);
                if (thM52694e != null) {
                    Log.i("ClassicLauncherIcon", "Launcher-icon toggle failed; reporting and restoring default alias");
                    C12858l.f47125a.m49223r(classicThemeEnabled, thM52694e);
                    C12849c c12849c = f47115a;
                    try {
                        c12849c.m49192f(packageManager, componentName);
                        c12849c.m49190d(packageManager, componentName2);
                        if (C1336h.m7066a().mo7223W2() && z10) {
                            c12849c.m49190d(packageManager, componentName3);
                        }
                        C13946n.m52691b(Unit.f28062a);
                    } catch (Throwable th5) {
                        C13946n.Companion companion5 = C13946n.INSTANCE;
                        C13946n.m52691b(C13947o.m52700a(th5));
                    }
                }
            }
        }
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
        C0997k.m5804d(scope, null, null, new b(RobloxApplication.m15178f(), null), 3, null);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onStop(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        appInForeground = false;
        C0997k.m5804d(scope, null, null, new c(RobloxApplication.m15178f(), null), 3, null);
    }
}
