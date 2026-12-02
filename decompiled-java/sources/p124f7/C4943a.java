package p124f7;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import com.github.luben.zstd.BuildConfig;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p265l6.C7470u;
import p265l6.C7472w;
import p453t6.InterfaceC11185d;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f7.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u0000 )2\u00020\u0001:\u0003\u0007\u000e\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bR=\u0010\u0011\u001a\"\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00020\u00020\nj\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00020\u0002`\f8\u0006¢\u0006\u0012\n\u0004\b\u0007\u0010\r\u0012\u0004\b\u0010\u0010\b\u001a\u0004\b\u000e\u0010\u000fR!\u0010\u0017\u001a\u00060\u0012R\u00020\u00008\u0006¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0016\u0010\b\u001a\u0004\b\u0013\u0010\u0015R!\u0010\u001d\u001a\u00060\u0018R\u00020\u00008\u0006¢\u0006\u0012\n\u0004\b\u000e\u0010\u0019\u0012\u0004\b\u001c\u0010\b\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R*\u0010\t\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b(\u0010\b\u001a\u0004\b&\u0010'¨\u0006*"}, m29992d2 = {"Lf7/a;", "Lf7/d0;", "Ll6/w;", "strongImageLoaderReference", "<init>", "(Ll6/w;)V", BuildConfig.FLAVOR, "a", "()V", "shutdown", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "Lcoil3/util/WeakReference;", "Ljava/lang/ref/WeakReference;", "c", "()Ljava/lang/ref/WeakReference;", "getImageLoader$annotations", "imageLoader", "Lf7/a$a;", "b", "Lf7/a$a;", "()Lf7/a$a;", "getActivityCallbacks$annotations", "activityCallbacks", "Lf7/a$c;", "Lf7/a$c;", "getComponentCallbacks", "()Lf7/a$c;", "getComponentCallbacks$annotations", "componentCallbacks", "Landroid/content/Context;", "d", "Landroid/content/Context;", "application", BuildConfig.FLAVOR, "value", "e", "Z", "getShutdown", "()Z", "getShutdown$annotations", "f", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4943a implements InterfaceC4950d0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final WeakReference<C7472w> imageLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final a activityCallbacks;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final c componentCallbacks = new c();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Context application;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean shutdown;

    /* JADX INFO: renamed from: f7.a$a */
    @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Lf7/a$a;", "Lf7/h;", "Ll6/w;", "strongImageLoaderReference", "<init>", "(Lf7/a;Ll6/w;)V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "a", "(Landroid/content/Context;)V", "b", "Landroid/app/Activity;", "activity", "onActivityStarted", "(Landroid/app/Activity;)V", BuildConfig.FLAVOR, "D", "backgroundMaxSizePercent", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class a implements InterfaceC4957h {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final double backgroundMaxSizePercent;

        public a(C7472w c7472w) {
            this.backgroundMaxSizePercent = C7470u.m31142d(c7472w.getOptions());
        }

        /* JADX INFO: renamed from: a */
        public final void m23709a(@NotNull Context context) {
            if (this.backgroundMaxSizePercent == 1.0d) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            Intrinsics.m30302d(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
            C4943a c4943a = C4943a.this;
            C7472w c7472w = c4943a.m23708c().get();
            if (c7472w == null) {
                c4943a.shutdown();
                return;
            }
            InterfaceC11185d interfaceC11185dMo31126e = c7472w.mo31126e();
            if (interfaceC11185dMo31126e != null) {
                interfaceC11185dMo31126e.mo43998b((long) (this.backgroundMaxSizePercent * interfaceC11185dMo31126e.mo43999c()));
                InterfaceC4972u logger = c7472w.getOptions().getLogger();
                if (logger != null) {
                    InterfaceC4972u.a aVar = InterfaceC4972u.a.Verbose;
                    if (logger.m23786a().compareTo(aVar) <= 0) {
                        logger.m23787b("AndroidSystemCallbacks", aVar, "Restricting " + interfaceC11185dMo31126e + "'s max size to " + interfaceC11185dMo31126e.mo44000d() + " bytes.", null);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m23710b(@NotNull Context context) {
            if (this.backgroundMaxSizePercent == 1.0d) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            Intrinsics.m30302d(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).unregisterActivityLifecycleCallbacks(this);
            C4943a c4943a = C4943a.this;
            C7472w c7472w = c4943a.m23708c().get();
            if (c7472w == null) {
                c4943a.shutdown();
                return;
            }
            InterfaceC11185d interfaceC11185dMo31126e = c7472w.mo31126e();
            if (interfaceC11185dMo31126e != null) {
                interfaceC11185dMo31126e.mo43998b(interfaceC11185dMo31126e.mo43999c());
                InterfaceC4972u logger = c7472w.getOptions().getLogger();
                if (logger != null) {
                    InterfaceC4972u.a aVar = InterfaceC4972u.a.Verbose;
                    if (logger.m23786a().compareTo(aVar) <= 0) {
                        logger.m23787b("AndroidSystemCallbacks", aVar, "Restoring " + interfaceC11185dMo31126e + "'s max size to " + interfaceC11185dMo31126e.mo44000d() + " bytes.", null);
                    }
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NotNull Activity activity) {
            m23710b(activity);
        }
    }

    /* JADX INFO: renamed from: f7.a$c */
    @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lf7/a$c;", "Landroid/content/ComponentCallbacks2;", "<init>", "(Lf7/a;)V", BuildConfig.FLAVOR, "level", BuildConfig.FLAVOR, "onTrimMemory", "(I)V", "onLowMemory", "()V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class c implements ComponentCallbacks2 {
        public c() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(@NotNull Configuration newConfig) {
            C4943a c4943a = C4943a.this;
            synchronized (c4943a) {
                if (c4943a.m23708c().get() == null) {
                    c4943a.shutdown();
                }
                Unit unit = Unit.f28062a;
            }
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            onTrimMemory(80);
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int level) {
            InterfaceC11185d interfaceC11185dMo31126e;
            C4943a c4943a = C4943a.this;
            synchronized (c4943a) {
                try {
                    C7472w c7472w = c4943a.m23708c().get();
                    if (c7472w != null) {
                        InterfaceC4972u logger = c7472w.getOptions().getLogger();
                        if (logger != null) {
                            InterfaceC4972u.a aVar = InterfaceC4972u.a.Verbose;
                            if (logger.m23786a().compareTo(aVar) <= 0) {
                                logger.m23787b("AndroidSystemCallbacks", aVar, "trimMemory, level=" + level, null);
                            }
                        }
                        if (level >= 40) {
                            InterfaceC11185d interfaceC11185dMo31126e2 = c7472w.mo31126e();
                            if (interfaceC11185dMo31126e2 != null) {
                                interfaceC11185dMo31126e2.clear();
                            }
                        } else if (level >= 20) {
                            c4943a.getActivityCallbacks().m23709a(c7472w.getOptions().getApplication());
                        } else if (level >= 10 && (interfaceC11185dMo31126e = c7472w.mo31126e()) != null) {
                            interfaceC11185dMo31126e.mo44001f(interfaceC11185dMo31126e.mo44003i() / ((long) 2));
                        }
                    } else {
                        c4943a.shutdown();
                    }
                    Unit unit = Unit.f28062a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public C4943a(@NotNull C7472w c7472w) {
        this.imageLoader = new WeakReference<>(c7472w);
        this.activityCallbacks = new a(c7472w);
    }

    @Override // p124f7.InterfaceC4950d0
    /* JADX INFO: renamed from: a */
    public synchronized void mo23706a() {
        try {
            C7472w c7472w = m23708c().get();
            if (c7472w == null) {
                shutdown();
            } else if (this.application == null) {
                Context application = c7472w.getOptions().getApplication();
                this.application = application;
                application.registerComponentCallbacks(this.componentCallbacks);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final a getActivityCallbacks() {
        return this.activityCallbacks;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final WeakReference<C7472w> m23708c() {
        return this.imageLoader;
    }

    @Override // p124f7.InterfaceC4950d0
    public synchronized void shutdown() {
        try {
            if (this.shutdown) {
                return;
            }
            this.shutdown = true;
            Context context = this.application;
            if (context != null) {
                this.activityCallbacks.m23710b(context);
                context.unregisterComponentCallbacks(this.componentCallbacks);
            }
            this.imageLoader.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
