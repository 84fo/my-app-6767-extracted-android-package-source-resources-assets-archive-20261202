package com.roblox.platform.http.interfaces;

import mv.AbstractC8403i0;
import p445sw.InterfaceC11137d;
import p516vw.InterfaceC12364f;
import p516vw.InterfaceC12367i;

/* JADX INFO: loaded from: classes2.dex */
public interface LocaleInterface {
    @InterfaceC12364f("v1/locales/user-localization-locus-supported-locales")
    InterfaceC11137d<AbstractC8403i0> getMultipleLocales(@InterfaceC12367i("Accept-Language") String str);
}
