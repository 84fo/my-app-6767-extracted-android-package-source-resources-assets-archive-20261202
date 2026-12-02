package p130fe;

import de.C3772v0;
import de.InterfaceC3779y0;
import java.io.File;
import p047ce.C1555k;
import p047ce.C1578v0;

/* JADX INFO: renamed from: fe.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C5180t implements InterfaceC3779y0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3779y0 f20537a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC3779y0 f20538b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC3779y0 f20539c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC3779y0 f20540d;

    public C5180t(InterfaceC3779y0 interfaceC3779y0, InterfaceC3779y0 interfaceC3779y1, InterfaceC3779y0 interfaceC3779y2, InterfaceC3779y0 interfaceC3779y3) {
        this.f20537a = interfaceC3779y0;
        this.f20538b = interfaceC3779y1;
        this.f20539c = interfaceC3779y2;
        this.f20540d = interfaceC3779y3;
    }

    @Override // de.InterfaceC3779y0
    public final /* bridge */ /* synthetic */ Object zza() {
        return new C5161a(((C1555k) this.f20537a).m8314a(), (File) this.f20538b.zza(), (C1578v0) this.f20539c.zza(), C3772v0.m19383a(this.f20540d));
    }
}
