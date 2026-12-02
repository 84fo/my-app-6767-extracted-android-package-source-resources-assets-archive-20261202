package com.roblox.universalapp.messagebus;

import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7265k;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
public final /* synthetic */ class MessageBusHelper$getMessageIdDelegate$1 extends C7265k implements Function2<String, String, String> {
    public static final MessageBusHelper$getMessageIdDelegate$1 INSTANCE = new MessageBusHelper$getMessageIdDelegate$1();

    public MessageBusHelper$getMessageIdDelegate$1() {
        super(2, MessageBus.class, "getMessageId", "getMessageId(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    @Override // p638kotlin.jvm.functions.Function2
    public final String invoke(String str, String str2) {
        return MessageBus.getMessageId(str, str2);
    }
}
