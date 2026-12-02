package ua;

import android.os.IInterface;
import android.os.Parcel;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import p170hb.BinderC6174b;
import p170hb.C6175c;
import p456ta.C11228a;
import p456ta.C11232c;
import p456ta.C11233c0;
import p456ta.C11236e;
import p456ta.C11237e0;
import p456ta.C11240g;
import p456ta.C11241g0;
import p456ta.C11244i;
import p456ta.C11245i0;
import p456ta.C11249k0;
import p456ta.C11252m;
import p456ta.C11253m0;
import p456ta.C11261q0;
import p456ta.C11264s;
import p456ta.C11266u;

/* JADX INFO: renamed from: ua.a */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC11676a extends IInterface {

    /* JADX INFO: renamed from: ua.a$a */
    public static abstract class a extends BinderC6174b implements InterfaceC11676a {
        public a() {
            super("com.google.android.gms.identitycredentials.internal.IIdentityCredentialCallbacks");
        }

        @Override // p170hb.BinderC6174b
        /* JADX INFO: renamed from: r2 */
        public boolean mo26786r2(int i10, @NonNull Parcel parcel, @NonNull Parcel parcel2, int i11) {
            switch (i10) {
                case 1:
                    Status status = (Status) C6175c.m26789a(parcel, Status.CREATOR);
                    C11237e0 c11237e0 = (C11237e0) C6175c.m26789a(parcel, C11237e0.CREATOR);
                    m26787s2(parcel);
                    mo45265K0(status, c11237e0);
                    return true;
                case 2:
                    Status status2 = (Status) C6175c.m26789a(parcel, Status.CREATOR);
                    C11253m0 c11253m0 = (C11253m0) C6175c.m26789a(parcel, C11253m0.CREATOR);
                    m26787s2(parcel);
                    mo45275f0(status2, c11253m0);
                    return true;
                case 3:
                    Status status3 = (Status) C6175c.m26789a(parcel, Status.CREATOR);
                    C11240g c11240g = (C11240g) C6175c.m26789a(parcel, C11240g.CREATOR);
                    m26787s2(parcel);
                    mo45272c2(status3, c11240g);
                    return true;
                case 4:
                    Status status4 = (Status) C6175c.m26789a(parcel, Status.CREATOR);
                    C11241g0 c11241g0 = (C11241g0) C6175c.m26789a(parcel, C11241g0.CREATOR);
                    m26787s2(parcel);
                    mo45269R0(status4, c11241g0);
                    return true;
                case 5:
                    Status status5 = (Status) C6175c.m26789a(parcel, Status.CREATOR);
                    C11249k0 c11249k0 = (C11249k0) C6175c.m26789a(parcel, C11249k0.CREATOR);
                    m26787s2(parcel);
                    mo45268Q0(status5, c11249k0);
                    return true;
                case 6:
                    Status status6 = (Status) C6175c.m26789a(parcel, Status.CREATOR);
                    C11252m c11252m = (C11252m) C6175c.m26789a(parcel, C11252m.CREATOR);
                    m26787s2(parcel);
                    mo45271b1(status6, c11252m);
                    return true;
                case 7:
                    Status status7 = (Status) C6175c.m26789a(parcel, Status.CREATOR);
                    C11244i c11244i = (C11244i) C6175c.m26789a(parcel, C11244i.CREATOR);
                    m26787s2(parcel);
                    mo45264I1(status7, c11244i);
                    return true;
                case 8:
                    Status status8 = (Status) C6175c.m26789a(parcel, Status.CREATOR);
                    C11245i0 c11245i0 = (C11245i0) C6175c.m26789a(parcel, C11245i0.CREATOR);
                    m26787s2(parcel);
                    mo45270b0(status8, c11245i0);
                    return true;
                case 9:
                    Status status9 = (Status) C6175c.m26789a(parcel, Status.CREATOR);
                    C11232c c11232c = (C11232c) C6175c.m26789a(parcel, C11232c.CREATOR);
                    m26787s2(parcel);
                    mo45262B(status9, c11232c);
                    return true;
                case 10:
                    Status status10 = (Status) C6175c.m26789a(parcel, Status.CREATOR);
                    C11261q0 c11261q0 = (C11261q0) C6175c.m26789a(parcel, C11261q0.CREATOR);
                    m26787s2(parcel);
                    mo45273e0(status10, c11261q0);
                    return true;
                case 11:
                    Status status11 = (Status) C6175c.m26789a(parcel, Status.CREATOR);
                    C11236e c11236e = (C11236e) C6175c.m26789a(parcel, C11236e.CREATOR);
                    m26787s2(parcel);
                    mo45266M1(status11, c11236e);
                    return true;
                case 12:
                    Status status12 = (Status) C6175c.m26789a(parcel, Status.CREATOR);
                    C11233c0 c11233c0 = (C11233c0) C6175c.m26789a(parcel, C11233c0.CREATOR);
                    m26787s2(parcel);
                    mo45274e2(status12, c11233c0);
                    return true;
                case 13:
                    Status status13 = (Status) C6175c.m26789a(parcel, Status.CREATOR);
                    C11266u c11266u = (C11266u) C6175c.m26789a(parcel, C11266u.CREATOR);
                    m26787s2(parcel);
                    mo45276f1(status13, c11266u);
                    return true;
                case 14:
                    Status status14 = (Status) C6175c.m26789a(parcel, Status.CREATOR);
                    C11264s c11264s = (C11264s) C6175c.m26789a(parcel, C11264s.CREATOR);
                    m26787s2(parcel);
                    mo45263C0(status14, c11264s);
                    return true;
                case 15:
                    Status status15 = (Status) C6175c.m26789a(parcel, Status.CREATOR);
                    C11228a c11228a = (C11228a) C6175c.m26789a(parcel, C11228a.CREATOR);
                    m26787s2(parcel);
                    mo45267Q(status15, c11228a);
                    return true;
                default:
                    return false;
            }
        }
    }

    /* JADX INFO: renamed from: B */
    void mo45262B(@NonNull Status status, C11232c c11232c);

    /* JADX INFO: renamed from: C0 */
    void mo45263C0(@NonNull Status status, C11264s c11264s);

    /* JADX INFO: renamed from: I1 */
    void mo45264I1(@NonNull Status status, C11244i c11244i);

    /* JADX INFO: renamed from: K0 */
    void mo45265K0(@NonNull Status status, C11237e0 c11237e0);

    /* JADX INFO: renamed from: M1 */
    void mo45266M1(@NonNull Status status, C11236e c11236e);

    /* JADX INFO: renamed from: Q */
    void mo45267Q(@NonNull Status status, C11228a c11228a);

    /* JADX INFO: renamed from: Q0 */
    void mo45268Q0(@NonNull Status status, C11249k0 c11249k0);

    /* JADX INFO: renamed from: R0 */
    void mo45269R0(@NonNull Status status, C11241g0 c11241g0);

    /* JADX INFO: renamed from: b0 */
    void mo45270b0(@NonNull Status status, C11245i0 c11245i0);

    /* JADX INFO: renamed from: b1 */
    void mo45271b1(@NonNull Status status, C11252m c11252m);

    /* JADX INFO: renamed from: c2 */
    void mo45272c2(@NonNull Status status, C11240g c11240g);

    /* JADX INFO: renamed from: e0 */
    void mo45273e0(@NonNull Status status, C11261q0 c11261q0);

    /* JADX INFO: renamed from: e2 */
    void mo45274e2(@NonNull Status status, C11233c0 c11233c0);

    /* JADX INFO: renamed from: f0 */
    void mo45275f0(@NonNull Status status, C11253m0 c11253m0);

    /* JADX INFO: renamed from: f1 */
    void mo45276f1(@NonNull Status status, C11266u c11266u);
}
