package p456ta;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p361p9.AbstractC9975a;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ta.i */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B!\b\u0007\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m29992d2 = {"Lta/i;", "Lp9/a;", "Landroid/app/PendingIntent;", "pendingIntent", "Lta/m;", "createCredentialResponse", "<init>", "(Landroid/app/PendingIntent;Lta/m;)V", "Landroid/os/Parcel;", "dest", BuildConfig.FLAVOR, "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "f", "Landroid/app/PendingIntent;", "B3", "()Landroid/app/PendingIntent;", "g", "Lta/m;", "A3", "()Lta/m;", "h", "a", "java.com.google.android.gmscore.integ.client.identity_credentials_identity_credentials"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C11244i extends AbstractC9975a {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final PendingIntent pendingIntent;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public final C11252m createCredentialResponse;

    @NotNull
    public static final Parcelable.Creator<C11244i> CREATOR = new C11246j();

    public C11244i(@Nullable PendingIntent pendingIntent, @Nullable C11252m c11252m) {
        this.pendingIntent = pendingIntent;
        this.createCredentialResponse = c11252m;
        if (pendingIntent == null && c11252m == null) {
            throw new IllegalArgumentException("pendingIntent or createCredentialResponse must be specified.");
        }
    }

    /* JADX INFO: renamed from: A3, reason: from getter */
    public final C11252m getCreateCredentialResponse() {
        return this.createCredentialResponse;
    }

    /* JADX INFO: renamed from: B3, reason: from getter */
    public final PendingIntent getPendingIntent() {
        return this.pendingIntent;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        C11246j.m44179c(this, dest, flags);
    }
}
