package sn;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: sn.y */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, m29992d2 = {"Lsn/y;", BuildConfig.FLAVOR, "c", "d", "e", "a", "b", "Lsn/y$a;", "Lsn/y$b;", "Lsn/y$c;", "Lsn/y$d;", "Lsn/y$e;", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC11066y {

    /* JADX INFO: renamed from: sn.y$a, reason: from toString */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m29992d2 = {"Lsn/y$a;", "Lsn/y;", BuildConfig.FLAVOR, "wasRecordingInterrupted", "isClosedDueToBadCameraConfiguration", "<init>", "(ZZ)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class Closed implements InterfaceC11066y {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean wasRecordingInterrupted;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isClosedDueToBadCameraConfiguration;

        public Closed(boolean z10, boolean z11) {
            this.wasRecordingInterrupted = z10;
            this.isClosedDueToBadCameraConfiguration = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getWasRecordingInterrupted() {
            return this.wasRecordingInterrupted;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsClosedDueToBadCameraConfiguration() {
            return this.isClosedDueToBadCameraConfiguration;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Closed)) {
                return false;
            }
            Closed closed = (Closed) other;
            return this.wasRecordingInterrupted == closed.wasRecordingInterrupted && this.isClosedDueToBadCameraConfiguration == closed.isClosedDueToBadCameraConfiguration;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.wasRecordingInterrupted) * 31) + Boolean.hashCode(this.isClosedDueToBadCameraConfiguration);
        }

        @NotNull
        public String toString() {
            return "Closed(wasRecordingInterrupted=" + this.wasRecordingInterrupted + ", isClosedDueToBadCameraConfiguration=" + this.isClosedDueToBadCameraConfiguration + ")";
        }
    }

    /* JADX INFO: renamed from: sn.y$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lsn/y$b;", "Lsn/y;", "<init>", "()V", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements InterfaceC11066y {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final b f40984a = new b();
    }

    /* JADX INFO: renamed from: sn.y$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lsn/y$c;", "Lsn/y;", "<init>", "()V", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements InterfaceC11066y {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final c f40985a = new c();
    }

    /* JADX INFO: renamed from: sn.y$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lsn/y$d;", "Lsn/y;", "<init>", "()V", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class d implements InterfaceC11066y {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final d f40986a = new d();
    }

    /* JADX INFO: renamed from: sn.y$e, reason: from toString */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"Lsn/y$e;", "Lsn/y;", BuildConfig.FLAVOR, "firstFrameReceived", "<init>", "(Z)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class Ready implements InterfaceC11066y {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean firstFrameReceived;

        public Ready(boolean z10) {
            this.firstFrameReceived = z10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getFirstFrameReceived() {
            return this.firstFrameReceived;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ready) && this.firstFrameReceived == ((Ready) other).firstFrameReceived;
        }

        public int hashCode() {
            return Boolean.hashCode(this.firstFrameReceived);
        }

        @NotNull
        public String toString() {
            return "Ready(firstFrameReceived=" + this.firstFrameReceived + ")";
        }
    }
}
