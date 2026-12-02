package p329o9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: o9.w */
/* JADX INFO: loaded from: classes.dex */
public class C9189w extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C9189w> CREATOR = new C9127b0();

    /* JADX INFO: renamed from: f */
    public final int f34968f;

    /* JADX INFO: renamed from: g */
    public List f34969g;

    public C9189w(int i10, List list) {
        this.f34968f = i10;
        this.f34969g = list;
    }

    /* JADX INFO: renamed from: A3 */
    public final int m37533A3() {
        return this.f34968f;
    }

    /* JADX INFO: renamed from: B3 */
    public final List m37534B3() {
        return this.f34969g;
    }

    /* JADX INFO: renamed from: C3 */
    public final void m37535C3(@NonNull C9168p c9168p) {
        if (this.f34969g == null) {
            this.f34969g = new ArrayList();
        }
        this.f34969g.add(c9168p);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, this.f34968f);
        C9977c.m39937z(parcel, 2, this.f34969g, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
