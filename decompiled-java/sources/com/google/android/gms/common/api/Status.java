package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p242k9.C7038b;
import p268l9.C7484e;
import p268l9.C7505z;
import p268l9.InterfaceC7495p;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
public final class Status extends AbstractC9975a implements InterfaceC7495p, ReflectedParcelable {

    /* JADX INFO: renamed from: f */
    public final int f7982f;

    /* JADX INFO: renamed from: g */
    public final String f7983g;

    /* JADX INFO: renamed from: h */
    public final PendingIntent f7984h;

    /* JADX INFO: renamed from: i */
    public final C7038b f7985i;

    /* JADX INFO: renamed from: j */
    @NonNull
    public static final Status f7974j = new Status(-1);

    /* JADX INFO: renamed from: k */
    @NonNull
    public static final Status f7975k = new Status(0);

    /* JADX INFO: renamed from: l */
    @NonNull
    public static final Status f7976l = new Status(14);

    /* JADX INFO: renamed from: m */
    @NonNull
    public static final Status f7977m = new Status(8);

    /* JADX INFO: renamed from: n */
    @NonNull
    public static final Status f7978n = new Status(15);

    /* JADX INFO: renamed from: o */
    @NonNull
    public static final Status f7979o = new Status(16);

    /* JADX INFO: renamed from: p */
    @NonNull
    public static final Status f7980p = new Status(17);

    /* JADX INFO: renamed from: q */
    @NonNull
    public static final Status f7981q = new Status(18);

    @NonNull
    public static final Parcelable.Creator<Status> CREATOR = new C7505z();

    public Status(int i10, String str, PendingIntent pendingIntent, C7038b c7038b) {
        this.f7982f = i10;
        this.f7983g = str;
        this.f7984h = pendingIntent;
        this.f7985i = c7038b;
    }

    /* JADX INFO: renamed from: A3 */
    public C7038b m9744A3() {
        return this.f7985i;
    }

    /* JADX INFO: renamed from: B3 */
    public PendingIntent m9745B3() {
        return this.f7984h;
    }

    /* JADX INFO: renamed from: C3 */
    public int m9746C3() {
        return this.f7982f;
    }

    /* JADX INFO: renamed from: D3 */
    public String m9747D3() {
        return this.f7983g;
    }

    /* JADX INFO: renamed from: E3 */
    public boolean m9748E3() {
        return this.f7984h != null;
    }

    /* JADX INFO: renamed from: F3 */
    public boolean m9749F3() {
        return this.f7982f <= 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f7982f == status.f7982f && C9171q.m37480b(this.f7983g, status.f7983g) && C9171q.m37480b(this.f7984h, status.f7984h) && C9171q.m37480b(this.f7985i, status.f7985i);
    }

    public int hashCode() {
        return C9171q.m37481c(Integer.valueOf(this.f7982f), this.f7983g, this.f7984h, this.f7985i);
    }

    @Override // p268l9.InterfaceC7495p
    @NonNull
    /* JADX INFO: renamed from: n */
    public Status mo9750n() {
        return this;
    }

    @NonNull
    public String toString() {
        C9171q.a aVarM37482d = C9171q.m37482d(this);
        aVarM37482d.m37483a("statusCode", zza());
        aVarM37482d.m37483a("resolution", this.f7984h);
        return aVarM37482d.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, m9746C3());
        C9977c.m39933v(parcel, 2, m9747D3(), false);
        C9977c.m39931t(parcel, 3, this.f7984h, i10, false);
        C9977c.m39931t(parcel, 4, m9744A3(), i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    @NonNull
    public final String zza() {
        String str = this.f7983g;
        return str != null ? str : C7484e.m31196a(this.f7982f);
    }

    public Status(int i10) {
        this(i10, (String) null);
    }

    public Status(@NonNull C7038b c7038b, @NonNull String str) {
        this(c7038b, str, 17);
    }

    public Status(int i10, String str) {
        this(i10, str, (PendingIntent) null);
    }

    @Deprecated
    public Status(@NonNull C7038b c7038b, @NonNull String str, int i10) {
        this(i10, str, c7038b.m29528D3(), c7038b);
    }

    public Status(int i10, String str, PendingIntent pendingIntent) {
        this(i10, str, pendingIntent, null);
    }
}
