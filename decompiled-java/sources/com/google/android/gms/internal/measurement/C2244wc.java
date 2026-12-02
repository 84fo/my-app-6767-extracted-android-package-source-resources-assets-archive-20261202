package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.wc */
/* JADX INFO: loaded from: classes.dex */
public final class C2244wc implements InterfaceC1895dd {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2172sc f8974a;

    /* JADX INFO: renamed from: b */
    public final AbstractC2119pd f8975b;

    /* JADX INFO: renamed from: c */
    public final boolean f8976c;

    /* JADX INFO: renamed from: d */
    public final AbstractC2242wa f8977d;

    public C2244wc(AbstractC2119pd abstractC2119pd, AbstractC2242wa abstractC2242wa, InterfaceC2172sc interfaceC2172sc) {
        this.f8975b = abstractC2119pd;
        this.f8976c = interfaceC2172sc instanceof AbstractC1969hb;
        this.f8977d = abstractC2242wa;
        this.f8974a = interfaceC2172sc;
    }

    /* JADX INFO: renamed from: g */
    public static C2244wc m11381g(AbstractC2119pd abstractC2119pd, AbstractC2242wa abstractC2242wa, InterfaceC2172sc interfaceC2172sc) {
        return new C2244wc(abstractC2119pd, abstractC2242wa, interfaceC2172sc);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1895dd
    /* JADX INFO: renamed from: a */
    public final boolean mo10307a(Object obj) {
        return ((AbstractC1969hb) obj).zzb.m10032e();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1895dd
    /* JADX INFO: renamed from: b */
    public final void mo10308b(Object obj, Object obj2) {
        C1933fd.m10553d(this.f8975b, obj, obj2);
        if (this.f8976c) {
            C1933fd.m10552c(this.f8977d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1895dd
    /* JADX INFO: renamed from: c */
    public final void mo10309c(Object obj) {
        this.f8975b.mo11079b(obj);
        this.f8977d.mo11380a(obj);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1895dd
    /* JADX INFO: renamed from: d */
    public final void mo10310d(Object obj, byte[] bArr, int i10, int i11, C2295z9 c2295z9) {
        AbstractC2025kb abstractC2025kb = (AbstractC2025kb) obj;
        if (abstractC2025kb.zzc == C2137qd.m11107a()) {
            abstractC2025kb.zzc = C2137qd.m11108b();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1895dd
    /* JADX INFO: renamed from: e */
    public final void mo10311e(Object obj, InterfaceC1877ce interfaceC1877ce) {
        Iterator itM10030c = ((AbstractC1969hb) obj).zzb.m10030c();
        while (itM10030c.hasNext()) {
            Map.Entry entry = (Map.Entry) itM10030c.next();
            InterfaceC2296za interfaceC2296za = (InterfaceC2296za) entry.getKey();
            if (interfaceC2296za.zzc() != EnumC1858be.MESSAGE || interfaceC2296za.zzd() || interfaceC2296za.zze()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof C2279yb) {
                interfaceC1877ce.mo10138J(interfaceC2296za.zza(), ((C2279yb) entry).m11450a().m10074c());
            } else {
                interfaceC1877ce.mo10138J(interfaceC2296za.zza(), entry.getValue());
            }
        }
        ((AbstractC2025kb) obj).zzc.m11112f(interfaceC1877ce);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1895dd
    /* JADX INFO: renamed from: f */
    public final boolean mo10312f(Object obj, Object obj2) {
        if (!((AbstractC2025kb) obj).zzc.equals(((AbstractC2025kb) obj2).zzc)) {
            return false;
        }
        if (this.f8976c) {
            return ((AbstractC1969hb) obj).zzb.equals(((AbstractC1969hb) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1895dd
    public final Object zza() {
        InterfaceC2172sc interfaceC2172sc = this.f8974a;
        return interfaceC2172sc instanceof AbstractC2025kb ? ((AbstractC2025kb) interfaceC2172sc).m10784m() : interfaceC2172sc.mo10778e().mo10612T();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1895dd
    public final int zzc(Object obj) {
        int iHashCode = ((AbstractC2025kb) obj).zzc.hashCode();
        return this.f8976c ? (iHashCode * 53) + ((AbstractC1969hb) obj).zzb.f8263a.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1895dd
    public final int zze(Object obj) {
        int iM11114h = ((AbstractC2025kb) obj).zzc.m11114h();
        return this.f8976c ? iM11114h + ((AbstractC1969hb) obj).zzb.m10033g() : iM11114h;
    }
}
