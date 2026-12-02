package p407r3;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: r3.a */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public abstract class AbstractC10584a implements Parcelable {

    /* JADX INFO: renamed from: a */
    public final Parcelable f39540a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC10584a f39539b = new a();
    public static final Parcelable.Creator<AbstractC10584a> CREATOR = new b();

    /* JADX INFO: renamed from: r3.a$a */
    public class a extends AbstractC10584a {
        public a() {
            super((a) null);
        }
    }

    /* JADX INFO: renamed from: r3.a$b */
    public class b implements Parcelable.ClassLoaderCreator<AbstractC10584a> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC10584a createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC10584a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return AbstractC10584a.f39539b;
            }
            throw new IllegalStateException("superState must be null");
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public AbstractC10584a[] newArray(int i10) {
            return new AbstractC10584a[i10];
        }
    }

    public /* synthetic */ AbstractC10584a(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public final Parcelable m41866a() {
        return this.f39540a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f39540a, i10);
    }

    public AbstractC10584a() {
        this.f39540a = null;
    }

    public AbstractC10584a(@NonNull Parcelable parcelable) {
        if (parcelable != null) {
            this.f39540a = parcelable == f39539b ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public AbstractC10584a(@NonNull Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.f39540a = parcelable == null ? f39539b : parcelable;
    }
}
