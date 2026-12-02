package p063d1;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import p144g0.AbstractC5576w2;
import p144g0.C5569v;
import p144g0.C5580x2;
import p144g0.InterfaceC5529l;
import p144g0.InterfaceC5561t;
import p372q0.C10212c;
import p404r0.C10577n;
import p446t.InterfaceC11160a;
import p549x2.C12778g;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: d1.k */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001 B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00020\t2\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, m29992d2 = {"Ld1/k;", BuildConfig.FLAVOR, "Ld1/g;", "lifecycleCameraProvider", "<init>", "(Ld1/g;)V", BuildConfig.FLAVOR, "Lg0/w2;", "useCases", BuildConfig.FLAVOR, "g", "([Lg0/w2;)V", "h", "()V", "Landroidx/lifecycle/s;", "lifecycleOwner", "Lg0/v;", "cameraSelector", "Lg0/x2;", "useCaseGroup", "Lg0/l;", "c", "(Landroidx/lifecycle/s;Lg0/v;Lg0/x2;)Lg0/l;", "Lg0/t;", "d", "(Lg0/v;)Lg0/t;", "Landroid/content/Context;", "context", "Lpe/x;", "Ljava/lang/Void;", "f", "(Landroid/content/Context;)Lpe/x;", "a", "Ld1/g;", "b", "camera-lifecycle_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
@SuppressLint({"NullAnnotationGroup"})
public final class C3527k {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final C3527k f15209c = new C3527k(new C3523g());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C3523g lifecycleCameraProvider;

    /* JADX INFO: renamed from: d1.k$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Ld1/k$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Lpe/x;", "Ld1/k;", "c", "(Landroid/content/Context;)Lpe/x;", "sAppInstance", "Ld1/k;", "camera-lifecycle_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: d */
        public static final C3527k m18682d(Void r10) {
            return C3527k.f15209c;
        }

        /* JADX INFO: renamed from: e */
        public static final C3527k m18683e(Function1 function1, Object obj) {
            return (C3527k) function1.invoke(obj);
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final InterfaceFutureC10017x<C3527k> m18684c(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            C12778g.m48587g(context);
            InterfaceFutureC10017x interfaceFutureC10017xM18677f = C3527k.f15209c.m18677f(context);
            final Function1 function1 = new Function1() { // from class: d1.i
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C3527k.Companion.m18682d((Void) obj);
                }
            };
            InterfaceFutureC10017x<C3527k> interfaceFutureC10017xM41853x = C10577n.m41853x(interfaceFutureC10017xM18677f, new InterfaceC11160a() { // from class: d1.j
                @Override // p446t.InterfaceC11160a
                public final Object apply(Object obj) {
                    return C3527k.Companion.m18683e(function1, obj);
                }
            }, C10212c.m40915b());
            Intrinsics.checkNotNullExpressionValue(interfaceFutureC10017xM41853x, "transform(...)");
            return interfaceFutureC10017xM41853x;
        }

        public Companion() {
        }
    }

    public C3527k(C3523g c3523g) {
        this.lifecycleCameraProvider = c3523g;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final InterfaceFutureC10017x<C3527k> m18674e(@NotNull Context context) {
        return INSTANCE.m18684c(context);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final InterfaceC5529l m18675c(@NotNull InterfaceC0716s lifecycleOwner, @NotNull C5569v cameraSelector, @NotNull C5580x2 useCaseGroup) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(cameraSelector, "cameraSelector");
        Intrinsics.checkNotNullParameter(useCaseGroup, "useCaseGroup");
        return this.lifecycleCameraProvider.m18641m(lifecycleOwner, cameraSelector, useCaseGroup);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public InterfaceC5561t m18676d(@NotNull C5569v cameraSelector) {
        Intrinsics.checkNotNullParameter(cameraSelector, "cameraSelector");
        return this.lifecycleCameraProvider.m18645r(cameraSelector);
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceFutureC10017x<Void> m18677f(Context context) {
        return this.lifecycleCameraProvider.m18648u(context, null);
    }

    /* JADX INFO: renamed from: g */
    public final void m18678g(@NotNull AbstractC5576w2... useCases) {
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        this.lifecycleCameraProvider.m18639D((AbstractC5576w2[]) Arrays.copyOf(useCases, useCases.length));
    }

    /* JADX INFO: renamed from: h */
    public final void m18679h() {
        this.lifecycleCameraProvider.m18640E();
    }
}
