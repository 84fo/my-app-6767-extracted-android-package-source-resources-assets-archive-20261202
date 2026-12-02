package p093e3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.CancellationSignal;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.C6011h;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1020p;
import p019av.InterfaceC1012n;
import p120f3.AbstractC4868f;
import p120f3.AbstractC4876n;
import p140fu.C5446b;
import p140fu.C5447c;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e3.o */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJE\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b\u0011\u0010\u0012JE\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00132\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\rH&¢\u0006\u0004\b\u0016\u0010\u0017ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0019À\u0006\u0001"}, m29992d2 = {"Le3/o;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", "Le3/k0;", "request", "Le3/l0;", "c", "(Landroid/content/Context;Le3/k0;Leu/b;)Ljava/lang/Object;", "Landroid/os/CancellationSignal;", "cancellationSignal", "Ljava/util/concurrent/Executor;", "executor", "Le3/p;", "Lf3/n;", "callback", BuildConfig.FLAVOR, "d", "(Landroid/content/Context;Le3/k0;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Le3/p;)V", "Le3/b;", "Le3/c;", "Lf3/f;", "b", "(Landroid/content/Context;Le3/b;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Le3/p;)V", "a", "credentials_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
@SuppressLint({"ObsoleteSdkInt"})
public interface InterfaceC4039o {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f16987a;

    /* JADX INFO: renamed from: e3.o$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Le3/o$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Le3/o;", "a", "(Landroid/content/Context;)Le3/o;", "credentials_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f16987a = new Companion();

        @NotNull
        /* JADX INFO: renamed from: a */
        public final InterfaceC4039o m20349a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new C4043q(context);
        }
    }

    /* JADX INFO: renamed from: e3.o$b */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class b implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ CancellationSignal f16988a;

        public b(CancellationSignal cancellationSignal) {
            this.f16988a = cancellationSignal;
        }

        /* JADX INFO: renamed from: a */
        public final void m20350a(Throwable th2) {
            this.f16988a.cancel();
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
            m20350a(th2);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: e3.o$c */
    @Metadata(m29991d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"e3/o$c", "Le3/p;", "Le3/l0;", "Lf3/n;", "result", BuildConfig.FLAVOR, "c", "(Le3/l0;)V", "e", "b", "(Lf3/n;)V", "credentials_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class c implements InterfaceC4041p<C4034l0, AbstractC4876n> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC1012n<C4034l0> f16989a;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC1012n<? super C4034l0> interfaceC1012n) {
            this.f16989a = interfaceC1012n;
        }

        @Override // p093e3.InterfaceC4041p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo20351a(AbstractC4876n e10) {
            Intrinsics.checkNotNullParameter(e10, "e");
            if (this.f16989a.mo5839b()) {
                InterfaceC1012n<C4034l0> interfaceC1012n = this.f16989a;
                C13946n.Companion companion = C13946n.INSTANCE;
                interfaceC1012n.resumeWith(C13946n.m52691b(C13947o.m52700a(e10)));
            }
        }

        @Override // p093e3.InterfaceC4041p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onResult(C4034l0 result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (this.f16989a.mo5839b()) {
                this.f16989a.resumeWith(C13946n.m52691b(result));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ Object m20345a(InterfaceC4039o interfaceC4039o, Context context, C4032k0 c4032k0, InterfaceC4681b<? super C4034l0> interfaceC4681b) {
        C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
        c1020p.m5884G();
        CancellationSignal cancellationSignal = new CancellationSignal();
        c1020p.mo5842j(new b(cancellationSignal));
        interfaceC4039o.mo20348d(context, c4032k0, cancellationSignal, new ExecutorC4037n(), new c(c1020p));
        Object objM5908y = c1020p.m5908y();
        if (objM5908y == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5908y;
    }

    @NotNull
    static InterfaceC4039o create(@NotNull Context context) {
        return INSTANCE.m20349a(context);
    }

    /* JADX INFO: renamed from: b */
    void mo20346b(@NotNull Context context, @NotNull AbstractC4013b request, @Nullable CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull InterfaceC4041p<AbstractC4015c, AbstractC4868f> callback);

    @Nullable
    /* JADX INFO: renamed from: c */
    default Object m20347c(@NotNull Context context, @NotNull C4032k0 c4032k0, @NotNull InterfaceC4681b<? super C4034l0> interfaceC4681b) {
        return m20345a(this, context, c4032k0, interfaceC4681b);
    }

    /* JADX INFO: renamed from: d */
    void mo20348d(@NotNull Context context, @NotNull C4032k0 request, @Nullable CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull InterfaceC4041p<C4034l0, AbstractC4876n> callback);
}
