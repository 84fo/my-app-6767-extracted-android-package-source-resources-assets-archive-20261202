package p456ta;

import android.content.Context;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import ua.C11680e;

/* JADX INFO: renamed from: ta.b0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m29992d2 = {"Lta/b0;", BuildConfig.FLAVOR, "a", "java.com.google.android.gmscore.integ.client.identity_credentials_identity_credentials"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C11231b0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ta.b0$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lta/b0$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Lta/a0;", "a", "(Landroid/content/Context;)Lta/a0;", "java.com.google.android.gmscore.integ.client.identity_credentials_identity_credentials"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final InterfaceC11229a0 m44153a(@NonNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new C11680e(context);
        }

        public /* synthetic */ Companion(@NonNull DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
