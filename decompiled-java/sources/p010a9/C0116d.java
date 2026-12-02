package p010a9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: a9.d */
/* JADX INFO: loaded from: classes.dex */
public class C0116d extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C0116d> CREATOR = new C0128p();

    /* JADX INFO: renamed from: f */
    public final int f441f;

    /* JADX INFO: renamed from: a9.d$a */
    public static final class a {
        public /* synthetic */ a(C0127o c0127o) {
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public C0116d m388a() {
            return new C0116d(0);
        }
    }

    public C0116d(int i10) {
        this.f441f = i10;
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public static a m387A3() {
        return new a(null);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C0116d) {
            return C9171q.m37480b(Integer.valueOf(this.f441f), Integer.valueOf(((C0116d) obj).f441f));
        }
        return false;
    }

    public int hashCode() {
        return C9171q.m37481c(Integer.valueOf(this.f441f));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int i11 = this.f441f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, i11);
        C9977c.m39913b(parcel, iM39912a);
    }
}
