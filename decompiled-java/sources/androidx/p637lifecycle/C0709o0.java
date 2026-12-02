package androidx.p637lifecycle;

import android.os.Bundle;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p095e5.C4069f;
import p095e5.InterfaceC4072i;
import p263l4.CreationExtras;
import p575xu.InterfaceC12969c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.o0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0004\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001*\u00028\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\r*\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\"\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00000\u00138\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014\"\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014\"\u001e\u0010\u0017\u001a\f\u0012\b\u0012\u00060\nj\u0002`\u000b0\u00138\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014\"\u0018\u0010\u001b\u001a\u00020\u0018*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\"\u0018\u0010\u001f\u001a\u00020\u001c*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m29992d2 = {"Le5/i;", "Landroidx/lifecycle/c1;", "T", BuildConfig.FLAVOR, "c", "(Le5/i;)V", "savedStateRegistryOwner", "viewModelStoreOwner", BuildConfig.FLAVOR, "key", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "defaultArgs", "Landroidx/lifecycle/l0;", "a", "(Le5/i;Landroidx/lifecycle/c1;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/l0;", "Ll4/a;", "b", "(Ll4/a;)Landroidx/lifecycle/l0;", "Ll4/a$c;", "Ll4/a$c;", "SAVED_STATE_REGISTRY_OWNER_KEY", "VIEW_MODEL_STORE_OWNER_KEY", "DEFAULT_ARGS_KEY", "Landroidx/lifecycle/s0;", "e", "(Landroidx/lifecycle/c1;)Landroidx/lifecycle/s0;", "savedStateHandlesVM", "Landroidx/lifecycle/r0;", "d", "(Le5/i;)Landroidx/lifecycle/r0;", "savedStateHandlesProvider", "lifecycle-viewmodel-savedstate"}, m29993k = 2, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C0709o0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final CreationExtras.c<InterfaceC4072i> f3061a;

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final CreationExtras.c<InterfaceC0683c1> f3062b;

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final CreationExtras.c<Bundle> f3063c;

    /* JADX INFO: renamed from: androidx.lifecycle.o0$a */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"androidx/lifecycle/o0$a", "Landroidx/lifecycle/a1$c;", "Landroidx/lifecycle/x0;", "T", "Lxu/c;", "modelClass", "Ll4/a;", "extras", "c", "(Lxu/c;Ll4/a;)Landroidx/lifecycle/x0;", "lifecycle-viewmodel-savedstate"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class a implements C0677a1.c {
        @Override // androidx.p637lifecycle.C0677a1.c
        /* JADX INFO: renamed from: c */
        public <T extends AbstractC0727x0> T mo3617c(InterfaceC12969c<T> modelClass, CreationExtras extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return new C0717s0();
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.o0$b */
    @Metadata(m29991d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, m29992d2 = {"androidx/lifecycle/o0$b", "Ll4/a$c;", "lifecycle-viewmodel"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class b implements CreationExtras.c<InterfaceC4072i> {
    }

    /* JADX INFO: renamed from: androidx.lifecycle.o0$c */
    @Metadata(m29991d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, m29992d2 = {"androidx/lifecycle/o0$c", "Ll4/a$c;", "lifecycle-viewmodel"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class c implements CreationExtras.c<InterfaceC0683c1> {
    }

    /* JADX INFO: renamed from: androidx.lifecycle.o0$d */
    @Metadata(m29991d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, m29992d2 = {"androidx/lifecycle/o0$d", "Ll4/a$c;", "lifecycle-viewmodel"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class d implements CreationExtras.c<Bundle> {
    }

    static {
        CreationExtras.Companion companion = CreationExtras.INSTANCE;
        f3061a = new b();
        f3062b = new c();
        f3063c = new d();
    }

    /* JADX INFO: renamed from: a */
    public static final C0703l0 m3707a(InterfaceC4072i interfaceC4072i, InterfaceC0683c1 interfaceC0683c1, String str, Bundle bundle) {
        C0715r0 c0715r0M3710d = m3710d(interfaceC4072i);
        C0717s0 c0717s0M3711e = m3711e(interfaceC0683c1);
        C0703l0 c0703l0 = c0717s0M3711e.m3721e().get(str);
        if (c0703l0 != null) {
            return c0703l0;
        }
        C0703l0 c0703l0M3698a = C0703l0.INSTANCE.m3698a(c0715r0M3710d.m3718c(str), bundle);
        c0717s0M3711e.m3721e().put(str, c0703l0M3698a);
        return c0703l0M3698a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final C0703l0 m3708b(@NotNull CreationExtras creationExtras) {
        Intrinsics.checkNotNullParameter(creationExtras, "<this>");
        InterfaceC4072i interfaceC4072i = (InterfaceC4072i) creationExtras.mo31018a(f3061a);
        if (interfaceC4072i == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        InterfaceC0683c1 interfaceC0683c1 = (InterfaceC0683c1) creationExtras.mo31018a(f3062b);
        if (interfaceC0683c1 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) creationExtras.mo31018a(f3063c);
        String str = (String) creationExtras.mo31018a(C0677a1.f2954c);
        if (str != null) {
            return m3707a(interfaceC4072i, interfaceC0683c1, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static final <T extends InterfaceC4072i & InterfaceC0683c1> void m3709c(@NotNull T t8) {
        Intrinsics.checkNotNullParameter(t8, "<this>");
        AbstractC0702l.b state = t8.mo3649a().getState();
        if (state != AbstractC0702l.b.INITIALIZED && state != AbstractC0702l.b.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (t8.mo20176A().m20399b("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            C0715r0 c0715r0 = new C0715r0(t8.mo20176A(), t8);
            t8.mo20176A().m20400c("androidx.lifecycle.internal.SavedStateHandlesProvider", c0715r0);
            t8.mo3649a().mo3678a(new C0705m0(c0715r0));
        }
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final C0715r0 m3710d(@NotNull InterfaceC4072i interfaceC4072i) {
        Intrinsics.checkNotNullParameter(interfaceC4072i, "<this>");
        C4069f.b bVarM20399b = interfaceC4072i.mo20176A().m20399b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        C0715r0 c0715r0 = bVarM20399b instanceof C0715r0 ? (C0715r0) bVarM20399b : null;
        if (c0715r0 != null) {
            return c0715r0;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final C0717s0 m3711e(@NotNull InterfaceC0683c1 interfaceC0683c1) {
        Intrinsics.checkNotNullParameter(interfaceC0683c1, "<this>");
        return (C0717s0) C0677a1.Companion.m3614c(C0677a1.INSTANCE, interfaceC0683c1, new a(), null, 4, null).m3608b("androidx.lifecycle.internal.SavedStateHandlesVM", C7252d0.m30323b(C0717s0.class));
    }
}
