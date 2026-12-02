package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.dynamite.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1817g implements DynamiteModule.InterfaceC1810b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.InterfaceC1810b
    /* JADX INFO: renamed from: a */
    public final DynamiteModule.InterfaceC1810b.b mo9797a(Context context, String str, DynamiteModule.InterfaceC1810b.a aVar) {
        int iMo9798a;
        DynamiteModule.InterfaceC1810b.b bVar = new DynamiteModule.InterfaceC1810b.b();
        int iMo9799b = aVar.mo9799b(context, str);
        bVar.f8049a = iMo9799b;
        int i10 = 1;
        int i11 = 0;
        if (iMo9799b != 0) {
            iMo9798a = aVar.mo9798a(context, str, false);
            bVar.f8050b = iMo9798a;
        } else {
            iMo9798a = aVar.mo9798a(context, str, true);
            bVar.f8050b = iMo9798a;
        }
        int i12 = bVar.f8049a;
        if (i12 == 0) {
            if (iMo9798a == 0) {
                i10 = 0;
            }
            bVar.f8051c = i10;
            return bVar;
        }
        i11 = i12;
        if (i11 >= iMo9798a) {
            i10 = -1;
        }
        bVar.f8051c = i10;
        return bVar;
    }
}
