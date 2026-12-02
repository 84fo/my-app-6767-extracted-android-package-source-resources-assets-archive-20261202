package androidx.credentials.playservices.controllers.identityauth.beginsignin;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.credentials.playservices.controllers.identityauth.createpublickeycredential.PublicKeyCredentialControllerUtility;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p010a9.C0113a;
import p093e3.AbstractC4045r;
import p093e3.C4032k0;
import p093e3.C4040o0;
import p093e3.C4042p0;
import p196ic.C6492b;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m29992d2 = {"Landroidx/credentials/playservices/controllers/identityauth/beginsignin/BeginSignInControllerUtility;", BuildConfig.FLAVOR, "<init>", "()V", "Companion", "credentials-play-services-auth_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class BeginSignInControllerUtility {
    private static final long AUTH_MIN_VERSION_JSON_PARSING = 231815000;
    private static final long AUTH_MIN_VERSION_PREFER_IMME_CRED = 241217000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String TAG = "BeginSignInUtility";

    @Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, m29992d2 = {"Landroidx/credentials/playservices/controllers/identityauth/beginsignin/BeginSignInControllerUtility$Companion;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "determineDeviceGMSVersionCode", "(Landroid/content/Context;)J", "curAuthVersion", BuildConfig.FLAVOR, "needsBackwardsCompatibleRequest", "(J)Z", "Lic/b;", "option", "La9/a$b;", "convertToGoogleIdTokenOption", "(Lic/b;)La9/a$b;", "Le3/k0;", "request", "La9/a;", "constructBeginSignInRequest$credentials_play_services_auth_release", "(Le3/k0;Landroid/content/Context;)La9/a;", "constructBeginSignInRequest", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", "AUTH_MIN_VERSION_JSON_PARSING", "J", "AUTH_MIN_VERSION_PREFER_IMME_CRED", "credentials-play-services-auth_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final C0113a.b convertToGoogleIdTokenOption(C6492b option) {
            C0113a.b.a aVarM366g = C0113a.b.m352A3().m362c(option.m27634h()).m363d(option.m27637k()).m364e(option.m27638l()).m365f(option.m27639m()).m366g(true);
            Intrinsics.checkNotNullExpressionValue(aVarM366g, "setSupported(...)");
            if (option.m27636j() != null) {
                String strM27636j = option.m27636j();
                Intrinsics.checkNotNull(strM27636j);
                aVarM366g.m360a(strM27636j, option.m27635i());
            }
            C0113a.b bVarM361b = aVarM366g.m361b();
            Intrinsics.checkNotNullExpressionValue(bVarM361b, "build(...)");
            return bVarM361b;
        }

        private final long determineDeviceGMSVersionCode(Context context) {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            return packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        }

        private final boolean needsBackwardsCompatibleRequest(long curAuthVersion) {
            return curAuthVersion < BeginSignInControllerUtility.AUTH_MIN_VERSION_JSON_PARSING;
        }

        @NotNull
        /* JADX INFO: renamed from: constructBeginSignInRequest$credentials_play_services_auth_release */
        public final C0113a m2546x545fe152(@NotNull C4032k0 request, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(context, "context");
            C0113a.a aVar = new C0113a.a();
            long jDetermineDeviceGMSVersionCode = determineDeviceGMSVersionCode(context);
            boolean z10 = false;
            boolean z11 = false;
            for (AbstractC4045r abstractC4045r : request.m20327a()) {
                if (abstractC4045r instanceof C4040o0) {
                    aVar.m348f(new C0113a.e.a().m384b(true).m383a());
                    z10 = z10 || abstractC4045r.getIsAutoSelectAllowed();
                } else if ((abstractC4045r instanceof C4042p0) && !z11) {
                    if (needsBackwardsCompatibleRequest(jDetermineDeviceGMSVersionCode)) {
                        aVar.m347e(PublicKeyCredentialControllerUtility.INSTANCE.convertToPlayAuthPasskeyRequest((C4042p0) abstractC4045r));
                    } else {
                        aVar.m346d(PublicKeyCredentialControllerUtility.INSTANCE.convertToPlayAuthPasskeyJsonRequest((C4042p0) abstractC4045r));
                    }
                    z11 = true;
                } else if (abstractC4045r instanceof C6492b) {
                    C6492b c6492b = (C6492b) abstractC4045r;
                    aVar.m345c(convertToGoogleIdTokenOption(c6492b));
                    if (z10 || c6492b.m27633g()) {
                    }
                }
            }
            if (jDetermineDeviceGMSVersionCode > BeginSignInControllerUtility.AUTH_MIN_VERSION_PREFER_IMME_CRED) {
                aVar.m349g(request.getPreferImmediatelyAvailableCredentials());
            }
            C0113a c0113aM343a = aVar.m344b(z10).m343a();
            Intrinsics.checkNotNullExpressionValue(c0113aM343a, "build(...)");
            return c0113aM343a;
        }

        private Companion() {
        }
    }
}
