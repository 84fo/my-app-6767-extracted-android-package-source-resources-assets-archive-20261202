package p481ul;

import android.graphics.Bitmap;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ul.a, reason: from toString */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b(\b\u0080\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018Jz\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b#\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b#\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\"\u001a\u0004\b-\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b*\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010%\u001a\u0004\b4\u0010\u001eR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b&\u00105\u001a\u0004\b,\u00106R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b/\u00107\u001a\u0004\b'\u00108R\u0011\u0010;\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0011\u0010=\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b<\u0010:¨\u0006>"}, m29992d2 = {"Lul/a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "callId", BuildConfig.FLAVOR, "notificationId", "record", BuildConfig.FLAVOR, "callerUserId", "callerName", "Lul/j;", "phase", "Lul/n0;", "ringStage", "endCause", "Landroid/graphics/Bitmap;", "callerAvatar", "Lul/e;", "avatarLoad", "<init>", "(Ljava/lang/String;IILjava/lang/Long;Ljava/lang/String;Lul/j;Lul/n0;ILandroid/graphics/Bitmap;Lul/e;)V", "stage", BuildConfig.FLAVOR, "m", "(Lul/n0;)Z", "a", "(Ljava/lang/String;IILjava/lang/Long;Ljava/lang/String;Lul/j;Lul/n0;ILandroid/graphics/Bitmap;Lul/e;)Lul/a;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "I", "i", "c", "k", "Ljava/lang/Long;", "g", "()Ljava/lang/Long;", "e", "f", "Lul/j;", "j", "()Lul/j;", "Lul/n0;", "getRingStage", "()Lul/n0;", "h", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "Lul/e;", "()Lul/e;", "l", "()Z", "isAlerting", "n", "isOver", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final /* data */ class ActiveCall {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String callId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int notificationId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int record;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final Long callerUserId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String callerName;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC11774j phase;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC11783n0 ringStage;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final int endCause;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap callerAvatar;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC11764e avatarLoad;

    public ActiveCall(@NotNull String callId, int i10, int i11, @Nullable Long l10, @Nullable String str, @NotNull EnumC11774j phase, @NotNull EnumC11783n0 ringStage, int i12, @Nullable Bitmap bitmap, @NotNull EnumC11764e avatarLoad) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(ringStage, "ringStage");
        Intrinsics.checkNotNullParameter(avatarLoad, "avatarLoad");
        this.callId = callId;
        this.notificationId = i10;
        this.record = i11;
        this.callerUserId = l10;
        this.callerName = str;
        this.phase = phase;
        this.ringStage = ringStage;
        this.endCause = i12;
        this.callerAvatar = bitmap;
        this.avatarLoad = avatarLoad;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ActiveCall m45560b(ActiveCall activeCall, String str, int i10, int i11, Long l10, String str2, EnumC11774j enumC11774j, EnumC11783n0 enumC11783n0, int i12, Bitmap bitmap, EnumC11764e enumC11764e, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = activeCall.callId;
        }
        if ((i13 & 2) != 0) {
            i10 = activeCall.notificationId;
        }
        if ((i13 & 4) != 0) {
            i11 = activeCall.record;
        }
        if ((i13 & 8) != 0) {
            l10 = activeCall.callerUserId;
        }
        if ((i13 & 16) != 0) {
            str2 = activeCall.callerName;
        }
        if ((i13 & 32) != 0) {
            enumC11774j = activeCall.phase;
        }
        if ((i13 & 64) != 0) {
            enumC11783n0 = activeCall.ringStage;
        }
        if ((i13 & Barcode.FORMAT_ITF) != 0) {
            i12 = activeCall.endCause;
        }
        if ((i13 & Barcode.FORMAT_QR_CODE) != 0) {
            bitmap = activeCall.callerAvatar;
        }
        if ((i13 & Barcode.FORMAT_UPC_A) != 0) {
            enumC11764e = activeCall.avatarLoad;
        }
        Bitmap bitmap2 = bitmap;
        EnumC11764e enumC11764e2 = enumC11764e;
        EnumC11783n0 enumC11783n1 = enumC11783n0;
        int i14 = i12;
        String str3 = str2;
        EnumC11774j enumC11774j2 = enumC11774j;
        return activeCall.m45561a(str, i10, i11, l10, str3, enumC11774j2, enumC11783n1, i14, bitmap2, enumC11764e2);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ActiveCall m45561a(@NotNull String callId, int notificationId, int record, @Nullable Long callerUserId, @Nullable String callerName, @NotNull EnumC11774j phase, @NotNull EnumC11783n0 ringStage, int endCause, @Nullable Bitmap callerAvatar, @NotNull EnumC11764e avatarLoad) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(ringStage, "ringStage");
        Intrinsics.checkNotNullParameter(avatarLoad, "avatarLoad");
        return new ActiveCall(callId, notificationId, record, callerUserId, callerName, phase, ringStage, endCause, callerAvatar, avatarLoad);
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final EnumC11764e getAvatarLoad() {
        return this.avatarLoad;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCallId() {
        return this.callId;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Bitmap getCallerAvatar() {
        return this.callerAvatar;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActiveCall)) {
            return false;
        }
        ActiveCall activeCall = (ActiveCall) other;
        return Intrinsics.m30301c(this.callId, activeCall.callId) && this.notificationId == activeCall.notificationId && this.record == activeCall.record && Intrinsics.m30301c(this.callerUserId, activeCall.callerUserId) && Intrinsics.m30301c(this.callerName, activeCall.callerName) && this.phase == activeCall.phase && this.ringStage == activeCall.ringStage && this.endCause == activeCall.endCause && Intrinsics.m30301c(this.callerAvatar, activeCall.callerAvatar) && this.avatarLoad == activeCall.avatarLoad;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getCallerName() {
        return this.callerName;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final Long getCallerUserId() {
        return this.callerUserId;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getEndCause() {
        return this.endCause;
    }

    public int hashCode() {
        int iHashCode = ((((this.callId.hashCode() * 31) + Integer.hashCode(this.notificationId)) * 31) + Integer.hashCode(this.record)) * 31;
        Long l10 = this.callerUserId;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str = this.callerName;
        int iHashCode3 = (((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.phase.hashCode()) * 31) + this.ringStage.hashCode()) * 31) + Integer.hashCode(this.endCause)) * 31;
        Bitmap bitmap = this.callerAvatar;
        return ((iHashCode3 + (bitmap != null ? bitmap.hashCode() : 0)) * 31) + this.avatarLoad.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getNotificationId() {
        return this.notificationId;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final EnumC11774j getPhase() {
        return this.phase;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getRecord() {
        return this.record;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m45571l() {
        return m45572m(EnumC11783n0.ALERTING);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m45572m(@NotNull EnumC11783n0 stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        return this.phase == EnumC11774j.RINGING && this.ringStage == stage;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m45573n() {
        EnumC11774j enumC11774j = this.phase;
        return enumC11774j == EnumC11774j.MISSED || enumC11774j == EnumC11774j.ENDED;
    }

    @NotNull
    public String toString() {
        return "ActiveCall(callId=" + this.callId + ", notificationId=" + this.notificationId + ", record=" + this.record + ", callerUserId=" + this.callerUserId + ", callerName=" + this.callerName + ", phase=" + this.phase + ", ringStage=" + this.ringStage + ", endCause=" + this.endCause + ", callerAvatar=" + this.callerAvatar + ", avatarLoad=" + this.avatarLoad + ")";
    }

    public /* synthetic */ ActiveCall(String str, int i10, int i11, Long l10, String str2, EnumC11774j enumC11774j, EnumC11783n0 enumC11783n0, int i12, Bitmap bitmap, EnumC11764e enumC11764e, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, i11, (i13 & 8) != 0 ? null : l10, (i13 & 16) != 0 ? null : str2, (i13 & 32) != 0 ? EnumC11774j.RINGING : enumC11774j, (i13 & 64) != 0 ? EnumC11783n0.WAITING_FOR_TURN : enumC11783n0, (i13 & Barcode.FORMAT_ITF) != 0 ? 0 : i12, (i13 & Barcode.FORMAT_QR_CODE) != 0 ? null : bitmap, (i13 & Barcode.FORMAT_UPC_A) != 0 ? EnumC11764e.NOT_STARTED : enumC11764e);
    }
}
