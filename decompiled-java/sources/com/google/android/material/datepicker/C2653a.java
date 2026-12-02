package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Objects;
import p549x2.C12773b;

/* JADX INFO: renamed from: com.google.android.material.datepicker.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C2653a implements Parcelable {
    public static final Parcelable.Creator<C2653a> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    @NonNull
    public final C2666n f10096a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final C2666n f10097b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final c f10098c;

    /* JADX INFO: renamed from: d */
    public C2666n f10099d;

    /* JADX INFO: renamed from: e */
    public final int f10100e;

    /* JADX INFO: renamed from: f */
    public final int f10101f;

    /* JADX INFO: renamed from: g */
    public final int f10102g;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a */
    public class a implements Parcelable.Creator<C2653a> {
        @Override // android.os.Parcelable.Creator
        @NonNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C2653a createFromParcel(@NonNull Parcel parcel) {
            return new C2653a((C2666n) parcel.readParcelable(C2666n.class.getClassLoader()), (C2666n) parcel.readParcelable(C2666n.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (C2666n) parcel.readParcelable(C2666n.class.getClassLoader()), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C2653a[] newArray(int i10) {
            return new C2653a[i10];
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$b */
    public static final class b {

        /* JADX INFO: renamed from: f */
        public static final long f10103f = C2673u.m13079a(C2666n.m13038k(1900, 0).f10218f);

        /* JADX INFO: renamed from: g */
        public static final long f10104g = C2673u.m13079a(C2666n.m13038k(2100, 11).f10218f);

        /* JADX INFO: renamed from: a */
        public long f10105a;

        /* JADX INFO: renamed from: b */
        public long f10106b;

        /* JADX INFO: renamed from: c */
        public Long f10107c;

        /* JADX INFO: renamed from: d */
        public int f10108d;

        /* JADX INFO: renamed from: e */
        public c f10109e;

        public b(@NonNull C2653a c2653a) {
            this.f10105a = f10103f;
            this.f10106b = f10104g;
            this.f10109e = C2658f.m12974a(Long.MIN_VALUE);
            this.f10105a = c2653a.f10096a.f10218f;
            this.f10106b = c2653a.f10097b.f10218f;
            this.f10107c = Long.valueOf(c2653a.f10099d.f10218f);
            this.f10108d = c2653a.f10100e;
            this.f10109e = c2653a.f10098c;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public C2653a m12948a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f10109e);
            C2666n c2666nM13039o = C2666n.m13039o(this.f10105a);
            C2666n c2666nM13039o2 = C2666n.m13039o(this.f10106b);
            c cVar = (c) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l10 = this.f10107c;
            return new C2653a(c2666nM13039o, c2666nM13039o2, cVar, l10 == null ? null : C2666n.m13039o(l10.longValue()), this.f10108d, null);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public b m12949b(long j10) {
            this.f10107c = Long.valueOf(j10);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$c */
    public interface c extends Parcelable {
        /* JADX INFO: renamed from: X0 */
        boolean mo12950X0(long j10);
    }

    public /* synthetic */ C2653a(C2666n c2666n, C2666n c2666n2, c cVar, C2666n c2666n3, int i10, a aVar) {
        this(c2666n, c2666n2, cVar, c2666n3, i10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2653a)) {
            return false;
        }
        C2653a c2653a = (C2653a) obj;
        return this.f10096a.equals(c2653a.f10096a) && this.f10097b.equals(c2653a.f10097b) && C12773b.m48572a(this.f10099d, c2653a.f10099d) && this.f10100e == c2653a.f10100e && this.f10098c.equals(c2653a.f10098c);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10096a, this.f10097b, this.f10099d, Integer.valueOf(this.f10100e), this.f10098c});
    }

    /* JADX INFO: renamed from: k */
    public C2666n m12938k(C2666n c2666n) {
        if (c2666n.compareTo(this.f10096a) < 0) {
            return this.f10096a;
        }
        return c2666n.compareTo(this.f10097b) > 0 ? this.f10097b : c2666n;
    }

    /* JADX INFO: renamed from: l */
    public c m12939l() {
        return this.f10098c;
    }

    @NonNull
    /* JADX INFO: renamed from: n */
    public C2666n m12940n() {
        return this.f10097b;
    }

    /* JADX INFO: renamed from: o */
    public int m12941o() {
        return this.f10100e;
    }

    /* JADX INFO: renamed from: p */
    public int m12942p() {
        return this.f10102g;
    }

    /* JADX INFO: renamed from: q */
    public C2666n m12943q() {
        return this.f10099d;
    }

    @NonNull
    /* JADX INFO: renamed from: r */
    public C2666n m12944r() {
        return this.f10096a;
    }

    /* JADX INFO: renamed from: s */
    public int m12945s() {
        return this.f10101f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f10096a, 0);
        parcel.writeParcelable(this.f10097b, 0);
        parcel.writeParcelable(this.f10099d, 0);
        parcel.writeParcelable(this.f10098c, 0);
        parcel.writeInt(this.f10100e);
    }

    public C2653a(@NonNull C2666n c2666n, @NonNull C2666n c2666n2, @NonNull c cVar, C2666n c2666n3, int i10) {
        Objects.requireNonNull(c2666n, "start cannot be null");
        Objects.requireNonNull(c2666n2, "end cannot be null");
        Objects.requireNonNull(cVar, "validator cannot be null");
        this.f10096a = c2666n;
        this.f10097b = c2666n2;
        this.f10099d = c2666n3;
        this.f10100e = i10;
        this.f10098c = cVar;
        if (c2666n3 != null && c2666n.compareTo(c2666n3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (c2666n3 != null && c2666n3.compareTo(c2666n2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i10 < 0 || i10 > C2673u.m13087i().getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f10102g = c2666n.m13048x(c2666n2) + 1;
        this.f10101f = (c2666n2.f10215c - c2666n.f10215c) + 1;
    }
}
