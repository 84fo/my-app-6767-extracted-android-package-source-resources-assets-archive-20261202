package p196ic;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p093e3.C4028i0;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: ic.d */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00102\u00020\u0001:\u0002\u0011\u0012BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, m29992d2 = {"Lic/d;", "Le3/i0;", BuildConfig.FLAVOR, "id", "idToken", "displayName", "familyName", "givenName", "Landroid/net/Uri;", "profilePictureUri", "phoneNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;)V", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "m", "b", "a", "java.com.google.android.libraries.identity.googleid.granule_granule"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6494d extends C4028i0 {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    @NotNull
    public final String f25124d;

    /* JADX INFO: renamed from: e */
    @NotNull
    public final String f25125e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public final String f25126f;

    /* JADX INFO: renamed from: g */
    @Nullable
    public final String f25127g;

    /* JADX INFO: renamed from: h */
    @Nullable
    public final String f25128h;

    /* JADX INFO: renamed from: i */
    @Nullable
    public final Uri f25129i;

    /* JADX INFO: renamed from: j */
    @Nullable
    public final String f25130j;

    /* JADX INFO: renamed from: k */
    @Nullable
    public final String f25131k;

    /* JADX INFO: renamed from: l */
    @NotNull
    public final String f25132l;

    /* JADX INFO: renamed from: ic.d$a */
    @Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0007J\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0007J\u0017\u0010\u0011\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\u0007J\u0017\u0010\u0014\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0019R\u0016\u0010\u000e\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0019R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019¨\u0006\u001b"}, m29992d2 = {"Lic/d$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "displayName", "b", "(Ljava/lang/String;)Lic/d$a;", "familyName", "c", "givenName", "d", "id", "e", "idToken", "f", "phoneNumber", "g", "Landroid/net/Uri;", "profilePictureUri", "h", "(Landroid/net/Uri;)Lic/d$a;", "Lic/d;", "a", "()Lic/d;", "Ljava/lang/String;", "Landroid/net/Uri;", "java.com.google.android.libraries.identity.googleid.granule_granule"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a */
        @NotNull
        public String f25133a = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: b */
        @NotNull
        public String f25134b = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: c */
        @Nullable
        public String f25135c;

        /* JADX INFO: renamed from: d */
        @Nullable
        public String f25136d;

        /* JADX INFO: renamed from: e */
        @Nullable
        public String f25137e;

        /* JADX INFO: renamed from: f */
        @Nullable
        public Uri f25138f;

        /* JADX INFO: renamed from: g */
        @Nullable
        public String f25139g;

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C6494d m27647a() {
            return new C6494d(this.f25133a, this.f25134b, this.f25135c, this.f25136d, this.f25137e, this.f25138f, this.f25139g);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final a m27648b(@Nullable String displayName) {
            this.f25135c = displayName;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final a m27649c(@Nullable String familyName) {
            this.f25136d = familyName;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final a m27650d(@Nullable String givenName) {
            this.f25137e = givenName;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final a m27651e(@NonNull String id2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            this.f25133a = id2;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final a m27652f(@NonNull String idToken) {
            Intrinsics.checkNotNullParameter(idToken, "idToken");
            this.f25134b = idToken;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final a m27653g(@Nullable String phoneNumber) {
            this.f25139g = phoneNumber;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: h */
        public final a m27654h(@Nullable Uri profilePictureUri) {
            this.f25138f = profilePictureUri;
            return this;
        }
    }

    /* JADX INFO: renamed from: ic.d$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJQ\u0010\u0015\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u001a\u0010\u001a\u001a\u00020\u00078\u0000X\u0081T¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u0012\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u00078\u0000X\u0081T¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u0012\u0004\b\u001e\u0010\u001cR\u001a\u0010\u001f\u001a\u00020\u00078\u0000X\u0081T¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u0012\u0004\b \u0010\u001cR\u001a\u0010!\u001a\u00020\u00078\u0000X\u0081T¢\u0006\f\n\u0004\b!\u0010\u0017\u0012\u0004\b\"\u0010\u001cR\u001a\u0010#\u001a\u00020\u00078\u0000X\u0081T¢\u0006\f\n\u0004\b#\u0010\u0017\u0012\u0004\b$\u0010\u001cR\u001a\u0010%\u001a\u00020\u00078\u0000X\u0081T¢\u0006\f\n\u0004\b%\u0010\u0017\u0012\u0004\b&\u0010\u001cR\u001a\u0010'\u001a\u00020\u00078\u0000X\u0081T¢\u0006\f\n\u0004\b'\u0010\u0017\u0012\u0004\b(\u0010\u001c¨\u0006)"}, m29992d2 = {"Lic/d$b;", BuildConfig.FLAVOR, "Landroid/os/Bundle;", "data", "Lic/d;", "a", "(Landroid/os/Bundle;)Lic/d;", BuildConfig.FLAVOR, "idToken", "Lkotlin/Pair;", "parseIdToken", "(Ljava/lang/String;)Lkotlin/Pair;", "id", "displayName", "familyName", "givenName", "Landroid/net/Uri;", "profilePictureUri", "phoneNumber", "toBundle$java_com_google_android_libraries_identity_googleid_granule_granule", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;)Landroid/os/Bundle;", "toBundle", "TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", "Ljava/lang/String;", "TYPE_GOOGLE_ID_TOKEN_SIWG_CREDENTIAL", "BUNDLE_KEY_GOOGLE_ID_TOKEN_SUBTYPE", "BUNDLE_KEY_ID", "getBUNDLE_KEY_ID$java_com_google_android_libraries_identity_googleid_granule_granule$annotations", "()V", "BUNDLE_KEY_ID_TOKEN", "getBUNDLE_KEY_ID_TOKEN$java_com_google_android_libraries_identity_googleid_granule_granule$annotations", "BUNDLE_KEY_DISPLAY_NAME", "getBUNDLE_KEY_DISPLAY_NAME$java_com_google_android_libraries_identity_googleid_granule_granule$annotations", "BUNDLE_KEY_FAMILY_NAME", "getBUNDLE_KEY_FAMILY_NAME$java_com_google_android_libraries_identity_googleid_granule_granule$annotations", "BUNDLE_KEY_GIVEN_NAME", "getBUNDLE_KEY_GIVEN_NAME$java_com_google_android_libraries_identity_googleid_granule_granule$annotations", "BUNDLE_KEY_PROFILE_PICTURE_URI", "getBUNDLE_KEY_PROFILE_PICTURE_URI$java_com_google_android_libraries_identity_googleid_granule_granule$annotations", "BUNDLE_KEY_PHONE_NUMBER", "getBUNDLE_KEY_PHONE_NUMBER$java_com_google_android_libraries_identity_googleid_granule_granule$annotations", "java.com.google.android.libraries.identity.googleid.granule_granule"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(@NonNull DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ Pair m27655b(@NonNull Companion companion, @NonNull String str) {
            return m27656c(str);
        }

        /* JADX INFO: renamed from: c */
        public static final Pair m27656c(String str) {
            List listSplit$default = StringsKt.split$default(str, new String[]{"."}, false, 0, 6, null);
            if (listSplit$default.size() != 3) {
                throw new IllegalArgumentException("Invalid token format");
            }
            try {
                byte[] bArrDecode = Base64.decode((String) listSplit$default.get(1), 8);
                Intrinsics.checkNotNull(bArrDecode);
                Charset UTF_8 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                JSONObject jSONObject = new JSONObject(new String(bArrDecode, UTF_8));
                String strOptString = jSONObject.optString("email");
                String str2 = null;
                if (strOptString.length() == 0) {
                    strOptString = null;
                }
                String strOptString2 = jSONObject.optString("sub");
                if (strOptString2.length() != 0) {
                    str2 = strOptString2;
                }
                if (str2 != null) {
                    return new Pair(strOptString, str2);
                }
                throw new IllegalArgumentException("ID token missing required field: sub");
            } catch (JSONException e10) {
                throw new IllegalArgumentException(e10);
            }
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C6494d m27657a(@NonNull Bundle data) throws C6495e {
            Intrinsics.checkNotNullParameter(data, "data");
            try {
                String string = data.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID");
                String string2 = data.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN");
                String string3 = data.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_DISPLAY_NAME");
                String string4 = data.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FAMILY_NAME");
                String string5 = data.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GIVEN_NAME");
                Uri uri = Build.VERSION.SDK_INT >= 33 ? (Uri) data.getParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI", Uri.class) : (Uri) data.getParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI");
                String string6 = data.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PHONE_NUMBER");
                Intrinsics.checkNotNull(string);
                Intrinsics.checkNotNull(string2);
                return new C6494d(string, string2, string3, string4, string5, uri, string6);
            } catch (Exception e10) {
                throw new C6495e(e10);
            }
        }
    }

    public C6494d(@NonNull String id2, @NonNull String idToken, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Uri uri, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(idToken, "idToken");
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(idToken, "idToken");
        Bundle bundle = new Bundle();
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID", id2);
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN", idToken);
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_DISPLAY_NAME", str);
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FAMILY_NAME", str2);
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GIVEN_NAME", str3);
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PHONE_NUMBER", str4);
        bundle.putParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI", uri);
        super("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundle);
        this.f25124d = id2;
        this.f25125e = idToken;
        this.f25126f = str;
        this.f25127g = str2;
        this.f25128h = str3;
        this.f25129i = uri;
        this.f25130j = str4;
        if (id2.length() <= 0) {
            throw new IllegalArgumentException("id should not be empty");
        }
        if (idToken.length() <= 0) {
            throw new IllegalArgumentException("idToken should not be empty");
        }
        Pair pairM27655b = Companion.m27655b(INSTANCE, idToken);
        String str5 = (String) pairM27655b.m29998a();
        String str6 = (String) pairM27655b.m29999b();
        this.f25131k = str5;
        this.f25132l = str6;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getF25125e() {
        return this.f25125e;
    }
}
