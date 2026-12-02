package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: renamed from: com.google.android.material.datepicker.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C2666n implements Comparable<C2666n>, Parcelable {
    public static final Parcelable.Creator<C2666n> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    @NonNull
    public final Calendar f10213a;

    /* JADX INFO: renamed from: b */
    public final int f10214b;

    /* JADX INFO: renamed from: c */
    public final int f10215c;

    /* JADX INFO: renamed from: d */
    public final int f10216d;

    /* JADX INFO: renamed from: e */
    public final int f10217e;

    /* JADX INFO: renamed from: f */
    public final long f10218f;

    /* JADX INFO: renamed from: g */
    public String f10219g;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.n$a */
    public class a implements Parcelable.Creator<C2666n> {
        @Override // android.os.Parcelable.Creator
        @NonNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C2666n createFromParcel(@NonNull Parcel parcel) {
            return C2666n.m13038k(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C2666n[] newArray(int i10) {
            return new C2666n[i10];
        }
    }

    public C2666n(@NonNull Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarM13081c = C2673u.m13081c(calendar);
        this.f10213a = calendarM13081c;
        this.f10214b = calendarM13081c.get(2);
        this.f10215c = calendarM13081c.get(1);
        this.f10216d = calendarM13081c.getMaximum(7);
        this.f10217e = calendarM13081c.getActualMaximum(5);
        this.f10218f = calendarM13081c.getTimeInMillis();
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public static C2666n m13038k(int i10, int i11) {
        Calendar calendarM13087i = C2673u.m13087i();
        calendarM13087i.set(1, i10);
        calendarM13087i.set(2, i11);
        return new C2666n(calendarM13087i);
    }

    @NonNull
    /* JADX INFO: renamed from: o */
    public static C2666n m13039o(long j10) {
        Calendar calendarM13087i = C2673u.m13087i();
        calendarM13087i.setTimeInMillis(j10);
        return new C2666n(calendarM13087i);
    }

    @NonNull
    /* JADX INFO: renamed from: p */
    public static C2666n m13040p() {
        return new C2666n(C2673u.m13085g());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull C2666n c2666n) {
        return this.f10213a.compareTo(c2666n.f10213a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2666n)) {
            return false;
        }
        C2666n c2666n = (C2666n) obj;
        return this.f10214b == c2666n.f10214b && this.f10215c == c2666n.f10215c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f10214b), Integer.valueOf(this.f10215c)});
    }

    /* JADX INFO: renamed from: q */
    public int m13042q(int i10) {
        int i11 = this.f10213a.get(7);
        if (i10 <= 0) {
            i10 = this.f10213a.getFirstDayOfWeek();
        }
        int i12 = i11 - i10;
        return i12 < 0 ? i12 + this.f10216d : i12;
    }

    /* JADX INFO: renamed from: r */
    public long m13043r(int i10) {
        Calendar calendarM13081c = C2673u.m13081c(this.f10213a);
        calendarM13081c.set(5, i10);
        return calendarM13081c.getTimeInMillis();
    }

    /* JADX INFO: renamed from: s */
    public int m13044s(long j10) {
        Calendar calendarM13081c = C2673u.m13081c(this.f10213a);
        calendarM13081c.setTimeInMillis(j10);
        return calendarM13081c.get(5);
    }

    @NonNull
    /* JADX INFO: renamed from: u */
    public String m13045u() {
        if (this.f10219g == null) {
            this.f10219g = C2657e.m12970f(this.f10213a.getTimeInMillis());
        }
        return this.f10219g;
    }

    /* JADX INFO: renamed from: v */
    public long m13046v() {
        return this.f10213a.getTimeInMillis();
    }

    @NonNull
    /* JADX INFO: renamed from: w */
    public C2666n m13047w(int i10) {
        Calendar calendarM13081c = C2673u.m13081c(this.f10213a);
        calendarM13081c.add(2, i10);
        return new C2666n(calendarM13081c);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeInt(this.f10215c);
        parcel.writeInt(this.f10214b);
    }

    /* JADX INFO: renamed from: x */
    public int m13048x(@NonNull C2666n c2666n) {
        if (this.f10213a instanceof GregorianCalendar) {
            return ((c2666n.f10215c - this.f10215c) * 12) + (c2666n.f10214b - this.f10214b);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }
}
