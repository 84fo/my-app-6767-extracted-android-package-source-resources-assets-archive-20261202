package com.roblox.platform.http.interfaces;

import il.C6618a;
import il.C6619b;
import mv.AbstractC8403i0;
import p445sw.InterfaceC11137d;
import p516vw.InterfaceC12359a;
import p516vw.InterfaceC12373o;

/* JADX INFO: loaded from: classes2.dex */
public interface ChatInterface {
    @InterfaceC12373o("/v2/mark-as-read")
    InterfaceC11137d<AbstractC8403i0> markAsRead(@InterfaceC12359a C6618a c6618a);

    @InterfaceC12373o("/v2/send-message")
    InterfaceC11137d<AbstractC8403i0> sendMessage(@InterfaceC12359a C6619b c6619b);
}
