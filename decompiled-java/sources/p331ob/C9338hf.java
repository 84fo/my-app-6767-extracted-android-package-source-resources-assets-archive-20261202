package p331ob;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: ob.hf */
/* JADX INFO: loaded from: classes.dex */
public final class C9338hf extends AbstractC9975a {
    public static final Parcelable.Creator<C9338hf> CREATOR = new C9371jf();

    /* JADX INFO: renamed from: A */
    public final boolean f35465A;

    /* JADX INFO: renamed from: B */
    public final long f35466B;

    /* JADX INFO: renamed from: C */
    public final int f35467C;

    /* JADX INFO: renamed from: D */
    public final String f35468D;

    /* JADX INFO: renamed from: E */
    public final int f35469E;

    /* JADX INFO: renamed from: F */
    public final long f35470F;

    /* JADX INFO: renamed from: G */
    public final String f35471G;

    /* JADX INFO: renamed from: H */
    public final String f35472H;

    /* JADX INFO: renamed from: I */
    public final long f35473I;

    /* JADX INFO: renamed from: J */
    public final int f35474J;

    /* JADX INFO: renamed from: f */
    public final String f35475f;

    /* JADX INFO: renamed from: g */
    public final String f35476g;

    /* JADX INFO: renamed from: h */
    public final String f35477h;

    /* JADX INFO: renamed from: i */
    public final String f35478i;

    /* JADX INFO: renamed from: j */
    public final long f35479j;

    /* JADX INFO: renamed from: k */
    public final long f35480k;

    /* JADX INFO: renamed from: l */
    public final String f35481l;

    /* JADX INFO: renamed from: m */
    public final boolean f35482m;

    /* JADX INFO: renamed from: n */
    public final boolean f35483n;

    /* JADX INFO: renamed from: o */
    public final long f35484o;

    /* JADX INFO: renamed from: p */
    public final String f35485p;

    /* JADX INFO: renamed from: q */
    public final long f35486q;

    /* JADX INFO: renamed from: r */
    public final int f35487r;

    /* JADX INFO: renamed from: s */
    public final boolean f35488s;

    /* JADX INFO: renamed from: t */
    public final boolean f35489t;

    /* JADX INFO: renamed from: u */
    public final Boolean f35490u;

    /* JADX INFO: renamed from: v */
    public final long f35491v;

    /* JADX INFO: renamed from: w */
    public final List f35492w;

    /* JADX INFO: renamed from: x */
    public final String f35493x;

    /* JADX INFO: renamed from: y */
    public final String f35494y;

    /* JADX INFO: renamed from: z */
    public final String f35495z;

    public C9338hf(String str, String str2, String str3, long j10, String str4, long j11, long j12, String str5, boolean z10, boolean z11, String str6, long j13, int i10, boolean z12, boolean z13, Boolean bool, long j14, List list, String str7, String str8, String str9, boolean z14, long j15, int i11, String str10, int i12, long j16, String str11, String str12, long j17, int i13) {
        C9177s.m37501f(str);
        this.f35475f = str;
        this.f35476g = true == TextUtils.isEmpty(str2) ? null : str2;
        this.f35477h = str3;
        this.f35484o = j10;
        this.f35478i = str4;
        this.f35479j = j11;
        this.f35480k = j12;
        this.f35481l = str5;
        this.f35482m = z10;
        this.f35483n = z11;
        this.f35485p = str6;
        this.f35486q = j13;
        this.f35487r = i10;
        this.f35488s = z12;
        this.f35489t = z13;
        this.f35490u = bool;
        this.f35491v = j14;
        this.f35492w = list;
        this.f35493x = str7;
        this.f35494y = str8;
        this.f35495z = str9;
        this.f35465A = z14;
        this.f35466B = j15;
        this.f35467C = i11;
        this.f35468D = str10;
        this.f35469E = i12;
        this.f35470F = j16;
        this.f35471G = str11;
        this.f35472H = str12;
        this.f35473I = j17;
        this.f35474J = i13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f35475f;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 2, str, false);
        C9977c.m39933v(parcel, 3, this.f35476g, false);
        C9977c.m39933v(parcel, 4, this.f35477h, false);
        C9977c.m39933v(parcel, 5, this.f35478i, false);
        C9977c.m39929r(parcel, 6, this.f35479j);
        C9977c.m39929r(parcel, 7, this.f35480k);
        C9977c.m39933v(parcel, 8, this.f35481l, false);
        C9977c.m39914c(parcel, 9, this.f35482m);
        C9977c.m39914c(parcel, 10, this.f35483n);
        C9977c.m39929r(parcel, 11, this.f35484o);
        C9977c.m39933v(parcel, 12, this.f35485p, false);
        C9977c.m39929r(parcel, 14, this.f35486q);
        C9977c.m39925n(parcel, 15, this.f35487r);
        C9977c.m39914c(parcel, 16, this.f35488s);
        C9977c.m39914c(parcel, 18, this.f35489t);
        C9977c.m39916e(parcel, 21, this.f35490u, false);
        C9977c.m39929r(parcel, 22, this.f35491v);
        C9977c.m39935x(parcel, 23, this.f35492w, false);
        C9977c.m39933v(parcel, 25, this.f35493x, false);
        C9977c.m39933v(parcel, 26, this.f35494y, false);
        C9977c.m39933v(parcel, 27, this.f35495z, false);
        C9977c.m39914c(parcel, 28, this.f35465A);
        C9977c.m39929r(parcel, 29, this.f35466B);
        C9977c.m39925n(parcel, 30, this.f35467C);
        C9977c.m39933v(parcel, 31, this.f35468D, false);
        C9977c.m39925n(parcel, 32, this.f35469E);
        C9977c.m39929r(parcel, 34, this.f35470F);
        C9977c.m39933v(parcel, 35, this.f35471G, false);
        C9977c.m39933v(parcel, 36, this.f35472H, false);
        C9977c.m39929r(parcel, 37, this.f35473I);
        C9977c.m39925n(parcel, 38, this.f35474J);
        C9977c.m39913b(parcel, iM39912a);
    }

    public C9338hf(String str, String str2, String str3, String str4, long j10, long j11, String str5, boolean z10, boolean z11, long j12, String str6, long j13, int i10, boolean z12, boolean z13, Boolean bool, long j14, List list, String str7, String str8, String str9, boolean z14, long j15, int i11, String str10, int i12, long j16, String str11, String str12, long j17, int i13) {
        this.f35475f = str;
        this.f35476g = str2;
        this.f35477h = str3;
        this.f35484o = j12;
        this.f35478i = str4;
        this.f35479j = j10;
        this.f35480k = j11;
        this.f35481l = str5;
        this.f35482m = z10;
        this.f35483n = z11;
        this.f35485p = str6;
        this.f35486q = j13;
        this.f35487r = i10;
        this.f35488s = z12;
        this.f35489t = z13;
        this.f35490u = bool;
        this.f35491v = j14;
        this.f35492w = list;
        this.f35493x = str7;
        this.f35494y = str8;
        this.f35495z = str9;
        this.f35465A = z14;
        this.f35466B = j15;
        this.f35467C = i11;
        this.f35468D = str10;
        this.f35469E = i12;
        this.f35470F = j16;
        this.f35471G = str11;
        this.f35472H = str12;
        this.f35473I = j17;
        this.f35474J = i13;
    }
}
