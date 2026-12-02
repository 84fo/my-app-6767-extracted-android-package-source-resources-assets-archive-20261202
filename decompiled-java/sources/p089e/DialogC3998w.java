package p089e;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.C0720u;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p095e5.C4069f;
import p095e5.C4071h;
import p095e5.C4076m;
import p095e5.InterfaceC4072i;
import p357p4.C9891a;
import p357p4.C9893c;
import p357p4.C9908r;
import p357p4.InterfaceC9894d;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e.w */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u001b\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0015¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0015¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0015¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u0018\u0010\u001cJ!\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u0018\u0010\u001fJ!\u0010 \u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\u0010H\u0017¢\u0006\u0004\b!\u0010\u0014R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R!\u00105\u001a\u0002008FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b1\u0010,\u0012\u0004\b4\u0010\u0014\u001a\u0004\b2\u00103R\u0014\u00109\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010<\u001a\u00020:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010;R\u0014\u0010@\u001a\u00020=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010C\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006D"}, m29992d2 = {"Le/w;", "Landroid/app/Dialog;", "Landroidx/lifecycle/s;", "Le/r0;", "Lp4/d;", "Le5/i;", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "themeResId", "<init>", "(Landroid/content/Context;I)V", "Landroid/os/Bundle;", "onSaveInstanceState", "()Landroid/os/Bundle;", "savedInstanceState", BuildConfig.FLAVOR, "onCreate", "(Landroid/os/Bundle;)V", "onStart", "()V", "onStop", "onBackPressed", "layoutResID", "setContentView", "(I)V", "Landroid/view/View;", "view", "(Landroid/view/View;)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "addContentView", "h", "Landroidx/lifecycle/u;", "a", "Landroidx/lifecycle/u;", "_lifecycleRegistry", "Le5/h;", "b", "Le5/h;", "savedStateRegistryController", "Lp4/a;", "c", "Lzt/h;", "g", "()Lp4/a;", "onBackPressedInput", "Le/p0;", "d", "P", "()Le/p0;", "getOnBackPressedDispatcher$annotations", "onBackPressedDispatcher", "Le5/f;", "A", "()Le5/f;", "savedStateRegistry", "Landroidx/lifecycle/l;", "()Landroidx/lifecycle/l;", "lifecycle", "Lp4/c;", "f", "()Lp4/c;", "navigationEventDispatcher", "e", "()Landroidx/lifecycle/u;", "lifecycleRegistry", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public class DialogC3998w extends Dialog implements InterfaceC0716s, InterfaceC3989r0, InterfaceC9894d, InterfaceC4072i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public C0720u _lifecycleRegistry;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C4071h savedStateRegistryController;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h onBackPressedInput;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h onBackPressedDispatcher;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC3998w(@NotNull Context context, int i10) {
        super(context, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.savedStateRegistryController = C4071h.INSTANCE.m20410b(this);
        this.onBackPressedInput = C13941i.m52686a(new Function0() { // from class: e.t
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DialogC3998w.m20243k(this.f16879a);
            }
        });
        this.onBackPressedDispatcher = C13941i.m52686a(new Function0() { // from class: e.u
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DialogC3998w.m20241i(this.f16880a);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    private final C9891a m20240g() {
        return (C9891a) this.onBackPressedInput.getValue();
    }

    /* JADX INFO: renamed from: i */
    public static final C3985p0 m20241i(final DialogC3998w dialogC3998w) {
        return new C3985p0(new Runnable() { // from class: e.v
            @Override // java.lang.Runnable
            public final void run() {
                DialogC3998w.m20242j(this.f16886a);
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public static final void m20242j(DialogC3998w dialogC3998w) {
        super.onBackPressed();
    }

    /* JADX INFO: renamed from: k */
    public static final C9891a m20243k(DialogC3998w dialogC3998w) {
        C9891a c9891a = new C9891a();
        dialogC3998w.m20245f().m39477c(c9891a);
        return c9891a;
    }

    @Override // p095e5.InterfaceC4072i
    @NotNull
    /* JADX INFO: renamed from: A */
    public C4069f mo20176A() {
        return this.savedStateRegistryController.getSavedStateRegistry();
    }

    @Override // p089e.InterfaceC3989r0
    @NotNull
    /* JADX INFO: renamed from: P */
    public final C3985p0 mo20180P() {
        return (C3985p0) this.onBackPressedDispatcher.getValue();
    }

    @Override // androidx.p637lifecycle.InterfaceC0716s
    @NotNull
    /* JADX INFO: renamed from: a */
    public AbstractC0702l mo3649a() {
        return m20244e();
    }

    @Override // android.app.Dialog
    public void addContentView(@NotNull View view, @Nullable ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(view, "view");
        m20246h();
        super.addContentView(view, params);
    }

    /* JADX INFO: renamed from: e */
    public final C0720u m20244e() {
        C0720u c0720u = this._lifecycleRegistry;
        if (c0720u != null) {
            return c0720u;
        }
        C0720u c0720u2 = new C0720u(this);
        this._lifecycleRegistry = c0720u2;
        return c0720u2;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public C9893c m20245f() {
        return mo20180P().getEventDispatcher();
    }

    /* JADX INFO: renamed from: h */
    public void m20246h() {
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        View decorView = window.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        androidx.p637lifecycle.View.m3642b(decorView, this);
        Window window2 = getWindow();
        Intrinsics.checkNotNull(window2);
        View decorView2 = window2.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView2, "getDecorView(...)");
        C3999w0.m20248b(decorView2, this);
        Window window3 = getWindow();
        Intrinsics.checkNotNull(window3);
        View decorView3 = window3.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView3, "getDecorView(...)");
        C4076m.m20419b(decorView3, this);
        Window window4 = getWindow();
        Intrinsics.checkNotNull(window4);
        View decorView4 = window4.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView4, "getDecorView(...)");
        C9908r.m39537a(decorView4, this);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        m20240g().m39469m();
    }

    @Override // android.app.Dialog
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT >= 33) {
            C3985p0 c3985p0Mo20180P = mo20180P();
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            Intrinsics.checkNotNullExpressionValue(onBackInvokedDispatcher, "getOnBackInvokedDispatcher(...)");
            c3985p0Mo20180P.m20221j(onBackInvokedDispatcher);
        }
        this.savedStateRegistryController.m20406d(savedInstanceState);
        m20244e().m3729j(AbstractC0702l.a.ON_CREATE);
    }

    @Override // android.app.Dialog
    @NotNull
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        Intrinsics.checkNotNullExpressionValue(bundleOnSaveInstanceState, "onSaveInstanceState(...)");
        this.savedStateRegistryController.m20407e(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        m20244e().m3729j(AbstractC0702l.a.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        m20244e().m3729j(AbstractC0702l.a.ON_DESTROY);
        this._lifecycleRegistry = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int layoutResID) {
        m20246h();
        super.setContentView(layoutResID);
    }

    @Override // android.app.Dialog
    public void setContentView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        m20246h();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(@NotNull View view, @Nullable ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(view, "view");
        m20246h();
        super.setContentView(view, params);
    }
}
