package com.withpersona.sdk2.inquiry.steps.p055ui.components;

import android.os.Parcel;
import android.os.Parcelable;
import bs.InterfaceC1397a;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.JsonLogicBoolean;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputCheckboxGroup;
import hn.InterfaceC6233g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p397qr.InterfaceC10412h0;
import p397qr.InterfaceC10466o5;
import p397qr.InterfaceC10516w;
import p397qr.InterfaceC10529x5;
import p638kotlin.Metadata;
import p638kotlin.collections.C7223q0;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import sr.C11107o;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00020\u00000\u0004B;\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fB\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u000e\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\u00002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001eJL\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b#\u0010\u0018J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\"R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u00101\u001a\u0004\b5\u00103R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R&\u0010B\u001a\b\u0012\u0004\u0012\u00020;0:8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b<\u0010=\u0012\u0004\b@\u0010A\u001a\u0004\b>\u0010?R(\u0010I\u001a\u00020C8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0004\b\u001f\u0010D\u0012\u0004\bH\u0010A\u001a\u0004\b<\u0010E\"\u0004\bF\u0010G¨\u0006J"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputCheckboxGroupComponent;", "Lqr/x5;", "Lqr/w;", "Lqr/h0;", "Lqr/o5;", BuildConfig.FLAVOR, "name", BuildConfig.FLAVOR, "value", "Lcom/withpersona/sdk2/inquiry/network/dto/JsonLogicBoolean;", "hidden", "disabled", BuildConfig.FLAVOR, "lastValueUpdateTs", "<init>", "(Ljava/lang/String;Ljava/util/Set;Lcom/withpersona/sdk2/inquiry/network/dto/JsonLogicBoolean;Lcom/withpersona/sdk2/inquiry/network/dto/JsonLogicBoolean;J)V", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputCheckboxGroup;", "config", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/InputCheckboxGroup;)V", "newValue", "n", "(Ljava/util/Set;)Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputCheckboxGroupComponent;", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "g", "(Ljava/lang/String;Ljava/util/Set;Lcom/withpersona/sdk2/inquiry/network/dto/JsonLogicBoolean;Lcom/withpersona/sdk2/inquiry/network/dto/JsonLogicBoolean;J)Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputCheckboxGroupComponent;", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getName", "b", "Ljava/util/Set;", "k", "()Ljava/util/Set;", "c", "Lcom/withpersona/sdk2/inquiry/network/dto/JsonLogicBoolean;", "getHidden", "()Lcom/withpersona/sdk2/inquiry/network/dto/JsonLogicBoolean;", "d", "getDisabled", "e", "J", "S0", "()J", BuildConfig.FLAVOR, "Lbs/a;", "f", "Ljava/util/List;", "i", "()Ljava/util/List;", "getAssociatedViews$annotations", "()V", "associatedViews", "Lsr/o;", "Lsr/o;", "()Lsr/o;", "l", "(Lsr/o;)V", "getStringSetController$annotations", "stringSetController", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final /* data */ class InputCheckboxGroupComponent implements InterfaceC10529x5, InterfaceC10516w, InterfaceC10412h0, InterfaceC10466o5<InputCheckboxGroupComponent> {

    @NotNull
    public static final Parcelable.Creator<InputCheckboxGroupComponent> CREATOR = new C3370a();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Set<String> value;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final JsonLogicBoolean hidden;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final JsonLogicBoolean disabled;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final long lastValueUpdateTs;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC1397a> associatedViews;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public C11107o stringSetController;

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.steps.ui.components.InputCheckboxGroupComponent$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class C3370a implements Parcelable.Creator<InputCheckboxGroupComponent> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InputCheckboxGroupComponent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i10 = parcel.readInt();
            LinkedHashSet linkedHashSet = new LinkedHashSet(i10);
            for (int i11 = 0; i11 != i10; i11++) {
                linkedHashSet.add(parcel.readString());
            }
            return new InputCheckboxGroupComponent(string, linkedHashSet, (JsonLogicBoolean) parcel.readParcelable(InputCheckboxGroupComponent.class.getClassLoader()), (JsonLogicBoolean) parcel.readParcelable(InputCheckboxGroupComponent.class.getClassLoader()), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InputCheckboxGroupComponent[] newArray(int i10) {
            return new InputCheckboxGroupComponent[i10];
        }
    }

    public InputCheckboxGroupComponent(@NotNull String name, @NotNull Set<String> value, @Nullable JsonLogicBoolean jsonLogicBoolean, @Nullable JsonLogicBoolean jsonLogicBoolean2, long j10) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.name = name;
        this.value = value;
        this.hidden = jsonLogicBoolean;
        this.disabled = jsonLogicBoolean2;
        this.lastValueUpdateTs = j10;
        this.associatedViews = new ArrayList();
        this.stringSetController = new C11107o(value);
    }

    @InterfaceC6233g(ignore = true)
    public static /* synthetic */ void getStringSetController$annotations() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public static /* synthetic */ InputCheckboxGroupComponent m17901j(InputCheckboxGroupComponent inputCheckboxGroupComponent, String str, Set set, JsonLogicBoolean jsonLogicBoolean, JsonLogicBoolean jsonLogicBoolean2, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = inputCheckboxGroupComponent.name;
        }
        if ((i10 & 2) != 0) {
            set = inputCheckboxGroupComponent.value;
        }
        if ((i10 & 4) != 0) {
            jsonLogicBoolean = inputCheckboxGroupComponent.hidden;
        }
        if ((i10 & 8) != 0) {
            jsonLogicBoolean2 = inputCheckboxGroupComponent.disabled;
        }
        if ((i10 & 16) != 0) {
            j10 = inputCheckboxGroupComponent.lastValueUpdateTs;
        }
        long j11 = j10;
        return inputCheckboxGroupComponent.m17904g(str, set, jsonLogicBoolean, jsonLogicBoolean2, j11);
    }

    @Override // p397qr.InterfaceC10529x5
    /* JADX INFO: renamed from: S0, reason: from getter */
    public long getLastValueUpdateTs() {
        return this.lastValueUpdateTs;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InputCheckboxGroupComponent)) {
            return false;
        }
        InputCheckboxGroupComponent inputCheckboxGroupComponent = (InputCheckboxGroupComponent) other;
        return Intrinsics.m30301c(this.name, inputCheckboxGroupComponent.name) && Intrinsics.m30301c(this.value, inputCheckboxGroupComponent.value) && Intrinsics.m30301c(this.hidden, inputCheckboxGroupComponent.hidden) && Intrinsics.m30301c(this.disabled, inputCheckboxGroupComponent.disabled) && this.lastValueUpdateTs == inputCheckboxGroupComponent.lastValueUpdateTs;
    }

    @Override // p397qr.InterfaceC10466o5
    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public C11107o getStringSetController() {
        return this.stringSetController;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final InputCheckboxGroupComponent m17904g(@NotNull String name, @NotNull Set<String> value, @Nullable JsonLogicBoolean hidden, @Nullable JsonLogicBoolean disabled, long lastValueUpdateTs) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        return new InputCheckboxGroupComponent(name, value, hidden, disabled, lastValueUpdateTs);
    }

    @Override // p397qr.InterfaceC10516w
    @Nullable
    public JsonLogicBoolean getDisabled() {
        return this.disabled;
    }

    @Override // p397qr.InterfaceC10412h0
    @Nullable
    public JsonLogicBoolean getHidden() {
        return this.hidden;
    }

    @Override // p397qr.InterfaceC10529x5
    @NotNull
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = ((this.name.hashCode() * 31) + this.value.hashCode()) * 31;
        JsonLogicBoolean jsonLogicBoolean = this.hidden;
        int iHashCode2 = (iHashCode + (jsonLogicBoolean == null ? 0 : jsonLogicBoolean.hashCode())) * 31;
        JsonLogicBoolean jsonLogicBoolean2 = this.disabled;
        return ((iHashCode2 + (jsonLogicBoolean2 != null ? jsonLogicBoolean2.hashCode() : 0)) * 31) + Long.hashCode(this.lastValueUpdateTs);
    }

    @Override // p397qr.InterfaceC10412h0
    @NotNull
    /* JADX INFO: renamed from: i */
    public List<InterfaceC1397a> mo17819i() {
        return this.associatedViews;
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final Set<String> m17905k() {
        return this.value;
    }

    /* JADX INFO: renamed from: l */
    public void m17906l(@NotNull C11107o c11107o) {
        Intrinsics.checkNotNullParameter(c11107o, "<set-?>");
        this.stringSetController = c11107o;
    }

    @Override // p397qr.InterfaceC10466o5
    @NotNull
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public InputCheckboxGroupComponent mo17902a(@NotNull Set<String> newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        InputCheckboxGroupComponent inputCheckboxGroupComponentM17901j = m17901j(this, null, newValue, null, null, System.currentTimeMillis(), 13, null);
        inputCheckboxGroupComponentM17901j.m17906l(getStringSetController());
        return inputCheckboxGroupComponentM17901j;
    }

    @NotNull
    public String toString() {
        return "InputCheckboxGroupComponent(name=" + this.name + ", value=" + this.value + ", hidden=" + this.hidden + ", disabled=" + this.disabled + ", lastValueUpdateTs=" + this.lastValueUpdateTs + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.name);
        Set<String> set = this.value;
        dest.writeInt(set.size());
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            dest.writeString(it.next());
        }
        dest.writeParcelable(this.hidden, flags);
        dest.writeParcelable(this.disabled, flags);
        dest.writeLong(this.lastValueUpdateTs);
    }

    public /* synthetic */ InputCheckboxGroupComponent(String str, Set set, JsonLogicBoolean jsonLogicBoolean, JsonLogicBoolean jsonLogicBoolean2, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, set, jsonLogicBoolean, jsonLogicBoolean2, (i10 & 16) != 0 ? 0L : j10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InputCheckboxGroupComponent(@NotNull InputCheckboxGroup config) {
        List<String> prefill;
        Set setQ0;
        Intrinsics.checkNotNullParameter(config, "config");
        String name = config.getName();
        InputCheckboxGroup.Attributes attributes = config.getAttributes();
        Set setM30231d = (attributes == null || (prefill = attributes.getPrefill()) == null || (setQ0 = CollectionsKt.m30018Q0(prefill)) == null) ? C7223q0.m30231d() : setQ0;
        InputCheckboxGroup.Attributes attributes2 = config.getAttributes();
        JsonLogicBoolean hidden = attributes2 != null ? attributes2.getHidden() : null;
        InputCheckboxGroup.Attributes attributes3 = config.getAttributes();
        this(name, setM30231d, hidden, attributes3 != null ? attributes3.getDisabled() : null, 0L, 16, null);
    }
}
