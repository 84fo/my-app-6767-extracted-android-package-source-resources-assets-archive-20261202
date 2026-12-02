package p337oh;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.appcompat.app.DialogInterfaceC0220a;
import bh.C1303r0;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: oh.f */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m29992d2 = {"Loh/f;", "Loh/i;", "Landroid/app/Activity;", "activity", "Lkotlin/Function0;", BuildConfig.FLAVOR, "message", "Lkotlin/Function1;", "Loh/i$a;", BuildConfig.FLAVOR, "shouldShowDialog", BuildConfig.FLAVOR, "startUpgrade", "<init>", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", Payload.TYPE, "a", "(Loh/i$a;)V", "Landroid/app/Activity;", "b", "Lkotlin/jvm/functions/Function0;", "c", "Lkotlin/jvm/functions/Function1;", "d", "Landroidx/appcompat/app/a;", "e", "Landroidx/appcompat/app/a;", "dialog", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9692f implements InterfaceC9695i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Activity activity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<String> message;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<InterfaceC9695i.a, Boolean> shouldShowDialog;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> startUpgrade;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public DialogInterfaceC0220a dialog;

    /* JADX INFO: renamed from: oh.f$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f36501a;

        static {
            int[] iArr = new int[InterfaceC9695i.a.values().length];
            try {
                iArr[InterfaceC9695i.a.Optional.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC9695i.a.Required.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC9695i.a.NewApp.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f36501a = iArr;
        }
    }

    /* JADX INFO: renamed from: oh.f$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            C9692f.this.startUpgrade.invoke();
            DialogInterfaceC0220a dialogInterfaceC0220a = C9692f.this.dialog;
            if (dialogInterfaceC0220a != null) {
                dialogInterfaceC0220a.dismiss();
            }
            C9692f.this.dialog = null;
        }
    }

    /* JADX INFO: renamed from: oh.f$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            C9692f.this.startUpgrade.invoke();
            C9692f.this.mo38880a(InterfaceC9695i.a.Required);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C9692f(@NotNull Activity activity, @NotNull Function0<String> message, @NotNull Function1<? super InterfaceC9695i.a, Boolean> shouldShowDialog, @NotNull Function0<Unit> startUpgrade) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(shouldShowDialog, "shouldShowDialog");
        Intrinsics.checkNotNullParameter(startUpgrade, "startUpgrade");
        this.activity = activity;
        this.message = message;
        this.shouldShowDialog = shouldShowDialog;
        this.startUpgrade = startUpgrade;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m38875d(InterfaceC9695i.a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static final void m38879h(C9692f c9692f, InterfaceC9695i.a aVar) {
        DialogInterfaceC0220a dialogInterfaceC0220aM801r;
        DialogInterfaceC0220a dialogInterfaceC0220a = c9692f.dialog;
        if (dialogInterfaceC0220a != null) {
            C9694h.m38884d(dialogInterfaceC0220a);
        }
        if (c9692f.shouldShowDialog.invoke(aVar).booleanValue()) {
            int i10 = a.f36501a[aVar.ordinal()];
            if (i10 == 1) {
                Activity activity = c9692f.activity;
                dialogInterfaceC0220aM801r = new DialogInterfaceC0220a.a(activity).m799p(C1303r0.f5473m).m791h(c9692f.message.invoke()).m796m(C1303r0.f5464j, c9692f.new b()).m787d(false).m801r();
                Intrinsics.checkNotNullExpressionValue(dialogInterfaceC0220aM801r, "show(...)");
            } else if (i10 == 2) {
                Activity activity2 = c9692f.activity;
                dialogInterfaceC0220aM801r = new DialogInterfaceC0220a.a(activity2).m799p(C1303r0.f5473m).m791h(c9692f.message.invoke()).m796m(C1303r0.f5464j, c9692f.new c()).m787d(false).m801r();
                Intrinsics.checkNotNullExpressionValue(dialogInterfaceC0220aM801r, "show(...)");
            } else {
                if (i10 != 3) {
                    throw new C13944l();
                }
                dialogInterfaceC0220aM801r = C9694h.m38885e(c9692f.activity);
            }
        } else {
            c9692f.startUpgrade.invoke();
            Unit unit = Unit.f28062a;
            dialogInterfaceC0220aM801r = null;
        }
        c9692f.dialog = dialogInterfaceC0220aM801r;
    }

    @Override // p337oh.InterfaceC9695i
    /* JADX INFO: renamed from: a */
    public void mo38880a(@NotNull final InterfaceC9695i.a type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.activity.runOnUiThread(new Runnable() { // from class: oh.e
            @Override // java.lang.Runnable
            public final void run() {
                C9692f.m38879h(this.f36494a, type);
            }
        });
    }

    public /* synthetic */ C9692f(Activity activity, Function0 function0, Function1 function1, Function0 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, function0, (i10 & 4) != 0 ? new Function1() { // from class: oh.d
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C9692f.m38875d((InterfaceC9695i.a) obj));
            }
        } : function1, function2);
    }
}
