package p481ul;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.p637lifecycle.C0718t;
import bh.C1306s0;
import com.github.luben.zstd.BuildConfig;
import com.roblox.protocols.calling.CallingHandler;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p089e.C3995u0;
import p089e.C4000x;
import p140fu.C5447c;
import p204j.ActivityC6690b;
import p420rh.C10721a;
import p634zt.C13947o;
import p634zt.InterfaceC13929b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7245a;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.InterfaceC7259h;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ul.m0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, m29992d2 = {"Lul/m0;", "Lj/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", BuildConfig.FLAVOR, "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "K1", "Lul/a;", "call", "J1", "(Lul/a;)V", BuildConfig.FLAVOR, "E", "Ljava/lang/String;", "callId", "Lav/d2;", "F", "Lav/d2;", "following", "Lrh/a;", "G", "Lrh/a;", "binding", "H", "a", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class ActivityC11781m0 extends ActivityC6690b {

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @Nullable
    public String callId;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @Nullable
    public InterfaceC0965d2 following;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public C10721a binding;

    /* JADX INFO: renamed from: ul.m0$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lul/m0$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "callId", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Intent m45623a(@NotNull Context context, @NotNull String callId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(callId, "callId");
            Intent intentAddFlags = new Intent(context, (Class<?>) ActivityC11781m0.class).putExtra("com.roblox.protocols.calling.CALL_ID", callId).addFlags(268435456);
            Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
            return intentAddFlags;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: ul.m0$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.protocols.calling.CallingRingActivity$show$1", m26366f = "CallingRingActivity.kt", m26367l = {69}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f43156t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ String f43157u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ ActivityC11781m0 f43158v;

        /* JADX INFO: renamed from: ul.m0$b$a */
        @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lul/a;", "it", BuildConfig.FLAVOR, "<anonymous>", "(Lul/a;)Z"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.roblox.protocols.calling.CallingRingActivity$show$1$1", m26366f = "CallingRingActivity.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class a extends AbstractC6016m implements Function2<ActiveCall, InterfaceC4681b<? super Boolean>, Object> {

            /* JADX INFO: renamed from: t */
            public int f43159t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f43160u;

            public a(InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                a aVar = new a(interfaceC4681b);
                aVar.f43160u = obj;
                return aVar;
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                ActiveCall activeCall = (ActiveCall) this.f43160u;
                C5447c.m24843e();
                if (this.f43159t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return C6005b.m26361a(activeCall.m45571l());
            }

            @Override // p638kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ActiveCall activeCall, InterfaceC4681b<? super Boolean> interfaceC4681b) {
                return ((a) create(activeCall, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX INFO: renamed from: ul.m0$b$b, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class C14239b implements InterfaceC3922i, InterfaceC7259h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ActivityC11781m0 f43161a;

            public C14239b(ActivityC11781m0 activityC11781m0) {
                this.f43161a = activityC11781m0;
            }

            @Override // p638kotlin.jvm.internal.InterfaceC7259h
            /* JADX INFO: renamed from: b */
            public final InterfaceC13929b<?> mo295b() {
                return new C7245a(2, this.f43161a, ActivityC11781m0.class, "render", "render(Lcom/roblox/protocols/calling/ActiveCall;)V", 4);
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(ActiveCall activeCall, InterfaceC4681b<? super Unit> interfaceC4681b) {
                Object objM45625p = b.m45625p(this.f43161a, activeCall, interfaceC4681b);
                return objM45625p == C5447c.m24843e() ? objM45625p : Unit.f28062a;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof InterfaceC3922i) && (obj instanceof InterfaceC7259h)) {
                    return Intrinsics.m30301c(mo295b(), ((InterfaceC7259h) obj).mo295b());
                }
                return false;
            }

            public final int hashCode() {
                return mo295b().hashCode();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, ActivityC11781m0 activityC11781m0, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f43157u = str;
            this.f43158v = activityC11781m0;
        }

        /* JADX INFO: renamed from: p */
        public static final /* synthetic */ Object m45625p(ActivityC11781m0 activityC11781m0, ActiveCall activeCall, InterfaceC4681b interfaceC4681b) {
            activityC11781m0.m45621J1(activeCall);
            return Unit.f28062a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new b(this.f43157u, this.f43158v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f43156t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3920h interfaceC3920hM19993O = C3924j.m19993O(C11762d.f43084a.m45584g(this.f43157u), new a(null));
                C14239b c14239b = new C14239b(this.f43158v);
                this.f43156t = 1;
                if (interfaceC3920hM19993O.collect(c14239b, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            this.f43158v.finish();
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: H1 */
    public static final void m45619H1(ActivityC11781m0 activityC11781m0, View view) {
        String str = activityC11781m0.callId;
        if (str != null) {
            CallingHandler.INSTANCE.answerCall$NativeShell_googleProdRelease(str);
        }
        activityC11781m0.finish();
    }

    /* JADX INFO: renamed from: I1 */
    public static final void m45620I1(ActivityC11781m0 activityC11781m0, View view) {
        String str = activityC11781m0.callId;
        if (str != null) {
            CallingHandler.INSTANCE.declineCall$NativeShell_googleProdRelease(str);
        }
        activityC11781m0.finish();
    }

    /* JADX INFO: renamed from: J1 */
    public final void m45621J1(ActiveCall call) {
        C10721a c10721a = this.binding;
        C10721a c10721a2 = null;
        if (c10721a == null) {
            Intrinsics.m30319u("binding");
            c10721a = null;
        }
        c10721a.f39753g.setText(C11758b.m45574a(this, call.getCallerName()));
        C10721a c10721a3 = this.binding;
        if (c10721a3 == null) {
            Intrinsics.m30319u("binding");
        } else {
            c10721a2 = c10721a3;
        }
        c10721a2.f39750d.setImageBitmap(call.getCallerAvatar());
    }

    /* JADX INFO: renamed from: K1 */
    public final void m45622K1(Intent intent) {
        String stringExtra = intent.getStringExtra("com.roblox.protocols.calling.CALL_ID");
        this.callId = stringExtra;
        InterfaceC0965d2 interfaceC0965d2 = this.following;
        if (interfaceC0965d2 != null) {
            InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
        }
        if (stringExtra == null) {
            finish();
        } else {
            this.following = C0997k.m5804d(C0718t.m3722a(this), null, null, new b(stringExtra, this, null), 3, null);
        }
    }

    @Override // p121f4.ActivityC4929v, p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        setTheme(C1306s0.f5519a);
        super.onCreate(savedInstanceState);
        C3995u0.Companion companion = C3995u0.INSTANCE;
        C4000x.m20250b(this, C3995u0.Companion.m20232d(companion, 0, 0, null, 4, null), C3995u0.Companion.m20232d(companion, 0, 0, null, 4, null));
        if (Build.VERSION.SDK_INT >= 27) {
            setShowWhenLocked(true);
            setTurnScreenOn(true);
        } else {
            getWindow().addFlags(2621440);
        }
        C10721a c10721aM42205c = C10721a.m42205c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(c10721aM42205c, "inflate(...)");
        this.binding = c10721aM42205c;
        C10721a c10721a = null;
        if (c10721aM42205c == null) {
            Intrinsics.m30319u("binding");
            c10721aM42205c = null;
        }
        setContentView(c10721aM42205c.getRoot());
        C10721a c10721a2 = this.binding;
        if (c10721a2 == null) {
            Intrinsics.m30319u("binding");
            c10721a2 = null;
        }
        c10721a2.f39750d.setClipToOutline(true);
        C10721a c10721a3 = this.binding;
        if (c10721a3 == null) {
            Intrinsics.m30319u("binding");
            c10721a3 = null;
        }
        c10721a3.f39748b.setOnClickListener(new View.OnClickListener() { // from class: ul.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivityC11781m0.m45619H1(this.f43148a, view);
            }
        });
        C10721a c10721a4 = this.binding;
        if (c10721a4 == null) {
            Intrinsics.m30319u("binding");
        } else {
            c10721a = c10721a4;
        }
        c10721a.f39749c.setOnClickListener(new View.OnClickListener() { // from class: ul.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivityC11781m0.m45620I1(this.f43150a, view);
            }
        });
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        m45622K1(intent);
    }

    @Override // p089e.ActivityC3984p, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        m45622K1(intent);
    }
}
