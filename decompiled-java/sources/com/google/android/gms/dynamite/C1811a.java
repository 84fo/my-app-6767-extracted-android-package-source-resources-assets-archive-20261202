package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.dynamite.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1811a implements DynamiteModule.InterfaceC1810b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.InterfaceC1810b
    /* JADX INFO: renamed from: a */
    public final DynamiteModule.InterfaceC1810b.b mo9797a(Context context, String str, DynamiteModule.InterfaceC1810b.a aVar) {
        DynamiteModule.InterfaceC1810b.b bVar = new DynamiteModule.InterfaceC1810b.b();
        int iMo9799b = aVar.mo9799b(context, str);
        bVar.f8049a = iMo9799b;
        bVar.f8051c = iMo9799b != 0 ? -1 : 0;
        return bVar;
    }
}
