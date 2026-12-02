package p100ea;

import android.os.Parcel;
import android.os.Parcelable;
import p169ha.AbstractC6164p;
import p329o9.C9171q;

/* JADX INFO: renamed from: ea.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4132d0 extends AbstractC6164p implements InterfaceC4146o {
    public static final Parcelable.Creator<C4132d0> CREATOR = new C4134e0();

    /* JADX INFO: renamed from: f */
    public final int f17132f;

    /* JADX INFO: renamed from: g */
    public final String f17133g;

    /* JADX INFO: renamed from: h */
    public final String f17134h;

    /* JADX INFO: renamed from: i */
    public final String f17135i;

    public C4132d0(int i10, String str, String str2, String str3) {
        this.f17132f = i10;
        this.f17133g = str;
        this.f17134h = str2;
        this.f17135i = str3;
    }

    /* JADX INFO: renamed from: A3 */
    public static boolean m20507A3(InterfaceC4146o interfaceC4146o, Object obj) {
        if (!(obj instanceof InterfaceC4146o)) {
            return false;
        }
        if (obj == interfaceC4146o) {
            return true;
        }
        InterfaceC4146o interfaceC4146o2 = (InterfaceC4146o) obj;
        return interfaceC4146o2.mo20510c0() == interfaceC4146o.mo20510c0() && C9171q.m37480b(interfaceC4146o2.zza(), interfaceC4146o.zza()) && C9171q.m37480b(interfaceC4146o2.zzb(), interfaceC4146o.zzb()) && C9171q.m37480b(interfaceC4146o2.zzc(), interfaceC4146o.zzc());
    }

    /* JADX INFO: renamed from: B3 */
    public static String m20508B3(InterfaceC4146o interfaceC4146o) {
        C9171q.a aVarM37482d = C9171q.m37482d(interfaceC4146o);
        aVarM37482d.m37483a("FriendStatus", Integer.valueOf(interfaceC4146o.mo20510c0()));
        if (interfaceC4146o.zza() != null) {
            aVarM37482d.m37483a("Nickname", interfaceC4146o.zza());
        }
        if (interfaceC4146o.zzb() != null) {
            aVarM37482d.m37483a("InvitationNickname", interfaceC4146o.zzb());
        }
        if (interfaceC4146o.zzc() != null) {
            aVarM37482d.m37483a("NicknameAbuseReportToken", interfaceC4146o.zzb());
        }
        return aVarM37482d.toString();
    }

    /* JADX INFO: renamed from: a */
    public static int m20509a(InterfaceC4146o interfaceC4146o) {
        return C9171q.m37481c(Integer.valueOf(interfaceC4146o.mo20510c0()), interfaceC4146o.zza(), interfaceC4146o.zzb(), interfaceC4146o.zzc());
    }

    @Override // p100ea.InterfaceC4146o
    /* JADX INFO: renamed from: c0 */
    public final int mo20510c0() {
        return this.f17132f;
    }

    public final boolean equals(Object obj) {
        return m20507A3(this, obj);
    }

    @Override // p306n9.InterfaceC8655e
    public final /* bridge */ /* synthetic */ InterfaceC4146o freeze() {
        return this;
    }

    public final int hashCode() {
        return m20509a(this);
    }

    public final String toString() {
        return m20508B3(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        C4134e0.m20511a(this, parcel, i10);
    }

    @Override // p100ea.InterfaceC4146o
    public final String zza() {
        return this.f17133g;
    }

    @Override // p100ea.InterfaceC4146o
    public final String zzb() {
        return this.f17134h;
    }

    @Override // p100ea.InterfaceC4146o
    public final String zzc() {
        return this.f17135i;
    }

    public C4132d0(InterfaceC4146o interfaceC4146o) {
        this.f17132f = interfaceC4146o.mo20510c0();
        this.f17133g = interfaceC4146o.zza();
        this.f17134h = interfaceC4146o.zzb();
        this.f17135i = interfaceC4146o.zzc();
    }
}
