package p269ld;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p407r3.AbstractC10584a;
import p519w1.C12405j;

/* JADX INFO: renamed from: ld.a */
/* JADX INFO: loaded from: classes2.dex */
public class C7537a extends AbstractC10584a {
    public static final Parcelable.Creator<C7537a> CREATOR = new a();

    /* JADX INFO: renamed from: c */
    @NonNull
    public final C12405j<String, Bundle> f28780c;

    /* JADX INFO: renamed from: ld.a$a */
    public class a implements Parcelable.ClassLoaderCreator<C7537a> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C7537a createFromParcel(@NonNull Parcel parcel) {
            return new C7537a(parcel, null, 0 == true ? 1 : 0);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        @NonNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7537a createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
            return new C7537a(parcel, classLoader, null);
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public C7537a[] newArray(int i10) {
            return new C7537a[i10];
        }
    }

    public /* synthetic */ C7537a(Parcel parcel, ClassLoader classLoader, a aVar) {
        this(parcel, classLoader);
    }

    @NonNull
    public String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.f28780c + "}";
    }

    @Override // p407r3.AbstractC10584a, android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        int size = this.f28780c.getSize();
        parcel.writeInt(size);
        String[] strArr = new String[size];
        Bundle[] bundleArr = new Bundle[size];
        for (int i11 = 0; i11 < size; i11++) {
            strArr[i11] = this.f28780c.m47904f(i11);
            bundleArr[i11] = this.f28780c.m47908j(i11);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }

    public C7537a(Parcelable parcelable) {
        super(parcelable);
        this.f28780c = new C12405j<>();
    }

    public C7537a(@NonNull Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int i10 = parcel.readInt();
        String[] strArr = new String[i10];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[i10];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f28780c = new C12405j<>(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            this.f28780c.put(strArr[i11], bundleArr[i11]);
        }
    }
}
