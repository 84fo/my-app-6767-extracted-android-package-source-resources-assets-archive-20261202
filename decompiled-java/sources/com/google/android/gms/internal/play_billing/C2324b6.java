package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b6 */
/* JADX INFO: loaded from: classes.dex */
public final class C2324b6 implements InterfaceC2390h6 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2565x5 f9098a;

    /* JADX INFO: renamed from: b */
    public final AbstractC2522t6 f9099b;

    /* JADX INFO: renamed from: c */
    public final boolean f9100c;

    /* JADX INFO: renamed from: d */
    public final AbstractC2377g4 f9101d;

    public C2324b6(AbstractC2522t6 abstractC2522t6, AbstractC2377g4 abstractC2377g4, InterfaceC2565x5 interfaceC2565x5) {
        this.f9099b = abstractC2522t6;
        this.f9100c = interfaceC2565x5 instanceof AbstractC2487q4;
        this.f9101d = abstractC2377g4;
        this.f9098a = interfaceC2565x5;
    }

    /* JADX INFO: renamed from: g */
    public static C2324b6 m11694g(AbstractC2522t6 abstractC2522t6, AbstractC2377g4 abstractC2377g4, InterfaceC2565x5 interfaceC2565x5) {
        return new C2324b6(abstractC2522t6, abstractC2377g4, interfaceC2565x5);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2390h6
    /* JADX INFO: renamed from: a */
    public final boolean mo11592a(Object obj) {
        return ((AbstractC2487q4) obj).zzb.m11908i();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2390h6
    /* JADX INFO: renamed from: b */
    public final void mo11593b(Object obj) {
        this.f9099b.mo12140b(obj);
        this.f9101d.mo11815a(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2390h6
    /* JADX INFO: renamed from: c */
    public final void mo11594c(Object obj, Object obj2) {
        C2401i6.m11875u(this.f9099b, obj, obj2);
        if (this.f9100c) {
            C2401i6.m11874t(this.f9101d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2390h6
    /* JADX INFO: renamed from: d */
    public final boolean mo11595d(Object obj, Object obj2) {
        if (!((AbstractC2520t4) obj).zzc.equals(((AbstractC2520t4) obj2).zzc)) {
            return false;
        }
        if (this.f9100c) {
            return ((AbstractC2487q4) obj).zzb.equals(((AbstractC2487q4) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2390h6
    /* JADX INFO: renamed from: e */
    public final void mo11596e(Object obj, InterfaceC2402i7 interfaceC2402i7) {
        Iterator itM11905f = ((AbstractC2487q4) obj).zzb.m11905f();
        while (itM11905f.hasNext()) {
            Map.Entry entry = (Map.Entry) itM11905f.next();
            InterfaceC2410j4 interfaceC2410j4 = (InterfaceC2410j4) entry.getKey();
            if (interfaceC2410j4.zzc() != EnumC2391h7.MESSAGE || interfaceC2410j4.zze() || interfaceC2410j4.zzd()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof C2312a5) {
                interfaceC2402i7.mo11659D(interfaceC2410j4.zza(), ((C2312a5) entry).m11573a().m11743e());
            } else {
                interfaceC2402i7.mo11659D(interfaceC2410j4.zza(), entry.getValue());
            }
        }
        ((AbstractC2520t4) obj).zzc.m12165k(interfaceC2402i7);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2390h6
    /* JADX INFO: renamed from: f */
    public final void mo11597f(Object obj, byte[] bArr, int i10, int i11, C2365f3 c2365f3) {
        AbstractC2520t4 abstractC2520t4 = (AbstractC2520t4) obj;
        if (abstractC2520t4.zzc == C2533u6.m12155c()) {
            abstractC2520t4.zzc = C2533u6.m12157f();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2390h6
    public final int zza(Object obj) {
        int iM12159b = ((AbstractC2520t4) obj).zzc.m12159b();
        return this.f9100c ? iM12159b + ((AbstractC2487q4) obj).zzb.m11904d() : iM12159b;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2390h6
    public final int zzb(Object obj) {
        int iHashCode = ((AbstractC2520t4) obj).zzc.hashCode();
        return this.f9100c ? (iHashCode * 53) + ((AbstractC2487q4) obj).zzb.f9233a.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2390h6
    public final Object zze() {
        InterfaceC2565x5 interfaceC2565x5 = this.f9098a;
        return interfaceC2565x5 instanceof AbstractC2520t4 ? ((AbstractC2520t4) interfaceC2565x5).m12137u() : interfaceC2565x5.zzw().mo12022g();
    }
}
