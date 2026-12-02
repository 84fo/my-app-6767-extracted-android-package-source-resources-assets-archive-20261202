package p426rn;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p089e.C3985p0;
import p089e.InterfaceC3989r0;
import p313nn.C8787d;
import p313nn.C8789e;
import p313nn.C8790e0;
import p313nn.C8792f0;
import p313nn.InterfaceC8788d0;
import p313nn.ViewEnvironment;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rn.j */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014H\u0014¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m29992d2 = {"Lrn/j;", "Lrn/g;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", BuildConfig.FLAVOR, "defStyle", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/view/View;", "view", "Landroid/app/Dialog;", "g", "(Landroid/view/View;)Landroid/app/Dialog;", "initialModalRendering", "Lnn/z;", "initialViewEnvironment", "Lrn/g$a;", "b", "(Ljava/lang/Object;Lnn/z;)Lrn/g$a;", "dialogRef", BuildConfig.FLAVOR, "d", "(Lrn/g$a;)V", "e", "a", "wf1-container-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public class C10785j extends AbstractC10782g<Object> {

    /* JADX INFO: renamed from: rn.j$b */
    @Metadata(m29991d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m29992d2 = {BuildConfig.FLAVOR, "b", "()V"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class b extends AbstractC7267m implements Function0<Unit> {

        /* JADX INFO: renamed from: i */
        public static final b f39898i = new b();

        public b() {
            super(0);
        }

        /* JADX INFO: renamed from: b */
        public final void m42423b() {
        }

        @Override // p638kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m42423b();
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: rn.j$c */
    @Metadata(m29991d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m29992d2 = {BuildConfig.FLAVOR, "b", "()V"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class c extends AbstractC7267m implements Function0<Unit> {

        /* JADX INFO: renamed from: i */
        public static final c f39899i = new c();

        public c() {
            super(0);
        }

        /* JADX INFO: renamed from: b */
        public final void m42424b() {
        }

        @Override // p638kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m42424b();
            return Unit.f28062a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10785j(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m42422f(View view, DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        C3985p0 c3985p0Mo20180P;
        Intrinsics.checkNotNullParameter(view, "$view");
        if (i10 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        InterfaceC3989r0 interfaceC3989r0M36137b = C8789e.m36137b(context);
        if (interfaceC3989r0M36137b != null && (c3985p0Mo20180P = interfaceC3989r0M36137b.mo20180P()) != null && c3985p0Mo20180P.getHasEnabledCallbacks()) {
            c3985p0Mo20180P.m20220i();
        }
        return true;
    }

    @Override // p426rn.AbstractC10782g
    @NotNull
    /* JADX INFO: renamed from: b */
    public final AbstractC10782g.a<Object> mo42382b(@NotNull Object initialModalRendering, @NotNull ViewEnvironment initialViewEnvironment) {
        Intrinsics.checkNotNullParameter(initialModalRendering, "initialModalRendering");
        Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
        C8787d c8787d = new C8787d(initialModalRendering, false, b.f39898i, 2, null);
        InterfaceC8788d0 interfaceC8788d0 = (InterfaceC8788d0) initialViewEnvironment.m36206a(InterfaceC8788d0.INSTANCE);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "this.context");
        final View viewM36142d = C8790e0.m36142d(interfaceC8788d0, c8787d, initialViewEnvironment, context, this, null, 16, null);
        C8792f0.m36153h(viewM36142d);
        Dialog dialogMo18281g = mo18281g(viewM36142d);
        dialogMo18281g.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: rn.i
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                return C10785j.m42422f(viewM36142d, dialogInterface, i10, keyEvent);
            }
        });
        return new AbstractC10782g.a<>(initialModalRendering, initialViewEnvironment, dialogMo18281g, viewM36142d);
    }

    @Override // p426rn.AbstractC10782g
    /* JADX INFO: renamed from: d */
    public void mo42383d(@NotNull AbstractC10782g.a<Object> dialogRef) {
        Intrinsics.checkNotNullParameter(dialogRef, "dialogRef");
        C8787d c8787d = new C8787d(dialogRef.m42403f(), false, c.f39899i, 2, null);
        Object extra = dialogRef.getExtra();
        if (extra == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.View");
        }
        C8792f0.m36152g((View) extra, c8787d, dialogRef.getViewEnvironment());
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public Dialog mo18281g(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Dialog dialog = new Dialog(getContext());
        dialog.setCancelable(false);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        Intrinsics.checkNotNull(window);
        window.setLayout(-2, -2);
        Window window2 = dialog.getWindow();
        Intrinsics.checkNotNull(window2);
        window2.setBackgroundDrawable(null);
        return dialog;
    }
}
