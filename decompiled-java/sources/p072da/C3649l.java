package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p329o9.C9171q;
import p329o9.C9177s;

/* JADX INFO: renamed from: da.l */
/* JADX INFO: loaded from: classes.dex */
public class C3649l implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<C3649l> CREATOR = new C3681v1();

    /* JADX INFO: renamed from: a */
    @NonNull
    public final InterfaceC3611a f15678a;

    /* JADX INFO: renamed from: da.l$a */
    public static class a extends Exception {
        public a(int i10) {
            super("Algorithm with COSE value " + i10 + " not supported");
        }
    }

    public C3649l(@NonNull InterfaceC3611a interfaceC3611a) {
        this.f15678a = (InterfaceC3611a) C9177s.m37507l(interfaceC3611a);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C3649l m19163a(int i10) throws a {
        InterfaceC3611a interfaceC3611a;
        if (i10 != EnumC3685x.LEGACY_RS1.mo19107a()) {
            for (EnumC3685x enumC3685x : EnumC3685x.values()) {
                if (enumC3685x.mo19107a() == i10) {
                    interfaceC3611a = enumC3685x;
                }
            }
            for (EnumC3652m enumC3652m : EnumC3652m.values()) {
                if (enumC3652m.mo19107a() == i10) {
                    interfaceC3611a = enumC3652m;
                }
            }
            throw new a(i10);
        }
        interfaceC3611a = EnumC3685x.RS1;
        return new C3649l(interfaceC3611a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C3649l) && this.f15678a.mo19107a() == ((C3649l) obj).f15678a.mo19107a();
    }

    /* JADX INFO: renamed from: f */
    public int m19164f() {
        return this.f15678a.mo19107a();
    }

    public int hashCode() {
        return C9171q.m37481c(this.f15678a);
    }

    @NonNull
    public final String toString() {
        return "COSEAlgorithmIdentifier{algorithm=" + String.valueOf(this.f15678a) + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeInt(this.f15678a.mo19107a());
    }
}
