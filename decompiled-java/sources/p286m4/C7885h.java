package p286m4;

import androidx.p637lifecycle.AbstractC0727x0;
import androidx.p637lifecycle.C0677a1;
import androidx.p637lifecycle.C0680b1;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p263l4.C7434b;
import p263l4.CreationExtras;
import p575xu.InterfaceC12969c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m4.h */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019¨\u0006\u001b"}, m29992d2 = {"Lm4/h;", BuildConfig.FLAVOR, "Landroidx/lifecycle/b1;", Payload.TYPE_STORE, "Landroidx/lifecycle/a1$c;", "factory", "Ll4/a;", "defaultExtras", "<init>", "(Landroidx/lifecycle/b1;Landroidx/lifecycle/a1$c;Ll4/a;)V", "Landroidx/lifecycle/x0;", "T", "Lxu/c;", "modelClass", BuildConfig.FLAVOR, "key", "d", "(Lxu/c;Ljava/lang/String;)Landroidx/lifecycle/x0;", "a", "Landroidx/lifecycle/b1;", "b", "Landroidx/lifecycle/a1$c;", "c", "Ll4/a;", "Lm4/f;", "Lm4/f;", "lock", "lifecycle-viewmodel"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C7885h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C0680b1 store;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C0677a1.c factory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CreationExtras defaultExtras;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C7883f lock;

    public C7885h(@NotNull C0680b1 store, @NotNull C0677a1.c factory, @NotNull CreationExtras defaultExtras) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(defaultExtras, "defaultExtras");
        this.store = store;
        this.factory = factory;
        this.defaultExtras = defaultExtras;
        this.lock = new C7883f();
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ AbstractC0727x0 m32365e(C7885h c7885h, InterfaceC12969c interfaceC12969c, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = C7887j.f29839a.m32370c(interfaceC12969c);
        }
        return c7885h.m32366d(interfaceC12969c, str);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final <T extends AbstractC0727x0> T m32366d(@NotNull InterfaceC12969c<T> modelClass, @NotNull String key) {
        T t8;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.lock) {
            try {
                t8 = (T) this.store.m3627b(key);
                if (modelClass.mo30346b(t8)) {
                    if (this.factory instanceof C0677a1.e) {
                        C0677a1.e eVar = (C0677a1.e) this.factory;
                        Intrinsics.checkNotNull(t8);
                        eVar.mo3586d(t8);
                    }
                    Intrinsics.m30302d(t8, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.internal.ViewModelProviderImpl.getViewModel");
                } else {
                    C7434b c7434b = new C7434b(this.defaultExtras);
                    c7434b.m31020c(C0677a1.f2954c, key);
                    t8 = (T) C7886i.m32367a(this.factory, modelClass, c7434b);
                    this.store.m3629d(key, t8);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t8;
    }
}
