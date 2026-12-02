package p100ea;

import android.os.Parcel;
import android.os.Parcelable;
import p169ha.AbstractC6164p;
import p329o9.C9171q;

/* JADX INFO: renamed from: ea.p */
/* JADX INFO: loaded from: classes.dex */
public final class C4147p extends AbstractC6164p implements InterfaceC4131d {
    public static final Parcelable.Creator<C4147p> CREATOR = new C4148q();

    /* JADX INFO: renamed from: f */
    public final int f17149f;

    public C4147p(int i10) {
        this.f17149f = i10;
    }

    /* JADX INFO: renamed from: A3 */
    public static boolean m20528A3(InterfaceC4131d interfaceC4131d, Object obj) {
        if (obj instanceof InterfaceC4131d) {
            return obj == interfaceC4131d || ((InterfaceC4131d) obj).mo20506C1() == interfaceC4131d.mo20506C1();
        }
        return false;
    }

    /* JADX INFO: renamed from: B3 */
    public static String m20529B3(InterfaceC4131d interfaceC4131d) {
        C9171q.a aVarM37482d = C9171q.m37482d(interfaceC4131d);
        aVarM37482d.m37483a("FriendsListVisibilityStatus", Integer.valueOf(interfaceC4131d.mo20506C1()));
        return aVarM37482d.toString();
    }

    /* JADX INFO: renamed from: a */
    public static int m20530a(InterfaceC4131d interfaceC4131d) {
        return C9171q.m37481c(Integer.valueOf(interfaceC4131d.mo20506C1()));
    }

    @Override // p100ea.InterfaceC4131d
    /* JADX INFO: renamed from: C1 */
    public final int mo20506C1() {
        return this.f17149f;
    }

    public final boolean equals(Object obj) {
        return m20528A3(this, obj);
    }

    @Override // p306n9.InterfaceC8655e
    public final /* bridge */ /* synthetic */ InterfaceC4131d freeze() {
        return this;
    }

    public final int hashCode() {
        return m20530a(this);
    }

    public final String toString() {
        return m20529B3(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        C4148q.m20531a(this, parcel, i10);
    }

    public C4147p(InterfaceC4131d interfaceC4131d) {
        this.f17149f = interfaceC4131d.mo20506C1();
    }
}
