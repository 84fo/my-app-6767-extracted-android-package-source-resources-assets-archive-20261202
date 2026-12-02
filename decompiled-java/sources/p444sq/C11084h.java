package p444sq;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.CameraAccessException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.p637lifecycle.C0677a1;
import androidx.p637lifecycle.C0680b1;
import androidx.p637lifecycle.C0703l0;
import androidx.p637lifecycle.C0718t;
import androidx.p637lifecycle.InterfaceC0683c1;
import androidx.p637lifecycle.InterfaceC0698j;
import androidx.p637lifecycle.InterfaceC0716s;
import br.C1390b;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.camera.camera2.Camera2PreviewView;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import cr.AbstractC3445c;
import cr.C3446d;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.Map;
import kr.C7355g;
import mq.C8261l0;
import mq.C8274n;
import mq.C8296q0;
import mq.C8301q5;
import mq.C8331v0;
import mq.EnumC8188c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3922i;
import p121f4.C4936y0;
import p121f4.ComponentCallbacksC4919q;
import p140fu.C5447c;
import p227jr.C6913a;
import p227jr.C6914b;
import p251ko.C7185a;
import p251ko.EnumC7188d;
import p263l4.CreationExtras;
import p313nn.ViewEnvironment;
import p314nq.C8994k0;
import p314nq.C9005q;
import p314nq.InterfaceC9008r0;
import p345oq.C9756a;
import p345oq.C9759d;
import p345oq.C9760e;
import p345oq.C9761f;
import p345oq.C9763h;
import p346or.C9774j;
import p346or.C9786v;
import p346or.ComponentView;
import p346or.InterfaceC9772h;
import p346or.UiComponentScreen;
import p369pu.InterfaceC10125n;
import p461tq.C11503k2;
import p483un.C11801c;
import p483un.C11808f0;
import p483un.CameraChoices;
import p483un.EnumC11822m0;
import p486uq.C11873c;
import p486uq.C11876f;
import p486uq.InterfaceC11877g;
import p602yq.C13363b;
import p602yq.C13364c;
import p628zn.EnumC13875a;
import p634zt.C13933d;
import p634zt.C13941i;
import p634zt.C13944l;
import p634zt.C13947o;
import p634zt.C13951s;
import p634zt.EnumC13943k;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7209j0;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import sn.AbstractC11037k;
import sn.C11008a0;
import sn.C11012b1;
import sn.C11056t;
import sn.C11059u0;
import sn.C11061v0;
import sn.InterfaceC11031i;
import sn.InterfaceC11068z;
import to.C11424a0;
import to.C11430e;
import tt.InterfaceC11562a;

