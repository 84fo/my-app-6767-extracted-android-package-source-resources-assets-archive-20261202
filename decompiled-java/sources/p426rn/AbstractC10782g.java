package p426rn;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.squareup.workflow1.p052ui.WorkflowViewStub;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p095e5.InterfaceC4072i;
import p313nn.AbstractC8798i0;
import p313nn.C8795h;
import p313nn.C8800j0;
import p313nn.InterfaceC8793g;
import p313nn.ViewEnvironment;
import p342on.C9742c;
import p342on.C9745f;
import p342on.InterfaceC9743d;
import p634zt.C13941i;
import p634zt.EnumC13943k;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rn.g */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0003&\u0017\u0012B1\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0012\u001a\u00020\u00112\u0010\u0010\u000e\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0004¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u000fH$¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u00112\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H$¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001cH\u0014¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0011H\u0014¢\u0006\u0004\b$\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\"\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00160)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010-\u001a\u0004\b.\u0010/R\u0014\u00103\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00102¨\u00064"}, m29992d2 = {"Lrn/g;", BuildConfig.FLAVOR, "ModalRenderingT", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", BuildConfig.FLAVOR, "defStyle", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lrn/f;", "newScreen", "Lnn/z;", "viewEnvironment", BuildConfig.FLAVOR, "c", "(Lrn/f;Lnn/z;)V", "initialModalRendering", "initialViewEnvironment", "Lrn/g$a;", "b", "(Ljava/lang/Object;Lnn/z;)Lrn/g$a;", "dialogRef", "d", "(Lrn/g$a;)V", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "state", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "onAttachedToWindow", "()V", "onDetachedFromWindow", "Lcom/squareup/workflow1/ui/WorkflowViewStub;", "a", "Lcom/squareup/workflow1/ui/WorkflowViewStub;", "baseViewStub", BuildConfig.FLAVOR, "Ljava/util/List;", "dialogs", "Lon/d;", "Lzt/h;", "getParentLifecycleOwner", "()Lon/d;", "parentLifecycleOwner", "Lon/f;", "Lon/f;", "stateRegistryAggregator", "wf1-container-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public abstract class AbstractC10782g<ModalRenderingT> extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final WorkflowViewStub baseViewStub;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public List<a<ModalRenderingT>> dialogs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h parentLifecycleOwner;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C9745f stateRegistryAggregator;

    /* JADX INFO: renamed from: rn.g$b, reason: from toString */
    @Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0080\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\nJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001e¨\u0006 "}, m29992d2 = {"Lrn/g$b;", "Landroid/os/Parcelable;", BuildConfig.FLAVOR, "compatibilityKey", "Landroid/os/Bundle;", "bundle", "<init>", "(Ljava/lang/String;Landroid/os/Bundle;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "parcel", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "f", "b", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "CREATOR", "wf1-container-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final /* data */ class KeyAndBundle implements Parcelable {

        /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String compatibilityKey;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Bundle bundle;

        /* JADX INFO: renamed from: rn.g$b$a, reason: from kotlin metadata */
        @Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lrn/g$b$a;", "Landroid/os/Parcelable$Creator;", "Lrn/g$b;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "a", "(Landroid/os/Parcel;)Lrn/g$b;", BuildConfig.FLAVOR, "size", BuildConfig.FLAVOR, "b", "(I)[Lrn/g$b;", "wf1-container-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
        public static final class Companion implements Parcelable.Creator<KeyAndBundle> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Override // android.os.Parcelable.Creator
            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public KeyAndBundle createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                Intrinsics.checkNotNull(string);
                Intrinsics.checkNotNullExpressionValue(string, "parcel.readString()!!");
                Bundle bundle = parcel.readBundle(KeyAndBundle.class.getClassLoader());
                Intrinsics.checkNotNull(bundle);
                Intrinsics.checkNotNullExpressionValue(bundle, "parcel.readBundle(KeyAnd…class.java.classLoader)!!");
                return new KeyAndBundle(string, bundle);
            }

            @Override // android.os.Parcelable.Creator
            @NotNull
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public KeyAndBundle[] newArray(int size) {
                return new KeyAndBundle[size];
            }

            public Companion() {
            }
        }

        public KeyAndBundle(@NotNull String compatibilityKey, @NotNull Bundle bundle) {
            Intrinsics.checkNotNullParameter(compatibilityKey, "compatibilityKey");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            this.compatibilityKey = compatibilityKey;
            this.bundle = bundle;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Bundle getBundle() {
            return this.bundle;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof KeyAndBundle)) {
                return false;
            }
            KeyAndBundle keyAndBundle = (KeyAndBundle) other;
            return Intrinsics.m30301c(this.compatibilityKey, keyAndBundle.compatibilityKey) && Intrinsics.m30301c(this.bundle, keyAndBundle.bundle);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getCompatibilityKey() {
            return this.compatibilityKey;
        }

        public int hashCode() {
            return (this.compatibilityKey.hashCode() * 31) + this.bundle.hashCode();
        }

        @NotNull
        public String toString() {
            return "KeyAndBundle(compatibilityKey=" + this.compatibilityKey + ", bundle=" + this.bundle + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.writeString(this.compatibilityKey);
            parcel.writeBundle(this.bundle);
        }
    }

    /* JADX INFO: renamed from: rn.g$d */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {BuildConfig.FLAVOR, "ModalRenderingT", "Lon/d;", "b", "()Lon/d;"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class d extends AbstractC7267m implements Function0<InterfaceC9743d> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AbstractC10782g<ModalRenderingT> f39889i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC10782g<ModalRenderingT> abstractC10782g) {
            super(0);
            this.f39889i = abstractC10782g;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC9743d invoke() {
            InterfaceC9743d interfaceC9743dM39047c = InterfaceC9743d.INSTANCE.m39047c(this.f39889i);
            if (interfaceC9743dM39047c != null) {
                return interfaceC9743dM39047c;
            }
            throw new IllegalStateException(Intrinsics.m30310l("Expected to find either a ViewTreeLifecycleOwner in the view tree, or for the context to be a LifecycleOwner, in ", this.f39889i).toString());
        }
    }

    /* JADX INFO: renamed from: rn.g$e */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m29992d2 = {BuildConfig.FLAVOR, "ModalRenderingT", "Landroid/view/View;", "it", "Landroidx/lifecycle/l;", "a", "(Landroid/view/View;)Landroidx/lifecycle/l;"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class e extends AbstractC7267m implements Function1<View, AbstractC0702l> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AbstractC10782g<ModalRenderingT> f39890i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC10782g<ModalRenderingT> abstractC10782g) {
            super(1);
            this.f39890i = abstractC10782g;
        }

        @Override // p638kotlin.jvm.functions.Function1
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC0702l invoke(@NotNull View it) {
            Intrinsics.checkNotNullParameter(it, "it");
            AbstractC0702l abstractC0702lMo3649a = this.f39890i.getParentLifecycleOwner().mo3649a();
            Intrinsics.checkNotNullExpressionValue(abstractC0702lMo3649a, "parentLifecycleOwner.lifecycle");
            return abstractC0702lMo3649a;
        }
    }

    /* JADX INFO: renamed from: rn.g$f */
    @Metadata(m29991d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b*\u0002\u0000\b\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m29992d2 = {"rn/g$f", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", BuildConfig.FLAVOR, "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "rn/g$f$a", "a", "Lrn/g$f$a;", "()Lrn/g$f$a;", "dismissOnDestroy", "Landroidx/lifecycle/l;", "b", "Landroidx/lifecycle/l;", "getLifecycle", "()Landroidx/lifecycle/l;", "setLifecycle", "(Landroidx/lifecycle/l;)V", "lifecycle", "wf1-container-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class f implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final a dismissOnDestroy;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        public AbstractC0702l lifecycle;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ a<ModalRenderingT> f39893c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AbstractC10782g<ModalRenderingT> f39894d;

        /* JADX INFO: renamed from: rn.g$f$a */
        @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"rn/g$f$a", "Landroidx/lifecycle/f;", "Landroidx/lifecycle/s;", "owner", BuildConfig.FLAVOR, "onDestroy", "(Landroidx/lifecycle/s;)V", "wf1-container-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
        public static final class a implements InterfaceC0690f {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ a<ModalRenderingT> f39895a;

            public a(a<ModalRenderingT> aVar) {
                this.f39895a = aVar;
            }

            @Override // androidx.p637lifecycle.InterfaceC0690f
            public void onDestroy(@NotNull InterfaceC0716s owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                this.f39895a.m42400c();
            }
        }

        public f(a<ModalRenderingT> aVar, AbstractC10782g<ModalRenderingT> abstractC10782g) {
            this.f39893c = aVar;
            this.f39894d = abstractC10782g;
            this.dismissOnDestroy = new a(aVar);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getDismissOnDestroy() {
            return this.dismissOnDestroy;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View v8) {
            Intrinsics.checkNotNullParameter(v8, "v");
            AbstractC0702l abstractC0702lMo3649a = this.f39894d.getParentLifecycleOwner().mo3649a();
            abstractC0702lMo3649a.mo3678a(getDismissOnDestroy());
            this.lifecycle = abstractC0702lMo3649a;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View v8) {
            Intrinsics.checkNotNullParameter(v8, "v");
            AbstractC0702l abstractC0702l = this.lifecycle;
            if (abstractC0702l != null) {
                abstractC0702l.mo3681d(this.dismissOnDestroy);
            }
            this.lifecycle = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC10782g(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        WorkflowViewStub workflowViewStub = new WorkflowViewStub(context, null, 0, 0, 14, null);
        addView(workflowViewStub, new ViewGroup.LayoutParams(-1, -1));
        this.baseViewStub = workflowViewStub;
        this.dialogs = C7220p.m30215k();
        this.parentLifecycleOwner = C13941i.m52687b(EnumC13943k.NONE, new d(this));
        this.stateRegistryAggregator = new C9745f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC9743d getParentLifecycleOwner() {
        return (InterfaceC9743d) this.parentLifecycleOwner.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public abstract a<ModalRenderingT> mo42382b(@NotNull ModalRenderingT initialModalRendering, @NotNull ViewEnvironment initialViewEnvironment);

    /* JADX INFO: renamed from: c */
    public final void m42397c(@NotNull InterfaceC10781f<?, ? extends ModalRenderingT> newScreen, @NotNull ViewEnvironment viewEnvironment) {
        ViewEnvironment viewEnvironment2;
        a<ModalRenderingT> aVarMo42382b;
        Intrinsics.checkNotNullParameter(newScreen, "newScreen");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        this.baseViewStub.m16594c(newScreen.mo18287b(), viewEnvironment);
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        int i11 = 0;
        for (ModalRenderingT modalrenderingt : newScreen.mo18286a()) {
            int i12 = i11 + 1;
            if (i11 >= this.dialogs.size() || !C8795h.m36156a(this.dialogs.get(i11).m42403f(), modalrenderingt)) {
                viewEnvironment2 = viewEnvironment;
                aVarMo42382b = mo42382b(modalrenderingt, viewEnvironment2);
                aVarMo42382b.m42408k(InterfaceC8793g.INSTANCE.m36155a(modalrenderingt, String.valueOf(i11)));
                View viewM42420b = C10783h.m42420b(aVarMo42382b.getDialog());
                if (viewM42420b != null) {
                    InterfaceC9743d.INSTANCE.m39048d(viewM42420b, new e(this));
                    this.stateRegistryAggregator.m39057h(viewM42420b, aVarMo42382b.m42404g());
                    viewM42420b.addOnAttachStateChangeListener(new f(aVarMo42382b, this));
                }
                aVarMo42382b.getDialog().show();
            } else {
                viewEnvironment2 = viewEnvironment;
                aVarMo42382b = a.m42398b(this.dialogs.get(i11), modalrenderingt, viewEnvironment2, null, null, 12, null);
                mo42383d(aVarMo42382b);
            }
            arrayList.add(aVarMo42382b);
            i11 = i12;
            viewEnvironment = viewEnvironment2;
        }
        Iterator it = CollectionsKt.m30050u0(this.dialogs, arrayList).iterator();
        while (it.hasNext()) {
            ((a) it.next()).m42400c();
        }
        C9745f c9745f = this.stateRegistryAggregator;
        ArrayList arrayList2 = new ArrayList(C7222q.m30228u(arrayList, 10));
        int size = arrayList.size();
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            arrayList2.add(((a) obj).m42404g());
        }
        c9745f.m39059j(arrayList2);
        this.dialogs = arrayList;
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo42383d(@NotNull a<ModalRenderingT> dialogRef);

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC4072i interfaceC4072iM39042c = C9742c.f36566a.m39042c(this);
        InterfaceC8793g.Companion companion = InterfaceC8793g.INSTANCE;
        AbstractC8798i0<?> abstractC8798i0M36182d = C8800j0.m36182d(this);
        Object objMo36169c = abstractC8798i0M36182d == null ? null : abstractC8798i0M36182d.mo36169c();
        if (objMo36169c == null) {
            objMo36169c = null;
        }
        Intrinsics.checkNotNull(objMo36169c);
        this.stateRegistryAggregator.m39055f(InterfaceC8793g.Companion.m36154b(companion, objMo36169c, null, 2, null), interfaceC4072iM39042c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.stateRegistryAggregator.m39056g();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(@NotNull Parcelable state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Unit unit = null;
        c cVar = state instanceof c ? (c) state : null;
        if (cVar != null) {
            if (cVar.m42413a().size() == this.dialogs.size()) {
                List<KeyAndBundle> listM42413a = cVar.m42413a();
                List<a<ModalRenderingT>> list = this.dialogs;
                Iterator<T> it = listM42413a.iterator();
                Iterator<T> it2 = list.iterator();
                ArrayList arrayList = new ArrayList(Math.min(C7222q.m30228u(listM42413a, 10), C7222q.m30228u(list, 10)));
                while (it.hasNext() && it2.hasNext()) {
                    ((a) it2.next()).m42406i((KeyAndBundle) it.next());
                    arrayList.add(Unit.f28062a);
                }
            }
            super.onRestoreInstanceState(((c) state).getSuperState());
            unit = Unit.f28062a;
        }
        if (unit == null) {
            super.onRestoreInstanceState(super.onSaveInstanceState());
        }
    }

    @Override // android.view.View
    @NotNull
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Intrinsics.checkNotNull(parcelableOnSaveInstanceState);
        List<a<ModalRenderingT>> list = this.dialogs;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((a) it.next()).m42407j());
        }
        return new c(parcelableOnSaveInstanceState, arrayList);
    }

    /* JADX INFO: renamed from: rn.g$c */
    @Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0012B!\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0016"}, m29992d2 = {"Lrn/g$c;", "Landroid/view/View$BaseSavedState;", "Landroid/os/Parcelable;", "superState", BuildConfig.FLAVOR, "Lrn/g$b;", "dialogBundles", "<init>", "(Landroid/os/Parcelable;Ljava/util/List;)V", "Landroid/os/Parcel;", Payload.SOURCE, "(Landroid/os/Parcel;)V", "out", BuildConfig.FLAVOR, "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "CREATOR", "wf1-container-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class c extends View.BaseSavedState {

        /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final List<KeyAndBundle> dialogBundles;

        /* JADX INFO: renamed from: rn.g$c$a, reason: from kotlin metadata */
        @Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lrn/g$c$a;", "Landroid/os/Parcelable$Creator;", "Lrn/g$c;", "<init>", "()V", "Landroid/os/Parcel;", Payload.SOURCE, "a", "(Landroid/os/Parcel;)Lrn/g$c;", BuildConfig.FLAVOR, "size", BuildConfig.FLAVOR, "b", "(I)[Lrn/g$c;", "wf1-container-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
        public static final class Companion implements Parcelable.Creator<c> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Override // android.os.Parcelable.Creator
            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c createFromParcel(@NotNull Parcel source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return new c(source);
            }

            @Override // android.os.Parcelable.Creator
            @NotNull
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c[] newArray(int size) {
                return new c[size];
            }

            public Companion() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@Nullable Parcelable parcelable, @NotNull List<KeyAndBundle> dialogBundles) {
            super(parcelable);
            Intrinsics.checkNotNullParameter(dialogBundles, "dialogBundles");
            this.dialogBundles = dialogBundles;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final List<KeyAndBundle> m42413a() {
            return this.dialogBundles;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NotNull Parcel out, int flags) {
            Intrinsics.checkNotNullParameter(out, "out");
            super.writeToParcel(out, flags);
            out.writeTypedList(this.dialogBundles);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull Parcel source) {
            super(source);
            Intrinsics.checkNotNullParameter(source, "source");
            ArrayList arrayList = new ArrayList();
            source.readTypedList(arrayList, KeyAndBundle.INSTANCE);
            this.dialogBundles = arrayList;
        }
    }

    /* JADX INFO: renamed from: rn.g$a */
    @Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0005\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\nJ=\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b'\u0010\u001fR\"\u0010.\u001a\u00020(8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b'\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, m29992d2 = {"Lrn/g$a;", BuildConfig.FLAVOR, "ModalRenderingT", "modalRendering", "Lnn/z;", "viewEnvironment", "Landroid/app/Dialog;", "dialog", "extra", "<init>", "(Ljava/lang/Object;Lnn/z;Landroid/app/Dialog;Ljava/lang/Object;)V", "a", "(Ljava/lang/Object;Lnn/z;Landroid/app/Dialog;Ljava/lang/Object;)Lrn/g$a;", "Lrn/g$b;", "j", "()Lrn/g$b;", "keyAndBundle", BuildConfig.FLAVOR, "i", "(Lrn/g$b;)V", "c", "()V", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "hashCode", "()I", "Ljava/lang/Object;", "f", "()Ljava/lang/Object;", "b", "Lnn/z;", "h", "()Lnn/z;", "Landroid/app/Dialog;", "d", "()Landroid/app/Dialog;", "e", BuildConfig.FLAVOR, "Ljava/lang/String;", "g", "()Ljava/lang/String;", "k", "(Ljava/lang/String;)V", "savedStateRegistryKey", "wf1-container-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class a<ModalRenderingT> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final ModalRenderingT modalRendering;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final ViewEnvironment viewEnvironment;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final Dialog dialog;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        public final Object extra;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public String savedStateRegistryKey;

        public a(@NotNull ModalRenderingT modalRendering, @NotNull ViewEnvironment viewEnvironment, @NotNull Dialog dialog, @Nullable Object obj) {
            Intrinsics.checkNotNullParameter(modalRendering, "modalRendering");
            Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            this.modalRendering = modalRendering;
            this.viewEnvironment = viewEnvironment;
            this.dialog = dialog;
            this.extra = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ a m42398b(a aVar, Object obj, ViewEnvironment viewEnvironment, Dialog dialog, Object obj2, int i10, Object obj3) {
            if ((i10 & 1) != 0) {
                obj = aVar.modalRendering;
            }
            if ((i10 & 2) != 0) {
                viewEnvironment = aVar.viewEnvironment;
            }
            if ((i10 & 4) != 0) {
                dialog = aVar.dialog;
            }
            if ((i10 & 8) != 0) {
                obj2 = aVar.extra;
            }
            return aVar.m42399a(obj, viewEnvironment, dialog, obj2);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a<ModalRenderingT> m42399a(@NotNull ModalRenderingT modalRendering, @NotNull ViewEnvironment viewEnvironment, @NotNull Dialog dialog, @Nullable Object extra) {
            Intrinsics.checkNotNullParameter(modalRendering, "modalRendering");
            Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            a<ModalRenderingT> aVar = new a<>(modalRendering, viewEnvironment, dialog, extra);
            aVar.m42408k(m42404g());
            return aVar;
        }

        /* JADX INFO: renamed from: c */
        public final void m42400c() {
            InterfaceC9743d interfaceC9743dM39047c;
            View viewM42420b = C10783h.m42420b(this.dialog);
            if (viewM42420b != null && (interfaceC9743dM39047c = InterfaceC9743d.INSTANCE.m39047c(viewM42420b)) != null) {
                interfaceC9743dM39047c.mo39038K();
            }
            this.dialog.dismiss();
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final Dialog getDialog() {
            return this.dialog;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final Object getExtra() {
            return this.extra;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.m30301c(a.class, other == null ? null : other.getClass())) {
                return false;
            }
            if (other != null) {
                return Intrinsics.m30301c(this.dialog, ((a) other).dialog);
            }
            throw new NullPointerException("null cannot be cast to non-null type com.squareup.workflow1.ui.modal.ModalContainer.DialogRef<*>");
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final ModalRenderingT m42403f() {
            return this.modalRendering;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final String m42404g() {
            String str = this.savedStateRegistryKey;
            if (str != null) {
                return str;
            }
            Intrinsics.m30319u("savedStateRegistryKey");
            return null;
        }

        @NotNull
        /* JADX INFO: renamed from: h, reason: from getter */
        public final ViewEnvironment getViewEnvironment() {
            return this.viewEnvironment;
        }

        public int hashCode() {
            return this.dialog.hashCode();
        }

        /* JADX INFO: renamed from: i */
        public final void m42406i(@NotNull KeyAndBundle keyAndBundle) {
            Intrinsics.checkNotNullParameter(keyAndBundle, "keyAndBundle");
            if (Intrinsics.m30301c(InterfaceC8793g.Companion.m36154b(InterfaceC8793g.INSTANCE, this.modalRendering, null, 2, null), keyAndBundle.getCompatibilityKey())) {
                Window window = this.dialog.getWindow();
                Intrinsics.checkNotNull(window);
                window.restoreHierarchyState(keyAndBundle.getBundle());
            }
        }

        @NotNull
        /* JADX INFO: renamed from: j */
        public final KeyAndBundle m42407j() {
            Window window = this.dialog.getWindow();
            Intrinsics.checkNotNull(window);
            Bundle saved = window.saveHierarchyState();
            String strM36154b = InterfaceC8793g.Companion.m36154b(InterfaceC8793g.INSTANCE, this.modalRendering, null, 2, null);
            Intrinsics.checkNotNullExpressionValue(saved, "saved");
            return new KeyAndBundle(strM36154b, saved);
        }

        /* JADX INFO: renamed from: k */
        public final void m42408k(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.savedStateRegistryKey = str;
        }

        public /* synthetic */ a(Object obj, ViewEnvironment viewEnvironment, Dialog dialog, Object obj2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, viewEnvironment, dialog, (i10 & 8) != 0 ? null : obj2);
        }
    }
}
