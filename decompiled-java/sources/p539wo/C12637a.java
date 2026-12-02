package p539wo;

import android.os.Parcel;
import android.os.Parcelable;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p509vo.IdConfig;
import p509vo.InterfaceC12267y3;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: wo.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0012B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0003\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m29992d2 = {"Lwo/a;", "Landroid/os/Parcelable;", BuildConfig.FLAVOR, "isEnabled", "extractTextFromImage", "Lvo/d3$c;", "idSideConfig", "<init>", "(ZZLvo/d3$c;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Z", "()Z", "b", "c", "Lvo/d3$c;", "f", "()Lvo/d3$c;", "d", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12637a implements Parcelable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean isEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean extractTextFromImage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final IdConfig.IdSideConfig idSideConfig;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<C12637a> CREATOR = new b();

    /* JADX INFO: renamed from: wo.a$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lwo/a$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "isEnabled", "extractTextFromImage", "Lvo/d3$c;", "idSideConfig", "Lwo/a;", "b", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lvo/d3$c;)Lwo/a;", "a", "()Lvo/d3$c;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final IdConfig.IdSideConfig m48305a() {
            return new IdConfig.IdSideConfig("unknown", IdConfig.e.Front, InterfaceC12267y3.f.b.f45128a, new IdConfig.AutoCaptureConfig(null, 1, null), new IdConfig.ManualCaptureConfig(true, 0L));
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C12637a m48306b(@Nullable Boolean isEnabled, @Nullable Boolean extractTextFromImage, @Nullable IdConfig.IdSideConfig idSideConfig) {
            boolean zBooleanValue = isEnabled != null ? isEnabled.booleanValue() : false;
            boolean zBooleanValue2 = extractTextFromImage != null ? extractTextFromImage.booleanValue() : true;
            if (idSideConfig == null) {
                idSideConfig = m48305a();
            }
            return new C12637a(zBooleanValue, zBooleanValue2, idSideConfig);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: wo.a$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements Parcelable.Creator<C12637a> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C12637a createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new C12637a(parcel.readInt() != 0, parcel.readInt() != 0, IdConfig.IdSideConfig.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C12637a[] newArray(int i10) {
            return new C12637a[i10];
        }
    }

    public C12637a(boolean z10, boolean z11, @NotNull IdConfig.IdSideConfig idSideConfig) {
        Intrinsics.checkNotNullParameter(idSideConfig, "idSideConfig");
        this.isEnabled = z10;
        this.extractTextFromImage = z11;
        this.idSideConfig = idSideConfig;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getExtractTextFromImage() {
        return this.extractTextFromImage;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final IdConfig.IdSideConfig getIdSideConfig() {
        return this.idSideConfig;
    }

    /* JADX INFO: renamed from: isEnabled, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isEnabled ? 1 : 0);
        dest.writeInt(this.extractTextFromImage ? 1 : 0);
        this.idSideConfig.writeToParcel(dest, flags);
    }
}
