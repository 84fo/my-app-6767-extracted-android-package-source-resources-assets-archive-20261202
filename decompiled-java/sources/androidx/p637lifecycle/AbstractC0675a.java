package androidx.p637lifecycle;

import android.os.Bundle;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p095e5.C4069f;
import p095e5.InterfaceC4072i;
import p263l4.CreationExtras;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000f\u001a\u00028\u0000\"\b\b\u0000\u0010\n*\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0013\u001a\u00028\u0000\"\b\b\u0000\u0010\n*\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\n*\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u0019\u001a\u00028\u0000\"\b\b\u0000\u0010\n*\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0018\u001a\u00020\u0017H$¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\tH\u0017¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010&¨\u0006'"}, m29992d2 = {"Landroidx/lifecycle/a;", "Landroidx/lifecycle/a1$e;", "Landroidx/lifecycle/a1$c;", "Le5/i;", "owner", "Landroid/os/Bundle;", "defaultArgs", "<init>", "(Le5/i;Landroid/os/Bundle;)V", "Landroidx/lifecycle/x0;", "T", BuildConfig.FLAVOR, "key", "Ljava/lang/Class;", "modelClass", "e", "(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/x0;", "Ll4/a;", "extras", "b", "(Ljava/lang/Class;Ll4/a;)Landroidx/lifecycle/x0;", "a", "(Ljava/lang/Class;)Landroidx/lifecycle/x0;", "Landroidx/lifecycle/l0;", "handle", "f", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/l0;)Landroidx/lifecycle/x0;", "viewModel", BuildConfig.FLAVOR, "d", "(Landroidx/lifecycle/x0;)V", "Le5/f;", "Le5/f;", "savedStateRegistry", "Landroidx/lifecycle/l;", "c", "Landroidx/lifecycle/l;", "lifecycle", "Landroid/os/Bundle;", "lifecycle-viewmodel-savedstate"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public abstract class AbstractC0675a extends C0677a1.e implements C0677a1.c {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public C4069f savedStateRegistry;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public AbstractC0702l lifecycle;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Bundle defaultArgs;

    public AbstractC0675a(@NotNull InterfaceC4072i owner, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.savedStateRegistry = owner.mo20176A();
        this.lifecycle = owner.mo3649a();
        this.defaultArgs = bundle;
    }

    /* JADX INFO: renamed from: e */
    private final <T extends AbstractC0727x0> T m3583e(String key, Class<T> modelClass) {
        C4069f c4069f = this.savedStateRegistry;
        Intrinsics.checkNotNull(c4069f);
        AbstractC0702l abstractC0702l = this.lifecycle;
        Intrinsics.checkNotNull(abstractC0702l);
        C0707n0 c0707n0M3666b = C0700k.m3666b(c4069f, abstractC0702l, key, this.defaultArgs);
        T t8 = (T) mo3587f(key, modelClass, c0707n0M3666b.getHandle());
        t8.m3752a("androidx.lifecycle.savedstate.vm.tag", c0707n0M3666b);
        return t8;
    }

    @Override // androidx.p637lifecycle.C0677a1.c
    @NotNull
    /* JADX INFO: renamed from: a */
    public <T extends AbstractC0727x0> T mo3584a(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        if (this.lifecycle != null) {
            return (T) m3583e(canonicalName, modelClass);
        }
        throw new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // androidx.p637lifecycle.C0677a1.c
    @NotNull
    /* JADX INFO: renamed from: b */
    public <T extends AbstractC0727x0> T mo3585b(@NotNull Class<T> modelClass, @NotNull CreationExtras extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        String str = (String) extras.mo31018a(C0677a1.d.f2964d);
        if (str != null) {
            return this.savedStateRegistry != null ? (T) m3583e(str, modelClass) : (T) mo3587f(str, modelClass, C0709o0.m3708b(extras));
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }

    @Override // androidx.p637lifecycle.C0677a1.e
    /* JADX INFO: renamed from: d */
    public void mo3586d(@NotNull AbstractC0727x0 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        C4069f c4069f = this.savedStateRegistry;
        if (c4069f != null) {
            Intrinsics.checkNotNull(c4069f);
            AbstractC0702l abstractC0702l = this.lifecycle;
            Intrinsics.checkNotNull(abstractC0702l);
            C0700k.m3665a(viewModel, c4069f, abstractC0702l);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public abstract <T extends AbstractC0727x0> T mo3587f(@NotNull String key, @NotNull Class<T> modelClass, @NotNull C0703l0 handle);
}
