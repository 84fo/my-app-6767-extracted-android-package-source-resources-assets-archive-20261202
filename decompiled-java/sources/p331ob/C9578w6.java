package p331ob;

import com.google.android.gms.internal.measurement.InterfaceC2030kg;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: ob.w6 */
/* JADX INFO: loaded from: classes.dex */
public final class C9578w6 implements InterfaceC2030kg {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9245c7 f36114a;

    public C9578w6(C9245c7 c9245c7) {
        Objects.requireNonNull(c9245c7);
        this.f36114a = c9245c7;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2030kg
    /* JADX INFO: renamed from: a */
    public final void mo10868a(int i10, String str, List list, boolean z10, boolean z11) {
        C9625z5 c9625z5M37628v;
        int i11 = i10 - 1;
        if (i11 == 0) {
            c9625z5M37628v = this.f36114a.f35744a.mo38001a().m37628v();
        } else if (i11 != 1) {
            if (i11 == 3) {
                c9625z5M37628v = this.f36114a.f35744a.mo38001a().m37629w();
            } else if (i11 != 4) {
                c9625z5M37628v = this.f36114a.f35744a.mo38001a().m37627u();
            } else if (z10) {
                c9625z5M37628v = this.f36114a.f35744a.mo38001a().m37625s();
            } else {
                c9625z5M37628v = !z11 ? this.f36114a.f35744a.mo38001a().m37626t() : this.f36114a.f35744a.mo38001a().m37624r();
            }
        } else if (z10) {
            c9625z5M37628v = this.f36114a.f35744a.mo38001a().m37622p();
        } else {
            c9625z5M37628v = !z11 ? this.f36114a.f35744a.mo38001a().m37623q() : this.f36114a.f35744a.mo38001a().m37621o();
        }
        int size = list.size();
        if (size == 1) {
            c9625z5M37628v.m38562b(str, list.get(0));
            return;
        }
        if (size == 2) {
            c9625z5M37628v.m38563c(str, list.get(0), list.get(1));
        } else if (size != 3) {
            c9625z5M37628v.m38561a(str);
        } else {
            c9625z5M37628v.m38564d(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
