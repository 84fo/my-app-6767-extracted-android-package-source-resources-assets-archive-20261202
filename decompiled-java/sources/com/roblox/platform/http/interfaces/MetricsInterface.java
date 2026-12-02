package com.roblox.platform.http.interfaces;

import com.roblox.client.shortcuts.PinShortcutHandler;
import mv.AbstractC8403i0;
import p445sw.InterfaceC11137d;
import p516vw.InterfaceC12373o;
import p516vw.InterfaceC12377s;

/* JADX INFO: loaded from: classes2.dex */
public interface MetricsInterface {
    @InterfaceC12373o("/v1/games/sessions/report/{placeId}/{eventType}")
    InterfaceC11137d<AbstractC8403i0> postSessionReport(@InterfaceC12377s(PinShortcutHandler.EXTRA_PLACE_ID) long j10, @InterfaceC12377s("eventType") String str);
}
