package am;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.app.DialogInterfaceC0220a;
import backtraceio.library.services.BacktraceMetrics;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.roblox.protocols.systemdialogplatforminterface.generated.ISystemDialogCallback;
import com.roblox.protocols.systemdialogplatforminterface.generated.SystemDialogContext;
import com.roblox.protocols.systemdialogplatforminterface.generated.SystemDialogRequest;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p340ok.C9721q;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: am.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\u001dR\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, m29992d2 = {"Lam/a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "id", "Lcom/roblox/protocols/systemdialogplatforminterface/generated/ISystemDialogCallback;", "callback", "<init>", "(JLcom/roblox/protocols/systemdialogplatforminterface/generated/ISystemDialogCallback;)V", "Lcom/roblox/protocols/systemdialogplatforminterface/generated/SystemDialogRequest;", "request", "Landroid/app/Activity;", "activity", BuildConfig.FLAVOR, "a", "(Lcom/roblox/protocols/systemdialogplatforminterface/generated/SystemDialogRequest;Landroid/app/Activity;)V", "c", "(Leu/b;)Ljava/lang/Object;", "b", "()V", "J", "e", "()J", "Lcom/roblox/protocols/systemdialogplatforminterface/generated/ISystemDialogCallback;", "d", "()Lcom/roblox/protocols/systemdialogplatforminterface/generated/ISystemDialogCallback;", BuildConfig.FLAVOR, "Ljava/lang/String;", "TAG", BuildConfig.FLAVOR, "I", "MAX_PROGRESS_VALUE", "PROGRESS_DELAY", "Lav/p0;", "f", "Lav/p0;", "DIALOG_SCOPE", "Landroidx/appcompat/app/a;", "g", "Landroidx/appcompat/app/a;", "dialog", "Landroid/widget/ProgressBar;", "h", "Landroid/widget/ProgressBar;", "progressBar", "i", "progressDeltaInSeconds", "Lav/d2;", "j", "Lav/d2;", "timerJob", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C0206a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ISystemDialogCallback callback;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int MAX_PROGRESS_VALUE;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final long PROGRESS_DELAY;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 DIALOG_SCOPE;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public DialogInterfaceC0220a dialog;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public ProgressBar progressBar;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int progressDeltaInSeconds;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public InterfaceC0965d2 timerJob;

    /* JADX INFO: renamed from: am.a$a */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"am/a$a", "Landroid/content/DialogInterface$OnClickListener;", "Landroid/content/DialogInterface;", "dialog", BuildConfig.FLAVOR, "which", BuildConfig.FLAVOR, "onClick", "(Landroid/content/DialogInterface;I)V", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ISystemDialogCallback callback = C0206a.this.getCallback();
            if (callback != null) {
                callback.onOkClicked(new SystemDialogContext(C0206a.this.getId(), false));
            }
            C0206a.this.m684b();
        }
    }

    /* JADX INFO: renamed from: am.a$b */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"am/a$b", "Landroid/content/DialogInterface$OnClickListener;", "Landroid/content/DialogInterface;", "dialog", BuildConfig.FLAVOR, "which", BuildConfig.FLAVOR, "onClick", "(Landroid/content/DialogInterface;I)V", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ISystemDialogCallback callback = C0206a.this.getCallback();
            if (callback != null) {
                callback.onCancelClicked(new SystemDialogContext(C0206a.this.getId(), false));
            }
            C0206a.this.m684b();
        }
    }

    /* JADX INFO: renamed from: am.a$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.protocols.systemdialog.BlockingDialog$create$3", m26366f = "BlockingDialog.kt", m26367l = {91}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f641t;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C0206a.this.new c(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f641t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C0206a c0206a = C0206a.this;
                this.f641t = 1;
                if (c0206a.m685c(this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: am.a$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.protocols.systemdialog.BlockingDialog", m26366f = "BlockingDialog.kt", m26367l = {MlKitException.MODEL_INCOMPATIBLE_WITH_TFLITE}, m26368m = "executeTimer", m26369v = 1)
    public static final class d extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public int f643t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f644u;

        /* JADX INFO: renamed from: w */
        public int f646w;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f644u = obj;
            this.f646w |= Integer.MIN_VALUE;
            return C0206a.this.m685c(this);
        }
    }

    public C0206a(long j10, @NotNull ISystemDialogCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.id = j10;
        this.callback = callback;
        this.TAG = "rbx.BlockingDialog";
        this.MAX_PROGRESS_VALUE = BacktraceMetrics.defaultTimeBetweenRetriesMs;
        this.PROGRESS_DELAY = 1000L;
        this.DIALOG_SCOPE = C1025q0.m5911a(C0979g1.m5661a());
        this.progressDeltaInSeconds = BacktraceMetrics.defaultTimeBetweenRetriesMs;
    }

    /* JADX INFO: renamed from: a */
    public final void m683a(@NotNull SystemDialogRequest request, @NotNull Activity activity) {
        LinearLayout linearLayout;
        DialogInterfaceC0220a dialogInterfaceC0220a;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(activity, "activity");
        DialogInterfaceC0220a.a aVar = new DialogInterfaceC0220a.a(activity);
        aVar.m800q(request.getTitle());
        aVar.m791h(request.getMessage());
        aVar.m787d(false);
        String okText = request.getOkText();
        Intrinsics.checkNotNullExpressionValue(okText, "getOkText(...)");
        if (okText.length() != 0) {
            aVar.m797n(request.getOkText(), new a());
        }
        String cancelText = request.getCancelText();
        Intrinsics.checkNotNullExpressionValue(cancelText, "getCancelText(...)");
        if (cancelText.length() != 0) {
            aVar.m797n(request.getCancelText(), new b());
        }
        if (request.getShowProgressBar()) {
            this.progressDeltaInSeconds = request.getBlockTimeInSeconds() > 0 ? (int) (((long) this.MAX_PROGRESS_VALUE) / request.getBlockTimeInSeconds()) : this.MAX_PROGRESS_VALUE;
            ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleHorizontal);
            this.progressBar = progressBar;
            progressBar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            ProgressBar progressBar2 = this.progressBar;
            if (progressBar2 != null) {
                progressBar2.setMin(0);
            }
            ProgressBar progressBar3 = this.progressBar;
            if (progressBar3 != null) {
                progressBar3.setMax(this.MAX_PROGRESS_VALUE);
            }
            ProgressBar progressBar4 = this.progressBar;
            if (progressBar4 != null) {
                progressBar4.setProgress(0);
            }
            linearLayout = new LinearLayout(activity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(17);
            linearLayout.addView(this.progressBar);
        } else {
            linearLayout = null;
        }
        DialogInterfaceC0220a dialogInterfaceC0220aM784a = aVar.m784a();
        this.dialog = dialogInterfaceC0220aM784a;
        if (dialogInterfaceC0220aM784a != null) {
            dialogInterfaceC0220aM784a.setCanceledOnTouchOutside(false);
        }
        if (linearLayout != null && (dialogInterfaceC0220a = this.dialog) != null) {
            dialogInterfaceC0220a.m782v(linearLayout);
        }
        DialogInterfaceC0220a dialogInterfaceC0220a2 = this.dialog;
        if (dialogInterfaceC0220a2 != null) {
            dialogInterfaceC0220a2.show();
        }
        ISystemDialogCallback iSystemDialogCallback = this.callback;
        if (iSystemDialogCallback != null) {
            iSystemDialogCallback.onOpened(new SystemDialogContext(this.id, false));
        }
        this.timerJob = this.progressBar != null ? C0997k.m5804d(this.DIALOG_SCOPE, null, null, new c(null), 3, null) : null;
    }

    /* JADX INFO: renamed from: b */
    public final void m684b() {
        long j10 = this.id;
        if (j10 < 0) {
            return;
        }
        C9721q.m38948h(this.TAG, "Dismiss blocking dialog [" + j10 + "].");
        InterfaceC0965d2 interfaceC0965d2 = this.timerJob;
        if (interfaceC0965d2 != null) {
            InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
        }
        this.timerJob = null;
        DialogInterfaceC0220a dialogInterfaceC0220a = this.dialog;
        if (dialogInterfaceC0220a != null) {
            dialogInterfaceC0220a.dismiss();
        }
        this.dialog = null;
        ISystemDialogCallback iSystemDialogCallback = this.callback;
        if (iSystemDialogCallback != null) {
            iSystemDialogCallback.onClosed(new SystemDialogContext(this.id, true));
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0048 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0046 -> B:20:0x0049). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    /* JADX INFO: renamed from: c */
    public final java.lang.Object m685c(@org.jetbrains.annotations.NotNull eu.InterfaceC4681b<? super p638kotlin.Unit> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof am.C0206a.d
            if (r0 == 0) goto L13
            r0 = r10
            am.a$d r0 = (am.C0206a.d) r0
            int r1 = r0.f646w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f646w = r1
            goto L18
        L13:
            am.a$d r0 = new am.a$d
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f644u
            java.lang.Object r1 = p140fu.C5447c.m24843e()
            int r2 = r0.f646w
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            int r2 = r0.f643t
            p634zt.C13947o.m52701b(r10)
            goto L49
        L2b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L33:
            p634zt.C13947o.m52701b(r10)
            r10 = 0
            r2 = r10
        L38:
            int r10 = r9.MAX_PROGRESS_VALUE
            if (r2 >= r10) goto L7b
            long r4 = r9.PROGRESS_DELAY
            r0.f643t = r2
            r0.f646w = r3
            java.lang.Object r10 = p019av.C1061z0.m5964b(r4, r0)
            if (r10 != r1) goto L49
            return r1
        L49:
            int r10 = r9.progressDeltaInSeconds
            int r2 = r2 + r10
            android.widget.ProgressBar r10 = r9.progressBar
            if (r10 == 0) goto L53
            r10.setProgress(r2)
        L53:
            java.lang.String r10 = r9.TAG
            long r4 = r9.id
            int r6 = r2 / 100
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "Block dialog ["
            r7.append(r8)
            r7.append(r4)
            java.lang.String r4 = "] progress at "
            r7.append(r4)
            r7.append(r6)
            java.lang.String r4 = "%."
            r7.append(r4)
            java.lang.String r4 = r7.toString()
            p340ok.C9721q.m38948h(r10, r4)
            goto L38
        L7b:
            r9.m684b()
            kotlin.Unit r10 = p638kotlin.Unit.f28062a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: am.C0206a.m685c(eu.b):java.lang.Object");
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final ISystemDialogCallback getCallback() {
        return this.callback;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getId() {
        return this.id;
    }
}
