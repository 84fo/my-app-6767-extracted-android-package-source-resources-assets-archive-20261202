package p208j3;

import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p093e3.AbstractC4013b;
import p093e3.C4023g;
import p093e3.C4027i;
import p093e3.C4052u0;
import p120f3.AbstractC4868f;
import p120f3.AbstractC4876n;
import p120f3.C4866d;
import p120f3.C4867e;
import p120f3.C4869g;
import p120f3.C4870h;
import p120f3.C4871i;
import p120f3.C4872j;
import p120f3.C4873k;
import p120f3.C4874l;
import p120f3.C4875m;
import p120f3.C4877o;
import p120f3.C4878p;
import p120f3.C4879q;
import p120f3.C4880r;
import p120f3.C4881s;
import p162h3.C6087b;
import p162h3.C6090e;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;

/* JADX INFO: renamed from: j3.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"Le3/b;", "request", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "a", "(Le3/b;Landroid/content/Context;)Landroid/os/Bundle;", BuildConfig.FLAVOR, "errorType", BuildConfig.FLAVOR, "errorMsg", "Lf3/n;", "c", "(Ljava/lang/String;Ljava/lang/CharSequence;)Lf3/n;", "Lf3/f;", "b", "(Ljava/lang/String;Ljava/lang/CharSequence;)Lf3/f;", "credentials_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6724a {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Bundle m28557a(@NotNull AbstractC4013b request, @NotNull Context context) {
        int i10;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle credentialData = request.getCredentialData();
        Bundle bundleM20285a = request.getDisplayInfo().m20285a();
        if (request instanceof C4023g) {
            i10 = C4052u0.f17017c;
        } else {
            i10 = request instanceof C4027i ? C4052u0.f17016b : C4052u0.f17015a;
        }
        bundleM20285a.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, i10));
        credentialData.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundleM20285a);
        return credentialData;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    /* JADX INFO: renamed from: b */
    public static final AbstractC4868f m28558b(@NotNull String errorType, @Nullable CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        switch (errorType.hashCode()) {
            case -2055374133:
                if (errorType.equals("android.credentials.CreateCredentialException.TYPE_USER_CANCELED")) {
                    return new C4866d(charSequence);
                }
                break;
            case -1166690414:
                if (errorType.equals("androidx.credentials.TYPE_CREATE_CREDENTIAL_UNSUPPORTED_EXCEPTION")) {
                    return new C4873k(charSequence);
                }
                break;
            case -580283253:
                if (errorType.equals("androidx.credentials.TYPE_CREATE_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION")) {
                    return new C4871i(charSequence);
                }
                break;
            case 1316905704:
                if (errorType.equals("android.credentials.CreateCredentialException.TYPE_UNKNOWN")) {
                    return new C4872j(charSequence);
                }
                break;
            case 2092588512:
                if (errorType.equals("android.credentials.CreateCredentialException.TYPE_INTERRUPTED")) {
                    return new C4869g(charSequence);
                }
                break;
            case 2131915191:
                if (errorType.equals("android.credentials.CreateCredentialException.TYPE_NO_CREATE_OPTIONS")) {
                    return new C4870h(charSequence);
                }
                break;
        }
        if (C7318x.m30637T(errorType, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION", false, 2, null)) {
            return C6087b.INSTANCE.m26610a(errorType, charSequence != null ? charSequence.toString() : null);
        }
        return new C4867e(errorType, charSequence);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    /* JADX INFO: renamed from: c */
    public static final AbstractC4876n m28559c(@NotNull String errorType, @Nullable CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        switch (errorType.hashCode()) {
            case -781118336:
                if (errorType.equals("android.credentials.GetCredentialException.TYPE_UNKNOWN")) {
                    return new C4879q(charSequence);
                }
                break;
            case -408155724:
                if (errorType.equals("androidx.credentials.TYPE_GET_CREDENTIAL_UNSUPPORTED_EXCEPTION")) {
                    return new C4880r(charSequence);
                }
                break;
            case -45448328:
                if (errorType.equals("android.credentials.GetCredentialException.TYPE_INTERRUPTED")) {
                    return new C4877o(charSequence);
                }
                break;
            case 580557411:
                if (errorType.equals("android.credentials.GetCredentialException.TYPE_USER_CANCELED")) {
                    return new C4874l(charSequence);
                }
                break;
            case 627896683:
                if (errorType.equals("android.credentials.GetCredentialException.TYPE_NO_CREDENTIAL")) {
                    return new C4881s(charSequence);
                }
                break;
            case 1594095913:
                if (errorType.equals("androidx.credentials.TYPE_GET_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION")) {
                    return new C4878p(charSequence);
                }
                break;
        }
        if (C7318x.m30637T(errorType, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION", false, 2, null)) {
            return C6090e.INSTANCE.m26615a(errorType, charSequence != null ? charSequence.toString() : null);
        }
        return new C4875m(errorType, charSequence);
    }
}
