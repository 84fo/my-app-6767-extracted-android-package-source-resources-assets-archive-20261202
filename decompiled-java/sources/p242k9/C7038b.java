package p242k9;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.appsflyer.sdk_base.referrer.Payload;
import com.google.mlkit.common.MlKitException;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: k9.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7038b extends AbstractC9975a {

    /* JADX INFO: renamed from: f */
    public final int f27700f;

    /* JADX INFO: renamed from: g */
    public final int f27701g;

    /* JADX INFO: renamed from: h */
    public final PendingIntent f27702h;

    /* JADX INFO: renamed from: i */
    public final String f27703i;

    /* JADX INFO: renamed from: j */
    public final Integer f27704j;

    /* JADX INFO: renamed from: k */
    @NonNull
    public static final C7038b f27699k = new C7038b(0);

    @NonNull
    public static final Parcelable.Creator<C7038b> CREATOR = new C7068q();

    public C7038b(int i10, int i11, PendingIntent pendingIntent, String str, Integer num) {
        this.f27700f = i10;
        this.f27701g = i11;
        this.f27702h = pendingIntent;
        this.f27703i = str;
        this.f27704j = num;
    }

    @NonNull
    /* JADX INFO: renamed from: G3 */
    public static String m29524G3(int i10) {
        if (i10 == 99) {
            return "UNFINISHED";
        }
        if (i10 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i10) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return Payload.RESPONSE_DEVELOPER_ERROR;
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i10) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return Payload.RESPONSE_TIMEOUT;
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case MlKitException.UNSUPPORTED /* 18 */:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    case 25:
                        return "API_INSTALL_REQUIRED";
                    default:
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 20);
                        sb2.append("UNKNOWN_ERROR_CODE(");
                        sb2.append(i10);
                        sb2.append(")");
                        return sb2.toString();
                }
        }
    }

    /* JADX INFO: renamed from: A3 */
    public Integer m29525A3() {
        return this.f27704j;
    }

    /* JADX INFO: renamed from: B3 */
    public int m29526B3() {
        return this.f27701g;
    }

    /* JADX INFO: renamed from: C3 */
    public String m29527C3() {
        return this.f27703i;
    }

    /* JADX INFO: renamed from: D3 */
    public PendingIntent m29528D3() {
        return this.f27702h;
    }

    /* JADX INFO: renamed from: E3 */
    public boolean m29529E3() {
        return (this.f27701g == 0 || this.f27702h == null) ? false : true;
    }

    /* JADX INFO: renamed from: F3 */
    public boolean m29530F3() {
        return this.f27701g == 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7038b)) {
            return false;
        }
        C7038b c7038b = (C7038b) obj;
        return this.f27701g == c7038b.f27701g && C9171q.m37480b(this.f27702h, c7038b.f27702h) && C9171q.m37480b(this.f27703i, c7038b.f27703i) && C9171q.m37480b(this.f27704j, c7038b.f27704j);
    }

    public int hashCode() {
        return C9171q.m37481c(Integer.valueOf(this.f27701g), this.f27702h, this.f27703i, this.f27704j);
    }

    @NonNull
    public String toString() {
        C9171q.a aVarM37482d = C9171q.m37482d(this);
        aVarM37482d.m37483a("statusCode", m29524G3(this.f27701g));
        aVarM37482d.m37483a("resolution", this.f27702h);
        aVarM37482d.m37483a("message", this.f27703i);
        aVarM37482d.m37483a("clientMethodKey", this.f27704j);
        return aVarM37482d.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int i11 = this.f27700f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, i11);
        C9977c.m39925n(parcel, 2, m29526B3());
        C9977c.m39931t(parcel, 3, m29528D3(), i10, false);
        C9977c.m39933v(parcel, 4, m29527C3(), false);
        C9977c.m39928q(parcel, 5, m29525A3(), false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public C7038b(int i10) {
        this(i10, null, null);
    }

    public C7038b(int i10, PendingIntent pendingIntent) {
        this(i10, pendingIntent, null);
    }

    public C7038b(int i10, PendingIntent pendingIntent, String str) {
        this(1, i10, pendingIntent, str, null);
    }
}
