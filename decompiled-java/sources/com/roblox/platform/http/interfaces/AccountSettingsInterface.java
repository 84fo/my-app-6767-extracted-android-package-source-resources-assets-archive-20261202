package com.roblox.platform.http.interfaces;

import mv.AbstractC8403i0;
import p445sw.InterfaceC11137d;
import p516vw.InterfaceC12364f;
import p516vw.InterfaceC12377s;

/* JADX INFO: loaded from: classes2.dex */
public interface AccountSettingsInterface {
    @InterfaceC12364f("/v1/account/settings/settings-groups")
    InterfaceC11137d<AbstractC8403i0> getAccountSettingsGroups();

    @InterfaceC12364f("v1/themes/User/{userId}")
    InterfaceC11137d<AbstractC8403i0> getUserSelectedTheme(@InterfaceC12377s("userId") long j10);
}
