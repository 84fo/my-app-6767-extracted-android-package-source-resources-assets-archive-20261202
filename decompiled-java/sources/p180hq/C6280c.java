package p180hq;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.p637lifecycle.C0677a1;
import androidx.p637lifecycle.C0680b1;
import androidx.p637lifecycle.C0703l0;
import androidx.p637lifecycle.C0718t;
import androidx.p637lifecycle.InterfaceC0683c1;
import androidx.p637lifecycle.InterfaceC0698j;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import cr.AbstractC3445c;
import cr.C3446d;
import eu.InterfaceC4681b;
import gq.C5992b;
import gq.C5993c;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import iq.C6660l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3922i;
import p089e.AbstractC3979m0;
import p089e.C3985p0;
import p121f4.AbstractC4908k0;
import p121f4.AbstractC4926t0;
import p121f4.C4886b0;
import p121f4.C4936y0;
import p121f4.ComponentCallbacksC4919q;
import p137fq.C5382n1;
import p137fq.C5412x1;
import p137fq.CheckRequestPermissionRationaleStateView;
import p137fq.EnumC5381n0;
import p137fq.EnumC5397s1;
import p137fq.PermissionState;
import p140fu.C5447c;
import p204j.ActivityC6690b;
import p235k2.C6947b;
import p263l4.CreationExtras;
import p369pu.InterfaceC10125n;
import p571xq.C12928g;
import p602yq.C13363b;
import p602yq.C13364c;
import p634zt.C13933d;
import p634zt.C13941i;
import p634zt.C13944l;
import p634zt.C13947o;
import p634zt.EnumC13943k;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: hq.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 $2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003%&'B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006("}, m29992d2 = {"Lhq/c;", "Lcr/c;", "Lgq/b;", "Liq/l$f;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", BuildConfig.FLAVOR, "e1", "(Landroid/view/View;Landroid/os/Bundle;)V", "rendering", "o2", "(Liq/l$f;)V", "Lhq/c$c;", "j0", "Lyq/c;", "l2", "()Lhq/c$c;", "args", "Lhq/f$a;", "k0", "Lhq/f$a;", "n2", "()Lhq/f$a;", "setViewModelFactory", "(Lhq/f$a;)V", "viewModelFactory", "Lhq/f;", "l0", "Lzt/h;", "m2", "()Lhq/f;", "viewModel", "m0", "b", "c", "d", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6280c extends AbstractC3445c<C5992b, C6660l.f> {

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    @NotNull
    public final C13364c args;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    public C6283f.a viewModelFactory;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h viewModel;

    /* JADX INFO: renamed from: hq.c$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C5992b> {

        /* JADX INFO: renamed from: a */
        public static final a f23931a = new a();

        public a() {
            super(3, C5992b.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/permissions/databinding/Pi2FragmentPermissionRequestBinding;", 0);
        }

        /* JADX INFO: renamed from: d */
        public final C5992b m27160d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            return C5992b.m26319c(p8, viewGroup, z10);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ C5992b invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return m27160d(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: hq.c$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lhq/c$b;", BuildConfig.FLAVOR, "<init>", "()V", "Lf4/k0;", "fragmentManager", BuildConfig.FLAVOR, "viewId", BuildConfig.FLAVOR, "requestId", "Lfq/n1$c;", "props", BuildConfig.FLAVOR, "a", "(Lf4/k0;ILjava/lang/String;Lfq/n1$c;)V", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m27161a(@NotNull AbstractC4908k0 fragmentManager, int viewId, @NotNull String requestId, @NotNull C5382n1.Props props) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(props, "props");
            AbstractC4926t0 abstractC4926t0M23348r = fragmentManager.m23348r();
            abstractC4926t0M23348r.m23599b(viewId, C13363b.m50981a(new C6280c(), new c(requestId, props)), "Pi2PermissionRequestFragment");
            abstractC4926t0M23348r.mo23081i();
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: hq.c$c */
    @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0017¨\u0006\u0018"}, m29992d2 = {"Lhq/c$c;", "Landroid/os/Parcelable;", BuildConfig.FLAVOR, "requestId", "Lfq/n1$c;", "props", "<init>", "(Ljava/lang/String;Lfq/n1$c;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "b", "Lfq/n1$c;", "()Lfq/n1$c;", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String requestId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final C5382n1.Props props;

        /* JADX INFO: renamed from: hq.c$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<c> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final c createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new c(parcel.readString(), C5382n1.Props.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final c[] newArray(int i10) {
                return new c[i10];
            }
        }

        public c(@NotNull String requestId, @NotNull C5382n1.Props props) {
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(props, "props");
            this.requestId = requestId;
            this.props = props;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final C5382n1.Props getProps() {
            return this.props;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getRequestId() {
            return this.requestId;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.requestId);
            this.props.writeToParcel(dest, flags);
        }
    }

    /* JADX INFO: renamed from: hq.c$d */
    @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0017¨\u0006\u0018"}, m29992d2 = {"Lhq/c$d;", "Landroid/os/Parcelable;", BuildConfig.FLAVOR, "requestId", "Lfq/t1;", "permissionState", "<init>", "(Ljava/lang/String;Lfq/t1;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "b", "Lfq/t1;", "()Lfq/t1;", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class d implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String requestId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final PermissionState permissionState;

        /* JADX INFO: renamed from: hq.c$d$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final d createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new d(parcel.readString(), PermissionState.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d(@NotNull String requestId, @NotNull PermissionState permissionState) {
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(permissionState, "permissionState");
            this.requestId = requestId;
            this.permissionState = permissionState;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final PermissionState getPermissionState() {
            return this.permissionState;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getRequestId() {
            return this.requestId;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.requestId);
            this.permissionState.writeToParcel(dest, flags);
        }
    }

    /* JADX INFO: renamed from: hq.c$e */
    @Metadata(m29991d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"hq/c$e", "Le/m0;", BuildConfig.FLAVOR, "handleOnBackPressed", "()V", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class e extends AbstractC3979m0 {

        /* JADX INFO: renamed from: X */
        public final /* synthetic */ C6660l f23936X;

        /* JADX INFO: renamed from: Y */
        public final /* synthetic */ C6280c f23937Y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C6660l c6660l, C6280c c6280c) {
            super(true);
            this.f23936X = c6660l;
            this.f23937Y = c6280c;
        }

        @Override // p089e.AbstractC3979m0
        public void handleOnBackPressed() {
            this.f23936X.m31739a().setValue(new C5382n1.Output(new PermissionState(this.f23937Y.m27156l2().getProps().getPermission(), EnumC5397s1.PermissionRejected)));
        }
    }

    /* JADX INFO: renamed from: hq.c$f */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.permissions.permissionRequest.PermissionRequestFragment$onViewCreated$2", m26366f = "PermissionRequestFragment.kt", m26367l = {96}, m26368m = "invokeSuspend")
    public static final class f extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f23938t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C6660l f23939u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C6280c f23940v;

        /* JADX INFO: renamed from: hq.c$f$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C6660l f23941a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C6280c f23942b;

            public a(C6660l c6660l, C6280c c6280c) {
                this.f23941a = c6660l;
                this.f23942b = c6280c;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(C5382n1.Output output, InterfaceC4681b<? super Unit> interfaceC4681b) {
                if (output == null) {
                    return Unit.f28062a;
                }
                this.f23941a.m31739a().setValue(null);
                C6280c c6280c = this.f23942b;
                Bundle bundle = new Bundle();
                bundle.putParcelable("pi2_result", new d(this.f23942b.m27156l2().getRequestId(), output.getPermissionState()));
                Unit unit = Unit.f28062a;
                C4886b0.m23107a(c6280c, "pi2_permission_request_request", bundle);
                AbstractC4908k0 abstractC4908k0M23455L = this.f23942b.m23455L();
                Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23455L, "getParentFragmentManager(...)");
                C6280c c6280c2 = this.f23942b;
                AbstractC4926t0 abstractC4926t0M23348r = abstractC4908k0M23455L.m23348r();
                abstractC4926t0M23348r.mo23084m(c6280c2);
                abstractC4926t0M23348r.mo23079g();
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C6660l c6660l, C6280c c6280c, InterfaceC4681b<? super f> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f23939u = c6660l;
            this.f23940v = c6280c;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new f(this.f23939u, this.f23940v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((f) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f23938t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3911c0<C5382n1.Output> interfaceC3911c0M31739a = this.f23939u.m31739a();
                a aVar = new a(this.f23939u, this.f23940v);
                this.f23938t = 1;
                if (interfaceC3911c0M31739a.collect(aVar, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            throw new C13933d();
        }
    }

    /* JADX INFO: renamed from: hq.c$g */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class g implements Function0<Bundle> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ComponentCallbacksC4919q f23943a;

        public g(ComponentCallbacksC4919q componentCallbacksC4919q) {
            this.f23943a = componentCallbacksC4919q;
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle bundleM23527t = this.f23943a.m23527t();
            if (bundleM23527t != null) {
                return bundleM23527t;
            }
            throw new IllegalStateException("Fragment " + this.f23943a + " has null arguments");
        }
    }

    /* JADX INFO: renamed from: hq.c$h */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class h implements Function0<C0677a1.c> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ComponentCallbacksC4919q f23944a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Function1 f23945b;

        public h(ComponentCallbacksC4919q componentCallbacksC4919q, Function1 function1) {
            this.f23944a = componentCallbacksC4919q;
            this.f23945b = function1;
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C0677a1.c invoke() {
            return new C3446d(this.f23944a, this.f23945b);
        }
    }

    /* JADX INFO: renamed from: hq.c$i */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Lf4/q;", "b", "()Lf4/q;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class i extends AbstractC7267m implements Function0<ComponentCallbacksC4919q> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ComponentCallbacksC4919q f23946i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(ComponentCallbacksC4919q componentCallbacksC4919q) {
            super(0);
            this.f23946i = componentCallbacksC4919q;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ComponentCallbacksC4919q invoke() {
            return this.f23946i;
        }
    }

    /* JADX INFO: renamed from: hq.c$j */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Landroidx/lifecycle/c1;", "b", "()Landroidx/lifecycle/c1;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class j extends AbstractC7267m implements Function0<InterfaceC0683c1> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function0 f23947i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Function0 function0) {
            super(0);
            this.f23947i = function0;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC0683c1 invoke() {
            return (InterfaceC0683c1) this.f23947i.invoke();
        }
    }

    /* JADX INFO: renamed from: hq.c$k */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Landroidx/lifecycle/b1;", "b", "()Landroidx/lifecycle/b1;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class k extends AbstractC7267m implements Function0<C0680b1> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC13940h f23948i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(InterfaceC13940h interfaceC13940h) {
            super(0);
            this.f23948i = interfaceC13940h;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C0680b1 invoke() {
            return C4936y0.m23688c(this.f23948i).mo3632w();
        }
    }

    /* JADX INFO: renamed from: hq.c$l */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Ll4/a;", "b", "()Ll4/a;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class l extends AbstractC7267m implements Function0<CreationExtras> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function0 f23949i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC13940h f23950j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Function0 function0, InterfaceC13940h interfaceC13940h) {
            super(0);
            this.f23949i = function0;
            this.f23950j = interfaceC13940h;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            Function0 function0 = this.f23949i;
            if (function0 != null && (creationExtras = (CreationExtras) function0.invoke()) != null) {
                return creationExtras;
            }
            InterfaceC0683c1 interfaceC0683c1M23688c = C4936y0.m23688c(this.f23950j);
            InterfaceC0698j interfaceC0698j = interfaceC0683c1M23688c instanceof InterfaceC0698j ? (InterfaceC0698j) interfaceC0683c1M23688c : null;
            return interfaceC0698j != null ? interfaceC0698j.mo3662Y() : CreationExtras.b.f28558c;
        }
    }

    public C6280c() {
        super(a.f23931a);
        this.args = new C13364c(C7252d0.m30323b(c.class), new g(this));
        h hVar = new h(this, new Function1() { // from class: hq.a
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6280c.m27155q2(this.f23923a, (C0703l0) obj);
            }
        });
        InterfaceC13940h interfaceC13940hM52687b = C13941i.m52687b(EnumC13943k.NONE, new j(new i(this)));
        this.viewModel = C4936y0.m23687b(this, C7252d0.m30323b(C6283f.class), new k(interfaceC13940hM52687b), new l(null, interfaceC13940hM52687b), hVar);
    }

    /* JADX INFO: renamed from: p2 */
    public static final void m27154p2(FrameLayout frameLayout, CheckRequestPermissionRationaleStateView checkRequestPermissionRationaleStateView, ActivityC6690b activityC6690b) {
        if (frameLayout.isAttachedToWindow()) {
            if (checkRequestPermissionRationaleStateView.getPermission() != EnumC5381n0.RecordAudio || checkRequestPermissionRationaleStateView.getIsPermanentPermissionRejectionCheck()) {
                checkRequestPermissionRationaleStateView.m24578a().invoke(Boolean.valueOf(C6947b.m29114v(activityC6690b, C5412x1.m24783c(checkRequestPermissionRationaleStateView.getPermission()))));
            } else {
                checkRequestPermissionRationaleStateView.m24578a().invoke(Boolean.TRUE);
            }
        }
    }

    /* JADX INFO: renamed from: q2 */
    public static final C6283f m27155q2(C6280c c6280c, C0703l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return c6280c.m27158n2().mo27180a(it);
    }

    @Override // cr.AbstractC3445c, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: e1 */
    public void mo6936e1(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo6936e1(view, savedInstanceState);
        C6660l c6660lM27179e = m27157m2().m27179e(m27156l2().getProps());
        C3985p0 c3985p0Mo20180P = m23448H1().mo20180P();
        InterfaceC0716s interfaceC0716sM23504k0 = m23504k0();
        Intrinsics.checkNotNullExpressionValue(interfaceC0716sM23504k0, "getViewLifecycleOwner(...)");
        c3985p0Mo20180P.m20216d(interfaceC0716sM23504k0, new e(c6660lM27179e, this));
        m18299g2(c6660lM27179e.m31741c());
        InterfaceC0716s interfaceC0716sM23504k1 = m23504k0();
        Intrinsics.checkNotNullExpressionValue(interfaceC0716sM23504k1, "getViewLifecycleOwner(...)");
        C0997k.m5804d(C0718t.m3722a(interfaceC0716sM23504k1), null, null, new f(c6660lM27179e, this, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l2 */
    public final c m27156l2() {
        return (c) this.args.getValue();
    }

    /* JADX INFO: renamed from: m2 */
    public final C6283f m27157m2() {
        return (C6283f) this.viewModel.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: n2 */
    public final C6283f.a m27158n2() {
        C6283f.a aVar = this.viewModelFactory;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.m30319u("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cr.AbstractC3445c
    /* JADX INFO: renamed from: o2, reason: merged with bridge method [inline-methods] */
    public void mo18300h2(@NotNull C6660l.f rendering) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        final FrameLayout content = ((C5992b) m50977b2()).f23213b;
        Intrinsics.checkNotNullExpressionValue(content, "content");
        content.removeAllViews();
        if (rendering instanceof C6660l.f.a) {
            C6660l.f.a aVar = (C6660l.f.a) rendering;
            aVar.getView();
            C5993c c5993cM26322c = C5993c.m26322c(LayoutInflater.from(mo17065v()), content, true);
            Intrinsics.checkNotNullExpressionValue(c5993cM26322c, "inflate(...)");
            aVar.getView().m24576i(c5993cM26322c);
            aVar.getView().m24577n(c5993cM26322c, aVar.getView());
            return;
        }
        if (!(rendering instanceof C6660l.f.b)) {
            throw new C13944l();
        }
        final CheckRequestPermissionRationaleStateView checkRequestPermissionRationaleStateViewM28143a = ((C6660l.f.b) rendering).getView();
        Context context = content.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final ActivityC6690b activityC6690bM49503h = C12928g.m49503h(context);
        if (checkRequestPermissionRationaleStateViewM28143a.m24578a() != null) {
            content.post(new Runnable() { // from class: hq.b
                @Override // java.lang.Runnable
                public final void run() {
                    C6280c.m27154p2(content, checkRequestPermissionRationaleStateViewM28143a, activityC6690bM49503h);
                }
            });
        }
    }
}
