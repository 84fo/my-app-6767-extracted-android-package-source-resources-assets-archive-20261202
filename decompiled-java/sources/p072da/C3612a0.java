package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;
import p128fb.C5066l0;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: da.a0 */
/* JADX INFO: loaded from: classes.dex */
public class C3612a0 extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C3612a0> CREATOR = new C3625d1();

    /* JADX INFO: renamed from: h */
    @NonNull
    public static final C3612a0 f15597h = new C3612a0(a.SUPPORTED.toString(), null);

    /* JADX INFO: renamed from: i */
    @NonNull
    public static final C3612a0 f15598i = new C3612a0(a.NOT_SUPPORTED.toString(), null);

    /* JADX INFO: renamed from: f */
    @NonNull
    public final a f15599f;

    /* JADX INFO: renamed from: g */
    public final String f15600g;

    /* JADX INFO: renamed from: da.a0$a */
    public enum a implements Parcelable {
        PRESENT("present"),
        SUPPORTED("supported"),
        NOT_SUPPORTED("not-supported");


        @NonNull
        public static final Parcelable.Creator<a> CREATOR = new C3621c1();

        /* JADX INFO: renamed from: a */
        @NonNull
        public final String f15605a;

        a(String str) {
            this.f15605a = str;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public static a m19110a(@NonNull String str) throws b {
            for (a aVar : values()) {
                if (str.equals(aVar.f15605a)) {
                    return aVar;
                }
            }
            throw new b(str);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.f15605a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            parcel.writeString(this.f15605a);
        }
    }

    /* JADX INFO: renamed from: da.a0$b */
    public static class b extends Exception {
        public b(@NonNull String str) {
            super(String.format("TokenBindingStatus %s not supported", str));
        }
    }

    public C3612a0(@NonNull String str, String str2) {
        C9177s.m37507l(str);
        try {
            this.f15599f = a.m19110a(str);
            this.f15600g = str2;
        } catch (b e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: A3 */
    public String m19108A3() {
        return this.f15600g;
    }

    @NonNull
    /* JADX INFO: renamed from: B3 */
    public String m19109B3() {
        return this.f15599f.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3612a0)) {
            return false;
        }
        C3612a0 c3612a0 = (C3612a0) obj;
        return C5066l0.m23970a(this.f15599f, c3612a0.f15599f) && C5066l0.m23970a(this.f15600g, c3612a0.f15600g);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15599f, this.f15600g});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 2, m19109B3(), false);
        C9977c.m39933v(parcel, 3, m19108A3(), false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
