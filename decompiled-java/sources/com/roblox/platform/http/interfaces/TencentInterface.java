package com.roblox.platform.http.interfaces;

import nl.C8773a;
import nl.C8774b;
import p445sw.InterfaceC11137d;
import p516vw.InterfaceC12359a;
import p516vw.InterfaceC12373o;
import p516vw.InterfaceC12378t;
import pl.C10061a;
import pl.C10062b;

/* JADX INFO: loaded from: classes2.dex */
public interface TencentInterface {
    @InterfaceC12373o("v1/qq/token-authentication")
    InterfaceC11137d<Object> authenticateQQToken(@InterfaceC12359a C10061a c10061a, @InterfaceC12378t("apiKey") String str);

    @InterfaceC12373o("v1/qq/token-authentication")
    InterfaceC11137d<Object> authenticateQQTokenWithChannelId(@InterfaceC12359a C10062b c10062b, @InterfaceC12378t("apiKey") String str);

    @InterfaceC12373o("v1/wechat/token-authentication")
    InterfaceC11137d<Object> authenticateToken(@InterfaceC12359a C8773a c8773a, @InterfaceC12378t("apiKey") String str);

    @InterfaceC12373o("v1/wechat/token-authentication")
    InterfaceC11137d<Object> authenticateTokenWithChannelId(@InterfaceC12359a C8774b c8774b, @InterfaceC12378t("apiKey") String str);
}
