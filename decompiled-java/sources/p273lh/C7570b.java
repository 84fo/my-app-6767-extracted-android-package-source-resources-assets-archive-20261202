package p273lh;

import android.os.Parcel;
import android.os.Parcelable;
import bh.C1250b1;

/* JADX INFO: renamed from: lh.b */
/* JADX INFO: loaded from: classes2.dex */
public class C7570b implements InterfaceC7569a {
    public static final Parcelable.Creator<C7570b> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public String f28880a;

    /* JADX INFO: renamed from: b */
    public String f28881b;

    /* JADX INFO: renamed from: lh.b$a */
    public class a implements Parcelable.Creator<C7570b> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C7570b createFromParcel(Parcel parcel) {
            return new C7570b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7570b[] newArray(int i10) {
            return new C7570b[i10];
        }
    }

    /* JADX INFO: renamed from: lh.b$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f28882a;

        static {
            int[] iArr = new int[c.values().length];
            f28882a = iArr;
            try {
                iArr[c.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28882a[c.PHONE_NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28882a[c.USERNAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: lh.b$c */
    public enum c {
        USERNAME,
        EMAIL,
        PHONE_NUMBER
    }

    /* JADX INFO: renamed from: a */
    public static String m31388a(c cVar) {
        int i10 = b.f28882a[cVar.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? "username" : "phonenumber";
        }
        return "email";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // p273lh.InterfaceC7569a
    public String getUrl() {
        return C1250b1.m6806p(this.f28880a, this.f28881b);
    }

    public String toString() {
        return "CredentialType: " + this.f28880a + ". CredentialValue: " + this.f28881b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f28880a);
        parcel.writeString(this.f28881b);
    }

    public C7570b(c cVar, String str) {
        this.f28880a = m31388a(cVar);
        this.f28881b = str;
    }

    public C7570b(Parcel parcel) {
        this.f28880a = parcel.readString();
        this.f28881b = parcel.readString();
    }
}
