package p396qq;

import android.os.Parcel;
import android.os.Parcelable;
import ar.InterfaceC0930f;
import com.github.luben.zstd.BuildConfig;
import mq.AbstractC8181b0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qq.b, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001d\u0010\"R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b)\u0010\"¨\u0006*"}, m29992d2 = {"Lqq/b;", "Lar/f;", BuildConfig.FLAVOR, "stepName", "Lmq/b0;", "centerCapture", "leftCapture", "rightCapture", "upCapture", "downCapture", "<init>", "(Ljava/lang/String;Lmq/b0;Lmq/b0;Lmq/b0;Lmq/b0;Lmq/b0;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "f", "b", "Lmq/b0;", "()Lmq/b0;", "c", "getLeftCapture", "d", "getRightCapture", "e", "getUpCapture", "getDownCapture", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final /* data */ class SelfieStepData implements InterfaceC0930f {

    @NotNull
    public static final Parcelable.Creator<SelfieStepData> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String stepName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final AbstractC8181b0 centerCapture;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final AbstractC8181b0 leftCapture;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final AbstractC8181b0 rightCapture;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final AbstractC8181b0 upCapture;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final AbstractC8181b0 downCapture;

    /* JADX INFO: renamed from: qq.b$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements Parcelable.Creator<SelfieStepData> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SelfieStepData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SelfieStepData(parcel.readString(), (AbstractC8181b0) parcel.readParcelable(SelfieStepData.class.getClassLoader()), (AbstractC8181b0) parcel.readParcelable(SelfieStepData.class.getClassLoader()), (AbstractC8181b0) parcel.readParcelable(SelfieStepData.class.getClassLoader()), (AbstractC8181b0) parcel.readParcelable(SelfieStepData.class.getClassLoader()), (AbstractC8181b0) parcel.readParcelable(SelfieStepData.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SelfieStepData[] newArray(int i10) {
            return new SelfieStepData[i10];
        }
    }

    public SelfieStepData(@NotNull String stepName, @Nullable AbstractC8181b0 abstractC8181b0, @Nullable AbstractC8181b0 abstractC8181b1, @Nullable AbstractC8181b0 abstractC8181b2, @Nullable AbstractC8181b0 abstractC8181b3, @Nullable AbstractC8181b0 abstractC8181b4) {
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        this.stepName = stepName;
        this.centerCapture = abstractC8181b0;
        this.leftCapture = abstractC8181b1;
        this.rightCapture = abstractC8181b2;
        this.upCapture = abstractC8181b3;
        this.downCapture = abstractC8181b4;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final AbstractC8181b0 getCenterCapture() {
        return this.centerCapture;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelfieStepData)) {
            return false;
        }
        SelfieStepData selfieStepData = (SelfieStepData) other;
        return Intrinsics.m30301c(this.stepName, selfieStepData.stepName) && Intrinsics.m30301c(this.centerCapture, selfieStepData.centerCapture) && Intrinsics.m30301c(this.leftCapture, selfieStepData.leftCapture) && Intrinsics.m30301c(this.rightCapture, selfieStepData.rightCapture) && Intrinsics.m30301c(this.upCapture, selfieStepData.upCapture) && Intrinsics.m30301c(this.downCapture, selfieStepData.downCapture);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public String getStepName() {
        return this.stepName;
    }

    public int hashCode() {
        int iHashCode = this.stepName.hashCode() * 31;
        AbstractC8181b0 abstractC8181b0 = this.centerCapture;
        int iHashCode2 = (iHashCode + (abstractC8181b0 == null ? 0 : abstractC8181b0.hashCode())) * 31;
        AbstractC8181b0 abstractC8181b1 = this.leftCapture;
        int iHashCode3 = (iHashCode2 + (abstractC8181b1 == null ? 0 : abstractC8181b1.hashCode())) * 31;
        AbstractC8181b0 abstractC8181b2 = this.rightCapture;
        int iHashCode4 = (iHashCode3 + (abstractC8181b2 == null ? 0 : abstractC8181b2.hashCode())) * 31;
        AbstractC8181b0 abstractC8181b3 = this.upCapture;
        int iHashCode5 = (iHashCode4 + (abstractC8181b3 == null ? 0 : abstractC8181b3.hashCode())) * 31;
        AbstractC8181b0 abstractC8181b4 = this.downCapture;
        return iHashCode5 + (abstractC8181b4 != null ? abstractC8181b4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SelfieStepData(stepName=" + this.stepName + ", centerCapture=" + this.centerCapture + ", leftCapture=" + this.leftCapture + ", rightCapture=" + this.rightCapture + ", upCapture=" + this.upCapture + ", downCapture=" + this.downCapture + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.stepName);
        dest.writeParcelable(this.centerCapture, flags);
        dest.writeParcelable(this.leftCapture, flags);
        dest.writeParcelable(this.rightCapture, flags);
        dest.writeParcelable(this.upCapture, flags);
        dest.writeParcelable(this.downCapture, flags);
    }
}
