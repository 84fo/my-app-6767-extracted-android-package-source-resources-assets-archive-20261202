package p455t9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import p242k9.C7042d;
import p268l9.InterfaceC7489j;
import p329o9.C9171q;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;
import p441s9.C10898f;

/* JADX INFO: renamed from: t9.a */
/* JADX INFO: loaded from: classes.dex */
public class C11205a extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C11205a> CREATOR = new C11210f();

    /* JADX INFO: renamed from: j */
    public static final Comparator f41547j = new Comparator() { // from class: t9.e
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            C7042d c7042d = (C7042d) obj;
            C7042d c7042d2 = (C7042d) obj2;
            Parcelable.Creator<C11205a> creator = C11205a.CREATOR;
            return !c7042d.getName().equals(c7042d2.getName()) ? c7042d.getName().compareTo(c7042d2.getName()) : (c7042d.m29534B3() > c7042d2.m29534B3() ? 1 : (c7042d.m29534B3() == c7042d2.m29534B3() ? 0 : -1));
        }
    };

    /* JADX INFO: renamed from: f */
    public final List f41548f;

    /* JADX INFO: renamed from: g */
    public final boolean f41549g;

    /* JADX INFO: renamed from: h */
    public final String f41550h;

    /* JADX INFO: renamed from: i */
    public final String f41551i;

    public C11205a(@NonNull List list, boolean z10, String str, String str2) {
        C9177s.m37507l(list);
        this.f41548f = list;
        this.f41549g = z10;
        this.f41550h = str;
        this.f41551i = str2;
    }

    /* JADX INFO: renamed from: B3 */
    public static C11205a m44134B3(List list, boolean z10) {
        TreeSet treeSet = new TreeSet(f41547j);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((InterfaceC7489j) it.next()).getOptionalFeatures());
        }
        return new C11205a(new ArrayList(treeSet), z10, null, null);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11205a m44135a(@NonNull C10898f c10898f) {
        return m44134B3(c10898f.m43053a(), true);
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public List<C7042d> m44136A3() {
        return this.f41548f;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C11205a)) {
            return false;
        }
        C11205a c11205a = (C11205a) obj;
        return this.f41549g == c11205a.f41549g && C9171q.m37480b(this.f41548f, c11205a.f41548f) && C9171q.m37480b(this.f41550h, c11205a.f41550h) && C9171q.m37480b(this.f41551i, c11205a.f41551i);
    }

    public final int hashCode() {
        return C9171q.m37481c(Boolean.valueOf(this.f41549g), this.f41548f, this.f41550h, this.f41551i);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39937z(parcel, 1, m44136A3(), false);
        C9977c.m39914c(parcel, 2, this.f41549g);
        C9977c.m39933v(parcel, 3, this.f41550h, false);
        C9977c.m39933v(parcel, 4, this.f41551i, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
