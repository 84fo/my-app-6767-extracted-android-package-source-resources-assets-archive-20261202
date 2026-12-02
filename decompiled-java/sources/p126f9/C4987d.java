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

/* JADX INFO: renamed from: f9.d */
/* JADX INFO: loaded from: classes.dex */
public class C4987d extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C4987d> CREATOR = new C4992i();

    /* JADX INFO: renamed from: f */
    public final List f20209f;

    /* JADX INFO: renamed from: g */
    public final boolean f20210g;

    /* JADX INFO: renamed from: f9.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public List f20211a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public boolean f20212b = false;

        @NonNull
        /* JADX INFO: renamed from: a */
        public C4987d m23852a() {
            return new C4987d(this.f20211a, this.f20212b);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m23853b(@NonNull List<String> list) {
            C9177s.m37508m(list, "Keys cannot be set to null");
            this.f20211a = list;
            return this;
        }
    }

    public C4987d(List list, boolean z10) {
        if (z10) {
            boolean z11 = true;
            if (list != null && !list.isEmpty()) {
                z11 = false;
            }
            C9177s.m37512q(z11, "retrieveAll was set to true but other constraint(s) was also provided: keys");
        }
        this.f20210g = z10;
        this.f20209f = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                C9177s.m37502g(str, "Element in keys cannot be null or empty");
                this.f20209f.add(str);
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public List<String> m23850A3() {
        return Collections.unmodifiableList(this.f20209f);
    }

    /* JADX INFO: renamed from: B3 */
    public boolean m23851B3() {
        return this.f20210g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39935x(parcel, 1, m23850A3(), false);
        C9977c.m39914c(parcel, 2, m23851B3());
        C9977c.m39913b(parcel, iM39912a);
    }
}
