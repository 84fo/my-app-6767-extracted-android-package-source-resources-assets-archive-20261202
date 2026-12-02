package p426rn;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.app.DialogInterfaceC0220a;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p313nn.C8791f;
import p313nn.C8792f0;
import p313nn.InterfaceC8784b0;
import p313nn.ViewEnvironment;
import p369pu.InterfaceC10126o;
import p393qn.C10286a;
import p575xu.InterfaceC12969c;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rn.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001d\u001eB;\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0003\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u0007*\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, m29992d2 = {"Lrn/c;", "Lrn/g;", "Lrn/e;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", BuildConfig.FLAVOR, "defStyle", "defStyleRes", "dialogThemeResId", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;III)V", "initialModalRendering", "Lnn/z;", "initialViewEnvironment", "Lrn/g$a;", "g", "(Lrn/e;Lnn/z;)Lrn/g$a;", "dialogRef", BuildConfig.FLAVOR, "d", "(Lrn/g$a;)V", "Lrn/e$a;", "h", "(Lrn/e$a;)I", "e", "I", "f", "a", "b", "wf1-container-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C10778c extends AbstractC10782g<AlertScreen> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int dialogThemeResId;

    /* JADX INFO: renamed from: rn.c$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J8\u0010\r\u001a\u00020\f2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0012\u001a\u000e\u0012\n\b\u0000\u0012\u0006\u0012\u0002\b\u00030\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Lrn/c$b;", "Lnn/b0;", "Lrn/d;", "<init>", "()V", "initialRendering", "Lnn/z;", "initialViewEnvironment", "Landroid/content/Context;", "contextForNewView", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "b", "(Lrn/d;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "Lxu/c;", "getType", "()Lxu/c;", Payload.TYPE, "wf1-container-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class Companion implements InterfaceC8784b0<AlertContainerScreen<?>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ a f39862a;

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public View mo16600a(@NotNull AlertContainerScreen<?> initialRendering, @NotNull ViewEnvironment initialViewEnvironment, @NotNull Context contextForNewView, @Nullable ViewGroup container) {
            Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
            Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
            Intrinsics.checkNotNullParameter(contextForNewView, "contextForNewView");
            return this.f39862a.mo16600a(initialRendering, initialViewEnvironment, contextForNewView, container);
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        public InterfaceC12969c<? super AlertContainerScreen<?>> getType() {
            return this.f39862a.getType();
        }

        public Companion() {
            this.f39862a = new a(0, 1, null);
        }
    }

    /* JADX INFO: renamed from: rn.c$c */
    @Metadata(m29993k = 3, m29994mv = {1, 6, 0}, m29996xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39863a;

        static {
            int[] iArr = new int[AlertScreen.a.values().length];
            iArr[AlertScreen.a.POSITIVE.ordinal()] = 1;
            iArr[AlertScreen.a.NEGATIVE.ordinal()] = 2;
            iArr[AlertScreen.a.NEUTRAL.ordinal()] = 3;
            f39863a = iArr;
        }
    }

    public /* synthetic */ C10778c(Context context, AttributeSet attributeSet, int i10, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i10, (i13 & 8) != 0 ? 0 : i11, (i13 & 16) != 0 ? 0 : i12);
    }

    /* JADX INFO: renamed from: i */
    public static final void m42380i(AlertScreen rendering, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(rendering, "$rendering");
        rendering.m42393d().invoke(AlertScreen.b.C14213b.f39876a);
    }

    /* JADX INFO: renamed from: j */
    public static final void m42381j(AlertScreen rendering, AlertScreen.a button, DialogInterface dialogInterface, int i10) {
        Intrinsics.checkNotNullParameter(rendering, "$rendering");
        Intrinsics.checkNotNullParameter(button, "$button");
        rendering.m42393d().invoke(new AlertScreen.b.ButtonClicked(button));
    }

    @Override // p426rn.AbstractC10782g
    /* JADX INFO: renamed from: d */
    public void mo42383d(@NotNull AbstractC10782g.a<AlertScreen> dialogRef) {
        Unit unit;
        Button buttonM778p;
        Intrinsics.checkNotNullParameter(dialogRef, "dialogRef");
        DialogInterfaceC0220a dialogInterfaceC0220a = (DialogInterfaceC0220a) dialogRef.getDialog();
        final AlertScreen alertScreenM42403f = dialogRef.m42403f();
        int i10 = 0;
        if (alertScreenM42403f.getCancelable()) {
            dialogInterfaceC0220a.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: rn.a
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    C10778c.m42380i(alertScreenM42403f, dialogInterface);
                }
            });
            dialogInterfaceC0220a.setCancelable(true);
        } else {
            dialogInterfaceC0220a.setCancelable(false);
        }
        AlertScreen.a[] aVarArrValues = AlertScreen.a.values();
        int length = aVarArrValues.length;
        while (i10 < length) {
            final AlertScreen.a aVar = aVarArrValues[i10];
            i10++;
            String str = alertScreenM42403f.m42390a().get(aVar);
            if (str == null) {
                unit = null;
            } else {
                dialogInterfaceC0220a.m780t(m42385h(aVar), str, new DialogInterface.OnClickListener() { // from class: rn.b
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        C10778c.m42381j(alertScreenM42403f, aVar, dialogInterface, i11);
                    }
                });
                unit = Unit.f28062a;
            }
            if (unit == null && (buttonM778p = dialogInterfaceC0220a.m778p(m42385h(aVar))) != null) {
                buttonM778p.setVisibility(4);
            }
        }
        dialogInterfaceC0220a.m781u(alertScreenM42403f.getMessage());
        dialogInterfaceC0220a.setTitle(alertScreenM42403f.getTitle());
    }

    @Override // p426rn.AbstractC10782g
    @NotNull
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public AbstractC10782g.a<AlertScreen> mo42382b(@NotNull AlertScreen initialModalRendering, @NotNull ViewEnvironment initialViewEnvironment) {
        Intrinsics.checkNotNullParameter(initialModalRendering, "initialModalRendering");
        Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
        DialogInterfaceC0220a dialogInterfaceC0220aM784a = new DialogInterfaceC0220a.a(getContext(), this.dialogThemeResId).m784a();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC0220aM784a, "Builder(context, dialogThemeResId)\n      .create()");
        AbstractC10782g.a<AlertScreen> aVar = new AbstractC10782g.a<>(initialModalRendering, initialViewEnvironment, dialogInterfaceC0220aM784a, null, 8, null);
        mo42383d(aVar);
        return aVar;
    }

    /* JADX INFO: renamed from: h */
    public final int m42385h(AlertScreen.a aVar) {
        int i10 = c.f39863a[aVar.ordinal()];
        if (i10 == 1) {
            return -1;
        }
        if (i10 == 2) {
            return -2;
        }
        if (i10 == 3) {
            return -3;
        }
        throw new C13944l();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10778c(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11, int i12) {
        super(context, attributeSet, i10, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dialogThemeResId = i12;
    }

    /* JADX INFO: renamed from: rn.c$a */
    @Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0011\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J8\u0010\u000f\u001a\u00020\u000e2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R \u0010\u0016\u001a\u000e\u0012\n\b\u0000\u0012\u0006\u0012\u0002\b\u00030\u00020\u00138\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m29992d2 = {"Lrn/c$a;", "Lnn/b0;", "Lrn/d;", BuildConfig.FLAVOR, "dialogThemeResId", "<init>", "(I)V", "initialRendering", "Lnn/z;", "initialViewEnvironment", "Landroid/content/Context;", "contextForNewView", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "b", "(Lrn/d;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "a", "I", "Lxu/c;", "getType", "()Lxu/c;", Payload.TYPE, "wf1-container-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class a implements InterfaceC8784b0<AlertContainerScreen<?>> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int dialogThemeResId;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C8791f<AlertContainerScreen<?>> f39860b;

        /* JADX INFO: renamed from: rn.c$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b2\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, m29992d2 = {"Lrn/d;", "initialRendering", "Lnn/z;", "initialEnv", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "<anonymous parameter 3>", "Landroid/view/View;", "a", "(Lrn/d;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;"}, m29993k = 3, m29994mv = {1, 6, 0})
        public static final class C14211a extends AbstractC7267m implements InterfaceC10126o<AlertContainerScreen<?>, ViewEnvironment, Context, ViewGroup, View> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f39861i;

            /* JADX INFO: renamed from: rn.c$a$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {1, 6, 0}, m29996xi = 48)
            public /* synthetic */ class C14212a extends C7265k implements Function2<InterfaceC10781f<?, ? extends AlertScreen>, ViewEnvironment, Unit> {
                public C14212a(Object obj) {
                    super(2, obj, C10778c.class, "update", "update(Lcom/squareup/workflow1/ui/modal/HasModals;Lcom/squareup/workflow1/ui/ViewEnvironment;)V", 0);
                }

                /* JADX INFO: renamed from: d */
                public final void m42388d(@NotNull InterfaceC10781f<?, AlertScreen> p8, @NotNull ViewEnvironment p10) {
                    Intrinsics.checkNotNullParameter(p8, "p0");
                    Intrinsics.checkNotNullParameter(p10, "p1");
                    ((C10778c) this.receiver).m42397c(p8, p10);
                }

                @Override // p638kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10781f<?, ? extends AlertScreen> interfaceC10781f, ViewEnvironment viewEnvironment) {
                    m42388d(interfaceC10781f, viewEnvironment);
                    return Unit.f28062a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C14211a(int i10) {
                super(4);
                this.f39861i = i10;
            }

            @Override // p369pu.InterfaceC10126o
            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final View mo16603e(@NotNull AlertContainerScreen<?> initialRendering, @NotNull ViewEnvironment initialEnv, @NotNull Context context, @Nullable ViewGroup viewGroup) {
                Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
                Intrinsics.checkNotNullParameter(initialEnv, "initialEnv");
                Intrinsics.checkNotNullParameter(context, "context");
                C10778c c10778c = new C10778c(context, null, 0, 0, this.f39861i, 14, null);
                c10778c.setId(C10286a.f38871b);
                c10778c.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                C8792f0.m36146a(c10778c, initialRendering, initialEnv, new C14212a(c10778c));
                return c10778c;
            }
        }

        public a(int i10) {
            this.dialogThemeResId = i10;
            this.f39860b = new C8791f<>(C7252d0.m30323b(AlertContainerScreen.class), new C14211a(i10));
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public View mo16600a(@NotNull AlertContainerScreen<?> initialRendering, @NotNull ViewEnvironment initialViewEnvironment, @NotNull Context contextForNewView, @Nullable ViewGroup container) {
            Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
            Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
            Intrinsics.checkNotNullParameter(contextForNewView, "contextForNewView");
            return this.f39860b.mo16600a(initialRendering, initialViewEnvironment, contextForNewView, container);
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        public InterfaceC12969c<? super AlertContainerScreen<?>> getType() {
            return this.f39860b.getType();
        }

        public /* synthetic */ a(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 0 : i10);
        }
    }
}
