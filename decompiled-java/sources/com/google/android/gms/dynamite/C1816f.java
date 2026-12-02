package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.dynamite.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1816f implements DynamiteModule.InterfaceC1810b {
    /* JADX WARN: Code duplicated, block: B:7:0x001b A[DONT_INVERT, PHI: r4
      0x001b: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:3:0x0014, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    @Override // com.google.android.gms.dynamite.DynamiteModule.InterfaceC1810b
    /* JADX INFO: renamed from: a */
    public final DynamiteModule.InterfaceC1810b.b mo9797a(Context context, String str, DynamiteModule.InterfaceC1810b.a aVar) {
        DynamiteModule.InterfaceC1810b.b bVar = new DynamiteModule.InterfaceC1810b.b();
        bVar.f8049a = aVar.mo9799b(context, str);
        int i10 = 1;
        int iMo9798a = aVar.mo9798a(context, str, true);
        bVar.f8050b = iMo9798a;
        int i11 = bVar.f8049a;
        if (i11 == 0) {
            i11 = 0;
            if (iMo9798a == 0) {
                i10 = 0;
            } else if (i11 >= iMo9798a) {
                i10 = -1;
            }
        } else if (i11 >= iMo9798a) {
            i10 = -1;
        }
        bVar.f8051c = i10;
        return bVar;
    }
}
