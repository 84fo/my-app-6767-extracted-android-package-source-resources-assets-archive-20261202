package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.material.timepicker.e */
/* JADX INFO: loaded from: classes2.dex */
public class C2746e implements Parcelable {
    public static final Parcelable.Creator<C2746e> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final C2743b f10801a;

    /* JADX INFO: renamed from: b */
    public final C2743b f10802b;

    /* JADX INFO: renamed from: c */
    public final int f10803c;

    /* JADX INFO: renamed from: d */
    public int f10804d;

    /* JADX INFO: renamed from: e */
    public int f10805e;

    /* JADX INFO: renamed from: f */
    public int f10806f;

    /* JADX INFO: renamed from: g */
    public int f10807g;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.e$a */
    public class a implements Parcelable.Creator<C2746e> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C2746e createFromParcel(Parcel parcel) {
            return new C2746e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C2746e[] newArray(int i10) {
            return new C2746e[i10];
        }
    }

    public C2746e(int i10, int i11, int i12, int i13) {
        this.f10804d = i10;
        this.f10805e = i11;
        this.f10806f = i12;
        this.f10803c = i13;
        this.f10807g = m13673g(i10);
        this.f10801a = new C2743b(59);
        this.f10802b = new C2743b(i13 == 1 ? 23 : 12);
    }

    /* JADX INFO: renamed from: a */
    public static String m13671a(Resources resources, CharSequence charSequence) {
        return m13672f(resources, charSequence, "%02d");
    }

    /* JADX INFO: renamed from: f */
    public static String m13672f(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m13673g(int i10) {
        return i10 >= 12 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2746e)) {
            return false;
        }
        C2746e c2746e = (C2746e) obj;
        return this.f10804d == c2746e.f10804d && this.f10805e == c2746e.f10805e && this.f10803c == c2746e.f10803c && this.f10806f == c2746e.f10806f;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f10803c), Integer.valueOf(this.f10804d), Integer.valueOf(this.f10805e), Integer.valueOf(this.f10806f)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f10804d);
        parcel.writeInt(this.f10805e);
        parcel.writeInt(this.f10806f);
        parcel.writeInt(this.f10803c);
    }

    public C2746e(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
