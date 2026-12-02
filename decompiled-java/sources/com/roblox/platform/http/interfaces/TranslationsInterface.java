package com.roblox.platform.http.interfaces;

import mv.AbstractC8403i0;
import p445sw.InterfaceC11137d;
import p516vw.InterfaceC12364f;
import p516vw.InterfaceC12377s;

/* JADX INFO: loaded from: classes2.dex */
public interface TranslationsInterface {
    @InterfaceC12364f("v1/translations/{locale}?consumerType=AndroidApp")
    InterfaceC11137d<AbstractC8403i0> getUpdatedStrings(@InterfaceC12377s("locale") String str);
}
