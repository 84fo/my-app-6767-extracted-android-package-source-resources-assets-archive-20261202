package androidx.p637lifecycle;

import android.app.Application;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.InvocationTargetException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p263l4.CreationExtras;
import p286m4.C7882e;
import p286m4.C7885h;
import p286m4.C7887j;
import p349ou.C9807a;
import p575xu.InterfaceC12969c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.a1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0016\u0018\u0000 \u00182\u00020\u0001:\u0005\u0011\u001b\u001c\u0014\u0018B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\fJ(\u0010\u0011\u001a\u00028\u0000\"\b\b\u0000\u0010\u000e*\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0087\u0002¢\u0006\u0004\b\u0011\u0010\u0012J(\u0010\u0014\u001a\u00028\u0000\"\b\b\u0000\u0010\u000e*\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J0\u0010\u0018\u001a\u00028\u0000\"\b\b\u0000\u0010\u000e*\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0087\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001a¨\u0006\u001d"}, m29992d2 = {"Landroidx/lifecycle/a1;", BuildConfig.FLAVOR, "Lm4/h;", "impl", "<init>", "(Lm4/h;)V", "Landroidx/lifecycle/b1;", Payload.TYPE_STORE, "Landroidx/lifecycle/a1$c;", "factory", "Ll4/a;", "defaultCreationExtras", "(Landroidx/lifecycle/b1;Landroidx/lifecycle/a1$c;Ll4/a;)V", "Landroidx/lifecycle/x0;", "T", "Lxu/c;", "modelClass", "c", "(Lxu/c;)Landroidx/lifecycle/x0;", "Ljava/lang/Class;", "a", "(Ljava/lang/Class;)Landroidx/lifecycle/x0;", BuildConfig.FLAVOR, "key", "b", "(Ljava/lang/String;Lxu/c;)Landroidx/lifecycle/x0;", "Lm4/h;", "e", "d", "lifecycle-viewmodel"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public class C0677a1 {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final CreationExtras.c<String> f2954c;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C7885h impl;

    /* JADX INFO: renamed from: androidx.lifecycle.a1$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m29992d2 = {"Landroidx/lifecycle/a1$b;", BuildConfig.FLAVOR, "<init>", "()V", "Landroidx/lifecycle/c1;", "owner", "Landroidx/lifecycle/a1$c;", "factory", "Ll4/a;", "extras", "Landroidx/lifecycle/a1;", "b", "(Landroidx/lifecycle/c1;Landroidx/lifecycle/a1$c;Ll4/a;)Landroidx/lifecycle/a1;", "Landroidx/lifecycle/b1;", Payload.TYPE_STORE, "a", "(Landroidx/lifecycle/b1;Landroidx/lifecycle/a1$c;Ll4/a;)Landroidx/lifecycle/a1;", "Ll4/a$c;", BuildConfig.FLAVOR, "VIEW_MODEL_KEY", "Ll4/a$c;", "lifecycle-viewmodel"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ C0677a1 m3614c(Companion companion, InterfaceC0683c1 interfaceC0683c1, c cVar, CreationExtras creationExtras, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                cVar = C7887j.f29839a.m32369b(interfaceC0683c1);
            }
            if ((i10 & 4) != 0) {
                creationExtras = C7887j.f29839a.m32368a(interfaceC0683c1);
            }
            return companion.m3616b(interfaceC0683c1, cVar, creationExtras);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C0677a1 m3615a(@NotNull C0680b1 store, @NotNull c factory, @NotNull CreationExtras extras) {
            Intrinsics.checkNotNullParameter(store, "store");
            Intrinsics.checkNotNullParameter(factory, "factory");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return new C0677a1(store, factory, extras);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C0677a1 m3616b(@NotNull InterfaceC0683c1 owner, @NotNull c factory, @NotNull CreationExtras extras) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(factory, "factory");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return new C0677a1(owner.mo3632w(), factory, extras);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.a1$c */
    @Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, m29992d2 = {"Landroidx/lifecycle/a1$c;", BuildConfig.FLAVOR, "Landroidx/lifecycle/x0;", "T", "Ljava/lang/Class;", "modelClass", "a", "(Ljava/lang/Class;)Landroidx/lifecycle/x0;", "Ll4/a;", "extras", "b", "(Ljava/lang/Class;Ll4/a;)Landroidx/lifecycle/x0;", "Lxu/c;", "c", "(Lxu/c;Ll4/a;)Landroidx/lifecycle/x0;", "lifecycle-viewmodel"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public interface c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = Companion.f2961a;

        /* JADX INFO: renamed from: androidx.lifecycle.a1$c$a, reason: from kotlin metadata */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Landroidx/lifecycle/a1$c$a;", BuildConfig.FLAVOR, "<init>", "()V", "lifecycle-viewmodel"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ Companion f2961a = new Companion();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        default <T extends AbstractC0727x0> T mo3584a(@NotNull Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return (T) C7887j.f29839a.m32371d();
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        default <T extends AbstractC0727x0> T mo3585b(@NotNull Class<T> modelClass, @NotNull CreationExtras extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return (T) mo3584a(modelClass);
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        default <T extends AbstractC0727x0> T mo3617c(@NotNull InterfaceC12969c<T> modelClass, @NotNull CreationExtras extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return (T) mo3585b(C9807a.m39206a(modelClass), extras);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.a1$d */
    @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \f2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ/\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ/\u0010\u000f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"Landroidx/lifecycle/a1$d;", "Landroidx/lifecycle/a1$c;", "<init>", "()V", "Landroidx/lifecycle/x0;", "T", "Ljava/lang/Class;", "modelClass", "a", "(Ljava/lang/Class;)Landroidx/lifecycle/x0;", "Ll4/a;", "extras", "b", "(Ljava/lang/Class;Ll4/a;)Landroidx/lifecycle/x0;", "Lxu/c;", "c", "(Lxu/c;Ll4/a;)Landroidx/lifecycle/x0;", "lifecycle-viewmodel"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static class d implements c {

        /* JADX INFO: renamed from: c */
        @Nullable
        public static d f2963c;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: d */
        @NotNull
        public static final CreationExtras.c<String> f2964d = C0677a1.f2954c;

        /* JADX INFO: renamed from: androidx.lifecycle.a1$d$a, reason: from kotlin metadata */
        @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Landroidx/lifecycle/a1$d$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroidx/lifecycle/a1$d;", "a", "()Landroidx/lifecycle/a1$d;", "getInstance$annotations", "instance", "_instance", "Landroidx/lifecycle/a1$d;", "Ll4/a$c;", BuildConfig.FLAVOR, "VIEW_MODEL_KEY", "Ll4/a$c;", "lifecycle-viewmodel"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public final d m3620a() {
                if (d.f2963c == null) {
                    d.f2963c = new d();
                }
                d dVar = d.f2963c;
                Intrinsics.checkNotNull(dVar);
                return dVar;
            }

            public Companion() {
            }
        }

        @Override // androidx.p637lifecycle.C0677a1.c
        @NotNull
        /* JADX INFO: renamed from: a */
        public <T extends AbstractC0727x0> T mo3584a(@NotNull Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return (T) C7882e.f29830a.m32354a(modelClass);
        }

        @Override // androidx.p637lifecycle.C0677a1.c
        @NotNull
        /* JADX INFO: renamed from: b */
        public <T extends AbstractC0727x0> T mo3585b(@NotNull Class<T> modelClass, @NotNull CreationExtras extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return (T) mo3584a(modelClass);
        }

        @Override // androidx.p637lifecycle.C0677a1.c
        @NotNull
        /* JADX INFO: renamed from: c */
        public <T extends AbstractC0727x0> T mo3617c(@NotNull InterfaceC12969c<T> modelClass, @NotNull CreationExtras extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return (T) mo3585b(C9807a.m39206a(modelClass), extras);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.a1$e */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Landroidx/lifecycle/a1$e;", BuildConfig.FLAVOR, "<init>", "()V", "Landroidx/lifecycle/x0;", "viewModel", BuildConfig.FLAVOR, "d", "(Landroidx/lifecycle/x0;)V", "lifecycle-viewmodel"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static class e {
        /* JADX INFO: renamed from: d */
        public void mo3586d(@NotNull AbstractC0727x0 viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.a1$f */
    @Metadata(m29991d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, m29992d2 = {"androidx/lifecycle/a1$f", "Ll4/a$c;", "lifecycle-viewmodel"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class f implements CreationExtras.c<String> {
    }

    static {
        CreationExtras.Companion companion = CreationExtras.INSTANCE;
        f2954c = new f();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0677a1(@NotNull C0680b1 store, @NotNull c factory) {
        this(store, factory, null, 4, null);
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public <T extends AbstractC0727x0> T m3607a(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return (T) m3609c(C9807a.m39208c(modelClass));
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final <T extends AbstractC0727x0> T m3608b(@NotNull String key, @NotNull InterfaceC12969c<T> modelClass) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return (T) this.impl.m32366d(modelClass, key);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final <T extends AbstractC0727x0> T m3609c(@NotNull InterfaceC12969c<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return (T) C7885h.m32365e(this.impl, modelClass, null, 2, null);
    }

    /* JADX INFO: renamed from: androidx.lifecycle.a1$a */
    @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000 \u00192\u00020\u0001:\u0001\u0012B\u001b\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\tJ/\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0012\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m29992d2 = {"Landroidx/lifecycle/a1$a;", "Landroidx/lifecycle/a1$d;", "Landroid/app/Application;", "application", BuildConfig.FLAVOR, "unused", "<init>", "(Landroid/app/Application;I)V", "()V", "(Landroid/app/Application;)V", "Landroidx/lifecycle/x0;", "T", "Ljava/lang/Class;", "modelClass", "Ll4/a;", "extras", "b", "(Ljava/lang/Class;Ll4/a;)Landroidx/lifecycle/x0;", "a", "(Ljava/lang/Class;)Landroidx/lifecycle/x0;", Payload.TYPE_APP, "h", "(Ljava/lang/Class;Landroid/app/Application;)Landroidx/lifecycle/x0;", "e", "Landroid/app/Application;", "f", "lifecycle-viewmodel"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static class a extends d {

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: g */
        @Nullable
        public static a f2957g;

        /* JADX INFO: renamed from: h */
        @NotNull
        public static final CreationExtras.c<Application> f2958h;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @Nullable
        public final Application application;

        /* JADX INFO: renamed from: androidx.lifecycle.a1$a$a, reason: collision with other inner class name and from kotlin metadata */
        @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Landroidx/lifecycle/a1$a$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/app/Application;", "application", "Landroidx/lifecycle/a1$a;", "a", "(Landroid/app/Application;)Landroidx/lifecycle/a1$a;", "_instance", "Landroidx/lifecycle/a1$a;", "Ll4/a$c;", "APPLICATION_KEY", "Ll4/a$c;", "lifecycle-viewmodel"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public final a m3613a(@NotNull Application application) {
                Intrinsics.checkNotNullParameter(application, "application");
                if (a.f2957g == null) {
                    a.f2957g = new a(application);
                }
                a aVar = a.f2957g;
                Intrinsics.checkNotNull(aVar);
                return aVar;
            }

            public Companion() {
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.a1$a$b */
        @Metadata(m29991d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, m29992d2 = {"androidx/lifecycle/a1$a$b", "Ll4/a$c;", "lifecycle-viewmodel"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
        public static final class b implements CreationExtras.c<Application> {
        }

        static {
            CreationExtras.Companion companion = CreationExtras.INSTANCE;
            f2958h = new b();
        }

        public a(Application application, int i10) {
            this.application = application;
        }

        @Override // androidx.p637lifecycle.C0677a1.d, androidx.p637lifecycle.C0677a1.c
        @NotNull
        /* JADX INFO: renamed from: a */
        public <T extends AbstractC0727x0> T mo3584a(@NotNull Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Application application = this.application;
            if (application != null) {
                return (T) m3612h(modelClass, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @Override // androidx.p637lifecycle.C0677a1.d, androidx.p637lifecycle.C0677a1.c
        @NotNull
        /* JADX INFO: renamed from: b */
        public <T extends AbstractC0727x0> T mo3585b(@NotNull Class<T> modelClass, @NotNull CreationExtras extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            if (this.application != null) {
                return (T) mo3584a(modelClass);
            }
            Application application = (Application) extras.mo31018a(f2958h);
            if (application != null) {
                return (T) m3612h(modelClass, application);
            }
            if (C0678b.class.isAssignableFrom(modelClass)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return (T) super.mo3584a(modelClass);
        }

        /* JADX INFO: renamed from: h */
        public final <T extends AbstractC0727x0> T m3612h(Class<T> modelClass, Application app) {
            if (!C0678b.class.isAssignableFrom(modelClass)) {
                return (T) super.mo3584a(modelClass);
            }
            try {
                T tNewInstance = modelClass.getConstructor(Application.class).newInstance(app);
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e13);
            }
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Application application) {
            this(application, 0);
            Intrinsics.checkNotNullParameter(application, "application");
        }
    }

    public C0677a1(C7885h c7885h) {
        this.impl = c7885h;
    }

    public /* synthetic */ C0677a1(C0680b1 c0680b1, c cVar, CreationExtras creationExtras, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c0680b1, cVar, (i10 & 4) != 0 ? CreationExtras.b.f28558c : creationExtras);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0677a1(@NotNull C0680b1 store, @NotNull c factory, @NotNull CreationExtras defaultCreationExtras) {
        this(new C7885h(store, factory, defaultCreationExtras));
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(defaultCreationExtras, "defaultCreationExtras");
    }
}
