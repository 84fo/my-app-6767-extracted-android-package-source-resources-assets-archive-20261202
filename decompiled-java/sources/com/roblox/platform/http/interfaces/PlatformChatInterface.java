package com.roblox.platform.http.interfaces;

import mv.AbstractC8403i0;
import p275ll.C7605a;
import p275ll.C7606b;
import p275ll.C7607c;
import p275ll.C7608d;
import p445sw.InterfaceC11137d;
import p516vw.InterfaceC12359a;
import p516vw.InterfaceC12373o;

/* JADX INFO: loaded from: classes2.dex */
public interface PlatformChatInterface {
    @InterfaceC12373o("/platform-chat-api/v1/mark-conversations")
    InterfaceC11137d<AbstractC8403i0> markConversations(@InterfaceC12359a C7605a c7605a);

    @InterfaceC12373o("/platform-chat-api/v1/mark-conversations")
    InterfaceC11137d<AbstractC8403i0> markConversations(@InterfaceC12359a C7606b c7606b);

    @InterfaceC12373o("/platform-chat-api/v1/send-messages")
    InterfaceC11137d<AbstractC8403i0> sendMessages(@InterfaceC12359a C7607c c7607c);

    @InterfaceC12373o("/platform-chat-api/v1/send-messages")
    InterfaceC11137d<AbstractC8403i0> sendMessages(@InterfaceC12359a C7608d c7608d);
}
