package p441s9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: s9.b */
/* JADX INFO: loaded from: classes.dex */
public class C10894b extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C10894b> CREATOR = new C10901i();

    /* JADX INFO: renamed from: f */
    public final boolean f40377f;

    /* JADX INFO: renamed from: g */
    public final int f40378g;

    public C10894b(boolean z10, int i10) {
        this.f40377f = z10;
        this.f40378g = i10;
    }

    /* JADX INFO: renamed from: A3 */
    public boolean m43046A3() {
        return this.f40377f;
    }

    /* JADX INFO: renamed from: B3 */
    public int m43047B3() {
        return this.f40378g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39914c(parcel, 1, m43046A3());
        C9977c.m39925n(parcel, 2, m43047B3());
        C9977c.m39913b(parcel, iM39912a);
    }
}
