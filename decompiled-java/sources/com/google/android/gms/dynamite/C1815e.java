package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.dynamite.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1815e implements DynamiteModule.InterfaceC1810b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.InterfaceC1810b
    /* JADX INFO: renamed from: a */
    public final DynamiteModule.InterfaceC1810b.b mo9797a(Context context, String str, DynamiteModule.InterfaceC1810b.a aVar) {
        DynamiteModule.InterfaceC1810b.b bVar = new DynamiteModule.InterfaceC1810b.b();
        int iMo9798a = aVar.mo9798a(context, str, false);
        bVar.f8050b = iMo9798a;
        bVar.f8051c = iMo9798a != 0 ? 1 : 0;
        return bVar;
    }
}
