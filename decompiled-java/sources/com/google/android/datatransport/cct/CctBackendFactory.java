package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import p009a8.C0111d;
import p070d8.AbstractC3594h;
import p070d8.InterfaceC3590d;
import p070d8.InterfaceC3599m;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class CctBackendFactory implements InterfaceC3590d {
    @Override // p070d8.InterfaceC3590d
    public InterfaceC3599m create(AbstractC3594h abstractC3594h) {
        return new C0111d(abstractC3594h.mo19080b(), abstractC3594h.mo19083e(), abstractC3594h.mo19082d());
    }
}
