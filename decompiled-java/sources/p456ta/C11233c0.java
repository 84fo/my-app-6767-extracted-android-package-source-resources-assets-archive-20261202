package p456ta;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p361p9.AbstractC9975a;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ta.c0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, m29992d2 = {"Lta/c0;", "Lp9/a;", "Landroid/os/Bundle;", "responseBundle", "<init>", "(Landroid/os/Bundle;)V", "Landroid/os/Parcel;", "dest", BuildConfig.FLAVOR, "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "f", "Landroid/os/Bundle;", "A3", "()Landroid/os/Bundle;", "g", "a", "java.com.google.android.gmscore.integ.client.identity_credentials_identity_credentials"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C11233c0 extends AbstractC9975a {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Bundle responseBundle;

    @NotNull
    public static final Parcelable.Creator<C11233c0> CREATOR = new C11235d0();

    public C11233c0(@NonNull Bundle responseBundle) {
        Intrinsics.checkNotNullParameter(responseBundle, "responseBundle");
        this.responseBundle = responseBundle;
    }

    @NotNull
    /* JADX INFO: renamed from: A3, reason: from getter */
    public final Bundle getResponseBundle() {
        return this.responseBundle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        C11235d0.m44158c(this, dest, flags);
    }
}
