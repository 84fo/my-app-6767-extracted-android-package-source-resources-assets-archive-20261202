package p121f4;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: renamed from: f4.m0 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C4912m0 implements Parcelable {
    public static final Parcelable.Creator<C4912m0> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public ArrayList<String> f19860a;

    /* JADX INFO: renamed from: b */
    public ArrayList<String> f19861b;

    /* JADX INFO: renamed from: c */
    public C4885b[] f19862c;

    /* JADX INFO: renamed from: d */
    public int f19863d;

    /* JADX INFO: renamed from: e */
    public String f19864e;

    /* JADX INFO: renamed from: f */
    public ArrayList<String> f19865f;

    /* JADX INFO: renamed from: g */
    public ArrayList<C4888c> f19866g;

    /* JADX INFO: renamed from: h */
    public ArrayList<AbstractC4908k0.m> f19867h;

    /* JADX INFO: renamed from: f4.m0$a */
    public class a implements Parcelable.Creator<C4912m0> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4912m0 createFromParcel(Parcel parcel) {
            return new C4912m0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C4912m0[] newArray(int i10) {
            return new C4912m0[i10];
        }
    }

    public C4912m0() {
        this.f19864e = null;
        this.f19865f = new ArrayList<>();
        this.f19866g = new ArrayList<>();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f19860a);
        parcel.writeStringList(this.f19861b);
        parcel.writeTypedArray(this.f19862c, i10);
        parcel.writeInt(this.f19863d);
        parcel.writeString(this.f19864e);
        parcel.writeStringList(this.f19865f);
        parcel.writeTypedList(this.f19866g);
        parcel.writeTypedList(this.f19867h);
    }

    public C4912m0(Parcel parcel) {
        this.f19864e = null;
        this.f19865f = new ArrayList<>();
        this.f19866g = new ArrayList<>();
        this.f19860a = parcel.createStringArrayList();
        this.f19861b = parcel.createStringArrayList();
        this.f19862c = (C4885b[]) parcel.createTypedArray(C4885b.CREATOR);
        this.f19863d = parcel.readInt();
        this.f19864e = parcel.readString();
        this.f19865f = parcel.createStringArrayList();
        this.f19866g = parcel.createTypedArrayList(C4888c.CREATOR);
        this.f19867h = parcel.createTypedArrayList(AbstractC4908k0.m.CREATOR);
    }
}
