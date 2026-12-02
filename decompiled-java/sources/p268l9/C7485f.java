package p268l9;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: l9.f */
/* JADX INFO: loaded from: classes.dex */
public final class C7485f extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C7485f> CREATOR;

    /* JADX INFO: renamed from: j */
    @NonNull
    public static final C7485f f28694j;

    /* JADX INFO: renamed from: f */
    public final int f28695f;

    /* JADX INFO: renamed from: g */
    public final int f28696g;

    /* JADX INFO: renamed from: h */
    public final int f28697h;

    /* JADX INFO: renamed from: i */
    public final boolean f28698i;

    /* JADX INFO: renamed from: l9.f$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public int f28699a = -1;

        /* JADX INFO: renamed from: b */
        public int f28700b = -1;

        /* JADX INFO: renamed from: c */
        public int f28701c = 0;

        /* JADX INFO: renamed from: d */
        public boolean f28702d = true;

        @NonNull
        /* JADX INFO: renamed from: a */
        public C7485f m31199a() {
            return new C7485f(this.f28699a, this.f28700b, this.f28701c, this.f28702d);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m31200b(int i10) {
            this.f28699a = i10;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public a m31201c(int i10) {
            this.f28700b = i10;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: d */
        public a m31202d(boolean z10) {
            this.f28702d = z10;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: e */
        public a m31203e(int i10) {
            this.f28701c = i10;
            return this;
        }
    }

    static {
        a aVarM31197A3 = m31197A3();
        aVarM31197A3.m31200b(-1);
        aVarM31197A3.m31201c(-1);
        aVarM31197A3.m31203e(0);
        aVarM31197A3.m31202d(true);
        f28694j = aVarM31197A3.m31199a();
        CREATOR = new C7503x();
    }

    public C7485f(int i10, int i11, int i12, boolean z10) {
        this.f28695f = i10;
        this.f28696g = i11;
        this.f28697h = i12;
        this.f28698i = z10;
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public static a m31197A3() {
        return new a();
    }

    @NonNull
    /* JADX INFO: renamed from: B3 */
    public static final a m31198B3(@NonNull Context context) {
        return m31197A3();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7485f)) {
            return false;
        }
        C7485f c7485f = (C7485f) obj;
        return this.f28695f == c7485f.f28695f && this.f28696g == c7485f.f28696g && this.f28697h == c7485f.f28697h && this.f28698i == c7485f.f28698i;
    }

    public final int hashCode() {
        return C9171q.m37481c(Integer.valueOf(this.f28695f), Integer.valueOf(this.f28696g), Integer.valueOf(this.f28697h), Boolean.valueOf(this.f28698i));
    }

    @NonNull
    public final String toString() {
        int i10 = this.f28695f;
        int length = String.valueOf(i10).length();
        int i11 = this.f28696g;
        int length2 = String.valueOf(i11).length();
        int i12 = this.f28697h;
        int length3 = String.valueOf(i12).length();
        boolean z10 = this.f28698i;
        StringBuilder sb2 = new StringBuilder(length + 55 + length2 + 19 + length3 + 13 + String.valueOf(z10).length() + 1);
        sb2.append("ComplianceOptions{callerProductId=");
        sb2.append(i10);
        sb2.append(", dataOwnerProductId=");
        sb2.append(i11);
        sb2.append(", processingReason=");
        sb2.append(i12);
        sb2.append(", isUserData=");
        sb2.append(z10);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int i11 = this.f28695f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, i11);
        C9977c.m39925n(parcel, 2, this.f28696g);
        C9977c.m39925n(parcel, 3, this.f28697h);
        C9977c.m39914c(parcel, 4, this.f28698i);
        C9977c.m39913b(parcel, iM39912a);
    }
}
