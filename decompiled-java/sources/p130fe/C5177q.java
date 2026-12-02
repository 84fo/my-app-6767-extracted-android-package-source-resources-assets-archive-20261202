package p130fe;

import java.util.List;
import p047ce.InterfaceC1552i0;

/* JADX INFO: renamed from: fe.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C5177q implements InterfaceC1552i0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f20530a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f20531b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f20532c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f20533d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ List f20534e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C5161a f20535f;

    public C5177q(C5161a c5161a, List list, List list2, long j10, boolean z10, List list3) {
        this.f20535f = c5161a;
        this.f20530a = list;
        this.f20531b = list2;
        this.f20532c = j10;
        this.f20533d = z10;
        this.f20534e = list3;
    }

    @Override // p047ce.InterfaceC1552i0
    /* JADX INFO: renamed from: a */
    public final void mo8311a(int i10) {
        this.f20535f.m24101w(6, i10, null, null, null, null, null);
    }

    @Override // p047ce.InterfaceC1552i0
    public final void zza() {
        this.f20535f.m24100v(this.f20530a, this.f20531b, this.f20532c);
    }

    @Override // p047ce.InterfaceC1552i0
    public final void zzc() {
        if (this.f20533d) {
            return;
        }
        this.f20535f.m24098t(this.f20534e, this.f20530a, this.f20531b, this.f20532c, true);
    }
}
