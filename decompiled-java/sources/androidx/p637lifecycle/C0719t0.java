package androidx.p637lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.Constructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p095e5.C4069f;
import p095e5.InterfaceC4072i;
import p263l4.CreationExtras;
import p349ou.C9807a;
import p575xu.InterfaceC12969c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.t0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0017\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0011\u001a\u00028\u0000\"\b\b\u0000\u0010\f*\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0014\u001a\u00028\u0000\"\b\b\u0000\u0010\f*\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0018\u001a\u00028\u0000\"\b\b\u0000\u0010\f*\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001a\u001a\u00028\u0000\"\b\b\u0000\u0010\f*\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010 R\u0014\u0010\"\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, m29992d2 = {"Landroidx/lifecycle/t0;", "Landroidx/lifecycle/a1$e;", "Landroidx/lifecycle/a1$c;", "Landroid/app/Application;", "application", "Le5/i;", "owner", "Landroid/os/Bundle;", "defaultArgs", "<init>", "(Landroid/app/Application;Le5/i;Landroid/os/Bundle;)V", "Landroidx/lifecycle/x0;", "T", "Lxu/c;", "modelClass", "Ll4/a;", "extras", "c", "(Lxu/c;Ll4/a;)Landroidx/lifecycle/x0;", "Ljava/lang/Class;", "b", "(Ljava/lang/Class;Ll4/a;)Landroidx/lifecycle/x0;", BuildConfig.FLAVOR, "key", "e", "(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/x0;", "a", "(Ljava/lang/Class;)Landroidx/lifecycle/x0;", "viewModel", BuildConfig.FLAVOR, "d", "(Landroidx/lifecycle/x0;)V", "Landroid/app/Application;", "Landroidx/lifecycle/a1$c;", "factory", "Landroid/os/Bundle;", "Landroidx/lifecycle/l;", "Landroidx/lifecycle/l;", "lifecycle", "Le5/f;", "f", "Le5/f;", "savedStateRegistry", "lifecycle-viewmodel-savedstate"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C0719t0 extends C0677a1.e implements C0677a1.c {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Application application;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C0677a1.c factory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Bundle defaultArgs;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public AbstractC0702l lifecycle;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public C4069f savedStateRegistry;

    @SuppressLint({"LambdaLast"})
    public C0719t0(@Nullable Application application, @NotNull InterfaceC4072i owner, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.savedStateRegistry = owner.mo20176A();
        this.lifecycle = owner.mo3649a();
        this.defaultArgs = bundle;
        this.application = application;
        this.factory = application != null ? C0677a1.a.INSTANCE.m3613a(application) : new C0677a1.a();
    }

    @Override // androidx.p637lifecycle.C0677a1.c
    @NotNull
    /* JADX INFO: renamed from: a */
    public <T extends AbstractC0727x0> T mo3584a(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return (T) m3723e(canonicalName, modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.p637lifecycle.C0677a1.c
    @NotNull
    /* JADX INFO: renamed from: b */
    public <T extends AbstractC0727x0> T mo3585b(@NotNull Class<T> modelClass, @NotNull CreationExtras extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        String str = (String) extras.mo31018a(C0677a1.f2954c);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (extras.mo31018a(C0709o0.f3061a) == null || extras.mo31018a(C0709o0.f3062b) == null) {
            if (this.lifecycle != null) {
                return (T) m3723e(str, modelClass);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) extras.mo31018a(C0677a1.a.f2958h);
        boolean zIsAssignableFrom = C0678b.class.isAssignableFrom(modelClass);
        Constructor constructorM3742c = (!zIsAssignableFrom || application == null) ? C0721u0.m3742c(modelClass, C0721u0.f3088b) : C0721u0.m3742c(modelClass, C0721u0.f3087a);
        if (constructorM3742c == null) {
            return (T) this.factory.mo3585b(modelClass, extras);
        }
        return (!zIsAssignableFrom || application == null) ? (T) C0721u0.m3743d(modelClass, constructorM3742c, C0709o0.m3708b(extras)) : (T) C0721u0.m3743d(modelClass, constructorM3742c, application, C0709o0.m3708b(extras));
    }

    @Override // androidx.p637lifecycle.C0677a1.c
    @NotNull
    /* JADX INFO: renamed from: c */
    public <T extends AbstractC0727x0> T mo3617c(@NotNull InterfaceC12969c<T> modelClass, @NotNull CreationExtras extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return (T) mo3585b(C9807a.m39206a(modelClass), extras);
    }

    @Override // androidx.p637lifecycle.C0677a1.e
    /* JADX INFO: renamed from: d */
    public void mo3586d(@NotNull AbstractC0727x0 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (this.lifecycle != null) {
            C4069f c4069f = this.savedStateRegistry;
            Intrinsics.checkNotNull(c4069f);
            AbstractC0702l abstractC0702l = this.lifecycle;
            Intrinsics.checkNotNull(abstractC0702l);
            C0700k.m3665a(viewModel, c4069f, abstractC0702l);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final <T extends AbstractC0727x0> T m3723e(@NotNull String key, @NotNull Class<T> modelClass) {
        T t8;
        Application application;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        AbstractC0702l abstractC0702l = this.lifecycle;
        if (abstractC0702l == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = C0678b.class.isAssignableFrom(modelClass);
        Constructor constructorM3742c = (!zIsAssignableFrom || this.application == null) ? C0721u0.m3742c(modelClass, C0721u0.f3088b) : C0721u0.m3742c(modelClass, C0721u0.f3087a);
        if (constructorM3742c == null) {
            return this.application != null ? (T) this.factory.mo3584a(modelClass) : (T) C0677a1.d.INSTANCE.m3620a().mo3584a(modelClass);
        }
        C4069f c4069f = this.savedStateRegistry;
        Intrinsics.checkNotNull(c4069f);
        C0707n0 c0707n0M3666b = C0700k.m3666b(c4069f, abstractC0702l, key, this.defaultArgs);
        if (!zIsAssignableFrom || (application = this.application) == null) {
            t8 = (T) C0721u0.m3743d(modelClass, constructorM3742c, c0707n0M3666b.getHandle());
        } else {
            Intrinsics.checkNotNull(application);
            t8 = (T) C0721u0.m3743d(modelClass, constructorM3742c, application, c0707n0M3666b.getHandle());
        }
        t8.m3752a("androidx.lifecycle.savedstate.vm.tag", c0707n0M3666b);
        return t8;
    }
}
