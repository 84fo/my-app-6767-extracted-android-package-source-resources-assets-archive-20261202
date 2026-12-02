package p010a9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: a9.k */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class C0123k extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C0123k> CREATOR = new C0138z();

    /* JADX INFO: renamed from: f */
    public final String f470f;

    /* JADX INFO: renamed from: g */
    public final String f471g;

    public C0123k(@NonNull String str, @NonNull String str2) {
        this.f470f = C9177s.m37502g(((String) C9177s.m37508m(str, "Account identifier cannot be null")).trim(), "Account identifier cannot be empty");
        this.f471g = C9177s.m37501f(str2);
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public String m427A3() {
        return this.f470f;
    }

    @NonNull
    /* JADX INFO: renamed from: B3 */
    public String m428B3() {
        return this.f471g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0123k)) {
            return false;
        }
        C0123k c0123k = (C0123k) obj;
        return C9171q.m37480b(this.f470f, c0123k.f470f) && C9171q.m37480b(this.f471g, c0123k.f471g);
    }

    public int hashCode() {
        return C9171q.m37481c(this.f470f, this.f471g);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, m427A3(), false);
        C9977c.m39933v(parcel, 2, m428B3(), false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
