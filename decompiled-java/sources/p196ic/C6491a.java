package p196ic;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ic.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u00122\u00020\u0001:\u0001\u0010J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Lic/a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "hashCode", "()I", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "name", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "essential", "Z", "a", "()Z", "c", "java.com.google.android.libraries.identity.googleid.granule_granule"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6491a {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a */
    @NotNull
    public final String f25112a;

    /* JADX INFO: renamed from: b */
    public final boolean f25113b;

    /* JADX INFO: renamed from: ic.a$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0081T¢\u0006\f\n\u0004\b\b\u0010\t\u0012\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00078\u0000X\u0081T¢\u0006\f\n\u0004\b\f\u0010\t\u0012\u0004\b\r\u0010\u000b¨\u0006\u000e"}, m29992d2 = {"Lic/a$a;", BuildConfig.FLAVOR, "Lic/a;", "claim", "Landroid/os/Bundle;", "toBundle", "(Lic/a;)Landroid/os/Bundle;", BuildConfig.FLAVOR, "BUNDLE_KEY_CLAIM_NAME", "Ljava/lang/String;", "getBUNDLE_KEY_CLAIM_NAME$java_com_google_android_libraries_identity_googleid_granule_granule$annotations", "()V", "BUNDLE_KEY_CLAIM_ESSENTIAL", "getBUNDLE_KEY_CLAIM_ESSENTIAL$java_com_google_android_libraries_identity_googleid_granule_granule$annotations", "java.com.google.android.libraries.identity.googleid.granule_granule"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(@NonNull DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public static final Bundle m27632a(@NonNull C6491a claim) {
            Intrinsics.checkNotNullParameter(claim, "claim");
            Bundle bundle = new Bundle();
            bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_CLAIM_NAME", claim.getF25112a());
            bundle.putBoolean("com.google.android.libraries.identity.googleid.BUNDLE_KEY_CLAIM_ESSENTIAL", claim.getF25113b());
            return bundle;
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getF25113b() {
        return this.f25113b;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF25112a() {
        return this.f25112a;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C6491a)) {
            return false;
        }
        C6491a c6491a = (C6491a) other;
        return this.f25113b == c6491a.f25113b && Intrinsics.m30301c(this.f25112a, c6491a.f25112a);
    }

    public int hashCode() {
        return Objects.hash(this.f25112a, Boolean.valueOf(this.f25113b));
    }
}