/* JADX INFO: renamed from: sq.h */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 ~2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u007f\u0080\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b%\u0010&J)\u0010,\u001a\u00020$2\u0006\u0010(\u001a\u00020'2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020$0)¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020$2\u0006\u0010.\u001a\u00020\u0003H\u0014¢\u0006\u0004\b/\u00100R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR$\u0010G\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020$\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\"\u0010V\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR(\u0010_\u001a\b\u0012\u0004\u0012\u00020X0W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010g\u001a\u00020`8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010o\u001a\u00020h8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010w\u001a\u00020p8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR!\u0010}\u001a\u00020x8BX\u0082\u0084\u0002¢\u0006\u0012\n\u0004\by\u0010A\u0012\u0004\b|\u0010\u0005\u001a\u0004\bz\u0010{¨\u0006\u0081\u0001"}, m29992d2 = {"Lsq/h;", "Lcr/c;", "Loq/h;", "Lmq/q5$d;", "<init>", "()V", "Lmq/l0;", "s2", "()Lmq/l0;", "Lmq/q5$d$a;", "initialRendering", "Lnq/k0;", "p2", "(Lmq/q5$d$a;)Lnq/k0;", "Lmq/q5$d$c;", "Lmq/n;", "r2", "(Lmq/q5$d$c;)Lmq/n;", "Lmq/v0;", "x2", "()Lmq/v0;", "Lmq/q0;", "w2", "()Lmq/q0;", "Lmq/q5$d$g;", "Luq/f;", "y2", "(Lmq/q5$d$g;)Luq/f;", "Lmq/q5$d$d;", "Lsq/a;", "t2", "(Lmq/q5$d$d;)Lsq/a;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", BuildConfig.FLAVOR, "e1", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lmq/q5$b;", "props", "Lkotlin/Function1;", "Lmq/q5$c;", "handler", "J2", "(Lmq/q5$b;Lkotlin/jvm/functions/Function1;)V", "rendering", "K2", "(Lmq/q5$d;)V", "Lsq/h$c;", "j0", "Lyq/c;", "A2", "()Lsq/h$c;", "args", "Lsq/n$a;", "k0", "Lsq/n$a;", "I2", "()Lsq/n$a;", "setViewModelFactory", "(Lsq/n$a;)V", "viewModelFactory", "Lsq/n;", "l0", "Lzt/h;", "H2", "()Lsq/n;", "viewModel", "m0", "Lkotlin/jvm/functions/Function1;", "currentOutputHandler", "n0", "Lmq/q5$d;", "pendingRendering", BuildConfig.FLAVOR, "o0", "Ljava/lang/Object;", "currentRenderer", "Lsn/t;", "p0", "Lsn/t;", "B2", "()Lsn/t;", "setCameraPreview", "(Lsn/t;)V", "cameraPreview", "Ltt/a;", "Lsn/b1;", "q0", "Ltt/a;", "D2", "()Ltt/a;", "setSelfieDirectionFeed", "(Ltt/a;)V", "selfieDirectionFeed", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "r0", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "F2", "()Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "setTrackingEventsLogger", "(Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;)V", "trackingEventsLogger", "Ljr/a;", "s0", "Ljr/a;", "E2", "()Ljr/a;", "setSystemUiController", "(Ljr/a;)V", "systemUiController", "Lto/e;", "t0", "Lto/e;", "C2", "()Lto/e;", "setFeatureFlagManager", "(Lto/e;)V", "featureFlagManager", "Lnn/z;", "u0", "G2", "()Lnn/z;", "getViewEnvironment$annotations", "viewEnvironment", "v0", "b", "c", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11084h extends AbstractC3445c<C9763h, C8301q5.d> {

    /* JADX INFO: renamed from: v0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    @NotNull
    public final C13364c args;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    public C11090n.a viewModelFactory;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h viewModel;

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    @Nullable
    public Function1<? super C8301q5.c, Unit> currentOutputHandler;

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    @Nullable
    public C8301q5.d pendingRendering;

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    @Nullable
    public Object currentRenderer;

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
    public C11056t cameraPreview;

    /* JADX INFO: renamed from: q0, reason: from kotlin metadata */
    public InterfaceC11562a<C11012b1> selfieDirectionFeed;

    /* JADX INFO: renamed from: r0, reason: from kotlin metadata */
    public TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: s0, reason: from kotlin metadata */
    public C6913a systemUiController;

    /* JADX INFO: renamed from: t0, reason: from kotlin metadata */
    public C11430e featureFlagManager;

    /* JADX INFO: renamed from: u0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h viewEnvironment;

    /* JADX INFO: renamed from: sq.h$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C9763h> {

        /* JADX INFO: renamed from: a */
        public static final a f41096a = new a();

        public a() {
            super(3, C9763h.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/selfie/databinding/Pi2SelfieStepBinding;", 0);
        }

        /* JADX INFO: renamed from: d */
        public final C9763h m43643d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            return C9763h.m39115c(p8, viewGroup, z10);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ C9763h invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return m43643d(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: sq.h$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lsq/h$b;", BuildConfig.FLAVOR, "<init>", "()V", "Lmq/q5$b;", "props", "Lsq/h;", "a", "(Lmq/q5$b;)Lsq/h;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C11084h m43644a(@NotNull C8301q5.Input props) {
            Intrinsics.checkNotNullParameter(props, "props");
            return (C11084h) C13363b.m50981a(new C11084h(), new c(props));
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: sq.h$c */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Lsq/h$c;", "Landroid/os/Parcelable;", "Lmq/q5$b;", "props", "<init>", "(Lmq/q5$b;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Lmq/q5$b;", "()Lmq/q5$b;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C8301q5.Input props;

        /* JADX INFO: renamed from: sq.h$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<c> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final c createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new c(C8301q5.Input.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final c[] newArray(int i10) {
                return new c[i10];
            }
        }

        public c(@NotNull C8301q5.Input props) {
            Intrinsics.checkNotNullParameter(props, "props");
            this.props = props;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final C8301q5.Input getProps() {
            return this.props;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.props.writeToParcel(dest, flags);
        }
    }

    /* JADX INFO: renamed from: sq.h$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41098a;

        static {
            int[] iArr = new int[EnumC8188c.values().length];
            try {
                iArr[EnumC8188c.V0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC8188c.V1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC8188c.K0000.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f41098a = iArr;
        }
    }

    /* JADX INFO: renamed from: sq.h$e */
    @Metadata(m29991d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"sq/h$e", "Lsn/z;", BuildConfig.FLAVOR, "a", "()V", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class e implements InterfaceC11068z {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C9756a f41100b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C8301q5.d.c f41101c;

        public e(C9756a c9756a, C8301q5.d.c cVar) {
            this.f41100b = c9756a;
            this.f41101c = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final Unit m43649c(C8301q5.d.c cVar, AbstractC11037k it) {
            Intrinsics.checkNotNullParameter(it, "it");
            cVar.m33793i().invoke(it);
            return Unit.f28062a;
        }

        @Override // sn.InterfaceC11068z
        /* JADX INFO: renamed from: a */
        public void mo33370a() {
            C11056t c11056tM43627B2 = C11084h.this.m43627B2();
            PreviewView previewviewSelfieCamera = this.f41100b.f36627k;
            Intrinsics.checkNotNullExpressionValue(previewviewSelfieCamera, "previewviewSelfieCamera");
            C11056t.a aVar = C11056t.a.FRONT;
            C11012b1 c11012b1 = C11084h.this.m43629D2().get();
            final C8301q5.d.c cVar = this.f41101c;
            C11056t.m43536g(c11056tM43627B2, previewviewSelfieCamera, aVar, c11012b1, true, false, new Function1() { // from class: sq.i
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C11084h.e.m43649c(cVar, (AbstractC11037k) obj);
                }
            }, 16, null);
        }
    }

    /* JADX INFO: renamed from: sq.h$f */
    @Metadata(m29991d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00028\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"sq/h$f", "Lor/h;", "rendering", "Ljr/a;", "systemUiController", BuildConfig.FLAVOR, "b", "(Ljava/lang/Object;Ljr/a;)V", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class f implements InterfaceC9772h<C8301q5.d.C14161d> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ UiComponentScreen f41102b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C1390b f41103c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC10125n f41104d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C9774j f41105e;

        public f(UiComponentScreen uiComponentScreen, C1390b c1390b, InterfaceC10125n interfaceC10125n, C9774j c9774j) {
            this.f41102b = uiComponentScreen;
            this.f41103c = c1390b;
            this.f41104d = interfaceC10125n;
            this.f41105e = c9774j;
        }

        @Override // p346or.InterfaceC9772h
        /* JADX INFO: renamed from: b */
        public void mo21376b(C8301q5.d.C14161d rendering, C6913a systemUiController) {
            Intrinsics.checkNotNullParameter(rendering, "rendering");
            Integer numM39133i = this.f41102b.m39133i();
            if (numM39133i != null) {
                C1390b c1390b = this.f41103c;
                int iIntValue = numM39133i.intValue();
                c1390b.getRoot().setBackgroundColor(iIntValue);
                if (systemUiController != null) {
                    Context context = c1390b.getRoot().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    systemUiController.m29014a(context, iIntValue);
                }
            }
            UiComponentScreen uiComponentScreen = this.f41102b;
            Context context2 = this.f41103c.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Drawable drawableM39131a = uiComponentScreen.m39131a(context2);
            if (drawableM39131a != null) {
                C1390b c1390b2 = this.f41103c;
                c1390b2.getRoot().setBackground(drawableM39131a);
                c1390b2.f5879d.setBackgroundColor(0);
            }
            this.f41104d.invoke(this.f41103c, rendering, this.f41105e.getViewBindings().m39141a());
        }
    }

    /* JADX INFO: renamed from: sq.h$g */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.selfieStep.SelfieStepFragment$onViewCreated$1", m26366f = "SelfieStepFragment.kt", m26367l = {117}, m26368m = "invokeSuspend")
    public static final class g extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f41106t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C11503k2 f41107u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C11084h f41108v;

        /* JADX INFO: renamed from: sq.h$g$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C11084h f41109a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C11503k2 f41110b;

            public a(C11084h c11084h, C11503k2 c11503k2) {
                this.f41109a = c11084h;
                this.f41110b = c11503k2;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(C8301q5.c cVar, InterfaceC4681b<? super Unit> interfaceC4681b) {
                if (cVar == null) {
                    return Unit.f28062a;
                }
                if (this.f41109a.currentOutputHandler != null) {
                    this.f41110b.m31739a().setValue(null);
                    Function1 function1 = this.f41109a.currentOutputHandler;
                    if (function1 != null) {
                        function1.invoke(cVar);
                    }
                }
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C11503k2 c11503k2, C11084h c11084h, InterfaceC4681b<? super g> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f41107u = c11503k2;
            this.f41108v = c11084h;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new g(this.f41107u, this.f41108v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((g) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f41106t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3911c0<C8301q5.c> interfaceC3911c0M31739a = this.f41107u.m31739a();
                a aVar = new a(this.f41108v, this.f41107u);
                this.f41106t = 1;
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

    /* JADX INFO: renamed from: sq.h$h */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class h implements Function0<Bundle> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ComponentCallbacksC4919q f41111a;

        public h(ComponentCallbacksC4919q componentCallbacksC4919q) {
            this.f41111a = componentCallbacksC4919q;
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle bundleM23527t = this.f41111a.m23527t();
            if (bundleM23527t != null) {
                return bundleM23527t;
            }
            throw new IllegalStateException("Fragment " + this.f41111a + " has null arguments");
        }
    }

    /* JADX INFO: renamed from: sq.h$i */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class i implements Function0<C0677a1.c> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ComponentCallbacksC4919q f41112a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Function1 f41113b;

        public i(ComponentCallbacksC4919q componentCallbacksC4919q, Function1 function1) {
            this.f41112a = componentCallbacksC4919q;
            this.f41113b = function1;
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C0677a1.c invoke() {
            return new C3446d(this.f41112a, this.f41113b);
        }
    }

    /* JADX INFO: renamed from: sq.h$j */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Lf4/q;", "b", "()Lf4/q;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class j extends AbstractC7267m implements Function0<ComponentCallbacksC4919q> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ComponentCallbacksC4919q f41114i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(ComponentCallbacksC4919q componentCallbacksC4919q) {
            super(0);
            this.f41114i = componentCallbacksC4919q;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ComponentCallbacksC4919q invoke() {
            return this.f41114i;
        }
    }

    /* JADX INFO: renamed from: sq.h$k */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Landroidx/lifecycle/c1;", "b", "()Landroidx/lifecycle/c1;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class k extends AbstractC7267m implements Function0<InterfaceC0683c1> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function0 f41115i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Function0 function0) {
            super(0);
            this.f41115i = function0;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC0683c1 invoke() {
            return (InterfaceC0683c1) this.f41115i.invoke();
        }
    }

    /* JADX INFO: renamed from: sq.h$l */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Landroidx/lifecycle/b1;", "b", "()Landroidx/lifecycle/b1;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class l extends AbstractC7267m implements Function0<C0680b1> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC13940h f41116i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(InterfaceC13940h interfaceC13940h) {
            super(0);
            this.f41116i = interfaceC13940h;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C0680b1 invoke() {
            return C4936y0.m23688c(this.f41116i).mo3632w();
        }
    }

    /* JADX INFO: renamed from: sq.h$m */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Ll4/a;", "b", "()Ll4/a;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class m extends AbstractC7267m implements Function0<CreationExtras> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function0 f41117i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC13940h f41118j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Function0 function0, InterfaceC13940h interfaceC13940h) {
            super(0);
            this.f41117i = function0;
            this.f41118j = interfaceC13940h;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            Function0 function0 = this.f41117i;
            if (function0 != null && (creationExtras = (CreationExtras) function0.invoke()) != null) {
                return creationExtras;
            }
            InterfaceC0683c1 interfaceC0683c1M23688c = C4936y0.m23688c(this.f41118j);
            InterfaceC0698j interfaceC0698j = interfaceC0683c1M23688c instanceof InterfaceC0698j ? (InterfaceC0698j) interfaceC0683c1M23688c : null;
            return interfaceC0698j != null ? interfaceC0698j.mo3662Y() : CreationExtras.b.f28558c;
        }
    }

    public C11084h() {
        super(a.f41096a);
        this.args = new C13364c(C7252d0.m30323b(c.class), new h(this));
        i iVar = new i(this, new Function1() { // from class: sq.d
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C11084h.m43614M2(this.f41081a, (C0703l0) obj);
            }
        });
        InterfaceC13940h interfaceC13940hM52687b = C13941i.m52687b(EnumC13943k.NONE, new k(new j(this)));
        this.viewModel = C4936y0.m23687b(this, C7252d0.m30323b(C11090n.class), new l(interfaceC13940hM52687b), new m(null, interfaceC13940hM52687b), iVar);
        this.viewEnvironment = C13941i.m52686a(new Function0() { // from class: sq.e
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11084h.m43613L2(this.f41082a);
            }
        });
    }

    /* JADX INFO: renamed from: G2 */
    private final ViewEnvironment m43612G2() {
        return (ViewEnvironment) this.viewEnvironment.getValue();
    }

    /* JADX INFO: renamed from: L2 */
    public static final ViewEnvironment m43613L2(C11084h c11084h) {
        return new ViewEnvironment(C7209j0.m30113g(C13951s.m52708a(C6914b.f27299b, c11084h.m43630E2())));
    }

    /* JADX INFO: renamed from: M2 */
    public static final C11090n m43614M2(C11084h c11084h, C0703l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return c11084h.m43633I2().mo43671a(it, c11084h.m43626A2().getProps());
    }

    /* JADX INFO: renamed from: q2 */
    public static final InterfaceC9008r0 m43622q2(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C9005q(context, viewGroup);
    }

    /* JADX INFO: renamed from: u2 */
    public static final Unit m43623u2(C1390b pendingBinding, Map map) {
        Intrinsics.checkNotNullParameter(pendingBinding, "pendingBinding");
        Intrinsics.checkNotNullParameter(map, "<unused var>");
        ConstraintLayout root = pendingBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        C7355g.m30811d(root, false, false, false, false, 15, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: v2 */
    public static final Unit m43624v2(C1390b pendingBinding, C8301q5.d.C14161d pendingRendering, Map map) {
        Intrinsics.checkNotNullParameter(pendingBinding, "pendingBinding");
        Intrinsics.checkNotNullParameter(pendingRendering, "pendingRendering");
        Intrinsics.checkNotNullParameter(map, "<unused var>");
        C11088l.m43660d(pendingBinding, pendingRendering);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: z2 */
    public static final InterfaceC11877g m43625z2(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C11873c(context, viewGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A2 */
    public final c m43626A2() {
        return (c) this.args.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: B2 */
    public final C11056t m43627B2() {
        C11056t c11056t = this.cameraPreview;
        if (c11056t != null) {
            return c11056t;
        }
        Intrinsics.m30319u("cameraPreview");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: C2 */
    public final C11430e m43628C2() {
        C11430e c11430e = this.featureFlagManager;
        if (c11430e != null) {
            return c11430e;
        }
        Intrinsics.m30319u("featureFlagManager");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: D2 */
    public final InterfaceC11562a<C11012b1> m43629D2() {
        InterfaceC11562a<C11012b1> interfaceC11562a = this.selfieDirectionFeed;
        if (interfaceC11562a != null) {
            return interfaceC11562a;
        }
        Intrinsics.m30319u("selfieDirectionFeed");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: E2 */
    public final C6913a m43630E2() {
        C6913a c6913a = this.systemUiController;
        if (c6913a != null) {
            return c6913a;
        }
        Intrinsics.m30319u("systemUiController");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: F2 */
    public final TrackingEventsLogger m43631F2() {
        TrackingEventsLogger trackingEventsLogger = this.trackingEventsLogger;
        if (trackingEventsLogger != null) {
            return trackingEventsLogger;
        }
        Intrinsics.m30319u("trackingEventsLogger");
        return null;
    }

    /* JADX INFO: renamed from: H2 */
    public final C11090n m43632H2() {
        return (C11090n) this.viewModel.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: I2 */
    public final C11090n.a m43633I2() {
        C11090n.a aVar = this.viewModelFactory;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.m30319u("viewModelFactory");
        return null;
    }

    /* JADX INFO: renamed from: J2 */
    public final void m43634J2(@NotNull C8301q5.Input props, @NotNull Function1<? super C8301q5.c, Unit> handler) {
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(handler, "handler");
        m43632H2().m43670f(props);
        this.currentOutputHandler = handler;
    }

    @Override // cr.AbstractC3445c
    /* JADX INFO: renamed from: K2, reason: merged with bridge method [inline-methods] */
    public void mo18300h2(@NotNull C8301q5.d rendering) throws CameraAccessException {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        if (!m50979d2()) {
            this.pendingRendering = rendering;
            return;
        }
        if (rendering instanceof C8301q5.d.b) {
            Object obj = this.currentRenderer;
            C8261l0 c8261l0M43638s2 = obj instanceof C8261l0 ? (C8261l0) obj : null;
            if (c8261l0M43638s2 == null) {
                c8261l0M43638s2 = m43638s2();
            }
            c8261l0M43638s2.m33312g((C8301q5.d.b) rendering, m43630E2());
            this.currentRenderer = c8261l0M43638s2;
            return;
        }
        if (rendering instanceof C8301q5.d.a) {
            Object obj2 = this.currentRenderer;
            C8994k0 c8994k0M43636p2 = obj2 instanceof C8994k0 ? (C8994k0) obj2 : null;
            if (c8994k0M43636p2 == null) {
                c8994k0M43636p2 = m43636p2((C8301q5.d.a) rendering);
            }
            c8994k0M43636p2.m36809H((C8301q5.d.a) rendering, m43630E2());
            this.currentRenderer = c8994k0M43636p2;
            return;
        }
        if (rendering instanceof C8301q5.d.c) {
            Object obj3 = this.currentRenderer;
            C8274n c8274nM43637r2 = obj3 instanceof C8274n ? (C8274n) obj3 : null;
            if (c8274nM43637r2 == null) {
                c8274nM43637r2 = m43637r2((C8301q5.d.c) rendering);
            }
            c8274nM43637r2.mo21782a((C8301q5.d.c) rendering, m43612G2());
            this.currentRenderer = c8274nM43637r2;
            return;
        }
        if (rendering instanceof C8301q5.d.e) {
            Object obj4 = this.currentRenderer;
            C8296q0 c8296q0M43640w2 = obj4 instanceof C8296q0 ? (C8296q0) obj4 : null;
            if (c8296q0M43640w2 == null) {
                c8296q0M43640w2 = m43640w2();
            }
            c8296q0M43640w2.mo21782a((C8301q5.d.e) rendering, m43612G2());
            this.currentRenderer = c8296q0M43640w2;
            return;
        }
        if (rendering instanceof C8301q5.d.f) {
            Object obj5 = this.currentRenderer;
            C8331v0 c8331v0M43641x2 = obj5 instanceof C8331v0 ? (C8331v0) obj5 : null;
            if (c8331v0M43641x2 == null) {
                c8331v0M43641x2 = m43641x2();
            }
            c8331v0M43641x2.mo21782a((C8301q5.d.f) rendering, m43612G2());
            this.currentRenderer = c8331v0M43641x2;
            return;
        }
        if (rendering instanceof C8301q5.d.g) {
            Object obj6 = this.currentRenderer;
            C11876f c11876fM43642y2 = obj6 instanceof C11876f ? (C11876f) obj6 : null;
            if (c11876fM43642y2 == null) {
                c11876fM43642y2 = m43642y2((C8301q5.d.g) rendering);
            }
            c11876fM43642y2.mo21782a((C8301q5.d.g) rendering, m43612G2());
            this.currentRenderer = c11876fM43642y2;
            return;
        }
        if (!(rendering instanceof C8301q5.d.C14161d)) {
            throw new C13944l();
        }
        Object obj7 = this.currentRenderer;
        C11077a c11077aM43639t2 = obj7 instanceof C11077a ? (C11077a) obj7 : null;
        if (c11077aM43639t2 == null) {
            c11077aM43639t2 = m43639t2((C8301q5.d.C14161d) rendering);
        }
        c11077aM43639t2.mo21376b((C8301q5.d.C14161d) rendering, m43630E2());
        this.currentRenderer = c11077aM43639t2;
    }

    @Override // cr.AbstractC3445c, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: e1 */
    public void mo6936e1(@NotNull View view, @Nullable Bundle savedInstanceState) throws CameraAccessException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo6936e1(view, savedInstanceState);
        C11503k2 selfieStepStateManager = m43632H2().getSelfieStepStateManager();
        m18299g2(selfieStepStateManager.m31741c());
        InterfaceC0716s interfaceC0716sM23504k0 = m23504k0();
        Intrinsics.checkNotNullExpressionValue(interfaceC0716sM23504k0, "getViewLifecycleOwner(...)");
        C0997k.m5804d(C0718t.m3722a(interfaceC0716sM23504k0), null, null, new g(selfieStepStateManager, this, null), 3, null);
        C8301q5.d dVar = this.pendingRendering;
        if (dVar != null) {
            mo18300h2(dVar);
        }
        this.pendingRendering = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p2 */
    public final C8994k0 m43636p2(C8301q5.d.a initialRendering) {
        EnumC7188d enumC7188d;
        Context context = ((C9763h) m50977b2()).f36700b.getContext();
        C7185a.a aVarM29986c = C7185a.f28045a.m29986c(InterfaceC9008r0.a.class, new InterfaceC9008r0.a() { // from class: sq.b
            @Override // p314nq.InterfaceC9008r0.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC9008r0 mo36820a(Context context2, ViewGroup viewGroup) {
                return C11084h.m43622q2(context2, viewGroup);
            }
        });
        int i10 = d.f41098a[initialRendering.getDesignVersion().ordinal()];
        if (i10 == 1) {
            throw new IllegalStateException("Invalid design version.");
        }
        if (i10 == 2) {
            enumC7188d = EnumC7188d.DefaultSelfie;
        } else {
            if (i10 != 3) {
                throw new C13944l();
            }
            enumC7188d = EnumC7188d.K0000SelfieCapture;
        }
        InterfaceC9008r0.a aVar = (InterfaceC9008r0.a) aVarM29986c.m29987a(enumC7188d);
        Intrinsics.checkNotNull(context);
        InterfaceC9008r0 interfaceC9008r0Mo36820a = aVar.mo36820a(context, ((C9763h) m50977b2()).f36700b);
        ((C9763h) m50977b2()).f36700b.removeAllViews();
        ((C9763h) m50977b2()).f36700b.addView(interfaceC9008r0Mo36820a.getRoot());
        C11056t c11056tM43627B2 = m43627B2();
        C11012b1 c11012b1 = m43629D2().get();
        Intrinsics.checkNotNullExpressionValue(c11012b1, "get(...)");
        return new C8994k0(context, interfaceC9008r0Mo36820a, c11056tM43627B2, c11012b1, m43631F2(), m43628C2().m44600a(C11424a0.f42025a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r2 */
    public final C8274n m43637r2(C8301q5.d.c initialRendering) throws CameraAccessException {
        InterfaceC11031i interfaceC11031iMo43381a;
        Context context = ((C9763h) m50977b2()).getRoot().getContext();
        C9756a c9756aM39094c = C9756a.m39094c(LayoutInflater.from(context));
        if (initialRendering.getVideoCaptureMethod() != EnumC13875a.None) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            CameraChoices cameraChoicesM45672b = C11808f0.m45672b(applicationContext, EnumC11822m0.FRONT);
            if (cameraChoicesM45672b == null) {
                initialRendering.m33793i().invoke(new C11061v0());
                Camera2PreviewView camera2Preview = c9756aM39094c.f36619c;
                Intrinsics.checkNotNullExpressionValue(camera2Preview, "camera2Preview");
                interfaceC11031iMo43381a = new C11059u0(camera2Preview);
            } else {
                C11801c.a camera2ControllerFactory = initialRendering.getCamera2ControllerFactory();
                Camera2PreviewView camera2Preview2 = c9756aM39094c.f36619c;
                Intrinsics.checkNotNullExpressionValue(camera2Preview2, "camera2Preview");
                C11012b1 c11012b1 = m43629D2().get();
                Intrinsics.checkNotNullExpressionValue(c11012b1, "get(...)");
                interfaceC11031iMo43381a = camera2ControllerFactory.mo45656a(cameraChoicesM45672b, camera2Preview2, c11012b1, EnumC13875a.valueOf(initialRendering.getVideoCaptureMethod().toString()), initialRendering.getWebRtcManager(), initialRendering.getIsAudioRequired());
            }
        } else {
            C11008a0.a cameraXControllerFactory = initialRendering.getCameraXControllerFactory();
            C11056t c11056tM43627B2 = m43627B2();
            PreviewView previewviewSelfieCamera = c9756aM39094c.f36627k;
            Intrinsics.checkNotNullExpressionValue(previewviewSelfieCamera, "previewviewSelfieCamera");
            interfaceC11031iMo43381a = cameraXControllerFactory.mo43381a(c11056tM43627B2, previewviewSelfieCamera, new e(c9756aM39094c, initialRendering), initialRendering.getIsAudioRequired());
        }
        ((C9763h) m50977b2()).f36700b.removeAllViews();
        ((C9763h) m50977b2()).f36700b.addView(c9756aM39094c.getRoot());
        Intrinsics.checkNotNull(c9756aM39094c);
        C11012b1 c11012b2 = m43629D2().get();
        Intrinsics.checkNotNullExpressionValue(c11012b2, "get(...)");
        return new C8274n(c9756aM39094c, interfaceC11031iMo43381a, c11012b2, m43631F2());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s2 */
    public final C8261l0 m43638s2() {
        ((C9763h) m50977b2()).f36700b.removeAllViews();
        C9760e c9760eM39106c = C9760e.m39106c(LayoutInflater.from(mo17065v()), ((C9763h) m50977b2()).f36700b, true);
        Intrinsics.checkNotNullExpressionValue(c9760eM39106c, "inflate(...)");
        return new C8261l0(c9760eM39106c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t2 */
    public final C11077a m43639t2(C8301q5.d.C14161d initialRendering) {
        C9786v c9786v = C9786v.f36872a;
        FrameLayout content = ((C9763h) m50977b2()).f36700b;
        Intrinsics.checkNotNullExpressionValue(content, "content");
        UiComponentScreen uiScreen = initialRendering.getUiScreen();
        Function2<? super C1390b, ? super Map<String, ComponentView>, Unit> function2 = new Function2() { // from class: sq.f
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C11084h.m43623u2((C1390b) obj, (Map) obj2);
            }
        };
        InterfaceC10125n interfaceC10125n = new InterfaceC10125n() { // from class: sq.g
            @Override // p369pu.InterfaceC10125n
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C11084h.m43624v2((C1390b) obj, (C8301q5.d.C14161d) obj2, (Map) obj3);
            }
        };
        C1390b c1390bM7609c = C1390b.m7609c(LayoutInflater.from(content.getContext()), content, false);
        Intrinsics.checkNotNullExpressionValue(c1390bM7609c, "inflate(...)");
        content.removeAllViews();
        content.addView(c1390bM7609c.getRoot());
        return new C11077a(new f(uiScreen, c1390bM7609c, interfaceC10125n, c9786v.m39174l(c1390bM7609c, uiScreen, function2, true)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w2 */
    public final C8296q0 m43640w2() {
        C9759d c9759dM39103c = C9759d.m39103c(LayoutInflater.from(((C9763h) m50977b2()).f36700b.getContext()), ((C9763h) m50977b2()).f36700b, false);
        Intrinsics.checkNotNullExpressionValue(c9759dM39103c, "inflate(...)");
        ((C9763h) m50977b2()).f36700b.removeAllViews();
        ((C9763h) m50977b2()).f36700b.addView(c9759dM39103c.getRoot());
        return new C8296q0(c9759dM39103c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x2 */
    public final C8331v0 m43641x2() {
        C9761f c9761fM39109c = C9761f.m39109c(LayoutInflater.from(((C9763h) m50977b2()).f36700b.getContext()), ((C9763h) m50977b2()).f36700b, false);
        Intrinsics.checkNotNullExpressionValue(c9761fM39109c, "inflate(...)");
        ((C9763h) m50977b2()).f36700b.removeAllViews();
        ((C9763h) m50977b2()).f36700b.addView(c9761fM39109c.getRoot());
        return new C8331v0(c9761fM39109c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: y2 */
    public final C11876f m43642y2(C8301q5.d.g initialRendering) {
        EnumC7188d enumC7188d;
        Context context = ((C9763h) m50977b2()).f36700b.getContext();
        C7185a.a aVarM29986c = C7185a.f28045a.m29986c(InterfaceC11877g.a.class, new InterfaceC11877g.a() { // from class: sq.c
            @Override // p486uq.InterfaceC11877g.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC11877g mo43611a(Context context2, ViewGroup viewGroup) {
                return C11084h.m43625z2(context2, viewGroup);
            }
        });
        int i10 = d.f41098a[initialRendering.getDesignVersion().ordinal()];
        if (i10 == 1 || i10 == 2) {
            enumC7188d = EnumC7188d.DefaultSelfie;
        } else {
            if (i10 != 3) {
                throw new C13944l();
            }
            enumC7188d = EnumC7188d.K0000SelfieSubmitting;
        }
        InterfaceC11877g.a aVar = (InterfaceC11877g.a) aVarM29986c.m29987a(enumC7188d);
        Intrinsics.checkNotNull(context);
        InterfaceC11877g interfaceC11877gMo43611a = aVar.mo43611a(context, ((C9763h) m50977b2()).f36700b);
        ((C9763h) m50977b2()).f36700b.removeAllViews();
        ((C9763h) m50977b2()).f36700b.addView(interfaceC11877gMo43611a.getRoot());
        return new C11876f(interfaceC11877gMo43611a);
    }
}
