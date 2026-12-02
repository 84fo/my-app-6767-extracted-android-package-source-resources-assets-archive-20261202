package p010a9;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p072da.C3664q;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: a9.j */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C0122j extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C0122j> CREATOR = new C0136x();

    /* JADX INFO: renamed from: f */
    public final String f461f;

    /* JADX INFO: renamed from: g */
    public final String f462g;

    /* JADX INFO: renamed from: h */
    public final String f463h;

    /* JADX INFO: renamed from: i */
    public final String f464i;

    /* JADX INFO: renamed from: j */
    public final Uri f465j;

    /* JADX INFO: renamed from: k */
    public final String f466k;

    /* JADX INFO: renamed from: l */
    public final String f467l;

    /* JADX INFO: renamed from: m */
    public final String f468m;

    /* JADX INFO: renamed from: n */
    public final C3664q f469n;

    public C0122j(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, C3664q c3664q) {
        this.f461f = (String) C9177s.m37507l(str);
        this.f462g = str2;
        this.f463h = str3;
        this.f464i = str4;
        this.f465j = uri;
        this.f466k = str5;
        this.f467l = str6;
        this.f468m = str7;
        this.f469n = c3664q;
    }

    /* JADX INFO: renamed from: A3 */
    public String m418A3() {
        return this.f464i;
    }

    /* JADX INFO: renamed from: B3 */
    public String m419B3() {
        return this.f463h;
    }

    /* JADX INFO: renamed from: C3 */
    public String m420C3() {
        return this.f467l;
    }

    @NonNull
    /* JADX INFO: renamed from: D3 */
    public String m421D3() {
        return this.f461f;
    }

    /* JADX INFO: renamed from: E3 */
    public String m422E3() {
        return this.f466k;
    }

    @Deprecated
    /* JADX INFO: renamed from: F3 */
    public String m423F3() {
        return this.f468m;
    }

    /* JADX INFO: renamed from: G3 */
    public Uri m424G3() {
        return this.f465j;
    }

    /* JADX INFO: renamed from: H3 */
    public C3664q m425H3() {
        return this.f469n;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0122j)) {
            return false;
        }
        C0122j c0122j = (C0122j) obj;
        return C9171q.m37480b(this.f461f, c0122j.f461f) && C9171q.m37480b(this.f462g, c0122j.f462g) && C9171q.m37480b(this.f463h, c0122j.f463h) && C9171q.m37480b(this.f464i, c0122j.f464i) && C9171q.m37480b(this.f465j, c0122j.f465j) && C9171q.m37480b(this.f466k, c0122j.f466k) && C9171q.m37480b(this.f467l, c0122j.f467l) && C9171q.m37480b(this.f468m, c0122j.f468m) && C9171q.m37480b(this.f469n, c0122j.f469n);
    }

    public int hashCode() {
        return C9171q.m37481c(this.f461f, this.f462g, this.f463h, this.f464i, this.f465j, this.f466k, this.f467l, this.f468m, this.f469n);
    }

    /* JADX INFO: renamed from: m */
    public String m426m() {
        return this.f462g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, m421D3(), false);
        C9977c.m39933v(parcel, 2, m426m(), false);
        C9977c.m39933v(parcel, 3, m419B3(), false);
        C9977c.m39933v(parcel, 4, m418A3(), false);
        C9977c.m39931t(parcel, 5, m424G3(), i10, false);
        C9977c.m39933v(parcel, 6, m422E3(), false);
        C9977c.m39933v(parcel, 7, m420C3(), false);
        C9977c.m39933v(parcel, 8, m423F3(), false);
        C9977c.m39931t(parcel, 9, m425H3(), i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
