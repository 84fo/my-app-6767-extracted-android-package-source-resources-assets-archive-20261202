package p441s9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: s9.g */
/* JADX INFO: loaded from: classes.dex */
public class C10899g extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C10899g> CREATOR = new C10904l();

    /* JADX INFO: renamed from: f */
    public final int f40386f;

    /* JADX INFO: renamed from: g */
    public final boolean f40387g;

    public C10899g(int i10) {
        this(i10, false);
    }

    /* JADX INFO: renamed from: A3 */
    public int m43058A3() {
        return this.f40386f;
    }

    /* JADX INFO: renamed from: B3 */
    public final boolean m43059B3() {
        return this.f40387g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, m43058A3());
        C9977c.m39914c(parcel, 2, this.f40387g);
        C9977c.m39913b(parcel, iM39912a);
    }

    public C10899g(int i10, boolean z10) {
        this.f40386f = i10;
        this.f40387g = z10;
    }
}
