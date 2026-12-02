package p126f9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: f9.c */
/* JADX INFO: loaded from: classes.dex */
public class C4986c extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C4986c> CREATOR = new C4991h();

    /* JADX INFO: renamed from: f */
    public final List f20205f;

    /* JADX INFO: renamed from: g */
    public final boolean f20206g;

    /* JADX INFO: renamed from: f9.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public List f20207a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public boolean f20208b = false;

        @NonNull
        /* JADX INFO: renamed from: a */
        public C4986c m23848a() {
            return new C4986c(this.f20207a, this.f20208b);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m23849b(@NonNull List<String> list) {
            C9177s.m37508m(list, "Keys cannot be set to null");
            this.f20207a = list;
            return this;
        }
    }

    public C4986c(List list, boolean z10) {
        if (z10) {
            boolean z11 = true;
            if (list != null && !list.isEmpty()) {
                z11 = false;
            }
            C9177s.m37512q(z11, "deleteAll was set to true but other constraint(s) was also provided: keys");
        }
        this.f20206g = z10;
        this.f20205f = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                C9177s.m37502g(str, "Element in keys cannot be null or empty");
                this.f20205f.add(str);
            }
        }
    }

    /* JADX INFO: renamed from: A3 */
    public boolean m23846A3() {
        return this.f20206g;
    }

    @NonNull
    /* JADX INFO: renamed from: B3 */
    public List<String> m23847B3() {
        return Collections.unmodifiableList(this.f20205f);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39935x(parcel, 1, m23847B3(), false);
        C9977c.m39914c(parcel, 2, m23846A3());
        C9977c.m39913b(parcel, iM39912a);
    }
}
