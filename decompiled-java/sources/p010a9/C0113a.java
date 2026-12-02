package p010a9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: a9.a */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C0113a extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C0113a> CREATOR = new C0124l();

    /* JADX INFO: renamed from: f */
    public final e f398f;

    /* JADX INFO: renamed from: g */
    public final b f399g;

    /* JADX INFO: renamed from: h */
    public final String f400h;

    /* JADX INFO: renamed from: i */
    public final boolean f401i;

    /* JADX INFO: renamed from: j */
    public final int f402j;

    /* JADX INFO: renamed from: k */
    public final d f403k;

    /* JADX INFO: renamed from: l */
    public final c f404l;

    /* JADX INFO: renamed from: m */
    public final boolean f405m;

    /* JADX INFO: renamed from: a9.a$a */
    @Deprecated
    public static final class a {

        /* JADX INFO: renamed from: a */
        public e f406a;

        /* JADX INFO: renamed from: b */
        public b f407b;

        /* JADX INFO: renamed from: c */
        public d f408c;

        /* JADX INFO: renamed from: d */
        public c f409d;

        /* JADX INFO: renamed from: e */
        public String f410e;

        /* JADX INFO: renamed from: f */
        public boolean f411f;

        /* JADX INFO: renamed from: g */
        public int f412g;

        /* JADX INFO: renamed from: h */
        public boolean f413h;

        public a() {
            e.a aVarM381A3 = e.m381A3();
            aVarM381A3.m384b(false);
            this.f406a = aVarM381A3.m383a();
            b.a aVarM352A3 = b.m352A3();
            aVarM352A3.m366g(false);
            this.f407b = aVarM352A3.m361b();
            d.a aVarM373A3 = d.m373A3();
            aVarM373A3.m380d(false);
            this.f408c = aVarM373A3.m377a();
            c.a aVarM367A3 = c.m367A3();
            aVarM367A3.m372c(false);
            this.f409d = aVarM367A3.m370a();
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public C0113a m343a() {
            return new C0113a(this.f406a, this.f407b, this.f410e, this.f411f, this.f412g, this.f408c, this.f409d, this.f413h);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m344b(boolean z10) {
            this.f411f = z10;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public a m345c(@NonNull b bVar) {
            this.f407b = (b) C9177s.m37507l(bVar);
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: d */
        public a m346d(@NonNull c cVar) {
            this.f409d = (c) C9177s.m37507l(cVar);
            return this;
        }

        @NonNull
        @Deprecated
        /* JADX INFO: renamed from: e */
        public a m347e(@NonNull d dVar) {
            this.f408c = (d) C9177s.m37507l(dVar);
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: f */
        public a m348f(@NonNull e eVar) {
            this.f406a = (e) C9177s.m37507l(eVar);
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: g */
        public a m349g(boolean z10) {
            this.f413h = z10;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: h */
        public final a m350h(@NonNull String str) {
            this.f410e = str;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: i */
        public final a m351i(int i10) {
            this.f412g = i10;
            return this;
        }
    }

    /* JADX INFO: renamed from: a9.a$b */
    @Deprecated
    public static final class b extends AbstractC9975a {

        @NonNull
        public static final Parcelable.Creator<b> CREATOR = new C0130r();

        /* JADX INFO: renamed from: f */
        public final boolean f414f;

        /* JADX INFO: renamed from: g */
        public final String f415g;

        /* JADX INFO: renamed from: h */
        public final String f416h;

        /* JADX INFO: renamed from: i */
        public final boolean f417i;

        /* JADX INFO: renamed from: j */
        public final String f418j;

        /* JADX INFO: renamed from: k */
        public final List f419k;

        /* JADX INFO: renamed from: l */
        public final boolean f420l;

        /* JADX INFO: renamed from: a9.a$b$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public boolean f421a = false;

            /* JADX INFO: renamed from: b */
            public String f422b = null;

            /* JADX INFO: renamed from: c */
            public String f423c = null;

            /* JADX INFO: renamed from: d */
            public boolean f424d = true;

            /* JADX INFO: renamed from: e */
            public String f425e = null;

            /* JADX INFO: renamed from: f */
            public List f426f = null;

            /* JADX INFO: renamed from: g */
            public boolean f427g = false;

            @NonNull
            /* JADX INFO: renamed from: a */
            public a m360a(@NonNull String str, List<String> list) {
                this.f425e = (String) C9177s.m37508m(str, "linkedServiceId must be provided if you want to associate linked accounts.");
                this.f426f = list;
                return this;
            }

            @NonNull
            /* JADX INFO: renamed from: b */
            public b m361b() {
                return new b(this.f421a, this.f422b, this.f423c, this.f424d, this.f425e, this.f426f, this.f427g);
            }

            @NonNull
            /* JADX INFO: renamed from: c */
            public a m362c(boolean z10) {
                this.f424d = z10;
                return this;
            }

            @NonNull
            /* JADX INFO: renamed from: d */
            public a m363d(String str) {
                this.f423c = str;
                return this;
            }

            @NonNull
            @Deprecated
            /* JADX INFO: renamed from: e */
            public a m364e(boolean z10) {
                this.f427g = z10;
                return this;
            }

            @NonNull
            /* JADX INFO: renamed from: f */
            public a m365f(@NonNull String str) {
                this.f422b = C9177s.m37501f(str);
                return this;
            }

            @NonNull
            /* JADX INFO: renamed from: g */
            public a m366g(boolean z10) {
                this.f421a = z10;
                return this;
            }
        }

        public b(boolean z10, String str, String str2, boolean z11, String str3, List list, boolean z12) {
            boolean z13 = true;
            if (z11 && z12) {
                z13 = false;
            }
            C9177s.m37497b(z13, "filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.");
            this.f414f = z10;
            if (z10) {
                C9177s.m37508m(str, "serverClientId must be provided if Google ID tokens are requested");
            }
            this.f415g = str;
            this.f416h = str2;
            this.f417i = z11;
            Parcelable.Creator<C0113a> creator = C0113a.CREATOR;
            ArrayList arrayList = null;
            if (list != null && !list.isEmpty()) {
                arrayList = new ArrayList(list);
                Collections.sort(arrayList);
            }
            this.f419k = arrayList;
            this.f418j = str3;
            this.f420l = z12;
        }

        @NonNull
        /* JADX INFO: renamed from: A3 */
        public static a m352A3() {
            return new a();
        }

        /* JADX INFO: renamed from: B3 */
        public boolean m353B3() {
            return this.f417i;
        }

        /* JADX INFO: renamed from: C3 */
        public List<String> m354C3() {
            return this.f419k;
        }

        /* JADX INFO: renamed from: D3 */
        public String m355D3() {
            return this.f418j;
        }

        /* JADX INFO: renamed from: E3 */
        public String m356E3() {
            return this.f416h;
        }

        /* JADX INFO: renamed from: F3 */
        public String m357F3() {
            return this.f415g;
        }

        /* JADX INFO: renamed from: G3 */
        public boolean m358G3() {
            return this.f414f;
        }

        @Deprecated
        /* JADX INFO: renamed from: H3 */
        public boolean m359H3() {
            return this.f420l;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f414f == bVar.f414f && C9171q.m37480b(this.f415g, bVar.f415g) && C9171q.m37480b(this.f416h, bVar.f416h) && this.f417i == bVar.f417i && C9171q.m37480b(this.f418j, bVar.f418j) && C9171q.m37480b(this.f419k, bVar.f419k) && this.f420l == bVar.f420l;
        }

        public int hashCode() {
            return C9171q.m37481c(Boolean.valueOf(this.f414f), this.f415g, this.f416h, Boolean.valueOf(this.f417i), this.f418j, this.f419k, Boolean.valueOf(this.f420l));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            int iM39912a = C9977c.m39912a(parcel);
            C9977c.m39914c(parcel, 1, m358G3());
            C9977c.m39933v(parcel, 2, m357F3(), false);
            C9977c.m39933v(parcel, 3, m356E3(), false);
            C9977c.m39914c(parcel, 4, m353B3());
            C9977c.m39933v(parcel, 5, m355D3(), false);
            C9977c.m39935x(parcel, 6, m354C3(), false);
            C9977c.m39914c(parcel, 7, m359H3());
            C9977c.m39913b(parcel, iM39912a);
        }
    }

    /* JADX INFO: renamed from: a9.a$c */
    @Deprecated
    public static final class c extends AbstractC9975a {

        @NonNull
        public static final Parcelable.Creator<c> CREATOR = new C0131s();

        /* JADX INFO: renamed from: f */
        public final boolean f428f;

        /* JADX INFO: renamed from: g */
        public final String f429g;

        /* JADX INFO: renamed from: a9.a$c$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public boolean f430a = false;

            /* JADX INFO: renamed from: b */
            public String f431b;

            @NonNull
            /* JADX INFO: renamed from: a */
            public c m370a() {
                return new c(this.f430a, this.f431b);
            }

            @NonNull
            /* JADX INFO: renamed from: b */
            public a m371b(@NonNull String str) {
                this.f431b = str;
                return this;
            }

            @NonNull
            /* JADX INFO: renamed from: c */
            public a m372c(boolean z10) {
                this.f430a = z10;
                return this;
            }
        }

        public c(boolean z10, String str) {
            if (z10) {
                C9177s.m37507l(str);
            }
            this.f428f = z10;
            this.f429g = str;
        }

        @NonNull
        /* JADX INFO: renamed from: A3 */
        public static a m367A3() {
            return new a();
        }

        @NonNull
        /* JADX INFO: renamed from: B3 */
        public String m368B3() {
            return this.f429g;
        }

        /* JADX INFO: renamed from: C3 */
        public boolean m369C3() {
            return this.f428f;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f428f == cVar.f428f && C9171q.m37480b(this.f429g, cVar.f429g);
        }

        public int hashCode() {
            return C9171q.m37481c(Boolean.valueOf(this.f428f), this.f429g);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            int iM39912a = C9977c.m39912a(parcel);
            C9977c.m39914c(parcel, 1, m369C3());
            C9977c.m39933v(parcel, 2, m368B3(), false);
            C9977c.m39913b(parcel, iM39912a);
        }
    }

    /* JADX INFO: renamed from: a9.a$d */
    @Deprecated
    public static final class d extends AbstractC9975a {

        @NonNull
        public static final Parcelable.Creator<d> CREATOR = new C0132t();

        /* JADX INFO: renamed from: f */
        public final boolean f432f;

        /* JADX INFO: renamed from: g */
        public final byte[] f433g;

        /* JADX INFO: renamed from: h */
        public final String f434h;

        /* JADX INFO: renamed from: a9.a$d$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public boolean f435a = false;

            /* JADX INFO: renamed from: b */
            public byte[] f436b;

            /* JADX INFO: renamed from: c */
            public String f437c;

            @NonNull
            /* JADX INFO: renamed from: a */
            public d m377a() {
                return new d(this.f435a, this.f436b, this.f437c);
            }

            @NonNull
            /* JADX INFO: renamed from: b */
            public a m378b(@NonNull byte[] bArr) {
                this.f436b = bArr;
                return this;
            }

            @NonNull
            /* JADX INFO: renamed from: c */
            public a m379c(@NonNull String str) {
                this.f437c = str;
                return this;
            }

            @NonNull
            /* JADX INFO: renamed from: d */
            public a m380d(boolean z10) {
                this.f435a = z10;
                return this;
            }
        }

        public d(boolean z10, byte[] bArr, String str) {
            if (z10) {
                C9177s.m37507l(bArr);
                C9177s.m37507l(str);
            }
            this.f432f = z10;
            this.f433g = bArr;
            this.f434h = str;
        }

        @NonNull
        /* JADX INFO: renamed from: A3 */
        public static a m373A3() {
            return new a();
        }

        @NonNull
        /* JADX INFO: renamed from: B3 */
        public byte[] m374B3() {
            return this.f433g;
        }

        @NonNull
        /* JADX INFO: renamed from: C3 */
        public String m375C3() {
            return this.f434h;
        }

        /* JADX INFO: renamed from: D3 */
        public boolean m376D3() {
            return this.f432f;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f432f == dVar.f432f && Arrays.equals(this.f433g, dVar.f433g) && Objects.equals(this.f434h, dVar.f434h);
        }

        public int hashCode() {
            return (Objects.hash(Boolean.valueOf(this.f432f), this.f434h) * 31) + Arrays.hashCode(this.f433g);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            int iM39912a = C9977c.m39912a(parcel);
            C9977c.m39914c(parcel, 1, m376D3());
            C9977c.m39918g(parcel, 2, m374B3(), false);
            C9977c.m39933v(parcel, 3, m375C3(), false);
            C9977c.m39913b(parcel, iM39912a);
        }
    }

    /* JADX INFO: renamed from: a9.a$e */
    @Deprecated
    public static final class e extends AbstractC9975a {

        @NonNull
        public static final Parcelable.Creator<e> CREATOR = new C0133u();

        /* JADX INFO: renamed from: f */
        public final boolean f438f;

        /* JADX INFO: renamed from: a9.a$e$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public boolean f439a = false;

            @NonNull
            /* JADX INFO: renamed from: a */
            public e m383a() {
                return new e(this.f439a);
            }

            @NonNull
            /* JADX INFO: renamed from: b */
            public a m384b(boolean z10) {
                this.f439a = z10;
                return this;
            }
        }

        public e(boolean z10) {
            this.f438f = z10;
        }

        @NonNull
        /* JADX INFO: renamed from: A3 */
        public static a m381A3() {
            return new a();
        }

        /* JADX INFO: renamed from: B3 */
        public boolean m382B3() {
            return this.f438f;
        }

        public boolean equals(Object obj) {
            return (obj instanceof e) && this.f438f == ((e) obj).f438f;
        }

        public int hashCode() {
            return C9171q.m37481c(Boolean.valueOf(this.f438f));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            int iM39912a = C9977c.m39912a(parcel);
            C9977c.m39914c(parcel, 1, m382B3());
            C9977c.m39913b(parcel, iM39912a);
        }
    }

    public C0113a(e eVar, b bVar, String str, boolean z10, int i10, d dVar, c cVar, boolean z11) {
        this.f398f = (e) C9177s.m37507l(eVar);
        this.f399g = (b) C9177s.m37507l(bVar);
        this.f400h = str;
        this.f401i = z10;
        this.f402j = i10;
        if (dVar == null) {
            d.a aVarM373A3 = d.m373A3();
            aVarM373A3.m380d(false);
            dVar = aVarM373A3.m377a();
        }
        this.f403k = dVar;
        if (cVar == null) {
            c.a aVarM367A3 = c.m367A3();
            aVarM367A3.m372c(false);
            cVar = aVarM367A3.m370a();
        }
        this.f404l = cVar;
        this.f405m = z11;
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public static a m335A3() {
        return new a();
    }

    @NonNull
    /* JADX INFO: renamed from: H3 */
    public static a m336H3(@NonNull C0113a c0113a) {
        C9177s.m37507l(c0113a);
        a aVarM335A3 = m335A3();
        aVarM335A3.m345c(c0113a.m337B3());
        aVarM335A3.m348f(c0113a.m340E3());
        aVarM335A3.m347e(c0113a.m339D3());
        aVarM335A3.m346d(c0113a.m338C3());
        aVarM335A3.m344b(c0113a.f401i);
        aVarM335A3.m351i(c0113a.f402j);
        aVarM335A3.m349g(c0113a.f405m);
        String str = c0113a.f400h;
        if (str != null) {
            aVarM335A3.m350h(str);
        }
        return aVarM335A3;
    }

    @NonNull
    /* JADX INFO: renamed from: B3 */
    public b m337B3() {
        return this.f399g;
    }

    @NonNull
    /* JADX INFO: renamed from: C3 */
    public c m338C3() {
        return this.f404l;
    }

    @NonNull
    /* JADX INFO: renamed from: D3 */
    public d m339D3() {
        return this.f403k;
    }

    @NonNull
    /* JADX INFO: renamed from: E3 */
    public e m340E3() {
        return this.f398f;
    }

    /* JADX INFO: renamed from: F3 */
    public boolean m341F3() {
        return this.f405m;
    }

    /* JADX INFO: renamed from: G3 */
    public boolean m342G3() {
        return this.f401i;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0113a)) {
            return false;
        }
        C0113a c0113a = (C0113a) obj;
        return C9171q.m37480b(this.f398f, c0113a.f398f) && C9171q.m37480b(this.f399g, c0113a.f399g) && C9171q.m37480b(this.f403k, c0113a.f403k) && C9171q.m37480b(this.f404l, c0113a.f404l) && C9171q.m37480b(this.f400h, c0113a.f400h) && this.f401i == c0113a.f401i && this.f402j == c0113a.f402j && this.f405m == c0113a.f405m;
    }

    public int hashCode() {
        return C9171q.m37481c(this.f398f, this.f399g, this.f403k, this.f404l, this.f400h, Boolean.valueOf(this.f401i), Integer.valueOf(this.f402j), Boolean.valueOf(this.f405m));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 1, m340E3(), i10, false);
        C9977c.m39931t(parcel, 2, m337B3(), i10, false);
        C9977c.m39933v(parcel, 3, this.f400h, false);
        C9977c.m39914c(parcel, 4, m342G3());
        C9977c.m39925n(parcel, 5, this.f402j);
        C9977c.m39931t(parcel, 6, m339D3(), i10, false);
        C9977c.m39931t(parcel, 7, m338C3(), i10, false);
        C9977c.m39914c(parcel, 8, m341F3());
        C9977c.m39913b(parcel, iM39912a);
    }
}
