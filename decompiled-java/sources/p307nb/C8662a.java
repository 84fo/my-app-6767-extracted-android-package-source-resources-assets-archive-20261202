package p307nb;

import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.List;
import java.util.Map;
import p329o9.C9177s;
import p331ob.C9397l7;
import p331ob.C9566va;

/* JADX INFO: renamed from: nb.a */
/* JADX INFO: loaded from: classes.dex */
public final class C8662a extends AbstractC8664c {

    /* JADX INFO: renamed from: a */
    public final C9397l7 f33095a;

    /* JADX INFO: renamed from: b */
    public final C9566va f33096b;

    public C8662a(@NonNull C9397l7 c9397l7) {
        super(null);
        C9177s.m37507l(c9397l7);
        this.f33095a = c9397l7;
        this.f33096b = c9397l7.m37987B();
    }

    @Override // p331ob.InterfaceC9582wa
    /* JADX INFO: renamed from: a */
    public final void mo28909a(String str, String str2, Bundle bundle) {
        this.f33096b.m38280p(str, str2, bundle);
    }

    @Override // p331ob.InterfaceC9582wa
    /* JADX INFO: renamed from: b */
    public final void mo28910b(Bundle bundle) {
        this.f33096b.m38250M(bundle);
    }

    @Override // p331ob.InterfaceC9582wa
    /* JADX INFO: renamed from: c */
    public final void mo28911c(String str) {
        C9397l7 c9397l7 = this.f33095a;
        c9397l7.m37998M().m37690j(str, c9397l7.mo38005e().mo46535b());
    }

    @Override // p331ob.InterfaceC9582wa
    /* JADX INFO: renamed from: d */
    public final String mo28912d() {
        return this.f33096b.m38255R();
    }

    @Override // p331ob.InterfaceC9582wa
    /* JADX INFO: renamed from: e */
    public final String mo28913e() {
        return this.f33096b.m38241D();
    }

    @Override // p331ob.InterfaceC9582wa
    /* JADX INFO: renamed from: f */
    public final long mo28914f() {
        return this.f33095a.m37988C().m37793p0();
    }

    @Override // p331ob.InterfaceC9582wa
    /* JADX INFO: renamed from: g */
    public final String mo28915g() {
        return this.f33096b.m38256S();
    }

    @Override // p331ob.InterfaceC9582wa
    /* JADX INFO: renamed from: h */
    public final void mo28916h(String str) {
        C9397l7 c9397l7 = this.f33095a;
        c9397l7.m37998M().m37689i(str, c9397l7.mo38005e().mo46535b());
    }

    @Override // p331ob.InterfaceC9582wa
    /* JADX INFO: renamed from: i */
    public final int mo28917i(String str) {
        this.f33096b.m38249L(str);
        return 25;
    }

    @Override // p331ob.InterfaceC9582wa
    /* JADX INFO: renamed from: j */
    public final Map mo28918j(String str, String str2, boolean z10) {
        return this.f33096b.m38240C(str, str2, z10);
    }

    @Override // p331ob.InterfaceC9582wa
    /* JADX INFO: renamed from: k */
    public final void mo28919k(String str, String str2, Bundle bundle) {
        this.f33095a.m37987B().m38252O(str, str2, bundle);
    }

    @Override // p331ob.InterfaceC9582wa
    /* JADX INFO: renamed from: l */
    public final List mo28920l(String str, String str2) {
        return this.f33096b.m38253P(str, str2);
    }

    @Override // p331ob.InterfaceC9582wa
    public final String zzh() {
        return this.f33096b.m38254Q();
    }
}
