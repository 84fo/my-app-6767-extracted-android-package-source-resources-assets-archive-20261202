package com.google.android.gms.internal.mlkit_vision_text_common;

import ag.InterfaceC0177b;
import android.content.Context;
import p009a8.C0108a;
import p044c8.C1514t;
import p335of.C9668x;
import p615z7.AbstractC13746d;
import p615z7.C13745c;
import p615z7.InterfaceC13749g;
import p615z7.InterfaceC13750h;
import p615z7.InterfaceC13751i;

/* JADX INFO: loaded from: classes.dex */
public final class zzuk implements zzts {
    private InterfaceC0177b zza;
    private final InterfaceC0177b zzb;
    private final zztu zzc;

    public zzuk(Context context, zztu zztuVar) {
        this.zzc = zztuVar;
        C0108a c0108a = C0108a.f380g;
        C1514t.m8230f(context);
        final InterfaceC13751i interfaceC13751iM8233g = C1514t.m8228c().m8233g(c0108a);
        if (c0108a.mo315a().contains(C13745c.m52282b("json"))) {
            this.zza = new C9668x(new InterfaceC0177b() { // from class: com.google.android.gms.internal.mlkit_vision_text_common.zzuh
                @Override // ag.InterfaceC0177b
                public final Object get() {
                    return interfaceC13751iM8233g.mo8222a("FIREBASE_ML_SDK", byte[].class, C13745c.m52282b("json"), new InterfaceC13749g() { // from class: com.google.android.gms.internal.mlkit_vision_text_common.zzuj
                        @Override // p615z7.InterfaceC13749g
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.zzb = new C9668x(new InterfaceC0177b() { // from class: com.google.android.gms.internal.mlkit_vision_text_common.zzui
            @Override // ag.InterfaceC0177b
            public final Object get() {
                return interfaceC13751iM8233g.mo8222a("FIREBASE_ML_SDK", byte[].class, C13745c.m52282b("proto"), new InterfaceC13749g() { // from class: com.google.android.gms.internal.mlkit_vision_text_common.zzug
                    @Override // p615z7.InterfaceC13749g
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    public static AbstractC13746d zzb(zztu zztuVar, zztr zztrVar) {
        int iZza = zztuVar.zza();
        return zztrVar.zza() != 0 ? AbstractC13746d.m52284e(zztrVar.zze(iZza, false)) : AbstractC13746d.m52286g(zztrVar.zze(iZza, false));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzts
    public final void zza(zztr zztrVar) {
        if (this.zzc.zza() != 0) {
            ((InterfaceC13750h) this.zzb.get()).mo8225a(zzb(this.zzc, zztrVar));
            return;
        }
        InterfaceC0177b interfaceC0177b = this.zza;
        if (interfaceC0177b != null) {
            ((InterfaceC13750h) interfaceC0177b.get()).mo8225a(zzb(this.zzc, zztrVar));
        }
    }
}
