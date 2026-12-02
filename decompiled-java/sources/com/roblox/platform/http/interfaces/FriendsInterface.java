package com.roblox.platform.http.interfaces;

import mv.AbstractC8403i0;
import p445sw.InterfaceC11137d;
import p516vw.InterfaceC12373o;
import p516vw.InterfaceC12377s;

/* JADX INFO: loaded from: classes2.dex */
public interface FriendsInterface {
    @InterfaceC12373o("/v1/users/{requesterUserId}/accept-friend-request")
    InterfaceC11137d<AbstractC8403i0> acceptFriendRequest(@InterfaceC12377s("requesterUserId") long j10);

    @InterfaceC12373o("/v1/users/{requesterUserId}/decline-friend-request")
    InterfaceC11137d<AbstractC8403i0> declineFriendRequest(@InterfaceC12377s("requesterUserId") long j10);
}
