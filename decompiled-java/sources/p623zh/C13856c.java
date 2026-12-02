package p623zh;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: zh.c */
/* JADX INFO: loaded from: classes2.dex */
public class C13856c implements Parcelable {
    public static final Parcelable.Creator<C13856c> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public String f50350a;

    /* JADX INFO: renamed from: b */
    public Bundle f50351b;

    /* JADX INFO: renamed from: zh.c$a */
    public class a implements Parcelable.Creator<C13856c> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C13856c createFromParcel(Parcel parcel) {
            return new C13856c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C13856c[] newArray(int i10) {
            return new C13856c[i10];
        }
    }

    /* JADX INFO: renamed from: a */
    public Bundle m52452a() {
        if (this.f50351b == null) {
            this.f50351b = new Bundle();
        }
        return this.f50351b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public long m52453f(String str, long j10) {
        return m52452a().getLong(str, j10);
    }

    /* JADX INFO: renamed from: g */
    public void m52454g(String str, long j10) {
        m52452a().putLong(str, j10);
    }

    public String getName() {
        return this.f50350a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f50350a);
        parcel.writeBundle(this.f50351b);
    }

    public C13856c(String str) {
        this(str, new Bundle());
    }

    public C13856c(String str, Bundle bundle) {
        this.f50350a = str;
        this.f50351b = bundle;
    }

    public C13856c(Parcel parcel) {
        this.f50350a = parcel.readString();
        this.f50351b = parcel.readBundle();
    }
}
