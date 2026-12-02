package p253kq;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CompoundButton;
import android.widget.Toast;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import kr.C7355g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p217jc.C6841j;
import p280lq.C7671a;
import p280lq.C7672b;
import p313nn.C8816y;
import p313nn.InterfaceC8784b0;
import p313nn.InterfaceC8801k;
import p313nn.ViewEnvironment;
import p369pu.InterfaceC10125n;
import p571xq.C12934j;
import p571xq.C12950s;
import p575xu.InterfaceC12969c;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kq.p */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00172\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u00020\n2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, m29992d2 = {"Lkq/p;", "Lnn/k;", "Lkq/i;", "Llq/b;", "binding", "<init>", "(Llq/b;)V", "rendering", "Lnn/z;", "viewEnvironment", BuildConfig.FLAVOR, "l", "(Lkq/i;Lnn/z;)V", "Landroid/content/Context;", "context", "h", "(Lkq/i;Landroid/content/Context;)V", "b", "Llq/b;", "Landroid/app/Dialog;", "c", "Landroid/app/Dialog;", "optionsDialog", "d", "a", "sandbox_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7347p implements InterfaceC8801k<SandboxScreen<?>> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C7672b binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Dialog optionsDialog;

    /* JADX INFO: renamed from: kq.p$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J6\u0010\r\u001a\u00020\f2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0012\u001a\u000e\u0012\n\b\u0000\u0012\u0006\u0012\u0002\b\u00030\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Lkq/p$a;", "Lnn/b0;", "Lkq/i;", "<init>", "()V", "initialRendering", "Lnn/z;", "initialViewEnvironment", "Landroid/content/Context;", "contextForNewView", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "b", "(Lkq/i;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "Lxu/c;", "getType", "()Lxu/c;", Payload.TYPE, "sandbox_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion implements InterfaceC8784b0<SandboxScreen<?>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC8784b0<SandboxScreen<?>> f28390a;

        /* JADX INFO: renamed from: kq.p$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class C14128a extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C7672b> {

            /* JADX INFO: renamed from: a */
            public static final C14128a f28391a = new C14128a();

            public C14128a() {
                super(3, C7672b.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/sandbox/databinding/Pi2SandboxOverlayBinding;", 0);
            }

            /* JADX INFO: renamed from: d */
            public final C7672b m30795d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                return C7672b.m31731c(p8, viewGroup, z10);
            }

            @Override // p369pu.InterfaceC10125n
            public /* bridge */ /* synthetic */ C7672b invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
                return m30795d(layoutInflater, viewGroup, bool.booleanValue());
            }
        }

        /* JADX INFO: renamed from: kq.p$a$b */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class b extends C7265k implements Function1<C7672b, C7347p> {

            /* JADX INFO: renamed from: a */
            public static final b f28392a = new b();

            public b() {
                super(1, C7347p.class, "<init>", "<init>(Lcom/withpersona/sdk2/inquiry/sandbox/databinding/Pi2SandboxOverlayBinding;)V", 0);
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final C7347p invoke(C7672b p8) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                return new C7347p(p8);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public View mo16600a(@NotNull SandboxScreen<?> initialRendering, @NotNull ViewEnvironment initialViewEnvironment, @NotNull Context contextForNewView, @Nullable ViewGroup container) {
            Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
            Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
            Intrinsics.checkNotNullParameter(contextForNewView, "contextForNewView");
            return this.f28390a.mo16600a(initialRendering, initialViewEnvironment, contextForNewView, container);
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        public InterfaceC12969c<? super SandboxScreen<?>> getType() {
            return this.f28390a.getType();
        }

        public Companion() {
            InterfaceC8801k.Companion companion = InterfaceC8801k.INSTANCE;
            this.f28390a = new C8816y(C7252d0.m30323b(SandboxScreen.class), C14128a.f28391a, b.f28392a);
        }
    }

    public C7347p(@NotNull C7672b binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
    }

    /* JADX INFO: renamed from: i */
    public static final void m30786i(Dialog dialog, View view) {
        dialog.dismiss();
    }

    /* JADX INFO: renamed from: j */
    public static final void m30787j(SandboxScreen sandboxScreen, CompoundButton compoundButton, boolean z10) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        sandboxScreen.m30778d().invoke(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: k */
    public static final void m30788k(C7347p c7347p, DialogInterface dialogInterface) {
        c7347p.optionsDialog = null;
    }

    /* JADX INFO: renamed from: m */
    public static final void m30789m(SandboxScreen sandboxScreen, C7672b c7672b, View view) {
        sandboxScreen.m30777c().invoke();
        Toast.makeText(c7672b.f29239c.getRootView().getContext(), "Setting the debug flag to: " + C7334c.INSTANCE.m30759a(sandboxScreen.m30775a().invoke()), 0).show();
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m30790n(C7347p c7347p, SandboxScreen sandboxScreen, Context context, View view) {
        Intrinsics.checkNotNull(context);
        c7347p.m30792h(sandboxScreen, context);
        return true;
    }

    /* JADX INFO: renamed from: o */
    public static final Unit m30791o(C7347p c7347p, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insetsIgnoringVisibility = insets.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
        FloatingActionButton floatingActionButton = c7347p.binding.f29239c;
        Intrinsics.checkNotNullExpressionValue(floatingActionButton, "floatingActionButton");
        ViewGroup.LayoutParams layoutParams = floatingActionButton.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        }
        CoordinatorLayout.C0328f c0328f = (CoordinatorLayout.C0328f) layoutParams;
        ((ViewGroup.MarginLayoutParams) c0328f).bottomMargin = (int) (((double) insetsIgnoringVisibility.bottom) + C12934j.m49516c(16.0d));
        floatingActionButton.setLayoutParams(c0328f);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h */
    public final void m30792h(final SandboxScreen<?> rendering, Context context) {
        if (this.optionsDialog != null) {
            return;
        }
        final Dialog dialog = new Dialog(context, C6841j.f26528d);
        C7671a c7671aM31727c = C7671a.m31727c(LayoutInflater.from(dialog.getContext()));
        Intrinsics.checkNotNullExpressionValue(c7671aM31727c, "inflate(...)");
        dialog.setContentView(c7671aM31727c.getRoot());
        c7671aM31727c.f29236c.setTitle("Sandbox options");
        c7671aM31727c.f29236c.setNavigationIcon(C12950s.f47509u);
        c7671aM31727c.f29236c.setNavigationOnClickListener(new View.OnClickListener() { // from class: kq.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C7347p.m30786i(dialog, view);
            }
        });
        c7671aM31727c.f29235b.setChecked(rendering.getSimulateGovIdNfc());
        c7671aM31727c.f29235b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: kq.n
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                C7347p.m30787j(rendering, compoundButton, z10);
            }
        });
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(null);
        }
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: kq.o
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                C7347p.m30788k(this.f28386a, dialogInterface);
            }
        });
        this.optionsDialog = dialog;
        dialog.show();
    }

    @Override // p313nn.InterfaceC8801k
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void mo21782a(@NotNull final SandboxScreen<?> rendering, @NotNull ViewEnvironment viewEnvironment) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        final C7672b c7672b = this.binding;
        final Context context = c7672b.getRoot().getContext();
        c7672b.f29239c.setOnClickListener(new View.OnClickListener() { // from class: kq.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C7347p.m30789m(rendering, c7672b, view);
            }
        });
        c7672b.f29239c.setOnLongClickListener(new View.OnLongClickListener() { // from class: kq.k
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return C7347p.m30790n(this.f28380a, rendering, context, view);
            }
        });
        FloatingActionButton floatingActionButton = c7672b.f29239c;
        Intrinsics.checkNotNullExpressionValue(floatingActionButton, "floatingActionButton");
        C7355g.m30814g(floatingActionButton, new Function1() { // from class: kq.l
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7347p.m30791o(this.f28383a, (WindowInsetsCompat) obj);
            }
        });
        c7672b.f29238b.m16594c(rendering.m30776b(), viewEnvironment);
    }
}
